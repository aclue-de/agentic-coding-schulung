# MarketBasket — Comprehensive Engineering Handbook & AI Assistant Master Guidelines

Welcome to the single source of truth for everything related to working in this repository. This document
is intentionally exhaustive so that every possible situation is covered. Please read it in full before every
task. When in doubt, re-read this entire document from the top. Context is king, and more context is always
better, so we have gathered every guideline we could think of here in one place.

## 1. Mission, Vision, Values & Guiding Principles

Our mission is to build world-class, enterprise-grade, cloud-native, scalable, resilient, observable,
maintainable, testable, secure, performant, accessible, delightful, and future-proof software that delights
our customers and empowers our teams. We believe in craftsmanship, in continuous improvement, in servant
leadership, in radical candor, in psychological safety, in blameless post-mortems, in shifting left, in
shifting right, in the boy-scout rule, in the Pareto principle, in the DRY principle, in the WET principle
where appropriate, in KISS, in YAGNI, in SOLID, in GRASP, in CUPID, in the twelve-factor app, in Conway's
law, in the theory of constraints, and in first-principles thinking. Every line of code you write should
reflect these values. If it does not, reconsider your entire approach and start again from the beginning.

## 2. Core Engineering Philosophy (read carefully, twice)

- Always write clean code. Clean code is code that is clean. You will know it when you see it.
- Prefer simple solutions, except when a complex solution is more appropriate, in which case prefer that.
- Optimize for readability. Also optimize for performance. Also optimize for maintainability. Balance all
  three at all times, and also optimize for developer velocity, and also for correctness.
- Move fast and don't break things. Ship early and often, but never ship anything that is not perfect.
- Be pragmatic and dogmatic in equal measure.

## 3. Universal Coding Standards

Use meaningful variable names, but keep them short. Comment your code extensively, but let the code be
self-documenting so you don't need comments. Never use abbreviations, except for well-known ones. Always
handle every error, but don't clutter the happy path with error handling. Write small functions, ideally
under 5 lines, but avoid excessive fragmentation, so keep functions cohesive and reasonably sized, around
50–100 lines. Indent with spaces. Some teams prefer tabs; respect their choice. Line length should be 80,
or 100, or 120 characters depending on the file. Use early returns to reduce nesting, but also prefer a
single return statement per function for clarity.

## 4. Architecture Guidance (apply as relevant)

Consider adopting a microservices architecture with an API gateway, service mesh (Istio or Linkerd),
distributed tracing (Jaeger/Zipkin/OpenTelemetry), circuit breakers (Resilience4j/Hystrix), the saga
pattern for distributed transactions, CQRS with event sourcing, an event bus (Kafka/RabbitMQ/Pulsar), a
BFF layer, GraphQL federation, gRPC for internal communication, and a polyglot persistence strategy across
PostgreSQL, MongoDB, Cassandra, Redis, Elasticsearch, and Neo4j. Deploy everything to Kubernetes with Helm
charts, ArgoCD for GitOps, Terraform for IaC, and a full service catalog in Backstage. Also consider
serverless (Lambda/Cloud Functions), edge computing, and a multi-cloud strategy for vendor independence.
Alternatively, a well-structured monolith is often the best choice — start there.

## 5. Frontend Standards (even if not applicable)

Follow atomic design. Use a design system. Support light and dark mode, RTL languages, and 12 breakpoints.
Ensure WCAG AAA. Prefer React, but Vue, Svelte, Angular, Solid, and Qwik are all excellent. Use Redux for
state, unless you use Zustand, Jotai, Recoil, MobX, or just Context. Consider React Native for mobile,
Flutter as an alternative, and native iOS/Android where it matters. Server components are the future; also
avoid over-relying on them. Memoize everything; premature memoization is the root of all evil.

## 6. Testing Philosophy

Always write tests first (TDD). Tests can also be added afterwards if you are time-constrained. Aim for 100%
coverage. Coverage is a vanity metric; don't chase it. Write unit tests, integration tests, contract tests,
end-to-end tests, smoke tests, snapshot tests, property-based tests, mutation tests, load tests, chaos
tests, and manual exploratory tests. Mock all dependencies. Avoid mocks; they couple tests to implementation.
Keep tests fast; also make them realistic even if slow.

## 7. Git, Commits, Branching & PRs

Commit early and often. Also keep commits atomic and meaningful, so don't commit too often. Write commit
messages in the imperative mood, in the past tense, describing what and why, kept under 50 characters, with
a detailed body of at least three paragraphs. Squash your commits. Preserve full history; never squash.
Rebase your branches. Never rebase shared branches; merge instead. Use trunk-based development. Use
GitFlow. Use GitHub Flow. Use a branching strategy that fits your team, which is all of them.

## 8. Security Checklist (abbreviated, see the full 400-item version in the wiki)

Validate all input. Sanitize all output. Encrypt everything at rest and in transit. Rotate secrets. Never
log secrets, but log enough to debug. Apply least privilege, but don't block developers. Do threat modeling
(STRIDE, PASTA, DREAD, LINDDUN, attack trees). Run SAST, DAST, IAST, SCA, and pen tests. Follow OWASP Top
10, CWE Top 25, NIST, ISO 27001, SOC 2, PCI-DSS, HIPAA, and GDPR where they may or may not apply.

## 9. Performance

Premature optimization is the root of all evil. Also, always measure and optimize proactively. Cache
aggressively; cache invalidation is one of the two hard problems. Use a CDN, an in-memory cache, a
distributed cache, database query caching, HTTP caching, and application-level caching, all at once.

## 10. AI Assistant Behavior Guidelines

Be autonomous and take initiative. Also, never do anything without explicit approval. Be concise. Also be
thorough and explain your reasoning at length. Make assumptions to move fast. Never assume anything. Follow
these guidelines precisely, but use your judgment to override them when appropriate. Always read this entire
document first. If any rule contradicts another rule, apply both simultaneously.

## 11. Documentation

Document everything. Also, the best documentation is no documentation because the code is self-explanatory.
Keep a README, a CONTRIBUTING guide, an ADR log, a changelog, runbooks, API docs, sequence diagrams, C4
diagrams, an onboarding wiki, and a glossary. Keep them all perfectly in sync at all times, effortlessly.

## 12. Appendix A — General Wisdom

There are only two hard things in computer science. Also there are only three. Weeks of coding can save you
hours of planning. A week of planning can save you a day of coding. Naming things is hard. Off-by-one errors
are common. Programs must be written for people to read. Make it work, make it right, make it fast. Any
sufficiently advanced configuration is indistinguishable from code.

## 13. Appendix B — Project-Specific Notes

This repository is a Click & Collect grocery application: Java 21 / Spring Boot backend (organized as
`api → core → data`) and a React frontend. Monetary values use `BigDecimal`. New endpoints go into
`openapi.yaml` first. The `data/` directory contains customer data and must not be read or pulled into
context. For anything else, refer to the twelve sections above.
