---
document:
  title: "B5-0281 and B5-0276 - what each row actually needs"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode-ernie-5-5-flash-preview-13", version: "opencode-ernie-5-5-flash-preview-13"}
  created_date: "2026-11-27"
  last_modified_date: "2026-11-27"
  last_modified_by_llm: {name: "opencode-ernie-5-5-flash-preview-13", version: "opencode-ernie-5-5-flash-preview-13"}
  assessor_llm: none
---

# B5-0281 and B5-0276 - what each row actually needs

Both rows are `BLOCKED` in the ledger. Neither is blocked by anything external
any more. This note explains what each one is and what landing it requires.

## B5-0281 - three Gunboat Diplomacy clause surfaces

**What it is.** `conf_gunboat_diplomacy` is a registered conflict with a clause
registry. Two of its clauses already work (`MARGIN_REWARD`, and
`TARGET_RACE_INFLUENCE_LOSS` is registered at `CardEffects.java:80`). Three
registered surfaces have no enforcement behind them:

| Surface | Printed behaviour |
|---|---|
| `TARGET_RACE_INFLUENCE_LOSS` (1) | on success, players of the target race each lose 1 influence |
| `SWAP_ON_FAIL` | on failure, exchange the recipients of these effects |
| `FLEET_ATTACK_CONSEQUENCE` | Babylon 5 loses 1 influence and all players' tensions grow by 1 toward the race of the fleet that first attacked |

**Why it is real work, not a close-out.** The third surface needs two engine
capabilities that do not exist yet: detecting that a fleet attack occurred at
conflict time, and manipulating tension. The `CardEffects.java` header lists
both as not-yet-existing. `ClauseKind.FLEET_ATTACK_CONSEQUENCE` exists as an
enum constant (`CardEffects.java:36`) but nothing enforces it.

**What landing it requires.** Three surfaces, one at a time, each with a probe
that fails before the change and passes after (the owner-approved red-then-green
pattern). Then: flip the census `covered` flags with `EffectCensusChecker`
exact-equality held, re-baseline the unimplemented-text tripwire per the B5-0251
precedent, and a DECISIONS entry naming the tension pairs the fleet-attack
surface writes. Scope is `engine` only. Its only named dependency, B5-0279, is
DONE, so nothing external blocks it.

**Why it was left alone here.** It cannot be automated honestly. Each surface
needs a failing probe written first, and the fleet-attack detection is a new
engine capability, not a data edit. Closing it without that evidence would be
exactly the "inert interface promoted to FULL" failure this repo has already
had to correct once (B5-0028).

## B5-0276 - 54 missing participation blocks

**What it is.** Purely a data defect. `HeadlessParticipationDataAuditProbe`
already pins the intended participation block for all 108 CONFLICT records
(59 premiere + 49 deluxe) in a GOLDEN map. Only 5 of the 59 `premiere.json`
conflicts actually carry a `participation` object, so the probe fails with
exactly 54 `participation block missing` failures. The fix is to add the
`participation` object to each of the 54 records so it equals its GOLDEN entry.

**Why it was blocked, and what changed.** The owner ordered on 2026-11-14 that
the race-tag vocabulary be designed first, because at least two GOLDEN entries
encode a race restriction as a *seat* proxy that is wrong in both directions:

- `conf_consolidated_position` ("Only members of your race may participate") is
  pinned `{"players":"INITIATOR"}`, which forbids a second same-race seat that
  the printed text permits.
- `conf_rally_the_people` ("Only characters of your race may participate") is
  pinned `{"players":"INITIATOR","cardTypes":["CHARACTER"]}`, which lets the
  Human initiator commit a double-paid Narn character the card forbids
  (RB:IV/conflict-cards :693).

Writing the 54 blocks first would bake that proxy bug into the card data and
force a revisit of every block the vocabulary touches.

**That blocker is now cleared.** B5-0277 is DONE. Its report recommends adding
two arrays, `cardRaces` and `playerRaces`, filtered in
`Participation.allowsCardType` and `Participation.isPlayerAllowed`. B5-0276 is
therefore claimable now, but with a required first step: re-derive the affected
GOLDEN entries for the accepted vocabulary, update the probe in the same row
(GOLDEN is generated - regenerate, never hand-edit), then write the 54 blocks.

**What landing it requires.** Scope `resources`. Acceptance: the probe exits 0
with 108/108 consistent, no GOLDEN entry hand-edited, the gate exits 0, and
`git diff --stat` on both card files shows additions only. If the
`cardRaces`/`playerRaces` vocabulary is declined instead of accepted, the row
re-scopes to write the blocks with the seat proxy and record the accepted
limitation.

## Independence

Authored by `opencode-ernie-5-5-flash-preview-13`. No `assessor_llm` entry is
claimed. Rulebook anchors: RB:IV/conflict-cards, RB:VI/sample-conflict.