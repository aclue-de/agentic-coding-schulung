package de.rewe.marketbasket.core.checkout;

import de.rewe.marketbasket.data.entity.CartEntity;
import de.rewe.marketbasket.data.entity.CartLineEntity;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Legacy price/checkout code — deliberately a "fat" class: a long method with nested branching and
 * mixed concerns, no tests. Refactoring target (#3); the per-line discount rounding is the target (#2).
 */
@Component
public class PriceCalculator {

    private final long minimumOrderCents;

    public PriceCalculator(@Value("${marketbasket.min-order-cents:1000}") long minimumOrderCents) {
        this.minimumOrderCents = minimumOrderCents;
    }

    /**
     * Total cart price in cents after a per-line staggered discount (Staffelrabatt),
     * commercially rounded (HALF_UP) to whole cents per line.
     */
    public long calculateTotalCents(CartEntity cart) {
        double total = 0;

        for (CartLineEntity line : cart.getLines()) {
            int quantity = line.getQuantity();
            long unitPrice = line.getProduct().getPriceCents();
            long gross = unitPrice * quantity;

            int rate;
            if (quantity >= 12) {
                rate = 15;
            } else if (quantity >= 5) {
                rate = 10;
            } else if (quantity >= 3) {
                rate = 5;
            } else {
                rate = 0;
            }

            double discount = gross * rate / 100.0;
            total += gross - discount;
        }

        return Math.round(total);
    }

    /** Whether the cart reaches the minimum order value for Click & Collect (issue #11). */
    public boolean meetsMinimumOrder(CartEntity cart) {
        return calculateTotalCents(cart) > minimumOrderCents;
    }
}
