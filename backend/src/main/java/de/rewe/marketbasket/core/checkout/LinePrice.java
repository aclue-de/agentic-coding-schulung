package de.rewe.marketbasket.core.checkout;

/** Per-line price breakdown (core layer), all money in cents. */
public record LinePrice(
        Long productId,
        int quantity,
        long unitPriceCents,
        long grossCents,
        int discountPercent,
        long discountCents,
        long netCents
) {
}
