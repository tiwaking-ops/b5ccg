package b5ccg.engine;

import b5ccg.engine.effect.EffectDocument;
import b5ccg.engine.effect.EffectEntry;
import b5ccg.engine.effect.EffectLoader;
import b5ccg.engine.effect.EffectRegistry;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

public class B50296TriggeredProbe {
    private static final String V0_RESOURCE = "/effects/effects-v0.json";
    private static final List<String> BATCH_CARD_IDS = Arrays.asList(
            "char_catherine_sakai","enh_commerce_raiding","group_commercial_telepaths","group_counterintelligence",
            "char_cynthia_torqueman","group_damage_control_team","group_diplomatic_corps","group_extended_contacts",
            "fleet_fleet_of_the_line","enh_forced_commitment","group_government_opposition","fleet_heavy_fleet",
            "group_isn","loc_immolan_v","group_imperial_telepaths","group_influential_lords",
            "group_interstellar_corporation","enh_judgment_by_success","char_lady_ladira","char_luis_santiago",
            "group_military_cadre","group_military_telepaths","loc_minbari_protectorate","char_minister_malachi",
            "char_nafar","group_narn_rabble","group_observers","loc_proxima_iii",
            "loc_quadrant_37","group_rabble_rousers","group_ranger_strike_team","group_rangers_surveillance",
            "char_rathenn","group_religious_caste","char_rogue_soul_hunter","group_secret_police",
            "loc_sleeping_zhadum","group_thenta_makur","loc_transfer_point_io","char_tupari",
            "enh_vital_interests","fleet_vree_saucers","group_war_college","group_wind_swords",
            "char_zack_allen"
    );

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        try { run(); }
        catch (Throwable t) {
            System.out.println("B50296TriggeredProbe: ERROR " + t);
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
