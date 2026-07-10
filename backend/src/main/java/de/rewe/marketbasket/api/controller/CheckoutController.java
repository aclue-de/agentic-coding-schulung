package de.rewe.marketbasket.api.controller;

import de.rewe.marketbasket.api.contract.QuoteReply;
import de.rewe.marketbasket.api.contract.QuoteRequest;
import de.rewe.marketbasket.core.checkout.CheckoutService;
import de.rewe.marketbasket.core.checkout.Quote;
import java.util.LinkedHashMap;
import java.util.List;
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
        Quote quote = checkoutService.quote(quantities);
        List<QuoteReply.Line> lines = quote.lines().stream()
                .map(line -> new QuoteReply.Line(line.productId(), line.quantity(), line.unitPriceCents(),
                        line.grossCents(), line.discountPercent(), line.discountCents(), line.payableCents(),
                        line.vatRatePercent()))
                .toList();
        List<QuoteReply.VatGroup> vatGroups = quote.vatGroups().stream()
                .map(group -> new QuoteReply.VatGroup(group.ratePercent(), group.vatCents()))
                .toList();
        return new QuoteReply(lines, vatGroups, quote.subtotalCents(), quote.discountCents(), quote.totalCents(),
                checkoutService.minimumOrderCents());
    }
}
