package b5ccg.engine;

import b5ccg.engine.effect.EffectDocument;
import b5ccg.engine.effect.EffectEntry;
import b5ccg.engine.effect.EffectLoader;
import b5ccg.engine.effect.EffectOperation;
import b5ccg.engine.effect.EffectRegistry;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class B50217AgendaWinProbe {

    private static final String V0_RESOURCE = "/effects/effects-v0.json";

    private static final Map<String, String> AGENDA_WIN_EXPECTED = new HashMap<String, String>() {{
        put("agenda_alliance_of_races", "INFLUENCE_GAIN");
        put("agenda_finish_the_war", "CONFLICT_BONUS");
        put("agenda_knowledge_is_power", "DRAW");
        put("agenda_never_again", "INFLUENCE_GAIN");
        put("agenda_peace_in_our_time", "INFLUENCE_GAIN");
        put("agenda_power_politics", "INFLUENCE_GAIN");
        put("agenda_revenge", "CONFLICT_BONUS");
    }};

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        try {
            run();
        } catch (Throwable t) {
            System.out.println("B50217AgendaWinProbe: ERROR " + t);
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

        int cardFailures = 0;
        for (Map.Entry<String, String> entry : AGENDA_WIN_EXPECTED.entrySet()) {
            String cardId = entry.getKey();
            String expectedPrim = entry.getValue();

            boolean found = false;
            for (EffectEntry entryObj : v0.getEntries()) {
                if (entryObj.getCardId().equals(cardId)) {
                    for (EffectOperation op : entryObj.getOperations()) {
                        if (expectedPrim.equals(op.getPrimitive())) {
                            found = true;
                            break;
                        }
                    }
                }
            }
            check("B5-0217 " + cardId + " has " + expectedPrim,
                    found, "expected " + expectedPrim + " primitive");
            if (!found) cardFailures++;
        }

        if (cardFailures > 0) {
            failures += cardFailures;
        }

        // ── B5-0251 behaviour lane ────────────────────────────────────────────
        // The v0 data lane above does not move the engine registry. B5-0251
        // wires the batch into CardEffects: each id behaviour-referenced, each
        // title covered in the census, each id carrying its printed clauses.
        // These checks fail without the B5-0251 change (red) and pass with it.

        Set<String> refs = CardEffects.behaviourReferences();
        for (String cardId : AGENDA_WIN_EXPECTED.keySet()) {
            check("behaviour registry names " + cardId, refs.contains(cardId),
                    "absent from CardEffects.behaviourReferences()");
        }

        Set<String> coveredTitles = readCensusCoveredTitles();
        check("the census was read (" + coveredTitles.size() + " covered titles)",
                !coveredTitles.isEmpty(), "census unreadable");
        for (Map.Entry<String, String> entry : CENSUS_TITLES.entrySet()) {
            check("census marks " + entry.getValue() + " covered",
                    coveredTitles.contains(entry.getValue()),
                    "covered=false in effect-census.json");
        }

        for (String cardId : AGENDA_WIN_EXPECTED.keySet()) {
            check("printed clauses registered for " + cardId,
                    !CardEffects.clausesFor(cardId).isEmpty(),
                    "no clause registered in CardEffects.BEHAVIOUR_CLAUSES");
        }
    }

    /** Census titles for the batch (pool-spelled, per premiere.json). */
    private static final Map<String, String> CENSUS_TITLES = new HashMap<String, String>() {{
        put("agenda_alliance_of_races", "Alliance of Races");
        put("agenda_finish_the_war", "Finish the War");
        put("agenda_knowledge_is_power", "Knowledge is Power");
        put("agenda_never_again", "Never Again");
        put("agenda_peace_in_our_time", "Peace In Our Time");
        put("agenda_power_politics", "Power Politics");
        put("agenda_revenge", "Revenge");
    }};

    /**
     * Reads /census/effect-census.json and returns the titles whose
     * {@code covered} flag is true. Same tiny-reader shape as
     * HeadlessUnimplementedTextTripwire: fixed known format, no JSON library.
     */
    private static Set<String> readCensusCoveredTitles() {
        Set<String> out = new HashSet<String>();
        String json = readResource("/census/effect-census.json");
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
                    if (boolField(obj, "covered")) {
                        String t = stringField(obj, "title");
                        if (t.length() > 0) out.add(t);
                    }
                    objStart = -1;
                }
            } else if (ch == ']' && depth == 0) {
                break;
            }
        }
        return out;
    }

    private static String readResource(String path) {
        try {
            java.net.URL url = B50217AgendaWinProbe.class.getResource(path);
            if (url == null) return null;
            java.io.InputStream is = url.openStream();
            try {
                java.io.ByteArrayOutputStream buf = new java.io.ByteArrayOutputStream();
                byte[] chunk = new byte[4096];
                int n;
                while ((n = is.read(chunk)) != -1) buf.write(chunk, 0, n);
                byte[] raw = buf.toByteArray();
                int off = (raw.length >= 3 && (raw[0] & 0xFF) == 0xEF
                        && (raw[1] & 0xFF) == 0xBB && (raw[2] & 0xFF) == 0xBF) ? 3 : 0;
                return new String(raw, off, raw.length - off, "UTF-8");
            } finally {
                is.close();
            }
        } catch (java.io.IOException e) {
            return null;
        }
    }

    private static String stringField(String obj, String key) {
        String needle = "\"" + key + "\"";
        int i = obj.indexOf(needle);
        if (i < 0) return "";
        int colon = obj.indexOf(':', i + needle.length());
        if (colon < 0) return "";
        int q1 = obj.indexOf('"', colon);
        if (q1 < 0) return "";
        int q2 = obj.indexOf('"', q1 + 1);
        if (q2 < 0) return "";
        return obj.substring(q1 + 1, q2);
    }

    private static boolean boolField(String obj, String key) {
        String needle = "\"" + key + "\"";
        int i = obj.indexOf(needle);
        if (i < 0) return false;
        int colon = obj.indexOf(':', i + needle.length());
        if (colon < 0) return false;
        int k = colon + 1;
        while (k < obj.length() && Character.isWhitespace(obj.charAt(k))) k++;
        return obj.startsWith("true", k);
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
