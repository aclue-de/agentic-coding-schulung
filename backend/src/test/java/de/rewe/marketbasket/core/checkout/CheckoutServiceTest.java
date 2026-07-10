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
    private final CheckoutService checkoutService = new CheckoutService(productRepository, new PriceCalculator());

    @Test
    void quotes_total_with_tier_discount() {
        ProductEntity product = new ProductEntity();
        product.setPriceCents(890);
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        long total = checkoutService.quoteTotalCents(Map.of(1L, 3));

        assertThat(total).isEqualTo(2536); // 890*3 = 2670, 5% = 134 -> 2536
    }

    @Test
    void rejects_unknown_product() {
        when(productRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> checkoutService.quoteTotalCents(Map.of(99L, 1)))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
