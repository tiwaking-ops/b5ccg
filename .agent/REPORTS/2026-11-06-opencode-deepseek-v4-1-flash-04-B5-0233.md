---
document:
  title: "B5-0233 - the checks that would have caught the pass-2 defects: proposal markers, live partition, encoding guard, citation ratchet; four probes wired into the gate"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (DeepSeek V4.1 Flash Free)", version: "deepseek-v4.1-flash-free"}
  created_date: "2026-11-06"
  last_modified_date: "2026-11-06"
  last_modified_by_llm: {name: "opencode (DeepSeek V4.1 Flash Free)", version: "deepseek-v4.1-flash-free"}
  assessor_llm: none
  agent_id: "opencode-deepseek-v4-1-flash-04"
  claim: ".agent/CLAIMS/B5-0233-opencode-deepseek-v4-1-flash-04.RELEASED.json (released at close-out)"
  unassessed_revision:
    - {author_llm: {name: "opencode (DeepSeek V4.1 Flash Free)", version: "deepseek-v4.1-flash-free"}, date: "2026-11-06", change: "the four probes, the three checkers, the two baselines, the DECISIONS appender, the census generator, the compile.sh wiring and this report", note: "no different-model-family reviewer ran in this session, so no assessor entry is claimed (AGENTS.md section 1). Recorded as unassessed."}
---

# Outcome: DONE

Task B5-0233, scope `tooling`. Agent id `opencode-deepseek-v4-1-flash-04`.
`javac -version` recorded verbatim (boot step 2): `javac 25.0.4.1`.

## Why this row exists

Every pass-2 defect survived because the checks pointed at the file could not see
the failure:

* `docs/DECISIONS.md` held a UTF-16LE block, so `check-citations.ps1` read NUL
  bytes and found no citations in the 2026-11-05 entry — it reported a green
  "nothing wrong" for a block containing seven invented citations.
* `test-report-required.ps1` only requires that an `RB:` token *exists*, so
  `RB:V/agenda-cards` satisfied it whether or not the ID resolves.
* AGENTS.md section 3 claimed a linter failed on a missing proposal marker. No
  script read `_proposal` or `_authority` anywhere in the tree.

The repair is in B5-0232. This row adds the guards, each with a proven red
state, and wires them into `TOOL_PROBES` in `b5ccg/compile.sh`.

## What was added

| File | Kind | Catches |
|---|---|---|
| `.agent/tools/check-proposal-markers.ps1` | checker | a proposal missing `_proposal`/`_status`/`_authority`, a bare-path `_authority` that is not registered in `docs/AUTHORITY_INDEX.md`, or one whose target does not exist |
| `.agent/tools/test-proposal-markers.ps1` | probe | proves the above rejects F1 (no marker), F2 (unregistered authority) and accepts F3/F4 (compliant, and baselined-legacy) |
| `.agent/tools/check-proposal-partition.ps1` | checker | recomputes Appendix A (91) and Appendix B (80) from live data and compares them with the proposal text, the §4.1 table and the ledger — the D1 failure, made mechanical |
| `.agent/tools/test-proposal-partition.ps1` | probe | four independent mutations of the real proposal (an id dropped from Appendix A, a §4.1 count inflated, an id dropped from a §4.1 row, a stale heading count) must each be rejected |
| `.agent/tools/test-encoding-guard.ps1` | probe + guard | a NUL byte, invalid UTF-8 or a BOM in `docs/DECISIONS.md` or `.agent/TASK_LEDGER.md`; also proves its own detector by rejecting a UTF-16LE fixture written the way PowerShell 5.1 `Add-Content` wrote the bad block |
| `.agent/tools/test-citation-ratchet.ps1` | probe | unresolved `RB:` citations above the 18 recorded in `.agent/CITATION_BASELINE.txt`, or a new broken citation substituted for a fixed one; also requires the new `docs/CENSUS_TO_RULE_MAP.md` to hold zero unresolved citations and at least eight that resolve |
| `.agent/tools/new-decisions-entry.ps1` | appender | the cause of D4: refuses a non-UTF-8 target, refuses a body with no resolvable rule-ID, writes UTF-8 without a BOM, verifies the heading and byte delta on re-read, and rolls back if `check-citations` reports a new unresolved citation |
| `.agent/tools/proposal-census.py` | generator | the cause of D1/D2: recomputes the sets and prints the appendix tables, so the next author pastes instead of retyping |
| `.agent/CITATION_BASELINE.txt` | baseline | the 18 historical citations, as `file\|ref` pairs so a swap cannot hold the total level |
| `.agent/PROPOSAL_MARKERS_BASELINE.txt` | baseline | the 29 proposal files that predate the marker rule; may only shrink |

Two small supporting changes:

* `b5ccg/compile.sh` — `TOOL_PROBES` extended from 8 probes to 12.
* `.agent/tools/check-data-authority.py` — a domain that declares
  `Source of Truth: *None established*` now reports `[NO AUTHORITY]` instead of
  `[SKIP] ... missing source_of_truth or deployed`. D4's fix registered two such
  domains; without this, they were indistinguishable from an unconfigured row
  and the next reader would "fix" them by inventing an authority. This file is
  another agent's uncommitted work; the change is two contained hunks plus a
  line-ending normalisation of an untracked file.

## Verification

Each probe was run individually before the gate run; all four pass, and each has
a documented red state:

```
test-proposal-markers.ps1    RESULT: PASS (6 checks, 0 failures)   F1,F2 reject; F3,F4,L accept
test-proposal-partition.ps1  RESULT: PASS (5 checks, 0 failures)   R1..R4 reject; G accepts
test-encoding-guard.ps1      RESULT: PASS (4 checks, 0 failures)   UTF-16 fixture rejected
test-citation-ratchet.ps1    RESULT: PASS (5 checks, 0 failures)   zero-count baseline flagged
```

`new-decisions-entry.ps1` was exercised on a copy of `docs/DECISIONS.md`, never
on the live register: happy path appends UTF-8 with the heading and preserves
every prior byte as a prefix; an unresolvable rule-ID, a body with no rule-ID,
and a UTF-16 target are each refused with the target left untouched.

`.agent/tools/proposal-census.py --emit-b` reproduces Appendix B row for row
(80/80, set-equal) from live data, and `--check` agrees with the PowerShell
checker.

## Carried, not fixed

* The 18 baseline citations (see B5-0232's report).
* `test-report-required.ps1` still only requires an `RB:` token to exist; the
  resolving check now lives in `check-citations.ps1` and the new ratchet. Making
  the 2026-10-01 report-discipline probe resolve citations is a separate change
  with its own red-state fixture and was left out of this claim.

## Reproduce

```
powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/test-proposal-markers.ps1
powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/test-proposal-partition.ps1
powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/test-encoding-guard.ps1
powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/test-citation-ratchet.ps1
python .agent/tools/proposal-census.py --check
```

Rule-ID touched: `RB:IV/aftermath-cards` (used as the resolving anchor in the
`new-decisions-entry.ps1` examples and in `docs/CENSUS_TO_RULE_MAP.md`).
