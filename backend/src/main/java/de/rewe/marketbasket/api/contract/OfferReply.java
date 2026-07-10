package de.rewe.marketbasket.api.contract;

/** Outgoing contract of a product offer (api layer). */
public record OfferReply(
        Long id,
        String description,
        int discountPercent
) implements BaseReply {
}
