---
document:
  title: "Conflict join participation: join is side-only and ambassador-only, humans have no ACTION-round join, and PASS hangs the join window"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (DeepSeek V4 Flash Free)", version: "deepseek-v4-flash-free-01", family: "DeepSeek"}
  created_date: "2026-10-27"
  last_modified_date: "2026-10-27"
  last_modified_by_llm: {name: "opencode (DeepSeek V4 Flash Free)", version: "deepseek-v4-flash-free-01"}
  assessor_llm: []
  unassessed_revision:
    - {author_llm: {name: "opencode (DeepSeek V4 Flash Free)", version: "deepseek-v4-flash-free-01"}, date: "2026-10-27", change: "initial report", note: "authored and self-checked only; NOT independently assessed. No different-family reviewer was available in this session, so no assessor_llm entry is claimed (AGENTS.md section 1)."}
---

# Conflict join participation — three confirmed defects

Observation, no authority. Diagnosed against the working tree as it stands
(today, 2026-10-27), confirmed by two fresh probe runs against the compiled
tree. Three defects, each with the exact code anchors and the fix the seed
duty can ground on.

## Summary

The conflict participation ("join") path has three separate defects:

1. **(A) Join is side-only and ambassador-only.** A joining player picks a
   side but never a card. `GameAction.joinSupport()/joinOppose()` carry a
   `null` card, the join picker has no card choice, and
   `RulesEngine.executeJoinConflict` commits only the ambassador. A
   non-ambassador character with Diplomacy — e.g. Susan at Diplomacy 1 — can
   never contribute to a joined side, so joining with a character is
   unplayable.
2. **(B) Humans cannot join in the ACTION round.** The AI joins through the
   ordinary action pipeline (`AIPlayer.decideJoinSide` offers
   `JOIN_CONFLICT_*` during the action round), but the human join window only
   opens at resolution time, and `submitHumanAction` explicitly drops JOIN_*
   outside that window. The human's Support/Oppose buttons only light in the
   conflict phase, never in the action round.
3. **(C) PASS in the join window hangs the controller.** While
   `waitingForHumanConflictJoin` is set, `submitHumanAction` accepts only
   SUPPORT/OPPOSE and swallows everything else, including PASS, so
   `waitForHumanConflictJoin` never returns and the conflict never resolves.
   This directly contradicts B5-2481's T1 contract and the stale B5-4159
   comment in `MainWindow.java`.

Probe evidence (fresh runs, this session): `B52481JoinWindowPassProbe` T1 is
**red (3 of 8 checks fail)** for the PASS-decline case; its T2 SUPPORT control
is green; the separate `B52481HumanPassRoundProbe` is green (16/16), so the
breakage is specific to the resolution-round join window, not the action round.

---

## 1. Defect (A) — join is side-only and ambassador-only

**Rulebook basis.** Participation is a deliberate, cost-bearing choice of
*which card rotates*:

- `RB:IV/conflict-cards` L574 — characters may rotate to support or oppose a
  conflict during the ACTION round.
- `RB:V` L685 — characters and fleets may rotate to support or oppose.
- `RB:VI/sample-conflict` L755 — participation is a deliberate, cost-bearing
  choice; L757 — a player may simply pass instead.

The code never lets a player name a card for a join.

**Code anchors.**

- `GameAction.java` L124–125:
  ```java
  public static GameAction joinSupport()  { return new GameAction(Type.JOIN_CONFLICT_SUPPORT, null, null); }
  public static GameAction joinOppose()   { return new GameAction(Type.JOIN_CONFLICT_OPPOSE,  null, null); }
  ```
  The `card` field is `null` on every join action ever built.

- `ConflictJoinPickerPanel.java` L94–104 — the panel has exactly three
  buttons: Support, Oppose, Pass. `submitSupport()`/`submitOppose()`
  (L189–204) submit `GameAction.joinSupport()`/`joinOppose()` with no card.

- `RulesEngine.executeJoinConflict` (L1732–1760) — commits only the
  ambassador, plus at most one free fleet under a waiver:
  ```java
  conflict.addParticipant(p, support);
  if (p.getAmbassador() != null && !p.getAmbassador().isFaceDown()) {
      conflict.commitCard(p, p.getAmbassador(), support);
  }
  ```
  There is no code path that commits the joining player's chosen character.

- `RulesEngine.resolveConflict` (L670–679) — totals are committed cards plus
  the ambassador (`if ... !conflict.getCommittedCards(p).contains(p.getAmbassador())`).
  Since join never commits a character, a Diplomacy-1 character like Susan can
  never be among the committed cards and can never contribute to the side.

**Consequence.** The join mechanic exists but only ever moves the ambassador;
any rule interaction that requires a joining character (Diplomacy values,
character-targeted participation restrictions, "support with a character")
cannot work. This is a functional gap in the participation feature, not a
cosmetic one.

## 2. Defect (B) — humans cannot join in the ACTION round

The AI and the human have asymmetric join availability.

**AI path (works):** `AIPlayer.java` L631–635 — when a conflict is live, the
offer builder adds `JOIN_CONFLICT_SUPPORT`/`JOIN_CONFLICT_OPPOSE` for the side
`decideJoinSide` chooses (L264), and `chooseAction` executes them
(L1165–1169). This happens during the ACTION round, through the ordinary
action pipeline. `B54157ActionRoundJoinProbe` pins exactly this.

**Human path (missing):**

- `GameController.openConflictParticipation()` (L1052) opens the human join
  window. Its only production caller is `resolveQueuedConflict` (L1180),
  which runs from `resolveQueuedConflicts()` (L225) — i.e. **after** the
  action round has ended (`runActionPhase()` at L200). The comment at
  L1131–1132 confirms the window is a resolution-time construct.
- `GameController.submitHumanAction` L1561–1565 explicitly drops join actions
  outside the window:
  ```java
  // Join actions are only valid in the explicit conflict decision window;
  // ignore stale/double clicks after the controller has collected a side.
  if (action != null && (action.getType() == GameAction.Type.JOIN_CONFLICT_SUPPORT
          || action.getType() == GameAction.Type.JOIN_CONFLICT_OPPOSE
          || action.getType() == GameAction.Type.ATTACK_CONFLICT_PARTICIPANT)) return;
  ```
  So a human who submits a join in the action round is silently ignored.
- `MainWindow.java` L2824–2839 — `joiningConflict` requires `conflictPhase`
  (CONFLICT or CONFLICT_RESOLUTION) **and** `isWaitingForHumanConflictJoin()`.
  In the ACTION round `conflictPhase` is false, so Support/Oppose never light.

**Consequence.** An AI seat joins a live conflict during its action; the human
seat is not offered the same act in the action round and is only given a
side-pick at resolution. The rulebook grants participation during the ACTION
round to every player, human or not.

## 3. Defect (C) — PASS in the join window hangs the controller

**Code anchors.**

- `GameController.waitForHumanConflictJoin` (L1650–1661) loops on
  `waitingForHumanConflictJoin` with a 200 ms wait and returns
  `pendingHumanConflictJoin`. It can only exit when `submitHumanAction` clears
  the flag.
- `GameController.submitHumanAction` join branch (L1515–1523):
  ```java
  if (waitingForHumanConflictJoin) {
      if (action != null && (action.getType() == GameAction.Type.JOIN_CONFLICT_SUPPORT
              || action.getType() == GameAction.Type.JOIN_CONFLICT_OPPOSE)) {
          pendingHumanConflictJoin = action;
          waitingForHumanConflictJoin = false;
          notifyAll();
      }
      return;
  }
  ```
  PASS is not in the accepted set, so a PASS during the join window falls to
  the `return;` and is swallowed. `waitingForHumanConflictJoin` stays true,
  the wait never returns, and the resolver thread stays blocked — an
  unbounded wait.
- `ConflictJoinPickerPanel.submitPass` (L215–230) already detects this: it
  submits `GameAction.pass()`, then checks `joinWindowStillOpen()` and reports
  "Pass NOT taken: the join window is still waiting (GameController.
  submitHumanAction did not release it)". The panel knows the engine is
  wrong; the engine just never fixes it.
- `MainWindow.java` L2856–2862 carries a **stale B5-4159 comment** claiming
  the opposite: "Pass submits GameAction.pass(), which submitHumanAction
  accepts as a join decline, so this is always a live exit from the wait."
  That is false against L1515–1523; the comment predates the current
  submitHumanAction shape and must be corrected with the fix.

**Probe evidence (fresh run, this session):** `B52481JoinWindowPassProbe` T1 —
"the engine ACCEPTED the decline (window closed): FAIL", "conflict resolution
returned -- no unbounded wait: FAIL", "the conflict is resolved, not abandoned
open: FAIL". T2 (human chooses SUPPORT) is green, so the window itself opens
and SUPPORT works; only the PASS-decline leg is broken. Full output in §5.

---

## 4. Probe evidence (fresh runs, 2026-10-27)

Run from `b5ccg/scratch/diag-out` (working tree compiled `--release 8` with
the staged JDK 25), using the staged
`b5ccg/scratch/jdk-25.0.4.1+1/bin/java.exe`.

`B52481JoinWindowPassProbe` — **exit 1, T1 red (3 of 8)**:

```
B5-2481: can the human decline the conflict join window?
== T1: human declines the conflict join with PASS ==
  [B5-2481] T1: the join window opened for the human seat: PASS
  [B5-2481] T1: the engine ACCEPTED the decline (window closed): FAIL
  [B5-2481] T1: conflict resolution returned -- no unbounded wait: FAIL
  [B5-2481] T1: the conflict is resolved, not abandoned open: FAIL
  [B5-2481] T1: the human never committed to the SUPPORT side: PASS
== T2: control -- human chooses SUPPORT ==
  [B5-2481] T2: the join window opened for the human seat: PASS
  [B5-2481] T2: SUPPORT closed the window: PASS
  [B5-2481] T2: resolution returned: PASS
B5-2481 JOIN-WINDOW PROBE FAILED (3 of 8)
```

`B52481HumanPassRoundProbe` — **exit 0, PASS (16/16)**: the action-round
human pass leg (S1 sponsor-then-pass, S2 pass-every-window, S3 sponsor then
pass to exit) is intact. The breakage is specific to the resolution-round
join window.

---

## 5. The three fixes (for the seed duty to ground on)

The seed branch (`.agent/run-queue.ps1`, B5-0900) prefers a defect that a
report names over a speculative one. Each fix below is a genuine, report-
grounded task; each must add or extend a probe that fails without the change.

1. **Fix (A): join commits the chosen character, not just the ambassador.**
   Let the human join action carry a card; give `ConflictJoinPickerPanel` a
   character choice; `executeJoinConflict` must commit the chosen character
   (subject to `Conflict.canCommitCard` / participation cardTypes) in
   addition to the ambassador; `resolveConflict` then counts it. Probe:
   extend the B5-2481 family with a "join with a Diplomacy-1 character
   (Susan) and assert it contributes to the side total" check that fails
   against the current ambassador-only commit. Scope: `engine, model, ui`
   (GameAction model, RulesEngine/GameController engine, panel UI).

2. **Fix (B): reopen an ACTION-round human participation window matching the
   AI.** Offer the human the same JOIN_CONFLICT_* act during the action round
   that `AIPlayer.decideJoinSide` offers AI seats, and stop
   `submitHumanAction` from dropping a legal join outside the resolution
   window. Probe: an action-round variant of `B54157ActionRoundJoinProbe`
   driven from the human seat (must currently fail because the human join is
   swallowed). Scope: `engine, ui`.

3. **Fix (C): PASS closes the join window.** Accept
   `GameAction.Type.PASS` in the `waitingForHumanConflictJoin` branch of
   `submitHumanAction` (release the wait with a null side), and correct the
   stale B5-4159 comment. Probe: `B52481JoinWindowPassProbe` T1 goes green —
   "the engine ACCEPTED the decline", "conflict resolution returned", "the
   conflict is resolved" all PASS. Reverting the change must make T1 red
   again. Scope: `engine`.

Ordering note: (C) is the smallest and unblocks the probe; (A) and (B) are
independent of each other and of (C) except that (B)'s action-round offer
should not create a second hang (its PASS handling should reuse (C)'s).

---

## 6. Notes

- **Scope of this report.** Diagnosis only. No code was changed; the working
  tree is exactly as it was before this report. The three fixes are seeded as
  OPEN ledger rows, not implemented here.
- **Ledger frontmatter reading.** The seed contract in `run-queue.ps1`
  ($SeedPromptTemplate) instructs the seeding agent to update
  `last_modified_by_llm` / `last_modified_date` **in the ledger frontmatter**.
  `TASK_LEDGER.md` has never had a frontmatter block (confirmed against the
  working tree and `git log --all -p`). This report's seeding pass adds a
  minimal YAML frontmatter block at the very top of `TASK_LEDGER.md` to
  satisfy that instruction; the block is inert to `lint-ledger.ps1`,
  `ledger-query.ps1` and `run-dup-census.ps1`, which only police rows between
  the `| ID |` header and the `Future` paragraph. No existing rows, headers or
  prose are altered; the three new rows are appended in-table in ascending id
  order by `append-ledger.ps1` (B5-0040), one invocation per row.
- **Provenance.** Authored by this agent and self-checked only; NOT
  independently assessed. No different-family reviewer was run in this
  session, so no `assessor_llm` entry is claimed (AGENTS.md section 1).
