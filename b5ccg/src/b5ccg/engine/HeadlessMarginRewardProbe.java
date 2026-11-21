package b5ccg.engine;

import b5ccg.model.*;
import b5ccg.model.enums.*;

import java.util.*;

/**
 * B5-0279: MARGIN_REWARD enforcement probe for conf_gunboat_diplomacy.
 *
 * Printed text: "you gain +1 influence if you win by 5-9, or +2 influence if
 * you win by 10 or more."
 *
 * The probe card carries influenceReward 0, so the flat path (getInfluenceReward
 * grant in resolveConflict) adds 0. The MARGIN_REWARD enforcement surface must
 * instead pay: margin below 5 -> 0, 5-9 -> +1, 10 or more -> +2.
 *
 * Red-then-green: fails on the unfixed resolveConflict (flat 0 grant for all
 * margins), passes after the margin surface is wired.
 */
public class HeadlessMarginRewardProbe {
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

    // Face-up ambassador contributing only its leadership stat.
    private static CharacterCard amb(String id, int leadership, Player owner) {
        CharacterCard c = new CharacterCard(id, "Amb", "CHARACTER_" + owner.getRace().name(),
                Rarity.FIXED, Loyalty.fromRace(owner.getRace()), CardSet.PREMIERE, "x", "text",
                0, 0, 0, leadership, true);
        c.setRotated(true);
        owner.getInnerCircle().add(c);
        owner.setAmbassador(c);
        return c;
    }

    // Committed fleet contributing its military stat.
    private static FleetCard fleet(String id, int military, Player owner) {
        FleetCard c = new FleetCard(id, "Fleet", "FLEET", Rarity.FIXED,
                Loyalty.fromRace(owner.getRace()), CardSet.PREMIERE, "x", "text", military);
        c.setOwner(owner);
        return c;
    }

    public static void main(String[] args) {
        System.out.println("=== B5-0279 MARGIN_REWARD enforcement probe ===");
        RulesEngine engine = new RulesEngine();

        // conf_gunboat_diplomacy clauses: MARGIN_REWARD(5)
        // "you gain +1 influence if you win by 5-9, or +2 influence if you win
        // by 10 or more."
        int[] margins = {0, 3, 7, 12};
        byte[] expected = {0, 0, 1, 2};

        for (int i = 0; i < margins.length; i++) {
            int margin = margins[i];
            int exp = expected[i];

            Player init = new Player("Init-M" + margin, Race.HUMAN, false);
            Player opp = new Player("Opp-M" + margin, Race.NARN, false);
            GameState g = state(init, opp);

            CharacterCard amb1 = amb("init-amb-m" + margin, 0, init);
            CharacterCard amb2 = amb("opp-amb-m" + margin, 0, opp);
            FleetCard fle1 = fleet("init-fleet-m" + margin, margin, init);
            FleetCard fle2 = fleet("opp-fleet-m" + margin, 0, opp);

            ConflictCard cc = new ConflictCard("conf_gunboat_diplomacy", "Gunboat Diplomacy",
                    "CONFLICT_MILITARY", Rarity.COMMON, Loyalty.HUMAN, CardSet.PREMIERE,
                    "x",
                    "you gain +1 influence if you win by 5-9, or +2 influence if you win by 10 or more.",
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

            check("M" + margin + ": winner is initiator", winner == init);
            check("M" + margin + ": initiator gained " + exp + " influence",
                    init.getInfluence() == initBefore + exp);
            check("M" + margin + ": opposer lost 1 (target race)", opp.getInfluence() == oppBefore - 1);

            System.out.println("  M" + margin + ": winner=" + winner.getName()
                    + ", initiator influence=" + init.getInfluence()
                    + " (was " + initBefore + ", expected +" + exp + ")");
        }

        System.out.println("  checks=" + checks + ", failed=" + failed);
        if (failed > 0) System.exit(1);
        System.exit(0);
    }
}
