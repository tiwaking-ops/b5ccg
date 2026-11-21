package b5ccg.engine;
import b5ccg.model.enums.Loyalty;

import b5ccg.ai.AIPlayer;
import b5ccg.model.Card;
import b5ccg.model.CharacterCard;
import b5ccg.model.Conflict;
import b5ccg.model.ConflictCard;
import b5ccg.model.FleetCard;
import b5ccg.model.GameAction;
import b5ccg.model.GameState;
import b5ccg.model.Participation;
import b5ccg.model.Player;
import b5ccg.model.enums.CardSet;
import b5ccg.model.enums.CardType;
import b5ccg.model.enums.ConflictType;
import b5ccg.model.enums.Race;
import b5ccg.model.enums.GamePhase;
import b5ccg.model.enums.Rarity;
import java.util.ArrayList;
import java.util.List;

/**
 * B5-0271 (playtest report, 2026-11-14): the human playtest hung at
 * "[R3] You may choose a side in the active conflict." with no control lit.
 *
 * <p>The shape: G'Kar initiated Limited Strike — a FLEET-only conflict with a
 * fleetSubtypes gate — against Delenn. The human seat was eligible to join
 * (RulesEngine.canJoinConflict tests player eligibility only) so
 * GameController.openConflictParticipation opened the join window and waited
 * unboundedly in waitForHumanConflictJoin. The UI, however, gates its join
 * controls on hasValidJoinCard as well, and the seat held no fleet — so the
 * Conflict Join Picker never opened, its Force Continue escape hatch was
 * unreachable, and the toolbar Pass Turn stayed dark. Every exit was dark
 * while the engine waited: the Resolution round could never end.
 *
 * <p>This probe pins the two halves of the repair:
 * <ul>
 *   <li>T1 (the report): an eligible seat with NO committable card gets no
 *       window at all — the engine skips it and logs the decline, resolution
 *       returns, the conflict resolves with the seat uncommitted. Without the
 *       fix the resolver thread never returns (the unbounded wait), so this
 *       test is red on the pre-fix tree.</li>
 *   <li>T2 (control): an eligible seat WITH a ready fleet still gets the
 *       window and can decline it with PASS (B5-0162) — the fix must not have
 *       closed the window for seats that can actually answer it.</li>
 * </ul>
 *
 * <p>Run: java b5ccg.engine.B50271JoinWindowNoCardProbe
 */
public class B50271JoinWindowNoCardProbe {

    private static int checks = 0;
    private static int fails = 0;

    private static void check(String id, String what, boolean ok) {
        checks++;
        if (!ok) fails++;
        System.out.println("  [" + id + "] " + what + ": " + (ok ? "PASS" : "FAIL"));
    }

    private static Player player(String name, Race faction, boolean human) {
        Player p = new Player(name, faction, human);
        CharacterCard amb = new CharacterCard("amb_" + name, "Ambassador",
                "CHARACTER_" + faction, Rarity.FIXED, Loyalty.fromRace(faction), CardSet.PREMIERE,
                "x", "text", 3, 3, 3, 3, true);
        p.setAmbassador(amb);
        p.getInnerCircle().add(amb);
        return p;
    }

    private static FleetCard fleet(String id, String title, Race faction) {
        return new FleetCard(id, title, "WAR", Rarity.RARE,
                Loyalty.fromRace(faction), CardSet.PREMIERE, "x", "text", 2);
    }

    /** A FLEET-only conflict — the Limited Strike shape, no subtype filter. */
    private static Conflict fleetOnlyConflict(Player initiator) {
        ConflictCard card = new ConflictCard("b50271_fleet_only",
                "Fleet-Only Strike Try", "CONFLICT_MILITARY", Rarity.COMMON,
                Loyalty.ANY, CardSet.PREMIERE, "x", "text",
                ConflictType.MILITARY, 1);
        card.setParticipation(Participation.parse(
                "{\"players\":\"ALL\",\"cardTypes\":[\"FLEET\"]}"));
        return new Conflict(card, initiator);
    }

    private static GameState state(Player human, Player initiator) {
        List<Player> players = new ArrayList<Player>();
        players.add(human);
        players.add(initiator);
        GameState st = new GameState(players);
        human.setGameState(st);
        initiator.setGameState(st);
        st.setPhase(GamePhase.CONFLICT_RESOLUTION);
        return st;
    }

    /** Drive resolveCurrentConflict on its own thread, the shape the UI drives. */
    private static Thread resolve(final GameController controller,
                                  final Throwable[] failure) {
        Thread t = new Thread(new Runnable() {
            public void run() {
                try { controller.resolveCurrentConflict(); }
                catch (Throwable e) { failure[0] = e; }
            }
        });
        t.start();
        return t;
    }

    /** True when the join window was observed open within the bound. */
    private static boolean windowObservedWithin(GameController controller, long ms)
            throws Exception {
        long deadline = System.currentTimeMillis() + ms;
        while (System.currentTimeMillis() < deadline) {
            if (controller.isWaitingForHumanConflictJoin()) return true;
            Thread.sleep(10L);
        }
        return false;
    }

    private static boolean logContains(GameState st, String fragment) {
        for (String line : st.getLog()) {
            if (line.contains(fragment)) return true;
        }
        return false;
    }

    // ── T1: the reported hang — eligible seat, no committable card ───────────
    private static void testNoCardSeatGetsNoWindow() throws Exception {
        System.out.println("== T1: eligible seat with no fleet gets NO join window ==");
        Player human     = player("NoCardHuman", Race.NARN, true);
        Player initiator = player("FleetInit",   Race.MINBARI, false);
        Conflict cf = fleetOnlyConflict(initiator);
        cf.commitCard(initiator, fleet("b50271_init_fleet", "Initiator Fleet",
                Race.MINBARI), true);
        GameState st = state(human, initiator);
        st.setActiveConflict(cf);

        GameController gc = new GameController(st, new ArrayList<AIPlayer>(),
                new GameStateCallback() {
                    public void accept(GameState s) { }
                });
        Throwable[] failure = new Throwable[1];
        Thread resolver = resolve(gc, failure);

        check("B5-0271", "T1: the join window NEVER opens for the no-card seat",
              !windowObservedWithin(gc, 500L));
        resolver.join(5000L);
        check("B5-0271", "T1: resolution returned — no unbounded wait",
              !resolver.isAlive() && failure[0] == null);
        check("B5-0271", "T1: the skip is logged as an explicit decline",
              logContains(st, "declines the conflict"));
        check("B5-0271", "T1: the conflict resolved, not abandoned open",
              st.getActiveConflict() == null);
        check("B5-0271", "T1: the human is not a participant",
              !cf.getParticipants().contains(human));
    }

    // ── T2: control — a seat that CAN commit still gets the window ───────────
    private static void testFleetSeatStillGetsWindow() throws Exception {
        System.out.println("== T2: control — seat with a ready fleet still gets the window ==");
        Player human     = player("FleetHuman", Race.NARN, true);
        Player initiator = player("FleetInit2", Race.MINBARI, false);
        human.getFleets().add(fleet("b50271_human_fleet", "Human Fleet", Race.NARN));
        Conflict cf = fleetOnlyConflict(initiator);
        cf.commitCard(initiator, fleet("b50271_init_fleet2", "Initiator Fleet",
                Race.MINBARI), true);
        GameState st = state(human, initiator);
        st.setActiveConflict(cf);

        GameController gc = new GameController(st, new ArrayList<AIPlayer>(),
                new GameStateCallback() {
                    public void accept(GameState s) { }
                });
        Throwable[] failure = new Throwable[1];
        Thread resolver = resolve(gc, failure);

        check("B5-0271", "T2: the join window opened for the fleet seat",
              windowObservedWithin(gc, 3000L));
        // The decline is the click the stuck playtest could not make.
        gc.submitHumanAction(GameAction.pass());
        long deadline = System.currentTimeMillis() + 3000L;
        boolean closed = false;
        while (System.currentTimeMillis() < deadline) {
            if (!gc.isWaitingForHumanConflictJoin()) { closed = true; break; }
            Thread.sleep(10L);
        }
        resolver.join(3000L);
        check("B5-0271", "T2: PASS released the window (B5-0162 decline intact)",
              closed);
        check("B5-0271", "T2: resolution returned", !resolver.isAlive()
              && failure[0] == null);
        check("B5-0271", "T2: the declining human is not a participant",
              !cf.getParticipants().contains(human));
    }

    public static void main(String[] args) throws Exception {
        System.out.println("B5-0271: no join window for a seat that cannot commit a card");
        testNoCardSeatGetsNoWindow();
        testFleetSeatStillGetsWindow();
        System.out.println();
        if (fails == 0) {
            System.out.println("B5-0271 JOIN-WINDOW NO-CARD PROBE PASSED (" + checks
                    + " checks)");
        } else {
            System.out.println("B5-0271 JOIN-WINDOW NO-CARD PROBE FAILED (" + fails
                    + " of " + checks + ")");
            System.exit(1);
        }
    }
}
