# Devcontainer — optional

**Du brauchst diesen Devcontainer nicht.**

Der normale Weg steht in der [README im Repo-Root](../README.md):

```bash
docker compose up -d     # Backend :8081, Frontend :5173
```

Damit läuft alles — ohne Java, ohne Gradle, ohne Node auf deinem Rechner. Dein **Claude Code
bleibt auf deinem Rechner** und führt Befehle im Container aus:

```bash
docker compose exec backend ./gradlew test
```

---

## Wofür ist der Devcontainer dann?

Nur für den Fall, dass du lieber **direkt im Container arbeiten** möchtest (VS Code → „Reopen in
Container"), z. B. weil du dort IntelliSense für Java brauchst. Dann hast du JDK 21 und Node 20
direkt im Container und kannst `./gradlew bootRun` und `npm run dev` ohne `docker compose exec`
aufrufen.

**Achtung dabei:** Dein Claude Code läuft dann *außerhalb* des Containers und kommt an das JDK
darin nicht heran. Wenn du den Agenten nutzen willst, ist der `docker compose`-Weg (oben) der
richtige — nicht dieser hier.
