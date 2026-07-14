# Architektur — MarketBasket

Lebende Architektur-Referenz. Die *Entscheidung* mit Begründung steht in
[ADR-0002](adr/0002-schichtenarchitektur.md); dieses Dokument beschreibt, *wie* es konkret aussieht.

## Überblick

- Eine Spring-Boot-App (`backend/`) + React-Frontend.
- Backend: **strikte Schichtenarchitektur**, in drei Layer-Ordner `api → core → data` gegliedert (ein Modul).
- Frontend: **feature-based** mit `shared` für Wiederverwendbares.

---

## Backend

### Schichtenregel

```mermaid
flowchart LR
    api --> core --> data
    api -. "verboten: kein Durchgreifen" .-x data
```

Die drei Layer-Ordner hängen **nur nach unten** voneinander ab — azyklisch und ohne Durchgreifen:
`api` (Controller) kennt `core` (Services), `core` kennt `data` (Repositories); `api` sieht `data` **nie**.
Möglich wird das durch **Interfaces** an der Grenze: der Controller hängt am `CrudService`-Interface
(nur Models), nicht an der Implementierung (die die Entity kennt). Erzwungen per **ArchUnit**
`layeredArchitecture`-Regel — ein bewusstes Test-Element fürs Training.

### Drei Objekt-Welten (nie vermischt)

| Schicht | Objekt | Zuständigkeit |
|---|---|---|
| Controller | **Request / Reply** (Contract) | API-Vertrag (JSON rein/raus), Validierung |
| Service | **Model** | Domänenmodell + **Business-Logik** |
| Repository | **Entity** | JPA-/DB-Mapping |

**Mapping** (mit [MapStruct](https://mapstruct.org/), generiert zur Compile-Zeit) — jeder Mapper liegt dort, wo gemappt wird:
- **Contract ↔ Model** über `…ContractMapper` — im `api`-Layer (bei den Controllern).
- **Model ↔ Entity** über `…Mapper` — im `core`-Layer (bei den Services); der Service bleibt fachlich Model-zentriert.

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

### Basis-Bausteine (je Layer)

Jede Basis liegt in **ihrem** Layer-Ordner, direkt neben den konkreten Klassen:

| Basis | Layer | Art | Zweck |
|---|---|---|---|
| `BaseEntity` | `data/entity/` | `abstract @MappedSuperclass` | `id`, `createdAt`, `updatedAt` |
| `BaseRepository<E extends BaseEntity, ID>` | `data/repository/` | `interface @NoRepositoryBean` | `extends JpaRepository<E, ID>` |
| `BaseModel` | `core/model/` | `interface` | gemeinsame Model-Basis (`id`) |
| `BaseMapper<E extends BaseEntity, M extends BaseModel>` | `core/mapper/` | `interface` (MapStruct) | Entity ↔ Model |
| `CrudService<M extends BaseModel, ID>` | `core/service/` | `interface` | Model-Grenze, an der `api` hängt (nur Models) |
| `AbstractService<M extends BaseModel, E extends BaseEntity, ID>` | `core/service/` | `abstract`, `implements CrudService` | generisches CRUD, kapselt Repository + `BaseMapper` |
| `BaseRequest` / `BaseReply` | `api/contract/` | `interface` | Contract-Basis |
| `BaseContractMapper<M, Q, S>` | `api/mapper/` | `interface` (MapStruct) | Model ↔ Contract |
| `AbstractController<M, Q, S, ID>` | `api/controller/` | `abstract` | generische CRUD-Endpunkte, hängt am `CrudService`, mappt via `BaseContractMapper` |

Services trennen **Interface** (`ProductService`) und **Implementierung** (`ProductServiceImpl`),
damit `api` nur das Interface sieht (und nie die Entity):
```java
public interface ProductService extends CrudService<Product, Long> {}

@Service
public class ProductServiceImpl
        extends AbstractService<Product, ProductEntity, Long> implements ProductService { /* … */ }

@Mapper(componentModel = "spring")
public interface ProductMapper extends BaseMapper<ProductEntity, Product> {}
```

### Package-Struktur (drei Layer-Ordner)

Ein Spring-Boot-Modul, drei Layer-Ordner `api/core/data`. Die Main-Klasse liegt im Wurzel-Package
(über allen Layern), damit Component-/Entity-Scan automatisch greifen:

```
de.rewe.marketbasket
├── MarketBasketApplication                                   (Bootstrap, Wurzel-Package)
├── api/                                                       Präsentation — hängt nur an core
│   ├── controller/  AbstractController · ProductController
│   ├── contract/    BaseRequest · BaseReply · ProductRequest · ProductReply
│   └── mapper/      BaseContractMapper · ProductContractMapper          (Contract ↔ Model)
├── core/                                                      Business — hängt nur an data
│   ├── service/     CrudService · ProductService · AbstractService · ProductServiceImpl
│   ├── model/       BaseModel · Product
│   └── mapper/      BaseMapper · ProductMapper                          (Model ↔ Entity)
└── data/                                                      Persistenz — hängt an nichts
    ├── repository/  BaseRepository · ProductRepository
    ├── entity/      BaseEntity · ProductEntity
    └── LocalSeed                                              (Demo-Daten, Profil !postgres)
```

Die **Legacy-Insel** lebt in denselben Layern: `PriceCalculator` (Preis-/Checkout-Code) verletzt
bewusst die Schichtung (fette Klasse, Business-Logik + Datenzugriff vermischt, ohne Tests). Das ist
das Ziel der Refactoring-/TDD-Übungen (Issues #2, #3).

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
