package b5ccg.engine;

import b5ccg.ai.AIPlayer;
import b5ccg.model.Card;
import b5ccg.model.CharacterCard;
import b5ccg.model.Conflict;
import b5ccg.model.ConflictCard;
import b5ccg.model.Deck;
import b5ccg.model.EventCard;
import b5ccg.model.FleetCard;
import b5ccg.model.GameAction;
import b5ccg.model.GameState;
import b5ccg.model.Player;
import b5ccg.model.enums.AIDifficulty;
import b5ccg.model.enums.CardSet;
import b5ccg.model.enums.ConflictType;
import b5ccg.model.enums.GamePhase;
import b5ccg.model.enums.Loyalty;
import b5ccg.model.enums.Race;
import b5ccg.model.enums.Rarity;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/**
 * B5-0161 — the human half of B5-4157's action-round join.
 *
 * <p>The AI seat joins a live conflict by ACTING: {@code AIPlayer.decideJoinSide}
 * puts {@code JOIN_CONFLICT_SUPPORT} / {@code JOIN_CONFLICT_OPPOSE} into the
 * offer list during the ACTION phase and {@code chooseAction} executes them
 * through the ordinary {@code processAction} pipeline
 * ({@code B54157ActionRoundJoinProbe} pins that half). The human seat had no
 * equivalent act. The only join window the engine opened was
 * {@code GameController.openConflictParticipation()}, whose production caller is
 * {@code resolveQueuedConflict} — i.e. AFTER the action round — and
 * {@code submitHumanAction} dropped every {@code JOIN_*} submitted outside it
 * as a stale click. So a human could never rotate a card to support or oppose
 * during the action round, while every AI seat could.
 *
 * <p>Participation is an action-round act for every player, not for AI seats
 * only: {@code RB:IV/conflict-cards} L574 (characters may rotate to support or
 * oppose during the ACTION round), {@code RB:V} L685, and the owner ruling
 * recorded in {@code docs/DECISIONS.md} under B5-0039. The asymmetry was a
 * defect, not a rule.
 *
 * <p>This probe walks the exact input the UI produces — {@code
 * controller.submitHumanAction(GameAction.joinOppose())}, submitted from outside
 * the controller thread, the shape a button click has — while a real action
 * round runs on that thread. Checks T1 and T2 are the contract; T3 and T4 are
 * the guards that stop the fix from becoming "accept any JOIN any time".
 *
 * <p>Run: {@code java -cp out b5ccg.engine.B50161ActionRoundHumanJoinProbe}
 * Exit: 0 all checks pass, 1 otherwise.
 */
public class B50161ActionRoundHumanJoinProbe {

    private static int checks = 0;
    private static int fails = 0;

    private static void check(String what, boolean ok) {
        checks++;
        if (!ok) fails++;
        System.out.println("  [B5-0161] " + what + ": " + (ok ? "PASS" : "FAIL"));
    }

    // ── fixtures ─────────────────────────────────────────────────────────────

    private static Player player(String name, Race f, boolean human) {
        Player p = new Player(name, f, human);
        CharacterCard amb = new CharacterCard("amb_" + name, "Amb " + name,
                "CHARACTER_" + f, Rarity.FIXED, Loyalty.fromRace(f), CardSet.PREMIERE,
                "x", "text", 3, 3, 3, 3, true);
        p.setAmbassador(amb);
        p.getInnerCircle().add(amb);
        List<Card> filler = new ArrayList<Card>();
        for (int i = 0; i < 10; i++) {
            filler.add(new EventCard("deck_" + name + "_" + i, "Deck " + i,
                    "EVENT", Rarity.COMMON, Loyalty.ANY, CardSet.PREMIERE, "x", "text"));
        }
        p.setDeck(new Deck(filler));
        return p;
    }

    private static CharacterCard chr(String id) {
        return new CharacterCard(id, id, "CHARACTER_NARN", Rarity.RARE, Loyalty.NARN,
                CardSet.PREMIERE, "x", "text", 2, 2, 0, 1, false);
    }

    private static FleetCard fleet(String id) {
        FleetCard f = new FleetCard(id, id, "FLEET", Rarity.COMMON, Loyalty.ANY,
                CardSet.PREMIERE, "x", "text", 3);
        f.setFleetClass("LINE");
        return f;
    }

    /** A conflict whose only deal is diplomatic influence -- no fleets, no war. */
    private static Conflict conflict(Player initiator) {
        ConflictCard card = new ConflictCard("b50161_conflict",
                "Action-Round Join Try", "CONFLICT_DIPLOMACY", Rarity.COMMON,
                Loyalty.ANY, CardSet.PREMIERE, "x", "text",
                ConflictType.DIPLOMACY, 1);
        Conflict c = new Conflict(card, initiator);
        if (initiator.getAmbassador() != null && !initiator.getAmbassador().isFaceDown()) {
            c.commitCard(initiator, initiator.getAmbassador(), true);
        }
        return c;
    }

    private static GameState state(Player... players) {
        List<Player> ps = new ArrayList<Player>();
        for (Player p : players) ps.add(p);
        GameState s = new GameState(ps);
        for (Player p : players) p.setGameState(s);
        return s;
    }

    /** Every seat gets plain characters and a fleet so the AI has legal offers. */
    private static void kit(GameState st) {
        for (Player p : st.getPlayers()) {
            p.getHand().clear();
            p.getSupportingRole().clear();
            p.getLocations().clear();
            p.getGroups().clear();
            p.getEnhancements().clear();
            p.setAgenda(null);
            p.addCharacter(chr(p.getName() + "_c"));
            p.addFleet(fleet(p.getName() + "_f"));
        }
    }

    private static List<AIPlayer> ais(GameState st) {
        List<AIPlayer> out = new ArrayList<AIPlayer>();
        for (Player p : st.getPlayers()) out.add(new AIPlayer(p, AIDifficulty.MEDIUM));
        return out;
    }

    private static GameController controller(GameState st) {
        return new GameController(st, ais(st), new GameStateCallback() {
            public void accept(GameState gs) { }
        });
    }

    /**
     * Runs runActionPhase on its own thread and answers the human window from
     * outside, the shape a real UI click has. The driver answers until the
     * round RETURNS, not until the window is open: the window is a question the
     * round asks, and a loop on "is it open yet" submits into a state the round
     * has not reached.
     */
    private static boolean runWithHuman(final GameController gc,
                                        final List<GameAction> script) throws Exception {
        Thread t = new Thread(new Runnable() {
            public void run() {
                try {
                    Method m = GameController.class.getDeclaredMethod("runActionPhase");
                    m.setAccessible(true);
                    m.invoke(gc);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        t.start();
        int guard = 0;
        boolean answered = false;
        while (t.isAlive() && guard < 600) {
            if (gc.isWaitingForHuman()) {
                GameAction a = script.isEmpty() ? GameAction.pass() : script.remove(0);
                gc.submitHumanAction(a);
                answered = true;
            }
            Thread.sleep(10L);
            guard++;
        }
        t.join(4000L);
        check("the human action window was answered and the round returned",
              answered && !t.isAlive());
        return answered && !t.isAlive();
    }

    private static void setWaitingForHuman(GameController gc, boolean v) throws Exception {
        Field f = GameController.class.getDeclaredField("waitingForHuman");
        f.setAccessible(true);
        f.setBoolean(gc, v);
    }

    /** The active round's ACTION phase, a live conflict, and a human whose turn it is. */
    private static GameState actionRoundFixture(Player human, Player ai) {
        GameState st = state(human, ai);
        kit(st);
        new RulesEngine().startRound(st);
        st.setPhase(GamePhase.ACTION);
        return st;
    }

    // ── T1: the reported asymmetry -- the human joins during the ACTION round ─
    private static void testHumanJoinsInActionRound() throws Exception {
        System.out.println("== T1: human rotates to OPPOSE during the ACTION round ==");
        Player human = player("ArjHuman", Race.NARN, true);
        Player ai    = player("ArjAi", Race.MINBARI, false);
        GameState st = actionRoundFixture(human, ai);
        Conflict cf = conflict(ai);
        st.setActiveConflict(cf);

        GameController gc = controller(st);
        List<GameAction> script = new ArrayList<GameAction>();
        script.add(GameAction.joinOppose());     // the click under test
        runWithHuman(gc, script);

        check("T1: the human became a participant of the live conflict "
              + "(the join was swallowed before B5-0161)",
              cf.getParticipants().contains(human));
        check("T1: the human is on the OPPOSE side",
              cf.isOpposing(human) && !cf.isSupporting(human));
        check("T1: the join spent the human's action, so it is an act not a gift",
              human.getActionsLeft() == 0);
        check("T1: the conflict is still in play for the Resolution round "
              + "(the action round never resolves it)",
              st.getActiveConflict() == cf && !cf.isResolved());
    }

    // ── T2: the decline path -- PASS in the same window (B5-0162 reused) ──────
    private static void testHumanDeclinesWithPass() throws Exception {
        System.out.println("== T2: human declines the action-round join with PASS ==");
        Player human = player("ArjPass", Race.NARN, true);
        Player ai    = player("ArjPassAi", Race.MINBARI, false);
        GameState st = actionRoundFixture(human, ai);
        Conflict cf = conflict(ai);
        st.setActiveConflict(cf);

        GameController gc = controller(st);
        runWithHuman(gc, new ArrayList<GameAction>());   // driver passes every window

        check("T2: the human never joined", !cf.getParticipants().contains(human));
        check("T2: the human's action was not spent by a decline",
              human.getActionsLeft() > 0);
        check("T2: the conflict is untouched by the decline",
              st.getActiveConflict() == cf && cf.getParticipants().size() == 1);
    }

    // ── T3: the stale-click guard survives the fix ───────────────────────────
    private static void testJoinOutsideTheWindowIsStillDropped() throws Exception {
        System.out.println("== T3: a JOIN submitted while nobody is asking is still dropped ==");
        Player human = player("ArjStale", Race.NARN, true);
        Player ai    = player("ArjStaleAi", Race.MINBARI, false);
        GameState st = actionRoundFixture(human, ai);
        Conflict cf = conflict(ai);
        st.setActiveConflict(cf);

        GameController gc = controller(st);
        // No runActionPhase, so no window is open: this is the double click the
        // original guard exists for.
        gc.submitHumanAction(GameAction.joinSupport());
        Thread.sleep(50L);

        check("T3: no window open, no join taken", !cf.getParticipants().contains(human));
        check("T3: the stale click did not consume an action",
              human.getActionsLeft() > 0);
    }

    // ── T4: an illegal action-round join is still refused ────────────────────
    private static void testPassedSeatCannotJoin() throws Exception {
        System.out.println("== T4: a seat that has passed cannot join with its action ==");
        Player human = player("ArjPassed", Race.NARN, true);
        Player ai    = player("ArjPassedAi", Race.MINBARI, false);
        GameState st = actionRoundFixture(human, ai);
        Conflict cf = conflict(ai);
        st.setActiveConflict(cf);
        human.setPassed(true);

        GameController gc = controller(st);
        // Open the human action window directly: the invariant under test is
        // that a join which fails canJoinConflict is not taken AS the action,
        // so the window must stay open for a later legal answer.
        setWaitingForHuman(gc, true);
        gc.submitHumanAction(GameAction.joinOppose());
        Thread.sleep(50L);

        check("T4: the passed seat did not join", !cf.getParticipants().contains(human));
        check("T4: the refused join left the window open for a legal answer",
              gc.isWaitingForHuman());
    }

    public static void main(String[] args) throws Exception {
        System.out.println("B5-0161: the human ACTION-round conflict join");
        testHumanJoinsInActionRound();
        testHumanDeclinesWithPass();
        testJoinOutsideTheWindowIsStillDropped();
        testPassedSeatCannotJoin();
        System.out.println();
        if (fails == 0) {
            System.out.println("B5-0161 PROBE PASSED (" + checks + " checks)");
        } else {
            System.out.println("B5-0161 PROBE FAILED (" + fails + " of " + checks + ")");
            System.exit(1);
        }
    }
}
