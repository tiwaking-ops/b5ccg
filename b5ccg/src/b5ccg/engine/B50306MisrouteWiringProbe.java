package b5ccg.engine;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * B5-0306 - reclassified R-06 misroutes wiring probe.
 *
 * Fails without the B5-0306 change: the 25 ids are absent from
 * CardEffects.behaviourReferences(), absent from BEHAVIOUR_CLAUSES, and their
 * census records still carry a VANILLA/TRAIT_ONLY class with covered=false.
 * Passes only when the reclassification, the covered flips and the engine
 * registration all land together.
 *
 * Printed text is taken from authoritative-premiere-card-data.json (SoT per
 * B5-0262). The classes are the independent derivation recorded by B5-0290.
 */
public class B50306MisrouteWiringProbe {

    private static final String CENSUS_RESOURCE = "/census/effect-census.json";

    /** card id -> {census title, derived primary class}. */
    private static final String[][] EXPECTED = {
        {"char_centauri_telepath", "Centauri Telepath", "DECK_HAND"},
        {"fleet_colonial_centauri", "Colonial Fleet (Centauri)", "RESTRICTION"},
        {"fleet_colonial_human", "Colonial Fleet (Human)", "RESTRICTION"},
        {"fleet_colonial_minbari", "Colonial Fleet (Minbari)", "RESTRICTION"},
        {"fleet_colonial_narn", "Colonial Fleet (Narn)", "RESTRICTION"},
        {"char_dan_randall", "Dan Randall", "ONE_SHOT"},
        {"fleet_drazi_sunhawk", "Drazi Sunhawk", "COST_MODIFIER"},
        {"char_durog", "Du'Rog", "TRIGGERED"},
        {"char_durlan", "Durlan", "STAT_MODIFIER"},
        {"char_gdrog", "G'Drog", "RESTRICTION"},
        {"fleet_homeworld_centauri", "Homeworld Fleet (Centauri)", "RESTRICTION"},
        {"fleet_homeworld_human", "Homeworld Fleet (Human)", "RESTRICTION"},
        {"fleet_homeworld_minbari", "Homeworld Fleet (Minbari)", "RESTRICTION"},
        {"fleet_homeworld_narn", "Homeworld Fleet (Narn)", "RESTRICTION"},
        {"char_jadoc", "Ja'Doc", "RESTRICTION"},
        {"char_lord_kiro", "Lord Kiro", "BESPOKE"},
        {"char_lord_valo", "Lord Valo", "ONE_SHOT"},
        {"char_lyndisty", "Lyndisty", "ONE_SHOT"},
        {"char_mary_ann_cramer", "Mary Ann Cramer", "ONE_SHOT"},
        {"fleet_picket_centauri", "Picket Fleet (Centauri)", "RESTRICTION"},
        {"fleet_picket_human", "Picket Fleet (Human)", "RESTRICTION"},
        {"fleet_picket_minbari", "Picket Fleet (Minbari)", "RESTRICTION"},
        {"fleet_picket_narn", "Picket Fleet (Narn)", "RESTRICTION"},
        {"char_sandra_hiroshi", "Sandra Hiroshi", "COST_MODIFIER"},
        {"char_talia_winters", "Talia Winters", "RESTRICTION"},
    };

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        try {
            run();
        } catch (Throwable t) {
            System.out.println("B50306MisrouteWiringProbe: ERROR " + t);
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

    private static void run() {
        Set<String> refs = CardEffects.behaviourReferences();
        Map<String, java.util.List<CardEffects.Clause>> registry =
                CardEffects.behaviourClauses();
        Map<String, String[]> census = readCensus();
        check("the census was read (" + census.size() + " records)",
                !census.isEmpty(), "census unreadable");
        check("the clause registry was read (" + registry.size() + " ids)",
                !registry.isEmpty(), "registry empty");
        check("the probe names 25 misroutes", EXPECTED.length == 25, "got " + EXPECTED.length);

        for (String[] row : EXPECTED) {
            String id = row[0];
            String title = row[1];
            String wantClass = row[2];
            String[] rec = census.get(title);
            check("census has record for " + title, rec != null, "title absent");
            if (rec != null) {
                check(title + " reclassified to " + wantClass,
                        wantClass.equals(rec[0]), "class=" + rec[0]);
                check(title + " marked covered", "true".equals(rec[1]),
                        "covered=" + rec[1]);
            }
            check("behaviour registry names " + id, refs.contains(id),
                    "absent from CardEffects.behaviourReferences()");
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

    /** title -> {class, covered-as-string} from the census resource. */
    private static Map<String, String[]> readCensus() {
        Map<String, String[]> out = new HashMap<String, String[]>();
        String json = readResource(CENSUS_RESOURCE);
        if (json == null) return out;
        int i = json.indexOf("\"records\"");
        if (i < 0) return out;
        i = json.indexOf('[', i);
        if (i < 0) return out;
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
                    String cls = stringField(obj, "class");
                    if (title != null && cls != null) {
                        out.put(title, new String[] {cls,
                                boolField(obj, "covered") ? "true" : "false"});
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
        return obj.contains("\"" + name + "\": true");
    }

    private static String readResource(String path) {
        InputStream in = B50306MisrouteWiringProbe.class.getResourceAsStream(path);
        if (in == null) return null;
        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buf = new byte[8192];
            int n;
            while ((n = in.read(buf)) > 0) out.write(buf, 0, n);
            return new String(out.toByteArray(), "UTF-8");
        } catch (Exception e) {
            return null;
        } finally {
            try { in.close(); } catch (Exception ignored) { }
        }
    }
}
