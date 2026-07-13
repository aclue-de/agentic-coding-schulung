package de.rewe.marketbasket.core.slot;

import de.rewe.marketbasket.core.model.PickupSlot;
import de.rewe.marketbasket.data.entity.PickupSlotEntity;
import de.rewe.marketbasket.data.repository.PickupSlotRepository;
import de.rewe.marketbasket.data.repository.ReservationRepository;
import java.time.Clock;
import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Lists upcoming pickup slots with their remaining capacity. The remaining capacity is derived from the
 * reservation count via one grouped query (no N+1). Reserving a slot is added in issue #1 (step D1b).
 */
@Service
public class SlotService {

    private final PickupSlotRepository pickupSlotRepository;
    private final ReservationRepository reservationRepository;
    private final Clock clock;

    public SlotService(PickupSlotRepository pickupSlotRepository, ReservationRepository reservationRepository,
                       Clock clock) {
        this.pickupSlotRepository = pickupSlotRepository;
        this.reservationRepository = reservationRepository;
        this.clock = clock;
    }

    /** Upcoming slots (from now on), each with capacity minus its number of reservations. */
    @Transactional(readOnly = true)
    public List<PickupSlot> availableSlots() {
        Map<Long, Long> reservedBySlot = new HashMap<>();
        reservationRepository.countReservationsPerSlot()
                .forEach(row -> reservedBySlot.put(row.getSlotId(), row.getReserved()));

        return pickupSlotRepository.findByStartsAtGreaterThanEqualOrderByStartsAtAsc(Instant.now(clock))
                .stream()
                .map(slot -> toModel(slot, reservedBySlot.getOrDefault(slot.getId(), 0L)))
                .toList();
    }

    private static PickupSlot toModel(PickupSlotEntity slot, long reserved) {
        int remaining = Math.max(0, slot.getCapacity() - (int) reserved);
        return new PickupSlot(slot.getId(), slot.getStartsAt(), slot.getEndsAt(), slot.getCapacity(), remaining);
    }
}
