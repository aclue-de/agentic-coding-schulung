---
name: handoff
description: Die laufende Session in ein Übergabe-Dokument verdichten, damit ein frischer Agent nahtlos weiterarbeitet
---

Verdichte die **laufende Konversation** in ein **Übergabe-Dokument** für eine frische Session — damit der
Faden über Kontextgrenzen hinweg nicht abreißt (siehe auch die Kernidee des `/super-orchestrator`-Skills:
Kontextfenster ist Arbeitsspeicher, kein Lagerraum).

**Regeln:**
- Fasse den Stand **knapp** zusammen: Ziel, bisherige Entscheidungen, offene Punkte, nächster Schritt.
- Speichere das Dokument in den **OS-Temp-Ordner** (nicht ins Repo).
- **Dupliziere keine vorhandenen Artefakte** (Specs, ADRs, Issues, Commits, Diffs, `docs/glossar.md`) —
  **verweise per Pfad/URL** darauf. Das hält die Übergabe schlank.
- Ergänze einen Abschnitt „**Empfohlene Skills**" für die nächste Session.
- **Redigiere Secrets/PII** (API-Keys, Passwörter, Kundendaten aus `data/`).
- Nimm **Argumente** entgegen, die den Fokus der nächsten Session vorgeben.

> Inspiriert von Matt Pococks `handoff` (github.com/mattpocock/skills, MIT-Lizenz).
