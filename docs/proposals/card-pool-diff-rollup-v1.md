---
_proposal: true
_status: "candidate"
_authority: "authoritative-premiere-card-data.json"
_authority_note: "Applies only to the four FIXED-rarity records this proposal corrects; the wider card-pool census now has a registered Source of Truth: authoritative-premiere-card-data.json (designated 2026-11-13, B5-0262). This proposal's authority reference was repointed 2026-11-13."
_markers_added: "2026-11-06, B5-0236"
document:
  title: "Proposal: card-pool diff rollup v1 (B5-0102) — premiere pool vs printed-card transcripts"
  status: "Candidate - not truth. Proposal input for the B5-0103 pool rewrite; becomes truth only via that row's promotion gate (AGENTS.md section 4)."
provenance:
  author_llm: {name: "opencode-agent-01", version: "z-ai/glm-5.3-flash-free"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode-agent-01", version: "z-ai/glm-5.3-flash-free"}
  evidence:
    - ".agent/CARD-TEXT/ (446 transcript records + README contract)"
    - "b5ccg/resources/cards/premiere.json (pool state at rollup time)"
    - "docs/proposals/card-pool-rewrite-v1.md (the owner ruling this rollup serves)"
    - "docs/proposals/card-pool-corrected-premiere-v1.json (the proposed corrected pool produced by this rollup)"
    - "docs/proposals/premiere-corrected-v1.json (older, unrelated effort — not used as input)"
  no_assessor: "authored by this agent; no independent assessment claimed"
---

# Card-pool diff rollup v1 (B5-0102)

## 1. Purpose and supersession history

This proposal rolls up the 446 printed-card transcripts in `.agent/CARD-TEXT/`
against the current premiere pool `b5ccg/resources/cards/premiere.json`
(446 records) and produces **the proposed corrected pool** as a candidate
artifact:

- `docs/proposals/card-pool-diff-rollup-v1.md` — this document (counts, method,
  complete differing-field table, 446 titles counted once);
- `docs/proposals/card-pool-corrected-premiere-v1.json` — the corrected pool
  (446 records, premiere.json order).

`card-pool-rewrite-v1.md` section 2 records that B5-0102 was previously marked
**SUPERSEDED** ("the roll-up that would produce the corrected data was judged
broken"). This rollup rebuilds B5-0102 from the now-complete 446-record
transcript corpus (including the four fleet records written to close the
integrity gap: `fleet_utility_human`, `fleet_utility_narn`,
`fleet_vree_saucers`, `fleet_warleaders_fleet`). No `b5ccg/resources/cards/`
file was touched and no `.agent/CARD-TEXT/*.md` record was edited during the
rollup — this is a docs-scope proposal only.

## 2. Inputs and scope

| Input | Count | Role |
|---|---|---|
| `.agent/CARD-TEXT/*.md` (excl. README) | 446 | authority: printed-card transcripts |
| `b5ccg/resources/cards/premiere.json` | 446 | subject: current pool |
| `b5ccg/resources/cards/deluxe.json` | 383 | **out of scope** (see §11) |

The transcripts are 1:1 with the premiere pool. Every one of the 446 pool ids
has exactly one transcript; there are no missing or extra ids (verified in §13).

Pool field inventory: the pool carries exactly 29 game fields (`id`, `title`,
`type`, `subtype`, `faction`, `set`, `rarity`, `imageKey`, `text`, `cost`,
`isAmbassador`, `isMajorAgenda`, `winCondition`, `influenceReward`,
`triggerCondition`, `conflictType`, `participation`, `fleetClass`, `military`,
`militaryBonus`, `diplomacy`, `diplomacyBonus`, `intrigue`, `intrigueBonus`,
`psi`, `psiBonus`, `leadership`, `leadershipBonus`, `influencePerRound`) and
**zero** annotation/artifact fields. The defensive exclusion list
(`_notes`, `extra`, `file`, `flavor`/`flavour`, `structured`, `printedNumbers`,
`printedBadges`, `printedBadgeColours`, `printedMarks`, `printedTraits`,
`note`, `note_conditional_psi`, `note_title_spelling`, `restriction`) is
therefore a no-op against this pool — the corrected pool cannot carry them
because the pool does not.

## 3. Method

Two passes, both mechanical, both re-runnable from the transcript corpus:

1. **Classification** (per record): parse the transcript's printed sections and
   its Differences section, then resolve every field the record discusses.
2. **Emission**: start from the pool record copy, apply the resolutions, and
   diff the corrected record against the pool field-by-field to produce the
   differing-field table (§12) and the corrected pool JSON.

### 3.1 Resolution rules

- **Text (printed wins).** The corrected `text` is the record's printed rules
  text (the "Rules text:" block after cleanup); the record's proposed JSON is
  corroboration only. Where printed and proposal disagree, printed wins.
  Comparison runs on whitespace-normalized text; the corrected value stored is
  the normalized printed text.
- **Master rule (undeclared fields).** A pool field that the record never
  declares as a difference **keeps the pool value**, even when the record's
  proposed JSON asserts a different value (those assertions are recorded as
  `proposedButRejected`, never applied).
- **Null semantics (declared asserted absence).** When a record *declares* a
  difference and proposes null/omission for a field the pool **has**: the value
  is applied as null/empty and the record is **flagged**
  (`APPLY-NULL-FLAG`, flag `field:null-asserted-absence`) because it is a
  genuine engine divergence, not data noise. When the pool **lacks** the field,
  the omission is benign (`APPLY` with empty value → field stays absent). When
  the language is unverifiable rather than assertive (`FREEZE-FLAG`), the pool
  value is kept and frozen. When the field is never declared: master rule.
- **Stats freeze.** 15 CHARACTER records read stats whose scans could not be
  verified; every one of those records carries explicit unverify language. All
  their stat resolutions are `FREEZE-FLAG` (pool values kept, flagged
  `field:frozen-unverified`). **This supersedes the earlier 8/6 expectation** —
  the full 15 are frozen as unverified, and the freeze is accepted as final for
  this rollup.
- **Traits.** Traits are **arrays of strings**. Some transcripts print a single
  trait; 1-element arrays were collapsed to scalars at an earlier
  serialization step, and the emitter normalizes a scalar back to a 1-element
  array (lossless — a 1-element collapse cannot merge trait lists). The pool
  has zero `traits` fields; 221 trait resolutions are benign asserted absences
  (nothing printed → field stays absent) and 85 records receive a traits field
  (78 APPLY with printed values + 7 RECOVER).
- **Type vocabulary and titles stay pool-canonical.** 43 records show proposal
  vocabulary drift on `type`/`subtype`/`faction` (§9); 23 records carry title
  notes (§10). In both cases the pool value is kept and the note recorded — the
  corrected pool changes card **data**, not vocabulary preferences, so the
  engine and its effect maps keep working unchanged.
- **Deluxe annotations are unverified claims.** 68 transcripts carry
  deluxe-printing-change annotations; they are recorded (DOC-ONLY) and never
  applied to pool fields (§11).

### 3.2 Emitter semantics

| Action | Effect on corrected record |
|---|---|
| `APPLY` / `RECOVER` | set the value (empty value + pool has value → runtime guard throws; empty value + pool lacks field → benign omission) |
| `APPLY-NULL-FLAG` | apply the null/empty value **and** flag (engine divergence) |
| `KEEP-POOL` / `DOC-ONLY` / `FREEZE-FLAG` | no-op (pool value kept; note/flag recorded) |

Guards: unknown actions throw; a text difference under a `KEEP-POOL` text
resolution throws; a benign-null `APPLY` against a pool field that has a value
throws. A scalar `traits` value is normalized to a 1-element array.

## 4. Verdicts and counts

Verdict meaning: `MATCH` = no divergence to apply (all field resolutions
no-op); `CHANGED` = at least one resolution changes or flags something;
`INCONCLUSIVE` = transcript could not be read well enough to decide. **No
record is INCONCLUSIVE** — every transcript met the README read bar.

### 4.1 Verdicts by card type (446 total)

| Type | MATCH | CHANGED | INCONCLUSIVE | Total |
|---|---|---|---|---|
| AFTERMATH | 0 | 59 | 0 | 59 |
| AGENDA | 0 | 26 | 0 | 26 |
| CHARACTER | 0 | 92 | 0 | 92 |
| CONFLICT | 10 | 49 | 0 | 59 |
| ENHANCEMENT | 0 | 41 | 0 | 41 |
| EVENT | 1 | 85 | 0 | 86 |
| FLEET | 0 | 44 | 0 | 44 |
| GROUP | 0 | 26 | 0 | 26 |
| LOCATION | 0 | 13 | 0 | 13 |
| **Total** | **11** | **435** | **0** | **446** |

The 11 MATCH records are the 10 conflicts whose transcripts agree with the
pool, plus `event_level_the_playing_field` (pool cost 1 and pool-canonical
title confirmed; see §10).

### 4.2 Resolution-action census (2,323 resolutions)

| Action | Count |
|---|---|
| APPLY | 1,097 |
| KEEP-POOL | 832 |
| DOC-ONLY | 263 |
| FREEZE-FLAG | 60 |
| RECOVER | 46 |
| APPLY-NULL-FLAG | 25 |

### 4.3 Flag census (303 flags)

| Flag | Count |
|---|---|
| flavour:doc-only | 118 |
| type:vocab-drift | 43 |
| diplomacy:frozen-unverified | 15 |
| intrigue:frozen-unverified | 15 |
| psi:frozen-unverified | 15 |
| leadership:frozen-unverified | 15 |
| influencePerRound:null-asserted-absence | 10 |
| text:null-asserted-absence | 8 |
| traits:recovered | 7 |
| winCondition:null-asserted-absence | 6 |
| cost:null-asserted-absence | 1 |

### 4.4 Differing-field stats

- **679 differing-field rows** across **395 records** (APPLY 608,
  APPLY-NULL-FLAG 25, RECOVER 46) — the complete table is §12.
- **51 records have zero corrected-field diffs**: the 11 MATCH records, plus
  40 CHANGED records whose divergences are doc-only, frozen, or vocabulary
  notes (nothing in the corrected JSON changes).
- Text states: 393 `pending-correction`, 53 `pool-already-equals-printed`.
- Text mismatch subclasses among the flagged records (§8): tail-divergence 21,
  other-divergence 15, stale-proposal-equals-pool 3,
  none-vs-proposal-contradiction 1.

## 5. Null-flag divergences (25 rows — real engine divergences)

These are the only places where the corrected pool contains a null/empty where
the pool has a value. They are flagged, not silent: the engine's
`DeckLoader` treats several of these fields as required (location
`influencePerRound` is a required int; aftermath `triggerCondition` is
required; agenda `winCondition` is handled with a default), so a blind pool
rewrite that applied unflagged nulls would change engine behaviour. The B5-0103
rewrite must decide each flagged row explicitly.

| id | field | pool value | corrected value | note |
|---|---|---|---|---|
| agenda_seizing_advantage | winCondition | INFLUENCE_20 | <null> | proposal null; declared asserted absence; pool has a value - apply null, flag engine divergence |
| agenda_servants_of_order | winCondition | MOST_INNER_CIRCLE | <null> | proposal null; declared asserted absence; pool has a value - apply null, flag engine divergence |
| agenda_strength_in_adversity | winCondition | INFLUENCE_20 | <null> | proposal null; declared asserted absence; pool has a value - apply null, flag engine divergence |
| agenda_support_of_the_mighty | winCondition | INFLUENCE_20 | <null> | proposal null; declared asserted absence; pool has a value - apply null, flag engine divergence |
| agenda_the_hope_of_peace | winCondition | INFLUENCE_20 | <null> | proposal null; declared asserted absence; pool has a value - apply null, flag engine divergence |
| agenda_total_war | winCondition | MILITARY_SUPREMACY | <null> | proposal null; declared asserted absence; pool has a value - apply null, flag engine divergence |
| char_human_agent | text | Generic Human agent. |  | record rules block reads none and declares the difference; pool carries text - apply empty text, flag engine divergence |
| char_human_aide | text | Generic Human aide. |  | record rules block reads none and declares the difference; pool carries text - apply empty text, flag engine divergence |
| char_human_captain | text | Generic Human captain. +1 Military to one Human fleet while in Inner Circle. |  | record rules block reads none and declares the difference; pool carries text - apply empty text, flag engine divergence |
| char_rogue_soul_hunter | cost | 9 | <null> | proposal null; declared asserted absence; pool has a value - apply null, flag engine divergence |
| fleet_deep_space_centauri | text | Centauri deep-space patrol fleet. |  | record rules block reads none and declares the difference; pool carries text - apply empty text, flag engine divergence |
| fleet_deep_space_minbari | text | Minbari deep-space warships. |  | record rules block reads none and declares the difference; pool carries text - apply empty text, flag engine divergence |
| fleet_deep_space_narn | text | Narn deep-space patrol fleet. |  | record rules block reads none and declares the difference; pool carries text - apply empty text, flag engine divergence |
| fleet_utility_human | text | Human transport and support vessels. |  | record rules block reads none and declares the difference; pool carries text - apply empty text, flag engine divergence |
| fleet_utility_narn | text | Narn transport and support vessels. |  | record rules block reads none and declares the difference; pool carries text - apply empty text, flag engine divergence |
| loc_centauri_prime | influencePerRound | 2 | <null> | proposal null; declared asserted absence; pool has a value - apply null, flag engine divergence |
| loc_earth | influencePerRound | 2 | <null> | proposal null; declared asserted absence; pool has a value - apply null, flag engine divergence |
| loc_immolan_v | influencePerRound | 1 | <null> | proposal null; declared asserted absence; pool has a value - apply null, flag engine divergence |
| loc_mars_colony | influencePerRound | 1 | <null> | proposal null; declared asserted absence; pool has a value - apply null, flag engine divergence |
| loc_minbar | influencePerRound | 2 | <null> | proposal null; declared asserted absence; pool has a value - apply null, flag engine divergence |
| loc_minbari_protectorate | influencePerRound | 1 | <null> | proposal null; declared asserted absence; pool has a value - apply null, flag engine divergence |
| loc_narn_homeworld | influencePerRound | 2 | <null> | proposal null; declared asserted absence; pool has a value - apply null, flag engine divergence |
| loc_proxima_iii | influencePerRound | 1 | <null> | proposal null; declared asserted absence; pool has a value - apply null, flag engine divergence |
| loc_quadrant_14 | influencePerRound | 1 | <null> | proposal null; declared asserted absence; pool has a value - apply null, flag engine divergence |
| loc_quadrant_37 | influencePerRound | 1 | <null> | proposal null; declared asserted absence; pool has a value - apply null, flag engine divergence |

The eight `text` nulls are all records whose card prints **no rules text**
while the pool asserts a generic rule; each record declares the difference and
proposes `"text": ""`. The single `cost` null is `char_rogue_soul_hunter`.

Additionally **benign** asserted absences (value applied, field stays absent
because the pool lacks it, no flag): 35 `cost` APPLYs (verified: pool lacks
`cost` on all 35 — events) and 221 `traits` APPLYs (pool has no `traits`
fields).

## 6. Text recoveries (RECOVER — 46 rows)

`RECOVER` marks resolutions where the transcript's printed reading was
recovered over a stale or wrong proposal: 39 text (21 tail-divergence,
15 other-divergence, 3 stale-proposal-equals-pool — §8) and 7 traits (§7).
The 13 LOCATION texts are all RECOVERs (10 mismatch-other + 3 stale:
`loc_ragesh_iii`, `loc_sleeping_zhadum`, `loc_transfer_point_io`).

## 7. Recovered traits (7 rows)

| id | recovered traits | printed traits line |
|---|---|---|
| char_minbari_aide | [Religious Caste,Multiple] | Religious Caste. Multiple. |
| char_minbari_captain | [Warrior Caste,Multiple] | Warrior Caste. Multiple. |
| char_narn_agent | Multiple | Multiple. |
| char_narn_aide | Multiple | Multiple. |
| fleet_first_battle_human | Multiple | Multiple. |
| group_interstellar_corporation | Multiple | Multiple. |
| group_isn | Media | Media. |

## 8. Text mismatch subclasses (40 rows — printed wins)

| id | subclass | pool text | corrected text (printed wins) |
|---|---|---|---|
| aftermath_public_apology | tail-divergence | Play on an opponent after they lose a Military conflict. That opponent loses 2 Influence. | If the initiator of the conflict neutralized another player's fleet in an attack, his ambassador's printed Diplomacy is ... |
| aftermath_refugees | tail-divergence | Play after winning a Military conflict. Gain 1 Influence for each Location card you have in play. | Play after a war conflict. Target player loses 1 influence, and Babylon 5 gains 1 influence. (Discard this aftermath aft... |
| aftermath_repairing_the_past | tail-divergence | Play after winning any conflict. Heal one face-down character in your Inner Circle. | Discard one aftermath that targets a card in your faction, or that targets your faction as a whole. (Discard this afterm... |
| aftermath_rescue | tail-divergence | Play after a Military conflict. Return one rotated fleet to unrotated state. | The leader of a neutralized participant fleet is returned to an undamaged, but still rotated, condition. He gains a Doom... |
| aftermath_retribution | tail-divergence | Play after winning any conflict. The loser must rotate one of their Inner Circle characters. | Target participant character takes 1 damage for each Inner Circle character you control who is not neutralized. (Discard... |
| aftermath_reverse_advances | tail-divergence | Play after losing a Diplomacy or Intrigue conflict. Negate the winner's Influence gain. | Discard one aftermath that targets a card in another player's faction, or that targets his faction as a whole. (Discard ... |
| aftermath_rivalry | tail-divergence | Play after participating in a Diplomacy conflict. Gain 1 Influence if you were the initiator or if you supported the win... | Choose two non-ambassador Inner Circle characters you control, at least one of whom must be a participant character. The... |
| char_ashan | tail-divergence | Minbari character. Supporting role only. | Religious Caste. Ashan is a member of the Third Fane of Chudomo. Under orders from his sect, he will lie about Captain S... |
| char_shal_mayan | other-divergence | Minbari character. Supporting role only. | Rotate Shal and apply 5 influence to ready a rotated Inner Circle character. The effect of that character's action is no... |
| char_soul_hunter | other-divergence | May be recruited by any faction. While in Inner Circle, Aftermath cards cost your opponents 1 extra Influence. | **Soul Hunter.** Cannot be sponsored by the Minbari faction. Rotate to cause the top character in another player's disca... |
| char_warleader_shakiri | other-divergence | Warrior Caste. While Warleader Shakiri is in your Ambassador Zone, all your Military conflicts gain +3. Shakiri may not ... | Warleader Shakiri gains +1 Leadership while leading the Warleader's Fleet. |
| fleet_first_battle_minbari | tail-divergence | Minbari primary battle fleet. | Minbari warships have "stealth" technology that prevents enemy weapon scanners from getting a lock. During the Earth-Min... |
| fleet_warleaders_fleet | none-vs-proposal-contradiction | Warleader Shakiri's personal command. +2 Military when Warleader Shakiri is in play. | None of your Minbari fleets except the Warleader's Fleet or the Grey Council Fleet may participate in any conflict while... |
| group_commercial_telepaths | tail-divergence | Rotate this Group and choose a Character not already affected by this Group. For as long as this Group stays rotated, th... | Rotate this group and target a character who is not targeted by Commercial Telepaths. That character gains a bonus to hi... |
| group_counterintelligence | other-divergence | Rotate this Group during any Intrigue conflict. Add 3 to your Intrigue total. | Rotate and target an Intrigue conflict Your characters participating in that conflict take half damage, rounded up, when... |
| group_damage_control_team | tail-divergence | Rotate this Group after any Military conflict. Unrotate one of your fleets. | Rotate and target one of your fleets. The fleet takes half damage, rounded up, when attacked for the rest of the turn. (... |
| group_diplomatic_corps | tail-divergence | Rotate this Group during any Diplomacy conflict. Add 2 to your Diplomacy total. | Rotate and target a character. That character gains +2 Diplomacy while this group remains rotated. (The card prints the ... |
| group_extended_contacts | tail-divergence | Rotate this Group any time. Draw 1 card. | Rotate and target a character. That character gains +2 Intrigue while this group remains rotated. (The card prints the r... |
| group_government_opposition | tail-divergence | Rotate this Group any time. One opponent loses 1 Influence. | Choose a race for this group to affect when it is first played. Rotate and apply influence equal to the cost of a target... |
| group_narn_rabble | other-divergence | Narn only. Rotate this Group during any Diplomacy or Military conflict. Add 2 to your total. | Rotate and target a character whose highest ability is 4 or less. That character rotates for no effect. |
| group_ranger_strike_team | tail-divergence | Rotate this Group during any Military or Intrigue conflict. Add 2 to your total. | Ranger Group. While you control this group, you may rotate any of your fleets to increase Babylon 5's influence for the ... |
| group_secret_police | tail-divergence | Rotate this Group during any Intrigue conflict. Add 2 to your Intrigue total. If you win, the loser must also rotate one... | Rotate this group and target a character who is not targeted by Secret Police. That character gains a bonus to his Intri... |
| group_spin_doctors | tail-divergence | Rotate this Group after any conflict. Change the perceived winner of a Diplomacy conflict for Influence gain purposes (y... | Rotate and target a Diplomacy conflict. Your characters participating in that conflict take half damage, rounded up, whe... |
| group_thenta_makur | tail-divergence | Narn only. Rotate this Group during any Intrigue conflict. Add 4 to your Intrigue total. | All Narn in play gain a Strife Mark while Thenta Makur is in play. (The card prints the rules in two lines in the box un... |
| group_war_college | tail-divergence | Rotate this Group during any Military conflict. Add 2 to your Military total. | Your cost to sponsor any character with Leadership greater than 0 is reduced by 2. (The card prints the rules in three l... |
| group_warrior_caste | tail-divergence | Minbari only. While in play, all Minbari fleets gain +1 Military. | Increase your unrest by 1 when sponsored. All your religious and worker caste Minbari are -1 to each ability. All your w... |
| group_wind_swords | tail-divergence | Minbari only. Rotate this Group during any Military conflict. Add 3 to your Military total. | Increase Minbari unrest by 1 when sponsored. The cost for you to sponsor any Minbari fleet or Minbari character with Lea... |
| loc_centauri_prime | other-divergence | Centauri homeworld. Centauri only. Provides 2 Influence per round. Cannot be seized by Military conflict. | > Centauri Homeworld. > Location's Military may only be used to oppose conflicts targeting this location. > Whenever you... |
| loc_earth | other-divergence | Human homeworld. Human only. Provides 2 Influence per round. Cannot be seized by Military conflict. | > Human Homeworld. > Location's Military may only be used to oppose conflicts targeting this location. > Whenever you ga... |
| loc_immolan_v | other-divergence | Centauri colony world. Provides 1 Influence per round. Centauri Military conflicts defending this Location gain +1. | > Location's Military may only be used to oppose conflicts targeting this location. > Rotate this location while your am... |
| loc_mars_colony | other-divergence | Human colony on Mars. Provides 1 Influence per round. Human Intrigue conflicts here gain +1. | > Location's Military may only be used to oppose conflicts targeting this location. > Rotate this location to give one o... |
| loc_minbar | other-divergence | Minbari homeworld. Minbari only. Provides 2 Influence per round. Cannot be seized by Military conflict. | > Minbari Homeworld. > Location's Military may only be used to oppose conflicts targeting this location. > Whenever you ... |
| loc_minbari_protectorate | other-divergence | Minbari protected world. Provides 1 Influence per round. Minbari Diplomacy conflicts here gain +1. | > Location's Military may only be used to oppose conflicts targeting this location. While this location is in play, redu... |
| loc_narn_homeworld | other-divergence | Narn homeworld. Narn only. Provides 2 Influence per round. Cannot be seized by Military conflict. | > Narn Homeworld. > Location's Military may only be used to oppose conflicts targeting this location. > Whenever you gai... |
| loc_proxima_iii | other-divergence | Human colony. Provides 1 Influence per round. Human Military conflicts here gain +1. | > Location's Military may only be used to oppose conflicts targeting this location. > Your cost to promote any character... |
| loc_quadrant_14 | other-divergence | Narn border territory. Provides 1 Influence per round. Narn Military conflicts here gain +2. | > Location's Military may only be used to oppose conflicts targeting this location. > Rotate Quadrant 14 as an action to... |
| loc_quadrant_37 | other-divergence | Narn outer territory. Provides 1 Influence per round. | > Location's Military may only be used to oppose conflicts targeting this location. > Rotate and apply 10 influence. Sea... |
| loc_ragesh_iii | stale-proposal-equals-pool | Centauri agricultural colony. Provides 1 Influence per round. | Location's Military may only be used to oppose conflicts targeting this location. Rotate Ragesh III as an action to add ... |
| loc_sleeping_zhadum | stale-proposal-equals-pool | Shadow homeworld. Any faction. Provides 2 Influence per round. While in play, all Intrigue conflicts gain +1. Cannot be ... | Location's Military may only be used to oppose conflicts targeting this location. Your ambassador gains a Doom Mark. Any... |
| loc_transfer_point_io | stale-proposal-equals-pool | Neutral trading hub. Any faction may control this. Provides 1 Influence per round. Draw 1 extra card per round while con... | Location's Military may only be used to oppose conflicts targeting this location. Rotate with a character when you spons... |

`stale-proposal-equals-pool`: the record's proposal still carried the pool
text while the printed text differs — printed wins.
`none-vs-proposal-contradiction`: `fleet_warleaders_fleet` — its printed rules
block reads none while its proposed record asserts a full text. The corrected
pool applies the **proposal** text for this one row and the contradiction is
flagged for rewrite verification: B5-0103 must re-read that scan and resolve it
explicitly. This is the rollup's most significant open interpretive point.

## 9. Type-vocabulary drift (43 rows — pool canonical)

| id | pool type | proposal vs pool (pool canonical) |
|---|---|---|
| char_bester | CHARACTER | type: proposal 'HUMAN_CHARACTER' vs pool 'CHARACTER' - pool canonical vocabulary |
| char_carn_mollari | CHARACTER | type: proposal 'CENTAURI_CHARACTER' vs pool 'CHARACTER' - pool canonical vocabulary |
| char_catherine_sakai | CHARACTER | type: proposal 'NEUTRAL_CHARACTER' vs pool 'CHARACTER' - pool canonical vocabulary |
| char_centauri_agent | CHARACTER | type: proposal 'CENTAURI_CHARACTER' vs pool 'CHARACTER' - pool canonical vocabulary |
| char_centauri_aide | CHARACTER | type: proposal 'CENTAURI_CHARACTER' vs pool 'CHARACTER' - pool canonical vocabulary |
| char_centauri_captain | CHARACTER | type: proposal 'CENTAURI_CHARACTER' vs pool 'CHARACTER' - pool canonical vocabulary |
| char_centauri_telepath | CHARACTER | type: proposal 'CENTAURI_CHARACTER' vs pool 'CHARACTER' - pool canonical vocabulary |
| char_cynthia_torqueman | CHARACTER | type: proposal 'NEUTRAL_CHARACTER' vs pool 'CHARACTER' - pool canonical vocabulary |
| conf_a_brighter_future | CONFLICT | type: proposal 'DIPLOMACY CONFLICT' vs pool 'CONFLICT' - pool canonical vocabulary |
| conf_affirmation_of_peace | CONFLICT | type: proposal 'DIPLOMACY CONFLICT' vs pool 'CONFLICT' - pool canonical vocabulary |
| conf_affirmation_of_power | CONFLICT | type: proposal 'DIPLOMACY CONFLICT' vs pool 'CONFLICT' - pool canonical vocabulary |
| conf_alliance | CONFLICT | type: proposal 'DIPLOMACY CONFLICT' vs pool 'CONFLICT' - pool canonical vocabulary |
| conf_attacking_pawns | CONFLICT | type: proposal 'INTRIGUE CONFLICT' vs pool 'CONFLICT' - pool canonical vocabulary |
| conf_bio_weapon_discovery | CONFLICT | type: proposal 'INTRIGUE CONFLICT' vs pool 'CONFLICT' - pool canonical vocabulary |
| conf_black_market | CONFLICT | type: proposal 'INTRIGUE CONFLICT' vs pool 'CONFLICT' - pool canonical vocabulary |
| conf_blockade | CONFLICT | type: proposal 'MILITARY CONFLICT' vs pool 'CONFLICT' - pool canonical vocabulary |
| conf_border_raid | CONFLICT | type: proposal 'MILITARY CONFLICT' vs pool 'CONFLICT' - pool canonical vocabulary |
| conf_campaign_for_support | CONFLICT | type: proposal 'DIPLOMACY CONFLICT' vs pool 'CONFLICT' - pool canonical vocabulary |
| conf_loss_of_support | CONFLICT | type: proposal 'DIPLOMACY_CONFLICT' vs pool 'CONFLICT' - pool canonical vocabulary |
| conf_muddy_the_waters | CONFLICT | type: proposal 'INTRIGUE_CONFLICT' vs pool 'CONFLICT' - pool canonical vocabulary |
| conf_nakalen_feeder | CONFLICT | type: proposal 'INTRIGUE_CONFLICT' vs pool 'CONFLICT' - pool canonical vocabulary |
| conf_neutrality_treaty | CONFLICT | type: proposal 'DIPLOMACY_CONFLICT' vs pool 'CONFLICT' - pool canonical vocabulary |
| conf_non_aggression_pact | CONFLICT | type: proposal 'DIPLOMACY_CONFLICT' vs pool 'CONFLICT' - pool canonical vocabulary |
| conf_non_aligned_support | CONFLICT | type: proposal 'DIPLOMACY_CONFLICT' vs pool 'CONFLICT' - pool canonical vocabulary |
| conf_parliament_of_dreams | CONFLICT | type: proposal 'DIPLOMACY_CONFLICT' vs pool 'CONFLICT' - pool canonical vocabulary |
| conf_peacekeeping | CONFLICT | type: proposal 'MILITARY_CONFLICT' vs pool 'CONFLICT' - pool canonical vocabulary |
| conf_precision_strike | CONFLICT | type: proposal 'INTRIGUE_CONFLICT' vs pool 'CONFLICT' - pool canonical vocabulary |
| conf_psi_attack | CONFLICT | type: proposal 'PSI_CONFLICT' vs pool 'CONFLICT' - pool canonical vocabulary |
| enh_luxuries_of_homeworld | ENHANCEMENT | type: proposal 'ENHANCEMENT_CHARACTER' vs pool 'ENHANCEMENT' - pool canonical vocabulary |
| enh_mass_drivers | ENHANCEMENT | type: proposal 'ENHANCEMENT_FLEET' vs pool 'ENHANCEMENT' - pool canonical vocabulary |
| enh_mines | ENHANCEMENT | type: proposal 'ENHANCEMENT_FACTION' vs pool 'ENHANCEMENT' - pool canonical vocabulary |
| enh_overworked | ENHANCEMENT | type: proposal 'ENHANCEMENT_CHARACTER' vs pool 'ENHANCEMENT' - pool canonical vocabulary |
| enh_personal_protection | ENHANCEMENT | type: proposal 'ENHANCEMENT_CHARACTER' vs pool 'ENHANCEMENT' - pool canonical vocabulary |
| enh_planetary_defenses | ENHANCEMENT | type: proposal 'ENHANCEMENT_LOCATION' vs pool 'ENHANCEMENT' - pool canonical vocabulary |
| enh_power_posturing | ENHANCEMENT | type: proposal 'ENHANCEMENT_CHARACTER' vs pool 'ENHANCEMENT' - pool canonical vocabulary |
| enh_prophecy | ENHANCEMENT | type: proposal 'ENHANCEMENT_CHARACTER' vs pool 'ENHANCEMENT' - pool canonical vocabulary |
| enh_psi_bodyguard | ENHANCEMENT | type: proposal 'ENHANCEMENT_CHARACTER' vs pool 'ENHANCEMENT' - pool canonical vocabulary |
| enh_pulling_strings | ENHANCEMENT | type: proposal 'ENHANCEMENT_CHARACTER' vs pool 'ENHANCEMENT' - pool canonical vocabulary |
| fleet_first_battle_centauri | FLEET | type: proposal 'CENTAURI_FLEET' vs pool 'FLEET' - pool canonical vocabulary |
| fleet_first_battle_narn | FLEET | type: proposal 'NARN_FLEET' vs pool 'FLEET' - pool canonical vocabulary |
| fleet_fleet_of_the_line | FLEET | type: proposal 'HUMAN_FLEET' vs pool 'FLEET' - pool canonical vocabulary |
| fleet_garrison_centauri | FLEET | type: proposal 'CENTAURI_FLEET' vs pool 'FLEET' - pool canonical vocabulary |
| fleet_grey_council_fleet | FLEET | type: proposal 'MINBARI_FLEET' vs pool 'FLEET' - pool canonical vocabulary |

## 10. Title notes (23 rows — pool titles kept)

| id | resolution note (pool title kept) |
|---|---|
| enh_judgment_by_success | proposal 'Judgement by Success' vs pool 'Judgment by Success' - pool canonical vocabulary |
| event_level_the_playing_field | proposal 'Level the Playing Field' vs pool 'Level the Playing Field 3+9' - pool canonical vocabulary |
| fleet_expeditionary_human | proposal 'Expeditionary Fleet' vs pool 'Expeditionary Fleet (Human)' - pool canonical vocabulary |
| fleet_expeditionary_minbari | proposal 'Expeditionary Fleet' vs pool 'Expeditionary Fleet (Minbari)' - pool canonical vocabulary |
| fleet_expeditionary_narn | proposal 'Expeditionary Fleet' vs pool 'Expeditionary Fleet (Narn)' - pool canonical vocabulary |
| fleet_first_battle_human | proposal 'Earth Alliance Primary Battle Fleet' vs pool 'First Battle Fleet (Human)' - pool canonical vocabulary |
| fleet_homeworld_centauri | proposal 'Homeworld Fleet' vs pool 'Homeworld Fleet (Centauri)' - pool canonical vocabulary |
| fleet_homeworld_human | proposal 'Homeworld Fleet' vs pool 'Homeworld Fleet (Human)' - pool canonical vocabulary |
| fleet_homeworld_minbari | proposal 'Homeworld Fleet' vs pool 'Homeworld Fleet (Minbari)' - pool canonical vocabulary |
| fleet_homeworld_narn | proposal 'Homeworld Fleet' vs pool 'Homeworld Fleet (Narn)' - pool canonical vocabulary |
| fleet_picket_centauri | proposal 'Picket Fleet' vs pool 'Picket Fleet (Centauri)' - pool canonical vocabulary |
| fleet_picket_human | proposal 'Picket Fleet' vs pool 'Picket Fleet (Human)' - pool canonical vocabulary |
| fleet_picket_minbari | proposal 'Picket Fleet' vs pool 'Picket Fleet (Minbari)' - pool canonical vocabulary |
| fleet_picket_narn | proposal 'Picket Fleet' vs pool 'Picket Fleet (Narn)' - pool canonical vocabulary |
| fleet_second_battle_centauri | proposal 'Second Battle Fleet' vs pool 'Second Battle Fleet (Centauri)' - pool canonical vocabulary |
| fleet_second_battle_human | proposal 'Second Battle Fleet' vs pool 'Second Battle Fleet (Human)' - pool canonical vocabulary |
| fleet_second_battle_minbari | proposal 'Second Battle Fleet' vs pool 'Second Battle Fleet (Minbari)' - pool canonical vocabulary |
| fleet_second_battle_narn | proposal 'Second Battle Fleet' vs pool 'Second Battle Fleet (Narn)' - pool canonical vocabulary |
| fleet_third_battle_centauri | proposal 'Third Battle Fleet' vs pool 'Third Battle Fleet (Centauri)' - pool canonical vocabulary |
| fleet_third_battle_minbari | proposal 'Third Battle Fleet' vs pool 'Third Battle Fleet (Minbari)' - pool canonical vocabulary |
| fleet_utility_centauri | proposal 'Utility Fleet' vs pool 'Utility Fleet (Centauri)' - pool canonical vocabulary |
| fleet_utility_human | proposal 'Utility Fleet' vs pool 'Utility Fleet (Human)' - pool canonical vocabulary |
| fleet_utility_narn | proposal 'Utility Fleet' vs pool 'Utility Fleet (Narn)' - pool canonical vocabulary |

21 are the fleet `"(Faction)"` suffix pattern, plus
`enh_judgment_by_success` (Judgement/Judgment) and
`event_level_the_playing_field` (`3+9` suffix — pool title kept; the pool
title is the corrupted-by-errata form flagged in `card-pool-rewrite-v1.md`
section 1, and its disposition belongs to the B5-0103 rewrite decision, not to
this rollup).

## 11. Deluxe handling

- The transcripts cover the **premiere** pool 1:1; `deluxe.json` (383 records)
  has no transcript corpus and is **out of scope** for this rollup.
- 68 premiere transcripts carry **deluxe-printing-change annotations** (deluxe
  reprints with changed text or numbers). 5 of them carry explicit
  deluxe DOC-ONLY resolution keys (`deluxeannotation`,
  `deluxeannotationorphan`, `deluxepoolannotation`, `deluxerecord`); the rest
  note the annotation without declaring a difference.
- In all 68 cases **nothing from a deluxe annotation is applied** to the
  corrected pool: deluxe annotations are **unverified claims, not text** (the
  B5-0103 deliverable wording). The corrected pool reflects the premiere
  printed card only.
- `influenceReward` stays frozen at pool values in any downstream rewrite per
  the B5-0124/B5-0126/B5-0127 precedent. Within this rollup, the 10
  `influenceReward` resolutions (all conflicts) are `KEEP-POOL` under the
  master rule: the records never declare them, the proposals assert values,
  and those assertions are recorded as `proposedButRejected`.

## 12. Complete differing-field table (679 rows)

Every field whose corrected value differs from the pool value, across all 446
records. `action` is the resolution action that produced the corrected value.
Pool `<ABSENT>` = field not present in the pool record; long values are
truncated to 120 characters for the table.

| id | type | field | action | pool value | corrected value |
|---|---|---|---|---|---|
| aftermath_approval_of_the_grey | AFTERMATH | text | APPLY | Minbari only. Play after winning any conflict. Gain 1 Influence and heal one face-down character. | Target one of your supporting characters who is a Grey Council Member. Promote that character to the Inner Circle. |
| aftermath_assigning_blame | AFTERMATH | text | APPLY | Play after losing any conflict. One opponent loses 1 Influence. | Target ambassador loses 2 Diplomacy. |
| aftermath_battle_tested | AFTERMATH | text | APPLY | Play after participating in a Military conflict. One of your characters gains +1 Leadership permanently. | Target a character who led a participating fleet. Increase the target's Leadership by 1. If the target's fleet supported... |
| aftermath_blood_oath | AFTERMATH | text | APPLY | Play after losing any conflict. Declare a Blood Oath against the winner; your conflicts against them gain +2 for the res... | Target a participant character, and choose a player whose character opposed the conflict. The target participant charact... |
| aftermath_casualty_reports | AFTERMATH | text | APPLY | Play after a Military conflict. Each player who participated must rotate one fleet. Gain 1 Influence. | Each player with a participant supporting character who led a fleet in the conflict must discard one of those characters... |
| aftermath_combat_experience | AFTERMATH | text | APPLY | Play after participating in a Military conflict. Draw 1 card. | Participant character gains +1 Leadership. |
| aftermath_crisis_of_self | AFTERMATH | text | APPLY | Play on an opponent after they lose a conflict. That opponent must discard 2 cards. | Cannot target an ambassador. Rotate target participant character if he is ready. Owner must apply twice the character's ... |
| aftermath_despair | AFTERMATH | text | APPLY | Play on an opponent after they lose any conflict. That opponent loses 2 Influence. | Target a player with a Doom Mark. Whenever the player loses a conflict, all of his characters have -1 to each ability on... |
| aftermath_develop_relationship | AFTERMATH | text | APPLY | Play after any conflict. You and one other participant each draw 1 card. | Target another player's supporting character, after that character supports one of your conflicts. That character gains ... |
| aftermath_diplomatic_advantage | AFTERMATH | text | APPLY | Play after winning a Diplomacy conflict. Gain 2 Influence and draw 1 card. | Play on your ambassador. You must have won the conflict by 10 or more strength. You may draw 2 free cards instead of 1 d... |
| aftermath_disenchantment | AFTERMATH | text | APPLY | Play on an opponent after they lose a Diplomacy conflict. That opponent loses 1 Influence. | Demote target participant Inner Circle character, other than an ambassador, to a supporting character. The target charac... |
| aftermath_disgrace | AFTERMATH | text | APPLY | Play on an opponent after they lose a Military conflict. That opponent's ambassador is rotated until healed. | Target a participating supporting character. Fleets led by the character may not support or attack during conflicts init... |
| aftermath_enrage | AFTERMATH | text | APPLY | Play after losing a Diplomacy conflict. Immediately initiate a free Military conflict against the winner. | Target ambassador must apply 1 influence each turn at the beginning of the action round, or his Diplomacy ability for th... |
| aftermath_exploit_opportunities | AFTERMATH | text | APPLY | Play after winning an Intrigue conflict. Draw 2 cards. | Target ambassador gains +1 Intrigue and +1 Diplomacy. |
| aftermath_focus_your_efforts | AFTERMATH | text | APPLY | Play after winning any conflict. Move one card from your discard pile to your hand. | Target one of your participant characters. Reduce one of his abilities (of 2 or more) by 2, and raise another of his abi... |
| aftermath_glory | AFTERMATH | text | APPLY | Play after winning a Diplomacy or Military conflict. Gain 2 Influence. | Target ambassador gains a Destiny Mark. |
| aftermath_grievance | AFTERMATH | text | APPLY | Play after winning any conflict. One opponent must discard 1 card. | Target the winner of the conflict. Hold a Babylon 5 vote. If the vote passes, target loses 1 influence, while you and Ba... |
| aftermath_guilt | AFTERMATH | text | APPLY | Play on an opponent after they win a Military conflict. That opponent loses 1 Influence. | Target a character who led a fleet that made an attack during the conflict. Any fleets the character leads may not attac... |
| aftermath_harvest_souls | AFTERMATH | text | APPLY | Play after any conflict. Take 2 cards at random from the losing player's hand. | Rotate a Soul Hunter you control. Your ambassador gains all the Destiny Marks from all supporting characters neutralized... |
| aftermath_hidden_agent | AFTERMATH | text | APPLY | Play after winning an Intrigue conflict. Look at one opponent's hand and take 1 card of your choice. | Target your ambassador. Select another faction that participated in the conflict. Discard any Hidden Agent that faction ... |
| aftermath_hunted | AFTERMATH | text | APPLY | Play on an opponent after any Intrigue conflict. That opponent's highest-Intrigue character is damaged. | Target a participant character. Two influence must be applied each time the character is readied, or he remains rotated. |
| aftermath_in_the_line_of_duty | AFTERMATH | text | APPLY | Play after any conflict in which your ambassador participated. Heal your ambassador if damaged. | Play when a limited supporting character was neutralized during an attack. Remove the character from play. (No copy of t... |
| aftermath_inevitable_destiny | AFTERMATH | text | APPLY | Play after any conflict. Gain 1 Influence for each character you had participating. | Target a conflict that was just resolved. Go through your deck until you find the first aftermath playable on that confl... |
| aftermath_intolerable_interference | AFTERMATH | text | APPLY | Play after losing any conflict. Gain 1 Influence. The winner may not initiate a conflict against you next round. | Play after a conflict you initiated. Target one player who opposed your conflict, or attacked one of your characters, bu... |
| aftermath_it_will_be_his_undoing | AFTERMATH | text | APPLY | Play after losing any conflict. That opponent's ambassador loses 2 from all stats until end of round. | Target player loses 1 influence for each Doom Mark he has. Purge all his Doom Marks. (Discard this aftermath after play.... |
| aftermath_lamentations | AFTERMATH | text | APPLY | Play after losing any conflict. Heal one face-down character in your Inner Circle. | Target ambassador cannot participate in any conflict. Discard this aftermath at the beginning of the next aftermath roun... |
| aftermath_learning_experience | AFTERMATH | text | APPLY | Play after participating in an Intrigue conflict. Draw 1 card. | Participant character gains +1 Intrigue. |
| aftermath_left_vulnerable | AFTERMATH | text | APPLY | Play on an opponent after they lose a Diplomacy conflict. That opponent's characters lose 1 Diplomacy until end of round... | Each turn, all players may apply influence to lower one of the target ambassador's abilities. For every 3 influence a pl... |
| aftermath_loss_of_face | AFTERMATH | text | APPLY | Play on an opponent after they lose any conflict. That opponent loses 1 Influence. | If the final strength supporting the conflict was 0, the initiator of the conflict loses 1 influence. (Discard this afte... |
| aftermath_martyr | AFTERMATH | text | APPLY | Play after any conflict in which one of your characters was discarded. Gain 3 Influence. | Play on yourself. Discard one of your Inner Circle characters. Convert all of your Doom Marks into Destiny Marks. (Disca... |
| aftermath_negotiated_surrender | AFTERMATH | text | APPLY | Play after a Military conflict. The loser may keep one fleet from being rotated. Gain 1 Influence. | Target both parties in a war conflict. Reduce both parties' tension toward each other to 4 and end the war. The loser of... |
| aftermath_news_of_defeat | AFTERMATH | text | APPLY | Play after a Military conflict. The loser must discard 1 card. | Target a player who lost a fleet in the conflict. His ambassador loses 1 point from an ability of your choice. |
| aftermath_nightmares | AFTERMATH | text | APPLY | Play on an opponent after they lose any conflict. That opponent must skip drawing a card at end of this round. | Target participant character gains a Doom Mark. |
| aftermath_no_escape | AFTERMATH | text | APPLY | Play after a Military conflict. The loser may not withdraw any fleets; all committed fleets are rotated. | Discard one participant fleet that received at least half its printed military ability in damage during the turn. (Disca... |
| aftermath_older_but_wiser | AFTERMATH | text | APPLY | Play after participating in a Diplomacy conflict. Draw 1 card. | Participant character gains +1 Diplomacy. |
| aftermath_paying_for_sins | AFTERMATH | text | APPLY | Play on an opponent after they lose an Intrigue conflict. That opponent must rotate their highest-Intrigue character. | Target a participant Inner Circle character, besides the ambassador, who has a Doom Mark. Discard the target character. ... |
| aftermath_personal_enemies | AFTERMATH | text | APPLY | Play on an opponent after they lose any conflict. One of your characters gains +1 to all stats when opposing that player... | Target the ambassador. The ambassador's controller must apply 1 influence to rotate his ambassador during his action. |
| aftermath_personal_involvement | AFTERMATH | text | APPLY | Play after losing any conflict. Draw 1 card. | Discard a neutralized participant Inner Circle character. Cannot target an ambassador. (Discard this aftermath after pla... |
| aftermath_personal_sacrifice | AFTERMATH | text | APPLY | Play after winning any conflict. Gain 1 Influence. | Target your participant ambassador. The amount of damage required to neutralize your ambassador drops by 2. However, app... |
| aftermath_protests | AFTERMATH | text | APPLY | Play on an opponent after they lose a Diplomacy conflict. All other players gain 1 Influence. | Target ambassador's race must have unrest of 4 or 5. Target ambassador's highest ability drops to 0. Discard this card i... |
| aftermath_public_apology | AFTERMATH | text | RECOVER | Play on an opponent after they lose a Military conflict. That opponent loses 2 Influence. | If the initiator of the conflict neutralized another player's fleet in an attack, his ambassador's printed Diplomacy is ... |
| aftermath_racial_hatred | AFTERMATH | text | APPLY | Play on an opponent after they lose any conflict. All conflicts between you and that player gain +1 for the rest of the ... | Target player must have an unrest of 4 or more. Player must discard all characters he has in play who are not loyal to h... |
| aftermath_refugees | AFTERMATH | text | RECOVER | Play after winning a Military conflict. Gain 1 Influence for each Location card you have in play. | Play after a war conflict. Target player loses 1 influence, and Babylon 5 gains 1 influence. (Discard this aftermath aft... |
| aftermath_renowned_victory | AFTERMATH | text | APPLY | Play after winning a Military conflict. Gain 1 additional Influence. All your fleets gain +1 Military until end of round... | The initiator must have won the conflict by at least 5 strength and must have neutralized at least 5 Military strength o... |
| aftermath_repairing_the_past | AFTERMATH | text | RECOVER | Play after winning any conflict. Heal one face-down character in your Inner Circle. | Discard one aftermath that targets a card in your faction, or that targets your faction as a whole. (Discard this afterm... |
| aftermath_rescue | AFTERMATH | text | RECOVER | Play after a Military conflict. Return one rotated fleet to unrotated state. | The leader of a neutralized participant fleet is returned to an undamaged, but still rotated, condition. He gains a Doom... |
| aftermath_retribution | AFTERMATH | text | RECOVER | Play after winning any conflict. The loser must rotate one of their Inner Circle characters. | Target participant character takes 1 damage for each Inner Circle character you control who is not neutralized. (Discard... |
| aftermath_reverse_advances | AFTERMATH | text | RECOVER | Play after losing a Diplomacy or Intrigue conflict. Negate the winner's Influence gain. | Discard one aftermath that targets a card in another player's faction, or that targets his faction as a whole. (Discard ... |
| aftermath_rise_to_power | AFTERMATH | text | APPLY | Play after winning a Military conflict. Gain 2 Influence. | Rotate your ambassador and one other character you control with at least 3 Intrigue. Purge up to two Destiny Marks from ... |
| aftermath_rivalry | AFTERMATH | text | RECOVER | Play after participating in a Diplomacy conflict. Gain 1 Influence if you were the initiator or if you supported the win... | Choose two non-ambassador Inner Circle characters you control, at least one of whom must be a participant character. The... |
| aftermath_secondary_experience | AFTERMATH | text | APPLY | Play after any conflict in which you participated as a supporter and the initiator won. Gain 1 Influence. | Target a participant character whose ability used in the conflict is not his highest ability. Character gains +2 in the ... |
| aftermath_skeletons_in_the_closet | AFTERMATH | text | APPLY | Play after any conflict. Look at the losing player's hand; you may discard 1 card from it. | Target a participant character. All of the character's abilities drop by 1 per Doom Mark he has, to a minimum of 1. Purg... |
| aftermath_successful_manipulation | AFTERMATH | text | APPLY | Play after winning an Intrigue conflict. Draw 2 cards. | Target ambassador gains +2 Intrigue. |
| aftermath_under_pressure | AFTERMATH | text | APPLY | Play after losing an Intrigue conflict. Gain 1 Influence. | Target participant character loses 3 Intrigue (to a minimum of 1). Discard this aftermath when his faction wins an Intri... |
| aftermath_united_front | AFTERMATH | text | APPLY | Play after winning a Diplomacy conflict. Gain 1 Influence and draw 1 card. | Your ambassador gains +3 Diplomacy while supporting conflicts you initiate. |
| aftermath_vendetta | AFTERMATH | text | APPLY | Play after losing any conflict. The winner's next conflict gain is reduced by 2. | Target one of your characters. Play only after another player has neutralized one of your supporting characters in an at... |
| aftermath_war_hero | AFTERMATH | text | APPLY | Play after winning a Military conflict. One of your characters gains +2 Leadership permanently. | Target an ambassador after his faction captures a location. The ambassador gains +2 Diplomacy and +2 Leadership. |
| aftermath_wear_and_tear | AFTERMATH | text | APPLY | Play after a Military conflict. All fleets that participated are rotated. | Inflict 1 point of damage on every fleet that participated in the conflict. (Discard this aftermath after play.) |
| aftermath_wounded | AFTERMATH | text | APPLY | Play on an opponent after they lose an Intrigue or Military conflict. One of their Inner Circle characters is damaged. | Target participant character is neutralized, and takes 1 point of severe damage for each Doom Mark he has. (Discard this... |
| agenda_a_rising_power | AGENDA | text | APPLY | Win Condition: Reach 20 Influence. Ongoing: Gain 1 additional Influence whenever you win a Diplomacy conflict. | Rotate this agenda to provide +5 support to any Diplomacy conflict that will give you influence. Count each 10 Diplomacy... |
| agenda_alliance_of_races | AGENDA | text | APPLY | Human only. Win Condition: Reach 20 Influence. Ongoing: When you support another player's Diplomacy conflict and they wi... | You may transfer 1 influence per turn to Babylon 5. If Babylon 5 reaches 20 influence before the Shadow War begins, coun... |
| agenda_as_it_was_meant_to_be | AGENDA | text | APPLY | Major Agenda. Win Condition: Reach 20 Influence. Ongoing: Once per round, you may rotate this Agenda to force all other ... | If the top card on your discard pile is a character, enhancement, group or fleet you may purge a Destiny Mark as an acti... |
| agenda_defense_in_depth | AGENDA | text | APPLY | Win Condition: Reach 20 Influence. Ongoing: When an opponent targets your character with a conflict, you may rotate this... | All of your fleets gain +2 Military while you are the target of a Military conflict. All of your locations gain +5 Milit... |
| agenda_finish_the_war | AGENDA | text | APPLY | Minbari only. Win Condition: Reach 20 Influence. Ongoing: Your Military conflicts against Human players gain +3. | Once per turn you may lose 1 influence to raise your tension toward the Humans by 1. If your tension toward the Humans i... |
| agenda_forced_evolution | AGENDA | text | APPLY | Major Agenda. Win Condition: Have the most characters in your Inner Circle. Ongoing: Characters you recruit cost 1 less ... | Requires 5 Shadow Marks. Count the Shadow's influence minus the Vorlon's influence as power. You may transfer 1 influenc... |
| agenda_growth_in_chaos | AGENDA | text | APPLY | Centauri only. Win Condition: Reach 20 Influence. Ongoing: Gain 1 Influence whenever any player loses an Intrigue confli... | Your ambassador gains a Shadow Mark. The cost for you to play cards requiring Shadow Marks is reduced by 1 for each Shad... |
| agenda_higher_calling | AGENDA | text | APPLY | Major Agenda. Win Condition: Reach 20 Influence. Ongoing: Gain 1 Influence at the start of each round. | Count each 2 Destiny Marks your characters have as 1 power. Your ambassador gains +4 to each of his abilities while part... |
| agenda_imperialism | AGENDA | text | APPLY | Win Condition: Reach 20 Influence. Ongoing: Your Military conflicts reward 1 additional Influence when won. | Your ambassador gains +2 Leadership. Gain +2 influence for each location you capture. Lose 2 influence if a location you... |
| agenda_infiltrate_and_exploit | AGENDA | text | APPLY | Win Condition: Reach 20 Influence. Ongoing: Gain 1 Influence whenever an opponent plays an Event card. | Apply 5 influence to initiate an Intrigue conflict. Choose one of the following goals, which will occur if successful: G... |
| agenda_knowledge_is_power | AGENDA | text | APPLY | Win Condition: Reach 20 Influence. Ongoing: Once per round, draw 1 extra card. | Your ambassador gains +2 Intrigue. Apply 7 influence to initiate an Intrigue conflict. If you win by 5 or more, your tar... |
| agenda_leading_the_races | AGENDA | text | APPLY | Human only. Win Condition: Reach 20 Influence. Ongoing: Gain 1 Influence whenever you initiate a conflict that another p... | For each Destiny Mark your ambassador has, the cost for you to sponsor any character is reduced by 1. Count each racial ... |
| agenda_maintain_the_peace | AGENDA | text | APPLY | Major Agenda. Win Condition: Reach 20 Influence. Ongoing: Gain 2 Influence instead of 1 when you successfully stop a Mil... | You must have at least 20 Military in ready fleets to sponsor this agenda. Rotate as an action to initiate a Military co... |
| agenda_meddling_with_others | AGENDA | text | APPLY | Win Condition: Reach 20 Influence. Ongoing: When an opponent wins a conflict by more than 3, gain 1 Influence. | Your ambassador gains a Doom Mark. Apply 5 influence to initiate one conflict against a target race: Intrigue: If succes... |
| agenda_never_again | AGENDA | text | APPLY | Narn only. Win Condition: Reach 20 Influence. Ongoing: Gain 2 Influence whenever you win a Military conflict against the... | All of your fleets gain +2 Military while you are the target of a Military conflict. Count each ready fleet you have wit... |
| agenda_order_above_all | AGENDA | text | APPLY | Major Agenda. Win Condition: Have more total Military strength than any other player. Ongoing: Your fleets gain +1 Milit... | Requires 5 Vorlon Marks. Count the Vorlon's influence minus the Shadow's influence as power. You may transfer 1 influenc... |
| agenda_peace_in_our_time | AGENDA | text | APPLY | Win Condition: Reach 20 Influence. Ongoing: Gain 1 Influence for each round in which no Military conflict occurs. | Count every 3 points of Babylon 5 influence as 1 power. Target a race. You may apply 10 influence plus 1 per fleet of th... |
| agenda_power_politics | AGENDA | text | APPLY | Win Condition: Reach 20 Influence. Ongoing: When you play an Event card during another player's turn, gain 1 Influence. | Your ambassador gains +1 Diplomacy. Apply 9 influence to initiate a Diplomacy Conflict. Any player may be supported in t... |
| agenda_revenge | AGENDA | text | APPLY | Narn only. Win Condition: Reach 20 Influence. Ongoing: Once per round, you may spend 1 Influence to add 2 to your Milita... | All of your fleets gain +2 Military while attacking Centauri fleets. Your tension toward the Centauri counts as power. G... |
| agenda_rise_of_the_republic | AGENDA | text | APPLY | Centauri only. Win Condition: Reach 20 Influence. Ongoing: Gain 1 Influence for each Centauri Location card you have in ... | All of your fleets gain +1 Military. Your highest tension value counts as power. Once per turn you may apply 15 Diplomac... |
| agenda_seizing_advantage | AGENDA | text | APPLY | Major Agenda. Win Condition: Reach 20 Influence. Ongoing: When any player is eliminated from a conflict, gain 1 Influenc... | Pay 5 influence (in addition to other conflict requirements) to play a conflict card from another player's discard pile ... |
| agenda_seizing_advantage | AGENDA | isMajorAgenda | APPLY | True | False |
| agenda_seizing_advantage | AGENDA | winCondition | APPLY-NULL-FLAG | INFLUENCE_20 | <null> |
| agenda_seizing_advantage | AGENDA | cost | APPLY | <ABSENT> | 5 |
| agenda_servants_of_order | AGENDA | text | APPLY | Minbari only. Win Condition: Have the most characters in your Inner Circle. Ongoing: At the start of each round, if you ... | Your ambassador gains a Vorlon Mark. Purge a Vorlon Mark to go through your deck until you find the first card requiring... |
| agenda_servants_of_order | AGENDA | winCondition | APPLY-NULL-FLAG | MOST_INNER_CIRCLE | <null> |
| agenda_strength_in_adversity | AGENDA | text | APPLY | Win Condition: Reach 20 Influence. Ongoing: Gain 1 Influence whenever one of your characters is damaged in a conflict. | Rotate this agenda to apply support or opposition to any conflict. The amount applied is equal to the difference between... |
| agenda_strength_in_adversity | AGENDA | winCondition | APPLY-NULL-FLAG | INFLUENCE_20 | <null> |
| agenda_support_of_the_mighty | AGENDA | text | APPLY | Win Condition: Reach 20 Influence. Ongoing: When you support another player's conflict, gain 1 Influence if that player ... | Your cost to sponsor any character with an ability of 6 or higher is reduced by 2. Count each of your ready characters w... |
| agenda_support_of_the_mighty | AGENDA | winCondition | APPLY-NULL-FLAG | INFLUENCE_20 | <null> |
| agenda_the_hope_of_peace | AGENDA | text | APPLY | Win Condition: Reach 20 Influence. Ongoing: Gain 1 Influence at the end of any round in which no conflict was lost by yo... | Each character you control gains +1 Diplomacy. Count every 4 points of Babylon 5's influence as 1 power. |
| agenda_the_hope_of_peace | AGENDA | winCondition | APPLY-NULL-FLAG | INFLUENCE_20 | <null> |
| agenda_total_war | AGENDA | text | APPLY | Win Condition: Have strictly more total Military than every other player. Ongoing: Your fleets gain +1 Military. You may... | Your ambassador loses 2 Diplomacy and gains a Doom Mark, but gains +2 Leadership while you are at war. If a war conflict... |
| agenda_total_war | AGENDA | winCondition | APPLY-NULL-FLAG | MILITARY_SUPREMACY | <null> |
| char_adira_tyree | CHARACTER | text | APPLY | While Adira Tyree is in your Inner Circle, you may look at one opponent's hand once per round. | Every time Adira attacks or is attacked and is not neutralized, she gains +1 Intrigue. |
| char_ashan | CHARACTER | text | RECOVER | Minbari character. Supporting role only. | Religious Caste. Ashan is a member of the Third Fane of Chudomo. Under orders from his sect, he will lie about Captain S... |
| char_bester | CHARACTER | text | APPLY | Psi Corps. When Bester participates in a Psi conflict, add 3 to your total instead of his Psi stat. Bester may not be he... | You must draw 2 free cards (instead of 1) per turn while you control Bester. Bester cannot become an Inner Circle charac... |
| char_carn_mollari | CHARACTER | text | APPLY | While Carn Mollari is in your Inner Circle, gain 1 extra Influence when you win a Diplomacy conflict. | Cam Mollari is the nephew of Londo Mollari. Cam wanted to join the Centauri military, but Londo had him assigned to the ... |
| char_catherine_sakai | CHARACTER | text | APPLY | Neutral character. Catherine Sakai may be recruited by any faction. While in Inner Circle, draw 1 additional card per ro... | Rotate Catherine Sakai and apply 5 influence. Go through your deck until you find the first location. Put the location i... |
| char_centauri_agent | CHARACTER | text | APPLY | Generic Centauri agent. | Multiple. |
| char_centauri_aide | CHARACTER | text | APPLY | Generic Centauri aide. | Multiple. |
| char_centauri_captain | CHARACTER | text | APPLY | Generic Centauri captain. +1 Military to one Centauri fleet while in Inner Circle. | Multiple. |
| char_centauri_telepath | CHARACTER | text | APPLY | Centauri Telepath may participate in Psi conflicts as a supporting character. | Rotate Centauri Telepath to look at 3 random cards from one player's hand. You may place one of these cards on top of hi... |
| char_cynthia_torqueman | CHARACTER | text | APPLY | ISN reporter. While in Inner Circle, once per round you may force one opponent to reveal the top card of their draw pile... | Rotate Cynthia Torqueman to support or oppose any number of conflicts at the same time. You decide whether she supports ... |
| char_dan_randall | CHARACTER | text | APPLY | Neutral character. Supporting role only. | Media Character. Rotate Dan Randall and apply 3 influence to force another player to apply 4 influence (for no effect). |
| char_dan_randall | CHARACTER | diplomacy | APPLY | 2 | 1 |
| char_dan_randall | CHARACTER | intrigue | APPLY | 2 | 0 |
| char_dan_randall | CHARACTER | leadership | APPLY | 1 | 0 |
| char_dan_randall | CHARACTER | traits | APPLY | <ABSENT> | [Media Character] |
| char_delenn | CHARACTER | text | APPLY | Minbari Ambassador. Delenn begins the game in your Ambassador Zone. | Minbari Starting Ambassador. Grey Council Member. Religious Caste. |
| char_delenn | CHARACTER | diplomacy | APPLY | 7 | 6 |
| char_delenn | CHARACTER | intrigue | APPLY | 3 | 0 |
| char_delenn | CHARACTER | psi | APPLY | 2 | 0 |
| char_delenn | CHARACTER | leadership | APPLY | 5 | 3 |
| char_delenn | CHARACTER | traits | APPLY | <ABSENT> | [Minbari Starting Ambassador,Grey Council Member,Religious Caste] |
| char_delenn_transformed | CHARACTER | text | APPLY | Replaces Delenn in your Ambassador Zone. All your Diplomacy and Psi conflict totals gain +3. Human and Minbari character... | Religious Caste. You may sponsor characters from other races at -2 cost. The Chrysalis event is required to bring Delenn... |
| char_delenn_transformed | CHARACTER | diplomacy | APPLY | 8 | 7 |
| char_delenn_transformed | CHARACTER | intrigue | APPLY | 3 | 0 |
| char_delenn_transformed | CHARACTER | psi | APPLY | 5 | 0 |
| char_delenn_transformed | CHARACTER | leadership | APPLY | 6 | 4 |
| char_delenn_transformed | CHARACTER | traits | APPLY | <ABSENT> | [Religious Caste] |
| char_dhaliri | CHARACTER | text | APPLY | Minbari character. While in Inner Circle, opponents must spend 1 extra Influence to target your characters with Intrigue... | Grey Council Member. Religious Caste. When Dhaliri is neutralized, he suffers 1 additional point of severe damage. |
| char_dhaliri | CHARACTER | diplomacy | APPLY | 3 | 6 |
| char_dhaliri | CHARACTER | psi | APPLY | 2 | 0 |
| char_dhaliri | CHARACTER | leadership | APPLY | 2 | 0 |
| char_dhaliri | CHARACTER | traits | APPLY | <ABSENT> | [Grey Council Member,Religious Caste] |
| char_disaffected_centauri | CHARACTER | text | APPLY | May be recruited by any non-Centauri faction. While in Inner Circle, cancel 1 Influence gain of the Centauri player each... | Multiple. Each player may only have 1 Disaffected Centauri in play. While Disaffected Centauri is a member of your Inner... |
| char_disaffected_centauri | CHARACTER | diplomacy | APPLY | 3 | 2 |
| char_disaffected_centauri | CHARACTER | intrigue | APPLY | 3 | 0 |
| char_disaffected_centauri | CHARACTER | leadership | APPLY | 1 | 0 |
| char_disaffected_centauri | CHARACTER | traits | APPLY | <ABSENT> | [Multiple] |
| char_disaffected_human | CHARACTER | text | APPLY | May be recruited by any non-Human faction. While in Inner Circle, cancel 1 Influence gain of the Human player each round... | Multiple. Each player may only have 1 Disaffected Human in play. While Disaffected Human is a member of your Inner Circl... |
| char_disaffected_human | CHARACTER | diplomacy | APPLY | 3 | 2 |
| char_disaffected_human | CHARACTER | intrigue | APPLY | 3 | 0 |
| char_disaffected_human | CHARACTER | leadership | APPLY | 1 | 0 |
| char_disaffected_human | CHARACTER | traits | APPLY | <ABSENT> | [Multiple] |
| char_disaffected_minbari | CHARACTER | text | APPLY | May be recruited by any non-Minbari faction. While in Inner Circle, cancel 1 Influence gain of the Minbari player each r... | Multiple. Each player may only have 1 Disaffected Minbari in play. While Disaffected Minbari is a member of your Inner C... |
| char_disaffected_minbari | CHARACTER | diplomacy | APPLY | 3 | 2 |
| char_disaffected_minbari | CHARACTER | intrigue | APPLY | 3 | 0 |
| char_disaffected_minbari | CHARACTER | leadership | APPLY | 1 | 0 |
| char_disaffected_minbari | CHARACTER | traits | APPLY | <ABSENT> | [Multiple] |
| char_disaffected_narn | CHARACTER | text | APPLY | May be recruited by any non-Narn faction. While in Inner Circle, cancel 1 Influence gain of the Narn player each round. | Multiple. Each player may only have 1 Disaffected Narn in play. While Disaffected Narn is a member of your Inner Circle,... |
| char_disaffected_narn | CHARACTER | diplomacy | APPLY | 3 | 2 |
| char_disaffected_narn | CHARACTER | intrigue | APPLY | 3 | 0 |
| char_disaffected_narn | CHARACTER | leadership | APPLY | 1 | 0 |
| char_disaffected_narn | CHARACTER | traits | APPLY | <ABSENT> | [Multiple] |
| char_draal | CHARACTER | text | APPLY | Draal may not be targeted by Conflict cards. While in your Inner Circle, draw one extra card per round. | Religious Caste. When attacking or being attacked, Draal applies his damage before his opponent. |
| char_draal | CHARACTER | diplomacy | APPLY | 5 | 3 |
| char_draal | CHARACTER | intrigue | APPLY | 2 | 0 |
| char_draal | CHARACTER | psi | APPLY | 4 | 0 |
| char_draal | CHARACTER | leadership | APPLY | 3 | 0 |
| char_draal | CHARACTER | traits | APPLY | <ABSENT> | [Religious Caste] |
| char_drigo | CHARACTER | text | APPLY | Centauri character. | You may play character enhancements on Drigo at -2 influence cost. |
| char_drigo | CHARACTER | intrigue | APPLY | 3 | 4 |
| char_drigo | CHARACTER | leadership | APPLY | 1 | 0 |
| char_dunar | CHARACTER | text | APPLY | Narn character. While in Inner Circle, your Intrigue conflicts gain +1. | Member of the Kha'Ri. If Du'Nar is injured but not neutralized, remove 1 damage token from him during each ready round. |
| char_dunar | CHARACTER | traits | APPLY | <ABSENT> | [Kha'Ri] |
| char_durlan | CHARACTER | text | APPLY | Minbari character. Supporting role only. | Grey Council Member. Worker Caste. Rotate to give a character +1 Leadership for the rest of the turn. |
| char_durlan | CHARACTER | traits | APPLY | <ABSENT> | [Grey Council Member,Worker Caste] |
| char_durog | CHARACTER | text | APPLY | Narn character. Supporting role only. Du'Rog may join Intrigue conflicts. | If Du'Rog is discarded from play, you may cause 4 points of damage to any Narn character. |
| char_elric | CHARACTER | text | APPLY | Technomage. May be recruited by any faction. While in Inner Circle, once per game you may return all cards in your disca... | Techno-mage. Treat Elric as a Seeress. Discard Elric if the Shadow War has started. Discard Elric if you have any Shadow... |
| char_elric | CHARACTER | traits | APPLY | <ABSENT> | [Techno-mage,Seeress] |
| char_emperor_turhan | CHARACTER | text | APPLY | While Emperor Turhan is in your Inner Circle, you may not initiate Military conflicts. At the start of each round, gain ... | Centauri Emperor. Emperor Turhan cannot become an Inner Circle character. Rotate to alter any Centauri tension by 1. |
| char_emperor_turhan | CHARACTER | traits | APPLY | <ABSENT> | [Centauri Emperor] |
| char_frederick_lantz | CHARACTER | text | APPLY | Human character. While in Inner Circle, gain 1 additional Influence from Diplomacy conflicts. | If there are any conflicts in play which can raise tension that Frederick Lantz can oppose, Frederick Lantz must oppose ... |
| char_gdrog | CHARACTER | text | APPLY | Narn character. Supporting role only. | Any ready fleet led by G'Drog can take damage in place of any other Narn fleet being attacked. G'Drog's fleet is then ro... |
| char_general_franklin | CHARACTER | text | APPLY | While General Franklin is in your Inner Circle, all your fleets gain +1 Military. | General Franklin gains +5 Leadership while leading a fleet that is supporting a Military conflict that targets a locatio... |
| char_general_hague | CHARACTER | text | APPLY | While General Hague is in your Inner Circle, you may initiate Military conflicts even when another player has declared a... | Rotate General Hague as an action to add a construction token to this card. Each time you sponsor a fleet, remove all co... |
| char_gkar | CHARACTER | text | APPLY | Narn Ambassador. G'Kar begins the game in your Ambassador Zone. | Starting Narn Ambassador. Member of the Kha'Ri. G'Kar gains +2 Intrigue while he is the target of an Intrigue conflict. |
| char_gkar | CHARACTER | traits | APPLY | <ABSENT> | [Kha'Ri,Ambassador] |
| char_gsten | CHARACTER | text | APPLY | While G'Sten is in your Inner Circle, all your Military conflicts gain +2 and your fleets are immune to Enhancement card... | While ready, you may cause a Narn fleet that is attacked to suffer only half damage. If this effect is applied, rotate G... |
| char_gsten | CHARACTER | diplomacy | APPLY | 2 | 8 |
| char_gsten | CHARACTER | intrigue | APPLY | 3 | 5 |
| char_gsten | CHARACTER | leadership | APPLY | 6 | 0 |
| char_gsten | CHARACTER | traits | APPLY | <ABSENT> | [Narn Warleader,Member of the Kha'Ri] |
| char_hedronn | CHARACTER | text | APPLY | While Hedronn is in your Inner Circle, Minbari faction Agendas cost 1 less Influence to play. | Rotate Hedronn and target a Minbari character. The target character rotates (for no effect). |
| char_hedronn | CHARACTER | diplomacy | APPLY | 4 | 6 |
| char_hedronn | CHARACTER | psi | APPLY | 2 | 0 |
| char_hedronn | CHARACTER | leadership | APPLY | 3 | 0 |
| char_hedronn | CHARACTER | traits | APPLY | <ABSENT> | [Grey Council Member,Warrior Caste] |
| char_human_agent | CHARACTER | text | APPLY-NULL-FLAG | Generic Human agent. |  |
| char_human_agent | CHARACTER | traits | APPLY | <ABSENT> | [Multiple] |
| char_human_aide | CHARACTER | text | APPLY-NULL-FLAG | Generic Human aide. |  |
| char_human_aide | CHARACTER | traits | APPLY | <ABSENT> | [Multiple] |
| char_human_captain | CHARACTER | text | APPLY-NULL-FLAG | Generic Human captain. +1 Military to one Human fleet while in Inner Circle. |  |
| char_human_captain | CHARACTER | traits | APPLY | <ABSENT> | [Multiple] |
| char_jadoc | CHARACTER | text | APPLY | Narn character. Supporting role only. | While ready, you may negate any event being played. Discard Ja'Doc when this effect is used. |
| char_jadoc | CHARACTER | diplomacy | APPLY | 1 | 2 |
| char_jadoc | CHARACTER | intrigue | APPLY | 2 | 4 |
| char_jadoc | CHARACTER | leadership | APPLY | 2 | 0 |
| char_jason_ironheart | CHARACTER | text | APPLY | Psi mutant. May be recruited by any faction. While in Inner Circle, your Psi conflicts gain +4. After winning a Psi conf... | Jason Ironheart gains +2 Psi during each ready round. If Jason Ironheart's Psi is 20 or higher during the resolution rou... |
| char_jason_ironheart | CHARACTER | traits | APPLY | <ABSENT> | [Unique] |
| char_jeffrey_sinclair | CHARACTER | text | APPLY | Human Ambassador. Jeffrey Sinclair begins the game in your Ambassador Zone. He may not be removed from play by card effe... | Rotate Jeffrey Sinclair to prevent the Minbari tension toward the Humans from increasing for the rest of the turn. |
| char_jeffrey_sinclair | CHARACTER | diplomacy | APPLY | 5 | 4 |
| char_jeffrey_sinclair | CHARACTER | leadership | APPLY | 4 | 0 |
| char_jeffrey_sinclair | CHARACTER | traits | APPLY | <ABSENT> | [Starting Human Ambassador] |
| char_jhadur | CHARACTER | text | APPLY | Deathwalker. May be recruited by any faction. While in Inner Circle, your Diplomacy conflicts gain +3. Cannot be healed. | Any fleet may rotate to attack a fleet led by Jha'Dur. |
| char_jhadur | CHARACTER | traits | APPLY | <ABSENT> | [Unique] |
| char_john_sheridan | CHARACTER | text | APPLY | When John Sheridan participates in a Military conflict, add 2 to your fleet's Military total. | John Sheridan may replace Jeffrey Sinclair. Whenever John Sheridan gains a mark of a type he does not have, he gains an ... |
| char_john_sheridan | CHARACTER | intrigue | APPLY | 3 | 2 |
| char_john_sheridan | CHARACTER | leadership | APPLY | 6 | 4 |
| char_kalain | CHARACTER | text | APPLY | Minbari character. While in Inner Circle, your Military conflicts gain +1. | Warrior Caste. The fleet Kalain is leading may rotate to attack a Human fleet. Human fleets may attack Kalain's fleet in... |
| char_kalain | CHARACTER | traits | APPLY | <ABSENT> | [Warrior Caste] |
| char_khamak | CHARACTER | text | APPLY | While Kha'Mak is in your Inner Circle, once per round you may cancel one opponent's Event card by discarding a card. | Narn Character. Representative of the Kha'Ri. Cannot become an Inner Circle character. Rotate to reduce the cost of the ... |
| char_kodath | CHARACTER | text | APPLY | Narn character. Supporting role only. | Narn Ambassador's Assistant. |
| char_kosh_naranek | CHARACTER | text | APPLY | Vorlon Ambassador. May be recruited by any faction. While in Inner Circle, all your Diplomacy conflicts gain +2. Kosh Na... | Vorlon Character. Once played, Kosh Naranek is treated as a Group instead of a Character. For every 3 influence any play... |
| char_lady_ladira | CHARACTER | text | APPLY | Once per round, you may look at the top card of any player's draw pile. | Lady Ladira is a seer and prophetess. When she arrives on Babylon 5, she is struck by a compelling vision â€” the statio... |
| char_lady_ladira | CHARACTER | psi | APPLY | 2 | 0 |
| char_lady_ladira | CHARACTER | traits | APPLY | <ABSENT> | [Seeress] |
| char_lady_morella | CHARACTER | text | APPLY | While Lady Morella is in your Inner Circle, once per game you may return one of your discarded character cards to your h... | Lady Morella is the wife of Emperor Turhan. She is also a prophetess, able to see into the future. Londo may request her... |
| char_lady_morella | CHARACTER | diplomacy | APPLY | 4 | 5 |
| char_lady_morella | CHARACTER | intrigue | APPLY | 2 | 3 |
| char_lady_morella | CHARACTER | psi | APPLY | 3 | 0 |
| char_lady_morella | CHARACTER | traits | APPLY | <ABSENT> | [Seeress] |
| char_lennier | CHARACTER | text | APPLY | While Lennier is in your Inner Circle, once per round you may move a card from your discard pile to the bottom of your d... | Minbari Ambassador's Assistant. Religious Caste. Lennier's Intrigue may only be used to oppose Intrigue conflicts. While... |
| char_lennier | CHARACTER | traits | APPLY | <ABSENT> | [Minbari Ambassador's Assistant,Religious Caste] |
| char_londo_mollari | CHARACTER | text | APPLY | Centauri Ambassador. Londo Mollari begins the game in your Ambassador Zone. | Centauri Starting Ambassador. If Londo gains a weapon enhancement, he gains a Strife Mark. |
| char_londo_mollari | CHARACTER | diplomacy | APPLY | 5 | 4 |
| char_londo_mollari | CHARACTER | intrigue | APPLY | 6 | 4 |
| char_londo_mollari | CHARACTER | traits | APPLY | <ABSENT> | [Centauri Starting Ambassador] |
| char_lord_kiro | CHARACTER | text | APPLY | Lord Kiro may participate in Intrigue conflicts against any faction. | Rotate and discard Lord Kiro to go through your deck, find The Eye, and play it on your ambassador for no cost, then shu... |
| char_lord_kiro | CHARACTER | diplomacy | APPLY | 2 | 0 |
| char_lord_kiro | CHARACTER | intrigue | APPLY | 4 | 3 |
| char_lord_kiro | CHARACTER | leadership | APPLY | 2 | 4 |
| char_lord_refa | CHARACTER | text | APPLY | While Lord Refa is in your Inner Circle, your Intrigue conflict totals gain +2. | Centauri unrest grows by 1 when Lord Refa is sponsored. |
| char_lord_refa | CHARACTER | diplomacy | APPLY | 2 | 3 |
| char_lord_valo | CHARACTER | text | APPLY | Generic Centauri noble. | Rotate Lord Valo and any other character you control to remove one mark from that character. |
| char_lord_valo | CHARACTER | leadership | APPLY | 1 | 3 |
| char_lovell | CHARACTER | text | APPLY | Minbari character. Once per round, Lovell may add 1 to your Diplomacy conflict total. | Religious Caste. Rotate Lovell to attack a Human character using Lovell's Intrigue. Discard Lovell when he makes this at... |
| char_lovell | CHARACTER | diplomacy | APPLY | 3 | 0 |
| char_lovell | CHARACTER | intrigue | APPLY | 1 | 2 |
| char_lovell | CHARACTER | psi | APPLY | 1 | 0 |
| char_lovell | CHARACTER | leadership | APPLY | 1 | 0 |
| char_lovell | CHARACTER | traits | APPLY | <ABSENT> | [Religious Caste] |
| char_luis_santiago | CHARACTER | text | APPLY | While Luis Santiago is in your Ambassador Zone (not Inner Circle), gain 2 Influence at the start of each round. | Earth Alliance President. Luis Santiago cannot become an Inner Circle character. Rotate Luis Santiago to move any altere... |
| char_luis_santiago | CHARACTER | diplomacy | APPLY | 5 | 12 |
| char_luis_santiago | CHARACTER | intrigue | APPLY | 3 | 0 |
| char_luis_santiago | CHARACTER | leadership | APPLY | 4 | 0 |
| char_luis_santiago | CHARACTER | traits | APPLY | <ABSENT> | [Earth Alliance President] |
| char_lyndisty | CHARACTER | text | APPLY | Centauri character. May join any conflict as a supporter. | Rotate Lyndisty to increase the damage on any Narn character who has been damaged but not neutralized this turn by 3. |
| char_lyndisty | CHARACTER | diplomacy | APPLY | 2 | 0 |
| char_lyndisty | CHARACTER | intrigue | APPLY | 3 | 2 |
| char_lyndisty | CHARACTER | leadership | APPLY | 1 | 0 |
| char_lyta_alexander | CHARACTER | text | APPLY | Neutral telepath. May be recruited by any faction. Adds Psi to any faction's Psi conflict. | The cost to play Lyta Alexander is reduced by the number of Vorlon Marks in your faction. |
| char_lyta_alexander | CHARACTER | diplomacy | APPLY | 2 | 0 |
| char_lyta_alexander | CHARACTER | intrigue | APPLY | 2 | 1 |
| char_lyta_alexander | CHARACTER | leadership | APPLY | 1 | 0 |
| char_marcus_cole | CHARACTER | text | APPLY | Ranger. May be recruited by any faction. While in Inner Circle, your Military conflicts gain +2 and your Intrigue confli... | Ranger. The Human and Minbari players may sponsor Marcus Cole as if he had a 7 cost. While you control Marcus Cole, the ... |
| char_marcus_cole | CHARACTER | diplomacy | APPLY | 3 | 0 |
| char_marcus_cole | CHARACTER | intrigue | APPLY | 4 | 5 |
| char_marcus_cole | CHARACTER | leadership | APPLY | 4 | 2 |
| char_marcus_cole | CHARACTER | traits | APPLY | <ABSENT> | [Ranger] |
| char_mary_ann_cramer | CHARACTER | text | APPLY | Neutral character. Supporting role only. | Media Character. Rotate to move one tension rating of any player by 1. |
| char_mary_ann_cramer | CHARACTER | diplomacy | APPLY | 2 | 0 |
| char_mary_ann_cramer | CHARACTER | intrigue | APPLY | 2 | 1 |
| char_mary_ann_cramer | CHARACTER | leadership | APPLY | 1 | 0 |
| char_mary_ann_cramer | CHARACTER | traits | APPLY | <ABSENT> | [Media Character] |
| char_miagi_hidoshi | CHARACTER | text | APPLY | Human character. Supporting role only. | Earth Alliance Senator. For every 2 influence you apply, Miagi Hidoshi gains +1 Diplomacy for the rest of the turn, up t... |
| char_miagi_hidoshi | CHARACTER | diplomacy | APPLY | 2 | 6 |
| char_miagi_hidoshi | CHARACTER | intrigue | APPLY | 2 | 0 |
| char_miagi_hidoshi | CHARACTER | leadership | APPLY | 2 | 0 |
| char_miagi_hidoshi | CHARACTER | traits | APPLY | <ABSENT> | [Earth Alliance Senator] |
| char_michael_garibaldi | CHARACTER | text | APPLY | While Michael Garibaldi is in your Inner Circle, once per round you may look at the top card of one opponent's draw pile... | Michael Garibaldi's Intrigue is doubled while he is opposing an Intrigue conflict or while he is attacked. Michael Garib... |
| char_michael_garibaldi | CHARACTER | diplomacy | APPLY | 2 | 0 |
| char_michael_garibaldi | CHARACTER | intrigue | APPLY | 5 | 3 |
| char_michael_garibaldi | CHARACTER | leadership | APPLY | 3 | 0 |
| char_minbari_agent | CHARACTER | text | APPLY | Generic Minbari agent. | Worker Caste. Multiple. |
| char_minbari_agent | CHARACTER | diplomacy | APPLY | 1 | 0 |
| char_minbari_agent | CHARACTER | psi | APPLY | 1 | 0 |
| char_minbari_agent | CHARACTER | leadership | APPLY | 1 | 0 |
| char_minbari_agent | CHARACTER | traits | APPLY | <ABSENT> | [Worker Caste,Multiple] |
| char_minbari_aide | CHARACTER | text | APPLY | Generic Minbari aide. | Religious Caste. Multiple. |
| char_minbari_aide | CHARACTER | traits | RECOVER | <ABSENT> | [Religious Caste,Multiple] |
| char_minbari_captain | CHARACTER | text | APPLY | Generic Minbari captain. +1 Military to one Minbari fleet while in Inner Circle. | Warrior Caste. Multiple. |
| char_minbari_captain | CHARACTER | traits | RECOVER | <ABSENT> | [Warrior Caste,Multiple] |
| char_minbari_telepath | CHARACTER | text | APPLY | Minbari Telepath adds her Psi to any Minbari Psi conflict. | Rotate Minbari Telepath to reduce a target character's abilities by 2 for the rest of the turn (minimum 0). |
| char_minbari_telepath | CHARACTER | traits | APPLY | <ABSENT> | [Religious Caste] |
| char_minister_malachi | CHARACTER | text | APPLY | While Minister Malachi is in your Inner Circle, once per round you may discard a card to cancel an opponent's Event card... | Rotate Minister Malachi to draw a card. |
| char_minister_malachi | CHARACTER | traits | APPLY | <ABSENT> | [Centauri Prime Minister] |
| char_morden | CHARACTER | text | APPLY | Agent of the Shadows. May be recruited by any faction. While in Inner Circle, once per round you may add 2 to any one co... | Requires 3 Shadow Marks to sponsor. Morden gains +1 Intrigue for each Shadow Mark he has. Rotate Morden to reduce the co... |
| char_mr_adams | CHARACTER | text | APPLY | Neutral character. While in Inner Circle, opponents' Event cards targeting you cost 1 extra Influence. | Rotate Mr. Adams to give one character you control +2 to any ability, if that character is participating in a conflict t... |
| char_nafar | CHARACTER | text | APPLY | While Na'Far is in your Inner Circle, you gain 1 extra Influence whenever you win an Intrigue conflict. | While ready, you may cause any Narn character who is attacked to suffer 3 less damage. Rotate Na'Far when this effect is... |
| char_nakal | CHARACTER | text | APPLY | While Na'Kal is in your Inner Circle, all your Military conflicts gain +1. | While ready, you may choose to withdraw a Narn fleet that is being attacked from a conflict. If this is done, the fleet ... |
| char_narn_agent | CHARACTER | text | APPLY | Generic Narn agent. | Multiple. |
| char_narn_agent | CHARACTER | traits | RECOVER | <ABSENT> | [Multiple] |
| char_narn_aide | CHARACTER | text | APPLY | Generic Narn aide. | Multiple. |
| char_narn_aide | CHARACTER | traits | RECOVER | <ABSENT> | [Multiple] |
| char_narn_captain | CHARACTER | text | APPLY | Generic Narn captain. +1 Military to one Narn fleet while in Inner Circle. | Having survived a century of Centauri occupation, the Narn military have become fierce and aggressive warriors. Expect a... |
| char_narn_captain | CHARACTER | diplomacy | APPLY | 1 | 3 |
| char_narn_captain | CHARACTER | intrigue | APPLY | 1 | 4 |
| char_narn_captain | CHARACTER | leadership | APPLY | 3 | 1 |
| char_narn_captain | CHARACTER | traits | APPLY | <ABSENT> | [Multiple] |
| char_natoth | CHARACTER | text | APPLY | While Na'Toth is in your Inner Circle, your Intrigue conflict totals gain +2. | Narn Ambassador's Assistant. Na'Toth may replace Ko'Dath. |
| char_natoth | CHARACTER | diplomacy | APPLY | 2 | 3 |
| char_natoth | CHARACTER | leadership | APPLY | 2 | 1 |
| char_neroon | CHARACTER | text | APPLY | While Neroon is in your Inner Circle, all your Military conflict totals gain +2. | You may choose to play aftermath cards which target your ambassador on Neroon instead. If this is done, anytime the card... |
| char_neroon | CHARACTER | intrigue | APPLY | 3 | 1 |
| char_neroon | CHARACTER | leadership | APPLY | 5 | 4 |
| char_neroon | CHARACTER | traits | APPLY | <ABSENT> | [Warrior Caste] |
| char_ngrath | CHARACTER | text | APPLY | Black market dealer. May be recruited by any faction. While in Inner Circle, once per round draw an extra card. | N'Grath will support or oppose one conflict, as dictated by whoever offers him the most influence during the turn. N'Gra... |
| char_ngrath | CHARACTER | diplomacy | APPLY | 2 | 0 |
| char_ngrath | CHARACTER | intrigue | APPLY | 4 | 5 |
| char_ngrath | CHARACTER | leadership | APPLY | 1 | 0 |
| char_ngrath | CHARACTER | traits | APPLY | <ABSENT> | [Mercenary] |
| char_rathenn | CHARACTER | text | APPLY | While Rathenn is in your Inner Circle, each round you may discard the top card of any opponent's draw pile. | Grey Council Member. Religious Caste. Rotate to alter the Minbari tension toward any race by 1. |
| char_rathenn | CHARACTER | diplomacy | APPLY | 4 | 0 |
| char_rathenn | CHARACTER | intrigue | APPLY | 4 | 2 |
| char_rathenn | CHARACTER | psi | APPLY | 2 | 0 |
| char_rathenn | CHARACTER | leadership | APPLY | 3 | 0 |
| char_rathenn | CHARACTER | traits | APPLY | <ABSENT> | [Grey Council Member,Religious Caste] |
| char_rogue_soul_hunter | CHARACTER | text | APPLY | May be recruited by any faction. When the Rogue Soul Hunter participates in an Intrigue conflict and you win, take 1 car... | Soul Hunter. Cannot be sponsored by the Minbari faction. Rotate to cause the top character in another player's discard p... |
| char_rogue_soul_hunter | CHARACTER | cost | APPLY-NULL-FLAG | 9 | <null> |
| char_rogue_soul_hunter | CHARACTER | traits | APPLY | <ABSENT> | [Soul Hunter] |
| char_sandra_hiroshi | CHARACTER | text | APPLY | Human character. Supporting role only. | Events played by you that target Sandra Hiroshi are played at -3 influence cost (minimum cost 0). |
| char_sandra_hiroshi | CHARACTER | diplomacy | APPLY | 2 | 3 |
| char_sandra_hiroshi | CHARACTER | intrigue | APPLY | 2 | 4 |
| char_sarah | CHARACTER | text | APPLY | Human character. Psi Corps operative. +1 Psi to any character while in Inner Circle. | Sarah cannot attack. The cost for the Human player to sponsor Sarah is reduced by an amount equal to Human unrest. |
| char_sarah | CHARACTER | diplomacy | APPLY | 1 | 0 |
| char_sarah | CHARACTER | intrigue | APPLY | 3 | 5 |
| char_sarah | CHARACTER | psi | APPLY | 2 | 0 |
| char_sarah | CHARACTER | leadership | APPLY | 1 | 0 |
| char_senator_voudreau | CHARACTER | text | APPLY | While Senator Voudreau is in your Inner Circle, Diplomacy conflicts you initiate cannot be cancelled by Event cards. | Earth Alliance Senator. Elise Voudreau is an Earth Alliance Senator. She has a particular interest in activities on Baby... |
| char_senator_voudreau | CHARACTER | diplomacy | APPLY | 4 | 0 |
| char_senator_voudreau | CHARACTER | intrigue | APPLY | 3 | 2 |
| char_senator_voudreau | CHARACTER | leadership | APPLY | 2 | 0 |
| char_senator_voudreau | CHARACTER | traits | APPLY | <ABSENT> | [Earth Alliance Senator] |
| char_shakat | CHARACTER | text | APPLY | Warrior caste. While in Inner Circle, your fleets that participate in Military conflicts gain +2 Military. | Grey Council Member. Warrior Caste. For each point of damage Shakat heals you must apply 1 influence. |
| char_shakat | CHARACTER | diplomacy | APPLY | 1 | 0 |
| char_shakat | CHARACTER | leadership | APPLY | 5 | 4 |
| char_shakat | CHARACTER | traits | APPLY | <ABSENT> | [Grey Council Member,Warrior Caste] |
| char_shal_mayan | CHARACTER | text | RECOVER | Minbari character. Supporting role only. | Rotate Shal and apply 5 influence to ready a rotated Inner Circle character. The effect of that character's action is no... |
| char_shal_mayan | CHARACTER | diplomacy | APPLY | 3 | 1 |
| char_shal_mayan | CHARACTER | intrigue | APPLY | 2 | 0 |
| char_shal_mayan | CHARACTER | psi | APPLY | 2 | 0 |
| char_shal_mayan | CHARACTER | leadership | APPLY | 1 | 0 |
| char_shal_mayan | CHARACTER | traits | APPLY | <ABSENT> | [Religious Caste] |
| char_soul_hunter | CHARACTER | text | RECOVER | May be recruited by any faction. While in Inner Circle, Aftermath cards cost your opponents 1 extra Influence. | **Soul Hunter.** Cannot be sponsored by the Minbari faction. Rotate to cause the top character in another player's disca... |
| char_soul_hunter | CHARACTER | intrigue | APPLY | 3 | 0 |
| char_soul_hunter | CHARACTER | psi | APPLY | 4 | 0 |
| char_soul_hunter | CHARACTER | leadership | APPLY | 1 | 0 |
| char_stephen_franklin | CHARACTER | text | APPLY | While Stephen Franklin is in your Inner Circle, once per round you may heal one face-down character in your Inner Circle... | Rotate to remove all damage tokens from a character who has not been neutralized, or up to two severe damage tokens from... |
| char_stephen_franklin | CHARACTER | diplomacy | APPLY | 3 | 0 |
| char_stephen_franklin | CHARACTER | intrigue | APPLY | 2 | 3 |
| char_stephen_franklin | CHARACTER | leadership | APPLY | 3 | 0 |
| char_susan_ivanova | CHARACTER | text | APPLY | While Susan Ivanova is in your Inner Circle, your fleets gain +2 Military in conflicts you initiate. | Human Ambassador's Assistant. |
| char_susan_ivanova | CHARACTER | diplomacy | APPLY | 3 | 1 |
| char_susan_ivanova | CHARACTER | intrigue | APPLY | 3 | 0 |
| char_susan_ivanova | CHARACTER | leadership | APPLY | 5 | 3 |
| char_susan_ivanova | CHARACTER | traits | APPLY | <ABSENT> | [Human Ambassador's Assistant] |
| char_talia_winters | CHARACTER | text | APPLY | Talia Winters may participate in Psi conflicts for any faction. | Talia Winters cannot attack. |
| char_talia_winters | CHARACTER | diplomacy | APPLY | 2 | 1 |
| char_talia_winters | CHARACTER | intrigue | APPLY | 3 | 0 |
| char_talia_winters | CHARACTER | psi | APPLY | 4 | 5 |
| char_talia_winters | CHARACTER | leadership | APPLY | 2 | 0 |
| char_talon | CHARACTER | text | APPLY | While Ta'Lon is in your Inner Circle, your ambassador cannot be targeted by Intrigue conflicts. | Rotate Ta'Lon while one of your characters is the target of an Intrigue conflict. That character gains +4 Intrigue. |
| char_talon | CHARACTER | diplomacy | APPLY | 2 | 0 |
| char_talon | CHARACTER | leadership | APPLY | 3 | 0 |
| char_tupari | CHARACTER | text | APPLY | Thenta Makur assassin. When Tu'Pari participates in an Intrigue conflict, if you win, the losing player must discard one... | Rotate Tu'Pari and apply 8 influence to attack any character using whichever of the target's abilities is highest (targe... |
| char_tupari | CHARACTER | diplomacy | APPLY | 1 | 3 |
| char_tupari | CHARACTER | leadership | APPLY | 2 | 0 |
| char_urza_jaddo | CHARACTER | text | APPLY | Centauri character. Supporting role only. | The Centauri player loses 1 power for each 3 Shadow Marks in his faction while Urza Jaddo is in play. |
| char_urza_jaddo | CHARACTER | diplomacy | APPLY | 3 | 5 |
| char_urza_jaddo | CHARACTER | intrigue | APPLY | 3 | 1 |
| char_urza_jaddo | CHARACTER | leadership | APPLY | 2 | 4 |
| char_vir_cotto | CHARACTER | text | APPLY | Centauri character. When Vir Cotto is in your Inner Circle, your ambassador is immune to Intrigue conflicts. | Centauri Ambassador's Assistant. |
| char_vir_cotto | CHARACTER | diplomacy | APPLY | 3 | 2 |
| char_vir_cotto | CHARACTER | leadership | APPLY | 2 | 0 |
| char_vir_cotto | CHARACTER | traits | APPLY | <ABSENT> | [Centauri Ambassador's Assistant] |
| char_warleader_shakiri | CHARACTER | text | RECOVER | Warrior Caste. While Warleader Shakiri is in your Ambassador Zone, all your Military conflicts gain +3. Shakiri may not ... | Warleader Shakiri gains +1 Leadership while leading the Warleader's Fleet. |
| char_warleader_shakiri | CHARACTER | diplomacy | APPLY | 2 | 5 |
| char_warleader_shakiri | CHARACTER | intrigue | APPLY | 2 | 1 |
| char_warleader_shakiri | CHARACTER | leadership | APPLY | 7 | 5 |
| char_warleader_shakiri | CHARACTER | traits | APPLY | <ABSENT> | [Minbari Warleader,Warrior Caste] |
| char_warren_keffer | CHARACTER | text | APPLY | Human character. Supporting role only. | Any fleet Warren Keffer is leading suffers 1 less damage than normal during each attack. |
| char_zack_allen | CHARACTER | text | APPLY | While Zack Allen is in your Inner Circle, once per round you may discard a card to look at one opponent's hand. | Zack Allan gains +1 Intrigue for each Inner Circle character you control who is Human. |
| conf_demonstrative_victory | CONFLICT | text | APPLY | Any player may be supported in this conflict. Any player who generates a total of 10 or more below the highest generated... | Any player may be supported in this conflict. Any player who generates a total of 10 or more below the highest generated... |
| conf_dishonor | CONFLICT | text | APPLY | Target another player's ambassador. Diplomacy may be used to support or oppose the conflict. If successful, this card be... | Target another player's ambassador. Diplomacy may be used to support or oppose the conflict. If successful, this card be... |
| conf_euphrates_treaty | CONFLICT | text | APPLY | Unique. Target the Narn or the Centauri. Nam – Centauri tension drops by 1. Nam and Centauri characters gain +2 Diplomac... | Unique. Target the Nam or the Centauri. Nam â€” Centauri tension drops by 1. Nam and Centauri characters gain +2 Diploma... |
| conf_extreme_sanction | CONFLICT | text | APPLY | Your ambassador gains a Doom Mark. Target a supporting character of another faction. If successful, apply influence equa... | Your ambassador gains a Doom Mark. Target a supporting character of another faction. If successful, apply influence equa... |
| conf_immortality_serum | CONFLICT | traits | APPLY | <ABSENT> | [Unique] |
| conf_sponsor_rebels | CONFLICT | text | APPLY | Target one location. Apply the location's Military divided by 5 as opposition. If successful, the location is neutralize... | Target one location. Apply the location's Military divided by 5 as opposition. If successful, the location is neutralize... |
| conf_test_their_mettle | CONFLICT | text | APPLY | Target a faction of another race. Characters of your two races apply double Diplomacy during resolution. Your target may... | Target a faction of another race. Characters of your two races apply double Diplomacy during resolution. Your target may... |
| conf_trade_pact | CONFLICT | text | APPLY | Target another race with whom you have a mutual tension of 3 or less and no Free Trade state. Characters of your two rac... | Target another race with whom you have a mutual tension of 3 or less and no Free Trade state. Characters of your two rac... |
| enh_armed_resistance | ENHANCEMENT | text | APPLY | Attach to a Location card. That Location gains +2 Military defense. Opponents targeting this Location lose 1 Influence e... | Target a location you played which was conquered. The unrest level of the current controller of the location increases b... |
| enh_armed_resistance | ENHANCEMENT | militaryBonus | APPLY | 2 | 0 |
| enh_assault_troops | ENHANCEMENT | text | APPLY | Faction Enhancement. All your fleets gain +1 Military. | For every influence the target player applies, he may apply +2 Military support to a Military conflict targeting a locat... |
| enh_assault_troops | ENHANCEMENT | militaryBonus | APPLY | 1 | 0 |
| enh_babylon5_unrest | ENHANCEMENT | text | APPLY | Ongoing. All players' Influence costs for playing cards increase by 1. Discard at end of round. | Babylon 5 loses 1 influence each turn during the draw round. Any player may initiate a Diplomacy conflict with 5 automat... |
| enh_backroom_dealing | ENHANCEMENT | text | APPLY | Attach to a Character. That character gains +2 Intrigue. | Target your ambassador. During a vote, you may alter one "abstain" vote cast by an ambassador besides the Vorlons (wheth... |
| enh_backroom_dealing | ENHANCEMENT | intrigueBonus | APPLY | 2 | 0 |
| enh_book_of_gquan | ENHANCEMENT | text | APPLY | Narn Character only. That character gains +2 Intrigue and +2 Leadership. | Target character gains +2 Diplomacy and +1 Leadership while enhanced by this card. Character gains a Destiny Mark. |
| enh_book_of_gquan | ENHANCEMENT | diplomacyBonus | APPLY | 0 | 2 |
| enh_book_of_gquan | ENHANCEMENT | intrigueBonus | APPLY | 2 | 0 |
| enh_book_of_gquan | ENHANCEMENT | leadershipBonus | APPLY | 2 | 1 |
| enh_book_of_gquan | ENHANCEMENT | traits | APPLY | <ABSENT> | [Limited] |
| enh_censure | ENHANCEMENT | text | APPLY | Attach to an opponent's Fleet. That fleet's Military value is reduced by 2 (minimum 1). | Rotate your ambassador and select a target fleet. Call a Babylon 5 vote. If the vote passes, Babylon 5 gains +1 influenc... |
| enh_censure | ENHANCEMENT | militaryBonus | APPLY | -2 | 0 |
| enh_commerce_raiding | ENHANCEMENT | text | APPLY | Global Enhancement. At the start of each round, each player with no Location cards in play loses 1 Influence. | All Free Trade states are suspended (they are not in effect), and your faction has +1 influence rating while Commerce Ra... |
| enh_concealed_weapon | ENHANCEMENT | text | APPLY | Attach to a Character. Once per conflict, rotate this Enhancement to add 2 to your Intrigue total. | May not be used with any other Weapon enhancement. Target character gains a Strife Mark. |
| enh_concealed_weapon | ENHANCEMENT | intrigueBonus | APPLY | 2 | 0 |
| enh_concealed_weapon | ENHANCEMENT | traits | APPLY | <ABSENT> | [Weapon] |
| enh_covert_allies | ENHANCEMENT | text | APPLY | Attach to a Character. That character gains +2 to all stats. | The target character gains a bonus to his Intrigue equal to half his Diplomacy (excluding any bonus from Power Posturing... |
| enh_covert_allies | ENHANCEMENT | diplomacyBonus | APPLY | 2 | 0 |
| enh_covert_allies | ENHANCEMENT | intrigueBonus | APPLY | 2 | 0 |
| enh_covert_allies | ENHANCEMENT | psiBonus | APPLY | 2 | 0 |
| enh_covert_allies | ENHANCEMENT | leadershipBonus | APPLY | 2 | 0 |
| enh_crystal_cities | ENHANCEMENT | text | APPLY | Minbari Location only. That Location provides 2 Influence per round instead of 1. | Rotate this enhancement and apply influence. For each 3 influence you apply, add +1 support or opposition to one Diploma... |
| enh_draft | ENHANCEMENT | text | APPLY | Faction Enhancement. Once per round, you may bring one fleet from your draw pile into play for 1 Influence. | If the target player is at war, his cost to sponsor fleets and any characters with Leadership of 2 or higher is reduced ... |
| enh_energy_mines | ENHANCEMENT | text | APPLY | Narn Fleet only. That fleet gains +2 Military. Opponents' fleets that attack this fleet take 1 extra damage. | All fleets attacking or being attacked by the target fleet suffer 1 point of damage before the attack is resolved. |
| enh_exploitation | ENHANCEMENT | text | APPLY | Attach to a Location card. That Location provides 1 extra Influence per round. | Target another race's location that you control. Treat the target location as if you had originally sponsored it (you ga... |
| enh_fixed_in_their_ways | ENHANCEMENT | text | APPLY | Faction Enhancement. Your Influence costs for playing cards of your own faction are reduced by 1 (minimum 1). | Requires 1 Vorlon Mark to play. Target yourself. Each turn in which you must discard a fleet due to a card which require... |
| enh_fixed_in_their_ways | ENHANCEMENT | traits | APPLY | <ABSENT> | [Vorlon] |
| enh_fleet_support_base | ENHANCEMENT | text | APPLY | Attach to a Location card. One fleet associated with this Location gains +2 Military while this card is in play. | Target one of your locations. Rotate this enhancement to repair up to 4 total points of damage from any combination of f... |
| enh_forced_commitment | ENHANCEMENT | text | APPLY | Faction Enhancement. Once per round, you may force one opponent to commit their ambassador to a conflict you initiate. | Target yourself. Any war conflict initiated against you must be supported by at least two fleets or the initiator automa... |
| enh_isolated | ENHANCEMENT | text | APPLY | Attach to an opponent's Character. That character is removed from their Inner Circle and placed in Supporting Role. The ... | Rotate your ambassador and select a target character. Call a Babylon 5 vote. If the vote passes, Babylon 5 gains +1 infl... |
| enh_isolationism | ENHANCEMENT | text | APPLY | Faction Enhancement. Your characters cannot be targeted by Psi conflicts. Your Psi conflicts gain -1. | Target your faction. When players not of your race sponsor characters of your race, the cost for the character increases... |
| enh_judgment_by_success | ENHANCEMENT | text | APPLY | Faction Enhancement. Gain 1 Influence whenever you win two or more conflicts in the same round. | Target one player. Whenever that player wins a conflict, reduce his unrest by 1. Whenever that player loses a conflict, ... |
| enh_latent_telepath | ENHANCEMENT | text | APPLY | Attach to a Character. That character gains +2 Psi and may participate in Psi conflicts. | A Non-Narn character with a Psi of 0 gains Psi 3. Cannot be played on an ambassador. |
| enh_luxuries_of_homeworld | ENHANCEMENT | text | APPLY | Attach to a Character. That character gains +2 Diplomacy. Once per round, you may spend 1 Influence to prevent this char... | Target a supporting character. The target may act as an Inner Circle character until he is neutralized. Then, the charac... |
| enh_mass_drivers | ENHANCEMENT | text | APPLY | Attach to a Fleet. That fleet gains +3 Military. If you win a Military conflict with this fleet, the loser also loses 1 ... | The target fleet gains +10 Military while supporting a conflict targeting a location or while attacking a location. Each... |
| enh_mines | ENHANCEMENT | text | APPLY | Faction Enhancement. Opponents' fleets that attack you take 1 damage (fleet is rotated after the conflict). | Faction Enhancement. If a war conflict is initiated against you, every fleet from any other race that participates in th... |
| enh_overworked | ENHANCEMENT | text | APPLY | Attach to an opponent's Character. That character is rotated at the start of each round. The opponent must spend 1 extra... | Target an ambassador whose Ambassador's Assistant is not in play. The controller must apply 1 influence to ready his amb... |
| enh_personal_protection | ENHANCEMENT | text | APPLY | Attach to a Character. That character cannot be targeted by Intrigue conflicts. | Target a character you control, and choose a character for him to protect. If ready and not neutralized, target characte... |
| enh_planetary_defenses | ENHANCEMENT | text | APPLY | Attach to a Location card. Opponents must win a Military conflict to take control of this Location. | Target one of your locations. If you are the target of a Military conflict, you may rotate the target location to add ha... |
| enh_power_posturing | ENHANCEMENT | text | APPLY | Attach to a Character. That character gains +3 Leadership. While this Enhancement is in play, your Military conflicts ga... | The target character gains a bonus to his Diplomacy equal to half his Intrigue (excluding any bonus from Covert Allies),... |
| enh_prophecy | ENHANCEMENT | text | APPLY | Attach to a Character. Once per game, rotate this Enhancement to look at the top 5 cards of any draw pile and rearrange ... | Must be sponsored by a seeress. Target character gains a Destiny Mark and a Doom Mark. |
| enh_psi_bodyguard | ENHANCEMENT | text | APPLY | Attach to a Character. That character gains +2 Psi and cannot be targeted by Intrigue conflicts while this Enhancement i... | Target a character you control with Psi greater than 0. The target character may use half his Psi skill, rounded up, as ... |
| enh_pulling_strings | ENHANCEMENT | text | APPLY | Attach to a Character. That character gains +1 to all stats. | If target character does not have a Destiny Mark, discard this enhancement. As an action, the character's controller may... |
| enh_salvage_yard | ENHANCEMENT | text | APPLY | Attach to a Location card. Once per round, you may take a Fleet card from your discard pile and put it into play at half... | Target one of your locations. Whenever a fleet of your race is discarded, you may apply influence equal its cost to plac... |
| enh_secondary_control | ENHANCEMENT | text | APPLY | Faction Enhancement. You may have two Agendas in play simultaneously (normally limited to one). | Target yourself. You may sponsor groups of another race. To do so, the sponsoring character must be of the group's race,... |
| enh_security_training | ENHANCEMENT | text | APPLY | Attach to a Character. That character gains +2 Intrigue and +1 Leadership. | Target a character you control, and choose a character for him to protect. If ready and not neutralized, target characte... |
| enh_shunned | ENHANCEMENT | text | APPLY | Attach to an opponent's Character. That character loses 2 from all stats (minimum 0). Discard when that character is hea... | Rotate your ambassador and select a target character. Call a Babylon 5 vote. If the vote passes, Babylon 5 gains +1 infl... |
| enh_stealth_technology | ENHANCEMENT | text | APPLY | Minbari Fleet only. That fleet gains +3 Military and cannot be targeted by fleet-targeting Enhancement cards. | Target fleet suffers only half damage (rounded up) during all attacks as long as your faction has no Doom Marks. |
| enh_the_eye | ENHANCEMENT | text | APPLY | Attach to a Centauri Character. That character gains +3 Diplomacy and +2 Intrigue. Only one Centauri character may have ... | The character's controller gains +1 influence while the character is enhanced by The Eye. Character gains a Destiny Mark... |
| enh_the_eye | ENHANCEMENT | traits | APPLY | <ABSENT> | [Unique] |
| enh_triluminary | ENHANCEMENT | text | APPLY | Minbari Character only. That character gains +2 Psi and +2 Diplomacy. Minbari only. | Target the Minbari ambassador. The ambassador gains +2 Diplomacy while in possession of this item. Minbari tension towar... |
| enh_upgraded_defenses | ENHANCEMENT | text | APPLY | Babylon 5 Enhancement. While in play, all Military conflicts initiated at Babylon 5 gain +2 to the defender's total. | Babylon 5 gains +4 influence. |
| enh_upgraded_defenses | ENHANCEMENT | traits | APPLY | <ABSENT> | [Unique] |
| enh_vital_interests | ENHANCEMENT | text | APPLY | Faction Enhancement. Once per round, you may spend 2 Influence to force all other players to support or oppose a conflic... | Target your faction. If you initiate a war conflict, and the conflict is successful, your target loses 1 influence. Appl... |
| enh_vorlon_enhancement | ENHANCEMENT | text | APPLY | Attach to a Character. That character gains +2 to all stats and the ability to participate in any conflict type. | Requires 4 Vorlon Marks to play. Target a character with Psi of 1 or more. The character's Psi is raised to 15. |
| enh_working_relationship | ENHANCEMENT | text | APPLY | Attach to a Character. That character gains +2 Diplomacy. Once per round you may use this character's Diplomacy to suppo... | Target your ambassador, and choose a race other than your own. Your ambassador can sponsor characters of that race at -2... |
| event_a_good_bluff | EVENT | text | APPLY | Play during any conflict. Add 3 to your conflict total. Discard after use. | All players may use Diplomacy to support or oppose a target Intrigue conflict. |
| event_accident | EVENT | text | APPLY | Play during any conflict. One opposing character of your choice is rotated immediately. | Target one character or fleet. Target suffers 1 point of damage. |
| event_affirm_alliance | EVENT | text | APPLY | Play any time. Gain 1 Influence. You and one other player agree not to attack each other this round. | Rotate your ambassador to sponsor or promote a character at a cost reduced by half the ambassador's Diplomacy. |
| event_armistice | EVENT | text | APPLY | Play before a conflict resolves. Cancel one Military conflict. No Aftermath cards may be played. | Rotate your ambassador. If the mutual tensions of two races at war are each below 4, the war ends during the draw round. |
| event_avert_incident | EVENT | text | APPLY | Play when targeted by an Intrigue conflict. Add 2 to your defense total. | Tension levels toward your race cannot increase for the rest of the turn. |
| event_balance | EVENT | text | APPLY | Play any time. All players gain 1 Influence. No conflicts may be initiated this round after this card is played. | No player may apply more influence during the turn than the current influence rating of the least influential player. |
| event_carpe_diem | EVENT | text | APPLY | Play during your Action Phase. Take one additional action this round. | Each player may only play Carpe Diem once per game. Select an event in your discard pile. Show that card to your opponen... |
| event_change_of_plans | EVENT | text | APPLY | Play before a conflict is initiated. Change the conflict type to a different type of your choice. | Target all of your characters who are currently participants in the one conflict. Apply 2 influence per targeted charact... |
| event_changing_opinion | EVENT | text | APPLY | Move one of your own tension levels up or down 1. | Target an opponent's character. That character cannot support or oppose conflicts for the rest of the turn. |
| event_chaos_reigns | EVENT | text | APPLY | Play any time. All players must discard one card at random. | Requires 2 Shadow Marks to play. Shuffle your hand into your deck. Draw a new hand of cards, equal in size to the number... |
| event_chrysalis | EVENT | text | APPLY | Minbari only. Play during your Action Phase. Replace Delenn with Delenn Transformed in your Ambassador Zone if she is cu... | Requires 2 Vorlon Marks and the Triluminary. Rotate Delenn. Replace Delenn with Delenn Transformed from your hand, and t... |
| event_competing_interests | EVENT | text | APPLY | Play before a conflict. One player who is supporting an opponent's conflict must switch to opposing instead, or withdraw... | Rotate all your characters with Vorlon Marks. You cannot play any other cards requiring Vorlon Marks this turn. All play... |
| event_competing_interests | EVENT | cost | APPLY | <ABSENT> | 5 |
| event_concentrated_effort | EVENT | text | APPLY | Play before you initiate a conflict. Gain +3 to that conflict's total. | You may initiate a second conflict during next turn's conflict round. This second conflict must be from a conflict card. |
| event_concentrated_effort | EVENT | cost | APPLY | <ABSENT> | 5 |
| event_conflicting_desires | EVENT | text | APPLY | Play any time. Choose two players. They must each either support or oppose the current active conflict. | Rotate all your characters with Shadow Marks. You cannot play any other cards requiring Shadow Marks this turn. All play... |
| event_conflicting_desires | EVENT | cost | APPLY | <ABSENT> | 5 |
| event_conflicting_loyalties | EVENT | text | APPLY | Play any time. Each player must discard one card or rotate one of their Inner Circle characters. | Sponsor a limited character someone else has in play. Both copies of the character become rotated supporting characters.... |
| event_conflicting_loyalties | EVENT | cost | APPLY | <ABSENT> | 10 |
| event_confusion_in_chaos | EVENT | text | APPLY | Play any time. All players shuffle their hands into their draw piles and draw the same number of cards. | Requires 2 Shadow Marks to play. The action round ends. Apply any amount of influence when played. When played, any play... |
| event_contact_with_shadows | EVENT | text | APPLY | Play any time. Draw 2 cards. If you have Morden in play, draw 3 cards instead. | The Shadows gain 1 influence. Target character you control gains a Shadow Mark. |
| event_contact_with_shadows | EVENT | cost | APPLY | <ABSENT> | 1 |
| event_contact_with_vorlons | EVENT | text | APPLY | Play any time. Draw 2 cards from your draw pile. | The Vorlons gain 1 influence. Target character you control gains a Vorlon Mark. |
| event_contact_with_vorlons | EVENT | cost | APPLY | <ABSENT> | 1 |
| event_coordinated_fire | EVENT | text | APPLY | Play during a Military conflict you are involved in. Add 2 to your fleet Military total for each fleet you have committe... | Rotate two of your fleets who can participate in the same conflict. Both fleets attack a participant fleet of your choic... |
| event_cut_supply_lines | EVENT | text | APPLY | Play before a Military conflict. One opposing fleet's Military value is halved (rounded down) for this conflict. | All players may use Intrigue to support or oppose a target Military conflict. |
| event_cut_supply_lines | EVENT | cost | APPLY | <ABSENT> | 1 |
| event_decisive_tactics | EVENT | text | APPLY | Play before a conflict resolves. The winner gains 1 extra Influence and the loser loses 1 Influence. | Target character gains +2 Leadership for this turn. Target character gains an additional +1 Leadership for each Destiny ... |
| event_declaration_of_war | EVENT | text | APPLY | Play at the start of a round. For this round, all Military conflicts reward 1 extra Influence. | Requires a tension of 5 toward the target race. Rotate your ambassador. Your race and the target race are at war. |
| event_defame_ambassador | EVENT | text | APPLY | Play any time. One opponent's ambassador loses 2 Diplomacy until the end of the round. | All of the target ambassador's abilities are halved. This effect expires at the end of he turn. |
| event_destiny_fulfilled | EVENT | text | APPLY | Play any time. Gain 2 Influence. You may not initiate conflicts this round. | For the rest of the turn, all your ambassador's abilities increase by +1 for each Destiny Mark he has. For an additional... |
| event_diplomatic_blunder | EVENT | text | APPLY | Play after an opponent wins a Diplomacy conflict. That player loses 1 Influence. | Target ready character with Diplomacy greater than 1 has his Diplomacy lowered to 1. (Bonuses applied later this turn ra... |
| event_diplomatic_immunity | EVENT | text | APPLY | Play when your ambassador is targeted in a conflict. Your ambassador cannot be targeted this round. | Target player's ambassador and ambassador's assistant cannot be attacked this turn. |
| event_early_warning | EVENT | text | APPLY | Play when an opponent initiates a conflict against you. You may look at their hand before the conflict resolves. | Rotate a character with 2 or more Vorlon Marks. Apply the Vorlon's influence as opposition to a target Intrigue conflict... |
| event_emergency_military_aid | EVENT | text | APPLY | Play during a Military conflict. Bring one fleet from your hand into play immediately for this conflict only. | For every 2 influence you apply when playing this card, apply 1 Military to support or oppose target conflict. |
| event_exploration | EVENT | text | APPLY | Play any time. Search your draw pile for a Location card and put it into your hand. Shuffle your draw pile. | Target a location. Look at the top card of any player's deck. You may put that card on the bottom of that deck. |
| event_fleets_on_the_border | EVENT | text | APPLY | Play at the start of a round. All players' fleets are considered committed to border patrol; fleets cannot be rotated fo... | All players may use Military to support or oppose a target Diplomacy conflict. |
| event_for_my_people | EVENT | text | APPLY | Play any time. One of your faction characters who is in Supporting Role immediately moves to Inner Circle for free. | Rotate and neutralize your ambassador. Your ambassador gains a Destiny Mark. |
| event_for_the_common_good | EVENT | text | APPLY | Play any time. All players gain 1 Influence. | Rotate your ambassador and lose 1 influence. Babylon 5 gains 2 influence. |
| event_for_the_good_of_all | EVENT | text | APPLY | Play any time. Gain 1 Influence for each other player who did not win a conflict this round. | For each of your characters or fleets that is neutralized this turn, and for each Destiny Mark you have, you gain +2 inf... |
| event_forces_collide | EVENT | text | APPLY | Play during a Military conflict. All fleets in play must immediately participate in this conflict. No Aftermath cards ma... | Requires 3 Shadow Marks to play. Target one enhancement. Apply influence equal to the cost of the enhancement, plus 1 pe... |
| event_hidden_knowledge | EVENT | text | APPLY | Play any time. Look at one opponent's hand. You may discard one card from it. | Requires 2 Vorlon Marks to play. Apply up to 5 influence per player. You may look at a number of cards from the top of e... |
| event_hire_raiders | EVENT | text | APPLY | Play during a Military conflict. Add 2 to your Military total. Discard this card. | Rotate one of your characters with Intrigue. For each influence you apply, up to a maximum of the character's Intrigue, ... |
| event_hour_of_the_wolf | EVENT | text | APPLY | Play at the start of a round. For this round, all conflicts cost 1 more Influence to initiate. | Ready an Inner Circle character who has rotated. The effect of his action is not canceled. If the character participated... |
| event_internal_strife | EVENT | text | APPLY | Play any time. One opponent must rotate one of their Inner Circle characters. | Target player's unrest increases by 1. |
| event_intrigues_mature | EVENT | text | APPLY | Play any time. Draw 2 cards. | All players may use Intrigue to support or oppose a target Diplomacy conflict. |
| event_knowledge_of_shadows | EVENT | text | APPLY | Play any time. Look at one opponent's entire hand. If they have Morden, gain 1 Influence. | Requires 1 Shadow Mark to play. Go through your deck and select 1 event card of your choice which directly modifies Mili... |
| event_knowledge_of_the_soul | EVENT | text | APPLY | Play any time. Search your draw pile for any one card and add it to your hand. Shuffle your draw pile. | Rotate a Soul Hunter you control. Target a character in another player's discard pile who is not currently in play. The ... |
| event_lack_of_subtlety | EVENT | text | APPLY | Play after an opponent plays an Event card. Cancel that card's effect. | Target ready character with Intrigue greater than 1 has his Intrigue lowered to 1. (Bonuses applied later this turn rais... |
| event_lack_of_subtlety | EVENT | cost | APPLY | <ABSENT> | 1 |
| event_level_the_playing_field | EVENT | cost | APPLY | <ABSENT> | 1 |
| event_liquidating_assets | EVENT | text | APPLY | Play any time. Discard up to 3 cards from your hand. Gain 1 Influence for each card discarded. | If all other players agree, you gain +5 influence to apply during the current turn (only). If you gain this influence, a... |
| event_lockdown | EVENT | text | APPLY | Play at start of round. No player may recruit characters or play Enhancements this round. | All Intrigue conflicts have +5 Intrigue added to their opposition total. You must apply 5 influence per Intrigue conflic... |
| event_long_term_investment | EVENT | text | APPLY | Play any time. Pay 2 Influence now; gain 4 Influence at the start of your next turn. | Lose 1 influence. Gain +1 power. |
| event_long_term_investment | EVENT | cost | APPLY | <ABSENT> | 8 |
| event_medical_assistance | EVENT | text | APPLY | Play any time. Heal one face-down character in your Inner Circle. | Target a neutralized supporting character. Treat him as an Inner Circle character until he is unneutralized. |
| event_medical_assistance | EVENT | cost | APPLY | <ABSENT> | 1 |
| event_meditation | EVENT | text | APPLY | Play any time. Draw 3 cards, then discard 2. | Draw 2 cards. |
| event_meditation | EVENT | cost | APPLY | <ABSENT> | 1 |
| event_merchandising_b5 | EVENT | text | APPLY | Play any time. Gain 1 Influence. | Babylon 5 cannot lose any more influence this turn. The next card you play is reduced in cost by 2 influence (to a minim... |
| event_merchandising_b5 | EVENT | cost | APPLY | <ABSENT> | 1 |
| event_moral_quandary | EVENT | text | APPLY | Play any time. One opponent must choose: discard 1 card or lose 1 Influence. | Target a character. The target character is rotated for no effect. The owner of the character may negate this event by a... |
| event_moral_quandary | EVENT | cost | APPLY | <ABSENT> | 1 |
| event_news_of_galactic_import | EVENT | text | APPLY | Play any time. All players draw 1 card. | No conflicts may be played next turn. News of Galactic Import cannot be played next turn. |
| event_not_meant_to_be | EVENT | text | APPLY | Play after a conflict resolves. Negate the winner's Influence gain from that conflict. | Reverse the printed effect text of an event played since your last chance to act. You must apply influence equal to that... |
| event_political_realignment | EVENT | text | APPLY | Play any time. One player must move one of their Inner Circle characters to Supporting Role. That player gains 1 Influen... | Increase or decrease one race's unrest by 1. |
| event_popular_support | EVENT | text | APPLY | Play any time. Gain 2 Influence if you currently have the fewest Influence points among all players. | Target character gains +2 Diplomacy for the turn. In addition, he gains +1 Diplomacy for each Destiny Mark he has. |
| event_prolonged_talks | EVENT | text | APPLY | Play before a Diplomacy conflict. That conflict's Influence reward is doubled. All participants must commit their ambass... | Target Diplomacy conflict in play does not resolve this turn. Instead, the totals applied during resolution are noted, a... |
| event_rally_to_the_cause | EVENT | text | APPLY | Play when supporting another player's conflict. Add 2 to the total for the side you are supporting. | Apply any amount of influence. Remove that amount of severe damage tokens from cards you control. |
| event_ramming | EVENT | text | APPLY | Play during a Military conflict. Sacrifice one of your fleets to deal 3 damage to an opposing fleet (reduce that fleet's... | Target one of your fleets that was attacked and neutralized. Purge a Destiny Mark. The fleet that attacked your fleet ta... |
| event_recalled_to_service | EVENT | text | APPLY | Play any time. Return one fleet from your discard pile to play. | Select a character in your discard pile. Show that card to your opponents. Put that character in your hand. |
| event_sanctions | EVENT | text | APPLY | Play any time. One opponent loses 1 Influence for each Location card you have in play. | All players may use Diplomacy to support or oppose a target Military conflict. |
| event_secret_strike | EVENT | text | APPLY | Play before a conflict. You initiate a Military conflict without revealing which fleet you are using until resolution. | If you did not initiate a conflict this turn, rotate a character with Intrigue to do so immediately. |
| event_secret_vorlon_aid | EVENT | text | APPLY | Play any time. Gain 2 Influence. If Kosh Naranek is in your Inner Circle, gain 3 Influence instead. | Rotate a character with 2 Vorlon Marks. Apply +5 Intrigue to support or oppose an Intrigue conflict. |
| event_seduction | EVENT | text | APPLY | Play any time. One opponent's Inner Circle character temporarily joins your side for one conflict this round. | Target a character. Character's Intrigue is reduced for the rest of the turn by 1 per influence you apply (to a minimum ... |
| event_self_doubt | EVENT | text | APPLY | Play during any conflict. One opposing character loses 2 from their primary stat for this conflict. | Target a supporting character. Rotate the character for no effect. |
| event_self_doubt | EVENT | cost | APPLY | <ABSENT> | 1 |
| event_shadow_strike | EVENT | text | APPLY | Play during a conflict. Add 4 to your total. Your characters cannot be healed after this conflict if you lose. | Requires 2 Shadow Marks to play. Target a fleet. Apply an amount of influence equal to the target fleet's current Milita... |
| event_short_term_goals | EVENT | text | APPLY | Play any time. Gain 1 Influence immediately. | Purge a Destiny Mark. Gain +1 influence. |
| event_short_term_goals | EVENT | cost | APPLY | <ABSENT> | 1 |
| event_short_term_investment | EVENT | text | APPLY | Play any time. Pay 1 Influence; gain 2 Influence at the start of next round. | Apply any amount of influence. For each 3 influence you apply, you gain +1 influence for the next turn only. This additi... |
| event_sneak_attack | EVENT | text | APPLY | Play before a conflict. The opponent cannot play Event cards in response to this conflict. | Play at the same time you rotate one of your fleets to support a conflict. Apply influence equal to the cost of another ... |
| event_sortie | EVENT | text | APPLY | Play during a Military conflict. Your fleets gain +1 Military for each fleet you have committed to this conflict. | Target any location. The target location may rotate to apply opposition equal to 1/5 of its Military rating to one Milit... |
| event_special_ops | EVENT | text | APPLY | Play before an Intrigue conflict. Add 3 to your Intrigue total. | All players may use Military to support or oppose a target Intrigue conflict. |
| event_special_ops | EVENT | cost | APPLY | <ABSENT> | 1 |
| event_strafing_run | EVENT | text | APPLY | Play during a Military conflict. The loser's highest Military fleet is rotated. | All of your fleets do +1 damage this turn when they attack. |
| event_strafing_run | EVENT | cost | APPLY | <ABSENT> | 1 |
| event_strategic_reassignment | EVENT | text | APPLY | Play any time. Move one character from your Supporting Role to Inner Circle or vice versa for free. | Target one of your characters leading a fleet. He is no longer leading the fleet, but he remains rotated. |
| event_subliminal_influence | EVENT | text | APPLY | Play any time. One opponent must support your next conflict, providing their full Psi stat value. | You may move each of your tension ratings and your unrest level up or down 1. |
| event_support_babylon5 | EVENT | text | APPLY | Play any time. Gain 1 Influence. One Enhancement card on Babylon 5 is rotated. | Rotate your ambassador. Hold a Babylon 5 vote. Babylon 5 gains +1 influence for each yes vote. If the vote passes, Babyl... |
| event_the_opposition_rises | EVENT | text | APPLY | Play during a conflict. All players not currently involved must either support or oppose this conflict. | Target a player. The cost for that player to sponsor any card or play events increases by an amount equal to his unrest ... |
| event_the_price_of_power | EVENT | text | APPLY | Play any time. The player with the most Influence loses 2 Influence. If there is a tie, each tied player loses 1 Influen... | Target a player. He must discard a character he controls or he does not gain any influence from conflicts this turn. |
| event_trade_windfall | EVENT | text | APPLY | Play any time. Gain 1 Influence for each Location card you have in play. | Gain +1 influence if you are in a state of Free Trade with another race. |
| event_underworld_connections | EVENT | text | APPLY | Play any time. Draw 2 cards. If N'Grath is in your Inner Circle, draw 3 instead. | Target character gains +2 Intrigue for the rest of the turn. He gains an additional +1 Intrigue for each Doom Mark he ha... |
| event_universe_today_feature | EVENT | text | APPLY | Play any time. Reveal your hand. Gain 1 Influence for each Agenda card revealed. | Increase or decrease one other race's tension toward one any race by 1. |
| event_unrecognized_data | EVENT | text | APPLY | Play any time. Look at the top 3 cards of any player's draw pile. Leave them in any order. | Target a fleet. The target fleet cannot be attacked for the rest of the turn. |
| event_victory_in_my_grasp | EVENT | text | APPLY | Play when you are winning a conflict. Gain 1 extra Influence from that conflict. | Rotate your ambassador. Increase all your fleets' Military ratings by +1 for each Destiny Mark your ambassador has for t... |
| event_vorlon_rescue | EVENT | text | APPLY | Play when one of your Inner Circle characters would be discarded. That character is moved to Supporting Role instead of ... | Requires 2 or more Vorlon Marks on the target neutralized participant Inner Circle character. The character becomes rota... |
| event_war_by_popular_decree | EVENT | text | APPLY | Play at start of round. All players must initiate or join a Military conflict this round or lose 1 Influence. | Target a player who has 3 or more unrest and choose a race toward whom the player's race has a tension of 5. The player'... |
| event_what_do_you_want | EVENT | text | APPLY | Play any time. One opponent must discard one card of your choice (you name the type: Character, Fleet, etc.). | Any player who wishes rotates his ambassador. Each ambassador who rotates gains a Shadow Mark. The Shadows gain +1 influ... |
| event_who_are_you | EVENT | text | APPLY | Play any time. One opponent must reveal their entire hand to all players. | Any player who wishes rotates his ambassador. Each ambassador who rotates gains a Vorlon Mark. The Vorlons gain +1 influ... |
| event_you_are_not_ready | EVENT | text | APPLY | Play when an opponent initiates a conflict against you. That conflict is cancelled; no Aftermath cards may be played. | Requires 3 Vorlon Marks to play. Discard 1 conflict in play. It does not resolve. The Vorlons gain 2 influence. |
| event_you_know_my_reputation | EVENT | text | APPLY | Play before initiating a conflict. Add 2 to your total. The opponent may not recruit backup characters. | For the rest of the turn, your ambassador gains Diplomacy equal to his Destiny Marks, Shadow Marks and Vorlon Marks, plu... |
| fleet_colonial_centauri | FLEET | text | APPLY | Basic Centauri colonial patrol force. | Can only participate in conflicts targeting you unless you are at war. |
| fleet_colonial_centauri | FLEET | military | APPLY | 2 | 4 |
| fleet_colonial_centauri | FLEET | traits | APPLY | <ABSENT> | [Multiple] |
| fleet_colonial_human | FLEET | text | APPLY | Basic Human colonial patrol force. | Can only participate in conflicts targeting you unless you are at war. |
| fleet_colonial_human | FLEET | military | APPLY | 2 | 4 |
| fleet_colonial_human | FLEET | traits | APPLY | <ABSENT> | [Multiple] |
| fleet_colonial_minbari | FLEET | text | APPLY | Minbari colonial defense fleet. | Can only participate in conflicts targeting you. |
| fleet_colonial_minbari | FLEET | military | APPLY | 3 | 6 |
| fleet_colonial_narn | FLEET | text | APPLY | Narn colonial defense fleet. | Can only participate in conflicts targeting you unless you are at war. |
| fleet_colonial_narn | FLEET | military | APPLY | 2 | 4 |
| fleet_colonial_narn | FLEET | traits | APPLY | <ABSENT> | [Multiple] |
| fleet_deep_space_centauri | FLEET | text | APPLY-NULL-FLAG | Centauri deep-space patrol fleet. |  |
| fleet_deep_space_centauri | FLEET | military | APPLY | 3 | 5 |
| fleet_deep_space_centauri | FLEET | traits | APPLY | <ABSENT> | [Multiple] |
| fleet_deep_space_human | FLEET | text | APPLY | Human deep-space patrol fleet. | It takes 4 jumps to get to Babylon 5 from Earth. Fast fleets can make it in three jumps by using a shortcut through Siri... |
| fleet_deep_space_human | FLEET | military | APPLY | 3 | 5 |
| fleet_deep_space_human | FLEET | traits | APPLY | <ABSENT> | [Multiple] |
| fleet_deep_space_minbari | FLEET | text | APPLY-NULL-FLAG | Minbari deep-space warships. |  |
| fleet_deep_space_minbari | FLEET | military | APPLY | 4 | 6 |
| fleet_deep_space_minbari | FLEET | traits | APPLY | <ABSENT> | [Multiple] |
| fleet_deep_space_narn | FLEET | text | APPLY-NULL-FLAG | Narn deep-space patrol fleet. |  |
| fleet_deep_space_narn | FLEET | military | APPLY | 3 | 4 |
| fleet_deep_space_narn | FLEET | traits | APPLY | <ABSENT> | [Multiple] |
| fleet_drazi_sunhawk | FLEET | text | APPLY | Drazi warships. May be played by any faction. While in play, this faction's Military conflicts gain +1. | Any player may sponsor this fleet at double normal influence cost. If Drazi Sunhawk becomes damaged, discard it during t... |
| fleet_drazi_sunhawk | FLEET | military | APPLY | 3 | 4 |
| fleet_drazi_sunhawk | FLEET | traits | APPLY | <ABSENT> | [Multiple] |
| fleet_expeditionary_centauri | FLEET | text | APPLY | Centauri expeditionary force. | If you have tension toward another race at 5, you may rotate this fleet to attack any fleet from that race. Fleets from ... |
| fleet_expeditionary_centauri | FLEET | military | APPLY | 4 | 5 |
| fleet_expeditionary_human | FLEET | text | APPLY | Human expeditionary force. | If you have tension toward another race at 5, you may rotate this fleet to attack any fleet from that race. Fleets from ... |
| fleet_expeditionary_minbari | FLEET | text | APPLY | Minbari expeditionary fleet. | If you have tension toward another race at 5, you may rotate this fleet to attack any fleet from that race. Fleets from ... |
| fleet_expeditionary_narn | FLEET | text | APPLY | Narn expeditionary force. | If you have tension toward another race at 5, you may rotate this fleet to attack any fleet from that race. Fleets from ... |
| fleet_first_battle_centauri | FLEET | text | APPLY | Centauri primary battle fleet. | Like most warships of its size, Centauri battle cruisers are capable of opening their own jump points. Smaller fighters ... |
| fleet_first_battle_human | FLEET | text | APPLY | Earth Alliance primary battle fleet. | Multiple. |
| fleet_first_battle_human | FLEET | traits | RECOVER | <ABSENT> | [Multiple] |
| fleet_first_battle_minbari | FLEET | text | RECOVER | Minbari primary battle fleet. | Minbari warships have "stealth" technology that prevents enemy weapon scanners from getting a lock. During the Earth-Min... |
| fleet_first_battle_narn | FLEET | text | APPLY | Narn primary battle fleet. | The Narn heavy dreadnought is a Mak'Aroon class cruiser. It has two 500-gigawatt G'nath laser cannons. Its maximum linea... |
| fleet_fleet_of_the_line | FLEET | text | APPLY | The pride of the Earth Alliance. Rotate: add 4 Military to the current conflict total. This fleet may not participate in... | This fleet gains +4 Military while participating in a Military conflict that targets you. |
| fleet_garrison_centauri | FLEET | text | APPLY | Centauri garrison. This fleet may defend Centauri Location cards even when rotated. | Multiple. Can only participate in conflicts targeting you. |
| fleet_grey_council_fleet | FLEET | text | APPLY | Minbari War Cruisers commanded by the Grey Council. This fleet's Military value cannot be reduced by card effects. | You may only initiate Military conflicts that target a player with whom you are at war. This fleet may be promoted to yo... |
| fleet_heavy_fleet | FLEET | text | APPLY | Narn heavy warships. Rotate: cancel one Military Enhancement played by an opponent this conflict. | Narn forces have been improved considerably in recent years. After their liberation from Centauri occupation, the Narn b... |
| fleet_heavy_fleet | FLEET | military | APPLY | 6 | 7 |
| fleet_heavy_fleet | FLEET | traits | APPLY | <ABSENT> | [Multiple.] |
| fleet_homeworld_centauri | FLEET | text | APPLY | Centauri homeworld defense fleet. | Can only participate in conflicts targeting you. |
| fleet_homeworld_human | FLEET | text | APPLY | Earth defense fleet. | Can only participate in conflicts targeting you. |
| fleet_homeworld_minbari | FLEET | text | APPLY | Minbar defense fleet. | Can only participate in conflicts targeting you. |
| fleet_homeworld_narn | FLEET | text | APPLY | Narn homeworld defense fleet. | Can only participate in conflicts targeting you unless you are at war. |
| fleet_ipsha_battleglobe | FLEET | text | APPLY | Ipsha warships. May be played by any faction. May participate in both Military and Diplomacy conflicts. | Any player may sponsor this fleet. Apply 2 influence when you rotate Ipsha Battleglobe. The first player each turn to ap... |
| fleet_markab_fleet | FLEET | text | APPLY | Markab warships. May be played by any faction. +1 Military for each other Non-Aligned fleet in play. | Any player may sponsor this fleet at double normal influence cost. This fleet ignores 2 points of damage from each attac... |
| fleet_picket_centauri | FLEET | text | APPLY | Basic Centauri border patrol. | Can only participate in conflicts targeting you. |
| fleet_picket_centauri | FLEET | traits | APPLY | <ABSENT> | [Multiple.] |
| fleet_picket_human | FLEET | text | APPLY | Basic Human border patrol. | Can only participate in conflicts targeting you. |
| fleet_picket_human | FLEET | traits | APPLY | <ABSENT> | [Multiple.] |
| fleet_picket_minbari | FLEET | text | APPLY | Minbari border patrol. | Can only participate in conflicts targeting you. |
| fleet_picket_minbari | FLEET | traits | APPLY | <ABSENT> | [Multiple.] |
| fleet_picket_narn | FLEET | text | APPLY | Narn border patrol. | Can only participate in conflicts targeting you. |
| fleet_picket_narn | FLEET | traits | APPLY | <ABSENT> | [Multiple] |
| fleet_reserve_human | FLEET | text | APPLY | Human reserve fleet. This fleet may be brought into play during the Aftermath phase. | You may only sponsor this fleet if you have a tension of 5 toward another race. |
| fleet_second_battle_centauri | FLEET | text | APPLY | Centauri reserve battle fleet. | The fleet position of Grand Fleet Admiral is an ancestral position of great honor, with a life of training from birth in... |
| fleet_second_battle_human | FLEET | text | APPLY | Human reserve battle fleet. | EarthForce ships not only patrol to keep the peace, but also engage in deep space exploration. The ships have to be heav... |
| fleet_second_battle_minbari | FLEET | text | APPLY | Minbari reserve battle fleet. | Because no other race has military technology superior to the Minbari, other means must be used to achieve victory. John... |
| fleet_second_battle_narn | FLEET | text | APPLY | Narn reserve battle fleet. | Narn warships fight battles in tandem with support fighters. The fighters, however, do not have the ability to create th... |
| fleet_strike_fleet | FLEET | text | APPLY | Narn strike force. This fleet may participate in Intrigue conflicts in addition to Military. | Nam warships are formidable opponents. They are roughly equal in technology to the Humans and Centauri, and certainly su... |
| fleet_strike_fleet | FLEET | traits | APPLY | <ABSENT> | [Multiple] |
| fleet_third_battle_centauri | FLEET | text | APPLY | Elite Centauri battle fleet. This fleet's Military value cannot be reduced below 5 by card effects. | The Third Battle Fleet cannot be the first fleet to support or oppose any conflict. |
| fleet_third_battle_minbari | FLEET | text | APPLY | Minbari veteran battle fleet. | The Minbari fleet has the most advanced military technology of any major star power (except for highly evolved races lik... |
| fleet_utility_centauri | FLEET | text | APPLY | Centauri transport and support vessels. | The Centauri fleet is powerful, but on its own is incapable of requiring neighbouring powers. They will require an allia... |
| fleet_utility_centauri | FLEET | traits | APPLY | <ABSENT> | [Multiple] |
| fleet_utility_human | FLEET | text | APPLY-NULL-FLAG | Human transport and support vessels. |  |
| fleet_utility_human | FLEET | military | APPLY | 1 | 4 |
| fleet_utility_human | FLEET | traits | APPLY | <ABSENT> | [Multiple] |
| fleet_utility_narn | FLEET | text | APPLY-NULL-FLAG | Narn transport and support vessels. |  |
| fleet_utility_narn | FLEET | military | APPLY | 1 | 3 |
| fleet_utility_narn | FLEET | traits | APPLY | <ABSENT> | [Multiple] |
| fleet_vree_saucers | FLEET | text | APPLY | Vree warships. May be played by any faction. Rotate: add 2 to your Intrigue conflict total instead of Military. | Any player may sponsor this fleet at double normal influence cost. While ready, any fleet that attacks one of your fleet... |
| fleet_warleaders_fleet | FLEET | text | APPLY | Warleader Shakiri's personal command. +2 Military when Warleader Shakiri is in play. | None of your Minbari fleets except the Warleader's Fleet or the Grey Council Fleet may participate in any conflict while... |
| group_commercial_telepaths | GROUP | text | RECOVER | Rotate this Group and choose a Character not already affected by this Group. For as long as this Group stays rotated, th... | Rotate this group and target a character who is not targeted by Commercial Telepaths. That character gains a bonus to hi... |
| group_commercial_telepaths | GROUP | traits | APPLY | <ABSENT> | [Multiple.] |
| group_counterintelligence | GROUP | text | RECOVER | Rotate this Group during any Intrigue conflict. Add 3 to your Intrigue total. | Rotate and target an Intrigue conflict Your characters participating in that conflict take half damage, rounded up, when... |
| group_counterintelligence | GROUP | traits | APPLY | <ABSENT> | [Multiple.] |
| group_damage_control_team | GROUP | text | RECOVER | Rotate this Group after any Military conflict. Unrotate one of your fleets. | Rotate and target one of your fleets. The fleet takes half damage, rounded up, when attacked for the rest of the turn. (... |
| group_damage_control_team | GROUP | traits | APPLY | <ABSENT> | [Multiple.] |
| group_diplomatic_corps | GROUP | text | RECOVER | Rotate this Group during any Diplomacy conflict. Add 2 to your Diplomacy total. | Rotate and target a character. That character gains +2 Diplomacy while this group remains rotated. (The card prints the ... |
| group_extended_contacts | GROUP | text | RECOVER | Rotate this Group any time. Draw 1 card. | Rotate and target a character. That character gains +2 Intrigue while this group remains rotated. (The card prints the r... |
| group_government_opposition | GROUP | text | RECOVER | Rotate this Group any time. One opponent loses 1 Influence. | Choose a race for this group to affect when it is first played. Rotate and apply influence equal to the cost of a target... |
| group_imperial_telepaths | GROUP | text | APPLY | Centauri only. Rotate this Group during any Psi conflict. Add 3 to your Psi total. If you win, the loser must discard 1 ... | Rotate to draw the top 2 cards from your deck. Then, place 3 cards from your hand at the bottom of your deck. |
| group_influential_lords | GROUP | text | APPLY | Centauri only. At the start of each round, gain 1 Influence if you have 3 or more Centauri characters in your Inner Circ... | If a conflict can increase Centauri influence, rotate this group to apply +5 Diplomacy or +3 Intrigue in support of the ... |
| group_interstellar_corporation | GROUP | text | APPLY | At the start of each round, gain 1 Influence. | Multiple. Any other voting player may apply influence for you on your turn, with your permission. That player may requir... |
| group_interstellar_corporation | GROUP | traits | RECOVER | <ABSENT> | [Multiple] |
| group_isn | GROUP | text | APPLY | Rotate this Group any time. Force one opponent to reveal their hand to all players. | Media. Rotate this group to reverse a tension change which occurred since your last action. |
| group_isn | GROUP | traits | RECOVER | <ABSENT> | [Media] |
| group_military_cadre | GROUP | text | APPLY | Rotate this Group during any Military conflict. Add 2 to your Military total. | Rotate and target a character. That character gains +2 Leadership while this group remains rotated. |
| group_military_telepaths | GROUP | text | APPLY | Rotate this Group during any Psi conflict. Add 3 to your Psi total. | Rotate this group and target a character who is not targeted by Military Telepaths. That character gains a bonus to his ... |
| group_motivated_leaders | GROUP | text | APPLY | All your characters in Inner Circle gain +1 Leadership permanently. Discard after this effect triggers. | While you are the target of a war conflict, all of your characters gain +1 Leadership. |
| group_narn_rabble | GROUP | text | RECOVER | Narn only. Rotate this Group during any Diplomacy or Military conflict. Add 2 to your total. | Rotate and target a character whose highest ability is 4 or less. That character rotates for no effect. |
| group_observers | GROUP | text | APPLY | Rotate this Group after any conflict. Look at all players' hands simultaneously. | Multiple. Target another willing player when you play this group. Each aftermath played on the target faction must be ap... |
| group_psi_corps_intelligence | GROUP | text | APPLY | Human only. Rotate this Group during any Intrigue or Psi conflict. Add 2 to your total. | Psi Corps Group. This group may be sponsored as if it were not a Psi Corps card. If your ambassador is a Psi Cop, you ma... |
| group_rabble_rousers | GROUP | text | APPLY | Rotate this Group any time. One opponent must discard 1 card. | Target a race when you play this card. Rotate this group to allow a character of your race to do extra damage in an atta... |
| group_rabble_rousers | GROUP | cost | APPLY | 0 | 6 |
| group_ranger_strike_team | GROUP | text | RECOVER | Rotate this Group during any Military or Intrigue conflict. Add 2 to your total. | Ranger Group. While you control this group, you may rotate any of your fleets to increase Babylon 5's influence for the ... |
| group_rangers_surveillance | GROUP | text | APPLY | Rotate this Group any time. Look at the top 3 cards of any player's draw pile and rearrange them. | Ranger Group. Requires 1 Vorlon Mark to sponsor. While this group is in play, you gain +10 influence for initiative dete... |
| group_religious_caste | GROUP | text | APPLY | Minbari only. At the start of each round, if you have no damaged characters, gain 1 Influence. | Increase your unrest by 1 when sponsored. All your worker and warrior caste Minbari are -1 to each ability. All your rel... |
| group_secret_police | GROUP | text | RECOVER | Rotate this Group during any Intrigue conflict. Add 2 to your Intrigue total. If you win, the loser must also rotate one... | Rotate this group and target a character who is not targeted by Secret Police. That character gains a bonus to his Intri... |
| group_secret_police | GROUP | traits | APPLY | <ABSENT> | [Multiple.] |
| group_spin_doctors | GROUP | text | RECOVER | Rotate this Group after any conflict. Change the perceived winner of a Diplomacy conflict for Influence gain purposes (y... | Rotate and target a Diplomacy conflict. Your characters participating in that conflict take half damage, rounded up, whe... |
| group_spin_doctors | GROUP | traits | APPLY | <ABSENT> | [Media.,Multiple.] |
| group_thenta_makur | GROUP | text | RECOVER | Narn only. Rotate this Group during any Intrigue conflict. Add 4 to your Intrigue total. | All Narn in play gain a Strife Mark while Thenta Makur is in play. (The card prints the rules in two lines in the box un... |
| group_war_college | GROUP | text | RECOVER | Rotate this Group during any Military conflict. Add 2 to your Military total. | Your cost to sponsor any character with Leadership greater than 0 is reduced by 2. (The card prints the rules in three l... |
| group_warrior_caste | GROUP | text | RECOVER | Minbari only. While in play, all Minbari fleets gain +1 Military. | Increase your unrest by 1 when sponsored. All your religious and worker caste Minbari are -1 to each ability. All your w... |
| group_wind_swords | GROUP | text | RECOVER | Minbari only. Rotate this Group during any Military conflict. Add 3 to your Military total. | Increase Minbari unrest by 1 when sponsored. The cost for you to sponsor any Minbari fleet or Minbari character with Lea... |
| loc_centauri_prime | LOCATION | text | RECOVER | Centauri homeworld. Centauri only. Provides 2 Influence per round. Cannot be seized by Military conflict. | > Centauri Homeworld. > Location's Military may only be used to oppose conflicts targeting this location. > Whenever you... |
| loc_centauri_prime | LOCATION | influencePerRound | APPLY-NULL-FLAG | 2 | <null> |
| loc_centauri_prime | LOCATION | traits | APPLY | <ABSENT> | [Centauri Homeworld] |
| loc_earth | LOCATION | text | RECOVER | Human homeworld. Human only. Provides 2 Influence per round. Cannot be seized by Military conflict. | > Human Homeworld. > Location's Military may only be used to oppose conflicts targeting this location. > Whenever you ga... |
| loc_earth | LOCATION | influencePerRound | APPLY-NULL-FLAG | 2 | <null> |
| loc_earth | LOCATION | traits | APPLY | <ABSENT> | [Human Homeworld] |
| loc_immolan_v | LOCATION | text | RECOVER | Centauri colony world. Provides 1 Influence per round. Centauri Military conflicts defending this Location gain +1. | > Location's Military may only be used to oppose conflicts targeting this location. > Rotate this location while your am... |
| loc_immolan_v | LOCATION | influencePerRound | APPLY-NULL-FLAG | 1 | <null> |
| loc_mars_colony | LOCATION | text | RECOVER | Human colony on Mars. Provides 1 Influence per round. Human Intrigue conflicts here gain +1. | > Location's Military may only be used to oppose conflicts targeting this location. > Rotate this location to give one o... |
| loc_mars_colony | LOCATION | influencePerRound | APPLY-NULL-FLAG | 1 | <null> |
| loc_minbar | LOCATION | text | RECOVER | Minbari homeworld. Minbari only. Provides 2 Influence per round. Cannot be seized by Military conflict. | > Minbari Homeworld. > Location's Military may only be used to oppose conflicts targeting this location. > Whenever you ... |
| loc_minbar | LOCATION | influencePerRound | APPLY-NULL-FLAG | 2 | <null> |
| loc_minbar | LOCATION | traits | APPLY | <ABSENT> | [Minbari Homeworld] |
| loc_minbari_protectorate | LOCATION | text | RECOVER | Minbari protected world. Provides 1 Influence per round. Minbari Diplomacy conflicts here gain +1. | > Location's Military may only be used to oppose conflicts targeting this location. While this location is in play, redu... |
| loc_minbari_protectorate | LOCATION | influencePerRound | APPLY-NULL-FLAG | 1 | <null> |
| loc_narn_homeworld | LOCATION | text | RECOVER | Narn homeworld. Narn only. Provides 2 Influence per round. Cannot be seized by Military conflict. | > Narn Homeworld. > Location's Military may only be used to oppose conflicts targeting this location. > Whenever you gai... |
| loc_narn_homeworld | LOCATION | influencePerRound | APPLY-NULL-FLAG | 2 | <null> |
| loc_narn_homeworld | LOCATION | traits | APPLY | <ABSENT> | [Narn Homeworld] |
| loc_proxima_iii | LOCATION | text | RECOVER | Human colony. Provides 1 Influence per round. Human Military conflicts here gain +1. | > Location's Military may only be used to oppose conflicts targeting this location. > Your cost to promote any character... |
| loc_proxima_iii | LOCATION | influencePerRound | APPLY-NULL-FLAG | 1 | <null> |
| loc_quadrant_14 | LOCATION | text | RECOVER | Narn border territory. Provides 1 Influence per round. Narn Military conflicts here gain +2. | > Location's Military may only be used to oppose conflicts targeting this location. > Rotate Quadrant 14 as an action to... |
| loc_quadrant_14 | LOCATION | influencePerRound | APPLY-NULL-FLAG | 1 | <null> |
| loc_quadrant_37 | LOCATION | text | RECOVER | Narn outer territory. Provides 1 Influence per round. | > Location's Military may only be used to oppose conflicts targeting this location. > Rotate and apply 10 influence. Sea... |
| loc_quadrant_37 | LOCATION | influencePerRound | APPLY-NULL-FLAG | 1 | <null> |
| loc_ragesh_iii | LOCATION | text | RECOVER | Centauri agricultural colony. Provides 1 Influence per round. | Location's Military may only be used to oppose conflicts targeting this location. Rotate Ragesh III as an action to add ... |
| loc_sleeping_zhadum | LOCATION | text | RECOVER | Shadow homeworld. Any faction. Provides 2 Influence per round. While in play, all Intrigue conflicts gain +1. Cannot be ... | Location's Military may only be used to oppose conflicts targeting this location. Your ambassador gains a Doom Mark. Any... |
| loc_transfer_point_io | LOCATION | text | RECOVER | Neutral trading hub. Any faction may control this. Provides 1 Influence per round. Draw 1 extra card per round while con... | Location's Military may only be used to oppose conflicts targeting this location. Rotate with a character when you spons... |

## 13. Verification log

Checks run against the emitted artifacts (all pass):

- 446 classified records, **446 distinct ids**; corrected pool parses to 446
  records in premiere.json order; missing/extra ids **0**.
- **446 distinct titles** in the pool and **446 distinct titles** in the
  corrected pool — every title counted exactly once; the full list follows.
- Cross-tab sums to 446 (11 + 435 + 0).
- All 35 benign cost-null APPLYs verified against the pool (pool lacks `cost`
  on every one); all 8 text-null records verified to declare the difference and
  propose `""`.
- Byte-level check of the corrected pool JSON: `traits` appears exactly 85
  times, **85 arrays, 0 scalars**; `"cost": null` ×1, `"winCondition": null`
  ×6, `"influencePerRound": null` ×10, `"text": ""` ×8 — exactly the 25
  flagged rows.
- 51 records with zero field diffs = 11 MATCH + 40 doc-only CHANGED (verified
  by independent field-by-field recount).
- All 11 MATCH records produce zero field diffs.
- Spot checks: `adira` cost stays 5 (KEEP-POOL); `group_imperial_telepaths`
  cost 10 / rarity RARE / subtype GROUP_CENTAURI applied; `fleet_expeditionary_*`
  cost-null proposals rejected (KEEP-POOL); `event_level_the_playing_field`
  MATCH with pool-canonical title; `fleet_utility_human` military 4 applied;
  `jhadur`/`gdrog` stats frozen; `john_sheridan` stats applied positionally;
  `khamak`/`kosh` frozen.

## 14. The 446 titles, counted once

| id | type | title |
|---|---|---|
| aftermath_approval_of_the_grey | AFTERMATH | Approval of the Grey |
| aftermath_assigning_blame | AFTERMATH | Assigning Blame |
| aftermath_battle_tested | AFTERMATH | Battle Tested |
| aftermath_blood_oath | AFTERMATH | Blood Oath |
| aftermath_casualty_reports | AFTERMATH | Casualty Reports |
| aftermath_combat_experience | AFTERMATH | Combat Experience |
| aftermath_crisis_of_self | AFTERMATH | Crisis of Self |
| aftermath_despair | AFTERMATH | Despair |
| aftermath_develop_relationship | AFTERMATH | Develop Relationship |
| aftermath_diplomatic_advantage | AFTERMATH | Diplomatic Advantage |
| aftermath_disenchantment | AFTERMATH | Disenchantment |
| aftermath_disgrace | AFTERMATH | Disgrace |
| aftermath_enrage | AFTERMATH | Enrage |
| aftermath_exploit_opportunities | AFTERMATH | Exploit Opportunities |
| aftermath_focus_your_efforts | AFTERMATH | Focus Your Efforts |
| aftermath_glory | AFTERMATH | Glory |
| aftermath_grievance | AFTERMATH | Grievance |
| aftermath_guilt | AFTERMATH | Guilt |
| aftermath_harvest_souls | AFTERMATH | Harvest Souls |
| aftermath_hidden_agent | AFTERMATH | Hidden Agent |
| aftermath_hunted | AFTERMATH | Hunted |
| aftermath_in_the_line_of_duty | AFTERMATH | In the Line of Duty |
| aftermath_inevitable_destiny | AFTERMATH | Inevitable Destiny |
| aftermath_intolerable_interference | AFTERMATH | Intolerable Interference |
| aftermath_it_will_be_his_undoing | AFTERMATH | It Will Be His Undoing |
| aftermath_lamentations | AFTERMATH | Lamentations |
| aftermath_learning_experience | AFTERMATH | Learning Experience |
| aftermath_left_vulnerable | AFTERMATH | Left Vulnerable |
| aftermath_loss_of_face | AFTERMATH | Loss of Face |
| aftermath_martyr | AFTERMATH | Martyr |
| aftermath_negotiated_surrender | AFTERMATH | Negotiated Surrender |
| aftermath_news_of_defeat | AFTERMATH | News of Defeat |
| aftermath_nightmares | AFTERMATH | Nightmares |
| aftermath_no_escape | AFTERMATH | No Escape |
| aftermath_older_but_wiser | AFTERMATH | Older but Wiser |
| aftermath_paying_for_sins | AFTERMATH | Paying for Sins |
| aftermath_personal_enemies | AFTERMATH | Personal Enemies |
| aftermath_personal_involvement | AFTERMATH | Personal Involvement |
| aftermath_personal_sacrifice | AFTERMATH | Personal Sacrifice |
| aftermath_protests | AFTERMATH | Protests |
| aftermath_public_apology | AFTERMATH | Public Apology |
| aftermath_racial_hatred | AFTERMATH | Racial Hatred |
| aftermath_refugees | AFTERMATH | Refugees |
| aftermath_renowned_victory | AFTERMATH | Renowned Victory |
| aftermath_repairing_the_past | AFTERMATH | Repairing the Past |
| aftermath_rescue | AFTERMATH | Rescue |
| aftermath_retribution | AFTERMATH | Retribution |
| aftermath_reverse_advances | AFTERMATH | Reverse Advances |
| aftermath_rise_to_power | AFTERMATH | Rise to Power |
| aftermath_rivalry | AFTERMATH | Rivalry |
| aftermath_secondary_experience | AFTERMATH | Secondary Experience |
| aftermath_skeletons_in_the_closet | AFTERMATH | Skeletons in the Closet |
| aftermath_successful_manipulation | AFTERMATH | Successful Manipulation |
| aftermath_under_pressure | AFTERMATH | Under Pressure |
| aftermath_united_front | AFTERMATH | United Front |
| aftermath_vendetta | AFTERMATH | Vendetta |
| aftermath_war_hero | AFTERMATH | War Hero |
| aftermath_wear_and_tear | AFTERMATH | Wear and Tear |
| aftermath_wounded | AFTERMATH | Wounded |
| agenda_a_rising_power | AGENDA | A Rising Power |
| agenda_alliance_of_races | AGENDA | Alliance of Races |
| agenda_as_it_was_meant_to_be | AGENDA | As It Was Meant To Be |
| agenda_defense_in_depth | AGENDA | Defense in Depth |
| agenda_finish_the_war | AGENDA | Finish the War |
| agenda_forced_evolution | AGENDA | Forced Evolution |
| agenda_growth_in_chaos | AGENDA | Growth in Chaos |
| agenda_higher_calling | AGENDA | Higher Calling |
| agenda_imperialism | AGENDA | Imperialism |
| agenda_infiltrate_and_exploit | AGENDA | Infiltrate and Exploit |
| agenda_knowledge_is_power | AGENDA | Knowledge is Power |
| agenda_leading_the_races | AGENDA | Leading the Races |
| agenda_maintain_the_peace | AGENDA | Maintain the Peace |
| agenda_meddling_with_others | AGENDA | Meddling with Others |
| agenda_never_again | AGENDA | Never Again |
| agenda_order_above_all | AGENDA | Order Above All |
| agenda_peace_in_our_time | AGENDA | Peace In Our Time |
| agenda_power_politics | AGENDA | Power Politics |
| agenda_revenge | AGENDA | Revenge |
| agenda_rise_of_the_republic | AGENDA | Rise of the Republic |
| agenda_seizing_advantage | AGENDA | Seizing Advantage |
| agenda_servants_of_order | AGENDA | Servants of Order |
| agenda_strength_in_adversity | AGENDA | Strength in Adversity |
| agenda_support_of_the_mighty | AGENDA | Support of the Mighty |
| agenda_the_hope_of_peace | AGENDA | The Hope of Peace |
| agenda_total_war | AGENDA | Total War |
| char_adira_tyree | CHARACTER | Adira Tyree |
| char_ashan | CHARACTER | Ashan |
| char_bester | CHARACTER | Bester |
| char_carn_mollari | CHARACTER | Carn Mollari |
| char_catherine_sakai | CHARACTER | Catherine Sakai |
| char_centauri_agent | CHARACTER | Centauri Agent |
| char_centauri_aide | CHARACTER | Centauri Aide |
| char_centauri_captain | CHARACTER | Centauri Captain |
| char_centauri_telepath | CHARACTER | Centauri Telepath |
| char_cynthia_torqueman | CHARACTER | Cynthia Torqueman |
| char_dan_randall | CHARACTER | Dan Randall |
| char_delenn | CHARACTER | Delenn |
| char_delenn_transformed | CHARACTER | Delenn Transformed |
| char_dhaliri | CHARACTER | Dhaliri |
| char_disaffected_centauri | CHARACTER | Disaffected Centauri |
| char_disaffected_human | CHARACTER | Disaffected Human |
| char_disaffected_minbari | CHARACTER | Disaffected Minbari |
| char_disaffected_narn | CHARACTER | Disaffected Narn |
| char_draal | CHARACTER | Draal |
| char_drigo | CHARACTER | Drigo |
| char_dunar | CHARACTER | Du'Nar |
| char_durlan | CHARACTER | Durlan |
| char_durog | CHARACTER | Du'Rog |
| char_elric | CHARACTER | Elric |
| char_emperor_turhan | CHARACTER | Emperor Turhan |
| char_frederick_lantz | CHARACTER | Frederick Lantz |
| char_gdrog | CHARACTER | G'Drog |
| char_general_franklin | CHARACTER | General Franklin |
| char_general_hague | CHARACTER | General Hague |
| char_gkar | CHARACTER | G'Kar |
| char_gsten | CHARACTER | G'Sten |
| char_hedronn | CHARACTER | Hedronn |
| char_human_agent | CHARACTER | Human Agent |
| char_human_aide | CHARACTER | Human Aide |
| char_human_captain | CHARACTER | Human Captain |
| char_jadoc | CHARACTER | Ja'Doc |
| char_jason_ironheart | CHARACTER | Jason Ironheart |
| char_jeffrey_sinclair | CHARACTER | Jeffrey Sinclair |
| char_jhadur | CHARACTER | Jha'Dur |
| char_john_sheridan | CHARACTER | John Sheridan |
| char_kalain | CHARACTER | Kalain |
| char_khamak | CHARACTER | Kha'Mak |
| char_kodath | CHARACTER | Ko'Dath |
| char_kosh_naranek | CHARACTER | Kosh Naranek |
| char_lady_ladira | CHARACTER | Lady Ladira |
| char_lady_morella | CHARACTER | Lady Morella |
| char_lennier | CHARACTER | Lennier |
| char_londo_mollari | CHARACTER | Londo Mollari |
| char_lord_kiro | CHARACTER | Lord Kiro |
| char_lord_refa | CHARACTER | Lord Refa |
| char_lord_valo | CHARACTER | Lord Valo |
| char_lovell | CHARACTER | Lovell |
| char_luis_santiago | CHARACTER | Luis Santiago |
| char_lyndisty | CHARACTER | Lyndisty |
| char_lyta_alexander | CHARACTER | Lyta Alexander |
| char_marcus_cole | CHARACTER | Marcus Cole |
| char_mary_ann_cramer | CHARACTER | Mary Ann Cramer |
| char_miagi_hidoshi | CHARACTER | Miagi Hidoshi |
| char_michael_garibaldi | CHARACTER | Michael Garibaldi |
| char_minbari_agent | CHARACTER | Minbari Agent |
| char_minbari_aide | CHARACTER | Minbari Aide |
| char_minbari_captain | CHARACTER | Minbari Captain |
| char_minbari_telepath | CHARACTER | Minbari Telepath |
| char_minister_malachi | CHARACTER | Minister Malachi |
| char_morden | CHARACTER | Morden |
| char_mr_adams | CHARACTER | Mr. Adams |
| char_nafar | CHARACTER | Na'Far |
| char_nakal | CHARACTER | Na'Kal |
| char_narn_agent | CHARACTER | Narn Agent |
| char_narn_aide | CHARACTER | Narn Aide |
| char_narn_captain | CHARACTER | Narn Captain |
| char_natoth | CHARACTER | Na'Toth |
| char_neroon | CHARACTER | Neroon |
| char_ngrath | CHARACTER | N'Grath |
| char_rathenn | CHARACTER | Rathenn |
| char_rogue_soul_hunter | CHARACTER | Rogue Soul Hunter |
| char_sandra_hiroshi | CHARACTER | Sandra Hiroshi |
| char_sarah | CHARACTER | Sarah |
| char_senator_voudreau | CHARACTER | Senator Voudreau |
| char_shakat | CHARACTER | Shakat |
| char_shal_mayan | CHARACTER | Shal Mayan |
| char_soul_hunter | CHARACTER | Soul Hunter |
| char_stephen_franklin | CHARACTER | Stephen Franklin |
| char_susan_ivanova | CHARACTER | Susan Ivanova |
| char_talia_winters | CHARACTER | Talia Winters |
| char_talon | CHARACTER | Ta'Lon |
| char_tupari | CHARACTER | Tu'Pari |
| char_urza_jaddo | CHARACTER | Urza Jaddo |
| char_vir_cotto | CHARACTER | Vir Cotto |
| char_warleader_shakiri | CHARACTER | Warleader Shakiri |
| char_warren_keffer | CHARACTER | Warren Keffer |
| char_zack_allen | CHARACTER | Zack Allan |
| conf_a_brighter_future | CONFLICT | A Brighter Future |
| conf_affirmation_of_peace | CONFLICT | Affirmation of Peace |
| conf_affirmation_of_power | CONFLICT | Affirmation of Power |
| conf_alliance | CONFLICT | Alliance |
| conf_attacking_pawns | CONFLICT | Attacking Pawns |
| conf_bio_weapon_discovery | CONFLICT | Bio-Weapon Discovery |
| conf_black_market | CONFLICT | Black Market |
| conf_blockade | CONFLICT | Blockade |
| conf_border_raid | CONFLICT | Border Raid |
| conf_campaign_for_support | CONFLICT | Campaign for Support |
| conf_compatible_goals | CONFLICT | Compatible Goals |
| conf_complete_support | CONFLICT | Complete Support |
| conf_condemn_deportations | CONFLICT | Condemn Deportations |
| conf_consolidated_position | CONFLICT | Consolidated Position |
| conf_court_the_rebellious | CONFLICT | Court the Rebellious |
| conf_crusade | CONFLICT | Crusade |
| conf_demonstrative_victory | CONFLICT | Demonstrative Victory |
| conf_dishonor | CONFLICT | Dishonor |
| conf_establish_base | CONFLICT | Establish Base |
| conf_euphrates_treaty | CONFLICT | Euphrates Treaty |
| conf_extreme_sanction | CONFLICT | Extreme Sanction |
| conf_forced_impairment | CONFLICT | Forced Impairment |
| conf_free_the_souls | CONFLICT | Free the Souls |
| conf_gunboat_diplomacy | CONFLICT | Gunboat Diplomacy |
| conf_hate_crime | CONFLICT | Hate Crime |
| conf_humanitarian_aid | CONFLICT | Humanitarian Aid |
| conf_hunter_prey | CONFLICT | Hunter, Prey |
| conf_immortality_serum | CONFLICT | Immortality Serum |
| conf_kidnapping | CONFLICT | Kidnapping |
| conf_limited_strike | CONFLICT | Limited Strike |
| conf_loss_of_support | CONFLICT | Loss of Support |
| conf_muddy_the_waters | CONFLICT | Muddy the Waters |
| conf_nakalen_feeder | CONFLICT | Na'Ka'Leen Feeder |
| conf_neutrality_treaty | CONFLICT | Neutrality Treaty |
| conf_non_aggression_pact | CONFLICT | Non-Aggression Pact |
| conf_non_aligned_support | CONFLICT | Non-Aligned Support |
| conf_parliament_of_dreams | CONFLICT | Parliament of Dreams |
| conf_peacekeeping | CONFLICT | Peacekeeping |
| conf_precision_strike | CONFLICT | Precision Strike |
| conf_psi_attack | CONFLICT | Psi Attack |
| conf_psi_interrogation | CONFLICT | Psi Interrogation |
| conf_purge_the_disloyal | CONFLICT | Purge the Disloyal |
| conf_raid_shipping | CONFLICT | Raid Shipping |
| conf_rally_the_people | CONFLICT | Rally the People |
| conf_saber_rattling | CONFLICT | Saber Rattling |
| conf_sabotage | CONFLICT | Sabotage |
| conf_shadow_assault | CONFLICT | Shadow Assault |
| conf_sleeper_personality | CONFLICT | Sleeper Personality |
| conf_sponsor_rebels | CONFLICT | Sponsor Rebels |
| conf_stop_hostilities | CONFLICT | Stop Hostilities |
| conf_supplement_security | CONFLICT | Supplement Security |
| conf_technological_espionage | CONFLICT | Technological Espionage |
| conf_telepathic_scan | CONFLICT | Telepathic Scan |
| conf_temptations | CONFLICT | Temptations |
| conf_terrorist_bombings | CONFLICT | Terrorist Bombings |
| conf_test_their_mettle | CONFLICT | Test Their Mettle |
| conf_the_great_machine | CONFLICT | The Great Machine |
| conf_trade_pact | CONFLICT | Trade Pact |
| conf_witness_protection | CONFLICT | Witness Protection |
| enh_armed_resistance | ENHANCEMENT | Armed Resistance |
| enh_assault_troops | ENHANCEMENT | Assault Troops |
| enh_babylon5_unrest | ENHANCEMENT | Babylon 5 Unrest |
| enh_backroom_dealing | ENHANCEMENT | Backroom Dealing |
| enh_book_of_gquan | ENHANCEMENT | Book of G'Quan |
| enh_censure | ENHANCEMENT | Censure |
| enh_commerce_raiding | ENHANCEMENT | Commerce Raiding |
| enh_concealed_weapon | ENHANCEMENT | Concealed Weapon |
| enh_covert_allies | ENHANCEMENT | Covert Allies |
| enh_crystal_cities | ENHANCEMENT | Crystal Cities |
| enh_draft | ENHANCEMENT | Draft |
| enh_energy_mines | ENHANCEMENT | Energy Mines |
| enh_exploitation | ENHANCEMENT | Exploitation |
| enh_fixed_in_their_ways | ENHANCEMENT | Fixed in Their Ways |
| enh_fleet_support_base | ENHANCEMENT | Fleet Support Base |
| enh_forced_commitment | ENHANCEMENT | Forced Commitment |
| enh_isolated | ENHANCEMENT | Isolated |
| enh_isolationism | ENHANCEMENT | Isolationism |
| enh_judgment_by_success | ENHANCEMENT | Judgment by Success |
| enh_latent_telepath | ENHANCEMENT | Latent Telepath |
| enh_luxuries_of_homeworld | ENHANCEMENT | Luxuries of Homeworld |
| enh_mass_drivers | ENHANCEMENT | Mass Drivers |
| enh_mines | ENHANCEMENT | Mines |
| enh_overworked | ENHANCEMENT | Overworked |
| enh_personal_protection | ENHANCEMENT | Personal Protection |
| enh_planetary_defenses | ENHANCEMENT | Planetary Defenses |
| enh_power_posturing | ENHANCEMENT | Power Posturing |
| enh_prophecy | ENHANCEMENT | Prophecy |
| enh_psi_bodyguard | ENHANCEMENT | Psi Bodyguard |
| enh_pulling_strings | ENHANCEMENT | Pulling Strings |
| enh_salvage_yard | ENHANCEMENT | Salvage Yard |
| enh_secondary_control | ENHANCEMENT | Secondary Control |
| enh_security_training | ENHANCEMENT | Security Training |
| enh_shunned | ENHANCEMENT | Shunned |
| enh_stealth_technology | ENHANCEMENT | Stealth Technology |
| enh_the_eye | ENHANCEMENT | The Eye |
| enh_triluminary | ENHANCEMENT | Triluminary |
| enh_upgraded_defenses | ENHANCEMENT | Upgraded Defenses |
| enh_vital_interests | ENHANCEMENT | Vital Interests |
| enh_vorlon_enhancement | ENHANCEMENT | Vorlon Enhancement |
| enh_working_relationship | ENHANCEMENT | Working Relationship |
| event_a_good_bluff | EVENT | A Good Bluff |
| event_accident | EVENT | Accident |
| event_affirm_alliance | EVENT | Affirm Alliance |
| event_armistice | EVENT | Armistice |
| event_avert_incident | EVENT | Avert Incident |
| event_balance | EVENT | Balance |
| event_carpe_diem | EVENT | Carpe Diem |
| event_change_of_plans | EVENT | Change of Plans |
| event_changing_opinion | EVENT | Changing Opinion |
| event_chaos_reigns | EVENT | Chaos Reigns |
| event_chrysalis | EVENT | Chrysalis |
| event_competing_interests | EVENT | Competing Interests |
| event_concentrated_effort | EVENT | Concentrated Effort |
| event_conflicting_desires | EVENT | Conflicting Desires |
| event_conflicting_loyalties | EVENT | Conflicting Loyalties |
| event_confusion_in_chaos | EVENT | Confusion in Chaos |
| event_contact_with_shadows | EVENT | Contact with Shadows |
| event_contact_with_vorlons | EVENT | Contact with Vorlons |
| event_coordinated_fire | EVENT | Coordinated Fire |
| event_cut_supply_lines | EVENT | Cut Supply Lines |
| event_decisive_tactics | EVENT | Decisive Tactics |
| event_declaration_of_war | EVENT | Declaration of War |
| event_defame_ambassador | EVENT | Defame Ambassador |
| event_destiny_fulfilled | EVENT | Destiny Fulfilled |
| event_diplomatic_blunder | EVENT | Diplomatic Blunder |
| event_diplomatic_immunity | EVENT | Diplomatic Immunity |
| event_early_warning | EVENT | Early Warning |
| event_emergency_military_aid | EVENT | Emergency Military Aid |
| event_exploration | EVENT | Exploration |
| event_fleets_on_the_border | EVENT | Fleets on the Border |
| event_for_my_people | EVENT | For My People |
| event_for_the_common_good | EVENT | For the Common Good |
| event_for_the_good_of_all | EVENT | For the Good of All |
| event_forces_collide | EVENT | Forces Collide |
| event_hidden_knowledge | EVENT | Hidden Knowledge |
| event_hire_raiders | EVENT | Hire Raiders |
| event_hour_of_the_wolf | EVENT | Hour of the Wolf |
| event_internal_strife | EVENT | Internal Strife |
| event_intrigues_mature | EVENT | Intrigues Mature |
| event_knowledge_of_shadows | EVENT | Knowledge of Shadows |
| event_knowledge_of_the_soul | EVENT | Knowledge of the Soul |
| event_lack_of_subtlety | EVENT | Lack of Subtlety |
| event_level_the_playing_field | EVENT | Level the Playing Field 3+9 |
| event_liquidating_assets | EVENT | Liquidating Assets |
| event_lockdown | EVENT | Lockdown |
| event_long_term_investment | EVENT | Long Term Investment |
| event_medical_assistance | EVENT | Medical Assistance |
| event_meditation | EVENT | Meditation |
| event_merchandising_b5 | EVENT | Merchandising B5 |
| event_moral_quandary | EVENT | Moral Quandary |
| event_news_of_galactic_import | EVENT | News of Galactic Import |
| event_not_meant_to_be | EVENT | Not Meant to Be |
| event_political_realignment | EVENT | Political Realignment |
| event_popular_support | EVENT | Popular Support |
| event_prolonged_talks | EVENT | Prolonged Talks |
| event_rally_to_the_cause | EVENT | Rally to the Cause |
| event_ramming | EVENT | Ramming |
| event_recalled_to_service | EVENT | Recalled to Service |
| event_sanctions | EVENT | Sanctions |
| event_secret_strike | EVENT | Secret Strike |
| event_secret_vorlon_aid | EVENT | Secret Vorlon Aid |
| event_seduction | EVENT | Seduction |
| event_self_doubt | EVENT | Self Doubt |
| event_shadow_strike | EVENT | Shadow Strike |
| event_short_term_goals | EVENT | Short Term Goals |
| event_short_term_investment | EVENT | Short Term Investment |
| event_sneak_attack | EVENT | Sneak Attack |
| event_sortie | EVENT | Sortie |
| event_special_ops | EVENT | Special Ops |
| event_strafing_run | EVENT | Strafing Run |
| event_strategic_reassignment | EVENT | Strategic Reassignment |
| event_subliminal_influence | EVENT | Subliminal Influence |
| event_support_babylon5 | EVENT | Support Babylon 5 |
| event_the_opposition_rises | EVENT | The Opposition Rises |
| event_the_price_of_power | EVENT | The Price of Power |
| event_trade_windfall | EVENT | Trade Windfall |
| event_underworld_connections | EVENT | Underworld Connections |
| event_universe_today_feature | EVENT | Universe Today Feature |
| event_unrecognized_data | EVENT | Unrecognized Data |
| event_victory_in_my_grasp | EVENT | Victory in My Grasp |
| event_vorlon_rescue | EVENT | Vorlon Rescue |
| event_war_by_popular_decree | EVENT | War by Popular Decree |
| event_what_do_you_want | EVENT | What Do You Want? |
| event_who_are_you | EVENT | Who Are You? |
| event_you_are_not_ready | EVENT | You Are Not Ready |
| event_you_know_my_reputation | EVENT | You Know My Reputation |
| fleet_colonial_centauri | FLEET | Colonial Fleet (Centauri) |
| fleet_colonial_human | FLEET | Colonial Fleet (Human) |
| fleet_colonial_minbari | FLEET | Colonial Fleet (Minbari) |
| fleet_colonial_narn | FLEET | Colonial Fleet (Narn) |
| fleet_deep_space_centauri | FLEET | Deep Space Fleet (Centauri) |
| fleet_deep_space_human | FLEET | Deep Space Fleet (Human) |
| fleet_deep_space_minbari | FLEET | Deep Space Fleet (Minbari) |
| fleet_deep_space_narn | FLEET | Deep Space Fleet (Narn) |
| fleet_drazi_sunhawk | FLEET | Drazi Sunhawk |
| fleet_expeditionary_centauri | FLEET | Expeditionary Fleet (Centauri) |
| fleet_expeditionary_human | FLEET | Expeditionary Fleet (Human) |
| fleet_expeditionary_minbari | FLEET | Expeditionary Fleet (Minbari) |
| fleet_expeditionary_narn | FLEET | Expeditionary Fleet (Narn) |
| fleet_first_battle_centauri | FLEET | First Battle Fleet (Centauri) |
| fleet_first_battle_human | FLEET | First Battle Fleet (Human) |
| fleet_first_battle_minbari | FLEET | First Battle Fleet (Minbari) |
| fleet_first_battle_narn | FLEET | First Battle Fleet (Narn) |
| fleet_fleet_of_the_line | FLEET | Fleet of the Line |
| fleet_garrison_centauri | FLEET | Garrison Fleet |
| fleet_grey_council_fleet | FLEET | Grey Council Fleet |
| fleet_heavy_fleet | FLEET | Heavy Fleet |
| fleet_homeworld_centauri | FLEET | Homeworld Fleet (Centauri) |
| fleet_homeworld_human | FLEET | Homeworld Fleet (Human) |
| fleet_homeworld_minbari | FLEET | Homeworld Fleet (Minbari) |
| fleet_homeworld_narn | FLEET | Homeworld Fleet (Narn) |
| fleet_ipsha_battleglobe | FLEET | Ipsha Battleglobe |
| fleet_markab_fleet | FLEET | Markab Fleet |
| fleet_picket_centauri | FLEET | Picket Fleet (Centauri) |
| fleet_picket_human | FLEET | Picket Fleet (Human) |
| fleet_picket_minbari | FLEET | Picket Fleet (Minbari) |
| fleet_picket_narn | FLEET | Picket Fleet (Narn) |
| fleet_reserve_human | FLEET | Reserve Fleet |
| fleet_second_battle_centauri | FLEET | Second Battle Fleet (Centauri) |
| fleet_second_battle_human | FLEET | Second Battle Fleet (Human) |
| fleet_second_battle_minbari | FLEET | Second Battle Fleet (Minbari) |
| fleet_second_battle_narn | FLEET | Second Battle Fleet (Narn) |
| fleet_strike_fleet | FLEET | Strike Fleet |
| fleet_third_battle_centauri | FLEET | Third Battle Fleet (Centauri) |
| fleet_third_battle_minbari | FLEET | Third Battle Fleet (Minbari) |
| fleet_utility_centauri | FLEET | Utility Fleet (Centauri) |
| fleet_utility_human | FLEET | Utility Fleet (Human) |
| fleet_utility_narn | FLEET | Utility Fleet (Narn) |
| fleet_vree_saucers | FLEET | Vree Saucers |
| fleet_warleaders_fleet | FLEET | Warleader's Fleet |
| group_commercial_telepaths | GROUP | Commercial Telepaths |
| group_counterintelligence | GROUP | Counterintelligence |
| group_damage_control_team | GROUP | Damage Control Team |
| group_diplomatic_corps | GROUP | Diplomatic Corps |
| group_extended_contacts | GROUP | Extended Contacts |
| group_government_opposition | GROUP | Government Opposition |
| group_imperial_telepaths | GROUP | Imperial Telepaths |
| group_influential_lords | GROUP | Influential Lords |
| group_interstellar_corporation | GROUP | Interstellar Corporation |
| group_isn | GROUP | ISN |
| group_military_cadre | GROUP | Military Cadre |
| group_military_telepaths | GROUP | Military Telepaths |
| group_motivated_leaders | GROUP | Motivated Leaders |
| group_narn_rabble | GROUP | Narn Rabble |
| group_observers | GROUP | Observers |
| group_psi_corps_intelligence | GROUP | Psi Corps Intelligence |
| group_rabble_rousers | GROUP | Rabble Rousers |
| group_ranger_strike_team | GROUP | Ranger Strike Team |
| group_rangers_surveillance | GROUP | Rangers Surveillance |
| group_religious_caste | GROUP | Religious Caste |
| group_secret_police | GROUP | Secret Police |
| group_spin_doctors | GROUP | Spin Doctors |
| group_thenta_makur | GROUP | Thenta Makur |
| group_war_college | GROUP | War College |
| group_warrior_caste | GROUP | Warrior Caste |
| group_wind_swords | GROUP | Wind Swords |
| loc_centauri_prime | LOCATION | Centauri Prime |
| loc_earth | LOCATION | Earth |
| loc_immolan_v | LOCATION | Immolan V |
| loc_mars_colony | LOCATION | Mars Colony |
| loc_minbar | LOCATION | Minbar |
| loc_minbari_protectorate | LOCATION | Minbari Protectorate |
| loc_narn_homeworld | LOCATION | Narn Homeworld |
| loc_proxima_iii | LOCATION | Proxima III |
| loc_quadrant_14 | LOCATION | Quadrant 14 |
| loc_quadrant_37 | LOCATION | Quadrant 37 |
| loc_ragesh_iii | LOCATION | Ragesh III |
| loc_sleeping_zhadum | LOCATION | Sleeping Z'ha'dum |
| loc_transfer_point_io | LOCATION | Transfer Point Io |

## 15. What B5-0103 should do with this

1. Take `docs/proposals/card-pool-corrected-premiere-v1.json` as the premiere
   rewrite basis (446 records, premiere order, pool-canonical ids/titles/
   types, traits as string arrays).
2. Resolve each of the 25 flagged null rows explicitly (§5) — none may be
   applied silently.
3. Re-read the `fleet_warleaders_fleet` scan and settle the
   none-vs-proposal-contradiction row (§8) before rewriting.
4. Keep `influenceReward` frozen (B5-0124/B5-0126/B5-0127) and treat deluxe
   annotations as unverified claims (§11).
5. Rewrite `deluxe.json` by its own evidence pass — this rollup provides no
   deluxe data.
6. The gate (`RUN_TESTS=1 sh compile.sh`) must hold its baseline failing-name
   set through the rewrite; the flagged rows are exactly where a blind rewrite
   would trip engine validation.

## 16. Interpretive decisions left open

| # | Decision | Where |
|---|---|---|
| 1 | `fleet_warleaders_fleet`: proposal text applied over a none-printed rules block; needs a scan re-read | §8 |
| 2 | 15-card stat freeze accepted as final (supersedes the earlier 8/6 expectation) | §3.1 |
| 3 | Deluxe annotations are unverified claims, never applied | §11 |
| 4 | Pool canonical on type-vocab drift (43) and title notes (23) | §9, §10 |
| 5 | `event_level_the_playing_field` title disposition (errata-corrupted form) left to the rewrite row | §10 |
