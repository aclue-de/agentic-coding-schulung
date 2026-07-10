package de.rewe.marketbasket.core.checkout;

/** Per-line price breakdown (core layer), all money in cents. {@code payableCents} is the gross line total after discount. */
public record LinePrice(
        Long productId,
        int quantity,
        long unitPriceCents,
        long grossCents,
        int discountPercent,
        long discountCents,
        long payableCents,
        int vatRatePercent
) {
}
