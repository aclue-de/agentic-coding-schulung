# Architecture Decision Records (ADR)

Dieser Ordner hält die Architektur-Entscheidungen von MarketBasket als [MADR](https://adr.github.io/madr/)
(**M**arkdown **A**rchitectural **D**ecision **R**ecords, v4) fest. Ein **ADR** ist das *Artefakt*
(eine Entscheidung samt Kontext & Konsequenzen). Der **RFC** ist der *Prozess*, sie im Team zu beschließen.

## Index

| ADR | Titel | Status |
|---|---|---|
| [0000](0000-template.md) | Template | — |
| [0001](0001-backend-stack-java-spring.md) | Backend-Stack: Java 21 + Spring Boot 3.3 + Gradle | accepted |
| [0002](0002-schichtenarchitektur.md) | Schichtenarchitektur (Backend) & Projektstruktur (Frontend) | accepted |
| [0003](0003-ort-der-slot-reservierung.md) | Ort der Slot-Reservierung | accepted |
| [0004](0004-preis-und-steuermodell.md) | Preis- und Steuermodell (Umsatzsteuer) | accepted |
| [0005](0005-katalog-query.md) | Katalog-Query (Filter/Sort/Pagination, URL-Zustand) | accepted |

## Prozess: ADR als Pull Request (= RFC)

1. Neue Grundsatzentscheidung nötig? → `0000-template.md` nach `NNNN-kurz-titel.md` kopieren, Status `proposed`.
2. Eigenen Branch `adr/NNNN-kurz-titel`, committen, Pull Request eröffnen, **Label `rfc`**.
3. Das Team kommentiert im PR — der Kommentarthread **ist** das „Request for Comments".
4. Konsens (Regel: **2 Approvals** oder explizite **Timebox**) → Status auf `accepted`, PR mergen.
5. Ablehnung ist ein gültiges Ergebnis: Status `rejected`, bleibt als Historie erhalten.

Der ADR-PR ändert **nur** `docs/adr/` — kein Anwendungscode. So bleibt die Entscheidung von der
Umsetzung getrennt. Lebenszyklus der Status: `proposed → accepted → superseded/deprecated` (oder `rejected`).
