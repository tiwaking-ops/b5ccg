---
document:
  title: "B5-0298 - CONFLICT_VARIANT wiring batch (BLOCKED: tree does not compile)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5.5-flash-preview-free-2026-11-22"}
  created_date: "2026-11-22"
  last_modified_date: "2026-11-22"
  last_modified_by_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5.5-flash-preview-free-2026-11-22"}
  assessor_llm: none
---

# B5-0298 — CONFLICT_VARIANT wiring batch — BLOCKED

Task id **B5-0298** · agent id **opencode-ernie-5-5-flash-preview-10** · scope claimed **engine,resources,docs** ·
javac recorded **25.0.4.1** (staged JDK 25 named in AGENTS.md §2, put on `PATH` per STEP 1) ·
gate **exit 1, does not compile: 73 errors in 14 files** · ledger status left behind **BLOCKED** · this report.

## 1. Outcome

**BLOCKED.** The row cannot be completed in this session: the working tree does not compile, and the
failure is not mine and not repairable within this row's meaning. The row's own GATE ACCEPTANCE clause
requires `RUN_TESTS=1 sh compile.sh` to exit 0, or to be non-zero with a failing-name set identical to
the four documented baseline names; **any other non-zero result blocks the row**. The gate exits 1 with
73 compile errors, which is neither condition.

Per STEP 0 this is one cause, one BLOCKED row, one report. I did not fix the breakage, did not ask
about it, and did not move on to claim B5-0299/B5-0300 and block them too.

## 2. The failing state, measured

```
$ RUN_TESTS=1 sh compile.sh
COMPILE_EXIT=1
73 error(s) across 14 files
```

Missing symbols and their error counts:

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

* **Production sources (2):** `src/b5ccg/engine/RulesEngine.java`, `src/b5ccg/model/CharacterCard.java`.
* **Probes (12):** `B50217AgendaWinProbe`, `B50218ConflictVariantBatchProbe`, `B50220DeckHandBatchProbe`,
  `B50221OneShotBatchProbe`, `B50222RestrictionBatchProbe`, `B50223StatModifierBatchProbe`,
  `B50224TriggeredBatchProbe`, `B50268OwnerWiringProbe`, `B50270EnforcementProbe`,
  `B50270EnforcementReport`, `B50295OneShotProbe`, `B50296TriggeredProbe`.

Full log: `.agent/REPORTS/gate-b5-0298-baseline.log`.

## 3. Root cause: an owner-approved API was lost from `CardEffects.java`

`b5ccg/src/b5ccg/engine/CardEffects.java` (1790 lines, mtime 2026-11-22 10:22:41) contains **zero**
occurrences of `Clause`, `ClauseKind`, `clausesFor`, `printsClause`, `clauseMagnitude`, `marginReward`,
`miagiDiplomacyBonus`, `drigoEnhancementDiscount` or `uncontestedTargetInfluenceLoss`. But the
uncommitted `RulesEngine.java` and `CharacterCard.java` call them, and twelve probes call them.

**This is a regression against owner-approved governance, not an unfinished feature.** The clause API
is the mechanism three DONE rows were built on:

* `docs/DECISIONS.md:3824-3825` — `CardEffects.BEHAVIOUR_CLAUSES` is *"a `ClauseKind`-typed,
  accessor-queryable registry whose entries carry the printed text"*.
* **B5-0268** (owner-approved 2026-11-13, **DONE**) — wired Miagi Hidoshi and Drigo *"into CardEffects
  as printed clauses in `BEHAVIOUR_CLAUSES`"*.
* **B5-0270** (owner approvals 2026-11-14, **DONE**) — *"first live `BEHAVIOUR_CLAUSES` consumer"*,
  enforcing both cards.

So the correct repair direction is to **restore** the API, not to revert its callers. Reverting
`RulesEngine.java` + `CharacterCard.java` to HEAD would undo B5-0268/B5-0270 (168 insertions of
owner-approved behaviour), which is why I did not do it.

## 4. Why I did not reconstruct it

I checked every recovery route, and each is out of scope for "wire 38 CONFLICT_VARIANT records":

* **No commit in the repository has the clause API.** I searched all **253** commits reachable from
  `--all` for `clausesFor`/`BEHAVIOUR_CLAUSES` in `CardEffects.java`: **0** contain it. It only ever
  existed in the uncommitted working tree.
* **No source snapshot exists.** No `CardEffects*.java` backup anywhere on disk carries it; the
  `scratch/` snapshots (`b5-0162-baseline/src`, `b5-0162-red/src`) are clause-less.
* **The only survivor is compiled bytecode.** `b5ccg/out_planner_0292_base/b5ccg/engine/CardEffects.class`
  (2026-11-22 00:09) still has it. `javap` gives the full API surface:
  * `ClauseKind` — **46** enum constants (`WINNER_INFLUENCE`, `MARGIN_REWARD`, `TARGET_RACE_INFLUENCE_LOSS`, …);
  * `Clause` — `final ClauseKind kind; final int magnitude; final String printedText;` with getters;
  * 15 methods: `clause`, `clausesFor`, `hasClause`, `uncontestedTargetInfluenceLoss`, `clauseMagnitude`,
    `marginReward`, `parseMarginReward`, `printsClause`, `drigoEnhancementDiscount`, `magnitudeOfKind`,
    `miagiDiplomacyBonus`, `printedCapOf`, `behaviourReferences`, plus the `BEHAVIOUR_CLAUSES` and
    `CONFLICT_UNCONTESTED_TARGET_INFLUENCE` maps.
* **No decompiler is available** (`cfr`, `procyon`, `jadx`, `fernflower` all absent; no jar on disk), so
  the ~5,700 lines of `javap -c` output would have to be hand-translated.
* **The clause *entries* are also gone.** B5-0295 (51 ONE_SHOT) and B5-0296 (45 TRIGGERED) each report
  adding their entries to `BEHAVIOUR_CLAUSES`; those 96 registrations are absent too.

Reconstructing 46 enum constants + a class + 15 methods + 96 clause entries from bytecode is a large,
error-prone change that would also mean re-deriving two other agents' DONE work. That is not this row.

## 5. Why the row is blocked rather than completed another way

The row's method clause allows a declarative `effects-v0.json` entry or a Java clause. That choice does
not rescue the row:

* **The gate is red either way.** The errors are in `RulesEngine.java` and `CharacterCard.java`, which
  compile unconditionally. No choice about how I wire CONFLICT_VARIANT changes that.
* **The CONFLICT_VARIANT precedent is the clause path.** `B5-0251` (13 CONFLICT_VARIANT + 7 AGENDA_WIN)
  and `B5-0218` (38 starter CONFLICT_VARIANT) both used `CardEffects.BEHAVIOUR_CLAUSES` with a
  `ClauseKind` — exactly the missing mechanism.
* **The row also requires census `covered=true` for all 38 titles**, and `EffectCensusChecker` /
  `HeadlessEffectSchemaProbe` are among the broken probes. Flipping the census without a compiling tree
  would leave the gate red and the data ahead of the code.

## 6. What I did and did not change

**No source, resource, census, probe or compile-script file was modified.** I claimed the row, wrote a
heartbeat, ran the census, ran the gate, diagnosed the failure, and wrote this report. Nothing was
written to `b5ccg/src/`, `b5ccg/resources/`, `b5ccg/compile.sh` or `docs/`. The only writes are this
report, the gate log, and this session's claim/heartbeat records.

I did **not** revert anyone's work, did **not** reconstruct the API from bytecode, and did **not** flip
the census. Nothing was committed, staged or pushed. No rulebook byte was touched. No `.md` was created
at the repo root.

## 7. Findings (filed, not fixed)

**F1 — the `CardEffects` clause API is lost, and the tree cannot compile (P0).**
`b5ccg/src/b5ccg/engine/CardEffects.java` (mtime 2026-11-22 10:22:41) has zero clause API while the
uncommitted `RulesEngine.java` and `CharacterCard.java` call it. 73 errors, 14 files, two of them
production. The API is owner-approved (B5-0268/B5-0270, `docs/DECISIONS.md:3824`). One-line fix
direction: restore the block from `b5ccg/out_planner_0292_base` (compiled 2026-11-22 00:09, which has
it) — 46 `ClauseKind` constants, the `Clause` class, 15 methods, the `BEHAVIOUR_CLAUSES` map, and the
B5-0295/B5-0296 entries. Scope `engine/` — not mine, and it overlaps two other agents' DONE work.

**F2 — two rows read DONE but their deliverable is absent from the tree (P0).** B5-0295 (ONE_SHOT) and
B5-0296 (TRIGGERED) each report a green gate and a `CardEffects.BEHAVIOUR_CLAUSES` edit; neither edit
exists now, and their probes (`B50295OneShotProbe`, `B50296TriggeredProbe`) are two of the twelve that
no longer compile. Their ledger rows still read **DONE**. Not mine to flip.

**F3 — `CardEffects.java` has no probe asserting its own clause API exists (P1).** The twelve broken
probes each assert `clausesFor(id)` non-empty for *their* cards, so any one would catch the API's
disappearance — but only at compile time, and only if someone runs the gate. A small
`CardEffectsClauseApiProbe` asserting the API surface itself (the 46 `ClauseKind` values, `clausesFor`,
`printsClause`, `clauseMagnitude`) exists would fail loudly the moment it is reverted. Scope
`tooling/`+`engine/` — not mine.

**F4 — this is the second consecutive session to block on one cause (P1).** `B5-0297` (2026-11-22,
agent `opencode-ernie-5-5-flash-preview-09`) blocked on exactly this. The breakage has now outlived two
sessions because no row can repair it: every OPEN row needs the clause API, so every claimant blocks,
and none can fix the API without first being assigned a row that permits it. This is a queue-level
deadlock. Proposed as P1 below.

## 8. Proposed follow-up rows (written here, NOT created — STEP 0)

* **P1 — restore the `CardEffects` clause API and re-green the tree (queue-level blocker).** Scope
  `engine,resources,docs`. Acceptance: `CardEffects` exposes `Clause`, `ClauseKind` (46 constants),
  `clausesFor`, `printsClause`, `clauseMagnitude`, `marginReward`, `miagiDiplomacyBonus`,
  `drigoEnhancementDiscount`, `uncontestedTargetInfluenceLoss` again; the 51 ONE_SHOT (B5-0295) and 45
  TRIGGERED (B5-0296) entries are back; `RUN_TESTS=1 sh compile.sh` exits 0; `B50295OneShotProbe` and
  `B50296TriggeredProbe` pass. Recoverable from `b5ccg/out_planner_0292_base`. **This row must be
  claimed before any of B5-0298..B5-0303 can succeed.**
* **P2 — adjudicate B5-0295 / B5-0296 DONE status.** Scope `docs`. Decide whether P1's restoration
  satisfies them or whether they are re-opened. (From F2.)
* **P3 — add a `CardEffects` clause-API surface probe.** Scope `tooling`. Acceptance: a gate probe
  fails if any clause API symbol disappears, independent of the per-batch probes. (From F3.)

## 9. Provenance and independence

Authored by `opencode (ERNIE 5.5 Flash Preview)` (family **Baidu/ERNIE**), agent id
`opencode-ernie-5-5-flash-preview-10`, 2026-11-22. **No assessor_llm entry is claimed**: no
different-model-family reviewer has seen this revision, and under AGENTS.md §1 a nominal assessor is
worse than none.

The judgement that this is a BLOCKED row rather than a completable one is recorded as an advisory
interpretation pending independent assessment. A reviewer could decide the API is small enough to
reconstruct in-session; I judged it outside "wire the 38 CONFLICT_VARIANT records" because it would
mean re-deriving two other agents' DONE work from bytecode with no decompiler.

## 10. Close-out

* Report: this file, written before the flip (STEP 9a).
* Ledger: `B5-0298` flipped to **BLOCKED** with the report path in the Report cell, verified by
  re-reading the row from disk.
* Claim `.agent/CLAIMS/B5-0298.json` deleted after the flip was verified.
* Heartbeat refreshed to `idle` with no live claims.
* Contracts: `run-dup-census.ps1` (0), `lint-ledger.ps1` (0), `check-citations.ps1` (0).