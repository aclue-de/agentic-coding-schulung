package de.rewe.marketbasket.data.repository;

import de.rewe.marketbasket.data.entity.ReservationEntity;

// Spring Data registers this repository automatically (no @Repository needed).
public interface ReservationRepository extends BaseRepository<ReservationEntity, Long> {
}
