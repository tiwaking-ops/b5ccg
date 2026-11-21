package b5ccg.engine;

import b5ccg.engine.effect.EffectDocument;
import b5ccg.engine.effect.EffectEntry;
import b5ccg.engine.effect.EffectLoader;
import b5ccg.engine.effect.EffectOperation;
import b5ccg.engine.effect.EffectRegistry;

import java.util.HashSet;
import java.util.Set;

/**
 * B5-0219 Starter implementation batch COST_MODIFIER (data lane): 1 card
 * uncovered (Appendix B, proposal-starter-deck-card-transcription-and-implementation-v1),
 * reworded 2026-11-07 per
 * docs/project-status-amendments/2026-11-07-opencode-mimo-v2-6-flash-free-01-B5-0219..0224-reworded.md.
 *
 * Validates that the v0 effect data includes a declarative entry for the
 * batch's single card, with at least one operation per printed text and
 * provenance citing rule IDs. Data lane only: engine registration
 * (CardEffects behaviourReferences) and census covered are NOT part of this
 * row - they are owned by the batch's separate behaviour-lane row (the
 * B5-0251 pattern), so unlike B50217AgendaWinProbe and
 * B50218ConflictVariantBatchProbe this probe deliberately carries no
 * behaviour-lane half: those checks here would be red until that future row
 * lands, and the data lane must not gate on work it does not own.
 *
 * Card in this batch:
 * - char_hedronn (Hedronn, Minbari Character): printed text "Rotate Hedronn
 *   and target a Minbari character. The target character rotates (for no
 *   effect)." - modelled as the rotation family's ROTATE_TARGET with count 1
 *   against a Minbari-character target filter (the char_gsten-class precedent
 *   for target filters; RB:III/ready-and-rotated-cards defines rotate, and
 *   the entry sits under RB:IV/character-cards).
 *
 * Depends on B5-0178 (v0 effect system skeleton + HeadlessEffectSchemaProbe).
 */
public class B50219CostModifierBatchProbe {

    private static final String V0_RESOURCE = "/effects/effects-v0.json";
    private static final String BATCH_CARD_ID = "char_hedronn";
    private static final String EXPECTED_PRIMITIVE = "ROTATE_TARGET";

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        try {
            run();
        } catch (Throwable t) {
            System.out.println("B50219CostModifierBatchProbe: ERROR " + t);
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

        System.out.println("=== B5-0219 Starter implementation batch COST_MODIFIER (data lane) ===");
        System.out.println("v0 document has " + v0CardIds.size() + " distinct card IDs");

        check("v0 contains entry for " + BATCH_CARD_ID,
                v0CardIds.contains(BATCH_CARD_ID), "missing from v0");

        int entryCount = 0;
        int totalOps = 0;
        boolean expectedPrimitiveFound = false;
        for (EffectEntry entry : v0.getEntries()) {
            if (BATCH_CARD_ID.equals(entry.getCardId())) {
                entryCount++;
                totalOps += entry.getOperations().size();
                for (EffectOperation op : entry.getOperations()) {
                    if (EXPECTED_PRIMITIVE.equals(op.getPrimitive())) {
                        expectedPrimitiveFound = true;
                    }
                }
            }
        }
        check(BATCH_CARD_ID + " has at least one effect entry", entryCount > 0,
                "entries: " + entryCount);
        check(BATCH_CARD_ID + " has at least one operation", totalOps > 0,
                "operations: " + totalOps);
        check(BATCH_CARD_ID + " carries the " + EXPECTED_PRIMITIVE
                        + " primitive per printed text",
                expectedPrimitiveFound, "expected " + EXPECTED_PRIMITIVE);

        boolean provenanceMissing = false;
        for (EffectEntry entry : v0.getEntries()) {
            if (BATCH_CARD_ID.equals(entry.getCardId())) {
                if (entry.getProvenance() == null
                        || entry.getProvenance().getRuleIds().isEmpty()) {
                    provenanceMissing = true;
                }
            }
        }
        check("all batch entries have provenance with rule IDs", !provenanceMissing,
                "missing provenance or empty ruleIds");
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
