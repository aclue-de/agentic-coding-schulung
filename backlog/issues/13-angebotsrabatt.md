**User Story:** Als Kunde erwarte ich, dass ein ausgewiesenes Angebot („Wochenangebot −15 %") meinen Preis
**tatsächlich reduziert** — nicht nur als Etikett erscheint.

**Akzeptanzkriterien:**
- Hat ein Produkt ein Angebot, senkt der Angebotsrabatt den Preis (nicht nur Anzeige).
- Der reduzierte Preis erscheint im Warenkorb und in der Summe.

**Betroffen:** Backend Preis-/Checkout-Code (`PriceCalculator`), Frontend.
