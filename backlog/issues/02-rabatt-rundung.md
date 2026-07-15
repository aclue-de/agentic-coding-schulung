**User Story:** Als Kunde erwarte ich, dass Staffelrabatte pro Position korrekt gerundet werden. Aktuell weicht die Summe bei mehreren Positionen um Cent-Beträge ab.

**Akzeptanzkriterien:**
- Rabatt wird pro `CartLine` berechnet und auf 2 Nachkommastellen kaufmännisch (`RoundingMode.HALF_UP`) gerundet.
- Bei 3 Positionen mit je 1,335 € Rabatt ergibt sich die dokumentierte Erwartung (kein Rundungsdrift über die Summe).

**Betroffen:** `backend` — `PriceCalculator.java`.
