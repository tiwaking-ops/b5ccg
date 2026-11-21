---
document:
  title: "B5-0231 - gate trustworthiness: state-independent probe, per-run gate ledger, lock ownership (44/44 + 8/8 + Data-Authority PASS); row DONE"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (DeepSeek V4.1 Flash Free)", version: "deepseek-v4.1-flash-free"}
  created_date: "2026-11-06"
  last_modified_date: "2026-11-06"
  last_modified_by_llm: {name: "opencode (DeepSeek V4.1 Flash Free)", version: "deepseek-v4.1-flash-free"}
  assessor_llm: none
  agent_id: "opencode-deepseek-v4-1-flash-04"
  claim: ".agent/CLAIMS/B5-0231-opencode-deepseek-v4-1-flash-04.RELEASED.json (released at close-out)"
  unassessed_revision:
    - {author_llm: {name: "opencode (DeepSeek V4.1 Flash Free)", version: "deepseek-v4.1-flash-free"}, date: "2026-11-06", change: "the three gate-harness repairs, the new probe, and this report", note: "no different-model-family reviewer ran in this session, so no assessor entry is claimed (AGENTS.md section 1). Independence is by model family, not agent id; this work is one family's (DeepSeek) and is recorded as unassessed."}
---

# Outcome: DONE

Task B5-0231, scope `tooling`. Agent id `opencode-deepseek-v4-1-flash-04`.
`javac -version` recorded verbatim (boot step 2): `javac 25.0.4.1` (staged JDK 25
at `b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1/bin`, first on PATH; the
`Picked up JAVA_TOOL_OPTIONS:` line precedes it and is not part of the version).

## Why this row exists

A fresh `RUN_TESTS=1 sh compile.sh` was requested to confirm the 80/330 tripwire
baseline. Two separate harness defects made that request impossible to answer
cleanly, and neither was a rule or behaviour failure:

1. **The gate ledger was shared between concurrent runs.** `GATE_LOG_DIR` was
   `${OUT}_gate`, so two runs building the same `$OUT` shared one directory.
   Each run's `rm -rf "$GATE_LOG_DIR"` deleted the other's per-class logs and
   row-by-row table. Observed on the first run: 44 rows printed, 33 recorded,
   exit 1 on `gate table does not account for every class` **although every
   class that ran had passed**. Proof the two artefacts came from different
   runs: stdout recorded `20406ms` for `HeadlessConformanceTest` while
   `out_gate/table.txt` recorded `20682ms` for the same class; 9 of the 11
   missing classes left no `.log` at all.
2. **A failed acquisition deleted the winner's build lock.** `release_lock` ran
   unconditionally from the `EXIT` trap, including on the `acquire_lock || exit 1`
   path, so a run that never held the lock removed it on the way out. That is
   the mechanism by which two builds came to write `out/` at once despite the
   `mkdir` lock: the loser cleared the winner's lock.

A third defect was already latent and only surfaced because the backlog is
empty: `test-param-guard` asserted that `ledger-query -Status OPEN` prints a
`B5-nnnn` row. With zero OPEN rows the tool is correct to exit 0 and report
`No rows match status filter 'OPEN'`, and the probe called that a failure — so
**the verification gate could not be green on an empty backlog**, which is a
healthy state. B5-0229 had already recorded this state-dependence as an
advisory finding without a fix.

## Changes

* `b5ccg/compile.sh` — `LOCK_OWNED` makes `release_lock` remove only a lock this
  run created; `LOCK_RETRIES="${B5CCG_LOCK_RETRIES:-60}"` makes the failure path
  reachable in ~1 s without changing the default; `GATE_LOG_DIR="${OUT}_gate_$$"`
  gives each run its own ledger (still covered by the `out_*` ignore rule);
  `test-build-lock.ps1` added to `TOOL_PROBES`.
* `.agent/tools/test-param-guard.ps1` — the `ledger-query` positive case accepts
  a `B5-nnnn` row **or** the tool's explicit empty-result report. Both prove the
  query ran and reported what it found; an absorbed parameter or a crash
  produces neither, and the negative case still proves the parameter is not
  silently swallowed.
* `.agent/tools/test-build-lock.ps1` — new probe (created).

Scope check: `tooling` only. No `.java`, no card data, no census, no effects, no
`AGENTS.md` edit. The uncommitted `compile.sh` work already in the tree (the two
added gate classes `B50201FleetBatchProbe`/`B50217AgendaWinProbe` and the
Data-Authority block) belongs to other rows and was left untouched.

## Red-then-green, measured

`test-build-lock.ps1` holds the lock the way a live build does, then runs
`compile.sh` with `B5CCG_LOCK_RETRIES=0` so acquisition fails immediately, and
asserts both halves: the competitor refuses to build, and the held lock is still
there.

| Code under test | Result |
|---|---|
| old `release_lock` (re-installed from a byte-exact backup) | `FAIL: the FAILED acquisition deleted the lock the other run was holding: release_lock removes a lock it did not create` (exit 1) |
| new `release_lock` | `PASS: a failed acquisition refuses to build and leaves the holder lock in place` (exit 0) |

The old block was restored byte-exactly afterwards (`Copy-Item` from a saved
copy, not a text rewrite), so the red measurement is of real code.

`test-param-guard` was measured in both ledger states:

| Ledger state | Result |
|---|---|
| ≥1 OPEN row (row B5-0231 OPEN, during the gate run) | PASS |
| 0 OPEN rows (after the row was flipped DONE) | PASS — this is the state the old assertion failed on |

## Verification gate

`RUN_TESTS=1 sh compile.sh`, JDK 25 (`javac 25.0.4.1`) on PATH, default `out/`:

```
Summary: 44 passed, 0 failed (of 44 gate classes run)
Per-class logs: out_gate_971/
✓ Verification passed (all 44 gate classes).
Tooling probes: 8 passed, 0 failed
[PASS] Data-Authority Gate PASSED
EXITCODE=0
```

Build: 270 sources → 730 classes, 3 benign warnings only (obsolete
`-source/-target 8`, one deprecation, one unchecked). Failing-name set empty.
The `out_gate_971/` directory is the per-run ledger working as designed.

Tripwire (unchanged by this row, recorded because it was the origin of the
request): `UNIMPLEMENTED findings : 330 (fatal for starter decks: 80)`,
`No NEW ... (330 now, baseline 330)` and `(80 now, baseline 80)`, 0
census/engine drift, `RESULT: PASS (12 checks, 0 failures)`.

## Findings not fixed here (named, not silently dropped)

* **`docs/DECISIONS.md` is mixed-encoding.** The first 252,716 bytes are UTF-8;
  the final entry (2026-11-05, B5-0206..B5-0226) is UTF-16LE, ending
  `0D 00 0A 00`. This entry was appended as UTF-8 after it. Normalising the
  file is a separate task and a mass rewrite, so it was not attempted under a
  `tooling` claim; it is the known `lint-encoding` baseline.
* **`out/` is still shared between concurrent builds.** The lock now serialises
  writers correctly, but `B5CCG_OUT_DIR` remains the documented remedy for
  parallel work; the gate ledger no longer has to be shared because of it.
* **A stale `_gate_run.err`** (25 Oct 2026, 589 bytes, javac warnings only) was
  removed from the repo root at close-out, as approved. No tracked file was
  deleted.

## Close-out checks, and one acceptance clause that is deliberately not met as worded

`run-dup-census.ps1`: exit 0, `0 duplicate task IDs`.
`new-heartbeat.ps1`: exit 0, `live_claims 0` (the final refresh needed the
`-LiveClaims` switch omitted; passing an empty array through a native
`powershell -File` call does not survive argument binding).

`check-citations.ps1` **exits 1: 18 unresolved `RB:` refs.** None are from this
row — this entry cites no `RB:` ID, and all 18 live at `docs/DECISIONS.md` lines
2997-3575, which are earlier entries (the last is the 2026-11-05 B5-0227 entry,
uncommitted work by another row). 17 of the 18 are present in `HEAD:docs/DECISIONS.md`,
so the check was already red before this session; the 18th (`RB:V/agenda-cards`)
comes from that uncommitted entry. The underlying cause looks like
`docs/RULE_INDEX.md` being narrower than the rulebook (87 rows generated over
1,236 lines): `RB:IV/targeting-conflicts`, `RB:III/conflict-participation`,
`RB:II/tension` etc. are cited by real decisions but are not in the index. That
is a `docs`/`tooling` repair task of its own and is **not** claimed or fixed
here; it is recorded so the next reader does not mistake the red for this row's
doing.

**Acceptance wording deviation.** The row's acceptance line ends "DECISIONS entry
carries rule IDs". The entry as filed says `Rule-IDs. None`, because this row
changes build harness behaviour and interprets no rulebook text; asserting an
`RB:` ID would have meant manufacturing a citation, which AGENTS.md §5 forbids
and the B5-0227 entry already set as precedent. The invented citation is the
larger defect, so the substantive acceptance (three fixes, new probe red-then-green,
green gate) is met and this one clause is recorded as not met rather than
satisfied cosmetically.

## Claim history

Row seeded 2026-11-05 by this session under `append-ledger.ps1` (no OPEN rows
existed, so no row could be claimed without seeding one). Claim created
2026-11-05T10:59:59Z by `new-claim.ps1` and released at close-out; the claim file
is kept as `B5-0231-opencode-deepseek-v4-1-flash-04.RELEASED.json` rather than
deleted, so the ownership record survives.
