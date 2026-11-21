package b5ccg.engine;

import java.util.List;

/** B5-0268: Miagi Hidoshi and Drigo are reachable from the engine. */
public class B50268OwnerWiringProbe {
    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        try { run(); }
        catch (Throwable t) {
            System.out.println("B50268OwnerWiringProbe: ERROR " + t);
            System.out.println("RESULT: FAIL (exception)");
            System.exit(2); return;
        }
        System.out.println("RESULT: " + (failures == 0 ? "PASS" : "FAIL")
                + " (" + checks + " checks, " + failures + " failures)");
        System.exit(failures == 0 ? 0 : 1);
    }

    private static void run() {
        for (String id : new String[] { "char_miagi_hidoshi", "char_drigo" }) {
            check("behaviourReferences contains " + id,
                    CardEffects.behaviourReferences().contains(id), "absent");
            List<CardEffects.Clause> cl = CardEffects.clausesFor(id);
            check("clausesFor(" + id + ") non-empty", !cl.isEmpty(), "empty");
        }

        List<CardEffects.Clause> miagi = CardEffects.clausesFor("char_miagi_hidoshi");
        check("Miagi Hidoshi carries a PAY_2_DIPLOMACY_MODIFY clause",
                hasKind(miagi, CardEffects.ClauseKind.PAY_2_DIPLOMACY_MODIFY), "none");
        check("Miagi Hidoshi pays 2 influence per +1 Diplomacy (magnitude 1)",
                magnitudeOf(miagi, CardEffects.ClauseKind.PAY_2_DIPLOMACY_MODIFY) == 1,
                "got " + magnitudeOf(miagi, CardEffects.ClauseKind.PAY_2_DIPLOMACY_MODIFY));
        check("Miagi Hidoshi clause quotes the printed cap of 10 Diplomacy",
                textOf(miagi, CardEffects.ClauseKind.PAY_2_DIPLOMACY_MODIFY).contains("10 Diplomacy"),
                "printed text missing");

        List<CardEffects.Clause> drigo = CardEffects.clausesFor("char_drigo");
        check("Drigo carries a CHARACTER_ENHANCEMENT_COST_REDUCTION clause",
                hasKind(drigo, CardEffects.ClauseKind.CHARACTER_ENHANCEMENT_COST_REDUCTION), "none");
        check("Drigo reduces the character-enhancement cost by 2 (magnitude 2)",
                magnitudeOf(drigo, CardEffects.ClauseKind.CHARACTER_ENHANCEMENT_COST_REDUCTION) == 2,
                "got " + magnitudeOf(drigo, CardEffects.ClauseKind.CHARACTER_ENHANCEMENT_COST_REDUCTION));
        check("Drigo clause names character enhancements",
                textOf(drigo, CardEffects.ClauseKind.CHARACTER_ENHANCEMENT_COST_REDUCTION).contains("enhancement"),
                "printed text missing");
    }

    private static boolean hasKind(List<CardEffects.Clause> cs, CardEffects.ClauseKind k) {
        for (CardEffects.Clause c : cs) if (c.getKind() == k) return true;
        return false;
    }

    private static int magnitudeOf(List<CardEffects.Clause> cs, CardEffects.ClauseKind k) {
        for (CardEffects.Clause c : cs) if (c.getKind() == k) return c.getMagnitude();
        return -1;
    }

    private static String textOf(List<CardEffects.Clause> cs, CardEffects.ClauseKind k) {
        for (CardEffects.Clause c : cs) if (c.getKind() == k) return c.getPrintedText();
        return "";
    }

    private static void check(String what, boolean ok, String detail) {
        checks++;
        if (ok) System.out.println("  PASS  " + what);
        else { failures++; System.out.println("  FAIL  " + what + (detail.isEmpty() ? "" : " - " + detail)); }
    }
}
