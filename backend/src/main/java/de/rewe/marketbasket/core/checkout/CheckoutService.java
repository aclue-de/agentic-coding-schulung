package de.rewe.marketbasket.core.checkout;

import de.rewe.marketbasket.data.entity.CartEntity;
import de.rewe.marketbasket.data.entity.CartLineEntity;
import de.rewe.marketbasket.data.entity.ProductEntity;
import de.rewe.marketbasket.data.repository.ProductRepository;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Prices a cart via the {@link PriceCalculator}. Builds a transient (unsaved) cart from the requested items. */
@Service
public class CheckoutService {

    private final ProductRepository productRepository;
    private final PriceCalculator priceCalculator;
    private final TaxCalculator taxCalculator;
    private final long minimumOrderCents;

    public CheckoutService(ProductRepository productRepository, PriceCalculator priceCalculator,
                           TaxCalculator taxCalculator,
                           @Value("${marketbasket.min-order-cents:1000}") long minimumOrderCents) {
        this.productRepository = productRepository;
        this.priceCalculator = priceCalculator;
        this.taxCalculator = taxCalculator;
        this.minimumOrderCents = minimumOrderCents;
    }

    /** Prices the given cart lines: per-line detail plus gross subtotal, staggered discount and net total. */
    @Transactional(readOnly = true)
    public Quote quote(Map<Long, Integer> quantitiesByProductId) {
        CartEntity cart = buildCart(quantitiesByProductId);
        List<LinePrice> lines = priceCalculator.priceLines(cart);
        long subtotal = lines.stream().mapToLong(LinePrice::grossCents).sum();
        long total = lines.stream().mapToLong(LinePrice::payableCents).sum();
        return new Quote(lines, taxCalculator.vatGroups(lines), subtotal, subtotal - total, total);
    }

    /** Minimum order value (cents); exposed so the client can gate checkout and show how much is missing. */
    public long minimumOrderCents() {
        return minimumOrderCents;
    }

    private CartEntity buildCart(Map<Long, Integer> quantitiesByProductId) {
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
        return cart;
    }
}
