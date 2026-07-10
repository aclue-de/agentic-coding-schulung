package de.rewe.marketbasket.data.repository;

import de.rewe.marketbasket.data.entity.ReservationEntity;
import java.util.List;
import org.springframework.data.jpa.repository.Query;

// Spring Data registers this repository automatically (no @Repository needed).
public interface ReservationRepository extends BaseRepository<ReservationEntity, Long> {

    /** Number of reservations per slot in a single grouped query (avoids N+1 when listing slots). */
    @Query("select r.pickupSlot.id as slotId, count(r) as reserved from ReservationEntity r group by r.pickupSlot.id")
    List<SlotReservationCount> countReservationsPerSlot();

    /** Number of reservations for a single slot (used for the capacity check when reserving). */
    long countByPickupSlot_Id(Long slotId);

    /** Projection of the grouped reservation count for one slot. */
    interface SlotReservationCount {
        Long getSlotId();

        long getReserved();
    }
}
