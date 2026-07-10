package de.rewe.marketbasket.data.repository;

import de.rewe.marketbasket.data.entity.PickupSlotEntity;
import java.time.Instant;
import java.util.List;

// Spring Data registers this repository automatically (no @Repository needed).
public interface PickupSlotRepository extends BaseRepository<PickupSlotEntity, Long> {

    /** Upcoming slots (start at or after {@code from}), earliest first. */
    List<PickupSlotEntity> findByStartsAtGreaterThanEqualOrderByStartsAtAsc(Instant from);
}
