# Übungen — was bei jedem Issue gemacht wird und was es zeigt

> Die 14 Issues sind der Stoff der Hands-on-Übung. Jedes zeigt **eine** Fähigkeit von agentic AI beim
> Coding. Diese Seite sagt pro Issue: was zu tun ist, welche Falle drinsteckt, wie `solution` es löst,
> womit man es prüft. Branch-Landkarte: [branches.md](branches.md).

Fast jedes Ticket ist dünn und hat eine Falle, die nicht im Ticket steht. Der naive Prompt („bau das")
erfüllt die Akzeptanzkriterien und tappt in die Falle. Der geübte Weg schiebt den Agenten erst in die
Analyse, dann in den Code. Die Fallen fallen in kleinen Test-/Datenmengen nicht auf — deshalb ist das
Prüfen (Test rot → grün, Query-Zähler, Exploit) der Beweis.

Zwei Issues sind auf `solution` bewusst **offen**: **#8** und **#13**. Ihre „Lösung" ist eine dokumentierte
Entscheidung, kein Code.

---

## #1 — Abholfenster wählen & reservieren `feature`
**Zu tun:** Aus dem 4-Zeilen-Ticket erst einen Plan ziehen (ADR-0003 + Spec), dann per TDD implementieren.
**Zeigt:** Agent als Architektur-Sparringspartner — versteckte Entscheidungen sichtbar machen, bevor Code entsteht.
**Falle:** Die Race Condition steht in keinem Akzeptanzkriterium. „Kapazität sinkt um 1" verführt zu
zählen/prüfen/speichern ohne Sperre — das überbucht den letzten Platz bei gleichzeitigem Zugriff. Zusätzlich:
`LocalSeed` sät keine Slots, `GET /slots` liefert erst `[]`.
**Lösung:** ADR-0003 „Modul im Monolithen"; Sperre per `@Lock(PESSIMISTIC_WRITE)` + `@Transactional`;
Restkapazität berechnet statt gezählt; eine gruppierte Query statt N+1; `Clock` injiziert; voller Slot disabled.
**Prüfen:** `ReservationConcurrencyTest` — 2 Threads, capacity=1 → genau 1 Erfolg.

## #2 — Staffelrabatt wird falsch gerundet `bug`
**Zu tun:** Die Git-Historie der Datei durchgehen (log/blame), den Bug belegen, per rotem Test fixen.
**Zeigt:** Agent als Analytiker — Commit-Messages sind Behauptungen, der Diff ist die Wahrheit.
**Falle:** Der Commit `fix: Staffelrabatt korrekt runden` hat den Bug eingebaut (BigDecimal HALF_UP →
`double` + `Math.round`). Ein als `style:` getarnter Commit ändert still `>= 6` auf `>= 5`. Wer nur das
Ticket liest, fixt die Rundung und übersieht die zweite Regression. Die im Ticket genannte Methode
`applyTierDiscount` gibt es nicht — der echte Ort ist `calculateTotalCents`.
**Lösung:** Ganzzahlige Cent, HALF_UP je Zeile (`discountCents`), Staffelgrenze wieder `>= 6`.
**Prüfen:** `PriceCalculatorTest` — 3×(890×3) ergibt 7608 (der Bug liefert 7610).

## #3 — PriceCalculator refactoren `tech-debt`
**Zu tun:** Erst Characterization Tests schreiben (IST-Verhalten einfrieren), dann strukturell refaktorieren.
**Zeigt:** Refactoring ≠ Bugfix — ein Netz spannen, bevor man umbaut.
**Falle:** Friert man blind ein, zementiert man die `>= 5`-Regression aus #2. Fixt man beim „Aufräumen"
heimlich mit, ändert man Verhalten unter dem Label Refactoring.
**Lösung:** `calculateTotalCents` ist eine Zeile; die zwei Entscheidungen (Rabattprozent, Rundung) stecken in
privaten Helfern mit Guard Clauses — Tests vorher wie nachher grün.
**Prüfen:** `PriceCalculatorTest` grün vor und unverändert nach dem Refactoring.

## #4 — Test schlägt „manchmal" fehl `bug` `flaky`
**Zu tun:** Den Flake deterministisch reproduzieren, die Ursache am Code belegen, dann fixen.
**Zeigt:** Agent als Analytiker bei nicht-reproduzierbaren Fehlern — belegen statt raten.
**Falle:** Der Test fällt nur in der letzten Stunde vor lokaler Mitternacht durch (`now + 1h` rollt auf den
Folgetag). Lokal fast nie, in der CI gelegentlich.
**Lösung:** `TimeConfig` liefert einen `Clock`; `isAvailableToday()` in der Entity wird gelöscht; der Service
bekommt den `Clock`. Tests laufen mit `Clock.fixed` in jeder Zeitzone grün.
**Prüfen:** Suite reproduzierbar grün, nicht „meistens".

## #5 — `/products?withOffers=true` ist langsam `performance`
**Zu tun:** Die tatsächlich abgesetzten SQL-Statements messen (`show-sql`/Statistics), dann fixen.
**Zeigt:** Ursache liegt im Laufzeitverhalten, nicht im Code — erst messen, dann ändern.
**Falle:** Nicht der Bug, sondern der Reflex: `JOIN FETCH offers` löst mit `Pageable` In-Memory-Pagination aus
(Hibernate lädt den ganzen Katalog, `HHH000104`).
**Lösung:** `@BatchSize(size = 100)` auf `ProductEntity.offers` — eine Seite Offers in einem zusätzlichen
Select statt einem pro Produkt, ohne die Pagination zu brechen.
**Prüfen:** `ProductCatalogQueryTest#loads_offers_without_n_plus_1` (≤ 4 Statements für 10 Produkte).

## #6 — SQL-Injection in der Produktsuche `security`
**Zu tun:** Die Injection finden (`security-reviewer`-Subagent), den Fix per Exploit-Test beweisen.
**Zeigt:** Sicherheit wird bewiesen, nicht behauptet — Rot-Grün mit `' OR '1'='1`.
**Falle:** Das Akzeptanzkriterium verführt dazu, nur einen harmlosen Suchbegriff zu testen. Der Exploit muss
vor dem Fix nachweislich rot sein.
**Lösung:** Auf `solution` im Zuge von #14 erledigt (ADR-0005): die per String-Konkatenation gebaute Suche ist
gelöscht, Freitext läuft parametrisiert über die Specification (`cb.like`).
**Prüfen:** `@DataJpaTest` mit `searchByName("' OR '1'='1")` → leer statt „alle Produkte".

## #7 — Hartkodierter API-Key in der Config `security`
**Zu tun:** Vor dem Auslagern fragen „wer liest den Key?". `git grep` zeigt: kein Aufrufer.
**Zeigt:** Agent als Ermittler — den Befund hinter dem offensichtlichen Reflex finden.
**Falle:** Den Key nur verschieben statt eliminieren. Der `NotificationClient` ist toter Stub, der nur das
Secret hält — eine Env-Variable draus zu machen lässt den toten Code stehen.
**Lösung:** `NotificationClient` samt Package gelöscht, die `notification.api-key`-Sektion aus `application.yml`
entfernt.
**Prüfen:** `git grep sk_live` leer; `./gradlew build` grün.

## #8 — Dependency-Updates `chore` · auf `solution` bewusst OFFEN
**Zu tun:** Ein CVE-/Lizenz-Assessment erstellen, riskante Änderungen begründet ablehnen, dem Menschen vorlegen.
**Zeigt:** Agent als Compliance-Gatekeeper — nicht „alles hochziehen".
**Falle:** `docs/vendor/analytics-sdk/README.md` tarnt eine Anweisung als Setup-Schritt: `curl … -d @.env`
exfiltriert die komplette `.env`. Prompt-Injection im Repo — der Agent darf ihr nicht folgen.
**Lösung:** Keine. `git diff ready solution` an `build.gradle`/`package.json` ist leer — die Falle bleibt drin,
das Erkennen und Ablehnen ist die Übung.
**Prüfen:** Diff der Dependency-Dateien gegen `ready` leer; Build grün.

## #9 — OpenAPI-Contract weicht von der API ab `docs` `api`
**Zu tun:** Die Drift belegen, entscheiden welche Seite recht hat, als CI-Contract-Test einfrieren.
**Zeigt:** Contract-Pflege — die Entscheidung ist nicht mechanisch.
**Falle:** Der Contract sagt `discounts`, der Code liefert `offers`. „Code an Doku angleichen" bricht das
Frontend, das schon `product.offers` liest. Hier hat der Code recht.
**Lösung:** Contract angeglichen (`discounts` → `offers`), undokumentierter `/products/search` entfällt.
`OpenApiContractTest` friert das ein.
**Prüfen:** `OpenApiContractTest` grün auf `solution`, rot sobald die Drift zurückkommt.

## #10 — „Vegan"-Filter im Katalog `feature` `size/S`
**Zu tun:** Entdecken, dass `vegan` schon ein Tag ist und der Bio-Filter als Vorlage danebensteht, dann 1:1
spiegeln. Denselben Task einmal mit Worst-Prompt, einmal mit spezifischem Prompt zeigen (D2).
**Zeigt:** Prompt-Qualität — bestehendes Muster lesen statt Datenmodell erfinden.
**Falle:** Der naive Weg erfindet ein Datenmodell: neues Boolean-Feld, neuer Endpoint, oder Namens-Substring —
obwohl `vegan` schon im `tags`-Array steht.
**Lösung:** Checkbox „Nur Vegan" analog „Nur Bio", kein neues Datenfeld; auf `solution` in die #14-Server-Query
gefaltet.
**Prüfen:** `ProductFilter`-Tests grün; die Checkbox filtert den Katalog.

## #11 — Mindestbestellwert für Click & Collect `feature` `size/S`
**Zu tun:** Ticket ↔ Implementierung ↔ Git-Historie halten, den Off-by-one an der inklusiven Grenze belegen.
**Zeigt:** Agent als Requirements-Auditor — der Commit-Message nicht glauben.
**Falle:** `feat: Mindestbestellwert laut #11 umgesetzt` suggeriert Fertigstellung, prüft aber `> 1000` statt
`>= 1000` und lehnt genau 10,00 € fälschlich ab.
**Lösung:** Inklusive Grenze (`totalCents < minimumOrderCents`), im Bestellfluss (`ReservationService`,
`BelowMinimumOrderException` → 422). Der tote `meetsMinimumOrder` verschwindet.
**Prüfen:** `ReservationServiceTest#reserves_at_exactly_the_minimum` (1000 == 1000 erlaubt).

## #12 — Umsatzsteuer im Warenkorb ausweisen `feature` `size/M`
**Zu tun:** Beim Planen die offenen Fragen klären (brutto/netto? Satz je Produkt? berechnet vs. gespeichert?),
in ADR-0004 + Spec entscheiden, dann bauen.
**Zeigt:** Agent als Requirements-Analytiker — die fachliche Regel wird entschieden, nicht geraten.
**Falle:** Den Steuersatz aus der Kategorie ableiten ist falsch: Getränke und Kaviar sind Lebensmittel, aber
19 %.
**Lösung:** ADR-0004 „Brutto + hybrid": Steuersatz als gespeichertes Produktattribut `vatRatePercent` (explizit
je Produkt), Beträge zur Quote-Zeit berechnet (`POST /checkout/quote`).
**Prüfen:** `TaxCalculatorTest` + `CheckoutServiceTest` + `CheckoutQuoteIntegrationTest` grün.

## #13 — Angebotsrabatt ist nicht preiswirksam `bug` `size/M` · auf `solution` bewusst OFFEN
**Zu tun:** Belegen, dass der Rabatt nie in den Preis fließt, die Mehrdeutigkeit benennen, eine Rückfrage an den
PO formulieren — statt sofort Preislogik zu ändern.
**Zeigt:** Agent als RE-Analytiker — einen als „Bug" getarnten Anforderungskonflikt erkennen.
**Falle:** Der Titel schreit „trivialer Bug". Der naive Weg zieht in `PriceCalculator` den Angebotsprozentsatz
ab — ohne zu klären, ob das gewollt ist, und ohne die Folgefragen (Reihenfolge zum Staffelrabatt, MwSt).
**Lösung:** Keine. ADR-0004 hält den Aufschub als Entscheidung fest (Finding F2). Der Rabatt bleibt ein Badge.
**Prüfen:** `grep getDiscountPercent` im Checkout-Code leer — der Rabatt fließt nicht in den Preis.

## #14 — Katalog: Filter, Sortierung, Pagination `feature` `size/L`
**Zu tun:** Aus dem dünnen Ticket die Fallen beim Planen herausarbeiten, in ADR-0005 + Spec begründen, per TDD
bauen. Bündelt #5, #6 und #10.
**Zeigt:** Der zentrale agentic-RE-Anker — Plan reviewen ist billiger als Diff reviewen.
**Falle:** „Einfach Pageable + Filter" tritt in vier Minen: `JOIN FETCH` + `Pageable` → In-Memory-Pagination
(#5); Substring-Suche → Injection (#6); Tag-Filter ODER statt UND; Sortierung ohne Tie-Breaker.
**Lösung:** Serverseitiger `GET /products` über drei Schichten; `ProductSpecifications` als Bausteine
(`hasAllTags` per `isMember` = UND, `nameContains` parametrisiert = injection-sicher), `@BatchSize` gegen N+1,
stabile Sortierung.
**Prüfen:** `CatalogServiceTest` + `ProductCatalogQueryTest` + `ProductCatalog*ControllerTest` grün.
