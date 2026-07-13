package de.rewe.marketbasket.data.entity;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import org.junit.jupiter.api.Test;

/** A pickup slot later today should be offered for same-day pickup. */
class SlotReservationTest {

    @Test
    void slot_later_today_is_available_for_same_day_pickup() {
        PickupSlotEntity slot = new PickupSlotEntity();
        slot.setStartsAt(Instant.now().plus(1, ChronoUnit.HOURS));

        assertThat(slot.isAvailableToday()).isTrue();
    }
}
