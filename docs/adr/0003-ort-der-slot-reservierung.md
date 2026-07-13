---
status: accepted
date: 2026-09-05
decision-makers: [Team MarketBasket]
consulted: [Architektur-Gilde]
informed: [alle Teams]
---

# ADR-0003: Ort der Slot-Reservierung

> **ADR = das *Warum* der Entscheidung.** Der detaillierte, testbare **Kontrakt** (`GET /slots`,
> `POST /reservations`, Statuscodes, Objektmodell, Race Condition) steht in der Spec
> [`docs/specs/abholfenster.md`](../specs/abholfenster.md).

## Kontext und Problemstellung

Feature #1 (Abholfenster-Reservierung) braucht ein Zuhause. Eine Reservierung verknüpft einen
**persistierten Warenkorb** mit einem **Abholfenster** und prüft dabei dessen **Restkapazität** — bei
Nebenläufigkeit darf kein Fenster überbucht werden. Frage: Lebt diese Logik als **Modul im bestehenden
Spring-Boot-Monolithen** (im `core`, neben Checkout) oder als **eigener `fulfillment-service`**?

## Entscheidungstreiber

- **Transaktionsgrenzen:** Kapazität prüfen + Warenkorb persistieren + Reservierung anlegen gehört in **eine** DB-Transaktion (Pessimistic Lock auf die Slot-Zeile). Über einen Service-Schnitt hinweg bräuchte man verteilte Transaktionen / Saga.
- **Datenlokalität:** Slot, Cart und Product liegen in **derselben** Datenbank.
- **Team-Ownership & Deploy-Kadenz:** aktuell ein Team, ein Deployment.
- **Didaktik/Einfachheit:** Es ist eine Agentic-AI-Schulung, keine Microservice-Schulung — Struktur nur, wo sie trägt.

## Betrachtete Optionen

1. **Modul im Monolithen** (`core.slot`) mit klarer Modulgrenze.
2. **Eigener `fulfillment-service`** (separates Deployment, eigene DB, Aufruf über die API).
3. **Modularer Monolith** — eigenes `fulfillment`-Modul mit harter Grenze, aber gleicher Deploy-Einheit (Mittelweg).

## Entscheidung

Gewählt: **Modul im Monolithen (Option 1, umgesetzt im Geist von Option 3)** — die Reservierung lebt im
`core.slot`-Modul des geschichteten Backends, mit sauberer Modulgrenze, weil sie **starke Transaktions-
und Datenlokalität** mit Cart und Slot hat und ein eigener Service **verteilte Transaktionen** erzwingen
würde, ohne heute einen Nutzen zu liefern.

## Konsequenzen

- Gut: **atomare** Kapazitätsprüfung per DB-Lock — kein Überbuchen, keine verteilte Transaktion.
- Gut: einfacher Betrieb, ein Deployment; die klare Modulgrenze hält eine spätere Extraktion offen.
- Schlecht: Fulfillment skaliert und deployt **nicht** unabhängig von Katalog/Checkout.
- Folge-Entscheidung: Ein **superseding ADR** wird fällig, sobald Fulfillment ein eigener Bounded Context mit eigenem Team, eigener Last oder unabhängigem Deploy wird — dann Extraktion in `fulfillment-service` **plus** Outbox/Saga für die Cart↔Slot-Konsistenz.

## Pro/Contra der Optionen

### Option 1 — Modul im Monolithen (gewählt)
- Gut: eine Transaktion, Pessimistic Lock, Einfachheit, Datenlokalität. Schlecht: kein unabhängiges Deploy/Scaling.

### Option 2 — Eigener `fulfillment-service` (verworfen)
- Gut: unabhängiges Ownership, Deploy und Scaling. Schlecht: verteilte Transaktion/Saga, Betriebsaufwand, für die aktuelle Last überdimensioniert.

### Option 3 — Modularer Monolith (teilweise übernommen)
- Gut: harte Modulgrenze jetzt, leichte Extraktion später. Schlecht: Grenze muss diszipliniert gehalten werden (ArchUnit hilft).
