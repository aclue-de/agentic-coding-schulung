package de.rewe.marketbasket.core.checkout;

import java.util.List;

/** Priced cart breakdown (core layer): per-line detail plus gross subtotal, discount and net total — all in cents. */
public record Quote(
        List<LinePrice> lines,
        long subtotalCents,
        long discountCents,
        long totalCents
) {
}
