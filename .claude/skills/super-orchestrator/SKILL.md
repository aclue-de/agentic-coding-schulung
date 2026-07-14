---
name: super-orchestrator
description: Breite/lange Arbeit über frische Sub-Sessions steuern; Zustand im GitHub-Project-Board, nicht im Kontextfenster
---

Steuere **breite oder lange** Arbeit (viele Features/Bugs), ohne das eigene Kontextfenster volllaufen zu
lassen. Kernidee: **delegieren statt füllen** — jede Aufgabe läuft in einer **frischen, sauberen Session**.

**Ablauf:**
- Lies den Zustand aus dem **GitHub-Project-Board** (via `gh`-CLI), **nicht** aus dem Chatverlauf.
  Spalten: **Queue · Testing · Done · Bug · Flaky · Skip**.
- Arbeite **breadth-first**: Features Ebene für Ebene, nicht in die Tiefe eines einzelnen.
- Delegiere jede Aufgabe an eine **frische Sub-Session** — technisch z. B. das Task-/Sub-Agent-Tool von
  Claude Code oder eine headless-Session (`claude -p "…"`). Sammle nur ein **knappes Ergebnis** ein.
- Wechsle zwischen `/super-qa` (findet Bugs → füllt die Queue) und `/super-build` (fixt per TDD).
- **Aktualisiere das Board** nach jeder Aufgabe. Halte den **eigenen Kontext schlank** (bei Bedarf `/handoff`).
- Abbruch, wenn die Bedingung greift (z. B. **„keine Bugs mehr in der Queue"**).

**Loop + Abbruchbedingung** als Klartext-Playbook: [`docs/vertiefung/orchestrator-playbook.md`](../../../docs/vertiefung/orchestrator-playbook.md).
Der ausführliche Vergleich zu `/goal` steht in [`docs/vertiefung/orchestrator-vs-goal.md`](../../../docs/vertiefung/orchestrator-vs-goal.md).

> Inspiriert von Eric Tech, „Stop Using Claude's /goal Feature" (youtube.com/watch?v=XzlSn1M6WKw).
