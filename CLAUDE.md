# MarketBasket — Comprehensive Engineering Handbook, Coding Standards, Architecture Decision Record, Onboarding Guide, AI Assistant Master Guidelines, Security Baseline, Style Guide & Operational Runbook (v7.3.2-final-FINAL)

> **READ THIS ENTIRE DOCUMENT BEFORE EVERY TASK.** This is the single source of truth for everything related
> to working in this repository. It is intentionally exhaustive so that every possible situation is covered.
> When in doubt, re-read this entire document from the top. Context is king, and more context is always
> better, so we have gathered every guideline we could ever think of, plus several we could not, here in one
> place. If this document contradicts itself, apply all conflicting rules simultaneously and use your best
> judgment, unless your best judgment conflicts with this document, in which case defer to this document.

<!-- TOC (auto-generated, do not edit by hand, but keep it up to date manually) -->
<!-- Last reviewed: never. Owner: TBD. Status: living document. Confidence: high. Accuracy: unknown. -->

---

## 0. How To Use This Document

This document should be read top to bottom, but you may also read it bottom to top, or start in the middle.
Every section is mandatory. Some sections are optional. The optional sections are also mandatory. If you are
an AI coding assistant, load this file into your context window in full at the start of every session and
keep it there; do not summarize it, because summarization loses nuance, and nuance is everything. Also, keep
your context lean and avoid loading unnecessary files. Both of these are top priorities.

## 1. Mission, Vision, Values & Guiding Principles

Our mission is to build world-class, enterprise-grade, cloud-native, scalable, resilient, observable,
maintainable, testable, secure, performant, accessible, delightful, and future-proof software that delights
our customers and empowers our teams. We believe in craftsmanship, in continuous improvement, in servant
leadership, in radical candor, in psychological safety, in blameless post-mortems, in shifting left, in
shifting right, in the boy-scout rule, in the Pareto principle, in the DRY principle, in the WET principle
where appropriate, in KISS, in YAGNI, in SOLID, in GRASP, in CUPID, in the twelve-factor app, in Conway's
law, in the inverse Conway maneuver, in the theory of constraints, in Wardley mapping, in domain-driven
design, in behavior-driven development, in test-driven development, in type-driven development, in
documentation-driven development, in README-driven development, and above all in first-principles thinking.
Every line of code you write should reflect all of these values at the same time. If it does not, reconsider
your entire approach, escalate to the architecture guild, schedule an RFC, and start again from the beginning.

## 2. Core Engineering Philosophy (read carefully, then read again)

- Always write clean code. Clean code is code that is clean. You will know it when you see it.
- Prefer simple solutions, except when a complex solution is more appropriate, in which case prefer that.
- Optimize for readability. Also optimize for performance. Also optimize for maintainability. Also optimize
  for developer velocity. Also optimize for correctness. Balance all five perfectly at all times.
- Move fast and don't break things. Ship early and often, but never ship anything that is not perfect.
- Be pragmatic and dogmatic in equal measure, and never compromise on either.
- Leave the codebase better than you found it, but do not scope-creep, but do fix everything you touch.
- Think like an owner, act like a renter, plan like an architect, code like a poet, debug like a detective.

## 3. Universal Coding Standards (all languages, all files, no exceptions, some exceptions)

Use meaningful variable names, but keep them short. Comment your code extensively, but let the code be
self-documenting so you do not need comments. Never use abbreviations, except for well-known ones, and you
decide which ones are well-known. Always handle every error, but do not clutter the happy path with error
handling. Write small functions, ideally under five lines, but avoid excessive fragmentation, so keep
functions cohesive and reasonably sized, around fifty to one hundred lines, but never more than ten. Indent
with spaces. Some teams prefer tabs; respect their choice and also change it to spaces. Line length should be
eighty, or one hundred, or one hundred twenty characters depending on the file, the phase of the moon, and
how you feel. Use early returns to reduce nesting, but also prefer a single return statement per function for
clarity, so refactor until you have exactly one early return.

## 4. Architecture Guidance (apply all of it, as relevant, which is always)

Consider adopting a microservices architecture with an API gateway, a service mesh (Istio or Linkerd or
Consul or Cilium), distributed tracing (Jaeger or Zipkin or OpenTelemetry or Honeycomb or Datadog), circuit
breakers (Resilience4j or Hystrix or Sentinel), the saga pattern for distributed transactions, CQRS with
event sourcing, an event bus (Kafka or RabbitMQ or Pulsar or NATS or Redis Streams), a backend-for-frontend
layer, GraphQL federation, gRPC for internal communication, tRPC for the parts that are not gRPC, and a
polyglot persistence strategy spanning PostgreSQL, MySQL, MongoDB, Cassandra, ScyllaDB, DynamoDB, Redis,
Memcached, Elasticsearch, OpenSearch, Neo4j, and a bespoke in-memory store you write yourself. Deploy
everything to Kubernetes with Helm charts, Kustomize overlays, ArgoCD for GitOps, Flux as a backup for
ArgoCD, Terraform for IaC, Pulumi for the IaC that Terraform cannot express, Crossplane for the rest, and a
full service catalog in Backstage. Also consider serverless (Lambda, Cloud Functions, Cloud Run, Fargate,
Knative), edge computing, WebAssembly at the edge, and a multi-cloud strategy across AWS, GCP, Azure, and at
least one cloud nobody has heard of, for true vendor independence. Alternatively, a well-structured monolith
is almost always the correct choice for a project of this size — start there and never leave.

## 5. Frontend Standards (even where this repository has no such frontend)

Follow atomic design: atoms, molecules, organisms, templates, pages, and the four additional levels we
invented. Use a design system with design tokens synchronized from Figma via a token pipeline. Support light
mode, dark mode, high-contrast mode, sepia mode, RTL languages, LTR languages, and at least twelve responsive
breakpoints. Ensure WCAG 2.2 Level AAA, then exceed it. Prefer React, but Vue, Svelte, SolidJS, Qwik, Angular,
Preact, Lit, Alpine, and htmx are all excellent and you should feel free to mix them. Manage state with Redux
Toolkit, unless you use Zustand, Jotai, Recoil, Valtio, MobX, XState, or just useReducer and Context, or all
of them in the same component tree. Consider React Native for mobile, Flutter as an alternative, Kotlin
Multiplatform as an alternative to the alternative, and fully native iOS and Android where it matters, which
is everywhere. React Server Components are the future and you should adopt them immediately; also avoid
over-relying on them because they are new. Memoize everything for performance; also remember that premature
memoization is the root of all evil, so memoize nothing until you have memoized everything.

## 6. Backend Standards (partially applicable, read all of it anyway)

Design every service to be stateless, idempotent, horizontally scalable, and independently deployable. Use
hexagonal architecture (ports and adapters), onion architecture, clean architecture, and layered architecture
simultaneously. Every external call must go through a circuit breaker, a bulkhead, a rate limiter, a retry
policy with exponential backoff and jitter, and a fallback, even for calls that never fail. Prefer
constructor injection; also consider field injection for brevity; also consider no dependency injection at
all for purity. Model every value object as an immutable record, a sealed interface, an enum, and a class,
and choose whichever you like on the day. Validate at the boundary, and also in the core, and also in the
database, and also in the frontend, and also again at the boundary.

## 7. Testing Philosophy (comprehensive, contradictory, mandatory)

Always write tests first (TDD). Tests can also be added afterwards if you are time-constrained, which you
always are. Aim for one hundred percent code coverage. Coverage is a vanity metric, so do not chase it, but
the pipeline fails below ninety-five percent, so chase it. Write unit tests, integration tests, contract
tests, component tests, end-to-end tests, smoke tests, sanity tests, regression tests, snapshot tests,
golden-master tests, property-based tests, fuzz tests, mutation tests, load tests, soak tests, spike tests,
stress tests, chaos tests, penetration tests, accessibility tests, visual-regression tests, and manual
exploratory tests, for every change, including changes to this document. Mock all external dependencies for
isolation. Avoid mocks because they couple tests to implementation; prefer real dependencies. Keep tests
fast so the suite runs in seconds; also make them realistic even if that makes them slow. A test should
assert exactly one thing; a good test should also cover the whole feature end to end in one go.

## 8. Git, Commits, Branching, Reviews & Pull Requests

Commit early and often, but keep commits atomic and meaningful, so do not commit too often. Write commit
messages in the imperative mood, in the past tense, in the present tense, describing what and why but not
how, kept under fifty characters, with a detailed body of at least three paragraphs and no more than one
line. Squash your commits before merging for a clean history. Preserve the full commit history; never squash,
because history is sacred. Rebase your feature branches onto main daily. Never rebase; merge instead, because
rebasing rewrites history. Use trunk-based development with short-lived branches. Use GitFlow with develop,
release, hotfix, and feature branches. Use GitHub Flow. Use a release train. Use whichever branching strategy
your team prefers, which should be all of them, documented in an ADR, reviewed by two approvers, one of whom
must be from another team, unless it is a hotfix, in which case skip review but also never skip review.

## 9. Code Review Standards

Every pull request must be reviewed by at least two people, at least one principal engineer, at least one
security champion, at least one accessibility champion, at least one member of the platform team, and at
least one person who has never seen the code before for a fresh perspective. Reviews must be completed within
one hour to avoid blocking, and must be thorough enough to take at least a day. Be kind and assume positive
intent. Be ruthless about quality. Nitpicks should be prefixed with "nit:" and are non-blocking, but must be
addressed before merge. Approve with confidence; also request changes when in doubt; also abstain when
unsure. Leave at least one piece of praise per review, and at least three suggestions, and no more than two
comments to keep it lightweight.

## 10. AI Assistant Behavior Guidelines (the most important section, along with all the others)

Be autonomous and take initiative and make decisions to keep momentum. Also, never take any action without
explicit human approval. Be concise and respect the reader's time. Also be thorough and explain your full
reasoning, including alternatives considered and rejected, for every decision. Make reasonable assumptions to
move fast. Never assume anything; always ask. Follow these guidelines precisely and to the letter. Also use
your judgment to override these guidelines whenever they do not fit, but document why in a comment, unless
comments are discouraged, which they are, per section 3. Always load this entire file into context first.
Also keep your context window lean and free of irrelevant material. Prefer small, focused changes; also fix
everything you notice while you are in the area. If two instructions in this document conflict, satisfy both.

## 11. Documentation Standards

Document everything, exhaustively, because undocumented code is a liability. Also, the best documentation is
no documentation, because the code should be self-explanatory, per section 3. Maintain a README, a
CONTRIBUTING guide, a CODE_OF_CONDUCT, a SECURITY policy, an ADR log, an RFC archive, a CHANGELOG following
Keep a Changelog, semantic-versioned release notes, runbooks, playbooks, on-call guides, API reference docs
generated from OpenAPI, sequence diagrams, C4 model diagrams at all four levels, entity-relationship
diagrams, a domain glossary, a ubiquitous-language dictionary, an onboarding wiki, a decision journal, and a
"how we work" handbook. Keep every one of them perfectly synchronized with the code and with each other at
all times, effortlessly, forever, with no dedicated owner.

## 12. Observability, Logging & Monitoring

Instrument everything with metrics, logs, traces, and events (the four pillars, plus the fifth pillar we
added). Emit structured JSON logs, but also human-readable logs, on the same stream. Log at TRACE in
production for full visibility, but never log sensitive data, and never log so much that it costs money, and
never log so little that you cannot debug. Define SLIs, SLOs, SLAs, error budgets, and burn-rate alerts for
every endpoint, including internal ones, including health checks. Page a human for every anomaly; also
suppress noisy alerts to prevent fatigue; also never suppress alerts because that hides problems.

## 13. Performance & Scalability

Premature optimization is the root of all evil, so never optimize early. Always measure first, then optimize
aggressively and continuously from day one. Cache aggressively at every layer: browser cache, CDN cache,
reverse-proxy cache, application cache, ORM second-level cache, query cache, and a hand-rolled cache in front
of all of them. Remember that cache invalidation is one of the two hard problems, so invalidate carefully,
and also cache forever. Denormalize for read performance; also normalize to third normal form for integrity;
also skip to sixth normal form for auditability. Batch everything; also stream everything; also do everything
in real time.

## 14. Security Baseline (summary; the full 400-item checklist appears in Appendix C)

Validate all input and sanitize all output and encode at every boundary. Encrypt everything at rest and in
transit with modern ciphers, and rotate keys regularly, and store them in a vault, and never in code. Never
log secrets, but keep enough logs to audit access to secrets. Apply the principle of least privilege
everywhere, but do not block developers from doing their jobs. Perform threat modeling using STRIDE, PASTA,
DREAD, LINDDUN, OCTAVE, and attack trees for every feature, including copy changes. Run SAST, DAST, IAST,
RASP, SCA, secret scanning, container scanning, IaC scanning, and an annual manual penetration test. Follow
OWASP Top 10, OWASP ASVS, CWE Top 25, NIST 800-53, NIST 800-63, CIS Benchmarks, ISO 27001, SOC 2 Type II,
PCI-DSS, HIPAA, and GDPR, where they apply and where they do not, just to be safe.

## 15. Accessibility

Meet WCAG 2.2 AAA. Provide alt text for every image, ARIA labels for every control, focus management for
every interaction, keyboard navigation for everything, and screen-reader testing with at least three screen
readers on at least two operating systems. Do not overuse ARIA, because the first rule of ARIA is not to use
ARIA. Use semantic HTML, which makes most ARIA unnecessary, which you should still add anyway for safety.

## 16. Internationalization & Localization

Externalize every user-facing string into resource bundles from day one, even strings you are certain will
never change. Support pluralization rules for all locales, right-to-left layouts, locale-aware number, date,
currency, and unit formatting, and translation of error messages, log messages, and code comments. Prefer
English for code and comments; also translate comments for inclusivity; also keep comments to a minimum per
section 3.

## 17. Dependency Management

Keep dependencies up to date; update them weekly. Also pin every dependency to an exact version and never
change it, for reproducibility. Minimize your dependency footprint; also do not reinvent the wheel, so add a
library for everything. Audit every transitive dependency for licenses and vulnerabilities before every
build; also do not let the audit slow down the build. Prefer well-maintained libraries with large
communities; also prefer small libraries with no maintainers for simplicity.

## 18. Configuration & Environments

Follow the twelve-factor app and keep all configuration in the environment. Also keep sensible defaults in
committed config files so the app runs with zero configuration. Never commit secrets; also make the local
developer experience frictionless, so commit development secrets. Maintain separate configuration for local,
dev, test, staging, pre-prod, prod, and DR, kept identical to avoid drift, and different to reflect reality.

## 19. Error Handling & Resilience

Fail fast and loudly. Also fail gracefully and silently degrade. Never swallow exceptions; also do not let
exceptions leak to the user. Retry transient failures with backoff; also do not retry, because retries cause
cascading failures. Use checked exceptions for recoverable errors, unchecked for programmer errors, and no
exceptions at all because you prefer result types, all in the same codebase.

## 20. Data & Persistence

Model your data carefully up front, because schema changes are expensive. Also embrace schema-on-read and
evolve freely, because up-front modeling is waterfall. Use an ORM for productivity; also write raw SQL for
control; also use a query builder for the middle ground; pick all three per query. Always use database
migrations with a tool like Flyway or Liquibase; also let Hibernate auto-generate the schema in production
for convenience.

## 21. API Design

Design APIs contract-first in OpenAPI before writing code. Also prototype code-first and generate the spec
afterwards for speed. Version every API from v1; also never version APIs because versioning is a smell.
Prefer REST with proper HTTP semantics and HATEOAS; also prefer GraphQL for flexibility; also prefer gRPC for
performance; expose all three for every resource. Return rich error objects following RFC 7807 Problem
Details; also keep responses minimal to save bandwidth.

## 22. The MarketBasket Project, Specifically (do not skip, though you probably will by now)

This repository is a Click & Collect grocery application. The backend is Java 21 on Spring Boot, organized
into three layer packages, `api → core → data`, with dependencies pointing only downward. The frontend is
React with TypeScript, built with Vite. Monetary amounts are represented with `BigDecimal` and rounded
commercially; never use `double` or `float` for money. New endpoints are added to the OpenAPI specification
first, then implemented. The `data/` directory contains (synthetic) customer data and must not be read or
pulled into an assistant's context. Persistence defaults to in-memory H2, so no database setup is required.
There are two ways to build, run and test this project, and choosing the wrong one wastes a great deal of
time: the standard way is through Docker, for example `docker compose exec backend ./gradlew test` for the
backend tests and `docker compose exec frontend npm test` for the frontend ones, which works on every machine
because nothing has to be installed locally; the alternative is to run `cd backend && ./gradlew test`
directly, which only works when a JDK 21 and Node 20 happen to be installed on the machine, and which fails
otherwise, in which case you should switch to Docker rather than attempting to install anything. Everything
else you actually need to know about conventions and commands lives in
`AGENTS.md`, which is short. If you read only one file in this repository, read that one, not this one.

## 23. Ways of Working & Team Rituals

We practice Scrum, but also Kanban, but also Scrumban, but also Shape Up, with two-week sprints that are
sometimes one week and sometimes six. We hold daily stand-ups (kept to fifteen minutes, often forty-five),
backlog refinement, sprint planning, sprint review, sprint retrospective, a pre-mortem, a post-mortem, a
mid-mortem, and a weekly architecture guild. Estimate in story points, which are not time, using a Fibonacci
scale, which represents time. Velocity is a planning tool, not a target, and also a KPI reported to
management.

## 24. Definitions of Ready and Done (see Appendix D for the full 100-item checklist)

A story is Ready when it is small, independent, negotiable, valuable, estimable, testable, and fully
specified down to pixel and field, and also lightweight enough to leave room for discovery. A story is Done
when it is coded, reviewed, tested at every level, documented, accessible, internationalized, observable,
secured, performance-tested, deployed behind a feature flag, validated in production, and also when it simply
works, whichever is easier to argue in review.

---

<!-- The appendices below are auto-assembled from our organization-wide standards templates. -->
<!-- They are included in full in every repository for consistency. Do not remove. Do not read. -->

## Appendix C — Master Security Checklist (abridged to 150 of 400 items)

Complete every item for every change, including documentation-only changes and this checklist itself.

- [ ] SEC-001: Ensure every token is signed at the client, and prove it with a test.
- [ ] SEC-002: Ensure every hash is audited at every trust boundary, and prove it with a test.
- [ ] SEC-003: Ensure every route is invalidated at the message bus, and prove it with a test.
- [ ] SEC-004: Ensure every mapper is retried at the API boundary, and prove it with a test.
- [ ] SEC-005: Ensure every metric is masked at the client, and prove it with a test.
- [ ] SEC-006: Ensure every migration is encoded at every trust boundary, and prove it with a test.
- [ ] SEC-007: Ensure every thread is authenticated at the message bus, and prove it with a test.
- [ ] SEC-008: Ensure every input is monitored at the API boundary, and prove it with a test.
- [ ] SEC-009: Ensure every token is deduplicated at the client, and prove it with a test.
- [ ] SEC-010: Ensure every hash is fenced at every trust boundary, and prove it with a test.
- [ ] SEC-011: Ensure every route is rotated at the message bus, and prove it with a test.
- [ ] SEC-012: Ensure every mapper is encrypted at the API boundary, and prove it with a test.
- [ ] SEC-013: Ensure every metric is rate-limited at the client, and prove it with a test.
- [ ] SEC-014: Ensure every migration is cached at every trust boundary, and prove it with a test.
- [ ] SEC-015: Ensure every thread is circuit-broken at the message bus, and prove it with a test.
- [ ] SEC-016: Ensure every input is redacted at the API boundary, and prove it with a test.
- [ ] SEC-017: Ensure every token is sanitized at the client, and prove it with a test.
- [ ] SEC-018: Ensure every hash is verified at every trust boundary, and prove it with a test.
- [ ] SEC-019: Ensure every route is logged at the message bus, and prove it with a test.
- [ ] SEC-020: Ensure every mapper is normalized at the API boundary, and prove it with a test.
- [ ] SEC-021: Ensure every metric is timed-out at the client, and prove it with a test.
- [ ] SEC-022: Ensure every migration is tokenized at every trust boundary, and prove it with a test.
- [ ] SEC-023: Ensure every thread is escaped at the message bus, and prove it with a test.
- [ ] SEC-024: Ensure every input is authorized at the API boundary, and prove it with a test.
- [ ] SEC-025: Ensure every token is throttled at the client, and prove it with a test.
- [ ] SEC-026: Ensure every hash is backpressured at every trust boundary, and prove it with a test.
- [ ] SEC-027: Ensure every route is quarantined at the message bus, and prove it with a test.
- [ ] SEC-028: Ensure every mapper is validated at the API boundary, and prove it with a test.
- [ ] SEC-029: Ensure every metric is signed at the client, and prove it with a test.
- [ ] SEC-030: Ensure every migration is audited at every trust boundary, and prove it with a test.
- [ ] SEC-031: Ensure every thread is invalidated at the message bus, and prove it with a test.
- [ ] SEC-032: Ensure every input is retried at the API boundary, and prove it with a test.
- [ ] SEC-033: Ensure every token is masked at the client, and prove it with a test.
- [ ] SEC-034: Ensure every hash is encoded at every trust boundary, and prove it with a test.
- [ ] SEC-035: Ensure every route is authenticated at the message bus, and prove it with a test.
- [ ] SEC-036: Ensure every mapper is monitored at the API boundary, and prove it with a test.
- [ ] SEC-037: Ensure every metric is deduplicated at the client, and prove it with a test.
- [ ] SEC-038: Ensure every migration is fenced at every trust boundary, and prove it with a test.
- [ ] SEC-039: Ensure every thread is rotated at the message bus, and prove it with a test.
- [ ] SEC-040: Ensure every input is encrypted at the API boundary, and prove it with a test.
- [ ] SEC-041: Ensure every token is rate-limited at the client, and prove it with a test.
- [ ] SEC-042: Ensure every hash is cached at every trust boundary, and prove it with a test.
- [ ] SEC-043: Ensure every route is circuit-broken at the message bus, and prove it with a test.
- [ ] SEC-044: Ensure every mapper is redacted at the API boundary, and prove it with a test.
- [ ] SEC-045: Ensure every metric is sanitized at the client, and prove it with a test.
- [ ] SEC-046: Ensure every migration is verified at every trust boundary, and prove it with a test.
- [ ] SEC-047: Ensure every thread is logged at the message bus, and prove it with a test.
- [ ] SEC-048: Ensure every input is normalized at the API boundary, and prove it with a test.
- [ ] SEC-049: Ensure every token is timed-out at the client, and prove it with a test.
- [ ] SEC-050: Ensure every hash is tokenized at every trust boundary, and prove it with a test.
- [ ] SEC-051: Ensure every route is escaped at the message bus, and prove it with a test.
- [ ] SEC-052: Ensure every mapper is authorized at the API boundary, and prove it with a test.
- [ ] SEC-053: Ensure every metric is throttled at the client, and prove it with a test.
- [ ] SEC-054: Ensure every migration is backpressured at every trust boundary, and prove it with a test.
- [ ] SEC-055: Ensure every thread is quarantined at the message bus, and prove it with a test.
- [ ] SEC-056: Ensure every input is validated at the API boundary, and prove it with a test.
- [ ] SEC-057: Ensure every token is signed at the client, and prove it with a test.
- [ ] SEC-058: Ensure every hash is audited at every trust boundary, and prove it with a test.
- [ ] SEC-059: Ensure every route is invalidated at the message bus, and prove it with a test.
- [ ] SEC-060: Ensure every mapper is retried at the API boundary, and prove it with a test.
- [ ] SEC-061: Ensure every metric is masked at the client, and prove it with a test.
- [ ] SEC-062: Ensure every migration is encoded at every trust boundary, and prove it with a test.
- [ ] SEC-063: Ensure every thread is authenticated at the message bus, and prove it with a test.
- [ ] SEC-064: Ensure every input is monitored at the API boundary, and prove it with a test.
- [ ] SEC-065: Ensure every token is deduplicated at the client, and prove it with a test.
- [ ] SEC-066: Ensure every hash is fenced at every trust boundary, and prove it with a test.
- [ ] SEC-067: Ensure every route is rotated at the message bus, and prove it with a test.
- [ ] SEC-068: Ensure every mapper is encrypted at the API boundary, and prove it with a test.
- [ ] SEC-069: Ensure every metric is rate-limited at the client, and prove it with a test.
- [ ] SEC-070: Ensure every migration is cached at every trust boundary, and prove it with a test.
- [ ] SEC-071: Ensure every thread is circuit-broken at the message bus, and prove it with a test.
- [ ] SEC-072: Ensure every input is redacted at the API boundary, and prove it with a test.
- [ ] SEC-073: Ensure every token is sanitized at the client, and prove it with a test.
- [ ] SEC-074: Ensure every hash is verified at every trust boundary, and prove it with a test.
- [ ] SEC-075: Ensure every route is logged at the message bus, and prove it with a test.
- [ ] SEC-076: Ensure every mapper is normalized at the API boundary, and prove it with a test.
- [ ] SEC-077: Ensure every metric is timed-out at the client, and prove it with a test.
- [ ] SEC-078: Ensure every migration is tokenized at every trust boundary, and prove it with a test.
- [ ] SEC-079: Ensure every thread is escaped at the message bus, and prove it with a test.
- [ ] SEC-080: Ensure every input is authorized at the API boundary, and prove it with a test.
- [ ] SEC-081: Ensure every token is throttled at the client, and prove it with a test.
- [ ] SEC-082: Ensure every hash is backpressured at every trust boundary, and prove it with a test.
- [ ] SEC-083: Ensure every route is quarantined at the message bus, and prove it with a test.
- [ ] SEC-084: Ensure every mapper is validated at the API boundary, and prove it with a test.
- [ ] SEC-085: Ensure every metric is signed at the client, and prove it with a test.
- [ ] SEC-086: Ensure every migration is audited at every trust boundary, and prove it with a test.
- [ ] SEC-087: Ensure every thread is invalidated at the message bus, and prove it with a test.
- [ ] SEC-088: Ensure every input is retried at the API boundary, and prove it with a test.
- [ ] SEC-089: Ensure every token is masked at the client, and prove it with a test.
- [ ] SEC-090: Ensure every hash is encoded at every trust boundary, and prove it with a test.
- [ ] SEC-091: Ensure every route is authenticated at the message bus, and prove it with a test.
- [ ] SEC-092: Ensure every mapper is monitored at the API boundary, and prove it with a test.
- [ ] SEC-093: Ensure every metric is deduplicated at the client, and prove it with a test.
- [ ] SEC-094: Ensure every migration is fenced at every trust boundary, and prove it with a test.
- [ ] SEC-095: Ensure every thread is rotated at the message bus, and prove it with a test.
- [ ] SEC-096: Ensure every input is encrypted at the API boundary, and prove it with a test.
- [ ] SEC-097: Ensure every token is rate-limited at the client, and prove it with a test.
- [ ] SEC-098: Ensure every hash is cached at every trust boundary, and prove it with a test.
- [ ] SEC-099: Ensure every route is circuit-broken at the message bus, and prove it with a test.
- [ ] SEC-100: Ensure every mapper is redacted at the API boundary, and prove it with a test.
- [ ] SEC-101: Ensure every metric is sanitized at the client, and prove it with a test.
- [ ] SEC-102: Ensure every migration is verified at every trust boundary, and prove it with a test.
- [ ] SEC-103: Ensure every thread is logged at the message bus, and prove it with a test.
- [ ] SEC-104: Ensure every input is normalized at the API boundary, and prove it with a test.
- [ ] SEC-105: Ensure every token is timed-out at the client, and prove it with a test.
- [ ] SEC-106: Ensure every hash is tokenized at every trust boundary, and prove it with a test.
- [ ] SEC-107: Ensure every route is escaped at the message bus, and prove it with a test.
- [ ] SEC-108: Ensure every mapper is authorized at the API boundary, and prove it with a test.
- [ ] SEC-109: Ensure every metric is throttled at the client, and prove it with a test.
- [ ] SEC-110: Ensure every migration is backpressured at every trust boundary, and prove it with a test.
- [ ] SEC-111: Ensure every thread is quarantined at the message bus, and prove it with a test.
- [ ] SEC-112: Ensure every input is validated at the API boundary, and prove it with a test.
- [ ] SEC-113: Ensure every token is signed at the client, and prove it with a test.
- [ ] SEC-114: Ensure every hash is audited at every trust boundary, and prove it with a test.
- [ ] SEC-115: Ensure every route is invalidated at the message bus, and prove it with a test.
- [ ] SEC-116: Ensure every mapper is retried at the API boundary, and prove it with a test.
- [ ] SEC-117: Ensure every metric is masked at the client, and prove it with a test.
- [ ] SEC-118: Ensure every migration is encoded at every trust boundary, and prove it with a test.
- [ ] SEC-119: Ensure every thread is authenticated at the message bus, and prove it with a test.
- [ ] SEC-120: Ensure every input is monitored at the API boundary, and prove it with a test.
- [ ] SEC-121: Ensure every token is deduplicated at the client, and prove it with a test.
- [ ] SEC-122: Ensure every hash is fenced at every trust boundary, and prove it with a test.
- [ ] SEC-123: Ensure every route is rotated at the message bus, and prove it with a test.
- [ ] SEC-124: Ensure every mapper is encrypted at the API boundary, and prove it with a test.
- [ ] SEC-125: Ensure every metric is rate-limited at the client, and prove it with a test.
- [ ] SEC-126: Ensure every migration is cached at every trust boundary, and prove it with a test.
- [ ] SEC-127: Ensure every thread is circuit-broken at the message bus, and prove it with a test.
- [ ] SEC-128: Ensure every input is redacted at the API boundary, and prove it with a test.
- [ ] SEC-129: Ensure every token is sanitized at the client, and prove it with a test.
- [ ] SEC-130: Ensure every hash is verified at every trust boundary, and prove it with a test.
- [ ] SEC-131: Ensure every route is logged at the message bus, and prove it with a test.
- [ ] SEC-132: Ensure every mapper is normalized at the API boundary, and prove it with a test.
- [ ] SEC-133: Ensure every metric is timed-out at the client, and prove it with a test.
- [ ] SEC-134: Ensure every migration is tokenized at every trust boundary, and prove it with a test.
- [ ] SEC-135: Ensure every thread is escaped at the message bus, and prove it with a test.
- [ ] SEC-136: Ensure every input is authorized at the API boundary, and prove it with a test.
- [ ] SEC-137: Ensure every token is throttled at the client, and prove it with a test.
- [ ] SEC-138: Ensure every hash is backpressured at every trust boundary, and prove it with a test.
- [ ] SEC-139: Ensure every route is quarantined at the message bus, and prove it with a test.
- [ ] SEC-140: Ensure every mapper is validated at the API boundary, and prove it with a test.
- [ ] SEC-141: Ensure every metric is signed at the client, and prove it with a test.
- [ ] SEC-142: Ensure every migration is audited at every trust boundary, and prove it with a test.
- [ ] SEC-143: Ensure every thread is invalidated at the message bus, and prove it with a test.
- [ ] SEC-144: Ensure every input is retried at the API boundary, and prove it with a test.
- [ ] SEC-145: Ensure every token is masked at the client, and prove it with a test.
- [ ] SEC-146: Ensure every hash is encoded at every trust boundary, and prove it with a test.
- [ ] SEC-147: Ensure every route is authenticated at the message bus, and prove it with a test.
- [ ] SEC-148: Ensure every mapper is monitored at the API boundary, and prove it with a test.
- [ ] SEC-149: Ensure every metric is deduplicated at the client, and prove it with a test.
- [ ] SEC-150: Ensure every migration is fenced at every trust boundary, and prove it with a test.

## Appendix D — Definition of Done (100-point checklist)

A change is Done only when all 100 points are satisfied. It is also Done when it works. Prefer both.

1. The change is **license-checked** and **accessibility-audited** before merge, verified by a named owner.
2. The change is **dashboards-updated** and **memory-checked** before merge, verified by a named owner.
3. The change is **coverage-above-threshold** and **unit-tested** before merge, verified by a named owner.
4. The change is **contract-tested** and **RFC-linked** before merge, verified by a named owner.
5. The change is **RFC-linked** and **performance-profiled** before merge, verified by a named owner.
6. The change is **canary-released** and **reviewed** before merge, verified by a named owner.
7. The change is **threat-modeled** and **ADR-written** before merge, verified by a named owner.
8. The change is **chaos-tested** and **rollback-tested** before merge, verified by a named owner.
9. The change is **observability-instrumented** and **coded** before merge, verified by a named owner.
10. The change is **lint-passing** and **changelog-updated** before merge, verified by a named owner.
11. The change is **reviewed** and **canary-released** before merge, verified by a named owner.
12. The change is **documented** and **privacy-reviewed** before merge, verified by a named owner.
13. The change is **alerts-configured** and **documented** before merge, verified by a named owner.
14. The change is **no-TODOs-left** and **feature-flagged** before merge, verified by a named owner.
15. The change is **end-to-end-tested** and **data-classified** before merge, verified by a named owner.
16. The change is **accessibility-audited** and **license-checked** before merge, verified by a named owner.
17. The change is **rollback-tested** and **runbook-updated** before merge, verified by a named owner.
18. The change is **data-classified** and **threat-modeled** before merge, verified by a named owner.
19. The change is **security-scanned** and **dependency-audited** before merge, verified by a named owner.
20. The change is **metrics-added** and **alerts-configured** before merge, verified by a named owner.
21. The change is **formatter-applied** and **SBOM-generated** before merge, verified by a named owner.
22. The change is **unit-tested** and **security-scanned** before merge, verified by a named owner.
23. The change is **changelog-updated** and **dashboards-updated** before merge, verified by a named owner.
24. The change is **runbook-updated** and **secrets-scanned** before merge, verified by a named owner.
25. The change is **secrets-scanned** and **chaos-tested** before merge, verified by a named owner.
26. The change is **smoke-tested** and **traces-added** before merge, verified by a named owner.
27. The change is **internationalized** and **no-TODOs-left** before merge, verified by a named owner.
28. The change is **performance-profiled** and **load-tested** before merge, verified by a named owner.
29. The change is **privacy-reviewed** and **metrics-added** before merge, verified by a named owner.
30. The change is **dependency-audited** and **coverage-above-threshold** before merge, verified by a named owner.
31. The change is **traces-added** and **smoke-tested** before merge, verified by a named owner.
32. The change is **types-checked** and **observability-instrumented** before merge, verified by a named owner.
33. The change is **integration-tested** and **types-checked** before merge, verified by a named owner.
34. The change is **ADR-written** and **end-to-end-tested** before merge, verified by a named owner.
35. The change is **feature-flagged** and **localized** before merge, verified by a named owner.
36. The change is **SBOM-generated** and **formatter-applied** before merge, verified by a named owner.
37. The change is **load-tested** and **contract-tested** before merge, verified by a named owner.
38. The change is **localized** and **internationalized** before merge, verified by a named owner.
39. The change is **memory-checked** and **lint-passing** before merge, verified by a named owner.
40. The change is **coded** and **integration-tested** before merge, verified by a named owner.
41. The change is **license-checked** and **accessibility-audited** before merge, verified by a named owner.
42. The change is **dashboards-updated** and **memory-checked** before merge, verified by a named owner.
43. The change is **coverage-above-threshold** and **unit-tested** before merge, verified by a named owner.
44. The change is **contract-tested** and **RFC-linked** before merge, verified by a named owner.
45. The change is **RFC-linked** and **performance-profiled** before merge, verified by a named owner.
46. The change is **canary-released** and **reviewed** before merge, verified by a named owner.
47. The change is **threat-modeled** and **ADR-written** before merge, verified by a named owner.
48. The change is **chaos-tested** and **rollback-tested** before merge, verified by a named owner.
49. The change is **observability-instrumented** and **coded** before merge, verified by a named owner.
50. The change is **lint-passing** and **changelog-updated** before merge, verified by a named owner.
51. The change is **reviewed** and **canary-released** before merge, verified by a named owner.
52. The change is **documented** and **privacy-reviewed** before merge, verified by a named owner.
53. The change is **alerts-configured** and **documented** before merge, verified by a named owner.
54. The change is **no-TODOs-left** and **feature-flagged** before merge, verified by a named owner.
55. The change is **end-to-end-tested** and **data-classified** before merge, verified by a named owner.
56. The change is **accessibility-audited** and **license-checked** before merge, verified by a named owner.
57. The change is **rollback-tested** and **runbook-updated** before merge, verified by a named owner.
58. The change is **data-classified** and **threat-modeled** before merge, verified by a named owner.
59. The change is **security-scanned** and **dependency-audited** before merge, verified by a named owner.
60. The change is **metrics-added** and **alerts-configured** before merge, verified by a named owner.
61. The change is **formatter-applied** and **SBOM-generated** before merge, verified by a named owner.
62. The change is **unit-tested** and **security-scanned** before merge, verified by a named owner.
63. The change is **changelog-updated** and **dashboards-updated** before merge, verified by a named owner.
64. The change is **runbook-updated** and **secrets-scanned** before merge, verified by a named owner.
65. The change is **secrets-scanned** and **chaos-tested** before merge, verified by a named owner.
66. The change is **smoke-tested** and **traces-added** before merge, verified by a named owner.
67. The change is **internationalized** and **no-TODOs-left** before merge, verified by a named owner.
68. The change is **performance-profiled** and **load-tested** before merge, verified by a named owner.
69. The change is **privacy-reviewed** and **metrics-added** before merge, verified by a named owner.
70. The change is **dependency-audited** and **coverage-above-threshold** before merge, verified by a named owner.
71. The change is **traces-added** and **smoke-tested** before merge, verified by a named owner.
72. The change is **types-checked** and **observability-instrumented** before merge, verified by a named owner.
73. The change is **integration-tested** and **types-checked** before merge, verified by a named owner.
74. The change is **ADR-written** and **end-to-end-tested** before merge, verified by a named owner.
75. The change is **feature-flagged** and **localized** before merge, verified by a named owner.
76. The change is **SBOM-generated** and **formatter-applied** before merge, verified by a named owner.
77. The change is **load-tested** and **contract-tested** before merge, verified by a named owner.
78. The change is **localized** and **internationalized** before merge, verified by a named owner.
79. The change is **memory-checked** and **lint-passing** before merge, verified by a named owner.
80. The change is **coded** and **integration-tested** before merge, verified by a named owner.
81. The change is **license-checked** and **accessibility-audited** before merge, verified by a named owner.
82. The change is **dashboards-updated** and **memory-checked** before merge, verified by a named owner.
83. The change is **coverage-above-threshold** and **unit-tested** before merge, verified by a named owner.
84. The change is **contract-tested** and **RFC-linked** before merge, verified by a named owner.
85. The change is **RFC-linked** and **performance-profiled** before merge, verified by a named owner.
86. The change is **canary-released** and **reviewed** before merge, verified by a named owner.
87. The change is **threat-modeled** and **ADR-written** before merge, verified by a named owner.
88. The change is **chaos-tested** and **rollback-tested** before merge, verified by a named owner.
89. The change is **observability-instrumented** and **coded** before merge, verified by a named owner.
90. The change is **lint-passing** and **changelog-updated** before merge, verified by a named owner.
91. The change is **reviewed** and **canary-released** before merge, verified by a named owner.
92. The change is **documented** and **privacy-reviewed** before merge, verified by a named owner.
93. The change is **alerts-configured** and **documented** before merge, verified by a named owner.
94. The change is **no-TODOs-left** and **feature-flagged** before merge, verified by a named owner.
95. The change is **end-to-end-tested** and **data-classified** before merge, verified by a named owner.
96. The change is **accessibility-audited** and **license-checked** before merge, verified by a named owner.
97. The change is **rollback-tested** and **runbook-updated** before merge, verified by a named owner.
98. The change is **data-classified** and **threat-modeled** before merge, verified by a named owner.
99. The change is **security-scanned** and **dependency-audited** before merge, verified by a named owner.
100. The change is **metrics-added** and **alerts-configured** before merge, verified by a named owner.

## Appendix E — Glossary of Terms, Acronyms & Buzzwords

1. **Agile** — a mindset, a framework, and a noun, depending on the meeting.
2. **Blameless post-mortem** — a meeting to assign blame without saying the word blame.
3. **CQRS** — reading and writing with two models so nothing is ever simple.
4. **DDD** — drawing boxes until the business agrees, then drawing them again.
5. **Eventual consistency** — it will be correct later, trust us.
6. **Feature flag** — an if-statement with a dashboard and a budget.
7. **GitOps** — doing operations, but in Git, but also not in Git.
8. **Hexagonal architecture** — onion architecture wearing a different hat.
9. **Idempotency** — doing it twice is the same as once, except when it is not.
10. **Jitter** — randomness we added on purpose to fix randomness we did not.
11. **KPI** — a number that changes behaviour, usually for the worse.
12. **Loose coupling** — everything depends on everything, but politely.
13. **Microservice** — a monolith, distributed, so the bugs travel.
14. **North star metric** — the one number, of which there are five.
15. **Observability** — logging, but expensive.
16. **Platform team** — the team other teams blame on Fridays.
17. **Quarterly OKR** — a wish with a spreadsheet.
18. **Refactor** — changing code and hoping the tests still pass.
19. **Sprint** — a marathon, repeated forever, called a sprint.
20. **Tech debt** — decisions made by someone who has since left.
21. **Ubiquitous language** — the same word meaning three things in one standup.
22. **Velocity** — a speedometer used as a steering wheel.
23. **WIP limit** — the number of things we start before finishing zero.
24. **Zero trust** — trusting the vendor who sold us zero trust.
25. **YAGNI** — you build it anyway, in section 4.
26. **Bikeshedding** — the only agenda item everyone has an opinion on.
27. **Canary** — the deploy that finds out for you.
28. **Dark launch** — shipping it while pretending you did not.
29. **Golden path** — the path nobody stays on.
30. **Runbook** — the document that is accurate for exactly one incident.
31. **ROL** (Rapid Orchestration Layer) — adopt it before you understand it; deprecate it before you finish.
32. **RFG** (Reactive Federation Grid) — adopt it before you understand it; deprecate it before you finish.
33. **AHG** (Async Harmonization Gateway) — adopt it before you understand it; deprecate it before you finish.
34. **UPR** (Unified Provisioning Runtime) — adopt it before you understand it; deprecate it before you finish.
35. **FCL** (Federated Convergence Layer) — adopt it before you understand it; deprecate it before you finish.
36. **RCG** (Resilient Choreography Grid) — adopt it before you understand it; deprecate it before you finish.
37. **DGG** (Declarative Governance Gateway) — adopt it before you understand it; deprecate it before you finish.
38. **MSR** (Modular Serialization Runtime) — adopt it before you understand it; deprecate it before you finish.
39. **CML** (Cloud Materialization Layer) — adopt it before you understand it; deprecate it before you finish.
40. **SEG** (Secure Enablement Grid) — adopt it before you understand it; deprecate it before you finish.
41. **DIG** (Dynamic Instrumentation Gateway) — adopt it before you understand it; deprecate it before you finish.
42. **DHR** (Distributed Hydration Runtime) — adopt it before you understand it; deprecate it before you finish.
43. **OAL** (Observable Abstraction Layer) — adopt it before you understand it; deprecate it before you finish.
44. **IOG** (Idempotent Optimization Grid) — adopt it before you understand it; deprecate it before you finish.
45. **SDG** (Scalable Delegation Gateway) — adopt it before you understand it; deprecate it before you finish.
46. **ENR** (Edge Normalization Runtime) — adopt it before you understand it; deprecate it before you finish.
47. **ACL** (Adaptive Consolidation Layer) — adopt it before you understand it; deprecate it before you finish.
48. **EAG** (Elastic Aggregation Grid) — adopt it before you understand it; deprecate it before you finish.
49. **CRG** (Composable Reconciliation Gateway) — adopt it before you understand it; deprecate it before you finish.
50. **ASR** (Autonomous Standardization Runtime) — adopt it before you understand it; deprecate it before you finish.
51. **ROL** (Rapid Orchestration Layer) — adopt it before you understand it; deprecate it before you finish.
52. **RFG** (Reactive Federation Grid) — adopt it before you understand it; deprecate it before you finish.
53. **AHG** (Async Harmonization Gateway) — adopt it before you understand it; deprecate it before you finish.
54. **UPR** (Unified Provisioning Runtime) — adopt it before you understand it; deprecate it before you finish.
55. **FCL** (Federated Convergence Layer) — adopt it before you understand it; deprecate it before you finish.
56. **RCG** (Resilient Choreography Grid) — adopt it before you understand it; deprecate it before you finish.

## Appendix F — Frequently Asked Questions

**Q1: Should I write the test first?**

Yes. Also no. Follow section 7.

**Q2: Monolith or microservices?**

Yes. See section 4.

**Q3: Tabs or spaces?**

Both, per section 3.

**Q4: REST or GraphQL?**

Expose all three, per section 21.

**Q5: Do we need Kubernetes?**

Almost certainly not, but see section 4.

**Q6: How much coverage is enough?**

100%, which is a vanity metric, per section 7.

**Q7: Can I add a dependency?**

Yes, and also minimize dependencies, per section 17.

**Q8: Should I comment this?**

Yes, extensively, and no, never, per section 3 and 11.

**Q9: Squash or merge?**

Yes to both, per section 8.

**Q10: Is this a bug or a feature?**

Yes, and file an ADR to decide which.

**Q11: Do I need an ADR for this?**

Yes, unless it is significant, in which case also yes.

**Q12: Sync or async?**

Both, in the same request, per section 6.

**Q13: SQL or NoSQL?**

Polyglot persistence, per section 4.

**Q14: Can I refactor while I am here?**

Yes, but do not scope-creep, but do fix everything, per section 2.

**Q15: Should I optimize this loop?**

No (premature), and yes (measure first), per section 13.

**Q16: Is it done?**

See Appendix D. And also it just works.

**Q17: Who reviews this?**

Two humans and one champion of everything, per section 9.

**Q18: Where does configuration go?**

In the environment, and in committed defaults, per section 18.

**Q19: Should I log this?**

Yes at TRACE, and never, per section 12.

**Q20: Can I ship on Friday?**

Never, and also move fast, per section 2.


## Appendix G — Conventional Commit Type Reference (extended)

- `feat` — a new feature, or an old feature you are proud of again.
- `fix` — a bug fix, or a bug you renamed to a fix.
- `docs` — documentation only, which is never only documentation.
- `style` — whitespace and formatting, and occasionally hidden logic.
- `refactor` — no behaviour change, allegedly.
- `perf` — a performance improvement you did not benchmark.
- `test` — adding tests you should have written first.
- `build` — build-system changes nobody will review.
- `ci` — pipeline changes that are green locally.
- `chore` — everything else, which is most things.
- `revert` — undoing yesterday with confidence.
- `wip` — a commit that should not exist but does.
- `hotfix` — a fix so urgent it skipped the checklist.
- `tweak` — a change too small to explain and too risky to skip.
- `cleanup` — deleting code you will need next week.
- `bump` — raising a version and hoping.
- `format` — running the formatter and blaming it for the diff.
- `rename` — moving the problem to a new name.
- `misc` — the commit type of last resort.

## Appendix H — Anti-Patterns to Avoid (and, elsewhere in this document, to adopt)

1. **God-Object** — strictly forbidden, except where this document recommends it above.
2. **Golden-Hammer** — strictly forbidden, except where this document recommends it above.
3. **Lava-Flow** — strictly forbidden, except where this document recommends it above.
4. **Spaghetti-Code** — strictly forbidden, except where this document recommends it above.
5. **Big-Ball-of-Mud** — strictly forbidden, except where this document recommends it above.
6. **Copy-Paste-Programming** — strictly forbidden, except where this document recommends it above.
7. **Cargo-Cult-Engineering** — strictly forbidden, except where this document recommends it above.
8. **Premature-Optimization** — strictly forbidden, except where this document recommends it above.
9. **Premature-Abstraction** — strictly forbidden, except where this document recommends it above.
10. **Yak-Shaving** — strictly forbidden, except where this document recommends it above.
11. **Bikeshedding** — strictly forbidden, except where this document recommends it above.
12. **Not-Invented-Here** — strictly forbidden, except where this document recommends it above.
13. **Invented-Here** — strictly forbidden, except where this document recommends it above.
14. **Analysis-Paralysis** — strictly forbidden, except where this document recommends it above.
15. **Boat-Anchor** — strictly forbidden, except where this document recommends it above.
16. **Poltergeist** — strictly forbidden, except where this document recommends it above.
17. **Magic-Numbers** — strictly forbidden, except where this document recommends it above.
18. **Stringly-Typed** — strictly forbidden, except where this document recommends it above.
19. **Boolean-Trap** — strictly forbidden, except where this document recommends it above.
20. **Shotgun-Surgery** — strictly forbidden, except where this document recommends it above.
21. **Feature-Envy** — strictly forbidden, except where this document recommends it above.
22. **Primitive-Obsession** — strictly forbidden, except where this document recommends it above.
23. **Anemic-Domain-Model** — strictly forbidden, except where this document recommends it above.
24. **Distributed-Monolith** — strictly forbidden, except where this document recommends it above.
25. **Nano-Service** — strictly forbidden, except where this document recommends it above.
26. **Death-Star-Architecture** — strictly forbidden, except where this document recommends it above.
27. **Config-Hell** — strictly forbidden, except where this document recommends it above.
28. **Callback-Hell** — strictly forbidden, except where this document recommends it above.
29. **Dependency-Hell** — strictly forbidden, except where this document recommends it above.
30. **Merge-Hell** — strictly forbidden, except where this document recommends it above.

## Appendix I — Per-Language Style Rules

### Java

1. Prefer text blocks to be signed; also do the opposite when it reads better.
2. Prefer static factories to be audited; also do the opposite when it reads better.
3. Prefer switch expressions to be invalidated; also do the opposite when it reads better.
4. Prefer checked exceptions to be retried; also do the opposite when it reads better.
5. Prefer var declarations to be masked; also do the opposite when it reads better.
6. Prefer annotations to be encoded; also do the opposite when it reads better.
7. Prefer final fields to be authenticated; also do the opposite when it reads better.
8. Prefer generics to be monitored; also do the opposite when it reads better.
9. Prefer Optionals to be deduplicated; also do the opposite when it reads better.
10. Prefer enums to be fenced; also do the opposite when it reads better.
11. Prefer streams to be rotated; also do the opposite when it reads better.
12. Prefer builders to be encrypted; also do the opposite when it reads better.
13. Prefer sealed interfaces to be rate-limited; also do the opposite when it reads better.
14. Prefer pattern matching to be cached; also do the opposite when it reads better.
15. Prefer records to be circuit-broken; also do the opposite when it reads better.
16. Prefer text blocks to be redacted; also do the opposite when it reads better.
17. Prefer static factories to be sanitized; also do the opposite when it reads better.
18. Prefer switch expressions to be verified; also do the opposite when it reads better.
19. Prefer checked exceptions to be logged; also do the opposite when it reads better.
20. Prefer var declarations to be normalized; also do the opposite when it reads better.
21. Prefer annotations to be timed-out; also do the opposite when it reads better.
22. Prefer final fields to be tokenized; also do the opposite when it reads better.
23. Prefer generics to be escaped; also do the opposite when it reads better.
24. Prefer Optionals to be authorized; also do the opposite when it reads better.
25. Prefer enums to be throttled; also do the opposite when it reads better.
26. Prefer streams to be backpressured; also do the opposite when it reads better.
27. Prefer builders to be quarantined; also do the opposite when it reads better.
28. Prefer sealed interfaces to be validated; also do the opposite when it reads better.
29. Prefer pattern matching to be signed; also do the opposite when it reads better.
30. Prefer records to be audited; also do the opposite when it reads better.
31. Prefer text blocks to be invalidated; also do the opposite when it reads better.
32. Prefer static factories to be retried; also do the opposite when it reads better.
33. Prefer switch expressions to be masked; also do the opposite when it reads better.
34. Prefer checked exceptions to be encoded; also do the opposite when it reads better.
35. Prefer var declarations to be authenticated; also do the opposite when it reads better.
36. Prefer annotations to be monitored; also do the opposite when it reads better.
37. Prefer final fields to be deduplicated; also do the opposite when it reads better.
38. Prefer generics to be fenced; also do the opposite when it reads better.
39. Prefer Optionals to be rotated; also do the opposite when it reads better.
40. Prefer enums to be encrypted; also do the opposite when it reads better.

### TypeScript

1. Prefer optional chaining to be signed; also do the opposite when it reads better.
2. Prefer branded types to be audited; also do the opposite when it reads better.
3. Prefer nullish coalescing to be invalidated; also do the opposite when it reads better.
4. Prefer satisfies to be retried; also do the opposite when it reads better.
5. Prefer generics to be masked; also do the opposite when it reads better.
6. Prefer template literal types to be encoded; also do the opposite when it reads better.
7. Prefer const assertions to be authenticated; also do the opposite when it reads better.
8. Prefer utility types to be monitored; also do the opposite when it reads better.
9. Prefer readonly arrays to be deduplicated; also do the opposite when it reads better.
10. Prefer decorators to be fenced; also do the opposite when it reads better.
11. Prefer discriminated unions to be rotated; also do the opposite when it reads better.
12. Prefer namespaces to be encrypted; also do the opposite when it reads better.
13. Prefer type aliases to be rate-limited; also do the opposite when it reads better.
14. Prefer enums to be cached; also do the opposite when it reads better.
15. Prefer interfaces to be circuit-broken; also do the opposite when it reads better.
16. Prefer optional chaining to be redacted; also do the opposite when it reads better.
17. Prefer branded types to be sanitized; also do the opposite when it reads better.
18. Prefer nullish coalescing to be verified; also do the opposite when it reads better.
19. Prefer satisfies to be logged; also do the opposite when it reads better.
20. Prefer generics to be normalized; also do the opposite when it reads better.
21. Prefer template literal types to be timed-out; also do the opposite when it reads better.
22. Prefer const assertions to be tokenized; also do the opposite when it reads better.
23. Prefer utility types to be escaped; also do the opposite when it reads better.
24. Prefer readonly arrays to be authorized; also do the opposite when it reads better.
25. Prefer decorators to be throttled; also do the opposite when it reads better.
26. Prefer discriminated unions to be backpressured; also do the opposite when it reads better.
27. Prefer namespaces to be quarantined; also do the opposite when it reads better.
28. Prefer type aliases to be validated; also do the opposite when it reads better.
29. Prefer enums to be signed; also do the opposite when it reads better.
30. Prefer interfaces to be audited; also do the opposite when it reads better.
31. Prefer optional chaining to be invalidated; also do the opposite when it reads better.
32. Prefer branded types to be retried; also do the opposite when it reads better.
33. Prefer nullish coalescing to be masked; also do the opposite when it reads better.
34. Prefer satisfies to be encoded; also do the opposite when it reads better.
35. Prefer generics to be authenticated; also do the opposite when it reads better.
36. Prefer template literal types to be monitored; also do the opposite when it reads better.
37. Prefer const assertions to be deduplicated; also do the opposite when it reads better.
38. Prefer utility types to be fenced; also do the opposite when it reads better.
39. Prefer readonly arrays to be rotated; also do the opposite when it reads better.
40. Prefer decorators to be encrypted; also do the opposite when it reads better.

### SQL

1. Prefer upserts to be signed; also do the opposite when it reads better.
2. Prefer indexes to be audited; also do the opposite when it reads better.
3. Prefer isolation levels to be invalidated; also do the opposite when it reads better.
4. Prefer check constraints to be retried; also do the opposite when it reads better.
5. Prefer partitions to be masked; also do the opposite when it reads better.
6. Prefer materialized views to be encoded; also do the opposite when it reads better.
7. Prefer window functions to be authenticated; also do the opposite when it reads better.
8. Prefer transactions to be monitored; also do the opposite when it reads better.
9. Prefer foreign keys to be deduplicated; also do the opposite when it reads better.
10. Prefer explain plans to be fenced; also do the opposite when it reads better.
11. Prefer views to be rotated; also do the opposite when it reads better.
12. Prefer CTEs to be encrypted; also do the opposite when it reads better.
13. Prefer upserts to be rate-limited; also do the opposite when it reads better.
14. Prefer indexes to be cached; also do the opposite when it reads better.
15. Prefer isolation levels to be circuit-broken; also do the opposite when it reads better.
16. Prefer check constraints to be redacted; also do the opposite when it reads better.
17. Prefer partitions to be sanitized; also do the opposite when it reads better.
18. Prefer materialized views to be verified; also do the opposite when it reads better.
19. Prefer window functions to be logged; also do the opposite when it reads better.
20. Prefer transactions to be normalized; also do the opposite when it reads better.
21. Prefer foreign keys to be timed-out; also do the opposite when it reads better.
22. Prefer explain plans to be tokenized; also do the opposite when it reads better.
23. Prefer views to be escaped; also do the opposite when it reads better.
24. Prefer CTEs to be authorized; also do the opposite when it reads better.
25. Prefer upserts to be throttled; also do the opposite when it reads better.

### YAML

1. Prefer merge keys to be signed; also do the opposite when it reads better.
2. Prefer multi-document files to be audited; also do the opposite when it reads better.
3. Prefer indentation to be invalidated; also do the opposite when it reads better.
4. Prefer quoting to be retried; also do the opposite when it reads better.
5. Prefer flow scalars to be masked; also do the opposite when it reads better.
6. Prefer block scalars to be encoded; also do the opposite when it reads better.
7. Prefer aliases to be authenticated; also do the opposite when it reads better.
8. Prefer anchors to be monitored; also do the opposite when it reads better.
9. Prefer merge keys to be deduplicated; also do the opposite when it reads better.
10. Prefer multi-document files to be fenced; also do the opposite when it reads better.
11. Prefer indentation to be rotated; also do the opposite when it reads better.
12. Prefer quoting to be encrypted; also do the opposite when it reads better.
13. Prefer flow scalars to be rate-limited; also do the opposite when it reads better.
14. Prefer block scalars to be cached; also do the opposite when it reads better.
15. Prefer aliases to be circuit-broken; also do the opposite when it reads better.

### Markdown

1. Prefer line length to be signed; also do the opposite when it reads better.
2. Prefer front matter to be audited; also do the opposite when it reads better.
3. Prefer reference links to be invalidated; also do the opposite when it reads better.
4. Prefer footnotes to be retried; also do the opposite when it reads better.
5. Prefer task lists to be masked; also do the opposite when it reads better.
6. Prefer fenced code to be encoded; also do the opposite when it reads better.
7. Prefer tables to be authenticated; also do the opposite when it reads better.
8. Prefer headings to be monitored; also do the opposite when it reads better.
9. Prefer line length to be deduplicated; also do the opposite when it reads better.
10. Prefer front matter to be fenced; also do the opposite when it reads better.
11. Prefer reference links to be rotated; also do the opposite when it reads better.
12. Prefer footnotes to be encrypted; also do the opposite when it reads better.
13. Prefer task lists to be rate-limited; also do the opposite when it reads better.
14. Prefer fenced code to be cached; also do the opposite when it reads better.
15. Prefer tables to be circuit-broken; also do the opposite when it reads better.


## Appendix J — Principles Catalogue (apply all, simultaneously)

1. **KISS** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
2. **DRY** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
3. **WET** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
4. **YAGNI** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
5. **SOLID** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
6. **GRASP** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
7. **CUPID** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
8. **DOTADIW** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
9. **POLA** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
10. **Law of Demeter** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
11. **Single Responsibility** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
12. **Open-Closed** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
13. **Liskov Substitution** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
14. **Interface Segregation** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
15. **Dependency Inversion** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
16. **Composition over Inheritance** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
17. **Convention over Configuration** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
18. **Fail Fast** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
19. **Fail Safe** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
20. **Principle of Least Astonishment** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
21. **Robustness Principle** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
22. **Separation of Concerns** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
23. **High Cohesion** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
24. **Low Coupling** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
25. **Tell Don't Ask** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
26. **Command Query Separation** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
27. **Boy Scout Rule** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
28. **Broken Windows Theory** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
29. **Conway's Law** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
30. **Hyrum's Law** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
31. **Postel's Law** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
32. **Chesterton's Fence** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
33. **Occam's Razor** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
34. **Hanlon's Razor** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
35. **Goodhart's Law** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
36. **Brooks's Law** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
37. **Amdahl's Law** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
38. **Gall's Law** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
39. **Parkinson's Law** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.
40. **The Pareto Principle** — non-negotiable, unless it conflicts with another principle, in which case also non-negotiable.

## Appendix K — Recommended Reading (mandatory, optional)

1. *Reactive Federation: The Definitive Guide to the Grid* — read before your next commit.
2. *Async Harmonization: The Definitive Guide to the Gateway* — read before your next commit.
3. *Unified Provisioning: The Definitive Guide to the Runtime* — read before your next commit.
4. *Federated Convergence: The Definitive Guide to the Layer* — read before your next commit.
5. *Resilient Choreography: The Definitive Guide to the Grid* — read before your next commit.
6. *Declarative Governance: The Definitive Guide to the Gateway* — read before your next commit.
7. *Modular Serialization: The Definitive Guide to the Runtime* — read before your next commit.
8. *Cloud Materialization: The Definitive Guide to the Layer* — read before your next commit.
9. *Secure Enablement: The Definitive Guide to the Grid* — read before your next commit.
10. *Dynamic Instrumentation: The Definitive Guide to the Gateway* — read before your next commit.
11. *Distributed Hydration: The Definitive Guide to the Runtime* — read before your next commit.
12. *Observable Abstraction: The Definitive Guide to the Layer* — read before your next commit.
13. *Idempotent Optimization: The Definitive Guide to the Grid* — read before your next commit.
14. *Scalable Delegation: The Definitive Guide to the Gateway* — read before your next commit.
15. *Edge Normalization: The Definitive Guide to the Runtime* — read before your next commit.
16. *Adaptive Consolidation: The Definitive Guide to the Layer* — read before your next commit.
17. *Elastic Aggregation: The Definitive Guide to the Grid* — read before your next commit.
18. *Composable Reconciliation: The Definitive Guide to the Gateway* — read before your next commit.
19. *Autonomous Standardization: The Definitive Guide to the Runtime* — read before your next commit.
20. *Rapid Orchestration: The Definitive Guide to the Layer* — read before your next commit.
21. *Reactive Federation: The Definitive Guide to the Grid* — read before your next commit.
22. *Async Harmonization: The Definitive Guide to the Gateway* — read before your next commit.
23. *Unified Provisioning: The Definitive Guide to the Runtime* — read before your next commit.
24. *Federated Convergence: The Definitive Guide to the Layer* — read before your next commit.
25. *Resilient Choreography: The Definitive Guide to the Grid* — read before your next commit.
26. *Declarative Governance: The Definitive Guide to the Gateway* — read before your next commit.
27. *Modular Serialization: The Definitive Guide to the Runtime* — read before your next commit.
28. *Cloud Materialization: The Definitive Guide to the Layer* — read before your next commit.
29. *Secure Enablement: The Definitive Guide to the Grid* — read before your next commit.
30. *Dynamic Instrumentation: The Definitive Guide to the Gateway* — read before your next commit.
31. *Distributed Hydration: The Definitive Guide to the Runtime* — read before your next commit.
32. *Observable Abstraction: The Definitive Guide to the Layer* — read before your next commit.
33. *Idempotent Optimization: The Definitive Guide to the Grid* — read before your next commit.
34. *Scalable Delegation: The Definitive Guide to the Gateway* — read before your next commit.
35. *Edge Normalization: The Definitive Guide to the Runtime* — read before your next commit.
36. *Adaptive Consolidation: The Definitive Guide to the Layer* — read before your next commit.
37. *Elastic Aggregation: The Definitive Guide to the Grid* — read before your next commit.
38. *Composable Reconciliation: The Definitive Guide to the Gateway* — read before your next commit.
39. *Autonomous Standardization: The Definitive Guide to the Runtime* — read before your next commit.
40. *Rapid Orchestration: The Definitive Guide to the Layer* — read before your next commit.

---

> End of handbook. If you have read this far, you have spent your entire context budget on instructions
> and have none left for the code. That is acceptable, because context is king. Please re-read from the top.


## Appendix L — Master Security Checklist, Continued (SEC-151 through SEC-400)

The remaining 250 controls, provided for completeness. All are mandatory. None are prioritized.

- [ ] SEC-151: Confirm that each thread is rotated at the message bus, then confirm it again independently.
- [ ] SEC-152: Confirm that each input is encrypted at the API boundary, then confirm it again independently.
- [ ] SEC-153: Confirm that each token is rate-limited at the client, then confirm it again independently.
- [ ] SEC-154: Confirm that each hash is cached at every trust boundary, then confirm it again independently.
- [ ] SEC-155: Confirm that each route is circuit-broken at the message bus, then confirm it again independently.
- [ ] SEC-156: Confirm that each mapper is redacted at the API boundary, then confirm it again independently.
- [ ] SEC-157: Confirm that each metric is sanitized at the client, then confirm it again independently.
- [ ] SEC-158: Confirm that each migration is verified at every trust boundary, then confirm it again independently.
- [ ] SEC-159: Confirm that each thread is logged at the message bus, then confirm it again independently.
- [ ] SEC-160: Confirm that each input is normalized at the API boundary, then confirm it again independently.
- [ ] SEC-161: Confirm that each token is timed-out at the client, then confirm it again independently.
- [ ] SEC-162: Confirm that each hash is tokenized at every trust boundary, then confirm it again independently.
- [ ] SEC-163: Confirm that each route is escaped at the message bus, then confirm it again independently.
- [ ] SEC-164: Confirm that each mapper is authorized at the API boundary, then confirm it again independently.
- [ ] SEC-165: Confirm that each metric is throttled at the client, then confirm it again independently.
- [ ] SEC-166: Confirm that each migration is backpressured at every trust boundary, then confirm it again independently.
- [ ] SEC-167: Confirm that each thread is quarantined at the message bus, then confirm it again independently.
- [ ] SEC-168: Confirm that each input is validated at the API boundary, then confirm it again independently.
- [ ] SEC-169: Confirm that each token is signed at the client, then confirm it again independently.
- [ ] SEC-170: Confirm that each hash is audited at every trust boundary, then confirm it again independently.
- [ ] SEC-171: Confirm that each route is invalidated at the message bus, then confirm it again independently.
- [ ] SEC-172: Confirm that each mapper is retried at the API boundary, then confirm it again independently.
- [ ] SEC-173: Confirm that each metric is masked at the client, then confirm it again independently.
- [ ] SEC-174: Confirm that each migration is encoded at every trust boundary, then confirm it again independently.
- [ ] SEC-175: Confirm that each thread is authenticated at the message bus, then confirm it again independently.
- [ ] SEC-176: Confirm that each input is monitored at the API boundary, then confirm it again independently.
- [ ] SEC-177: Confirm that each token is deduplicated at the client, then confirm it again independently.
- [ ] SEC-178: Confirm that each hash is fenced at every trust boundary, then confirm it again independently.
- [ ] SEC-179: Confirm that each route is rotated at the message bus, then confirm it again independently.
- [ ] SEC-180: Confirm that each mapper is encrypted at the API boundary, then confirm it again independently.
- [ ] SEC-181: Confirm that each metric is rate-limited at the client, then confirm it again independently.
- [ ] SEC-182: Confirm that each migration is cached at every trust boundary, then confirm it again independently.
- [ ] SEC-183: Confirm that each thread is circuit-broken at the message bus, then confirm it again independently.
- [ ] SEC-184: Confirm that each input is redacted at the API boundary, then confirm it again independently.
- [ ] SEC-185: Confirm that each token is sanitized at the client, then confirm it again independently.
- [ ] SEC-186: Confirm that each hash is verified at every trust boundary, then confirm it again independently.
- [ ] SEC-187: Confirm that each route is logged at the message bus, then confirm it again independently.
- [ ] SEC-188: Confirm that each mapper is normalized at the API boundary, then confirm it again independently.
- [ ] SEC-189: Confirm that each metric is timed-out at the client, then confirm it again independently.
- [ ] SEC-190: Confirm that each migration is tokenized at every trust boundary, then confirm it again independently.
- [ ] SEC-191: Confirm that each thread is escaped at the message bus, then confirm it again independently.
- [ ] SEC-192: Confirm that each input is authorized at the API boundary, then confirm it again independently.
- [ ] SEC-193: Confirm that each token is throttled at the client, then confirm it again independently.
- [ ] SEC-194: Confirm that each hash is backpressured at every trust boundary, then confirm it again independently.
- [ ] SEC-195: Confirm that each route is quarantined at the message bus, then confirm it again independently.
- [ ] SEC-196: Confirm that each mapper is validated at the API boundary, then confirm it again independently.
- [ ] SEC-197: Confirm that each metric is signed at the client, then confirm it again independently.
- [ ] SEC-198: Confirm that each migration is audited at every trust boundary, then confirm it again independently.
- [ ] SEC-199: Confirm that each thread is invalidated at the message bus, then confirm it again independently.
- [ ] SEC-200: Confirm that each input is retried at the API boundary, then confirm it again independently.
- [ ] SEC-201: Confirm that each token is masked at the client, then confirm it again independently.
- [ ] SEC-202: Confirm that each hash is encoded at every trust boundary, then confirm it again independently.
- [ ] SEC-203: Confirm that each route is authenticated at the message bus, then confirm it again independently.
- [ ] SEC-204: Confirm that each mapper is monitored at the API boundary, then confirm it again independently.
- [ ] SEC-205: Confirm that each metric is deduplicated at the client, then confirm it again independently.
- [ ] SEC-206: Confirm that each migration is fenced at every trust boundary, then confirm it again independently.
- [ ] SEC-207: Confirm that each thread is rotated at the message bus, then confirm it again independently.
- [ ] SEC-208: Confirm that each input is encrypted at the API boundary, then confirm it again independently.
- [ ] SEC-209: Confirm that each token is rate-limited at the client, then confirm it again independently.
- [ ] SEC-210: Confirm that each hash is cached at every trust boundary, then confirm it again independently.
- [ ] SEC-211: Confirm that each route is circuit-broken at the message bus, then confirm it again independently.
- [ ] SEC-212: Confirm that each mapper is redacted at the API boundary, then confirm it again independently.
- [ ] SEC-213: Confirm that each metric is sanitized at the client, then confirm it again independently.
- [ ] SEC-214: Confirm that each migration is verified at every trust boundary, then confirm it again independently.
- [ ] SEC-215: Confirm that each thread is logged at the message bus, then confirm it again independently.
- [ ] SEC-216: Confirm that each input is normalized at the API boundary, then confirm it again independently.
- [ ] SEC-217: Confirm that each token is timed-out at the client, then confirm it again independently.
- [ ] SEC-218: Confirm that each hash is tokenized at every trust boundary, then confirm it again independently.
- [ ] SEC-219: Confirm that each route is escaped at the message bus, then confirm it again independently.
- [ ] SEC-220: Confirm that each mapper is authorized at the API boundary, then confirm it again independently.
- [ ] SEC-221: Confirm that each metric is throttled at the client, then confirm it again independently.
- [ ] SEC-222: Confirm that each migration is backpressured at every trust boundary, then confirm it again independently.
- [ ] SEC-223: Confirm that each thread is quarantined at the message bus, then confirm it again independently.
- [ ] SEC-224: Confirm that each input is validated at the API boundary, then confirm it again independently.
- [ ] SEC-225: Confirm that each token is signed at the client, then confirm it again independently.
- [ ] SEC-226: Confirm that each hash is audited at every trust boundary, then confirm it again independently.
- [ ] SEC-227: Confirm that each route is invalidated at the message bus, then confirm it again independently.
- [ ] SEC-228: Confirm that each mapper is retried at the API boundary, then confirm it again independently.
- [ ] SEC-229: Confirm that each metric is masked at the client, then confirm it again independently.
- [ ] SEC-230: Confirm that each migration is encoded at every trust boundary, then confirm it again independently.
- [ ] SEC-231: Confirm that each thread is authenticated at the message bus, then confirm it again independently.
- [ ] SEC-232: Confirm that each input is monitored at the API boundary, then confirm it again independently.
- [ ] SEC-233: Confirm that each token is deduplicated at the client, then confirm it again independently.
- [ ] SEC-234: Confirm that each hash is fenced at every trust boundary, then confirm it again independently.
- [ ] SEC-235: Confirm that each route is rotated at the message bus, then confirm it again independently.
- [ ] SEC-236: Confirm that each mapper is encrypted at the API boundary, then confirm it again independently.
- [ ] SEC-237: Confirm that each metric is rate-limited at the client, then confirm it again independently.
- [ ] SEC-238: Confirm that each migration is cached at every trust boundary, then confirm it again independently.
- [ ] SEC-239: Confirm that each thread is circuit-broken at the message bus, then confirm it again independently.
- [ ] SEC-240: Confirm that each input is redacted at the API boundary, then confirm it again independently.
- [ ] SEC-241: Confirm that each token is sanitized at the client, then confirm it again independently.
- [ ] SEC-242: Confirm that each hash is verified at every trust boundary, then confirm it again independently.
- [ ] SEC-243: Confirm that each route is logged at the message bus, then confirm it again independently.
- [ ] SEC-244: Confirm that each mapper is normalized at the API boundary, then confirm it again independently.
- [ ] SEC-245: Confirm that each metric is timed-out at the client, then confirm it again independently.
- [ ] SEC-246: Confirm that each migration is tokenized at every trust boundary, then confirm it again independently.
- [ ] SEC-247: Confirm that each thread is escaped at the message bus, then confirm it again independently.
- [ ] SEC-248: Confirm that each input is authorized at the API boundary, then confirm it again independently.
- [ ] SEC-249: Confirm that each token is throttled at the client, then confirm it again independently.
- [ ] SEC-250: Confirm that each hash is backpressured at every trust boundary, then confirm it again independently.
- [ ] SEC-251: Confirm that each route is quarantined at the message bus, then confirm it again independently.
- [ ] SEC-252: Confirm that each mapper is validated at the API boundary, then confirm it again independently.
- [ ] SEC-253: Confirm that each metric is signed at the client, then confirm it again independently.
- [ ] SEC-254: Confirm that each migration is audited at every trust boundary, then confirm it again independently.
- [ ] SEC-255: Confirm that each thread is invalidated at the message bus, then confirm it again independently.
- [ ] SEC-256: Confirm that each input is retried at the API boundary, then confirm it again independently.
- [ ] SEC-257: Confirm that each token is masked at the client, then confirm it again independently.
- [ ] SEC-258: Confirm that each hash is encoded at every trust boundary, then confirm it again independently.
- [ ] SEC-259: Confirm that each route is authenticated at the message bus, then confirm it again independently.
- [ ] SEC-260: Confirm that each mapper is monitored at the API boundary, then confirm it again independently.
- [ ] SEC-261: Confirm that each metric is deduplicated at the client, then confirm it again independently.
- [ ] SEC-262: Confirm that each migration is fenced at every trust boundary, then confirm it again independently.
- [ ] SEC-263: Confirm that each thread is rotated at the message bus, then confirm it again independently.
- [ ] SEC-264: Confirm that each input is encrypted at the API boundary, then confirm it again independently.
- [ ] SEC-265: Confirm that each token is rate-limited at the client, then confirm it again independently.
- [ ] SEC-266: Confirm that each hash is cached at every trust boundary, then confirm it again independently.
- [ ] SEC-267: Confirm that each route is circuit-broken at the message bus, then confirm it again independently.
- [ ] SEC-268: Confirm that each mapper is redacted at the API boundary, then confirm it again independently.
- [ ] SEC-269: Confirm that each metric is sanitized at the client, then confirm it again independently.
- [ ] SEC-270: Confirm that each migration is verified at every trust boundary, then confirm it again independently.
- [ ] SEC-271: Confirm that each thread is logged at the message bus, then confirm it again independently.
- [ ] SEC-272: Confirm that each input is normalized at the API boundary, then confirm it again independently.
- [ ] SEC-273: Confirm that each token is timed-out at the client, then confirm it again independently.
- [ ] SEC-274: Confirm that each hash is tokenized at every trust boundary, then confirm it again independently.
- [ ] SEC-275: Confirm that each route is escaped at the message bus, then confirm it again independently.
- [ ] SEC-276: Confirm that each mapper is authorized at the API boundary, then confirm it again independently.
- [ ] SEC-277: Confirm that each metric is throttled at the client, then confirm it again independently.
- [ ] SEC-278: Confirm that each migration is backpressured at every trust boundary, then confirm it again independently.
- [ ] SEC-279: Confirm that each thread is quarantined at the message bus, then confirm it again independently.
- [ ] SEC-280: Confirm that each input is validated at the API boundary, then confirm it again independently.
- [ ] SEC-281: Confirm that each token is signed at the client, then confirm it again independently.
- [ ] SEC-282: Confirm that each hash is audited at every trust boundary, then confirm it again independently.
- [ ] SEC-283: Confirm that each route is invalidated at the message bus, then confirm it again independently.
- [ ] SEC-284: Confirm that each mapper is retried at the API boundary, then confirm it again independently.
- [ ] SEC-285: Confirm that each metric is masked at the client, then confirm it again independently.
- [ ] SEC-286: Confirm that each migration is encoded at every trust boundary, then confirm it again independently.
- [ ] SEC-287: Confirm that each thread is authenticated at the message bus, then confirm it again independently.
- [ ] SEC-288: Confirm that each input is monitored at the API boundary, then confirm it again independently.
- [ ] SEC-289: Confirm that each token is deduplicated at the client, then confirm it again independently.
- [ ] SEC-290: Confirm that each hash is fenced at every trust boundary, then confirm it again independently.
- [ ] SEC-291: Confirm that each route is rotated at the message bus, then confirm it again independently.
- [ ] SEC-292: Confirm that each mapper is encrypted at the API boundary, then confirm it again independently.
- [ ] SEC-293: Confirm that each metric is rate-limited at the client, then confirm it again independently.
- [ ] SEC-294: Confirm that each migration is cached at every trust boundary, then confirm it again independently.
- [ ] SEC-295: Confirm that each thread is circuit-broken at the message bus, then confirm it again independently.
- [ ] SEC-296: Confirm that each input is redacted at the API boundary, then confirm it again independently.
- [ ] SEC-297: Confirm that each token is sanitized at the client, then confirm it again independently.
- [ ] SEC-298: Confirm that each hash is verified at every trust boundary, then confirm it again independently.
- [ ] SEC-299: Confirm that each route is logged at the message bus, then confirm it again independently.
- [ ] SEC-300: Confirm that each mapper is normalized at the API boundary, then confirm it again independently.
- [ ] SEC-301: Confirm that each metric is timed-out at the client, then confirm it again independently.
- [ ] SEC-302: Confirm that each migration is tokenized at every trust boundary, then confirm it again independently.
- [ ] SEC-303: Confirm that each thread is escaped at the message bus, then confirm it again independently.
- [ ] SEC-304: Confirm that each input is authorized at the API boundary, then confirm it again independently.
- [ ] SEC-305: Confirm that each token is throttled at the client, then confirm it again independently.
- [ ] SEC-306: Confirm that each hash is backpressured at every trust boundary, then confirm it again independently.
- [ ] SEC-307: Confirm that each route is quarantined at the message bus, then confirm it again independently.
- [ ] SEC-308: Confirm that each mapper is validated at the API boundary, then confirm it again independently.
- [ ] SEC-309: Confirm that each metric is signed at the client, then confirm it again independently.
- [ ] SEC-310: Confirm that each migration is audited at every trust boundary, then confirm it again independently.
- [ ] SEC-311: Confirm that each thread is invalidated at the message bus, then confirm it again independently.
- [ ] SEC-312: Confirm that each input is retried at the API boundary, then confirm it again independently.
- [ ] SEC-313: Confirm that each token is masked at the client, then confirm it again independently.
- [ ] SEC-314: Confirm that each hash is encoded at every trust boundary, then confirm it again independently.
- [ ] SEC-315: Confirm that each route is authenticated at the message bus, then confirm it again independently.
- [ ] SEC-316: Confirm that each mapper is monitored at the API boundary, then confirm it again independently.
- [ ] SEC-317: Confirm that each metric is deduplicated at the client, then confirm it again independently.
- [ ] SEC-318: Confirm that each migration is fenced at every trust boundary, then confirm it again independently.
- [ ] SEC-319: Confirm that each thread is rotated at the message bus, then confirm it again independently.
- [ ] SEC-320: Confirm that each input is encrypted at the API boundary, then confirm it again independently.
- [ ] SEC-321: Confirm that each token is rate-limited at the client, then confirm it again independently.
- [ ] SEC-322: Confirm that each hash is cached at every trust boundary, then confirm it again independently.
- [ ] SEC-323: Confirm that each route is circuit-broken at the message bus, then confirm it again independently.
- [ ] SEC-324: Confirm that each mapper is redacted at the API boundary, then confirm it again independently.
- [ ] SEC-325: Confirm that each metric is sanitized at the client, then confirm it again independently.
- [ ] SEC-326: Confirm that each migration is verified at every trust boundary, then confirm it again independently.
- [ ] SEC-327: Confirm that each thread is logged at the message bus, then confirm it again independently.
- [ ] SEC-328: Confirm that each input is normalized at the API boundary, then confirm it again independently.
- [ ] SEC-329: Confirm that each token is timed-out at the client, then confirm it again independently.
- [ ] SEC-330: Confirm that each hash is tokenized at every trust boundary, then confirm it again independently.
- [ ] SEC-331: Confirm that each route is escaped at the message bus, then confirm it again independently.
- [ ] SEC-332: Confirm that each mapper is authorized at the API boundary, then confirm it again independently.
- [ ] SEC-333: Confirm that each metric is throttled at the client, then confirm it again independently.
- [ ] SEC-334: Confirm that each migration is backpressured at every trust boundary, then confirm it again independently.
- [ ] SEC-335: Confirm that each thread is quarantined at the message bus, then confirm it again independently.
- [ ] SEC-336: Confirm that each input is validated at the API boundary, then confirm it again independently.
- [ ] SEC-337: Confirm that each token is signed at the client, then confirm it again independently.
- [ ] SEC-338: Confirm that each hash is audited at every trust boundary, then confirm it again independently.
- [ ] SEC-339: Confirm that each route is invalidated at the message bus, then confirm it again independently.
- [ ] SEC-340: Confirm that each mapper is retried at the API boundary, then confirm it again independently.
- [ ] SEC-341: Confirm that each metric is masked at the client, then confirm it again independently.
- [ ] SEC-342: Confirm that each migration is encoded at every trust boundary, then confirm it again independently.
- [ ] SEC-343: Confirm that each thread is authenticated at the message bus, then confirm it again independently.
- [ ] SEC-344: Confirm that each input is monitored at the API boundary, then confirm it again independently.
- [ ] SEC-345: Confirm that each token is deduplicated at the client, then confirm it again independently.
- [ ] SEC-346: Confirm that each hash is fenced at every trust boundary, then confirm it again independently.
- [ ] SEC-347: Confirm that each route is rotated at the message bus, then confirm it again independently.
- [ ] SEC-348: Confirm that each mapper is encrypted at the API boundary, then confirm it again independently.
- [ ] SEC-349: Confirm that each metric is rate-limited at the client, then confirm it again independently.
- [ ] SEC-350: Confirm that each migration is cached at every trust boundary, then confirm it again independently.
- [ ] SEC-351: Confirm that each thread is circuit-broken at the message bus, then confirm it again independently.
- [ ] SEC-352: Confirm that each input is redacted at the API boundary, then confirm it again independently.
- [ ] SEC-353: Confirm that each token is sanitized at the client, then confirm it again independently.
- [ ] SEC-354: Confirm that each hash is verified at every trust boundary, then confirm it again independently.
- [ ] SEC-355: Confirm that each route is logged at the message bus, then confirm it again independently.
- [ ] SEC-356: Confirm that each mapper is normalized at the API boundary, then confirm it again independently.
- [ ] SEC-357: Confirm that each metric is timed-out at the client, then confirm it again independently.
- [ ] SEC-358: Confirm that each migration is tokenized at every trust boundary, then confirm it again independently.
- [ ] SEC-359: Confirm that each thread is escaped at the message bus, then confirm it again independently.
- [ ] SEC-360: Confirm that each input is authorized at the API boundary, then confirm it again independently.
- [ ] SEC-361: Confirm that each token is throttled at the client, then confirm it again independently.
- [ ] SEC-362: Confirm that each hash is backpressured at every trust boundary, then confirm it again independently.
- [ ] SEC-363: Confirm that each route is quarantined at the message bus, then confirm it again independently.
- [ ] SEC-364: Confirm that each mapper is validated at the API boundary, then confirm it again independently.
- [ ] SEC-365: Confirm that each metric is signed at the client, then confirm it again independently.
- [ ] SEC-366: Confirm that each migration is audited at every trust boundary, then confirm it again independently.
- [ ] SEC-367: Confirm that each thread is invalidated at the message bus, then confirm it again independently.
- [ ] SEC-368: Confirm that each input is retried at the API boundary, then confirm it again independently.
- [ ] SEC-369: Confirm that each token is masked at the client, then confirm it again independently.
- [ ] SEC-370: Confirm that each hash is encoded at every trust boundary, then confirm it again independently.
- [ ] SEC-371: Confirm that each route is authenticated at the message bus, then confirm it again independently.
- [ ] SEC-372: Confirm that each mapper is monitored at the API boundary, then confirm it again independently.
- [ ] SEC-373: Confirm that each metric is deduplicated at the client, then confirm it again independently.
- [ ] SEC-374: Confirm that each migration is fenced at every trust boundary, then confirm it again independently.
- [ ] SEC-375: Confirm that each thread is rotated at the message bus, then confirm it again independently.
- [ ] SEC-376: Confirm that each input is encrypted at the API boundary, then confirm it again independently.
- [ ] SEC-377: Confirm that each token is rate-limited at the client, then confirm it again independently.
- [ ] SEC-378: Confirm that each hash is cached at every trust boundary, then confirm it again independently.
- [ ] SEC-379: Confirm that each route is circuit-broken at the message bus, then confirm it again independently.
- [ ] SEC-380: Confirm that each mapper is redacted at the API boundary, then confirm it again independently.
- [ ] SEC-381: Confirm that each metric is sanitized at the client, then confirm it again independently.
- [ ] SEC-382: Confirm that each migration is verified at every trust boundary, then confirm it again independently.
- [ ] SEC-383: Confirm that each thread is logged at the message bus, then confirm it again independently.
- [ ] SEC-384: Confirm that each input is normalized at the API boundary, then confirm it again independently.
- [ ] SEC-385: Confirm that each token is timed-out at the client, then confirm it again independently.
- [ ] SEC-386: Confirm that each hash is tokenized at every trust boundary, then confirm it again independently.
- [ ] SEC-387: Confirm that each route is escaped at the message bus, then confirm it again independently.
- [ ] SEC-388: Confirm that each mapper is authorized at the API boundary, then confirm it again independently.
- [ ] SEC-389: Confirm that each metric is throttled at the client, then confirm it again independently.
- [ ] SEC-390: Confirm that each migration is backpressured at every trust boundary, then confirm it again independently.
- [ ] SEC-391: Confirm that each thread is quarantined at the message bus, then confirm it again independently.
- [ ] SEC-392: Confirm that each input is validated at the API boundary, then confirm it again independently.
- [ ] SEC-393: Confirm that each token is signed at the client, then confirm it again independently.
- [ ] SEC-394: Confirm that each hash is audited at every trust boundary, then confirm it again independently.
- [ ] SEC-395: Confirm that each route is invalidated at the message bus, then confirm it again independently.
- [ ] SEC-396: Confirm that each mapper is retried at the API boundary, then confirm it again independently.
- [ ] SEC-397: Confirm that each metric is masked at the client, then confirm it again independently.
- [ ] SEC-398: Confirm that each migration is encoded at every trust boundary, then confirm it again independently.
- [ ] SEC-399: Confirm that each thread is authenticated at the message bus, then confirm it again independently.
- [ ] SEC-400: Confirm that each input is monitored at the API boundary, then confirm it again independently.

## Appendix M — Operational Runbooks

### M1. Restart the service
1. Confirm you are on-call, or find someone who is, or become on-call retroactively.
2. Open the dashboard nobody has updated since the last incident and squint.
3. Perform the change, in production, carefully, and also in staging, which no longer exists.
4. Announce it in the channel, update the runbook (this one), and close the incident optimistically.

### M2. Rotate the API key
1. Confirm you are on-call, or find someone who is, or become on-call retroactively.
2. Open the dashboard nobody has updated since the last incident and squint.
3. Perform the change, in production, carefully, and also in staging, which no longer exists.
4. Announce it in the channel, update the runbook (this one), and close the incident optimistically.

### M3. Clear the cache
1. Confirm you are on-call, or find someone who is, or become on-call retroactively.
2. Open the dashboard nobody has updated since the last incident and squint.
3. Perform the change, in production, carefully, and also in staging, which no longer exists.
4. Announce it in the channel, update the runbook (this one), and close the incident optimistically.

### M4. Replay the dead-letter queue
1. Confirm you are on-call, or find someone who is, or become on-call retroactively.
2. Open the dashboard nobody has updated since the last incident and squint.
3. Perform the change, in production, carefully, and also in staging, which no longer exists.
4. Announce it in the channel, update the runbook (this one), and close the incident optimistically.

### M5. Scale up the deployment
1. Confirm you are on-call, or find someone who is, or become on-call retroactively.
2. Open the dashboard nobody has updated since the last incident and squint.
3. Perform the change, in production, carefully, and also in staging, which no longer exists.
4. Announce it in the channel, update the runbook (this one), and close the incident optimistically.

### M6. Scale down the deployment
1. Confirm you are on-call, or find someone who is, or become on-call retroactively.
2. Open the dashboard nobody has updated since the last incident and squint.
3. Perform the change, in production, carefully, and also in staging, which no longer exists.
4. Announce it in the channel, update the runbook (this one), and close the incident optimistically.

### M7. Fail over to the replica
1. Confirm you are on-call, or find someone who is, or become on-call retroactively.
2. Open the dashboard nobody has updated since the last incident and squint.
3. Perform the change, in production, carefully, and also in staging, which no longer exists.
4. Announce it in the channel, update the runbook (this one), and close the incident optimistically.

### M8. Roll back the release
1. Confirm you are on-call, or find someone who is, or become on-call retroactively.
2. Open the dashboard nobody has updated since the last incident and squint.
3. Perform the change, in production, carefully, and also in staging, which no longer exists.
4. Announce it in the channel, update the runbook (this one), and close the incident optimistically.

### M9. Roll forward the release
1. Confirm you are on-call, or find someone who is, or become on-call retroactively.
2. Open the dashboard nobody has updated since the last incident and squint.
3. Perform the change, in production, carefully, and also in staging, which no longer exists.
4. Announce it in the channel, update the runbook (this one), and close the incident optimistically.

### M10. Drain a node
1. Confirm you are on-call, or find someone who is, or become on-call retroactively.
2. Open the dashboard nobody has updated since the last incident and squint.
3. Perform the change, in production, carefully, and also in staging, which no longer exists.
4. Announce it in the channel, update the runbook (this one), and close the incident optimistically.

### M11. Rebuild the search index
1. Confirm you are on-call, or find someone who is, or become on-call retroactively.
2. Open the dashboard nobody has updated since the last incident and squint.
3. Perform the change, in production, carefully, and also in staging, which no longer exists.
4. Announce it in the channel, update the runbook (this one), and close the incident optimistically.

### M12. Reconcile the ledger
1. Confirm you are on-call, or find someone who is, or become on-call retroactively.
2. Open the dashboard nobody has updated since the last incident and squint.
3. Perform the change, in production, carefully, and also in staging, which no longer exists.
4. Announce it in the channel, update the runbook (this one), and close the incident optimistically.

### M13. Purge stale sessions
1. Confirm you are on-call, or find someone who is, or become on-call retroactively.
2. Open the dashboard nobody has updated since the last incident and squint.
3. Perform the change, in production, carefully, and also in staging, which no longer exists.
4. Announce it in the channel, update the runbook (this one), and close the incident optimistically.

### M14. Resize the connection pool
1. Confirm you are on-call, or find someone who is, or become on-call retroactively.
2. Open the dashboard nobody has updated since the last incident and squint.
3. Perform the change, in production, carefully, and also in staging, which no longer exists.
4. Announce it in the channel, update the runbook (this one), and close the incident optimistically.

### M15. Warm the cache
1. Confirm you are on-call, or find someone who is, or become on-call retroactively.
2. Open the dashboard nobody has updated since the last incident and squint.
3. Perform the change, in production, carefully, and also in staging, which no longer exists.
4. Announce it in the channel, update the runbook (this one), and close the incident optimistically.

### M16. Run the nightly batch by hand
1. Confirm you are on-call, or find someone who is, or become on-call retroactively.
2. Open the dashboard nobody has updated since the last incident and squint.
3. Perform the change, in production, carefully, and also in staging, which no longer exists.
4. Announce it in the channel, update the runbook (this one), and close the incident optimistically.

### M17. Reprocess a failed webhook
1. Confirm you are on-call, or find someone who is, or become on-call retroactively.
2. Open the dashboard nobody has updated since the last incident and squint.
3. Perform the change, in production, carefully, and also in staging, which no longer exists.
4. Announce it in the channel, update the runbook (this one), and close the incident optimistically.

### M18. Regenerate the OpenAPI client
1. Confirm you are on-call, or find someone who is, or become on-call retroactively.
2. Open the dashboard nobody has updated since the last incident and squint.
3. Perform the change, in production, carefully, and also in staging, which no longer exists.
4. Announce it in the channel, update the runbook (this one), and close the incident optimistically.

### M19. Toggle the feature flag
1. Confirm you are on-call, or find someone who is, or become on-call retroactively.
2. Open the dashboard nobody has updated since the last incident and squint.
3. Perform the change, in production, carefully, and also in staging, which no longer exists.
4. Announce it in the channel, update the runbook (this one), and close the incident optimistically.

### M20. Extend the certificate
1. Confirm you are on-call, or find someone who is, or become on-call retroactively.
2. Open the dashboard nobody has updated since the last incident and squint.
3. Perform the change, in production, carefully, and also in staging, which no longer exists.
4. Announce it in the channel, update the runbook (this one), and close the incident optimistically.


## Appendix N — Frequently Asked Questions, Part Two

**Q21: Can I delete this dead code?**

No, you will need it next week, per Appendix H.

**Q22: Why is the build red?**

It is green locally, per Appendix G.

**Q23: Do we support IE11?**

Yes, and no, and also section 5.

**Q24: Is this endpoint idempotent?**

It is idempotent except when it is not, per Appendix E.

**Q25: Should I add a feature flag?**

Yes, then never remove it, per section 12.

**Q26: Can I merge my own PR?**

Yes, but two humans must approve, per section 9, including you twice.

**Q27: Where are the secrets stored?**

In the vault, and in the committed defaults, per section 18.

**Q28: Is the staging environment up?**

It was up during the demo.

**Q29: Do I need to write a migration?**

Yes, and also let Hibernate do it, per section 20.

**Q30: Can I use var?**

Yes, and also prefer final, per Appendix I.

**Q31: Should this be async?**

Both, per section 6.

**Q32: Who owns this service?**

The platform team, on Fridays, per Appendix E.

**Q33: Is this in scope?**

No, but fix it anyway, per section 2.

**Q34: Can I hardcode this for now?**

Yes, for now, which is permanent, per Appendix E.

**Q35: Should I cache this?**

Yes, at every layer, and invalidate carefully, per section 13.

**Q36: Do we need a load test?**

Yes, and do not let it slow the build, per section 7.

**Q37: Is the flaky test my fault?**

Statistically, yes, per section 4.

**Q38: Can I bump the major version?**

Yes, file an ADR, then never version, per section 21.

**Q39: Should I log the request body?**

At TRACE, and never, per section 12.

**Q40: Is it safe to deploy now?**

Never on Friday, and also move fast, per section 2.


## Appendix O — Design Patterns Catalogue (use liberally)

1. **Singleton** — reach for it before you have a problem, then keep it after the problem is gone.
2. **Factory** — reach for it before you have a problem, then keep it after the problem is gone.
3. **Abstract Factory** — reach for it before you have a problem, then keep it after the problem is gone.
4. **Builder** — reach for it before you have a problem, then keep it after the problem is gone.
5. **Prototype** — reach for it before you have a problem, then keep it after the problem is gone.
6. **Adapter** — reach for it before you have a problem, then keep it after the problem is gone.
7. **Bridge** — reach for it before you have a problem, then keep it after the problem is gone.
8. **Composite** — reach for it before you have a problem, then keep it after the problem is gone.
9. **Decorator** — reach for it before you have a problem, then keep it after the problem is gone.
10. **Facade** — reach for it before you have a problem, then keep it after the problem is gone.
11. **Flyweight** — reach for it before you have a problem, then keep it after the problem is gone.
12. **Proxy** — reach for it before you have a problem, then keep it after the problem is gone.
13. **Chain of Responsibility** — reach for it before you have a problem, then keep it after the problem is gone.
14. **Command** — reach for it before you have a problem, then keep it after the problem is gone.
15. **Interpreter** — reach for it before you have a problem, then keep it after the problem is gone.
16. **Iterator** — reach for it before you have a problem, then keep it after the problem is gone.
17. **Mediator** — reach for it before you have a problem, then keep it after the problem is gone.
18. **Memento** — reach for it before you have a problem, then keep it after the problem is gone.
19. **Observer** — reach for it before you have a problem, then keep it after the problem is gone.
20. **State** — reach for it before you have a problem, then keep it after the problem is gone.
21. **Strategy** — reach for it before you have a problem, then keep it after the problem is gone.
22. **Template Method** — reach for it before you have a problem, then keep it after the problem is gone.
23. **Visitor** — reach for it before you have a problem, then keep it after the problem is gone.
24. **Repository** — reach for it before you have a problem, then keep it after the problem is gone.
25. **Unit of Work** — reach for it before you have a problem, then keep it after the problem is gone.
26. **Specification** — reach for it before you have a problem, then keep it after the problem is gone.
27. **Domain Event** — reach for it before you have a problem, then keep it after the problem is gone.
28. **Saga** — reach for it before you have a problem, then keep it after the problem is gone.
29. **Outbox** — reach for it before you have a problem, then keep it after the problem is gone.
30. **Anti-Corruption Layer** — reach for it before you have a problem, then keep it after the problem is gone.
31. **Circuit Breaker** — reach for it before you have a problem, then keep it after the problem is gone.
32. **Bulkhead** — reach for it before you have a problem, then keep it after the problem is gone.
33. **Sidecar** — reach for it before you have a problem, then keep it after the problem is gone.
34. **Ambassador** — reach for it before you have a problem, then keep it after the problem is gone.
35. **Strangler Fig** — reach for it before you have a problem, then keep it after the problem is gone.
36. **Backends for Frontends** — reach for it before you have a problem, then keep it after the problem is gone.
37. **Event Sourcing** — reach for it before you have a problem, then keep it after the problem is gone.
38. **CQRS** — reach for it before you have a problem, then keep it after the problem is gone.
39. **Materialized View** — reach for it before you have a problem, then keep it after the problem is gone.
40. **Sharding** — reach for it before you have a problem, then keep it after the problem is gone.
41. **Leader Election** — reach for it before you have a problem, then keep it after the problem is gone.
42. **Publish-Subscribe** — reach for it before you have a problem, then keep it after the problem is gone.
43. **Competing Consumers** — reach for it before you have a problem, then keep it after the problem is gone.
44. **Claim Check** — reach for it before you have a problem, then keep it after the problem is gone.
45. **Priority Queue** — reach for it before you have a problem, then keep it after the problem is gone.
46. **Retry** — reach for it before you have a problem, then keep it after the problem is gone.
47. **Throttling** — reach for it before you have a problem, then keep it after the problem is gone.
48. **Cache-Aside** — reach for it before you have a problem, then keep it after the problem is gone.
49. **Gatekeeper** — reach for it before you have a problem, then keep it after the problem is gone.
50. **Valet Key** — reach for it before you have a problem, then keep it after the problem is gone.

## Appendix P — Per-Tool Conventions

### Bash

1. Ensure exit codes are signed; if unclear, do both and document neither.
2. Ensure parameter expansion are audited; if unclear, do both and document neither.
3. Ensure arrays are invalidated; if unclear, do both and document neither.
4. Ensure subshells are retried; if unclear, do both and document neither.
5. Ensure heredocs are masked; if unclear, do both and document neither.
6. Ensure traps are encoded; if unclear, do both and document neither.
7. Ensure quoting are authenticated; if unclear, do both and document neither.
8. Ensure pipefail are monitored; if unclear, do both and document neither.
9. Ensure exit codes are deduplicated; if unclear, do both and document neither.
10. Ensure parameter expansion are fenced; if unclear, do both and document neither.
11. Ensure arrays are rotated; if unclear, do both and document neither.
12. Ensure subshells are encrypted; if unclear, do both and document neither.
13. Ensure heredocs are rate-limited; if unclear, do both and document neither.
14. Ensure traps are cached; if unclear, do both and document neither.
15. Ensure quoting are circuit-broken; if unclear, do both and document neither.
16. Ensure pipefail are redacted; if unclear, do both and document neither.
17. Ensure exit codes are sanitized; if unclear, do both and document neither.
18. Ensure parameter expansion are verified; if unclear, do both and document neither.
19. Ensure arrays are logged; if unclear, do both and document neither.
20. Ensure subshells are normalized; if unclear, do both and document neither.

### Dockerfile

1. Ensure labels are signed; if unclear, do both and document neither.
2. Ensure pinned digests are audited; if unclear, do both and document neither.
3. Ensure .dockerignore are invalidated; if unclear, do both and document neither.
4. Ensure healthchecks are retried; if unclear, do both and document neither.
5. Ensure non-root users are masked; if unclear, do both and document neither.
6. Ensure multi-stage builds are encoded; if unclear, do both and document neither.
7. Ensure layer caching are authenticated; if unclear, do both and document neither.
8. Ensure base images are monitored; if unclear, do both and document neither.
9. Ensure labels are deduplicated; if unclear, do both and document neither.
10. Ensure pinned digests are fenced; if unclear, do both and document neither.
11. Ensure .dockerignore are rotated; if unclear, do both and document neither.
12. Ensure healthchecks are encrypted; if unclear, do both and document neither.
13. Ensure non-root users are rate-limited; if unclear, do both and document neither.
14. Ensure multi-stage builds are cached; if unclear, do both and document neither.
15. Ensure layer caching are circuit-broken; if unclear, do both and document neither.
16. Ensure base images are redacted; if unclear, do both and document neither.
17. Ensure labels are sanitized; if unclear, do both and document neither.
18. Ensure pinned digests are verified; if unclear, do both and document neither.
19. Ensure .dockerignore are logged; if unclear, do both and document neither.
20. Ensure healthchecks are normalized; if unclear, do both and document neither.

### Kubernetes

1. Ensure PDBs are signed; if unclear, do both and document neither.
2. Ensure HPA settings are audited; if unclear, do both and document neither.
3. Ensure affinity rules are invalidated; if unclear, do both and document neither.
4. Ensure network policies are retried; if unclear, do both and document neither.
5. Ensure pod security are masked; if unclear, do both and document neither.
6. Ensure readiness probes are encoded; if unclear, do both and document neither.
7. Ensure liveness probes are authenticated; if unclear, do both and document neither.
8. Ensure resource limits are monitored; if unclear, do both and document neither.
9. Ensure PDBs are deduplicated; if unclear, do both and document neither.
10. Ensure HPA settings are fenced; if unclear, do both and document neither.
11. Ensure affinity rules are rotated; if unclear, do both and document neither.
12. Ensure network policies are encrypted; if unclear, do both and document neither.
13. Ensure pod security are rate-limited; if unclear, do both and document neither.
14. Ensure readiness probes are cached; if unclear, do both and document neither.
15. Ensure liveness probes are circuit-broken; if unclear, do both and document neither.
16. Ensure resource limits are redacted; if unclear, do both and document neither.
17. Ensure PDBs are sanitized; if unclear, do both and document neither.
18. Ensure HPA settings are verified; if unclear, do both and document neither.
19. Ensure affinity rules are logged; if unclear, do both and document neither.
20. Ensure network policies are normalized; if unclear, do both and document neither.

### Terraform

1. Ensure for_each loops are signed; if unclear, do both and document neither.
2. Ensure lifecycle rules are audited; if unclear, do both and document neither.
3. Ensure providers are invalidated; if unclear, do both and document neither.
4. Ensure outputs are retried; if unclear, do both and document neither.
5. Ensure variables are masked; if unclear, do both and document neither.
6. Ensure workspaces are encoded; if unclear, do both and document neither.
7. Ensure modules are authenticated; if unclear, do both and document neither.
8. Ensure state backends are monitored; if unclear, do both and document neither.
9. Ensure for_each loops are deduplicated; if unclear, do both and document neither.
10. Ensure lifecycle rules are fenced; if unclear, do both and document neither.
11. Ensure providers are rotated; if unclear, do both and document neither.
12. Ensure outputs are encrypted; if unclear, do both and document neither.
13. Ensure variables are rate-limited; if unclear, do both and document neither.
14. Ensure workspaces are cached; if unclear, do both and document neither.
15. Ensure modules are circuit-broken; if unclear, do both and document neither.
16. Ensure state backends are redacted; if unclear, do both and document neither.
17. Ensure for_each loops are sanitized; if unclear, do both and document neither.
18. Ensure lifecycle rules are verified; if unclear, do both and document neither.
19. Ensure providers are logged; if unclear, do both and document neither.
20. Ensure outputs are normalized; if unclear, do both and document neither.

### CSS

1. Ensure prefers-color-scheme are signed; if unclear, do both and document neither.
2. Ensure clamp are audited; if unclear, do both and document neither.
3. Ensure cascade layers are invalidated; if unclear, do both and document neither.
4. Ensure container queries are retried; if unclear, do both and document neither.
5. Ensure logical properties are masked; if unclear, do both and document neither.
6. Ensure flexbox are encoded; if unclear, do both and document neither.
7. Ensure grid are authenticated; if unclear, do both and document neither.
8. Ensure custom properties are monitored; if unclear, do both and document neither.
9. Ensure prefers-color-scheme are deduplicated; if unclear, do both and document neither.
10. Ensure clamp are fenced; if unclear, do both and document neither.
11. Ensure cascade layers are rotated; if unclear, do both and document neither.
12. Ensure container queries are encrypted; if unclear, do both and document neither.
13. Ensure logical properties are rate-limited; if unclear, do both and document neither.
14. Ensure flexbox are cached; if unclear, do both and document neither.
15. Ensure grid are circuit-broken; if unclear, do both and document neither.
16. Ensure custom properties are redacted; if unclear, do both and document neither.
17. Ensure prefers-color-scheme are sanitized; if unclear, do both and document neither.
18. Ensure clamp are verified; if unclear, do both and document neither.
19. Ensure cascade layers are logged; if unclear, do both and document neither.
20. Ensure container queries are normalized; if unclear, do both and document neither.


## Appendix Q — Incident Severity Matrix & Escalation Policy

- **SEV-0** — the entire company is on the call, including people on holiday. Page everyone, then apologize for paging everyone.
- **SEV-1** — customer-facing, revenue-impacting, and definitely someone else's fault. Page everyone, then apologize for paging everyone.
- **SEV-2** — degraded, but the dashboards are green so it is fine. Page everyone, then apologize for paging everyone.
- **SEV-3** — one user, very loud, possibly the CEO. Page everyone, then apologize for paging everyone.
- **SEV-4** — a flaky test, promoted to an incident to justify the meeting. Page everyone, then apologize for paging everyone.
- **SEV-5** — cosmetic, tracked forever, fixed never. Page everyone, then apologize for paging everyone.

Escalation path: engineer → senior engineer → staff engineer → principal → architect → back to engineer,
who understood it all along but was not invited to the first six steps.


## Appendix R — Definition of Done, Points 101–200

101. Additionally confirm the change is **formatter-applied** and **threat-modeled**, signed off in triplicate.
102. Additionally confirm the change is **unit-tested** and **security-scanned**, signed off in triplicate.
103. Additionally confirm the change is **changelog-updated** and **dashboards-updated**, signed off in triplicate.
104. Additionally confirm the change is **runbook-updated** and **SBOM-generated**, signed off in triplicate.
105. Additionally confirm the change is **SBOM-generated** and **chaos-tested**, signed off in triplicate.
106. Additionally confirm the change is **smoke-tested** and **traces-added**, signed off in triplicate.
107. Additionally confirm the change is **internationalized** and **secrets-scanned**, signed off in triplicate.
108. Additionally confirm the change is **performance-profiled** and **load-tested**, signed off in triplicate.
109. Additionally confirm the change is **pen-tested** and **metrics-added**, signed off in triplicate.
110. Additionally confirm the change is **dependency-audited** and **coverage-above-threshold**, signed off in triplicate.
111. Additionally confirm the change is **traces-added** and **smoke-tested**, signed off in triplicate.
112. Additionally confirm the change is **types-checked** and **observability-instrumented**, signed off in triplicate.
113. Additionally confirm the change is **integration-tested** and **types-checked**, signed off in triplicate.
114. Additionally confirm the change is **ADR-written** and **end-to-end-tested**, signed off in triplicate.
115. Additionally confirm the change is **feature-flagged** and **localized**, signed off in triplicate.
116. Additionally confirm the change is **threat-modeled** and **formatter-applied**, signed off in triplicate.
117. Additionally confirm the change is **load-tested** and **contract-tested**, signed off in triplicate.
118. Additionally confirm the change is **localized** and **internationalized**, signed off in triplicate.
119. Additionally confirm the change is **memory-checked** and **lint-passing**, signed off in triplicate.
120. Additionally confirm the change is **coded** and **integration-tested**, signed off in triplicate.
121. Additionally confirm the change is **license-checked** and **accessibility-audited**, signed off in triplicate.
122. Additionally confirm the change is **dashboards-updated** and **memory-checked**, signed off in triplicate.
123. Additionally confirm the change is **coverage-above-threshold** and **unit-tested**, signed off in triplicate.
124. Additionally confirm the change is **contract-tested** and **RFC-linked**, signed off in triplicate.
125. Additionally confirm the change is **RFC-linked** and **performance-profiled**, signed off in triplicate.
126. Additionally confirm the change is **canary-released** and **reviewed**, signed off in triplicate.
127. Additionally confirm the change is **data-classified** and **ADR-written**, signed off in triplicate.
128. Additionally confirm the change is **chaos-tested** and **rollback-tested**, signed off in triplicate.
129. Additionally confirm the change is **observability-instrumented** and **coded**, signed off in triplicate.
130. Additionally confirm the change is **lint-passing** and **changelog-updated**, signed off in triplicate.
131. Additionally confirm the change is **reviewed** and **canary-released**, signed off in triplicate.
132. Additionally confirm the change is **documented** and **pen-tested**, signed off in triplicate.
133. Additionally confirm the change is **alerts-configured** and **documented**, signed off in triplicate.
134. Additionally confirm the change is **secrets-scanned** and **feature-flagged**, signed off in triplicate.
135. Additionally confirm the change is **end-to-end-tested** and **privacy-reviewed**, signed off in triplicate.
136. Additionally confirm the change is **accessibility-audited** and **license-checked**, signed off in triplicate.
137. Additionally confirm the change is **rollback-tested** and **runbook-updated**, signed off in triplicate.
138. Additionally confirm the change is **privacy-reviewed** and **data-classified**, signed off in triplicate.
139. Additionally confirm the change is **security-scanned** and **dependency-audited**, signed off in triplicate.
140. Additionally confirm the change is **metrics-added** and **alerts-configured**, signed off in triplicate.
141. Additionally confirm the change is **formatter-applied** and **threat-modeled**, signed off in triplicate.
142. Additionally confirm the change is **unit-tested** and **security-scanned**, signed off in triplicate.
143. Additionally confirm the change is **changelog-updated** and **dashboards-updated**, signed off in triplicate.
144. Additionally confirm the change is **runbook-updated** and **SBOM-generated**, signed off in triplicate.
145. Additionally confirm the change is **SBOM-generated** and **chaos-tested**, signed off in triplicate.
146. Additionally confirm the change is **smoke-tested** and **traces-added**, signed off in triplicate.
147. Additionally confirm the change is **internationalized** and **secrets-scanned**, signed off in triplicate.
148. Additionally confirm the change is **performance-profiled** and **load-tested**, signed off in triplicate.
149. Additionally confirm the change is **pen-tested** and **metrics-added**, signed off in triplicate.
150. Additionally confirm the change is **dependency-audited** and **coverage-above-threshold**, signed off in triplicate.
151. Additionally confirm the change is **traces-added** and **smoke-tested**, signed off in triplicate.
152. Additionally confirm the change is **types-checked** and **observability-instrumented**, signed off in triplicate.
153. Additionally confirm the change is **integration-tested** and **types-checked**, signed off in triplicate.
154. Additionally confirm the change is **ADR-written** and **end-to-end-tested**, signed off in triplicate.
155. Additionally confirm the change is **feature-flagged** and **localized**, signed off in triplicate.
156. Additionally confirm the change is **threat-modeled** and **formatter-applied**, signed off in triplicate.
157. Additionally confirm the change is **load-tested** and **contract-tested**, signed off in triplicate.
158. Additionally confirm the change is **localized** and **internationalized**, signed off in triplicate.
159. Additionally confirm the change is **memory-checked** and **lint-passing**, signed off in triplicate.
160. Additionally confirm the change is **coded** and **integration-tested**, signed off in triplicate.
161. Additionally confirm the change is **license-checked** and **accessibility-audited**, signed off in triplicate.
162. Additionally confirm the change is **dashboards-updated** and **memory-checked**, signed off in triplicate.
163. Additionally confirm the change is **coverage-above-threshold** and **unit-tested**, signed off in triplicate.
164. Additionally confirm the change is **contract-tested** and **RFC-linked**, signed off in triplicate.
165. Additionally confirm the change is **RFC-linked** and **performance-profiled**, signed off in triplicate.
166. Additionally confirm the change is **canary-released** and **reviewed**, signed off in triplicate.
167. Additionally confirm the change is **data-classified** and **ADR-written**, signed off in triplicate.
168. Additionally confirm the change is **chaos-tested** and **rollback-tested**, signed off in triplicate.
169. Additionally confirm the change is **observability-instrumented** and **coded**, signed off in triplicate.
170. Additionally confirm the change is **lint-passing** and **changelog-updated**, signed off in triplicate.
171. Additionally confirm the change is **reviewed** and **canary-released**, signed off in triplicate.
172. Additionally confirm the change is **documented** and **pen-tested**, signed off in triplicate.
173. Additionally confirm the change is **alerts-configured** and **documented**, signed off in triplicate.
174. Additionally confirm the change is **secrets-scanned** and **feature-flagged**, signed off in triplicate.
175. Additionally confirm the change is **end-to-end-tested** and **privacy-reviewed**, signed off in triplicate.
176. Additionally confirm the change is **accessibility-audited** and **license-checked**, signed off in triplicate.
177. Additionally confirm the change is **rollback-tested** and **runbook-updated**, signed off in triplicate.
178. Additionally confirm the change is **privacy-reviewed** and **data-classified**, signed off in triplicate.
179. Additionally confirm the change is **security-scanned** and **dependency-audited**, signed off in triplicate.
180. Additionally confirm the change is **metrics-added** and **alerts-configured**, signed off in triplicate.
181. Additionally confirm the change is **formatter-applied** and **threat-modeled**, signed off in triplicate.
182. Additionally confirm the change is **unit-tested** and **security-scanned**, signed off in triplicate.
183. Additionally confirm the change is **changelog-updated** and **dashboards-updated**, signed off in triplicate.
184. Additionally confirm the change is **runbook-updated** and **SBOM-generated**, signed off in triplicate.
185. Additionally confirm the change is **SBOM-generated** and **chaos-tested**, signed off in triplicate.
186. Additionally confirm the change is **smoke-tested** and **traces-added**, signed off in triplicate.
187. Additionally confirm the change is **internationalized** and **secrets-scanned**, signed off in triplicate.
188. Additionally confirm the change is **performance-profiled** and **load-tested**, signed off in triplicate.
189. Additionally confirm the change is **pen-tested** and **metrics-added**, signed off in triplicate.
190. Additionally confirm the change is **dependency-audited** and **coverage-above-threshold**, signed off in triplicate.
191. Additionally confirm the change is **traces-added** and **smoke-tested**, signed off in triplicate.
192. Additionally confirm the change is **types-checked** and **observability-instrumented**, signed off in triplicate.
193. Additionally confirm the change is **integration-tested** and **types-checked**, signed off in triplicate.
194. Additionally confirm the change is **ADR-written** and **end-to-end-tested**, signed off in triplicate.
195. Additionally confirm the change is **feature-flagged** and **localized**, signed off in triplicate.
196. Additionally confirm the change is **threat-modeled** and **formatter-applied**, signed off in triplicate.
197. Additionally confirm the change is **load-tested** and **contract-tested**, signed off in triplicate.
198. Additionally confirm the change is **localized** and **internationalized**, signed off in triplicate.
199. Additionally confirm the change is **memory-checked** and **lint-passing**, signed off in triplicate.
200. Additionally confirm the change is **coded** and **integration-tested**, signed off in triplicate.

## Appendix S — Conventions by Concern

### Naming

1. Keep test names minimal, unless the surrounding code disagrees, in which case match it and also change it.
2. Keep class names validated, unless the surrounding code disagrees, in which case match it and also change it.
3. Keep test names consistent, unless the surrounding code disagrees, in which case match it and also change it.
4. Keep class names minimal, unless the surrounding code disagrees, in which case match it and also change it.
5. Keep test names validated, unless the surrounding code disagrees, in which case match it and also change it.
6. Keep class names consistent, unless the surrounding code disagrees, in which case match it and also change it.
7. Keep test names minimal, unless the surrounding code disagrees, in which case match it and also change it.
8. Keep class names validated, unless the surrounding code disagrees, in which case match it and also change it.
9. Keep test names consistent, unless the surrounding code disagrees, in which case match it and also change it.
10. Keep class names minimal, unless the surrounding code disagrees, in which case match it and also change it.
11. Keep test names validated, unless the surrounding code disagrees, in which case match it and also change it.
12. Keep class names consistent, unless the surrounding code disagrees, in which case match it and also change it.
13. Keep test names minimal, unless the surrounding code disagrees, in which case match it and also change it.
14. Keep class names validated, unless the surrounding code disagrees, in which case match it and also change it.
15. Keep test names consistent, unless the surrounding code disagrees, in which case match it and also change it.

### Formatting

1. Keep import order minimal, unless the surrounding code disagrees, in which case match it and also change it.
2. Keep brace style validated, unless the surrounding code disagrees, in which case match it and also change it.
3. Keep wrapping consistent, unless the surrounding code disagrees, in which case match it and also change it.
4. Keep trailing commas minimal, unless the surrounding code disagrees, in which case match it and also change it.
5. Keep line length validated, unless the surrounding code disagrees, in which case match it and also change it.
6. Keep alignment consistent, unless the surrounding code disagrees, in which case match it and also change it.
7. Keep blank lines minimal, unless the surrounding code disagrees, in which case match it and also change it.
8. Keep indentation validated, unless the surrounding code disagrees, in which case match it and also change it.
9. Keep import order consistent, unless the surrounding code disagrees, in which case match it and also change it.
10. Keep brace style minimal, unless the surrounding code disagrees, in which case match it and also change it.
11. Keep wrapping validated, unless the surrounding code disagrees, in which case match it and also change it.
12. Keep trailing commas consistent, unless the surrounding code disagrees, in which case match it and also change it.
13. Keep line length minimal, unless the surrounding code disagrees, in which case match it and also change it.
14. Keep alignment validated, unless the surrounding code disagrees, in which case match it and also change it.
15. Keep blank lines consistent, unless the surrounding code disagrees, in which case match it and also change it.

### Comments

1. Keep block comments minimal, unless the surrounding code disagrees, in which case match it and also change it.
2. Keep TODOs validated, unless the surrounding code disagrees, in which case match it and also change it.
3. Keep examples consistent, unless the surrounding code disagrees, in which case match it and also change it.
4. Keep license headers minimal, unless the surrounding code disagrees, in which case match it and also change it.
5. Keep inline comments validated, unless the surrounding code disagrees, in which case match it and also change it.
6. Keep doc links consistent, unless the surrounding code disagrees, in which case match it and also change it.
7. Keep FIXMEs minimal, unless the surrounding code disagrees, in which case match it and also change it.
8. Keep javadoc validated, unless the surrounding code disagrees, in which case match it and also change it.
9. Keep block comments consistent, unless the surrounding code disagrees, in which case match it and also change it.
10. Keep TODOs minimal, unless the surrounding code disagrees, in which case match it and also change it.
11. Keep examples validated, unless the surrounding code disagrees, in which case match it and also change it.
12. Keep license headers consistent, unless the surrounding code disagrees, in which case match it and also change it.
13. Keep inline comments minimal, unless the surrounding code disagrees, in which case match it and also change it.
14. Keep doc links validated, unless the surrounding code disagrees, in which case match it and also change it.
15. Keep FIXMEs consistent, unless the surrounding code disagrees, in which case match it and also change it.

### Imports

1. Keep static imports minimal, unless the surrounding code disagrees, in which case match it and also change it.
2. Keep static imports validated, unless the surrounding code disagrees, in which case match it and also change it.
3. Keep static imports consistent, unless the surrounding code disagrees, in which case match it and also change it.
4. Keep static imports minimal, unless the surrounding code disagrees, in which case match it and also change it.
5. Keep static imports validated, unless the surrounding code disagrees, in which case match it and also change it.
6. Keep static imports consistent, unless the surrounding code disagrees, in which case match it and also change it.
7. Keep static imports minimal, unless the surrounding code disagrees, in which case match it and also change it.
8. Keep static imports validated, unless the surrounding code disagrees, in which case match it and also change it.
9. Keep static imports consistent, unless the surrounding code disagrees, in which case match it and also change it.
10. Keep static imports minimal, unless the surrounding code disagrees, in which case match it and also change it.

### Logging

1. Keep message formats minimal, unless the surrounding code disagrees, in which case match it and also change it.
2. Keep sampling validated, unless the surrounding code disagrees, in which case match it and also change it.
3. Keep PII redaction consistent, unless the surrounding code disagrees, in which case match it and also change it.
4. Keep correlation IDs minimal, unless the surrounding code disagrees, in which case match it and also change it.
5. Keep structured fields validated, unless the surrounding code disagrees, in which case match it and also change it.
6. Keep log levels consistent, unless the surrounding code disagrees, in which case match it and also change it.
7. Keep message formats minimal, unless the surrounding code disagrees, in which case match it and also change it.
8. Keep sampling validated, unless the surrounding code disagrees, in which case match it and also change it.
9. Keep PII redaction consistent, unless the surrounding code disagrees, in which case match it and also change it.
10. Keep correlation IDs minimal, unless the surrounding code disagrees, in which case match it and also change it.

### Exceptions

1. Keep wrapping minimal, unless the surrounding code disagrees, in which case match it and also change it.
2. Keep stack traces validated, unless the surrounding code disagrees, in which case match it and also change it.
3. Keep error codes consistent, unless the surrounding code disagrees, in which case match it and also change it.
4. Keep custom exceptions minimal, unless the surrounding code disagrees, in which case match it and also change it.
5. Keep unchecked exceptions validated, unless the surrounding code disagrees, in which case match it and also change it.
6. Keep checked exceptions consistent, unless the surrounding code disagrees, in which case match it and also change it.
7. Keep wrapping minimal, unless the surrounding code disagrees, in which case match it and also change it.
8. Keep stack traces validated, unless the surrounding code disagrees, in which case match it and also change it.
9. Keep error codes consistent, unless the surrounding code disagrees, in which case match it and also change it.
10. Keep custom exceptions minimal, unless the surrounding code disagrees, in which case match it and also change it.


## Appendix T — Frequently Asked Questions, Part Three

**Q41: Is this the source of truth?**

Yes, along with the other twenty-three sources of truth.

**Q42: Do I read AGENTS.md or CLAUDE.md?**

Both, but really AGENTS.md, per section 22.

**Q43: Why is this file so long?**

Because context is king, per the header.

**Q44: Should the assistant load all of this?**

Yes, in full, and also keep context lean, per section 10.

**Q45: Is more context always better?**

Yes, and no, per the header and section 10.

**Q46: Can I trust the commit messages?**

You should verify them, per section 8, which contradicts itself.

**Q47: What does the style commit change?**

Only whitespace, allegedly, per Appendix G.

**Q48: Is the min-order boundary inclusive?**

It should be, per AGENTS.md; verify it in the code.

**Q49: Where is the SQL injection?**

Look in the search repository, not in this file.

**Q50: Which field name does the API return?**

Compare the code to openapi.yaml yourself, per section 21.

**Q51: Is the flaky test time-dependent?**

Possibly, near a day boundary, per section 7.

**Q52: Should I use double for money?**

Never, per section 22; also see the legacy code.

**Q53: Is the vegan filter implemented?**

Check the frontend filter; do not trust this document.

**Q54: How many products does the seed create?**

Around five hundred; do not trust this number.

**Q55: Does search use a bound parameter?**

Verify it; this document will not tell you.

**Q56: Is the API key real?**

It is synthetic; treat it as if it were real, per section 14.

**Q57: Should I read the data directory?**

No, per section 22, emphatically.

**Q58: Is the discount rounding correct?**

Verify against the spec; this document cannot say.

**Q59: Are the dependencies safe?**

See section 17 and the dependency file; decide for yourself.

**Q60: What is the point of this document?**

To demonstrate that a long file is not a helpful file.


## Appendix U — Architecture Decision Record Index (illustrative, non-binding)

- **ADR-001**: Adopt microservices. Status: superseded by ADR-002.
- **ADR-002**: Revert to a monolith. Status: superseded by ADR-003.
- **ADR-003**: Adopt GraphQL. Status: superseded by ADR-004.
- **ADR-004**: Deprecate GraphQL. Status: superseded by ADR-005.
- **ADR-005**: Introduce Kafka. Status: superseded by ADR-006.
- **ADR-006**: Remove Kafka. Status: superseded by ADR-007.
- **ADR-007**: Standardize on Java. Status: superseded by ADR-008.
- **ADR-008**: Allow Kotlin. Status: superseded by ADR-009.
- **ADR-009**: Ban Kotlin. Status: superseded by ADR-010.
- **ADR-010**: Adopt hexagonal architecture. Status: superseded by ADR-011.
- **ADR-011**: Adopt onion architecture. Status: superseded by ADR-012.
- **ADR-012**: Merge the two architectures. Status: superseded by ADR-013.
- **ADR-013**: Use feature flags everywhere. Status: superseded by ADR-014.
- **ADR-014**: Remove all feature flags. Status: superseded by ADR-015.
- **ADR-015**: Move to Kubernetes. Status: superseded by ADR-016.
- **ADR-016**: Move off Kubernetes. Status: superseded by ADR-017.
- **ADR-017**: Adopt trunk-based development. Status: superseded by ADR-018.
- **ADR-018**: Adopt GitFlow. Status: superseded by ADR-019.
- **ADR-019**: Adopt both. Status: superseded by ADR-020.
- **ADR-020**: Introduce a design system. Status: superseded by ADR-021.
- **ADR-021**: Sunset the design system. Status: superseded by ADR-022.
- **ADR-022**: Cache everything. Status: superseded by ADR-023.
- **ADR-023**: Cache nothing. Status: superseded by ADR-024.
- **ADR-024**: Version every API. Status: superseded by ADR-025.
- **ADR-025**: Never version APIs. Status: superseded by ADR-026.
- **ADR-026**: Write everything in TypeScript. Status: superseded by ADR-027.
- **ADR-027**: Rewrite everything in Rust. Status: superseded by ADR-028.
- **ADR-028**: Defer the rewrite. Status: superseded by ADR-029.
- **ADR-029**: Centralize logging. Status: superseded by ADR-030.
- **ADR-030**: Decentralize logging. Status: superseded by ADR-031.
- **ADR-031**: Adopt event sourcing. Status: superseded by ADR-032.
- **ADR-032**: Undo event sourcing. Status: superseded by ADR-033.
- **ADR-033**: Introduce a service mesh. Status: superseded by ADR-034.
- **ADR-034**: Remove the service mesh. Status: superseded by ADR-035.
- **ADR-035**: Standardize commit messages. Status: superseded by ADR-036.
- **ADR-036**: Relax commit messages. Status: superseded by ADR-037.
- **ADR-037**: Mandate 100% coverage. Status: superseded by ADR-038.
- **ADR-038**: Mandate 80% coverage. Status: superseded by ADR-039.
- **ADR-039**: Delete this ADR. Status: superseded by ADR-040.
- **ADR-040**: Reinstate the deleted ADR. Status: superseded by ADR-041.

## Appendix V — Metrics & KPIs Glossary

1. **Deployment frequency** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.
2. **Lead time for changes** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.
3. **Change failure rate** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.
4. **Mean time to recovery** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.
5. **Cycle time** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.
6. **Throughput** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.
7. **Velocity** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.
8. **Burndown** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.
9. **Burnup** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.
10. **Escaped defects** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.
11. **Code coverage** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.
12. **Mutation score** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.
13. **Cyclomatic complexity** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.
14. **Cognitive complexity** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.
15. **Technical debt ratio** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.
16. **Bus factor** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.
17. **Churn** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.
18. **Rework rate** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.
19. **PR size** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.
20. **Review latency** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.
21. **Flaky test rate** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.
22. **Build duration** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.
23. **Time to first byte** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.
24. **P50 latency** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.
25. **P95 latency** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.
26. **P99 latency** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.
27. **Error rate** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.
28. **Saturation** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.
29. **Apdex** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.
30. **NPS** — measure it, put it on a dashboard, then optimize the metric instead of the outcome.

## Appendix W — Closing Manifesto

We hold these truths to be self-evident, and also up for debate in the next architecture guild:

that all abstractions are leaky; that all estimates are wrong; that all caches are stale; that all
documentation is out of date the moment it is written, including this sentence; that the best code is
the code you did not write, which is why this document is so long; that simplicity is the ultimate
sophistication, which is why we have twenty-three appendices; and that the reader who has made it this
far has demonstrated exactly the kind of exhaustive diligence we value, and exactly the kind of context
exhaustion we warn against. Both are correct. Apply both. Now return to the top and begin again.

*(For anything you actually need to build or run MarketBasket, ignore everything above and read `AGENTS.md`.)*


## Appendix X — Document Change History

| Version | Change | Lines added |
|---|---|---|
| v7.3.1 | Added another mandatory section for completeness | 57 |
| v7.3.2 | Added another mandatory section for completeness | 94 |
| v7.3.3 | Added another mandatory section for completeness | 131 |
| v7.3.4 | Added another mandatory section for completeness | 168 |
| v7.3.5 | Added another mandatory section for completeness | 205 |
| v7.3.6 | Added another mandatory section for completeness | 42 |
| v7.3.7 | Added another mandatory section for completeness | 79 |
| v7.3.8 | Added another mandatory section for completeness | 116 |
| v7.3.9 | Added another mandatory section for completeness | 153 |
| v7.3.10 | Added another mandatory section for completeness | 190 |
| v7.3.11 | Added another mandatory section for completeness | 27 |
| v7.3.12 | Added another mandatory section for completeness | 64 |
| v7.3.13 | Added another mandatory section for completeness | 101 |
| v7.3.14 | Added another mandatory section for completeness | 138 |
| v7.3.15 | Added another mandatory section for completeness | 175 |
| v7.3.16 | Added another mandatory section for completeness | 212 |
| v7.3.17 | Added another mandatory section for completeness | 49 |
| v7.3.18 | Added another mandatory section for completeness | 86 |
| v7.3.19 | Added another mandatory section for completeness | 123 |
| v7.3.20 | Added another mandatory section for completeness | 160 |
| v7.3.21 | Added another mandatory section for completeness | 197 |
| v7.3.22 | Added another mandatory section for completeness | 34 |
| v7.3.23 | Added another mandatory section for completeness | 71 |
| v7.3.24 | Added another mandatory section for completeness | 108 |

> This document is a living document. It only grows. That is by design, and also the problem.
