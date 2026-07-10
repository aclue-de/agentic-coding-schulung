package de.rewe.marketbasket.core.checkout;

import de.rewe.marketbasket.data.entity.CartEntity;
import de.rewe.marketbasket.data.entity.CartLineEntity;
import java.math.BigDecimal;
import java.math.RoundingMode;
import org.springframework.stereotype.Component;

/**
 * Legacy price/checkout code — deliberately a "fat" class: a long method with nested branching and
 * mixed concerns, no tests. Refactoring target (#3); the per-line discount rounding is the target (#2).
 */
@Component
public class PriceCalculator {

    /**
     * Total cart price in cents after a per-line staggered discount (Staffelrabatt),
     * commercially rounded (HALF_UP) to whole cents per line.
     */
    /** Gross cart total in cents before any discount (sum of unit price times quantity). */
    public long calculateSubtotalCents(CartEntity cart) {
        long subtotal = 0;
        for (CartLineEntity line : cart.getLines()) {
            subtotal += line.getProduct().getPriceCents() * line.getQuantity();
        }
        return subtotal;
    }

    public long calculateTotalCents(CartEntity cart) {
        long total = 0;
        for (CartLineEntity line : cart.getLines()) {
            int quantity = line.getQuantity();
            long unitPrice = line.getProduct().getPriceCents();
            long lineGross = unitPrice * quantity;

            int discountPercent;
            if (quantity >= 12) {
                discountPercent = 15;
            } else if (quantity >= 6) {
                discountPercent = 10;
            } else if (quantity >= 3) {
                discountPercent = 5;
            } else {
                discountPercent = 0;
            }

            if (discountPercent > 0) {
                BigDecimal discount = BigDecimal.valueOf(lineGross)
                        .multiply(BigDecimal.valueOf(discountPercent))
                        .divide(BigDecimal.valueOf(100), 0, RoundingMode.HALF_UP);
                total += lineGross - discount.longValue();
            } else {
                total += lineGross;
            }
        }
        return total;
    }
}
