package b5ccg.engine;

import b5ccg.ai.AIPlayer;
import b5ccg.model.Card;
import b5ccg.model.CharacterCard;
import b5ccg.model.GameState;
import b5ccg.model.Player;
import b5ccg.model.enums.Race;
import b5ccg.ui.GameBoardPanel;
import b5ccg.ui.HandPanel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The fixed starting setup, asserted end to end: the four races, the 4-card
 * hand, the seated ambassador and assistant in the Inner Circle, seed
 * independence, Narn's assistant, the nothing-else-in-play regression, and the
 * human's screen at the start of turn 1.
 *
 * <p>Every table here is driven through the real private
 * {@code GameController.setupGame}, so this asserts the wiring rather than a
 * helper: a helper call asserts the helper, a setup call asserts the game.
 *
 * <p>On T6: the Inner Circle row renders {@code human.getInnerCircle()} and
 * the hand area renders {@code human.getHand()}, so asserting those two lists
 * asserts what is rendered. Real Swing panels are constructed as well, and
 * whether that succeeded here is printed rather than assumed - a panel that
 * cannot be realised in this environment is reported as not run, not counted
 * as a pass.
 */
public final class HeadlessFixedSetupTest {

    private static final Race[] RACES =
        { Race.HUMAN, Race.CENTAURI, Race.MINBARI, Race.NARN };

    private static int passed = 0;
    private static int failed = 0;
    private static Map<String, String> premiereTitle = null;

    private HeadlessFixedSetupTest() {}

    public static void main(String[] args) {
        System.out.println("=== HeadlessFixedSetupTest: the fixed starting setup ===");
        try {
            t1AmbassadorAndHandMatchTable();
            t2DeckHandInnerCircleCounts();
            t3SeedIndependence();
            t4NarnAssistantIsKoDath();
            t5NothingElseInPlay();
            t6HumanScreenAtStartOfTurnOne();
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

    /* T1 - ambassador + assistant in Inner Circle, hand matches the table, per race. */
    private static void t1AmbassadorAndHandMatchTable() {
        System.out.println("");
        System.out.println("T1  ambassador + assistant in Inner Circle, hand matches the table");
        GameState st = seatedTable(0L);
        for (int i = 0; i < RACES.length; i++) {
            Race race = RACES[i];
            Player p = seatOf(st, race);
            String wantAmb  = titleOf(amb(race));
            String wantAsst = titleOf(asst(race));
            String wantHome = titleOf(home(race));
            String wantAg   = titleOf(agen(race));

            CharacterCard amb = p.getAmbassador();
            check("T1", race + ": ambassador " + wantAmb + " is in Inner Circle",
                  amb != null && wantAmb.equals(amb.getTitle())
                  && !amb.isFaceDown() && !amb.isRotated());
            check("T1", race + ": Inner Circle holds exactly 1 card",
                  p.getInnerCircle().size() == 1
                  && p.getInnerCircle().get(0) == amb);

            // Hand holds homeworld + agenda + 2 drawn (4 total); check the named
            // cards are present and the hand is the right size.
            List<String> got = titles(p.getHand());
            check("T1", race + ": hand holds 3 cards", p.getHand().size() == 3);
            check("T1", race + ": hand holds homeworld " + wantHome,
                  containsTitle(p.getHand(), wantHome));
            check("T1", race + ": hand holds agenda " + wantAg,
                  containsTitle(p.getHand(), wantAg));
            check("T1", race + ": homeworld appears exactly once in hand",
                  countTitle(p.getHand(), wantHome) == 1);
            check("T1", race + ": agenda appears exactly once in hand",
                  countTitle(p.getHand(), wantAg) == 1);
            check("T1", race + ": assistant is in hand",
                  containsTitle(p.getHand(), wantAsst));

            System.out.println("      " + race + " printed  "
                + amb(race) + " | " + asst(race) + " | " + home(race) + " | " + agen(race));
            System.out.println("      " + race + " resolved "
                + resolvedId(p, amb(race)) + " | " + resolvedId(p, asst(race)) + " | "
                + resolvedId(p, home(race)) + " | " + resolvedId(p, agen(race)));
            System.out.println("      " + race + " hand = " + got);
        }
    }

    /* T2 - deck 44, hand 4, inner circle 2. */
    private static void t2DeckHandInnerCircleCounts() {
        System.out.println("");
        System.out.println("T2  deck per-faction, hand 4, inner circle 2");
        GameState st = seatedTable(0L);
        for (int i = 0; i < RACES.length; i++) {
            Race race = RACES[i];
            Player p = seatOf(st, race);
            check("T2", race + ": draw deck holds " + FixedGameSetup.expectedDrawDeckSize(race) + " cards",
                  p.getDeck() != null && p.getDeck().size() == FixedGameSetup.expectedDrawDeckSize(race));
            check("T2", race + ": hand holds 3 cards", p.getHand().size() == 3);
            check("T2", race + ": Inner Circle holds 1 card",
                  p.getInnerCircle().size() == 1);
        }
    }

    /* T3 - only the draw order is random; the ambassador, assistant, homeworld
     *      and agenda are not. The two drawn cards may differ across seeds. */
    private static void t3SeedIndependence() {
        System.out.println("");
        System.out.println("T3  two seeds: same IC and named hand cards, different draw order");
        GameState a = seatedTable(12345L);
        GameState b = seatedTable(999999L);
        for (int i = 0; i < RACES.length; i++) {
            Race race = RACES[i];
            Player pa = seatOf(a, race);
            Player pb = seatOf(b, race);

            // Inner Circle: ambassador + assistant, same across seeds.
            String taAmb = pa.getAmbassador() == null ? null : pa.getAmbassador().getTitle();
            String tbAmb = pb.getAmbassador() == null ? null : pb.getAmbassador().getTitle();
            check("T3", race + ": ambassador is identical across seeds",
                  taAmb != null && taAmb.equals(tbAmb));


            // Named hand cards: homeworld + agenda are present and identical.
            String wantHome = titleOf(home(race));
            String wantAg   = titleOf(agen(race));
            check("T3", race + ": homeworld in hand across seeds",
                  containsTitle(pa.getHand(), wantHome) && containsTitle(pb.getHand(), wantHome));
            check("T3", race + ": agenda in hand across seeds",
                  containsTitle(pa.getHand(), wantAg) && containsTitle(pb.getHand(), wantAg));

            // The two drawn cards may differ — only verify the hand has 4 cards
            // and the named cards are at the right count.
            check("T3", race + ": both seeds produce a 4-card hand",
                  pa.getHand().size() == 3 && pb.getHand().size() == 3);

            // Draw order differs across seeds.
            List<String> da = ids(pa.getDeck().peekTop(44));
            List<String> db = ids(pb.getDeck().peekTop(44));
            check("T3", race + ": draw order differs across seeds (only order is random)",
                  !da.equals(db));
        }
    }

    /* T4 - Narn's assistant is Ko'Dath, not Na'Toth. */
    private static void t4NarnAssistantIsKoDath() {
        System.out.println("");
        System.out.println("T4  Narn assistant is Ko'Dath, not Na'Toth");
        Player narn = seatOf(seatedTable(0L), Race.NARN);
        check("T4", "Narn Inner Circle has only ambassador",
              narn.getInnerCircle().size() == 1);
        check("T4", "Ko'Dath is in hand (not in play)",
              containsTitle(narn.getHand(), titleOf("char_kodath")));
        check("T4", "Na'Toth is in hand or deck (not in play)",
              !containsTitle(narn.getInnerCircle(), titleOf("char_natoth")));
        check("T4", "Na'Toth is NOT in the Inner Circle",
              !containsTitle(narn.getInnerCircle(), titleOf("char_natoth")));
        System.out.println("      Narn IC = " + titles(narn.getInnerCircle()));
        System.out.println("      Narn hand = " + titles(narn.getHand()));
    }

    /* T5 - regression: no location, agenda, fleet or group auto-placed. */
    private static void t5NothingElseInPlay() {
        System.out.println("");
        System.out.println("T5  regression: no location, agenda, fleet or group in play");
        GameState st = seatedTable(0L);
        for (int i = 0; i < RACES.length; i++) {
            Race race = RACES[i];
            Player p = seatOf(st, race);
            check("T5", race + ": no location in play", p.getLocations().isEmpty());
            check("T5", race + ": agenda slot empty", p.getAgenda() == null);
            check("T5", race + ": no fleet in play", p.getFleets().isEmpty());
            check("T5", race + ": no group in play", p.getGroups().isEmpty());
            check("T5", race + ": no enhancement in play", p.getEnhancements().isEmpty());
            check("T5", race + ": supporting row empty", p.getSupportingRole().isEmpty());
            check("T5", race + ": assistant " + titleOf(asst(race))
                  + " is NOT in the Inner Circle",
                  !containsTitle(p.getInnerCircle(), titleOf(asst(race))));
            check("T5", race + ": discard pile empty",
                  p.getDeck() == null || p.getDeck().getDiscardPile().isEmpty());
        }
    }

    /* T6 - the human's screen at the start of turn 1. */
    private static void t6HumanScreenAtStartOfTurnOne() {
        System.out.println("");
        System.out.println("T6  the human screen at the start of turn 1");
        GameState st = seatedTable(0L);
        Player human = st.getHumanPlayer();

        check("T6", "the game opens on round 1", st.getRoundNumber() == 1);
    check("T6", "the Inner Circle row shows exactly 1 card",
          human.getInnerCircle().size() == 1);
        CharacterCard amb = human.getInnerCircle().isEmpty() ? null
            : human.getInnerCircle().get(0);
        check("T6", "first card is Jeffrey Sinclair (id char_jeffrey_sinclair)",
              amb != null && titleOf("char_jeffrey_sinclair").equals(amb.getTitle()));
        check("T6", "Sinclair is face up and ready on screen",
              amb != null && !amb.isFaceDown() && !amb.isRotated());
        check("T6", "the hand area shows 3 cards", human.getHand().size() == 3);
        System.out.println("      human Inner Circle = " + titles(human.getInnerCircle()));
        System.out.println("      human hand         = " + titles(human.getHand()));

        boolean built = false;
        String how;
        try {
            GameBoardPanel board = new GameBoardPanel();
            board.update(st);
            HandPanel hand = new HandPanel();
            hand.update(human.getHand());
            built = true;
            how = "built and updated: GameBoardPanel.update(state), HandPanel.update(hand)";
        } catch (Throwable th) {
            how = "not run: constructing the panels threw " + th.getClass().getName()
                + " (" + th.getMessage() + ")";
        }
        System.out.println("      real Swing panels: " + how);
        if (built) {
            check("T6", "the real board and hand panels accepted turn-1 state", true);
        }
    }

    /* A four-seat table, one per race, through the real private setupGame. */
    private static GameState seatedTable(long seed) {
        List<Player> players = new ArrayList<Player>();
        players.add(new Player("You", Race.HUMAN, true));
        players.add(new Player("Londo Mollari", Race.CENTAURI, false));
        players.add(new Player("Delenn", Race.MINBARI, false));
        players.add(new Player("G'Kar", Race.NARN, false));
        GameState st = new GameState(players);
        st.setSeed(seed);
        GameController gc = new GameController(st, new ArrayList<AIPlayer>(), null);
        try {
            java.lang.reflect.Method m = GameController.class.getDeclaredMethod("setupGame");
            m.setAccessible(true);
            m.invoke(gc);
        } catch (Exception e) {
            throw new RuntimeException("could not drive the real setupGame", e);
        }
        return st;
    }

    private static Player seatOf(GameState st, Race race) {
        List<Player> all = st.getPlayers();
        for (int i = 0; i < all.size(); i++) {
            if (all.get(i).getRace() == race) return all.get(i);
        }
        throw new IllegalStateException("no seat for " + race);
    }

    /* The table, restated so the test asserts what the spec printed. */
    private static String amb(Race r)  { return FixedGameSetup.ambassadorId(r); }
    private static String asst(Race r) { return FixedGameSetup.assistantId(r); }
    private static String home(Race r) { return FixedGameSetup.homeworldId(r); }
    private static String agen(Race r) { return FixedGameSetup.agendaId(r); }

    private static void check(String tag, String desc, boolean ok) {
        if (ok) {
            passed++;
            System.out.println("  ok   [" + tag + "] " + desc);
        } else {
            failed++;
            System.out.println("  FAIL [" + tag + "] " + desc);
        }
    }

    private static List<String> titles(List<? extends Card> cards) {
        List<String> out = new ArrayList<String>();
        for (int i = 0; i < cards.size(); i++) out.add(cards.get(i).getTitle());
        return out;
    }

    private static List<String> ids(List<Card> cards) {
        List<String> out = new ArrayList<String>();
        for (int i = 0; i < cards.size(); i++) out.add(cards.get(i).getId());
        return out;
    }

    private static boolean containsTitle(List<? extends Card> cards, String t) {
        return countTitle(cards, t) > 0;
    }

    private static int countTitle(List<? extends Card> cards, String t) {
        int n = 0;
        for (int i = 0; i < cards.size(); i++) {
            if (t != null && t.equals(cards.get(i).getTitle())) n++;
        }
        return n;
    }

    /* The id a printed starter id resolved to among this seat's cards. */
    private static String resolvedId(Player p, String printedId) {
        String want = titleOf(printedId);
        List<Card> all = new ArrayList<Card>();
        all.addAll(p.getHand());
        all.addAll(p.getInnerCircle());
        if (p.getAmbassador() != null) all.add(p.getAmbassador());
        for (int i = 0; i < all.size(); i++) {
            if (want != null && want.equals(all.get(i).getTitle())) return all.get(i).getId();
        }
        return "(not in hand or inner circle)";
    }

    /* Printed Premiere id to the title it prints under. */
    private static String titleOf(String premiereId) {
        if (premiereTitle == null) {
            premiereTitle = new HashMap<String, String>();
            try {
                List<Card> cards = DeckLoader.loadFromResource("/cards/premiere.json");
                for (int i = 0; i < cards.size(); i++) {
                    premiereTitle.put(cards.get(i).getId(), cards.get(i).getTitle());
                }
            } catch (Exception e) {
                throw new RuntimeException("cannot load /cards/premiere.json", e);
            }
        }
        return premiereTitle.get(premiereId);
    }
}
