package b5ccg.engine;

import b5ccg.engine.effect.EffectDocument;
import b5ccg.engine.effect.EffectEntry;
import b5ccg.engine.effect.EffectLoader;
import b5ccg.engine.effect.EffectRegistry;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

public class B50297StatModifierProbe {
    private static final String V0_RESOURCE = "/effects/effects-v0.json";
    private static final List<String> BATCH_CARD_IDS = Arrays.asList(
            "enh_armed_resistance",
            "enh_assault_troops",
            "enh_backroom_dealing",
            "char_bester",
            "aftermath_blood_oath",
            "enh_concealed_weapon",
            "enh_covert_allies",
            "char_delenn_transformed",
            "char_dunar",
            "char_gsten",
            "char_general_franklin",
            "fleet_ipsha_battleglobe",
            "aftermath_it_will_be_his_undoing",
            "char_jason_ironheart",
            "char_jhadur",
            "char_john_sheridan",
            "char_kosh_naranek",
            "enh_latent_telepath",
            "aftermath_left_vulnerable",
            "char_lord_refa",
            "char_lovell",
            "enh_luxuries_of_homeworld",
            "char_marcus_cole",
            "fleet_markab_fleet",
            "enh_mass_drivers",
            "char_morden",
            "char_neroon",
            "aftermath_personal_enemies",
            "enh_power_posturing",
            "enh_pulling_strings",
            "aftermath_racial_hatred",
            "char_sarah",
            "enh_security_training",
            "char_shakat",
            "enh_stealth_technology",
            "enh_the_eye",
            "fleet_third_battle_centauri",
            "enh_triluminary",
            "enh_vorlon_enhancement",
            "char_warleader_shakiri",
            "fleet_warleaders_fleet",
            "group_warrior_caste",
            "enh_working_relationship"
    );

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        try { run(); }
        catch (Throwable t) {
            System.out.println("B50297StatModifierProbe: ERROR " + t);
            System.out.println("RESULT: FAIL (exception)");
            System.exit(2); return;
        }
        System.out.println("RESULT: " + (failures == 0 ? "PASS" : "FAIL")
                + " (" + checks + " checks, " + failures + " failures)");
        System.exit(failures == 0 ? 0 : 1);
    }

    private static void run() throws Exception {
        EffectRegistry registry = EffectRegistry.defaultRegistry();
        EffectDocument v0 = EffectLoader.loadFromResource(V0_RESOURCE, registry);
        check("v0 document loads", v0 != null, "");
        Set<String> refs = CardEffects.behaviourReferences();
        for (String id : BATCH_CARD_IDS) {
            check("behaviourReferences contains " + id, refs.contains(id), "missing");
            check("clausesFor(" + id + ") non-empty",
                    !CardEffects.clausesFor(id).isEmpty(), "empty");
        }
    }

    private static void check(String what, boolean ok, String detail) {
        checks++;
        if (ok) System.out.println("  PASS  " + what);
        else { failures++; System.out.println("  FAIL  " + what + (detail.isEmpty() ? "" : " - " + detail)); }
    }
}
