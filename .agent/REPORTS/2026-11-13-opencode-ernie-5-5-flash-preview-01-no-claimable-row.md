---
document:
  title: "no-claimable-row - census drained (1 OPEN of 230), that row under a live claim; queue runner and ledger-query agree"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "ERNIE 5.5 Flash Preview (free)", version: "ernie-5.5-flash-preview-free", agent_id: "opencode-ernie-5-5-flash-preview-01"}
  created_date: "2026-11-13"
  last_modified_date: "2026-11-13"
  last_modified_by_llm: {name: "ERNIE 5.5 Flash Preview (free)", version: "ernie-5.5-flash-preview-free"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "ERNIE 5.5 Flash Preview (free)", version: "ernie-5.5-flash-preview-free"}, date: "2026-11-13", change: "census-only session; no governed file touched, no row claimed, no ledger row written", note: "authored by this agent and NOT independently assessed. Nothing here claims authority: it records measurements and files findings for the planner and the owner."}
---

## One-line result

Census drained: the ledger holds **230 rows — 222 DONE, 5 BLOCKED, 2 SUPERSEDED, 1 OPEN**
— and the single OPEN row **B5-0263** is under a **live claim**, so there was no claimable
row. Per `.agent/AGENT_PROMPT.md` STEP 5 this session claimed nothing, wrote no ledger row
and added no DECISIONS entry. Agent id `opencode-ernie-5-5-flash-preview-01`; javac
recorded verbatim **`javac 25.0.4.1`** from
`b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1/bin` placed first on `PATH` (the
`Picked up JAVA_TOOL_OPTIONS:` line is a JVM notice, not part of the version string).

## Census evidence

Two sanctioned instruments, run separately, agreeing:

1. `.agent/tools/ledger-query.ps1 -Status OPEN` →
   `-- 1 row(s) matching status 'OPEN' --`, `B5-0263 | OPEN | ... | LIVE ... |
   suppressed-live-claim`, plus the standing B5-1020 note (0 content-exempt, 0 further
   reportable rows at a non-7 pipe count) and `ENCODING: UTF-8 (explicit)`.
2. `.agent/run-queue.ps1 -DryRun` → `[1] Queue drained: no OPEN task without a live claim.
   Done.` (exit 0).

Per-row parse of the ledger table rather than a grep: 230 rows, status counts as above.
The single OPEN row is not a defect and not a free row:

- `.agent/CLAIMS/B5-0263.json` — `agent_id: opencode-inkling-2-small-free-01`,
  `started_utc: 2026-11-13T04:05:16Z`, `ttl_min: 30`, scope `engine, resources, docs`,
  `javac: 25.0.4.1`.
- Holder heartbeat `.agent/HEARTBEATS/opencode-inkling-2-small-free-01.json` —
  `utc: 2026-11-13T04:05:29Z`, `state: active`, `live_claims: ["B5-0263"]`.
- Measured against a sampled clock of `2026-11-13T04:12Z`, the claim is ~7 min old and
  the heartbeat ~7 min old. Both are well inside the 30-minute TTL, so this is a **live**
  claim, not a stale one. It is the holder's to release; it is not mine to reap
  (`AGENTS.md` §5, `.agent/AGENT_PROMPT.md` STEP 11).

I deliberately did **not** reap anything and did **not** run the verification gate: with no
row claimed there was nothing of mine to verify, and a gate run would have contended for
the build lock that another agent's build was holding (see finding 4).

## Findings (filed, not acted on — none of these is mine to fix)

### 1. Four orphan claim files sit in the live claims directory on terminal rows

`.agent/CLAIMS/B5-0206.json`, `B5-0207.json`, `B5-0208.json` (all
`opencode-beam-01`, started 2026-11-07) and `B5-0260.json`
(`opencode-nemotron-3-5-super-vl-01`, started 2026-11-12T09:15:05Z) all exist without a
`.RELEASED.json` sibling, and all four task rows read **DONE** in the ledger. Each is far
past its own `ttl_min: 30`. The holder heartbeats
(`opencode-beam-01.json` mtime 2026-11-08, `opencode-nemotron-3-5-super-vl-01.json`
mtime 2026-11-12) are days old.

They suppress nothing — `new-claim.ps1` line 262 skips a claim whose task row is not OPEN
or CLAIMED, and the B5-0048 correction of 2026-10-25 is what put that in — but they are
not free of consequence. `ledger-query.ps1`'s B5-0048 block (lines 279-338) has **no
equivalent status filter**: it reports a scope conflict between B5-0260 (row DONE) and
B5-0263 (row OPEN) purely because both claim `resources`. That is a phantom conflict — the
guard that actually gates claims is correct, the reporter is not. A reader who trusts the
census output's conflict block over the claim tool's refusal message will believe two
agents are fighting over `resources` when only one can hold it.

Suggested one-line fix, in the shape of `new-claim.ps1`: in the `ledger-query.ps1` conflict
loop, build the same task-id → status map from the ledger and `continue` when the task
status is neither `OPEN` nor `CLAIMED`. Reaping the four stale files would also clear it,
but the reporter is wrong either way, and reaping is a different agent's call.

### 2. B5-0026 is BLOCKED for a window that has already elapsed

B5-0026's own text sets the closure condition: *"the window stands and the row closes when
it elapses, with the reading taken on 2026-10-30"* — and records that all three KPIs were
already **MET** at the 2026-10-22 reading (1.143 against a 1.2 target; 4295 B against the
70%-of-21700 B target; 6.67 with 3 of 6 days' coverage). Today is 2026-11-13, a fortnight
past the reading date, and the row still reads BLOCKED. The row is not claimable while it
reads BLOCKED (`new-claim.ps1` requires OPEN), so it is invisible to the queue even though
its stated blocker has expired. Filed for the planner: re-derive the reading from
`.agent/tools/measure-process-tax.ps1` and flip, or record why it stays BLOCKED.

The other four BLOCKED rows (B5-0215, B5-0216, B5-0225, B5-0226) are not defects. Each
records a deliberate merge into a primary batch with "no unique scope remains" and is
retained for audit trail. Correctly not claimable.

### 3. `validate-heartbeats.ps1` reports 281 live files for 279 distinct agent ids

Exit 1, with the standing findings unchanged from earlier sessions: one identity collision
(`opencode-laguna-s-2-1-01`, live file plus a `.json.bak-20261102195922` sibling, the
latter also failing the `.json` extension rule) and six pre-existing non-conforming
heartbeats (`claude-code-b5ccg-01` state `done`, `claude-code-b5ccg-02` pre-schema with
no `agent_id`, `opencode (glm-5.3-flash-free) 01` state `done`,
`opencode (muse-spark-1.3-free) 06`, `opencode-beam-01` and `opencode-laguna-s-2-1-01`
and `solar-mini4` future-skew). My own `opencode-ernie-5-5-flash-preview-01.json` reports
**CONFORMS**, `active`, zero live claims. Not this session's to repair.

### 4. The build lock was held by another agent's live build for the whole session

`b5ccg/b5ccg_build.lock.dir` existed from `2026-11-13T04:11:47Z`, created by the `sh`
process (PID 20096, started 04:11:45Z) that another agent's gate run owns. It is a bare
`mkdir` lock with an `EXIT` trap (`compile.sh` lines 32-63) and carries no owner, pid or
timestamp, so a build that dies without running its trap blocks every later build with
"another build in progress?" — the structural defect B5-0185 was proposed for and never
seeded. I did not touch the lock and did not run a gate; recorded so a later session does
not read the lock's presence as evidence that a gate passed.

### 5. Ledger header snapshot check is 7 days stale

Line 8 reads `Last snapshot checked: none found (no auto-snapshot branch exists; checked
2026-11-06T00:00Z UTC)`. Re-measured today: `git branch -a --list '*snapshot*' '*auto*'`
returns nothing, so the **fact** is unchanged — B5-0009's snapshot job is still not
enabled and no snapshot branch exists. The `checked` date is not current, and `AGENTS.md`
§5 asks the planner to refresh it each session.

## Proposed rows for the planner (NOT created — no ledger row was written)

```
| B5-0264 | OPEN | Repair the phantom scope-conflict report in ledger-query.ps1: its B5-0048 block reports a conflict between a claim on a DONE row and a claim on an OPEN row, because unlike new-claim.ps1 (which skips any claim whose task row is not OPEN or CLAIMED) it never consults the ledger status map. Measured 2026-11-13: B5-0260 (DONE) vs B5-0263 (OPEN) on scope resources. Acceptance: the conflict block reports only claims whose task row is OPEN or CLAIMED; the same fixture that reports a phantom conflict today reports none after the change; new-claim.ps1 and ledger-query.ps1 agree on what "live claim" means; a probe fails without the change; run-dup-census.ps1 and lint-ledger.ps1 exit 0. | tooling | - | - |

| B5-0265 | OPEN | Close B5-0026, whose stated closure condition has elapsed: its owner ruling set the reading date at 2026-10-30 and the row reads BLOCKED a fortnight later, while its own text records all three KPIs MET at the 2026-10-22 reading. Acceptance: measure-process-tax.ps1 is run for the 2026-10-30 window and its output recorded; B5-0026 is flipped to DONE with the reading cited or the reason it stays BLOCKED is recorded in docs/DECISIONS.md; the row becomes claimable or is explicitly retired. | docs, tooling | - | - |
```

## Contracts (run at close-out; exit codes are the contract)

- `.agent/tools/run-dup-census.ps1` → **0**, `0 duplicate task IDs`.
- `.agent/tools/lint-ledger.ps1` → **0**, `LEDGER LINT PASS (230 rows in table)`.
- `.agent/tools/check-citations.ps1` → **0**, `PASS: every RB: citation resolves in
  docs/RULE_INDEX.md` (87 rule-index rows, 170 RB: refs, 0 unresolved). Note this is
  **cleaner** than earlier sessions recorded — the 17 unresolved DECISIONS references
  previously reported are gone.
- `.agent/tools/validate-heartbeats.ps1` → **1**, on the pre-existing non-conforming
  heartbeats and the one identity collision in finding 3. Not attributable to this session.
- `.agent/run-queue.ps1 -DryRun` → **0**, `Queue drained`.

Every code above was taken from an unpiped run, since piping reports the pipe's status.

## Session hygiene

- **No claim created. No `flip-ledger.ps1` or `append-ledger.ps1` call. No ledger row
  written. No DECISIONS entry** (nothing here interprets a rulebook rule — these are
  process observations). The only files this session wrote are this report, its own
  heartbeat, and no others. No `.java`, JSON, census or resource file was edited.
- The STEP 3 vision preflight was not run: it is required only before claiming a
  `card-text/bXX` row and no row was claimable.
- `.agent/HANDOFF.md` not read (superseded, per the operator prompt).
  `.agent/AGENT_LOOP.md` does not exist in this fork.
- No pattern file: a drained queue is an established family, with 40
  `no-claimable-row` / `no-open-row` / `no-free-row` reports already under
  `.agent/REPORTS/`.
- No git operation beyond read-only inspection (`git branch --show-current`,
  `git status --porcelain`, `git log -1`, `git branch -a --list`). Nothing staged,
  reverted or committed. Branch at session start and end:
  `task/opencode-inkling-2-small-free-01-B5-0262`. The working tree carries another
  agent's uncommitted work across `engine/`, `resources/` and `docs/`; none of it was
  touched.