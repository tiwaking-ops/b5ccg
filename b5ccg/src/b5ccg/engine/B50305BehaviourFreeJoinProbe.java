package b5ccg.engine;

import b5ccg.model.EffectCensusChecker;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/**
 * B5-0305 - R-05 BEHAVIOUR_FREE coverage-join probe.
 *
 * Fails without the B5-0305 change: before the R-05 ruling the checker's
 * coverage equality bound every census record, so a VANILLA or TRAIT_ONLY
 * record flagged covered=true as "nothing to wire" was a fatal finding.
 *
 * The probe drives the SAME public helper the gate class uses, on a small
 * synthetic census. It proves both halves of the ruling: the two
 * behaviour-free classes are exempt on both sides of the join, and every
 * behaviour-bearing class is still bound by strict equality.
 */
public class B50305BehaviourFreeJoinProbe {

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        try {
            run();
        } catch (Throwable t) {
            System.out.println("B50305BehaviourFreeJoinProbe: ERROR " + t);
            System.out.println("RESULT: FAIL (exception)");
            System.exit(2);
            return;
        }
        System.out.println("RESULT: " + (failures == 0 ? "PASS" : "FAIL")
                + " (" + checks + " checks, " + failures + " failures)");
        System.exit(failures == 0 ? 0 : 1);
    }

    private static void check(String what, boolean ok, String detail) {
        checks++;
        System.out.println((ok ? "  PASS  " : "  FAIL  ") + what
                + (ok || detail.isEmpty() ? "" : " - " + detail));
        if (!ok) failures++;
    }

    private static Map<String, Object> rec(String cls, boolean covered) {
        Map<String, Object> r = new HashMap<String, Object>();
        r.put("class", cls);
        r.put("covered", covered ? Boolean.TRUE : Boolean.FALSE);
        return r;
    }

    private static Set<String> set(String... items) {
        Set<String> out = new TreeSet<String>();
        for (String s : items) out.add(s);
        return out;
    }

    private static void run() {
        Map<String, Map<String, Object>> census =
                new HashMap<String, Map<String, Object>>();
        census.put("V1", rec("VANILLA", true));
        census.put("T1", rec("TRAIT_ONLY", true));
        census.put("B1", rec("ONE_SHOT", true));      // stale flag, no literal
        census.put("B2", rec("TRIGGERED", false));    // literal, flag missing
        census.put("B3", rec("RESTRICTION", true));   // clean behaviour-bearing
        Set<String> titles = new TreeSet<String>(census.keySet());
        Set<String> live = set("B2", "B3");

        Set<String> exempt = EffectCensusChecker.behaviourFreeTitles(titles, census);
        check("the two behaviour-free records are identified",
                exempt.size() == 2 && exempt.contains("V1") && exempt.contains("T1"),
                "got " + exempt);

        EffectCensusChecker.CoverageJoin join =
                EffectCensusChecker.coverageJoin(titles, census, live);
        check("a VANILLA covered flag with no literal is not flagged",
                !join.flaggedNotReferenced.contains("V1"),
                "V1 was flagged");
        check("a TRAIT_ONLY covered flag with no literal is not flagged",
                !join.flaggedNotReferenced.contains("T1"),
                "T1 was flagged");
        check("a stale behaviour-bearing covered flag IS flagged",
                join.flaggedNotReferenced.contains("B1"),
                "B1 was not flagged");
        check("a behaviour-bearing literal with no covered flag IS flagged",
                join.referencedNotFlagged.contains("B2"),
                "B2 was not flagged");
        check("a behaviour-bearing title agreeing on both sides is clean",
                !join.flaggedNotReferenced.contains("B3")
                        && !join.referencedNotFlagged.contains("B3"),
                "B3 was flagged");

        // Negative control: relabel the VANILLA record as behaviour-bearing.
        // The exemption must be the reason V1 was clean above, not an
        // accidentally permissive join.
        Map<String, Map<String, Object>> relabelled =
                new HashMap<String, Map<String, Object>>(census);
        relabelled.put("V1", rec("ONE_SHOT", true));
        EffectCensusChecker.CoverageJoin control =
                EffectCensusChecker.coverageJoin(titles, relabelled, live);
        check("negative control: relabelled V1 is flagged",
                control.flaggedNotReferenced.contains("V1"),
                "the join is vacuously permissive");
    }
}
