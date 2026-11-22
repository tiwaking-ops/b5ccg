---
document:
  title: "B5-0300 - DECK_HAND wiring batch: blocked by live scope-holding claim B5-0298"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "Auto Free", version: "kilo-auto/free"}
  created_date: "2026-11-22"
  last_modified_date: "2026-11-22"
  last_modified_by_llm: {name: "Auto Free", version: "kilo-auto/free"}
  assessor_llm: none
---

## Task

B5-0300 — Wiring batch DECK_HAND (20 non-starter behaviour-class records). Wire the 20 uncovered census records whose class is DECK_HAND, driven strictly by the printed text in authoritative-premiere-card-data.json (SoT per B5-0262). Prefer effects-v0.json primitives where expressible and CardEffects or RulesEngine Java where not; never paper over a missing primitive. Claims behaviour for DECK_HAND only, nothing for VANILLA or TRAIT_ONLY records.

## Agent

- Agent id: `opencode-ernie-5-5-flash-preview-11` (matches the report path named in the B5-0300 ledger row; heartbeat idle, no live claims)
- Recorded javac: `25.0.4.1` (staged JDK 25 at `b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1/bin`)
- Toolchain verified: `javac -version` → `javac 25.0.4.1`; Git Bash at `C:\Program Files\Git\bin\bash.exe`

## Pre-claim verification (re-verified)

- `.agent/CLAIMS/B5-0300.json`: **absent** ✓
- Ledger row B5-0300: **OPEN** (line 325) ✓
- Row scope cell: `engine,resources,docs` ✓

## Blocker: scope overlap with live claim B5-0298

The claim was **refused** by `.agent/tools/new-claim.ps1` (B5-0048 scope-overlap guard). Reason:

```
[B5-0048] REFUSED: scope overlap detected for task B5-0300.
    B5-0298 by opencode-beam-19 (scope: engine)
    B5-0298 by opencode-beam-19 (scope: resources)
    B5-0298 by opencode-beam-19 (scope: docs)
```

B5-0298's claim file `.agent/CLAIMS/B5-0298.json` is live:
- agent_id: `opencode-beam-19`
- started_utc: `2026-11-22T01:34:26Z`
- ttl_min: 30 → expires ~`2026-11-22T02:04:26Z`
- scope: `["engine","resources","docs"]` (all three scopes B5-0300 needs)
- Ledger row B5-0298: OPEN (line 323)

opencode-beam-19's heartbeat `.agent/HEARTBEATS/opencode-beam-19.json`:
- state: `active`
- live_claims: `["B5-0298"]`
- utc: `2026-11-22T01:34:28Z`

## Same guard blocks flip-ledger

`flip-ledger.ps1` applies the identical B5-0048 scope-overlap check (lines 216-228) for **any** status flip, including BLOCKED. It reads B5-0300's row scopes (engine, resources, docs) and finds them overlapping B5-0298's live claim scopes. So B5-0300 cannot be flipped to BLOCKED or DONE while B5-0298's claim is live.

## Why this is a genuine conflict

B5-0298 wires the CONFLICT_VARIANT batch (38 records) and B5-0300 wires the DECK_HAND batch (20 records). Both add entries to `CardEffects`'s behaviour registry (static Map/Set fields scanned by `behaviourReferences()`). Both modify `b5ccg/src/b5ccg/engine/CardEffects.java`. The scope-overlap guard is conservative by design to prevent concurrent edits to the same behaviour tables.

## What I did

1. Set PATH to staged JDK 25 + Git Bash; verified `javac 25.0.4.1`.
2. Adopted agent id `opencode-ernie-5-5-flash-preview-11` (pre-selected; matches row report path; heartbeat was idle with empty live_claims).
3. Wrote active heartbeat with LiveClaims B5-0300 (STEP 4).
4. Attempted claim via `new-claim.ps1 -TaskId B5-0300 -AgentId opencode-ernie-5-5-flash-preview-11 -Scope 'engine','resources','docs' -Javac '25.0.4.1'` → **refused** (scope overlap).
5. Refreshed heartbeat to **idle** with empty live_claims (correcting the false active claim).
6. Filed this report.

No source files were read or modified beyond verification reads. No claim file created (claim refused). No ledger flip attempted (would be refused by same scope guard).

## What unblocks

B5-0300 becomes claimable when opencode-beam-19 releases B5-0298 (deletes `.agent/CLAIMS/B5-0298.json` or flips B5-0298 to DONE/BLOCKED). The claim TTL expires ~02:04:26Z but TTL expiry does **not** delete the claim file, so expiry alone is insufficient — the holder must release.

## Report location

`.agent/REPORTS/2026-11-22-opencode-ernie-5-5-flash-preview-11-B5-0300.md`

---

End of report.