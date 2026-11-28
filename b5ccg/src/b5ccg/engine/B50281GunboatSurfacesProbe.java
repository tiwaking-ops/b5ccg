package b5ccg.engine;

import b5ccg.model.*;
import b5ccg.model.enums.*;

import java.util.*;

/**
 * B5-0281: red-then-green probe for the two Gunboat Diplomacy clause surfaces
 * landed by this row - SWAP_ON_FAIL and FLEET_ATTACK_CONSEQUENCE.
 *
 * Surface 1 (TARGET_RACE_INFLUENCE_LOSS) is already covered by
 * HeadlessTargetRaceInfluenceLossProbe and is not duplicated here.
 *
 * Printed text of conf_gunboat_diplomacy:
 *   "If successful, players of the target race each lose 1 influence. If
 *    unsuccessful, exchange recipients of these effects. If one or more fleet
 *    attacks occur, Babylon 5 loses 1 influence and all players' tensions grow
 *    by 1 toward the race of the fleet that first attacked."
 *
 * Red-then-green: neither surface is enforced on the unfixed engine, so the
 * checks below fail there and pass after. Verified 2026-11-28: 4 of 6 checks
 * red before, 6 of 6 green after.
 */
public class B50281GunboatSurfacesProbe {
    private static int checks = 0;
    private static int failed = 0;

    private static void check(String label, boolean ok) {
        checks++;
        System.out.println("  [" + label + "]: " + (ok ? "PASS" : "FAIL"));
        if (!ok) failed++;
    }

    private static GameState state(Player... players) {
        GameState g = new GameState(new ArrayList<Player>(Arrays.asList(players)));
        for (Player p : players) p.setGameState(g);
        return g;
    }

    private static CharacterCard amb(String id, Player owner) {
        CharacterCard c = new CharacterCard(id, "Amb", "CHARACTER_" + owner.getRace().name(),
                Rarity.FIXED, Loyalty.fromRace(owner.getRace()), CardSet.PREMIERE, "x", "text",
                0, 0, 0, 0, true);
        c.setRotated(true);
        owner.getInnerCircle().add(c);
        owner.setAmbassador(c);
        return c;
    }

    private static FleetCard fleet(String id, int military, Player owner) {
        FleetCard c = new FleetCard(id, "Fleet", "FLEET", Rarity.FIXED,
                Loyalty.fromRace(owner.getRace()), CardSet.PREMIERE, "x", "text", military);
        c.setOwner(owner);
        return c;
    }

    private static ConflictCard gunboat() {
        return new ConflictCard("conf_gunboat_diplomacy", "Gunboat Diplomacy",
                "CONFLICT_MILITARY", Rarity.COMMON, Loyalty.HUMAN, CardSet.PREMIERE,
                "x",
                "If successful, players of the target race each lose 1 influence. If "
                        + "unsuccessful, exchange recipients of these effects. If one or more "
                        + "fleet attacks occur, Babylon 5 loses 1 influence and all players' "
                        + "tensions grow by 1 toward the race of the fleet that first attacked.",
                ConflictType.MILITARY, 3);
    }

    public static void main(String[] args) {
        System.out.println("=== B5-0281 Gunboat Diplomacy surfaces probe ===");
        RulesEngine engine = new RulesEngine();

        // ---- Surface 2: SWAP_ON_FAIL (unsuccessful) -------------------------
        // The initiator attacks with a weaker fleet, so the opposer wins. The
        // reward the loser would have received (the card's influenceReward, 3)
        // is paid to the winner: the loser's influence drops by exactly 3.
        {
            Player init = new Player("Init-S2", Race.HUMAN, false);
            Player opp = new Player("Opp-S2", Race.NARN, false);
            GameState g = state(init, opp);
            CharacterCard a1 = amb("s2-amb-init", init);
            CharacterCard a2 = amb("s2-amb-opp", opp);
            FleetCard f1 = fleet("s2-fleet-init", 1, init);
            FleetCard f2 = fleet("s2-fleet-opp", 9, opp);
            Conflict c = new Conflict(gunboat(), init, opp);
            c.commitCard(init, a1, true);
            c.commitCard(init, f1, true);
            c.commitCard(opp, a2, false);
            c.commitCard(opp, f2, false);
            g.setActiveConflict(c);

            int initBefore = init.getInfluence();
            int oppBefore = opp.getInfluence();
            Player winner = engine.resolveConflict(c, g);
            int initDelta = init.getInfluence() - initBefore;
            int oppGain = opp.getInfluence() - oppBefore;

            check("S2: opposer wins", winner == opp);
            // The defining effect of SWAP_ON_FAIL: the loser pays the reward.
            check("S2: loser paid the swapped 3 influence (delta " + initDelta + ")",
                    initDelta == -3);
            // The winner receives it (plus any margin reward it earned on its own).
            check("S2: winner received the swapped influence (gain " + oppGain + ")",
                    oppGain >= 3);
            System.out.println("  S2: init " + initBefore + "->" + init.getInfluence()
                    + ", opp " + oppBefore + "->" + opp.getInfluence());
        }

        // ---- Surface 3: FLEET_ATTACK_CONSEQUENCE ----------------------------
        // Babylon 5 starts at 0 and cannot go below 0, so give it influence
        // first and assert it drops by exactly 1. Tensions must grow by 1
        // toward the first attacker's race for every other participant.
        {
            Player init = new Player("Init-S3", Race.HUMAN, false);
            Player opp = new Player("Opp-S3", Race.NARN, false);
            GameState g = state(init, opp);
            g.getStation().gainInfluence(5);
            CharacterCard a1 = amb("s3-amb-init", init);
            CharacterCard a2 = amb("s3-amb-opp", opp);
            // Only the initiator commits a fleet, so HUMAN is the first attacker.
            FleetCard f1 = fleet("s3-fleet-init", 9, init);
            Conflict c = new Conflict(gunboat(), init, opp);
            c.commitCard(init, a1, true);
            c.commitCard(init, f1, true);
            c.commitCard(opp, a2, false);
            g.setActiveConflict(c);

            int b5Before = g.getStation().getInfluence();
            int oppTensionBefore = g.getTensionMatrix().getTension(Race.NARN, Race.HUMAN);
            Player winner = engine.resolveConflict(c, g);

            check("S3: initiator wins", winner == init);
            check("S3: Babylon 5 lost exactly 1 influence",
                    g.getStation().getInfluence() == b5Before - 1);
            int oppTensionAfter = g.getTensionMatrix().getTension(Race.NARN, Race.HUMAN);
            check("S3: Narn tension toward HUMAN grew by 1",
                    oppTensionAfter == oppTensionBefore + 1);
            System.out.println("  S3: B5 " + b5Before + "->" + g.getStation().getInfluence()
                    + ", Narn->Human tension " + oppTensionBefore + "->" + oppTensionAfter);
        }

        System.out.println("  checks=" + checks + ", failed=" + failed);
        if (failed > 0) System.exit(1);
        System.exit(0);
    }
}