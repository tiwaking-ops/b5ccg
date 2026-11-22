---
document:
  title: "B5-0275 - fleetClass completeness census over both card pools, with a gate probe"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5-5-flash-preview-2026-11-16"}
  created_date: "2026-11-16"
  last_modified_date: "2026-11-16"
  last_modified_by_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5-5-flash-preview-2026-11-16"}
  assessor_llm: none
related_task: "B5-0275"
advisory_review: none
---

# B5-0275 - fleetClass completeness census over both card pools

## Summary

Claimed and completed B5-0275 (scope `engine`, `resources`), a measurement-only
row. No card data, no census file and no game logic was edited. The deliverables
are one new headless probe wired into the gate, and this report.

Measured on this tree at 2026-11-16 with `javac 25.0.4.1`
(`b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1/bin/javac.exe`, recorded verbatim from
the binary, not copied from a document):

| Quantity | Value |
|---|---|
| FLEET records, `premiere.json` | 44 |
| FLEET records, `deluxe.json` | 36 |
| FLEET records censused | 80 |
| Records with no `fleetClass` | **0** |
| Distinct `fleetClass` values | 20 |
| `participation.fleetSubtypes` values across both pools | 3 (`PICKET`, `COLONIAL`, `UTILITY`) |
| Subtype values matching no fleet's class | **0** |
| Titles printed in both pools | 36 (all agree on class) |
| `FleetCard` objects loaded with a non-null class | 80 of 80 |

## What was built

`b5ccg/src/b5ccg/engine/B50275FleetClassCensusProbe.java` - a standalone CLI
probe (exit 0 all-pass, 1 on any failure). It reads both pools through the
loader's own field-level reader (`DeckLoader.loadFlatObjects`, the same
tokeniser the game uses), so what it measures is what the engine is served, not
a second private parse of the JSON.

It prints, in order:

1. the acceptance table, `fleet id -> class [title]`, for each pool separately;
2. the distinct class set with a record count per class;
3. every `participation.fleetSubtypes` value, naming the pool and conflict id;
4. a resolution line per subtype value: how many fleet records carry it.

Then it asserts four things and runs a three-fixture self-test (below).

## Acceptance

**(1) Table of fleet id -> class for both pools, and the distinct class set -
DONE.** Printed above; 44 rows and 36 rows, then the 20-value set:

| Class | Records | Class | Records |
|---|---|---|---|
| COLONIAL | 8 | PICKET | 8 |
| DEEP_SPACE | 8 | RESERVE | 2 |
| DRAZI | 2 | SECOND_BATTLE | 8 |
| EXPEDITIONARY | 4 | STRIKE | 2 |
| FIRST_BATTLE | 8 | THIRD_BATTLE | 4 |
| FLEET_OF_THE_LINE | 2 | UTILITY | 6 |
| GARRISON | 2 | VREE | 2 |
| HEAVY | 2 | WARLEADERS | 2 |
| HOMEWORLD | 4 | WAR_CRUISER | 2 |
| IPSHA | 2 | MARKAB | 2 |

**(2) Any fleet with no class, and any `fleetSubtypes` value matching no
fleet's class, named explicitly - DONE, and both sets are EMPTY.**

* fleets with no `fleetClass`: **none** (0 of 44 premiere, 0 of 36 deluxe).
* `fleetSubtypes` values matching no fleet's class: **none.** The only filter in
  either pool is `conf_limited_strike` ->
  `{"cardTypes":["FLEET"],"fleetSubtypes":["PICKET","COLONIAL","UTILITY"]}`;
  all three values resolve (PICKET 8 records, COLONIAL 8, UTILITY 6).

The probe names every member of either set on its own `NAMED (...)` line when a
set is non-empty, so a future regression prints the offending ids rather than
only a count.

**(3) A probe wired into `GATE_CLASSES` that fails if a fleet in either pool
loses its `fleetClass` - DONE.** `b5ccg.engine.B50275FleetClassCensusProbe` is
in the `compile.sh` heredoc, after `B50272FleetMilitaryAuditProbe`. The
fleetClass leg reads the field per record in both pools, and a second leg
re-reads both pools through `DeckLoader.loadFromResource` and asserts every
loaded `FleetCard` has a non-null class **and** that the loaded count equals the
record count - so a record the loader skipped cannot read as "complete".

**(4) `RUN_TESTS=1 sh compile.sh` exits 0 - DONE.** Gate verdict below.

## Gate verdict

`RUN_TESTS=1 sh compile.sh` under `javac 25.0.4.1`:

```
Running 64 gate classes (run-all-and-collect; a failure no longer hides later classes).
0      726ms    PASS       b5ccg.engine.B50275FleetClassCensusProbe
Summary: 64 passed, 0 failed (of 64 gate classes run)
✓ Verification passed (all 64 gate classes).
Tooling probes: 15 passed, 0 failed
=== Data-Authority Gate (AGENTS.md §4) ===
[PASS] Data-Authority Gate PASSED
```

Exit code 0.

**Failing-name set: EMPTY** (0 failures of 64). Compared by name against the
AGENTS.md §4 baseline {AES losing matchup, AIJ weak target, MINES fleet
reactive return damage, MINES round-trip}: the empty set is not identical to the
baseline, and an empty set is a pass under either reading - nothing outside the
baseline failed, and nothing in the baseline failed either (B5-0017 repaired
those four and removed the clause). No name outside the baseline appears.

## Red-then-green evidence (B5-0044)

This row is read-only on card data, so the red state cannot be produced by
editing the pools. The checker is therefore run against three in-memory fixtures
inside the probe, and each asserts its own outcome:

| Fixture | Expected | Measured |
|---|---|---|
| clean: one `FLEET` with `PICKET` + a `PICKET` filter | no finding | no finding (PASS) |
| a fleet whose `fleetClass` is blank + a `PICKET` filter | 1 missing-class finding | 1, naming `fleet_broken_x` (PASS) |
| a `FLEET` with `PICKET` + a `DESTROYER` filter | 1 unmatched-subtype finding | 1, naming `DESTROYER` (PASS) |
| `PREMIERE` title class `COLONIAL`, `DELUXE` twin `UTILITY` | 1 cross-printing finding | 1, naming the title (PASS) |

A checker that silently accepted everything would fail the clean fixture's
siblings; a checker that failed everything would fail the clean fixture. The
gate log carries all nine `[B5-0275]` lines.

## Advisory interpretations (pending independent assessment)

Recorded as advisory, not settled meaning (AGENT_PROMPT STEP 0). A different
model family should confirm or overturn each.

1. **"No class value is outside the parsed vocabulary" - read as "report, do
   not fail".** The row's Task line says "assert no fleet is missing a class and
   no subtype value is unused by any filter", while the Acceptance (2) says
   "any `fleetSubtypes` value matching no fleet's class, is named explicitly".
   Those two name different sets, and the literal reading of the Task line is
   vacuous: a value that appears inside a `fleetSubtypes` filter is by
   definition used by a filter. I applied the Acceptance reading - the defect to
   *assert* is a filter value that resolves against no fleet - and I made the
   converse set (classes that **no** filter names) an INFO line rather than a
   failure. Reason: 17 of the 20 class values are named by no filter today, so
   failing on that set would make the gate red on data the row forbids me to
   edit ("do not edit card data in this row; corrections go to a follow-up
   row"). The reading that changes the fewest files and risks the least is the
   one applied. Rejected alternative: treat every unreferenced class as a gate
   failure, which would red the gate for a condition the row classifies as
   follow-up work.

2. **"`FleetCard.getFleetClass()` returns null for an unknown class" (row text)
   is imprecise, and the probe asserts the accurate version.** The method
   returns null for an **absent or blank** class, not for an unrecognised one:
   `setFleetClass` trims and maps null/blank to null
   (`FleetCard.java:100`), and `DeckLoader` passes the raw field through
   (`DeckLoader.java:476`). There is no class vocabulary in the model - the
   class is a `String` - so "unknown class" has no representation in which a
   non-null value could be rejected. The probe therefore asserts non-blankness
   on the record and non-nullness on the loaded object. No behaviour depends on
   this difference today.

## Observations (out of scope, not fixed here)

1. **17 of the 20 class values are named by no `fleetSubtypes` filter.**
   `DEEP_SPACE, DRAZI, EXPEDITIONARY, FIRST_BATTLE, FLEET_OF_THE_LINE, GARRISON,
   HEAVY, HOMEWORLD, IPSHA, MARKAB, RESERVE, SECOND_BATTLE, STRIKE, THIRD_BATTLE,
   VREE, WARLEADERS, WAR_CRUISER`. Only `PICKET`, `COLONIAL` and `UTILITY` are
   reachable from a filter, through the single `conf_limited_strike` block. This
   is not a defect in the data - the class field is descriptive until a card
   filters on it - but it means the field currently has exactly one consumer.
   A follow-up row could decide whether a class vocabulary should be pinned in
   one place (the field is free-text today).

2. **Four class values are race names, not ship classes.** `DRAZI`, `IPSHA`,
   `MARKAB` and `VREE` are the classes of the four unique named fleets (Drazi
   Sunhawk, Ipsha Battleglobe, Markab Fleet, Vree Saucers), one printing each.
   `HEAVY`, `STRIKE`, `WAR_CRUISER` and `WARLEADERS` read as ship types. The
   field is free text, so nothing rejects the mixture, but a reader comparing
   "PICKET" with "DRAZI" is comparing two different kinds of thing. Filed for a
   follow-up data row; this row edits no card data.

3. **`deluxe.json` is now audited and clean.** The row's premise ("All 44 fleets
   in `premiere.json` currently carry `fleetClass`, but `deluxe.json` is
   unaudited") is resolved: 36 of 36 deluxe fleets carry a class, all 36
   premiere/deluxe title pairs agree on it, and the Source of Truth
   (`authoritative-premiere-card-data.json`) carries a class for all 44 premiere
   fleets with 0 disagreement against the deployed pool.

4. **A stale build lock blocked the first compile attempt.** compile.sh refused
   with `ERROR: Could not acquire build lock b5ccg_build.lock.dir (another build
   in progress?)`; the lock directory was created 2026-11-14 22:42 (about 42 h
   earlier), no `java` or `javac` process existed, no claim was live, and the
   directory was empty. I removed it and recorded the removal here rather than
   silently. The one-line fix for the misleading message belongs to `tooling`
   scope (compile.sh carries no lock age, owner pid or stale-lock escape), so it
   is filed as a finding and not fixed: report the lock's age and owner in the
   refusal message, and treat a lock older than the TTL with no live build as
   stale.

5. **Probe output noise.** `DeckLoader`'s field check prints one
   `UNKNOWN FIELD:` line per Deluxe card (2 810 lines for both pools), which
   would bury the probe's verdict in the gate log.
   `HeadlessEffectSchemaProbe` documents the same flood and works around it by
   not using `DeckLoader`. This probe keeps the loader (it needs the real
   `Card` objects) and captures `System.err` around the load, counting the
   `UNKNOWN FIELD:` lines and re-printing any line that is *not* that noise, so
   a genuine loader warning still surfaces. No loader behaviour was changed.

## Files changed

* `b5ccg/src/b5ccg/engine/B50275FleetClassCensusProbe.java` (new)
* `b5ccg/compile.sh` (one line added to the `GATE_CLASSES` heredoc)

No `.java` outside the new probe, no JSON, no census, no rulebook, no ledger
row other than this one, no `docs/DECISIONS.md` entry (this row interprets no
rule and no governance clause; it is a census).

## Decisions I made (for override)

1. Applied the Acceptance (2) reading of "no subtype value is unused by any
   filter" and made the converse set INFO-only - see advisory interpretation 1.
2. Added a cross-printing class-parity check (premiere vs deluxe title) that the
   row does not ask for. Justification: the pool rule serves the Deluxe copy of a
   shared title, so a premiere record that disagrees is a latent defect the
   census is the right place to see; it passes today and costs one line of the
   probe.
3. Named the probe `B50275FleetClassCensusProbe` after the most recent
   convention (`B50271JoinWindowNoCardProbe`, `B50272FleetMilitaryAuditProbe`)
   rather than the older `Headless*` prefix.
4. Captured the loader's `UNKNOWN FIELD` noise instead of switching to
   `MiniJson`, because the model-level leg needs real `FleetCard` objects.
5. Removed the 42-hour-old build lock after confirming no build was running -
   see observation 4.