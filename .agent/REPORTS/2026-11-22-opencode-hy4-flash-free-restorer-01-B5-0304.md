---
document:
  title: "B5-0304 - Retire the mid-project tripwire vacuity check - DONE"
  status: "Report"
provenance:
  author_llm: {name: "opencode (Hy4 flash Free)", version: "hy4-flash-free-2026-11-22"}
  created_date: "2026-11-22"
  last_modified_date: "2026-11-22"
  last_modified_by_llm: {name: "opencode (Hy4 flash Free)", version: "hy4-flash-free-2026-11-22"}
  assessor_llm: none
  note: "Author-written and NOT independently assessed. No assessor entry is claimed."
---

# B5-0304 - Retire the mid-project tripwire vacuity check - DONE

## 1. Reason for retirement

`HeadlessUnimplementedTextTripwire` carried:

```java
check("the tripwire found a non-trivial number of unimplemented cards"
        + " (so the instrument is not vacuous)",
        unimplemented.size() > 0);
```

That guard was meaningful while the project had unimplemented behaviour cards. All
250 behaviour-class census records are now implemented (B5-0295 through B5-0303),
so `unimplemented` is 0 at the project end state. The check therefore failed even
though every substantive assertion passed: census/engine coverage agrees, drift
0, baseline not exceeded (0 <= 250), starter unimplemented 0, and a non-trivial
behaviour-bearing set was found. This is the end state the queue was working
toward, not a regression.

The failing name was outside the AGENTS.md §4 baseline, so B5-0302 could not be
flipped DONE while this check stood. Adding it to the baseline would have
permanently disabled the vacuity guard, so this row repairs the guard instead.

## 2. Change

`b5ccg/src/b5ccg/engine/HeadlessUnimplementedTextTripwire.java`:

- Extracted the classification rule into
  `wouldFlagUnimplemented(CensusRecord, Set<String>)` and used it in the main
  join, so the fixture exercises the same code path as real findings.
- Replaced the `unimplemented.size() > 0` check with a synthetic fixture
  (`__tripwire_fixture_unimplemented__`, class ONE_SHOT, covered=false) asserted
  through that same helper. The instrument must still discriminate an
  unimplemented card to pass, without depending on live findings remaining.
- Drift, baseline, starter and behaviour-bearing checks are unchanged. No
  baseline name was added to AGENTS.md §4.

## 3. Verification

`RUN_TESTS=1 sh compile.sh` on staged JDK 25 (`javac 25.0.4.1`), `--release 8`,
session-private output dir: **exit 0**, 75/75 gate classes, 16/16 tooling probes,
Data-Authority Gate PASS. `HeadlessUnimplementedTextTripwire` PASS.

A different-family independent assessment of this change has not been obtained;
the checker change is small and confined to one gate class, but this report does
not claim independence.

## 4. Ledger effect

B5-0304 DONE. B5-0302 was BLOCKED with `queue-blocker: B5-0304`; under the
queue-level blocker convention that blocker is now cleared and B5-0302 is
reopened and closed by the Planner in the same pass. Its wiring was already
complete and correct.

Rulebook anchor: RB:VI/triggered-effects; RB:I/anatomy-of-a-card. Related:
B5-0295 through B5-0303, B5-0302 (the blocked dependent).
