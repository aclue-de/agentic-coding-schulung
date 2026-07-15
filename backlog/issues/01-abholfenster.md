**User Story:** Als Kunde möchte ich beim Checkout ein freies Abholfenster wählen und reservieren, damit meine Bestellung zu einem festen Zeitpunkt bereitsteht.

**Akzeptanzkriterien:**
- Verfügbare Slots der nächsten 7 Tage werden mit Restkapazität angezeigt.
- Ein Slot kann reserviert werden; die Kapazität sinkt um 1.
- Ist ein Slot voll, ist er nicht mehr wählbar.
- Eine Reservierung ist einem Warenkorb zugeordnet.

**Betroffen:** `backend` (neue Reservierungslogik), `frontend/src/features/checkout/components/CheckoutPage.tsx`, `backend/api/openapi.yaml` (neue Endpunkte).
