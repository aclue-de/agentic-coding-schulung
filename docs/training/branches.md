# Branches — was liegt wo und wozu

> Dieses Repo hat **sechs Branches**. Sie sind kein Wildwuchs, sondern eine Versuchsanordnung:
> derselbe App-Code in unterschiedlicher „Agenten-Ausstattung", plus eine Referenzlösung.
> Diese Seite sagt, was faktisch auf jedem Branch liegt und wann er im Training benutzt wird.
> Alle Aussagen sind gegen `git diff --name-only` geprüft, nicht geschätzt.

## Auf einen Blick

| Branch | Basis | Unterschied zur Basis | Rolle |
|---|---|---|---|
| `main` | — (Wurzel) | — | Vollständige, lauffähige App **ohne** Agenten-Ausstattung. Trägt die präparierte Git-Historie. |
| `bare` | `main` | **nichts** (baumidentisch) | Worst-Case-Seite des A/B-Vergleichs: nackter Agent. |
| `ready` | `main` | **nur** Agenten-Ausstattung (`.claude/`, `AGENTS.md`, `CLAUDE.md`, Workflows) | Best-Case-Seite **und Default-Branch**. |
| `bloated` | `ready` | **nur** `CLAUDE.md` (aufgebläht auf ~2000 Zeilen) | Gegenbeweis „mehr Kontext ≠ besser". |
| `solution` | `ready` | Lösungen für alle 14 Issues (106 Dateien) | Referenz / Golden Model. **Spoiler-geschützt.** |
| `extended` | `solution` | **nur** 5 Skills + 4 Doku-Dateien | Optionaler Ausblick: Orchestrierung & Kontext-Disziplin. |

**Default-Branch ist `ready`** — nicht `main`. Das ist Absicht: GitHub zieht Issue-/Kommentar-Events und
`@claude`-Workflows vom Default-Branch, also von dem Branch, der die Agenten-Ausstattung hat.

## Die A/B-Achse: `bare` ↔ `ready` ↔ `bloated`

Das ist das didaktische Herzstück. Alle drei haben **exakt denselben App-Code** — der einzige
Unterschied ist, was der Agent an Führung mitbekommt:

```
        main  ────────────────┐  (App-Code, gepflanzte Bugs, präparierte Historie)
          │                   │
   +Ausstattung          =Kopie, bit-identisch
          │                   │
        ready               bare        ← gleicher Code, EINMAL mit, EINMAL ohne Ausstattung
          │
   CLAUDE.md aufblähen
          │
       bloated                            ← gleiche Ausstattung, nur die CLAUDE.md ist Müll
```

- **`bare`** ist byte-identisch mit `main` (`git diff main bare` ist leer, gleiche Tree-Hashes). Nur die
  Commit-SHA unterscheidet sich. Der Agent arbeitet hier **ohne** `.claude/`, ohne `AGENTS.md`, ohne Hooks.
- **`ready`** = `main` + genau 15 hinzugefügte Dateien, **alle** neu, **keine** Änderung am App-Code:
  3 Subagents, 2 Hooks, `settings.json`, 4 Skills, `copilot-instructions.md`, `claude.yml`,
  `claude-review.yml`, `AGENTS.md`, `CLAUDE.md`.
- **`bloated`** = `ready`, aber `CLAUDE.md` ist von ~600 Byte auf ~160 KB aufgebläht. Die korrekte
  Information steht drin, aber in „Abschnitt 22" vergraben — korrekt, aber unauffindbar. Alle anderen
  Ausstattungsdateien sind byte-identisch zu `ready`.

**Im Training (Block 3, Hands-on I):** Die eine Hälfte der Paare arbeitet an Issue #1 auf `bare`, die
andere auf `ready`. Nach 25 Minuten Scoreboard-Vergleich, dann Seitenwechsel. `bloated` zeigt der Trainer
kurz selbst (Block 1): dieselbe Aufgabe, mehr Kontext, schlechteres Ergebnis, höhere Kosten.

> **Falle beim A/B-Lauf:** GitHub schlägt beim PR immer den Default-Branch `ready` als Basis vor. Die
> `bare`-Paare **müssen die PR-Basis manuell auf `bare` umstellen**, sonst vergleicht der PR gegen den
> falschen Branch.

## `main` — die Wurzel mit der präparierten Historie

`main` ist die vollständige, grüne App, von der alle anderen Branches abzweigen. Sie trägt bewusst **keine**
Agenten-Ausstattung und **keine** `claude.yml`. Ihr Wert liegt in der **Git-Historie**: In den Commits von
`PriceCalculator.java` stecken drei Lügen (siehe [uebungen.md](uebungen.md), #2 und #11) — ein `fix:`, der
einen Bug einbaut, und ein `style:`, der still das Verhalten ändert. Das ist das Material für die
Git-Archäologie (Block 2, M3).

## `solution` — die Referenzlösung (spoiler-geschützt)

`solution` löst alle 14 Issues und ist das Nachschlagewerk des Trainers („so sieht fertig aus"). **Nicht
während der Übung an die Teilnehmer geben** — erst nach der jeweiligen Aufgabe freigeben.

> **Wichtig — `solution` ist NICHT rein additiv.** Die Kurzformel „`ready` + Lösungen" stimmt nur mit
> einer Einschränkung: `git diff --name-status ready solution` zeigt 106 Dateien — überwiegend neue
> Implementierungen, Tests und Docs, aber auch **4 gelöschte** Scaffold-Stubs (u. a. der Flaky-Test
> `SlotReservationTest` und die `CheckoutPage`-Platzhalter) und **mehrere geänderte** Bestandsdateien
> (bestehende Contracts, `ProductController`/-Mapper, `App.tsx`, `index.css`, zwei Skills). Wer `solution`
> als reine Ergänzung liest, übersieht diese Löschungen und Umbauten.

## `extended` — der Ausblick

`extended` = `solution` + genau 9 Dateien, **alle neu**, **kein** App-Code-Umbau: die fünf Vertiefungs-Skills
(`grill`, `handoff`, `super-orchestrator`, `super-qa`, `super-build`), dazu `EXTENDED.md`, `docs/glossar.md`
und die beiden `docs/vertiefung/`-Texte zum Orchestrator. Der Branch gehört **bewusst nicht** zur
A/B-Achse — er ist der optionale Fortgeschrittenen-Showcase (Block 6, Ausblick Orchestrierung).

## Warum das als Branches und nicht als Ordner?

Weil der Vergleich nur trägt, wenn der Agent **denselben Code** sieht und sich **nur die Ausstattung**
ändert. Ein Ordner-Split würde den Kontext des Agenten verwässern; ein Branch-Wechsel tauscht die
Ausstattung sauber aus, ohne eine Zeile App-Code anzufassen. Genau diese Invariante — „gleicher Code,
andere Ausstattung" — ist die Aussage des Tages.
