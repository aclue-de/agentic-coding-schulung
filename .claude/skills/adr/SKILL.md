---
name: adr
description: Aus dem bisherigen Kontext ein MADR-ADR (Status proposed) entwerfen — empfiehlt, entscheidet nicht
---

Entwirf aus der laufenden Diskussion ein Architecture Decision Record im **MADR-Format (v4)** unter
`docs/adr/`, Status `proposed`. Lies zuerst `docs/adr/README.md` (Prozess) und ein bestehendes ADR als Vorlage.

- Struktur: Kontext & Problemstellung · Entscheidungstreiber · betrachtete Optionen · Entscheidung ·
  Konsequenzen (gut/schlecht) · Pro/Contra der Optionen.
- Lege die Optionen **nebeneinander** dar und **empfiehl** eine mit Begründung — triff die Entscheidung
  **nicht selbst**; das Team entscheidet im Pull Request (RFC).
- Dateiname `NNNN-kurz-titel.md` mit der nächsten freien Nummer. Prosa Deutsch.
- Ändere keinen Anwendungscode — ein ADR-PR berührt nur `docs/adr/`.
