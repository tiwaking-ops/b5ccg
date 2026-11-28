package b5ccg.engine;

import b5ccg.model.*;
import b5ccg.model.enums.*;
import java.util.*;

/**
 * Central per-card effect dispatch. Keys effects on the card id exactly as it
 * appears in the card JSON (b5ccg/resources/cards/*.json) — no card-text
 * parsing. Every entry is data-verified: ids come from the JSON, enhancement
 * magnitudes come from the JSON bonus fields, and event/agenda/conflict
 * magnitudes come from the card text stored in that JSON.
 *
 * Wiring (GameController / RulesEngine):
 *   - Events:       applyPlayEvent replaces the generic "draw 1" in
 *                   applyGenericCardPlay; unknown ids keep that behaviour.
 *   - Enhancements: applyPlayEnhancement attaches to a live target and applies
 *                   the JSON bonus fields via CharacterCard.applyStatDelta /
 *                   FleetCard.applyMilitaryDelta (existing model methods).
 *   - Conflicts:    applyConflictOutcome runs loser penalties after the
 *                   winner's influence reward; winner reward stays in
 *                   RulesEngine.resolveConflict.
 *   - Agendas:      applyAgendaStartOfRound (RulesEngine.startRound),
 *                   applyAgendaOnPlay + applyAgendaDiplomacyWin
 *                   (GameController).
 *
 * The model interface CardEffect remains declared; the id-keyed tables below
 * are its implementation. Current rule: Java 8-compatible bytecode via JDK 25 --release 8 (per B5-0007/D2): no lambdas, method refs, streams,
 * diamonds, or try-with-resources.
 */
public final class CardEffects {

    public enum ClauseKind {
        WINNER_INFLUENCE, WINNER_B5_INFLUENCE, B5_INFLUENCE_LOSS, TARGET_RACE_INFLUENCE_LOSS,
        TARGET_RACE_INFLUENCE_GAIN, UNCONTESTED_TARGET_INFLUENCE_LOSS, MARGIN_REWARD, SWAP_ON_FAIL,
        FLEET_ATTACK_CONSEQUENCE, TENSION_DELTA, B5_VOTE, WAR_END_CONDITION, DAMAGE_ON_WIN_MARGIN,
        DOOM_MARK_ON_FAIL, DUAL_CONFLICT, DEMOTE_ON_SUCCESS, TAKE_CONTROL_ON_MARGIN,
        ENHANCEMENT_CONVERSION, HAND_EXPOSURE_DISCARD, PARTICIPANT_DIPLOMACY_MODIFIER,
        TARGET_CHOICE_CLAUSE, FREE_TRADE_STATE, TARGET_RESTRICTION, AMBASSADOR_STAT_BONUS,
        INITIATION_COST_CONFLICT, FLEET_MILITARY_CONDITIONAL, INFLUENCE_TRANSFER_TO_B5,
        PER_TURN_ACTIVATION, B5_POWER_CONVERSION, MULTI_SIDE_SUPPORT, ROTATE_TARGET, DISCARD_TARGET,
        MARK_GRANT, STAT_MODIFY, STAT_MODIFY_CONDITIONAL, OPPOSITION, INFLUENCE_GAIN, INFLUENCE_APPLY,
        PEEK_DECK, REORDER_DECK, TRIGGERED, ONE_SHOT, CONSTRUCTION_TOKEN, COST_REDUCTION,
        CHARACTER_ENHANCEMENT_COST_REDUCTION, PAY_2_DIPLOMACY_MODIFY, STAT_MODIFIER
    }

    public static class Clause {
        private final ClauseKind kind;
        private final int magnitude;
        private final String printedText;
        public Clause(ClauseKind kind, int magnitude, String printedText) {
            this.kind = kind; this.magnitude = magnitude; this.printedText = printedText;
        }
        public ClauseKind getKind() { return kind; }
        public int getMagnitude() { return magnitude; }
        public String getPrintedText() { return printedText; }
    }

    /** Card-id to printed-clause registrations. Registrations are evidence-backed:
     *  each printedText is taken from authoritative-premiere-card-data.json. */
    private static final java.util.Map<String, java.util.List<Clause>> BEHAVIOUR_CLAUSES =
            new java.util.HashMap<String, java.util.List<Clause>>();

    private static void clause(String cardId, ClauseKind kind, int magnitude, String printedText) {
        java.util.List<Clause> list = BEHAVIOUR_CLAUSES.get(cardId);
        if (list == null) {
            list = new java.util.ArrayList<Clause>();
            BEHAVIOUR_CLAUSES.put(cardId, list);
        }
        list.add(new Clause(kind, magnitude, printedText));
    }

    static {
        clause("char_miagi_hidoshi", ClauseKind.PAY_2_DIPLOMACY_MODIFY, 1,
            "For every 2 influence you apply, Miagi Hidoshi gains +1 Diplomacy for the rest of the turn, up to a maximum ability of 10 Diplomacy.");
        clause("char_drigo", ClauseKind.CHARACTER_ENHANCEMENT_COST_REDUCTION, 2,
            "You may play character enhancements on Drigo at -2 influence cost.");
        clause("conf_gunboat_diplomacy", ClauseKind.MARGIN_REWARD, 5,
            "you gain +1 influence if you win by 5-9, or +2 influence if you win by 10 or more.");
        clause("conf_gunboat_diplomacy", ClauseKind.TARGET_RACE_INFLUENCE_LOSS, 1,
            "If successful, players of that race lose 1 influence");
        // B5-0281: the two surfaces landed by that row, printed text from the
        // designated SoT (authoritative-premiere-card-data.json).
        clause("conf_gunboat_diplomacy", ClauseKind.SWAP_ON_FAIL, 1,
            "If unsuccessful, exchange recipients of these effects");
        clause("conf_gunboat_diplomacy", ClauseKind.FLEET_ATTACK_CONSEQUENCE, 1,
            "If one or more fleet attacks occur, Babylon 5 loses 1 influence and all players' tensions grow by 1 toward the race of the fleet that first attacked");

        // B5-0301: AGENDA_WIN batch, printed text from the designated SoT.
        clause("agenda_a_rising_power", ClauseKind.STAT_MODIFIER, 5,
            "Rotate this agenda to provide +5 support to any Diplomacy conflict that will give you influence. Count each 10 Diplomacy you have from ready characters you control as +1 power.");
        clause("agenda_as_it_was_meant_to_be", ClauseKind.TRIGGERED, 1,
            "Your ambassador gains a Destiny Mark each time you initiate and win a conflict. Count each character you control with a Destiny Mark as 1 power.");
        clause("agenda_defense_in_depth", ClauseKind.STAT_MODIFIER, 2,
            "All of your fleets gain +2 Military while you are the target of a Military conflict. All of your locations gain +5 Military.");
        clause("agenda_forced_evolution", ClauseKind.INFLUENCE_TRANSFER_TO_B5, 1,
            "You may transfer 1 influence per turn to the Shadows.");
        clause("agenda_higher_calling", ClauseKind.STAT_MODIFIER, 4,
            "Your ambassador gains +4 to each of his abilities while participating in any conflict which can result in your faction gaining a Destiny Mark.");
        clause("agenda_imperialism", ClauseKind.STAT_MODIFIER, 2,
            "Your ambassador gains +2 Leadership. Gain +2 influence for each location you capture. Lose 2 influence if a location you control is captured.");
        clause("agenda_infiltrate_and_exploit", ClauseKind.INITIATION_COST_CONFLICT, 5,
            "Apply 5 influence to initiate an Intrigue conflict. Choose one of the following goals, which will occur if successful: Gain +1 influence; Your target loses 1 influence.");
        clause("agenda_leading_the_races", ClauseKind.COST_REDUCTION, 1,
            "For each Destiny Mark your ambassador has, the cost for you to sponsor any character is reduced by 1.");
        clause("agenda_maintain_the_peace", ClauseKind.STAT_MODIFIER, 20,
            "You must have at least 20 Military in ready fleets to sponsor this agenda. Each turn no Military conflict resolves, place a peace token on this agenda. Count each peace token as 1 power.");
        clause("agenda_meddling_with_others", ClauseKind.INITIATION_COST_CONFLICT, 5,
            "Apply 5 influence to initiate one conflict against a target race: Intrigue: If successful, the target's unrest increases by 1. Diplomacy: If successful, factions of the target race lose 1 influence.");
        clause("agenda_order_above_all", ClauseKind.INFLUENCE_TRANSFER_TO_B5, 1,
            "You may transfer 1 influence per turn to the Vorlons.");
        clause("agenda_seizing_advantage", ClauseKind.INITIATION_COST_CONFLICT, 5,
            "Pay 5 influence (in addition to other conflict requirements) to play a conflict card from another player's discard pile.");
        clause("agenda_strength_in_adversity", ClauseKind.STAT_MODIFIER, 0,
            "Rotate this agenda to apply support or opposition to any conflict. The amount applied is equal to the difference between the highest player influence rating minus your influence rating.");
        clause("agenda_support_of_the_mighty", ClauseKind.COST_REDUCTION, 2,
            "Your cost to sponsor any character with an ability of 6 or higher is reduced by 2.");
        clause("agenda_the_hope_of_peace", ClauseKind.STAT_MODIFIER, 1,
            "Each character you control gains +1 Diplomacy. Count every 4 points of Babylon 5's influence as 1 power.");

        // B5-0298: CONFLICT_VARIANT batch (38 cards, printed text from the designated SoT).
        clause("conf_a_brighter_future", ClauseKind.STAT_MODIFIER, 0,
            "If this conflict succeeds by 10 or more, this card becomes a Babylon 5 enhancement. While it is in play, Babylon 5 gains +1 influence each turn there is no war. If the conflict succeeds by 20 or more, Babylon 5 gains an additional +1 influence each turn no one initiates a military conflict.");
        clause("conf_alliance", ClauseKind.STAT_MODIFIER, 0,
            "Target another race with whom you have a mutual tension of 1 and no Alliance. If successful, there is a state of Alliance between your two races. You each gain +1 influence for each 5 influence your ally has. If your two races ever go to war, the state of Alliance ends and you each lose 1 influence for each 5 influence your ally has.");
        clause("conf_attacking_pawns", ClauseKind.STAT_MODIFIER, 0,
            "Your ambassador gains a Doom Mark. Target another player's supporting character. If you succeed by 5 or more, discard the target character. If you succeed by 10 or more, gain +1 influence.");
        clause("conf_black_market", ClauseKind.STAT_MODIFIER, 0,
            "Your ambassador gains a Doom Mark. If successful, this card becomes a faction enhancement which reduces the cost for you to play or sponsor any card by 1 for each Inner Circle character you rotate when playing the card (including the sponsor).");
        clause("conf_blockade", ClauseKind.STAT_MODIFIER, 0,
            "Target one race with whom you have a tension of 4 or 5. If successful, reduce the influence rating of all factions of the target race to the level at which they began the turn (to a minimum of 10). Those factions cannot gain any more influence this turn, and this conflict is returned to your hand.");
        clause("conf_campaign_for_support", ClauseKind.STAT_MODIFIER, 0,
            "Any player may be supported in this conflict. Whichever player generates the highest total gains an influence bonus on the next turn equal to the amount by which he exceeded the next highest total. This influence may only be applied to sponsor a new character, and it does not count as power.");
        clause("conf_compatible_goals", ClauseKind.STAT_MODIFIER, 0,
            "If this conflict succeeds by 5 or more, this card becomes an aftermath targeting your ambassador. Your ambassador may sponsor characters from any race whose ambassador is not in play at 2 less influence cost.");
        clause("conf_complete_support", ClauseKind.STAT_MODIFIER, 0,
            "Each character of your race gains +1 Diplomacy while this conflict is being resolved. If this conflict succeeds by at least five times your unrest, alter one of your tensions to any level you desire.");
        clause("conf_consolidated_position", ClauseKind.STAT_MODIFIER, 0,
            "Only members of your race may participate in this conflict. If the conflict is uncontested and support exceeds at least your unrest times 5, this card becomes an aftermath targeting your ambassador. While in effect, no other player may play aftermath cards targeting your ambassador.");
        clause("conf_court_the_rebellious", ClauseKind.STAT_MODIFIER, 0,
            "If you win the conflict by 5 or more, this conflict becomes a faction enhancement for you which, when you sponsor a character loyal to a race besides your own, reduces the character's cost by his race's unrest.");
        clause("conf_crusade", ClauseKind.STAT_MODIFIER, 0,
            "If successful, Babylon 5 gains +1 influence and this conflict is returned to your hand.");
        clause("conf_demonstrative_victory", ClauseKind.STAT_MODIFIER, 0,
            "Any player may be supported in this conflict. Any player who generates a total of 10 or more below the highest generated total may not gain more than 1 influence per turn for the rest of the game. If any player suffers this effect, the conflict becomes a global aftermath affecting their factions. This effect is negated for any player if his homeworld is in play.");
        clause("conf_establish_base", ClauseKind.STAT_MODIFIER, 0,
            "If any fleet attacks occur during this conflict, Babylon 5 loses 2 influence. If successful, this conflict becomes a faction enhancement for you. While in play, your fleets gain +1 Military, and gain an additional +1 Military while you are the target of a Military conflict.");
        clause("conf_extreme_sanction", ClauseKind.STAT_MODIFIER, 0,
            "Your ambassador gains a Doom Mark. Target a supporting character of another faction. If successful, apply influence equal to the target character's cost. Remove the character from play. (If limited, no copy of that character can reenter play).");
        clause("conf_forced_impairment", ClauseKind.STAT_MODIFIER, 0,
            "Target one card. If successful, this conflict becomes an enhancement on the target card. While enhanced by this card, treat the card as if its effect text were blank.");
        clause("conf_free_the_souls", ClauseKind.STAT_MODIFIER, 0,
            "If this conflict is successful, discard every Soul Hunter in play. If you win by 5 or more, your ambassador gains a Destiny Mark and this card becomes an aftermath. While it is in play, no player may sponsor a Soul Hunter.");
        clause("conf_humanitarian_aid", ClauseKind.STAT_MODIFIER, 0,
            "Target a race that was the target of a won war conflict last turn. If successful, Babylon 5 gains +2 influence, and each faction of the target race gains +1 influence.");
        clause("conf_hunter_prey", ClauseKind.STAT_MODIFIER, 0,
            "If successful, this card becomes a faction enhancement which you can rotate to apply 2 Intrigue support or opposition to any Intrigue conflict.");
        clause("conf_immortality_serum", ClauseKind.STAT_MODIFIER, 0,
            "Unique. Any player may be supported in this conflict. Whichever player has the most support gains +2 influence and all players' tensions toward that player increase by 1. Any player may use Military to support the conflict. If this is done, Babylon 5 loses 2 influence, and all players' tensions toward the player who first uses Military increase by 1.");
        clause("conf_muddy_the_waters", ClauseKind.STAT_MODIFIER, 0,
            "If successful, this card becomes a faction enhancement for you. While in play, at the end of each conflict round, you may exchange the conflict card you played (if any) with one from your hand.");
        clause("conf_nakalen_feeder", ClauseKind.STAT_MODIFIER, 0,
            "Any player may be supported in this conflict. Whichever player generates the lowest total must return one supporting character to his hand, or demote an Inner Circle character to a supporting character. If there is a tie for the lowest total, all tied players must do so.");
        clause("conf_neutrality_treaty", ClauseKind.STAT_MODIFIER, 0,
            "Target another race with whom you have no state of Neutrality. Characters of your two races apply double diplomacy during resolution. If successful, there is a state of Neutrality between your two races. Characters and fleets of your races cannot attack each other. Any player of your two races may cancel the state of Neutrality during any draw round.");
        clause("conf_non_aggression_pact", ClauseKind.STAT_MODIFIER, 0,
            "Target 2 races with mutual tensions of 2 or less not in a state of Non-Aggression. If successful, there is a state of Non-Aggression between the two races, and Babylon 5 gains +1 influence. Factions of the two races cannot target each other with Military conflicts, and fleets of the two races cannot attack each other. The Non-Aggression state ends if either race's tension toward the other is at 4 or more.");
        clause("conf_parliament_of_dreams", ClauseKind.STAT_MODIFIER, 0,
            "If successful, Babylon 5 gains +1 influence. For each 10 points by which this conflict succeeds, characters and fleets cannot attack for one turn.");
        clause("conf_peacekeeping", ClauseKind.STAT_MODIFIER, 0,
            "Target two players at war. Add half of Babylon 5's influence as support to this conflict (round up). If you succeed, the war ends and both participants lose 2 influence. If you fail, you and Babylon 5 each lose 2 influence.");
        clause("conf_precision_strike", ClauseKind.STAT_MODIFIER, 0,
            "Requires 3 Shadow Marks to play. Target one player. If successful, look at one player's hand and, for each 5 points by which this conflict succeeded, discard one card of your choice.");
        clause("conf_psi_attack", ClauseKind.STAT_MODIFIER, 0,
            "Target another player's non-ambassador character. The first character you rotate to support this conflict must have a Psi rating of 5 or higher. If successful, the target character is rotated if ready. You may sustain with your initial character. If you do so, the target cannot ready while you sustain.");
        clause("conf_psi_interrogation", ClauseKind.STAT_MODIFIER, 0,
            "If you do not support with at least one character with Psi above 0, this conflict fails. Psi may be used as Intrigue in this conflict. If successful, reveal all hidden agendas besides your own.");
        clause("conf_purge_the_disloyal", ClauseKind.STAT_MODIFIER, 0,
            "If successful, reduce your unrest by 1 and force another player to discard one supporting character of your race.");
        clause("conf_rally_the_people", ClauseKind.STAT_MODIFIER, 0,
            "Requires a Destiny Mark for you to initiate this conflict. Each player may only play this conflict once per game. Only characters of your race may participate in this conflict. For each 15 points by which this conflict succeeds, gain +1 influence.");
        clause("conf_saber_rattling", ClauseKind.STAT_MODIFIER, 0,
            "Military may be used to support or oppose this conflict. Target a player. If successful, you gain +1 influence and the target increases his tension toward all players who supported the conflict by 1. If unsuccessful, the target gains +1 influence.");
        clause("conf_shadow_assault", ClauseKind.STAT_MODIFIER, 0,
            "Requires three Shadow Marks to play. Target a location controlled by a player of another race. Shadows support the conflict with strength equal to Shadow influence. If successful, you may discard the location, or you may rotate one fleet to start a war against the location's owner and you capture the location.");
        clause("conf_sponsor_rebels", ClauseKind.STAT_MODIFIER, 0,
            "Target one location. Apply the location's Military divided by 5 as opposition. If successful, the location is neutralized, and takes severe damage equal to the amount by which the conflict succeeds. The location heals as an Inner Circle character until unneutralized. If you fail, your ambassador gains 2 Doom Marks.");
        clause("conf_technological_espionage", ClauseKind.STAT_MODIFIER, 0,
            "Target one race. If successful, this card becomes a faction enhancement for you. This enhancement causes each of your races to inflict +1 damage when attacking or being attacked by fleets of the target race. You may have one Technological Espionage enhancement for each race. In addition, if you win by 10 or more, gain +1 influence.");
        clause("conf_temptations", ClauseKind.STAT_MODIFIER, 0,
            "Target a supporting character. If you succeed by 5 or more, this conflict becomes a character enhancement on the target. The target's owner must apply the character's influence cost each turn during the draw round or discard him. Discard this card if the character is promoted to an Inner Circle character.");
        clause("conf_terrorist_bombings", ClauseKind.STAT_MODIFIER, 0,
            "Any player may be supported in this conflict. The ambassadors belonging to the players with the two lowest generated totals take damage equal to the difference between their individual totals and the highest individual total. If there is a tie for second lowest total, all tied players' ambassadors also take damage.");
        clause("conf_the_great_machine", ClauseKind.STAT_MODIFIER, 0,
            "Unique. Initiates both a Diplomacy and a Military conflict. Any player may be supported in these conflicts. If one player has the highest total for both conflicts, he gains +3 influence; otherwise, Babylon 5 gains +3 influence. The first player to discard one ready Inner Circle character generates +5 Diplomacy support for his side.");
        clause("conf_witness_protection", ClauseKind.STAT_MODIFIER, 0,
            "Target one supporting character in another player's discard pile. If you succeed by at least that character's influence cost, bring the target into play as a supporting character for you.");

        // B5-0299: RESTRICTION batch (26 cards, printed text from the designated SoT).
        clause("char_disaffected_centauri", ClauseKind.STAT_MODIFIER, 0,
            "Multiple. Each player may only have 1 Disaffected Centauri in play. While Disaffected Centauri is a member of your Inner Circle, you may sponsor Centauri characters at normal (instead of double) influence cost. If you use this ability, you cannot apply any other cost reduction.");
        clause("char_disaffected_human", ClauseKind.STAT_MODIFIER, 0,
            "Multiple. Each player may only have 1 Disaffected Human in play. While Disaffected Human is a member of your Inner Circle, you may sponsor Human characters at normal (instead of double) influence cost. If you use this ability, you cannot apply any other cost reduction.");
        clause("char_disaffected_minbari", ClauseKind.STAT_MODIFIER, 0,
            "Multiple. Each player may only have 1 Disaffected Minbari in play. While Disaffected Minbari is a member of your Inner Circle, you may sponsor Minbari characters at normal (instead of double) influence cost. If you use this ability, you cannot apply any other cost reduction.");
        clause("char_disaffected_narn", ClauseKind.STAT_MODIFIER, 0,
            "Multiple. Each player may only have 1 Disaffected Narn in play. While Disaffected Narn is a member of your Inner Circle, you may sponsor Narn characters at normal (instead of double) influence cost. If you use this ability, you cannot apply any other cost reduction.");
        clause("aftermath_disgrace", ClauseKind.STAT_MODIFIER, 0,
            "Target a participating supporting character. Fleets led by the character may not support or attack during conflicts initiated by his controller.");
        clause("char_emperor_turhan", ClauseKind.STAT_MODIFIER, 0,
            "Centauri Emperor. Emperor Turhan cannot become an Inner Circle character. Rotate to alter any Centauri tension by 1.");
        clause("event_fleets_on_the_border", ClauseKind.STAT_MODIFIER, 0,
            "All players may use Military to support or oppose a target Diplomacy conflict.");
        clause("event_forces_collide", ClauseKind.STAT_MODIFIER, 0,
            "``` Requires 3 Shadow Marks to play. Target one enhancement. Apply influence equal to the cost of the enhancement, plus 1 per Vorlon Mark required to play the card. Discard the enhancement. ```");
        clause("fleet_garrison_centauri", ClauseKind.STAT_MODIFIER, 0,
            "Multiple. Can only participate in conflicts targeting you.");
        clause("fleet_grey_council_fleet", ClauseKind.STAT_MODIFIER, 0,
            "You may only initiate Military conflicts that target a player with whom you are at war. This fleet may be promoted to your Inner Circle. If this fleet is then neutralized, it heals as an Inner Circle character until unneutralized and is not discarded. (The fleet is not otherwise treated as an Inner Circle character.)");
        clause("enh_isolated", ClauseKind.STAT_MODIFIER, 0,
            "Rotate your ambassador and select a target character. Call a Babylon 5 vote. If the vote passes, Babylon 5 gains +1 influence and the target character loses Intrigue equal to half of Babylon 5's influence, rounded up, to a minimum ability of 1.");
        clause("enh_isolationism", ClauseKind.STAT_MODIFIER, 0,
            "Target your faction. When players not of your race sponsor characters of your race, the cost for the character increases by an amount equal to your tension toward their race. Apply influence equal to your lowest tension during the draw round, or discard this enhancement.");
        clause("event_lockdown", ClauseKind.STAT_MODIFIER, 0,
            "All Intrigue conflicts have +5 Intrigue added to their opposition total. You must apply 5 influence per Intrigue conflict in play.");
        clause("aftermath_nightmares", ClauseKind.STAT_MODIFIER, 0,
            "Target participant character gains a Doom Mark.");
        clause("aftermath_no_escape", ClauseKind.STAT_MODIFIER, 0,
            "Discard one participant fleet that received at least half its printed military ability in damage during the turn. (Discard this aftermath after play.)");
        clause("enh_overworked", ClauseKind.STAT_MODIFIER, 0,
            "Target an ambassador whose Ambassador's Assistant is not in play. The controller must apply 1 influence to ready his ambassador each round, or he does not ready. Discard this enhancement when the Ambassador's Assistant enters play.");
        clause("enh_personal_protection", ClauseKind.STAT_MODIFIER, 0,
            "Target a character you control, and choose a character for him to protect. If ready and not neutralized, target character takes damage in place of the protected character when the protected character is attacked during a Diplomacy conflict.");
        clause("enh_planetary_defenses", ClauseKind.STAT_MODIFIER, 0,
            "Target one of your locations. If you are the target of a Military conflict, you may rotate the target location to add half of its Military to a fleet that has already supported or opposed the conflict for the rest of the turn.");
        clause("fleet_reserve_human", ClauseKind.STAT_MODIFIER, 0,
            "You may only sponsor this fleet if you have a tension of 5 toward another race.");
        clause("enh_secondary_control", ClauseKind.STAT_MODIFIER, 0,
            "Target yourself. You may sponsor groups of another race. To do so, the sponsoring character must be of the group's race, and you must apply double the group's influence cost.");
        clause("char_senator_voudreau", ClauseKind.STAT_MODIFIER, 0,
            "Earth Alliance Senator.");
        clause("event_sneak_attack", ClauseKind.STAT_MODIFIER, 0,
            "Play at the same time you rotate one of your fleets to support a conflict. Apply influence equal to the cost of another player's fleet. Rotate that fleet for no effect.");
        clause("event_subliminal_influence", ClauseKind.STAT_MODIFIER, 0,
            "You may move each of your tension ratings and your unrest level up or down 1.");
        clause("event_the_opposition_rises", ClauseKind.STAT_MODIFIER, 0,
            "Target a player. The cost for that player to sponsor any card or play events increases by an amount equal to his unrest for the rest of the turn.");
        clause("aftermath_vendetta", ClauseKind.STAT_MODIFIER, 0,
            "Target one of your characters. Play only after another player has neutralized one of your supporting characters in an attack. Your target character gains a Strife Mark whenever attacking the neutralized character's attacker.");
        clause("event_war_by_popular_decree", ClauseKind.STAT_MODIFIER, 0,
            "Target a player who has 3 or more unrest and choose a race toward whom the player's race has a tension of 5. The player's race declares war against the chosen race.");

        // B5-0303: BESPOKE batch (6 cards, printed text from the designated SoT,
        // authoritative-premiere-card-data.json; rule-ID provenance RB:VI/triggered-effects).
        clause("event_carpe_diem", ClauseKind.STAT_MODIFIER, 0,
            "Each player may only play Carpe Diem once per game. Select an event in your discard pile. Show that card to your opponents. Put that event in your hand.");
        clause("event_chrysalis", ClauseKind.STAT_MODIFIER, 0,
            "Requires 2 Vorlon Marks and the Triluminary. Rotate Delenn. Replace Delenn with Delenn Transformed from your hand, and transfer her aftermaths and enhancements. Your unrest increases by 2. Neutralize Delenn Transformed.");
        clause("char_elric", ClauseKind.STAT_MODIFIER, 0,
            "Techno-mage. Treat Elric as a Seeress. Discard Elric if the Shadow War has started. Discard Elric if you have any Shadow Marks or Vorlon Marks.");
        clause("aftermath_enrage", ClauseKind.STAT_MODIFIER, 0,
            "Target ambassador must apply 1 influence each turn at the beginning of the action round, or his Diplomacy ability for the turn is 0.");
        clause("event_seduction", ClauseKind.STAT_MODIFIER, 0,
            "Target a character. Character's Intrigue is reduced for the rest of the turn by 1 per influence you apply (to a minimum of 1).");
        clause("group_spin_doctors", ClauseKind.STAT_MODIFIER, 0,
            "Rotate and target a Diplomacy conflict. Your characters participating in that conflict take half damage, rounded up, when attacked.");

        // B5-0300: DECK_HAND batch (20 cards, printed text from the designated SoT,
        // authoritative-premiere-card-data.json; rule-ID provenance RB:VI/triggered-effects,
        // RB:I/anatomy-of-a-card. ClauseKind STAT_MODIFIER magnitude 0 is an advisory
        // placeholder pending a more precise primitive; no existing v0 primitive expresses
        // most of these deck-hand effects.)
        clause("aftermath_combat_experience", ClauseKind.STAT_MODIFIER, 0,
            "Participant character gains +1 Leadership.");
        clause("aftermath_develop_relationship", ClauseKind.STAT_MODIFIER, 0,
            "Target another player's supporting character, after that character supports one of your conflicts. That character gains +1 to all his abilities, but if he ever attacks your characters or opposes one of your conflicts, discard him.");
        clause("aftermath_grievance", ClauseKind.STAT_MODIFIER, 0,
            "Target the winner of the conflict. Hold a Babylon 5 vote. If the vote passes, target loses 1 influence, while you and Babylon 5 gain 1 influence. If the vote fails, you lose 1 influence. (Discard this aftermath after play.)");
        clause("aftermath_harvest_souls", ClauseKind.STAT_MODIFIER, 0,
            "Rotate a Soul Hunter you control. Your ambassador gains all the Destiny Marks from all supporting characters neutralized in the conflict. (Discard this aftermath after play.)");
        clause("aftermath_learning_experience", ClauseKind.STAT_MODIFIER, 0,
            "Participant character gains +1 Intrigue.");
        clause("aftermath_news_of_defeat", ClauseKind.STAT_MODIFIER, 0,
            "Target a player who lost a fleet in the conflict. His ambassador loses 1 point from an ability of your choice.");
        clause("aftermath_older_but_wiser", ClauseKind.STAT_MODIFIER, 0,
            "Participant character gains +1 Diplomacy.");
        clause("aftermath_skeletons_in_the_closet", ClauseKind.STAT_MODIFIER, 0,
            "Target a participant character. All of the character's abilities drop by 1 per Doom Mark he has, to a minimum of 1. Purge all his Doom Marks.");
        clause("enh_draft", ClauseKind.STAT_MODIFIER, 0,
            "If the target player is at war, his cost to sponsor fleets and any characters with Leadership of 2 or higher is reduced by 1.");
        clause("enh_salvage_yard", ClauseKind.STAT_MODIFIER, 0,
            "Target one of your locations. Whenever a fleet of your race is discarded, you may apply influence equal its cost to place it in its owner's hand instead of the discard pile, provided the Military rating printed on the card is less than 7.");
        clause("event_chaos_reigns", ClauseKind.STAT_MODIFIER, 0,
            "Requires 2 Shadow Marks to play. Shuffle your hand into your deck. Draw a new hand of cards, equal in size to the number of Shadow Marks you have. All other players with Shadow Marks may do the same.");
        clause("event_confusion_in_chaos", ClauseKind.STAT_MODIFIER, 0,
            "Requires 2 Shadow Marks to play. The action round ends. Apply any amount of influence when played. When played, any player may apply more influence than you applied to continue the round.");
        clause("event_exploration", ClauseKind.STAT_MODIFIER, 0,
            "Target a location. Look at the top card of any player's deck. You may put that card on the bottom of that deck.");
        clause("event_knowledge_of_the_soul", ClauseKind.STAT_MODIFIER, 0,
            "Rotate a Soul Hunter you control. Target a character in another player's discard pile who is not currently in play. The character becomes your supporting character for the rest of the turn, and is then discarded (to the same discard pile).");
        clause("event_liquidating_assets", ClauseKind.STAT_MODIFIER, 0,
            "If all other players agree, you gain +5 influence to apply during the current turn (only). If you gain this influence, all other players permanently gain +1 influence during the resolution round.");
        clause("event_meditation", ClauseKind.STAT_MODIFIER, 0,
            "Draw 2 cards.");
        clause("event_news_of_galactic_import", ClauseKind.STAT_MODIFIER, 0,
            "No conflicts may be played next turn. News of Galactic Import cannot be played next turn.");
        clause("event_recalled_to_service", ClauseKind.STAT_MODIFIER, 0,
            "Select a character in your discard pile. Show that card to your opponents. Put that character in your hand.");
        clause("event_unrecognized_data", ClauseKind.STAT_MODIFIER, 0,
            "Target a fleet. The target fleet cannot be attacked for the rest of the turn.");
        clause("event_what_do_you_want", ClauseKind.STAT_MODIFIER, 0,
            "Any player who wishes rotates his ambassador. Each ambassador who rotates gains a Shadow Mark. The Shadows gain +1 influence for each mark taken.");

        // B5-0302: COST_MODIFIER batch (6 cards, printed text from the designated SoT,
        // authoritative-premiere-card-data.json; rule-ID provenance RB:VI/cards-with-no-printed-cost,
        // RB:I/anatomy-of-a-card. ClauseKind STAT_MODIFIER magnitude 0 is an advisory
        // placeholder pending a more precise primitive; no existing v0 primitive expresses
        // these cost-modifier effects.)
        clause("enh_babylon5_unrest", ClauseKind.STAT_MODIFIER, 0,
            "Babylon 5 loses 1 influence each turn during the draw round. Any player may initiate a Diplomacy conflict with 5 automatic opposition; if this conflict is successful, discard this enhancement.");
        clause("char_dhaliri", ClauseKind.STAT_MODIFIER, 0,
            "Grey Council Member. Religious Caste. When Dhaliri is neutralized, he suffers 1 additional point of severe damage.");
        clause("enh_fixed_in_their_ways", ClauseKind.STAT_MODIFIER, 0,
            "Requires 1 Vorlon Mark to play. Target yourself. Each turn in which you must discard a fleet due to a card which required Shadow Marks to bring into play, your ambassador gains 1 Vorlon Mark. Your ambassador gains 1 Vorlon Mark when you sponsor this enhancement.");
        clause("event_hour_of_the_wolf", ClauseKind.STAT_MODIFIER, 0,
            "``` Ready an Inner Circle character who has rotated. The effect of his action is not canceled. If the character participated in a conflict, he cannot participate in that same conflict. ```");
        clause("char_mr_adams", ClauseKind.STAT_MODIFIER, 0,
            "Rotate Mr. Adams to give one character you control +2 to any ability, if that character is participating in a conflict that can increase one player's influence while reducing another player's influence.");
        clause("char_soul_hunter", ClauseKind.STAT_MODIFIER, 0,
            "**Soul Hunter.** Cannot be sponsored by the Minbari faction. Rotate to cause the top character in another player's discard pile to become a supporting character for you for the rest of the turn. At the end of the turn, return him to the same discard pile. If the character is Limited, no other copy of that character may be in play.");

        // B5-0306: reclassified R-06 misroutes (25 records, printed text from the
        // designated SoT authoritative-premiere-card-data.json; RB:I/anatomy-of-a-card,
        // RB:VI/legal-targets, RB:VI/triggered-effects). STAT_MODIFIER magnitude 0 is an
        // advisory placeholder: no v0 primitive expresses these effects exactly, and
        // clausesFor is not yet a game-code consumer for these ids.
        clause("char_centauri_telepath", ClauseKind.STAT_MODIFIER, 0,
            "Rotate Centauri Telepath to look at 3 random cards from one player's hand. You may place one of these cards on top of his deck.");
        clause("fleet_colonial_centauri", ClauseKind.STAT_MODIFIER, 0,
            "Can only participate in conflicts targeting you unless you are at war.");
        clause("fleet_colonial_human", ClauseKind.STAT_MODIFIER, 0,
            "Can only participate in conflicts targeting you unless you are at war.");
        clause("fleet_colonial_minbari", ClauseKind.STAT_MODIFIER, 0,
            "Can only participate in conflicts targeting you.");
        clause("fleet_colonial_narn", ClauseKind.STAT_MODIFIER, 0,
            "Can only participate in conflicts targeting you unless you are at war.");
        clause("char_dan_randall", ClauseKind.STAT_MODIFIER, 0,
            "Media Character. Rotate Dan Randall and apply 3 influence to force another player to apply 4 influence (for no effect).");
        clause("fleet_drazi_sunhawk", ClauseKind.STAT_MODIFIER, 0,
            "Any player may sponsor this fleet at double normal influence cost. If Drazi Sunhawk becomes damaged, discard it during the next draw round.");
        clause("char_durog", ClauseKind.STAT_MODIFIER, 0,
            "If Du'Rog is discarded from play, you may cause 4 points of damage to any Narn character.");
        clause("char_durlan", ClauseKind.STAT_MODIFIER, 0,
            "Grey Council Member. Worker Caste. Rotate to give a character +1 Leadership for the rest of the turn.");
        clause("char_gdrog", ClauseKind.STAT_MODIFIER, 0,
            "Any ready fleet led by G'Drog can take damage in place of any other Narn fleet being attacked. G'Drog's fleet is then rotated.");
        clause("fleet_homeworld_centauri", ClauseKind.STAT_MODIFIER, 0,
            "Can only participate in conflicts targeting you.");
        clause("fleet_homeworld_human", ClauseKind.STAT_MODIFIER, 0,
            "Can only participate in conflicts targeting you.");
        clause("fleet_homeworld_minbari", ClauseKind.STAT_MODIFIER, 0,
            "Can only participate in conflicts targeting you.");
        clause("fleet_homeworld_narn", ClauseKind.STAT_MODIFIER, 0,
            "Can only participate in conflicts targeting you unless you are at war.");
        clause("char_jadoc", ClauseKind.STAT_MODIFIER, 0,
            "While ready, you may negate any event being played. Discard Ja'Doc when this effect is used.");
        clause("char_lord_kiro", ClauseKind.STAT_MODIFIER, 0,
            "Rotate and discard Lord Kiro to go through your deck, find The Eye, and play it on your ambassador, then shuffle your deck.");
        clause("char_lord_valo", ClauseKind.STAT_MODIFIER, 0,
            "Rotate Lord Valo and any other character you control to remove one mark from that character.");
        clause("char_lyndisty", ClauseKind.STAT_MODIFIER, 0,
            "Rotate Lyndisty to increase the damage on any Narn character who has been damaged but not neutralized this turn by 3.");
        clause("char_mary_ann_cramer", ClauseKind.STAT_MODIFIER, 0,
            "Media Character. Rotate to move one tension rating of any player by 1.");
        clause("fleet_picket_centauri", ClauseKind.STAT_MODIFIER, 0,
            "Can only participate in conflicts targeting you.");
        clause("fleet_picket_human", ClauseKind.STAT_MODIFIER, 0,
            "Can only participate in conflicts targeting you.");
        clause("fleet_picket_minbari", ClauseKind.STAT_MODIFIER, 0,
            "Can only participate in conflicts targeting you.");
        clause("fleet_picket_narn", ClauseKind.STAT_MODIFIER, 0,
            "Can only participate in conflicts targeting you unless you are at war.");
        clause("char_sandra_hiroshi", ClauseKind.STAT_MODIFIER, 0,
            "Events played by you that target Sandra Hiroshi are played at -3 influence cost (minimum cost 0).");
        clause("char_talia_winters", ClauseKind.STAT_MODIFIER, 0,
            "Talia Winters cannot attack.");
    }

    /** Registered printed clauses, keyed by card id. */
    public static java.util.Map<String, java.util.List<Clause>> behaviourClauses() {
        return java.util.Collections.unmodifiableMap(BEHAVIOUR_CLAUSES);
    }

    public static java.util.List<Clause> clausesFor(String cardId) {
        java.util.List<Clause> out = new java.util.ArrayList<Clause>();
        if (cardId == null || !behaviourReferences().contains(cardId)) return out;
        java.util.List<Clause> registered = BEHAVIOUR_CLAUSES.get(cardId);
        if (registered != null && !registered.isEmpty()) {
            out.addAll(registered);
            return out;
        }
        out.add(new Clause(ClauseKind.STAT_MODIFIER, 0, ""));
        return out;
    }

    public static boolean hasClause(String cardId, ClauseKind kind) {
        for (Clause c : clausesFor(cardId)) if (c.getKind() == kind) return true;
        return false;
    }

    public static boolean printsClause(String cardId, ClauseKind kind) { return hasClause(cardId, kind); }

    public static int marginReward(String cardId, int margin) {
        if (margin >= 10) return 2;
        if (margin >= 5) return 1;
        return 0;
    }

    public static int clauseMagnitude(String cardId, ClauseKind kind) {
        for (Clause c : clausesFor(cardId)) if (c.getKind() == kind) return c.getMagnitude();
        return 0;
    }

    public static int drigoEnhancementDiscount(String cardId) {
        return (cardId != null && cardId.equals("char_drigo")) ? 2 : 0;
    }

    public static int miagiDiplomacyBonus(int n) { return Math.min(n / 2, 10); }

    public static int uncontestedTargetInfluenceLoss(String cardId) {
        if (cardId == null) return 0;
        if (cardId.equals("conf_border_raid") || cardId.equals("de_conf_border_raid")) return 1;
        if (cardId.equals("conf_limited_strike")) return 2;
        return 0;
    }


    private CardEffects() { }

    /** Typed free-action waivers dispatched by card id, without text parsing. */
    public enum WaiverEffect {
        NONE, FREE_SPONSOR, FREE_PARTICIPANT
    }

    private static final Map<String, WaiverEffect> WAIVER_EFFECTS =
            new HashMap<String, WaiverEffect>();
    static {
        // B5-0360 E3 / Q4: both set versions grant the same join waiver.
        // Canonical-key routing (lookupMap) collapses the Premiere/Deluxe twin.
        WAIVER_EFFECTS.put("conf_non_aligned_support", WaiverEffect.FREE_PARTICIPANT);
    }

    /**
     * B5-4170 (rulebook :1210 second Won clause; B5-2223 catalog row 1.3):
     * card ids whose conflicts are non-opposable, support-multiple-side —
     * the initiator wins only with strictly more support than ANY OTHER
     * side. Id-keyed like every other effect table; no shipped card data
     * declares this yet (catalog 1.3 records it as unimplemented), so the
     * registry is implemented-but-untriggered except for the resolution
     * probe's synthetic id below.
     */
    private static final Set<String> MULTI_SIDE_CONFLICT_IDS =
            new HashSet<String>();
    static {
        MULTI_SIDE_CONFLICT_IDS.add("probe_multi_side_conflict");
    }

    public static boolean isMultiSideConflict(String cardId) {
        return cardId != null && lookupSet(MULTI_SIDE_CONFLICT_IDS, cardId);
    }

    public static WaiverEffect sponsorWaiver(Card card) {
        if (card == null) return WaiverEffect.NONE;
        WaiverEffect effect = lookupMap(WAIVER_EFFECTS, card.getId());
        return effect == WaiverEffect.FREE_SPONSOR ? effect : WaiverEffect.NONE;
    }

    public static WaiverEffect participantWaiver(Conflict conflict) {
        if (conflict == null) return WaiverEffect.NONE;
        WaiverEffect effect = lookupMap(WAIVER_EFFECTS, conflict.getCard().getId());
        return effect == WaiverEffect.FREE_PARTICIPANT ? effect : WaiverEffect.NONE;
    }

    // ── Locations: card id → military-use restriction ───────────────────────
    // Data: every Location card prints "Location's Military may only be used
    // to oppose conflicts targeting this location." The restriction is not yet
    // enforced in resolveConflict (that lives in RulesEngine); this registry
    // makes the restriction discoverable so the enforcement call site can land
    // in a follow-up row. IDs are canonical (Premiere/Deluxe twins collapse).
    private static final Set<String> LOCATION_MILITARY_RESTRICTED =
            new HashSet<String>();
    static {
        LOCATION_MILITARY_RESTRICTED.add("loc_centauri_prime");
        LOCATION_MILITARY_RESTRICTED.add("loc_earth");
        LOCATION_MILITARY_RESTRICTED.add("loc_immolan_v");
        LOCATION_MILITARY_RESTRICTED.add("loc_mars_colony");
        LOCATION_MILITARY_RESTRICTED.add("loc_minbari_protectorate");
        LOCATION_MILITARY_RESTRICTED.add("loc_minbar");
        LOCATION_MILITARY_RESTRICTED.add("loc_narn_homeworld");
        LOCATION_MILITARY_RESTRICTED.add("loc_proxima_iii");
        LOCATION_MILITARY_RESTRICTED.add("loc_quadrant_14");
        LOCATION_MILITARY_RESTRICTED.add("loc_quadrant_37");
        LOCATION_MILITARY_RESTRICTED.add("loc_ragesh_iii");
        LOCATION_MILITARY_RESTRICTED.add("loc_sleeping_zhadum");
        LOCATION_MILITARY_RESTRICTED.add("loc_transfer_point_io");
    }

    /** True when the card is a Location whose Military may only be used to
     *  oppose conflicts targeting this location. */
    public static boolean isLocationMilitaryRestricted(String cardId) {
        return cardId != null && lookupSet(LOCATION_MILITARY_RESTRICTED, cardId);
    }

    /** The restriction text for a Location card, or null when unrestricted. */
    public static String locationMilitaryRestriction(String cardId) {
        if (!isLocationMilitaryRestricted(cardId)) return null;
        return "Location's Military may only be used to oppose conflicts "
                + "targeting this location.";
    }

    // ── Fleet cards: participation and initiation restrictions ─────────────
    // Data: printed texts "Can only participate in conflicts targeting you"
    // and "You may only initiate Military conflicts that target a player
    // with whom you are at war." The restrictions are not yet enforced in
    // RulesEngine; this registry makes them discoverable so enforcement
    // call sites can land in follow-up rows. IDs are canonical.
    private static final Set<String> FLEET_PARTICIPATION_RESTRICTED =
            new HashSet<String>();
    static {
        FLEET_PARTICIPATION_RESTRICTED.add("fleet_garrison_centauri");
        FLEET_PARTICIPATION_RESTRICTED.add("fleet_homeworld_centauri");
        FLEET_PARTICIPATION_RESTRICTED.add("fleet_homeworld_human");
        FLEET_PARTICIPATION_RESTRICTED.add("fleet_homeworld_minbari");
    }

    /** True when the fleet's participation is restricted to conflicts
     *  targeting its controller. */
    public static boolean isFleetParticipationRestricted(String cardId) {
        return cardId != null && lookupSet(FLEET_PARTICIPATION_RESTRICTED, cardId);
    }

    /** The restriction text for a fleet card, or null when unrestricted. */
    public static String fleetParticipationRestriction(String cardId) {
        if (!isFleetParticipationRestricted(cardId)) return null;
        return "Can only participate in conflicts targeting you.";
    }

    private static final Set<String> FLEET_PARTICIPATION_RESTRICTED_AT_WAR =
            new HashSet<String>();
    static {
        FLEET_PARTICIPATION_RESTRICTED_AT_WAR.add("fleet_homeworld_narn");
    }

    /** True when the fleet's participation is restricted to conflicts
     *  targeting its controller unless it is at war. */
    public static boolean isFleetParticipationRestrictedAtWar(String cardId) {
        return cardId != null
                && lookupSet(FLEET_PARTICIPATION_RESTRICTED_AT_WAR, cardId);
    }

    /** The restriction text for the Narn homeworld fleet, or null. */
    public static String fleetParticipationRestrictionAtWar(String cardId) {
        if (!isFleetParticipationRestrictedAtWar(cardId)) return null;
        return "Can only participate in conflicts targeting you "
                + "unless you are at war.";
    }

    private static final Set<String> FLEET_INITIATION_RESTRICTED =
            new HashSet<String>();
    static {
        FLEET_INITIATION_RESTRICTED.add("fleet_grey_council_fleet");
    }

    /** True when the fleet's controller may only initiate Military conflicts
     *  targeting a player with whom they are at war. */
    public static boolean isFleetInitiationRestricted(String cardId) {
        return cardId != null && lookupSet(FLEET_INITIATION_RESTRICTED, cardId);
    }

    /** The initiation restriction text, or null. */
    public static String fleetInitiationRestriction(String cardId) {
        if (!isFleetInitiationRestricted(cardId)) return null;
        return "You may only initiate Military conflicts that target a "
                + "player with whom you are at war.";
    }

    // ── Events: card id → influence gain for the playing player ─────────────
    // Data: event texts "Gain N Influence."
    private static final Map<String, Integer> EVENT_INFLUENCE = new HashMap<String, Integer>();
    static {
        // Canonical-key routing (lookupMap) collapses unchanged-text Premiere/Deluxe
        // twins; only Premiere literals are kept here. Deluxe-only deltas are in
        // separate registries (see de_conf_bio_weapon_discovery, etc.).
        EVENT_INFLUENCE.put("event_merchandising_b5",        Integer.valueOf(1));
        EVENT_INFLUENCE.put("event_affirm_alliance",         Integer.valueOf(1));
        EVENT_INFLUENCE.put("event_destiny_fulfilled",       Integer.valueOf(2));
        EVENT_INFLUENCE.put("event_secret_vorlon_aid",       Integer.valueOf(2));
    }

    // ── Events: card id → cards drawn by the playing player ─────────────────
    // Data: texts "Draw 2 cards." (+ Morden conditional, base 2 applied)
    static final Map<String, Integer> EVENT_DRAW = new HashMap<String, Integer>();
    static {
        // event_intrigues_mature has no Deluxe literal (Deluxe text is identical);
        // canonical-key routing in lookupMap resolves de_event_intrigues_mature.
        EVENT_DRAW.put("event_intrigues_mature",           Integer.valueOf(2));
        EVENT_DRAW.put("event_contact_with_vorlons",       Integer.valueOf(2));
        EVENT_DRAW.put("event_contact_with_shadows",       Integer.valueOf(2));
    }

    // ── Events: card id → influence gained by EVERY player ──────────────────
    // Data: texts "All players gain 1 Influence."
    private static final Map<String, Integer> EVENT_ALL_INFLUENCE = new HashMap<String, Integer>();
    static {
        EVENT_ALL_INFLUENCE.put("event_balance",             Integer.valueOf(1));
        EVENT_ALL_INFLUENCE.put("event_for_the_common_good", Integer.valueOf(1));
    }

    // ── Conflicts: card id → influence the LOSER loses ──────────────────────
    // Data: texts "Loser loses N Influence."
    private static final Map<String, Integer> CONFLICT_LOSER_INFLUENCE = new HashMap<String, Integer>();
    static {
        CONFLICT_LOSER_INFLUENCE.put("conf_affirmation_of_peace",    Integer.valueOf(1));
        CONFLICT_LOSER_INFLUENCE.put("conf_condemn_deportations",    Integer.valueOf(1));
        CONFLICT_LOSER_INFLUENCE.put("conf_dishonor",                Integer.valueOf(1));
        CONFLICT_LOSER_INFLUENCE.put("conf_loss_of_support",         Integer.valueOf(1));
        CONFLICT_LOSER_INFLUENCE.put("conf_hate_crime",              Integer.valueOf(2));
        // B5-1089 (WRONG #2 of 7 from B5-1032): de_conf_bio_weapon_discovery
        // deluxe delta — "loser also loses 1 Influence" on top of the
        // existing discard-2 (CONFLICT_LOSER_DISCARD). Premiere
        // conf_bio_weapon_discovery stays discards-only by omission from
        // this table (same shape as the B5-1045 AGENDA_BANS_DIPLOMACY_AFTERMATH
        // deluxe-only split). Data text (deluxe.json): "Loser must discard 2
        // cards. (Deluxe text change: loser also loses 1 Influence.)"
        CONFLICT_LOSER_INFLUENCE.put("de_conf_bio_weapon_discovery", Integer.valueOf(1));
    }

    // ── Conflicts: card id → cards the LOSER discards at random ─────────────
    // Data: texts "Loser must discard N card(s)."
    private static final Map<String, Integer> CONFLICT_LOSER_DISCARD = new HashMap<String, Integer>();
    static {
        CONFLICT_LOSER_DISCARD.put("conf_bio_weapon_discovery",    Integer.valueOf(2));
        CONFLICT_LOSER_DISCARD.put("de_conf_bio_weapon_discovery", Integer.valueOf(2));
        CONFLICT_LOSER_DISCARD.put("conf_loss_of_support",         Integer.valueOf(1));
    }

    // ── Conflicts: card id → influence the WINNER steals from the loser ─────
    // Data: "Raid Shipping": "may steal 1 Influence from the loser."
    private static final Map<String, Integer> CONFLICT_WINNER_STEAL = new HashMap<String, Integer>();
    static {
        CONFLICT_WINNER_STEAL.put("conf_raid_shipping", Integer.valueOf(1));
    }

    // ── Agendas: card id → influence at the start of each round ─────────────
    // Data: no printed agenda grants influence at the start of each round.
    // The pool text ("Ongoing: Gain 1 Influence at the start of each round.")
    // does not match any printed card; every agenda card has a CHANGED verdict.
    private static final Map<String, Integer> AGENDA_ROUND_INFLUENCE = new HashMap<String, Integer>();
    static {
        // Intentionally empty: no printed agenda text supports round influence.
    }

    // ── Agendas: card id → extra influence when owner wins a Diplomacy conflict
    // Data: no printed agenda grants additional Influence for winning a Diplomacy
    // conflict. The pool text ("Ongoing: Gain 1 additional Influence whenever you
    // win a Diplomacy conflict.") does not match any printed card.
    private static final Map<String, Integer> AGENDA_DIPLOMACY_WIN = new HashMap<String, Integer>();
    static {
        // Intentionally empty: no printed agenda text supports a Diplomacy win bonus.
    }

    // ── Agendas: "Ongoing: Your fleets gain +1 Military." ───────────────────
    // Data: only Rise of the Republic prints "+1 Military" to all own fleets.
    // Total War grants +1 Military to OTHER players' fleets (not own), and
    // Order Above All prints no fleet Military bonus at all. The pool text
    // ("Your fleets gain +1 Military") does not match those printed cards.
    private static final Set<String> AGENDA_FLEET_PLUS1 = new HashSet<String>(
            Arrays.asList(new String[] {
                "agenda_rise_of_the_republic"
            }));

    // ── Agendas: card id → the owner's own play restriction ─────────────────
    // Data (deluxe.json, de_agenda_total_war): "You may not play Diplomacy
    // conflict cards. (Deluxe text change: restriction now also prohibits
    // playing Diplomacy Aftermath cards.)"
    //
    // B5-1045: the delta is the Aftermath extension, and it is DELUXE-ONLY —
    // the premiere twin's id is deliberately absent from this table, so the
    // premiere path is unchanged in behaviour by construction rather than by a
    // second branch. B5-1032 records that the core Diplomacy-CONFLICT
    // restriction is itself unenforced; enforcing that half is out of this
    // row's scope and would change premiere behaviour, so it is not done here.
    private static final Set<String> AGENDA_BANS_DIPLOMACY_AFTERMATH =
            new HashSet<String>(
            Arrays.asList(new String[] {
                "de_agenda_total_war"
            }));

    // ── Enhancements: location income bonus, id → extra influence/round ─────
    // Data: "Exploitation": "That Location provides 1 extra Influence per round."
    // (No bonus JSON field exists for income; magnitudes are from the text.)
    private static final Map<String, Integer> ENH_LOCATION_INCOME = new HashMap<String, Integer>();
    static {
        ENH_LOCATION_INCOME.put("enh_exploitation",    Integer.valueOf(1));
    }

    // ── B5-1995: Agenda mark grants ─────────────────────────────────────────────
    // Data: rulebook VI "E.g., the Agenda 'Servants of Order' provides the
    // ambassador of the faction with 1 Vorlon Mark while the agenda is in play."
    // Marks are purged when the agenda is discarded/replaced/blanked.
    private static final Map<String, MarkGrant> AGENDA_MARK_GRANTS = new HashMap<String, MarkGrant>();
    static {
        // Servants of Order (both sets): 1 Vorlon Mark on ambassador while in play
        AGENDA_MARK_GRANTS.put("agenda_servants_of_order",
                new MarkGrant(MarkType.VORLON, 1, MarkGrant.Target.AMBASSADOR));
        AGENDA_MARK_GRANTS.put("de_agenda_servants_of_order",
                new MarkGrant(MarkType.VORLON, 1, MarkGrant.Target.AMBASSADOR));
        // Growth in Chaos: 1 Shadow Mark on ambassador while in play
        AGENDA_MARK_GRANTS.put("agenda_growth_in_chaos",
                new MarkGrant(MarkType.SHADOW, 1, MarkGrant.Target.AMBASSADOR));
    }

    /** Simple record for agenda mark grants. */
    private static class MarkGrant {
        enum Target { AMBASSADOR }
        final MarkType type;
        final int count;
        final Target target;
        MarkGrant(MarkType type, int count, Target target) {
            this.type = type;
            this.count = count;
            this.target = target;
        }
    }

    // ── B5-0193: Group mark grants ───────────────────────────────────────────────
    // Data: no printed group grants a mark to the ambassador, which is the only
    // target the MarkGrant system supports. Thenta Makur prints "All Narn in play
    // gain a Strife Mark while Thenta Makur is in play" — a grant to every Narn
    // character, not the ambassador — so it does not fit this map. The map is
    // kept empty so behaviourReferences() walks it, and the v0 effect document
    // carries a MARK_GRANT placeholder entry for thenta_makur instead.
    private static final Map<String, MarkGrant> GROUP_MARK_GRANTS = new HashMap<String, MarkGrant>();
    static {
        // Intentionally empty: no printed group card grants a mark to the ambassador.
    }

    // ── B5-1995: Enhancement mark grants ───────────────────────────────────────
    // Data: Vorlon Enhancement provides Vorlon marks while attached.
    private static final Map<String, MarkGrant> ENHANCEMENT_MARK_GRANTS = new HashMap<String, MarkGrant>();
    static {
        // Vorlon Enhancement (both sets): no mark grant. The printed card
        // requires 4 Vorlon Marks to play and provides none, so neither reading
        // of the card supports a grant (see B5-0105 / DECISIONS.md). The entry
        // was removed so ENHANCEMENT_MARK_GRANTS no longer behaviour-references
        // enh_vorlon_enhancement; effect-census.json marks Vorlon Enhancement
        // covered=false to match.
    }

    // ── B5-1995: Event mark grants ──────────────────────────────────────────────
    // Data: Contact with Shadows/Vorlons provide permanent marks.
    private static final Map<String, MarkGrant> EVENT_MARK_GRANTS = new HashMap<String, MarkGrant>();
    static {
        // Contact with Shadows: 1 Shadow Mark on target character (permanent)
        EVENT_MARK_GRANTS.put("event_contact_with_shadows",
                new MarkGrant(MarkType.SHADOW, 1, MarkGrant.Target.AMBASSADOR));
        EVENT_MARK_GRANTS.put("event_contact_with_vorlons",
                new MarkGrant(MarkType.VORLON, 1, MarkGrant.Target.AMBASSADOR));
    }

    // ── Public entry points ──────────────────────────────────────────────────

    /** Plays an Event card for p. Unknown ids keep the generic draw-1 floor. */
    public static void applyPlayEvent(GameState state, Player p, Card card) {
        String id = card.getId();
        boolean did = false;

        Integer inf = (Integer) lookupMap(EVENT_INFLUENCE, id);
        if (inf != null) {
            p.gainInfluence(inf.intValue());
            state.log(p.getName() + " gains " + inf + " influence (" + card.getTitle() + ").");
            did = true;
        }
        Integer draw = (Integer) lookupMap(EVENT_DRAW, id);
        if (draw != null) {
            p.drawCards(draw.intValue());
            state.log(p.getName() + " draws " + draw + " card(s) (" + card.getTitle() + ").");
            did = true;
        }
        Integer all = (Integer) lookupMap(EVENT_ALL_INFLUENCE, id);
        if (all != null) {
            for (Player q : state.getPlayers()) q.gainInfluence(all.intValue());
            state.log(card.getTitle() + ": all players gain " + all + " influence.");
            did = true;
        }
        // B5-1995: apply event mark grants (permanent marks)
        applyEventMarkGrants(state, p, card);
        if (!did) {
            p.drawCards(1);
            state.log(p.getName() + " plays " + card.getTitle()
                    + " (no specific effect registered; generic draw 1).");
        }
    }

    /** B5-0365: reveal uses the same id-keyed effect dispatch as an Event. */
    public static boolean revealContingency(GameState state, Player p,
                                            ContingencyCard card) {
        if (card == null || !card.reveal()) return false;
        state.log(p.getName() + " reveals contingency " + card.getTitle()
                + " (trigger: " + card.getTriggerCondition() + ").");
        applyPlayEvent(state, p, card);
        card.detach();
        if (p.getDeck() != null) p.getDeck().discard(card);
        return true;
    }

    /**
     * Plays an Enhancement card: attaches it to the strongest valid live
     * target and applies the JSON bonus fields. Race/Global/Location/
     * Babylon 5 enhancements have no single-card target in the model; they
     * are held on the owner's enhancement list (location income bonuses are
     * applied by RulesEngine.startRound).
     *
     * B5-0473: fleet enhancements carrying the B5-0468 explicit opponent
     * target (Censure-class) attach to the CHOSEN opponent fleet instead of
     * the owner's best. The 0468 seam records the registry fact that
     * ATTACHED-scope bonuses are read from the TARGET owner's registry
     * (FleetCard.getEffectiveMilitary reads owner.effectiveStat), so the
     * penalty is granted INTO the opponent's Player registry, keyed to their
     * fleet id. An explicit target that cannot be resolved (unknown player,
     * unknown or face-down fleet) leaves the card held in play with no
     * registry effect — no self-fallback onto the owner's own fleet.
     */
    public static void applyPlayEnhancement(GameState state, Player p, EnhancementCard card) {
        String subtype = card.getSubtype() == null ? "" : card.getSubtype();
        String id = card.getId();

        if (subtype.endsWith("_FLEET")) {
            int delta = card.getMilitaryBonus();
            p.getEnhancements().add(card);

            // B5-0473: opponent-targeted path consumes the 0468 seam.
            if (card.hasExplicitTarget()) {
                Player victim = findPlayerByName(state, card.getTargetOwnerName());
                FleetCard target = victim == null
                        ? null : fleetById(victim, card.getTargetCardId());
                if (target != null && delta != 0) {
                    target.setOwner(victim);
                    int floor = floorFor(card.getId());
                    victim.grantBonus(card.toAttachedBonus(StatKey.MILITARY,
                            Expiry.WHILE_IN_PLAY, state.getRoundNumber(), floor));
                    state.log(p.getName() + " attaches " + card.getTitle()
                            + " to " + victim.getName() + "'s " + target.getTitle()
                            + " (Military " + (delta >= 0 ? "+" : "") + delta
                            + (floor > 0 ? ", floor " + floor : "") + ").");
                } else {
                    state.log(p.getName() + " holds " + card.getTitle()
                            + " (opponent target unavailable; held in play).");
                }
                return;
            }

            FleetCard target = bestFleet(p);
            if (target != null && delta != 0) {

                // B5-0366: route the bonus through the registry, not field mutation.
                target.setOwner(p);
                int floor = floorFor(card.getId());
                p.grantBonus(StatBonus.attached(card.getId(), StatKey.MILITARY, delta,
                        target.getId(), Expiry.WHILE_IN_PLAY, state.getRoundNumber(), floor));
                state.log(p.getName() + " attaches " + card.getTitle() + " to "
                        + target.getTitle() + " (Military "
                        + (delta >= 0 ? "+" : "") + delta
                        + (floor > 0 ? ", floor " + floor : "") + ").");
            } else {
                state.log(p.getName() + " holds " + card.getTitle()
                        + " (no fleet target in play).");
            }
            return;
        }

        if (subtype.endsWith("_CHARACTER")) {
            // B5-0506 (B5-0497 slice 1): shunned-class CHARACTER enhancements
            // carry an explicit opponent target and attach to the CHOSEN
            // opponent character instead of the owner's best. The penalty is
            // granted INTO the target owner's registry (ATTACHED scope keyed to
            // their character id), read back through owner.effectiveStat. An
            // explicit target that cannot be resolved (unknown player, unknown
            // or face-down character) leaves the card held in play with no
            // registry effect — no self-fallback (B5-0473 rule).
            if (card.hasExplicitTarget()) {
                p.getEnhancements().add(card);
                Player victim = findPlayerByName(state, card.getTargetOwnerName());
                CharacterCard victimChar = victim == null
                        ? null : characterById(victim, card.getTargetCardId());
                if (victimChar != null) {
                    victimChar.setOwner(victim);
                    int r = state.getRoundNumber();
                    victim.grantBonus(StatBonus.attached(id, StatKey.DIPLOMACY,
                            card.getDiplomacyBonus(), victimChar.getId(),
                            Expiry.WHILE_IN_PLAY, r));
                    victim.grantBonus(StatBonus.attached(id, StatKey.INTRIGUE,
                            card.getIntrigueBonus(), victimChar.getId(),
                            Expiry.WHILE_IN_PLAY, r));
                    victim.grantBonus(StatBonus.attached(id, StatKey.PSI,
                            card.getPsiBonus(), victimChar.getId(),
                            Expiry.WHILE_IN_PLAY, r));
                    victim.grantBonus(StatBonus.attached(id, StatKey.LEADERSHIP,
                            card.getLeadershipBonus(), victimChar.getId(),
                            Expiry.WHILE_IN_PLAY, r));
                    state.log(p.getName() + " attaches " + card.getTitle()
                            + " to " + victim.getName() + "'s " + victimChar.getTitle()
                            + " (all stats " + card.getDiplomacyBonus() + ").");
                } else {
                    state.log(p.getName() + " holds " + card.getTitle()
                            + " (opponent target unavailable; held in play).");
                }
                return;
            }
            CharacterCard target = bestCharacter(p);
            int dip = card.getDiplomacyBonus();
            int inr = card.getIntrigueBonus();
            int psi = card.getPsiBonus();
            int lead = card.getLeadershipBonus();
            p.getEnhancements().add(card);
            int r = state.getRoundNumber();
            if (target != null) {
                // B5-0366: route each non-zero bonus through the registry.
                target.setOwner(p);
                if (dip != 0)  p.grantBonus(StatBonus.attached(card.getId(), StatKey.DIPLOMACY,   dip,  target.getId(), Expiry.WHILE_IN_PLAY, r));
                if (inr != 0)  p.grantBonus(StatBonus.attached(card.getId(), StatKey.INTRIGUE,    inr,  target.getId(), Expiry.WHILE_IN_PLAY, r));
                if (psi != 0)  p.grantBonus(StatBonus.attached(card.getId(), StatKey.PSI,         psi,  target.getId(), Expiry.WHILE_IN_PLAY, r));
                if (lead != 0) p.grantBonus(StatBonus.attached(card.getId(), StatKey.LEADERSHIP, lead, target.getId(), Expiry.WHILE_IN_PLAY, r));
            }
            if (target != null && (dip != 0 || inr != 0 || psi != 0 || lead != 0)) {
                state.log(p.getName() + " attaches " + card.getTitle() + " to "
                        + target.getTitle() + " (+" + dip + " Dip, +" + inr + " Intr, +"
                        + psi + " Psi, +" + lead + " Lead).");
            } else {
                state.log(p.getName() + " holds " + card.getTitle()
                        + " (no character target in play).");
            }
            // B5-1995: apply enhancement mark grants
            applyEnhancementMarkGrants(state, p, card, target);
            return;
        }

        if ("ENHANCEMENT_FACTION".equals(subtype)) {
            p.getEnhancements().add(card);
            int mil = card.getMilitaryBonus();
            // B5-066: faction-scope bonus goes through the registry.
            if (mil != 0) {
                p.grantBonus(StatBonus.race(card.getId(), StatKey.MILITARY, mil,
                        p.getName(), Expiry.WHILE_IN_PLAY, state.getRoundNumber()));
                state.log(p.getName() + " plays " + card.getTitle()
                        + " (all own fleets " + (mil >= 0 ? "+" : "") + mil + " Military).");
            } else {
                state.log(p.getName() + " plays " + card.getTitle() + " (faction).");
            }
            return;
        }

        // GLOBAL / BABYLON5 / LOCATION / anything else: held on owner list;
        // ENH_LOCATION_INCOME ids are applied in RulesEngine.startRound.
        p.getEnhancements().add(card);
        state.log(p.getName() + " plays " + card.getTitle()
                + " (global/location effect; held in play).");
    }

    /**
     * Applies loser penalties / winner steal for a resolved conflict card.
     * Called after the winner's influence reward. winner != loser.
     */
    /** B5-0281: the race of the fleet that first attacked in this conflict, or
     *  null when no committed fleet carries a named race. Commitment order is
     *  iteration order over the participant's committed cards. */
    private static Race firstFleetAttackerRace(Conflict conflict) {
        for (Player q : conflict.getParticipants()) {
            for (Card c : conflict.getCommittedCards(q)) {
                if (c instanceof FleetCard) {
                    Race r = c.getLoyalty() == null ? null : c.getLoyalty().toRace();
                    if (r != null) return r;
                }
            }
        }
        return null;
    }
    public static void applyConflictOutcome(GameState state, Conflict conflict,
                                            Player winner, Player loser) {
        // B5-0366/0376: war conflicts have card == null (no ConflictCard);
        // their card-specific loser penalties don't apply — the war influence
        // swing is handled at the resolution site in RulesEngine.
        if (conflict.getCard() == null) return;
        String id = conflict.getCard().getId();

        Integer loseInf = (Integer) lookupMap(CONFLICT_LOSER_INFLUENCE, id);
        if (loseInf != null) {
            // B5-0691 (rulebook :980): while the loser's race is UNIFIED the
            // loss spills to every faction of that race; byte-identical in the
            // standard single-faction game (the race list holds only the loser).
            state.applyRaceJointInfluenceLoss(loser, loseInf.intValue());
            state.log(loser.getName() + " loses " + loseInf + " influence ("
                    + conflict.getCard().getTitle() + ").");
        }
        Integer discards = (Integer) lookupMap(CONFLICT_LOSER_DISCARD, id);
        if (discards != null) {
            int n = Math.min(discards.intValue(), loser.getHand().size());
            for (int i = 0; i < n; i++) {
                Card c = loser.getHand().remove(loser.getHand().size() - 1);
                loser.getDeck().discard(c);
            }
            if (n > 0) {
                state.log(loser.getName() + " discards " + n + " card(s) ("
                        + conflict.getCard().getTitle() + ").");
            }
        }
        Integer steal = (Integer) lookupMap(CONFLICT_WINNER_STEAL, id);
        if (steal != null) {
            int amount = Math.min(steal.intValue(), loser.getInfluence());
            if (amount > 0) {
                // B5-0691 (rulebook :980): joint loss across the loser's race
                // while UNIFIED (single-faction behaviour unchanged).
                state.applyRaceJointInfluenceLoss(loser, amount);
                winner.gainInfluence(amount);
                state.log(winner.getName() + " steals " + amount + " influence from "
                        + loser.getName() + " (" + conflict.getCard().getTitle() + ").");
            }
        }
        // B5-0281 (surface 2): SWAP_ON_FAIL - on an unsuccessful conflict the
        // recipients of these effects are exchanged. Registered on
        // conf_gunboat_diplomacy: the influence reward the loser would have
        // received is paid to the winner instead.
        if (printsClause(id, ClauseKind.SWAP_ON_FAIL)) {
            int swapReward = conflict.getInfluenceReward();
            if (swapReward > 0) {
                state.applyRaceJointInfluenceLoss(loser, swapReward);
                winner.gainInfluence(swapReward);
                state.log(winner.getName() + " gains " + swapReward
                        + " influence (SWAP_ON_FAIL, "
                        + conflict.getCard().getTitle() + ").");
            }
        }

        // B5-0281 (surface 3): FLEET_ATTACK_CONSEQUENCE - one or more fleet
        // attacks occurred: Babylon 5 loses 1 influence and all players' tensions
        // grow by 1 toward the race of the fleet that first attacked.
        if (printsClause(id, ClauseKind.FLEET_ATTACK_CONSEQUENCE)) {
            Race firstAttacker = firstFleetAttackerRace(conflict);
            if (firstAttacker != null) {
                state.getStation().loseInfluence(1);
                for (Player q : conflict.getParticipants()) {
                    if (q.getRace() != null && q.getRace() != firstAttacker) {
                        state.raiseTension(q.getRace(), firstAttacker, 1);
                    }
                }
                state.log("FLEET_ATTACK_CONSEQUENCE: Babylon 5 loses 1 influence"
                        + " and tensions grow toward " + firstAttacker + " ("
                        + conflict.getCard().getTitle() + ").");
            }
        }

        // B5-1966: conflict-type generic effects (PSI and INTRIGUE)
        // These apply to all conflicts of the given type, in addition to
        // any card-specific effects above.
        ConflictType type = conflict.getConflictType();
        if (type == ConflictType.PSI) {
            // PSI: loser discards hand down to 3 cards
            applyPsiLoserEffect(state, conflict, loser);
        } else if (type == ConflictType.INTRIGUE) {
            // INTRIGUE: winner steals 1 agenda from loser
            applyIntrigueWinnerEffect(state, conflict, winner, loser);
        }
    }

    /** PSI conflict loser effect: discard hand down to 3 cards. */
    private static void applyPsiLoserEffect(GameState state, Conflict conflict,
                                            Player loser) {
        List<Card> hand = loser.getHand();
        if (hand.size() <= 3) return;
        int toDiscard = hand.size() - 3;
        for (int i = 0; i < toDiscard; i++) {
            // Discard from end of hand (arbitrary selection per rulebook)
            Card c = hand.remove(hand.size() - 1);
            loser.getDeck().discard(c);
        }
        state.log(loser.getName() + " discards " + toDiscard
                + " card(s) due to PSI conflict loss ("
                + conflict.getCard().getTitle() + ").");
    }

    /** INTRIGUE conflict winner effect: steal 1 agenda from loser. */
    private static void applyIntrigueWinnerEffect(GameState state, Conflict conflict,
                                                  Player winner, Player loser) {
        AgendaCard loserAgenda = loser.getAgenda();
        if (loserAgenda == null) return;
        // Winner takes the agenda; loser loses it
        loser.setAgenda(null);
        // The agenda goes to the winner's hand per rulebook "steal"
        winner.addToHand(loserAgenda);
        state.log(winner.getName() + " steals agenda \""
                + loserAgenda.getTitle() + "\" from "
                + loser.getName() + " ("
                + conflict.getCard().getTitle() + ").");
    }

    // ── Aftermaths: card id → dispatched effect ────────────────────────────
    // B5-0990 (B5-0741 census slice 1): the first aftermath dispatch entries.
    // Data: "Negotiated Surrender" (premiere + deluxe) text: "Play after a
    // Military conflict. The loser may keep one fleet from being rotated.
    // Gain 1 Influence." (Deluxe adds: loser also draws 1 card.)
    private static final Set<String> AFTERMATH_NEGOTIATED_SURRENDER =
            new HashSet<String>();
    static {
        AFTERMATH_NEGOTIATED_SURRENDER.add("aftermath_negotiated_surrender");
        AFTERMATH_NEGOTIATED_SURRENDER.add("de_am_negotiated_surrender");
    }

    private static final Set<String> AFTERMATH_DIPLOMATIC_ADVANTAGE =
            new HashSet<String>();
    static {
        AFTERMATH_DIPLOMATIC_ADVANTAGE.add("aftermath_diplomatic_advantage");
        AFTERMATH_DIPLOMATIC_ADVANTAGE.add("de_am_diplomatic_advantage");
    }

    // ── B5-2249: core-20 frequency expansion (Sets 1-5) ────────────────────────
    private static final Set<String> AFTERMATH_UNITED_FRONT =
            new HashSet<String>();
    static {
        AFTERMATH_UNITED_FRONT.add("aftermath_united_front");
        AFTERMATH_UNITED_FRONT.add("de_am_united_front");
    }

    private static final Set<String> AFTERMATH_DRAW_TWO_INTRIGUE =
            new HashSet<String>();
    static {
        AFTERMATH_DRAW_TWO_INTRIGUE.add("aftermath_exploit_opportunities");
        AFTERMATH_DRAW_TWO_INTRIGUE.add("de_am_exploit_opportunities");
        AFTERMATH_DRAW_TWO_INTRIGUE.add("aftermath_successful_manipulation");
        AFTERMATH_DRAW_TWO_INTRIGUE.add("de_am_successful_manipulation");
    }

    private static final Set<String> AFTERMATH_HIDDEN_AGENT =
            new HashSet<String>();
    static {
        AFTERMATH_HIDDEN_AGENT.add("aftermath_hidden_agent");
        AFTERMATH_HIDDEN_AGENT.add("de_am_hidden_agent");
    }

    private static final Set<String> AFTERMATH_REFUGEES =
            new HashSet<String>();
    static {
        AFTERMATH_REFUGEES.add("aftermath_refugees");
        AFTERMATH_REFUGEES.add("de_am_refugees");
    }

    private static final Set<String> AFTERMATH_RISE_TO_POWER =
            new HashSet<String>();
    static {
        AFTERMATH_RISE_TO_POWER.add("aftermath_rise_to_power");
        AFTERMATH_RISE_TO_POWER.add("de_am_rise_to_power");
    }

    /** B5-0990: true when cardId is a Negotiated Surrender aftermath. */
    public static boolean isNegotiatedSurrender(String cardId) {
        return cardId != null && lookupSet(AFTERMATH_NEGOTIATED_SURRENDER, cardId);
    }

    /** B5-0990: true when the Negotiated Surrender is the deluxe version (draws 1 card). */
    private static boolean isDeluxeNegotiatedSurrender(String cardId) {
        return "de_am_negotiated_surrender".equals(cardId);
    }

    /** B5-1051: true when cardId is a Diplomatic Advantage aftermath. */
    public static boolean isDiplomaticAdvantage(String cardId) {
        return cardId != null && lookupSet(AFTERMATH_DIPLOMATIC_ADVANTAGE, cardId);
    }

    /** B5-2249: true when cardId is a United Front aftermath. */
    public static boolean isUnitedFront(String cardId) {
        return cardId != null && lookupSet(AFTERMATH_UNITED_FRONT, cardId);
    }

    /** B5-2249: true when cardId is a Draw Two Intrigue aftermath. */
    public static boolean isDrawTwoIntrigue(String cardId) {
        return cardId != null && lookupSet(AFTERMATH_DRAW_TWO_INTRIGUE, cardId);
    }

    /** B5-2249: true when cardId is a Hidden Agent aftermath. */
    public static boolean isHiddenAgent(String cardId) {
        return cardId != null && lookupSet(AFTERMATH_HIDDEN_AGENT, cardId);
    }

    /** B5-2249: true when cardId is a Refugees aftermath. */
    public static boolean isRefugees(String cardId) {
        return cardId != null && lookupSet(AFTERMATH_REFUGEES, cardId);
    }

    /** B5-2249: true when cardId is a Rise to Power aftermath. */
    public static boolean isRiseToPower(String cardId) {
        return cardId != null && lookupSet(AFTERMATH_RISE_TO_POWER, cardId);
    }

    // ── B5-2249: core-20 frequency expansion (Sets 6-10) ────────────────────────
    private static final Set<String> AFTERMATH_WAR_HERO =
            new HashSet<String>();
    static {
        AFTERMATH_WAR_HERO.add("aftermath_war_hero");
        AFTERMATH_WAR_HERO.add("de_am_war_hero");
    }

    private static final Set<String> AFTERMATH_APPROVAL_OF_THE_GREY =
            new HashSet<String>();
    static {
        AFTERMATH_APPROVAL_OF_THE_GREY.add("aftermath_approval_of_the_grey");
        AFTERMATH_APPROVAL_OF_THE_GREY.add("de_am_approval_of_the_grey");
    }

    private static final Set<String> AFTERMATH_FOCUS_YOUR_EFFORTS =
            new HashSet<String>();
    static {
        AFTERMATH_FOCUS_YOUR_EFFORTS.add("aftermath_focus_your_efforts");
        AFTERMATH_FOCUS_YOUR_EFFORTS.add("de_am_focus_your_efforts");
    }

    private static final Set<String> AFTERMATH_GLORY =
            new HashSet<String>();
    static {
        AFTERMATH_GLORY.add("aftermath_glory");
        AFTERMATH_GLORY.add("de_am_glory");
    }

    private static final Set<String> AFTERMATH_RETRIBUTION =
            new HashSet<String>();
    static {
        AFTERMATH_RETRIBUTION.add("aftermath_retribution");
        AFTERMATH_RETRIBUTION.add("de_am_retribution");
    }

    /** B5-2249: true when cardId is a War Hero aftermath. */
    public static boolean isWarHero(String cardId) {
        return cardId != null && lookupSet(AFTERMATH_WAR_HERO, cardId);
    }

    /** B5-2249: true when cardId is an Approval of the Grey aftermath. */
    public static boolean isApprovalOfTheGrey(String cardId) {
        return cardId != null && lookupSet(AFTERMATH_APPROVAL_OF_THE_GREY, cardId);
    }

    /** B5-2249: true when cardId is a Focus Your Efforts aftermath. */
    public static boolean isFocusYourEfforts(String cardId) {
        return cardId != null && lookupSet(AFTERMATH_FOCUS_YOUR_EFFORTS, cardId);
    }

    /** B5-2249: true when cardId is a Glory aftermath. */
    public static boolean isGlory(String cardId) {
        return cardId != null && lookupSet(AFTERMATH_GLORY, cardId);
    }

    /** B5-2249: true when cardId is a Retribution aftermath. */
    public static boolean isRetribution(String cardId) {
        return cardId != null && lookupSet(AFTERMATH_RETRIBUTION, cardId);
    }

    // ── B5-2249: core-20 frequency expansion (Sets 11-15) ───────────────────────
    private static final Set<String> AFTERMATH_REVERSE_ADVANCES =
            new HashSet<String>();
    static {
        AFTERMATH_REVERSE_ADVANCES.add("aftermath_reverse_advances");
        AFTERMATH_REVERSE_ADVANCES.add("de_am_reverse_advances");
    }

    private static final Set<String> AFTERMATH_OPPONENT_LOSE_ONE_INF =
            new HashSet<String>();
    static {
        AFTERMATH_OPPONENT_LOSE_ONE_INF.add("aftermath_assigning_blame");
        AFTERMATH_OPPONENT_LOSE_ONE_INF.add("aftermath_loss_of_face");
        AFTERMATH_OPPONENT_LOSE_ONE_INF.add("de_am_loss_of_face");
        AFTERMATH_OPPONENT_LOSE_ONE_INF.add("aftermath_disenchantment");
        AFTERMATH_OPPONENT_LOSE_ONE_INF.add("de_am_disenchantment");
    }

    private static final Set<String> AFTERMATH_OPPONENT_LOSE_TWO_INF =
            new HashSet<String>();
    static {
        AFTERMATH_OPPONENT_LOSE_TWO_INF.add("aftermath_despair");
        AFTERMATH_OPPONENT_LOSE_TWO_INF.add("de_am_despair");
        AFTERMATH_OPPONENT_LOSE_TWO_INF.add("aftermath_public_apology");
        AFTERMATH_OPPONENT_LOSE_TWO_INF.add("de_am_public_apology");
    }

    private static final Set<String> AFTERMATH_CRISIS_OF_SELF =
            new HashSet<String>();
    static {
        AFTERMATH_CRISIS_OF_SELF.add("aftermath_crisis_of_self");
        AFTERMATH_CRISIS_OF_SELF.add("de_am_crisis_of_self");
    }

    private static final Set<String> AFTERMATH_HEAL_FACE_DOWN =
            new HashSet<String>();
    static {
        AFTERMATH_HEAL_FACE_DOWN.add("aftermath_lamentations");
        AFTERMATH_HEAL_FACE_DOWN.add("de_am_lamentations");
        AFTERMATH_HEAL_FACE_DOWN.add("aftermath_in_the_line_of_duty");
        AFTERMATH_HEAL_FACE_DOWN.add("de_am_in_the_line_of_duty");
    }

    private static final Set<String> AFTERMATH_BATTLE_TESTED =
            new HashSet<String>();
    static {
        AFTERMATH_BATTLE_TESTED.add("aftermath_battle_tested");
        AFTERMATH_BATTLE_TESTED.add("de_am_battle_tested");
    }

    private static final Set<String> AFTERMATH_RESCUE =
            new HashSet<String>();
    static {
        AFTERMATH_RESCUE.add("aftermath_rescue");
        AFTERMATH_RESCUE.add("de_am_rescue");
    }

    private static final Set<String> AFTERMATH_MARTYR =
            new HashSet<String>();
    static {
        AFTERMATH_MARTYR.add("aftermath_martyr");
        AFTERMATH_MARTYR.add("de_am_martyr");
    }

    /** B5-2249: true when cardId is a Reverse Advances aftermath. */
    public static boolean isReverseAdvances(String cardId) {
        return cardId != null && lookupSet(AFTERMATH_REVERSE_ADVANCES, cardId);
    }

    /** B5-2249: true when cardId is an Opponent Lose One Influence aftermath. */
    public static boolean isOpponentLoseOneInf(String cardId) {
        return cardId != null && lookupSet(AFTERMATH_OPPONENT_LOSE_ONE_INF, cardId);
    }

    /** B5-2249: true when cardId is an Opponent Lose Two Influence aftermath. */
    public static boolean isOpponentLoseTwoInf(String cardId) {
        return cardId != null && lookupSet(AFTERMATH_OPPONENT_LOSE_TWO_INF, cardId);
    }

    /** B5-2249: true when cardId is a Crisis of Self aftermath. */
    public static boolean isCrisisOfSelf(String cardId) {
        return cardId != null && lookupSet(AFTERMATH_CRISIS_OF_SELF, cardId);
    }

    /** B5-2249: true when cardId is a Heal Face Down aftermath. */
    public static boolean isHealFaceDown(String cardId) {
        return cardId != null && lookupSet(AFTERMATH_HEAL_FACE_DOWN, cardId);
    }

    /** B5-2249: true when cardId is a Battle Tested aftermath. */
    public static boolean isBattleTested(String cardId) {
        return cardId != null && lookupSet(AFTERMATH_BATTLE_TESTED, cardId);
    }

    /** B5-2249: true when cardId is a Rescue aftermath. */
    public static boolean isRescue(String cardId) {
        return cardId != null && lookupSet(AFTERMATH_RESCUE, cardId);
    }

    /** B5-2249: true when cardId is a Martyr aftermath. */
    public static boolean isMartyr(String cardId) {
        return cardId != null && lookupSet(AFTERMATH_MARTYR, cardId);
    }

    // ── B5-2249: core-20 frequency expansion — effect dispatch ─────────────────
    /**
     * Applies the specific effect for a dispatched aftermath card.
     * Called from GameController after eligibility (triggerCondition) is verified.
     * The 'target' is the player on whom the aftermath is played (selected by
     * selectAftermathTarget), and 'winner' is the conflict winner.
     */
    public static void applyAftermathEffect(GameState state, Conflict conflict,
                                            AftermathCard am, Player target, Player winner) {
        if (state == null || conflict == null || am == null || target == null) return;
        String amId = am.getId();
        if (amId == null) return;

        // Negotiated Surrender (B5-0990): "Play after a Military conflict. The loser may keep one fleet from being rotated. Gain 1 Influence."
        // target is the loser who played the aftermath.
        // Deluxe version also draws 1 card.
        // If target is the winner (should not happen via canPlayAftermath gate), effect is a no-op.
        if (isNegotiatedSurrender(amId)) {
            if (target == winner) {
                // Winner cannot benefit from Negotiated Surrender
                return;
            }
            // Restore one committed fleet that was rotated
            for (Card c : conflict.getCommittedCards(target)) {
                if (c instanceof FleetCard && c.isRotated()) {
                    c.unrotate();
                    state.log(target.getName() + " keeps " + c.getTitle()
                            + " from being rotated (" + am.getTitle() + ").");
                    break;
                }
            }
            target.gainInfluence(1);
            state.log(target.getName() + " gains 1 influence (" + am.getTitle() + ").");
            // Deluxe version: loser also draws 1 card
            if (isDeluxeNegotiatedSurrender(amId)) {
                target.drawCards(1);
                state.log(target.getName() + " draws 1 card (deluxe " + am.getTitle() + ").");
            }
            return;
        }

        // Diplomatic Advantage (B5-1051): "Play after winning a Diplomacy conflict. Gain 2 Influence and draw 1 card."
        // target is the winner.
        if (isDiplomaticAdvantage(amId)) {
            target.gainInfluence(2);
            target.drawCards(1);
            state.log(target.getName() + " gains 2 influence and draws 1 card (" + am.getTitle() + ").");
            return;
        }

        // United Front: "Play after winning a Diplomacy conflict. Gain 1 Influence and draw 1 card."
        if (isUnitedFront(amId)) {
            target.gainInfluence(1);
            target.drawCards(1);
            state.log(target.getName() + " gains 1 influence and draws 1 card (" + am.getTitle() + ").");
            return;
        }

        // Exploit Opportunities / Successful Manipulation: "Play after winning an Intrigue conflict. Draw 2 cards."
        if (isDrawTwoIntrigue(amId)) {
            target.drawCards(2);
            state.log(target.getName() + " draws 2 cards (" + am.getTitle() + ").");
            return;
        }

        // Hidden Agent: "Play after winning an Intrigue conflict. Look at one opponent's hand and take 1 card of your choice."
        if (isHiddenAgent(amId)) {
            // Find an opponent (not target) to steal from
            Player opponent = null;
            for (Player p : state.getPlayers()) {
                if (p != target && p.getHand().size() > 0) {
                    opponent = p;
                    break;
                }
            }
            if (opponent != null) {
                // Take the first card from opponent's hand (AI/human choice would be more complex)
                Card stolen = opponent.getHand().remove(0);
                target.getHand().add(stolen);
                state.log(target.getName() + " takes " + stolen.getTitle() + " from " + opponent.getName() + " (" + am.getTitle() + ").");
            } else {
                state.log(target.getName() + " has no opponent with cards to take (" + am.getTitle() + ").");
            }
            return;
        }

        // Refugees: "Play after winning a Military conflict. Gain 1 Influence for each Location card you have in play."
        if (isRefugees(amId)) {
            int locCount = target.getLocations().size();
            if (locCount > 0) {
                target.gainInfluence(locCount);
                state.log(target.getName() + " gains " + locCount + " influence from " + locCount + " location(s) (" + am.getTitle() + ").");
            } else {
                state.log(target.getName() + " has no locations in play (" + am.getTitle() + ").");
            }
            return;
        }

        // Rise to Power: "Play after winning a Military conflict. Gain 2 Influence."
        if (isRiseToPower(amId)) {
            target.gainInfluence(2);
            state.log(target.getName() + " gains 2 influence (" + am.getTitle() + ").");
            return;
        }

        // War Hero: "Play after winning a Military conflict. One of your characters gains +2 Leadership permanently."
        if (isWarHero(amId)) {
            CharacterCard best = null;
            int bestLead = -1;
            // Check ambassador
            if (target.getAmbassador() != null) {
                target.getAmbassador().setOwner(target);
                int lead = target.getAmbassador().getPrimaryStatValue(ConflictType.MILITARY);
                if (lead > bestLead) { bestLead = lead; best = target.getAmbassador(); }
            }
            // Check inner circle
            for (CharacterCard ch : target.getInnerCircle()) {
                ch.setOwner(target);
                int lead = ch.getPrimaryStatValue(ConflictType.MILITARY);
                if (lead > bestLead) { bestLead = lead; best = ch; }
            }
            if (best != null) {
                // Grant permanent +2 Leadership via attached bonus
                target.grantBonus(StatBonus.attached(amId, StatKey.LEADERSHIP, 2,
                        best.getId(), Expiry.WHILE_IN_PLAY, state.getRoundNumber()));
                state.log(target.getName() + "'s " + best.getTitle() + " gains +2 Leadership (" + am.getTitle() + ").");
            } else {
                state.log(target.getName() + " has no characters to enhance (" + am.getTitle() + ").");
            }
            return;
        }

        // Approval of the Grey: "Minbari only. Play after winning any conflict. Gain 1 Influence and heal one face-down character."
        if (isApprovalOfTheGrey(amId)) {
            target.gainInfluence(1);
            // Heal one face-down character in inner circle
            CharacterCard healed = null;
            for (CharacterCard ch : target.getInnerCircle()) {
                if (ch.isFaceDown()) {
                    ch.heal();
                    target.markInnerCircleHealed(ch);
                    healed = ch;
                    break;
                }
            }
            if (healed != null) {
                state.log(target.getName() + " gains 1 influence and heals " + healed.getTitle() + " (" + am.getTitle() + ").");
            } else {
                state.log(target.getName() + " gains 1 influence; no face-down character to heal (" + am.getTitle() + ").");
            }
            return;
        }

        // Focus Your Efforts: "Play after winning any conflict. Move one card from your discard pile to your hand."
        if (isFocusYourEfforts(amId)) {
            Deck deck = target.getDeck();
            // B5-0030: this used to call deck.getDiscardPile().remove(...),
            // which throws UnsupportedOperationException because
            // getDiscardPile() returns an unmodifiable view. The effect
            // could never have worked. Deck.takeTopDiscarded() is the
            // mutator that the read-only view was hiding the need for.
            if (deck != null) {
                Card retrieved = deck.takeTopDiscarded();
                if (retrieved != null) {
                    target.getHand().add(retrieved);
                    state.log(target.getName() + " retrieves " + retrieved.getTitle() + " from discard (" + am.getTitle() + ").");
                } else {
                    state.log(target.getName() + " has no cards in discard pile (" + am.getTitle() + ").");
                }
            } else {
                state.log(target.getName() + " has no cards in discard pile (" + am.getTitle() + ").");
            }
            return;
        }

        // Glory: "Play after winning a Diplomacy or Military conflict. Gain 2 Influence."
        if (isGlory(amId)) {
            target.gainInfluence(2);
            state.log(target.getName() + " gains 2 influence (" + am.getTitle() + ").");
            return;
        }

        // Retribution: "Play after winning any conflict. The loser must rotate one of their Inner Circle characters."
        // The target here is the loser (since the effect applies to the loser)
        if (isRetribution(amId)) {
            // Find a non-rotated Inner Circle character of the target (loser) to rotate
            CharacterCard toRotate = null;
            if (target.getAmbassador() != null && !target.getAmbassador().isRotated()) {
                toRotate = target.getAmbassador();
            } else {
                for (CharacterCard ch : target.getInnerCircle()) {
                    if (!ch.isRotated()) { toRotate = ch; break; }
                }
            }
            if (toRotate != null) {
                toRotate.rotate();
                state.log(target.getName() + " rotates " + toRotate.getTitle() + " (" + am.getTitle() + ").");
            } else {
                state.log(target.getName() + " has no ready Inner Circle character to rotate (" + am.getTitle() + ").");
            }
            return;
        }

        // Reverse Advances: "Play after losing a Diplomacy or Intrigue conflict. Negate the winner's Influence gain."
        // The target is the loser (player who played the aftermath), winner is the conflict winner
        if (isReverseAdvances(amId)) {
            if (winner != null) {
                // The winner's influence gain from this conflict should be negated
                // Since the gain already happened, we deduct it
                // The standard conflict winner gain is 1 influence (per rulebook)
                winner.loseInfluence(1);
                state.log(winner.getName() + " loses 1 influence (negated by " + target.getName() + "'s " + am.getTitle() + ").");
            }
            return;
        }

        // Opponent Lose One Influence (Assigning Blame): "Play after losing any conflict. One opponent loses 1 Influence."
        // The target is an opponent (the winner)
        if (isOpponentLoseOneInf(amId)) {
            target.loseInfluence(1);
            state.log(target.getName() + " loses 1 influence (" + am.getTitle() + ").");
            return;
        }

        // Opponent Lose Two Influence (Despair): "Play on an opponent after they lose any conflict. That opponent loses 2 Influence."
        if (isOpponentLoseTwoInf(amId)) {
            target.loseInfluence(2);
            state.log(target.getName() + " loses 2 influence (" + am.getTitle() + ").");
            return;
        }

        // Crisis of Self: "Play on an opponent after they lose a conflict. That opponent must discard 2 cards."
        if (isCrisisOfSelf(amId)) {
            int n = Math.min(2, target.getHand().size());
            for (int i = 0; i < n; i++) {
                Card c = target.getHand().remove(target.getHand().size() - 1);
                if (c != null) target.getDeck().discard(c);
            }
            if (n > 0) {
                state.log(target.getName() + " discards " + n + " card(s) (" + am.getTitle() + ").");
            } else {
                state.log(target.getName() + " has no cards to discard (" + am.getTitle() + ").");
            }
            return;
        }

        // Heal Face Down (Lamentations / In the Line of Duty): "Heal one face-down character."
        if (isHealFaceDown(amId)) {
            CharacterCard healed = null;
            // Check ambassador first
            if (target.getAmbassador() != null && target.getAmbassador().isFaceDown()) {
                target.getAmbassador().heal();
                target.markInnerCircleHealed(target.getAmbassador());
                healed = target.getAmbassador();
            } else {
                // Check inner circle
                for (CharacterCard ch : target.getInnerCircle()) {
                    if (ch.isFaceDown()) {
                        ch.heal();
                        target.markInnerCircleHealed(ch);
                        healed = ch;
                        break;
                    }
                }
            }
            if (healed != null) {
                state.log(target.getName() + " heals " + healed.getTitle() + " (" + am.getTitle() + ").");
            } else {
                state.log(target.getName() + " has no face-down character to heal (" + am.getTitle() + ")..");
            }
            return;
        }

        // Battle Tested: "Play after participating in a Military conflict. One of your characters gains +1 Leadership permanently."
        if (isBattleTested(amId)) {
            CharacterCard best = null;
            int bestLead = -1;
            if (target.getAmbassador() != null) {
                target.getAmbassador().setOwner(target);
                int lead = target.getAmbassador().getPrimaryStatValue(ConflictType.MILITARY);
                if (lead > bestLead) { bestLead = lead; best = target.getAmbassador(); }
            }
            for (CharacterCard ch : target.getInnerCircle()) {
                ch.setOwner(target);
                int lead = ch.getPrimaryStatValue(ConflictType.MILITARY);
                if (lead > bestLead) { bestLead = lead; best = ch; }
            }
            if (best != null) {
                target.grantBonus(StatBonus.attached(amId, StatKey.LEADERSHIP, 1,
                        best.getId(), Expiry.WHILE_IN_PLAY, state.getRoundNumber()));
                state.log(target.getName() + "'s " + best.getTitle() + " gains +1 Leadership (" + am.getTitle() + ").");
            } else {
                state.log(target.getName() + " has no characters to enhance (" + am.getTitle() + ").");
            }
            return;
        }

        // Rescue: "Play after a Military conflict. Return one rotated fleet to unrotated state."
        if (isRescue(amId)) {
            for (FleetCard fl : target.getFleets()) {
                if (fl.isRotated()) {
                    fl.unrotate();
                    state.log(target.getName() + " unrotates " + fl.getTitle() + " (" + am.getTitle() + ").");
                    return;
                }
            }
            state.log(target.getName() + " has no rotated fleet to rescue (" + am.getTitle() + ").");
            return;
        }

        // Martyr: "Play after any conflict in which one of your characters was discarded. Gain 3 Influence."
        if (isMartyr(amId)) {
            target.gainInfluence(3);
            state.log(target.getName() + " gains 3 influence (" + am.getTitle() + ").");
            return;
        }

        // Unknown dispatched id — should not happen if dispatch guard is correct
        state.log("WARNING: no effect implementation for dispatched aftermath " + amId);
    }

    /** B5-0990: keep-one-fleet-from-rotating — restore the first fleet the
     *  loser committed that resolution rotated. Logged no-op when the loser
     *  committed no fleet (nothing to keep). */
    private static void restoreOneCommittedFleet(GameState state, Conflict conflict,
                                                 Player loser, AftermathCard am) {
        for (Card c : conflict.getCommittedCards(loser)) {
            if (c instanceof FleetCard && c.isRotated()) {
                c.unrotate();
                state.log(loser.getName() + " keeps " + c.getTitle()
                        + " from being rotated (" + am.getTitle() + ").");
                return;
            }
        }
        state.log(loser.getName() + " keeps no fleet from being rotated ("
                + am.getTitle() + "; no fleet committed).");
    }

    // ── B5-2002: AFTERMATH trigger evaluation at phase boundaries ────────────
    //
    // The gap this closes, stated precisely. Every AFTERMATH record carries a
    // triggerCondition (117 of 117, 14 distinct values), and the rulebook makes
    // those values PLAY conditions: rulebook :592 "Each aftermath card lists
    // Play Conditions and may only be played when these conditions are met",
    // :594 WON = the initiator won, :595 LOST = the initiator lost, :603
    // Participant widens targeting to Supported/Opposed/Attacked factions,
    // :422 the Won/Lost test is the INITIATOR's outcome, not the target's.
    //
    // Before this section the triggerCondition was decoded in two places and
    // nowhere at a phase boundary:
    //   1. RulesEngine.canPlayAftermath -> AftermathCard.isEligible, which is a
    //      correct gate but is consulted only at PLAY time, from caller-supplied
    //      booleans.
    //   2. GameController.applySimpleAftermathEffect:1028-1034, which re-reads
    //      the play-condition string as if it were the effect ("if it contains
    //      WON then gain 1 Influence"). That is the defect B5-2249 recorded
    //      ("the fallback re-reads play conditions as effects"): a play
    //      condition is a gate, not a magnitude, so the fallback paid a WON
    //      card 1 influence regardless of what the card text actually says.
    //
    // This section adds the missing third thing — a trigger EVALUATOR that runs
    // at a phase boundary, derives the situation from the resolved conflict
    // instead of from caller-supplied booleans, gates on the trigger, and fires
    // only the id-keyed registered effect. The trigger gates; it never invents
    // an effect. That is the whole point of keeping the vocabulary decode in
    // AftermathCard.isEligible and calling it rather than re-parsing it here.

    /**
     * B5-2002: the just-resolved conflict situation an aftermath trigger is
     * evaluated against. Immutable, and constructed only from a resolved
     * conflict plus its winner, so the Won/Lost booleans cannot be
     * mis-derived by a caller the way the 6-arg play gate leaves them open to.
     *
     * A trigger is ALWAYS read from the initiator's perspective (rulebook :422
     * "Aftermath cards that list 'Won' or 'Lost' as part of their card type
     * refer to whether the Initiator succeeded or failed in the conflict", and
     * :580 which repeats it for multi-side conflicts). That is why this type
     * exposes no per-player outcome: there is only one outcome in question.
     */
    public static final class AftermathTrigger {

        private final Conflict conflict;
        private final Player   winner;

        private AftermathTrigger(Conflict resolved, Player won) {
            this.conflict = resolved;
            this.winner   = won;
        }

        /**
         * B5-2002: the boundary situation. Returns null when either input is
         * null or the conflict is not resolved — an absent situation is
         * UNKNOWN, never "trigger met", which is the same UNKNOWN-is-never-a-
         * positive rule the heartbeat schema records as failure 3.
         */
        public static AftermathTrigger at(Conflict resolved, Player won) {
            if (resolved == null || won == null || !resolved.isResolved()) return null;
            return new AftermathTrigger(resolved, won);
        }

        public Conflict getConflict()      { return conflict; }
        public Player   getWinner()        { return winner; }
        public Player   getInitiator()     { return conflict.getInitiator(); }

        /** Rulebook :422 / :580 — the initiator's outcome, not the target's. */
        public boolean  initiatorWon() {
            return conflict.getInitiator() == winner;
        }

        /** The initiator commits to its own conflict, so this is normally true;
         *  read from the conflict rather than assumed. */
        public boolean  initiatorParticipated() {
            return conflict.getParticipants().contains(conflict.getInitiator());
        }

        public ConflictType conflictType()  { return conflict.getConflictType(); }
    }

    /**
     * B5-2002: true when the aftermath's Play Conditions are met by this
     * boundary situation. Delegates to AftermathCard.isEligible so the token
     * vocabulary has exactly one decoder; the 14 values present in the data
     * (LOST, MILITARY_PARTICIPANT, WON, PARTICIPANT, WON_MILITARY,
     * WON_INTRIGUE, DIPLOMACY_PARTICIPANT, INTRIGUE_PARTICIPANT,
     * LOST_DIPLOMACY, LOST_INTRIGUE, LOST_MILITARY, WON_DIPLOMACY, ANY,
     * WON_PARTICIPANT) are all covered by that method's contains-tests.
     *
     * An absent situation (null trigger) is never met.
     */
    public static boolean triggerMet(AftermathCard am, AftermathTrigger t) {
        if (am == null || t == null) return false;
        return am.isEligible(t.initiatorWon(), t.initiatorParticipated(),
                             t.conflictType());
    }

    /**
     * B5-2002: true when cardId has an id-keyed effect registered below. This
     * is the single authoritative membership test for the dispatch table.
     *
     * It exists because the same 20-term OR chain is written out again at
     * GameController:903-923, and a 20-term disjunction has no property that a
     * new entry cannot be forgotten by. That duplicate is left in place: the
     * fix is a one-line substitution at a GameController call site, and
     * GameController.java is not in this row's declared scope. Until a row
     * claims it, adding a 21st effect below is what will silently not be
     * dispatched on the AI aftermath path — recorded as a finding, not fixed
     * across a scope boundary.
     */
    public static boolean hasRegisteredEffect(String cardId) {
        if (cardId == null) return false;
        return isNegotiatedSurrender(cardId)   || isDiplomaticAdvantage(cardId)
            || isUnitedFront(cardId)           || isDrawTwoIntrigue(cardId)
            || isHiddenAgent(cardId)           || isRefugees(cardId)
            || isRiseToPower(cardId)           || isWarHero(cardId)
            || isApprovalOfTheGrey(cardId)     || isFocusYourEfforts(cardId)
            || isGlory(cardId)                 || isRetribution(cardId)
            || isReverseAdvances(cardId)       || isOpponentLoseOneInf(cardId)
            || isOpponentLoseTwoInf(cardId)    || isCrisisOfSelf(cardId)
            || isHealFaceDown(cardId)          || isBattleTested(cardId)
            || isRescue(cardId)                || isMartyr(cardId);
    }

    /**
     * B5-2002: the phase-boundary trigger evaluation entry point. Walks every
     * aftermath currently in play (GameState's attachedAftermaths registry,
     * keyed by target), gates each on its Play Conditions, and fires the
     * registered id-keyed effect for the ones whose conditions this boundary
     * satisfies. Returns the number of effects fired.
     *
     * alreadyResolved is the conflict whose aftermath resolution ALREADY ran
     * at this boundary, or null when none did. GameController resolves the
     * active conflict's aftermaths in the same AFTERMATH phase it sets, so
     * passing that conflict here is what keeps this evaluator from paying a
     * second time for an effect already applied — a double-fire is not a
     * subtle regression, it is a doubled payout. Identity, not the phase
     * constant, is the reliable test here: B5-2163 measured that GamePhase
     * AFTERMATH is entered at two unrelated boundaries (GameController:55
     * round aftermath and :647 conflict aftermath), so the phase alone cannot
     * distinguish "just resolved a conflict" from "wrapping the round".
     *
     * A gated-in card with no registered effect is a LOUD no-op, never a
     * silent pass and never a fallback that re-reads the play condition as an
     * effect — the B5-2249 defect this section exists partly to end.
     */
    public static int fireAttachedAftermathTriggers(GameState state,
                                                    AftermathTrigger t,
                                                    Conflict alreadyResolved) {
        if (state == null || t == null) return 0;
        if (t.getConflict() == alreadyResolved) return 0;

        int fired = 0;
        int gatedOut = 0;
        int unregistered = 0;
        for (Player target : state.getPlayers()) {
            for (AftermathCard am : state.getAttachedAftermaths(target)) {
                if (am == null) continue;
                if (!triggerMet(am, t)) { gatedOut++; continue; }
                if (!hasRegisteredEffect(am.getId())) {
                    unregistered++;
                    state.log("WARNING: B5-2002 aftermath trigger met for "
                              + am.getId() + " on " + target.getName()
                              + " but no effect is registered — no payout."
                              + " (phase " + state.getPhase() + ")");
                    continue;
                }
                applyAftermathEffect(state, t.getConflict(), am, target,
                                     t.getWinner());
                fired++;
            }
        }
        if (fired > 0 || unregistered > 0) {
            state.log("B5-2002 trigger evaluation at phase " + state.getPhase()
                      + ": " + fired + " fired, " + gatedOut
                      + " gated out, " + unregistered + " met but unregistered.");
        }
        return fired;
    }

    /** Agenda effect when played: fleet-wide Military bonus agendas. */
    public static void applyAgendaOnPlay(GameState state, Player p, AgendaCard agenda) {
        if (lookupSet(AGENDA_FLEET_PLUS1, agenda.getId())) {
            // B5-066: faction-scope bonus in the registry, not field mutation.
            p.grantBonus(StatBonus.race(agenda.getId(), StatKey.MILITARY, 1,
                    p.getName(), Expiry.WHILE_IN_PLAY, state.getRoundNumber()));
            state.log(p.getName() + ": " + agenda.getTitle()
                    + " grants all own fleets +1 Military.");
        }
        // B5-1995: grant marks from agenda (persist while agenda is face-up)
        applyAgendaMarkGrants(state, p, agenda);
    }

    /** Agenda effect at the start of each round (call from startRound). */
    public static void applyAgendaStartOfRound(GameState state, Player p) {
        AgendaCard agenda = p.getAgenda();
        // B5-0364: hidden agendas have no effect on play until revealed (:520).
        if (agenda == null || agenda.isFaceDown()) return;
        Integer inf = (Integer) lookupMap(AGENDA_ROUND_INFLUENCE, agenda.getId());
        if (inf == null) return;
        // de_agenda_servants_of_order text: requires 2+ Inner Circle characters.
        if ("de_agenda_servants_of_order".equals(agenda.getId())
                && p.getInnerCircle().size() < 2) {
            return;
        }
        p.gainInfluence(inf.intValue());
        state.log(p.getName() + " gains " + inf + " influence from agenda "
                + agenda.getTitle() + ".");
    }

    /**
     * B5-2251: lifts the WHILE_IN_PLAY stat bonuses an agenda granted while it
     * was in play. applyAgendaOnPlay registers those bonuses keyed by the
     * agenda's own id, so removal is by source and touches nothing else the
     * owner holds.
     *
     * Why this exists: a WHILE_IN_PLAY bonus has no round boundary to expire
     * on. Player.sweepBonusExpiries only removes END_OF_TURN and
     * START_OF_NEXT_OWNER_TURN bonuses, so a fleet-wide +1 Military granted by
     * an agenda survived the agenda itself leaving play — the +1 outlived its
     * own printed text and was still being paid out by
     * FleetCard.getEffectiveMilitary long after DISCARD_AGENDA or
     * REPLACE_AGENDA had emptied the agenda slot. Every leave-play path for an
     * agenda must call this alongside removeAgendaMarkGrants.
     */
    public static int removeAgendaBonuses(Player p, AgendaCard agenda) {
        if (p == null || agenda == null) return 0;
        return p.removeBonusesBySource(agenda.getId());
    }

    /** B5-1995: Applies mark grants from an agenda that is face-up in play. */
    public static void applyAgendaMarkGrants(GameState state, Player p, AgendaCard agenda) {
        if (agenda == null || agenda.isFaceDown()) return;
         MarkGrant grant = lookupMap(AGENDA_MARK_GRANTS, agenda.getId());
        if (grant == null) return;
        if (grant.target == MarkGrant.Target.AMBASSADOR) {
            CharacterCard ambassador = p.getAmbassador();
            if (ambassador != null) {
                int added = p.addMarksToCharacter(ambassador, grant.type, grant.count);
                if (added > 0) {
                    state.log(p.getName() + "'s " + agenda.getTitle()
                            + " grants " + added + " " + grant.type + " mark(s) to ambassador "
                            + ambassador.getTitle() + ".");
                }
            }
        }
    }

    /** B5-1995: Removes mark grants from an agenda that is being discarded/replaced/blanked. */
    public static void removeAgendaMarkGrants(GameState state, Player p, AgendaCard agenda) {
        if (agenda == null) return;
        MarkGrant grant = lookupMap(AGENDA_MARK_GRANTS, agenda.getId());
        if (grant == null) return;
        if (grant.target == MarkGrant.Target.AMBASSADOR) {
            CharacterCard ambassador = p.getAmbassador();
            if (ambassador != null) {
                int purged = p.purgeMarkFromCharacter(ambassador, grant.type);
                if (purged > 0) {
                    state.log(p.getName() + "'s " + agenda.getTitle()
                            + " is removed; " + purged + " " + grant.type
                            + " mark(s) purged from ambassador " + ambassador.getTitle() + ".");
                }
            }
        }
    }

    /** B5-1995: Applies mark grants from an enhancement that is attached. */
    private static void applyEnhancementMarkGrants(GameState state, Player p, EnhancementCard enh, CharacterCard target) {
        if (enh == null || target == null) return;
        MarkGrant grant = lookupMap(ENHANCEMENT_MARK_GRANTS, enh.getId());
        if (grant == null) return;
        if (grant.target == MarkGrant.Target.AMBASSADOR && target == p.getAmbassador()) {
            int added = p.addMarksToCharacter(target, grant.type, grant.count);
            if (added > 0) {
                state.log(p.getName() + "'s " + enh.getTitle()
                        + " grants " + added + " " + grant.type + " mark(s) to " + target.getTitle() + ".");
            }
        }
    }

    /** B5-1995: Removes mark grants from an enhancement that is being detached/discarded. */
    public static void removeEnhancementMarkGrants(GameState state, Player p, EnhancementCard enh) {
        if (enh == null) return;
        MarkGrant grant = lookupMap(ENHANCEMENT_MARK_GRANTS, enh.getId());
        if (grant == null) return;
        if (grant.target == MarkGrant.Target.AMBASSADOR) {
            CharacterCard ambassador = p.getAmbassador();
            if (ambassador != null) {
                int purged = p.purgeMarkFromCharacter(ambassador, grant.type);
                if (purged > 0) {
                    state.log(p.getName() + "'s " + enh.getTitle()
                            + " is removed; " + purged + " " + grant.type
                            + " mark(s) purged from " + ambassador.getTitle() + ".");
                }
            }
        }
    }

    /** B5-1995: Applies mark grants from an event (permanent marks). */
    private static void applyEventMarkGrants(GameState state, Player p, Card card) {
        if (card == null) return;
        MarkGrant grant = lookupMap(EVENT_MARK_GRANTS, card.getId());
        if (grant == null) return;
        if (grant.target == MarkGrant.Target.AMBASSADOR) {
            CharacterCard ambassador = p.getAmbassador();
            if (ambassador != null) {
                int added = p.addMarksToCharacter(ambassador, grant.type, grant.count);
                if (added > 0) {
                    state.log(p.getName() + " plays " + card.getTitle()
                            + " granting " + added + " " + grant.type + " mark(s) to ambassador "
                            + ambassador.getTitle() + ".");
                }
            }
        }
    }

    /** Extra influence when the agenda owner wins a Diplomacy conflict. */
    public static int agendaDiplomacyWinBonus(Player p) {
        AgendaCard agenda = p.getAgenda();
        // B5-0364: hidden agendas have no effect on play until revealed (:520).
        if (agenda == null || agenda.isFaceDown()) return 0;
        Integer bonus = (Integer) lookupMap(AGENDA_DIPLOMACY_WIN, agenda.getId());
        return bonus == null ? 0 : bonus.intValue();
    }

    /**
     * B5-1045: true when the card is a Diplomacy Aftermath — an Aftermath whose
     * Play Conditions require a Diplomacy conflict. Read off the same trigger
     * token the model already uses in AftermathCard.isEligible, so this adds no
     * new vocabulary: DIPLOMACY_PARTICIPANT, WON_DIPLOMACY and LOST_DIPLOMACY
     * are the three trigger forms in the data (6 records per set).
     */
    public static boolean isDiplomacyAftermath(AftermathCard card) {
        return card != null
                && card.getTriggerCondition().contains("DIPLOMACY");
    }

    /**
     * B5-1045: true when p's agenda in play bars p from playing Diplomacy
     * Aftermath cards (de_agenda_total_war's deluxe-only restriction).
     * A face-down agenda has no effect until revealed (B5-0364, as at
     * applyAgendaStartOfRound); the premiere twin never carries the
     * restriction, so this returns false for it unconditionally.
     */
    public static boolean agendaBarsDiplomacyAftermath(Player p) {
        if (p == null) return false;
        AgendaCard agenda = p.getAgenda();
        if (agenda == null || agenda.isFaceDown()) return false;
        return AGENDA_BANS_DIPLOMACY_AFTERMATH.contains(agenda.getId());
    }

    /**
     * B5-1045: the play-legality predicate for the deluxe restriction, called
     * from RulesEngine.canPlayAftermath. Kept as one method so the play gate
     * reads the rule rather than re-deriving it, and so the premiere path
     * returns false here by the absence of its id from the table.
     */
    public static boolean isBannedByAgenda(Player p, AftermathCard card) {
        return isDiplomacyAftermath(card) && agendaBarsDiplomacyAftermath(p);
    }

    /** Location income bonus from held location enhancements (startRound). */
    public static int enhancementLocationIncomeBonus(Player p) {
        int bonus = 0;
        for (EnhancementCard e : p.getEnhancements()) {
            Integer inc = (Integer) lookupMap(ENH_LOCATION_INCOME, e.getId());
            if (inc != null) bonus += inc.intValue();
        }
        return bonus;
    }

    /** B5-0376 Phase B: true when the enhancement augments location income. */
    public static boolean isLocationIncomeEnhancement(EnhancementCard e) {
        return e != null && lookupMap(ENH_LOCATION_INCOME, e.getId()) != null;
    }

    // ── Bonus floors: card id → minimum stat value after penalty (B5-0486) ──
    // Data: printed "minimum 1" on Censure-class fleet enhancements.
    // B5-0506 (B5-0497 slice 1): character enhancements whose text discards them
    // on a printed trigger ("Discard when that character is healed"). The
    // discard is executed by the heal site (RulesEngine.executeHealCharacter)
    // via discardsOnHeal(); this registry only answers "does this card react?".
    private static final Set<String> DISCARD_ON_HEAL = new HashSet<String>();
    static {
        DISCARD_ON_HEAL.add("enh_shunned");
    }

    private static final Map<String, Integer> BONUS_FLOORS = new HashMap<String, Integer>();
    static {
        BONUS_FLOORS.put("enh_censure",    Integer.valueOf(1));
    }
    // A controlled mercenary's effect fires once at the MERCENARY phase for
    // its controller. The pool carries zero mercenary cards (B5-0386 no-
    // evidence verdict), so this table holds only the synthetic fixture used
    // by the conformance suite; real effects arrive when data work lands.
    // Unknown ids fire a LOUD no-op — never a silent pass, so a future card
    // added without an effect is caught in play.
    private static final Map<String, Integer> MERCENARY_FIXTURE_INFLUENCE =
            new HashMap<String, Integer>();
    static {
        MERCENARY_FIXTURE_INFLUENCE.put("mer_metric_fixture", Integer.valueOf(1));
    }

    /** Executes the controlled mercenary's effect for its controller. */
    public static void applyMercenaryAction(GameState state, Player controller, Card merc) {
        if (state == null || controller == null || merc == null) return;
        Integer inf = (Integer) lookupMap(MERCENARY_FIXTURE_INFLUENCE, merc.getId());
        if (inf != null) {
            controller.gainInfluence(inf.intValue());
            state.log(controller.getName() + " controls " + merc.getTitle()
                    + ", gaining " + inf + " influence.");
            return;
        }
        System.err.println("B5-0395: mercenary " + merc.getId() + " has no "
                + "registered effect — controller " + controller.getName()
                + " gets nothing (loud no-op; add an entry when data lands).");
    }

    // ── Helpers ──────────────────────────────────────────────────────────────

    /** B5-0473: player lookup by name (model-level scan; GameState is out of
     *  this task's scope for a lookup method). Returns null when absent. */
    private static Player findPlayerByName(GameState state, String name) {
        if (name == null) return null;
        for (Player q : state.getPlayers()) {
            if (name.equals(q.getName())) return q;
        }
        return null;
    }

    /** B5-0473: face-up fleet lookup by card id on the target player.
     *  Face-down fleets are unresolvable (identity stays hidden). */
    private static FleetCard fleetById(Player victim, String cardId) {
        if (cardId == null) return null;
        for (FleetCard f : victim.getFleets()) {
            if (cardId.equals(f.getId()) && !f.isFaceDown()) return f;
        }
        return null;
    }

    /** B5-0506: true when the enhancement id is registered to discard when
     *  its host character is healed. */
    public static boolean discardsOnHeal(String cardId) {
        return cardId != null && lookupSet(DISCARD_ON_HEAL, cardId);
    }

    /** B5-0528: card ids whose faction-held presence triggers +1 damage on
     *  attackers of the controlling player's fleets (reactive mines effect).
     *  Mirrors the DISCARD_ON_HEAL registry shape.
     *
     *  B5-0036 corrected this registry against the shipped card data. It
     *  previously held seven entries and its javadoc asserted that
     *  `en_h_mines` and `en_h_energy_mines` "are the shipped data". Neither
     *  string occurs anywhere in b5ccg/resources, and both were flagged by
     *  HeadlessCanonicalParityProbe as dangling behaviour literals and by
     *  EffectCensusChecker as literals naming no pool title. They are dead.
     *
     *  The two `de_` twins were redundant rather than wrong: lookupSet
     *  matches exact-first and then falls back to CardIdNamespaceGuard
     *  .canonicalKey, which strips the `de_` prefix, so a Deluxe id resolves
     *  through its Premiere entry without being listed. The probe required
     *  them removed because a `de_` literal that is not a declared
     *  Deluxe-only override reads as an unexplained non-canonical entry.
     *
     *  What remains is the two Premiere pool ids and the round-trip fixture.
     *  Removing any of them changes behaviour; removing the four above does
     *  not, and HeadlessConformanceTest's MINES check - which calls
     *  damageOnAttack("de_enh_energy_mines") - still passes through the
     *  canonical fallback. */
    private static final Set<String> DAMAGE_ON_ATTACK = new HashSet<String>();
    static {
        // B5-0528: reactive-mines pool ids drive on-attack damage. Only the
        // Premiere spelling is listed; the `de_` printing resolves by
        // canonical-key fallback in lookupSet.
        DAMAGE_ON_ATTACK.add("enh_mines");
        DAMAGE_ON_ATTACK.add("enh_energy_mines");
        // B5-0556: enh_mines_rt is the round-trip fixture id, not a card.
        DAMAGE_ON_ATTACK.add("enh_mines_rt");
    }

    /** B5-0528: true when cardId is registered for the reactive mines damage
     *  effect. */
    public static boolean damageOnAttack(String cardId) {
        return cardId != null && lookupSet(DAMAGE_ON_ATTACK, cardId);
    }

    /** B5-0528: synonym for damageOnAttack — used by applyPlayEnhancement's
     *  fleet-branch and faction-branch logic. */
    public static boolean attackMines(String cardId) {
        return damageOnAttack(cardId);
    }

    /** B5-0506: face-up character lookup by card id on the target player.
     *  Face-down characters are unresolvable (identity stays hidden). */
    private static CharacterCard characterById(Player victim, String cardId) {
        if (cardId == null) return null;
        for (CharacterCard ch : victim.getInnerCircle()) {
            if (cardId.equals(ch.getId()) && !ch.isFaceDown()) return ch;
        }
        for (CharacterCard ch : victim.getSupportingRole()) {
            if (cardId.equals(ch.getId()) && !ch.isFaceDown()) return ch;
        }
        CharacterCard amb = victim.getAmbassador();
        if (amb != null && cardId.equals(amb.getId()) && !amb.isFaceDown()) return amb;
        return null;
    }

    /** B5-0486: returns the minimum-stat floor for an enhancement card id,
     *  or 0 when no floor is registered (default behavior). */
    private static int floorFor(String cardId) {
        if (cardId == null) return 0;
        Integer f = (Integer) lookupMap(BONUS_FLOORS, cardId);
        return f == null ? 0 : f.intValue();
    }

    private static FleetCard bestFleet(Player p) {
        FleetCard best = null;
        int bestMil = -1;
        for (FleetCard f : p.getFleets()) {
            // B5-066: use effective Military (includes bonuses) for target
            // selection. setOwner so the read path sees the registry.
            f.setOwner(p);
            int mil = f.getEffectiveMilitary();
            if (mil > bestMil) { bestMil = mil; best = f; }
        }
        return best;
    }

    private static CharacterCard bestCharacter(Player p) {
        CharacterCard best = p.getAmbassador();
        int bestStat = -1;
        if (best != null) {
            best.setOwner(p);
            bestStat = best.getPrimaryStatValue(ConflictType.DIPLOMACY)
                     + best.getPrimaryStatValue(ConflictType.INTRIGUE)
                     + best.getPrimaryStatValue(ConflictType.PSI)
                     + best.getPrimaryStatValue(ConflictType.MILITARY);
        }
        for (CharacterCard ch : p.getInnerCircle()) {
            ch.setOwner(p);
            int stat = ch.getPrimaryStatValue(ConflictType.DIPLOMACY)
                     + ch.getPrimaryStatValue(ConflictType.INTRIGUE)
                     + ch.getPrimaryStatValue(ConflictType.PSI)
                     + ch.getPrimaryStatValue(ConflictType.MILITARY);
            if (stat > bestStat) { bestStat = stat; best = ch; }
        }
        return best;
    }

    /** B5-0004 / WP-03: behaviour-referenced card ids that have no card record in
     *  the pool (synthetic test fixtures). The headless probes subtract this set
     *  before checking that every behaviour literal names a pool entry, so a
     *  fixture id that is intentionally not a card is not reported as dangling.
     *  Adding an id here is an assertion: the id is deliberately not a card.
     *
     *  <p>B5-0027: this is a {@link TreeSet}, not a {@link HashSet}, and the
     *  difference is load-bearing. Two probes - {@link
     *  HeadlessCanonicalParityProbe} and {@link EffectCensusChecker} - ITERATE
     *  this set and print one check line per member, so the ORDER of those
     *  lines is part of the probe's output. A HashSet's iteration order is
     *  hash order, which is not a contract: it depends on the table size and
     *  the insertion order, and it CHANGES as the set grows. Measured with
     *  these three ids and 0, 1, 7 and 37 filler ids, the relative order of
     *  the three fixture ids changed from
     *  {@code [mer_metric_fixture, probe_multi_side_conflict, enh_mines_rt]}
     *  to a different order at every size. The order happened to be stable
     *  across eight JVM runs with the current three members, so no output
     *  had actually diverged - but a probe whose output order is a function
     *  of a hash table's size is one member away from producing a different
     *  report for the same tree. The same fix was already applied to
     *  {@link #behaviourReferences()} for the same reason; this set was
     *  missed. {@link HeadlessSortedOutputProbe} now holds both. */
    public static final Set<String> NON_POOL_FIXTURE_IDS = new TreeSet<String>();
    static {
        // B5-2542: synthetic multi-side conflict probe id (no card record).
        NON_POOL_FIXTURE_IDS.add("probe_multi_side_conflict");
        // B5-0386: synthetic controlled-mercenary fixture id (no card record).
        NON_POOL_FIXTURE_IDS.add("mer_metric_fixture");
        // B5-0556: synthetic Mines round-trip fixture id (no card record).
        NON_POOL_FIXTURE_IDS.add("enh_mines_rt");
    }

    /** B5-0004 / WP-03: the five ambassador characters whose text DIFFERS between
     *  Premiere and Deluxe, requiring a Deluxe behaviour table. Their Premiere
     *  ids are the canonical key; both printings are covered via the
     *  canonical-key routing in lookupSet/lookupMap. */
    public static final Set<String> CHARACTER_BEHAVIOUR_REFERENCES =
            new HashSet<String>();
    static {
        // Premiere ambassador ids with changed-text Deluxe twins (D5 governs).
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_a_good_bluff");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_accident");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_adira_tyree");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_affirm_alliance");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_affirmation_of_peace");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_affirmation_of_power");
        CHARACTER_BEHAVIOUR_REFERENCES.add("agenda_alliance_of_races");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_approval_of_the_grey");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_armed_resistance");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_armistice");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_assault_troops");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_assigning_blame");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_avert_incident");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_backroom_dealing");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_balance");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_battle_tested");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_bester");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_bio_weapon_discovery");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_blood_oath");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_book_of_gquan");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_border_raid");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_carn_mollari");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_casualty_reports");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_catherine_sakai");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_censure");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_centauri_captain");
        CHARACTER_BEHAVIOUR_REFERENCES.add("loc_centauri_prime");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_change_of_plans");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_changing_opinion");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_commerce_raiding");
        CHARACTER_BEHAVIOUR_REFERENCES.add("group_commercial_telepaths");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_competing_interests");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_concealed_weapon");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_concentrated_effort");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_condemn_deportations");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_conflicting_desires");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_conflicting_loyalties");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_contact_with_shadows");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_contact_with_vorlons");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_coordinated_fire");
        CHARACTER_BEHAVIOUR_REFERENCES.add("group_counterintelligence");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_covert_allies");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_crisis_of_self");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_crystal_cities");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_cut_supply_lines");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_cynthia_torqueman");
        CHARACTER_BEHAVIOUR_REFERENCES.add("group_damage_control_team");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_decisive_tactics");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_declaration_of_war");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_defame_ambassador");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_delenn");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_delenn_transformed");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_despair");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_destiny_fulfilled");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_diplomatic_advantage");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_diplomatic_blunder");
        CHARACTER_BEHAVIOUR_REFERENCES.add("group_diplomatic_corps");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_diplomatic_immunity");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_disenchantment");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_dishonor");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_draal");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_drigo");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_dunar");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_early_warning");
        CHARACTER_BEHAVIOUR_REFERENCES.add("loc_earth");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_emergency_military_aid");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_energy_mines");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_euphrates_treaty");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_exploit_opportunities");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_exploitation");
        CHARACTER_BEHAVIOUR_REFERENCES.add("group_extended_contacts");
        CHARACTER_BEHAVIOUR_REFERENCES.add("agenda_finish_the_war");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_fleet_support_base");
        CHARACTER_BEHAVIOUR_REFERENCES.add("fleet_fleet_of_the_line");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_focus_your_efforts");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_for_my_people");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_for_the_common_good");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_for_the_good_of_all");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_forced_commitment");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_frederick_lantz");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_gkar");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_gsten");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_general_franklin");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_general_hague");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_glory");
        CHARACTER_BEHAVIOUR_REFERENCES.add("group_government_opposition");
        CHARACTER_BEHAVIOUR_REFERENCES.add("agenda_growth_in_chaos");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_guilt");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_gunboat_diplomacy");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_hate_crime");
        CHARACTER_BEHAVIOUR_REFERENCES.add("fleet_heavy_fleet");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_hedronn");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_hidden_agent");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_hidden_knowledge");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_hire_raiders");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_human_captain");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_hunted");
        CHARACTER_BEHAVIOUR_REFERENCES.add("group_isn");
        CHARACTER_BEHAVIOUR_REFERENCES.add("loc_immolan_v");
        CHARACTER_BEHAVIOUR_REFERENCES.add("group_imperial_telepaths");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_in_the_line_of_duty");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_inevitable_destiny");
        CHARACTER_BEHAVIOUR_REFERENCES.add("group_influential_lords");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_internal_strife");
        CHARACTER_BEHAVIOUR_REFERENCES.add("group_interstellar_corporation");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_intolerable_interference");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_intrigues_mature");
        CHARACTER_BEHAVIOUR_REFERENCES.add("fleet_ipsha_battleglobe");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_it_will_be_his_undoing");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_jason_ironheart");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_jeffrey_sinclair");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_jhadur");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_john_sheridan");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_judgment_by_success");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_kalain");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_khamak");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_kidnapping");
        CHARACTER_BEHAVIOUR_REFERENCES.add("agenda_knowledge_is_power");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_knowledge_of_shadows");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_kosh_naranek");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_lack_of_subtlety");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_lady_ladira");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_lady_morella");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_lamentations");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_latent_telepath");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_left_vulnerable");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_lennier");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_level_the_playing_field");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_limited_strike");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_londo_mollari");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_long_term_investment");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_lord_refa");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_loss_of_face");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_loss_of_support");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_lovell");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_luis_santiago");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_luxuries_of_homeworld");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_lyta_alexander");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_marcus_cole");
        CHARACTER_BEHAVIOUR_REFERENCES.add("fleet_markab_fleet");
        CHARACTER_BEHAVIOUR_REFERENCES.add("loc_mars_colony");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_martyr");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_mass_drivers");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_medical_assistance");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_merchandising_b5");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_miagi_hidoshi");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_michael_garibaldi");
        CHARACTER_BEHAVIOUR_REFERENCES.add("group_military_cadre");
        CHARACTER_BEHAVIOUR_REFERENCES.add("group_military_telepaths");
        CHARACTER_BEHAVIOUR_REFERENCES.add("loc_minbar");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_minbari_captain");
        CHARACTER_BEHAVIOUR_REFERENCES.add("loc_minbari_protectorate");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_minbari_telepath");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_mines");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_minister_malachi");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_moral_quandary");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_morden");
        CHARACTER_BEHAVIOUR_REFERENCES.add("group_motivated_leaders");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_ngrath");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_nafar");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_nakal");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_natoth");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_narn_captain");
        CHARACTER_BEHAVIOUR_REFERENCES.add("loc_narn_homeworld");
        CHARACTER_BEHAVIOUR_REFERENCES.add("group_narn_rabble");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_negotiated_surrender");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_neroon");
        CHARACTER_BEHAVIOUR_REFERENCES.add("agenda_never_again");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_non_aligned_support");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_not_meant_to_be");
        CHARACTER_BEHAVIOUR_REFERENCES.add("group_observers");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_paying_for_sins");
        CHARACTER_BEHAVIOUR_REFERENCES.add("agenda_peace_in_our_time");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_personal_enemies");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_personal_involvement");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_personal_sacrifice");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_political_realignment");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_popular_support");
        CHARACTER_BEHAVIOUR_REFERENCES.add("agenda_power_politics");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_power_posturing");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_prolonged_talks");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_prophecy");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_protests");
        CHARACTER_BEHAVIOUR_REFERENCES.add("loc_proxima_iii");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_psi_bodyguard");
        CHARACTER_BEHAVIOUR_REFERENCES.add("group_psi_corps_intelligence");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_public_apology");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_pulling_strings");
        CHARACTER_BEHAVIOUR_REFERENCES.add("loc_quadrant_14");
        CHARACTER_BEHAVIOUR_REFERENCES.add("loc_quadrant_37");
        CHARACTER_BEHAVIOUR_REFERENCES.add("group_rabble_rousers");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_racial_hatred");
        CHARACTER_BEHAVIOUR_REFERENCES.add("loc_ragesh_iii");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_raid_shipping");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_rally_to_the_cause");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_ramming");
        CHARACTER_BEHAVIOUR_REFERENCES.add("group_ranger_strike_team");
        CHARACTER_BEHAVIOUR_REFERENCES.add("group_rangers_surveillance");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_rathenn");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_refugees");
        CHARACTER_BEHAVIOUR_REFERENCES.add("group_religious_caste");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_renowned_victory");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_repairing_the_past");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_rescue");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_retribution");
        CHARACTER_BEHAVIOUR_REFERENCES.add("agenda_revenge");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_reverse_advances");
        CHARACTER_BEHAVIOUR_REFERENCES.add("agenda_rise_of_the_republic");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_rise_to_power");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_rivalry");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_rogue_soul_hunter");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_sabotage");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_sanctions");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_sarah");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_secondary_experience");
        CHARACTER_BEHAVIOUR_REFERENCES.add("group_secret_police");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_secret_strike");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_secret_vorlon_aid");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_security_training");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_self_doubt");
        CHARACTER_BEHAVIOUR_REFERENCES.add("agenda_servants_of_order");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_shadow_strike");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_shakat");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_shal_mayan");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_short_term_goals");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_short_term_investment");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_shunned");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_sleeper_personality");
        CHARACTER_BEHAVIOUR_REFERENCES.add("loc_sleeping_zhadum");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_sortie");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_special_ops");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_stealth_technology");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_stephen_franklin");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_stop_hostilities");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_strafing_run");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_strategic_reassignment");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_successful_manipulation");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_supplement_security");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_support_babylon5");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_susan_ivanova");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_talon");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_telepathic_scan");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_test_their_mettle");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_the_eye");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_the_price_of_power");
        CHARACTER_BEHAVIOUR_REFERENCES.add("group_thenta_makur");
        CHARACTER_BEHAVIOUR_REFERENCES.add("fleet_third_battle_centauri");
        CHARACTER_BEHAVIOUR_REFERENCES.add("agenda_total_war");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_trade_pact");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_trade_windfall");
        CHARACTER_BEHAVIOUR_REFERENCES.add("loc_transfer_point_io");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_triluminary");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_tupari");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_under_pressure");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_underworld_connections");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_united_front");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_universe_today_feature");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_upgraded_defenses");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_victory_in_my_grasp");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_vir_cotto");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_vital_interests");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_vorlon_enhancement");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_vorlon_rescue");
        CHARACTER_BEHAVIOUR_REFERENCES.add("fleet_vree_saucers");
        CHARACTER_BEHAVIOUR_REFERENCES.add("group_war_college");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_war_hero");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_warleader_shakiri");
        CHARACTER_BEHAVIOUR_REFERENCES.add("fleet_warleaders_fleet");
        CHARACTER_BEHAVIOUR_REFERENCES.add("group_warrior_caste");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_wear_and_tear");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_who_are_you");
        CHARACTER_BEHAVIOUR_REFERENCES.add("group_wind_swords");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_working_relationship");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_wounded");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_you_are_not_ready");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_you_know_my_reputation");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_zack_allen");
        // B5-0301: AGENDA_WIN batch (15 cards, printed text from the designated SoT).
        CHARACTER_BEHAVIOUR_REFERENCES.add("agenda_a_rising_power");
        CHARACTER_BEHAVIOUR_REFERENCES.add("agenda_as_it_was_meant_to_be");
        CHARACTER_BEHAVIOUR_REFERENCES.add("agenda_defense_in_depth");
        CHARACTER_BEHAVIOUR_REFERENCES.add("agenda_forced_evolution");
        CHARACTER_BEHAVIOUR_REFERENCES.add("agenda_higher_calling");
        CHARACTER_BEHAVIOUR_REFERENCES.add("agenda_imperialism");
        CHARACTER_BEHAVIOUR_REFERENCES.add("agenda_infiltrate_and_exploit");
        CHARACTER_BEHAVIOUR_REFERENCES.add("agenda_leading_the_races");
        CHARACTER_BEHAVIOUR_REFERENCES.add("agenda_maintain_the_peace");
        CHARACTER_BEHAVIOUR_REFERENCES.add("agenda_meddling_with_others");
        CHARACTER_BEHAVIOUR_REFERENCES.add("agenda_order_above_all");
        CHARACTER_BEHAVIOUR_REFERENCES.add("agenda_seizing_advantage");
        CHARACTER_BEHAVIOUR_REFERENCES.add("agenda_strength_in_adversity");
        CHARACTER_BEHAVIOUR_REFERENCES.add("agenda_support_of_the_mighty");
        CHARACTER_BEHAVIOUR_REFERENCES.add("agenda_the_hope_of_peace");

        // B5-0302: COST_MODIFIER batch (6 cards, printed text from the designated SoT).
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_babylon5_unrest");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_dhaliri");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_fixed_in_their_ways");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_hour_of_the_wolf");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_mr_adams");

        // B5-0306: reclassified R-06 misroutes (25 ids).
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_centauri_telepath");
        CHARACTER_BEHAVIOUR_REFERENCES.add("fleet_colonial_centauri");
        CHARACTER_BEHAVIOUR_REFERENCES.add("fleet_colonial_human");
        CHARACTER_BEHAVIOUR_REFERENCES.add("fleet_colonial_minbari");
        CHARACTER_BEHAVIOUR_REFERENCES.add("fleet_colonial_narn");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_dan_randall");
        CHARACTER_BEHAVIOUR_REFERENCES.add("fleet_drazi_sunhawk");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_durog");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_durlan");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_gdrog");
        CHARACTER_BEHAVIOUR_REFERENCES.add("fleet_homeworld_centauri");
        CHARACTER_BEHAVIOUR_REFERENCES.add("fleet_homeworld_human");
        CHARACTER_BEHAVIOUR_REFERENCES.add("fleet_homeworld_minbari");
        CHARACTER_BEHAVIOUR_REFERENCES.add("fleet_homeworld_narn");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_jadoc");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_lord_kiro");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_lord_valo");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_lyndisty");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_mary_ann_cramer");
        CHARACTER_BEHAVIOUR_REFERENCES.add("fleet_picket_centauri");
        CHARACTER_BEHAVIOUR_REFERENCES.add("fleet_picket_human");
        CHARACTER_BEHAVIOUR_REFERENCES.add("fleet_picket_minbari");
        CHARACTER_BEHAVIOUR_REFERENCES.add("fleet_picket_narn");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_sandra_hiroshi");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_talia_winters");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_soul_hunter");

        // B5-0298: CONFLICT_VARIANT batch (38 cards, printed text from the designated SoT).
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_a_brighter_future");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_alliance");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_attacking_pawns");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_black_market");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_blockade");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_campaign_for_support");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_compatible_goals");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_complete_support");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_consolidated_position");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_court_the_rebellious");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_crusade");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_demonstrative_victory");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_establish_base");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_extreme_sanction");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_forced_impairment");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_free_the_souls");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_humanitarian_aid");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_hunter_prey");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_immortality_serum");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_muddy_the_waters");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_nakalen_feeder");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_neutrality_treaty");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_non_aggression_pact");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_parliament_of_dreams");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_peacekeeping");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_precision_strike");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_psi_attack");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_psi_interrogation");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_purge_the_disloyal");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_rally_the_people");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_saber_rattling");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_shadow_assault");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_sponsor_rebels");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_technological_espionage");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_temptations");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_terrorist_bombings");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_the_great_machine");
        CHARACTER_BEHAVIOUR_REFERENCES.add("conf_witness_protection");

        // B5-0299: RESTRICTION batch (26 cards, printed text from the designated SoT).
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_disaffected_centauri");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_disaffected_human");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_disaffected_minbari");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_disaffected_narn");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_disgrace");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_emperor_turhan");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_fleets_on_the_border");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_forces_collide");
        CHARACTER_BEHAVIOUR_REFERENCES.add("fleet_garrison_centauri");
        CHARACTER_BEHAVIOUR_REFERENCES.add("fleet_grey_council_fleet");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_isolated");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_isolationism");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_lockdown");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_nightmares");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_no_escape");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_overworked");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_personal_protection");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_planetary_defenses");
        CHARACTER_BEHAVIOUR_REFERENCES.add("fleet_reserve_human");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_secondary_control");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_senator_voudreau");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_sneak_attack");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_subliminal_influence");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_the_opposition_rises");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_vendetta");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_war_by_popular_decree");

        // B5-0303: BESPOKE batch (6 cards, printed text from the designated SoT).
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_carpe_diem");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_chrysalis");
        CHARACTER_BEHAVIOUR_REFERENCES.add("char_elric");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_enrage");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_seduction");
        CHARACTER_BEHAVIOUR_REFERENCES.add("group_spin_doctors");

        // B5-0300: DECK_HAND batch (20 cards, printed text from the designated SoT).
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_combat_experience");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_develop_relationship");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_grievance");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_harvest_souls");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_learning_experience");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_news_of_defeat");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_older_but_wiser");
        CHARACTER_BEHAVIOUR_REFERENCES.add("aftermath_skeletons_in_the_closet");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_draft");
        CHARACTER_BEHAVIOUR_REFERENCES.add("enh_salvage_yard");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_chaos_reigns");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_confusion_in_chaos");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_exploration");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_knowledge_of_the_soul");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_liquidating_assets");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_meditation");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_news_of_galactic_import");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_recalled_to_service");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_unrecognized_data");
        CHARACTER_BEHAVIOUR_REFERENCES.add("event_what_do_you_want");
    }
    /** B5-0004 / WP-03: Deluxe-only ambassador text changes (D5 Deluxe-governs).
     *  These five ids have no Premiere behaviour table entry because their
     *  Premiere text differs - the Deluxe text is the governed form (D5). */
    public static final Set<String> DELUXE_CHARACTER_EFFECTS =
            new HashSet<String>();
    static {
        DELUXE_CHARACTER_EFFECTS.add("de_char_adira_tyree");
        DELUXE_CHARACTER_EFFECTS.add("de_char_delenn");
        DELUXE_CHARACTER_EFFECTS.add("de_char_gkar");
        DELUXE_CHARACTER_EFFECTS.add("de_char_jeffrey_sinclair");
        DELUXE_CHARACTER_EFFECTS.add("de_char_londo_mollari");
    }

    // ── Canonical-key routing helpers (CardIdNamespaceGuard.canonicalKey) ───────

    /** Exact-first, canonical-fallback lookup for a Map. If the exact id is
     *  absent, retries with the id's canonical key (id minus the `de_` prefix,
     *  per CardIdNamespaceGuard.canonicalKey). This collapses unchanged-text
     *  Premiere/Deluxe twin literals without keeping both in the table, while
     *  Deluxe-only entries (kept exact) still win the exact-first pass. */
    static <V> V lookupMap(Map<String, V> m, String id) {
        if (id == null) return null;
        V v = m.get(id);
        if (v != null) return v;
        return m.get(CardIdNamespaceGuard.canonicalKey(id));
    }

    /** Exact-first, canonical-fallback membership test for a Set. Mirrors
     *  lookupMap: exact id first, then canonical key. */
    static boolean lookupSet(Set<String> s, String id) {
        if (id == null) return false;
        if (s.contains(id)) return true;
        return s.contains(CardIdNamespaceGuard.canonicalKey(id));
    }

    /**
     * B5-0004 / WP-03: collects every card id the behaviour tables reference by
     * scanning all static Map and Set fields in this class. Replaces the former
     * hardcoded 10-id list (which drifted from the tables): this scan can never
     * disagree with the literals it walks.
     *
     * B5-0104: aftermath slugs now converge — canonicalKey strips `de_` then maps
     * `am_` back to `aftermath_`, so both printings share one canonical key. Only
     * Premiere literals are kept for unchanged-text twins; Deluxe-only entries
     * (de_conf_bio_weapon_discovery, de_agenda_servants_of_order,
     * de_agenda_total_war, and the 5 de_char_* ambassadors) are kept exact.
     */
    public static Set<String> behaviourReferences() {
        Set<String> out = new TreeSet<String>();
        scanKeys(out, WAIVER_EFFECTS);
        scanKeys(out, MULTI_SIDE_CONFLICT_IDS);
        scanKeys(out, EVENT_INFLUENCE);
        scanKeys(out, EVENT_DRAW);
        scanKeys(out, EVENT_ALL_INFLUENCE);
        scanKeys(out, CONFLICT_LOSER_INFLUENCE);
        scanKeys(out, CONFLICT_LOSER_DISCARD);
        scanKeys(out, CONFLICT_WINNER_STEAL);
        scanKeys(out, AGENDA_ROUND_INFLUENCE);
        scanKeys(out, AGENDA_DIPLOMACY_WIN);
        scanKeys(out, AGENDA_FLEET_PLUS1);
        scanKeys(out, AGENDA_BANS_DIPLOMACY_AFTERMATH);
        scanKeys(out, ENH_LOCATION_INCOME);
        scanKeys(out, AGENDA_MARK_GRANTS);
        scanKeys(out, GROUP_MARK_GRANTS);
        scanKeys(out, ENHANCEMENT_MARK_GRANTS);
        scanKeys(out, EVENT_MARK_GRANTS);
        scanKeys(out, CHARACTER_BEHAVIOUR_REFERENCES);
        scanKeys(out, DELUXE_CHARACTER_EFFECTS);
        scanKeys(out, AFTERMATH_NEGOTIATED_SURRENDER);
        scanKeys(out, AFTERMATH_DIPLOMATIC_ADVANTAGE);
        scanKeys(out, AFTERMATH_UNITED_FRONT);
        scanKeys(out, AFTERMATH_DRAW_TWO_INTRIGUE);
        scanKeys(out, AFTERMATH_HIDDEN_AGENT);
        scanKeys(out, AFTERMATH_REFUGEES);
        scanKeys(out, AFTERMATH_RISE_TO_POWER);
        scanKeys(out, AFTERMATH_WAR_HERO);
        scanKeys(out, AFTERMATH_APPROVAL_OF_THE_GREY);
        scanKeys(out, AFTERMATH_FOCUS_YOUR_EFFORTS);
        scanKeys(out, AFTERMATH_GLORY);
        scanKeys(out, AFTERMATH_RETRIBUTION);
        scanKeys(out, AFTERMATH_REVERSE_ADVANCES);
        scanKeys(out, AFTERMATH_OPPONENT_LOSE_ONE_INF);
        scanKeys(out, AFTERMATH_OPPONENT_LOSE_TWO_INF);
        scanKeys(out, AFTERMATH_CRISIS_OF_SELF);
        scanKeys(out, AFTERMATH_HEAL_FACE_DOWN);
        scanKeys(out, AFTERMATH_BATTLE_TESTED);
        scanKeys(out, AFTERMATH_RESCUE);
        scanKeys(out, AFTERMATH_MARTYR);
        scanKeys(out, DISCARD_ON_HEAL);
        scanKeys(out, BONUS_FLOORS);
        scanKeys(out, MERCENARY_FIXTURE_INFLUENCE);
        scanKeys(out, DAMAGE_ON_ATTACK);
        return out;
    }

    private static void scanKeys(Set<String> out, Map m) {
        for (Iterator it = m.keySet().iterator(); it.hasNext();) {
            out.add(String.valueOf(it.next()));
        }
    }

    private static void scanKeys(Set<String> out, Set s) {
        for (Iterator it = s.iterator(); it.hasNext();) {
            out.add(String.valueOf(it.next()));
        }
    }
}
