---
document:
  title: "B5-0288 - Repair the character corruption in .agent/TASK_LEDGER.md and give lint-ledger.ps1 a measured permitted-character set"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5.5-flash-preview-free-2026-11-22"}
  created_date: "2026-11-22"
  last_modified_date: "2026-11-22"
  last_modified_by_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5.5-flash-preview-free-2026-11-22"}
  assessor_llm: none
---

# B5-0288 — Repair the ledger's character corruption and give the lint a permitted-character set

Task id **B5-0288** · agent id **opencode-ernie-5-5-flash-preview-06** · scope claimed
**docs, tooling** · javac recorded **25.0.4.1** (staged JDK 25 named in AGENTS.md §2, put on
`PATH` per STEP 1) · gate **exit 0, 66/66 gate classes, 16/16 tooling probes, failing-name set
empty** · ledger status left behind **DONE** · this report.

## 1. Reading applied (STEP 0)

The row names three corrupted lines and says "these three lines differ between HEAD and the
working tree". **Measurement contradicts that premise: five lines differ.** I repaired all five,
on the reading that the row's *deliverable* is "repair the character corruption" and that the
enumerated line numbers are an undercount of one corruption event, not a limit on it. The row
itself instructs "cite by content" because line numbers do not align between the two files, and
every one of the five is the same single substitution class (U+00D7 → U+2014, and in two lines
U+2248 → U+00D7 as well). Repairing three would have left two corrupted lines behind.

Kind of ambiguity: **MECHANICAL**. The rule that decides it is the row's own text ("repair the
character corruption", plus "cite by content"), and the acceptance clause is satisfied by the
superset. Alternative rejected: repair exactly the three named lines and file the other two as a
follow-up — rejected because it leaves the file in a state the row exists to remove, and because
the row gives no instruction to preserve any corrupted line.

## 2. What was corrupted, and what it is now

Byte-level comparison of `git show HEAD:.agent/TASK_LEDGER.md` against the working tree, decoded
UTF-8, per code point:

| HEAD line | Work line | Before (working tree) | After (restored to HEAD) |
|---|---|---|---|
| 175 | 175 | `(12—2)` — U+00D7 → U+2014 | `(12×2)` — B5-0137 |
| **177** | **177** | `titles — 2 printings` — U+00D7 → U+2014 | `titles × 2 printings` — **B5-0139** |
| 180 | 180 | `38 intrigue titles — 2 = 76` — U+00D7 → U+2014 | `× 2 = 76` — B5-0142 |
| 538 | 576 | `(×240— TTL)` — U+2248 → U+00D7, U+00D7 → U+2014 | `(≈240× TTL)` — B5-0150 reap note |
| **550** | **588** | `(×60— TTL)` — U+2248 → U+00D7, U+00D7 → U+2014 | `(≈60× TTL)` — **B5-0167 reap note** |

Bold rows are the two the row text does not name. The row's third citation, "line 563", matches
neither file (HEAD line 563 is the B5-0073 placeholder paragraph; working line 563 is inside the
B5-0173 reaping note) — the content it quotes, "Claim age approx-sign 240 times-sign TTL", is
HEAD line 538 / working line 576.

**Verification that the repair is exactly the five lines and nothing else.** Reversing the five
substitutions on the repaired file reproduces the pre-edit bytes exactly:

```
reconstructed pre-edit bytes: 265325
reconstructed pre-edit sha256: 4f7dd6b2e3b0a89f9a0a63b55d372f686a0070655bf9d2cd8f147492400cdec1
expected   pre-edit sha256: 4f7dd6b2e3b0a89f9a0a63b55d372f686a0070655bf9d2cd8f147492400cdec1
MATCH: True
```

And all five now compare equal to their HEAD counterparts:

```
HEAD 175 == WORK 175 : True
HEAD 177 == WORK 177 : True
HEAD 180 == WORK 180 : True
HEAD 538 == WORK 576 : True
HEAD 550 == WORK 588 : True
```

A `difflib` op-code pass over the whole file reports **zero** remaining single-line
replacements, so no other line differs from HEAD by a character substitution.

## 3. The permitted set, MEASURED from the repaired ledger

As the row requires, the set was enumerated from the repaired file rather than copied from the
row's list. Every distinct code point above 0x7E in the repaired `.agent/TASK_LEDGER.md`:

| Code point | Name | Count in repaired file |
|---|---|---|
| U+00A7 | SECTION SIGN | 6 |
| U+00D7 | MULTIPLICATION SIGN | 5 |
| U+2013 | EN DASH | 1 |
| U+2014 | EM DASH | 49 |
| U+2192 | RIGHTWARDS ARROW | 34 |
| U+2248 | ALMOST EQUAL TO | 2 |

Exactly six, matching the row's stated enumeration. They are written into
`.agent/tools/lint-ledger.ps1` as the named constant `$PermittedNonAscii`, together with printable
ASCII 0x20–0x7E and tab (0x09) which are always admitted.

**The order of operations is load-bearing, and this is worth recording.** Measured on the
*corrupted* tree, before repair, the enumeration yields only **five** of the six:

| File | Distinct code points above 0x7E |
|---|---|
| HEAD (the repair target) | U+00A7, U+00D7, U+2013, U+2014, U+2192, **U+2248** |
| Working tree (corrupted) | U+00A7, U+00D7, U+2013, U+2014, U+2192 — **U+2248 absent** |

The two U+2248 (≈) characters are exactly what the corruption destroyed. An agent that measured
the set before repairing would have written a five-element constant, and the repaired ledger —
which restores both ≈ — would then **fail its own lint**. The row's phrasing ("MEASURE the set
from the repaired ledger") is therefore not stylistic; reversing the two steps produces a lint
that rejects the file it is meant to bless.

## 4. The lint extension

`.agent/tools/lint-ledger.ps1` gained:

* `$PermittedNonAscii` — the six measured code points, as a named constant with the measuring
  command and date recorded in the comment above it.
* `Get-UnpermittedCharacters` — returns the offending code points in one line, or `$null`. It is
  applied **per line, after the `` `r?`n `` split**, never to the raw file text. This matters: the
  working-tree ledger is CRLF throughout, so a raw-text scan would flag U+000D on every one of
  618 lines.
* A call at the top of the existing per-line loop, **before** the table tests. Those tests
  `continue`, so a check placed after them would never see a prose line — and the corruption this
  replaces was in prose (the reaping notes), not in a table row.

**Deliberate consequence, stated plainly because it looks like a gap.** Both U+00D7 and U+2014 are
permitted, so this check does **not** catch the em-dash-for-times-sign substitution itself. That
is required by the row ("NOT on a fixture that only reproduces the D6 em-dash-for-times-sign
substitution, because both of those characters are legitimately permitted"), and it is the correct
design: the lint enforces the *vocabulary*, not the semantics of which member of it a line uses.
A lint that rejected U+2014 would reject 49 legitimate lines.

## 5. Red-then-green evidence (AGENTS.md §4)

### 5.1 The four required cases

| Case | Fixture | Expected | Measured |
|---|---|---|---|
| C2 | U+251C injected | reject, non-zero | **exit 1**, finding `unpermitted character(s) U+251C at line 175` |
| C3 | C1 control U+0085 injected | reject, non-zero | **exit 1**, finding `unpermitted character(s) U+0085 at line 175` |
| C4 | only the D6 substitution (`12×2` → `12—2`) | accept, zero | **exit 0**, `LEDGER LINT PASS (261 rows in table)` |
| — | the repaired live ledger | accept, zero | **exit 0**, `LEDGER LINT PASS (261 rows in table)` |

### 5.2 Proof the red state is caused by this change

The pre-fix `lint-ledger.ps1` (from `HEAD`, 4,108 bytes) was run against the identical fixtures:

```
BEFORE (HEAD lint-ledger.ps1, no character check):
  U+251C    exit=0  === LEDGER LINT PASS (261 rows in table) ===
  U+0085    exit=0  === LEDGER LINT PASS (261 rows in table) ===
  D6 subst  exit=0  === LEDGER LINT PASS (261 rows in table) ===
  live      exit=0  === LEDGER LINT PASS (261 rows in table) ===
```

The old lint passes all three fixtures. The new lint rejects the two genuinely out-of-vocabulary
characters and still accepts the D6 substitution. The difference is the change, not the fixtures.

### 5.3 The shipped probe, and its own red state

`.agent/tools/test-ledger-charset.ps1` (new, wired into the gate) builds synthetic ledger fixtures
in the shipped shape — 6 columns / 7 pipes, header opens the table, separator row, ascending ids —
and asserts seven checks:

```
PASS  C1 a clean fixture carrying all six characters and a tab is accepted
PASS  C2 a fixture carrying U+251C is rejected
PASS  C2 the U+251C finding names the code point
PASS  C3 a fixture carrying a C1 control (U+0085) is rejected
PASS  C3 the C1 finding names the code point
PASS  C4 the D6 em-dash-for-times-sign substitution is NOT rejected
PASS  C5 the live .agent/TASK_LEDGER.md passes the permitted-character check
RESULT: PASS (7 checks, 0 failure(s))
```

C1 and C4 together make the probe non-vacuous: a checker that rejected every non-ASCII character
would pass C2/C3 and fail C1/C4, and one that rejected nothing would pass C1/C4 and fail C2/C3.
Only a checker admitting exactly the measured six passes all four.

Swapping the pre-fix lint back in and re-running:

```
FAIL  C2 a fixture carrying U+251C is rejected - exit=0
FAIL  C2 the U+251C finding names the code point
FAIL  C3 a fixture carrying a C1 control (U+0085) is rejected - exit=0
FAIL  C3 the C1 finding names the code point
PASS  C1 ... PASS  C4 ... PASS  C5 ...
RESULT: FAIL (7 checks, 4 failure(s))
RED-STATE exit=1
```

**exit 1 without the change, exit 0 with it.** The probe was then restored and re-run (7/7, exit
0), and `lint-ledger.ps1` verified byte-identical to its post-edit state
(7,231 bytes, sha256 `0a68741e…`, `B5-0288` marker present).

### 5.4 Gate

`TOOL_PROBES` gained `test-ledger-charset.ps1` and `TOOL_PROBE_EXPECTED` went 15 → 16, in one edit
as B5-0244 requires. `check-probe-set.ps1` → `PASS: 16 probes declared, all present, equal to the
expected 16`. `test-probe-completeness.ps1` → 8/8 PASS (G, R1–R4, S1–S3).

```
$ RUN_TESTS=1 sh compile.sh      (staged JDK 25 on PATH)
Running 66 gate classes (run-all-and-collect; a failure no longer hides later classes).
Summary: 66 passed, 0 failed (of 66 gate classes run)
Total gate time: 406059ms
✓ Verification passed (all 66 gate classes).
0      3666ms   PASS       test-ledger-charset
Tooling probes: 16 passed, 0 failed
Tooling probe coverage: 16 of 16 declared probes ran
=== Data-Authority Gate (AGENTS.md §4) ===
[PASS] Data-Authority Gate PASSED
=== Authority Designation self-test (B5-0235) ===
[PASS] designation check has a proven red state (4 rejected, 2 accepted)
GATE_EXIT=0
```

**Failing-name set: empty.** No baseline comparison needed. Full log:
`.agent/REPORTS/gate-b5-0288.log`.

## 6. Other acceptance clauses

* **`append-ledger.ps1` still exits 0 on a probe row.** `-SelfTest` → `SELF-TEST GREEN: 6/6`,
  exit 0 (T1 clean append lands and is verified on re-read; T2 detects a lost append and retries;
  T3 negative control; T4 refuses a malformed row; T5 refuses a duplicate id; T6 the clobber
  injector refuses the real ledger). `test-param-guard.ps1` → PASS, 5 tools, exit 0 — so the new
  lint still rejects an unknown parameter and still runs on its documented (empty) argument list.

## 7. Findings (filed, not fixed — none is mine to take)

**F1 — `lint-ledger.ps1` was blind to this corruption class, and so was the encoding guard.**
Measured on the corrupted ledger before repair: `test-encoding-guard.ps1` exited **0** (7 checks,
PASS) and `.agent/ENCODING_BASELINE.txt` carries no file/class entries at all, so every class
defaults to 0 tolerated. The em-dash-for-times substitution is valid UTF-8 with no mojibake
signature and no U+FFFD, so neither tool can see it. That is the hole this row fills, and it is
why the fix had to be a closed vocabulary rather than another encoding pattern.

**F2 — B5-0288's own scope is understated (5 lines, not 3).** Detailed in §2. Whoever audits this
row's acceptance should count five. Proposed as P2 below so the row text is corrected before it is
re-read as a precedent.

**F3 — The working-tree ledger is CRLF throughout; HEAD is pure LF, and the working tree has no
trailing newline.** Measured: HEAD 208,396 bytes, 0 CRLF, 575 LF, ends with a newline; working
tree 265,261 bytes, 618 CRLF, 0 lone LF, no trailing newline. This is pre-existing and outside
B5-0288's scope. It is recorded because it dictates that the permitted-character check must run
per line after the split (§4) — a raw-text scan would report 618 false positives. `git config
core.autocrlf` is `true` and `.gitattributes` pins only the rulebook, so the ledger is checked out
CRLF by design on this host; the committed blob is LF. The lint is correct either way because it
splits on `` `r?`n ``.

**F4 — `run-queue.ps1 -DryRun` offers rows the scope guard refuses.** Measured this session:
DryRun labelled B5-0288, B5-0289 and B5-0291 "claimable OPEN" while `new-claim.ps1` refused all
three under B5-0048, because the live B5-0287 claim held `tooling` and `docs`. The DryRun lane
pass considers live claims on the same row and the shared-code lane ranges
(`engine`/`ai`/`ui`, run-queue.ps1:759-790); `docs` and `tooling` are in neither, so a live `docs`
claim suppresses nothing in the preview. The claimant tool is right and the planner's preview is
optimistic. This is the mirror image of B5-0292 (the opposite hole, in `new-claim.ps1`).
**Proposed as P1 below.**

**F5 — the B5-0287 claim was released mid-session, which changed this session's outcome.** My
first census found B5-0288/B5-0289/B5-0291 all refused (`docs` held live by
`opencode-hy4-preview-free-10`, claim age 25.5 min of a 30 min TTL, holder heartbeat `active` 15
min old). I wrote a `no-claimable-row` report on that reading. At 18:51Z the holder released the
claim and flipped B5-0287 to DONE (its heartbeat: "CLOSED: B5-0287 DONE … gate green exit 0 66/66,
tooling 15/0"). I re-censused, found the rows free, deleted the now-false no-row report, and
claimed B5-0288. Recorded because a stale report left on disk would have told the next session the
queue was blocked when it was not, and because the correction is the honest record of what
happened.

## 8. Proposed follow-up rows (written here, NOT created — STEP 0)

* **P1 — make `run-queue.ps1 -DryRun` agree with the scope guard.** Scope `tooling`. Join each
  candidate row's **Scope cell** against the scopes held by every live claim (the B5-0048 rule
  `new-claim.ps1` already enforces) and report a row whose scope is partly held as `scope-held`
  rather than `claimable`. Acceptance: with one live `docs` claim, DryRun reports B5-0288 /
  B5-0289 / B5-0291 as scope-held; with no live claim it reports them claimable; a probe fails
  without the change. Related: B5-0292.
* **P2 — amend B5-0288's scope to five lines.** Scope `docs`. The row names lines 175, 180 and
  563; the corruption is at 175, 177, 180, 538 and 550 (HEAD numbering). Amend before the row is
  read as a precedent, so the next corruption repair does not inherit an undercount.

## 9. Provenance and independence

Authored by `opencode (ERNIE 5.5 Flash Preview)` (family **Baidu/ERNIE**), agent id
`opencode-ernie-5-5-flash-preview-06`, 2026-11-22. **No assessor_llm entry is claimed**: no
different-model-family reviewer has seen this revision, and under AGENTS.md §1 a nominal assessor
is worse than none. It is therefore an author-written, not-independently-assessed revision.

The readings applied in §1 are MECHANICAL readings of the row's own text, and the alternative is
named there. The decision to repair five lines rather than three is an **advisory interpretation**
pending independent assessment: a reviewer could reasonably decide the row meant exactly three and
that the other two should have been a follow-up. It is recorded here as advisory, not as settled
meaning.

No `.md` was created at the repo root. No rulebook byte was touched. Nothing was committed,
stashed or staged.

## 10. Close-out

* Report: this file, written before the flip (STEP 9a).
* Ledger: `B5-0288` flipped to **DONE** with the report path in the Report cell, verified by
  re-reading the row from disk.
* Claim `.agent/CLAIMS/B5-0288.json` deleted after the flip was verified.
* Heartbeat refreshed to `idle` with no live claims.
* Contracts: `run-dup-census.ps1`, `check-citations.ps1`, `lint-ledger.ps1`.