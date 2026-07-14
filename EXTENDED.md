# `extended` — Vertiefungs-Branch (optional)

Dieser Branch ist ein **optionaler Showcase für Fortgeschrittene**. Er zeigt zwei praxisnahe „vertiefende
Herangehensweisen" aus der Community — für ein erfahrenes Dev-Team samt Requirements Engineer.

> **Wichtig zur Einordnung:** `extended` gehört **nicht** zur Übungs-Achse `bare` / `ready` / `bloated`
> (die sich nur in der Agenten-Ausstattung unterscheiden). Er ist ein **eigener Zweig auf Basis von
> `solution`** — die vollständige, korrekte Referenz **plus** die Vertiefungs-Skills und eine Demo.

## Was hier zusätzlich drin ist

**Skills nach Eric Tech** (Orchestrierung, Kontext klein halten durch Isolation):
- `.claude/skills/super-orchestrator` — steuert breite/lange Arbeit über frische Sub-Sessions; State im
  GitHub-Project-Board statt im Kontextfenster.
- `.claude/skills/super-qa` — testet ein Feature, legt gefundene Bugs in die Queue (findet, fixt nicht).
- `.claude/skills/super-build` — behebt ein Issue per TDD (rot → grün → refactor).

**Skills nach Matt Pocock** (ausrichten vor bauen, Wissen in Artefakten):
- `.claude/skills/grill` — gnadenloses Interview, das Domänenbegriffe (`docs/glossar.md`) + ADRs festhält.
- `.claude/skills/handoff` — verdichtet die Session in ein Übergabe-Dokument für einen frischen Agenten.

**Begleitende Artefakte:**
- `docs/glossar.md` — ubiquitäre Sprache (DDD), gepflegt vom `/grill`-Skill.
- `docs/vertiefung/orchestrator-vs-goal.md` — durchgespielte Gegenüberstellung `/goal` vs. Orchestrator.

## Einsatz im Training

- Als **Vertiefungs-/Ausblick-Modul** oder zum Selbststudium nach dem Kerntag.
- Die beiden Präsentationen dazu liegen im Trainer-Material:
  `uebungsprojekt/praesentationen/vertiefung-a-goal-orchestrierung.md` (Eric Tech) und
  `uebungsprojekt/praesentationen/vertiefung-b-pocock-skills.md` (Matt Pocock).
- Gemeinsames Prinzip beider Spuren: **das Kontextfenster ist Arbeitsspeicher, kein Lagerraum** — genau die
  Lektion der `bloated`-CLAUDE.md-Demo.

## Lizenz / Attribution

Die Matt-Pocock-Skills sind **an MarketBasket angepasst** und von `github.com/mattpocock/skills` (**MIT**)
inspiriert; die Eric-Tech-Skills sind aus dem Video-Konzept nachgebaut. Quellen sind in jeder `SKILL.md`
genannt.
