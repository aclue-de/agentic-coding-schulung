package de.rewe.marketbasket.core.catalog;

import java.util.List;

/** Catalog filter criteria (core layer). Every field is optional — {@code null}/empty means "not filtered". */
public record ProductFilter(
        String category,
        List<String> tags,
        Long minPrice,
        Long maxPrice,
        Integer vatRatePercent,
        Boolean onOffer,
        String q
) {
}
