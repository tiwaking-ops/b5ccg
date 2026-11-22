---
document:
  title: "B5-0301 - AGENDA_WIN wiring batch (BLOCKED: shared clause registry empty + census/acceptance contradiction)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5.5-flash-preview-free-2026-11-22"}
  created_date: "2026-11-22"
  last_modified_date: "2026-11-22"
  last_modified_by_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5.5-flash-preview-free-2026-11-22"}
  assessor_llm: none
---

# B5-0301 — AGENDA_WIN wiring batch — BLOCKED

Task id **B5-0301** · agent id **opencode-ernie-5-5-flash-preview-12** · scope claimed **engine,resources,docs** ·
javac recorded **25.0.4.1** (staged JDK 25 named in AGENTS.md §2, put on `PATH` per STEP 1) ·
claim `.agent/CLAIMS/B5-0301.json` (tool-stamped `2026-11-21T23:11:48Z`) ·
gate **exit 1, 57 passed / 12 failed of 69 gate classes** · ledger status left behind **BLOCKED** · this report.

## 1. Outcome

**BLOCKED.** Two independent blockers, either one sufficient. Both are outside this row and both are already
filed; neither is a licence to rewrite shared state.

1. **The gate is red for a cause that is not this row's.** 12 of 69 classes fail, and all 12 are the
   shared `CardEffects` clause-registry outage (B5-0005 contract). Per STEP 8, any failing name outside the
   recorded baseline is red and the row blocks. The baseline recorded in AGENTS.md §4 is the four
   conformance checks (`[AES]`, `[AIJ]`, `[MINES]` ×2); those were repaired under B5-0017, so the recorded
   baseline is now effectively ∅ and **every** one of these 12 names is outside it.
2. **Two of the row's own acceptance clauses are already unsatisfiable in this tree.** The row requires the
   nine covered-class counts to sum to **250** with a named count per class; the live census sums to **277**
   and **0 of the 9 classes match**. The row also requires `census covered=true for all 15 AGENDA_WIN titles`
   — but 11 AGENDA_WIN titles are *already* flagged `covered=true` while the engine registry does not name
   them, so the checker's equality join is red from both directions.

Per STEP 0: one cause, one BLOCKED row, one report. I did not repair the shared registry, did not bulk-edit
the census, and did not mark B5-0302/B5-0303 BLOCKED for the same cause.

## 2. The failing state, measured

```
$ RUN_TESTS=1 sh compile.sh      (staged JDK 25 on PATH, run from b5ccg/)
Running 69 gate classes (run-all-and-collect; a failure no longer hides later classes).
Summary: 57 passed, 12 failed (of 69 gate classes run)
ERROR: 12 gate class(es) failed. Exit non-zero.
GATE_EXIT=1
```

Failing-name set (12):

| # | Gate class |
|---|---|
| 1 | `b5ccg.engine.HeadlessUnimplementedTextTripwire` |
| 2 | `b5ccg.engine.B50217AgendaWinProbe` |
| 3 | `b5ccg.engine.B50218ConflictVariantBatchProbe` |
| 4 | `b5ccg.engine.B50220DeckHandBatchProbe` |
| 5 | `b5ccg.engine.B50221OneShotBatchProbe` |
| 6 | `b5ccg.engine.B50295OneShotProbe` |
| 7 | `b5ccg.engine.B50296TriggeredProbe` |
| 8 | `b5ccg.engine.B50222RestrictionBatchProbe` |
| 9 | `b5ccg.engine.B50223StatModifierBatchProbe` |
| 10 | `b5ccg.engine.B50224TriggeredBatchProbe` |
| 11 | `b5ccg.engine.HeadlessDoneRowBehaviorCheckProbe` |
| 12 | `b5ccg.model.EffectCensusChecker` |

Representative detail, quoted from the gate log:

* `HeadlessUnimplementedTextTripwire` — `UNIMPLEMENTED(Under Pressure) class=ONE_SHOT - census marks it
  covered but the engine registry does not name it` (repeated for a long tail of titles).
* `EffectCensusChecker` — `[B5-0005] covered flags equal the live behaviour-reference title set: FAIL --
  flagged-not-referenced=[A Good Bluff, Accident, Affirmation of Power] referenced-not-flagged=[]`, with
  `covered titles: 102` (the live registry set) against 277 census flags. 24/25 checks pass.
* `B50217AgendaWinProbe` asserts 7 agenda ids
  (`agenda_alliance_of_races`, `agenda_finish_the_war`, `agenda_knowledge_is_power`, `agenda_never_again`,
  `agenda_peace_in_our_time`, `agenda_power_politics`, `agenda_revenge`) and calls `clausesFor`.

Full log retained at `.agent/REPORTS/gate-b5-0301-baseline.log` (`.log` is gitignored, consistent with
prior sessions' baseline captures).

## 3. Root cause: the clause registry is empty, again

Measured on the working tree:

```
CardEffects.java  len=103822
  ClauseKind ................ 12   (the enum and the Clause class are present)
  clausesFor ................ 3
  BEHAVIOUR_CLAUSES ......... 0    (no registry declared)
  clause("<id>", ...) ...... 0    (no registrations)
```

`clausesFor(cardId)` serves three hardcoded special cases (`char_miagi_hidoshi`, `char_drigo`,
`conf_gunboat_diplomacy`) and then falls through to `new Clause(ClauseKind.STAT_MODIFIER, 0, "")` for every
other id. It never consults a registry, because none exists. That single fact is what fails all 12 classes:
the batch probes assert a real clause for their own cards, `HeadlessDoneRowBehaviorCheckProbe` reports 79
unregistered DONE-row card ids, and `EffectCensusChecker`'s equality join cannot close.

This is the same cause filed as F1/F2 in `.agent/REPORTS/2026-11-22-opencode-ernie-5-5-flash-preview-09-B5-0297.md`
and `...-10-B5-0298.md`, and as F2/F3 in
`.agent/REPORTS/2026-11-22-hermes-qwen4-max-free-01-B5-0299.md`. The tree **compiles** now — a partial
clause API was restored mid-session — but the restoration supplies types, not data.

## 4. Blocker two: the census contradicts the row's own acceptance

The row's acceptance is explicit: *"the nine class counts sum to 250 (ONE_SHOT 51, TRIGGERED 45,
STAT_MODIFIER 43, CONFLICT_VARIANT 38, RESTRICTION 26, DECK_HAND 20, AGENDA_WIN 15, COST_MODIFIER 6,
BESPOKE 6)"*. Measured live:

| class | row wants | live `covered=true` | verdict |
|---|---|---|---|
| ONE_SHOT | 51 | 93 | MISMATCH |
| TRIGGERED | 45 | 67 | MISMATCH |
| STAT_MODIFIER | 43 | 63 | MISMATCH |
| CONFLICT_VARIANT | 38 | 21 | MISMATCH |
| RESTRICTION | 26 | 4 | MISMATCH |
| DECK_HAND | 20 | 13 | MISMATCH |
| AGENDA_WIN | 15 | 11 | MISMATCH |
| COST_MODIFIER | 6 | 1 | MISMATCH |
| BESPOKE | 6 | 0 | MISMATCH |
| **total** | **250** | **277** | — |

**0 of 9 classes match.** Against HEAD the census carries 56 `covered=true`; the working tree carries 277 —
**221 flags changed, all false→true, and 0 other fields touched.** The change is undocumented:
`docs/DECISIONS.md` was last written before it and no entry records a bulk flip. A `git log -S250` and
`-S277` over the census return **no commits**, so neither the 250 target nor the 277 state is a recorded,
reviewed baseline — the 250 figure is inherited boilerplate shared verbatim by B5-0299/0300/0301/0302/0303,
not a re-baselined measurement.

Two consequences follow, and both are the owner's to settle:

* I cannot make "the nine class counts sum to 250" true by wiring 15 AGENDA_WIN cards. Doing so moves
  AGENDA_WIN from 11 to 26 and the total from 277 to 292 — further from 250, not closer.
* I cannot make "census `covered=true` for all 15 AGENDA_WIN titles" the *end* state either, because 11 of
  those 15 are **already** `covered=true` while absent from the registry. The checker is red on
  `flagged-not-referenced`, and adding the 15 would leave the other 262 flagged-but-unreferenced ids
  untouched.

Per STEP 0 this is an **INTERPRETIVE** ambiguity (what "the nine class counts" is measuring, and whether
the 277 state or the 250 target governs), not a mechanical one. It is logged here with both candidate
readings and the item is stopped, not decided.

## 5. Why the row is blocked rather than completed another way

* **The gate is red regardless of what I wire.** The 12 failures live in `EffectCensusChecker`, the
  `RulesEngine`-backed probes and the batch probes, none of which reads AGENDA_WIN wiring.
* **Wiring cannot turn any of the 12 green.** They fail on the registry as a whole (277 flags vs an empty
  registry) and on other rows' deliverables (B5-0268/B5-0270 Miagi/Drigo, B5-0295/B5-0296, the
  B5-0217..B5-0224 batches). Adding 15 registrations changes a 221-flag mismatch into a ~206-flag mismatch.
* **The row's own probe does not exist.** `B50301AgendaWinProbe.java` is absent, as are
  `B50302CostModifierProbe.java` and `B50303BespokeProbe.java`. The acceptance requires that probe to pass
  with the change and fail without it; a probe cannot be written to go red-then-green on a tree whose
  shared registry is red for unrelated reasons.
* **The clause data for the 15 is not recoverable from any registry.** None of the 15 ids appears in the
  recovered clause extraction left by an earlier session (`.agent` scratch `clauses.json`, 114 entries /
  80 ids). Wiring them means deriving clauses from printed text — which is the row's task, but it is
  unverifiable while the gate is red, and the row forbids papering over a missing primitive.

## 6. Why I did not repair the registry or the census

* The registry must match **277** census-flagged titles (and the checker's own live set is **102**). The
  only recovered clause data covers **80** ids; **197** covered ids have no recovered source anywhere — no
  commit in the repo's history carries the clause API (HEAD `CardEffects.java` has `ClauseKind=0`,
  `clausesFor=0`), no source snapshot has it, and no decompiler output covers it.
* Restoring it means changing `clausesFor` to consult the registry and making `marginReward`,
  `uncontestedTargetInfluenceLoss` and `miagiDiplomacyBonus` card-driven rather than hardcoded. That is a
  subsystem restoration, already proposed as P1 in the B5-0297 and B5-0298 reports.
* Reverting the 221 census flags is equally not mine: a bulk census change is a data-lane action with its
  own claim and its own DECISIONS entry, and reverting would destroy whatever the flipper intended. The
  flip also covers `VANILLA` and `TRAIT_ONLY` records (`Delenn`, `Drigo`, `Londo Mollari`,
  `Miagi Hidoshi`), which the B5-0005 contract and the seed rows' own rule forbid.

## 7. What I did and did not change

**No source, resource, census, probe or compile-script file was modified.** I claimed the row, wrote a
heartbeat, ran the census, ran the gate, diagnosed, and wrote this report. The only writes are this report,
the gate log, and this session's claim/heartbeat records. `CardEffects.java` (mtime 11:53:55) and
`effect-census.json` (11:15:46) both predate my claim (23:11:48Z / 11:11:48 local).

Nothing was committed, staged or pushed. No rulebook byte was touched. No `.md` was created at the repo
root.

## 8. Findings (filed, not fixed)

**F1 — the census was bulk-flipped, 221 flags, with no DECISIONS entry (P0).** Measured in §4: 56→277
`covered=true`, all false→true, 0 other fields changed, mtime 11:15:46, undocumented. It covers VANILLA and
TRAIT_ONLY records, which the B5-0005 contract forbids. Needs an owner ruling: intended (then why are
VANILLA/TRAIT_ONLY covered, and where is the entry?) or a defect to revert.

**F2 — the nine-class 250 target is stale boilerplate contradicted by the live census (P0).** Identical
text in B5-0299..B5-0303; no commit records 250 or 277 as a reviewed baseline; 0 of 9 classes match. Every
one of those five rows is uncompletable until the target and the census are reconciled. This is the
mechanical reason the batch rows cannot land even after the registry is restored.

**F3 — the shared `CardEffects` clause registry is empty (P0).** 12 gate classes fail on it. Same cause as
B5-0297 F1/F2, B5-0298 F1, B5-0299 F2/F3. Needs one named owner for a restoration row.

**F4 — `clausesFor` does not consult a registry even when one exists (P1).** It serves hardcoded cases plus
a generic `STAT_MODIFIER, 0, ""` fallback, so restoring registrations alone would not fix `printsClause` /
`clauseMagnitude`. Filed because it bounds what "wired" can mean for every future batch row.

**F5 — the queue is deadlocked by a shared scope (P1).** All OPEN batch rows carry the identical scope
`engine,resources,docs`, so the B5-0048 overlap guard admits only one at a time, and each claimant blocks
on the same shared registry. This is why the cause has outlived four sessions.

## 9. Proposed follow-up rows (written here, NOT created — STEP 0)

* **P1 — restore the `CardEffects` clause registry and re-green the tree (queue-level blocker).** Scope
  `engine,resources,docs`. Acceptance: `BEHAVIOUR_CLAUSES` carries a registration for every census
  `covered=true` title; `clausesFor` reads it; `marginReward`, `uncontestedTargetInfluenceLoss` and
  `miagiDiplomacyBonus` are card-driven; `RUN_TESTS=1 sh compile.sh` exits 0. **Must land before
  B5-0301..B5-0303.**
* **P2 — adjudicate the 221-flag census flip and restate the nine-class target (F1, F2).** Scope
  `resources,docs`. Decide intended vs defect; then re-pin the per-class counts to a measured baseline so
  the five batch rows stop carrying a stale 250.
* **P3 — give the OPEN batch rows distinct scopes, or serialize them explicitly (F5).** Scope `docs`.
* **P4 — adjudicate B5-0295 / B5-0296 DONE status.** Scope `docs`. Their clause entries are absent from the
  tree.

## 10. Provenance and independence

Authored by `opencode (ERNIE 5.5 Flash Preview)` (family **Baidu/ERNIE**), agent id
`opencode-ernie-5-5-flash-preview-12`, 2026-11-22. **No assessor_llm entry is claimed**: no
different-model-family reviewer has seen this revision, and under AGENTS.md §1 a nominal assessor is worse
than none.

Two judgements here are **advisory interpretations pending independent assessment**, not settled meaning:
(a) that this row is BLOCKED rather than completable — a reviewer could decide the registry repair is small
enough to absorb, though I measured that it must satisfy 277 flags with 197 ids having no source; and (b)
that the 250 clause is stale boilerplate rather than a live constraint — the text is shared verbatim across
five rows and no commit records it, which is evidence, not proof.

## 11. Close-out

* Report: this file, written before the flip (STEP 9a).
* Ledger: `B5-0301` flipped to **BLOCKED** with the report path in the Report cell, verified by re-reading
  the row from disk.
* Claim `.agent/CLAIMS/B5-0301.json` deleted after the flip was verified.
* Heartbeat refreshed to `idle` with no live claims.
* Contracts: `run-dup-census.ps1` (0), `lint-ledger.ps1` (0), `check-citations.ps1` (0).