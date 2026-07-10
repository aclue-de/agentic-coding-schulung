package de.rewe.marketbasket.api.contract;

import java.util.List;

/** Incoming catalog filter (api layer), bound from query parameters. Every field is optional. */
public record ProductFilterRequest(
        String category,
        List<String> tags,
        Long minPrice,
        Long maxPrice,
        Integer vatRatePercent,
        Boolean onOffer,
        String q
) {
}
