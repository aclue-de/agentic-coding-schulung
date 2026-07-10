package de.rewe.marketbasket.core.slot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import de.rewe.marketbasket.core.checkout.BelowMinimumOrderException;
import de.rewe.marketbasket.core.checkout.PriceCalculator;
import de.rewe.marketbasket.core.model.Reservation;
import de.rewe.marketbasket.data.entity.PickupSlotEntity;
import de.rewe.marketbasket.data.entity.ProductEntity;
import de.rewe.marketbasket.data.entity.ReservationEntity;
import de.rewe.marketbasket.data.repository.CartRepository;
import de.rewe.marketbasket.data.repository.PickupSlotRepository;
import de.rewe.marketbasket.data.repository.ProductRepository;
import de.rewe.marketbasket.data.repository.ReservationRepository;
import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import org.junit.jupiter.api.Test;

/** Reserves a slot for a cart; enforces capacity and the minimum order value (repositories mocked). */
class ReservationServiceTest {

    private final PickupSlotRepository pickupSlotRepository = mock(PickupSlotRepository.class);
    private final ReservationRepository reservationRepository = mock(ReservationRepository.class);
    private final CartRepository cartRepository = mock(CartRepository.class);
    private final ProductRepository productRepository = mock(ProductRepository.class);

    private ReservationService serviceWithMinimum(long minimumOrderCents) {
        return new ReservationService(pickupSlotRepository, reservationRepository, cartRepository,
                productRepository, new PriceCalculator(), minimumOrderCents);
    }

    @Test
    void reserves_when_capacity_is_available() {
        when(productRepository.findById(10L)).thenReturn(Optional.of(product(10L, 500)));
        when(pickupSlotRepository.findByIdForUpdate(1L)).thenReturn(Optional.of(slot(1L, 8)));
        when(reservationRepository.countByPickupSlot_Id(1L)).thenReturn(3L);
        when(cartRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        Reservation reservation = serviceWithMinimum(0).reserve(1L, Map.of(10L, 2));

        assertThat(reservation.slotId()).isEqualTo(1L);
        assertThat(reservation.remainingCapacity()).isEqualTo(4); // 8 - (3 + 1)
        verify(cartRepository).save(any());
        verify(reservationRepository).save(any(ReservationEntity.class));
    }

    @Test
    void rejects_when_slot_is_full() {
        when(productRepository.findById(10L)).thenReturn(Optional.of(product(10L, 500)));
        when(pickupSlotRepository.findByIdForUpdate(1L)).thenReturn(Optional.of(slot(1L, 1)));
        when(reservationRepository.countByPickupSlot_Id(1L)).thenReturn(1L);

        assertThatThrownBy(() -> serviceWithMinimum(0).reserve(1L, Map.of(10L, 1)))
                .isInstanceOf(SlotFullException.class);

        verify(cartRepository, never()).save(any());
        verify(reservationRepository, never()).save(any());
    }

    @Test
    void rejects_unknown_slot() {
        when(productRepository.findById(10L)).thenReturn(Optional.of(product(10L, 500)));
        when(pickupSlotRepository.findByIdForUpdate(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> serviceWithMinimum(0).reserve(99L, Map.of(10L, 1)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void rejects_unknown_product() {
        when(productRepository.findById(404L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> serviceWithMinimum(0).reserve(1L, Map.of(404L, 1)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void rejects_when_total_is_below_minimum() {
        when(productRepository.findById(10L)).thenReturn(Optional.of(product(10L, 500))); // 500 < 1000

        assertThatThrownBy(() -> serviceWithMinimum(1000).reserve(1L, Map.of(10L, 1)))
                .isInstanceOf(BelowMinimumOrderException.class);

        verify(pickupSlotRepository, never()).findByIdForUpdate(any());
        verify(cartRepository, never()).save(any());
    }

    @Test
    void reserves_at_exactly_the_minimum() {
        when(productRepository.findById(10L)).thenReturn(Optional.of(product(10L, 1000))); // 1000 == 1000
        when(pickupSlotRepository.findByIdForUpdate(1L)).thenReturn(Optional.of(slot(1L, 8)));
        when(reservationRepository.countByPickupSlot_Id(1L)).thenReturn(0L);
        when(cartRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        Reservation reservation = serviceWithMinimum(1000).reserve(1L, Map.of(10L, 1));

        assertThat(reservation.slotId()).isEqualTo(1L);
        verify(reservationRepository).save(any(ReservationEntity.class));
    }

    private static PickupSlotEntity slot(Long id, int capacity) {
        PickupSlotEntity slot = new PickupSlotEntity();
        slot.setId(id);
        slot.setStartsAt(Instant.parse("2026-07-11T08:00:00Z"));
        slot.setEndsAt(Instant.parse("2026-07-11T10:00:00Z"));
        slot.setCapacity(capacity);
        return slot;
    }

    private static ProductEntity product(Long id, long priceCents) {
        ProductEntity product = new ProductEntity();
        product.setId(id);
        product.setName("Testprodukt");
        product.setPriceCents(priceCents);
        return product;
    }
}
