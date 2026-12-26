# HospitalMithra Authorization And Membership Design

## Purpose

HospitalMithra must give the right user the right action on the right hospital,
branch, and resource. Authentication proves who a person is. HospitalMithra
decides what that person can access.

## Boundary

```text
OIDC provider
  -> authenticated subject (issuer + sub + verified email)
  -> application user
  -> organization membership
  -> branch scope
  -> role
  -> permission
  -> resource policy
```

HealthUnspoken may reuse the OIDC identity boundary, but it owns its own user
profiles, roles, permissions, and application data. Hospital memberships are not
shared with HealthUnspoken.

## Ownership Rules

### Code and migrations own

- Permission catalog.
- Built-in roles.
- Role-to-permission mappings.
- Authorization policies.
- Policy evaluation order.
- Security constraints and indexes.

These changes require code review, Flyway migration review where applicable,
automated authorization tests, and deployment. They are not editable by a
hospital administrator.

### Secured APIs own

- Invitations.
- Organization memberships.
- Branch assignments.
- User-role assignments.
- Membership suspension and revocation.
- Business configuration such as attendance rules.

No normal operational process edits these tables directly in MySQL. Every
privileged change is authenticated, authorized, validated, and audited.

## Permission Model

Permissions use explicit domain actions:

```text
attendance:view_own
attendance:check_in
attendance:check_out
attendance:view_branch
attendance:correct
attendance:approve
attendance:export
attendance:configure
```

Generic `view`, `create`, and `update` are useful for ordinary records. Business
actions such as `approve`, `release`, `cancel`, `invite`, `suspend`, `export`,
and `rollback` remain separate permissions. `manage` is a role bundle and is
not used as a broad sensitive permission.

## Policy Pipeline

Authorization uses a Chain-of-Responsibility-style policy pipeline. Each policy
is independent and returns an allow, deny, or not-applicable decision with a
safe reason code.

```text
AuthenticatedSubjectPolicy
  -> ActiveMembershipPolicy
  -> OrganizationScopePolicy
  -> BranchAccessPolicy
  -> PermissionPolicy
  -> ResourceRelationshipPolicy
```

The pipeline fails closed. Policies are application code, not arbitrary rules
stored in the database. Business settings may change behavior such as an
attendance grace period, but they cannot disable tenant isolation or security
checks.

## Attendance Requirement Slice

The first implementation will use staff attendance to prove reusable
authorization:

- Staff can check in and out for themselves.
- Staff can view only their own attendance.
- Branch managers can view and approve corrections for their branch.
- Hospital administrators can configure attendance rules.
- Platform sales users cannot access attendance data.
- Cross-hospital and cross-branch access attempts are denied and tested.

Each sensitive operation creates an audit event containing the actor subject,
organization, branch, action, resource, result, correlation ID, and timestamp.

## Operational Change Flow

```text
Security model change
  -> code change
  -> review
  -> authorization tests
  -> migration if required
  -> deployment

Hospital staff change
  -> authorized admin API
  -> membership/role validation
  -> database transaction
  -> audit event
```

This keeps the security model controlled while allowing hospitals to manage
their own staff and operational configuration.

## Sensitive Data And ABHA Boundary

ABHA-linked identifiers and health information are treated as sensitive data.
They must not be logged, placed in audit metadata, or returned to users without
the required authorization and purpose. The platform will support patients who
do not provide or create an ABHA identifier.

The codebase now provides a provider-neutral `FieldEncryptor` and
`KeyManagementPort` foundation. The current implementation uses AES-GCM with a
random nonce and a versioned ciphertext envelope containing a key identifier.
Production key material must come from a KMS or HSM adapter; it must never be
committed, logged, or stored as ordinary application configuration.

The ABHA integration itself will be isolated behind a HIP/HIU integration
boundary. Consent records, exchange purpose, data categories, expiry, and
revocation must be represented and audited before health data is exchanged.
Encryption is one control in this design; it does not replace consent,
authorization, retention, deletion, or incident response.

## Interoperability Boundary

HospitalMithra will keep canonical business models independent of external
protocols. FHIR, HL7 v2, ABDM, and payer integrations are adapters selected at
the boundary. The first reusable contracts are in the `interoperability`
module and require an explicit purpose, organization, operation, format, and
consent reference where applicable.

FHIR is the primary healthcare exchange boundary. HL7 v2 is treated as a
legacy/operational message adapter. ABDM integrations require a separate HIP or
HIU decision and consent workflow. CMS-specific APIs are not assumed to be
relevant to Indian hospital integrations; they can be added as a payer adapter
when a concrete insurer or market requirement exists.

## Patient Identity And Record Linkage

HospitalMithra will create an internal patient identifier for each
organization. ABHA numbers, ABHA addresses, hospital MRNs, and other
identifiers remain external references associated with that identity; none is
used as the universal primary key.

Record linkage is deliberately conservative:

```text
new patient record
  -> deterministic identifier checks
  -> possible duplicate candidates
  -> human review when required
  -> explicit link/keep-separate/reject decision
  -> audit event
```

The foundation never silently merges patient records. Uncertain matches require
an authorized reviewer. Identifier values must be encrypted or tokenized as
appropriate and must not appear in logs or ordinary audit metadata.
