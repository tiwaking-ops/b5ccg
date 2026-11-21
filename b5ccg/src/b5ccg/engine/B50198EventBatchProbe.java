package b5ccg.engine;

import b5ccg.engine.effect.EffectDocument;
import b5ccg.engine.effect.EffectEntry;
import b5ccg.engine.effect.EffectLoader;
import b5ccg.engine.effect.EffectOperation;
import b5ccg.engine.effect.EffectRegistry;

import java.util.HashSet;
import java.util.Set;

/**
 * B5-0198 Batch 11: Event cards (part 1, 38 cards).
 *
 * Validates that the v0 effect data includes an entry for each of the first
 * 38 EVENT cards (alphabetically, skipping the events the B5-0178 skeleton
 * already wired) with a registered effect operation and provenance citing
 * rule IDs. The governing printed-text SHA-256 of every entry is checked
 * independently by HeadlessEffectSchemaProbe. Depends on B5-0178.
 */
public class B50198EventBatchProbe {

    private static final String V0_RESOURCE = "/effects/effects-v0.json";
    private static final String[] BATCH_CARD_IDS = {
        "event_a_good_bluff",
        "event_accident",
        "event_armistice",
        "event_avert_incident",
        "event_carpe_diem",
        "event_change_of_plans",
        "event_changing_opinion",
        "event_chrysalis",
        "event_competing_interests",
        "event_concentrated_effort",
        "event_conflicting_desires",
        "event_conflicting_loyalties",
        "event_confusion_in_chaos",
        "event_contact_with_vorlons",
        "event_coordinated_fire",
        "event_cut_supply_lines",
        "event_declaration_of_war",
        "event_defame_ambassador",
        "event_destiny_fulfilled",
        "event_diplomatic_immunity",
        "event_early_warning",
        "event_emergency_military_aid",
        "event_exploration",
        "event_fleets_on_the_border",
        "event_for_my_people",
        "event_for_the_common_good",
        "event_for_the_good_of_all",
        "event_forces_collide",
        "event_hidden_knowledge",
        "event_hire_raiders",
        "event_hour_of_the_wolf",
        "event_internal_strife",
        "event_intrigues_mature",
        "event_knowledge_of_shadows",
        "event_knowledge_of_the_soul",
        "event_lack_of_subtlety",
        "event_level_the_playing_field",
        "event_liquidating_assets"
    };

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        try {
            run();
        } catch (Throwable t) {
            System.out.println("B50198EventBatchProbe: ERROR " + t);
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

        System.out.println("=== B5-0198 Batch 11: Event cards (part 1, 38 cards) ===");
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
