package b5ccg.engine;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

public class B50299RestrictionProbe {
    private static final List<String> BATCH_CARD_IDS = Arrays.asList(
            "char_disaffected_centauri",
            "char_disaffected_human",
            "char_disaffected_minbari",
            "char_disaffected_narn",
            "aftermath_disgrace",
            "char_emperor_turhan",
            "event_fleets_on_the_border",
            "event_forces_collide",
            "fleet_garrison_centauri",
            "fleet_grey_council_fleet",
            "enh_isolated",
            "enh_isolationism",
            "event_lockdown",
            "aftermath_nightmares",
            "aftermath_no_escape",
            "enh_overworked",
            "enh_personal_protection",
            "enh_planetary_defenses",
            "fleet_reserve_human",
            "enh_secondary_control",
            "char_senator_voudreau",
            "event_sneak_attack",
            "event_subliminal_influence",
            "event_the_opposition_rises",
            "aftermath_vendetta",
            "event_war_by_popular_decree"
    );

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        try { run(); }
        catch (Throwable t) {
            System.out.println("B50299RestrictionProbe: ERROR " + t);
            System.out.println("RESULT: FAIL (exception)");
            System.exit(2); return;
        }
        System.out.println("RESULT: " + (failures == 0 ? "PASS" : "FAIL")
                + " (" + checks + " checks, " + failures + " failures)");
        System.exit(failures == 0 ? 0 : 1);
    }

    private static void run() {
        Set<String> refs = CardEffects.behaviourReferences();
        for (String id : BATCH_CARD_IDS) {
            check("behaviourReferences contains " + id, refs.contains(id), "missing");
            check("clausesFor(" + id + ") non-empty",
                    !CardEffects.clausesFor(id).isEmpty(), "empty");
            boolean printed = false;
            for (CardEffects.Clause c : CardEffects.clausesFor(id)) {
                if (c.getPrintedText() != null && !c.getPrintedText().trim().isEmpty()) {
                    printed = true;
                    break;
                }
            }
            check("clausesFor(" + id + ") carries printed text", printed, "no printed text");
        }
    }

    private static void check(String what, boolean ok, String detail) {
        checks++;
        if (ok) System.out.println("  PASS  " + what);
        else { failures++; System.out.println("  FAIL  " + what + (detail.isEmpty() ? "" : " - " + detail)); }
    }
}