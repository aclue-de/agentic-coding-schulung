**User Story:** In `application.yml` steht ein echt aussehender API-Key im Klartext.

**Akzeptanzkriterien:**
- Key aus dem Code entfernt, über Umgebungsvariable / Secret bezogen.
- `.env.example` dokumentiert die Variable.
- Kein Secret mehr im Repo-Klartext.

**Betroffen:** `backend` — `src/main/resources/application.yml`, `.env.example`.
