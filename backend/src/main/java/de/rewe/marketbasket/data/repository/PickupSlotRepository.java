package de.rewe.marketbasket.data.repository;

import de.rewe.marketbasket.data.entity.PickupSlotEntity;

// Spring Data registers this repository automatically (no @Repository needed).
public interface PickupSlotRepository extends BaseRepository<PickupSlotEntity, Long> {
}
