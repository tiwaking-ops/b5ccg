package b5ccg.ui;

import b5ccg.ai.AIPlayer;
import b5ccg.engine.GameController;
import b5ccg.engine.GameStateCallback;
import b5ccg.model.Card;
import b5ccg.model.CharacterCard;
import b5ccg.model.Conflict;
import b5ccg.model.ConflictCard;
import b5ccg.model.GameAction;
import b5ccg.model.GameState;
import b5ccg.model.Participation;
import b5ccg.model.Player;
import b5ccg.model.enums.CardSet;
import b5ccg.model.enums.ConflictType;
import b5ccg.model.enums.GamePhase;
import b5ccg.model.enums.Loyalty;
import b5ccg.model.enums.Rarity;
import b5ccg.model.enums.Race;

import java.awt.GraphicsEnvironment;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.SwingUtilities;

/**
 * Regression: the human's "Initiate Conflict" control in the CONFLICT round.
 *
 * <p>The playtest defect this pins down: selecting a conflict card left the
 * target dropdown displaying "(no target)" (or an opponent's name) while the
 * window recorded no choice at all, so the Initiate button stayed dark for a
 * legal declaration and the human could not start a conflict. The displayed
 * selection and the recorded selection are now the same thing; this test asks
 * the live MainWindow and fails if they drift apart again.
 *
 * <p>Also pins the picker's honesty: a rebuilt conflict picker must not
 * display a card as chosen before the human has chosen anything.
 */
public class MainWindowConflictInitiateControlTest {

    private static int checks = 0;
    private static int failed = 0;

    private static void check(String label, boolean ok) {
        checks++;
        System.out.println("  [CIC] " + label + ": " + (ok ? "PASS" : "FAIL"));
        if (!ok) failed++;
    }

    // -- Fixture -----------------------------------------------------------

    private static Player player(String name, Race faction, boolean human) {
        Player p = new Player(name, faction, human);
        CharacterCard amb = new CharacterCard("amb_" + name, "Ambassador",
            "CHARACTER_" + faction, Rarity.FIXED, Loyalty.fromRace(faction),
            CardSet.PREMIERE, "x", "text", 3, 3, 3, 3, true);
        p.setAmbassador(amb);
        p.getInnerCircle().add(amb);
        return p;
    }

    private static ConflictCard conflict(String id, boolean requiresTarget) {
        ConflictCard cc = new ConflictCard(id, id, "CONFLICT_DIPLOMACY",
            Rarity.COMMON, Loyalty.ANY, CardSet.PREMIERE, "x", "text",
            ConflictType.DIPLOMACY, 1);
        if (requiresTarget) {
            // The same engine-visible participation flag the shipped
            // target-required conflicts carry (B5-0336).
            cc.setParticipation(Participation.parse("{\"requiresTarget\":true}"));
        }
        return cc;
    }

    private static Object field(Object target, String name) throws Exception {
        Field f = target.getClass().getDeclaredField(name);
        f.setAccessible(true);
        return f.get(target);
    }

    private static void setField(Object target, String name, Object value) throws Exception {
        Field f = target.getClass().getDeclaredField(name);
        f.setAccessible(true);
        f.set(target, value);
    }

    /** The window's own "(no target)" row, read from the private constant so
     *  the test breaks if the wording and the comparison ever diverge. */
    private static Object noTargetItem() throws Exception {
        Field f = MainWindow.class.getDeclaredField("NO_TARGET_ITEM");
        f.setAccessible(true);
        return f.get(null);
    }

    private static MainWindow window(final GameController controller) throws Exception {
        final MainWindow[] holder = new MainWindow[1];
        SwingUtilities.invokeAndWait(new Runnable() {
            public void run() { holder[0] = new MainWindow(controller); }
        });
        return holder[0];
    }

    private static void refresh(final MainWindow window, final GameState state) throws Exception {
        SwingUtilities.invokeAndWait(new Runnable() {
            public void run() {
                try {
                    Method m = MainWindow.class.getDeclaredMethod("refresh", GameState.class);
                    m.setAccessible(true);
                    m.invoke(window, state);
                } catch (Throwable t) { throw new RuntimeException(t); }
            }
        });
    }

    private static void select(final MainWindow window, final Card card,
                               final boolean fromHand) throws Exception {
        SwingUtilities.invokeAndWait(new Runnable() {
            public void run() {
                try {
                    Method m = MainWindow.class.getDeclaredMethod(
                        "applyCardSelection", Card.class, boolean.class);
                    m.setAccessible(true);
                    m.invoke(window, card, Boolean.valueOf(fromHand));
                } catch (Throwable t) { throw new RuntimeException(t); }
            }
        });
    }

    private static void click(final JButton button) throws Exception {
        SwingUtilities.invokeAndWait(new Runnable() {
            public void run() { button.doClick(); }
        });
    }

    private static Fixture fixture(String conflictId, boolean requiresTarget) {
        Player human = player("CicHuman", Race.HUMAN, true);
        Player ai1 = player("CicAiOne", Race.MINBARI, false);
        Player ai2 = player("CicAiTwo", Race.NARN, false);
        ConflictCard cc = conflict(conflictId, requiresTarget);
        human.addToHand(cc);
        List<Player> players = new ArrayList<Player>();
        players.add(human);
        players.add(ai1);
        players.add(ai2);
        GameState state = new GameState(players);
        human.setGameState(state);
        ai1.setGameState(state);
        ai2.setGameState(state);
        // The declaration window of RB:III/conflict-round, phase included.
        state.setPhase(GamePhase.CONFLICT);
        GameController controller = new GameController(state, new ArrayList<AIPlayer>(),
            new GameStateCallback() { public void accept(GameState s) { } });
        return new Fixture(human, ai1, ai2, cc, state, controller);
    }

    /**
     * The human's ACTION round with a live conflict: the rival seat declared and
     * committed its ambassador, the conflict stays in play until the Resolution
     * round, and it is the human's action this refresh reflects. Built here
     * rather than through fixture() because that one is the CONFLICT-phase
     * declaration window this suite is otherwise about.
     */
    private static Fixture actionRoundFixture(boolean humanPassed) {
        Player human = player("ArjHuman", Race.HUMAN, true);
        Player initiator = player("ArjInit", Race.MINBARI, false);
        Player other = player("ArjOther", Race.NARN, false);
        ConflictCard cc = conflict("cic_action_join", false);
        List<Player> players = new ArrayList<Player>();
        players.add(human);
        players.add(initiator);
        players.add(other);
        GameState state = new GameState(players);
        for (Player p : players) p.setGameState(state);
        state.setPhase(GamePhase.ACTION);
        Conflict live = new Conflict(cc, initiator);
        live.commitCard(initiator, initiator.getAmbassador(), true);
        state.setActiveConflict(live);
        human.setPassed(humanPassed);
        GameController controller = new GameController(state, new ArrayList<AIPlayer>(),
            new GameStateCallback() { public void accept(GameState s) { } });
        return new Fixture(human, initiator, other, cc, state, controller);
    }

    private static void openDeclarationWindow(Fixture f) throws Exception {
        // Both flags the engine sets in waitForHumanConflictDeclaration();
        // the real window is exercised by the engine probes, this one asks the
        // UI the same question the live window would.
        setField(f.controller, "waitingForHuman", Boolean.TRUE);
        setField(f.controller, "waitingForHumanConflictDeclaration", Boolean.TRUE);
    }

    // -- Cases -------------------------------------------------------------

    /** A conflict that requires no target is declarable the moment it is chosen. */
    private static void testNoTargetConflict() throws Exception {
        Fixture f = fixture("cic_plain", false);
        openDeclarationWindow(f);
        MainWindow window = window(f.controller);
        refresh(window, f.state);

        JComboBox target = (JComboBox) field(window, "targetSelector");
        JButton initiate = (JButton) field(window, "initiateConflictButton");
        check("Initiate starts dark with nothing chosen", !initiate.isEnabled());

        select(window, f.conflict, true);
        check("a no-target conflict displays '(no target)'",
            noTargetItem().equals(target.getSelectedItem()));
        check("the displayed '(no target)' is recorded as the choice",
            Boolean.TRUE.equals(field(window, "noTargetChosen")));
        check("Initiate lights without touching the dropdown again",
            initiate.isEnabled());

        click(initiate);
        GameAction sent = (GameAction) field(f.controller, "pendingHumanAction");
        check("clicking Initiate declares the no-target conflict",
            sent != null && sent.getType() == GameAction.Type.INITIATE_CONFLICT
                && sent.getCard() == f.conflict && sent.getTarget() == null);
        window.dispose();
    }

    /** A requires-target conflict stays dark until an opponent is picked. */
    private static void testRequiresTargetConflict() throws Exception {
        Fixture f = fixture("cic_needs", true);
        openDeclarationWindow(f);
        MainWindow window = window(f.controller);
        refresh(window, f.state);

        final JComboBox target = (JComboBox) field(window, "targetSelector");
        JButton initiate = (JButton) field(window, "initiateConflictButton");
        select(window, f.conflict, true);
        check("a requires-target conflict shows no target as chosen",
            target.getSelectedItem() == null);
        check("Initiate stays dark until a target is picked", !initiate.isEnabled());

        SwingUtilities.invokeAndWait(new Runnable() {
            public void run() { target.setSelectedIndex(0); }
        });
        check("picking the first legal opponent lights Initiate",
            initiate.isEnabled() && field(window, "selectedTarget") == f.opponentOne);

        click(initiate);
        GameAction sent = (GameAction) field(f.controller, "pendingHumanAction");
        check("the declaration carries the chosen target",
            sent != null && sent.getType() == GameAction.Type.INITIATE_CONFLICT
                && sent.getCard() == f.conflict
                && sent.getTarget() == f.opponentOne);
        window.dispose();
    }

    /** The picker must not display a card as chosen before the human chooses. */
    private static void testPickerDoesNotClaimAChoice() throws Exception {
        Fixture f = fixture("cic_picker", false);
        openDeclarationWindow(f);
        MainWindow window = window(f.controller);
        refresh(window, f.state);

        final JComboBox picker = (JComboBox) field(window, "conflictPickerSelector");
        check("picker lists the declarable conflict", picker.getItemCount() == 1);
        check("picker claims no selection before the human picks",
            picker.getSelectedIndex() == -1);

        SwingUtilities.invokeAndWait(new Runnable() {
            public void run() { picker.setSelectedIndex(0); }
        });
        check("picking the listed item selects that card",
            field(window, "selectedCard") == f.conflict);
        window.dispose();
    }

    /**
     * B5-0161: the human's Support/Oppose controls during the ACTION round.
     *
     * <p>The AI joins a live conflict by acting; the human could not, because
     * the only join window the engine opened was the resolution-time one and
     * submitHumanAction dropped a JOIN_* outside it — and the buttons were dark
     * all round for the same reason: joiningConflict required the CONFLICT or
     * CONFLICT_RESOLUTION phase. The engine now accepts a legal join as the
     * human's action, so the controls must light in the ACTION phase. The
     * passed-seat control is the other half: the fix must not light them for a
     * seat the engine will refuse.
     */
    private static void testActionRoundJoinControls() throws Exception {
        Fixture f = actionRoundFixture(false);
        setField(f.controller, "waitingForHuman", Boolean.TRUE);
        MainWindow window = window(f.controller);
        refresh(window, f.state);

        JButton support = (JButton) field(window, "supportButton");
        JButton oppose = (JButton) field(window, "opposeButton");
        check("Support lights during the human's ACTION-round window",
            support.isEnabled());
        check("Oppose lights during the human's ACTION-round window",
            oppose.isEnabled());

        click(support);
        GameAction sent = (GameAction) field(f.controller, "pendingHumanAction");
        check("the lit Support click reaches the engine as the human's action",
            sent != null && sent.getType() == GameAction.Type.JOIN_CONFLICT_SUPPORT);
        check("the click closed the action wait, so it was taken not swallowed",
            Boolean.FALSE.equals(field(f.controller, "waitingForHuman")));
        window.dispose();

        Fixture g = actionRoundFixture(true);
        setField(g.controller, "waitingForHuman", Boolean.TRUE);
        MainWindow passedWindow = window(g.controller);
        refresh(passedWindow, g.state);
        check("a passed seat's Support stays dark",
            !((JButton) field(passedWindow, "supportButton")).isEnabled());
        check("a passed seat's Oppose stays dark",
            !((JButton) field(passedWindow, "opposeButton")).isEnabled());
        passedWindow.dispose();
    }

    public static void main(String[] args) throws Exception {
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("MAIN WINDOW CONFLICT INITIATE CONTROL TEST SKIPPED (headless environment)");
            return;
        }
        System.out.println("=== MainWindow conflict initiate regression ===");
        testNoTargetConflict();
        testRequiresTargetConflict();
        testPickerDoesNotClaimAChoice();
        testActionRoundJoinControls();
        System.out.println(failed == 0
            ? "MAIN WINDOW CONFLICT INITIATE CONTROL TEST PASSED (" + checks + " checks)"
            : "MAIN WINDOW CONFLICT INITIATE CONTROL TEST FAILED ("
                + failed + " of " + checks + " checks)");
        System.out.flush();
        System.err.flush();
        System.exit(failed == 0 ? 0 : 1);
    }

    private static final class Fixture {
        final Player human;
        final Player opponentOne;
        final Player opponentTwo;
        final ConflictCard conflict;
        final GameState state;
        final GameController controller;

        Fixture(Player human, Player opponentOne, Player opponentTwo,
                ConflictCard conflict, GameState state, GameController controller) {
            this.human = human;
            this.opponentOne = opponentOne;
            this.opponentTwo = opponentTwo;
            this.conflict = conflict;
            this.state = state;
            this.controller = controller;
        }
    }
}
