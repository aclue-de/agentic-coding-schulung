---
name: grill
description: Gnadenloses Interview, das einen Plan/ein Feature schärft — und dabei kanonische Domänenbegriffe (Glossar) und Entscheidungen (ADR) festhält
---

Ein **gnadenloses Interview**, das eine Idee/ein Feature schärft, **bevor** Code entsteht — und die
Ausrichtung in dauerhaften Artefakten festhält, statt sie im Chatverlauf verpuffen zu lassen.

**Ablauf:**
- **Interviewe den Menschen** Frage für Frage (typisch 15–40 Fragen). Gehe den Entscheidungsbaum ab und
  löse Abhängigkeiten zwischen Entscheidungen einzeln auf.
- Kann eine Frage durch die Codebase beantwortet werden, **erkunde selbst den Code**, statt zu fragen.
- **Löse unscharfe Begriffe in kanonische Terme auf** und schreibe sie **sofort** ins Glossar
  `docs/glossar.md` (ubiquitäre Sprache, DDD). Beispiel MarketBasket: *Warenkorb* ≠ *Bestellung* ≠ *Position*.
- Halte **nicht-offensichtliche Entscheidungen** als ADR fest — nutze dafür den `/adr`-Skill (`docs/adr/`).
- **Ändere keinen Produktivcode.** Ergebnis sind geklärte Anforderungen + gepflegtes Glossar + ggf. ADR.
- Übergib danach an den `/spec`-Skill — die Spezifikation muss dann nicht neu interviewen.

> Inspiriert von Matt Pococks `grill-me` / `grill-with-docs` (github.com/mattpocock/skills, MIT-Lizenz).
