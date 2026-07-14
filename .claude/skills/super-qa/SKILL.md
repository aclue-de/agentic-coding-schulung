---
name: super-qa
description: Ein Feature testen, Bugs finden und als Unteraufgaben in die Queue legen (findet, fixt nicht)
---

Teste **ein** Feature/Ticket und **erzeuge Arbeit**: gefundene Bugs werden zu neuen Queue-Einträgen. So füllt
sich die Queue im Betrieb selbst — der Loop erzeugt seine eigene Arbeit.

**Ablauf:**
- Wähle **ein** Feature/Ticket aus dem Board (Spalte **Queue**).
- Prüfe gegen die Akzeptanzkriterien: `./gradlew test`, Endpunkte ausüben, Grenzfälle, Contract (`openapi.yaml`).
- Für **jeden** gefundenen Bug: lege einen **Queue-Eintrag** an (`gh issue`/Project) mit knapper Repro.
- Verschiebe geprüfte Features nach **Testing/Done**, defekte Fälle nach **Bug**.
- **Nur finden, nicht fixen.** Melde ein knappes Ergebnis an den `/super-orchestrator`.

> Inspiriert von Eric Tech, „Stop Using Claude's /goal Feature" (youtube.com/watch?v=XzlSn1M6WKw).
