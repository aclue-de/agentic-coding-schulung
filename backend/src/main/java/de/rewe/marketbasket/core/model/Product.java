package de.rewe.marketbasket.core.model;

import java.util.List;

/** Product domain model (core layer). Money as minor units (cents), never as a floating-point number. */
public record Product(
        Long id,
        String name,
        long priceCents,
        String category,
        int vatRatePercent,
        List<String> tags,
        List<Offer> offers
) implements BaseModel {
}
