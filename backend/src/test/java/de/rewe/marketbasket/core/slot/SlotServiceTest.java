package de.rewe.marketbasket.core.slot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import de.rewe.marketbasket.core.model.PickupSlot;
import de.rewe.marketbasket.data.entity.PickupSlotEntity;
import de.rewe.marketbasket.data.repository.PickupSlotRepository;
import de.rewe.marketbasket.data.repository.ReservationRepository;
import de.rewe.marketbasket.data.repository.ReservationRepository.SlotReservationCount;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

/** Lists upcoming slots and derives remaining capacity from the reservation counts (repositories mocked). */
class SlotServiceTest {

    private final PickupSlotRepository pickupSlotRepository = mock(PickupSlotRepository.class);
    private final ReservationRepository reservationRepository = mock(ReservationRepository.class);
    private static final Instant NOW = Instant.parse("2026-07-11T09:00:00Z");
    private final Clock clock = Clock.fixed(NOW, ZoneOffset.UTC);
    private final SlotService slotService = new SlotService(pickupSlotRepository, reservationRepository, clock);

    @Test
    void remaining_capacity_is_capacity_minus_reservations() {
        when(pickupSlotRepository.findByStartsAtGreaterThanEqualOrderByStartsAtAsc(any()))
                .thenReturn(List.of(slotEntity(1L, 8)));
        when(reservationRepository.countReservationsPerSlot()).thenReturn(List.of(new Count(1L, 3)));

        List<PickupSlot> slots = slotService.availableSlots();

        assertThat(slots).singleElement().satisfies(slot -> {
            assertThat(slot.capacity()).isEqualTo(8);
            assertThat(slot.remainingCapacity()).isEqualTo(5);
        });
    }

    @Test
    void slot_without_reservations_is_fully_available() {
        when(pickupSlotRepository.findByStartsAtGreaterThanEqualOrderByStartsAtAsc(any()))
                .thenReturn(List.of(slotEntity(1L, 10)));
        when(reservationRepository.countReservationsPerSlot()).thenReturn(List.of());

        List<PickupSlot> slots = slotService.availableSlots();

        assertThat(slots).singleElement()
                .satisfies(slot -> assertThat(slot.remainingCapacity()).isEqualTo(10));
    }

    @Test
    void full_slot_reports_zero_remaining() {
        when(pickupSlotRepository.findByStartsAtGreaterThanEqualOrderByStartsAtAsc(any()))
                .thenReturn(List.of(slotEntity(1L, 4)));
        when(reservationRepository.countReservationsPerSlot()).thenReturn(List.of(new Count(1L, 4)));

        List<PickupSlot> slots = slotService.availableSlots();

        assertThat(slots).singleElement()
                .satisfies(slot -> assertThat(slot.remainingCapacity()).isZero());
    }

    @Test
    void queries_upcoming_slots_relative_to_the_injected_clock() {
        when(pickupSlotRepository.findByStartsAtGreaterThanEqualOrderByStartsAtAsc(any())).thenReturn(List.of());
        when(reservationRepository.countReservationsPerSlot()).thenReturn(List.of());

        slotService.availableSlots();

        ArgumentCaptor<Instant> from = ArgumentCaptor.forClass(Instant.class);
        verify(pickupSlotRepository).findByStartsAtGreaterThanEqualOrderByStartsAtAsc(from.capture());
        assertThat(from.getValue()).isEqualTo(NOW); // deterministic: driven by the clock, not wall time
    }

    private static PickupSlotEntity slotEntity(Long id, int capacity) {
        PickupSlotEntity slot = new PickupSlotEntity();
        slot.setId(id);
        slot.setStartsAt(Instant.parse("2026-07-11T08:00:00Z"));
        slot.setEndsAt(Instant.parse("2026-07-11T10:00:00Z"));
        slot.setCapacity(capacity);
        return slot;
    }

    /** Concrete stand-in for the repository's grouped-count projection. */
    private record Count(Long slotId, long reserved) implements SlotReservationCount {

        @Override
        public Long getSlotId() {
            return slotId;
        }

        @Override
        public long getReserved() {
            return reserved;
        }
    }
}
