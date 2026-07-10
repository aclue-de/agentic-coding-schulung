package de.rewe.marketbasket.data.repository;

import de.rewe.marketbasket.data.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

// Spring Data registers this repository automatically (no @Repository needed).
// JpaSpecificationExecutor enables the dynamic catalog query (filter/sort/paginate).
public interface ProductRepository extends BaseRepository<ProductEntity, Long>,
        JpaSpecificationExecutor<ProductEntity> {
}
