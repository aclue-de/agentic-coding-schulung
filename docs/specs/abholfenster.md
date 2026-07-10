# Spec: Abholfenster wählen & reservieren

> Leichtgewichtige Spec (spec-kit-kompatibel). Umsetzt Issue #1, Architekturentscheidung in
> [ADR-0003](../adr/0003-ort-der-slot-reservierung.md). **Plan reviewen ist billiger als Diff reviewen.**

## Problem / Ziel

Für Click & Collect muss der Kunde beim Checkout ein **freies Abholfenster** wählen und **reservieren**. Eine
Reservierung verknüpft einen **Warenkorb** mit einem **Slot** und darf dessen **Restkapazität** nie
überschreiten — auch nicht, wenn zwei Kunden **gleichzeitig** den letzten Platz greifen. Issue #1.

## Nutzer & Nutzen

Kunden sehen die freien Slots der nächsten Tage mit Restkapazität, wählen einen und bekommen die Bestellung zu
einem festen Zeitpunkt bereitgestellt. Der Betreiber überbucht kein Fenster.

## Anforderungen

- **Muss:** Freie Slots werden mit **Restkapazität** angezeigt (`GET /slots`); ein voller Slot ist nicht wählbar.
- **Muss:** Ein Slot lässt sich reservieren (`POST /reservations`); die Restkapazität sinkt um 1.
- **Muss:** Eine Reservierung ist einem **persistierten Warenkorb** zugeordnet (der Warenkorb ist bis dahin nur client-seitig).
- **Muss:** Bei **Nebenläufigkeit** wird nicht überbucht — die Kapazitätsprüfung ist **atomar** (Pessimistic Lock, eine Transaktion).
- **Muss:** Restkapazität wird **berechnet** (`Kapazität − Reservierungen`), nicht als Zähler am Slot geführt.
- **Muss:** Slot-Liste **ohne N+1** — die Reservierungszahl je Slot über **eine** gruppierte Query, nicht pro Slot.
- **Muss:** Zeitpunkte als `Instant` (UTC) gespeichert, in **Europe/Berlin** angezeigt; Tests sind **deterministisch** (fixe `Instant`s, kein `now()` — sonst flaky, vgl. #4).
- **Soll:** Reservieren setzt den **Mindestbestellwert** durch (→ #11): unter Grenze `422`.
- **Nicht-Ziel:** Bezahlung/Zahlungsabwicklung; Ändern/Stornieren einer Reservierung; Slot-Verwaltung durch den Betreiber; Warteliste bei vollen Slots.

## Kontrakt

**`GET /slots`** — freie Abholfenster ab jetzt, aufsteigend nach Startzeit.

Antwort — Liste `SlotReply`:
```json
{ "id": 42, "startsAt": "2026-07-11T08:00:00Z", "endsAt": "2026-07-11T10:00:00Z",
  "capacity": 5, "remainingCapacity": 2 }
```

**`POST /reservations`** — reserviert einen Slot für einen Warenkorb.

Request — `ReservationRequest`:
```json
{ "slotId": 42, "items": [ { "productId": 1, "quantity": 3 } ] }
```

| Fall | Status | Bedeutung |
|---|---|---|
| Erfolg | `201 Created` | `ReservationReply` (u. a. `id`, `slotId`) |
| Slot voll | `409 Conflict` | `SlotFullException` — Restkapazität 0 |
| unter Mindestbestellwert | `422 Unprocessable Entity` | `BelowMinimumOrderException` (→ #11) |
| unbekanntes Produkt / ungültige Eingabe | `400 Bad Request` | `IllegalArgumentException` |

Ablauf beim Reservieren (**eine** Transaktion): Warenkorb aus `items` bauen → Mindestbestellwert prüfen →
Slot-Zeile **mit Schreibsperre** laden (`SELECT … FOR UPDATE`) → Reservierungen **unter der Sperre** zählen →
voll? `409` : Warenkorb persistieren + Reservierung anlegen.

## Akzeptanzkriterien

- [ ] `GET /slots` liefert die freien Slots ab jetzt, aufsteigend, jeweils mit korrekter `remainingCapacity`.
- [ ] Ein Slot mit `remainingCapacity == 0` wird im Frontend **disabled** mit „Ausgebucht" gezeigt (nicht ausgeblendet).
- [ ] `POST /reservations` legt Reservierung + persistierten Warenkorb an (`201`); die Restkapazität des Slots sinkt um 1.
- [ ] Auf den **vollen** Slot reserviert → `409`; Kapazität bleibt unverändert (kein Überbuchen).
- [ ] **Nebenläufigkeit:** Zwei gleichzeitige Reservierungen auf den letzten Platz → genau **eine** erfolgreich, eine `409` (Pessimistic-Lock-Test).
- [ ] Warenkorbwert unter Mindestbestellwert → `422`; Grenze selbst (`== min`) ist zulässig (→ #11).
- [ ] Unbekannte `productId` → `400`.
- [ ] Slot-Liste lädt die Reservierungszahlen in **konstanter** Query-Zahl (kein N+1) — Regressionstest über die Statement-Anzahl.
- [ ] Full-Stack-Integrationstest (`@SpringBootTest`) über `POST /reservations` deckt das Zusammenspiel Controller→Service→Repository ab (Lehre aus Finding F5: gemockte Slice-Tests übersehen Integrationsfehler).
- [ ] `api/openapi.yaml` beschreibt `/slots`, `/reservations`, `SlotReply`, `ReservationRequest`/`ReservationReply` exakt (kein #9-Drift).

## Betroffene Bereiche & Objektmodell (Schichten)

- **`api`:** `SlotController GET /slots`, `ReservationController POST /reservations`; Contracts `SlotReply`,
  `ReservationRequest`, `ReservationReply`; Mapper `Contract↔Model`. `RestExceptionHandler` mappt
  `SlotFullException→409`, `BelowMinimumOrderException→422`, `IllegalArgumentException→400`.
- **`core`:** `SlotService` (freie Slots + berechnete Restkapazität), `ReservationService.reserve(slotId, Map<Long,Integer>)`
  (Warenkorb bauen → Mindestbestellwert → Lock → zählen → anlegen). Models `PickupSlot`, `Reservation`;
  `SlotFullException`, `BelowMinimumOrderException`; `PriceCalculator` liefert den Warenkorbwert für die
  Mindestbestellwert-Prüfung.
- **`data`:** `PickupSlotEntity`, `ReservationEntity`, `CartEntity`/`CartLineEntity`.
  `PickupSlotRepository` mit `findByStartsAtGreaterThanEqualOrderByStartsAtAsc(...)` **und**
  `@Lock(PESSIMISTIC_WRITE) findByIdForUpdate(id)`. `ReservationRepository` mit gruppierter
  `countReservationsPerSlot()` (N+1-frei) und `countByPickupSlot_Id(id)` (unter dem Lock).
- **Frontend:** `SlotPicker`/`SlotCard` (freie Slots, „Ausgebucht" disabled), `ReservationConfirmation`,
  `slotsApi.ts`, Hooks `useSlots`/`useReserve`, `CheckoutPage` als Schrittfluss.
- `api/openapi.yaml`.

> **Schicht-Regel bleibt gewahrt:** `data` kennt nur Entity/Primitive, `core` die Models + Repositories,
> `api` nur Model/Contract — **nie** die Entity. Per ArchUnit erzwungen.

## Offene Fragen / Annahmen

- **Race Condition (der Kern):** „Zählen, prüfen, speichern" ohne Sperre **überbucht** unter Last.
  **Entscheidung:** Pessimistic Write Lock auf die Slot-Zeile (`@Lock(PESSIMISTIC_WRITE)`), Zählen + Anlegen in
  **einer** Transaktion. Optimistic Locking (`@Version`) wurde verworfen: es erkennt den Konflikt erst beim
  Commit und bräuchte eine Retry-Schleife — bei einem knappen letzten Platz unnötig teuer.
- **Warenkorb-Persistenz:** Der Warenkorb ist bis zur Reservierung nur client-seitig (localStorage). Reservieren
  **materialisiert** ihn (`CartEntity` aus `items`) und verknüpft ihn mit der Reservierung — sonst hätte die
  Reservierung keinen Bezug.
- **Zeit & Zeitzone:** `Instant` (UTC) speichern, in Europe/Berlin rendern. Tests dürfen **nicht** von `now()`
  abhängen (Zeitzone/DST → flaky, das #4-Thema); im Test feste `Instant`s.
- **Kapazität berechnet, nicht gezählt:** ein Zähler am Slot wäre ein zweiter, driftender Wahrheitspunkt; die
  Zahl kommt aus `count(reservations)` — konsistent mit der Sperre.

## Architektur-Wirkung

Die Grundsatzfrage — **Modul im Monolithen** (`core.slot`) vs. eigener `fulfillment-service` — ist in
[ADR-0003](../adr/0003-ort-der-slot-reservierung.md) entschieden (accepted): Modul im Monolithen wegen starker
Transaktions- und Datenlokalität; ein eigener Service würde verteilte Transaktionen erzwingen. Diese Spec
verfeinert die Entscheidung zum testbaren Kontrakt.
