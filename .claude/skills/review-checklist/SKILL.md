---
name: review-checklist
description: Team-Review-Checkliste auf den Diff anwenden — SELBST BAUEN (Übung D6)
---

> **TODO — Übung D6 („Bau deinen eigenen Team-Skill"):** Diesen Skill selbst ausarbeiten.

Ziel: die MarketBasket-Team-Review-Checkliste auf den **aktuellen Diff** anwenden (nur **melden**, nichts
ändern). Prüfpunkte:

- **Korrektheit** (tut der Code, was das Ticket verlangt?).
- **Schichten** `api → core → data` (kein Durchgreifen).
- **Sicherheit:** SQL-Injection, hartkodierte Secrets, Prompt-Injection, Datenabfluss.
- **Testqualität:** ein Verhalten pro Test, Grenzfälle abgedeckt.
- **API-Contract:** `openapi.yaml` aktuell (kein Drift)?
- **Konventionen** (siehe `conventions`-Skill).

Vorbild: `adr`/`spec`. Die **Referenzfassung liegt auf `solution`** (Basis für den `/improve`-artigen Skill).
