package b5ccg.engine;

import b5ccg.engine.effect.EffectDocument;
import b5ccg.engine.effect.EffectEntry;
import b5ccg.engine.effect.EffectLoader;
import b5ccg.engine.effect.EffectRegistry;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class B50224TriggeredBatchProbe {
    private static final String V0_RESOURCE = "/effects/effects-v0.json";
    private static final List<String> BATCH_CARD_IDS = Arrays.asList(
            "char_carn_mollari","loc_centauri_prime","enh_crystal_cities","char_draal",
            "loc_earth","char_frederick_lantz","char_khamak","char_lady_morella",
            "char_lennier","loc_mars_colony","char_michael_garibaldi","loc_minbar",
            "char_ngrath","loc_narn_homeworld","group_psi_corps_intelligence",
            "loc_quadrant_14","loc_ragesh_iii","char_stephen_franklin");

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        try { run(); }
        catch (Throwable t) {
            System.out.println("B50224TriggeredBatchProbe: ERROR " + t);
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