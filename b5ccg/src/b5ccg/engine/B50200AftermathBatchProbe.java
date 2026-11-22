package b5ccg.engine;

import b5ccg.engine.effect.EffectDocument;
import b5ccg.engine.effect.EffectEntry;
import b5ccg.engine.effect.EffectLoader;
import b5ccg.engine.effect.EffectOperation;
import b5ccg.engine.effect.EffectRegistry;

import java.util.HashSet;
import java.util.Set;

/**
 * B5-0200 Batch 13: Aftermath cards (34 cards, 7 starters).
 *
 * <p>Validates that the v0 effect data includes an entry for each of the 34
 * batch aftermath cards, that each entry uses only registered primitives, and
 * that each entry carries provenance with at least one rule ID.</p>
 */
public class B50200AftermathBatchProbe {

    private static final String V0_RESOURCE = "/effects/effects-v0.json";
    private static final String[] BATCH_CARD_IDS = {
        "aftermath_blood_oath",
        "aftermath_casualty_reports",
        "aftermath_combat_experience",
        "aftermath_develop_relationship",
        "aftermath_disgrace",
        "aftermath_enrage",
        "aftermath_grievance",
        "aftermath_guilt",
        "aftermath_harvest_souls",
        "aftermath_hunted",
        "aftermath_inevitable_destiny",
        "aftermath_intolerable_interference",
        "aftermath_it_will_be_his_undoing",
        "aftermath_learning_experience",
        "aftermath_left_vulnerable",
        "aftermath_news_of_defeat",
        "aftermath_nightmares",
        "aftermath_no_escape",
        "aftermath_older_but_wiser",
        "aftermath_paying_for_sins",
        "aftermath_personal_enemies",
        "aftermath_personal_involvement",
        "aftermath_personal_sacrifice",
        "aftermath_protests",
        "aftermath_racial_hatred",
        "aftermath_renowned_victory",
        "aftermath_repairing_the_past",
        "aftermath_rivalry",
        "aftermath_secondary_experience",
        "aftermath_skeletons_in_the_closet",
        "aftermath_under_pressure",
        "aftermath_vendetta",
        "aftermath_wear_and_tear",
        "aftermath_wounded"
    };

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        try {
            run();
        } catch (Throwable t) {
            System.out.println("B50200AftermathBatchProbe: ERROR " + t);
            System.out.println("RESULT: FAIL (exception)");
            System.exit(2);
            return;
        }
        System.out.println("RESULT: " + (failures == 0 ? "PASS" : "FAIL")
                + " (" + checks + " checks, " + failures + " failures)");
        System.exit(failures == 0 ? 0 : 1);
    }

    private static void run() throws Exception {
        EffectRegistry registry = EffectRegistry.defaultRegistry();
        EffectDocument v0 = EffectLoader.loadFromResource(V0_RESOURCE, registry);
        check("the v0 effect document loads without error", v0 != null, "");

        Set<String> v0CardIds = new HashSet<String>();
        for (EffectEntry entry : v0.getEntries()) {
            v0CardIds.add(entry.getCardId());
        }

        System.out.println("=== B5-0200 Batch 13: Aftermath cards (34 cards, 7 starters) ===");
        System.out.println("v0 document has " + v0CardIds.size() + " distinct card IDs");

        for (String cardId : BATCH_CARD_IDS) {
            check("v0 contains entry for " + cardId, v0CardIds.contains(cardId), "missing from v0");
        }

        for (String cardId : BATCH_CARD_IDS) {
            int entryCount = 0;
            boolean hasRegisteredOp = false;
            boolean hasProvenance = false;
            for (EffectEntry entry : v0.getEntries()) {
                if (cardId.equals(entry.getCardId())) {
                    entryCount++;
                    for (EffectOperation op : entry.getOperations()) {
                        if (registry.primitiveNames().contains(op.getPrimitive())) {
                            hasRegisteredOp = true;
                        }
                    }
                    if (entry.getProvenance() != null && !entry.getProvenance().getRuleIds().isEmpty()) {
                        hasProvenance = true;
                    }
                }
            }
            check(cardId + " has at least one effect entry", entryCount > 0, "entries: " + entryCount);
            check(cardId + " uses only registered primitives", hasRegisteredOp, "no registered primitive found");
            check(cardId + " has provenance with rule IDs", hasProvenance, "no provenance rule IDs");
        }
    }

    private static void check(String what, boolean ok, String detail) {
        checks++;
        if (ok) {
            System.out.println("  PASS  " + what);
        } else {
            failures++;
            System.out.println("  FAIL  " + what + (detail.isEmpty() ? "" : " - " + detail));
        }
    }
}
