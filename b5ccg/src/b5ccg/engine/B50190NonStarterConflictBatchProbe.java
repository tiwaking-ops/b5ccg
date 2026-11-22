package b5ccg.engine;

import b5ccg.engine.effect.EffectDocument;
import b5ccg.engine.effect.EffectEntry;
import b5ccg.engine.effect.EffectLoader;
import b5ccg.engine.effect.EffectRegistry;

import java.util.HashSet;
import java.util.Set;

/**
 * B5-0190 Batch 3: Non-starter Conflict cards (part 1, ~19 cards).
 *
 * Validates that the v0 effect data includes entries for non-starter conflict
 * cards, each with a loser-penalty operation per printed text and provenance
 * citing rule IDs.
 *
 * Cards in this batch:
 * - conf_a_brighter_future: "If this conflict succeeds by 10 or more, this card becomes a Babylon 5 ..." (deluxe governs)
 * - conf_attacking_pawns: "Your ambassador gains a Doom Mark. Target another player's supporting ..." (deluxe governs)
 * - conf_black_market: "Your ambassador gains a Doom Mark. If successful, this card becomes a ..." (deluxe governs)
 * - conf_blockade: "Target one race with whom you have a tension of 4 or 5. If successful," (deluxe governs)
 * - conf_campaign_for_support: "Any player may be supported in this conflict. Whichever player generat" (deluxe governs)
 * - conf_compatible_goals: "If this conflict succeeds by 5 or more, this card becomes an aftermath" (deluxe governs)
 * - conf_complete_support: "Each character of your race gains +1 Diplomacy while this conflict is" (deluxe governs)
 * - conf_condemn_deportations: "Target another race. If this conflict is successful, the tensions of a" (deluxe governs)
 * - conf_consolidated_position: "Only members of your race may participate in this conflict. If the con" (deluxe governs)
 * - conf_court_the_rebellious: "If you win the conflict by 5 or more, this conflict becomes a faction" (deluxe governs)
 * - conf_crusade: "If successful, Babylon 5 gains +1 influence and this conflict is retur" (deluxe governs)
 * - conf_demonstrative_victory: "Any player may be supported in this conflict. Any player who generates" (deluxe governs)
 * - conf_extreme_sanction: "Your ambassador gains a Doom Mark. Target a supporting character of an" (deluxe governs)
 * - conf_forced_impairment: "Intrigue conflict. Winner gains 2 Influence. Loser must rotate one of their characters." (premiere)
 * - conf_free_the_souls: "Intrigue conflict. Winner gains 3 Influence. Loser must discard one enhancement from play." (premiere)
 * - conf_hate_crime: "Target another player's supporting character. For each 5 strength by w" (deluxe governs)
 * - conf_humanitarian_aid: "Target a race that was the target of a won war conflict last turn. If" (deluxe governs)
 * - conf_hunter_prey: "If successful, this card becomes a faction enhancement which you can r" (deluxe governs)
 * - conf_immortality_serum: "Diplomacy conflict. Winner gains 4 Influence. Both players must commit their Ambassador." (premiere)
 *
 * Depends on B5-0178 (v0 effect system skeleton + HeadlessEffectSchemaProbe).
 * Depends on B5-0189 (batch 2 starter conflicts).
 */
public class B50190NonStarterConflictBatchProbe {

    private static final String V0_RESOURCE = "/effects/effects-v0.json";
    private static final String[] BATCH_CARD_IDS = {
        "conf_a_brighter_future",
        "conf_attacking_pawns",
        "conf_black_market",
        "conf_blockade",
        "conf_campaign_for_support",
        "conf_compatible_goals",
        "conf_complete_support",
        "conf_condemn_deportations",
        "conf_consolidated_position",
        "conf_court_the_rebellious",
        "conf_crusade",
        "conf_demonstrative_victory",
        "conf_extreme_sanction",
        "conf_forced_impairment",
        "conf_free_the_souls",
        "conf_hate_crime",
        "conf_humanitarian_aid",
        "conf_hunter_prey",
        "conf_immortality_serum"
    };

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        try {
            run();
        } catch (Throwable t) {
            System.out.println("B50190NonStarterConflictBatchProbe: ERROR " + t);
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

        System.out.println("=== B5-0190 Batch 3: Non-starter Conflict Cards (part 1) ===");
        System.out.println("v0 document has " + v0CardIds.size() + " distinct card IDs");

        // Check each card in the batch has at least one entry in v0
        for (String cardId : BATCH_CARD_IDS) {
            check("v0 contains entry for " + cardId, v0CardIds.contains(cardId), "missing from v0");
        }

        // Check entries have proper loser penalty operations
        for (String cardId : BATCH_CARD_IDS) {
            int entryCount = 0;
            boolean hasLoserPenaltyOp = false;
            for (EffectEntry entry : v0.getEntries()) {
                if (cardId.equals(entry.getCardId())) {
                    entryCount++;
                    for (b5ccg.engine.effect.EffectOperation op : entry.getOperations()) {
                        String prim = op.getPrimitive();
                        if ("ROTATE_TARGET".equals(prim) || "INFLUENCE_LOSE".equals(prim)
                                || "DISCARD".equals(prim) || "STAT_MODIFY".equals(prim)) {
                            hasLoserPenaltyOp = true;
                        }
                    }
                }
            }
            check(cardId + " has at least one effect entry", entryCount > 0, "entries: " + entryCount);
            check(cardId + " has loser penalty operation", hasLoserPenaltyOp, "no penalty primitive found");
        }

        // Verify provenance
        int missingProvenance = 0;
        for (EffectEntry entry : v0.getEntries()) {
            for (String cardId : BATCH_CARD_IDS) {
                if (cardId.equals(entry.getCardId())) {
                    if (entry.getProvenance() == null || entry.getProvenance().getRuleIds().isEmpty()) {
                        missingProvenance++;
                    }
                }
            }
        }
        check("all batch entries have provenance with rule IDs", missingProvenance == 0,
                missingProvenance + " missing");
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
