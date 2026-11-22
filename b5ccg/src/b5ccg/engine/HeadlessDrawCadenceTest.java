package b5ccg.engine;

import b5ccg.ai.AIPlayer;
import b5ccg.model.GameState;
import b5ccg.model.Player;
import b5ccg.model.enums.Race;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/**
 * How many cards a draw phase adds to a hand: one free card plus every
 * spare-influence auto-buy (B5-0249), at three influence per card.
 *
 * <p>Reported and reproduced: a turn added three. Two draws ran every round --
 * the engine-local "B5-1982" AFTERMATH draw of 2 (plus a discard down to 7)
 * at <code>GameController</code> line 231, then the legal Draw round card at
 * line 234. The canonical rulebook grants only the second:
 * <code>RB:IV/the-draw-round</code> step 3, "All players draw one free card".
 * No draw and no hand limit exist in the AFTERMATH round anywhere in the
 * rulebook, and docs/DECISIONS.md carried no ruling for it.
 *
 * <p>B5-0249: the Draw round's step 4 ("buy extra @3 influence each") is an
 * elective window for human seats (B5-0147 toggle, default on) and now also
 * an auto-buy for every active non-human seat with the toggle on
 * (<code>GameController.runDrawPhase</code>, after the human window). The
 * default applied pool is 4, so a fresh table buys exactly one extra card
 * (4 -> 1, cost 3) and then stops (pool 1 &lt; 3). The harness drives
 * <code>runDrawPhase</code> repeatedly on the same table and never restores
 * the pool between phases, so the first phase buys once and the rest buy
 * nothing: T1 pins 1 free + 1 buy = +2; T2 pins 8 free + 1 buy = +9.
 *
 * <p>Driven through the real private setupGame and runDrawPhase rather than a
 * helper, for the B5-2420 reason: a helper call asserts the helper, a setup
 * call asserts the wiring.
 *
 * <p>All four seats are AI seats on purpose. runDrawPhase opens a human buy
 * window and blocks in it; a table with no human seat runs straight through.
 * The cadence asserted here is per seat and does not depend on which seat is
 * human.
 */
public final class HeadlessDrawCadenceTest {

    private static final Race[] RACES =
        { Race.HUMAN, Race.CENTAURI, Race.MINBARI, Race.NARN };

    private static int passed = 0;
    private static int failed = 0;

    private HeadlessDrawCadenceTest() {}

    public static void main(String[] args) {
        System.out.println("=== HeadlessDrawCadenceTest: one free card + always-buy extras per draw phase ===");
        try {
            t1OneTurnAddsExactlyOneCard();
            t2NoHandLimitAndNothingDiscarded();
        } catch (Throwable t) {
            failed++;
            System.out.println("THREW  uncaught " + t);
            t.printStackTrace(System.out);
        }
        System.out.println("");
        System.out.println("  " + passed + " passed, " + failed + " failed");
        if (failed > 0) {
            System.out.println("FAIL");
            System.exit(1);
        }
        System.out.println("PASS");
    }

    /* T1 - one draw phase: one free card plus one auto-buy from the starting
     * applied pool (4 -> 1, cost 3), at every seat. */
    private static void t1OneTurnAddsExactlyOneCard() {
        System.out.println("");
        System.out.println("T1  one draw phase adds one free card + one auto-buy (pool 4 -> 1)");
        GameState st = seatedTable();
        List<Player> seats = st.getPlayers();

        int[] before = new int[seats.size()];
        for (int i = 0; i < seats.size(); i++) before[i] = seats.get(i).getHand().size();

        runDrawPhase(st);

        for (int i = 0; i < seats.size(); i++) {
            Player p = seats.get(i);
            int grew = p.getHand().size() - before[i];
            check("T1", "seat " + i + " (" + RACES[i] + ") grew by exactly 2 (1 free + 1 buy, was "
                  + before[i] + ", now " + p.getHand().size() + ")", grew == 2);
            check("T1", "seat " + i + " (" + RACES[i] + ") spent the spare applied influence on the buy"
                  + " (pool " + p.getAppliedPool() + ")", p.getAppliedPool() == 1);
        }
    }

    /* T2 - regression: no 7-card cap silently eating the cards it just gave.
     * Eight driven phases on the same table, pool never restored between
     * phases: the first phase buys once (4 -> 1), the other seven buy nothing
     * (pool 1 < 3). Cadence: 8 free + 1 auto-buy = 9 cards per seat. */
    private static void t2NoHandLimitAndNothingDiscarded() {
        System.out.println("");
        System.out.println("T2  eight phases: 8 free + 1 auto-buy, hand is not clamped, nothing is discarded");
        GameState st = seatedTable();
        List<Player> seats = st.getPlayers();

        int[] before = new int[seats.size()];
        for (int i = 0; i < seats.size(); i++) before[i] = seats.get(i).getHand().size();

        for (int turn = 0; turn < 8; turn++) runDrawPhase(st);

        for (int i = 0; i < seats.size(); i++) {
            Player p = seats.get(i);
            int grew = p.getHand().size() - before[i];
            check("T2", "seat " + i + " (" + RACES[i] + ") grew by exactly 9 over 8 phases"
                  + " (8 free + 1 auto-buy; was " + before[i] + ", now " + p.getHand().size() + ")",
                  grew == 9);
            check("T2", "seat " + i + " (" + RACES[i] + ") hand exceeds the old 7-card cap",
                  p.getHand().size() > 7);
            check("T2", "seat " + i + " (" + RACES[i] + ") discarded nothing from hand",
                  p.getDeck() != null && p.getDeck().getDiscardPile().isEmpty());
            int expectedDeck = FixedGameSetup.expectedDrawDeckSize(RACES[i]);
            check("T2", "seat " + i + " (" + RACES[i] + ") kept " + expectedDeck + " minus what it drew",
                  p.getDeck() != null && p.getDeck().size() == expectedDeck - 9);
        }
    }

    /* A four-seat, all-AI table, built by the real private setupGame. */
    private static GameState seatedTable() {
        List<Player> players = new ArrayList<Player>();
        for (int i = 0; i < RACES.length; i++) {
            players.add(new Player("P" + i + "-" + RACES[i], RACES[i], false));
        }
        GameState st = new GameState(players);
        GameController gc = new GameController(st, new ArrayList<AIPlayer>(), null);
        try {
            Method setup = GameController.class.getDeclaredMethod("setupGame");
            setup.setAccessible(true);
            setup.invoke(gc);
        } catch (Exception e) {
            throw new RuntimeException("could not drive the real setupGame", e);
        }
        return st;
    }

    private static void runDrawPhase(GameState st) {
        GameController gc = new GameController(st, new ArrayList<AIPlayer>(), null);
        try {
            Method draw = GameController.class.getDeclaredMethod("runDrawPhase");
            draw.setAccessible(true);
            draw.invoke(gc);
        } catch (Exception e) {
            throw new RuntimeException("could not drive the real runDrawPhase", e);
        }
    }

    private static void check(String tag, String desc, boolean ok) {
        if (ok) {
            passed++;
            System.out.println("  ok   [" + tag + "] " + desc);
        } else {
            failed++;
            System.out.println("  FAIL [" + tag + "] " + desc);
        }
    }
}
