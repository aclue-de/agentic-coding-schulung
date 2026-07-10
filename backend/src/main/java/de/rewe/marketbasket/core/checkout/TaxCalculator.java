package de.rewe.marketbasket.core.checkout;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.springframework.stereotype.Component;

/**
 * Derives the contained VAT per tax rate from the payable (gross) line totals. Prices are gross, so the
 * VAT is rounded out (HALF_UP) per rate group — not per line (ADR-0004). Groups are ordered by rate.
 */
@Component
public class TaxCalculator {

    /** Contained VAT per rate: sums the payable amounts by rate, then rounds the VAT out per group. */
    public List<VatGroup> vatGroups(List<LinePrice> lines) {
        Map<Integer, Long> payableByRate = new TreeMap<>();
        for (LinePrice line : lines) {
            payableByRate.merge(line.vatRatePercent(), line.payableCents(), Long::sum);
        }
        List<VatGroup> groups = new ArrayList<>();
        payableByRate.forEach((rate, payable) -> groups.add(new VatGroup(rate, includedVat(payable, rate))));
        return groups;
    }

    /** VAT contained in a gross amount: gross * rate / (100 + rate), commercially rounded (HALF_UP). */
    private static long includedVat(long grossCents, int ratePercent) {
        if (ratePercent == 0) {
            return 0;
        }
        return BigDecimal.valueOf(grossCents)
                .multiply(BigDecimal.valueOf(ratePercent))
                .divide(BigDecimal.valueOf(100 + ratePercent), 0, RoundingMode.HALF_UP)
                .longValue();
    }
}
