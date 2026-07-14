#!/usr/bin/env bash
#
# orchestrate.sh — minimaler Orchestrator für MarketBasket (Vertiefung, Branch `extended`).
#
# PRINZIP:
#     until  <LOGISCHER AUSDRUCK ist erfüllt> ; do  <frische `claude -p`-Session>  ; done
#
# Die Abbruchbedingung ist ein ECHTER, prüfbarer Ausdruck — kein "der Agent sagt, er sei fertig":
#     (a) Exit-Code eines Kommandos, z. B. `./gradlew test`  (0 = erfüllt)   → objektiv, empfohlen
#     (b) ein bool'sches Urteil des Agenten via `--json-schema` (`.structured_output.done`)
#         → für beliebig komplexe Logik ("alle Kriterien erfüllt UND Tests grün UND API konsistent")
#
# ROLLENTEILUNG:
#     - Das SKRIPT ist der Prüfer + Loop (führt Gradle aus, hält den Zustand).
#     - Der AGENT ist der Arbeiter: JEDE Runde eine FRISCHE Session mit sauberem Kontext,
#       darf nur lesen/editieren (Least Privilege — er kann die Tests nicht "passend machen").
#
# VORAUSSETZUNGEN:
#     - Claude Code installiert und eingeloggt (oder $ANTHROPIC_API_KEY gesetzt)
#     - aus dem REPO-ROOT ausführen (claude läuft von hier → `.claude/skills/` + AGENTS.md laden)
#     - `--json-schema` braucht Claude Code v2.1.205+ (nur für den `verdict`-Modus)
#
# START:
#     bash docs/vertiefung/orchestrate.sh write-test   # bis der neue Test existiert & kompiliert
#     bash docs/vertiefung/orchestrate.sh build        # bis `./gradlew build` grün ist
#     bash docs/vertiefung/orchestrate.sh debug        # bis der Ziel-Test grün ist
#     bash docs/vertiefung/orchestrate.sh verdict      # bis das Agenten-Urteil "done" ist
#
# Sicherheits-/Kostennetz: MAX_ROUNDS und BUDGET_USD (pro Session) sind überschreibbar:
#     MAX_ROUNDS=6 BUDGET_USD=1.00 bash docs/vertiefung/orchestrate.sh debug

set -uo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"     # Repo-Root
MAX_ROUNDS="${MAX_ROUNDS:-12}"
BUDGET_USD="${BUDGET_USD:-2.00}"
cd "$ROOT"

# ---- eine frische Worker-Session: darf NUR lesen/editieren (kein Bash) ----
worker () {
  claude -p "$1" \
    --allowedTools "Read,Grep,Glob,Edit" \
    --permission-mode acceptEdits \
    --max-turns 20 \
    --max-budget-usd "$BUDGET_USD"
}

# ---- generischer Loop: läuft, BIS die Bedingung (Funktion, Exit 0) erfüllt ist ----
# $1 = Name der Bedingungs-Funktion, $2 = Arbeitsauftrag an den Agenten.
# Die (rote) Ausgabe der Bedingung wird dem Agenten in den Prompt gegeben — er SIEHT den Fehler.
loop_until () {
  local cond_fn="$1" auftrag="$2" round=0 log
  log="$(mktemp)"
  until "$cond_fn" >"$log" 2>&1; do
    round=$((round + 1))
    if [ "$round" -gt "$MAX_ROUNDS" ]; then
      echo "❌ Abbruch: MAX_ROUNDS=$MAX_ROUNDS erreicht, Bedingung unerfüllt."; rm -f "$log"; exit 1
    fi
    echo "── Runde $round: Bedingung noch nicht erfüllt → frische Session ──"
    worker "$auftrag

Aktuelle Ausgabe (gekürzt):
$(tail -40 "$log")"
  done
  echo "✅ Bedingung nach $round Runde(n) erfüllt."; rm -f "$log"
}

# ---- LOGISCHE BEDINGUNGEN (Exit 0 = erfüllt) ----
cond_build ()   { ( cd "$ROOT/backend" && ./gradlew build ); }
cond_debug ()   { ( cd "$ROOT/backend" && ./gradlew test --tests '*PriceCalculatorTest*' ); }
cond_newtest () { ( cd "$ROOT/backend" \
                    && grep -rq "mindestbestellwertGrenzeInklusive" src/test \
                    && ./gradlew compileTestJava ); }

case "${1:-debug}" in

  write-test)
    # „Schreibe einen Test" — Bedingung: der Test existiert UND der Testcode kompiliert.
    loop_until cond_newtest \
"Schreibe einen fehlschlagenden JUnit-5-Test \`mindestbestellwertGrenzeInklusive\` (AssertJ, EIN Verhalten)
für Issue #11: der Mindestbestellwert (1000 Cent) muss INKLUSIVE gelten — genau 10,00 € ist gültig.
Noch KEINE Produktivänderung. Befolge AGENTS.md (Testkonventionen)."
    ;;

  build)
    # „Builde" — Bedingung: ./gradlew build grün.
    loop_until cond_build \
"Der Build ist rot. Finde die Ursache (Kompilierfehler oder fehlschlagender Test) und behebe sie minimal
im PRODUKTIVCODE. Geld = BigDecimal, Schichten api→core→data, kein Durchgreifen. Befolge AGENTS.md."
    ;;

  debug)
    # „Debugge" — Bedingung: der Ziel-Test ist grün.
    loop_until cond_debug \
"Der Test PriceCalculatorTest ist rot. Reproduziere, diagnostiziere und behebe den PRODUKTIVCODE.
Die Tests sind der Vertrag — NICHT ändern/abschwächen. Befolge AGENTS.md. Eine fokussierte Änderung."
    ;;

  verdict)
    # (b) Bedingung = zusammengesetzter logischer Ausdruck:
    #     Tests grün  UND  Agent urteilt (via --json-schema) "done".
    cond_verdict () {
      ( cd "$ROOT/backend" && ./gradlew test ) || return 1    # objektiver Teil
      local out
      out=$(claude -p \
"Sind für Issue #2 ALLE Akzeptanzkriterien erfüllt UND ist backend/api/openapi.yaml konsistent zum
Controller? Lies die relevanten Dateien und urteile." \
        --json-schema '{"type":"object","properties":{"done":{"type":"boolean"},"reason":{"type":"string"}},"required":["done","reason"]}' \
        --output-format json \
        --allowedTools "Read,Grep,Glob" \
        --max-turns 8 --max-budget-usd "$BUDGET_USD")
      echo "Urteil: $(printf '%s' "$out" | jq -r '.structured_output.reason')"
      [ "$(printf '%s' "$out" | jq -r '.structured_output.done')" = "true" ]   # subjektiver Teil
    }
    loop_until cond_verdict \
"Bring Issue #2 (Staffelrabatt-Rundung) einen Schritt weiter: behebe den PRODUKTIVCODE passend zu den
Tests (TDD, Geld = BigDecimal). Befolge AGENTS.md."
    ;;

  *)
    echo "Nutzung: bash docs/vertiefung/orchestrate.sh [write-test|build|debug|verdict]"; exit 2
    ;;
esac
