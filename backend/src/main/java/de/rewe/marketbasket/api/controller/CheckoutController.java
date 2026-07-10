package de.rewe.marketbasket.api.controller;

import de.rewe.marketbasket.api.contract.QuoteReply;
import de.rewe.marketbasket.api.contract.QuoteRequest;
import de.rewe.marketbasket.core.checkout.CheckoutService;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Checkout endpoints: prices a cart (total after discounts) without persisting it. */
@RestController
@RequestMapping("/checkout")
public class CheckoutController {

    private final CheckoutService checkoutService;

    public CheckoutController(CheckoutService checkoutService) {
        this.checkoutService = checkoutService;
    }

    @PostMapping("/quote")
    public QuoteReply quote(@RequestBody QuoteRequest request) {
        Map<Long, Integer> quantities = new LinkedHashMap<>();
        for (QuoteRequest.QuoteItem item : request.items()) {
            quantities.merge(item.productId(), item.quantity(), Integer::sum);
        }
        return new QuoteReply(checkoutService.quoteTotalCents(quantities));
    }
}
