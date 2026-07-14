# Orchestrator-Playbook — QA/Build-Loop

> Ein **Playbook** im Stil des „Stop Using /goal"-Videos: die Orchestrierung **und** die logische
> Abbruchbedingung stehen als **Klartext in dieser einen Markdown-Datei**. Ein Orchestrator-Agent liest sie
> und arbeitet sie ab — **eine** Session, die jede Runde an **frische Sub-Sessions** delegiert (kein
> Shell-Skript nötig). Damit die Bedingung nachprüfbar bleibt (nicht „gefühlt"), ist sie an
> **GitHub-Project-Board + `./gradlew test`** geerdet: der Agent führt diese Checks **jede Runde selbst** aus.

## Deine Rolle
Du bist der **Orchestrator**. Du schreibst selbst keinen Code. Du delegierst jede Aufgabe an eine
**frische Sub-Session** (Task-/Sub-Agent-Tool) und hältst deinen eigenen Kontext schlank.

## Zustand = Quelle der Wahrheit
GitHub-Project-Board, Spalten **Queue · Testing · Done · Bug · Flaky · Skip**.
Lies den Stand **immer frisch** vom Board (`gh project item-list …`), nie aus dem Gesprächsverlauf.

## Der Loop

```
solange  (offene Bugs > 0)  ODER  (nicht alle Features getestet):
    1. /super-qa    → nimm ein Feature aus Queue, teste es;
                      gefundene Bugs als Issues in die Queue legen
    2. /super-build → nimm einen Bug, behebe ihn per TDD (rot → grün → refactor)
    3. Board aktualisieren  →  loop back
```

*(Im Video steht die Bedingung als `while bugs > 0 and features NOT tested`. Sauberer ist die Oder-Form
oben: es gibt Arbeit, solange **entweder** noch Bugs offen sind **oder** noch Features ungetestet.)*

## Abbruchbedingung (muss erfüllt sein, um zu STOPPEN)

**STOP**, sobald **beides** gilt — und prüfe es **objektiv jede Runde**, nicht aus dem Gedächtnis:

- **keine offenen Bugs:** Spalten `Queue` und `Bug` sind leer (`gh project item-list` zeigt 0), **UND**
- **alle Features grün:** `./gradlew test` läuft grün (Exit 0), nichts mehr in `Queue`.

## Guardrails (bewusst)
- Pro Runde **eine frische Sub-Session**; nur ein **knappes Ergebnis** zurück in deinen Kontext.
- **Sicherheitsnetz:** höchstens ~20 Runden; bei **Stillstand** (2 Runden ohne Board-Fortschritt) anhalten und berichten.
- **Tests sind der Vertrag** — nie abschwächen/deaktivieren (im Training per Hook schreibgeschützt, D5). Befolge `AGENTS.md`.

## So führst du dieses Playbook aus

- **Interaktiv:** in einer Claude-Code-Session `/super-orchestrator` tippen (der Skill folgt diesem Playbook).
- **Headless (ganze Datei als Prompt):**
  ```bash
  claude -p "$(cat docs/vertiefung/orchestrator-playbook.md)" \
    --allowedTools "Task,Read,Grep,Glob,Edit,Bash(gh *),Bash(./gradlew *)" \
    --permission-mode acceptEdits \
    --max-turns 200 --max-budget-usd 10.00
  ```
- **Einzelne Aufgabe** (Test schreiben / builden / debuggen): die Bedingung direkt in den Prompt schreiben,
  der Agent prüft sie selbst per `./gradlew`:
  ```bash
  claude -p "Behebe den Produktivcode, BIS ./gradlew test --tests '*PriceCalculatorTest*' grün ist.
             Führe die Tests nach jeder Änderung aus; stopp erst bei grün. Tests sind der Vertrag." \
    --allowedTools "Read,Grep,Glob,Edit,Bash(./gradlew *)" --permission-mode acceptEdits --max-turns 40
  ```

> **Zuverlässigkeit:** Die Klartext-Bedingung wird vom **Agenten** ausgewertet — genau der Fehlermodus von
> `/goal` ist, dass er sich fälschlich für fertig hält. Deshalb hier die Bedingung an **Board + `./gradlew test`**
> gebunden **und** die Anweisung, diese Checks **jede Runde auszuführen**. Tests schreibgeschützt halten (Hook),
> `--max-turns`/`--max-budget-usd` als Deckel, **nie** `--dangerously-skip-permissions` außerhalb einer Sandbox.
