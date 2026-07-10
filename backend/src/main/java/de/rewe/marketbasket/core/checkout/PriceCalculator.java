package de.rewe.marketbasket.core.checkout;

import de.rewe.marketbasket.data.entity.CartEntity;
import de.rewe.marketbasket.data.entity.CartLineEntity;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

/**
 * Prices a cart: a per-line staggered discount (Staffelrabatt), commercially rounded (HALF_UP) to
 * whole cents per line. {@link #priceLines} exposes the per-line breakdown for the checkout view.
 */
@Component
public class PriceCalculator {

    /** Total cart price in cents after the per-line staggered discount. */
    public long calculateTotalCents(CartEntity cart) {
        return priceLines(cart).stream().mapToLong(LinePrice::payableCents).sum();
    }

    /** Per-line breakdown: gross, discount percent, discount and net — all in cents. */
    public List<LinePrice> priceLines(CartEntity cart) {
        List<LinePrice> lines = new ArrayList<>();
        for (CartLineEntity line : cart.getLines()) {
            int quantity = line.getQuantity();
            long unitPriceCents = line.getProduct().getPriceCents();
            long grossCents = unitPriceCents * quantity;
            int percent = discountPercent(quantity);
            long lineDiscount = discountCents(grossCents, percent);
            lines.add(new LinePrice(line.getProduct().getId(), quantity, unitPriceCents,
                    grossCents, percent, lineDiscount, grossCents - lineDiscount,
                    line.getProduct().getVatRatePercent()));
        }
        return lines;
    }

    /** Staggered discount rate by quantity: 5 % from 3, 10 % from 6, 15 % from 12. */
    private static int discountPercent(int quantity) {
        if (quantity >= 12) {
            return 15;
        }
        if (quantity >= 6) {
            return 10;
        }
        if (quantity >= 3) {
            return 5;
        }
        return 0;
    }

    /** Commercial (HALF_UP) rounding of a percentage discount to whole cents. */
    private static long discountCents(long grossCents, int percent) {
        if (percent == 0) {
            return 0;
        }
        return BigDecimal.valueOf(grossCents)
                .multiply(BigDecimal.valueOf(percent))
                .divide(BigDecimal.valueOf(100), 0, RoundingMode.HALF_UP)
                .longValue();
    }
}
