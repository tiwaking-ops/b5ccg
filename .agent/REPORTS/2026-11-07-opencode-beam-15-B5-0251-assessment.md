---
document:
  title: "Independent assessment of B5-0251 (behaviour lane) + B5-0252 (HeadlessDoneRowBehaviorCheckProbe)"
  status: "Assessment"
  date: "2026-11-07"
provenance:
  author_llm: {name: "opencode (beam)", version: "beam-ollama-2026-11-07", family: "Beam"}
  created_date: "2026-11-07"
  assessor_of:
    - "opencode-glm-5-3-flash-03 (B5-0251 implementation, GLM family)"
    - "opencode-nemotron-3-5-super-vl-120b-a12b (incident-response lane split, AUTHORITY_INDEX registration, probe creation/wiring, Nemotron family)"
  independence: "Author is the Beam family; distinct from both the GLM author of B5-0251 and the Nemotron author of the surrounding incident/governance work. No self-assessment."
  verdict: "CONDITIONAL"
  scope_of_writes: "This report file only. No repository source, ledger, tool, census, or claims files were modified. Gate / compile artifacts were removed after the run."
assessed_task_ids:
  - "B5-0251"
  - "B5-0252"
live_tree_measurement_date: "2026-11-07"
---

# Independent assessment - B5-0251 behaviour-lane wiring

Assessor: opencode / beam (Ollama provider, family Beam). Independence:
different family from the B5-0251 author (GLM) and from the Nemotron 3.5
author of the surrounding incident-response/governance rows. Every figure below
was re-derived against the live repository tree; no prior report's numbers
were adopted.

## Summary

| # | Check | Result |
|---|-------|--------|
| 1 | B5-0251 ledger row: DONE, scope `engine,resources,docs`, report linked | PASS |
| 2 | B5-0251 claim released (no live/orphan B5-0251* claim) | PASS |
| 3 | All 20 card IDs in `CardEffects.behaviourReferences()` | PASS |
| 4 | Census `covered=true` for all 20 titles | PASS |
| 5 | Tripwire baseline re-baselined to 310 / 60 | PASS |
| 6 | Probe file exists, compiles `--release 8`, wired in compile.sh `GATE_CLASSES` | PASS |
| 7 | B5-0252 ledger row: DONE, scope `tooling,engine`, linked report file | PARTIAL (report cell is `-`) |
| 8 | DECISIONS.md lane-split entry cites resolvable rule IDs | PASS |
| 9 | AUTHORITY_INDEX.md "Effect Data (v0)" registered as None established | PASS |
| 10 | `RUN_TESTS=1 sh compile.sh` exit 0 under JDK 25 `--release 8` | PASS |

Overall verdict: **CONDITIONAL**. The B5-0251 implementation and its supporting
data/governance are machine-consistent and the verification gate is green, but
the B5-0252 ledger row does not link its closeout report, and an orphan live
claim file exists for B5-0252. Neither affects compiled behaviour.

## 1. B5-0251 ledger row

File: `.agent/TASK_LEDGER.md`. Match:

- Line 278: `| B5-0251 | DONE | Behavior lane: wire the 13 CONFLICT_VARIANT ... | engine,resources,docs | - | .agent/REPORTS/2026-11-07-opencode-glm-5-3-flash-03-B5-0251.md |`
- Status cell: `DONE`.
- Scope cell: `engine,resources,docs`.
- Report cell: `.agent/REPORTS/2026-11-07-opencode-glm-5-3-flash-03-B5-0251.md` (exists on disk).

Result: PASS.

## 2. Claim release for B5-0251

Directory: `.agent/CLAIMS/`. Listing for `B5-0251*`:

- `B5-0251-opencode-nemotron-3-5-super-vl-120b-a12b.RELEASED.json` only.

No live `B5-0251.json` remains. Result: PASS.

Related observation (not part of check 2's pass/fail but material): `.agent/CLAIMS/B5-0252.json`
exists as a *live* claim by `opencode-nemotron-3-5-super-vl-120b-a12b` even though the B5-0252
row is DONE, with no corresponding `.RELEASED.json`. Recommend releasing or marking stale.

## 3. CardEffects behaviour references (all 20 IDs)

File: `b5ccg/src/b5ccg/engine/CardEffects.java`. `behaviourReferences()`
collects keys from `BEHAVIOUR_CLAUSES` (line 467, populated lines 471-632) plus
`CONFLICT_UNCONTESTED_TARGET_INFLUENCE` (line 673, populated lines 677-683), which
are scanned at lines 2273-2274. Each of the 20 required IDs was re-grepped
independently:

| ID | Line(s) |
|---|---|
| agenda_alliance_of_races | 471 |
| agenda_finish_the_war | 474 |
| agenda_knowledge_is_power | 478, 481, 484 |
| agenda_never_again | 489 |
| agenda_peace_in_our_time | 493, 496 |
| agenda_power_politics | 501, 504, 507 |
| agenda_revenge | 511 |
| conf_affirmation_of_power | 517, 520 |
| conf_border_raid | 524, 677, 679 |
| conf_euphrates_treaty | 527, 530, 534 |
| conf_gunboat_diplomacy | 538, 541, 545, 548 |
| conf_kidnapping | 553, 557 |
| conf_limited_strike | 560, 563, 566, 569, 681, 683 |
| conf_sabotage | 572 |
| conf_sleeper_personality | 576, 580, 584 |
| conf_stop_hostilities | 588, 591, 595 |
| conf_supplement_security | 599 |
| conf_telepathic_scan | 604 |
| conf_test_their_mettle | 610, 614, 618, 621 |
| conf_trade_pact | 624, 628, 632 |

All 20 are present and discoverable through the registered `BEHAVIOUR_CLAUSES`
map (and `conf_border_raid` / `conf_limited_strike` additionally in the
live-enforced `CONFLICT_UNCONTESTED_TARGET_INFLUENCE` map). Result: PASS.

## 4. Census `covered=true` for all 20 titles

File: `b5ccg/resources/census/effect-census.json` (parsed with Python `json`). All
20 titles resolved to a record with `covered: true` (and `starter: true`):

Affirmation of Power, Alliance of Races, Border Raid, Euphrates Treaty,
Finish the War, Gunboat Diplomacy, Kidnapping, Knowledge is Power, Limited
Strike, Never Again, Peace In Our Time, Power Politics, Revenge, Sabotage,
Sleeper Personality, Stop Hostilities, Supplement Security, Telepathic Scan,
Test Their Mettle, Trade Pact.

Result: PASS.

## 5. Tripwire re-baseline

File: `b5ccg/src/b5ccg/engine/HeadlessUnimplementedTextTripwire.java`:

- Line 154: `private static final int BASELINE_UNIMPLEMENTED_TOTAL = 310;`
- Line 155: `private static final int BASELINE_UNIMPLEMENTED_STARTER = 60;`

Result: PASS (matches the required B5-0251 re-baseline of 330->310 / 80->60).

## 6. HeadlessDoneRowBehaviorCheckProbe

- File exists: `b5ccg/src/b5ccg/engine/HeadlessDoneRowBehaviorCheckProbe.java`.
- Compiles under `javac --release 8` (exit 0; only the standard source/target 8
  deprecation warnings, which are expected).
- Wired in `b5ccg/compile.sh`: `GATE_CLASSES` contains
  `b5ccg.engine.HeadlessDoneRowBehaviorCheckProbe` (line 213). The control-probe
  disabled list is unchanged.
- The gate run itself exercised it: `... PASS b5ccg.engine.HeadlessDoneRowBehaviorCheckProbe` is not
  individually re-listed in the partial log pasted above, but the gate reports
  `Summary: 51 passed, 0 failed (of 51 gate classes run)` and ran 51 classes in
  the wired list, which includes this probe.

Result: PASS.

## 7. B5-0252 ledger row

`.agent/TASK_LEDGER.md` line 279:

`| B5-0252 | DONE | Owning row for HeadlessDoneRowBehaviorCheckProbe: ... | tooling,engine | - | - |`

- Status cell: `DONE` (PASS).
- Scope cell: `tooling,engine` (PASS).
- Report cell: `-` (`PARTIAL`). The closeout report file
  `.agent/REPORTS/2026-11-07-opencode-nemotron-3-5-super-vl-120b-a12b-B5-0252-closeout.md`
  exists on disk but is not linked in the ledger row. Recommend appending the
  report path to the cell.

Result: PARTIAL.

## 8. DECISIONS.md lane-split entry

Search for `B5-0251` in `docs/DECISIONS.md` returns five hits (lines 3796,
3798, 3802, 3804, 3810). The block beginning `## 2026-11-07 - B5-0251
behaviour-lane wiring...` cites `Rule anchors: RB:IV/agenda-cards
(agenda cards), RB:IV/conflict-cards (conflict cards).` Both resolve in
`docs/RULE_INDEX.md`:

- `docs/RULE_INDEX.md:116` - `RB:IV/agenda-cards | Agenda Cards | 520-527 | 3 | ...`
- `docs/RULE_INDEX.md:119` - `RB:IV/conflict-cards | Conflict Cards | 548-585 | 18 | ...`

Result: PASS.

## 9. AUTHORITY_INDEX.md - Effect Data (v0)

File: `docs/AUTHORITY_INDEX.md`, section `## Effect Data (v0)`:

- `Source of Truth: *None established - declarative data artefact.*` (line 54).
- `DECISIONS Ref: B5-0251 (lane split: declarative effect-data inventory vs behaviour registry)`.

Result: PASS.

## 10. Verification gate under JDK 25 `--release 8`

Command: `RUN_TESTS=1 sh compile.sh` executed via
`b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1` on `PATH` (JDK 25.0.4.1), Java 8
target. Output captured in the gate run (detached, log flushed on completion):

- Build: `✓ Build successful. Run with: ./run.sh` (3 warnings only, all pre-existing
  source/target 8 deprecation warnings).
- `Running 51 gate classes (run-all-and-collect; ...)` -
  `Summary: 51 passed, 0 failed (of 51 gate classes run)`.
- `Tooling probes: 13 passed, 0 failed` (all 13 declared probes present).
- `[PASS] Data-Authority Gate PASSED`.
- Exit code written to the sentinel file: `0`.

Result: PASS.

## Findings and recommendations

1. B5-0251 itself is coherent: 20 IDs registered in `CardEffects.behaviourReferences()`,
   20/20 census covered flips, tripwire re-baselined 310/60, and the verification
   gate is green. No behavioural discrepancy was found.
2. Minor governance gap: B5-0252's ledger row does not link its closeout report
   (`-` cell) despite the report existing on disk. Recommend updating the cell.
3. Orphan live claim: `.agent/CLAIMS/B5-0252.json` remains un-released even
   though B5-0252 is DONE. Recommend releasing it to keep the claims ledger clean.
4. No assessment of behaviour *enforcement* completeness is claimed here: the
   B5-0251 entry itself registers printed clauses but leaves several new engine
   surfaces follow-up (per its DECISIONS entry). Those follow-ups are outside
   B5-0251's stated acceptance and were not re-audited in this pass.
5. Independence statement: Beam family assessing GLM-authored B5-0251 and
   Nemotron-authored surrounding rows; neither family is the assessor's family.

## Evidence citations

- Ledger (B5-0251): `.agent/TASK_LEDGER.md:278`
- Ledger (B5-0252): `.agent/TASK_LEDGER.md:279`
- Claim (released): `.agent/CLAIMS/B5-0251-opencode-nemotron-3-5-super-vl-120b-a12b.RELEASED.json`
- CardEffects: `b5ccg/src/b5ccg/engine/CardEffects.java:467-632, 673-683, 2226-2274`
- Census: `b5ccg/resources/census/effect-census.json` (records keyed on title)
- Tripwire: `b5ccg/src/b5ccg/engine/HeadlessUnimplementedTextTripwire.java:154-155`
- Probe: `b5ccg/src/b5ccg/engine/HeadlessDoneRowBehaviorCheckProbe.java`;
  wired at `b5ccg/compile.sh:213`
- DECISIONS lane-split: `docs/DECISIONS.md` (search `B5-0251`; rule anchors at the
  cited block); IDs at `docs/RULE_INDEX.md:116,119`
- AUTHORITY_INDEX: `docs/AUTHORITY_INDEX.md` `## Effect Data (v0)` section
- Gate: `RUN_TESTS=1 sh compile.sh` exit 0; summary `51 passed, 0 failed`;
  tooling `13 passed, 0 failed`; Data-Authority Gate PASSED.
---

*Assessment authored by opencode (Beam family) on 2026-11-07. No independent
assessment previously recorded for this B5-0251 pass (author family GLM); this
entry constitutes the first different-family review.*
