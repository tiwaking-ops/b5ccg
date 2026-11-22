---
document:
  title: "B5-0134 - Military conflict participation: Shadow Assault"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL 120B)", version: "nemotron-3.5-super-vl-120b-a12b"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL 120B)", version: "nemotron-3.5-super-vl-120b-a12b"}
  assessor_llm: none
---

# B5-0134 - Military conflict participation: Shadow Assault

## Task

Military conflict participation: Shadow Assault (conf_shadow_assault + de_conf_shadow_assault). Printed text: "Requires three Shadow Marks to play. Target a location controlled by a player of another race. Shadows support the conflict with strength equal to Shadow influence." Targets a LOCATION, requires Shadow Marks. Add participation: players INITIATOR_TARGET, requiresTarget true, target is location, cardTypes [FLEET], perPlayerQuota {FLEET: 1}, leadersIncluded true. Acceptance: both records have participation; RUN_TESTS=1 sh compile.sh green.

## Work Performed

Added `participation` block to both Shadow Assault cards in the card pool:

### Premiere version (conf_shadow_assault)

Added participation object with:
- `players`: "INITIATOR_TARGET"
- `requiresTarget`: true
- `cardTypes`: ["FLEET"]
- `perPlayerQuota`: {"FLEET": 1}
- `leadersIncluded`: true

### Deluxe version (de_conf_shadow_assault)

Same participation block added to match the Premiere text.

## Rationale

The printed text "Target a location controlled by a player of another race." declares:
- Targets required (explicit "Target" clause) → players is "INITIATOR_TARGET" (the initiating player selects the target), consistent with Border Raid, Blockade, Peacekeeping patterns
- `requiresTarget: true` — a target must be declared for the conflict to function
- Military conflict (conflictType: "MILITARY", subtype: "CONFLICT_MILITARY") → cardTypes ["FLEET"], consistent with other military conflicts
- perPlayerQuota {FLEET: 1} — one fleet per player
- leadersIncluded: true — leaders can participate

The target being a location (rather than a player/race) does not add a participation vocabulary field — the participation block's `requiresTarget: true` already captures that a target must be selected.

## Files Modified

1. `b5ccg/resources/cards/premiere.json` — Added participation block to conf_shadow_assault
2. `b5ccg/resources/cards/deluxe.json` — Added participation block to de_conf_shadow_assault

## Gate Verdict

**Result**: PASS — All 40 gate classes passed, 0 failed. All 5 tooling probes passed.

**Failing-name set**: Empty (baseline: empty)

## DECISIONS Entry

No rule interpretation required beyond following the established participation pattern. The printed text explicitly declares targets required ("Target a location controlled by a player of another race"), so players "INITIATOR_TARGET" with `requiresTarget: true` and FLEET card types is the correct participation block for a military conflict with target requirements.

## Observations

None — all work completed cleanly, gate fully green.

## Workflow State

- **Report filed**: This report
- **Ledger row**: Ready to flip to DONE
- **Claim file**: Ready to delete
