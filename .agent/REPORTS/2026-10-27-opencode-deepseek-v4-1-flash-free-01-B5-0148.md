---
document:
  title: "Playtest repair: Initiate Conflict could not be clicked in the conflict round"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (DeepSeek V4.1 Flash Free)", version: "deepseek-v4-1-flash-free-01", family: "DeepSeek"}
  created_date: "2026-10-27"
  last_modified_date: "2026-10-27"
  last_modified_by_llm: {name: "opencode (DeepSeek V4.1 Flash Free)", version: "deepseek-v4-1-flash-free-01"}
  assessor_llm: []
  advisory_review:
    - {reviewer: "subagent poor-claude", date: "2026-10-27", family: "UNVERIFIED - the agent id says claude but the harness did not report the model id", independence: "different agent id, family not verifiable, therefore NOT recorded as assessor_llm and NOT counted as an independent assessment", verdict: "no verdict token returned; no defect found in the patched code, four concerns about what the report claims", disposition: "two concerns acted on: the test's reflection-set wait flags are now stated plainly, and the rule basis is narrowed to the exact rulebook sentence plus the note that card-by-card target requirement is the codebase's encoding; one concern (an alleged second engine-side defect) is not supported by the registers or HEAD and is recorded in section 6 instead; the fourth (test proves dispatch, not the full round) is conceded in section 3"}
  unassessed_revision:
    - {author_llm: {name: "opencode (DeepSeek V4.1 Flash Free)", version: "deepseek-v4-1-flash-free-01"}, date: "2026-10-27", change: "initial report", note: "authored and self-checked only; NOT independently assessed. The one review obtained was same-vendor-unknown-family and is recorded as advisory_review, not assessor_llm."}
---

# B5-0148 - Human could not declare a conflict ("the Initiate Conflict button does not work")

**Reported by the owner (playtest).** Playing the human faction, no conflict could be
initiated: the Initiate Conflict button never lit.

## 1. What was actually wrong

Two separate defects, both in `b5ccg/src/b5ccg/ui/MainWindow.java`, both about the
difference between what the UI **displayed** and what it had **recorded**.

**(a) The displayed target was not the recorded target (the reported bug).**
`applyCardSelection` rebuilt the target dropdown with its listener suppressed
(`targetSelectorPopulating`) and then left the combo on whatever index Swing
auto-selected. For a conflict that does not require a target, the list starts with
`"(no target)"`, so the combobox *showed* `(no target)` while `noTargetChosen` stayed
`false` and `selectedTarget` stayed `null`. `updatePlayInitiateButtons` requires
`targetChosen = (selectedTarget != null || noTargetChosen)`, so `targetReady` was false
and the button stayed dark - for a declaration the engine would have accepted.

Measured before the fix with a headless Swing probe, selecting a no-target conflict:
`target shown=(no target) selectedTarget=null noTargetChosen=false ... initiateEnabled=false`
(2 of 7 probe checks failed).

**(b) The rebuilt conflict picker claimed a selection nobody had made.**
`refreshConflictPicker` repopulated `conflictPickerSelector` on every `refresh()` and let
the combo auto-select index 0. The picker then displayed a conflict as "chosen" while
`selectedCard` was still `null`; a human clicking the item already displayed got no
selection change, so the card was never selected.

Note on scope: the declaration window itself is not a defect at HEAD. Declarations belong
to the CONFLICT round (`RB:III/conflict-round`, rulebook lines 368-374), and
`GameController.runConflictRound()` / `waitForHumanConflictDeclaration()` already open
that window and set the wait flag. Line 374 is explicit about what the window asks for:
"any further required details (such as the target of the conflict) must be declared at
this time. E.g., the 'Kidnapping conflict' targets a specific opposing character who must
be named when the conflict is revealed." So a target is required exactly for the conflicts
whose own printed text requires one; which ones those are is a per-card fact, and
`Participation.isRequiresTarget()` is this codebase's encoding of it (the rulebook does
not enumerate cards). The defect was the UI enablement, not the window. The UI fix is
nevertheless dependent on that engine window existing - without a CONFLICT-round
declaration wait, `updatePlayInitiateButtons` would keep `myTurn` false and no UI default
could light the button.

## 2. The repair

* `MainWindow.applyCardSelection(Card, boolean)`, conflict branch: the selection shown in
  the dropdown is now the selection recorded. A conflict whose `Participation` does not
  ask for a target gets `"(no target)"` at index 0 **and** `noTargetChosen = true`, with
  opponent names still listed below it for a human who wants to name one. A
  `requiresTarget` conflict gets **no** default (`setSelectedIndex(-1)`) - an
  auto-highlighted first opponent would read as a choice the human never made. The
  status line states which case applies.
* `MainWindow.refreshConflictPicker()`: the displayed index is derived from the live
  `selectedCard` (falling back to the picker's own last index), and `-1` when nothing is
  chosen, so a rebuilt picker no longer displays an unpicked card as chosen.

No engine change. `RulesEngine.canInitiateConflict` and the dispatch path in
`initiateOnly()` are untouched; the button now simply becomes clickable when the engine
already agreed the declaration was legal.

## 3. Regression test

New `b5ccg/src/b5ccg/ui/MainWindowConflictInitiateControlTest.java`, 12 checks, three
cases:

1. a no-target conflict is declarable the moment it is selected (displayed `(no target)`
   is the recorded choice, Initiate lights, clicking it dispatches
   `INITIATE_CONFLICT` with a null target);
2. a `requiresTarget` conflict shows nothing as chosen, stays dark until an opponent is
   picked, then dispatches that opponent;
3. a freshly rebuilt conflict picker reports no selection (`getSelectedIndex() == -1`)
   and picking an item selects that card.

It reads the private `NO_TARGET_ITEM` constant by reflection rather than duplicating the
literal, so a wording change cannot silently separate the test from the control.

**What it proves, and what it does not.** It drives the shipped controls on a real
`MainWindow` over a real `GameController` and asserts on the real `pendingHumanAction`, so
it pins the outbound dispatch path end to end. It does **not** exercise the engine's
declaration thread: `openDeclarationWindow()` sets `waitingForHuman` and
`waitingForHumanConflictDeclaration` by reflection rather than by entering
`waitForHumanConflictDeclaration()` and letting a resolver thread block. It is therefore a
UI-control test, not an integration test of the whole conflict round; the engine window is
covered separately by the gate's conflict probes. Consequence: a bug in the thread that
opens the window would not be caught here.

**The test fails without the fix.** Checked by mutating a throwaway copy of the source tree
(working tree untouched):

* deleting `noTargetChosen = true;` from the no-target branch (the exact reported defect):
  **3 of 12 checks fail** - "displayed '(no target)' is recorded as the choice", "Initiate
  lights", "clicking Initiate declares the conflict";
* restoring the picker's old auto-selected index 0: **1 of 12 checks fails** - "picker
  claims no selection before the human picks".

Wired into `b5ccg/compile.sh` `GATE_CLASSES` (the UI-suite count in the surrounding
comment moves from five to six).

## 4. Gate evidence

`RUN_TESTS=1 sh compile.sh` under the staged JDK 25 (`--release 8`), 2026-10-27:

```
Build: ✓ successful (243 sources, 679 classes)
Verification: Summary: 41 passed, 0 failed (of 41 gate classes run)   exit 0
  b5ccg.ui.MainWindowConflictInitiateControlTest   2719ms   PASS
Tooling probes (B5-0044): 5 passed, 0 failed
```

Failing-name set: empty. Compared by failing-name set per `AGENTS.md` §4, not by count.

`.agent/tools/check-citations.ps1` is **red on this tree**, on six citations at
`docs/DECISIONS.md` lines 2997, 3003, 3061, 3076, 3151 and 3166 - all pre-existing and
untouched by this row (`RB:III/conflict-participation` and `RB:IV/targeting-conflicts` are
not in `docs/RULE_INDEX.md`). The citation this row adds, `RB:III/conflict-round`
(rulebook lines 366-375), resolves. The pre-existing six are recorded here, not repaired:
they belong to the rows that wrote them. `.agent/tools/lint-ledger.ps1` PASSes (130 rows).

## 5. Scope and files

| File | Change |
|---|---|
| `b5ccg/src/b5ccg/ui/MainWindow.java` | `applyCardSelection` conflict branch; `refreshConflictPicker` |
| `b5ccg/src/b5ccg/ui/MainWindowConflictInitiateControlTest.java` | new regression test |
| `b5ccg/compile.sh` | gate class list + comment count |
| `docs/DECISIONS.md` | B5-0148 entry |
| `.agent/TASK_LEDGER.md` | B5-0148 row |

Scopes touched: `ui/` and `tooling/`. No other live claim held either scope; the only
claim file present on 2026-10-27 is the stale `B5-0103.json` on `resources`. No claim file
was created for this row because the work was a single interactive session on an owner
report rather than a ledger-queued task - recorded here rather than implied.

## 6. Not done / open

* `MainWindowAttackControlTest` is still not in `GATE_CLASSES` (pre-existing; out of this
  row's scope).
* The playtest path was exercised through the window's own controls in a fixture, not by a
  full human-vs-AI game. A live playtest confirmation from the owner is the remaining
  check that this is gone in the shipped flow.
* No independent assessment. This report is single-model (DeepSeek family) and labelled
  `unassessed_revision`; a verifiable different-family reviewer is still outstanding per
  `AGENTS.md` §1. The one review obtained (`poor-claude`) is recorded as `advisory_review`
  with its family marked unverified, and is not counted.
* **Register gap is not a gap:** `B5-4163` is cited in ten code comments for the
  CONFLICT-round declaration work this fix depends on, but it is **not** a missing local
  row. It comes from the forked project `C:\temp\projects\Babylon5CCGGameDesign`, where
  it is a real claim (`.agent/REPORTS/2026-10-14-opencode (hy3-free)-B5-4163.md` and
  `fix_b54163.py`). This fork's `AGENTS.md` §2 reuses the legacy 4xxx IDs in comments
  without re-registering them; that is existing practice, not something this row should
  fix. The earlier "needs a docs/ row" note was mistaken and is retracted here.
