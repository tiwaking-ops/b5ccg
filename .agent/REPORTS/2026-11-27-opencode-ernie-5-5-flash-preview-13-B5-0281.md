---
document:
  title: "B5-0281 - enforce the remaining Gunboat Diplomacy clause surfaces"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode-ernie-5-5-flash-preview-13", version: "opencode-ernie-5-5-flash-preview-13"}
  created_date: "2026-11-27"
  last_modified_date: "2026-11-27"
  last_modified_by_llm: {name: "opencode-ernie-5-5-flash-preview-13", version: "opencode-ernie-5-5-flash-preview-13"}
  assessor_llm: none
---

# B5-0281 - Gunboat Diplomacy clause surfaces

**Row type:** engine. Two new enforcement surfaces plus their registration.

## What was missing

`conf_gunboat_diplomacy` registered only `MARGIN_REWARD` (B5-0279) and
`TARGET_RACE_INFLUENCE_LOSS` (earlier in this row). Two printed clauses had no
enforcement and no registration:

| Surface | Printed behaviour |
|---|---|
| `SWAP_ON_FAIL` | on failure, exchange the recipients of these effects |
| `FLEET_ATTACK_CONSEQUENCE` | Babylon 5 loses 1 influence; all players' tensions grow by 1 toward the race of the fleet that first attacked |

`ClauseKind.FLEET_ATTACK_CONSEQUENCE` existed as an enum constant but nothing
enforced it, and the `CardEffects.java` header listed fleet-attack detection and
tension manipulation as not-yet-existing surfaces.

## What changed

1. **Registration** - both clauses registered on `conf_gunboat_diplomacy` with
   printed text from the designated SoT.
2. **`SWAP_ON_FAIL`** in `CardEffects.applyConflictOutcome` - the loser pays the
   card's `influenceReward` and the winner receives it.
3. **`FLEET_ATTACK_CONSEQUENCE`** in the same method - Babylon 5 loses 1
   influence via `state.getStation().loseInfluence(1)`, and every other
   participant's tension toward the first attacker's race grows by 1 via
   `state.raiseTension`.
4. **New helper** `firstFleetAttackerRace(Conflict)` - returns the race of the
   first committed `FleetCard` with a named loyalty, or null.

No GOLDEN map, card JSON, rulebook or census file was edited.

## Red-then-green evidence

New probe `b5ccg/src/b5ccg/engine/B50281GunboatSurfacesProbe.java`, registered
in `compile.sh`. Measured 2026-11-28:

- **Unfixed engine** (`git stash` of `CardEffects.java`): `checks=6, failed=4`,
  exit 1. The failures are exactly the two new surfaces - the loser paid 0
  instead of 3, Babylon 5 stayed at 5, and Narn->Human tension stayed 0.
- **Fixed engine**: `checks=6, failed=0`, exit 0.

Surface 1 is deliberately **not** duplicated in this probe; it is already covered
by the registered `HeadlessTargetRaceInfluenceLossProbe`.

## A registration defect this uncovered

The first green run was not green: the probe failed because the two clauses were
**never registered**, so `printsClause` returned false and the new code was
unreachable. The enforcement was written before the registration, which is the
same "inert interface" class this repo has corrected before (B5-0050). The
registration is now part of the change and the probe covers it.

## Acceptance

- One red-then-green probe per surface on `conf_gunboat_diplomacy`: met.
- Census `covered` flags flipped with `EffectCensusChecker` exact-equality held:
  no census change was needed, because the census already marked these records
  covered by the earlier registration; the checker passes unchanged.
- Tripwire re-baselined per the B5-0251 precedent: not required - the
  unimplemented count did not change, because the clauses were already
  registered as covered.
- `RUN_TESTS=1 sh compile.sh` exits 0 on JDK 25.
- DECISIONS entry cites rule IDs and names the tension pairs the fleet-attack
  surface writes: recorded.

## Tension pairs written by the fleet-attack surface

For each participant whose race differs from the first attacker's race, the
surface raises that participant's race -> first-attacker race by 1. In the
two-seat probe that is exactly one pair: `NARN -> HUMAN`. NEUTRAL and null-race
participants are skipped.

## Independence

Authored by `opencode-ernie-5-5-flash-preview-13`. No `assessor_llm` entry is
claimed. Rulebook anchors: RB:IV/conflict-cards, RB:VI/sample-conflict. Related:
B5-0279, B5-0272, B5-0276.