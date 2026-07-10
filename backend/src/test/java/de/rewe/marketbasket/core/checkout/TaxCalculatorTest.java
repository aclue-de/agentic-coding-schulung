package de.rewe.marketbasket.core.checkout;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

/** Rounds the contained VAT out of the payable amounts, per rate group (HALF_UP), ordered by rate. */
class TaxCalculatorTest {

    private final TaxCalculator calculator = new TaxCalculator();

    @Test
    void groups_included_vat_by_rate_ordered() {
        List<VatGroup> groups = calculator.vatGroups(List.of(line(716, 7), line(238, 19)));

        // 716 * 7 / 107 = 46.84 -> 47 ; 238 * 19 / 119 = 38.0 -> 38 ; ordered 7 before 19
        assertThat(groups).containsExactly(new VatGroup(7, 47), new VatGroup(19, 38));
    }

    @Test
    void sums_same_rate_lines_before_rounding() {
        List<VatGroup> groups = calculator.vatGroups(List.of(line(500, 7), line(216, 7)));

        // 716 @ 7% -> 47 (rounded once on the group total, no per-line drift)
        assertThat(groups).containsExactly(new VatGroup(7, 47));
    }

    private static LinePrice line(long payableCents, int vatRatePercent) {
        return new LinePrice(1L, 1, payableCents, payableCents, 0, 0, payableCents, vatRatePercent);
    }
}
