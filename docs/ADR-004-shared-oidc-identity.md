# ADR-004: Share OIDC Identity, Keep Authorization Application-Owned

Status: Accepted  
Date: 2026-12-26

## Decision

HealthUnspoken and HospitalMithra will use the same trusted OIDC identity
provider for single sign-on, with a separate OIDC client for each application.

Each application owns its user mapping, authorization rules, memberships, and
application data. The shared identity boundary exposes only a provider-neutral
subject identified by `(issuer, subject)` and a verified email address.

HospitalMithra owns hospital memberships, branches, clinical roles, and
resource authorization. HealthUnspoken owns reader profiles, quiz ownership,
community permissions, and moderation roles.

## Rules

- Email is not the immutable identity key; `(issuer, subject)` is.
- OIDC authentication does not grant application access.
- Hospital membership is never accepted from a browser-supplied organization ID.
- Access tokens are not passed between applications through URLs or storage.
- Each application has separately registered redirect URIs and client
  configuration.
- Shared authentication contracts must not depend on hospital or content
  domain concepts.

## Consequences

Users receive SSO without creating a shared authorization database or coupling
the applications' business models. A provider outage affects login to both
applications, so both applications must fail closed and expose clear recovery
messaging. Authorization tests remain application-specific.
