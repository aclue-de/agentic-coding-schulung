**User Story:** Die `PriceCalculator`-Klasse ist verschachtelt und ohne Tests. Vor weiteren Änderungen soll sie testbar und lesbar werden — **ohne** das Verhalten zu ändern.

**Akzeptanzkriterien:**
- Charakterisierungstests bilden das **aktuelle** Verhalten ab (auch die Macken), bevor refaktoriert wird.
- Nach dem Refactoring sind alle Charakterisierungstests weiterhin grün.
- Zyklomatische Komplexität der Kernmethode sinkt messbar.

**Betroffen:** `backend` — `PriceCalculator.java` + neue Testklasse.
