package b5ccg.engine;

import b5ccg.engine.effect.EffectDocument;
import b5ccg.engine.effect.EffectEntry;
import b5ccg.engine.effect.EffectLoader;
import b5ccg.engine.effect.EffectOperation;
import b5ccg.engine.effect.EffectRegistry;

import java.util.HashSet;
import java.util.Set;

/**
 * B5-0193 Batch 6: Group cards (26 cards, 1 starter).
 *
 * Validates that the v0 effect data includes entries for all group cards
 * per printed text, each with proper operations and provenance citing rule IDs.
 *
 * Cards in this batch:
 * - group_commercial_telepaths: rotate + target character, +Diplomacy = half Psi while rotated
 * - group_counterintelligence: rotate + target Intrigue conflict, characters take half damage when attacked
 * - group_damage_control_team: rotate + target fleet, fleet takes half damage when attacked
 * - group_diplomatic_corps: rotate + target character, +2 Diplomacy while rotated
 * - group_extended_contacts: rotate + target character, +2 Intrigue while rotated
 * - group_government_opposition: choose race, rotate + apply influence = cost of target group of that race
 * - group_imperial_telepaths: rotate to draw 2 cards, place 3 cards at bottom of deck
 * - group_influential_lords: if conflict can increase Centauri influence, rotate for +5 Diplomacy or +3 Intrigue
 * - group_interstellar_corporation: Multiple; another voting player may apply influence for you with permission
 * - group_isn: Media trait; rotate to reverse a tension change since last action
 * - group_military_cadre: rotate + target character, +2 Leadership while rotated
 * - group_military_telepaths: rotate + target character, +Military = half Psi while rotated
 * - group_motivated_leaders: while target of war conflict, all characters +1 Leadership
 * - group_narn_rabble: rotate + target character (ability 4 or less), character rotates for no effect
 * - group_observers: Multiple; target willing player, faction aftermaths need your approval/discard
 * - group_psi_corps_intelligence: Psi Corps Group; sponsor-as-if-not-Psi-Corps, half cost if Psi Cop ambassador;
 *   rotate to look at top 2 cards or initiate extra Psi Conflict, look at top 4 cards
 * - group_rabble_rousers: target race when played, rotate for extra damage = racial tension
 * - group_rangers_surveillance: Ranger Group; requires 1 Vorlon Mark to sponsor; +10 influence for initiative
 * - group_ranger_strike_team: Ranger Group; rotate fleets for +1 influence per 5 Military (cap 19 unless Shadow War)
 * - group_religious_caste: +1 unrest when sponsored; worker/warrior Minbari -1 abilities, religious +1 Diplomacy/+1 Leadership
 * - group_secret_police: rotate + target character, +Intrigue = half Psi while rotated
 * - group_spin_doctors: rotate + target Diplomacy conflict, characters take half damage when attacked
 * - group_thenta_makur: all Narn in play gain a Strife Mark while in play
 * - group_warrior_caste: +1 unrest when sponsored; religious/worker Minbari -1 abilities, warrior +1 Intrigue/+1 Leadership
 * - group_war_college: cost to sponsor character with Leadership > 0 reduced by 2
 * - group_wind_swords: +1 Minbari unrest when sponsored; sponsor cost for Minbari fleet/character reduced by 2
 *
 * Depends on B5-0178 (v0 effect system skeleton + HeadlessEffectSchemaProbe).
 */
public class B50193GroupBatchProbe {

    private static final String V0_RESOURCE = "/effects/effects-v0.json";
    private static final String[] BATCH_CARD_IDS = {
        "group_commercial_telepaths",
        "group_counterintelligence",
        "group_damage_control_team",
        "group_diplomatic_corps",
        "group_extended_contacts",
        "group_government_opposition",
        "group_imperial_telepaths",
        "group_influential_lords",
        "group_interstellar_corporation",
        "group_isn",
        "group_military_cadre",
        "group_military_telepaths",
        "group_motivated_leaders",
        "group_narn_rabble",
        "group_observers",
        "group_psi_corps_intelligence",
        "group_rabble_rousers",
        "group_rangers_surveillance",
        "group_ranger_strike_team",
        "group_religious_caste",
        "group_secret_police",
        "group_spin_doctors",
        "group_thenta_makur",
        "group_warrior_caste",
        "group_war_college",
        "group_wind_swords"
    };

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        try {
            run();
        } catch (Throwable t) {
            System.out.println("B50193GroupBatchProbe: ERROR " + t);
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

        System.out.println("=== B5-0193 Batch 6: Group Cards ===");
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
                                || "UNROTATE_TARGET".equals(prim)
                                || "DISCARD".equals(prim) || "TENSION_CHANGE".equals(prim)
                                || "UNREST_CHANGE".equals(prim) || "CONVERT_INFLUENCE_TO_SUPPORT".equals(prim)
                                || "DRAW".equals(prim)) {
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
