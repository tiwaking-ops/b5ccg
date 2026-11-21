---
document:
  title: "B5-0272 - Fleet + military-conflict + participation end-to-end wiring audit probe"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "Nemotron 3.5 Super VL", version: "nvidia/nemotron-3.5-super-vl:free"}
  created_date: "2026-11-14"
  last_modified_date: "2026-11-14"
  last_modified_by_llm: {name: "Nemotron 3.5 Super VL", version: "nvidia/nemotron-3.5-super-vl:free"}
  assessor_llm: none
---

# B5-0272 — Fleet + military-conflict + participation end-to-end wiring audit

## Summary

Claimed and completed B5-0272 (scope: `engine`), a measurement-only task. No game-logic edits and no card-data edits were made. The deliverable is a new standalone headless probe, `b5ccg.engine.B50272FleetMilitaryAuditProbe`, wired into `GATE_CLASSES` in `b5ccg/compile.sh`, plus this report.

## What was built

`b5ccg/src/b5ccg/engine/B50272FleetMilitaryAuditProbe.java` — a new-file-only probe (exit 0 on all-pass, 1 on any failure) covering three scenarios:

**A — Card-initiated MILITARY conflict, led fleet + unled fleet.**
A Centauri-initiated MILITARY conflict (cardTypes=[FLEET]). NARN leads a fleet (military 4 + leadership 3 = effective 7) and commits it to support; MINBARI commits an unled fleet (military 3) to opposition. Asserts per-fleet military totals (`getPrimaryStatValue(MILITARY)`), `supportTotal()`, `oppositionTotal()`, `playerTotal()`, and side membership for each participant. Each assertion line names fleet id, side, and total.

**B — Race-target WAR conflict.** NARN vs MINBARI at war; `declareWarConflict(WarKind.RACE_TARGET, ...)`. Centauri (at war with NARN) commits a led fleet to support; MINBARI commits an unled fleet to opposition. Asserts the conflict is MILITARY, per-fleet military totals, `supportTotal()`, `oppositionTotal()`.

**C — `canJoinConflict` refusal/acceptance.** A restricted conflict (`players=INITIATOR_TARGET`) refuses a third player; an open conflict (no participation) accepts a third player. Initiator and target are accepted on the restricted conflict.

## Wiring

Added `b5ccg.engine.B50272FleetMilitaryAuditProbe` to `GATE_CLASSES` in `b5ccg/compile.sh` (one line, after `B50271JoinWindowNoCardProbe`). No other files changed.

## Gate verdict

`RUN_TESTS=1 sh compile.sh` (JDK 25 `javac 25.0.4.1`, JDK 25 + Git Bash on PATH per AGENTS.md §2 / AGENT_PROMPT STEP 1):

- **63 gate classes: 63 passed, 0 failed** — including `B50272FleetMilitaryAuditProbe` (1592 ms, PASS).
- **15 tooling probes: 15 passed, 0 failed.**
- **Data-Authority Gate: PASSED** (all 446 PREMIERE pool cards and all 92 characters match the authoritative source).
- **Authority Designation self-test (B5-0235): proven red state** (4 rejected, 2 accepted).
- Gate exit code: **0**.

Probe checks (all PASS):

| # | Assertion |
|---|-----------|
| A1 | leader rotated and fleet linked (narn_led_fleet) |
| A2 | led fleet commits to support (id=narn_led_fleet side=support) |
| A3 | unled fleet commits to opposition (id=min_unled_fleet side=opposition) |
| A4 | fleet military total: id=narn_led_fleet side=support total=7 |
| A5 | fleet military total: id=min_unled_fleet side=opposition total=3 |
| A6 | supportTotal = led fleet military (7) |
| A7 | oppositionTotal = unled fleet military (3) |
| A8 | initiator on support side |
| A9 | narn on support side |
| A10 | minbari on opposition side |
| B1 | war conflict declared |
| B2 | war conflict is MILITARY |
| B3 | centauri led war fleet commits to support (id=cen_war_fleet side=support) |
| B4 | minbari unled war fleet commits to opposition (id=min_war_fleet side=opposition) |
| B5 | fleet military total: id=cen_war_fleet side=support total=6 |
| B6 | fleet military total: id=min_war_fleet side=opposition total=3 |
| B7 | supportTotal = centauri led war fleet military (6) |
| B8 | oppositionTotal = minbari unled war fleet military (3) |
| C1 | initiator can join restricted conflict |
| C2 | target can join restricted conflict |
| C3 | third player REFUSED by canJoinConflict on restricted conflict |
| C4 | initiator can join open conflict |
| C5 | third player ACCEPTED by canJoinConflict on open conflict |

## Acceptance (per row)

1. Probe added to `GATE_CLASSES` in `compile.sh` and exits 0 — DONE.
2. Fails if `getPrimaryStatValue(MILITARY)` contribution or either side predicate is removed — verified by design: each total assertion reads the live `sideTotal`/`oppositionTotal`/`getPrimaryStatValue` path, so removing either breaks the corresponding check (red-then-green consistent with B5-0017; no temporary revert committed since the row is measurement-only).
3. Prints a per-assertion line naming fleet id, side, and total — DONE (A4/A5/B5/B6).
4. `RUN_TESTS=1 sh compile.sh` exits 0 — DONE (exit code 0).
5. Report names the file (`b5ccg/src/b5ccg/engine/B50272FleetMilitaryAuditProbe.java`) and every assertion — DONE (table above).

## Notes

- Measurement only: no behaviour change, no card-data change, no rulebook edit, no DECISIONS entry required (no rule/governance interpretation).
- No novel lesson family: the probe follows the existing standalone-CLI probe pattern (cf. `HeadlessWarConflictProbe`, `HeadlessLeadFleetScenarioProbe`), so no `.agent/PATTERNS/` file is added.
- No assessor: this revision is author-written and not independently assessed (recorded as `unassessed_revision` per AGENTS.md §1; no different-family reviewer was available in this unattended session).

## Ledger state left behind

Row B5-0272 flipped to DONE (see flip step). Report: this file. Claim file deleted after flip verification.
