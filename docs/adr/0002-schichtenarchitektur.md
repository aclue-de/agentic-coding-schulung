---
status: accepted
date: 2026-08-22
decision-makers: [Team MarketBasket]
consulted: [Architektur-Gilde]
informed: [alle Teams]
---

# ADR-0002: Schichtenarchitektur (Backend) & Projektstruktur (Frontend)

## Kontext und Problemstellung

MarketBasket braucht eine einheitliche Architektur, bevor der Code entsteht — als Referenz für den
sauberen Produkt-/Katalog-Code und als Kontrastfolie für die Legacy-Teile (Preis-/Checkout-Code).
Zwei Fragen: (1) Wie strukturieren wir das Backend (Schichten, Objekttypen, Wiederverwendung)?
(2) Wie das Frontend?

## Entscheidungstreiber

- Klare Trennung von API-Vertrag, Domäne und Persistenz (Testbarkeit, Wartbarkeit).
- Wiederverwendung über generische Basis-Bausteine.
- Didaktische Nachvollziehbarkeit (das Projekt ist Schulungsmaterial).
- Symmetrie zum Frontend nur, wo sie hilft.

## Betrachtete Optionen

- Backend-Struktur: **layer-first** vs. feature-first.
- Mapping: **etablierter Mapper (MapStruct)** vs. handgeschriebene Mapper.
- Frontend-Datenschicht: **TanStack Query** vs. eigene fetch-Hooks.

## Entscheidung

**Backend — strikte Schichten** `api → core → data` (Controller → Service → Repository).
Abhängigkeiten zeigen **nur nach unten**, azyklisch und **ohne Durchgreifen** (`api` sieht `data` nie),
per ArchUnit `layeredArchitecture` erzwungen. Drei getrennte Objektwelten:
- `api`: **Request/Reply** (Contract) · `core`: **Model** + Business-Logik · `data`: **Entity**.
- **Drei Layer-Ordner** in *einem* Modul: `api/` (`controller`, `contract`, `mapper`), `core/` (`service`, `model`, `mapper`), `data/` (`repository`, `entity`). Die Basis-Bausteine liegen je Layer.
- **Program to interfaces:** der Controller hängt am `CrudService`-Interface (nur Models), nicht an der Implementierung (`ProductServiceImpl`) — so bleibt die Entity aus dem `api` heraus.
- Mapping mit **MapStruct**: `Contract ↔ Model` im `api`, `Model ↔ Entity` im `core`; konkrete Mapper erweitern die generischen `Base…Mapper`-Interfaces.

**Frontend — feature-based** (`features/<name>/{components,hooks,api,types}`) mit `shared/` für
generische, kleinteilige Bausteine; **Server-State über TanStack Query**.

Details/Diagramme: [`docs/architecture.md`](../architecture.md).

## Konsequenzen

- Gut: klare Verantwortlichkeiten; der Service bleibt frei von HTTP- und JPA-Belangen; generische Basis spart Boilerplate.
- Gut: MapStruct hält das Mapping deklarativ und zur Compile-Zeit geprüft.
- Schlecht: layer-first verteilt ein Feature über mehrere Packages (weniger Kohäsion pro Feature).
- Schlecht: generische Basisklassen + drei Objektwelten sind mehr Struktur „auf einmal" — bewusst in Kauf genommen, da Referenz-Charakter.
- Der Preis-/Checkout-Code (`PriceCalculator`) verletzt diese Architektur an genau einer Stelle bewusst — Übungsziel, kein Versehen.

## Pro/Contra der Optionen

### Backend layer-first (gewählt)
- Gut: klare Schicht-Sicht, vertraut. Schlecht: Feature quer über Packages verteilt.
### Backend feature-first (verworfen)
- Gut: hohe Kohäsion je Feature. Schlecht: hier nicht gewünscht.
### MapStruct (gewählt) vs. handgeschrieben (verworfen)
- Gut: weniger Boilerplate, etablierter Standard. Schlecht: Annotation-Processing (Magie) — durch generische Base-Interfaces abgemildert.
### TanStack Query (gewählt)
- Gut: Caching/State-Handling out of the box. Schlecht: eine Dependency mehr — akzeptiert.
