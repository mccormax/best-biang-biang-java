# Progress log

## Port to Java 25 (split mode: plumbing by the assistant, code by me)

- [x] 0. Setup (2026-12-14): Maven project from Spring Initializr (Boot 4.2.0, Java 25), Flyway migrations and
  `application.yaml` copied from the Kotlin repo, Compose, Testcontainers (`postgres:18`), `spring-boot:test-run` with
  the `conformance` profile and `POST /test/reset`, build and git info for `/actuator/info`, image settings.
- [x] 1. `GET /api/health` (204), the `/api` prefix for controllers, `Cache-Control: no-store` on `/api/**`
  (2026-12-15): prefix by package (`HandlerTypePredicate`, so the test-only `/test/reset` stays out of `/api`),
  `WebContentInterceptor` for the header (not applied to 405s, which are rejected before interceptors run).
- [ ] 2. Domain model as records + text and score rules, tests first (JUnit 5 + AssertJ)
- [ ] 3. `Store` interface + a `JdbcClient` implementation, tested against Testcontainers
- [ ] 4. Services; not-found and validation outcomes (exceptions, or a sealed result type with a pattern-matching
  `switch`: decide and note why)
- [ ] 5. Controllers, `ProblemDetail` errors, input validation
- [ ] 6. Conformance green (the Kotlin version: 67 passed, 2 skipped)
- [ ] 7. Learnings: Java vs Kotlin, written up as talking points

## Then

- [ ] Metrics (Micrometer, Actuator) and a k6 load test: Node vs Kotlin vs Java
- [ ] Virtual threads on and off, measured
- [ ] Optional: deploy the Java image in place of the Kotlin one on bunny

### Notes
