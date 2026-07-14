---
name: super-build
description: Ein gemeldetes Issue per TDD beheben (rot → grün → refactor) und den Board-Status aktualisieren
---

Nimm **ein** gemeldetes Issue (Spalte **Bug**) und behebe es **per TDD** — in sauberem, frischem Kontext.

**Ablauf:**
- **Rot:** reproduziere den Bug mit einem fehlschlagenden Test (ein Verhalten pro Test, JUnit 5 + AssertJ).
- **Grün:** minimaler Fix, bis der Test grün ist. Beachte die MarketBasket-Konventionen (Geld = `BigDecimal`,
  Schichten `api → core → data`, kein Durchgreifen, API-first).
- **Refactor:** aufräumen, Tests bleiben grün.
- Verschiebe das Ticket nach **Testing** (Gegenprüfung durch `/super-qa`) bzw. **Done**.
- Melde ein knappes Ergebnis an den `/super-orchestrator`. **Ein Commit pro Fix.**

> Inspiriert von Eric Tech, „Stop Using Claude's /goal Feature" (youtube.com/watch?v=XzlSn1M6WKw).
