package de.rewe.marketbasket.data.repository;

import de.rewe.marketbasket.data.entity.CartEntity;

// Spring Data registers this repository automatically (no @Repository needed).
public interface CartRepository extends BaseRepository<CartEntity, Long> {
}
