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

## Konkret starten: `orchestrate.sh`

Das Muster als lauffähiges Minimalbeispiel liegt in [`orchestrate.sh`](orchestrate.sh): eine Schleife startet
**frische `claude -p`-Sessions**, **bis eine logische Bedingung erfüllt** ist.

```bash
until <BEDINGUNG erfüllt>; do
  claude -p "<Auftrag>" --allowedTools "Read,Grep,Glob,Edit" --permission-mode acceptEdits --max-turns 20
done
```

**Start (aus dem Repo-Root):**

```bash
bash docs/vertiefung/orchestrate.sh write-test   # bis der neue Test existiert & kompiliert
bash docs/vertiefung/orchestrate.sh build        # bis ./gradlew build gruen ist
bash docs/vertiefung/orchestrate.sh debug        # bis der Ziel-Test gruen ist
bash docs/vertiefung/orchestrate.sh verdict      # bis das Agenten-Urteil "done" ist
```

**Zwei Arten, die Bedingung auszudrücken:**

- **Objektiv (empfohlen):** der Exit-Code eines Kommandos. `./gradlew test` liefert `0` ⇢ Bedingung erfüllt.
  ```bash
  cond_debug () { ( cd backend && ./gradlew test --tests '*PriceCalculatorTest*' ); }
  until cond_debug; do claude -p "Behebe den Produktivcode, Tests sind Vertrag." ...; done
  ```
- **Agenten-Urteil (beliebige Logik):** der Agent liefert via `--json-schema` ein Bool, das `jq` prüft:
  ```bash
  out=$(claude -p "Alle Kriterien fuer #2 erfuellt UND Tests gruen UND openapi.yaml konsistent?" \
        --json-schema '{"type":"object","properties":{"done":{"type":"boolean"}},"required":["done"]}' \
        --output-format json --allowedTools "Read,Grep,Glob" --max-turns 8)
  [ "$(printf '%s' "$out" | jq -r '.structured_output.done')" = "true" ]   # ← der logische Ausdruck
  ```

**Guardrails (bewusst):** `MAX_ROUNDS` + `--max-budget-usd` verhindern Endlosläufe/Kosten; der Worker darf nur
`Read/Grep/Glob/Edit` (kein Bash) — er kann die Tests nicht selbst „grün machen" (Least Privilege, D7). **Nie**
`--dangerously-skip-permissions` außerhalb einer Sandbox (D9).

**Mit Skills statt Plain-Prompt:** in `-p` funktionieren Skills, z. B. `claude -p "/super-build …"`. Soll der
Agent selbst Gradle laufen lassen, die Bash-Regel ergänzen (`--allowedTools "…,Bash(./gradlew *)"`) und aus
`backend/` starten (die `.claude/skills/` werden über die Projektwurzel geladen).

## Weiterführend

- Präsentation Spur A: `uebungsprojekt/praesentationen/vertiefung-a-goal-orchestrierung.md`
- Matt Pococks Gegenstück (ausrichten vor bauen): `.claude/skills/grill`, `.claude/skills/handoff`
