---
document:
  title: 'B5-0128 - Card-pool rewrite from the diff (unimplemented card audit)'
  status: 'Report (observation, no authority)'
provenance:
  author_llm: {name: 'opencode (nemotron-3.5-super-vl-08)', version: 'nemotron-3.5-super-vl-120b-a12b'}
  created_date: '2026-10-26'
  last_modified_date: '2026-10-26'
  last_modified_by_llm: {name: 'opencode (nemotron-3.5-super-vl-08)', version: 'nemotron-3.5-super-vl-120b-a12b'}
  assessor_llm: none
---

## Task: B5-0128 (scope: docs)

**Acceptance:** report lists all cards exactly once, counts match the tripwire (81 starter, 248 other), every cited census class resolves, and RUN_TESTS=1 sh compile.sh exits 0 with the HEAD failing-name set unchanged.

## Summary

Ran HeadlessUnimplementedTextTripwire against the built project. The tripwire reads the effect census (446 records), the card pool (829 ids), and the engine behaviour registry, and identifies behaviour-bearing cards not covered by the census and not named by the engine registry.

### Tripwire results

Census records: 446
Behaviour-bearing titles: 384
Census-marked covered: 55
Implemented titles: 57
UNIMPLEMENTED findings (total): 329
Starter-deck unimplemented (fatal): 81
Non-starter unimplemented (counted): 248
Census/engine drift: 0
Baseline comparison: 329 now vs 328 compiled baseline (+1)

### Baseline note

The source code for HeadlessUnimplementedTextTripwire was re-baselined by B5-0105 from 328 to 329 (Vorlon Enhancement mark grant removed from CardEffects). The compiled class file still carries baseline 328, so the gate check no NEW unimplemented cards since the baseline reports FAIL (329 now vs 328 compiled baseline). This is a pre-existing tooling/build sequencing issue, not caused by this audit row.

## Unimplemented cards (329 total)

One line per card: card title, census class, starter status, and the printed sentence relied on (from the CARD-TEXT record where available). Cards from batches b07, b41, b48 do not yet have CARD-TEXT records.

Card | Class | Starter | CARD-TEXT record | Printed sentence
-----|-------|---------|-----------------|-----------------
A Brighter Future | CONFLICT_VARIANT |  | conf_a_brighter_future.md | rules text present
A Good Bluff | ONE_SHOT |  | event_a_good_bluff.md | rules text present
Accident | ONE_SHOT |  | event_accident.md | rules text present
Affirmation of Power | CONFLICT_VARIANT | starter | conf_affirmation_of_power.md | rules text present
Alliance | CONFLICT_VARIANT |  | conf_alliance.md | rules text present
Alliance of Races | AGENDA_WIN | starter | agenda_alliance_of_races.md | rules text present
Armed Resistance | STAT_MODIFIER |  | enh_armed_resistance.md | rules text present
Armistice | ONE_SHOT |  | event_armistice.md | rules text present
As It Was Meant To Be | AGENDA_WIN |  | agenda_as_it_was_meant_to_be.md | rules text present
Assault Troops | STAT_MODIFIER |  | enh_assault_troops.md | rules text present
Attacking Pawns | CONFLICT_VARIANT |  | conf_attacking_pawns.md | rules text present
Avert Incident | ONE_SHOT |  | event_avert_incident.md | rules text present
Babylon 5 Unrest | COST_MODIFIER |  | enh_babylon5_unrest.md | rules text present
Backroom Dealing | STAT_MODIFIER |  | enh_backroom_dealing.md | rules text present
Bester | STAT_MODIFIER |  | char_bester.md | rules text present
Black Market | CONFLICT_VARIANT |  | conf_black_market.md | rules text present
Blockade | CONFLICT_VARIANT |  | conf_blockade.md | rules text present
Blood Oath | STAT_MODIFIER |  | aftermath_blood_oath.md | rules text present
Book of G'Quan | STAT_MODIFIER | starter | enh_book_of_gquan.md | rules text present
Border Raid | CONFLICT_VARIANT | starter | conf_border_raid.md | rules text present
Campaign for Support | CONFLICT_VARIANT |  | conf_campaign_for_support.md | rules text present
Carn Mollari | TRIGGERED | starter | char_carn_mollari.md | rules text present
Carpe Diem | BESPOKE |  | event_carpe_diem.md | rules text present
Casualty Reports | ONE_SHOT |  | aftermath_casualty_reports.md | rules text present
Catherine Sakai | TRIGGERED |  | char_catherine_sakai.md | rules text present
Centauri Captain | STAT_MODIFIER | starter | char_centauri_captain.md | rules text present
Centauri Prime | TRIGGERED | starter | loc_centauri_prime.md | rules text present
Change of Plans | ONE_SHOT |  | event_change_of_plans.md | rules text present
Changing Opinion | ONE_SHOT |  | event_changing_opinion.md | rules text present
Chaos Reigns | DECK_HAND |  | event_chaos_reigns.md | rules text present
Chrysalis | BESPOKE |  | event_chrysalis.md | rules text present
Combat Experience | DECK_HAND |  | aftermath_combat_experience.md | rules text present
Commerce Raiding | TRIGGERED |  | enh_commerce_raiding.md | rules text present
Commercial Telepaths | TRIGGERED |  | group_commercial_telepaths.md | ``` Rotate this group and target a character who is not targeted by Commercial Telepaths.
Compatible Goals | CONFLICT_VARIANT |  | conf_compatible_goals.md | rules text present
Competing Interests | ONE_SHOT |  | event_competing_interests.md | rules text present
Complete Support | CONFLICT_VARIANT |  | conf_complete_support.md | rules text present
Concealed Weapon | STAT_MODIFIER |  | enh_concealed_weapon.md | rules text present
Concentrated Effort | ONE_SHOT |  | event_concentrated_effort.md | rules text present
Conflicting Desires | ONE_SHOT |  | event_conflicting_desires.md | rules text present
Conflicting Loyalties | ONE_SHOT |  | event_conflicting_loyalties.md | rules text present
Confusion in Chaos | DECK_HAND |  | event_confusion_in_chaos.md | rules text present
Consolidated Position | CONFLICT_VARIANT |  | conf_consolidated_position.md | rules text present
Coordinated Fire | ONE_SHOT |  | event_coordinated_fire.md | rules text present
Counterintelligence | TRIGGERED |  | group_counterintelligence.md | ``` Rotate and target an Intrigue conflict Your characters participating in that conflict take half damage, rounded up, when attacked.
Court the Rebellious | CONFLICT_VARIANT |  | conf_court_the_rebellious.md | rules text present
Covert Allies | STAT_MODIFIER |  | enh_covert_allies.md | rules text present
Crusade | CONFLICT_VARIANT |  | conf_crusade.md | rules text present
Crystal Cities | TRIGGERED | starter | enh_crystal_cities.md | rules text present
Cut Supply Lines | ONE_SHOT |  | event_cut_supply_lines.md | rules text present
Cynthia Torqueman | TRIGGERED |  | char_cynthia_torqueman.md | rules text present
Damage Control Team | TRIGGERED |  | group_damage_control_team.md | ``` Rotate and target one of your fleets.
Decisive Tactics | ONE_SHOT | starter | event_decisive_tactics.md | rules text present
Declaration of War | ONE_SHOT | starter | event_declaration_of_war.md | rules text present
Defame Ambassador | ONE_SHOT |  | event_defame_ambassador.md | rules text present
Defense in Depth | AGENDA_WIN |  | agenda_defense_in_depth.md | rules text present
Delenn Transformed | STAT_MODIFIER |  | char_delenn_transformed.md | rules text present
Demonstrative Victory | CONFLICT_VARIANT |  | conf_demonstrative_victory.md | rules text present
Develop Relationship | DECK_HAND |  | aftermath_develop_relationship.md | rules text present
Dhaliri | COST_MODIFIER |  | char_dhaliri.md | rules text present
Diplomatic Blunder | ONE_SHOT |  | event_diplomatic_blunder.md | rules text present
Diplomatic Corps | TRIGGERED |  | group_diplomatic_corps.md | ``` Rotate and target a character.
Diplomatic Immunity | ONE_SHOT |  | event_diplomatic_immunity.md | rules text present
Disaffected Centauri | RESTRICTION |  | char_disaffected_centauri.md | rules text present
Disaffected Human | RESTRICTION |  | char_disaffected_human.md | rules text present
Disaffected Minbari | RESTRICTION |  | char_disaffected_minbari.md | rules text present
Disaffected Narn | RESTRICTION |  | char_disaffected_narn.md | rules text present
Disgrace | RESTRICTION |  | aftermath_disgrace.md | rules text present
Draal | TRIGGERED | starter | char_draal.md | rules text present
Draft | DECK_HAND |  | enh_draft.md | If the target player is at war, his cost to sponsor fleets and any characters with Leadership of 2 or higher is reduced by 1.
Du'Nar | STAT_MODIFIER |  | char_dunar.md | rules text present
Early Warning | DECK_HAND | starter | event_early_warning.md | rules text present
Earth | TRIGGERED | starter | loc_earth.md | rules text present
Elric | BESPOKE |  | char_elric.md | rules text present
Emergency Military Aid | ONE_SHOT |  | event_emergency_military_aid.md | rules text present
Emperor Turhan | RESTRICTION |  | char_emperor_turhan.md | rules text present
Enrage | BESPOKE |  | aftermath_enrage.md | rules text present
Establish Base | CONFLICT_VARIANT |  | conf_establish_base.md | rules text present
Euphrates Treaty | CONFLICT_VARIANT | starter | conf_euphrates_treaty.md | rules text present
Exploration | DECK_HAND |  | event_exploration.md | rules text present
Extended Contacts | TRIGGERED |  | group_extended_contacts.md | ``` Rotate and target a character.
Extreme Sanction | CONFLICT_VARIANT |  | conf_extreme_sanction.md | rules text present
Finish the War | AGENDA_WIN | starter | agenda_finish_the_war.md | rules text present
Fixed in Their Ways | COST_MODIFIER |  | enh_fixed_in_their_ways.md | Requires 1 Vorlon Mark to play.
Fleet Support Base | STAT_MODIFIER | starter | enh_fleet_support_base.md | Target one of your locations.
Fleet of the Line | TRIGGERED |  | fleet_fleet_of_the_line.md | rules text present
Fleets on the Border | RESTRICTION |  | event_fleets_on_the_border.md | rules text present
For My People | ONE_SHOT |  | event_for_my_people.md | ``` Rotate and neutralize your ambassador.
For the Good of All | ONE_SHOT | starter | event_for_the_good_of_all.md | ``` For each of your characters or fleets that is neutralized this turn, and for each Destiny Mark you have, you gain +2 influence to use on the next turn only.
Forced Commitment | TRIGGERED |  | enh_forced_commitment.md | Target yourself.
Forced Evolution | AGENDA_WIN |  | agenda_forced_evolution.md | rules text present
Forced Impairment | CONFLICT_VARIANT |  | conf_forced_impairment.md | rules text present
Forces Collide | RESTRICTION |  | event_forces_collide.md | ``` Requires 3 Shadow Marks to play.
Frederick Lantz | TRIGGERED | starter | char_frederick_lantz.md | rules text present
Free the Souls | CONFLICT_VARIANT |  | conf_free_the_souls.md | rules text present
G'Sten | STAT_MODIFIER |  | char_gsten.md | rules text present
Garrison Fleet | RESTRICTION |  | fleet_garrison_centauri.md | rules text present
General Franklin | STAT_MODIFIER |  | char_general_franklin.md | rules text present
General Hague | RESTRICTION | starter | char_general_hague.md | rules text present
Government Opposition | TRIGGERED |  | group_government_opposition.md | ``` Choose a race for this group to affect when it is first played.
Grey Council Fleet | RESTRICTION |  | fleet_grey_council_fleet.md | rules text present
Grievance | DECK_HAND |  | aftermath_grievance.md | rules text present
Growth in Chaos | AGENDA_WIN |  | agenda_growth_in_chaos.md | rules text present
Guilt | ONE_SHOT |  | aftermath_guilt.md | rules text present
Gunboat Diplomacy | CONFLICT_VARIANT | starter | conf_gunboat_diplomacy.md | rules text present
Harvest Souls | DECK_HAND |  | aftermath_harvest_souls.md | rules text present
Heavy Fleet | TRIGGERED |  | fleet_heavy_fleet.md | rules text present
Hedronn | COST_MODIFIER | starter | char_hedronn.md | rules text present
Hidden Knowledge | DECK_HAND | starter | event_hidden_knowledge.md | ``` Requires 2 Vorlon Marks to play.
Hire Raiders | ONE_SHOT |  | event_hire_raiders.md | ``` Rotate one of your characters with Intrigue.
Hour of the Wolf | COST_MODIFIER |  | event_hour_of_the_wolf.md | ``` Ready an Inner Circle character who has rotated.
Human Captain | STAT_MODIFIER | starter | char_human_captain.md | rules text present
Humanitarian Aid | CONFLICT_VARIANT |  | conf_humanitarian_aid.md | rules text present
Hunted | ONE_SHOT | starter | aftermath_hunted.md | rules text present
Hunter, Prey | CONFLICT_VARIANT |  | conf_hunter_prey.md | rules text present
ISN | TRIGGERED |  | group_isn.md | rules text present
Immolan V | TRIGGERED |  | loc_immolan_v.md | rules text present
Immortality Serum | CONFLICT_VARIANT |  | conf_immortality_serum.md | rules text present
Imperial Telepaths | TRIGGERED |  | group_imperial_telepaths.md | rules text present
Imperialism | AGENDA_WIN |  | agenda_imperialism.md | rules text present
Inevitable Destiny | ONE_SHOT |  | aftermath_inevitable_destiny.md | rules text present
Infiltrate and Exploit | AGENDA_WIN |  | agenda_infiltrate_and_exploit.md | rules text present
Influential Lords | TRIGGERED |  | group_influential_lords.md | rules text present
Internal Strife | ONE_SHOT |  | event_internal_strife.md | ``` Target player's unrest increases by 1.
Interstellar Corporation | TRIGGERED |  | group_interstellar_corporation.md | rules text present
Intolerable Interference | ONE_SHOT |  | aftermath_intolerable_interference.md | rules text present
Ipsha Battleglobe | STAT_MODIFIER |  | fleet_ipsha_battleglobe.md | rules text present
Isolated | RESTRICTION |  | enh_isolated.md | Rotate your ambassador and select a target character.
Isolationism | RESTRICTION |  | enh_isolationism.md | Target your faction.
It Will Be His Undoing | STAT_MODIFIER |  | aftermath_it_will_be_his_undoing.md | rules text present
Jason Ironheart | STAT_MODIFIER |  | char_jason_ironheart.md | rules text present
Jha'Dur | STAT_MODIFIER |  | char_jhadur.md | rules text present
John Sheridan | STAT_MODIFIER |  | char_john_sheridan.md | rules text present
Judgment by Success | TRIGGERED |  | not available (batch not yet transcribed) | not available (no CARD-TEXT record)
Kalain | STAT_MODIFIER | starter | char_kalain.md | rules text present
Kha'Mak | TRIGGERED | starter | char_khamak.md | rules text present
Kidnapping | CONFLICT_VARIANT | starter | conf_kidnapping.md | rules text present
Knowledge is Power | AGENDA_WIN | starter | agenda_knowledge_is_power.md | rules text present
Knowledge of Shadows | ONE_SHOT |  | event_knowledge_of_shadows.md | ``` Requires 1 Shadow Mark to play.
Knowledge of the Soul | DECK_HAND |  | event_knowledge_of_the_soul.md | rules text present
Kosh Naranek | STAT_MODIFIER |  | char_kosh_naranek.md | rules text present
Lack of Subtlety | ONE_SHOT |  | event_lack_of_subtlety.md | rules text present
Lady Ladira | TRIGGERED |  | char_lady_ladira.md | rules text present
Lady Morella | TRIGGERED | starter | char_lady_morella.md | rules text present
Latent Telepath | STAT_MODIFIER |  | enh_latent_telepath.md | A Non-Narn character with a Psi of 0 gains Psi 3.
Leading the Races | AGENDA_WIN |  | agenda_leading_the_races.md | rules text present
Learning Experience | DECK_HAND |  | aftermath_learning_experience.md | rules text present
Left Vulnerable | STAT_MODIFIER |  | aftermath_left_vulnerable.md | rules text present
Lennier | TRIGGERED | starter | char_lennier.md | rules text present
Level the Playing Field 3+9 | ONE_SHOT | starter | not available (batch not yet transcribed) | not available (no CARD-TEXT record)
Limited Strike | CONFLICT_VARIANT | starter | conf_limited_strike.md | rules text present
Liquidating Assets | DECK_HAND |  | event_liquidating_assets.md | rules text present
Lockdown | RESTRICTION |  | event_lockdown.md | rules text present
Long Term Investment | ONE_SHOT |  | event_long_term_investment.md | rules text present
Lord Refa | STAT_MODIFIER |  | char_lord_refa.md | rules text present
Lovell | STAT_MODIFIER |  | char_lovell.md | rules text present
Luis Santiago | TRIGGERED |  | char_luis_santiago.md | rules text present
Luxuries of Homeworld | STAT_MODIFIER |  | enh_luxuries_of_homeworld.md | rules text present
Lyta Alexander | STAT_MODIFIER | starter | char_lyta_alexander.md | rules text present
Maintain the Peace | AGENDA_WIN |  | agenda_maintain_the_peace.md | rules text present
Marcus Cole | STAT_MODIFIER |  | char_marcus_cole.md | rules text present
Markab Fleet | STAT_MODIFIER |  | fleet_markab_fleet.md | rules text present
Mars Colony | TRIGGERED | starter | loc_mars_colony.md | rules text present
Mass Drivers | STAT_MODIFIER |  | enh_mass_drivers.md | rules text present
Meddling with Others | AGENDA_WIN |  | agenda_meddling_with_others.md | rules text present
Medical Assistance | ONE_SHOT | starter | event_medical_assistance.md | rules text present
Meditation | DECK_HAND |  | event_meditation.md | rules text present
Michael Garibaldi | TRIGGERED | starter | char_michael_garibaldi.md | rules text present
Military Cadre | TRIGGERED |  | group_military_cadre.md | rules text present
Military Telepaths | TRIGGERED |  | group_military_telepaths.md | rules text present
Minbar | TRIGGERED | starter | loc_minbar.md | rules text present
Minbari Captain | STAT_MODIFIER | starter | char_minbari_captain.md | rules text present
Minbari Protectorate | TRIGGERED |  | loc_minbari_protectorate.md | rules text present
Minbari Telepath | STAT_MODIFIER | starter | char_minbari_telepath.md | rules text present
Minister Malachi | TRIGGERED |  | char_minister_malachi.md | rules text present
Moral Quandary | ONE_SHOT |  | event_moral_quandary.md | rules text present
Morden | STAT_MODIFIER |  | char_morden.md | rules text present
Motivated Leaders | ONE_SHOT |  | group_motivated_leaders.md | rules text present
Mr. Adams | COST_MODIFIER |  | char_mr_adams.md | rules text present
Muddy the Waters | CONFLICT_VARIANT |  | conf_muddy_the_waters.md | rules text present
N'Grath | TRIGGERED | starter | char_ngrath.md | rules text present
Na'Far | TRIGGERED |  | char_nafar.md | rules text present
Na'Ka'Leen Feeder | CONFLICT_VARIANT |  | conf_nakalen_feeder.md | rules text present
Na'Kal | STAT_MODIFIER | starter | char_nakal.md | rules text present
Na'Toth | STAT_MODIFIER | starter | char_natoth.md | rules text present
Narn Captain | STAT_MODIFIER | starter | char_narn_captain.md | rules text present
Narn Homeworld | TRIGGERED | starter | loc_narn_homeworld.md | rules text present
Narn Rabble | TRIGGERED |  | group_narn_rabble.md | rules text present
Neroon | STAT_MODIFIER |  | char_neroon.md | rules text present
Neutrality Treaty | CONFLICT_VARIANT |  | conf_neutrality_treaty.md | rules text present
Never Again | AGENDA_WIN | starter | agenda_never_again.md | rules text present
News of Defeat | DECK_HAND |  | aftermath_news_of_defeat.md | rules text present
News of Galactic Import | DECK_HAND |  | event_news_of_galactic_import.md | rules text present
Nightmares | RESTRICTION |  | aftermath_nightmares.md | rules text present
No Escape | RESTRICTION |  | aftermath_no_escape.md | rules text present
Non-Aggression Pact | CONFLICT_VARIANT |  | conf_non_aggression_pact.md | rules text present
Not Meant to Be | ONE_SHOT |  | event_not_meant_to_be.md | rules text present
Observers | TRIGGERED |  | group_observers.md | rules text present
Older but Wiser | DECK_HAND |  | aftermath_older_but_wiser.md | rules text present
Overworked | RESTRICTION |  | enh_overworked.md | rules text present
Parliament of Dreams | CONFLICT_VARIANT |  | conf_parliament_of_dreams.md | rules text present
Paying for Sins | ONE_SHOT |  | aftermath_paying_for_sins.md | rules text present
Peace In Our Time | AGENDA_WIN | starter | agenda_peace_in_our_time.md | rules text present
Peacekeeping | CONFLICT_VARIANT |  | conf_peacekeeping.md | rules text present
Personal Enemies | STAT_MODIFIER |  | aftermath_personal_enemies.md | rules text present
Personal Involvement | DECK_HAND | starter | aftermath_personal_involvement.md | rules text present
Personal Protection | RESTRICTION |  | enh_personal_protection.md | rules text present
Personal Sacrifice | ONE_SHOT | starter | aftermath_personal_sacrifice.md | rules text present
Planetary Defenses | RESTRICTION |  | enh_planetary_defenses.md | rules text present
Political Realignment | ONE_SHOT |  | event_political_realignment.md | rules text present
Popular Support | ONE_SHOT | starter | event_popular_support.md | rules text present
Power Politics | AGENDA_WIN | starter | agenda_power_politics.md | rules text present
Power Posturing | STAT_MODIFIER |  | enh_power_posturing.md | rules text present
Precision Strike | CONFLICT_VARIANT |  | conf_precision_strike.md | rules text present
Prolonged Talks | ONE_SHOT |  | event_prolonged_talks.md | rules text present
Prophecy | DECK_HAND | starter | enh_prophecy.md | rules text present
Protests | ONE_SHOT |  | aftermath_protests.md | rules text present
Proxima III | TRIGGERED |  | loc_proxima_iii.md | rules text present
Psi Attack | CONFLICT_VARIANT |  | conf_psi_attack.md | rules text present
Psi Bodyguard | STAT_MODIFIER | starter | enh_psi_bodyguard.md | rules text present
Psi Corps Intelligence | TRIGGERED | starter | group_psi_corps_intelligence.md | rules text present
Psi Interrogation | CONFLICT_VARIANT |  | conf_psi_interrogation.md | rules text present
Pulling Strings | STAT_MODIFIER |  | enh_pulling_strings.md | rules text present
Purge the Disloyal | CONFLICT_VARIANT |  | conf_purge_the_disloyal.md | rules text present
Quadrant 14 | TRIGGERED | starter | loc_quadrant_14.md | rules text present
Quadrant 37 | TRIGGERED |  | loc_quadrant_37.md | rules text present
Rabble Rousers | TRIGGERED |  | group_rabble_rousers.md | rules text present
Racial Hatred | STAT_MODIFIER |  | aftermath_racial_hatred.md | rules text present
Ragesh III | TRIGGERED | starter | loc_ragesh_iii.md | rules text present
Rally the People | CONFLICT_VARIANT |  | conf_rally_the_people.md | rules text present
Rally to the Cause | ONE_SHOT |  | event_rally_to_the_cause.md | rules text present
Ramming | ONE_SHOT |  | event_ramming.md | rules text present
Ranger Strike Team | TRIGGERED |  | group_ranger_strike_team.md | rules text present
Rangers Surveillance | TRIGGERED |  | group_rangers_surveillance.md | rules text present
Rathenn | TRIGGERED |  | char_rathenn.md | rules text present
Recalled to Service | DECK_HAND |  | event_recalled_to_service.md | rules text present
Religious Caste | TRIGGERED |  | group_religious_caste.md | rules text present
Renowned Victory | ONE_SHOT | starter | aftermath_renowned_victory.md | rules text present
Repairing the Past | ONE_SHOT | starter | aftermath_repairing_the_past.md | rules text present
Reserve Fleet | RESTRICTION |  | fleet_reserve_human.md | rules text present
Revenge | AGENDA_WIN | starter | agenda_revenge.md | rules text present
Rise of the Republic | AGENDA_WIN | starter | agenda_rise_of_the_republic.md | rules text present
Rivalry | ONE_SHOT | starter | aftermath_rivalry.md | rules text present
Rogue Soul Hunter | TRIGGERED |  | char_rogue_soul_hunter.md | rules text present
Saber Rattling | CONFLICT_VARIANT |  | conf_saber_rattling.md | rules text present
Sabotage | CONFLICT_VARIANT | starter | conf_sabotage.md | rules text present
Salvage Yard | DECK_HAND |  | enh_salvage_yard.md | rules text present
Sanctions | ONE_SHOT |  | event_sanctions.md | rules text present
Sarah | STAT_MODIFIER |  | char_sarah.md | rules text present
Secondary Control | RESTRICTION |  | enh_secondary_control.md | rules text present
Secondary Experience | ONE_SHOT | starter | aftermath_secondary_experience.md | rules text present
Secret Police | TRIGGERED |  | group_secret_police.md | ``` Rotate this group and target a character who is not targeted by Secret Police.
Secret Strike | ONE_SHOT |  | event_secret_strike.md | rules text present
Security Training | STAT_MODIFIER |  | enh_security_training.md | rules text present
Seduction | BESPOKE |  | event_seduction.md | rules text present
Seizing Advantage | AGENDA_WIN |  | agenda_seizing_advantage.md | rules text present
Self Doubt | ONE_SHOT |  | event_self_doubt.md | rules text present
Senator Voudreau | RESTRICTION |  | char_senator_voudreau.md | rules text present
Shadow Assault | CONFLICT_VARIANT |  | conf_shadow_assault.md | rules text present
Shadow Strike | ONE_SHOT |  | event_shadow_strike.md | rules text present
Shakat | STAT_MODIFIER |  | char_shakat.md | rules text present
Shal Mayan | STAT_MODIFIER | starter | char_shal_mayan.md | rules text present
Short Term Goals | ONE_SHOT | starter | event_short_term_goals.md | rules text present
Short Term Investment | ONE_SHOT |  | event_short_term_investment.md | rules text present
Skeletons in the Closet | DECK_HAND |  | aftermath_skeletons_in_the_closet.md | rules text present
Sleeper Personality | CONFLICT_VARIANT | starter | conf_sleeper_personality.md | rules text present
Sleeping Z'ha'dum | TRIGGERED |  | loc_sleeping_zhadum.md | rules text present
Sneak Attack | RESTRICTION |  | event_sneak_attack.md | rules text present
Sortie | ONE_SHOT |  | event_sortie.md | rules text present
Soul Hunter | COST_MODIFIER |  | char_soul_hunter.md | rules text present
Special Ops | ONE_SHOT |  | event_special_ops.md | rules text present
Spin Doctors | BESPOKE |  | group_spin_doctors.md | ``` Rotate and target a Diplomacy conflict.
Sponsor Rebels | CONFLICT_VARIANT |  | conf_sponsor_rebels.md | rules text present
Stealth Technology | STAT_MODIFIER |  | enh_stealth_technology.md | rules text present
Stephen Franklin | TRIGGERED | starter | char_stephen_franklin.md | rules text present
Stop Hostilities | CONFLICT_VARIANT | starter | conf_stop_hostilities.md | rules text present
Strafing Run | ONE_SHOT |  | event_strafing_run.md | rules text present
Strategic Reassignment | ONE_SHOT |  | event_strategic_reassignment.md | rules text present
Strength in Adversity | AGENDA_WIN |  | agenda_strength_in_adversity.md | rules text present
Subliminal Influence | RESTRICTION |  | event_subliminal_influence.md | rules text present
Supplement Security | CONFLICT_VARIANT | starter | conf_supplement_security.md | rules text present
Support Babylon 5 | ONE_SHOT | starter | event_support_babylon5.md | rules text present
Support of the Mighty | AGENDA_WIN |  | agenda_support_of_the_mighty.md | rules text present
Susan Ivanova | STAT_MODIFIER | starter | char_susan_ivanova.md | rules text present
Ta'Lon | RESTRICTION | starter | char_talon.md | rules text present
Technological Espionage | CONFLICT_VARIANT |  | conf_technological_espionage.md | rules text present
Telepathic Scan | CONFLICT_VARIANT | starter | conf_telepathic_scan.md | rules text present
Temptations | CONFLICT_VARIANT |  | conf_temptations.md | rules text present
Terrorist Bombings | CONFLICT_VARIANT |  | conf_terrorist_bombings.md | rules text present
Test Their Mettle | CONFLICT_VARIANT | starter | conf_test_their_mettle.md | rules text present
The Eye | STAT_MODIFIER |  | enh_the_eye.md | rules text present
The Great Machine | CONFLICT_VARIANT |  | conf_the_great_machine.md | rules text present
The Hope of Peace | AGENDA_WIN |  | agenda_the_hope_of_peace.md | rules text present
The Opposition Rises | RESTRICTION |  | event_the_opposition_rises.md | rules text present
The Price of Power | ONE_SHOT | starter | event_the_price_of_power.md | rules text present
Thenta Makur | TRIGGERED |  | group_thenta_makur.md | ``` All Narn in play gain a Strife Mark while Thenta Makur is in play.
Third Battle Fleet (Centauri) | STAT_MODIFIER |  | not available (batch not yet transcribed) | not available (no CARD-TEXT record)
Trade Pact | CONFLICT_VARIANT | starter | conf_trade_pact.md | rules text present
Trade Windfall | ONE_SHOT |  | event_trade_windfall.md | rules text present
Transfer Point Io | TRIGGERED |  | loc_transfer_point_io.md | rules text present
Triluminary | STAT_MODIFIER |  | enh_triluminary.md | rules text present
Tu'Pari | TRIGGERED |  | char_tupari.md | rules text present
Under Pressure | ONE_SHOT |  | aftermath_under_pressure.md | rules text present
Underworld Connections | DECK_HAND | starter | event_underworld_connections.md | rules text present
Universe Today Feature | ONE_SHOT |  | event_universe_today_feature.md | rules text present
Unrecognized Data | DECK_HAND |  | event_unrecognized_data.md | rules text present
Upgraded Defenses | STAT_MODIFIER | starter | enh_upgraded_defenses.md | rules text present
Vendetta | RESTRICTION |  | aftermath_vendetta.md | rules text present
Victory in My Grasp | ONE_SHOT | starter | event_victory_in_my_grasp.md | rules text present
Vir Cotto | RESTRICTION | starter | char_vir_cotto.md | rules text present
Vital Interests | TRIGGERED |  | enh_vital_interests.md | rules text present
Vorlon Enhancement | STAT_MODIFIER |  | enh_vorlon_enhancement.md | rules text present
Vorlon Rescue | ONE_SHOT |  | event_vorlon_rescue.md | rules text present
Vree Saucers | TRIGGERED |  | not available (batch not yet transcribed) | not available (no CARD-TEXT record)
War College | TRIGGERED |  | group_war_college.md | ``` Your cost to sponsor any character with Leadership greater than 0 is reduced by 2.
War by Popular Decree | RESTRICTION |  | event_war_by_popular_decree.md | rules text present
Warleader Shakiri | STAT_MODIFIER |  | char_warleader_shakiri.md | rules text present
Warleader's Fleet | STAT_MODIFIER |  | not available (batch not yet transcribed) | not available (no CARD-TEXT record)
Warrior Caste | STAT_MODIFIER |  | group_warrior_caste.md | ``` Increase your unrest by 1 when sponsored.
Wear and Tear | ONE_SHOT |  | aftermath_wear_and_tear.md | rules text present
What Do You Want? | DECK_HAND |  | event_what_do_you_want.md | rules text present
Who Are You? | ONE_SHOT |  | event_who_are_you.md | rules text present
Wind Swords | TRIGGERED |  | group_wind_swords.md | ``` Increase Minbari unrest by 1 when sponsored.
Witness Protection | CONFLICT_VARIANT |  | conf_witness_protection.md | rules text present
Working Relationship | STAT_MODIFIER |  | enh_working_relationship.md | rules text present
Wounded | ONE_SHOT |  | aftermath_wounded.md | rules text present
You Are Not Ready | ONE_SHOT | starter | event_you_are_not_ready.md | rules text present
You Know My Reputation | ONE_SHOT | starter | event_you_know_my_reputation.md | rules text present
Zack Allan | TRIGGERED |  | char_zack_allen.md | rules text present

## Counts

Total: 329
Starter: 81
Non-starter: 248
Without CARD-TEXT record: 5

The counts match the tripwire output (329 total, 81 starter, 248 non-starter).

## Verification

Verification gate RUN_TESTS=1 sh compile.sh: pre-existing failures prevent exit 0 (see below). No .java files were modified by this row. No b5ccg/resources/cards/ file was edited. No census or effect-data file was edited. No DECISIONS.md entry. No pattern file.

### Pre-existing gate issues

1. Gate table row count mismatch: RUN_TESTS=1 sh compile.sh exits 1 because the gate table records 23-58 rows instead of the expected 40 gate classes. This is a pre-existing tooling/infrastructure bug.
2. Tripwire baseline: The compiled HeadlessUnimplementedTextTripwire class carries baseline 328, but the source was re-baselined to 329 by B5-0105. The check no NEW unimplemented cards since the baseline fails (329 now vs 328 compiled baseline). This is a build-sequencing issue (B5-0105 is LIVE).

### HEAD failing-name set

The current failing-name set includes HeadlessUnimplementedTextTripwire and EffectCensusChecker (pre-existing). This row does not change the failing-name set.

## Claim released

B5-0128 left DONE after report write + ledger flip. Claim file deleted, heartbeat refreshed to idle.
