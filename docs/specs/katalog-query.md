# Spec: Katalog-Query — Filter, Sortierung, serverseitige Pagination

> Leichtgewichtige Spec (spec-kit-kompatibel). Umsetzt Issue #14, Entscheidungen in
> [ADR-0005](../adr/0005-katalog-query.md). **Plan reviewen ist billiger als Diff reviewen.**

## Problem / Ziel

Der Katalog liefert heute *alle* Produkte; Filter passiert client-seitig, es gibt keine Sortierung und keine
Pagination. Bei realistischer Katalog-Größe ist das langsam und unbrauchbar. Wir brauchen eine **serverseitige
Katalog-Abfrage** mit Filter, Sortierung und Pagination — und einen **teilbaren Zustand** (Link). Issue #14.

## Nutzer & Nutzen

Kunden finden schneller (gezielt filtern/sortieren, blättern) und können eine Auswahl **per Link teilen**
(Filter/Sortierung/Seite stehen im URL-Query, sind bookmarkbar und reproduzierbar).

## Anforderungen

- **Muss:** Ein Endpunkt `GET /products` mit Query-Parametern für Filter, Sortierung und Pagination; Antwort als `Page`-Envelope.
- **Muss:** Sortierung mit **stabiler, totaler Ordnung** (sekundär nach `id`).
- **Muss:** Namenssortierung in **deutscher** Reihenfolge (`ä ≈ a`) über einen normalisierten Sortierschlüssel — nicht per Codepoint (Finding F6).
- **Muss:** Produkte **mit Offers, ohne N+1**.
- **Muss:** Freitextsuche **parametrisiert** (injection-sicher).
- **Muss:** Frontend spiegelt Filter/Sort/Seite in den **URL-Query**.
- **Soll:** Größen-Limit (`size`) clampen statt ablehnen; ungültige Parameter → `400`.
- **Nicht-Ziel:** Sortierung nach **effektivem** Preis (Angebotsrabatt ist nicht preiswirksam — Finding F2); Telefonbuch-Kollation (`ä→ae`, DIN 5007-2 — wir nutzen 5007-1 `ä→a`); Keyset/Endlos-Scroll.

## Kontrakt

**`GET /products`**

| Parameter | Typ | Default | Regeln |
|---|---|---|---|
| `page` | int | `0` | `>= 0`, sonst `400` |
| `size` | int | `20` | `>= 1`; `> 100` wird auf `100` **geclampt** |
| `sort` | string | `name,asc` | `<feld>,<dir>`; feld ∈ {`name`,`price`}, dir ∈ {`asc`,`desc`}; sonst `400` |
| `category` | string | — | exakte Übereinstimmung |
| `tags` | string (mehrfach) | — | Produkt muss **alle** genannten Tags haben (**UND**) |
| `minPrice` / `maxPrice` | int (Cent) | — | inklusive Grenzen; `minPrice >= 0` |
| `vatRatePercent` | int | — | z. B. 7 oder 19 |
| `onOffer` | boolean | — | `true` → nur Produkte mit ≥ 1 Angebot |
| `q` | string | — | case-insensitive **Teilstring** im Namen, **parametrisiert** |

Filter kombinieren über **UND** (dimensionsübergreifend), Tags **UND** innerhalb. Effektive Sortierung =
angeforderter Sort **+ sekundär `id ASC`** (Tie-Breaker).

**Antwort — `ProductPageReply`:**
```json
{
  "content": [ /* ProductReply (inkl. tags, offers, vatRatePercent) */ ],
  "page": 0,
  "size": 20,
  "totalElements": 143,
  "totalPages": 8
}
```

## Akzeptanzkriterien

- [ ] `GET /products` ohne Parameter → Seite 0, `size` 20, Sortierung `name,asc`, Envelope korrekt gefüllt.
- [ ] `category`, `tags` (UND), `minPrice`/`maxPrice`, `vatRatePercent`, `onOffer` grenzen **serverseitig** ein.
- [ ] `q=Bio` findet per case-insensitiver Teilstring-Suche; `q=' OR '1'='1` bleibt **wirkungslos** (parametrisiert).
- [ ] `sort=price,desc` sortiert absteigend nach Preis; bei Preisgleichheit **stabil nach `id`** — kein Datensatz erscheint über Seitengrenzen doppelt oder fehlt.
- [ ] Namenssortierung folgt deutscher Kollation: „Äpfel" sortiert bei den A's, nicht hinter „Z" (Finding F6).
- [ ] Envelope enthält `content`, `page`, `size`, `totalElements`, `totalPages`.
- [ ] `size=1000` → auf 100 geclampt; `page=-1` oder `sort=foo,asc` → `400`.
- [ ] Produkte werden **mit Offers in konstanter Query-Zahl** geladen (kein N+1) — Regressionstest über die Statement-Anzahl.
- [ ] Frontend: Filter/Sort/Seite stehen im URL-Query; ein aufgerufener/geteilter Link stellt denselben Zustand her.
- [ ] `api/openapi.yaml` beschreibt Endpunkt **und** `ProductPageReply` exakt (kein #9-Drift).

## Betroffene Bereiche & Objektmodell (Schichten)

Filter und Sortierung bekommen — wie `Product` — **eigene Typen je Schicht** (Contract im `api`, Model im
`core`); Pagination/Sortierung nutzen die Spring-Abstraktion `Pageable`/`Sort` (kein handgerolltes Paging).

- **`api`:** `ProductController GET /products` bindet einen **`ProductFilterRequest`** (Contract, aus den Query-Parametern) **+ `Pageable`** (Spring bindet `page`/`size`/`sort`), clampt `size`, mappt `400`. Antwort **`ProductPageReply`** (Contract: `content` + Seiten-Metadaten). Mapper `Contract↔Model` (Filter) und `Page<Product>→ProductPageReply`.
- **`core`:** **`ProductFilter`** (Model), `CatalogService.find(ProductFilter, Pageable): Page<Product>`. Der Service **komponiert** die `Specification` aus dem Filter (Tag-UND, Preis-Range, sichere `q`-Suche) und mappt `Page<ProductEntity>→Page<Product>`.
- **`data`:** `ProductRepository extends JpaSpecificationExecutor<ProductEntity>`; **`ProductSpecifications`** = wiederverwendbare `Specification`-Bausteine aus **Primitiven** (kennen die Entity-Attribute): `hasCategory`, `hasAllTags`, `priceAtLeast/AtMost`, `hasVatRate`, `hasOffer`, `nameContains` (parametrisiert). N+1-freies Offer-Laden via `@BatchSize`/`@EntityGraph`.
- **Frontend:** `CatalogPage.tsx` (URL-Sync via `useSearchParams`), Filter/Sort/Pager-Komponenten, `catalogApi.ts` (Params + Envelope-Typ).
- `api/openapi.yaml`.

> **Schicht-Regel bleibt gewahrt:** `data` kennt nur Primitive/Entity (**nicht** den `core`-Filter); `core`
> komponiert die `Specification` (darf `data` sehen); `api` sieht nur Model/Contract, **nie** die Entity.

## Offene Fragen / Annahmen

- **Falle „JOIN FETCH + Pageable":** Ein `JOIN FETCH offers` **zusammen mit** `Pageable` paginiert Hibernate
  **im Speicher** (lädt alles, HHH000104) — genau der N+1-Ersatz wäre schlimmer. **Annahme/Lösung:** Produkte
  paginiert laden (ohne Collection-Fetch), Offers per `@BatchSize`/`@EntityGraph` in konstanter Query-Zahl
  nachladen — **nicht** `JOIN FETCH` mit `Pageable`. (Im Test über die Statement-Zahl absichern.)
- **Tag-UND über Join-Tabelle:** je gewähltem Tag eine `Specification` (Subquery/`isMember`), UND-verknüpft.
- **Sortier-Preis:** Brutto-`priceCents` (Basis), bis F2 (effektiver Preis) entschieden ist.
- **`count`-Kosten:** `Page` löst eine COUNT-Query je Abruf aus (bewusst, ADR-0005); bei großem Katalog Index auf den Filterspalten.

## Architektur-Wirkung

Grundsatzentscheidungen (Pagination-Strategie, Envelope, Tag-Semantik, Suche, URL-Zustand, N+1) sind in
[ADR-0005](../adr/0005-katalog-query.md) festgehalten (accepted). Diese Spec verfeinert sie zum testbaren Kontrakt.
