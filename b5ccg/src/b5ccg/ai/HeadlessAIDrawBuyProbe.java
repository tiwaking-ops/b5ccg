package b5ccg.ai;

import b5ccg.engine.GameController;
import b5ccg.engine.GameStateCallback;
import b5ccg.engine.RulesEngine;
import b5ccg.model.*;
import b5ccg.model.enums.*;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * B5-0249 — AI seats buy extra draws with spare applied influence in the
 * DRAW phase.
 *
 * <p>Playtest: AI seats never bought extra draws at 3+ applied influence, so
 * their hands starved while the human auto-buy window (B5-0147 always-buy /
 * B5-4163 window) spent the human's pool. The human auto-buy is engine-run
 * inside {@code GameController.runDrawPhase}; this probe pins the same
 * behavior for every non-human active seat at every difficulty
 * (autoBuyCards is difficulty-agnostic, EASY included).
 *
 * <p>Fixture: two fresh non-human influence-4 seats (pool 4) with 9-card
 * decks. Seat A keeps the full pool → free draw (1) + auto-buy at 3 (1) →
 * hand 0→2, pool 4→1, deck 9→7. Seat B spends 2 into the pool first (pool 2)
 * → free draw only → hand 0→1, pool stays 2, deck 9→8. B is the negative
 * control: its numbers are identical pre- and post-fix.
 *
 * <p>Red-then-green per B5-0017: pre-fix the failing names are exactly the
 * A-side checks (hand 2 / pool 1 / cannot-buy-more / deck 7); the B-side
 * checks pass in both states.
 *
 * <p>Run: {@code java -cp out b5ccg.ai.HeadlessAIDrawBuyProbe}
 * Exit: 0 all checks pass, 1 otherwise.
 */
public class HeadlessAIDrawBuyProbe {

    private static int checks = 0;
    private static int failed = 0;

    private static void check(String label, boolean ok) {
        checks++;
        System.out.println("  [" + (ok ? "PASS" : "FAIL") + "] " + label);
        if (!ok) failed++;
    }

    // ── fixtures ─────────────────────────────────────────────────

    private static CharacterCard character(String id, boolean ambassador) {
        return new CharacterCard(id, id, "CHARACTER_NARN", Rarity.COMMON,
                Loyalty.NARN, CardSet.PREMIERE, "", "", 2, 2, 2, 2, ambassador);
    }

    private static List<Card> drawPile(int n) {
        List<Card> cards = new ArrayList<Card>();
        for (int i = 0; i < n; i++) cards.add(character("pile" + i, false));
        return cards;
    }

    /** A fresh non-human influence-4 seat (pool 4) with a 9-card deck. */
    private static Player seat(String name) {
        Player p = new Player(name, Race.NARN, false);
        CharacterCard amb = character("amb_" + name, true);
        p.setAmbassador(amb);
        p.getInnerCircle().add(amb);
        p.setDeck(new Deck(drawPile(9)));
        p.restoreAppliedPool();
        return p;
    }

    private static GameState state(Player... seats) {
        List<Player> players = new ArrayList<Player>();
        for (Player p : seats) players.add(p);
        GameState g = new GameState(players);
        for (Player p : seats) p.setGameState(g);
        return g;
    }

    /** Drive the private DRAW phase end-to-end (mandatory steps + buys). */
    private static void runDrawPhase(GameState st) {
        try {
            Method m = GameController.class.getDeclaredMethod("runDrawPhase");
            m.setAccessible(true);
            GameController ctrl = new GameController(st,
                    new ArrayList<AIPlayer>(),
                    new GameStateCallback() { public void accept(GameState gs) { } });
            m.invoke(ctrl);
        } catch (Exception e) {
            check("DB: runDrawPhase invocation successful", false);
            e.printStackTrace(System.err);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== B5 CCG AI draw-buy probe (B5-0249) ===");

        Player a = seat("dbA");              // pool 4
        Player b = seat("dbB");
        b.applyInfluence(2);                 // pool 4 → 2 (spent earlier)
        check("fixture: A starts with pool 4", a.getAppliedPool() == 4);
        check("fixture: B starts with pool 2", b.getAppliedPool() == 2);
        GameState st = state(a, b);

        runDrawPhase(st);

        // A keeps the full pool: 1 free draw + 1 auto-buy at 3 influence.
        check("DB: A drew the free card plus one bought card (hand 2)",
                a.getHand().size() == 2);
        check("DB: A's pool was charged exactly 3 (4 → 1)",
                a.getAppliedPool() == 1);
        check("DB: A's deck paid for exactly two cards (9 → 7)",
                a.getDeck().size() == 7);
        check("DB: A cannot buy more (pool below 3)",
                !new RulesEngine().canBuyMoreCards(a));
        // B spent the pool: 1 free draw, no buy (identical pre-fix).
        check("DB: B drew exactly the free card (hand 1)",
                b.getHand().size() == 1);
        check("DB: B's pool is untouched (2)",
                b.getAppliedPool() == 2);
        check("DB: B's deck paid for exactly one card (9 → 8)",
                b.getDeck().size() == 8);
        check("DB: neither seat forfeited (draw piles were never exhausted)",
                !a.hasForfeited() && !b.hasForfeited());

        System.out.println();
        if (failed == 0) {
            System.out.println("AI DRAW-BUY PROBE PASSED (" + checks + " checks)");
        } else {
            System.out.println("AI DRAW-BUY PROBE FAILED (" + failed + " of " + checks + " checks)");
        }
        System.exit(failed == 0 ? 0 : 1);
    }
}
