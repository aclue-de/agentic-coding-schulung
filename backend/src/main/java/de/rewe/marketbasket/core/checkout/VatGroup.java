package de.rewe.marketbasket.core.checkout;

/** VAT contained in the payable amount for one tax rate (core layer): the "Steuergruppe" on a receipt. */
public record VatGroup(int ratePercent, long vatCents) {
}
