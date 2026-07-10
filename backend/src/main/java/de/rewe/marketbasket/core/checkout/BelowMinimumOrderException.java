package de.rewe.marketbasket.core.checkout;

/** Thrown when a cart total is below the configured minimum order value (the api layer maps this to HTTP 422). */
public class BelowMinimumOrderException extends RuntimeException {

    public BelowMinimumOrderException(long totalCents, long minimumCents) {
        super("Order total %d ct is below the minimum of %d ct.".formatted(totalCents, minimumCents));
    }
}
