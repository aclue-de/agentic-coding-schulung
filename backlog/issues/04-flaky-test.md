**User Story:** `SlotReservationTest` ist flaky — er fällt in der CI gelegentlich durch, lokal fast nie.

**Akzeptanzkriterien:**
- Ursache analysiert und benannt.
- Test deterministisch gemacht — kein zufälliges Fehlschlagen mehr.
- Der Test läuft in der CI wiederholt stabil grün.

**Betroffen:** `backend` — `SlotReservationTest.java`.
