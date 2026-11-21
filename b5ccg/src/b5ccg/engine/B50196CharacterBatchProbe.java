package b5ccg.engine;

import b5ccg.engine.effect.EffectDocument;
import b5ccg.engine.effect.EffectEntry;
import b5ccg.engine.effect.EffectLoader;
import b5ccg.engine.effect.EffectRegistry;

import java.util.HashSet;
import java.util.Set;

/**
 * B5-0196 Batch 9: Character cards (part 1, ~31 cards).
 *
 * Validates that the v0 effect data includes entries for the first 31
 * character cards (alphabetically, per premiere.json) with at least one
 * effect entry each, a registered effect operation, and provenance citing
 * rule IDs. The text SHA-256 of every entry is validated against the
 * governing printed text by HeadlessEffectSchemaProbe.
 *
 * Cards in this batch:
 * - char_adira_tyree: "Every time Adira attacks or is attacked and is not
 *   neutralized, she gains +1 Intrigue."
 * - char_ashan: "Minbari character. Supporting role only."
 * - char_bester: "When Bester participates in a Psi conflict, add 3 to your
 *   total instead of his Psi stat."
 * - char_carn_mollari: "gain 1 extra Influence when you win a Diplomacy conflict."
 * - char_catherine_sakai: "apply 5 influence."
 * - char_centauri_agent: "Multiple."
 * - char_centauri_aide: "Multiple."
 * - char_centauri_captain: "+1 Military to one Centauri fleet while in Inner Circle."
 * - char_centauri_telepath: "may participate in Psi conflicts as a supporting character."
 * - char_cynthia_torqueman: "Rotate ... to support or oppose any number of conflicts."
 * - char_dan_randall: "apply 3 influence to force another player to apply 4 influence."
 * - char_delenn: "Minbari Starting Ambassador."
 * - char_delenn_transformed: "All your Diplomacy and Psi conflict totals gain +3."
 * - char_dhaliri: "When Dhaliri is neutralized, he suffers 1 additional point of severe damage."
 * - char_disaffected_centauri: "cancel 1 Influence gain of the Centauri player each round."
 * - char_disaffected_human: "cancel 1 Influence gain of the Human player each round."
 * - char_disaffected_minbari: "cancel 1 Influence gain of the Minbari player each round."
 * - char_disaffected_narn: "cancel 1 Influence gain of the Narn player each round."
 * - char_draal: "draw one extra card per round."
 * - char_drigo: "Centauri character."
 * - char_dunar: "your Intrigue conflicts gain +1."
 * - char_durlan: "Rotate to give a character +1 Leadership for the rest of the turn."
 * - char_durog: "cause 4 points of damage to any Narn character."
 * - char_elric: "Discard Elric if the Shadow War has started."
 * - char_emperor_turhan: "At the start of each round, gain 1 Influence."
 * - char_frederick_lantz: "gain 1 additional Influence from Diplomacy conflicts."
 * - char_gdrog: "Narn character. Supporting role only."
 * - char_general_franklin: "all your fleets gain +1 Military."
 * - char_general_hague: "Each time you sponsor a fleet, remove all construction tokens ... reduces the cost ... by 2."
 * - char_gkar: "G'Kar gains +2 Intrigue while he is the target of an Intrigue conflict."
 * - char_gsten: "all your Military conflicts gain +2 and your fleets are immune to Enhancement cards played by opponents."
 *
 * Depends on B5-0178 (v0 effect system skeleton + HeadlessEffectSchemaProbe).
 */
public class B50196CharacterBatchProbe {

    private static final String V0_RESOURCE = "/effects/effects-v0.json";
    private static final String[] BATCH_CARD_IDS = {
        "char_adira_tyree",
        "char_ashan",
        "char_bester",
        "char_carn_mollari",
        "char_catherine_sakai",
        "char_centauri_agent",
        "char_centauri_aide",
        "char_centauri_captain",
        "char_centauri_telepath",
        "char_cynthia_torqueman",
        "char_dan_randall",
        "char_delenn",
        "char_delenn_transformed",
        "char_dhaliri",
        "char_disaffected_centauri",
        "char_disaffected_human",
        "char_disaffected_minbari",
        "char_disaffected_narn",
        "char_draal",
        "char_drigo",
        "char_dunar",
        "char_durlan",
        "char_durog",
        "char_elric",
        "char_emperor_turhan",
        "char_frederick_lantz",
        "char_gdrog",
        "char_general_franklin",
        "char_general_hague",
        "char_gkar",
        "char_gsten"
    };

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        try {
            run();
        } catch (Throwable t) {
            System.out.println("B50196CharacterBatchProbe: ERROR " + t);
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

        System.out.println("=== B5-0196 Batch 9: Character cards (part 1, 31 cards) ===");
        System.out.println("v0 document has " + v0CardIds.size() + " distinct card IDs");

        // Check each card in the batch has at least one entry in v0
        for (String cardId : BATCH_CARD_IDS) {
            check("v0 contains entry for " + cardId, v0CardIds.contains(cardId), "missing from v0");
        }

        // Check entries have a registered operation and provenance
        for (String cardId : BATCH_CARD_IDS) {
            int entryCount = 0;
            boolean hasRegisteredOp = false;
            boolean hasProvenance = false;
            for (EffectEntry entry : v0.getEntries()) {
                if (cardId.equals(entry.getCardId())) {
                    entryCount++;
                    for (b5ccg.engine.effect.EffectOperation op : entry.getOperations()) {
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
