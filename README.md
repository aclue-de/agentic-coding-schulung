# MarketBasket

Click-&-Collect-Supermarkt — **Übungsprojekt** für das AI-Enablement-Training (1 Tag).
Bewusst präpariert: sauberer Referenz-Code (Produkte/Katalog), absichtlich vermurkster Legacy-Code (Preise/Checkout),
gepflanzte Bugs, Fallen und ein Backlog, an dem die Schulungsinhalte hands-on auftauchen.

## Stack

- **Backend:** Java 21, Spring Boot 3.3, **Gradle** (Single-Project)
- **Frontend:** React 18 + TypeScript + Vite
- **Persistenz:** H2 (In-Memory) — keine Datenbank nötig, keine Einrichtung
- **Laufzeit:** alles in Docker (`docker compose up`) — nichts wird lokal installiert
- **Package-Wurzel:** `de.rewe.marketbasket`

## Aufbau

| Ordner | Rolle |
|---|---|
| `backend/` | Spring-Boot-App (Java 21): drei Layer-Ordner `api → core → data` (Controller → Service → Repository). Abhängigkeiten nur nach unten, kein Durchgreifen — per ArchUnit erzwungen. Produkt-/Katalog-Code = saubere Referenz, Preis-/Checkout-Code = bewusst Legacy. |
| `frontend/` | React 18 + TypeScript + Vite: Produktliste, Filter, Checkout |

## Wie das Setup funktioniert (und warum)

Auf deinem Rechner laufen **genau zwei Dinge**: **Docker** und **Claude Code**.
Java, Gradle und Node werden **nicht installiert** — sie stecken im Container.

```
   DEIN RECHNER                          CONTAINER (docker compose)
   ┌──────────────────┐                  ┌─────────────────────────┐
   │  Claude Code     │ ──── Befehle ──▶ │  backend   (JDK 21)     │  :8081
   │  (dein Agent)    │                  │  frontend  (Node 20)    │  :5173
   │                  │ ◀── Ergebnisse ─ │                         │
   │  Quellcode ──────┼──── gemountet ──┼──▶ derselbe Code         │
   └──────────────────┘                  └─────────────────────────┘
```

**Der Quellcode liegt auf deinem Rechner** und ist in die Container gemountet. Dein Agent bearbeitet
ihn also ganz normal, ohne Rebuild des Images — der Container **sieht** jede Änderung sofort.
Ob sie auch **wirkt**, hängt vom Prozess ab (Frontend: ja; Backend: erst nach Neustart —
[siehe unten](#️-nach-code-änderungen)).

**Build und Tests laufen im Container**, weil das JDK nur dort existiert. Der Agent ruft sie über
Docker auf:

```bash
docker compose exec backend ./gradlew test
```

> **Das ist der springende Punkt:** Ein direkter Aufruf von `./gradlew` auf deinem Rechner schlägt
> fehl — dort ist kein Java. Deshalb steht in der [`AGENTS.md`](AGENTS.md), dass Befehle über Docker
> gehen. Der Agent weiß es damit von selbst und läuft nicht ins Leere.

*(Genau deshalb gibt es hier auch **keinen Devcontainer**: Der würde das JDK an einen Ort legen, an den
dein Agent — der auf deinem Rechner läuft — nicht herankommt. Er könnte dann Code schreiben, aber
keine Tests ausführen.)*

---

## Projekt starten

Es gibt **zwei Wege**. Nimm Weg 1 — Weg 2 ist nur für Rechner, auf denen JDK und Node ohnehin liegen.

---

## Weg 1 (Standard): über Docker

### Voraussetzungen

- **Docker**
- **Claude Code** (eingerichtet und lauffähig)

**Mehr nicht.** Um die App zu bauen, zu starten und zu testen, brauchst du kein Java, kein Gradle und
kein Node auf deinem Rechner — das steckt alles im Container.

### Starten

```bash
docker compose up -d
```

- **Backend:** <http://localhost:8081/api/products> → JSON mit Produkten
- **Frontend:** <http://localhost:5173>
- **API-Doku (Swagger UI):** <http://localhost:8081/api/swagger-ui.html>
- **OpenAPI-Spec (generiert):** <http://localhost:8081/api/v3/api-docs>

Der **erste** Start dauert ein paar Minuten (Gradle und die npm-Pakete werden einmalig geladen), danach
liegen sie in Docker-Volumes und der Start geht schnell.

> **Zwei OpenAPI-Beschreibungen — nicht verwechseln:**
> - [`backend/api/openapi.yaml`](backend/api/openapi.yaml) ist der **handgepflegte Contract**. Er ist die
>   Quelle der Wahrheit: **neue Endpunkte werden zuerst dort beschrieben**, dann implementiert (API-first).
> - `/api/v3/api-docs` ist das, was der **Code tatsächlich ausliefert** — automatisch aus den Controllern erzeugt.
>
> Die beiden werden **nicht** automatisch synchron gehalten. Genau deshalb sind sie interessant.

### Tests

```bash
docker compose exec backend ./gradlew test     # Backend (JUnit 5 + AssertJ)
docker compose exec frontend npm test          # Frontend (vitest)
```

### ⚠️ Nach Code-Änderungen

| Was du geändert hast | Was zu tun ist |
|---|---|
| **Frontend** (React/TS) | **nichts** — Vite lädt automatisch neu (Hot Reload) |
| **Backend** (Java) | **`docker compose restart backend`** |
| **`build.gradle`** (neue Dependency) | **`docker compose restart backend`** |

> Der laufende `bootRun`-Prozess übernimmt Java- und Dependency-Änderungen **nicht** von selbst —
> er muss neu starten. Das ist der häufigste Stolperstein („ich hab's geändert, aber nichts passiert").
>
> **Tests brauchen keinen Neustart:** `docker compose exec backend ./gradlew test` kompiliert **immer frisch**.

### Nützlich

```bash
docker compose logs -f backend    # Backend-Logs (bis "Started MarketBasketApplication")
docker compose restart backend    # nach Backend-Änderungen
docker compose down               # stoppen
docker compose down -v            # stoppen + Caches löschen (kompletter Neuanfang)
```

---

## Weg 2 (Fallback): direkt auf dem Rechner

Falls du **JDK 21** und **Node 20** ohnehin installiert hast, geht es auch ohne Docker.
**Gradle brauchst du nicht** — der Wrapper (`./gradlew`) lädt die passende Version selbst.

```bash
cd backend && ./gradlew bootRun                    # Backend  :8081
npm --prefix frontend install                      # nur beim ersten Mal
npm --prefix frontend run dev                      # Frontend :5173
```

Tests:
```bash
cd backend && ./gradlew test        # Backend
npm --prefix frontend test          # Frontend
```

> **Reihenfolge:** erst das Backend starten (bis `Started MarketBasketApplication`), dann das Frontend.

---

## Hinweis für die Arbeit mit dem Agenten

Beide Wege stehen in der [`AGENTS.md`](AGENTS.md) — der Agent nimmt automatisch den passenden.
Schlägt ein Befehl fehl, weil Java oder Node auf dem Rechner fehlen, ist **Docker der richtige Weg**:

```bash
docker compose exec backend ./gradlew test
```

## Backlog

Die vorbereiteten Übungs-Issues findest du im **Issues-Tab dieses GitHub-Repos** — jedes Ticket
ist Einstiegspunkt für eine Übung (Feature, Bug, Refactoring, Security, Performance …).

## Entscheidungen (ADR)

Architektur-Entscheidungen liegen als [MADR](https://adr.github.io/madr/) unter [`docs/adr/`](docs/adr/) —
Prozess (ADR als Pull Request = RFC) in [`docs/adr/README.md`](docs/adr/README.md).

## Status

**Lauffähig:** Backend (Spring Boot, H2) + Frontend (React) starten über `docker compose up -d` und
zeigen den Produktkatalog. Umgesetzt: Schichtenarchitektur (`api → core → data`) mit ArchUnit-Test,
Katalog, Suche, Angebote, Abholslots, Checkout; Frontend feature-based mit TanStack Query;
Seed-Daten (~500 Produkte, In-Memory); Tests für Backend (JUnit 5) und Frontend (vitest); CI.
