package b5ccg.engine;

import b5ccg.model.*;
import b5ccg.model.enums.*;

import java.util.*;

/**
 * B5-0281 (surface 1): TARGET_RACE_INFLUENCE_LOSS enforcement probe for
 * conf_gunboat_diplomacy. On a successful (contested) conflict, players of
 * the target race each lose 1 influence.
 */
public class HeadlessTargetRaceInfluenceLossProbe {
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

    private static CharacterCard amb(String id, int leadership, Player owner) {
        CharacterCard c = new CharacterCard(id, "Amb", "CHARACTER_" + owner.getRace().name(),
                Rarity.FIXED, Loyalty.fromRace(owner.getRace()), CardSet.PREMIERE, "x", "text",
                0, 0, 0, leadership, true);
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

    public static void main(String[] args) {
        System.out.println("=== B5-0281 TARGET_RACE_INFLUENCE_LOSS probe ===");
        RulesEngine engine = new RulesEngine();

        Player init = new Player("Init-TRL", Race.HUMAN, false);
        Player opp = new Player("Opp-TRL", Race.NARN, false);
        GameState g = state(init, opp);

        CharacterCard amb1 = amb("init-amb-trl", 0, init);
        CharacterCard amb2 = amb("opp-amb-trl", 0, opp);
        FleetCard fle1 = fleet("init-fleet-trl", 3, init);   // margin 3 -> reward 0
        FleetCard fle2 = fleet("opp-fleet-trl", 0, opp);

        ConflictCard cc = new ConflictCard("conf_gunboat_diplomacy", "Gunboat Diplomacy",
                "CONFLICT_MILITARY", Rarity.COMMON, Loyalty.HUMAN, CardSet.PREMIERE,
                "x", "If successful, players of that race lose 1 influence",
                ConflictType.MILITARY, 0);
        Conflict c = new Conflict(cc, init, opp);
        c.commitCard(init, amb1, true);
        c.commitCard(init, fle1, true);
        c.commitCard(opp, amb2, true);
        c.commitCard(opp, fle2, true);
        g.setActiveConflict(c);

        int initBefore = init.getInfluence();
        int oppBefore = opp.getInfluence();

        Player winner = engine.resolveConflict(c, g);

        check("winner is initiator (success)", winner == init);
        check("target race player lost 1 influence",
                opp.getInfluence() == oppBefore - 1);
        check("initiator influence unchanged by target-race loss",
                init.getInfluence() == initBefore); // margin 3 -> reward 0

        System.out.println("  checks=" + checks + ", failed=" + failed);
        if (failed > 0) System.exit(1);
        System.exit(0);
    }
}