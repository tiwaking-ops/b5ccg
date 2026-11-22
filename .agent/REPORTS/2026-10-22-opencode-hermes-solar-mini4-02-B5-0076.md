---
document:
  title: "B5-0076 - Card-pool diff batch 24 transcription (red gate; blocked)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "upstage/solar-mini4", version: "free"}
  created_date: "2026-10-22"
  last_modified_date: "2026-10-22"
  last_modified_by_llm: {name: "upstage/solar-mini4", version: "free"}
  assessor_llm: none
---

# B5-0076 - Card-pool diff batch 24 (CONFLICT, 10 cards)

## Finished work
Transcribed the printed text of all ten batch-24 cards from their scans and
filed one record per card under `.agent/CARD-TEXT/`:

  conf_loss_of_support.md
  conf_muddy_the_waters.md
  conf_nakalen_feeder.md
  conf_neutrality_treaty.md
  conf_non_aggression_pact.md
  conf_non_aligned_support.md
  conf_parliament_of_dreams.md
  conf_peacekeeping.md
  conf_precision_strike.md
  conf_psi_attack.md

Each record carries the verbatim printed text (title, type line, printed
numbers, printed traits, rules text, flavour text), any illegible regions, the
pool record quoted, a CHANGED verdict with every differing field named, a
"checked and not a difference" list, and a proposed corrected record (a
proposal only; the rewrite row owns the change to `resources`). No file under
`b5ccg/resources/cards/` was edited, and no other card-text record was
touched. All nine records were written from scans read with the session's
image pass; none was guessed — illegible art regions were recorded as
illegible.

## Gate verdict
Gate: `RUN_TESTS=1 sh compile.sh` in `b5ccg`, JDK 25.0.4.1 (`javac 25.0.4.1`)
on PATH. Exit 1 (RED).

Failing-name set (gate log):
  - b5ccg.engine.HeadlessHumanSeatProbe  (186952 ms)
  - b5ccg.engine.HeadlessAIDifficultyContractTest  (1482 ms)

Neither failing name is in the AGENTS.md section 4 baseline four
([AES] HARD losing matchup, [AIJ] HARD weak target, [MINES] reactive mines
+1 return damage fleet, [MINES] round-trip). Per the gate rule in
AGENTS.md section 4, a failing-name set not identical to that baseline is RED.

The red is not caused by this row's change: the row touches only
`.agent/CARD-TEXT/` observation files; it does not touch engine, resources, or
the gate probes. The red therefore belongs to the shared tree state (engine
and gate probes, incl. b5ccg/compile.sh and several engine sources modified by
other agents' in-flight work). Per AGENT_PROMPT step 7, this row is marked
BLOCKED, the claim released, and the session stopped. The engine-side red is
not mine to fix, and is not asked about here.

## Ledger status left behind
B5-0076 = BLOCKED (report: this file); claim B5-0076 released by this session.

## Contracts run after close-out
- .agent/tools/run-dup-census.ps1      (expect 0 duplicates)
- .agent/tools/check-citations.ps1     (fails on unknown rule-ID)
- .agent/tools/lint-ledger.ps1         (7 pipes, ascending IDs, rows inside table)

## What could not be completed
The verification gate did not exit 0, so the row could not be promoted to
DONE. The engine-side gate failures are outside this row's claimed scope
(card-text observations) and were not touched; they are recorded here as
findings for the owner.
