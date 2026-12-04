# ADR-003: Use MySQL for the Initial Transactional Platform

Status: Accepted
Date: 2026-11-14

## Decision

The application will use MySQL 8.4+ as its primary transactional database from
the first implementation milestone. Flyway migrations and repository
interfaces are mandatory from the first schema change. MongoDB is explicitly
deferred; the initial organization, configuration, release, appointment, and
audit domains need transactional consistency and relational constraints more
than document flexibility.

Existing v1 data will be integrated deliberately after its schema and ownership
are audited.

No database rewrite will be performed only for technology preference.

## Required checks before production use

- Existing v1 schema and migration quality.
- Data that must be retained or migrated.
- Transaction and locking requirements for slot allocation.
- Local and VPS operational familiarity.
- Backup and restore tooling.
- Availability of a clean test database in CI.

## Constraints

- No real patient data in the development repository or CI.
- No public database port on the VPS.
- Every schema change must be versioned and tested from an empty database.
- A backup is not considered valid until a restore test succeeds.
