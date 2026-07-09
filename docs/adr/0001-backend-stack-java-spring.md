---
status: accepted
date: 2026-08-20
decision-makers: [Team MarketBasket]
consulted: [Architektur-Gilde]
informed: [alle Teams]
---

# ADR-0001: Backend-Stack — Java 21 + Spring Boot 3.3 + Gradle

## Kontext und Problemstellung

MarketBasket braucht einen Backend-Stack für **ein** Backend (Domäne: Katalog + Checkout in einer App). Der Stack soll
zum bestehenden Team-Know-how passen, gut mit dem GCP-/Kubernetes-Umfeld harmonieren und für
Neueinsteiger schnell produktiv sein. Diese Entscheidung ist bewusst als **Beispiel-ADR** früh
dokumentiert, damit spätere Entscheidungen (z. B. ADR-0002) demselben Muster folgen.

## Entscheidungstreiber

- Team-Know-how und Wartbarkeit über Jahre.
- Reifes Ökosystem (Web, Persistenz, Testing, Observability).
- Reibungsloser Betrieb auf Kubernetes/GCP.
- Schnelles Onboarding, klare Konventionen.

## Betrachtete Optionen

1. **Java 21 + Spring Boot 3.3 + Gradle** (Single-Project).
2. Kotlin + Spring Boot + Gradle.
3. Node.js/NestJS + TypeScript.

## Entscheidung

Gewählt: **Option 1 — Java 21 + Spring Boot 3.3 + Gradle**, weil sie das vorhandene Team-Know-how
am direktesten trägt und im GCP-/Kubernetes-Umfeld die geringste Betriebsreibung hat.

## Konsequenzen

- Gut: größter Erfahrungsschatz im Team; riesiges Ökosystem; stabile LTS-Basis (Java 21).
- Gut: ein Gradle-Single-Project — einfacher Aufbau; Katalog und Checkout leben als Packages in einer App.
- Schlecht: mehr Boilerplate als Kotlin — bewusst in Kauf genommen (Konsistenz > Kürze).
- Konvention: Geldbeträge immer `BigDecimal`; Wertobjekte als `record` (siehe `AGENTS.md`).

## Pro/Contra der Optionen

### Option 1 — Java 21 + Spring Boot 3.3 + Gradle
- Gut: maximales Team-Know-how, LTS, reifes Ökosystem. Schlecht: mehr Boilerplate.

### Option 2 — Kotlin + Spring Boot
- Gut: knapper, null-sicher. Schlecht: uneinheitlicher Team-Erfahrungsstand; hier nicht der gesetzte Team-Stack.

### Option 3 — Node.js/NestJS
- Gut: ein Sprachstack mit dem Frontend. Schlecht: bricht mit dem JVM-Betriebs- und Know-how-Umfeld.
