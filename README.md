# Best Biang Biang in Java

The [Best Biang Biang](../best-biang-biang) API in **Java 25 and Spring Boot 4**, built with **Maven**. It implements
the OpenAPI contract in [`docs/openapi.yaml`](docs/openapi.yaml) unchanged, like the [Kotlin](../best-biang-biang-jvm)
and TypeScript versions, and uses the same Postgres schema, so any of them can serve the same frontend.

`docs/openapi.yaml` is a copy; the authoritative spec is `../best-biang-biang/docs/openapi.yaml`. After the spec
changes there, copy it over and check:

```bash
diff -q docs/openapi.yaml ../best-biang-biang/docs/openapi.yaml && echo "spec in sync"
```

**I write the application code myself** to get fluent in modern Java; an AI assistant sets up plumbing and reviews (see
[CLAUDE.md](CLAUDE.md)). Progress: [PROGRESS.md](PROGRESS.md).

## Requirements

- JDK 25. Maven comes with the wrapper (`./mvnw`); nothing else to install.
- Docker, for Testcontainers (tests, conformance) and Docker Compose (local runs).

## Commands

| What | Command |
| --- | --- |
| Build and test | `./mvnw verify` |
| Run locally against a long-lived Postgres (`compose.yaml`) | `./mvnw spring-boot:run` |
| Run against a throwaway Postgres, with `POST /test/reset` | `./mvnw spring-boot:test-run` |
| Container image (linux/amd64) | `./mvnw spring-boot:build-image` |

`compose.yaml` maps Postgres to port 5432, like the Kotlin repo's: run only one of them at a time, or stop the other's
database with `docker compose stop`.

## Conformance

```bash
./mvnw spring-boot:test-run
```

Then, in another terminal:

```bash
cd ../best-biang-biang/server
API_BASE_URL=http://localhost:8080 npx vitest run --no-file-parallelism
```
