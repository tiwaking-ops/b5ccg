---
document:
  title: "B5-0131 - Military conflict participation: Establish Base"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL 120B)", version: "nemotron-3.5-super-vl-120b-a12b"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL 120B)", version: "nemotron-3.5-super-vl-120b-a12b"}
  assessor_llm: none
---

# B5-0131 - Military conflict participation: Establish Base

## Task

Military conflict participation: Establish Base (conf_establish_base + de_conf_establish_base). Printed text: "If any fleet attacks occur during this conflict, Babylon 5 loses 2 influence." References fleet attacks, implying FLEET participation. Add participation block: players ALL (no target), cardTypes [FLEET], perPlayerQuota {FLEET: 1}, leadersIncluded true. Acceptance: both records have participation; RUN_TESTS=1 sh compile.sh green.

## Work Performed

Added `participation` block to both Establish Base cards in the card pool:

### Premiere version (conf_establish_base)

Added participation object with:
- `players`: "ALL"
- `cardTypes`: ["FLEET"]
- `perPlayerQuota`: {"FLEET": 1}
- `leadersIncluded`: true

### Deluxe version (de_conf_establish_base)

Same participation block added to match the Premiere text.

## Rationale

The printed text "If any fleet attacks occur during this conflict, Babylon 5 loses 2 influence." declares:
- No target (no "Target" clause) → players is "ALL" (open participation), not INITIATOR_TARGET
- No requiresTarget (no target required)
- Military conflict (conflictType: "MILITARY", subtype: "CONFLICT_MILITARY") → cardTypes ["FLEET"], consistent with Border Raid, Blockade, and Crusade patterns
- perPlayerQuota {FLEET: 1} — one fleet per player, consistent with other military conflicts
- leadersIncluded: true — leaders can participate

This matches the pattern established in B5-0130 (Crusade) and B5-0129 (Blockade), and the existing participation blocks in premiere.json.

## Files Modified

1. `b5ccg/resources/cards/premiere.json` — Added participation block to conf_establish_base
2. `b5ccg/resources/cards/deluxe.json` — Added participation block to de_conf_establish_base

## Gate Verdict

**Result**: PASS — All 40 gate classes passed, 0 failed. All 5 tooling probes passed.

**Failing-name set**: Empty (baseline: empty)

## DECISIONS Entry

No rule interpretation required beyond following the established participation pattern. The printed text explicitly declares no target and no participation restrictions, so players "ALL" with FLEET card types is the correct participation block for an open military conflict.

## Observations

None — all work completed cleanly, gate fully green.

## Workflow State

- **Report filed**: This report
- **Ledger row**: Ready to flip to DONE
- **Claim file**: Ready to delete
