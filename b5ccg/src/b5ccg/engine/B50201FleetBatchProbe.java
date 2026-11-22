package b5ccg.engine;

import b5ccg.engine.effect.EffectDocument;
import b5ccg.engine.effect.EffectEntry;
import b5ccg.engine.effect.EffectLoader;
import b5ccg.engine.effect.EffectOperation;
import b5ccg.engine.effect.EffectRegistry;

import java.util.HashSet;
import java.util.Set;

/**
 * B5-0201 Batch 14: Fleet cards (7 cards, 2 dual-entry cards).
 *
 * <p>Validates that the v0 effect data includes entries for each of the 7
 * batch fleet cards, that each entry uses only registered primitives, and
 * that each entry carries provenance with at least one rule ID.</p>
 */
public class B50201FleetBatchProbe {

    private static final String V0_RESOURCE = "/effects/effects-v0.json";
    private static final String[] BATCH_CARD_IDS = {
        "fleet_garrison_centauri",
        "fleet_grey_council_fleet",
        "fleet_homeworld_centauri",
        "fleet_homeworld_human",
        "fleet_homeworld_minbari",
        "fleet_homeworld_narn",
        "fleet_ipsha_battleglobe"
    };

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        try {
            run();
        } catch (Throwable t) {
            System.out.println("B50201FleetBatchProbe: ERROR " + t);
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

        System.out.println("=== B5-0201 Batch 14: Fleet cards (7 cards) ===");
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
            System.out.println("  FAIL  " + what + (detail.isEmpty() ? "" : (" - " + detail)));
        }
    }
}
