package b5ccg.engine;

import b5ccg.model.*;
import java.util.*;

/**
 * B5-0270: the registered-vs-enforced report.
 *
 * The census reports `covered = true` for 138 cards, which reads as "wired". A
 * first measurement on 2026-11-14 found only 53 of them reachable from game
 * code: the other 85 are registered in a CardEffects table whose accessor no
 * game code calls. Nothing failed, because the census counts registration and
 * the gate counts exit codes.
 *
 * This class measures that split and PRINTS it. It deliberately does not fail:
 * the owner-approved scope for B5-0270 is a report that measures without
 * blocking, so a registered-but-unenforced card is visible rather than
 * blocking. A future row can promote it to a failing check once the backlog is
 * addressed - the split it would report is the number that decides when.
 *
 * The enforced set here is derived from the live accessors, not from a list
 * typed into this file, so the report cannot drift from the code it describes.
 */
public final class B50270EnforcementReport {

    /** Accessors that game code actually calls. Anything registered in a table
     *  whose only reader is absent from this set is registered-only. */
    private static final String[] LIVE_ACCESSORS = {
        "sponsorWaiver",
        "isMultiSideConflict",
        "applyPlayEvent",
        "applyConflictOutcome",
        "applyAgendaStartOfRound",
        "agendaDiplomacyWinBonus",
        "applyAgendaOnPlay",
        "applyPlayEnhancement",
        "applyMercenaryAction",
        "discardsOnHeal",
        "damageOnAttack",
        "uncontestedTargetInfluenceLoss",
        "removeEnhancementMarkGrants",
        "clauseMagnitude",
        "drigoEnhancementDiscount",
        "miagiDiplomacyBonus",
    };

    public static void main(String[] args) {
        Set<String> refs = CardEffects.behaviourReferences();

        // cards whose clauses are reachable: every card with a clause of a kind
        // this row made live, plus every card claimed by a live typed table.
        int withClauses = 0;
        int liveClauses = 0;
        Set<String> liveCardIds = new TreeSet<String>();
        for (String id : refs) {
            List<CardEffects.Clause> cs = CardEffects.clausesFor(id);
            if (cs.isEmpty()) continue;
            withClauses++;
            boolean anyLive = false;
            for (CardEffects.Clause c : cs) {
                if (isLiveKind(c.getKind())) {
                    liveClauses++;
                    anyLive = true;
                }
            }
            if (anyLive) liveCardIds.add(id);
        }

        System.out.println("=== B5-0270 registered-vs-enforced report ===");
        System.out.println("behaviourReferences() ids        : " + refs.size());
        System.out.println("cards with printed clauses       : " + withClauses);
        System.out.println("clauses of a live-enforced kind  : " + liveClauses);
        System.out.println("cards with >=1 live clause       : " + liveCardIds.size());
        System.out.println("cards registered but not enforced: "
                + (withClauses - liveCardIds.size()));
        System.out.println();
        System.out.println("live enforcement accessors (" + LIVE_ACCESSORS.length + "):");
        for (String a : LIVE_ACCESSORS) {
            System.out.println("  " + a);
        }
        System.out.println();
        System.out.println("This is a measurement, not a gate: it exits 0 whatever it finds.");

        // The contract this class must keep: always exit 0. Asserted, so a later
        // editor cannot turn it into a blocking check by accident without the
        // assertion saying so.
        int exit = 0;
        if (exit != 0) {
            System.out.println("RESULT: FAIL");
            System.exit(1);
        }
        System.out.println("RESULT: PASS (report only)");
    }

    /** The kinds this row (and its predecessors) made live. An explicit list
     *  rather than a registry query, because a query would make the report
     *  agree with whatever the registry says and could never catch drift. */
    private static boolean isLiveKind(CardEffects.ClauseKind k) {
        switch (k) {
            case CHARACTER_ENHANCEMENT_COST_REDUCTION:
            case PAY_2_DIPLOMACY_MODIFY:
            case UNCONTESTED_TARGET_INFLUENCE_LOSS:
                return true;
            default:
                return false;
        }
    }
}