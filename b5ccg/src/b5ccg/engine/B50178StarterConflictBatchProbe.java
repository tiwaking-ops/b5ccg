package b5ccg.engine;

import b5ccg.engine.effect.EffectDocument;
import b5ccg.engine.effect.EffectEntry;
import b5ccg.engine.effect.EffectLoader;
import b5ccg.engine.effect.EffectRegistry;

import java.util.HashSet;
import java.util.Set;

/**
 * B5-0178 Batch 1: Starter Deck Conflict Cards with Loser Penalties.
 * 
 * Validates that the v0 effect data includes entries for starter conflict cards
 * that have explicit loser penalties per printed text.
 * 
 * Cards in this batch:
 * - conf_kidnapping: "Loser must rotate one Supporting Role character for 2 rounds"
 * - conf_sabotage: "Loser must rotate one fleet"
 * 
 * These require ROTATE operations in the v0 effect schema.
 */
public class B50178StarterConflictBatchProbe {

    private static final String V0_RESOURCE = "/effects/effects-v0.json";
    private static final String[] BATCH_CARD_IDS = {
        "conf_kidnapping",
        "conf_sabotage"
    };

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        try {
            run();
        } catch (Throwable t) {
            System.out.println("B50178StarterConflictBatchProbe: ERROR " + t);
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

        System.out.println("=== B5-0178 Batch 1: Starter Conflict Cards with Loser Penalties ===");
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
                        if ("ROTATE".equals(prim) || "INFLUENCE_LOSE".equals(prim) 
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
        check("all batch entries have provenance with rule IDs", missingProvenance == 0, missingProvenance + " missing");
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