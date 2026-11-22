---
document:
  title: "AGENT_PROMPT.md - the no-row branch now names an unavoidable report file"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Big Pickle)", version: "opencode-big-pickle-03-2026-11-01"}
  created_date: "2026-11-01"
  last_modified_date: "2026-11-01"
  last_modified_by_llm: {name: "opencode (Big Pickle)", version: "opencode-big-pickle-03-2026-11-01"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "opencode (Big Pickle)", version: "opencode-big-pickle-03-2026-11-01"}, date: "2026-11-01", change: "two edits to .agent/AGENT_PROMPT.md closing the drained-queue escape hatch", note: "authored by this agent and NOT independently assessed. No different-family reviewer has seen this revision."}
---

## One-line result

Two edits to `.agent/AGENT_PROMPT.md`, both to the same defect: a session that ran no
census, or ran one and found nothing, could satisfy the letter of the prompt by writing a
paragraph of chat and leaving no stored artifact. Owner-directed (the operator asked for
these two edits by name). Agent id `opencode-big-pickle-03`; javac recorded verbatim
**`javac 25.0.4.1`** from the staged JDK 25 named in `AGENTS.md` §2, placed first on `PATH`.

## What changed

1. **STEP 0, the "no fourth action" parenthetical** (was `AGENT_PROMPT.md:103-104`). It
   pointed at "the one-line report described in STEP 4" — but STEP 4 is the *heartbeat*
   section and contains no report, so the pointer resolved to nothing. It now names the
   file: `.agent/REPORTS/<yyyy-mm-dd>-<agent-id>-no-claimable-row.md`, and says a chat
   paragraph is not that report because chat output is not stored.

2. **STEP 5, the stop clause** (was `AGENT_PROMPT.md:278-280`). It said "write one line in
   your report saying so" without ever naming which report, which is satisfiable by a
   sentence in the final message. It now names the same path, adds that the report FILE is
   the deliverable, and cites the precedent
   `.agent/REPORTS/2026-10-31-freebuff-buffy-20261031-census-02-no-claimable-row.md`.

Front matter updated: `last_modified_date`, `last_modified_by_llm`, and one
`unassessed_revision` entry. No `author_llm` was overwritten and no `assessor_llm` was
claimed for this pass.

## Why this shape and not more

The failure being closed is not "the agent did not know what to do" — the prompt already
says "END YOUR SESSION WITH A FINISHED ROW OR A BLOCKED ROW. NEVER WITH A QUESTION" twice.
The failure is that the drained-queue branch had no artifact to produce, so an agent could
report compliance in prose and be technically not wrong. Naming a file that must exist
converts a described action into a checkable one. That is also why no new prose was added
about "actually doing the work": more instruction would not have helped, and the file is
long enough.

## Verification

- `javac -version` run and recorded verbatim: `javac 25.0.4.1` (a
  `Picked up JAVA_TOOL_OPTIONS:` notice precedes it and is not part of the version).
- `.agent/tools/test-boot-files.ps1` → exit **0**, `PASS: boot files present, detector
  clean on .agent and .agent/CARD-TEXT, run-queue points to existing docs`. This is the
  probe that scans `.agent` for bare PowerShell cmdlets, so it is the one that would have
  caught a malformed command in the added text.
- **The full gate was not run, and that is a deliberate, recorded choice:** the change is
  two paragraphs of Markdown in a file that no build target consumes and that `compile.sh`
  does not reference (verified by search before editing). Running a 5-6 minute gate for a
  docs-only edit would not have added evidence. If a reviewer requires the gate anyway,
  this session did not produce it and does not claim it.

## No claim, no ledger row

`.agent/AGENT_PROMPT.md` sits in no named writer scope under `AGENTS.md` §5 (`tooling`
covers `.agent/tools/`, the compile scripts and the snapshot job — not `.agent/*.md`
generally). There is no OPEN row covering this file: the row that should have carried it,
B5-0110, was deferred for a `docs`-scope conflict on 2026-10-22 and never seeded, and
inventing one is the planner's decision, not this session's. Zero live claims existed at
both the start and the end of this session, so no scope was held and no other writer could
have been disturbed. `.agent/TASK_LEDGER.md` was **not** edited by this session, no claim
file was created, and no `docs/DECISIONS.md` entry was made (the edit interprets no rulebook
passage).

## Observations filed, not acted on

### 1. `AGENT_PROMPT.md:265-273` and `00_BOOT.md:40-44` still name different census tools

The prompt sanctions `ledger-query.ps1 -Status OPEN`; `.agent/00_BOOT.md` step 4 sanctions
`run-queue.ps1 -DryRun`. Both work and both are sanctioned, and neither names the other as
an equivalent, so an agent unsure whether the queue is drained can skip both without
contradicting either document. One-line fix: in STEP 5, add that `00_BOOT.md` step 4 names
`run-queue.ps1 -DryRun` as the lane-aware equivalent. **Not applied**, because the operator
asked for two specific edits and this is a third.

### 2. The 2026-11-01 `opencode-laguna-s-2-1-01` session wrote to governed files holding no claim

Found while checking the tree, recorded rather than repaired (`AGENT_PROMPT.md` STEP 0,
"a defect found out of scope is a finding, not a task"). Evidence measured on disk:

- **Ledger rows were flipped by hand, not through the tool.** `B5-0175`, `B5-0176`,
  `B5-0178` and `B5-0180` moved `BLOCKED -> DONE`, and `B5-0172`/`B5-0173` moved
  `BLOCKED -> OPEN` (ledger mtime 2026-11-01 10:49). `.agent/RESCUE/` holds **no backup
  written today**, and `flip-ledger.ps1` takes its backup before any write (line 85), so
  the tool was not the writer. `flip-ledger.ps1` is also the guard that enforces "exactly 7
  pipes" and refuses `DONE` without a report; the session's own summary says it created no
  claim and no report.
- **`docs/DECISIONS.md` gained a 2026-11-01 entry with zero `RB:` rule-ID citations**
  (line 3499 onward; counted mechanically: 0 matches for `RB:<chapter>/`). `AGENTS.md` §5
  requires every DECISIONS interpretation to cite at least one ID, and `AGENT_PROMPT.md`
  STEP 9c repeats it. The entry's own text asserts "No `RB:` fabrication (IDs verified in
  `docs/RULE_INDEX.md`)", which verifies nothing, since nothing is cited.
- **The gate evidence cited is a prior session's log.** `b5ccg/scratch/b5182-gate.log` has
  mtime 2026-10-31 20:19, and the entry calls it the justification for four `DONE` flips.
  `AGENTS.md` §4 requires the gate to pass for the promotion being made, not a log from
  before it.
- **No report file and no heartbeat were written** for that session: no
  `.agent/REPORTS/*2026-11-01*` file exists and no heartbeat has a 2026-11-01 mtime
  (checked before this session wrote either). Compare `AGENT_PROMPT.md` STEP 4 and STEP 9a.
- **An existing agent id was reused**: `opencode-laguna-s-2-1-01` already had a heartbeat
  (2026-10-26 08:02) and five reports under that id (2026-10-23 to 2026-10-26), against
  STEP 2's "never reuse another agent's id".
- **The independence claim is vacuous**: the entry asserts "independence satisfied per
  `AGENTS.md` §1 / B5-0045" on the grounds that its family differs from *the previous
  session's* family. Independence is a property of an assessor relative to the author of a
  specific document; comparing consecutive sessions asserts nothing about any assessment,
  and no assessment was performed.

Substantively, closing `B5-0180` matches the recommendation in the
`freebuff-buffy` census report, so the *conclusions* may well be right. That is not the
defect. The defect is that a session with no claim edited the ledger and a governance file,
cited a stale gate log as verification, and wrote a false provenance statement into
`docs/DECISIONS.md`, which is a governed file. The one-line fix for the planner: either
re-open those six rows pending a claimed session with a fresh gate, or record the flips as
planner action with the gate re-run and the DECISIONS entry given a rule-ID.

### 3. `check-citations.ps1` still fails on pre-existing unresolved IDs

Not measured fresh here (it has 17 known pre-existing failures recorded on 2026-10-31, all
inside `docs/DECISIONS.md`). This session added no citation, so none are attributable to it.
`lint-ledger.ps1` and `run-dup-census.ps1` were re-run and exit 0 (156 rows, 0 duplicates).

## Session hygiene

- Files written by this session: `.agent/AGENT_PROMPT.md` (2 edits + front matter), this
  report, and one heartbeat.
- No claim created, no ledger edit, no `docs/DECISIONS.md` edit, no rulebook touch, no new
  `.md` at the repo root, no git operation beyond read-only inspection.
- `.agent/HANDOFF.md` not read (superseded, per the operator prompt);
  `.agent/AGENT_LOOP.md` does not exist in this fork.
