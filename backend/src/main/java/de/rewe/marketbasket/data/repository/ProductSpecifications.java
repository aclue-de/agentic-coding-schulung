package de.rewe.marketbasket.data.repository;

import de.rewe.marketbasket.data.entity.OfferEntity;
import de.rewe.marketbasket.data.entity.ProductEntity;
import jakarta.persistence.criteria.Predicate;
import java.util.List;
import org.springframework.data.jpa.domain.Specification;

/**
 * Reusable JPA {@link Specification} building blocks for the catalog query (data layer). They know the
 * entity attributes and take primitives — the core layer composes them from a {@code ProductFilter}.
 */
public final class ProductSpecifications {

    private ProductSpecifications() {
    }

    public static Specification<ProductEntity> hasCategory(String category) {
        return (root, query, cb) -> cb.equal(root.get("category"), category);
    }

    /** Product must carry ALL of the given tags (AND). */
    public static Specification<ProductEntity> hasAllTags(List<String> tags) {
        return (root, query, cb) -> {
            Predicate predicate = cb.conjunction();
            for (String tag : tags) {
                predicate = cb.and(predicate, cb.isMember(tag, root.<List<String>>get("tags")));
            }
            return predicate;
        };
    }

    public static Specification<ProductEntity> priceAtLeast(long minCents) {
        return (root, query, cb) -> cb.greaterThanOrEqualTo(root.<Long>get("priceCents"), minCents);
    }

    public static Specification<ProductEntity> priceAtMost(long maxCents) {
        return (root, query, cb) -> cb.lessThanOrEqualTo(root.<Long>get("priceCents"), maxCents);
    }

    public static Specification<ProductEntity> hasVatRate(int ratePercent) {
        return (root, query, cb) -> cb.equal(root.get("vatRatePercent"), ratePercent);
    }

    /** Products with at least one offer. */
    public static Specification<ProductEntity> hasOffer() {
        return (root, query, cb) -> cb.isNotEmpty(root.<List<OfferEntity>>get("offers"));
    }

    /** Case-insensitive substring match on the name; parameterized (injection-safe). */
    public static Specification<ProductEntity> nameContains(String text) {
        return (root, query, cb) -> cb.like(cb.lower(root.<String>get("name")), "%" + text.toLowerCase() + "%");
    }
}
