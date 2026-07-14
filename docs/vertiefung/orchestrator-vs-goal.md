# Vertiefung: `/goal` vs. Orchestrator + frische Sub-Sessions

> Eine durchgespielte Gegenüberstellung an MarketBasket. Ziel: **erleben**, warum ein langer Autopilot-Lauf
> („`/goal`") an Genauigkeit verliert und wie ein **Orchestrator mit frischen Sub-Sessions** das umgeht.
> Grundlage: Eric Tech, „Stop Using Claude's /goal Feature" (youtube.com/watch?v=XzlSn1M6WKw). Die zugehörigen
> Skills liegen in `.claude/skills/super-orchestrator`, `super-qa`, `super-build`.

## Das Problem in einem Satz

> „Je länger dieselbe Konversation im selben Kontextfenster läuft, desto niedriger die Genauigkeit."

Ein `/goal`-Lauf hängt **alles** (Plan, jede Ausführung, jede Bewertung) in **ein wachsendes** Kontextfenster.
Ab der „Context Wall" steigen Halluzinationen und der Agent hält Aufgaben fälschlich für erledigt. Genau das
zeigt im Training auch die **`bloated`-CLAUDE.md-Demo**: mehr Kontext ≠ besser.

## Setup (einmalig)

1. Repo als GitHub-Repo pushen (siehe `uebungsprojekt/07-bau-checkliste.md`, Phase 7).
2. Ein **GitHub-Project-Board** anlegen mit den Spalten:
   **Queue · Testing · Done · Bug · Flaky · Skip**.
3. Die 14 Trainings-Issues als **Startbestand** in die Spalte **Queue** legen (`gh project item-add …`).
   Wichtig: Das ist nur der Anfangsbestand — `/super-qa` füllt die Queue im Betrieb selbst weiter auf.

Das Board **ist** das Gedächtnis: jede frische Session liest den Stand von dort, nicht aus dem Chatverlauf.

---

## Weg A — `/goal` (langer Autopilot, eine Session)

```
Eine Session:  plan  →  execute  →  evaluate  →  execute  →  evaluate  →  …   (bis Ziel erreicht)
Kontext:       [▁▁]     [▂▂▂]        [▃▃▃▃]       [▅▅▅▅▅]      [▇▇▇▇▇▇▇]   ← wächst monoton
```

- **Ablauf:** eine Session bekommt „arbeite alle offenen Issues ab" und läuft in einer Schleife.
- **Beobachten:** Kontext-Anzeige steigt kontinuierlich; ab einem Punkt widerspricht sich der Agent, „vergisst"
  frühere Entscheidungen oder erklärt einen noch roten Test für grün.
- **Symptom im Repo:** Fixes, die frühere Fixes zurückdrehen; ein Commit „done", obwohl `./gradlew test` rot ist.

## Weg B — Orchestrator + frische Sub-Sessions

```
                       ┌──────────────────────────────┐
                       │  GitHub-Project-Board (State) │
                       │  Queue·Testing·Done·Bug·Flaky │
                       └───────▲───────────────┬───────┘
                       liest   │               │  schreibt Status
                               │               ▼
                        ┌──────┴───────────────────────┐
                        │      /super-orchestrator      │  ← schlanker Kontext
                        └───┬───────────────────────┬───┘
             delegiert je   │                       │   delegiert je
             Ticket         ▼                       ▼   Bug
                    ┌───────────────┐        ┌───────────────┐
                    │  /super-qa    │        │  /super-build │   ← je FRISCHE Session,
                    │  (findet)     │        │  (fixt, TDD)  │      sauberer Kontext
                    └──────┬────────┘        └──────┬────────┘
                           │ neue Bugs → Queue      │ knappes Ergebnis
                           └────────────► Board ◄───┘
```

- **Ablauf:** `/super-orchestrator` liest das Board (breadth-first) und delegiert **jede** Aufgabe an eine
  **frische Sub-Session** — technisch das Task-/Sub-Agent-Tool von Claude Code oder eine headless-Session
  (`claude -p "…"`).
  - `/super-qa` testet ein Feature, legt gefundene Bugs in die **Queue**.
  - `/super-build` fixt ein Bug-Ticket **per TDD** und meldet ein knappes Ergebnis.
- Der Orchestrator **aktualisiert das Board** und bleibt selbst **unter seinem Kontextlimit**.
- **Abbruch:** wenn `/super-qa` nichts Neues mehr findet (**„keine Bugs mehr"**). Der Loop ist selbstterminierend.

---

## Gegenüberstellung

| Aspekt | Weg A — `/goal` | Weg B — Orchestrator |
|---|---|---|
| Kontext pro Aufgabe | wächst monoton (Context Wall) | jede Session frisch & schlank |
| Zustand/Gedächtnis | im Chatverlauf (flüchtig) | GitHub-Project-Board (persistent, sichtbar) |
| Genauigkeit über Zeit | sinkt | bleibt stabil |
| „Fertig"-Signal | Agent behauptet es | Board + grüne Tests belegen es |
| Nachvollziehbarkeit | eine lange Blackbox | Ticket-Historie pro Aufgabe |
| Overhead | gering (aber unzuverlässig) | Setup-Aufwand, dafür robust |
| Gut für | kleine, klar umrissene Aufgabe | breite/lange Arbeit (viele Features/Bugs) |

## Am MarketBasket-Repo ausprobieren

MarketBasket bringt die **Voraussetzungen** für Weg B bereits mit:
- **verlässliche automatisierte Checks** (`./gradlew test`, ArchUnit, OpenAPI-Contract-Test) → `/super-qa`
  kann Bugs objektiv finden;
- **TDD-Konventionen** (JUnit 5 + AssertJ) → `/super-build` hat einen klaren Rot-Grün-Refactor-Rahmen;
- **saubere Issues** → Startbestand der Queue.

Konkreter Einstieg: Board anlegen, Issue **#2 (Rundung)** und **#5 (N+1)** in die Queue, `/super-orchestrator`
starten und den beiden Wegen beim Abarbeiten zusehen — Weg A einmal „am Stück", Weg B über frische Sessions.

## Konkret starten: das Playbook

Das ganze Muster steckt in **einer Markdown-Datei** — [`orchestrator-playbook.md`](orchestrator-playbook.md).
Kein Shell-Skript nötig: der Orchestrator läuft in **einer** Session und delegiert jede Runde an eine
**frische Sub-Session** (Task-Tool). Die logische Bedingung steht als Klartext im Playbook und wird vom
Agenten geprüft — **objektiv geerdet** am Board (`gh`) und an `./gradlew test`.

**Ausführen — drei Wege:**

- **Interaktiv:** in einer Claude-Code-Session `/super-orchestrator` tippen.
- **Headless (ganzes Playbook als Prompt):**
  ```bash
  claude -p "$(cat docs/vertiefung/orchestrator-playbook.md)" \
    --allowedTools "Task,Read,Grep,Glob,Edit,Bash(gh *),Bash(./gradlew *)" \
    --permission-mode acceptEdits --max-turns 200 --max-budget-usd 10.00
  ```
- **Einzelne Aufgabe** (Test schreiben / builden / debuggen) — die Bedingung direkt in den Prompt, der Agent
  prüft sie selbst per `./gradlew`:
  ```bash
  claude -p "Behebe den Produktivcode, BIS ./gradlew test --tests '*PriceCalculatorTest*' grün ist.
             Führe die Tests nach jeder Änderung aus; stopp erst bei grün. Tests sind der Vertrag." \
    --allowedTools "Read,Grep,Glob,Edit,Bash(./gradlew *)" --permission-mode acceptEdits --max-turns 40
  ```

**Warum das reicht (statt Shell-Loop):** die Bedingung ist an **echte Checks** gebunden (Board leer + Tests
grün), die der Agent **jede Runde selbst ausführt** — nicht an sein „Gefühl". Guardrails: Tests
schreibgeschützt (Hook, D5), `--max-turns`/`--max-budget-usd` als Deckel, **nie**
`--dangerously-skip-permissions` außerhalb einer Sandbox (D9).

## Weiterführend

- Präsentation Spur A: `uebungsprojekt/praesentationen/vertiefung-a-goal-orchestrierung.md`
- Matt Pococks Gegenstück (ausrichten vor bauen): `.claude/skills/grill`, `.claude/skills/handoff`
