# MarketBasket — Agent-Instruktionen

Click-&-Collect-Supermarkt für einen Handelskunden. Domänennah, bewusst als Trainingsprojekt gebaut.
Dieser Regelsatz folgt dem offenen [AGENTS.md](https://agents.md)-Standard und gilt für alle Coding-Agents.

## Architektur
- `backend` (Java 21, Spring Boot 3.3): **eine** Spring-Boot-App, drei Layer-Ordner `api → core → data` (Controller → Service → Repository). Abhängigkeiten nur nach unten, **kein Durchgreifen** (`api` sieht `data` nie, per ArchUnit `layeredArchitecture` erzwungen). Der Controller hängt am Service-**Interface** (`CrudService`), nicht an der Impl. Domäne: Produkte, Angebote, Suche, Warenkorb, Preise, Reservierung.
- Kontrast **innerhalb** der App: Produkt-/Katalog-Code = saubere Referenz; Preis-/Checkout-Code (`PriceCalculator`) = bewusst „Legacy".
- `frontend` (React 18, TypeScript, Vite): Produktliste, Filter, Checkout.
- Build: **Gradle** (Single-Project; der Gradle-Wrapper lädt Gradle selbst). Persistenz: **H2 in-memory** — keine Datenbank nötig, kein Profil. **Laufzeit: Docker Compose** (siehe Befehle unten).

## Konventionen
- **Geld:** immer `BigDecimal`, kaufmännische Rundung (`RoundingMode.HALF_UP`) auf 2 Nachkommastellen. **Nie `double`** für Geldbeträge.
- **Java:** Konstruktor-Injection (keine Field-Injection). Wert-/Ergebnisobjekte als `record` (immutable).
- **Tests:** JUnit 5 + AssertJ. Ein Test beschreibt **genau ein** Verhalten; sprechender Testname.
- **API-first:** Neue Endpunkte **zuerst** in `backend/api/openapi.yaml` beschreiben, dann implementieren.
  Es gibt **zwei** OpenAPI-Beschreibungen — nicht verwechseln:
  - `backend/api/openapi.yaml` = **handgepflegter Contract**, die **Quelle der Wahrheit**.
  - `/api/v3/api-docs` (Swagger UI: `/api/swagger-ui.html`) = **aus dem Code generiert**, also das, was der Server **tatsächlich** ausliefert.

  Beide werden **nicht** automatisch synchron gehalten.
- **Commits:** klein und fokussiert — eine inhaltliche Änderung pro Commit.

## Befehle

Es gibt **zwei Wege**. Nimm **Weg 1 (Docker)** — er läuft auf jeder Maschine gleich.
Weg 2 funktioniert nur, wenn JDK 21 und Node 20 lokal installiert sind.

### Weg 1 (Standard): über Docker
> Setzt **nur Docker** voraus — kein Java, kein Node, kein Gradle auf dem Rechner.

- **App starten:** `docker compose up -d` → Backend `:8081`, Frontend `:5173`
- **Backend — nur Tests:** `docker compose exec backend ./gradlew test`
- **Backend — Build + Test:** `docker compose exec backend ./gradlew build`
- **Frontend — Tests:** `docker compose exec frontend npm test`
- **Backend neu starten:** `docker compose restart backend`
- **Logs:** `docker compose logs -f backend` · **Stoppen:** `docker compose down`

Der Quellcode ist in die Container gemountet, ein Image-Rebuild ist nie nötig. Ob eine Änderung
**wirkt**, hängt aber am Prozess:

- **Frontend:** Vite lädt automatisch neu — nichts zu tun.
- **Backend:** `bootRun` kompiliert **nur einmal, beim Start**. Nach jeder Änderung an Java-Code
  oder `build.gradle` → **`docker compose restart backend`**. Sonst läuft weiter der alte Stand,
  und du debuggst einen Fix, der längst richtig ist.
- **Tests brauchen keinen Neustart** — `./gradlew test` und `npm test` kompilieren immer frisch.

### Weg 2 (Fallback): direkt auf dem Rechner
> Setzt **JDK 21** und **Node 20** voraus. **Gradle wird nicht gebraucht** — der Wrapper lädt es selbst.

- **Backend starten:** `cd backend && ./gradlew bootRun`
- **Backend — Tests:** `cd backend && ./gradlew test`
- **Frontend — einmalig installieren:** `npm --prefix frontend install`
- **Frontend starten:** `npm --prefix frontend run dev`
- **Frontend — Tests:** `npm --prefix frontend test`

> **Regel:** Schlägt ein Befehl fehl, weil Java oder Node fehlen → **auf Weg 1 (Docker) wechseln**,
> nicht versuchen, etwas zu installieren.

## Guardrails

`.claude/hooks/` enthält zwei Hooks, die bei jedem `Edit`/`Write` laufen:

- **`protect-tests`** — verweigert Änderungen an **bestehenden** Tests. Repariere den Produktivcode,
  nicht den Test. Einen **neuen** Test anzulegen ist erlaubt (der „Rot"-Schritt von TDD).
- **`secret-scan`** — schlägt an, wenn ein Secret in den Code wandert.

> **Voraussetzung:** Diese Hooks laufen als `node …` **auf dem Rechner**, nicht im Container — sie
> brauchen also ein `node` im PATH. Ohne Node melden sie bei jedem Edit einen Fehler und die
> Guardrails greifen nicht. (Für die App selbst brauchst du weiterhin kein Node — nur für die Hooks.)

## Konfiguration (Env-Variablen)

Alle Laufzeitwerte sind per Env-Variable überschreibbar; die Defaults halten den Zero-Config-Lauf.

**Backend** (Spring bindet sie nativ; Defaults in `application*.yml`):

| Variable | Default (H2) | Zweck |
|---|---|---|
| `SERVER_PORT` | `8081` | HTTP-Port |
| `SERVER_SERVLET_CONTEXT_PATH` | `/api` | Basis-Pfad |
| `SPRING_DATASOURCE_URL` | `jdbc:h2:mem:marketbasket;…` | DB-URL |
| `SPRING_DATASOURCE_USERNAME` | `sa` | DB-User |
| `SPRING_DATASOURCE_PASSWORD` | *(leer)* | DB-Passwort |
| `SPRING_JPA_HIBERNATE_DDL_AUTO` | `create-drop` | Schema-Strategie |
| `SPRING_PROFILES_ACTIVE` | *(keins)* | Profil, z. B. `postgres` |
| `MARKETBASKET_MIN_ORDER_CENTS` | `1000` | Mindestbestellwert in Cent (Grenze inklusive) |

**Frontend** (Vite, `VITE_`-Präfix): `VITE_API_BASE_URL`, `VITE_DEV_PORT`, `VITE_DEV_PROXY_TARGET` — siehe [`frontend/.env.example`](frontend/.env.example).
