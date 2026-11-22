---
document:
  title: "B5-0305 - Give the R-05 BEHAVIOUR_FREE ruling effect in EffectCensusChecker - DONE"
  status: "Report"
provenance:
  author_llm: {name: "opencode (Hy4 flash Free)", version: "hy4-flash-free-2026-11-22"}
  created_date: "2026-11-22"
  last_modified_date: "2026-11-22"
  last_modified_by_llm: {name: "opencode (Hy4 flash Free)", version: "hy4-flash-free-2026-11-22"}
  assessor_llm: none
  note: "Author-written and NOT independently assessed. No assessor entry is claimed."
---

# B5-0305 - Give the R-05 BEHAVIOUR_FREE ruling effect in EffectCensusChecker - DONE

## 1. What the owner ruling required

The 2026-11-22 R-05 ruling in `docs/DECISIONS.md` chose option (a): relax
`EffectCensusChecker`'s `covered` flag-equality join for the two `BEHAVIOUR_FREE`
census classes, VANILLA and TRAIT_ONLY, mirroring the skip in
`HeadlessUnimplementedTextTripwire`. Strict equality must continue to bind every
behaviour-bearing record. The ruling was recorded but had no implementation row;
this row is that row.

## 2. Change

`b5ccg/src/b5ccg/model/EffectCensusChecker.java`:

- Added public static `behaviourFreeTitles(Set<String>, Map<String, ? extends Map>)`
  and `coverageJoin(Set<String>, Map<String, ? extends Map>, Set<String>)`,
  returning a `CoverageJoin` with the two diff sets. The exemption is applied to
  **both** sides: `flaggedCovered` and `liveCovered` each lose the
  behaviour-free titles before the equality is evaluated.
- `run()` now calls those helpers, adds a guard that the census actually carries
  behaviour-free records to exempt (so the exemption cannot be vacuous), and
  prints both counts.
- The "every live behaviour literal names a pool title" check, starter join,
  taxonomy, mutation controls and all other checks are unchanged.

`b5ccg/src/b5ccg/engine/B50305BehaviourFreeJoinProbe.java` (new, registered in
`b5ccg/compile.sh`) drives the **same public helpers** on a synthetic census:
V1 (VANILLA, covered=true, no literal) and T1 (TRAIT_ONLY, same) must be clean;
B1 (ONE_SHOT, stale covered=true, no literal) and B2 (TRIGGERED, literal with
no covered flag) must still be flagged; B3 (RESTRICTION, both sides agree) must be
clean. A negative control relabels V1 as ONE_SHOT and asserts it is then flagged,
so a vacuously permissive join cannot pass.

**Red-then-green:** before this change the probe cannot resolve
`EffectCensusChecker.coverageJoin` at all; with the change it passes 7/7 checks.

## 3. Verification

`RUN_TESTS=1 sh compile.sh` on staged JDK 25 (`javac 25.0.4.1`), session-private
output dir: **exit 0**, 76/76 gate classes (the new probe raises the count from
75), 16/16 tooling probes, Data-Authority Gate PASS, failing-name set empty.
`B50305BehaviourFreeJoinProbe` PASS and `EffectCensusChecker` PASS. Evidence:
`gate_b50305.log`.

## 4. Effect

The R-05 ruling is now operative. The 35 confirmed nothing-to-wire
VANILLA/TRAIT_ONLY records may carry `covered=true` without making the gate red,
while a wrong flag on any behaviour-bearing record remains fatal. This row did
not modify the census or any card record.
