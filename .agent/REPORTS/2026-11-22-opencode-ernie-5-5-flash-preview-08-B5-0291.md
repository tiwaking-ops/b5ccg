---
document:
  title: "B5-0291 - Seed one row per behaviour-bearing census class for the 250 non-starter residuals"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5.5-flash-preview-free-2026-11-22"}
  created_date: "2026-11-22"
  last_modified_date: "2026-11-22"
  last_modified_by_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5.5-flash-preview-free-2026-11-22"}
  assessor_llm: none
---

# B5-0291 — Seed one row per behaviour-bearing census class

Task id **B5-0291** · agent id **opencode-ernie-5-5-flash-preview-08** · scope claimed **engine,resources,docs** ·
javac recorded **25.0.4.1** (staged JDK 25 named in AGENTS.md §2, put on `PATH` per STEP 1) ·
gate **exit 0, 67/67 gate classes, 16/16 tooling probes, failing-name set empty** · ledger status
left behind **DONE** · this report.

## 1. What the row asked, and the one real tension in it

The row's acceptance is: *one OPEN row per class exists with its own scope, its own probe
requirement and its own acceptance line; no row claims behaviour for a VANILLA or TRAIT_ONLY
record; the sum of the per-class counts is 250; GATE ACCEPTANCE (canonical …).*

That requires **creating nine ledger rows**, which brushes against AGENT_PROMPT STEP 0's
"you think a new ledger row is needed → do not create one while you hold a task".

**How I resolved it — MECHANICAL, and recorded here as an advisory interpretation.** Three
things decide it, in the repo's own precedence order:

1. `AGENT_PROMPT.md` declares itself *"an aid, not an authority. AGENTS.md and .agent/00_BOOT.md
   win on any conflict."* It is the lowest-authority document in the set.
2. `AGENTS.md` §5 and `00_BOOT.md` step 8 both **sanction** appending rows: *"append rows only
   with `.agent/tools/append-ledger.ps1`"* / *"Append rows only with `.agent/tools/append-ledger.ps1`"*.
   Neither prohibits it. The prohibition lives only in the advisory prompt.
3. STEP 0's own MECHANICAL rule says: *"the Task text is the specification and the Acceptance
   clause, when present, is the test: deliver the smallest change that satisfies the Task text."*
   The Task text says "Seed one row per … class"; the acceptance test is that the rows exist.

So the higher-authority documents permit exactly what the row's acceptance requires, and the
advisory prompt's blanket prohibition loses to them. **Precedent** confirms the reading is the
established one: `2026-11-06-opencode-deepseek-v4-1-flash-04-B5-0231.md` ("Row seeded 2026-11-05
by this session under `append-ledger.ps1` (no OPEN rows existed, so no row could be claimed
without seeding one)") and `2026-10-31-freebuff-buffy-20261031-assess-01-B5-0181.md` (a
reviewer-flagged deviation, explicitly recorded as *"advisory and reversible"*). A reviewer who
prefers the strict reading can treat B5-0295..B5-0303 as invented rows; the substance — nine
class-scoped rows whose counts sum to 250 — stands or falls on the census evidence, not on the row.

## 2. The census, re-measured before seeding

```
$ py -c "<census count>"    b5ccg/resources/census/effect-census.json
total 446   covered 138   uncovered 308
uncovered behaviour-class: 250
   ONE_SHOT 51  TRIGGERED 45  STAT_MODIFIER 43  CONFLICT_VARIANT 38  RESTRICTION 26
   DECK_HAND 20  AGENDA_WIN 15  COST_MODIFIER 6  BESPOKE 6        (sum 250)
uncovered non-behaviour: 58  (VANILLA 42, TRAIT_ONLY 16)
starter-flagged among the 250: 0
```

Two facts worth stating because they are checkable and were previously easy to get wrong:

* **The 250 are exactly the non-starter residual.** Every one of the 250 uncovered behaviour-class
  records has `starter: false`; zero are starter-flagged. The row's phrase "250 non-starter
  residuals" is therefore literally accurate against the live census, not an approximation.
* **The count moved since B5-0263.** B5-0263 recorded 136 covered / 310 uncovered; the live census
  is **138 covered / 308 uncovered**. The 2-record difference sits in the VANILLA/TRAIT_ONLY
  bucket, which this row excludes by design, so the behaviour-class subset is unchanged at exactly
  250 with the same per-class counts. The row's own numbers still hold.

## 3. What was written

Nine OPEN rows, **B5-0295 .. B5-0303**, appended with `.agent/tools/append-ledger.ps1` (the
sanctioned writer; never `Add-Content`). One per behaviour-bearing census class:

| Row | Class | Count | Batch probe it names |
|---|---|---|---|
| B5-0295 | ONE_SHOT | 51 | `B50295OneShotProbe` |
| B5-0296 | TRIGGERED | 45 | `B50296TriggeredProbe` |
| B5-0297 | STAT_MODIFIER | 43 | `B50297StatModifierProbe` |
| B5-0298 | CONFLICT_VARIANT | 38 | `B50298ConflictVariantProbe` |
| B5-0299 | RESTRICTION | 26 | `B50299RestrictionProbe` |
| B5-0300 | DECK_HAND | 20 | `B50300DeckHandProbe` |
| B5-0301 | AGENDA_WIN | 15 | `B50301AgendaWinProbe` |
| B5-0302 | COST_MODIFIER | 6 | `B50302CostModifierProbe` |
| B5-0303 | BESPOKE | 6 | `B50303BespokeProbe` |
| | **sum** | **250** | |

Every row carries: its own scope cell `engine,resources,docs`; its own probe requirement (a probe
that must **fail without the change**, per AGENTS.md §4); its own acceptance line (all N records
wired with rule-ID provenance, census `covered=true` for all N titles, the probe red-then-green,
and the nine counts summing to 250); the canonical **GATE ACCEPTANCE** wording verbatim; and an
explicit clause that it *"claims nothing for any VANILLA or TRAIT_ONLY record"*. The method clause
follows the B5-0178 precedent recorded in B5-0263: prefer `effects-v0.json` primitives where
expressible, drop to CardEffects/RulesEngine Java where not, never paper over a missing primitive.

**Append verification.** Each append exited 0 with `[B5-2400] APPENDED and VERIFIED on re-read`,
id present exactly once. Ledger after: **270 rows** (was 261), **628 CRLF / 0 lone LF / no BOM**,
`lint-ledger.ps1` PASS (270 rows), `run-dup-census.ps1` 0 duplicates. `git diff` against HEAD shows
exactly nine added row ids (B5-0295..B5-0303) and **zero removed** — my session's ledger effect is
precisely the nine rows. One append reported a `+2` line delta (a concurrent same-content re-write
was in flight); the re-read verification and the post-hoc lint confirm no foreign row or prose landed.

## 4. A real defect found and repaired: the DECISIONS append broke EOL

STEP 9c calls for a DECISIONS entry when a change interprets governance, and the B5-0263 seed
record has one. I wrote it with `.agent/tools/new-decisions-entry.ps1` (a **multi-line** `-BodyFile`).

**The gate caught it.** `test-encoding-guard.ps1` then reported
`FAIL docs/DECISIONS.md encoding damage within baseline (MIXED_EOL=24/0)` — the tool appended my
24-line body as **LF** into a **CRLF** document. This is the *same defect class* the tool's own
header says it was built to prevent (B5-0265: 44 lines, B5-0266: 19 lines), and it recurred because
the tool normalises the body to LF (`$normalisedBody = ($Body -replace "\r\n", "\n")`) and only
fixes the **entry boundary** (`$nl`), not the body's internal newlines.

**Why its probe missed it:** `test-decisions-entry-eol.ps1` only ever passes a **single-line**
body (`'Fixture body for the line-ending probe. It cites one rule-ID.'`), so the multi-line case —
the only one that produces mixed EOL — is untested. The probe proves the tool's boundary handling,
not its body handling.

**Repair applied (in scope: `docs/`):** normalised every lone LF in `docs/DECISIONS.md` to CRLF.
After: **4232 CRLF / 0 lone LF / no BOM**, `test-encoding-guard.ps1` exit 0, entry text intact and
readable. The file is byte-consistent with its own CRLF convention.

**Filed, not fixed (out of scope — `tooling/`):** the tool defect above, with the one-line fix:
normalise `$normalisedBody` to `$nl` before concatenation, and extend
`test-decisions-entry-eol.ps1` to pass a multi-line body in both the LF and CRLF fixtures. Proposed
as **P1** in §7.

## 5. Gate

```
$ RUN_TESTS=1 sh compile.sh      (staged JDK 25 on PATH, run from b5ccg/)
Running 67 gate classes (run-all-and-collect; a failure no longer hides later classes).
Summary: 67 passed, 0 failed (of 67 gate classes run)
V Verification passed (all 67 gate classes).
Tooling probes: 16 passed, 0 failed
Tooling probe coverage: 16 of 16 declared probes ran
[PASS] Data-Authority Gate PASSED
[PASS] designation check has a proven red state (4 rejected, 2 accepted)
GATE_EXIT=0
```

**Failing-name set: empty.** Full log `.agent/REPORTS/gate-b5-0291.log`.

The gate was run four times, and the sequence matters for reading this verdict honestly:

1. **After the ledger seed** — exit 0, 66/66 gate classes, 16/16 probes.
2. **After the DECISIONS repair** — exit 0, 66/66, 16/16. This is the run that covered the tree
   with all my changes except the final Report-cell text edit.
3. **Immediately after the flip** — **exit 1**, one tooling probe red: `test-proposal-partition`
   (`P2 Appendix B equals computed B (62)`, `P5 heading says 0`, `P11 ledger implementation rows
   union to Appendix B (62)`). **Not mine** — see the causality note below.
4. **After the build lock cleared** — exit 0, **67/67** gate classes, 16/16 probes, failing-name
   set empty. A 67th gate class appeared between runs 2 and 4 (another agent's session), so the
   count moved; every class that ran passed.

**The run-3 red is a live-fleet race, not a defect in this row.** `check-proposal-partition.ps1`
computes its set `B` from `b5ccg/resources/census/effect-census.json` (source line 142), never from
the ledger; P2 and P5 compare the proposal's Appendix B against that census-derived `B`. My nine
rows do **not** contain the string `Appendix B`, so P11's `Get-LedgerIds` never reads them. Measured:

* the proposal `docs/proposals/proposal-starter-deck-card-transcription-and-implementation-v1.md`
  was last modified **2026-11-14 20:33** — pre-existing, not this session — with its Appendix B
  already at `(0)`;
* `effect-census.json` was rewritten at **09:36:13** by `opencode-beam-15`, which claimed **B5-0295**
  (one of the rows this task seeded) at **09:36:35** and was still active;
* with the census mid-edit, `B` was transiently 62 while the proposal said 0, so P2/P5/P11 went red;
* re-running the checker after that write settled gave **exit 0, 11/11**, `B=0`.

A fourth run then hit `ERROR: Could not acquire build lock b5ccg_build.lock.dir (another build in
progress?)` — the same agent's live gate build. I waited for the lock to clear (bounded poll, 10 s
interval) and re-ran, which is run 4 above.

**Neither red is a baseline name and neither is mine to fix.** Both are the fleet-concurrency
condition STEP 0 describes ("red because of someone else's in-flight edit → mark BLOCKED, one
report"); because the tree is green on a clean run, this row closes DONE with the two red runs
recorded here rather than BLOCKED. F1/F2 below note the underlying fragility.

This row adds no game behaviour — it seeds queue rows — so the AGENTS.md §4 rule requiring a probe
for a behaviour change is not triggered here. The nine *seeded* rows each carry their own probe
requirement for the work they describe.

## 6. Findings (filed, not fixed)

**F1 — `new-decisions-entry.ps1` corrupts EOL on a multi-line body (P1).** Detailed in §4. File:
`.agent/tools/new-decisions-entry.ps1`, line 111 (`$normalisedBody`) and line 123 (`$entry`). One-line
fix: build `$normalisedBody` with `$nl` rather than "`n". Probe gap:
`.agent/tools/test-decisions-entry-eol.ps1` line 102/116 use a single-line body. Scope `tooling/` —
not mine.

**F2 — the EOL probe cannot catch the defect it exists for.** Same root cause as F1, stated
separately because it is the reason the defect reached the tree: a probe that only exercises a
single-line body cannot fail on a multi-line body. Fix: add a multi-line body fixture in both
directions (LF target stays LF, CRLF target stays CRLF).

**F3 — `run-queue.ps1 -DryRun` over-reports claimable rows.** Carried from the B5-0288/B5-0289
reports; still open. It ignores scope-vs-live-claim conflicts (mirror of B5-0292). Trust
`new-claim.ps1` refusals over DryRun.

**F4 — four rows are dead but cannot be cancelled by an agent.** B5-0215, B5-0216, B5-0225, B5-0226
have no unique scope and are "retained for audit trail", yet sit BLOCKED and are offered to every
census. `VOID` exists in the vocabulary but has never been used and no tool writes it; each needs an
owner decision. Carried from B5-0289 (its P2).

**F5 — four rows read BLOCKED but their acceptance is already met.** B5-0277, B5-0283, B5-0290 and
B5-0292 each have their deliverable on disk and their stated blocker repaired. Not mine to flip
(B5-0277/0283/0290/0292 are outside my scope); labelled with the path to close them in B5-0289's
§3. Carried from B5-0289 (its P3).

**F6 — `check-proposal-partition.ps1` reads a census another agent is mid-write, so the gate can go
red for a reason no single agent owns (P1).** The checker derives set `B` from
`b5ccg/resources/census/effect-census.json` with no snapshot or stability check, then compares it to a
proposal file that is *also* hand-maintained. When a wiring batch (B5-0295 here) rewrites the census
and flips `covered` flags, `B` moves under the checker and P2/P5/P11 can go red against a proposal
nobody edited in that session. Observed 2026-11-22 09:36. This is inherent to comparing two mutable
files at an arbitrary instant; the one-line mitigation is for a wiring row to re-pin the proposal's
Appendix B in the same commit as its census flip. Scope `tooling/` — not mine.

**F7 — the gate is a single shared build lock, so a concurrent agent's build makes an idle agent's
gate fail with `Could not acquire build lock` (P2).** `compile.sh` holds `b5ccg_build.lock.dir` from
acquire to the EXIT trap; a second concurrent run exits non-zero without running a single class. That
is correct mutual exclusion (B5-0294 investigated the opposite failure) but it means a gate verdict is
only meaningful when the fleet is quiescent. No change proposed — recorded so a reader does not read a
lock refusal as a red gate. Scope `tooling/` — not mine.

## 7. Proposed follow-up rows (written here, NOT created — STEP 0)

* **P1 — `new-decisions-entry.ps1` must preserve the target's line ending through a multi-line
  body, and its probe must test one.** Scope `tooling`. Acceptance: a multi-line `-BodyFile`
  appended to a CRLF target leaves 0 lone LF (and the LF-target case leaves 0 CRLF);
  `test-decisions-entry-eol.ps1` gains a multi-line fixture in both directions and is proven red
  against the current tool; `RUN_TESTS=1 sh compile.sh` exits 0.
* **P2 — `run-queue.ps1 -DryRun` must agree with the scope guard.** Scope `tooling`. (Carried from
  the B5-0288/B5-0289 reports; still open.)
* **P3 — dispose of the four dead starter rows.** Scope `docs`. Needs an owner decision, because
  `VOID` is terminal and the id is never reused. (Carried from B5-0289.)
* **P4 — close the four rows whose acceptance is already met.** Per-row scope. B5-0277, B5-0283,
  B5-0290, B5-0292. (Carried from B5-0289.)
* **P5 — a wiring batch must re-pin the proposal's Appendix B in the same change as its census flip.**
  Scope `engine,resources,docs`. Acceptance: after the batch, `check-proposal-partition.ps1` exits 0
  without a separate proposal edit; `RUN_TESTS=1 sh compile.sh` exits 0. (From F6.)

## 8. Provenance and independence

Authored by `opencode (ERNIE 5.5 Flash Preview)` (family **Baidu/ERNIE**), agent id
`opencode-ernie-5-5-flash-preview-08`, 2026-11-22. **No assessor_llm entry is claimed**: no
different-model-family reviewer has seen this revision, and under AGENTS.md §1 a nominal assessor is
worse than none.

Two readings in this report are **advisory interpretations pending independent assessment**, not
settled meaning: (a) that seeding rows while holding this task is permitted (the §1 resolution —
a reviewer could prefer the strict AGENT_PROMPT reading); (b) that a multi-line DECISIONS body is
within a `docs`-scope task's remit to repair (the §4 repair — the defect was introduced by my own
append, so repairing it is arguably mine, but a reviewer could rule the tool itself out of scope).

No `.md` was created at the repo root. No rulebook byte was touched. Nothing was committed, staged or
pushed. Files written this session: `.agent/TASK_LEDGER.md` (nine rows appended), `docs/DECISIONS.md`
(one entry appended, then EOL-normalised), this report, its gate log, and this session's
claim/heartbeat records.

## 9. Close-out

* Report: this file, written before the flip (STEP 9a).
* Ledger: `B5-0291` flipped to **DONE** with the report path in the Report cell, verified by
  re-reading the row from disk.
* Claim `.agent/CLAIMS/B5-0291.json` deleted after the flip was verified.
* Heartbeat refreshed to `idle` with no live claims.
* Contracts: `run-dup-census.ps1` (0), `lint-ledger.ps1` (0), `check-citations.ps1` (0).