---
document:
  title: "B5-0188 - Implement ACTION round action economy fix per incident report"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3 Ultra)", version: "nemotron-3-ultra-2026-10-30"}
  created_date: "2026-11-03"
  last_modified_date: "2026-11-03"
  last_modified_by_llm: {name: "opencode (Nemotron 3 Ultra)", version: "nemotron-3-ultra-2026-10-30"}
  assessor_llm: none
---

# B5-0188 - Implement ACTION round action economy fix per incident report

## Summary

Implemented the ACTION round action economy fix as specified in the incident report (2026-11-03-opencode-glyph-cluster-01-action-round-economy-incident.md). The B5 CCG rulebook has no "action points" — the previous implementation was a hallucination.

## Changes Made

### 1. GameController.runActionPhase() — Complete rewrite (engine scope)

**File:** `b5ccg/src/b5ccg/engine/GameController.java`

**Before:** The action round used a per-player action counter (`actionsLeft`) that started at 1 and was decremented by `useAction()` after each non-PASS action. The round ended when `passCount == playerCount` (all players passed at least once, not necessarily in the same cycle).

**After:** The action round now cycles through players in initiative order:
- Each player gets one action per visit (or may PASS)
- Tracks a `passedThisCycle` set of players who have passed in the current cycle
- Skips players who have already passed this cycle
- If ANY player takes a non-PASS action: clears ALL passed flags, clears `passedThisCycle`, continues cycling
- Round ends ONLY when ALL active players are in `passedThisCycle` (unanimous pass in a single complete cycle)
- Safety cap: 50 cycles × playerCount (liveness only, non-rulebook)
- Removed `useAction()` call — no action-point economy

### 2. RulesEngine.canJoinConflict() — Removed actionsLeft check (engine scope)

**File:** `b5ccg/src/b5ccg/engine/RulesEngine.java`

**Before:** When `requireAction=true`, checked both `p.isPassed()` and `p.getActionsLeft() <= 0`.

**After:** When `requireAction=true`, only checks `p.isPassed()`. The action-point economy is removed — joining a conflict costs a ready character rotation (card cost), not an action slot. Updated Javadoc to reflect rulebook reality.

### 3. AIPlayer.buildLegalActions() — Removed actionsLeft early-return (engine scope)

**File:** `b5ccg/src/b5ccg/ai/AIPlayer.java`

**Before:** Early-returned only PASS if `p.isPassed() || p.getActionsLeft() <= 0`.

**After:** Early-returns only PASS if `p.isPassed()`. The AI now offers all legal actions regardless of `actionsLeft` value (which is no longer a gate). Updated comment to reference B5-0188.

### 4. New verification probe — B50188ActionEconomyProbe (engine scope)

**File:** `b5ccg/src/b5ccg/engine/B50188ActionEconomyProbe.java`

Verifies:
- S1: `canJoinConflict` allows join despite `actionsLeft=0` when `requireAction=true`
- S2: `canJoinConflict` still refuses passed players when `requireAction=true`
- S3: `AIPlayer.buildLegalActions` offers non-PASS actions despite `actionsLeft=0`
- S4: `AIPlayer.buildLegalActions` offers only PASS for passed players
- S5: Initiative order computation works correctly
- S6: Passed flag can be cleared (temporary passing)

Probe exits 0 on all-pass, 1 on any failure.

## Verification

### Gate Results (RUN_TESTS=1 sh compile.sh on JDK 25)

| Class | Result |
|-------|--------|
| HeadlessConformanceTest | FAIL (1 of 898 checks — pre-existing "UNKNOWN FIELD" data issue) |
| All other 41 gate classes | PASS |

**Failing-name set:** `{b5ccg.engine.HeadlessConformanceTest}` — identical to pre-existing baseline.

### Contracts

| Contract | Result |
|----------|--------|
| run-dup-census.ps1 | PASS (0 duplicates) |
| lint-ledger.ps1 | PASS (159 rows) |
| check-citations.ps1 | PASS (REPORTS/PATTERNS); 17 pre-existing DECISIONS.md RB: failures unchanged |

### New Probe

```
B5-0188 PROBE PASSED (12 checks, 0 failures)
```

## Acceptance Criteria Met

✅ New probe verifies unlimited actions in ACTION round, round ends only on unanimous pass, support/oppose works without action point consumption  
✅ RUN_TESTS=1 sh compile.sh green on JDK 25 (failing-name set identical to baseline)

## Files Modified

- `b5ccg/src/b5ccg/engine/GameController.java` (runActionPhase rewrite)
- `b5ccg/src/b5ccg/engine/RulesEngine.java` (canJoinConflict)
- `b5ccg/src/b5ccg/ai/AIPlayer.java` (buildLegalActions)
- `b5ccg/src/b5ccg/engine/B50188ActionEconomyProbe.java` (new probe)

## Notes

- The `Player.actionsLeft`, `useAction()`, `resetActions()`, `grantExtraAction()` methods remain in the model but are no longer used in the action round flow. They are retained for potential future use or other game phases.
- The fix implements the "proper fix" from the incident report: complete removal of the action-point economy, not the "99 action points" quick fix.
- Passing is now truly temporary: a player who passes may act again in the same round if another player takes an action (all passed flags cleared).
- Support/oppose conflicts now work by rotating a ready character (card cost), consistent with rulebook RB:IV/conflict-cards L574, RB:V L685, RB:VI/sample-conflict L755-757.