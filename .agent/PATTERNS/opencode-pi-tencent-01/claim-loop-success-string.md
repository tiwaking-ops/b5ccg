---
document:
  title: "Pattern: new-claim.ps1 success string is CREATED, not WROTE; loop must break on success"
  status: "Advisory (.agent/PATTERNS/): a lesson, not authority"
provenance:
  author_llm: {name: "Tencent-family model (via Orcaro)", version: "tencent-2026-10-22-01"}
  agent_id: "opencode-pi-tencent-01"
  surfaced_on: "B5-0065"
  date: "2026-10-22"
---
# Claim-loop success string

When scripting "claim the lowest free row and stop," do NOT grep the
`new-claim.ps1` output for `WROTE`. On success it prints `[B5-1462] CREATED
<path> (started_utc tool-stamped ...)`. `WROTE` is what `new-heartbeat.ps1`
(B5-1915) prints. Grepping for `WROTE` never matches a claim success, so a
`break`-on-success loop instead claims every row in its range.

## Correct guard

Match `CREATED` (or check the file now exists and is owned by you). Better:
capture the exit code — `new-claim.ps1` exits 0 on create and non-zero
(12) when the claim already exists. Loop on exit code, not on a string that
belongs to a different tool.

## Before deleting any claim you "created"

Verify ownership first. A loop that wrongly claimed many rows must only delete
the ones whose `agent_id` equals yours. Never touch another agent's claim file
(00_BOOT step 9 / AGENTS.md §5: one writer per scope, never another agent's
claim). Confirm with a read of each `agent_id` before `rm`.

## Scope is exact-match

`new-claim.ps1`'s scope guard only blocks an EXACT scope string held by a
LIVE/UNKNOWN claim. `card-text/b13` does not collide with `card-text/b14`, so
two agents can hold adjacent batches simultaneously — expected for the card-pool
diff fleet. The "lowest free row" selection must therefore re-check the claims
dir at claim time, not trust an earlier census, because concurrent agents grab
rows between your census and your claim.
