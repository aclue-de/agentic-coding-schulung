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

## Projekt starten

Es gibt **zwei Wege**. Nimm Weg 1 — Weg 2 ist nur für Rechner, auf denen JDK und Node ohnehin liegen.

---

## Weg 1 (Standard): über Docker

### Voraussetzungen

- **Docker**
- **Claude Code** (eingerichtet und lauffähig)

**Mehr nicht.** Kein Java, kein Gradle, kein Node auf deinem Rechner — das steckt alles im Container.

### Starten

```bash
docker compose up -d
```

- **Backend:** <http://localhost:8081/api/products> → JSON mit Produkten
- **Frontend:** <http://localhost:5173>

Der **erste** Start dauert ein paar Minuten (Gradle und die npm-Pakete werden einmalig geladen), danach
liegen sie in Docker-Volumes und der Start geht schnell.

### Tests

```bash
docker compose exec backend ./gradlew test     # Backend (JUnit 5 + AssertJ)
docker compose exec frontend npm test          # Frontend (vitest)
```

### Nützlich

```bash
docker compose logs -f backend    # Backend-Logs (bis "Started MarketBasketApplication")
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

**Lokal lauffähig:** Backend (Spring Boot, H2) + Frontend (React) starten und zeigen den Produktkatalog.
Umgesetzt: Schichtenarchitektur (`api → core → data`), `Product`-Feature über alle Layer, ArchUnit-Test,
Frontend-Gerüst (feature-based, TanStack Query).
Offen: weitere Features, die gepflanzten Bugs/Fallen, echte Seed-Daten, CI und die `.claude/`-Ausstattung.
