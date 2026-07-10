package de.rewe.marketbasket.data.repository;

import de.rewe.marketbasket.data.entity.PickupSlotEntity;
import jakarta.persistence.LockModeType;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

// Spring Data registers this repository automatically (no @Repository needed).
public interface PickupSlotRepository extends BaseRepository<PickupSlotEntity, Long> {

    /** Upcoming slots (start at or after {@code from}), earliest first. */
    List<PickupSlotEntity> findByStartsAtGreaterThanEqualOrderByStartsAtAsc(Instant from);

    /** Loads a slot with a write lock so a concurrent reservation cannot overbook it. */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select s from PickupSlotEntity s where s.id = :id")
    Optional<PickupSlotEntity> findByIdForUpdate(@Param("id") Long id);
}
