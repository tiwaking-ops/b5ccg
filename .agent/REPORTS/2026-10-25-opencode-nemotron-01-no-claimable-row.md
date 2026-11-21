---
document:
  title: "NONE - No claimable row: all OPEN row scopes held by claims"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL 120B A12B)", version: "nemotron-3.5-super-vl-120b-a12b"}
  created_date: "2026-10-25"
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL 120B A12B)", version: "nemotron-3.5-super-vl-120b-a12b"}
  assessor_llm: none
---

# Report: No claimable row (all OPEN row scopes held by claims)

**Session:** unattended, per AGENT_PROMPT.md STEP 0
**Agent ID:** opencode-nemotron-01
**javac:** 25.0.4.1 (staged JDK 25 at b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1)
**Date:** 2026-10-25

## Summary

No OPEN row could be claimed. Every candidate row's scope overlaps with a claim recorded in `.agent/CLAIMS/`, so `new-claim.ps1` refused every claim attempt. Per AGENT_PROMPT.md STEP 5 ("If every candidate row is held, write one line saying so, and stop"), this session ends with no row claimed, no ledger change, and no gate run.

## Scope-overlap defect (observation, out of scope)

`new-claim.ps1` implements a scope-overlap guard (B5-0048) at lines 230-268 that iterates ALL `*.json` files in `.agent/CLAIMS/` and refuses a claim when any existing claim's scope overlaps with the requested scope. The filter on line 234 excludes only the current task's own claim files (`$TaskId + '.json'` and `$TaskId + '.RELEASED.json'`), but does **not** exclude other tasks' `.RELEASED.json` files. Released claims are therefore treated as live claims and block all new claims on the same scope.

**File:** `.agent/tools/new-claim.ps1`, line 234
**Defect:** `.RELEASED.json` claims from other tasks are included in the scope-overlap check.
**One-line fix:** add `-and $_.Name -notlike '*.RELEASED.json'` to the `Where-Object` filter on line 234 so only live (unreleased) claims are checked.
**Scope of fix:** tooling (cannot be applied by this session because no tooling row can be claimed — catch-22 caused by the defect itself).

## Claims observed

Released claims (`.RELEASED.json`) holding scopes:
- B5-0026.RELEASED: docs, tooling
- B5-0028.RELEASED: engine, tooling, resources
- B5-0034.RELEASED (both agent variants): engine, tooling, resources, docs
- B5-0035.RELEASED: engine, tooling
- B5-0042.RELEASED: docs

Live (unreleased) claims:
- B5-0059.json: card-text/b07 (agent opencode-glm-5-3-flash-free-09)
- B5-0092.json: card-text/b40 (agent opencode-hermes-longcat-2-5-03)
- B5-0123.json: engine (agent opencode-laguna-s-2-1-20261024-01)

Every OPEN row's scope (engine, tooling, resources, docs, card-text/bXX) is covered by at least one of the above, so every claim attempt is refused.

## Attempted claims

All refused with `[B5-0048] REFUSED: scope overlap detected`:
- B5-0035 (scope: engine,tooling,resources,docs)
- B5-0049 (scope: tooling)
- B5-0050 (scope: engine)

## Ledger state

No changes. No claim file was created. No ledger row was flipped.

## Gate verification

Not run — no code changes were made, so there is nothing to verify.

## Contracts

Not run — no changes to validate. The pre-existing contracts (run-dup-census, check-citations, lint-ledger) remain in their prior state.

## Conclusion

Session ends with no row claimed. The scope-overlap defect in `new-claim.ps1` prevents any new claim because released claims are treated as live. This defect is documented here as an observation; it is outside this session's scope and cannot be fixed from within this session because fixing it requires claiming a tooling row, which the defect itself blocks.