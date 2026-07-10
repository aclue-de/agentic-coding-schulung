package de.rewe.marketbasket.api.contract;

import java.util.List;

/** Outgoing contract of a product (api layer). */
public record ProductReply(
        Long id,
        String name,
        long priceCents,
        String category,
        int vatRatePercent,
        List<String> tags,
        List<OfferReply> offers
) implements BaseReply {
}
