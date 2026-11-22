package b5ccg.engine;

import b5ccg.engine.effect.EffectDocument;
import b5ccg.engine.effect.EffectEntry;
import b5ccg.engine.effect.EffectLoader;
import b5ccg.engine.effect.EffectRegistry;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class B50221OneShotBatchProbe {
    private static final String V0_RESOURCE = "/effects/effects-v0.json";
    private static final List<String> BATCH_CARD_IDS = Arrays.asList(
            "event_decisive_tactics","event_declaration_of_war","event_for_the_good_of_all",
            "aftermath_hunted","event_level_the_playing_field","event_medical_assistance",
            "aftermath_personal_sacrifice","event_popular_support","aftermath_renowned_victory",
            "aftermath_repairing_the_past","aftermath_rivalry","aftermath_secondary_experience",
            "event_short_term_goals","event_support_babylon5","event_the_price_of_power",
            "event_victory_in_my_grasp","event_you_are_not_ready","event_you_know_my_reputation");

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        try { run(); }
        catch (Throwable t) {
            System.out.println("B50221OneShotBatchProbe: ERROR " + t);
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