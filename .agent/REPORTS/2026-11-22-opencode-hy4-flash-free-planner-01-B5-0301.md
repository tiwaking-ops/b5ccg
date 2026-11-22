---
document:
  title: "B5-0301 - AGENDA_WIN wiring batch - DONE"
  status: "Report"
provenance:
  author_llm: {name: "opencode (Hy4 flash Free)", version: "hy4-flash-free-2026-11-22"}
  created_date: "2026-11-22"
  last_modified_date: "2026-11-22"
  last_modified_by_llm: {name: "opencode (Hy4 flash Free)", version: "hy4-flash-free-2026-11-22"}
  assessor_llm: none
  note: "Author-written and NOT independently assessed. No assessor entry is claimed. This report also records a correction to an earlier author-written diagnosis in the same session."
---

# B5-0301 - AGENDA_WIN wiring batch - DONE

## 1. Outcome

B5-0301 is closed. The 15 AGENDA_WIN cards are wired, their census records are
covered, the missing batch probe exists, and the verification gate is green:
`RUN_TESTS=1 sh compile.sh` exit 0, 70/70 gate classes, 16/16 tooling probes,
Data-Authority Gate PASS.

## 2. Correction to the prior diagnosis

The blocking report
`.agent/REPORTS/2026-11-22-opencode-ernie-5-5-flash-preview-12-B5-0301.md`
contained one category error and one correct finding:

* **Error (its blocker 2).** It compared the total `covered=true` count (277)
  against B5-0291's 250. The 250 is the **uncovered behaviour-class residual at
  seed time**, not a target for the covered total. Measured 2026-11-22, the
  census holds 292 covered titles; the uncovered behaviour-class residual is
  96, exactly the six remaining rows (CONFLICT_VARIANT 38, RESTRICTION 26,
  DECK_HAND 20, COST_MODIFIER 6, BESPOKE 6; all other classes 0). Wiring these
  15 cards lowers the residual from 111 to 96 and is correct progress.
* **Correct finding (its blocker 1 / F3).** The clause registry had been
  clobbered: `behaviourReferences()` held 102 of 277 covered ids and
  `clausesFor` served hardcoded cases plus a generic fallback. A later edit at
  12:15 on 2026-11-22 restored the 277 ids before this repair began; the first
  gate run in this session confirmed 69/69 gate classes green.

A previous advisory in this same session recommended reverting the 221 census
flips as the fix. That advice was **wrong** and was not acted on: the flips
include 139 legitimate records from the DONE batches B5-0295 (51 ONE_SHOT),
B5-0296 (45 TRIGGERED) and B5-0297 (43 STAT_MODIFIER). Reverting them would
have destroyed DONE-batch acceptance. No census flag was reverted.

## 3. What changed

On private branch `task/rescue-b5-0301-census-2026-11-22`:

| Commit | Content |
|---|---|
| `eb1ea71` | Rescue snapshot of the pre-adjudication working tree (2,372 files; build outputs, scratch, heartbeats, logs excluded; the 55,125-byte pre-clobber `CardEffects.class` force-included) |
| `25ef9fa` | B5-0301 implementation |

Implementation files:

* `b5ccg/src/b5ccg/engine/CardEffects.java` — added `BEHAVIOUR_CLAUSES` with
  printed-text-backed registrations and a public `behaviourClauses()` accessor;
  `clausesFor` now consults that registry before falling back; added the 15
  AGENDA_WIN ids, taking `behaviourReferences()` from 277 to 292 ids, matching
  the census exactly.
* `b5ccg/resources/census/effect-census.json` — 15 targeted `covered` flips
  (277 to 292); no other field touched.
* `b5ccg/src/b5ccg/engine/B50301AgendaWinProbe.java` — new probe, 77 checks.
  PASS with the change; FAIL with 15 failures against the pre-change census
  and uncompilable against the pre-change `CardEffects` (no `behaviourClauses`),
  satisfying the fail-without-the-change clause.
* `b5ccg/compile.sh` — probe registered in the gate class list.

Clause kinds and magnitudes were derived from the printed text in
`authoritative-premiere-card-data.json`, the designated Source of Truth. The
decompiled `out_planner_0292_base` build contains no clauses for these 15 ids,
so they are new interpretations, not recovered data.

## 4. Verification

`RUN_TESTS=1 sh compile.sh`, staged JDK 25 (`javac 25.0.4.1`), `--release 8`,
session-private `B5CCG_OUT_DIR`:

* 70 passed, 0 failed of 70 gate classes (`B50301AgendaWinProbe` and
  `EffectCensusChecker` both PASS).
* 16/16 tooling probes PASS.
* Data-Authority Gate PASS; Authority Designation self-test PASS (4 rejected,
  2 accepted).
* Exit 0, failing-name set empty.

An earlier run in this session exited 1 with `rity.py: command not found` at
`compile.sh:506`. That run was still reading the script when a line was
inserted into it; `sh -n` on the resulting file is clean and the clean rerun
had no such error. It was an artifact of editing a script mid-execution.

## 5. Planner actions (owner-authorised 2026-11-22)

The owner authorised two repairs as Planner actions:

1. The stale acceptance clause in B5-0298 through B5-0303 was amended from
   "nine class counts sum to 250 (...)" to the measured residual 96 with
   per-class counts. This project ships no row-amend tool (`append-ledger.ps1`
   appends only; `flip-ledger.ps1` flips status only), so the edit was made as a
   guarded, verified replacement against a RESCUE backup, not with
   `Add-Content`.
2. B5-0301 was flipped from BLOCKED to DONE with `flip-ledger.ps1` after this
   report existed, and its Report cell now names this report.

A `docs/DECISIONS.md` entry records the interpretation under
`RB:VI/triggered-effects` (AGENTS.md section 4).

## 6. Open items

* B5-0298, B5-0299, B5-0300 remain BLOCKED and B5-0302/B5-0303 OPEN; they
  need their own wiring batches. They now carry a correct residual target.
* The queue-level blocker path and distinct scopes for the remaining batch rows
  remain process proposals; nothing in this report creates ledger rows.

Rulebook anchor: RB:VI/triggered-effects; RB:I/anatomy-of-a-card (printed text
as the source of behaviour). Related: B5-0263, B5-0291, B5-0295, B5-0296,
B5-0297, B5-0301.
