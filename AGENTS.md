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
- **API-first:** Neue Endpunkte zuerst in `backend/api/openapi.yaml`, dann implementieren.
- **Commits:** klein und fokussiert — eine inhaltliche Änderung pro Commit.

## Befehle — **alles läuft über Docker**

> **Wichtig:** Auf dem Rechner ist **kein Java und kein Node installiert**. Ein direkter Aufruf von
> `./gradlew` oder `npm` schlägt deshalb fehl. **Jeder** Build-, Test- und Start-Befehl geht über
> `docker compose` (aus dem Repo-Root).

- **App starten:** `docker compose up -d` → Backend `:8081`, Frontend `:5173`
- **Backend — nur Tests:** `docker compose exec backend ./gradlew test`
- **Backend — Build + Test:** `docker compose exec backend ./gradlew build`
- **Frontend — Tests:** `docker compose exec frontend npm test`
- **Logs:** `docker compose logs -f backend`
- **Stoppen:** `docker compose down`

Der Quellcode ist in die Container gemountet — Änderungen wirken **sofort**, ohne Rebuild.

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
