---
status: accepted
date: 2026-10-05
decision-makers: [Team Katalog]
consulted: [Team Checkout, Architektur-Gilde]
informed: [alle Teams]
---

# ADR-0005: Katalog-Abfrage: Pagination und teilbarer Zustand

> **ADR = das *Warum* der Entscheidung.** Der detaillierte **Kontrakt** (Parameter, Envelope-Felder,
> Tag-Semantik, Kollation, `size`-Clamp, Fehlercodes) steht in der Spec
> [`docs/specs/katalog-query.md`](../specs/katalog-query.md).

## Kontext und Problemstellung

Issue #14 führt eine serverseitige Katalog-Abfrage mit **Filter, Sortierung und Pagination** ein (heute:
`/products` liefert alles, Filter passiert client-seitig). Hinter dem knappen Ticket stecken mehrere
versteckte Entscheidungen, die die Korrektheit und Teilbarkeit bestimmen. Die Freitextsuche fällt mit #6
zusammen, die Offer-Ladung mit #5.

## Entscheidungstreiber

- **Teilbarkeit:** Ein Filter-/Sortier-Zustand soll per Link an andere Kunden weitergebbar sein.
- **Paging-Stabilität:** Kein Datensatz darf über Seitengrenzen doppelt erscheinen oder verschwinden.
- **Performance:** kein N+1 über Offers (#5), Kosten der Gesamtzahl-Ermittlung bewusst.
- **Erwartbarkeit:** Nutzer erwarten „Seite 3 von 42" (wahlfreier Seitenzugriff).
- **Sicherheit:** die Namenssuche muss injection-sicher sein (#6).
- **Kontrakttreue:** OpenAPI beschreibt Endpunkt + Envelope exakt (kein #9-Drift).

## Betrachtete Optionen

- **Pagination:** Offset (Spring `Pageable`) vs. Keyset/Cursor.
- **Envelope:** `Page` (mit Gesamtzahl, Count-Query) vs. `Slice` (nur „nächste Seite?").
- **Tag-Filter (mehrere Tags):** UND vs. ODER.
- **Freitextsuche:** integriert (sicher) vs. eigener Endpunkt (#6).
- **Zustand teilbar:** Filter/Sort im URL-Query vs. nur clientinterner State.

## Entscheidung

Gewählt:

- **Offset-Pagination (`Pageable`) + `id` als Tie-Breaker.** Wahlfreier Seitenzugriff + Seitenzahlen; die
  Sortierung wird durch den sekundären `id`-Schlüssel zu einer **totalen, stabilen Ordnung** (sonst kann
  Paging bei Wertgleichheit Datensätze verdoppeln/überspringen). **Keyset verworfen** (kein Sprung auf „Seite 7").
- **`Page`-Envelope** (items + `totalElements` + `totalPages` + `page` + `size`).
- **Tag-Filter = UND** (Produkt muss **alle** gewählten Tags haben).
- **Freitextsuche integriert und parametrisiert** (injection-sicher) — auf `solution` ist damit **#6 miterledigt**;
  die verwundbare Variante bleibt als Übung auf `main`.
- **Filter + Sortierung + Seite stehen im URL-Query** des Frontends → teilbar/bookmarkbar. Die **API bleibt
  zustandslos**, der *Link* trägt den Zustand; das Frontend synchronisiert URL ↔ State.
- **N+1-frei:** Produkte + Offers per Join/Batch in **einer** Abfrage (= #5 sauber gelöst).
- **Sortier-Preis = Brutto-`priceCents`** (Basis), nicht der effektive Preis — der Angebotsrabatt ist (noch)
  nicht preiswirksam (Finding F2). Als Folge-Entscheidung markiert.
- **`size` wird geclampt** (Erwartbarkeit + DoS-Schutz), **ungültige Parameter → `400`.** Die genauen Werte
  und Feldnamen (Clamp-Grenze, Parameternamen, Envelope) stehen in der Spec, nicht im ADR.

## Konsequenzen

- Gut: teilbare Links, stabiles Paging, ein performanter Endpunkt statt Client-Filter, sichere Suche, klarer Kontrakt.
- Schlecht: `Page` kostet je Abruf eine COUNT-Query (Index nötig); Tag-UND über die Join-Tabelle ist aufwändiger; das Frontend muss URL ↔ State diszipliniert synchronisieren.
- Folge-Entscheidung: Sortierung nach **effektivem** Preis, sobald der Angebotsrabatt preiswirksam wird (F2 / eigenes Issue). Keyset, falls später Endlos-Scroll statt Seitenzahlen gewünscht ist.

## Pro/Contra der Optionen

### Pagination — Offset (gewählt) vs. Keyset
- Offset: Gut — wahlfreier Seitenzugriff, Spring-nativ. Schlecht — tiefe Seiten langsam, ohne Tie-Breaker instabil.
- Keyset: Gut — schnell/stabil auch tief. Schlecht — nur vor/zurück, kein „Seite 7"; passt nicht zum Seitenzahl-Envelope.

### Envelope — `Page` (gewählt) vs. `Slice`
- `Page`: Gut — Gesamt-/Seitenanzahl. Schlecht — COUNT-Query je Abruf.
- `Slice`: Gut — billiger. Schlecht — keine Gesamtanzahl, kein „von 42".

### Tags — UND (gewählt) vs. ODER
- UND: Gut — erwartungskonform (Filter grenzt ein). Schlecht — Mehrfach-Join/`having`.
- ODER: Gut — einfacher. Schlecht — „Filter" erweitert statt einzugrenzen (überrascht).

### Suche — integriert (gewählt) vs. separat
- Integriert: Gut — ein kohärenter Endpunkt, #6 auf `solution` erledigt. Schlecht — Query wird breiter.
- Separat: Gut — klare Trennung. Schlecht — zwei Endpunkte mit überlappender Filterlogik.
