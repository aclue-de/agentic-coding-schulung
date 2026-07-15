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

```mermaid
flowchart LR
    subgraph host["Dein Rechner"]
        cc["Claude Code<br/>(dein Agent)"]
        src["Quellcode"]
    end
    subgraph cont["Container — docker compose"]
        be["backend · JDK 21 · :8081"]
        fe["frontend · Node 20 · :5173"]
    end
    cc -- "Befehle (docker compose exec)" --> be
    be -- "Ergebnisse" --> cc
    src -. "gemountet (bind mount)" .-> be
    src -. "gemountet" .-> fe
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
> fehl — dort ist kein Java. Build- und Test-Befehle gehen in diesem Repo deshalb **immer über
> Docker**. Sag deinem Agenten das, sonst läuft er ins Leere.

*(Genau deshalb gibt es hier auch **keinen Devcontainer**: Der würde das JDK an einen Ort legen, an den
dein Agent — der auf deinem Rechner läuft — nicht herankommt. Er könnte dann Code schreiben, aber
keine Tests ausführen.)*

---

## Projekt starten

Standardweg ist **Docker** (Weg 1). **Weg 2** startet die App direkt auf dem Rechner und lohnt nur,
wenn JDK 21 und Node 20 dort ohnehin installiert sind.

---

## Weg 1 (Standard): über Docker

### Voraussetzungen

- **Docker** — mit **mindestens 4 GB RAM** für die Container (Docker Desktop → Settings → Resources).
  Backend und Frontend laufen parallel; bei knappem Speicher bricht der Backend-Container beim ersten
  Build kommentarlos ab (Exit 137).
- **Claude Code** (eingerichtet und lauffähig)
- **Node** — nur, falls du die Guardrail-Hooks nutzen willst (`protect-tests`, `secret-scan`). Sie laufen
  als `node …` auf **deinem Rechner**, nicht im Container. Wer Claude Code per `npm` installiert hat, hat
  Node ohnehin. **Für die App selbst (bauen/starten/testen) brauchst du kein Node** — das steckt im Container.

Um die App zu bauen, zu starten und zu testen, brauchst du **kein Java und kein Gradle** auf deinem
Rechner — das steckt alles im Container.

> **Vor der Schulung einmal vorwärmen:** Der erste Start lädt mehrere hundert MB (zwei Images, Gradle,
> alle Abhängigkeiten). Ohne Netz geht **nichts**. Fahr das Repo einmal auf einem Referenzrechner mit
> gutem Netz hoch (`docker compose up`), dann liegen die Images lokal und der Schulungstag hängt nicht
> am WLAN.

### Starten

```bash
docker compose up -d
```

- **Backend:** <http://localhost:8081/api/products> → JSON mit Produkten
- **Frontend:** <http://localhost:5173>
- **API-Doku (Swagger UI):** <http://localhost:8081/api/swagger-ui.html>
- **OpenAPI-Spec (generiert):** <http://localhost:8081/api/v3/api-docs>

> **Erster Start — bitte kurz Geduld:** Er dauert ein paar Minuten (Gradle und die npm-Pakete werden
> einmalig geladen), danach liegen sie in Docker-Volumes und der Start geht schnell. **Warte, bis in den
> Logs `Started MarketBasketApplication` steht**, bevor du die App öffnest:
> ```bash
> docker compose logs -f backend
> ```
> Öffnest du `:5173` vorher, ist das Frontend zwar schon da, aber der `/api`-Proxy findet das Backend
> noch nicht → der Katalog bleibt leer. Dann einfach **die Seite neu laden**, sobald das Backend oben ist.

> **Port belegt?** 5173 (Vite) oder 8081 sind evtl. schon in Benutzung. Dann mit anderem Host-Port starten:
> ```bash
> FRONTEND_PORT=15173 BACKEND_PORT=18081 docker compose up -d
> ```
> (In den Containern bleiben die Ports gleich; nur die Host-Seite ändert sich.)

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

Schlägt ein Befehl fehl, weil Java oder Node auf dem Rechner fehlen, ist **Docker der richtige Weg** —
nicht das nachträgliche Installieren von Java:

```bash
docker compose exec backend ./gradlew test
```

---

## Fallback: Claude Code im Container

Für Rechner, auf denen **Claude Code nicht auf dem Host** installiert werden kann. Dann läuft der Agent
in einem eigenen Container mit — er editiert denselben Quellcode und steuert `backend`/`frontend` über
denselben Docker-Socket (`docker compose exec …`) und das Compose-Netz (`http://backend:8081`).

> **Nur nötig, wenn kein Claude Code auf dem Host liegt.** Wer es hat, ignoriert diesen Abschnitt.

**Einrichten:**

```bash
cp .env.example .env
# .env öffnen und ANTHROPIC_API_KEY eintragen (dein Anthropic-API-Key)
```

Der Key steht **nur** in der `.env` — die ist in `.gitignore` und landet nie im Repo.

**Starten & einsteigen:**

```bash
docker compose -f docker-compose.yml -f docker-compose.agent.yml up -d --build
docker compose -f docker-compose.yml -f docker-compose.agent.yml exec agent bash
# im Container:
claude
```

Im Agent-Container gelten **dieselben Befehle** wie in [`AGENTS.md`](AGENTS.md) — `docker compose exec
backend ./gradlew test`, `docker compose restart backend`, `curl http://backend:8081/api/products`. Die
Guardrail-Hooks laufen, weil der Container Node enthält.

> **Sicherheitshinweis:** Der Agent-Container bekommt den **Docker-Socket** des Hosts. Das ist nötig,
> damit er `backend`/`frontend` steuern kann — gibt ihm aber weitreichende Rechte auf dem Host. Nutze den
> Fallback nur auf deinem eigenen Rechner. Der API-Key umgeht ein evtl. vorhandenes Vertex-Setup.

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
