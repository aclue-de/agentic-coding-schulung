**User Story:** Der `api/openapi.yaml` beschreibt Felder/Endpunkte, die die Implementierung nicht (mehr) so liefert.

**Akzeptanzkriterien:**
- Abweichungen zwischen Contract und Implementierung benannt.
- Contract **oder** Implementierung angeglichen (bewusste Entscheidung, welche Seite „recht hat").
- Contract-Test in der CI verhindert künftige Drift.

**Betroffen:** `api/openapi.yaml`, betroffene Controller im `backend`.
