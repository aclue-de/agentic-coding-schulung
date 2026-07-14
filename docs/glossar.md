# Glossar — ubiquitäre Sprache (MarketBasket)

> Kanonische Domänenbegriffe. Der [`/grill`](../.claude/skills/grill/SKILL.md)-Skill pflegt dieses Glossar
> **inline** während der Klärung, damit Mensch und Agent dieselbe Sprache sprechen (DDD). Neue Begriffe:
> kurz, eindeutig, klar abgegrenzt. So gleicht der Agent neuen Code gegen bestehende Begriffe ab und fängt
> **Terminologie-Drift** früh ab.

| Begriff | Definition | Nicht zu verwechseln mit |
|---|---|---|
| **Produkt** | Ein im Katalog geführter Artikel mit Preis (`priceCents`) und Steuersatz. | *Angebot* — der befristete Rabatt darauf. |
| **Angebot** | Ein befristeter Rabatt, der einem Produkt zugeordnet ist. | *Produkt*; *Preis*. |
| **Warenkorb** | Die aktuelle, noch **nicht** bestellte Sammlung von Positionen einer Kundin. | *Bestellung* — der verbindlich abgeschlossene Warenkorb. |
| **Position** | Eine Zeile im Warenkorb: Produkt + Menge (`CartLine`). | *Produkt* — die Position **referenziert** ein Produkt. |
| **Bestellung** | Ein abgeschlossener, verbindlicher Warenkorb mit Abholfenster. | *Warenkorb* — noch offen. |
| **Abholfenster** | Ein buchbarer Zeitraum (`PickupSlot`) für Click & Collect. | *Reservierung* — die konkrete Buchung. |
| **Reservierung** | Die Buchung genau **eines** Abholfensters für eine Bestellung. | *Abholfenster* — der buchbare Zeitraum. |
| **Mindestbestellwert** | Grenze (**inklusive**), ab der eine Bestellung zulässig ist. | — |

*Beispiel-Grillfragen, die zu solchen Einträgen führen: „Ist ein leerer Warenkorb eine gültige Bestellung?",
„Kann ein Abholfenster gleichzeitig mehrfach reserviert werden?", „Zählt der Mindestbestellwert vor oder
nach Rabatt — und ist die Grenze inklusive?"*
