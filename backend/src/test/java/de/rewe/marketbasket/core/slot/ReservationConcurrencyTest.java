package de.rewe.marketbasket.core.slot;

import static org.assertj.core.api.Assertions.assertThat;

import de.rewe.marketbasket.data.entity.PickupSlotEntity;
import de.rewe.marketbasket.data.entity.ProductEntity;
import de.rewe.marketbasket.data.repository.PickupSlotRepository;
import de.rewe.marketbasket.data.repository.ProductRepository;
import de.rewe.marketbasket.data.repository.ReservationRepository;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * The core race condition of issue #1: two customers grab the last free slot at the same time. The
 * pessimistic write lock on the slot row ({@code findByIdForUpdate}) must serialize them so the slot is
 * never overbooked — exactly one reservation wins, the other is rejected. Runs against the real service +
 * H2 (row lock via SELECT … FOR UPDATE, generous LOCK_TIMEOUT from the test profile).
 */
@SpringBootTest
@ActiveProfiles("test")
class ReservationConcurrencyTest {

    @Autowired
    private ReservationService reservationService;

    @Autowired
    private PickupSlotRepository slotRepository;

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private ProductRepository productRepository;

    @Test
    void two_concurrent_reservations_do_not_overbook_the_last_slot() throws Exception {
        long slotId = capacityOneSlot();
        long productId = fixtureProduct(1500); // >= 10 € minimum
        Map<Long, Integer> cart = Map.of(productId, 1);

        CountDownLatch startTogether = new CountDownLatch(1);
        Callable<Boolean> reserve = () -> {
            startTogether.await();
            try {
                reservationService.reserve(slotId, cart);
                return Boolean.TRUE; // this thread reserved the slot
            } catch (RuntimeException rejected) {
                return Boolean.FALSE; // full slot (SlotFullException) — the lock kept it from overbooking
            }
        };

        ExecutorService pool = Executors.newFixedThreadPool(2);
        try {
            Future<Boolean> first = pool.submit(reserve);
            Future<Boolean> second = pool.submit(reserve);
            startTogether.countDown();

            List<Boolean> outcomes = List.of(first.get(15, TimeUnit.SECONDS), second.get(15, TimeUnit.SECONDS));

            long reserved = outcomes.stream().filter(Boolean::booleanValue).count();
            assertThat(reserved).as("exactly one thread may reserve the last slot").isEqualTo(1);
            assertThat(reservationRepository.countByPickupSlot_Id(slotId))
                    .as("the slot is never overbooked").isEqualTo(1L);
        } finally {
            pool.shutdownNow();
        }
    }

    private long capacityOneSlot() {
        PickupSlotEntity slot = new PickupSlotEntity();
        slot.setStartsAt(Instant.parse("2027-02-01T08:00:00Z"));
        slot.setEndsAt(Instant.parse("2027-02-01T10:00:00Z"));
        slot.setCapacity(1);
        return slotRepository.save(slot).getId();
    }

    private long fixtureProduct(long priceCents) {
        ProductEntity product = new ProductEntity();
        product.setName("Fixture " + priceCents);
        product.setPriceCents(priceCents);
        product.setVatRatePercent(7);
        return productRepository.save(product).getId();
    }
}
