**User Story:** Als Kunde möchte ich im Warenkorb nachvollziehen, welche Umsatzsteuer in meiner Summe
enthalten ist, damit die Preise gesetzeskonform und transparent ausgewiesen sind.

**Akzeptanzkriterien:**
- Die im Preis enthaltene Umsatzsteuer wird im Warenkorb ausgewiesen („darin enthalten: 7 % … €, 19 % … €").
- Jedes Produkt hat den fachlich korrekten Steuersatz (Lebensmittel i. d. R. 7 %, sonst 19 %).
- Die ausgewiesenen Preise sind Bruttopreise (inkl. MwSt).

**Betroffen:** `backend` (Preis-/Checkout-Code + Produktkatalog: Steuersatz je Produkt), Frontend-Warenkorb, `api/openapi.yaml`.
