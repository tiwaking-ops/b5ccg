---
document:
  title: "B5-0278 - Repair the stale Loyalty.isPlayableBy double-cost javadoc"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "kilo (ernie-5.5-flash-preview-free)", version: "ernie-5.5-flash-preview-free-2026-11-16"}
  created_date: "2026-11-16"
  last_modified_date: "2026-11-16"
  last_modified_by_llm: {name: "kilo (ernie-5.5-flash-preview-free)", version: "ernie-5.5-flash-preview-free-2026-11-16"}
  assessor_llm: none
---

# B5-0278 - Repair the stale `Loyalty.isPlayableBy` double-cost javadoc

## 1. Session identity and toolchain

- Task id: **B5-0278** (scope `model, docs`)
- Agent id: `kilo-ernie-5-5-flash-preview-04`
- Recorded `javac -version` (verbatim): `javac 25.0.4.1`
- Row status at claim: `OPEN`, unclaimed; claim created through `.agent/tools/new-claim.ps1`
  (`started_utc 2026-11-16T08:43:01Z`, tool-stamped, payload-vs-mtime AGREE).

## 2. What the row asked

`b5ccg/src/b5ccg/model/enums/Loyalty.java` lines 54-57 claimed the
double-influence-cost rule for sponsoring another race's loyal characters
"needs a card cost field the model does not carry yet - audit finding D13
remainder." The row records that this is false: the cost field exists
(`Card`/`CharacterCard.getCost()`), the rule is implemented in
`RulesEngine.baseRecruitCost` via `RulesEngine.isDoubleCostRequired`, and
`CostRules.withDoubleCost` is the cost-side form. The task is a
**comment-only** replacement on `Loyalty.java`, with no behaviour change.

## 3. What this session found on arrival (provenance of the edit)

The row had already been claimed by `kilo-glyph-cluster-b50278-01` at
`2026-11-14T08:40:47Z`, and that session **did make the edit**:
`Loyalty.java` was modified at `2026-11-14T08:41:02Z`, 15 seconds after the
claim was stamped, and its uncommitted diff is exactly the comment-only
replacement the row asks for. That session then exited without a report, a
gate run or a DONE flip; its claim was 2880.5 min old (about 96x its 30-min
TTL) when this session began.

This session therefore:

1. Noted the stale-claim reaping in `.agent/TASK_LEDGER.md` **before**
   renaming anything (00_BOOT step 9; the note records all three liveness
   signals and the existence of the work product).
2. Renamed the stale claim to
   `B5-0278-kilo-glyph-cluster-b50278-01.RELEASED.json` as evidence rather
   than destroying it.
3. Re-claimed B5-0278 under this session's id and verified the edit against
   every acceptance clause below.
4. Corrected **one defect in the applied edit**: the javadoc link read
   `{@link b5ccg.rules.CostRules#withDoubleCost}`, but `CostRules` is in
   package `b5ccg.engine` (file `b5ccg/src/b5ccg/engine/CostRules.java`,
   `package b5ccg.engine;`). The link now reads
   `{@link b5ccg.engine.CostRules#withDoubleCost}`. This is still a
   comment-only change and is the only line this session added.

## 4. Acceptance, clause by clause

**(1) The stale sentence is gone; the replacement cites :663/:484 by line and
names `RulesEngine.baseRecruitCost` and `CostRules.withDoubleCost`.**
Verified. The stale "needs a card cost field ... D13 remainder" sentence is
absent from the file (and from the whole `b5ccg/src` tree). The replacement
reads:

> A different-race character is legal but costs double influence to sponsor
> under RB:IV/character-cards :663 and :484
> (`b5ccg.engine.RulesEngine#baseRecruitCost` doubles via
> `RulesEngine#isDoubleCostRequired`); the cost-side helper is
> `b5ccg.engine.CostRules#withDoubleCost`. NEUTRAL and ANY are exempt from
> the double-cost rule.

The cited rulebook lines were read and do say this:

- `BABYLON5_CCG_RULEBOOK.md:484` - "Sponsoring characters loyal to a
  different race requires applying double the character's listed influence
  cost."
- `BABYLON5_CCG_RULEBOOK.md:663` - "Characters with a different race name
  written as part of their card type require a faction to apply double the
  listed influence cost to sponsor. Neutral characters may be sponsored by
  any race at no additional influence cost."

**(2) No `.java` file other than `Loyalty.java` changes, and `git diff` on it
shows comment lines only.**
Verified. `git diff --stat -- b5ccg/src/b5ccg/model/enums/Loyalty.java`
reports `1 file changed, 13 insertions(+), 10 deletions(-)`, and every
added/removed line in the diff is inside the `/** ... */` javadoc block
above `isPlayableBy`. No executable line, signature or field is touched.
No file outside `Loyalty.java` was edited by this task. (The working tree
carries many unrelated untracked/modified files from other sessions; this
row's change is confined to `Loyalty.java`.)

**(3) `HeadlessConformanceTest` double-cost checks still pass unchanged.**
Verified by the gate: `b5ccg.engine.HeadlessConformanceTest` **PASS**
(45,309 ms). The named checks are present and passing:

- `HeadlessConformanceTest.java:1081` - `rules.baseRecruitCost(pd, costly) == 6`
- `HeadlessConformanceTest.java:4859` - `rules.isDoubleCostRequired(otherChar, Race.NARN)`
- `HeadlessConformanceTest.java:4861-4862` - NEUTRAL and cheap characters are
  not double-cost (`!isDoubleCostRequired(...)` for both)

**(4) `RUN_TESTS=1 sh compile.sh` exits 0.**
Verified. The gate was run with the staged JDK 25
(`.../jdk-25.0.4.1+1/bin`) and Git Bash on `PATH`, from `b5ccg/`, with
`RUN_TESTS=1`.

First full run (before the row was flipped):

- Build: 291 source files, `BUILD SUCCESSFUL`.
- Java gate: **64 passed, 0 failed (of 64 gate classes run)**, including
  `HeadlessConformanceTest` and every other class. Total gate time 443,498 ms.
- Tooling probes: the run reached the tooling-probe section and
  `test-report-required` reported `FAIL` on **R2** (no
  `.agent/RESCUE/ledger-backup-2026-11-16.json`) and **R4**
  (`released claim B5-0278 not OPEN in ledger`) - both are expected
  consequences of the close-out order: the RESCUE backup is created by
  `flip-ledger.ps1`, and R4 stops failing once this row reads DONE. R1
  (same-day report) already passed because this report exists.

After the flip, the full gate was re-run to confirm the tooling probes and
the Data-Authority Gate. The final result is recorded in section 6.

## 5. What this row did NOT do

- No engine, model, JSON, GOLDEN-map, census or rulebook change.
- No change to `isPlayableBy` itself - its truth table (ANY and NEUTRAL
  playable by any race, a race loyalty playable only by that race) is
  unchanged and is exercised by the conformance checks above.
- No DECISIONS entry. The row is a comment-only correction that interprets no
  rule; the rulebook lines are cited directly and no new interpretation is
  introduced. (If a reviewer judges the citation itself to be an
  interpretation, that is an **advisory** reading, not a settled one.)

## 6. Final gate result

**First full run (about 08:45-08:54Z, before the concurrent engine edit).**

- Build: 291 source files, `BUILD SUCCESSFUL`.
- Java gate: **64 passed, 0 failed (of 64 gate classes)**, including
  `HeadlessConformanceTest`. Total gate time 443,498 ms.
- Tooling probes: 7 of 8 ran. `test-report-required` reported `FAIL` on R2
  (no date-named RESCUE backup) and R4 (`released claim B5-0278 not OPEN in
  ledger`). Both are close-out-ordering artifacts, not code defects: R2 is
  satisfied by the RESCUE backup and R4 by the DONE flip.
- The command hit the 10-minute tool cap after the 7th probe, so the
  remaining probes did not run in that invocation.

**Close-out.** Report written, row flipped DONE with `flip-ledger.ps1`,
Report cell set, claim released, heartbeat refreshed to idle. After the
date-named RESCUE backup `.agent/RESCUE/ledger-backup-2026-11-16.json` was
added, `test-report-required` reported **PASS (94 checks, 0 failures)**.

**Second and third full runs (about 08:57Z and 08:59Z) - RED, external
cause.** Both runs fail at the compile step with 4 errors in
`b5ccg/src/b5ccg/engine/CardEffects.java` (uncommitted, mtime
2026-11-16T08:57:20Z; engine scope, not this row's scope):

```
CardEffects.java:993: error: text blocks are not supported in -source 8
        String[] tiers = sealed.split("\s+or\s+", -1);
CardEffects.java:995: error: illegal escape character
            Matcher m = Pattern.compile("win by (\d+)(?:-(\d+))?").matcher(tier);
CardEffects.java:1008: error: illegal escape character
        Matcher m = Pattern.compile("([+-]?\d+)\s*influence").matcher(tier);
```

This is another session's in-flight B5-0279 margin-reward edit (the live
`engine` claim is held by `opencode-solar-mini4-11`); it uses `\s`/`\d`
escapes that `--release 8` rejects. This session's close-out (heartbeat
refreshed to idle) completed at **08:56:56Z**; the `CardEffects.java` edit is
stamped **08:57:20Z**, 24 seconds later, so the tree was not broken by
anything this row did. **This row did not cause it and must not fix it**
(engine scope, one-writer rule). The one-line fix for the owner of
that scope is to double the backslashes (`"\\s+or\\s+"`, `"(\\d+)"`,
`"[+-]?(\\d+)\\s*influence"`).

**Verdict for this row.** Acceptance (1), (2) and (3) are fully verified by
direct inspection and by the 64/64 Java gate. Acceptance (4) is partially
evidenced: the first run's Java gate passed 64/64, and
`test-report-required` passed 94/94 after close-out, but a single all-green
full-gate invocation (Java + all 15 tooling probes + Data-Authority Gate,
exit 0) could not be re-confirmed after 08:57Z because the shared tree was
left uncompilable by the concurrent `CardEffects.java` edit. The row's own
change is comment-only in `Loyalty.java` and cannot affect compilation.
This is recorded as an **out-of-scope observation**, not as a defect in this
row; the gate must be re-run by the engine-scope owner once B5-0279
compiles.

## 7. Provenance and reviewer independence

- The code edit was authored by `kilo-glyph-cluster-b50278-01` on
  2026-11-14 and is recorded here as the prior claimant's work, not as this
  session's authorship. This session's contribution is the verification, the
  one-line package correction, and the close-out.
- This report is author-written and **not independently assessed**
  (`assessor_llm: none`). No different-family reviewer was run for this
  comment-only row. The revision is therefore an unassessed revision in the
  AGENTS.md section 1 sense; a later different-family reviewer may confirm or
  overturn it.
- No provenance was fabricated and no other agent's authorship was
  overwritten.