# India Compliance And Interoperability Roadmap

This is an India-first product and engineering target, not legal advice. Legal,
privacy, ABDM, NHCX, insurer, and hospital stakeholders must validate the
applicable obligations before production processing.

## Principles

- Minimize collection and separate care, insurance, ABDM, and marketing consent.
- Keep care available when optional ABHA or marketing consent is declined,
  subject to the applicable workflow and law.
- Encrypt sensitive data and keep keys outside application source code.
- Enforce backend authorization and append-only audit.
- Separate statutory clinical retention from operational and marketing data.
- Make every external exchange consented, purpose-bound, authenticated,
  auditable, idempotent, and retry-safe.

## Phase-1 Foundation

- Consent artifact and revocation boundary.
- Minor and guardian relationship model.
- Sensitive-data classification and field encryption.
- Audit retention and access-event policy.
- HIP/HIU-neutral interoperability gateway.
- FHIR R4 mapping contracts.
- Patient identity and duplicate-review workflow.
- Integration status, idempotency, and failure boundaries.

## ABDM

- M1: ABHA linking/verification and approved Scan & Share registration.
- M2: HIP care contexts and consented FHIR exchange.
- M3/HIU: only after confirmed product and onboarding requirements.

## NHCX And Insurers

- Payer adapter boundary.
- Coverage eligibility and pre-authorization.
- Claim and discharge submission.
- Insurer queries and payment reconciliation.
- SLA timers only after current rule and payer validation.

## Legacy Integrations

- HL7 v2 ADT, ORM, and ORU adapters at the edge.
- FHIR R4 canonical mapping and profile validation.
- No external protocol fields leaking into core domain entities.

## Deferred

- TEFCA networks.
- US CMS-specific payer mandates.
- Apple Health and smartwatch ingestion.
- SMART on FHIR until a target EHR requires it.
- Automatic duplicate patient merges.
- External AI processing of identifiable patient data.

## Real-Data Gate

Before real patient or ABHA data is enabled:

1. Confirm HospitalMithra's legal role for each workflow.
2. Approve privacy notices, consent language, purposes, and withdrawal behavior.
3. Validate retention, erasure, legal hold, and offboarding requirements.
4. Complete threat modeling and security testing.
5. Configure production KMS/HSM and encrypted backups.
6. Validate FHIR profiles and ABDM/NHCX onboarding requirements.
7. Exercise breach response and incident reporting.
8. Obtain hospital and integration-partner approval.
