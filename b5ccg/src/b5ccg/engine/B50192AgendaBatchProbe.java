package b5ccg.engine;

import b5ccg.engine.effect.EffectDocument;
import b5ccg.engine.effect.EffectEntry;
import b5ccg.engine.effect.EffectLoader;
import b5ccg.engine.effect.EffectOperation;
import b5ccg.engine.effect.EffectRegistry;

import java.util.HashSet;
import java.util.Set;

/**
 * B5-0192 Batch 5: Agenda cards (21 cards).
 *
 * Validates that the v0 effect data includes entries for all agenda cards
 * per printed text, each with proper operations and provenance citing rule IDs.
 *
 * Cards in this batch:
 * - agenda_a_rising_power: "+5 support to Diplomacy conflict; count 10 Diplomacy as +1 power"
 * - agenda_alliance_of_races: "transfer 1 influence per turn to Babylon 5"
 * - agenda_as_it_was_meant_to_be: "ambassador gains a Destiny Mark on conflict win"
 * - agenda_defense_in_depth: "fleets +2 Military when targeted; locations +5 Military"
 * - agenda_finish_the_war: "lose 1 influence to raise tension; tension 5 = war"
 * - agenda_forced_evolution: "Requires 5 Shadow Marks; power = Shadow - Vorlon influence"
 * - agenda_growth_in_chaos: "ambassador gains Shadow Mark; count 2 Shadow Marks as 1 power"
 * - agenda_higher_calling: "count 2 Destiny Marks as 1 power; ambassador +4 abilities"
 * - agenda_imperialism: "ambassador +2 Leadership; +2 influence per location captured"
 * - agenda_infiltrate_and_exploit: "apply 5 influence for Intrigue conflict; gain/lose influence"
 * - agenda_knowledge_is_power: "ambassador +2 Intrigue; apply 7 influence for Intrigue"
 * - agenda_leading_the_races: "sponsor cost reduced per Destiny Mark; racial types as power"
 * - agenda_maintain_the_peace: "20 Military fleets to sponsor; peace tokens as power"
 * - agenda_meddling_with_others: "ambassador gains Doom Mark; apply 5 influence per conflict"
 * - agenda_never_again: "fleets +2 Military when targeted; fleet Military > 4 as power"
 * - agenda_order_above_all: "Requires 5 Vorlon Marks; power = Vorlon - Shadow influence"
 * - agenda_peace_in_our_time: "3 Babylon 5 influence as 1 power; lower tension by 1"
 * - agenda_power_politics: "ambassador +1 Diplomacy; apply 9 influence for Diplomacy conflict"
 * - agenda_revenge: "fleets +2 Military vs Centauri; tension as power; +2 influence per location"
 * - agenda_rise_of_the_republic: "fleets +1 Military; highest tension as power"
 * - agenda_servants_of_order: "ambassador gains Vorlon Mark; count 2 Vorlon Marks as 1 power"
 * - agenda_seizing_advantage: "apply 5 influence; play conflict from discard; Doom Mark + power"
 * - agenda_strength_in_adversity: "rotate for support/opposition = influence differential"
 * - agenda_support_of_the_mighty: "sponsor cost reduced for ability 6+; ready characters as power"
 * - agenda_the_hope_of_peace: "characters +1 Diplomacy; 4 Babylon 5 influence as 1 power"
 * - agenda_total_war: "ambassador -2 Diplomacy + Doom Mark; +2 Leadership while at war"
 *
 * Depends on B5-0178 (v0 effect system skeleton + HeadlessEffectSchemaProbe).
 */
public class B50192AgendaBatchProbe {

    private static final String V0_RESOURCE = "/effects/effects-v0.json";
    private static final String[] BATCH_CARD_IDS = {
        "agenda_a_rising_power",
        "agenda_alliance_of_races",
        "agenda_as_it_was_meant_to_be",
        "agenda_defense_in_depth",
        "agenda_finish_the_war",
        "agenda_forced_evolution",
        "agenda_growth_in_chaos",
        "agenda_higher_calling",
        "agenda_imperialism",
        "agenda_infiltrate_and_exploit",
        "agenda_knowledge_is_power",
        "agenda_leading_the_races",
        "agenda_maintain_the_peace",
        "agenda_meddling_with_others",
        "agenda_never_again",
        "agenda_order_above_all",
        "agenda_peace_in_our_time",
        "agenda_power_politics",
        "agenda_revenge",
        "agenda_rise_of_the_republic",
        "agenda_servants_of_order",
        "agenda_seizing_advantage",
        "agenda_strength_in_adversity",
        "agenda_support_of_the_mighty",
        "agenda_the_hope_of_peace",
        "agenda_total_war"
    };

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        try {
            run();
        } catch (Throwable t) {
            System.out.println("B50192AgendaBatchProbe: ERROR " + t);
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

        System.out.println("=== B5-0192 Batch 5: Agenda Cards ===");
        System.out.println("v0 document has " + v0CardIds.size() + " distinct card IDs");

        // Check each card in the batch has at least one entry in v0
        for (String cardId : BATCH_CARD_IDS) {
            check("v0 contains entry for " + cardId, v0CardIds.contains(cardId), "missing from v0");
        }

        // Check entries have valid operations and provenance
        for (String cardId : BATCH_CARD_IDS) {
            int entryCount = 0;
            boolean hasValidOp = false;
            for (EffectEntry entry : v0.getEntries()) {
                if (cardId.equals(entry.getCardId())) {
                    entryCount++;
                    for (EffectOperation op : entry.getOperations()) {
                        String prim = op.getPrimitive();
                        if ("INFLUENCE_GAIN".equals(prim) || "INFLUENCE_LOSE".equals(prim)
                                || "STAT_MODIFY".equals(prim) || "MARK_GRANT".equals(prim)
                                || "MARK_PURGE".equals(prim) || "ROTATE_TARGET".equals(prim)
                                || "DISCARD".equals(prim) || "TENSION_CHANGE".equals(prim)
                                || "UNREST_CHANGE".equals(prim)
                                || "CONVERT_INFLUENCE_TO_SUPPORT".equals(prim)) {
                            hasValidOp = true;
                        }
                    }
                }
            }
            check(cardId + " has at least one effect entry", entryCount > 0, "entries: " + entryCount);
            check(cardId + " has valid effect operation", hasValidOp, "no valid primitive found");
        }

        // Verify provenance
        int missingProvenance = 0;
        int missingRuleIds = 0;
        int missingSha = 0;
        int missingScope = 0;
        for (EffectEntry entry : v0.getEntries()) {
            for (String cardId : BATCH_CARD_IDS) {
                if (cardId.equals(entry.getCardId())) {
                    if (entry.getProvenance() == null) {
                        missingProvenance++;
                    } else {
                        if (entry.getProvenance().getRuleIds().isEmpty()) {
                            missingRuleIds++;
                        }
                        if (entry.getProvenance().getTextSha256() == null) {
                            missingSha++;
                        }
                        if (entry.getProvenance().getPrintingScope() == null) {
                            missingScope++;
                        }
                    }
                }
            }
        }
        check("all batch entries have provenance", missingProvenance == 0,
                missingProvenance + " missing provenance");
        check("all batch entries have rule IDs", missingRuleIds == 0,
                missingRuleIds + " missing rule IDs");
        check("all batch entries have text SHA-256", missingSha == 0,
                missingSha + " missing text SHA-256");
        check("all batch entries have printing scope", missingScope == 0,
                missingScope + " missing printing scope");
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
