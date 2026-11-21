package b5ccg.engine;

import b5ccg.ai.AIPlayer;
import b5ccg.model.*;
import b5ccg.model.enums.AIDifficulty;
import b5ccg.model.enums.*;
import java.util.*;

/**
 * B5-0247 — sponsor-rotation gate probe (harness-only, new file).
 *
 * The playtest log showed AI and human seats taking illegal actions: playing
 * an Agenda and recruiting (sponsoring) a character neither required nor
 * rotated a ready, unneutralized Inner Circle member. Rulebook basis:
 *   :657 — "Any character in the Inner Circle may rotate to bring a new
 *          supporting Character ... into play from your hand"
 *   :723 — "To bring a new agenda into play requires you to rotate a character
 *          of your Inner Circle"
 *   :520 — one agenda in play at a time; an Inner Circle character may rotate
 *          to sponsor a new one when the faction has none
 *   :488 — the ambassador is an Inner Circle member
 *
 * The fix (B5-0247) gates both paths on a ready sponsor:
 *   - canRecruit refuses without one (RECRUIT_CHARACTER controller branch then
 *     rotates the ready member and logs "<title> (<leader> rotates)");
 *   - canSponsorAgenda refuses without one (the generic PLAY_CARD agenda
 *     branch then rotates the ready member and logs
 *     "sponsors agenda <title> (<leader> rotates)" while keeping the B5-0464
 *     "sets agenda:" install token);
 *   - AIPlayer.buildLegalActions offers neither action without a ready member.
 *
 * This probe walks the exact engine entry points the dispatchers use
 * (legality gate + processAction reflection, HeadlessHumanSeatProbe B5-0443
 * precedent) on deterministic synthetic fixtures and asserts the state
 * outcomes and the log tokens. Suite and game logic are untouched.
 *
 * Usage:
 *   java -cp b5ccg/out b5ccg.engine.HeadlessSponsorRotationProbe
 * Exit 0 = all assertions met.
 */
public class HeadlessSponsorRotationProbe {

    private static int checks = 0;
    private static int failed = 0;

    private static void check(String label, boolean ok) {
        checks++;
        if (!ok) {
            failed++;
            System.out.println("  [SPR] FAIL: " + label);
        }
    }

    /** An INFLUENCE_20 agenda, minor, of any faction (B5-0460 fixture style). */
    private static AgendaCard agendaCard(String id, boolean major, Race faction) {
        return new AgendaCard(id, "Probe Agenda",
                major ? "AGENDA_MAJOR" : "AGENDA",
                major ? Rarity.RARE : Rarity.COMMON, Loyalty.fromRace(faction),
                CardSet.PREMIERE, "x", "probe", major, "INFLUENCE_20");
    }

    /** A cost-0 character: affordability is trivially satisfied, so the probe
     *  isolates the ready-sponsor gate (cost 0 is the current data norm). */
    private static CharacterCard recruitCard(String id, String title) {
        return new CharacterCard(id, title, "CHARACTER",
                Rarity.COMMON, Loyalty.fromRace(Race.HUMAN), CardSet.PREMIERE,
                "x", "probe", 1, 1, 0, 1, false);
    }

    private static CharacterCard ambassadorCard(String id, String title) {
        return new CharacterCard(id, title, "AMBASSADOR",
                Rarity.COMMON, Loyalty.fromRace(Race.HUMAN), CardSet.PREMIERE,
                "x", "probe", 2, 2, 0, 2, true);
    }

    /** Invoke the private controller dispatcher the AI and UI submit through. */
    private static void processAction(GameState fstate, Player p, GameAction a) {
        try {
            java.lang.reflect.Method handler =
                    GameController.class.getDeclaredMethod(
                            "processAction", Player.class, GameAction.class);
            handler.setAccessible(true);
            GameController tempCtrl = new GameController(fstate, new ArrayList<AIPlayer>(),
                    new GameStateCallback() { public void accept(GameState gs) { } });
            handler.invoke(tempCtrl, p, a);
        } catch (Exception e) {
            check("SPR: processAction invocation successful", false);
            e.printStackTrace(System.err);
        }
    }

    /** Invoke the private AI offer builder (the AIPlayer.chooseAction source). */
    private static List<GameAction> aiLegalActions(GameState fstate, AIPlayer ai, Player p) {
        try {
            java.lang.reflect.Method handler =
                    AIPlayer.class.getDeclaredMethod(
                            "buildLegalActions", GameState.class, Player.class);
            handler.setAccessible(true);
            @SuppressWarnings("unchecked")
            List<GameAction> acts = (List<GameAction>) handler.invoke(ai, fstate, p);
            return acts == null ? new ArrayList<GameAction>() : acts;
        } catch (Exception e) {
            check("SPR: buildLegalActions invocation successful", false);
            e.printStackTrace(System.err);
            return new ArrayList<GameAction>();
        }
    }

    private static boolean logHas(GameState st, String token) {
        for (String line : st.getLog()) {
            if (line.contains(token)) return true;
        }
        return false;
    }

    private static boolean offers(List<GameAction> acts, GameAction.Type type, Card c) {
        for (GameAction a : acts) {
            if (a.getType() == type && a.getCard() == c) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println("=== B5 CCG sponsor-rotation gate probe (B5-0247) ===");

        // ── Scenario 1: recruit refused when NO ready Inner Circle member ────
        // Rotated ambassador: an Inner Circle exists, but nobody is ready to
        // rotate (:657). The card must stay in hand and nothing may seat.
        {
            Player p = new Player("SPR-noready", Race.HUMAN, true);
            GameState st = new GameState(Arrays.asList(p));
            p.setGameState(st);
            CharacterCard amb = ambassadorCard("spr_amb_rot", "Probe Rotated Ambassador");
            amb.rotate();
            p.setAmbassador(amb);
            p.addCharacter(amb);
            CharacterCard ch = recruitCard("spr_rec_1", "Probe Recruit One");
            p.getHand().add(ch);

            processAction(st, p, GameAction.recruitCharacter(ch));

            check("SPR-1: recruit refused keeps the card in hand",
                    p.getHand().contains(ch));
            check("SPR-1: recruit refused seats nothing in supporting role",
                    !p.getSupportingRole().contains(ch));
            check("SPR-1: recruit refusal is logged with the ready-sponsor reason",
                    logHas(st, p.getName() + " cannot recruit " + ch.getTitle()
                            + " — no ready Inner Circle sponsor"));
        }

        // ── Scenario 2: agenda sponsor refused when NO ready Inner Circle ────
        // Same no-ready fixture, agenda in hand. The one-major slot is free,
        // so the refusal must name the missing ready member (:723), and the
        // agenda must stay in hand unseated.
        {
            Player p = new Player("SPR-noready-ag", Race.HUMAN, true);
            GameState st = new GameState(Arrays.asList(p));
            p.setGameState(st);
            CharacterCard amb = ambassadorCard("spr_amb_rot2", "Probe Rotated Ambassador 2");
            amb.rotate();
            p.setAmbassador(amb);
            p.addCharacter(amb);
            AgendaCard ag = agendaCard("spr_ag_1", false, Race.HUMAN);
            p.getHand().add(ag);

            processAction(st, p, GameAction.playCard(ag));

            check("SPR-2: agenda sponsor refused keeps the agenda in hand",
                    p.getHand().contains(ag));
            check("SPR-2: agenda sponsor refused leaves the slot empty",
                    p.getAgenda() == null);
            check("SPR-2: agenda refusal is logged with the ready-sponsor reason",
                    logHas(st, p.getName() + " cannot sponsor " + ag.getTitle()
                            + " — one agenda in play at a time (:520) or no ready Inner Circle member to rotate (:723)"));
        }

        // ── Scenario 3: recruit WITH a ready Inner Circle member rotates it ──
        // Unrotated ambassador: the recruit must seat the card, rotate the
        // ambassador, and log "<leader> rotates" (mirrors executeSponsorCard).
        {
            Player p = new Player("SPR-ready", Race.HUMAN, true);
            GameState st = new GameState(Arrays.asList(p));
            p.setGameState(st);
            CharacterCard amb = ambassadorCard("spr_amb_ok", "Probe Ambassador");
            p.setAmbassador(amb);
            p.addCharacter(amb);
            CharacterCard ch = recruitCard("spr_rec_2", "Probe Recruit Two");
            p.getHand().add(ch);

            processAction(st, p, GameAction.recruitCharacter(ch));

            check("SPR-3: recruit seats the character in supporting role",
                    p.getSupportingRole().contains(ch));
            check("SPR-3: recruit removes the card from hand",
                    !p.getHand().contains(ch));
            check("SPR-3: the ready Inner Circle member rotated",
                    amb.isRotated());
            check("SPR-3: recruit logs the rotating leader",
                    logHas(st, p.getName() + " recruits " + ch.getTitle()
                            + " (" + amb.getTitle() + " rotates)"));
        }

        // ── Scenario 4: agenda sponsor WITH a ready member rotates it ────────
        // The agenda seats, the ambassador rotates, the log carries BOTH the
        // new "sponsors agenda <title> (<leader> rotates)" token and the
        // B5-0464 "sets agenda:" install token (parse contract preserved).
        {
            Player p = new Player("SPR-ready-ag", Race.HUMAN, true);
            GameState st = new GameState(Arrays.asList(p));
            p.setGameState(st);
            CharacterCard amb = ambassadorCard("spr_amb_ok2", "Probe Ambassador 2");
            p.setAmbassador(amb);
            p.addCharacter(amb);
            AgendaCard ag = agendaCard("spr_ag_2", false, Race.HUMAN);
            p.getHand().add(ag);

            processAction(st, p, GameAction.playCard(ag));

            check("SPR-4: agenda sponsor seats the agenda",
                    p.getAgenda() == ag);
            check("SPR-4: agenda sponsor removes the card from hand",
                    !p.getHand().contains(ag));
            check("SPR-4: the ready Inner Circle member rotated",
                    amb.isRotated());
            check("SPR-4: agenda sponsor logs the rotating leader",
                    logHas(st, p.getName() + " sponsors agenda " + ag.getTitle()
                            + " (" + amb.getTitle() + " rotates)"));
            check("SPR-4: 'sets agenda:' install token preserved (B5-0464)",
                    logHas(st, p.getName() + " sets agenda: " + ag.getTitle()));
        }

        // ── Scenario 5: AI offers follow the same ready-sponsor gate ─────────
        // AIPlayer.buildLegalActions (the source chooseAction filters) must
        // offer neither a recruit nor an agenda play without a ready member,
        // and must offer both once one exists — offer and execution gate
        // cannot disagree.
        {
            Player aiP = new Player("SPR-ai", Race.HUMAN, false);
            Player other = new Player("SPR-other", Race.NARN, false);
            GameState st = new GameState(Arrays.asList(aiP, other));
            aiP.setGameState(st);
            other.setGameState(st);
            AIPlayer ai = new AIPlayer(aiP, AIDifficulty.EASY);

            CharacterCard ch = recruitCard("spr_ai_rec", "Probe AI Recruit");
            AgendaCard ag = agendaCard("spr_ai_ag", false, Race.HUMAN);
            aiP.getHand().add(ch);
            aiP.getHand().add(ag);

            List<GameAction> noReady = aiLegalActions(st, ai, aiP);
            check("SPR-5: AI does not offer recruit without a ready sponsor",
                    !offers(noReady, GameAction.Type.RECRUIT_CHARACTER, ch));
            check("SPR-5: AI does not offer agenda play without a ready sponsor",
                    !offers(noReady, GameAction.Type.PLAY_CARD, ag));

            CharacterCard amb = ambassadorCard("spr_ai_amb", "Probe AI Ambassador");
            aiP.setAmbassador(amb);
            aiP.addCharacter(amb);

            List<GameAction> ready = aiLegalActions(st, ai, aiP);
            check("SPR-5: AI offers recruit once a ready sponsor exists",
                    offers(ready, GameAction.Type.RECRUIT_CHARACTER, ch));
            check("SPR-5: AI offers agenda play once a ready sponsor exists",
                    offers(ready, GameAction.Type.PLAY_CARD, ag));
        }

        System.out.println();
        if (failed == 0) {
            System.out.println("SPONSOR-ROTATION PROBE PASSED (" + checks + " checks)");
        } else {
            System.out.println("SPONSOR-ROTATION PROBE FAILED (" + failed + " of " + checks + " checks)");
        }
        System.exit(failed == 0 ? 0 : 1);
    }
}
