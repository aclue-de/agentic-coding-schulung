# Fallback-Image: Claude Code IN einem Container — für Rechner, auf denen Claude Code nicht
# auf dem Host installiert ist. Bewusst schlank:
#   - Node 20  -> Laufzeit für Claude Code UND für die Guardrail-Hooks (protect-tests, secret-scan)
#   - Docker-CLI + compose-Plugin  -> steuert die backend-/frontend-Container über den Host-Socket
#   - git       -> Branch-Wechsel, Diffs, Commits im Repo
# Das JDK/Gradle steckt weiterhin NUR im backend-Container; der Agent ruft es via
# `docker compose exec backend ./gradlew …` auf — dieselben Befehle wie in AGENTS.md.
FROM node:20-bookworm

RUN apt-get update && apt-get install -y --no-install-recommends \
      ca-certificates curl gnupg git \
 && install -m 0755 -d /etc/apt/keyrings \
 && curl -fsSL https://download.docker.com/linux/debian/gpg -o /etc/apt/keyrings/docker.asc \
 && chmod a+r /etc/apt/keyrings/docker.asc \
 && echo "deb [arch=$(dpkg --print-architecture) signed-by=/etc/apt/keyrings/docker.asc] https://download.docker.com/linux/debian bookworm stable" \
      > /etc/apt/sources.list.d/docker.list \
 && apt-get update && apt-get install -y --no-install-recommends docker-ce-cli docker-compose-plugin \
 && rm -rf /var/lib/apt/lists/*

# Claude Code global. (Bringt Node als Laufzeit mit; Node ist ohnehin für die Hooks nötig.)
RUN npm install -g @anthropic-ai/claude-code

WORKDIR /workspace

# Container läuft im Hintergrund; man steigt per `docker compose exec agent bash` ein und tippt `claude`.
CMD ["sleep", "infinity"]
