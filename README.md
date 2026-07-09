# MarketBasket

Click-&-Collect-Supermarkt — **Übungsprojekt** für das AI-Enablement-Training (1 Tag).
Bewusst präpariert: sauberer Referenz-Code (Produkte/Katalog), absichtlich vermurkster Legacy-Code (Preise/Checkout),
gepflanzte Bugs, Fallen und ein Backlog, an dem die Schulungsinhalte hands-on auftauchen.

## Stack

- **Backend:** Java 21, Spring Boot 3.3, **Gradle** (Single-Project)
- **Frontend:** React 18 + TypeScript + Vite
- **Persistenz:** H2 (In-Memory) als Standard fürs lokale Entwickeln; PostgreSQL 16 optional via Docker Compose (Profil `postgres`)
- **Package-Wurzel:** `de.rewe.marketbasket`

## Aufbau

| Ordner | Rolle |
|---|---|
| `backend/` | Spring-Boot-App (Java 21): drei Layer-Ordner `api → core → data` (Controller → Service → Repository). Abhängigkeiten nur nach unten, kein Durchgreifen — per ArchUnit erzwungen. Produkt-/Katalog-Code = saubere Referenz, Preis-/Checkout-Code = bewusst Legacy. |
| `frontend/` | React 18 + TypeScript + Vite: Produktliste, Filter, Checkout |

## Projekt starten

### Voraussetzungen
- **JDK 21** (z. B. [Eclipse Temurin](https://adoptium.net/)) — fürs Backend
- **Node 20+** — fürs Frontend
- *(optional)* **Docker Desktop** — nur, wenn du statt H2 die echte PostgreSQL nutzen willst

### 1 · Backend (Spring Boot · Port 8081)

Standard-Datenbank ist eine **In-Memory-H2** — kein Docker nötig; beim Start werden ein paar Beispielprodukte angelegt.

**Terminal:**
```powershell
cd backend
.\gradlew.bat bootRun        # Linux/macOS: ./gradlew bootRun
```

**Oder in IntelliJ IDEA:** den Ordner `backend/` öffnen → `MarketBasketApplication` mit ▶ starten (kein Profil nötig).

Fertig, sobald im Log **`Started MarketBasketApplication`** steht. Schnelltest: <http://localhost:8081/api/products> liefert JSON mit Produkten.

> **Konfiguration:** Alle Werte sind per Env-Variable überschreibbar (Defaults = lokaler H2-Lauf) — Backend-Variablen siehe [AGENTS.md](AGENTS.md), Frontend siehe [frontend/.env.example](frontend/.env.example).

<details>
<summary>Variante: mit PostgreSQL statt H2</summary>

```powershell
docker compose up -d postgres     # im Repo-Root
cd backend
.\gradlew.bat bootRun --args='--spring.profiles.active=postgres'
```
</details>

### 2 · Frontend (React/Vite · Port 5173)

```powershell
cd frontend
npm install        # nur beim ersten Mal
npm run dev
```

Öffnet auf <http://localhost:5173> und leitet `/api` automatisch an das Backend (:8081) weiter.

### Reihenfolge

Erst das **Backend** starten (bis `Started MarketBasketApplication`), dann das **Frontend** — sonst zeigt die Seite kurz „Produkte konnten nicht geladen werden".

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
