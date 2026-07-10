---
name: conventions
description: MarketBasket-Code-Konventionen prüfen und anwenden (Java, Schichten, Tests, Money)
---

Prüfe den geänderten Code gegen die MarketBasket-Konventionen und schlage **max. 3** konkrete
Verbesserungen mit Begründung (Datei:Zeile) vor. **Ändere nichts ungefragt.**

Regeln:
- **Geld:** `BigDecimal`, kaufmännische Rundung (`HALF_UP`) auf 2 Stellen — nie `double`/`float`.
- **Java:** Konstruktor-Injection (keine Field-Injection); Wert-/Ergebnisobjekte als `record` (immutable).
- **Schichten:** `api → core → data`, nur nach unten (kein Durchgreifen); Controller hängen am
  Service-**Interface**, nie an einer Entity.
- **Tests:** JUnit 5 + AssertJ; ein Test beschreibt **genau ein** Verhalten; sprechender Name.
- **API-first:** neue Endpunkte zuerst in `backend/api/openapi.yaml`, dann implementieren.
- **Sprache:** Code + Kommentare Englisch; UI-Text/Produktnamen Deutsch mit **echten Umlauten**.
