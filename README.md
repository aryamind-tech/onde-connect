> ⚠️ **DECOMMISSIONED 2026-05-15.** Onde was retired as a product line; its
> architectural ideas and byte-identity cross-implementation harness were
> carried forward into [CarveTrace](https://github.com/aryamind-tech/carvetrace).
> This repo is preserved read-only for git-archaeology. No new work.

# Onde Connect

Cross-organisation protocol for verifiable event exchange.

## Status

Post-MVP placeholder repository. Cross-organisation protocol design is
sketched in spec v3.0 §13.1; first paying customers driving this use
case will fund the implementation.

## License

Proprietary commercial license — see [`LICENSE`](LICENSE). Source-available
to paying customers under NDA; redistribution prohibited; no auto-conversion
to open source.

## Standalone operation

This module works alone. Once week-7 implementation lands, two
instances of `onde-connect` can exchange events between organisations
with no shared infrastructure and no required trust in either party
or any intermediary. Onde Store integration is the common deployment
but not required.

```
cd ~/projects/onde-protocol && mvn install
cd ~/projects/onde-verify  && mvn install
cd ~/projects/onde-connect && mvn -o clean verify
```

## What this module does

Per spec v2.3 §"Onde Connect", enables two or more organisations to
exchange events and proofs with mutual cryptographic verification but
no shared infrastructure and no required trust in either party or
any intermediary.

- `.onde` contact cards for trust establishment (`connect-protocol`)
- gRPC protocol for cross-org event exchange (`connect-server`)
- `.owp` as the wire format for proofs (defined in `onde-verify`,
  using event types from `onde-protocol`)
- Operator CLI for managing trust relationships (`connect-cli`)

## What this module does NOT do

- Generate proofs from external systems — that is Onde Witness
- Store events — that is Onde Store
- Verify proofs — that is Onde Verify (open source)
- Execute contracts — that is Onde Contracts
- Provide adapters for Postgres CDC / Kafka / S3 — that content was
  relocated to Onde Adapters on 2026-05-02

## Note on history

Until 2026-05-02 this repository contained external-source adapters
(`connect-core`, `connect-postgres-cdc`, `connect-kafka-bridge`,
`connect-s3-sink`). That content has been relocated to
[onde-adapters](../onde-adapters) (parking for Onde Witness) per audit
D7-CRIT-1. This repository now exclusively implements the
cross-organisation protocol per spec v2.3.

The pre-relocation state is preserved at the git tag
`pre-repositioning-2026-05-02` for archival purposes.

## Modules

- `connect-protocol` — `.onde` contact-card format and trust types
  (placeholder for week 7)
- `connect-server` — cross-org gRPC service (placeholder for week 7)
- `connect-cli` — trust subcommand provider for `onde-cli`
  (placeholder for week 7)

## Module relationships

Per spec v2.3:

- onde-protocol (Apache 2.0) — protocol/event engine, dependency
- onde-verify (Apache 2.0) — verification library, dependency
- **onde-connect (this repo, proprietary commercial)** — cross-org protocol
- onde-store (proprietary commercial) — common deployment companion but not required
