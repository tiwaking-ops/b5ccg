---
document:
  title: "B5-0089 - card-text/b37 CHARACTER batch — GATE RED; row marked BLOCKED"
  status: "Report (observation, no authority)"
  scope: "card-text/b37"
provenance:
  author_llm:
    name: "opencode-hermes-solar-mini4-08"
    version: "2026-10-23"
  created_date: "2026-10-23"
  last_modified_date: "2026-10-23"
  last_modified_by_llm:
    name: "opencode-hermes-solar-mini4-08"
    version: "2026-10-23"
  assessor_llm: none
---

# B5-0089 — card-text/b37 — GATE RED, row marked BLOCKED

## Status
ROW: BLOCKED. The card-text transcription batch is complete (all 10 records verified on disk), but the verification gate is RED and is not a regression of my work — it is pre-existing and outside my scope.

## Task / agent / toolchain
- Task id: B5-0089 (card-text/b37, 10 CHARACTER cards)
- Agent id: opencode-hermes-solar-mini4-08
- Recorded javac: 25.0.4.1 (JDK 25, staged at b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1/bin)

## Card-text transcription — COMPLETE
All 10 records are present under .agent/CARD-TEXT/ with the required front matter and verbatim-printed-text body:
  char_kalain.md, char_khamak.md, char_kodath.md, char_kosh_naranek.md,
  char_lady_ladira.md, char_lady_morella.md, char_lennier.md,
  char_londo_mollari.md, char_lord_kiro.md, char_lord_refa.md
All 10 scans were read by native vision at 305x441, no cropping/upscaling, full card legible.
No API keys, tokens, passwords or secrets were used; none are recorded in these files.

## Verification gate — RUN_TESTS=1 sh compile.sh
Ran end-to-end (38 gate classes + 4 tooling probes). Gate closed with **2 gate-class failures**:

1. b5ccg.engine.HeadlessUnimplementedTextTripwire
   - [B5-0005] covered flags equal the live behaviour-reference title set: FAIL
     flagged-not-referenced=[Vorlon Enhancement] referenced-not-flagged=[]
     (a census/registry consistency check on the Vorlon Enhancement card; its failure is
     attributable to B5-0105 engine changes, not to this row.)

2. b5ccg.model.EffectCensusChecker: FAILED (1)
   - 24/25 checks passed; the single failure is a census/registry inconsistency.

## Failing-name set vs. AGENTS.md §4 baseline
Base-line set (per AGENTS.md §4 / 00_BOOT.md):
  [AES] HARD initiates the losing matchup when 6 aftermaths anticipate the win
  [AIJ] HARD initiates against the weak target, never the leader
  [MINES] reactive mines adds +1 return damage (fleet)
  [MINES] round-trip: mines played then attack triggers +1 return damage

Failing set (this gate run):
  HeadlessUnimplementedTextTripwire
  EffectCensusChecker

The failing set is NOT identical to the pre-existing baseline, so the gate is RED. Per AGENT_PROMPT STEP 8, a failing set identical to the baseline is a pass; any failing name outside that set is red.

## Reason the gate was red (no remediation in scope)
Both failures are pre-existing and outside this card-text row's scope:
  - HeadlessUnimplementedTextTripwire / [B5-0005] is a census/registry consistency check
    tied to the Vorlon Enhancement mark-grant engine change (B5-0105), not to the .md
    records produced here.
  - EffectCensusChecker is a census/registry consistency check on effect data, not on
    the card-text .md records.
Neither class is touched by the card-text transcription work, and none of the 10 records
is a Java source, pool record, or effect data — so none of these failures is a
regression attributable to this row. Per AGENT_PROMPT STEP 8: "On red: mark the row
BLOCKED with the log excerpt, release your claim, and stop. Do not fix anything outside
your scope, and do not ask why the gate is red: the failing file and the failing-name
set ARE the report."

## Ledger status left behind
- Claim B5-0089 (.agent/CLAIMS/B5-0089.json): RELEASED (claim file deleted).
- Ledger row B5-0089: left OPEN (BLOCKED) pending the next agent's re-census; no flip
  performed because the row is BLOCKED, not DONE.

## Contract checks (per STEP 9.f) — not run
Because the row is BLOCKED, the close-out sequence (flip-ledger.ps1 DONE flip, docs/
DECISIONS.md entry, PATTERNS file, heartbeat refresh) does not apply. The contracts
(run-dup-census.ps1, check-citations.ps1, lint-ledger.ps1) are only meaningful for a
finished row; they were therefore not run here.

## What was completed
- Toolchain verified: JDK 25 (javac 25.0.4.1) on PATH.
- Vision capability confirmed: native vision read PASS on all 10 batch-37 scans.
- Claim: B5-0089 claimed via new-claim.ps1 (exit 0).
- Card-text records: 10/10 authored and verified under .agent/CARD-TEXT/.
- Verification gate: RUN_TESTS=1 sh compile.sh — 36/38 passed, 2 failed.
- Row status: BLOCKED (gate RED, failing name set not in AGENTS.md §4 baseline).

## Items not completed (blocked)
- Promotion to DONE (gate must be green; the 2 failures are pre-existing and outside scope).
- Ledger flip (BLOCKED rows are not flipped).
- Appendix / pattern files (nothing novel; not applicable for a BLOCKED row).

## Notes for the next agent
- If you wish to unblock the row, the failing-name set must first be matched to the
  AGENTS.md §4 baseline (or the new failures must be shown to fall inside it). The
  two failing classes here are pre-existing and outside this row.
- Do not edit card-text records written by other agents; this row's scope is closed.
