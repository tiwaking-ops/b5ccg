---
title: "Premiere card database: build report for premiere-tiwa-claude-edit.json"
author: Claude
version: 1.4
date: 2026-11-12
---

# Build report

## Version 1.4 change, approved by Tiwa Pene (Human)

`char_lady_morella`: the stat sentence in `text` now reads "Diplomacy 5, Intrigue 2, Psi 0, Leadership 0", matching her stat fields. The `STAT_TEXT_MISMATCH` flag is removed.

## Version 1.3 changes, approved by Tiwa Pene (Human)

- `char_lady_morella`: Psi 3 changed to 0 (stats now D5 I2 P0 L0). Her `text` keeps "Diplomacy 4, Intrigue 2, Psi 3, Leadership 2" verbatim as you instructed, so text and stat fields still differ (superseded in v1.4 above).
- `char_minbari_captain` and `char_minbari_telepath`: traits confirmed. Trait phrases stay inside `text`.

## Version 1.2 changes (hand-entered values supplied by Tiwa Pene (Human))

The 6 gap cards now carry your hand-entered text at confidence 100, source `user-manual-entry`: `char_lady_morella`, `char_kalain`, `char_lennier`, `char_khamak`, `char_minbari_captain` (traits Warrior Caste, Multiple) and `char_minbari_telepath` (trait Religious Caste). No gap cards remain. Trait phrases were left inside `text` as supplied. Lady Morella's stats were settled in v1.3 (above).

## Version 1.1 changes, approved by Tiwa Pene (Human)

- `agenda_higher_calling`, `agenda_maintain_the_peace`, `agenda_seizing_advantage`: not Major Agendas (`isMajorAgenda` false, subtype AGENDA).
- `char_urza_jaddo` Diplomacy 6; `char_warleader_shakiri` Diplomacy 6.
- `char_narn_captain` Diplomacy 0, Leadership 3.
- `char_ngrath` Diplomacy 0, Intrigue 5.
- `char_narn_aide` flavour: "mbassador" corrected to "Ambassador".
- Visual scans confuse 5 and 6, so other 5 and 6 readings in the file may still be wrong.

These are recorded in `meta.changelog` and in each card's `conflicts` and `notes`.

`premiere-tiwa-claude-edit.json` contains all 446 cards (top-level `meta` plus `cards`). It is valid UTF-8 without a BOM, with no U+00C2 or U+FFFD characters. Every card has `id`, `title`, `type`, `text`, `confidence`, `source`, `sourceRefs`, `flags`, `conflicts` and `notes`, plus `keywords` and `flavorText`.

## How each card's text was chosen

| Rule | Cards | Confidence |
|---|---|---|
| Your own typed text (Lady Ladira, Senator Voudreau, Narn Agent, Narn Aide) | 4 | 90 |
| The 4 authoritative characters kept as in the edit file (Sinclair, G'Kar, Delenn, Londo) | 4 | 70 |
| Premiere scan and Deluxe scan agree with each other | 4 with a different text from the edit file, others agree with the edit file too | 80 to 85 |
| Deluxe scan used because it differs from the edit file (your rule) | 295 | 65 (stored as 60 to 65, flag DELUXE_DERIVED) |
| Edit-file text only, no scan evidence | 8 | 30 or lower |
| Gaps: no text anywhere (blank) | 6 | 0 |
| Open conflicts: sources disagree and you have not chosen | 38 | 20 to 30 |

Each override is logged in the card's `conflicts` array with the rejected text, so nothing was lost.

## Needs your decision (OPEN status in `conflicts`)

Each of these keeps the edit-file text for now. Give me **E**, **S** or the real text.

**AGENDA (8):** `agenda_higher_calling`, `agenda_maintain_the_peace`, `agenda_power_politics`, `agenda_seizing_advantage`, `agenda_rise_of_the_republic`, `agenda_alliance_of_races`, `agenda_never_again`, `agenda_revenge`

**CHARACTER (12):** `char_ashan`, `char_drigo`, `char_urza_jaddo`, `char_human_agent`, `char_human_aide`, `char_human_captain`, `char_miagi_hidoshi`, `char_talia_winters`, `char_warren_keffer`, `char_shal_mayan`, `char_jadoc`, `char_jason_ironheart`

**CONFLICT (10):** `conf_affirmation_of_peace`, `conf_euphrates_treaty`, `conf_immortality_serum`, `conf_supplement_security`, `conf_dishonor`, `conf_forced_impairment`, `conf_free_the_souls`, `conf_kidnapping`, `conf_limited_strike`, `conf_the_great_machine`

**EVENT (6):** `event_destiny_fulfilled`, `event_early_warning`, `event_exploration`, `event_for_the_good_of_all`, `event_hidden_knowledge`, `event_victory_in_my_grasp`

**FLEET (5):** `fleet_expeditionary_centauri`, `fleet_expeditionary_human`, `fleet_expeditionary_minbari`, `fleet_first_battle_minbari`, `fleet_expeditionary_narn`

**isMajorAgenda disagreement:** resolved in v1.1 (none of those three agendas is a Major Agenda).

## Gaps

None remain as of v1.2.

## Unverified (edit-file text only)

`char_lord_kiro`, `char_lord_refa`, `char_minister_malachi`, `char_john_sheridan`, `char_minbari_aide`, `char_kodath`, `char_jhadur`, `char_kosh_naranek`

## Stat and cost changes made (v1.0, before the v1.1 approvals above)

All are logged in the card `notes` and `conflicts`. The three Expeditionary fleets are set from your correction (Human M5 cost 7, Minbari M8 cost 10, Narn M6 cost 8). The scan readings for those three were wrong, so other Premiere-scan numbers for fleets may deserve a check. `fleet_expeditionary_centauri` Military 4 to 5 comes from a scan reading and is not confirmed by you.

| Card | Field | Edit file | New value | Basis |
|---|---|---|---|---|
| `char_lady_ladira` | psi | 2 | 0 | user-supplied |
| `char_human_agent` | diplomacy | 1 | 0 | user S-A: generic characters have one printed chip |
| `char_human_aide` | intrigue | 1 | 0 | user S-A: generic characters have one printed chip |
| `char_human_captain` | diplomacy | 1 | 0 | user S-A: generic characters have one printed chip |
| `char_human_captain` | intrigue | 1 | 0 | user S-A: generic characters have one printed chip |
| `char_minbari_agent` | diplomacy | 1 | 0 | user rule: Deluxe/printed value correct (Premiere scan char_minbari_ag |
| `char_minbari_agent` | psi | 1 | 0 | user rule: Deluxe/printed value correct (Premiere scan char_minbari_ag |
| `char_neroon` | cost | 4 | 8 | user rule: Deluxe/printed value correct (Deluxe scan de_char_neroon) |
| `char_narn_agent` | diplomacy | 1 | 0 | user-supplied |
| `char_narn_aide` | intrigue | 2 | 0 | user-supplied |
| `fleet_expeditionary_centauri` | military | 4 | 5 | user rule: Deluxe/printed value correct (Premiere scan fleet_expeditio |
| `fleet_garrison_centauri` | military | 3 | 4 | user rule: Deluxe/printed value correct (Deluxe scan de_fleet_garrison |
| `fleet_expeditionary_human` | military | 4 | 5 | user-supplied correction 2026-11-12 |
| `fleet_fleet_of_the_line` | military | 6 | 8 | user rule: Deluxe/printed value correct (Deluxe scan de_fleet_fleet_of |
| `fleet_deep_space_minbari` | military | 4 | 6 | user rule: Deluxe/printed value correct (Deluxe scan de_fleet_deep_spa |
| `fleet_expeditionary_minbari` | military | 5 | 8 | user-supplied correction 2026-11-12 |
| `fleet_expeditionary_narn` | military | 4 | 6 | user-supplied correction 2026-11-12 |
| `fleet_drazi_sunhawk` | military | 3 | 4 | user rule: Deluxe/printed value correct (Deluxe scan de_fleet_drazi_su |
| `group_rabble_rousers` | cost | 0 | 6 | user rule: Deluxe/printed value correct (Deluxe scan de_group_rabble_r |

## Flags to review

- **POSSIBLE_EXTRA_STATS (46 characters):** the edit file has stats the printed-number reading does not show. I did not zero them (only the generic Agents, Aides and Captains were zeroed under your S-A rule). IDs: `char_adira_tyree`, `char_drigo`, `char_emperor_turhan`, `char_lord_valo`, `char_lyndisty`, `char_frederick_lantz`, `char_general_franklin`, `char_general_hague`, `char_luis_santiago`, `char_miagi_hidoshi`, `char_michael_garibaldi`, `char_sandra_hiroshi`, `char_sarah`, `char_stephen_franklin`, `char_susan_ivanova`, `char_talia_winters`, `char_warren_keffer`, `char_delenn_transformed`, `char_dhaliri`, `char_draal`, `char_durlan`, `char_hedronn`, `char_lovell`, `char_rathenn`, `char_shal_mayan`, `char_dunar`, `char_durog`, `char_gdrog`, `char_gsten`, `char_jadoc`, `char_nakal`, `char_talon`, `char_dan_randall`, `char_disaffected_centauri`, `char_disaffected_human`, `char_disaffected_minbari`, `char_disaffected_narn`, `char_elric`, `char_jason_ironheart`, `char_lyta_alexander`, `char_marcus_cole`, `char_mary_ann_cramer`, `char_mr_adams`, `char_ngrath`, `char_rogue_soul_hunter`, `char_soul_hunter`

- **TRAIT_PHRASES_IN_TEXT:** the 4 authoritative characters still carry rank/trait phrases inside `text`.
- **FLAVOUR_TYPO_FLAG:** Senator Voudreau (unclosed quotation mark), Narn Agent ("tum", "fiercely love") and Narn Aide is corrected to "Ambassador" in v1.1.
- **Mojibake:** 21 cards repaired and logged.

## Field removed

`influencePerRound` is removed from all 13 locations that carried it (values 1 or 2). Each card has a note with its old value so you can check the printed text. No `text` in the file still says "Provides N Influence per round". Six locations (Immolan V, Proxima III, Transfer Point Io, Minbari Protectorate, Quadrant 37, Sleeping Zha'dum) had that wording in the edit file and now carry the scan text instead, with the old wording kept in `conflicts`.

## Known limits

- Deluxe and Premiere numbers came from free-text readings, so my parser may miss or misread a stat. Every change is logged so you can check it.
- `winCondition` on agendas is the default victory formula. Whether an agenda prints its own win-condition effect is not parsed (`overriddenByAgendaText: null`).
- The `effect` structured field was not built, as agreed.
- The extra card (446 here, 445 per Wikipedia) is still unidentified.

## Event costs added (for your check)

These 51 events had no `cost` in the edit file. The value comes from the scan reading shown. Please mark any that are wrong.

| Event (ID) | Cost set | Scan reading it came from |
|---|---|---|
| A Good Bluff (`event_a_good_bluff`) | 1 | 1 (in bottom-right corner circle) |
| Accident (`event_accident`) | 3 | 1 point of damage; 3 (in bottom-right corner circle) |
| Avert Incident (`event_avert_incident`) | 4 | 4 (in bottom-right corner circle) |
| Carpe Diem (`event_carpe_diem`) | 5 | 5 (in bottom-right corner circle) |
| Chaos Reigns (`event_chaos_reigns`) | 1 | 2 Shadow Marks; 1 (in bottom-right corner circle) |
| Competing Interests (`event_competing_interests`) | 5 | 5 (cost, bottom right) |
| Concentrated Effort (`event_concentrated_effort`) | 5 | 5 (cost, bottom right) |
| Conflicting Desires (`event_conflicting_desires`) | 5 | 5 (cost, bottom right) |
| Conflicting Loyalties (`event_conflicting_loyalties`) | 10 | 10 (cost, bottom right) |
| Contact with Shadows (`event_contact_with_shadows`) | 1 | 1 (cost, bottom right) |
| Cut Supply Lines (`event_cut_supply_lines`) | 1 | 1 (cost, bottom right) |
| Decisive Tactics (`event_decisive_tactics`) | 1 | +2 Leadership, +1 Leadership, 1 (in bottom-right corner circle) |
| Defame Ambassador (`event_defame_ambassador`) | 1 | 1 (in bottom-right corner circle) |
| Diplomatic Blunder (`event_diplomatic_blunder`) | 1 | 1 (Diplomacy greater than 1, lowered to 1), 1 (in bottom-right corner circle) |
| Diplomatic Immunity (`event_diplomatic_immunity`) | 1 | 1 (in bottom-right corner circle) |
| Fleets on the Border (`event_fleets_on_the_border`) | 1 | 1 (in bottom-right corner circle) |
| For My People (`event_for_my_people`) | 4 | **none.** The rules box prints no digit at all - no cost, no threshold, no mark count. (The lower-right cost box was rea |
| For the Common Good (`event_for_the_common_good`) | 4 | **"1"** (lose 1 influence) and **"2"** (Babylon 5 gains 2 influence). No cost digit and no other number is printed; the  |
| For the Good of All (`event_for_the_good_of_all`) | 4 | **"+2"** (gain +2 influence). No other digit is printed; the lower-right cost box was read at 4x/8x/12x (autocontrast, u |
| Forces Collide (`event_forces_collide`) | 4 | **"3"** (Requires 3 Shadow Marks to play) and **"1"** (plus 1 per Vorlon Mark). No cost digit; the lower-right cost box  |
| Hidden Knowledge (`event_hidden_knowledge`) | 4 | **"2"** (Requires 2 Vorlon Marks to play) and **"5"** (Apply up to 5 influence per player). No cost digit; the lower-rig |
| Hire Raiders (`event_hire_raiders`) | 4 | **"1"** (do 1 point of damage to a target fleet). No cost digit and no other number is printed; the lower-right cost box |
| Hour of the Wolf (`event_hour_of_the_wolf`) | 4 | **none in the rules text.** The rules box prints no digit. A **"3"** is printed in the bottom-right corner of the card f |
| Internal Strife (`event_internal_strife`) | 4 | **"1"** (Target player's unrest increases by 1). No cost digit; the lower-right cost box was read at 4x/8x/12x (autocont |
| Intrigues Mature (`event_intrigues_mature`) | 4 | **none.** The rules box prints no digit - no cost, no threshold, no count. The lower-right cost box was read at 4x/8x/12 |
| Knowledge of Shadows (`event_knowledge_of_shadows`) | 4 | **"1"** twice: **Requires 1 Shadow Mark to play** and **select 1 event card**. No cost digit; the lower-right cost box w |
| Lack of Subtlety (`event_lack_of_subtlety`) | 1 | 1 (Intrigue threshold), 1 (new base Intrigue), cost number "1" printed in red circle at bottom-right corner |
| Level the Playing Field (`event_level_the_playing_field`) | 1 | cost number "1" printed in red circle at bottom-right corner |
| Long Term Investment (`event_long_term_investment`) | 8 | 1 (lose 1 influence), +1 (gain +1 power), cost number "8" printed in red circle at bottom-right corner |
| Meditation (`event_meditation`) | 1 | 2 (Draw 2 cards), cost number "1" printed in red circle at bottom-right corner |
| Merchandising B5 (`event_merchandising_b5`) | 2 | 2 (next card cost reduced by 2 influence), 0 (minimum of 0), cost number "1" printed in red circle at bottom-right corne |
| Moral Quandary (`event_moral_quandary`) | 1 | 1 (discard 1 card), 1 (lose 1 Influence), cost number "1" printed in red circle at bottom-right corner |
| News of Galactic Import (`event_news_of_galactic_import`) | 1 | 1 (in bottom-right corner circle) |
| Political Realignment (`event_political_realignment`) | 5 | 1 (unrest), 5 (in bottom-right corner circle) |
| Popular Support (`event_popular_support`) | 1 | +2 Diplomacy, +1 Diplomacy per Destiny Mark, 1 (in bottom-right corner circle) |
| Prolonged Talks (`event_prolonged_talks`) | 3 | 3 (in bottom-right corner circle) |
| Recalled to Service (`event_recalled_to_service`) | 5 | 5 (in bottom-right corner circle) |
| Sanctions (`event_sanctions`) | 1 | 1 (in bottom-right corner circle) |
| Secret Strike (`event_secret_strike`) | 5 | 5 (in bottom-right corner circle) |
| Self Doubt (`event_self_doubt`) | 1 | cost number "1" printed in red circle at bottom-right corner |
| Special Ops (`event_special_ops`) | 1 | cost number "1" printed in red circle at bottom-right corner |
| Strafing Run (`event_strafing_run`) | 1 | 1 (+1 damage this turn), cost number "1" printed in red circle at bottom-right corner |
| Strategic Reassignment (`event_strategic_reassignment`) | 1 | 1 (in bottom-right corner circle) |
| Subliminal Influence (`event_subliminal_influence`) | 9 | 1 (up or down), 9 (in bottom-right corner circle) |
| The Opposition Rises (`event_the_opposition_rises`) | 1 | 1 (in bottom-right corner circle) |
| Trade Windfall (`event_trade_windfall`) | 7 | +1 influence, 7 (in bottom-right corner circle) |
| Underworld Connections (`event_underworld_connections`) | 1 | +2 Intrigue, +1 Intrigue per Doom Mark, 1 (in bottom-right corner circle) |
| Universe Today Feature (`event_universe_today_feature`) | 1 | 1 (in bottom-right corner circle) |
| Unrecognized Data (`event_unrecognized_data`) | 1 | 1 (in bottom-right corner circle) |
| Vorlon Rescue (`event_vorlon_rescue`) | 2 | 2 Vorlon Marks threshold, 2 (in bottom-right corner circle) |
| War by Popular Decree (`event_war_by_popular_decree`) | 5 | 3 unrest threshold, 5 tension threshold, 5 (in bottom-right corner circle) |
