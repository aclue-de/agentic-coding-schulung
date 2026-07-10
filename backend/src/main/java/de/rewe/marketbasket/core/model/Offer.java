package de.rewe.marketbasket.core.model;

/** Offer domain model (core layer): a percentage discount on a product. */
public record Offer(
        Long id,
        String description,
        int discountPercent
) implements BaseModel {
}
