**User Story:** Die Produktliste mit Angeboten (`/products?withOffers=true`) lädt bei größeren Katalogen spürbar langsam.

**Akzeptanzkriterien:**
- Ursache analysiert und benannt.
- Antwortzeit im Seed-Datensatz messbar verbessert.
- Ein Regressionstest sichert die Verbesserung ab.

**Betroffen:** `backend` — Produkt-/Katalog-Abfrage im `data`-Layer.
