package de.rewe.marketbasket.data.repository;

import static org.assertj.core.api.Assertions.assertThat;

import de.rewe.marketbasket.data.entity.PickupSlotEntity;
import java.time.Instant;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

/** JPA slice test (@DataJpaTest, embedded H2) for the data layer — the upcoming-slots query. */
@DataJpaTest
class PickupSlotRepositoryTest {

    @Autowired
    private PickupSlotRepository pickupSlotRepository;

    @Test
    void returns_only_upcoming_slots_ordered_by_start() {
        Instant reference = Instant.parse("2026-07-11T12:00:00Z");
        pickupSlotRepository.save(slot(reference.minusSeconds(3600))); // past — excluded
        pickupSlotRepository.save(slot(reference.plusSeconds(7200)));  // later
        pickupSlotRepository.save(slot(reference.plusSeconds(3600)));  // sooner

        List<PickupSlotEntity> upcoming =
                pickupSlotRepository.findByStartsAtGreaterThanEqualOrderByStartsAtAsc(reference);

        assertThat(upcoming).extracting(PickupSlotEntity::getStartsAt)
                .containsExactly(reference.plusSeconds(3600), reference.plusSeconds(7200));
    }

    private static PickupSlotEntity slot(Instant startsAt) {
        PickupSlotEntity slot = new PickupSlotEntity();
        slot.setStartsAt(startsAt);
        slot.setEndsAt(startsAt.plusSeconds(7200));
        slot.setCapacity(5);
        return slot;
    }
}
