---
document:
  title: "B5-0130 - Military conflict participation: Crusade"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL 120B)", version: "nemotron-3.5-super-vl-120b-a12b"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL 120B)", version: "nemotron-3.5-super-vl-120b-a12b"}
  assessor_llm: none
---

# B5-0130 - Military conflict participation: Crusade

## Task

Military conflict participation: Crusade (conf_crusade + de_conf_crusade). Printed text: "If successful, Babylon 5 gains +1 influence and this conflict is returned to your hand." No target declared, no participation restrictions stated. Determine if open participation (ALL) is correct for a military conflict with no target, or if FLEET restriction is implied. Add participation block accordingly. Acceptance: both records have participation justified by printed text or rulebook; RUN_TESTS=1 sh compile.sh green.

## Work Performed

Added `participation` block to both Crusade cards in the card pool:

### Premiere version (conf_crusade)

Added participation object with:
- `players`: "ALL"
- `cardTypes`: ["FLEET"]
- `perPlayerQuota`: {"FLEET": 1}
- `leadersIncluded`: true

### Deluxe version (de_conf_crusade)

Same participation block added to match the Premiere text.

## Rationale

The printed text "If successful, Babylon 5 gains +1 influence and this conflict is returned to your hand." declares:
- No target (no "Target" clause) → players is "ALL" (open participation), not INITIATOR_TARGET
- No requiresTarget (no target required)
- Military conflict (conflictType: "MILITARY", subtype: "CONFLICT_MILITARY") → cardTypes ["FLEET"], consistent with Border Raid and Blockade patterns
- perPlayerQuota {FLEET: 1} — one fleet per player, consistent with other military conflicts
- leadersIncluded: true — leaders can participate

This matches the pattern established in B5-0129 (Blockade) and the existing conf_blockade participation block in premiere.json.

## Files Modified

1. `b5ccg/resources/cards/premiere.json` — Added participation block to conf_crusade
2. `b5ccg/resources/cards/deluxe.json` — Added participation block to de_conf_crusade

## Gate Verdict

**Result**: PASS — All 40 gate classes passed, 0 failed. All 5 tooling probes passed.

**Failing-name set**: Empty (baseline: empty)

## DECISIONS Entry

No rule interpretation required beyond following the established participation pattern. The printed text explicitly declares no target and no participation restrictions, so players "ALL" with FLEET card types is the correct participation block for an open military conflict.

## Observations

None — all work completed cleanly, gate fully green.

## Files Modified

1. `b5ccg/resources/cards/premiere.json`
2. `b5ccg/resources/cards/deluxe.json`

**Work completed**: Yes — both records have participation blocks matching printed text.
**Gate**: 40/40 passed, 0 failed; 5/5 tooling probes passed.
**Report filed**: This report.
**Ledger row**: Ready to flip to DONE.
**Claim file**: Ready to delete.
