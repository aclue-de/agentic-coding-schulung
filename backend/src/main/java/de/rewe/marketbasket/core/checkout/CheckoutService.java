package de.rewe.marketbasket.core.checkout;

import de.rewe.marketbasket.data.entity.CartEntity;
import de.rewe.marketbasket.data.entity.CartLineEntity;
import de.rewe.marketbasket.data.entity.ProductEntity;
import de.rewe.marketbasket.data.repository.ProductRepository;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Prices a cart via the {@link PriceCalculator}. Builds a transient (unsaved) cart from the requested items. */
@Service
public class CheckoutService {

    private final ProductRepository productRepository;
    private final PriceCalculator priceCalculator;

    public CheckoutService(ProductRepository productRepository, PriceCalculator priceCalculator) {
        this.productRepository = productRepository;
        this.priceCalculator = priceCalculator;
    }

    @Transactional(readOnly = true)
    public long quoteTotalCents(Map<Long, Integer> quantitiesByProductId) {
        CartEntity cart = new CartEntity();
        quantitiesByProductId.forEach((productId, quantity) -> {
            ProductEntity product = productRepository.findById(productId)
                    .orElseThrow(() -> new IllegalArgumentException("Unknown product: " + productId));
            CartLineEntity line = new CartLineEntity();
            line.setCart(cart);
            line.setProduct(product);
            line.setQuantity(quantity);
            cart.getLines().add(line);
        });
        return priceCalculator.calculateTotalCents(cart);
    }
}
