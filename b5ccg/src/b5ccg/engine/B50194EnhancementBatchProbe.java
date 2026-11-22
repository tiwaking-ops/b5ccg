package b5ccg.engine;

import b5ccg.engine.effect.EffectDocument;
import b5ccg.engine.effect.EffectEntry;
import b5ccg.engine.effect.EffectLoader;
import b5ccg.engine.effect.EffectOperation;
import b5ccg.engine.effect.EffectRegistry;

import java.util.HashSet;
import java.util.Set;

public class B50194EnhancementBatchProbe {

    private static final String V0_RESOURCE = "/effects/effects-v0.json";
    private static final String[] BATCH_CARD_IDS = {
        "enh_armed_resistance",
        "enh_assault_troops",
        "enh_backroom_dealing",
        "enh_book_of_gquan",
        "enh_censure",
        "enh_commerce_raiding",
        "enh_concealed_weapon",
        "enh_covert_allies",
        "enh_crystal_cities",
        "enh_draft",
        "enh_energy_mines",
        "enh_fixed_in_their_ways",
        "enh_fleet_support_base",
        "enh_forced_commitment",
        "enh_isolated",
        "enh_isolationism",
        "enh_judgment_by_success",
        "enh_latent_telepath",
        "enh_luxuries_of_homeworld",
        "enh_mass_drivers",
        "enh_mines",
        "enh_overworked",
        "enh_personal_protection",
        "enh_planetary_defenses",
        "enh_power_posturing",
        "enh_prophecy",
        "enh_psi_bodyguard",
        "enh_pulling_strings",
        "enh_salvage_yard",
        "enh_secondary_control",
        "enh_security_training",
        "enh_shunned",
        "enh_stealth_technology",
        "enh_the_eye",
        "enh_upgraded_defenses",
        "enh_vital_interests",
        "enh_working_relationship"
    };

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        try {
            run();
        } catch (Throwable t) {
            System.out.println("B50194EnhancementBatchProbe: ERROR " + t);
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

        System.out.println("=== B5-0194 Batch 7: Enhancement Cards ===");
        System.out.println("v0 document has " + v0CardIds.size() + " distinct card IDs");

        for (String cardId : BATCH_CARD_IDS) {
            check("v0 contains entry for " + cardId, v0CardIds.contains(cardId), "missing from v0");
        }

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
