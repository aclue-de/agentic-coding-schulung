package de.rewe.marketbasket.core.checkout;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import de.rewe.marketbasket.data.entity.ProductEntity;
import de.rewe.marketbasket.data.repository.ProductRepository;
import java.util.Map;
import java.util.Optional;
import org.junit.jupiter.api.Test;

/** Quotes a cart total via the (real) PriceCalculator, with a mocked product repository. */
class CheckoutServiceTest {

    private final ProductRepository productRepository = mock(ProductRepository.class);
    private final CheckoutService checkoutService =
            new CheckoutService(productRepository, new PriceCalculator(), new TaxCalculator(), 1000L);

    @Test
    void quotes_breakdown_with_tier_discount() {
        ProductEntity product = new ProductEntity();
        product.setPriceCents(890);
        product.setVatRatePercent(7);
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        Quote quote = checkoutService.quote(Map.of(1L, 3));

        assertThat(quote.subtotalCents()).isEqualTo(2670); // 890 * 3
        assertThat(quote.discountCents()).isEqualTo(134);   // 5%
        assertThat(quote.totalCents()).isEqualTo(2536);     // 2670 - 134
        assertThat(quote.lines()).singleElement()
                .satisfies(line -> assertThat(line.payableCents()).isEqualTo(2536));
        assertThat(quote.vatGroups()).containsExactly(new VatGroup(7, 166)); // 2536 * 7 / 107
    }

    @Test
    void rejects_unknown_product() {
        when(productRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> checkoutService.quote(Map.of(99L, 1)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void exposes_the_minimum_order_value() {
        assertThat(checkoutService.minimumOrderCents()).isEqualTo(1000);
    }
}
