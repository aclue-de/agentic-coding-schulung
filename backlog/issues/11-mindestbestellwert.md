**User Story:** Als Betreiber möchte ich für Click & Collect einen Mindestbestellwert von 10,00 € durchsetzen, damit sich die Kommissionierung und Bereitstellung einer Abholung wirtschaftlich lohnt.

**Akzeptanzkriterien:**
- Eine Click-&-Collect-Abholung ist erst ab einem Mindestbestellwert von 10,00 € möglich.
- Der Grenzwert ist **inklusiv**: Bei **genau** 10,00 € (1000 Cent) ist die Bestellung erlaubt.
- **Unter** 10,00 € wird die Bestellung mit einer klaren Meldung abgelehnt.
- Die Warenkorbsumme ist die Summe der `priceCents` (Brutto, Cent-genau, `long`/`BigDecimal` — nie `Float`).

**Betroffen:** `backend` — Checkout-/Preis-Code (Legacy-Insel, nahe `PriceCalculator`).
