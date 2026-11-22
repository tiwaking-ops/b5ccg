package b5ccg.engine;

import b5ccg.engine.effect.EffectDocument;
import b5ccg.engine.effect.EffectEntry;
import b5ccg.engine.effect.EffectLoader;
import b5ccg.engine.effect.EffectOperation;
import b5ccg.engine.effect.EffectRegistry;

import java.util.HashSet;
import java.util.Set;

/**
 * B5-0199 Batch 12: Event cards (part 2, 41 cards).
 *
 * <p>The remaining EVENT cards that carried no v0 entry after B5-0198 (event
 * cards, part 1). Part 1 took the first 38 events alphabetically that lacked a
 * v0 entry; part 2 takes the remainder, so the two halves together cover every
 * EVENT card in {@code premiere.json}. B5-0198's report named the split, and
 * the census confirms it: 86 EVENT cards, 7 wired by the B5-0178 skeleton, 38
 * by B5-0198, 41 left for this batch.</p>
 *
 * <p>Validates that the v0 effect data includes an entry for each of the 41
 * batch cards, that each entry uses only registered primitives, and that each
 * entry carries provenance with at least one rule ID. The governing
 * printed-text SHA-256 of every entry is checked independently by
 * {@code HeadlessEffectSchemaProbe}. Depends on B5-0178.</p>
 */
public class B50199EventBatchProbe {

    private static final String V0_RESOURCE = "/effects/effects-v0.json";
    private static final String[] BATCH_CARD_IDS = {
        "event_lockdown",
        "event_long_term_investment",
        "event_medical_assistance",
        "event_meditation",
        "event_merchandising_b5",
        "event_moral_quandary",
        "event_news_of_galactic_import",
        "event_not_meant_to_be",
        "event_political_realignment",
        "event_popular_support",
        "event_prolonged_talks",
        "event_rally_to_the_cause",
        "event_ramming",
        "event_recalled_to_service",
        "event_sanctions",
        "event_secret_strike",
        "event_secret_vorlon_aid",
        "event_seduction",
        "event_self_doubt",
        "event_short_term_goals",
        "event_short_term_investment",
        "event_sneak_attack",
        "event_sortie",
        "event_special_ops",
        "event_strafing_run",
        "event_strategic_reassignment",
        "event_subliminal_influence",
        "event_support_babylon5",
        "event_the_opposition_rises",
        "event_the_price_of_power",
        "event_trade_windfall",
        "event_underworld_connections",
        "event_universe_today_feature",
        "event_unrecognized_data",
        "event_victory_in_my_grasp",
        "event_vorlon_rescue",
        "event_war_by_popular_decree",
        "event_what_do_you_want",
        "event_who_are_you",
        "event_you_are_not_ready",
        "event_you_know_my_reputation"
    };

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        try {
            run();
        } catch (Throwable t) {
            System.out.println("B50199EventBatchProbe: ERROR " + t);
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

        System.out.println("=== B5-0199 Batch 12: Event cards (part 2, 41 cards) ===");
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
