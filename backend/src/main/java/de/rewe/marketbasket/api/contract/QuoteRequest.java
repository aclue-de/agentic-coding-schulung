package de.rewe.marketbasket.api.contract;

import java.util.List;

/** Incoming contract for a checkout quote: the cart lines to price (api layer). */
public record QuoteRequest(List<QuoteItem> items) {

    public record QuoteItem(Long productId, int quantity) {
    }
}
