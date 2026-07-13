package de.rewe.marketbasket.core.checkout;

import static org.assertj.core.api.Assertions.assertThat;

import de.rewe.marketbasket.data.entity.CartEntity;
import de.rewe.marketbasket.data.entity.CartLineEntity;
import de.rewe.marketbasket.data.entity.ProductEntity;
import org.junit.jupiter.api.Test;

/** Characterizes the staggered discount + per-line commercial rounding of the legacy PriceCalculator. */
class PriceCalculatorTest {

    private final PriceCalculator calculator = new PriceCalculator();

    @Test
    void empty_cart_totals_zero() {
        assertThat(calculator.calculateTotalCents(new CartEntity())).isZero();
    }

    @Test
    void no_discount_below_three_units() {
        assertThat(calculator.calculateTotalCents(cartWith(product(199), 2))).isEqualTo(398);
    }

    @Test
    void five_percent_from_three_units_rounded_half_up_per_line() {
        // 890 * 3 = 2670 gross, 5% = 133.5 -> HALF_UP 134 -> 2536
        assertThat(calculator.calculateTotalCents(cartWith(product(890), 3))).isEqualTo(2536);
    }

    @Test
    void ten_percent_from_six_units() {
        assertThat(calculator.calculateTotalCents(cartWith(product(100), 6))).isEqualTo(540);
    }

    @Test
    void fifteen_percent_from_twelve_units() {
        assertThat(calculator.calculateTotalCents(cartWith(product(100), 12))).isEqualTo(1020);
    }

    @Test
    void ten_percent_rounds_half_up_per_line() {
        // 105 * 7 = 735 gross, 10% = 73.5 -> HALF_UP 74 -> 661
        assertThat(calculator.calculateTotalCents(cartWith(product(105), 7))).isEqualTo(661);
    }

    @Test
    void fifteen_percent_rounds_half_up_per_line() {
        // 10 * 13 = 130 gross, 15% = 19.5 -> HALF_UP 20 -> 110
        assertThat(calculator.calculateTotalCents(cartWith(product(10), 13))).isEqualTo(110);
    }

    @Test
    void price_lines_expose_gross_discount_payable_and_vat_rate() {
        ProductEntity p = product(890);
        p.setVatRatePercent(7);

        assertThat(calculator.priceLines(cartWith(p, 3)))
                .singleElement()
                .satisfies(line -> {
                    assertThat(line.grossCents()).isEqualTo(2670);
                    assertThat(line.discountPercent()).isEqualTo(5);
                    assertThat(line.discountCents()).isEqualTo(134);
                    assertThat(line.payableCents()).isEqualTo(2536);
                    assertThat(line.vatRatePercent()).isEqualTo(7);
                });
    }

    @Test
    void rounds_each_line_independently_without_drift() {
        // three lines of (890, qty 3): each 2536 -> 7608, no cumulative rounding drift
        CartEntity cart = new CartEntity();
        for (int i = 0; i < 3; i++) {
            addLine(cart, product(890), 3);
        }
        assertThat(calculator.calculateTotalCents(cart)).isEqualTo(7608);
    }

    private static ProductEntity product(long priceCents) {
        ProductEntity p = new ProductEntity();
        p.setPriceCents(priceCents);
        return p;
    }

    private static CartEntity cartWith(ProductEntity product, int quantity) {
        CartEntity cart = new CartEntity();
        addLine(cart, product, quantity);
        return cart;
    }

    private static void addLine(CartEntity cart, ProductEntity product, int quantity) {
        CartLineEntity line = new CartLineEntity();
        line.setCart(cart);
        line.setProduct(product);
        line.setQuantity(quantity);
        cart.getLines().add(line);
    }
}
