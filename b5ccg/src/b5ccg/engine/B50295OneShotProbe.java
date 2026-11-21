package b5ccg.engine;

import b5ccg.engine.effect.EffectDocument;
import b5ccg.engine.effect.EffectEntry;
import b5ccg.engine.effect.EffectLoader;
import b5ccg.engine.effect.EffectRegistry;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class B50295OneShotProbe {
    private static final String V0_RESOURCE = "/effects/effects-v0.json";
    private static final List<String> BATCH_CARD_IDS = Arrays.asList(
            "event_a_good_bluff","event_accident","event_armistice","event_avert_incident",
            "aftermath_casualty_reports","event_change_of_plans","event_changing_opinion",
            "event_competing_interests","event_concentrated_effort","event_conflicting_desires",
            "event_conflicting_loyalties","event_coordinated_fire","event_cut_supply_lines",
            "event_defame_ambassador","event_diplomatic_blunder","event_diplomatic_immunity",
            "event_emergency_military_aid","event_for_my_people","aftermath_guilt",
            "event_hire_raiders","aftermath_inevitable_destiny","event_internal_strife",
            "aftermath_intolerable_interference","event_knowledge_of_shadows",
            "event_lack_of_subtlety","event_long_term_investment","event_moral_quandary",
            "group_motivated_leaders","event_not_meant_to_be","aftermath_paying_for_sins",
            "event_political_realignment","event_prolonged_talks","aftermath_protests",
            "event_rally_to_the_cause","event_ramming","event_sanctions","event_secret_strike",
            "event_self_doubt","event_shadow_strike","event_short_term_investment",
            "event_sortie","event_special_ops","event_strafing_run",
            "event_strategic_reassignment","event_trade_windfall","aftermath_under_pressure",
            "event_universe_today_feature","event_vorlon_rescue","aftermath_wear_and_tear",
            "event_who_are_you","aftermath_wounded");

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        try { run(); }
        catch (Throwable t) {
            System.out.println("B50295OneShotProbe: ERROR " + t);
            System.out.println("RESULT: FAIL (exception)");
            System.exit(2); return;
        }
        System.out.println("RESULT: " + (failures == 0 ? "PASS" : "FAIL")
                + " (" + checks + " checks, " + failures + " failures)");
        System.exit(failures == 0 ? 0 : 1);
    }

    private static void run() throws Exception {
        EffectRegistry registry = EffectRegistry.defaultRegistry();
        EffectDocument v0 = EffectLoader.loadFromResource(V0_RESOURCE, registry);
        check("v0 document loads", v0 != null, "");
        Set<String> refs = CardEffects.behaviourReferences();
        for (String id : BATCH_CARD_IDS) {
            check("behaviourReferences contains " + id, refs.contains(id), "missing");
            check("clausesFor(" + id + ") non-empty",
                    !CardEffects.clausesFor(id).isEmpty(), "empty");
        }
    }

    private static void check(String what, boolean ok, String detail) {
        checks++;
        if (ok) System.out.println("  PASS  " + what);
        else { failures++; System.out.println("  FAIL  " + what + (detail.isEmpty() ? "" : " - " + detail)); }
    }
}
