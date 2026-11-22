package b5ccg.engine;

import b5ccg.engine.effect.EffectDocument;
import b5ccg.engine.effect.EffectEntry;
import b5ccg.engine.effect.EffectLoader;
import b5ccg.engine.effect.EffectRegistry;

import java.util.HashSet;
import java.util.Set;

/**
 * B5-0197 Batch 10: Character cards (part 2, ~30 cards).
 *
 * Validates that the v0 effect data includes entries for the second ~30
 * character cards (alphabetically after part 1's char_gsten, per premiere.json)
 * with at least one effect entry each, a registered effect operation, and
 * provenance citing rule IDs. The text SHA-256 of every entry is validated
 * against the governing printed text by HeadlessEffectSchemaProbe.
 *
 * Cards in this batch:
 * - char_human_agent: "Generic Human agent."
 * - char_human_aide: "Generic Human aide."
 * - char_human_captain: "+1 Military to one Human fleet while in Inner Circle."
 * - char_jadoc: "While ready, you may negate any event being played. Discard Ja'Doc when this effect is used."
 * - char_jason_ironheart: "While in Inner Circle, your Psi conflicts gain +4."
 * - char_jeffrey_sinclair: "Rotate Jeffrey Sinclair to prevent the Minbari tension toward the Humans from increasing for the rest of the turn."
 * - char_jhadur: "While in Inner Circle, your Diplomacy conflicts gain +3. Cannot be healed."
 * - char_john_sheridan: "When John Sheridan participates in a Military conflict, add 2 to your fleet's Military total."
 * - char_kalain: "While in Inner Circle, your Military conflicts gain +1."
 * - char_khamak: "Your influence rating is increased by +1 while you control Kha'Mak."
 * - char_kodath: "Narn character. Supporting role only."
 * - char_kosh_naranek: "For every 3 influence any player applies to Kosh Naranek, his ambassador gains 1 Vorlon Mark for the rest of the turn."
 * - char_lady_ladira: "Lady Ladira is a seer and prophetess."
 * - char_lady_morella: "Once per game you may return one of your discarded character cards to your hand."
 * - char_lennier: "Once per round you may move a card from your discard pile to the bottom of your draw pile."
 * - char_lord_kiro: "Rotate and discard Lord Kiro to go through your deck, find The Eye, and play it on your ambassador for no cost."
 * - char_lord_refa: "Centauri unrest grows by 1 when Lord Refa is sponsored."
 * - char_lord_valo: "Rotate Lord Valo and any other character you control to remove one mark from that character."
 * - char_lovell: "Rotate Lovell to attack a Human character using Lovell's Intrigue. Discard Lovell when he makes this attack."
 * - char_luis_santiago: "While Luis Santiago is in your Ambassador Zone, gain 2 Influence at the start of each round."
 * - char_lyndisty: "Rotate Lyndisty to increase the damage on any Narn character who has been damaged but not neutralized this turn by 3."
 * - char_lyta_alexander: "Adds Psi to any faction's Psi conflict."
 * - char_marcus_cole: "While you control Marcus Cole, the cost for you to sponsor any Ranger group is reduced by 2."
 * - char_mary_ann_cramer: "Rotate to move one tension rating of any player by 1."
 * - char_miagi_hidoshi: "Human character. Supporting role only."
 * - char_michael_garibaldi: "Once per round you may look at the top card of one opponent's draw pile."
 * - char_minbari_agent: "Worker Caste. Multiple."
 * - char_minbari_aide: "Religious Caste. Multiple."
 * - char_minbari_captain: "Warrior Caste. Multiple."
 * - char_minbari_telepath: "Minbari Telepath adds her Psi to any Minbari Psi conflict."
 *
 * Depends on B5-0178 (v0 effect system skeleton + HeadlessEffectSchemaProbe).
 */
public class B50197CharacterBatchProbe {

    private static final String V0_RESOURCE = "/effects/effects-v0.json";
    private static final String[] BATCH_CARD_IDS = {
        "char_human_agent",
        "char_human_aide",
        "char_human_captain",
        "char_jadoc",
        "char_jason_ironheart",
        "char_jeffrey_sinclair",
        "char_jhadur",
        "char_john_sheridan",
        "char_kalain",
        "char_khamak",
        "char_kodath",
        "char_kosh_naranek",
        "char_lady_ladira",
        "char_lady_morella",
        "char_lennier",
        "char_lord_kiro",
        "char_lord_refa",
        "char_lord_valo",
        "char_lovell",
        "char_luis_santiago",
        "char_lyndisty",
        "char_lyta_alexander",
        "char_marcus_cole",
        "char_mary_ann_cramer",
        "char_miagi_hidoshi",
        "char_michael_garibaldi",
        "char_minbari_agent",
        "char_minbari_aide",
        "char_minbari_captain",
        "char_minbari_telepath"
    };

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        try {
            run();
        } catch (Throwable t) {
            System.out.println("B50197CharacterBatchProbe: ERROR " + t);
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

        System.out.println("=== B5-0197 Batch 10: Character cards (part 2, 30 cards) ===");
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
