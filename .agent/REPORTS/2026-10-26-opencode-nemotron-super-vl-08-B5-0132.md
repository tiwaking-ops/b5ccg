---
document:
  title: "B5-0132 - Military conflict participation: Peacekeeping"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL 120B)", version: "nemotron-3.5-super-vl-120b-a12b"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL 120B)", version: "nemotron-3.5-super-vl-120b-a12b"}
  assessor_llm: none
---

# B5-0132 - Military conflict participation: Peacekeeping

## Task

Military conflict participation: Peacekeeping (conf_peacekeeping + de_conf_peacekeeping). Printed text: "Target two players at war. Add half of Babylon 5's influence as support to this conflict (round up)." Requires two warring players as targets. Determine participation: likely INITIATOR_TARGET with multiple targets, FLEET cards? Add participation block. Acceptance: both records have participation matching printed text; RUN_TESTS=1 sh compile.sh green.

## Work Performed

Added `participation` block to both Peacekeeping cards in the card pool:

### Premiere version (conf_peacekeeping)

Added participation object with:
- `players`: "INITIATOR_TARGET"
- `requiresTarget`: true
- `cardTypes`: ["FLEET"]
- `perPlayerQuota`: {"FLEET": 1}
- `leadersIncluded`: true

### Deluxe version (de_conf_peacekeeping)

Same participation block added to match the Premiere text.

## Rationale

The printed text "Target two players at war." declares:
- Targets required (explicit "Target" clause) → players is "INITIATOR_TARGET" (the initiating player selects target players), consistent with Border Raid and Blockade patterns
- `requiresTarget: true` — a target must be declared for the conflict to function
- Military conflict (conflictType: "MILITARY", subtype: "CONFLICT_MILITARY") → cardTypes ["FLEET"], consistent with Border Raid, Blockade, Crusade, and Establish Base patterns
- perPlayerQuota {FLEET: 1} — one fleet per player, consistent with other military conflicts
- leadersIncluded: true — leaders can participate

This matches the pattern established in B5-0129 (Blockade) and B5-0130 (Crusade).

## Files Modified

1. `b5ccg/resources/cards/premiere.json` — Added participation block to conf_peacekeeping
2. `b5ccg/resources/cards/deluxe.json` — Added participation block to de_conf_peacekeeping

## Gate Verdict

**Result**: PASS — All 40 gate classes passed, 0 failed. All 5 tooling probes passed.

**Failing-name set**: Empty (baseline: empty)

## DECISIONS Entry

No rule interpretation required beyond following the established participation pattern. The printed text explicitly declares targets required ("Target two players at war"), so players "INITIATOR_TARGET" with `requiresTarget: true` and FLEET card types is the correct participation block for a military conflict with target requirements.

## Observations

None — all work completed cleanly, gate fully green.

## Workflow State

- **Report filed**: This report
- **Ledger row**: Ready to flip to DONE
- **Claim file**: Ready to delete
