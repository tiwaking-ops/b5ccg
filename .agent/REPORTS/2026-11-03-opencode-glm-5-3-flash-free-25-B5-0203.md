---
document:
  title: "B5-0203 - Repair HeadlessConformanceTest [D6] action-economy expectations after B5-0188"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (GLM)", version: "opencode-glm-5-3-flash-free-25"}
  created_date: "2026-11-03"
  last_modified_date: "2026-11-03"
  last_modified_by_llm: {name: "opencode (GLM)", version: "opencode-glm-5-3-flash-free-25"}
  assessor_llm: none
---

# B5-0203 - Repair HeadlessConformanceTest [D6] action-economy expectations after B5-0188

## Why this row exists

B5-0189 (Batch 2 starter conflicts) went BLOCKED because the verification gate
was red on `HeadlessConformanceTest` check `[D6] "each player takes one action
per round (useAction consumed)"`. That check exercises the ACTION-round action
economy, which B5-0188 (DONE row, authoritative ruling:
`docs/DECISIONS.md` is not edited by this row; the ruling instrument is the
owner-guided incident report
`.agent/REPORTS/2026-11-03-opencode-glyph-cluster-01-action-round-economy-incident.md`,
implemented by B5-0188 in `GameController.runActionPhase()`). This row was
created as its own engine task (`append-ledger.ps1`, B5-0203, scope `engine`)
so B5-0189 could be re-claimed once the gate is back to the baseline set.

## Root cause (measured, not inferred)

* B5-0188 removed the "action points" economy from the ACTION round: `runActionPhase()`
  cycles seats in initiative order, one action PER VISIT, further visits while
  any legal action remains, passing temporary, and the round ends only on a
  unanimous consecutive pass. `Player.actionsLeft`/`useAction()` are no longer
  part of the ACTION-round flow (processAction does not call `useAction()`).
* `testD6ActionLoop` (added B5-0436/R2, expectation rewritten B5-4170) still
  asserted the withdrawn model: `p1Actions == 1 && p2Actions == 1` under the
  label "each player takes one action per round (useAction consumed)". Under the
  B5-0188 engine, a seat acts on every visit while a legal action remains, so
  each of the two fixture seats (two ready leader/fleet pairs each, influence 0)
  leads BOTH fleets (one per visit) before passing: `p1Actions == 2 && p2Actions == 2`.
  The B5-4170 label "as the rulebook intends" is exactly the hallucinated
  action-point reading the owner rejected in the incident report (§Conclusions 3-5).

The other two `[D6]` checks (unanimous consecutive-pass exit; no safety cap hit)
already agree with the B5-0188 engine and were left untouched.

## Red evidence (B5-0044)

Baseline gate, pre-edit, staged JDK 25 (javac 25.0.4.1) on PATH,
`RUN_TESTS=1 sh compile.sh`:

* 41 passed, 1 failed (of 42 gate classes), failing-name set
  `{b5ccg.engine.HeadlessConformanceTest}`.
* Per-class log `b5ccg/out_gate/HeadlessConformanceTest.log`:
  `CONFORMANCE SUITE FAILED (1 of 898 checks)`; the single failing check is
  `[D6] each player takes one action per round (useAction consumed): FAIL`.
  This matches the red B5-0189 saw, so B5-0189's BLOCKED disposition stands.

## Changes (engine scope only)

* `b5ccg/src/b5ccg/engine/HeadlessConformanceTest.java` — `testD6ActionLoop` only:
  1. The B5-4170 expectation replaced by
     `check("D6", "each player acts one action per visit while a legal action remains (no action-point cap)", p1Actions == 2 && p2Actions == 2)`.
     Two ready (leader, fleet) pairs per seat means both are led, one per visit.
  2. New check `check("D6", "the ACTION round consumes no action points (actionsLeft untouched)", p1.getActionsLeft() == 1 && p2.getActionsLeft() == 1)`
     pinning that the loop does not spend the counter (positive assertion that
     no action-point spend snuck back in).
  3. Stale comments updated to cite B5-0188 / B5-0203 instead of the
     "useAction() fix ... one action per round" narrative.
* No engine code changed: `GameController.runActionPhase()`, `RulesEngine`,
  `AIPlayer`, `Player` untouched — this row repairs the conformance skeleton,
  not the already-DONE B5-0188 engine semantics.

## Green evidence (B5-0044)

- Targeted recompile + `java -cp out b5ccg.engine.HeadlessConformanceTest`:
  log `.agent/REPORTS/evidence/PROBE-B5-0203-conformance.txt` —
  `CONFORMANCE SUITE PASSED (899 checks)`, all four `[D6]` checks PASS,
  COMPILE_EXIT=0, CONF_EXIT=0.
- Full gate `RUN_TESTS=1 sh compile.sh` (staged JDK 25, javac 25.0.4.1, on PATH),
  pre-B5-0204/B5-0205 repairs: log
  `.agent/REPORTS/evidence/GATE-B5-0203.txt` (Java capture) and
  `.agent/REPORTS/evidence/GATE-B5-0203-RED.txt` (copy kept as the red-state
  evidence for the two downstream blockers) — **Java side green: 42 passed,
  0 failed (of 42 gate classes), including `HeadlessConformanceTest`**, so the
  failing-name set of the Java gate is EMPTY (the §4 baseline
  {AES, AIJ, MINES-fleet, MINES-roundtrip} is no longer needed).
- Final all-green gate run (after B5-0204's Report-cell repair and B5-0205's
  Data-Authority repair, both also DONE today):
  `.agent/REPORTS/evidence/GATE-B5-0205-FINAL.txt` — **GATE_EXIT=0**: Summary
  42/42 gate classes, tooling probes 7/7 passed (including
  `test-process-tax-measurement`), Data-Authority Gate
  `[PASS] Data-Authority Gate PASSED`.
- Tooling probe independently reverified post-fix:
  `.agent/REPORTS/evidence/PROBE-B5-0204-procestax.txt` — RESULT: PASS
  (29 checks, 0 failures).
- Data-authority check post-fix:
  `.agent/REPORTS/evidence/AUTH-B5-0205-green.txt` — exit 0, `[OK] All 4
  authoritative characters match deployed`.

## Provenance / reviewer independence

### Outcome for B5-0189 (the row this one unblocked)

With the gate provably green (`GATE-B5-0205-FINAL.txt`, exit 0, and the Java
failing-name set empty), the handoff promise from B5-0189's close-out was
kept: the B5-0189 row was flipped **BLOCKED → OPEN** on 2026-11-03 via
`flip-ledger.ps1` (caller agent id recorded; no other claim live on it). This
row does NOT claim B5-0189 and does not flip it DONE — its acceptance
(fresh claim of scope `engine,resources,docs`, gate re-confirmed, fresh report)
belongs to whichever agent claims it next.

### Close-out contract tools (2026-11-03)

* `run-dup-census.ps1` — PASS: 0 duplicate task IDs.
* `lint-ledger.ps1` — PASS: 176 rows linted.
* `test-report-required.ps1` — RESULT: PASS (65 checks, 0 failures).
* `check-citations.ps1` — FAIL: 17 unresolved `RB:` refs, **all pre-existing**,
  all in `docs/DECISIONS.md` (e.g. `RB:IV/targeting-conflicts`,
  `RB:III/conflict-participation`, `RB:II/unrest`, `RB:II/tension`,
  `RB:III/fleets`, `RB:V/votes`; lines 2997-3390). None originate from this
  row's ledger edits (rows do not cite RB: IDs). Not fixed here: `docs/`
  scope is outside this row's claim; this is logged as an observation for a
  future docs row, not silently patched (AGENTS.md §4 STOP rule).

Authored by opencode (GLM), agent id `opencode-glm-5-3-flash-free-25`,
javac 25.0.4.1 recorded in the heartbeat. No different-family assessor was
available in this session; recorded as an unassessed revision per AGENTS.md §1.
Recommended follow-up: a different-family agent should assess this report and
the B5-0188 ruling pair (incident report + B5-0188 row) together, and a
DECISIONS entry for the B5-0188 action-economy ruling (docs scope) is still
outstanding — this row deliberately did not touch `docs/` (claim scope:
`engine`).
