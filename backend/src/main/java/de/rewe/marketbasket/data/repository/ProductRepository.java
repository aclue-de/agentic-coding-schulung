package de.rewe.marketbasket.data.repository;

import de.rewe.marketbasket.data.entity.ProductEntity;

// Spring Data registers this repository automatically (no @Repository needed).
public interface ProductRepository extends BaseRepository<ProductEntity, Long> {
}
