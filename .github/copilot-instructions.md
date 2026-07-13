# Copilot-Instruktionen — MarketBasket

Diese Datei existiert für den **Harness-Vergleich** (Claude Code ↔ GitHub Copilot). Die verbindlichen
Projektregeln stehen **einmal** in [`AGENTS.md`](../AGENTS.md) (offener Standard) — Copilot liest diese Datei,
Claude Code importiert `AGENTS.md` über `CLAUDE.md`. So gibt es **einen** Regelsatz für alle Werkzeuge.

**Bitte `AGENTS.md` als maßgebliche Quelle lesen.** Kurzfassung der wichtigsten Regeln:

- Backend: Java 21 / Spring Boot 3.3, **ein** Single-Project-Gradle, Schichten `api → core → data` (nur nach unten, kein Durchgreifen).
- Geld: immer `BigDecimal`, kaufmännische Rundung (`HALF_UP`) auf 2 Stellen — **nie `double`**.
- Java: Konstruktor-Injection; Ergebnisobjekte als `record`.
- Tests: JUnit 5 + AssertJ, ein Test = ein Verhalten.
- API-first: neue Endpunkte zuerst in `backend/api/openapi.yaml`.
- Deutsche UI mit **echten Umlauten** (ä/ö/ü/ß); Code + Kommentare Englisch.
- `data/` enthält (synthetische) Kundendaten — **nicht** lesen, **nicht** in den Kontext ziehen.
