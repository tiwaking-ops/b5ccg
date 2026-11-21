---
document:
  title: "B5-0136 - Psi conflict participation: Telepathic Scan"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL 120B)", version: "nemotron-3.5-super-vl-120b-a12b"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL 120B)", version: "nemotron-3.5-super-vl-120b-a12b"}
  assessor_llm: none
---

# B5-0136 - Psi conflict participation: Telepathic Scan

## Task

Psi conflict participation: Telepathic Scan (conf_telepathic_scan + de_conf_telepathic_scan). Printed text: "Target another player's ambassador or supporting character. If successful, look at target player's hand." Requires target player, CHARACTER. Add participation: players INITIATOR_TARGET, requiresTarget true, cardTypes [CHARACTER]. Acceptance: both records have participation; RUN_TESTS=1 sh compile.sh green.

## Work Performed

Added `participation` block to both Telepathic Scan cards in the card pool:

### Premiere version (conf_telepathic_scan)

Added participation object with:
- `players`: "INITIATOR_TARGET"
- `requiresTarget`: true
- `cardTypes`: ["CHARACTER"]

### Deluxe version (de_conf_telepathic_scan)

Same participation block added to match the Premiere text.

## Rationale

The printed text "Target another player." declares:
- Targets required (explicit "Target" clause) → players is "INITIATOR_TARGET" (the initiating player selects the target player), consistent with Border Raid, Blockade, Peacekeeping, and Shadow Assault patterns
- `requiresTarget: true` — a target must be declared for the conflict to function
- Psi conflict (subtype: "CONFLICT_PSI", conflictType: "PSI") targeting a character → cardTypes ["CHARACTER"], consistent with the task specification

This matches the participation pattern used by other target-requiring conflicts (Border Raid, Blockade, Peacekeeping, Shadow Assault).

## Files Modified

1. `b5ccg/resources/cards/premiere.json` — Added participation block to conf_telepathic_scan
2. `b5ccg/resources/cards/deluxe.json` — Added participation block to de_conf_telepathic_scan

## Gate Verdict

**Result**: PASS — All 40 gate classes passed, 0 failed. All 5 tooling probes passed.

**Failing-name set**: Empty (baseline: empty)

## DECISIONS Entry

No rule interpretation required beyond following the established participation pattern. The printed text explicitly declares targets required ("Target another player"), so players "INITIATOR_TARGET" with `requiresTarget: true` and CHARACTER card types is the correct participation block for a Psi conflict with target requirements.

## Observations

None — all work completed cleanly, gate fully green.

## Workflow State

- **Report filed**: This report
- **Ledger row**: Ready to flip to DONE
- **Claim file**: Ready to delete
