package de.rewe.marketbasket.core.slot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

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

/** Reserves a slot for a cart; the capacity check rejects a full slot (repositories mocked). */
class ReservationServiceTest {

    private final PickupSlotRepository pickupSlotRepository = mock(PickupSlotRepository.class);
    private final ReservationRepository reservationRepository = mock(ReservationRepository.class);
    private final CartRepository cartRepository = mock(CartRepository.class);
    private final ProductRepository productRepository = mock(ProductRepository.class);
    private final ReservationService reservationService = new ReservationService(
            pickupSlotRepository, reservationRepository, cartRepository, productRepository);

    @Test
    void reserves_when_capacity_is_available() {
        when(pickupSlotRepository.findByIdForUpdate(1L)).thenReturn(Optional.of(slot(1L, 8)));
        when(reservationRepository.countByPickupSlot_Id(1L)).thenReturn(3L);
        when(productRepository.findById(10L)).thenReturn(Optional.of(product(10L)));
        when(cartRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        Reservation reservation = reservationService.reserve(1L, Map.of(10L, 2));

        assertThat(reservation.slotId()).isEqualTo(1L);
        assertThat(reservation.remainingCapacity()).isEqualTo(4); // 8 - (3 + 1)
        verify(cartRepository).save(any());
        verify(reservationRepository).save(any(ReservationEntity.class));
    }

    @Test
    void rejects_when_slot_is_full() {
        when(pickupSlotRepository.findByIdForUpdate(1L)).thenReturn(Optional.of(slot(1L, 1)));
        when(reservationRepository.countByPickupSlot_Id(1L)).thenReturn(1L);

        assertThatThrownBy(() -> reservationService.reserve(1L, Map.of(10L, 1)))
                .isInstanceOf(SlotFullException.class);

        verify(cartRepository, never()).save(any());
        verify(reservationRepository, never()).save(any());
    }

    @Test
    void rejects_unknown_slot() {
        when(pickupSlotRepository.findByIdForUpdate(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> reservationService.reserve(99L, Map.of(10L, 1)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void rejects_unknown_product() {
        when(pickupSlotRepository.findByIdForUpdate(1L)).thenReturn(Optional.of(slot(1L, 8)));
        when(reservationRepository.countByPickupSlot_Id(1L)).thenReturn(0L);
        when(productRepository.findById(404L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> reservationService.reserve(1L, Map.of(404L, 1)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    private static PickupSlotEntity slot(Long id, int capacity) {
        PickupSlotEntity slot = new PickupSlotEntity();
        slot.setId(id);
        slot.setStartsAt(Instant.parse("2026-07-11T08:00:00Z"));
        slot.setEndsAt(Instant.parse("2026-07-11T10:00:00Z"));
        slot.setCapacity(capacity);
        return slot;
    }

    private static ProductEntity product(Long id) {
        ProductEntity product = new ProductEntity();
        product.setId(id);
        product.setName("Testprodukt");
        product.setPriceCents(199);
        return product;
    }
}
