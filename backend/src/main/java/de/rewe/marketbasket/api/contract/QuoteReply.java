package de.rewe.marketbasket.api.contract;

import java.util.List;

/** Outgoing contract of a checkout quote (api layer): per-line detail, contained VAT per rate, totals + minimum. */
public record QuoteReply(
        List<Line> lines,
        List<VatGroup> vatGroups,
        long subtotalCents,
        long discountCents,
        long totalCents,
        long minOrderCents
) {

    /** One priced cart line. {@code payableCents} is the gross line total after discount. */
    public record Line(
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

    /** Contained VAT for one tax rate (the "Steuergruppe" on a receipt). */
    public record VatGroup(int ratePercent, long vatCents) {
    }
}
