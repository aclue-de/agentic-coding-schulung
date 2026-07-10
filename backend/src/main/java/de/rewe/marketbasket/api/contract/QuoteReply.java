package de.rewe.marketbasket.api.contract;

import java.util.List;

/** Outgoing contract of a checkout quote (api layer): per-line detail + totals + minimum order value, in cents. */
public record QuoteReply(
        List<Line> lines,
        long subtotalCents,
        long discountCents,
        long totalCents,
        long minOrderCents
) {

    /** One priced cart line. */
    public record Line(
            Long productId,
            int quantity,
            long unitPriceCents,
            long grossCents,
            int discountPercent,
            long discountCents,
            long netCents
    ) {
    }
}
