---
name: conventions
description: MarketBasket-Code-Konventionen prüfen und anwenden — SELBST BAUEN (Übung D6)
---

> **TODO — Übung D6 („Bau deinen eigenen Team-Skill"):** Diesen Skill selbst ausarbeiten.

Ziel: geänderten Code gegen die MarketBasket-Konventionen prüfen und **max. 3** konkrete Verbesserungen
mit Begründung vorschlagen — **nichts ungefragt ändern**. Kodifiziere die Regeln aus `AGENTS.md`:

- **Geld:** immer `BigDecimal`, kaufmännische Rundung (`HALF_UP`), nie `double`.
- **Java:** Konstruktor-Injection; Ergebnisobjekte als `record`.
- **Tests:** JUnit 5 + AssertJ; ein Test beschreibt genau ein Verhalten.
- **API-first:** neue Endpunkte zuerst in `api/openapi.yaml`.
- **Sprache:** Code + Kommentare Englisch; UI Deutsch mit echten Umlauten.

Vorbild: der bereits ausgearbeitete `adr`-/`spec`-Skill. Die **Referenzfassung liegt auf `solution`**.
