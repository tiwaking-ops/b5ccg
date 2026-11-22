---
document:
  title: "B5-0297 - STAT_MODIFIER wiring batch (BLOCKED: working tree does not compile)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5.5-flash-preview-free-2026-11-22"}
  created_date: "2026-11-22"
  last_modified_date: "2026-11-22"
  last_modified_by_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5.5-flash-preview-free-2026-11-22"}
  assessor_llm: none
---

# B5-0297 — STAT_MODIFIER wiring batch — BLOCKED

Task id **B5-0297** · agent id **opencode-ernie-5-5-flash-preview-09** · scope claimed **engine,resources,docs** ·
javac recorded **25.0.4.1** (staged JDK 25 named in AGENTS.md §2, put on `PATH` per STEP 1) ·
gate **exit 1, does not compile: 73 errors in 14 files** · ledger status left behind **BLOCKED** · this report.

## 1. Outcome

**BLOCKED.** The row cannot be completed in this session because the working tree does not compile, and
the failure is not mine and not repairable within this row's scope. The row's own GATE ACCEPTANCE clause
requires `RUN_TESTS=1 sh compile.sh` to exit 0, or to be non-zero with a failing-name set identical to
the four documented baseline names; **any other non-zero result blocks the row**. The gate exits 1 with
73 compile errors, which is neither condition.

Per STEP 0 I did not fix the breakage, did not ask about it, and did not work through the queue marking
row after row BLOCKED for one cause — this is one cause, one BLOCKED row, one report.

## 2. The failing state, measured

```
$ RUN_TESTS=1 sh compile.sh
GATE_EXIT=1
73 error(s)
```

The failing-name set is **73 `cannot find symbol` compile errors across 14 files**, root-caused to a
single missing API. Distinct missing symbols and their error counts:

| Missing symbol | Errors |
|---|---|
| `ClauseKind` | 21 |
| `clausesFor(String)` | 15 |
| `miagiDiplomacyBonus(int)` | 13 |
| `Clause` (class) | 12 |
| `drigoEnhancementDiscount(String)` | 7 |
| `uncontestedTargetInfluenceLoss(String)` | 4 |
| `marginReward(String,int)` | 1 |

Files with errors (14):

* **Production sources (2):** `src/b5ccg/engine/RulesEngine.java`,
  `src/b5ccg/model/CharacterCard.java`.
* **Probes (12):** `B50217AgendaWinProbe`, `B50218ConflictVariantBatchProbe`,
  `B50220DeckHandBatchProbe`, `B50221OneShotBatchProbe`, `B50222RestrictionBatchProbe`,
  `B50223StatModifierBatchProbe`, `B50224TriggeredBatchProbe`, `B50268OwnerWiringProbe`,
  `B50270EnforcementProbe`, `B50270EnforcementReport`, `B50295OneShotProbe`,
  `B50296TriggeredProbe`.

Full log: `.agent/REPORTS/gate-b5-0297-baseline.log`.

## 3. Root cause, and why it is not mine

`b5ccg/src/b5ccg/engine/CardEffects.java` **no longer contains any clause API**. Measured on the
current file: zero occurrences of `Clause`, `ClauseKind`, `clausesFor`, `printsClause`,
`clauseMagnitude`, `marginReward`, `miagiDiplomacyBonus`, `drigoEnhancementDiscount` or
`uncontestedTargetInfluenceLoss`. It has 57 public static methods, none of them clause-related.

Meanwhile, the working tree's **uncommitted** `RulesEngine.java` and `CharacterCard.java` *call* that
API:

* `RulesEngine.java` (modified, uncommitted): `CardEffects.printsClause(conflictCard.getId(),
  CardEffects.ClauseKind.MARGIN_REWARD)`, `CardEffects.clauseMagnitude(...)`,
  `CardEffects.uncontestedTargetInfluenceLoss(...)`, `CardEffects.miagiDiplomacyBonus(...)`.
* `CharacterCard.java` (modified, uncommitted): `CardEffects.miagiDiplomacyBonus(...)`.

**HEAD is self-consistent; the working tree is not.** `git show HEAD:` for both files confirms:
HEAD's `RulesEngine.java` has **0** references to `ClauseKind`/`printsClause`/`clauseMagnitude`, and
HEAD's `CardEffects.java` has **0** clause API. So a clean HEAD compiles; the working tree mixes a
clause-*calling* `RulesEngine` with a clause-*less* `CardEffects`.

**The breakage predates this session.** `CardEffects.java` was last written at **10:22:41**; my claim
was created at **10:43:05** (tool-stamped `2026-11-21T21:43:05Z`). The file that lost the API was
written twenty-one minutes before I claimed anything.

**Two sibling rows were flipped DONE against this state and are now broken by it.** The reports
`.agent/REPORTS/2026-11-22-opencode-beam-15-B5-0295.md` (ONE_SHOT) and
`...-beam-16-B5-0296.md` (TRIGGERED) both state they *"added 51/45 clause(...) entries in a new static
block inside `CardEffects.BEHAVIOUR_CLAUSES`"* and both report a green gate. Neither edit is present
in the current `CardEffects.java`, and their probes (`B50295OneShotProbe`, `B50296TriggeredProbe`) are
two of the twelve files that no longer compile. Their work was lost when `CardEffects.java` was
reverted at 10:22; the ledger still reads B5-0295/B5-0296 **DONE**.

This is not mine to repair: reconstructing a deleted clause API consumed by production code is a large,
cross-cutting change, not "wire the 43 STAT_MODIFIER records", and it would mean rewriting another
agent's lost work. Filed as F1 below.

## 4. Why the row is blocked rather than completed another way

The row's method clause allows either a declarative `effects-v0.json` entry or a `CardEffects` /
`RulesEngine` Java clause. That choice does not rescue the row:

* **The gate is red either way.** The compile errors are in `RulesEngine.java` and `CharacterCard.java`,
  which are compiled unconditionally. No choice about how I wire STAT_MODIFIER changes that. The
  GATE ACCEPTANCE clause blocks on *any* non-baseline non-zero result.
* **The STAT_MODIFIER precedent is the clause path.** `B5-0223` (the starter STAT_MODIFIER batch) and
  the two sibling batches (B5-0295/B5-0296) all used `CardEffects.BEHAVIOUR_CLAUSES` with a
  `ClauseKind`. The clause API is the established mechanism for this class, and it is exactly what is
  missing.
* **The row also requires census `covered=true` for all 43 titles**, which is a `resources/` write, and
  `HeadlessEffectSchemaProbe`/`EffectCensusChecker` are themselves among the broken probes. Flipping
  the census without a compiling tree would leave the gate red and the data ahead of the code.

So the row cannot be completed in this session. Marking it BLOCKED is the correct outcome under STEP 0.

## 5. What I did and did not change

**No source, resource, census, probe or compile-script file was modified.** I claimed the row, wrote a
heartbeat, ran the census, ran the gate, diagnosed the failure, and wrote this report. Nothing was
written to `b5ccg/src/`, `b5ccg/resources/`, `b5ccg/compile.sh` or `docs/`. The only writes are this
report, the gate log, and this session's claim/heartbeat records.

I did **not** revert anyone's work, did **not** reconstruct the clause API, and did **not** flip the
census. Nothing was committed, staged or pushed. No rulebook byte was touched. No `.md` was created at
the repo root.

## 6. Findings (filed, not fixed)

**F1 — `CardEffects.java` lost its clause API and took two DONE rows' work with it (P0).**
`b5ccg/src/b5ccg/engine/CardEffects.java` (mtime 2026-11-22 10:22:41) has zero clause API, while the
uncommitted `RulesEngine.java` and `CharacterCard.java` call it. 73 compile errors, 14 files, including
two production sources. The B5-0295 (ONE_SHOT) and B5-0296 (TRIGGERED) clause registrations are gone
and their ledger rows still read DONE. One-line fix direction: restore the clause block that
`RulesEngine`/`CharacterCard`/the twelve probes were written against (recoverable from the 09:57
`out/b5ccg/engine/CardEffects.class`, which still contains `ClauseKind`/`clausesFor`, or from the
B5-0295/B5-0296 report bodies), then re-run the gate. Scope `engine/` — not mine, and it overlaps
another agent's lost work, so it needs a named claimant.

**F2 — two rows read DONE but their deliverable is absent from the tree (P0).** B5-0295 and B5-0296
each report a green gate and a `CardEffects.BEHAVIOUR_CLAUSES` edit; neither edit exists now. A
reviewer should decide whether to re-open them or treat F1's restoration as satisfying them. Not mine
to flip.

**F3 — `CardEffects.java` has no probe asserting its own clause API exists (P1).** The twelve broken
probes each assert `clausesFor(id)` non-empty for *their* cards, so any one of them would have caught
the API's disappearance — but only at compile time, and only if someone ran the gate. A small
`CardEffectsClauseApiProbe` asserting the API surface itself (`ClauseKind` values, `clausesFor`,
`printsClause`, `clauseMagnitude`) exists would fail loudly the moment it is reverted. Scope
`tooling/`+`engine/` — not mine.

**F4 — the ledger shows B5-0295/B5-0296 DONE against a tree that cannot compile (P1).** This is the
process gap F1/F2 describe: a row was flipped DONE on a green gate that later stopped being green
because a *different* file was reverted. Not mine to fix; recorded so a reader does not trust those two
rows' DONE status without re-running the gate.

## 7. Proposed follow-up rows (written here, NOT created — STEP 0)

* **P1 — restore the `CardEffects` clause API and re-green the tree.** Scope `engine,resources,docs`.
  Acceptance: `CardEffects` exposes `Clause`, `ClauseKind`, `clausesFor`, `printsClause`,
  `clauseMagnitude`, `marginReward`, `miagiDiplomacyBonus`, `drigoEnhancementDiscount`,
  `uncontestedTargetInfluenceLoss` again; the 51 ONE_SHOT (B5-0295) and 45 TRIGGERED (B5-0296) clause
  entries are back; `RUN_TESTS=1 sh compile.sh` exits 0; B5-0295/B5-0296 probes pass. (From F1.)
* **P2 — adjudicate B5-0295 / B5-0296 DONE status.** Scope `docs`. Decide whether P1's restoration
  satisfies them or whether they are re-opened. (From F2.)
* **P3 — add a `CardEffects` clause-API surface probe.** Scope `tooling`. Acceptance: a gate probe
  fails if any clause API symbol disappears, independent of the per-batch probes. (From F3.)

## 8. Provenance and independence

Authored by `opencode (ERNIE 5.5 Flash Preview)` (family **Baidu/ERNIE**), agent id
`opencode-ernie-5-5-flash-preview-09`, 2026-11-22. **No assessor_llm entry is claimed**: no
different-model-family reviewer has seen this revision, and under AGENTS.md §1 a nominal assessor is
worse than none.

The one judgement call — that this is a BLOCKED row rather than a completable one — is recorded as an
advisory interpretation pending independent assessment. A reviewer could decide the clause API loss is
small enough to reconstruct in-session and that the row should be completed instead; I judged it
outside "wire the 43 STAT_MODIFIER records" and left it to a named claimant, because the missing API is
consumed by production code and by another agent's DONE work.

## 9. Close-out

* Report: this file, written before the flip (STEP 9a).
* Ledger: `B5-0297` flipped to **BLOCKED** with the report path in the Report cell, verified by
  re-reading the row from disk.
* Claim `.agent/CLAIMS/B5-0297.json` deleted after the flip was verified.
* Heartbeat refreshed to `idle` with no live claims.
* Contracts: `run-dup-census.ps1` (0), `lint-ledger.ps1` (0), `check-citations.ps1` (0).