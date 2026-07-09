# MarketBasket — Agent-Instruktionen

Click-&-Collect-Supermarkt für einen Handelskunden. Domänennah, bewusst als Trainingsprojekt gebaut.
Dieser Regelsatz folgt dem offenen [AGENTS.md](https://agents.md)-Standard und gilt für alle Coding-Agents.

## Architektur
- `backend` (Java 21, Spring Boot 3.3): **eine** Spring-Boot-App, drei Layer-Ordner `api → core → data` (Controller → Service → Repository). Abhängigkeiten nur nach unten, **kein Durchgreifen** (`api` sieht `data` nie, per ArchUnit `layeredArchitecture` erzwungen). Der Controller hängt am Service-**Interface** (`CrudService`), nicht an der Impl. Domäne: Produkte, Angebote, Suche, Warenkorb, Preise, Reservierung.
- Kontrast **innerhalb** der App: Produkt-/Katalog-Code = saubere Referenz; Preis-/Checkout-Code (`PriceCalculator`) = bewusst „Legacy".
- `frontend` (React 18, TypeScript, Vite): Produktliste, Filter, Checkout.
- Build: **Gradle** (Single-Project, `./gradlew` im Ordner `backend/`). Persistenz: PostgreSQL 16 (lokal H2 via Profil `local`).

## Konventionen
- **Geld:** immer `BigDecimal`, kaufmännische Rundung (`RoundingMode.HALF_UP`) auf 2 Nachkommastellen. **Nie `double`** für Geldbeträge.
- **Java:** Konstruktor-Injection (keine Field-Injection). Wert-/Ergebnisobjekte als `record` (immutable).
- **Tests:** JUnit 5 + AssertJ. Ein Test beschreibt **genau ein** Verhalten; sprechender Testname.
- **API-first:** Neue Endpunkte zuerst in `api/openapi.yaml`, dann implementieren.
- **Commits:** klein und fokussiert — eine inhaltliche Änderung pro Commit.

## Befehle (Backend-Kommandos im Ordner `backend/`)
- Build + Test: `./gradlew build`
- Nur Tests: `./gradlew test`
- Lokal starten (H2, Standard, kein Docker): `./gradlew bootRun`
- Mit PostgreSQL: `docker compose up -d postgres` (Repo-Root), dann `./gradlew bootRun --args='--spring.profiles.active=postgres'`
- Frontend-Devserver (Repo-Root): `npm --prefix frontend run dev`
