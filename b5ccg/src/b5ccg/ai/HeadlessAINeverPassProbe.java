package b5ccg.ai;

import b5ccg.model.*;
import b5ccg.model.enums.*;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * B5-0249 — never-pass floor for AI action choices.
 *
 * <p>Playtest: G'Kar (EASY seat) PASSed both round-1 actions at influence 4
 * instead of building influence or sponsoring, starving his own economy; the
 * same report found AI seats never buy extra draws in the DRAW phase (probed
 * separately by HeadlessAIDrawBuyProbe). This probe pins the action half: an
 * AI seat with fewer than 10 influence points and at least one legal non-PASS
 * action must not PASS in {@code chooseAction} — at ANY difficulty, EASY
 * included.
 *
 * <p>The floor is deliberately scoped to {@code chooseAction}. The rulebook's
 * declaration step (III :366-:378) is a separate visit where decline-to-declare
 * PASS is a legal answer, so {@code chooseDeclaration} keeps PASS even at low
 * influence (S4 pins that boundary). {@code buildLegalActions} also keeps
 * offering PASS (the difficulty contract and the B5-0248 probe depend on that
 * offer surface); the floor drops PASS only from the chooser's local list.
 *
 * <p>Fixture math (one MILITARY conflict card, reward 0, fresh influence-4
 * seats, one rival): MEDIUM scores the conflict −15 (myTotal 0 ≤ oppTotal 0
 * → −5, winRate 0.5 < 0.6 threshold → −10, risk/weights 0) against PASS 0;
 * HARD scores it −3.0 (winProb 0.5 · reward 0 + MILITARY weight 2.0 −
 * leaderPenalty 5 for initiating AT the leading rival) against PASS −0.5.
 * Pre-fix both choosers therefore return PASS (red); EASY returns PASS with
 * probability ≈0.6 per sample (20% bias roll + half the remainder).
 *
 * <p>Red-then-green per B5-0017: pre-fix the failing names are exactly the
 * "chooseAction never returns PASS at influence < 10" checks (MEDIUM/HARD
 * deterministic, EASY by seeded sampling). The offer-level checks (PASS still
 * offered), the positive control at influence ≥ 10 and the chooseDeclaration
 * scope control pass in BOTH states.
 *
 * <p>Run: {@code java -cp out b5ccg.ai.HeadlessAINeverPassProbe}
 * Exit: 0 all checks pass, 1 otherwise.
 */
public class HeadlessAINeverPassProbe {

    private static int checks = 0;
    private static int failed = 0;

    private static void check(String label, boolean ok) {
        checks++;
        System.out.println("  [" + (ok ? "PASS" : "FAIL") + "] " + label);
        if (!ok) failed++;
    }

    // ── fixtures ─────────────────────────────────────────────────

    /** A MILITARY conflict card worth 0 influence (a bare initiate target). */
    private static ConflictCard conflictCard(String id) {
        return new ConflictCard(id, "Probe Conflict " + id, "CONFLICT",
                Rarity.COMMON, Loyalty.fromRace(Race.HUMAN), CardSet.PREMIERE,
                "x", "probe", ConflictType.MILITARY, 0);
    }

    private static final class Fixture {
        final GameState st;
        final Player p;
        Fixture(GameState st, Player p) { this.st = st; this.p = p; }
    }

    /** Fresh influence-4 state: p (HUMAN) holds exactly one playable MILITARY
     *  conflict card, plus {@code rivals} fresh influence-4 seats (NARN). */
    private static Fixture fixture(String name, int rivals) {
        List<Player> players = new ArrayList<Player>();
        Player p = new Player(name, Race.HUMAN, false);
        p.getHand().add(conflictCard(name + "_conf"));
        players.add(p);
        for (int i = 0; i < rivals; i++) {
            players.add(new Player(name + "-rival" + i, Race.NARN, false));
        }
        GameState st = new GameState(players);
        for (Player pl : players) pl.setGameState(st);
        return new Fixture(st, p);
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
            check("NP: buildLegalActions invocation successful", false);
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

    // ── scenarios ────────────────────────────────────────────────

    public static void main(String[] args) {
        System.out.println("=== B5 CCG AI never-pass floor probe (B5-0249) ===");

        // ── S1: at influence 4 with a legal conflict available, no
        //        difficulty may PASS from chooseAction (single rival) ──
        {
            Fixture f = fixture("NP-S1", 1);
            for (AIDifficulty d : new AIDifficulty[] { AIDifficulty.EASY,
                    AIDifficulty.MEDIUM, AIDifficulty.HARD }) {
                AIPlayer ai = new AIPlayer(f.p, d);
                List<GameAction> legal = offers(ai, f.st, f.p);
                check("NP-S1: " + d + " offers PASS (offer builder untouched)",
                        offersType(legal, GameAction.Type.PASS));
                check("NP-S1: " + d + " offers INITIATE_CONFLICT against the rival",
                        offersType(legal, GameAction.Type.INITIATE_CONFLICT));
            }
            // MEDIUM/HARD pick deterministically: pre-fix the conflict scores
            // −15 / −3.0 sit below PASS 0 / −0.5, so both returned PASS (red).
            for (AIDifficulty d : new AIDifficulty[] { AIDifficulty.MEDIUM,
                    AIDifficulty.HARD }) {
                AIPlayer ai = new AIPlayer(f.p, d);
                GameAction chosen = ai.chooseAction(f.st, f.p);
                check("NP-S1: " + d + " chooseAction never returns PASS at influence 4",
                        chosen.getType() != GameAction.Type.PASS);
            }
            // EASY samples the same list; pre-fix ~60% of samples PASSed (red).
            {
                AIPlayer ai = new AIPlayer(f.p, AIDifficulty.EASY);
                ai.setSeed(20261106L);
                boolean everPass = false;
                for (int i = 0; i < 10; i++) {
                    if (ai.chooseAction(f.st, f.p).getType()
                            == GameAction.Type.PASS) {
                        everPass = true;
                    }
                }
                check("NP-S1: EASY chooseAction never returns PASS at influence 4 (10 seeded samples)",
                        !everPass);
            }
        }

        // ── S2: EASY with TWO rivals — the post-floor list still has size > 1,
        //        so the 20% pass-bias roll must be gated on PASS being offered
        //        (the single-rival fixture cannot exercise that gate) ────────
        {
            Fixture f = fixture("NP-S2", 2);
            AIPlayer ai = new AIPlayer(f.p, AIDifficulty.EASY);
            ai.setSeed(7001L);
            boolean everPass = false;
            for (int i = 0; i < 20; i++) {
                if (ai.chooseAction(f.st, f.p).getType() == GameAction.Type.PASS) {
                    everPass = true;
                }
            }
            check("NP-S2: EASY chooseAction never returns PASS with PASS stripped (20 seeded samples)",
                    !everPass);
        }

        // ── S3: positive control — at influence ≥ 10 PASS stays legal and
        //        choosable (the floor binds only below 10) ───────────────────
        {
            Fixture f = fixture("NP-S3", 1);
            f.p.gainInfluence(6); // 4 → 10
            for (AIDifficulty d : new AIDifficulty[] { AIDifficulty.EASY,
                    AIDifficulty.MEDIUM, AIDifficulty.HARD }) {
                AIPlayer ai = new AIPlayer(f.p, d);
                check("NP-S3: " + d + " still offers PASS at influence 10",
                        offersType(offers(ai, f.st, f.p), GameAction.Type.PASS));
            }
            AIPlayer m = new AIPlayer(f.p, AIDifficulty.MEDIUM);
            check("NP-S3: MEDIUM may still PASS at influence 10 (floor does not bind)",
                    m.chooseAction(f.st, f.p).getType() == GameAction.Type.PASS);
            AIPlayer h = new AIPlayer(f.p, AIDifficulty.HARD);
            check("NP-S3: HARD may still PASS at influence 10 (floor does not bind)",
                    h.chooseAction(f.st, f.p).getType() == GameAction.Type.PASS);
        }

        // ── S4: scope control — the declaration step keeps decline-to-declare
        //        PASS at influence 4 (the floor lives in chooseAction only) ──
        {
            Fixture f = fixture("NP-S4", 1);
            AIPlayer ai = new AIPlayer(f.p, AIDifficulty.MEDIUM);
            check("NP-S4: MEDIUM chooseDeclaration may still PASS at influence 4",
                    ai.chooseDeclaration(f.st, f.p).getType() == GameAction.Type.PASS);
        }

        System.out.println();
        if (failed == 0) {
            System.out.println("AI NEVER-PASS PROBE PASSED (" + checks + " checks)");
        } else {
            System.out.println("AI NEVER-PASS PROBE FAILED (" + failed + " of " + checks + " checks)");
        }
        System.exit(failed == 0 ? 0 : 1);
    }
}
