package b5ccg.engine;

import b5ccg.engine.effect.EffectDocument;
import b5ccg.engine.effect.EffectEntry;
import b5ccg.engine.effect.EffectLoader;
import b5ccg.engine.effect.EffectRegistry;

import java.util.HashSet;
import java.util.Set;

/**
 * B5-0191 Batch 4: Non-starter Conflict cards (part 2, ~19 cards).
 *
 * Validates that the v0 effect data includes entries for non-starter conflict
 * cards, each with a loser-penalty operation per printed text and provenance
 * citing rule IDs.
 *
 * Cards in this batch (the next 19 non-starter conflict cards after Batch 3,
 * alphabetical, that had no v0 entry yet):
 * - conf_affirmation_of_peace: "If this conflict succeeds, all tensions for all players are lowered by 1..." (premiere).
 *   EXEMPT from the loser-penalty assertion: its printed text grants a Babylon 5 vote
 *   and lowers all tensions, imposing no loser penalty. Instead it must carry a
 *   TENSION_CHANGE_ALL_OTHERS entry and a BABYLON5_VOTE entry.
 * - conf_alliance: "Target another race with whom you have a mutual tension of 1..." (premiere)
 * - conf_bio_weapon_discovery: "If you lose by 5 or more, discard one supporting or non-ambassador Inner Circle character." (premiere)
 * - conf_dishonor: "If successful, this card becomes an aftermath on the target ambassador..." (premiere)
 * - conf_establish_base: "If any fleet attacks occur during this conflict, Babylon 5 loses 2 influence." (premiere)
 * - conf_loss_of_support: "If successful, the target must discard one group of your choice." (premiere)
 * - conf_muddy_the_waters: "this card becomes a faction enhancement for you..." (premiere)
 * - conf_nakalen_feeder: "Whichever player generates the lowest total must return one supporting character to his hand..." (premiere)
 * - conf_neutrality_treaty: "Characters and fleets of your races cannot attack each other." (premiere)
 * - conf_non_aggression_pact: "Factions of the two races cannot target each other with Military conflicts..." (premiere)
 * - conf_non_aligned_support: "end the effect of any previous Non-Aligned Support conflict..." (premiere)
 * - conf_parliament_of_dreams: "For each 10 points by which this conflict succeeds, characters and fleets cannot attack for one turn." (premiere)
 * - conf_peacekeeping: "If you succeed, the war ends and both participants lose 2 influence." (premiere)
 * - conf_precision_strike: "for each 5 points by which this conflict succeeded, discard one card of your choice." (premiere)
 * - conf_psi_attack: "If successful, the target character is rotated if ready." (premiere)
 * - conf_psi_interrogation: "If successful, reveal all hidden agendas besides your own." (premiere)
 * - conf_purge_the_disloyal: "force another player to discard one supporting character of your race." (premiere)
 * - conf_raid_shipping: "factions of the target race lose 1 influence." (premiere)
 * - conf_rally_the_people: "For each 15 points by which this conflict succeeds, gain +1 influence." (premiere)
 *
 * Depends on B5-0178 (v0 effect system skeleton + HeadlessEffectSchemaProbe).
 * Depends on B5-0190 (batch 3 non-starter conflicts).
 */
public class B50191NonStarterConflictBatchProbe {

    private static final String V0_RESOURCE = "/effects/effects-v0.json";
    private static final String[] BATCH_CARD_IDS = {
        "conf_affirmation_of_peace",
        "conf_alliance",
        "conf_bio_weapon_discovery",
        "conf_dishonor",
        "conf_establish_base",
        "conf_loss_of_support",
        "conf_muddy_the_waters",
        "conf_nakalen_feeder",
        "conf_neutrality_treaty",
        "conf_non_aggression_pact",
        "conf_non_aligned_support",
        "conf_parliament_of_dreams",
        "conf_peacekeeping",
        "conf_precision_strike",
        "conf_psi_attack",
        "conf_psi_interrogation",
        "conf_purge_the_disloyal",
        "conf_raid_shipping",
        "conf_rally_the_people"
    };

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        try {
            run();
        } catch (Throwable t) {
            System.out.println("B50191NonStarterConflictBatchProbe: ERROR " + t);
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

        System.out.println("=== B5-0191 Batch 4: Non-starter Conflict Cards (part 2) ===");
        System.out.println("v0 document has " + v0CardIds.size() + " distinct card IDs");

        // Check each card in the batch has at least one entry in v0
        for (String cardId : BATCH_CARD_IDS) {
            check("v0 contains entry for " + cardId, v0CardIds.contains(cardId), "missing from v0");
        }

        // Check entries have proper loser penalty operations
        for (String cardId : BATCH_CARD_IDS) {
            int entryCount = 0;
            boolean hasLoserPenaltyOp = false;
            boolean hasTensionChangeAll = false;
            boolean hasBabylon5Vote = false;
            for (EffectEntry entry : v0.getEntries()) {
                if (cardId.equals(entry.getCardId())) {
                    entryCount++;
                    for (b5ccg.engine.effect.EffectOperation op : entry.getOperations()) {
                        String prim = op.getPrimitive();
                        if ("ROTATE_TARGET".equals(prim) || "INFLUENCE_LOSE".equals(prim)
                                || "DISCARD".equals(prim) || "STAT_MODIFY".equals(prim)) {
                            hasLoserPenaltyOp = true;
                        }
                        if ("TENSION_CHANGE_ALL_OTHERS".equals(prim)) {
                            hasTensionChangeAll = true;
                        }
                        if ("BABYLON5_VOTE".equals(prim)) {
                            hasBabylon5Vote = true;
                        }
                    }
                }
            }
            check(cardId + " has at least one effect entry", entryCount > 0, "entries: " + entryCount);
            if ("conf_affirmation_of_peace".equals(cardId)) {
                // Printed text lowers all tensions and calls a Babylon 5 vote;
                // it imposes no loser penalty. Assert its real contract instead.
                check(cardId + " has TENSION_CHANGE_ALL_OTHERS (lowers all tensions)",
                        hasTensionChangeAll, "no TENSION_CHANGE_ALL_OTHERS operation");
                check(cardId + " has BABYLON5_VOTE (calls a Babylon 5 vote)",
                        hasBabylon5Vote, "no BABYLON5_VOTE operation");
            } else {
                check(cardId + " has loser penalty operation", hasLoserPenaltyOp, "no penalty primitive found");
            }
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
