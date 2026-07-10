package de.rewe.marketbasket.core.checkout;

/** Priced cart breakdown (core layer): gross subtotal, discount and net total — all in cents. */
public record Quote(long subtotalCents, long discountCents, long totalCents) {
}
