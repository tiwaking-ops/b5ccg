package b5ccg.engine;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

public class B50298ConflictVariantProbe {
    private static final List<String> BATCH_CARD_IDS = Arrays.asList(
            "conf_a_brighter_future",
            "conf_alliance",
            "conf_attacking_pawns",
            "conf_black_market",
            "conf_blockade",
            "conf_campaign_for_support",
            "conf_compatible_goals",
            "conf_complete_support",
            "conf_consolidated_position",
            "conf_court_the_rebellious",
            "conf_crusade",
            "conf_demonstrative_victory",
            "conf_establish_base",
            "conf_extreme_sanction",
            "conf_forced_impairment",
            "conf_free_the_souls",
            "conf_humanitarian_aid",
            "conf_hunter_prey",
            "conf_immortality_serum",
            "conf_muddy_the_waters",
            "conf_nakalen_feeder",
            "conf_neutrality_treaty",
            "conf_non_aggression_pact",
            "conf_parliament_of_dreams",
            "conf_peacekeeping",
            "conf_precision_strike",
            "conf_psi_attack",
            "conf_psi_interrogation",
            "conf_purge_the_disloyal",
            "conf_rally_the_people",
            "conf_saber_rattling",
            "conf_shadow_assault",
            "conf_sponsor_rebels",
            "conf_technological_espionage",
            "conf_temptations",
            "conf_terrorist_bombings",
            "conf_the_great_machine",
            "conf_witness_protection"
    );

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        try { run(); }
        catch (Throwable t) {
            System.out.println("B50298ConflictVariantProbe: ERROR " + t);
            System.out.println("RESULT: FAIL (exception)");
            System.exit(2); return;
        }
        System.out.println("RESULT: " + (failures == 0 ? "PASS" : "FAIL")
                + " (" + checks + " checks, " + failures + " failures)");
        System.exit(failures == 0 ? 0 : 1);
    }

    private static void run() {
        Set<String> refs = CardEffects.behaviourReferences();
        for (String id : BATCH_CARD_IDS) {
            check("behaviourReferences contains " + id, refs.contains(id), "missing");
            check("clausesFor(" + id + ") non-empty",
                    !CardEffects.clausesFor(id).isEmpty(), "empty");
            boolean printed = false;
            for (CardEffects.Clause c : CardEffects.clausesFor(id)) {
                if (c.getPrintedText() != null && !c.getPrintedText().trim().isEmpty()) {
                    printed = true;
                    break;
                }
            }
            check("clausesFor(" + id + ") carries printed text", printed, "no printed text");
        }
    }

    private static void check(String what, boolean ok, String detail) {
        checks++;
        if (ok) System.out.println("  PASS  " + what);
        else { failures++; System.out.println("  FAIL  " + what + (detail.isEmpty() ? "" : " - " + detail)); }
    }
}
