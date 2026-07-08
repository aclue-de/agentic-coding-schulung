# Architektur — MarktKorb

Lebende Architektur-Referenz. Die *Entscheidung* mit Begründung steht in
[ADR-0002](adr/0002-schichtenarchitektur.md); dieses Dokument beschreibt, *wie* es konkret aussieht.

## Überblick

- Zwei Spring-Boot-Services (`catalog-service`, `checkout-service`) + React-Frontend.
- Backend: **strikte Schichtenarchitektur**, **layer-first** organisiert.
- Frontend: **feature-based** mit `shared` für Wiederverwendbares.

---

## Backend

### Schichtenregel

```
Controller  ──►  Service  ──►  Repository
   (nie Controller ──► Repository)
```

Der Controller kennt **nur** den Service, nie das Repository. Erzwungen per **ArchUnit**-Test
(`controller` darf `repository` nicht referenzieren) — ein bewusstes Test-Element fürs Training.

### Drei Objekt-Welten (nie vermischt)

| Schicht | Objekt | Zuständigkeit |
|---|---|---|
| Controller | **Request / Reply** (Contract) | API-Vertrag (JSON rein/raus), Validierung |
| Service | **Model** | Domänenmodell + **Business-Logik** |
| Repository | **Entity** | JPA-/DB-Mapping |

**Mapping** (mit [MapStruct](https://mapstruct.org/), generiert zur Compile-Zeit):
- Controller ↔ **Model→Reply** / **Request→Model** über `…ContractMapper`.
- Service ↔ **Entity→Model** / **Model→Entity** über `…Mapper` (der Service hält den Mapper und bleibt fachlich Model-zentriert).

```mermaid
flowchart LR
    HTTP -->|Request| C[Controller]
    C -->|Request→Model| S[Service]
    S -->|Model| R[Repository]
    R -->|Model→Entity| DB[(PostgreSQL)]
    DB -->|Entity| R
    R -->|Entity→Model| S
    S -->|Model| C
    C -->|Model→Reply| HTTP2[HTTP]
```

### Base Abstract Classes (`common/`)

| Basis | Art | Zweck |
|---|---|---|
| `BaseEntity` | `abstract @MappedSuperclass` | `id`, `createdAt`, `updatedAt` |
| `BaseModel` | `abstract` | gemeinsame Model-Basis (`id`) |
| `BaseRequest` / `BaseReply` | `abstract` | Contract-Basis |
| `BaseMapper<E extends BaseEntity, M extends BaseModel>` | `interface` (MapStruct) | Entity ↔ Model |
| `BaseContractMapper<M extends BaseModel, Q extends BaseRequest, S extends BaseReply>` | `interface` (MapStruct) | Model ↔ Contract |
| `BaseRepository<E extends BaseEntity, ID>` | `interface @NoRepositoryBean` | `extends JpaRepository<E, ID>` |
| `AbstractService<M extends BaseModel, E extends BaseEntity, ID>` | `abstract` | generisches CRUD auf Model-Ebene, kapselt Repository + `BaseMapper` |
| `AbstractController<M, Q, S, ID>` | `abstract` | generische CRUD-Endpunkte, delegiert an Service, mappt via `BaseContractMapper` |

Konkrete Mapper erweitern die Basis, MapStruct generiert die Implementierung:
```java
@Mapper(componentModel = "spring")
public interface ProductMapper extends BaseMapper<ProductEntity, Product> {}
```

### Package-Struktur (layer-first, je Service)

```
de.rewe.marktkorb.catalog
├── common/       BaseEntity · BaseModel · BaseRequest/Reply · Abstract* · Base*Mapper · BaseRepository
├── controller/   ProductController · OfferController        (→ service)
├── service/      ProductService · OfferService              (→ repository, hält Mapper)
├── repository/   ProductRepository · OfferRepository        (extends BaseRepository)
├── contract/     ProductRequest · ProductReply · Offer…      (Controller-Ebene)
├── model/        Product · Offer                             (Service-Ebene)
├── entity/       ProductEntity · OfferEntity                 (Repository-Ebene)
└── mapper/       ProductMapper · ProductContractMapper · …   (MapStruct)
```

`checkout-service` folgt derselben Struktur — enthält aber bewusst eine **Legacy-Insel**:
`PriceCalculator` verletzt die Schichtung (fette Klasse, Business-Logik + Datenzugriff vermischt,
ohne Tests). Das ist das Ziel der Refactoring-/TDD-Übungen (Issues #2, #3).

---

## Frontend

### Feature-based + `shared`

```
frontend/src/
├── app/                    Shell, Routing, Provider (inkl. TanStack QueryClient)
├── features/
│   ├── catalog/
│   │   ├── components/     ProductList · ProductCard · ProductFilter · OfferBadge
│   │   ├── hooks/          useProducts · useProductFilter        (TanStack Query)
│   │   ├── api/            catalogApi
│   │   └── types/          Product · Offer   (spiegeln die Reply-Contracts)
│   ├── cart/
│   └── checkout/           SlotPicker · CheckoutPage
└── shared/
    ├── components/         Button · Card · Badge · Input · Spinner   (generisch, wiederverwendbar)
    ├── hooks/  · api/ (apiClient) · types/
```

### Prinzipien

- **Kleinteilig & wiederverwendbar:** `shared/components` sind generische UI-Bausteine ohne Fachbezug;
  `features/*/components` setzen sich daraus zusammen und tragen die Fachlichkeit.
- **Server-State über [TanStack Query](https://tanstack.com/query):** ein Query-Hook je Datenquelle
  (`useProducts`), zentrales Caching/Loading/Error-Handling — kein manuelles `useState`/`useEffect`-Fetching.
- **Typen spiegeln die API:** Feature-`types/` entsprechen den Backend-Reply-Contracts — eine Quelle der Wahrheit an der HTTP-Grenze.
- **Eine „hässliche" Ausnahme:** `OfferBadge` ist bewusst schlecht (a11y/Kontrast) — Ziel des `web-design-guidelines`-Audits im Training.
