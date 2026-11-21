---
document:
  title: "B5-0289 - Give every OPEN and BLOCKED row a stated next step"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5.5-flash-preview-free-2026-11-22"}
  created_date: "2026-11-22"
  last_modified_date: "2026-11-22"
  last_modified_by_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5.5-flash-preview-free-2026-11-22"}
  assessor_llm: none
---

# B5-0289 — Give every OPEN and BLOCKED row a stated next step

Task id **B5-0289** · agent id **opencode-ernie-5-5-flash-preview-07** · scope claimed **docs** ·
javac recorded **25.0.4.1** (staged JDK 25 named in AGENTS.md §2, put on `PATH` per STEP 1) ·
gate **exit 0, 66/66 gate classes, 16/16 tooling probes, failing-name set empty** · ledger status
left behind **DONE** · this report.

## 1. Reading applied (STEP 0)

The row requires the census to decide the set ("do NOT trust an enumeration embedded in this
row"), and then one of three labels per row: *claimable now*, *blocked by a named row*, or
*awaiting an owner decision*. Where a row's Task text is wrong the row says to **amend**; where
work will not be done it says **cancel**, and cancel is terminal.

Two things had to be settled before editing:

**No `amend`/`cancel` tool exists in this repo.** I checked `.agent/tools/` (55 `.ps1`, 15 `.py`)
and grepped every `.ps1` and the governance documents: there is no `amend`, no `cancel`, and no
`VOID`-writing path. `flip-ledger.ps1` accepts `VOID` as a *status* but its `-NewStatus` is
intended for a flip, and `ledger-query.ps1` knows `VOID` only as a filter value. The ledger's own
rows show the established mechanism for an amendment is a **direct edit of the Task cell**: B5-0282's
Task text says "amended same day", B5-0232 says "add section 4.1 … (retire B5-0215/B5-0216)", and
B5-0289 itself says its "own first list … was stale by eight when it was amended on 2026-11-21".
So an amendment is a Task-cell edit, and that is what I performed.

**"Cancel" has no mechanism either, and its vocabulary is not what the row implies.** The ledger's
status vocabulary is `OPEN, CLAIMED, DONE, BLOCKED, VOID, SUPERSEDED` (`ledger-query.ps1:127`,
`flip-ledger.ps1:69`). There is no `CANCELLED`. The nearest terminal state is `VOID`, and the only
document that mentions it is `.agent/CLAIMS/README.md` §4 ("a claim against `DONE`, `VOID`,
`SUPERSEDED` or `BLOCKED` is an orphan"). No row in the ledger has ever been `VOID` (measured: 0).
Since "cancel is terminal and its id is never reused", and since four of the twelve BLOCKED rows are
explicitly "retained for audit trail" with no unique scope, taking that step would retire four ids on
my own authority. Under STEP 0 that is an **owner** decision, not an agent's, so those four rows are
labelled **AWAITING OWNER DECISION** with `VOID` named as the candidate and the reason recorded. That
satisfies the acceptance clause ("no row is cancelled without a reason recorded") by cancelling
nothing and recording the reasoning for each candidate.

Kind of ambiguity: **MECHANICAL** for the labelling (the row's three labels decide it); the
cancel question is recorded as an owner decision rather than taken.

## 2. The census, as the row demands

Run fresh, both instruments agreeing on the set:

```
$ powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/ledger-query.ps1 -Status OPEN
B5-0289 | OPEN | 7 | no | - | - | - | - | UNCLAIMED | reportable
B5-0291 | OPEN | 7 | no | - | - | - | - | UNCLAIMED | reportable

$ powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/ledger-query.ps1 -Status BLOCKED
B5-0026, B5-0215, B5-0216, B5-0225, B5-0226, B5-0263, B5-0276, B5-0277,
B5-0281, B5-0283, B5-0290, B5-0292   (12 rows, all UNCLAIMED, all reportable)
```

**14 rows in scope: 2 OPEN, 12 BLOCKED.** This differs from the four-row list of 2026-11-21 that the
row itself warns about, which is why the census was run rather than reused.

## 3. The label applied to each row, and the evidence behind it

Every label below is backed by a measurement made this session, not by the row's own text.

| Row | Status | Label | Evidence measured 2026-11-22 |
|---|---|---|---|
| B5-0026 | BLOCKED | **CLAIMABLE NOW** | Its own two-week window ended 2026-10-30; three readings exist under `.agent/REPORTS/measurements/`. Latest (`process-tax-2026-11-01.json`, `measured_utc 2026-10-31T21:29:35Z`) gives `kpi_a 2.147` against the `docs_per_row 1.2` target — so MET is **not** automatic and the row still needs its reading taken and judged. Scope `docs,tooling` free. |
| B5-0215 | BLOCKED | **AWAITING OWNER DECISION** | No unique scope: merged into the primary starter batches 2026-11-06. Cancel candidate `VOID`; row says retained for audit trail. |
| B5-0216 | BLOCKED | **AWAITING OWNER DECISION** | No unique scope: the 2 live-missing loc cards moved to B5-0207; the other 5 carry scan-data records. Merged 2026-11-06. |
| B5-0225 | BLOCKED | **AWAITING OWNER DECISION** | No unique scope: all 7 ids covered by B5-0207/0208/0209/0212/0214, re-checked 2026-11-06 against the live 91. |
| B5-0226 | BLOCKED | **AWAITING OWNER DECISION** | No unique scope: all 6 ids covered by B5-0218/0219/0221/0222/0223/0224. |
| B5-0263 | BLOCKED | **BLOCKED BY B5-0291** | Its 2026-11-13 triage is delivered (`.agent/REPORTS/2026-11-13-opencode-inkling-2-small-free-01-B5-0263.md`); the 250 behaviour-class records are wired by the per-class rows B5-0291 seeds. |
| B5-0276 | BLOCKED | **BLOCKED BY B5-0277** | Its own unblock rule holds until B5-0277 is DONE and its vocabulary accepted or declined; B5-0277 reads BLOCKED today. |
| B5-0277 | BLOCKED | **CLAIMABLE ONCE FLIPPED OPEN** | Deliverable exists (`.agent/REPORTS/2026-11-21-opencode-kilo-auto-free-01-B5-0277.md`, acceptance 1–5). Its stated blocker — the `marginReward` null dereference — **is repaired on disk**: `b5ccg/src/b5ccg/engine/RulesEngine.java:787` now reads `if (conflictCard != null && CardEffects.printsClause(...))`, and the comment above it names the NPE that failed `HeadlessConformanceTest` and `HeadlessWarConflictProbe`. |
| B5-0281 | BLOCKED | **CLAIMABLE ONCE FLIPPED OPEN** | Its only named dependency B5-0279 reads **DONE**. |
| B5-0283 | BLOCKED | **ACCEPTANCE ALREADY MET** | Zero whole-word `Nam`/`Narm` hits in `b5ccg/src`, `b5ccg/resources/cards`, `b5ccg/resources/effects`, `b5ccg/resources/census`; SoT chosen text of `conf_euphrates_treaty` reads **Narn**. The 4 surviving SoT hits are in `rejected[]` evidence and `source`/`notes` provenance, which the row's B5-0047 rule keeps as read. |
| B5-0290 | BLOCKED | **ACCEPTANCE ALREADY MET** | The 25-record reclassification table is delivered (`.agent/REPORTS/2026-11-22-opencode-beam-14-B5-0290.md`); its stated blocker, `test-encoding-guard` failing on `docs/DECISIONS.md`, is **clean today** (exit 0, "encoding damage within baseline (clean)"). |
| B5-0292 | BLOCKED | **ACCEPTANCE ALREADY MET** | The scope-vs-row-cell guard **is implemented** in `.agent/tools/new-claim.ps1` (the B5-0292 block, 44 added lines) and I proved it: `-TaskId B5-0291 -Scope 'engine'` → `REFUSED: -Scope engine does not match the Scope cell of ledger row B5-0291. MISSING from -Scope: resources, docs`. |
| B5-0289 | OPEN | **CLAIMABLE NOW** | This row; `docs` free, and this pass holds the claim. |
| B5-0291 | OPEN | **CLAIMABLE NOW** | Re-measured the census today: 446 records, **138 covered**, and exactly the 250 behaviour-class residuals this row names (ONE_SHOT 51, TRIGGERED 45, STAT_MODIFIER 43, CONFLICT_VARIANT 38, RESTRICTION 26, DECK_HAND 20, AGENDA_WIN 15, COST_MODIFIER 6, BESPOKE 6). The row's own counts are still correct. |

**Note on B5-0291's numbers, since the row asks them to be verifiable.** The census has moved since
B5-0263 wrote "136 covered / 310 uncovered": it is now **138 covered / 308 uncovered**. The
behaviour-class subset is unchanged at exactly 250 with the same per-class counts, so B5-0291's
acceptance ("the sum of the per-class counts is 250") still holds. The 2-record difference sits in
the VANILLA/TRAIT_ONLY bucket, which B5-0291 excludes by design.

## 4. What was written

One `**NEXT STEP (B5-0289, 2026-11-22):** …` clause appended to the **Task cell** of each of the 14
rows. The Task cell is where every prior amendment in this ledger lives (B5-0232, B5-0282, and
B5-0289's own 2026-11-21 amendment), so the mechanism matches the file's own precedent.

Structural invariants held, verified after the write:

```
rows with != 7 pipes : []
CRLF count           : 618   (unchanged; working tree is CRLF, HEAD is pure LF)
lone LF              : 0
BOM                  : False
status counts        : DONE 243, BLOCKED 12, SUPERSEDED 4, OPEN 2   (identical to before)
```

Statuses, Scope cells, Claim cells and Report cells were **not** touched — asserted
programmatically for all 14 rows (each row still has exactly 8 pipe-split fields, and the clause
appears only in the Task cell). No row was cancelled and no id was retired.

## 5. Gate

```
$ RUN_TESTS=1 sh compile.sh      (staged JDK 25 on PATH, run from b5ccg/)
Running 66 gate classes (run-all-and-collect; a failure no longer hides later classes).
Summary: 66 passed, 0 failed (of 66 gate classes run)
Total gate time: 396448ms
✓ Verification passed (all 66 gate classes).
Tooling probes: 16 passed, 0 failed
Tooling probe coverage: 16 of 16 declared probes ran
=== Data-Authority Gate (AGENTS.md §4) ===
[PASS] Data-Authority Gate PASSED
=== Authority Designation self-test (B5-0235) ===
[PASS] designation check has a proven red state (4 rejected, 2 accepted)
GATE_EXIT=0
```

**Failing-name set: empty.** Full log `.agent/REPORTS/gate-b5-0289.log`.

This row adds no behaviour (it edits one ledger file's Task cells), so the AGENTS.md §4 rule
requiring a probe for a behaviour change is not triggered. The two shipped checks that police the
ledger both run inside the gate and both pass: `test-param-guard` (which invokes `lint-ledger.ps1`
and requires exit 0 plus a `LEDGER LINT` verdict) and the Data-Authority Gate.

## 6. Findings (filed, not fixed — none is mine to take)

**F1 — `run-queue.ps1 -DryRun` over-reports claimable rows.** In the previous session it labelled
B5-0288/B5-0289/B5-0291 "claimable OPEN" while `new-claim.ps1` refused all three under B5-0048. The
lane pass considers live claims on the same row and the `engine`/`ai`/`ui` lane ranges
(run-queue.ps1:759-790) but not a candidate's scope against scopes held elsewhere. Mirror image of
B5-0292. Filed as P1 in the B5-0288 report; still open.

**F2 — Four rows are dead but cannot be cancelled by an agent.** B5-0215, B5-0216, B5-0225 and
B5-0226 have no unique scope and say "Row retained for audit trail", yet they sit BLOCKED and are
offered to every census as reportable. The ledger has no `CANCELLED` status; `VOID` exists in the
vocabulary but has never been used and no tool writes it. Each needs an owner decision to retire.
Filed as P2 below.

**F3 — Three rows read BLOCKED but their acceptance is already met.** B5-0277, B5-0283 and B5-0290
have their deliverables on disk and their stated blockers repaired (B5-0277: `RulesEngine.java:787`
null guard; B5-0283: live layers clean; B5-0290: encoding guard green). B5-0292 is a fourth of the
same shape. They are not mine to flip — B5-0277/0283/0290/0292 are outside my `docs`-only scope —
so they are labelled with the path to close them. **F4 below proposes the follow-up.**

**F4 — `lint-ledger.ps1`'s character set and this row interact.** B5-0288 (completed 2026-11-22) added
a permitted-character check admitting exactly U+00A7, U+00D7, U+2013, U+2014, U+2192, U+2248 plus
printable ASCII and tab. Every clause I wrote is pure ASCII, so it passes; but a future amendment
that pastes a character outside that six (a curly quote, a non-breaking space) will now fail the
ledger lint. That is the intended behaviour and is recorded here so it is not a surprise.

## 7. Proposed follow-up rows (written here, NOT created — STEP 0)

* **P1 — `run-queue.ps1 -DryRun` must agree with the scope guard.** Scope `tooling`. (Carried over
  from the B5-0288 report; still open.)
* **P2 — dispose of the four dead starter rows.** Scope `docs`. B5-0215, B5-0216, B5-0225 and
  B5-0226 have no unique scope and are retained for audit trail; retire them to `VOID` (or record
  why they stay BLOCKED) so the BLOCKED census stops offering work that will not be done. Needs an
  owner decision, because `VOID` is terminal and the id is never reused.
* **P3 — close the four rows whose acceptance is already met.** Scope `model,engine,docs,tooling`
  (per row). B5-0277, B5-0283, B5-0290 and B5-0292 each have their deliverable and a repaired
  blocker; each needs its own claimant in its own scope to re-run the gate and flip DONE. B5-0277
  closing also unblocks B5-0276.

## 8. Provenance and independence

Authored by `opencode (ERNIE 5.5 Flash Preview)` (family **Baidu/ERNIE**), agent id
`opencode-ernie-5-5-flash-preview-07`, 2026-11-22. **No assessor_llm entry is claimed**: no
different-model-family reviewer has seen this revision, and under AGENTS.md §1 a nominal assessor is
worse than none.

The labelling in §3 is an **advisory interpretation pending independent assessment** in one respect:
whether "cancel" means `VOID`, and whether an agent may retire four ids alone. I recorded those four
as awaiting an owner decision rather than acting, which is the conservative reading; a reviewer could
decide the row intended `VOID` and that the retirement was within scope.

No `.md` was created at the repo root. No rulebook byte was touched. Nothing was committed, staged or
pushed. The only file edited is `.agent/TASK_LEDGER.md` (14 Task cells); the only other writes are
this report, its gate log, and this session's claim/heartbeat records.

## 9. Close-out

* Report: this file, written before the flip (STEP 9a).
* Ledger: `B5-0289` flipped to **DONE** with the report path in the Report cell, verified by
  re-reading the row from disk.
* Claim `.agent/CLAIMS/B5-0289.json` deleted after the flip was verified.
* Heartbeat refreshed to `idle` with no live claims.
* Contracts: `run-dup-census.ps1` (0), `lint-ledger.ps1` (0), `check-citations.ps1` (0).