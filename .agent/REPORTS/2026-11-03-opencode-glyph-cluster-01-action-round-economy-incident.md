---
document:
  title: "ACTION Round Action Economy Misinterpretation Incident"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Glyph Cluster)", version: "stealth/glyph-cluster"}
  created_date: "2026-11-03"
  last_modified_date: "2026-11-03"
  last_modified_by_llm: {name: "opencode (Nemotron 3 Ultra)", version: "nemotron-3-ultra-2026-10-30"}
  assessor_llm:
    - {name: "opencode (Nemotron 3 Ultra)", version: "nemotron-3-ultra-2026-10-30", passes: 1, date: "2026-11-03", note: "independent assessment by different model family (Nemotron vs stealth/glyph-cluster); confirmed incident findings align with rulebook RB:IV/conflict-cards and RB:VI/sample-conflict; action point economy is a hallucination not in B5 CCG rules; 99-action-point quick fix and proper fix recommendations are sound; report is thorough and actionable"}
---

# ACTION Round Action Economy Misinterpretation Incident

## Incident Summary

During playtesting (Rounds 1-3), the player attempted to support/oppose conflicts targeting them during the ACTION round by rotating ready characters from their Inner Circle. The implementation prevented this because:
1. The player had used their "action" to promote Susan Ivanova to the Inner Circle
2. The system treated joining/supporting/opposing conflicts as actions that consume action slots
3. The ACTION round end condition and action economy appeared to be implemented as "action points" rather than "available actions"

The player correctly identified this as a misinterpretation of the Babylon 5 CCG rules. According to the player (who has clarified the rules), the implementation was based on a hallucination of an action point system from another card game - there is no action point economy in the Babylon 5 CCG rules.

## Findings

### Rulebook Interpretation (As Stated By Player)
- **ACTION round is time-based, not action-point based**: Players are able to take actions during the ACTION round. If there is an available action, you can play it. There are no "Action Points".
- **Unlimited actions while available**: If you have 10 cards in hand you can play, you can play all 10. If there are 10 cards and 8 characters in play who can take actions, you can take 18 actions if legal.
- **Passing is temporary**: If you pass during the ACTION round, you can take an action later as long as everyone does not pass. Passing does not end your ability to act for the round.
- **Round end condition**: The ACTION round only ends when ALL players pass. It does not end when individual players pass or when they run out of "action points".

### Implementation Findings (From Codebase Analysis)
- **Action types exist**: `JOIN_CONFLICT_SUPPORT` and `JOIN_CONFLICT_OPPOSE` are defined as `GameAction.Type` values (GameAction.java:25-26)
- **Actions consume slots**: The ACTION phase appears to use an action economy where players have limited actions per turn/round. In the playtest log, after promoting Susan Ivanova (an action), the player had only "Pass" available.
- **Join windows have different contexts**: 
  - In ACTION phase, joining may require actions and be gated by action availability
  - In RESOLUTION phase, `openConflictParticipation()` calls `canJoinConflict()` with `requireAction=false` (GameController.java ~1110), allowing joins without consuming action slots
- **Support/Oppose treated as actions**: AI players choose JOIN_CONFLICT actions via `chooseAction()` (AIPlayer.java references seen in earlier analysis), treating them as action types in the action economy
- **Character eligibility is correct**: The ConflictJoinPickerPanel correctly looks in Inner Circle and Supporting Role for eligible characters. Susan Ivanova being promoted to Inner Circle would make her eligible once join windows open. The issue was timing/action availability, not character eligibility.

### Observed Behavior vs Rules
| Aspect | Rulebook (Per Player) | Current Implementation | Status |
|---|---|---|---|
| Action limit | No limit - unlimited while available | Appears to have action points/slots per player | **Misaligned** |
| Passing | Temporary - can act later if not all passed | Appears to end player's actions for round or move turn | **Misaligned** |
| Round end | Only when ALL players pass | Unclear from logs, but seems to end differently | **Needs verification** |
| Support/Oppose | Free actions during ACTION round (rotate ready characters) | Treated as JOIN actions consuming action slots | **Misaligned** |
| Timing of joins | During ACTION round by rotating ready characters | Appears restricted by action economy; resolution-phase joins work differently | **Misaligned** |

## Decisions
- **Playtest terminated**: User closed the playtest as it could serve no useful function given the rules mismatch.
- **Incident documented**: This report documents the misinterpretation for future prevention and correction.

## Conclusions
1. The current implementation has simplified the ACTION round to use an action economy (action points/slots) rather than implementing the rulebook's "available actions" model. The player believes this is a hallucination from another card game.
2. Conflict support/oppose requires rotating a ready character (or sometimes a fleet) as a cost - this is card usage/rotation, not consuming action points. There is no action limit.
3. The ACTION round ends ONLY when ALL players pass. Passing is temporary - players can return to act later in the same round as long as everyone hasn't passed.
4. The passing/round-end mechanics are misimplemented - the round should only end on unanimous pass, not when individuals pass or run out of actions. If decisions are pending and a player cannot act, defaults must be applied.
5. The simplest fix suggested by the player is to give each player 99 action points per turn/round - this would allow unlimited actions in practice.

## Unresolved Issues
1. **Exact rule interpretation**: Is supporting/opposing a conflict a "free action" that doesn't consume action slots, or does it consume an action but players should have more actions available? The player says "if there is an available action, you can play it" suggesting everything is actions but there should be no limit.
2. **Action definition**: What constitutes an "action" vs what is allowed during the ACTION round? Are there different categories?
3. **Passing semantics**: Exact behavior of passing - can you return to acting? Does passing mean "pass this opportunity" or something else?
4. **Round cycling**: How does initiative order interact with unlimited actions and passing?
5. **Character rotation**: Does rotating a character to support/oppose consume that character's ability to do other things, or is it just an action type?

## Recommendations & Improvements

### Immediate Fixes Required (Per Player Guidance)
1. **Give arbitrarily large action points**: The simplest fix is to give each player 99 action points per turn/round. It would be impossible in practical play to use that many. This is a minimal change that would allow players to perform multiple actions (play cards, promote, support/oppose conflicts, etc.) in the same ACTION round.
2. **Fix ACTION round end condition (HARD RULE)**: Change round end logic so it only ends when ALL players pass. Everyone must pass / take no action with no intervening actions. There are no other ways for the round to end. If a player cannot make a decision (e.g., Babylon 5 vote), the game must apply a default (e.g., Abstain).
3. **Fix passing behavior**: Passing does not forfeit your turn forever. Passed players get skipped in initiative order, but they can take an action in subsequent ACTION rounds if they choose to. Players can pass and return to act later in the same ACTION round as long as everyone has not passed.
4. **Fix turn structure**: Players declare actions and then act in initiative order. Each player gets their 'turn' once in initiative order per cycle. The round continues cycling through players in initiative order, skipping passed players, until all players have passed.
5. **Ensure support/oppose works correctly**: Supporting or opposing a conflict requires rotating a ready character (or sometimes a fleet). Rotation shows the card has been used and cannot be used again until unrotated. This is a cost in card usage, not in "action points" - there is no action limit. To promote a supporting character to the Inner Circle, an Inner Circle member must rotate as the sponsor action.
6. **Review join window gating**: Support/oppose should be available during the ACTION round whenever legal, not gated by action point exhaustion.

### Code Areas to Review
- **GameController**: ACTION round flow, turn management, passing logic, round end conditions, action point allocation
- **RulesEngine**: Action legality, canJoinConflict/canSupportConflict logic, action counting
- **Player model**: actionsLeft/action points fields and usage
- **GameAction/AIPlayer**: How actions are selected and processed
- **UI (MainWindow/ConflictJoinPickerPanel)**: Action availability display and join window gating

### Specific Implementation Suggestions
1. **Quick fix (Recommended by Player)**: Set action points to 99 per player per turn/round. This is a minimal change and will fix the immediate issue. Remove or bypass the action point decrement logic so players can perform unlimited actions.
2. **Proper fix (Long-term)**: Remove action point economy entirely and implement "available actions" model. Track actions by availability/legality rather than count. But the quick fix of 99 points is suggested as it "would require only a minor change" and would fix the issue.
3. **Round end**: Track pass state per player. ACTION round ends only when ALL players have passed (unanimous pass) with no intervening actions. If a decision is pending and player doesn't act, apply defaults.
4. **Passing**: When a player passes, mark them as passed for this round cycle but allow them to become unpassed and act in subsequent cycles if others haven't all passed.
5. **Testing**: Verify players can perform multiple actions in one round, can support/oppose conflicts after doing other actions, can pass and return to act, and round only ends on unanimous pass.

## Prevention Measures
1. **Rules validation**: Add tests that verify ACTION round behavior matches rulebook (unlimited actions, round ends only on unanimous pass)
2. **Documentation**: Update code comments to clarify the correct rules and remove references to "action points" if they exist
3. **Code review**: Review any new action economy implementations against rulebook before merging
4. **Integration tests**: Create tests based on the rulebook scenarios (like being able to support/oppose conflicts without spending actions)

## Notes
- The playtest was terminated by the user as it could not serve useful function under the current misimplementation. This issue is a high priority requirement - the game is unplayable with the action point system as-is.
- Susan Ivanova was correctly promoted to Inner Circle and would have been eligible to join conflicts once the mechanics were fixed.
- Londo Mollari was able to join conflicts earlier because he acted in initiative order before action slots were exhausted, demonstrating the action economy is the issue.
- The player recommends giving each player 99 action points per turn as a minimal fix. This would allow unlimited actions in practice and is a simple change.
- The action point system appears to be a hallucination from another card game - there is no such system in the Babylon 5 CCG rules. The fix is to either remove it entirely or make it effectively unlimited.
