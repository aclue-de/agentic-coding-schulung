# Spec: Umsatzsteuer im Warenkorb ausweisen

> Leichtgewichtige Spec (spec-kit-kompatibel). Umsetzt Issue #12, Entscheidungen in
> [ADR-0004](../adr/0004-preis-und-steuermodell.md). **Plan reviewen ist billiger als Diff reviewen.**

## Problem / Ziel

Der Warenkorb zeigt heute nur eine Summe — die enthaltene **Umsatzsteuer** ist nicht ausgewiesen. Das ist
gesetzlich (PAngV) und fachlich unzureichend: Kunden müssen nachvollziehen können, welche MwSt in ihrer
Summe steckt. Preise sind **brutto**; die enthaltene Steuer wird je Steuersatz **herausgerechnet** und
transparent gezeigt. Issue #12.

## Nutzer & Nutzen

Kunden sehen im Warenkorb „darin enthalten: 7 % … €, 19 % … €" und verstehen die Preiszusammensetzung; der
Betreiber weist die Steuer gesetzeskonform aus.

## Anforderungen

- **Muss:** Preise sind **Bruttopreise** (inkl. MwSt) — PAngV.
- **Muss:** Jedes Produkt trägt seinen **Steuersatz als gespeichertes Attribut** (`vatRatePercent`), **explizit bei der Anlage gesetzt** — nicht aus der Kategorie abgeleitet (dt. Recht: Lebensmittel i. d. R. 7 %, Getränke und Luxus-Lebensmittel wie Kaviar 19 %).
- **Muss:** Die im Preis enthaltene MwSt wird **je Steuersatz** ausgewiesen (`vatGroups`), gruppiert und **pro Steuergruppe** gerundet.
- **Muss:** Reihenfolge **Rabatt zuerst, dann Steuer**: die MwSt wird aus dem **rabattierten** (zahlbaren) Betrag herausgerechnet.
- **Muss:** Rundung kaufmännisch (`HALF_UP`), **je Steuergruppe** (Summe gleicher Sätze **vor** der Rundung), damit kein Cent-Drift pro Zeile entsteht.
- **Soll:** `vatRatePercent` bleibt **filter-/sortierbar** (gespeichertes Attribut, nicht berechnet).
- **Nicht-Ziel:** Preisaufschlag/Netto-Eingabe (wir speichern brutto); **Angebotsrabatt preiswirksam** (Finding F2 / #13 — bewusst offen); mehr als zwei Sätze.

## Kontrakt

**`POST /checkout/quote`** — liefert die Preis- und Steueraufstellung für einen Warenkorb.

Antwort — `QuoteReply` (Auszug, MwSt-relevant):
```json
{
  "lines": [ { "productId": 1, "quantity": 3, "unitPriceCents": 890, "grossCents": 2670,
               "discountPercent": 5, "discountCents": 134, "payableCents": 2536, "vatRatePercent": 7 } ],
  "vatGroups": [ { "ratePercent": 7, "vatCents": 166 }, { "ratePercent": 19, "vatCents": 0 } ],
  "subtotalCents": 2670,
  "discountCents": 134,
  "totalCents": 2536,
  "minOrderCents": 1000
}
```

Rechenweg je Zeile: `grossCents = unitPriceCents × quantity` → Staffelrabatt (`discountCents`, HALF_UP pro Zeile)
→ `payableCents = grossCents − discountCents`. Die enthaltene MwSt je Satz:
`vatCents = Σ payableCents(Satz) × rate / (100 + rate)`, **HALF_UP pro Steuergruppe** (Summe vor Rundung),
aufsteigend nach Satz.

## Akzeptanzkriterien

- [ ] Jedes Produkt hat einen fachlich korrekten, **explizit gesetzten** `vatRatePercent` (Lebensmittel 7 %, Getränke/Luxus 19 %).
- [ ] `POST /checkout/quote` liefert `vatGroups` mit der je Satz enthaltenen MwSt; Summe der Gruppen ist plausibel zu `totalCents`.
- [ ] MwSt wird aus dem **rabattierten** Betrag herausgerechnet (Rabatt vor Steuer) — nicht aus dem Bruttopreis vor Rabatt.
- [ ] Gleiche Sätze werden **vor** der Rundung summiert und **einmal pro Gruppe** kaufmännisch gerundet (kein Per-Line-Drift) — Test `TaxCalculatorTest`.
- [ ] Ein gemischter Warenkorb (7 % **und** 19 %) weist **beide** Gruppen getrennt aus.
- [ ] Frontend-Warenkorb zeigt „darin enthalten: 7 % … €, 19 % … €" (deutsche UI, echte Umlaute).
- [ ] `api/openapi.yaml` beschreibt `QuoteReply` inkl. `QuoteVatGroup` und `vatRatePercent` exakt (kein #9-Drift).
- [ ] Full-Stack-Integrationstest über `POST /checkout/quote` deckt das Zusammenspiel ab (Lehre aus F5).

## Betroffene Bereiche & Objektmodell (Schichten)

- **`api`:** `CheckoutController POST /checkout/quote`; Contract `QuoteReply` mit `Line` (inkl. `payableCents`, `vatRatePercent`) und `VatGroup` (`ratePercent`, `vatCents`); Mapper `Quote → QuoteReply`.
- **`core`:** `CheckoutService.quote(...)` liefert ein `Quote`; `PriceCalculator` erzeugt die `LinePrice`-Zeilen (Rabatt), `TaxCalculator.vatGroups(List<LinePrice>)` rechnet die enthaltene MwSt je Satz heraus (`includedVat(gross, rate) = gross × rate / (100+rate)`, HALF_UP pro Gruppe). Models `Quote`, `LinePrice` (mit `vatRatePercent`), `VatGroup`.
- **`data`:** `ProductEntity.vatRatePercent` (gespeichertes Attribut, im `LocalSeed` je Produkt gesetzt).
- **Frontend:** `CartSummary` zeigt die `vatGroups` als „darin enthalten"-Block.
- `api/openapi.yaml`.

> **Schicht-Regel bleibt gewahrt:** `data` kennt nur die Entity, `core` rechnet auf Models, `api` sieht nur
> Model/Contract. MwSt-/Rabattbeträge werden **zur Quote-Zeit berechnet** (hybrid), der Satz ist **gespeichert**.

## Offene Fragen / Annahmen

- **Rabatt × Steuer-Reihenfolge:** Rabatt zuerst, dann MwSt herausrechnen (aus dem zahlbaren Betrag). Alternative (MwSt vor Rabatt) wäre bei prozentualem Rabatt rechnerisch gleich, ist aber fachlich unsauber — festgelegt in ADR-0004.
- **Rundung pro Steuergruppe statt pro Zeile:** vermeidet kumulativen Cent-Drift; die Zeilen-Rundung betrifft nur den **Rabatt**, die Steuer-Rundung nur die **Gruppe**.
- **Angebotsrabatt (`OfferEntity`) noch nicht preiswirksam** (Finding F2 / #13): der Angebotsrabatt fließt heute **nicht** in `payableCents` ein, damit auch nicht in die MwSt-Basis. Bewusst offen — Folge-Entscheidung, sobald #13 entschieden ist.

## Architektur-Wirkung

Die Grundsatzentscheidungen (brutto vs. netto, Satz gespeichert vs. berechnet, Rabatt-vor-Steuer, Rundung je
Gruppe) sind in [ADR-0004](../adr/0004-preis-und-steuermodell.md) festgehalten (accepted). Diese Spec
verfeinert sie zum testbaren Kontrakt.
