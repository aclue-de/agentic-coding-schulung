---
status: accepted
date: 2026-09-20
decision-makers: [Team Checkout]
consulted: [Team Katalog, Steuer/Finance, Architektur-Gilde]
informed: [alle Teams]
---

# ADR-0004: Preis- und Steuermodell im Checkout

> **ADR = das *Warum* der Entscheidung.** Der detaillierte, testbare **Kontrakt** (QuoteReply-Felder, Rundung
> je Steuergruppe, Satz-Zuordnung, Akzeptanzkriterien) steht in der Spec
> [`docs/specs/umsatzsteuer.md`](../specs/umsatzsteuer.md).

## Kontext und Problemstellung

Der Checkout-Quote weist bisher **keine Umsatzsteuer** aus, und es ist **nirgends definiert**, ob das
gespeicherte `priceCents` **brutto oder netto** ist. Ausgelöst durch Issue #12 (Umsatzsteuer-Ausweis) müssen
wir das Preis- und Steuermodell festlegen: Wo lebt der Steuersatz, wo die Beträge, und wie spielt die Steuer
mit dem Rabatt zusammen? Zwei unabhängige Achsen: **(A) brutto vs. netto** und **(B) berechnet vs. am Produkt
hinterlegt**.

## Entscheidungstreiber

- **Recht/B2C:** Für Endkunden-Lebensmittel schreibt die PAngV **Brutto**-Preise vor; MwSt wird *herausgerechnet*.
- **Mengenabhängigkeit:** MwSt-Betrag und Staffelrabatt hängen von Menge und rabattiertem Brutto ab — pro Produkt nicht sinnvoll vorspeicherbar.
- **Sortier-/Filterbarkeit:** Ein *gespeichertes* Produktattribut (Steuersatz/-kategorie) ist per DB-Query filter- und sortierbar; ein rein *berechneter* Wert nicht.
- **Einzige Wahrheit:** Alle Geldbeträge berechnet das Backend; das Frontend zeigt nur an.
- **Rabatt-Wechselwirkung:** Reihenfolge (Rabatt vor Steuer) und Rundung (pro Satz vs. pro Zeile) müssen eindeutig sein.

## Betrachtete Optionen

1. **Brutto + hybrid** — Preise brutto; **Steuersatz als gespeichertes Produktattribut** (Kategorie 7 %/19 %); **MwSt- und Rabattbeträge zur Quote-Zeit berechnet** (in einem `TaxCalculator`), MwSt nach Satz gruppiert ausgewiesen.
2. **Netto + Aufschlag** — Preise netto gespeichert; MwSt beim Quote oben draufgerechnet.
3. **Alles am Produkt vorberechnet** — MwSt- und Rabattbeträge als Felder am Produkt, nur abgerufen.

## Entscheidung

Gewählt: **Option 1 — Brutto + hybrid.** Preise sind brutto (PAngV); der **Steuersatz** ist ein gespeichertes,
filter-/sortierbares Produktattribut (`vatRatePercent`: 7 % ermäßigt / 19 % regulär); die **Beträge** werden
zur Quote-Zeit berechnet: **Rabatt zuerst** auf Brutto, dann **MwSt aus dem rabattierten Brutto
herausgerechnet, pro Satz gruppiert**.

Im RFC beschlossene Stellschrauben:
- Rundung **pro Steuergruppe** (HALF_UP), nicht pro Zeile.
- Der gespeicherte Angebotsrabatt (`OfferEntity`) bleibt vorerst **nicht preiswirksam** — separat als Issue #13 zu klären (Finding F2).
- Der Satz wird **je Produkt bei der Anlage explizit gesetzt** (Property, **keine** Ableitung aus der Kategorie): nach deutschem Recht Lebensmittel i. d. R. 7 %, Getränke sowie **Luxus-Lebensmittel** (z. B. Kaviar) 19 %. Das zeigt zugleich, dass die Kategorie den Satz **nicht** bestimmt.

## Konsequenzen

- Gut: gesetzeskonforme Brutto-Anzeige; korrekte mengenabhängige Beträge; eine Wahrheit im Backend; Katalog kann nach Steuerkategorie filtern/sortieren.
- Schlecht: Produktdaten brauchen eine gepflegte Steuerkategorie (7/19 ist fachlich nicht trivial); die Rundungsregel (pro Gruppe) muss dokumentiert und getestet sein.
- Folge-Entscheidung: Wird der **gespeicherte** Angebotsrabatt (`OfferEntity`) preiswirksam — und in welcher Reihenfolge zum Staffelrabatt? → eigenes Issue/ADR (Finding F2).

## Pro/Contra der Optionen

### Option 1 — Brutto + hybrid (vorgeschlagen)
- Gut: PAngV-konform, filter-/sortierbar über den Satz, mengenabhängige Beträge korrekt, klare Trennung Satz (gespeichert) ↔ Betrag (berechnet).
- Schlecht: zwei Orte (Produktattribut + `TaxCalculator`); Rundungsregel je Gruppe nötig.

### Option 2 — Netto + Aufschlag (verworfen)
- Gut: einfache Rechnung (Aufschlag). Schlecht: für B2C-Endkunden untypisch/rechtlich unpassend; Anzeige müsste doch wieder brutto sein.

### Option 3 — Alles am Produkt vorberechnet (verworfen)
- Gut: trivialer Abruf, direkt sortier-/filterbar. Schlecht: funktioniert nur für **mengenunabhängige** Beträge — Staffelrabatt und MwSt-Betrag hängen aber von Menge/Rabatt ab, wären also falsch oder müssten doch berechnet werden.
