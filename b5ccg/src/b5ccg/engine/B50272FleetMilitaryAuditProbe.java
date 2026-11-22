package b5ccg.engine;

import b5ccg.model.Card;
import b5ccg.model.CharacterCard;
import b5ccg.model.Conflict;
import b5ccg.model.ConflictCard;
import b5ccg.model.Deck;
import b5ccg.model.EventCard;
import b5ccg.model.FleetCard;
import b5ccg.model.GameState;
import b5ccg.model.Player;
import b5ccg.model.Participation;
import b5ccg.model.enums.CardSet;
import b5ccg.model.enums.ConflictType;
import b5ccg.model.enums.GamePhase;
import b5ccg.model.enums.Loyalty;
import b5ccg.model.enums.Race;
import b5ccg.model.enums.Rarity;
import b5ccg.model.enums.WarKind;
import java.util.ArrayList;
import java.util.List;

/**
 * B5-0272 — Fleet + military-conflict + participation end-to-end wiring audit.
 *
 * Standalone CLI probe (exit 0 on all-pass, 1 on any failure). Measurement
 * only: no game-logic edits, no card-data edits.
 *
 * Builds one card-initiated MILITARY conflict and one race-target WAR
 * conflict, commits a led fleet and an unled fleet, asserts the military
 * totals and the support/oppose side totals, and asserts a third player is
 * refused by canJoinConflict for a restricted conflict but accepted for an
 * open one.
 */
public class B50272FleetMilitaryAuditProbe {

    private static int checks = 0;
    private static int fails = 0;

    public static void main(String[] args) throws Exception {
        scenarioCardInitiatedMilitaryConflict();
        scenarioRaceTargetWarConflict();
        scenarioCanJoinConflictRefusalAndAcceptance();

        System.out.println();
        if (fails == 0) {
            System.out.println("B5-0272 PROBE PASSED (all fleet/military/participation scenarios)");
        } else {
            System.out.println("B5-0272 PROBE FAILED: " + fails + " check(s)");
            System.exit(1);
        }
    }

    // ── Scenario A: card-initiated MILITARY conflict, led + unled fleet ───────

    private static void scenarioCardInitiatedMilitaryConflict() throws Exception {
        System.out.println("== A: card-initiated MILITARY conflict, led fleet + unled fleet ==");
        RulesEngine rules = new RulesEngine();

        Player narn  = player("Narn",  Race.NARN);
        Player min   = player("Minbari", Race.MINBARI);
        Player initi = player("Centauri", Race.CENTAURI); // initiator, commits nothing
        GameState st = state(narn, min, initi);

        // NARN leads a fleet (military 4) with a leader (leadership 3)
        FleetCard ledFleet = fleet("narn_led_fleet", "Narn Led Fleet", Race.NARN, 4);
        narn.getFleets().add(ledFleet);
        CharacterCard leader = character("narn_leader", "Narn Leader", Race.NARN, 3);
        narn.getInnerCircle().add(leader);
        rules.executeLeadFleet(narn, leader, ledFleet, st);
        check("A leader rotated and fleet linked (narn_led_fleet)",
                leader.isRotated() && ledFleet.getLeader() == leader);

        // MINBARI commits an unled fleet (military 3) to opposition
        FleetCard unledFleet = fleet("min_unled_fleet", "Minbari Unled Fleet", Race.MINBARI, 3);
        min.getFleets().add(unledFleet);

        Conflict mil = new Conflict(militaryConflictCard("mil_conflict", "Military Conflict"), initi);
        boolean narnCommit = mil.commitCard(narn, ledFleet, true);
        check("A led fleet commits to support (id=narn_led_fleet side=support)", narnCommit);
        boolean minCommit = mil.commitCard(min, unledFleet, false);
        check("A unled fleet commits to opposition (id=min_unled_fleet side=opposition)", minCommit);

        int ledMil = ledFleet.getPrimaryStatValue(ConflictType.MILITARY);
        int unledMil = unledFleet.getPrimaryStatValue(ConflictType.MILITARY);
        check("A fleet military total: id=narn_led_fleet side=support total=" + ledMil,
                mil.playerTotal(narn) == ledMil);
        check("A fleet military total: id=min_unled_fleet side=opposition total=" + unledMil,
                mil.playerTotal(min) == unledMil);
        check("A supportTotal = led fleet military (" + ledMil + ")", mil.supportTotal() == ledMil);
        check("A oppositionTotal = unled fleet military (" + unledMil + ")",
                mil.oppositionTotal() == unledMil);
        check("A initiator on support side", mil.isSupporting(initi));
        check("A narn on support side", mil.isSupporting(narn));
        check("A minbari on opposition side", mil.isOpposing(min));
    }

    // ── Scenario B: race-target WAR conflict ──────────────────────────────────

    private static void scenarioRaceTargetWarConflict() throws Exception {
        System.out.println("== B: race-target WAR conflict ==");
        RulesEngine rules = new RulesEngine();

        Player narn  = player("Narn",  Race.NARN);
        Player min   = player("Minbari", Race.MINBARI);
        Player cen   = player("Centauri", Race.CENTAURI);
        GameState st = state(narn, min, cen);
        st.getTensionMatrix().enterWar(Race.NARN, Race.MINBARI);
        st.getTensionMatrix().enterWar(Race.NARN, Race.CENTAURI);

        FleetCard narnFleet  = fleet("narn_war_fleet",  "Narn War Fleet",  Race.NARN,  5);
        FleetCard minFleet   = fleet("min_war_fleet",   "Minbari War Fleet", Race.MINBARI, 3);
        FleetCard cenFleet   = fleet("cen_war_fleet",   "Centauri War Fleet", Race.CENTAURI, 4);
        narn.getFleets().add(narnFleet);
        min.getFleets().add(minFleet);
        cen.getFleets().add(cenFleet);

        CharacterCard cenLeader = character("cen_leader", "Centauri Leader", Race.CENTAURI, 2);
        cen.getInnerCircle().add(cenLeader);
        rules.executeLeadFleet(cen, cenLeader, cenFleet, st);

        Conflict war = rules.declareWarConflict(narn, WarKind.RACE_TARGET, min, null, st);
        check("B war conflict declared", war != null && war.isWarConflict());
        check("B war conflict is MILITARY", war.getConflictType() == ConflictType.MILITARY);

        boolean cenCommit = war.commitCard(cen, cenFleet, true);
        check("B centauri led war fleet commits to support (id=cen_war_fleet side=support)", cenCommit);
        boolean minCommit = war.commitCard(min, minFleet, false);
        check("B minbari unled war fleet commits to opposition (id=min_war_fleet side=opposition)", minCommit);

        int cenMil = cenFleet.getPrimaryStatValue(ConflictType.MILITARY);
        int minMil = minFleet.getPrimaryStatValue(ConflictType.MILITARY);
        check("B fleet military total: id=cen_war_fleet side=support total=" + cenMil,
                war.playerTotal(cen) == cenMil);
        check("B fleet military total: id=min_war_fleet side=opposition total=" + minMil,
                war.playerTotal(min) == minMil);
        check("B supportTotal = centauri led war fleet military (" + cenMil + ")",
                war.supportTotal() == cenMil);
        check("B oppositionTotal = minbari unled war fleet military (" + minMil + ")",
                war.oppositionTotal() == minMil);
    }

    // ── Scenario C: canJoinConflict refusal (restricted) / acceptance (open) ─

    private static void scenarioCanJoinConflictRefusalAndAcceptance() {
        System.out.println("== C: canJoinConflict restricted-refused / open-accepted ==");

        // Restricted conflict: only INITIATOR and TARGET may join.
        Player initi = player("Initiator", Race.NARN);
        Player tgt   = player("Target",  Race.MINBARI);
        Player third = player("Third",   Race.CENTAURI);
        GameState st = state(initi, tgt, third);

        ConflictCard restrictedCard = new ConflictCard("restricted_conflict", "Restricted Conflict",
                "CONFLICT_MILITARY", Rarity.COMMON, Loyalty.ANY, CardSet.PREMIERE, "x", "text",
                ConflictType.MILITARY, 0);
        restrictedCard.setParticipation(Participation.parse("{\"players\":\"INITIATOR_TARGET\"}"));
        Conflict restricted = new Conflict(restrictedCard, initi, tgt);

        check("C initiator can join restricted conflict", restricted.canJoinConflict(initi));
        check("C target can join restricted conflict", restricted.canJoinConflict(tgt));
        check("C third player REFUSED by canJoinConflict on restricted conflict",
                !restricted.canJoinConflict(third));

        // Open conflict: no participation restrictions -> third player accepted.
        ConflictCard openCard = new ConflictCard("open_conflict", "Open Conflict",
                "CONFLICT_MILITARY", Rarity.COMMON, Loyalty.ANY, CardSet.PREMIERE, "x", "text",
                ConflictType.MILITARY, 0);
        Conflict open = new Conflict(openCard, initi);

        check("C initiator can join open conflict", open.canJoinConflict(initi));
        check("C third player ACCEPTED by canJoinConflict on open conflict",
                open.canJoinConflict(third));
    }

    // ── Helpers (mirror HeadlessWarConflictProbe / HeadlessLeadFleetScenarioProbe) ─

    private static Player player(String name, Race f) {
        Player p = new Player(name, f, false);
        CharacterCard amb = new CharacterCard("amb_" + name, "Amb " + name,
                "CHARACTER_" + f, Rarity.FIXED, Loyalty.fromRace(f), CardSet.PREMIERE, "x", "text",
                3, 3, 3, 3, true);
        p.setAmbassador(amb);
        p.getInnerCircle().add(amb);
        List<Card> filler = new ArrayList<Card>();
        for (int i = 0; i < 5; i++) {
            filler.add(new EventCard("deck_" + name + "_" + i, "Deck " + i,
                    "EVENT", Rarity.COMMON, Loyalty.ANY, CardSet.PREMIERE, "x", "text"));
        }
        p.setDeck(new Deck(filler));
        return p;
    }

    private static GameState state(Player... players) {
        List<Player> ps = new ArrayList<Player>();
        for (Player p : players) { ps.add(p); }
        GameState s = new GameState(ps);
        for (Player p : players) { p.setGameState(s); }
        s.setPhase(GamePhase.ACTION);
        return s;
    }

    private static FleetCard fleet(String id, String title, Race f, int military) {
        return new FleetCard(id, title, "FLEET", Rarity.COMMON, Loyalty.fromRace(f),
                CardSet.PREMIERE, "x", "text", military);
    }

    private static CharacterCard character(String id, String title, Race f, int leadership) {
        return new CharacterCard(id, title, "CHARACTER_" + f, Rarity.FIXED, Loyalty.fromRace(f),
                CardSet.PREMIERE, "x", "text", 2, 2, 0, leadership, false);
    }

    private static ConflictCard militaryConflictCard(String id, String title) {
        ConflictCard card = new ConflictCard(id, title, "CONFLICT_MILITARY", Rarity.COMMON,
                Loyalty.ANY, CardSet.PREMIERE, "x", "text", ConflictType.MILITARY, 0);
        card.setParticipation(Participation.parse("{\"cardTypes\":[\"FLEET\"]}"));
        return card;
    }

    private static void check(String label, boolean ok) {
        checks++;
        if (!ok) fails++;
        System.out.println("  [B5-0272] " + label + ": " + (ok ? "PASS" : "FAIL"));
    }
}
