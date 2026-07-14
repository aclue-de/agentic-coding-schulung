# Orchestrator-Playbook — QA/Build-Loop

> Ein **Playbook** im Stil des „Stop Using /goal"-Videos: die Orchestrierung **und** die logische
> Abbruchbedingung stehen als **Klartext in dieser Datei**. Ein Orchestrator-Agent liest sie und arbeitet
> sie ab. Der Loop wird **objektiv geerdet** (GitHub-Project-Board + `./gradlew test`) — damit die Bedingung
> nicht „gefühlt", sondern nachprüfbar ist. Für eine **harte** Garantie siehe [`orchestrate.sh`](orchestrate.sh).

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

**STOP**, sobald **beides** gilt — und prüfe es **objektiv**, nicht aus dem Gedächtnis:

- **keine offenen Bugs:** Spalten `Queue` und `Bug` sind leer (`gh project item-list` zeigt 0), **UND**
- **alle Features getestet & grün:** `./gradlew test` läuft grün (Exit 0), nichts mehr in `Queue`.

## Guardrails (bewusst)
- Pro Runde **eine frische Sub-Session**; nur ein **knappes Ergebnis** zurück in deinen Kontext.
- **Sicherheitsnetz:** höchstens ~20 Runden; bei **Stillstand** (2 Runden ohne Board-Fortschritt) anhalten und berichten.
- **Tests sind der Vertrag** — nie abschwächen/deaktivieren. Befolge `AGENTS.md`.

## So führst du dieses Playbook aus

- **Interaktiv:** in einer Claude-Code-Session `/super-orchestrator` tippen (der Skill folgt diesem Playbook).
- **Als Prompt (headless):**
  ```bash
  claude -p "$(cat docs/vertiefung/orchestrator-playbook.md)" \
    --allowedTools "Task,Read,Grep,Glob,Edit,Bash(gh *),Bash(./gradlew *)" \
    --permission-mode acceptEdits \
    --max-turns 200 --max-budget-usd 10.00
  ```
- **Deterministisch (harte Bedingung im Shell-Loop):** `bash docs/vertiefung/orchestrate.sh debug`.

> **Wichtig:** Die Klartext-Bedingung wird vom **Agenten** ausgewertet — flexibel, aber „weich". Genau der
> Fehlermodus von `/goal` ist, dass der Agent sich fälschlich für fertig hält. Deshalb hier die Bedingung
> **an Board + `./gradlew test` geerdet**. Wo du eine *harte* Garantie brauchst, kapsle den Loop in
> `orchestrate.sh` (Bedingung = echter Exit-Code / `--json-schema`-Urteil).
