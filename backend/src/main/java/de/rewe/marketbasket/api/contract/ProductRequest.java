package de.rewe.marketbasket.api.contract;

import java.util.List;

/** Incoming contract for creating/updating a product (api layer). */
public record ProductRequest(
        String name,
        long priceCents,
        String category,
        int vatRatePercent,
        List<String> tags
) implements BaseRequest {
}
