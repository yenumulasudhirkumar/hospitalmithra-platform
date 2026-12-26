# HospitalMithra Platform

HospitalMithra v2 healthcare platform foundation with tenant isolation, released configuration, OPD workflows, audit, and FHIR integration boundaries.

## Current status

The repository now contains the first secure platform foundation. The implementation is a Forge-Control-style modular monolith:

```text
control plane -> organizations, permissions, configuration, releases, audit
data plane    -> runtime APIs using only effective released configuration
```

No patient data, production credentials, or live hospital integrations belong in this repository.

Completed foundation:

- Java 25 LTS and Spring Boot 4.2 baseline.
- MySQL primary database configuration with Flyway migrations and Hibernate schema validation.
- Initial organization, branch, and audit-event schema boundaries.
- Correlation IDs and privacy-safe error handling.
- Default-deny security when OIDC is not configured.
- JWT/OIDC resource-server boundary with configurable organization claim.
- Tenant context extraction and rejection of authenticated requests without an organization claim.

Hospital onboarding APIs are intentionally not exposed until a real OIDC provider,
role mapping, cross-tenant authorization tests, and audit behavior are configured.

## Prerequisites

- Java 25 LTS
- Maven 3.8+
- MySQL 8.4+

The application expects a dedicated local MySQL database and user. Set
`MYSQL_URL`, `MYSQL_USERNAME`, and `MYSQL_PASSWORD` in the environment before
starting the application. Flyway owns schema changes; Hibernate validates the
schema and must not create or alter tables.

## Run locally

```bash
mvn spring-boot:run
```

Tests use an embedded H2 database through the `test` profile, so a local MySQL
server is not required for `mvn verify`.

Check readiness:

```bash
curl http://localhost:8080/actuator/health
```

## Verify

```bash
mvn verify
```

## Repository structure

```text
src/main/java/com/hospitalmithra/platform/
  audit/             # append-only audit boundary
  configuration/     # effective configuration resolution boundary
  entitlement/       # product/module access boundary
  identity/          # OIDC and authenticated subject boundary
  interoperability/  # FHIR adapter boundary
  opd/               # appointment and queue domain
  organization/      # tenant, branch, and workspace domain
  release/           # draft/current/previous release lifecycle
  shared/            # deliberately small cross-module primitives
```

See `docs/` for architecture decisions and `SECURITY.md` for development security rules.
The authorization and membership design is documented in
`docs/AUTHORIZATION_AND_MEMBERSHIP_DESIGN.md`.

## Deployment rule

Staging deployment uses an immutable Docker image built by GitHub Actions and pulled by the VPS. Do not build uncommitted source code directly on the VPS.

GitHub Actions workflows:

- `ci.yml` verifies the project with Java 25 and builds the Docker image.
- `publish-image.yml` publishes commit-tagged images to GHCR after pushes to `main`.

The VPS deployment files are under `ops/`. Copy `ops/staging.env.example` to
`/opt/hospitalmithra-v2/staging.env` on the VPS and replace all placeholder
secrets. The Compose project binds the API to localhost only and does not publish
the MySQL port.
