package de.rewe.marketbasket.api.contract;

/** Outgoing contract of a checkout quote: the authoritative total (after discounts), in cents (api layer). */
public record QuoteReply(long totalCents) {
}
