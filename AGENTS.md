# AGENTS.md

## Goal
Side-by-side examples of local dev for cloud apps (AWS / GCP / Azure), plus component tests:
disposable containers (Testcontainers) emulate the real cloud env during tests.
Also compares emulators (Floci, LocalStack, native vendor emulators).

## Module naming
`{framework}-{cloud}-{type}-{emulator}`, e.g. `spring-aws-api-floci`

- framework: `spring`, ...
- cloud: `aws` | `gcp` | `azure`
- type (by trigger/lifecycle):
  - `api` - HTTP/REST backend
  - `fxn` - function (lambda), event-driven
  - `job` - runs to completion, then exits
  - `web` - frontend/UI
  - `wrk` - long-lived background, no HTTP (queue consumer, `@Scheduled`)
- emulator: `floci` | `localstack` | `native` (vendor emulators)

## Code
- Package: `bitxon.cloud.{framework}.{cloud}.{type}`
- `spring.application.name` = module name
- New module: add to `settings.gradle.kts`, `.github/workflows/build.yml` matrix, root `README.md`
