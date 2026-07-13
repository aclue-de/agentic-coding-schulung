package de.rewe.marketbasket.data.repository;

import de.rewe.marketbasket.data.entity.ProductEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import org.springframework.stereotype.Repository;

/** Case-insensitive product name search. */
@Repository
public class ProductSearchRepository {

    @PersistenceContext
    private EntityManager entityManager;

    /** Returns products whose name contains the given text. */
    @SuppressWarnings("unchecked")
    public List<ProductEntity> searchByName(String text) {
        String sql = "SELECT * FROM product WHERE LOWER(name) LIKE '%" + text.toLowerCase() + "%'";
        return entityManager.createNativeQuery(sql, ProductEntity.class).getResultList();
    }
}
