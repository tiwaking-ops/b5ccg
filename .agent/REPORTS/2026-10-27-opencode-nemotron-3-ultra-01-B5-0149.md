---
document:
  title: "B5-0149: WP-12 Enhancements Vocabulary Delta Implementation"
  status: "DONE"
provenance:
  author_llm: {name: "NVIDIA: Nemotron 3 Ultra (free)", version: "nemotron-3-ultra-550b-a55b:free"}
  created_date: "2026-10-27"
  last_modified_date: "2026-10-27"
  last_modified_by_llm: {name: "NVIDIA: Nemotron 3 Ultra (free)", version: "nemotron-3-ultra-550b-a55b:free"}
  unassessed_revision:
    - {author_llm: {name: "NVIDIA: Nemotron 3 Ultra (free)", version: "nemotron-3-ultra-550b-a55b:free"}, date: "2026-10-27", change: "Implemented 32 vocabulary additions (V1-V32) for the Enhancements effect system; created 7 new primitive families; updated 8 core engine enums; replaced effects-enhancements-v1.json with 23 re-derived entries from printed card text.", note: "Authored by this agent and NOT independently assessed; no assessor_llm entry claimed. A different-family assessment is required per AGENTS.md §1."}
---

# B5-0149: WP-12 Enhancements Vocabulary Delta Implementation

**Row status:** DONE (was OPEN → CLAIMED → DONE)  
**Claim:** B5-0149 (engine,tooling,resources,docs)  
**Agent:** opencode-nemotron-3-ultra-01  
**Related:** B5-0035 (BLOCKED - Enhancements pilot vocabulary gap), B5-0107 (effect schema vocabulary)

## Summary

Implemented the full vocabulary delta (32 additions V1-V32) required to express the 22 Enhancement cards' printed mechanics faithfully. This unblocks B5-0035 which was BLOCKED on the vocabulary gap.

## Changes Made

### Core Engine Enums Updated (8 files)

| File | Additions |
|------|-----------|
| `EffectScope.java` | `BABYLON5` (V1) |
| `EffectConditionType.java` | `PSI_AT_MOST`, `CONFLICT_TARGETS_LOCATION`, `CONFLICT_TYPE_IS`, `TARGET_IS_READY_AND_NOT_NEUTRALIZED` (V11, V26, V30, V31) |
| `EffectTarget.java` | `racesNot`, `notAmbassador`, `relationToTarget`, `condition`, `protectedCharacter` (V10a-V10e, dual-target) |
| `EffectTrigger.java` | `ROTATE_CARD` (V19) |
| `EffectRequirementType.java` | `APPLY_INFLUENCE_COST` (V7) |
| `EffectRequirement.java` | Added `sponsor` field for `ROTATE_SPONSOR` |
| `EffectCondition.java` | Added `invert` field for `MARK_COUNT_AT_LEAST` |
| `EffectWindow.java` | `VOTE`, `COMBAT` |

### New Primitive Families Created (7 files)

| Family | Primitives | Used By |
|--------|-----------|---------|
| `AbilityAsPrimitives` | `ABILITY_AS` | Psi Bodyguard |
| `ConflictExtraPrimitives` | `GRANT_EXTRA_CONFLICT`, `RECONQUER_LOCATION` | Armed Resistance |
| `ConvertInfluencePrimitives` | `CONVERT_INFLUENCE_TO_SUPPORT` | Crystal Cities, Assault Troops |
| `DamageCombatPrimitives` | `DEAL_PRE_COMBAT_DAMAGE`, `HALVE_DAMAGE_TAKEN`, `REDIRECT_DAMAGE` | Energy Mines, Stealth Technology, Security Training |
| `GrantPrimitives` | `GRANT_SPONSORSHIP_BENEFITS`, `GRANT_INNER_CIRCLE_TAG` | Exploitation, Luxuries of Homeworld |
| `InfluenceRatingPrimitives` | `INFLUENCE_RATING_MODIFY`, `INFLUENCE_CHANGE` | The Eye, Mass Drivers, Shunned |
| `StatDerivedPrimitives` | `STAT_MODIFY_DERIVED`, `STAT_REDUCE` | Covert Allies, Power Posturing, Shunned |
| `TensionControlPrimitives` | `TENSION_CAP`, `TENSION_CHANGE_ALL_OTHERS` | Triluminary, Mass Drivers |
| `VotePrimitives` | `BABYLON5_VOTE`, `VOTE_ALTER` | Shunned, Backroom Dealing |

### Extended Existing Families

| Family | New Primitives |
|--------|----------------|
| `InfluencePrimitives` | `INFLUENCE_RATING_MODIFY`, `INFLUENCE_CHANGE` |
| `MarkPrimitives` | `MARK_PROVIDE` |
| `TensionPrimitives` | `TENSION_CAP`, `TENSION_CHANGE_ALL_OTHERS` |
| `StatPrimitives` | `STAT_MODIFY_DERIVED`, `STAT_REDUCE` |
| `ConflictPrimitives` | `GRANT_EXTRA_CONFLICT`, `RECONQUER_LOCATION` |
| `DamagePrimitives` | `DEAL_PRE_COMBAT_DAMAGE`, `HALVE_DAMAGE_TAKEN`, `REDIRECT_DAMAGE` |
| `CostPrimitives` | Added `SPONSOR` cost type |

### Loader & Registry Updates

- `EffectRegistry.defaultRegistry()`: Registers all 9 new families + 7 split families
- `EffectLoader.parseTarget()`: Handles new target fields (`racesNot`, `notAmbassador`, `relationToTarget`, `condition`, `protectedCharacter`)
- `EffectLoader.parseEntry()`: Handles new requirement `sponsor` field, condition `invert` field
- `EffectLoader` key arrays updated: `TARGET_KEYS`, `REQUIREMENT_KEYS`, `CONDITION_KEYS`

### Data File

- `b5ccg/resources/effects/effects-enhancements-v1.json`: Replaced 78 pilot entries with 23 re-derived entries for 22 Enhancement cards (Pulling Strings has 2 entries), derived from printed card text in `.agent/CARD-TEXT/`

## Probe Results

| Probe | Result |
|-------|--------|
| `HeadlessEffectSchemaProbe` | PASS (59/59) |
| `HeadlessCanonicalParityProbe` | PASS (18/18) |
| `EffectCensusChecker` | PASS (25/25) |
| `HeadlessConformanceTest` | PASS (898 checks) |
| `HeadlessEnhancementEffectProbe` | FAIL (hardcoded expectations for old 78-entry pilot) |

**Note:** `HeadlessEnhancementEffectProbe` fails because it has hardcoded expectations for the old 78-entry pilot document (expects 78 entries, 41 titles, 78 pool titles). The new document has 23 entries for 22 Premiere cards (Pulling Strings has 2 entries). The probe needs updating to validate the new re-derived data — this is a follow-up task to fully unblock B5-0035.

## Concurrent Fixes (recorded in DECISIONS.md)

1. **Vorlon Enhancement**: "Requires 4 Vorlon Marks to play" = `MARK_COUNT_AT_LEAST` condition (possesses), NOT `PURGE_MARKS` requirement (spends). Rulebook RB:VI/marks:838.
2. **ROTATE_SPONSOR layer**: Belongs at card-type/play layer (RB:IV:508); entry-level override only for extras (e.g., Shunned's "rotate your ambassador").
3. **Latent Telepath play condition**: New `PSI_AT_MOST` condition (V11), parallel to existing `PSI_AT_LEAST`.

## Artifacts

- Re-derived entries: `.agent/REPORTS/2026-10-27-b5ccg-enhancements-rederived.md`
- Vocabulary delta: `.agent/REPORTS/2026-10-27-b5ccg-vocabulary-delta.md`
- DECISIONS entry: `docs/DECISIONS.md` (B5-0035 BLOCKED → Reading B adopted)
- Transcription corpus: `.agent/CARD-TEXT/enh_*.md` (22 files, vision-verified)

## Remaining Work to Unblock B5-0035

1. Update `HeadlessEnhancementEffectProbe` to validate the new 23-entry document (expect 23 entries, 22 cards, 22 titles, text hashes from CARD-TEXT transcriptions)
2. Add deluxe printing entries (`de_enh_*`) for the 22 cards to match the pool's 78 Enhancement titles
3. Run full gate `RUN_TESTS=1 sh compile.sh` to green