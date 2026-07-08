---
status: accepted
date: 2026-08-22
decision-makers: [Team MarktKorb]
consulted: [Architektur-Gilde]
informed: [alle Teams]
---

# ADR-0002: Schichtenarchitektur (Backend) & Projektstruktur (Frontend)

## Kontext und Problemstellung

MarktKorb braucht eine einheitliche Architektur, bevor der Code entsteht — als Referenz für den
sauberen `catalog-service` und als Kontrastfolie für die Legacy-Teile im `checkout-service`.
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

**Backend — strikte Schichten** `Controller → Service → Repository` (Controller nie direkt zum
Repository, per ArchUnit erzwungen), mit drei getrennten Objektwelten:
- Controller: **Request/Reply** (Contract) · Service: **Model** + Business-Logik · Repository: **Entity**.
- **Layer-first** organisiert (`controller/`, `service/`, `repository/`, `contract/`, `model/`, `entity/`, `mapper/`, `common/`).
- Gemeinsame **Base Abstract Classes** in `common/` (`BaseEntity`, `BaseModel`, `AbstractController`, `AbstractService`, `BaseRepository`, `BaseMapper`, `BaseContractMapper`).
- Mapping mit **MapStruct**; konkrete Mapper erweitern die generischen `Base…Mapper`-Interfaces.

**Frontend — feature-based** (`features/<name>/{components,hooks,api,types}`) mit `shared/` für
generische, kleinteilige Bausteine; **Server-State über TanStack Query**.

Details/Diagramme: [`docs/architecture.md`](../architecture.md).

## Konsequenzen

- Gut: klare Verantwortlichkeiten; der Service bleibt frei von HTTP- und JPA-Belangen; generische Basis spart Boilerplate.
- Gut: MapStruct hält das Mapping deklarativ und zur Compile-Zeit geprüft.
- Schlecht: layer-first verteilt ein Feature über mehrere Packages (weniger Kohäsion pro Feature).
- Schlecht: generische Basisklassen + drei Objektwelten sind mehr Struktur „auf einmal" — bewusst in Kauf genommen, da Referenz-Charakter.
- Der `checkout-service` verletzt diese Architektur an genau einer Stelle bewusst (`PriceCalculator`) — Übungsziel, kein Versehen.

## Pro/Contra der Optionen

### Backend layer-first (gewählt)
- Gut: klare Schicht-Sicht, vertraut. Schlecht: Feature quer über Packages verteilt.
### Backend feature-first (verworfen)
- Gut: hohe Kohäsion je Feature. Schlecht: hier nicht gewünscht.
### MapStruct (gewählt) vs. handgeschrieben (verworfen)
- Gut: weniger Boilerplate, etablierter Standard. Schlecht: Annotation-Processing (Magie) — durch generische Base-Interfaces abgemildert.
### TanStack Query (gewählt)
- Gut: Caching/State-Handling out of the box. Schlecht: eine Dependency mehr — akzeptiert.
