package de.rewe.marketbasket.api.contract;

/** Outgoing contract of a checkout quote (api layer): price breakdown + minimum order value, in cents. */
public record QuoteReply(long subtotalCents, long discountCents, long totalCents, long minOrderCents) {
}
