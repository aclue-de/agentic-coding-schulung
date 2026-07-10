package de.rewe.marketbasket.core.catalog;

import de.rewe.marketbasket.core.mapper.ProductMapper;
import de.rewe.marketbasket.core.model.Product;
import de.rewe.marketbasket.data.entity.ProductEntity;
import de.rewe.marketbasket.data.repository.ProductRepository;
import de.rewe.marketbasket.data.repository.ProductSpecifications;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Queries the catalog: composes the filter {@link Specification}, enforces a stable total sort order
 * (validated sort fields + {@code id} tie-breaker, ADR-0005), and returns a page of domain products.
 */
@Service
public class CatalogService {

    /** Allowed client sort field &rarr; entity attribute. "name" uses the German sort key (ADR-0005). */
    private static final Map<String, String> SORTABLE = Map.of("name", "nameSort", "price", "priceCents");

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public CatalogService(ProductRepository productRepository, ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    @Transactional(readOnly = true)
    public Page<Product> find(ProductFilter filter, Pageable pageable) {
        Pageable stable = withValidatedSortAndTieBreaker(pageable);
        return productRepository.findAll(toSpecification(filter), stable)
                .map(entity -> productMapper.toModel(entity));
    }

    private static Specification<ProductEntity> toSpecification(ProductFilter f) {
        Specification<ProductEntity> spec = Specification.where(null);
        if (f.category() != null) {
            spec = spec.and(ProductSpecifications.hasCategory(f.category()));
        }
        if (f.tags() != null && !f.tags().isEmpty()) {
            spec = spec.and(ProductSpecifications.hasAllTags(f.tags()));
        }
        if (f.minPrice() != null) {
            spec = spec.and(ProductSpecifications.priceAtLeast(f.minPrice()));
        }
        if (f.maxPrice() != null) {
            spec = spec.and(ProductSpecifications.priceAtMost(f.maxPrice()));
        }
        if (f.vatRatePercent() != null) {
            spec = spec.and(ProductSpecifications.hasVatRate(f.vatRatePercent()));
        }
        if (Boolean.TRUE.equals(f.onOffer())) {
            spec = spec.and(ProductSpecifications.hasOffer());
        }
        if (f.q() != null && !f.q().isBlank()) {
            spec = spec.and(ProductSpecifications.nameContains(f.q()));
        }
        return spec;
    }

    /** Translates client sort fields to entity attributes, rejects unknown fields, appends {@code id} as tie-breaker. */
    private static Pageable withValidatedSortAndTieBreaker(Pageable pageable) {
        List<Sort.Order> orders = new ArrayList<>();
        for (Sort.Order order : pageable.getSort()) {
            String field = SORTABLE.get(order.getProperty());
            if (field == null) {
                throw new IllegalArgumentException("Unknown sort field: " + order.getProperty());
            }
            orders.add(new Sort.Order(order.getDirection(), field));
        }
        if (orders.isEmpty()) {
            orders.add(Sort.Order.asc("nameSort"));
        }
        orders.add(Sort.Order.asc("id"));
        return PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(), Sort.by(orders));
    }
}
