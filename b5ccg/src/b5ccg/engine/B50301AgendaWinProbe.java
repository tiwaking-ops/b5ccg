package b5ccg.engine;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * B5-0301 - AGENDA_WIN wiring batch probe.
 *
 * Fails without the B5-0301 change: the 15 ids are absent from
 * CardEffects.behaviourReferences(), absent from BEHAVIOUR_CLAUSES, and their
 * titles are covered=false in effect-census.json. Passes only when all three
 * lands together.
 */
public class B50301AgendaWinProbe {

    private static final String CENSUS_RESOURCE = "/census/effect-census.json";

    /** card id -> census title, from the designated SoT / census. */
    private static final Map<String, String> EXPECTED = new HashMap<String, String>() {{
        put("agenda_a_rising_power", "A Rising Power");
        put("agenda_as_it_was_meant_to_be", "As It Was Meant To Be");
        put("agenda_defense_in_depth", "Defense in Depth");
        put("agenda_forced_evolution", "Forced Evolution");
        put("agenda_higher_calling", "Higher Calling");
        put("agenda_imperialism", "Imperialism");
        put("agenda_infiltrate_and_exploit", "Infiltrate and Exploit");
        put("agenda_leading_the_races", "Leading the Races");
        put("agenda_maintain_the_peace", "Maintain the Peace");
        put("agenda_meddling_with_others", "Meddling with Others");
        put("agenda_order_above_all", "Order Above All");
        put("agenda_seizing_advantage", "Seizing Advantage");
        put("agenda_strength_in_adversity", "Strength in Adversity");
        put("agenda_support_of_the_mighty", "Support of the Mighty");
        put("agenda_the_hope_of_peace", "The Hope of Peace");
    }};

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        try {
            run();
        } catch (Throwable t) {
            System.out.println("B50301AgendaWinProbe: ERROR " + t);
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
        if (ok) {
            System.out.println("  PASS  " + what);
        } else {
            failures++;
            System.out.println("  FAIL  " + what + (detail.isEmpty() ? "" : " - " + detail));
        }
    }

    private static void run() {
        Set<String> refs = CardEffects.behaviourReferences();
        Map<String, java.util.List<CardEffects.Clause>> registry = CardEffects.behaviourClauses();
        Set<String> covered = readCensusCoveredTitles();
        check("the census was read (" + covered.size() + " covered titles)",
                !covered.isEmpty(), "census unreadable");
        check("the clause registry was read (" + registry.size() + " ids)",
                !registry.isEmpty(), "registry empty");

        for (Map.Entry<String, String> entry : EXPECTED.entrySet()) {
            String id = entry.getKey();
            String title = entry.getValue();
            check("behaviour registry names " + id, refs.contains(id),
                    "absent from CardEffects.behaviourReferences()");
            check("census marks " + title + " covered", covered.contains(title),
                    "covered=false in effect-census.json");
            check("clause registry names " + id, registry.containsKey(id),
                    "absent from CardEffects.BEHAVIOUR_CLAUSES");
            java.util.List<CardEffects.Clause> clauses = CardEffects.clausesFor(id);
            check("clausesFor(" + id + ") non-empty", !clauses.isEmpty(), "empty");
            boolean printed = false;
            for (CardEffects.Clause c : clauses) {
                if (c.getPrintedText() != null && !c.getPrintedText().trim().isEmpty()) {
                    printed = true;
                    break;
                }
            }
            check("clausesFor(" + id + ") carries printed text", printed, "no printed text");
        }
    }

    private static Set<String> readCensusCoveredTitles() {
        Set<String> out = new HashSet<String>();
        String json = readResource(CENSUS_RESOURCE);
        if (json == null) {
            return out;
        }
        int i = json.indexOf("\"records\"");
        if (i < 0) {
            return out;
        }
        i = json.indexOf('[', i);
        if (i < 0) {
            return out;
        }
        int depth = 0;
        int objStart = -1;
        for (int k = i; k < json.length(); k++) {
            char ch = json.charAt(k);
            if (ch == '{') {
                if (depth == 0) objStart = k;
                depth++;
            } else if (ch == '}') {
                depth--;
                if (depth == 0 && objStart >= 0) {
                    String obj = json.substring(objStart, k + 1);
                    String title = stringField(obj, "title");
                    if (title != null && boolField(obj, "covered")) {
                        out.add(title);
                    }
                    objStart = -1;
                }
            } else if (depth == 0 && ch == ']') {
                break;
            }
        }
        return out;
    }

    private static String stringField(String obj, String name) {
        String key = "\"" + name + "\"";
        int i = obj.indexOf(key);
        if (i < 0) return null;
        i = obj.indexOf('"', i + key.length());
        if (i < 0) return null;
        int end = obj.indexOf('"', i + 1);
        if (end < 0) return null;
        return obj.substring(i + 1, end);
    }

    private static boolean boolField(String obj, String name) {
        return obj.contains("\"" + name + "\" : true") || obj.contains("\"" + name + "\": true");
    }

    private static String readResource(String path) {
        InputStream in = B50301AgendaWinProbe.class.getResourceAsStream(path);
        if (in == null) {
            return null;
        }
        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buf = new byte[4096];
            int n;
            while ((n = in.read(buf)) != -1) {
                out.write(buf, 0, n);
            }
            return new String(out.toByteArray(), "UTF-8");
        } catch (Exception e) {
            return null;
        } finally {
            try { in.close(); } catch (Exception ignored) { }
        }
    }
}
