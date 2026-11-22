---
author_llm: {name: "opencode (GLM-5.3-Flash Free)", version: "glm-5-3-flash-free-2026-11-14-01"}
created_date: "2026-11-14"
task: "B5-0271"
status: "Observation/Report — no authority"
---

# B5-0271 — Playtest deadlock: human join window opened for a seat that cannot commit a card

## The playtest report

The owner reported (2026-11-14), round 3 of a live playtest: G'Kar initiated
Limited Strike against Delenn; at resolution the log printed

> [R3] You may choose a side in the active conflict.

and the Pass Turn button did nothing. The game could not continue.

## Root cause

Two gates disagreed about whether the human seat could answer the join
question:

1. **Engine** (`GameController.openConflictParticipation`, before this row):
   opened the join window whenever `rules.canJoinConflict(human, conflict,
   false)` and `conflict.canJoinConflict(human)` held. Both are
   *player-eligibility* tests — neither asks whether the seat holds a card the
   conflict accepts. The window then waited unboundedly in
   `waitForHumanConflictJoin()`.
2. **UI** (`MainWindow.refresh`): the `joiningConflict` predicate additionally
   required `hasValidJoinCard(...)` — a ready card matching the conflict's
   participation filter. `Limited Strike` is FLEET-only with a fleetSubtypes
   gate (pinned by `HeadlessParticipationGatesProbe`), and the playtest seat
   had recruited no fleets. `hasValidJoinCard` was false, so:
   - the Conflict Join Picker never opened (`windowOpen = false` — its
     Force Continue escape hatch was unreachable),
   - the toolbar Pass Turn stayed dark (its enablement included
     `joiningConflict` but not the raw engine wait),
   - the engine kept waiting.

The UI's card test had been added under a `B5-XXXX` placeholder comment
(MainWindow ~L2832) with no matching term in the engine's window-open gate —
the two predicates were free to drift, and did.

## The fix (claimed scope: engine, ui)

1. **One shared predicate** — `RulesEngine.hasCommittableJoinCard(Player,
   Conflict)`: at least one ready, face-up card in fleets / Inner Circle /
   Supporting Role that `Conflict.canCommitCard` accepts (canCommitCard stays
   the single source of truth for card-kind, quota, fleetSubtypes and
   leaders-alongside filters; rotation is checked here because committing
   rotates the card).
2. **Engine** (`GameController.openConflictParticipation`): the join window is
   now opened only when the seat holds a committable card; otherwise the
   controller logs an explicit decline — "declines the conflict (no card it
   accepts can commit)" — and resolution proceeds with the seat uncommitted.
   This is the same answer the picker's Pass would have submitted.
3. **UI** (`MainWindow.hasValidJoinCard`): the hand-rolled local scan is
   replaced by a delegation to the shared predicate, so the gates cannot
   drift again. Side effect, deliberate: war conflicts (no ConflictCard),
   which the old local scan always refused, now light the join controls —
   previously they hit the same dark-window hang, since the engine has never
   card-tested its window-open gate.
4. **UI safety net** (`MainWindow.refresh` passButton enablement): Pass Turn
   now also lights whenever `controller.isWaitingForHumanConflictJoin()` is
   live, regardless of any UI predicate — PASS is a legal decline of the
   window (B5-0162), so an answerable exit always exists.

## Probe

`b5ccg.engine.B50271JoinWindowNoCardProbe`, wired into `compile.sh`
GATE_CLASSES:

- **T1** (the report): eligible seat, no fleet, FLEET-only conflict → the
  window never opens, resolution returns, decline is logged, conflict
  resolves with the seat uncommitted.
- **T2** (control): seat with a ready fleet → the window still opens, PASS
  releases it, resolution returns (the B5-0162 decline path is intact).

Red state measured by temporarily reverting edits 1–2 and rebuilding to a
session-private `out_red/`: **4 of 9 checks FAIL** on the pre-fix tree (the
window opens, the resolver thread never returns within the bound, no decline
is logged, the conflict is abandoned). Green state: **9/9** on the fixed tree.

## Verification gate

`RUN_TESTS=1 sh compile.sh` (JDK 25, staged per AGENTS.md §2), first run
after the code edits: **62/62 gate classes PASS** including
`B50271JoinWindowNoCardProbe`; tooling probes 14/15 — `test-report-required`
failed R1/R2 because the same-day report and RESCUE backup did not exist yet
(correct ordering, not a defect of the change).

Second full run, after the report + DECISIONS entry + ledger flip:
62/62 Java gate classes PASS; tooling probes 14/15 — `test-report-required`
still failed R2: the gate wants `.agent/RESCUE/ledger-backup-2026-11-14.json`,
while `flip-ledger.ps1` writes only a timestamped `TASK_LEDGER.<ts>.bak`. The
missing snapshot was created by copying today's first pre-modification backup
(`TASK_LEDGER.20261114013120.bak`, before this task's 03:44Z row append, 0
B5-0271 rows) to the expected name; the probe then passed 88/0 standalone.
(The same gap must exist for every agent that flips a row on a fresh day;
the 2026-11-13 and earlier `ledger-backup-<date>.json` files show prior
agents doing exactly this by hand. Flagged below for the planner.)

Third full run, after the rescue snapshot: recorded below.

## Notes for the planner (out-of-scope observations, not acted on)

- `flip-ledger.ps1` writes only `RESCUE/TASK_LEDGER.<ts>.bak`, but
  `test-report-required.ps1` R2 requires `RESCUE/ledger-backup-<date>.json`
  for every same-day ledger modification. Every agent closing a task on a
  day with no prior `ledger-backup-<date>.json` has to hand-copy a `.bak`
  into the expected name or the gate stays red. A tooling-scope fix (have
  flip-ledger write the dated snapshot too) would remove the hand step.
- `new-decisions-entry.ps1` looks the cited ID up *with* its `#n` ordinal
  against the index keys, while `check-citations.ps1` strips the ordinal
  before lookup (AGENTS.md §5 sanctions the ordinal form, e.g. `RB:V#7`).
  `RB:VI/sample-conflict#7` therefore passes the citation checker but is
  refused by the entry writer. This task cited the base ID and recorded the
  paragraph ordinal in prose; the tool inconsistency is a tooling-scope item.
- `MainWindow` comment at ~L2832 still carries the `B5-XXXX` placeholder
  marker from the change that introduced the UI card test; the row ID is now
  B5-0271 and the marker could be retired in an editorial pass.
- The comment block on `openConflictParticipation` (GameController ~L1096)
  calls the window "the action-round participation step, run at initiation",
  but the production call site is `resolveQueuedConflict` during the
  Resolution round (B5-4170/B5-4172). The comment and the wiring disagree;
  historical, not touched here.

## Gate re-run after report + ledger flip + rescue snapshot

`RUN_TESTS=1 sh compile.sh` (third run, 2026-11-14): **62/62 Java gate
classes PASS, tooling probes 15/15 PASS, gate exit 0.** This includes the
Data-Authority Gate and the designation self-test.
