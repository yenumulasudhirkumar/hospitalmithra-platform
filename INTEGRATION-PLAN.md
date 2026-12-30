# ABDM M1 Integration Plan

This plan tracks HospitalMithra's ABDM HIE-CM Milestone 1 integration. It contains no credentials, tokens, OTPs, or patient identifiers.

## Scope

- Entity: private HealthTech product
- ABDM track: HIE-CM
- Milestone: M1, ABHA creation and verification
- Product boundary: assisted patient registration and one ABHA link per HospitalMithra patient record
- Current backend: Spring Boot platform API deployed to VPS staging
- Current UI: HospitalMithra web application deployed to Vercel and still using the legacy backend

## Out Of Scope For M1

- M2 health-record sharing and HIP data push
- M3 HIU consent and health-record fetch
- M4 HFR/HPR onboarding
- UHI appointment-network participation
- NHCX insurance workflows
- Real patient data; sandbox testing uses synthetic data only

## Steps

| Step | Status | Exit condition | Evidence |
|---|---|---|---|
| Define M1 scope and integration boundary | done | Private HealthTech HIE-CM M1 scope recorded | This plan |
| Install official M1 integration references | done | M1 skill and reference files available locally | `.codex/skills/abdm-m1/` |
| Prepare backend patient registration boundary | done | Secured reception registration API deployed with encryption, authorization, duplicate detection, and audit | Commit `a8c17bb`; staging schema v8 |
| Configure public HTTPS callback | pending | ABDM-compatible callback URL resolves publicly over HTTPS and reaches staging API | URL check and deployment evidence |
| Store ABDM sandbox configuration | pending | Credentials stored only in VPS environment; no secrets committed or shared | VPS configuration evidence |
| Implement ABDM gateway session client | pending | Backend obtains and refreshes a sandbox session token through a tested adapter | Automated test and sandbox request ID |
| Implement M1 ABHA creation and verification | pending | Official sandbox flow replaces the mock adapter and persists only permitted encrypted linkage data | Tests and sandbox request IDs |
| Implement M1 ABHA login/profile capture | pending | Required assisted registration flow is available to authorized staff | Tests and sandbox request IDs |
| Connect Vercel registration flow | pending | Feature-flagged web route calls the new platform API and preserves legacy fallback until verified | Vercel deployment and smoke test |
| Execute M1 mandatory test cases | pending | Required private-entity M1 cases pass using synthetic data | ABDM workbook and run log |
| Submit M1 exit review | pending | ABDM accepts the M1 exit request | Portal outcome |

## Current Blocker

The first sandbox call must wait until the callback endpoint is publicly reachable over HTTPS and the rotated ABDM secret is placed directly in `/opt/hospitalmithra-v2/staging.env` on the VPS. Never commit or paste the secret into this repository or chat.

## Required User Action

Create or confirm a DNS record for `api.hospitalmithra.com` pointing to the VPS. Once DNS is ready, provide only the hostname and confirmation that the ABDM secret has been rotated and stored on the VPS.
