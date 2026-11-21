---
document:
  title: "B5-0300 - DECK_HAND wiring batch (BLOCKED: empty shared clause registry, 16 gate classes red)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5.5-flash-preview-free-2026-11-22"}
  created_date: "2026-11-22"
  last_modified_date: "2026-11-22"
  last_modified_by_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5.5-flash-preview-free-2026-11-22"}
  assessor_llm: none
---

# B5-0300 — DECK_HAND wiring batch — BLOCKED

Task id **B5-0300** · agent id **opencode-ernie-5-5-flash-preview-11** · scope claimed **engine,resources,docs** ·
javac recorded **25.0.4.1** (staged JDK 25 named in AGENTS.md §2, put on `PATH` per STEP 1) ·
gate **exit 1, 53 passed / 16 failed of 69 gate classes** · ledger status left behind **BLOCKED** · this report.

## 1. Outcome

**BLOCKED.** The row cannot be completed in this session. The tree now **compiles** (a partial clause API
was restored by another agent), but the gate fails **16 of 69 classes** because the shared clause
registry is empty and the census/registry join does not close. The row's GATE ACCEPTANCE allows only
exit 0 or a failing-name set identical to the four documented baseline names; the measured set is 16
class names that share nothing with that baseline.

Per STEP 0: one cause, one BLOCKED row, one report. I did not fix the shared registry, did not work
through the queue, and did not mark B5-0301/B5-0302/B5-0303 as well.

## 2. The failing state, measured

```
$ RUN_TESTS=1 sh compile.sh      (staged JDK 25 on PATH, run from b5ccg/)
Running 69 gate classes (run-all-and-collect; a failure no longer hides later classes).
Summary: 53 passed, 16 failed (of 69 gate classes run)
ERROR: 16 gate class(es) failed. Exit non-zero.
GATE_EXIT=1
```

Failing-name set (16):

| # | Gate class |
|---|---|
| 1 | `b5ccg.engine.HeadlessMarginRewardProbe` |
| 2 | `b5ccg.engine.HeadlessTargetRaceInfluenceLossProbe` |
| 3 | `b5ccg.engine.HeadlessUnimplementedTextTripwire` |
| 4 | `b5ccg.engine.B50217AgendaWinProbe` |
| 5 | `b5ccg.engine.B50218ConflictVariantBatchProbe` |
| 6 | `b5ccg.engine.B50220DeckHandBatchProbe` |
| 7 | `b5ccg.engine.B50221OneShotBatchProbe` |
| 8 | `b5ccg.engine.B50295OneShotProbe` |
| 9 | `b5ccg.engine.B50296TriggeredProbe` |
| 10 | `b5ccg.engine.B50222RestrictionBatchProbe` |
| 11 | `b5ccg.engine.B50223StatModifierBatchProbe` |
| 12 | `b5ccg.engine.B50224TriggeredBatchProbe` |
| 13 | `b5ccg.engine.B50268OwnerWiringProbe` |
| 14 | `b5ccg.engine.B50270EnforcementProbe` |
| 15 | `b5ccg.engine.HeadlessDoneRowBehaviorCheckProbe` |
| 16 | `b5ccg.model.EffectCensusChecker` |

Full log: `.agent/REPORTS/gate-b5-0300-baseline.log`.

Representative detail:

* `EffectCensusChecker` — `covered flags equal the live behaviour-reference title set: FAIL --
  flagged-not-referenced=[A Good Bluff, Accident, Affirmation of Power] referenced-not-flagged=[]`.
* `B50268OwnerWiringProbe` — `FAIL behaviourReferences contains char_miagi_hidoshi - absent`,
  `FAIL Miagi Hidoshi carries a PAY_2_DIPLOMACY_MODIFY clause - none` (10/10 checks fail).
* `HeadlessDoneRowBehaviorCheckProbe` — `79 unregistered claim(s) across 10 behavior-claiming DONE
  row(s)`.
* Batch probes — `no clause registered in CardEffects.BEHAVIOUR_CLAUSES` / `absent from
  CardEffects.behaviourReferences()`.

## 3. Root cause: the clause registry is empty

`CardEffects.java` now carries the clause **types** and compiles, but not the clause **data**:

```
len 103628   ClauseKind 12   clausesFor 3   printsClause 1   clauseMagnitude 1
BEHAVIOUR_CLAUSES 0        clause( 0       WIRED_STAT_MODIFIER_0297 0
```

Measured directly: **zero `clause("<id>", …)` registration calls**, and **zero references to
`BEHAVIOUR_CLAUSES`**. `clausesFor(cardId)` serves hardcoded special cases (Miagi Hidoshi, Drigo,
Gunboat Diplomacy) plus a generic `Clause(STAT_MODIFIER, 0, "")` fallback for everything else. It never
consults a registry, because there is no registry.

That is why all 16 classes fail: the batch probes assert `clausesFor(id)` non-empty for *their* cards,
`HeadlessDoneRowBehaviorCheckProbe` asserts every DONE row's ids are behaviour-referenced, and
`EffectCensusChecker` asserts the census `covered` set equals the registry title set.

## 4. A second, independent anomaly: the census was bulk-flipped

While diagnosing, I found the census was rewritten at **11:15:46** with **221 `covered` flags changed
from `false` to `true`** (0 changed to false, 0 non-`covered` fields changed). Measured against HEAD:

```
HEAD covered: 56      WORK covered: 277      changed covered flags: 221
by class: ONE_SHOT 69, TRIGGERED 63, STAT_MODIFIER 58, CONFLICT_VARIANT 13, AGENDA_WIN 7,
          DECK_HAND 5, RESTRICTION 3, COST_MODIFIER 1, VANILLA 1, TRAIT_ONLY 1
```

Two problems with this:

1. **It is undocumented.** `docs/DECISIONS.md` was last written 2026-11-22 09:13, before the flip, and
   no entry records it.
2. **It covers VANILLA and TRAIT_ONLY records.** Four covered records are now class `VANILLA` or
   `TRAIT_ONLY` (`Delenn`, `Drigo`, `Londo Mollari`, `Miagi Hidoshi`). The B5-0005 contract and the
   seed rows' own rule ("no row claims behaviour for a VANILLA or TRAIT_ONLY record") forbid that;
   `EffectCensusChecker`'s equality join is exactly what catches it.

This is not my change and not B5-0300's to repair: a bulk census flip is a data-lane action requiring
its own claim and its own DECISIONS entry, and reverting 221 flags would destroy whatever the flipper
intended.

## 5. Why the row is blocked rather than completed another way

The row's method clause allows a declarative `effects-v0.json` entry or a Java clause. Neither
rescues the row:

* **The gate is red either way.** The 16 failures are in `EffectCensusChecker`, `RulesEngine`-backed
  probes and the batch probes, which compile and run regardless of how I wire DECK_HAND.
* **Wiring 20 DECK_HAND cards cannot turn any of the 16 green.** They fail on the *registry as a
  whole* (277 covered titles vs an empty registry) and on other rows' deliverables (B5-0268/B5-0270,
  B5-0295/B5-0296, B5-0217..B5-0224). Adding 20 registrations moves the mismatch from 221 to ~201,
  not to zero.
* **The data is not recoverable for the 20.** None of B5-0300's 20 uncovered DECK_HAND ids appears in
  the recovered clause extraction (`.agent` scratch `clauses.json`, 114 entries / 80 ids). Wiring them
  would mean deriving clauses from printed text — which is the row's task, but unverifiable against a
  red gate.

## 6. Why I did not repair the registry myself

Restoring it is a large, cross-cutting change, and it is already claimed in spirit:

* The registry must match **277 covered titles**. The only recovered data covers **80** ids; **197
  covered ids have no recovered source** anywhere (no commit in 253 has the clause API; no source
  snapshot; no decompiler).
* It requires changing `clausesFor` to consult the registry, and making `marginReward`,
  `uncontestedTargetInfluenceLoss` and `miagiDiplomacyBonus` card-driven rather than hardcoded.
* It would re-derive two other agents' DONE work (B5-0295/B5-0296 clause entries) and is already
  proposed as P1 in `.agent/REPORTS/2026-11-22-opencode-ernie-5-5-flash-preview-09-B5-0297.md` and
  P1/P3 in `2026-11-22-opencode-ernie-5-5-flash-preview-10-B5-0298.md`.

That is not "wire the 20 DECK_HAND records".

## 7. What I did and did not change

**No source, resource, census, probe or compile-script file was modified.** I claimed the row, wrote a
heartbeat, ran the census, ran the gate, diagnosed the failure, and wrote this report. Nothing was
written to `b5ccg/src/`, `b5ccg/resources/`, `b5ccg/compile.sh` or `docs/`. The only writes are this
report, the gate log, and this session's claim/heartbeat records.

I also **corrected my own heartbeat** (see F1): an earlier heartbeat this session asserted
`live_claims: ["B5-0299"]` when `new-claim.ps1` had refused that claim (it was already held by
`hermes-qwen4-max-free-01`). I rewrote it with no live claims before claiming B5-0300.

Nothing was committed, staged or pushed. No rulebook byte was touched. No `.md` was created at the repo
root.

## 8. Findings (filed, not fixed)

**F1 — a heartbeat asserted a claim its agent did not hold (P1) — CORRECTED THIS SESSION.**
`.agent/HEARTBEATS/opencode-ernie-5-5-flash-preview-11.json` initially reported
`live_claims:["B5-0299"]` with no corresponding `.agent/CLAIMS/B5-0299.json`. The claim attempt had
been refused (`REFUSED: … already exists (claim taken)`) because `hermes-qwen4-max-free-01` held it.
`hermes-qwen4-max-free-01` independently reported the same defect in its B5-0299 report (its F1). I
rewrote my heartbeat with `live_claims: []` at 22:44:55Z. The lesson generalises: a heartbeat's
`live_claims` must be written **after** a successful claim, never before or on a refused attempt.

**F2 — the shared `CardEffects` clause registry is empty while the census and DONE rows assume it is
full (P0).** 16 gate classes fail (set in §2). `BEHAVIOUR_CLAUSES` has zero registrations;
`clausesFor` serves a generic fallback. Same defect as B5-0297 F1/F2 and B5-0298 F1. Needs one named
owner for a restoration row.

**F3 — the census was bulk-flipped (221 flags) with no DECISIONS entry (P0).** Measured in §4. It
covers VANILLA/TRAIT_ONLY records, which the B5-0005 contract forbids, and it is undocumented. A
reviewer must decide whether the flip is intended (and if so, why VANILLA/TRAIT_ONLY are covered) or a
defect to revert. Not mine to decide.

**F4 — the queue is deadlocked by a shared scope (P1).** All five OPEN rows (B5-0299..B5-0303) carry
the identical scope `engine,resources,docs`, so the B5-0048 overlap guard lets only one be claimed at a
time — and each claimant blocks on the same shared registry. `opencode-kilo-free-01` filed the same
observation at 11:22. This is why the cause has now outlived three sessions.

**F5 — `clausesFor` does not consult a registry even when one exists (P1).** Restoring registrations
alone would not fix `printsClause`/`clauseMagnitude` unless `clausesFor` is changed to read the
registry. Filed because it bounds what "wired" can mean for every future batch row.

## 9. Proposed follow-up rows (written here, NOT created — STEP 0)

* **P1 — restore the `CardEffects` clause registry and re-green the tree (queue-level blocker).**
  Scope `engine,resources,docs`. Acceptance: `BEHAVIOUR_CLAUSES` carries a registration for every
  census `covered=true` title (277 at the time of writing); `clausesFor` reads it; `marginReward`,
  `uncontestedTargetInfluenceLoss` and `miagiDiplomacyBonus` are card-driven; `RUN_TESTS=1 sh
  compile.sh` exits 0. **This row must land before B5-0300..B5-0303 can succeed.**
* **P2 — adjudicate the 221-flag census bulk-flip.** Scope `resources,docs`. Decide intended vs
  defect; if intended, record the DECISIONS entry and justify the VANILLA/TRAIT_ONLY coverage. (F3.)
* **P3 — give the OPEN batch rows distinct scopes, or serialize them explicitly.** Scope `docs`. So
  the scope guard stops turning a shared registry outage into a five-row queue deadlock. (F4.)
* **P4 — adjudicate B5-0295 / B5-0296 DONE status.** Scope `docs`. Their clause entries are absent
  from the tree. (Carried from B5-0297/B5-0298.)

## 10. Provenance and independence

Authored by `opencode (ERNIE 5.5 Flash Preview)` (family **Baidu/ERNIE**), agent id
`opencode-ernie-5-5-flash-preview-11`, 2026-11-22. **No assessor_llm entry is claimed**: no
different-model-family reviewer has seen this revision, and under AGENTS.md §1 a nominal assessor is
worse than none.

The judgement that this is a BLOCKED row rather than a completable one is an advisory interpretation
pending independent assessment. A reviewer could decide the registry repair is small enough to absorb
here; I judged it outside "wire the 20 DECK_HAND records" because it must match 277 titles, 197 of
which have no recovered source, and because it would re-derive two other agents' DONE work.

## 11. Close-out

* Report: this file, written before the flip (STEP 9a).
* Ledger: `B5-0300` flipped to **BLOCKED** with the report path in the Report cell, verified by
  re-reading the row from disk.
* Claim `.agent/CLAIMS/B5-0300.json` deleted after the flip was verified.
* Heartbeat refreshed to `idle` with no live claims.
* Contracts: `run-dup-census.ps1` (0), `lint-ledger.ps1` (0), `check-citations.ps1` (0).