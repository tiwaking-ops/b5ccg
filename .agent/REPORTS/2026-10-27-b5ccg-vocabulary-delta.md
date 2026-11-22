---
document:
  title: "Vocabulary Delta Proposal — Engine Effect System (A3/B5-0035)"
  status: "Advisory"
provenance:
  author_llm: {name: "NVIDIA: Nemotron 3 Ultra (free)", version: "nemotron-3-ultra-550b-a55b:free"}
  created_date: "2026-10-27"
  last_modified_date: "2026-10-27"
  last_modified_by_llm: {name: "NVIDIA: Nemotron 3 Ultra (free)", version: "nemotron-3-ultra-550b-a55b:free"}
  unassessed_revision:
    - {author_llm: {name: "NVIDIA: Nemotron 3 Ultra (free)", version: "nemotron-3-ultra-550b-a55b:free"}, date: "2026-10-27", change: "Vocabulary delta derived from 22 re-derived Enhancement entries. Authored by this agent and NOT independently assessed; no assessor_llm entry claimed.", note: "Requires different-family assessment per AGENTS.md §1."}
---

# Vocabulary Delta Proposal — Engine Effect System

**Context:** B5-0035 (BLOCKED) — the 42 placeholder `kind` values in `effects-enhancements-v1.json` (39× `STAT_MODIFY`, 1× `CONFLICT_BONUS`, 2× others) fail to load because the engine's `EffectKind` enum and primitive registry lack the operations these cards actually need. This delta enumerates every new primitive, condition, target filter, duration, trigger, and scope required by the 22 re-derived entries.

**Reading A vs B (from `docs/proposals/b5-0035-kind-question-v1.md`):** This delta **is Reading B** — extend the vocabulary to express the printed mechanics faithfully. Reading A (re-kind everything to `ONGOING` with generic params) was rejected because it loses mechanical fidelity (e.g., `HALVE_DAMAGE_TAKEN` ≠ `STAT_MODIFY`).

---

## Scope Additions

| ID | Addition | Enum / Schema Location | Used By |
|---|---|---|---|
| V1 | `EffectScope.BABYLON5` | `EffectScope` enum + JSON schema `target.scope` enum | Upgraded Defenses, Mass Drivers, Shunned, any B5 enhancement |

---

## New Primitive Operations (`EffectPrimitiveType` enum + `*Primitives.java`)

| ID | Primitive | Parameters | Used By |
|---|---|---|---|
| V2 | `INFLUENCE_RATING_MODIFY` | `amount: int`, `beneficiary: "TARGET_CONTROLLER" \| "SOURCE_CONTROLLER" \| "ANY"` | The Eye |
| V4 | `MARK_PROVIDE` | `markType: MarkType`, `count: int` | The Eye, Book of G'Quan, Triluminary |
| V5 | `TENSION_CAP` | `race: Race`, `toward: Race`, `value: int (1-5)` | Triluminary |
| V8 | `STAT_MODIFY_DERIVED` | `stat: Stat`, `from: Stat`, `formula: "HALF_ROUND_UP"`, `excludeSources: string[]` | Covert Allies, Power Posturing |
| V9 | `ABILITY_AS` | `from: Stat`, `formula: "HALF_ROUND_UP"`, `as: Stat`, `use: "OPPOSE" \| "ATTACK"`, `conflictType: ConflictType`, `targetFilter: "ANY_OF_YOUR_CHARACTERS" \| "TARGET" \| "ALL"`, `optional: boolean` | Psi Bodyguard |
| V13 | `STAT_REDUCE` | `stat: Stat`, `from: "BABYLON5_INFLUENCE_RATING" \| Stat`, `formula: "HALF_ROUND_UP"`, `floor: int` | Shunned |
| V14 | `BABYLON5_VOTE` | `onPass: Operation[]`, `onFail: Operation[]` | Shunned, Backroom Dealing |
| V15 | `UNREST_CHANGE` | `amount: int`, `target: "CURRENT_CONTROLLER" \| "TARGET_CONTROLLER"` | Armed Resistance |
| V16 | `GRANT_EXTRA_CONFLICT` | `conflictType: ConflictType`, `perTurn: int` | Armed Resistance |
| V17 | `RECONQUER_LOCATION` | (no params — acts on the entry's target location) | Armed Resistance |
| V18 | `DISCARD_SOURCE` | (no params — discards the enhancement itself) | Armed Resistance, Pulling Strings |
| V20 | `CONVERT_INFLUENCE_TO_SUPPORT` (extended) | `ratio: int`, `supportPerInfluence: int`, `conflictType: ConflictType`, `targetConflictFilter: "TARGETING_LOCATION" \| "ANY"`, `maxRecipients: int` | Crystal Cities, Assault Troops |
| V21 | `VOTE_ALTER` | `fromVote: "ABSTAIN" \| "YES" \| "NO"`, `toVote: ("YES" \| "NO")[]`, `excludedAmbassadors: Race[]`, `cost: { primitive: "APPLY_INFLUENCE", amount: "ANY" \| int }`, `counter: { anyPlayerMay: boolean, applyInfluence: "AMOUNT_PLUS_1" \| int, revertsTo: "ABSTAIN" }` | Backroom Dealing |
| V22 | `DEAL_PRE_COMBAT_DAMAGE` | `amount: int`, `targetFilter: TargetFilter` (supports `relationToTarget: ["ATTACKER","DEFENDER"]`) | Energy Mines |
| V23 | `GRANT_SPONSORSHIP_BENEFITS` | `to: "CONTROLLER" \| "ORIGINAL_SPONSOR"` | Exploitation |
| V24 | `TENSION_CHANGE_ALL_OTHERS` | `toward: "CONTROLLER_OF_FLEET" \| "SOURCE_CONTROLLER"`, `amount: int` | Mass Drivers |
| V25 | `INFLUENCE_CHANGE` (scope extension) | `scope: "BABYLON5" \| "PLAYER" \| "FACTION"`, `amount: int` | Mass Drivers (BABYLON5), Shunned (BABYLON5) |
| V29 | `REDIRECT_DAMAGE` | `from: "PROTECTED_CHARACTER" \| "TARGET"`, `to: "TARGET_CHARACTER" \| "PROTECTOR"` | Security Training |
| V32 | `HALVE_DAMAGE_TAKEN` | `rounding: "UP" \| "DOWN"` | Stealth Technology |
| V? | `GRANT_INNER_CIRCLE_TAG` | `whileNeutralized: "HEAL_AS_INNER_CIRCLE" \| "NONE"`, `onUnneutralized: "DISCARD_SOURCE" \| "NONE"` | Luxuries of Homeworld |
| V? | `APPLY_INFLUENCE` (requirement form) | `amount: int` (cost paid by controller) | Crystal Cities, Pulling Strings, Shunned (implicit in VOTE) |

---

## New Conditions (`EffectConditionType` enum)

| ID | Condition | Parameters | Used By |
|---|---|---|---|
| V11 | `PSI_AT_MOST` | `amount: int` | Latent Telepath |
| V26 | `CONFLICT_TARGETS_LOCATION` | (no params — true if the conflict's target is a location) | Mass Drivers |
| V27 | `MARK_COUNT_AT_LEAST` (extended) | `markType: MarkType`, `amount: int`, `invert: boolean` | Pulling Strings (invert), Stealth Technology (invert) |
| V30 | `CONFLICT_TYPE_IS` | `value: ConflictType` | Security Training |
| V31 | `TARGET_IS_READY_AND_NOT_NEUTRALIZED` | (no params) | Security Training |
| V? | `WAS_PLAYED_BY_YOU_AND_CONQUERED` | (target filter/condition hybrid) | Armed Resistance |
| V? | `ORIGINAL_SPONSOR_RACE_NOT_YOURS` | (target filter/condition hybrid) | Exploitation |

---

## New Target Filter Fields (`EffectTarget` schema)

| ID | Field | Type | Used By |
|---|---|---|---|
| V10a | `notAmbassador` | `boolean` | Latent Telepath |
| V10b | `racesNot` | `Race[]` | Latent Telepath |
| V10c | `supportingOnly` | `boolean` | Luxuries of Homeworld |
| V10d | `relationToTarget` | `("ATTACKER" \| "DEFENDER")[]` | Energy Mines |
| V10e | `condition` | `string` (inline condition key) | Armed Resistance, Exploitation |
| V? | `dualTarget.protectedCharacter` | `TargetFilter` | Security Training |

---

## New Duration Values (`EffectDuration` enum / schema)

| ID | Duration | Semantics | Used By |
|---|---|---|---|
| V28 | `END_OF_TURN` | Effect expires at end of current turn (already in v0 schema, now used) | Pulling Strings |

---

## New Trigger Types (`EffectTriggerType` enum / schema)

| ID | Trigger | Parameters | Used By |
|---|---|---|---|
| V? | `ROTATE_CARD` | (fires when the enhancement is rotated as an action) | Crystal Cities, Fleet Support Base, Pulling Strings |
| V19 | `onConflictWinBy` (entry-level clause) | `conflictType: ConflictType`, `margin: int`, `effect: Operation[]` | Armed Resistance |

---

## New Requirement Types (`EffectRequirementType` enum)

| ID | Requirement | Parameters | Used By |
|---|---|---|---|
| V7 | `ROTATE_SPONSOR` (extended) | `sponsor: "AMBASSADOR" \| "INNER_CIRCLE" \| "ANY"` | Shunned (AMBASSADOR), standard enhancements (INNER_CIRCLE) |
| V? | `APPLY_INFLUENCE` | `amount: int` | Crystal Cities, Pulling Strings |

---

## Card-Pool Property (not an effect entry field)

| ID | Property | Type | Used By |
|---|---|---|---|
| V12 | `playLimitByRace` | `int` (default 1) | Working Relationship |

---

## Registry Touch Points (code locations)

| File | Changes Needed |
|---|---|
| `b5ccg/src/b5ccg/engine/effect/EffectKind.java` | No new `kind` values — all 22 entries use existing kinds (`ONE_SHOT`, `ONGOING`, `TRIGGERED`). The 42 failing `STAT_MODIFY`/`CONFLICT_BONUS` are replaced by the primitives above. |
| `b5ccg/src/b5ccg/engine/effect/EffectPrimitiveType.java` | Add 19 new enum constants (V2, V4, V5, V8, V9, V13, V14, V15, V16, V17, V18, V20, V21, V22, V23, V24, V25, V29, V32, plus `GRANT_INNER_CIRCLE_TAG`, `APPLY_INFLUENCE`). |
| `b5ccg/src/b5ccg/engine/effect/EffectConditionType.java` | Add 7 new enum constants (V11, V26, V27, V30, V31, plus two target-filter hybrids). |
| `b5ccg/src/b5ccg/engine/effect/EffectScope.java` | Add `BABYLON5` (V1). |
| `b5ccg/src/b5ccg/engine/effect/EffectDuration.java` | `END_OF_TURN` already exists — verify. |
| `b5ccg/src/b5ccg/engine/effect/EffectTriggerType.java` | Add `ROTATE_CARD`; consider entry-level `onConflictWinBy` clause. |
| `b5ccg/src/b5ccg/engine/effect/EffectRequirementType.java` | Add `ROTATE_SPONSOR` with `sponsor` param; add `APPLY_INFLUENCE`. |
| `b5ccg/src/b5ccg/engine/effect/primitives/*Primitives.java` | Implement each new primitive's `apply(GameState, EffectEntry, ResolutionContext)` method. |
| `b5ccg/src/b5ccg/engine/effect/EffectEntry.java` / schema | Add new fields: `target.notAmbassador`, `target.racesNot`, `target.supportingOnly`, `target.relationToTarget`, `target.dualTarget`, `duration.END_OF_TURN`, `trigger.onConflictWinBy`, `requirements` with new types, `operations` with new primitives. |
| `b5ccg/src/b5ccg/engine/effect/EffectLoader.java` | Validate new fields; ensure backward compatibility with v0 entries. |
| `b5ccg/resources/effects/effects-enhancements-v1.json` | Replace all 78 pilot entries with the 23 re-derived entries (this report). |

---

## Effort Estimate

| Category | Count | Notes |
|---|---|---|
| New primitives | 21 | Each needs `apply()` + validation + tests |
| New conditions | 7 | Predicate evaluation only |
| New target filter fields | 6 | Schema + target resolution |
| New triggers | 2 | `ROTATE_CARD` + `onConflictWinBy` clause |
| New requirements | 2 | `ROTATE_SPONSOR` param, `APPLY_INFLUENCE` |
| Schema/loader updates | 1 pass | JSON schema + `EffectLoader` validation |

**Total:** ~40 discrete registry additions. The 22 cards are fully covered; no card requires mechanics outside this delta.

---

## Migration Note

The existing `effects-enhancements-v1.json` (78 entries, 40 bad kinds) will be **replaced entirely** by the 23 entries in the companion report. The v0 file (`effects-v0.json`) retains its legitimate multi-part entries (Babylon 5 Unrest, Event Balance) and should be merged separately. The probe suite (`Headless*Effect*Probe`) will validate the new file once the vocabulary is implemented.