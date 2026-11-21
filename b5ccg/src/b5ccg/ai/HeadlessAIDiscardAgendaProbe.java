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
 * B5-0248 — AI-only ban on DISCARD_AGENDA.
 *
 * <p>Playtest: the AI sponsored an agenda ("Knowledge is Power") and then
 * discarded it in the same round. {@code AIPlayer.buildLegalActions} offered
 * DISCARD_AGENDA whenever {@code rules.canDiscardAgenda(p)} held (any
 * non-Major agenda in play) and scored it 1 (MEDIUM) / 0.5 (HARD), so on a
 * turn where nothing else scored that low the AI chose to discard the agenda
 * it had just sponsored. The human player's Discard Agenda action is a
 * separate, engine-side surface (rulebook :719/:723) and is untouched; the
 * AI's path to change agendas is REPLACE_AGENDA (swap in a legal hand agenda
 * at the cost of one Inner Circle rotation), and that offer must survive.
 *
 * <p>This probe pins the AI half of that contract on {@code AIPlayer},
 * through reflection on {@code buildLegalActions} and {@code chooseAction},
 * the exact surfaces the choosers consume (B54157ActionRoundJoinProbe and
 * HeadlessSponsorRotationProbe precedent):
 * <ul>
 *   <li>S1 — an AI seat holding a ready ambassador and a non-Major agenda
 *       seated through the real sponsor path is offered NO DISCARD_AGENDA at
 *       EASY/MEDIUM/HARD, and {@code chooseAction} never returns it;</li>
 *   <li>S2 — the same seat with a legal hand replacement still gets
 *       REPLACE_AGENDA (with that replacement as payload), and still no
 *       DISCARD_AGENDA;</li>
 *   <li>S3 — the engine legality gate is unchanged: a HUMAN seat may still
 *       discard a non-Major agenda (and may not discard a Major).</li>
 * </ul>
 *
 * <p>Red-then-green per B5-0017: on the pre-fix tree the S1/S2 offer-absence
 * checks fail; the S2 REPLACE and S3 engine checks pass in both states, so
 * the failing-name set is exactly the DISCARD_AGENDA-absence checks.
 *
 * <p>Run: {@code java -cp out b5ccg.ai.HeadlessAIDiscardAgendaProbe}
 * Exit: 0 all checks pass, 1 otherwise.
 */
public class HeadlessAIDiscardAgendaProbe {

    private static int checks = 0;
    private static int failed = 0;

    private static void check(String label, boolean ok) {
        checks++;
        System.out.println("  [" + (ok ? "PASS" : "FAIL") + "] " + label);
        if (!ok) failed++;
    }

    // ── fixtures ─────────────────────────────────────────────────

    /** A minor (non-Major) agenda of the given faction (SPR fixture style). */
    private static AgendaCard agendaCard(String id, boolean major, Race faction) {
        return new AgendaCard(id, "Probe Agenda " + id,
                major ? "AGENDA_MAJOR" : "AGENDA",
                major ? Rarity.RARE : Rarity.COMMON, Loyalty.fromRace(faction),
                CardSet.PREMIERE, "x", "probe", major, "INFLUENCE_20");
    }

    /** A ready-capable ambassador: Inner Circle member with a non-zero
     *  Diplomacy ability (SPR fixture style, cost 0). */
    private static CharacterCard ambassadorCard(String id, String title) {
        return new CharacterCard(id, title, "AMBASSADOR",
                Rarity.COMMON, Loyalty.fromRace(Race.HUMAN), CardSet.PREMIERE,
                "x", "probe", 2, 2, 0, 2, true);
    }

    /** A deterministic AI seat: ready ambassador, non-Major agenda seated
     *  through the real controller sponsor path, and (optionally) a legal
     *  hand replacement with the sponsor unrotated for the REPLACE path. */
    private static final class Fixture {
        final GameState st;
        final Player p;
        final AgendaCard current;
        final AgendaCard repl;
        Fixture(GameState st, Player p, AgendaCard current, AgendaCard repl) {
            this.st = st;
            this.p = p;
            this.current = current;
            this.repl = repl;
        }
    }

    private static Fixture fixture(String name, boolean withReplacement) {
        Player p = new Player(name, Race.HUMAN, false);
        Player rival = new Player(name + "-rival", Race.NARN, false);
        GameState st = new GameState(Arrays.asList(p, rival));
        p.setGameState(st);
        rival.setGameState(st);
        CharacterCard amb = ambassadorCard(name + "_amb", "Ambassador " + name);
        p.setAmbassador(amb);
        p.addCharacter(amb);
        AgendaCard current = agendaCard(name + "_cur", false, Race.HUMAN);
        p.getHand().add(current);
        seatAgenda(st, p, current);
        AgendaCard repl = null;
        if (withReplacement) {
            // The sponsor rotation is spent; a leader must be ready again for
            // REPLACE_AGENDA (:520 rotates an Inner Circle character).
            amb.unrotate();
            repl = agendaCard(name + "_repl", false, Race.HUMAN);
            p.getHand().add(repl);
        }
        return new Fixture(st, p, current, repl);
    }

    /** Seat an agenda through the real controller sponsor path (B5-0247:
     *  requires a ready Inner Circle member, rotates it, installs face-up). */
    private static void seatAgenda(GameState st, Player p, AgendaCard ag) {
        try {
            Method handler = GameController.class.getDeclaredMethod(
                    "processAction", Player.class, GameAction.class);
            handler.setAccessible(true);
            GameController tempCtrl = new GameController(st,
                    new ArrayList<AIPlayer>(),
                    new GameStateCallback() { public void accept(GameState gs) { } });
            handler.invoke(tempCtrl, p, GameAction.playCard(ag));
        } catch (Exception e) {
            check("DA: processAction sponsor invocation successful", false);
            e.printStackTrace(System.err);
        }
    }

    /** Invoke the private AI offer builder (the chooseAction source). */
    private static List<GameAction> offers(AIPlayer ai, GameState g, Player p) {
        try {
            Method build = AIPlayer.class.getDeclaredMethod(
                    "buildLegalActions", GameState.class, Player.class);
            build.setAccessible(true);
            @SuppressWarnings("unchecked")
            List<GameAction> actions = (List<GameAction>) build.invoke(ai, g, p);
            return actions == null ? new ArrayList<GameAction>() : actions;
        } catch (Exception e) {
            check("DA: buildLegalActions invocation successful", false);
            e.printStackTrace(System.err);
            return new ArrayList<GameAction>();
        }
    }

    private static boolean offersType(List<GameAction> actions, GameAction.Type type) {
        for (GameAction a : actions) {
            if (a.getType() == type) return true;
        }
        return false;
    }

    private static boolean offersReplace(List<GameAction> actions, AgendaCard repl) {
        for (GameAction a : actions) {
            if (a.getType() == GameAction.Type.REPLACE_AGENDA && a.getCard() == repl) {
                return true;
            }
        }
        return false;
    }

    // ── scenarios ────────────────────────────────────────────────

    public static void main(String[] args) {
        System.out.println("=== B5 CCG AI-only DISCARD_AGENDA ban probe (B5-0248) ===");

        // ── S1: the AI seat is offered no DISCARD_AGENDA at any difficulty ──
        {
            Fixture f = fixture("DA-S1", false);
            for (AIDifficulty d : new AIDifficulty[] { AIDifficulty.EASY,
                    AIDifficulty.MEDIUM, AIDifficulty.HARD }) {
                AIPlayer ai = new AIPlayer(f.p, d);
                List<GameAction> legal = offers(ai, f.st, f.p);
                check("DA-S1: " + d + " offers no DISCARD_AGENDA",
                        !offersType(legal, GameAction.Type.DISCARD_AGENDA));
                check("DA-S1: " + d + " still offers PASS (difficulty contract)",
                        offersType(legal, GameAction.Type.PASS));
            }
            // chooseAction must never return DISCARD_AGENDA: MEDIUM/HARD pick
            // the best-scored offer deterministically (on this bare seat the
            // pre-fix discard at 1 / 0.5 outscored PASS at 0); EASY samples
            // the same offer list, so an absent offer is never chosen.
            for (AIDifficulty d : new AIDifficulty[] { AIDifficulty.MEDIUM,
                    AIDifficulty.HARD }) {
                AIPlayer ai = new AIPlayer(f.p, d);
                GameAction chosen = ai.chooseAction(f.st, f.p);
                check("DA-S1: " + d + " chooseAction never returns DISCARD_AGENDA",
                        chosen.getType() != GameAction.Type.DISCARD_AGENDA);
            }
            {
                AIPlayer ai = new AIPlayer(f.p, AIDifficulty.EASY);
                boolean everDiscard = false;
                for (int i = 0; i < 8; i++) {
                    if (ai.chooseAction(f.st, f.p).getType()
                            == GameAction.Type.DISCARD_AGENDA) {
                        everDiscard = true;
                    }
                }
                check("DA-S1: EASY chooseAction never returns DISCARD_AGENDA (8 samples)",
                        !everDiscard);
            }
        }

        // ── S2: REPLACE_AGENDA survives; DISCARD_AGENDA still absent ────────
        {
            Fixture f = fixture("DA-S2", true);
            for (AIDifficulty d : new AIDifficulty[] { AIDifficulty.EASY,
                    AIDifficulty.MEDIUM, AIDifficulty.HARD }) {
                AIPlayer ai = new AIPlayer(f.p, d);
                List<GameAction> legal = offers(ai, f.st, f.p);
                check("DA-S2: " + d + " offers no DISCARD_AGENDA",
                        !offersType(legal, GameAction.Type.DISCARD_AGENDA));
                check("DA-S2: " + d + " still offers REPLACE_AGENDA with the hand replacement",
                        offersReplace(legal, f.repl));
            }
        }

        // ── S3: the engine legality gate is untouched (human path intact) ──
        {
            RulesEngine rules = new RulesEngine();
            Player h = new Player("DA-S3-human", Race.HUMAN, true);
            GameState st = new GameState(Arrays.asList(h));
            h.setGameState(st);
            h.setAgenda(agendaCard("DA-S3_minor", false, Race.HUMAN));
            check("DA-S3: engine still permits discarding a non-Major agenda (human path intact)",
                    rules.canDiscardAgenda(h));
            Player hm = new Player("DA-S3-major", Race.HUMAN, true);
            GameState stm = new GameState(Arrays.asList(hm));
            hm.setGameState(stm);
            hm.setAgenda(agendaCard("DA-S3_major", true, Race.HUMAN));
            check("DA-S3: engine still refuses discarding a Major agenda",
                    !rules.canDiscardAgenda(hm));
        }

        System.out.println();
        if (failed == 0) {
            System.out.println("AI DISCARD_AGENDA PROBE PASSED (" + checks + " checks)");
        } else {
            System.out.println("AI DISCARD_AGENDA PROBE FAILED (" + failed + " of " + checks + " checks)");
        }
        System.exit(failed == 0 ? 0 : 1);
    }
}
