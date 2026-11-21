package b5ccg.engine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/**
 * HeadlessWiredStarterCardDriftProbe - census/engine drift guard for the
 * PLAYABLE SLICE (the starter decks).
 *
 * <p><b>What it asserts.</b> For EVERY behaviour-bearing starter card in the
 * effect census, the census {@code covered} flag and membership in the engine's
 * own behaviour registry ({@link CardEffects#behaviourReferences()}) must agree:
 * {@code covered == inRegistry}. One check covers the whole population - not a
 * sample, not a subset - so a drift in any single starter card fails the probe.
 * This is the invariant {@code HeadlessUnimplementedTextTripwire} also watches,
 * but there it is one of twelve checks; here it is the ONLY check, which is
 * what makes a drift impossible to hide behind eleven passing ones.</p>
 *
 * <p><b>Why it exists.</b> The 2026-11-07 "Wired vs. DONE" incident report
 * (F-1/F-2) recorded rows whose acceptance text promised census {@code covered}
 * flips and engine registration while only declarative v0 data landed. An
 * instrument that reports a number cannot catch a record whose flag and whose
 * registry membership disagree; this probe names each disagreement instead.</p>
 *
 * <p><b>Exit contract (mirrors HeadlessUnimplementedTextTripwire).</b>
 * 0 = clean (no drift), 1 = drift found, 2 = an IO/parse error made the
 * question unanswerable (census, pool or registry unreadable). Exit 2 is
 * deliberately never 0: a probe that cannot read its inputs must never report
 * the invariant as held.</p>
 *
 * <p>Gate tier: NOT registered in compile.sh GATE_CLASSES yet - attach only
 * after the behaviour rows it guards are closed (B5-0251 agent's sequencing
 * note). Standalone invocation:
 * {@code java -cp out b5ccg.engine.HeadlessWiredStarterCardDriftProbe}.</p>
 *
 * <p>Java 8 source level (javac --release 8), stdlib only.</p>
 */
public class HeadlessWiredStarterCardDriftProbe {

    /**
     * The census classes that carry no behaviour (same two the tripwire treats
     * as behaviour-free): a card in one of these has nothing to implement, so
     * it is not part of this probe's population.
     */
    private static final Set<String> BEHAVIOUR_FREE = new HashSet<String>(
            ArraysAsList("VANILLA", "TRAIT_ONLY"));

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        int exit;
        try {
            exit = run();
        } catch (Throwable t) {
            System.out.println("HeadlessWiredStarterCardDriftProbe: ERROR " + t);
            System.out.println("RESULT: FAIL (exception)");
            System.exit(2);
            return;
        }
        if (exit != 0) {
            System.out.println("RESULT: FAIL (IO error, exit 2 - the invariant was"
                    + " not answerable, never a pass)");
            System.exit(exit);
        }
        System.out.println("RESULT: " + (failures == 0 ? "PASS" : "FAIL")
                + " (" + checks + " checks, " + failures + " failures)");
        System.exit(failures == 0 ? 0 : 1);
    }

    /**
     * @return 0 to reach the normal RESULT line, 2 when an IO error made the
     *         invariant unanswerable (never 0, never a silent pass).
     */
    private static int run() {
        // --- 1. the engine registry: what the program implements -----------
        Set<String> implemented = CardEffects.behaviourReferences();
        if (implemented == null || implemented.isEmpty()) {
            System.out.println("  IO ERROR: CardEffects.behaviourReferences() is"
                    + " null or empty - registry unreadable");
            return 2;
        }

        // --- 2. the census: what the cards' printed behaviour is -----------
        List<CensusRecord> census = readCensus();
        if (census.isEmpty()) {
            System.out.println("  IO ERROR: the effect census could not be read"
                    + " or holds no records");
            return 2;
        }

        // --- 3. the join: registry ids are ids, census records are titles ---
        Map<String, String> idToTitle = loadPoolIdToTitle();
        if (idToTitle.isEmpty()) {
            System.out.println("  IO ERROR: the card pool could not be read");
            return 2;
        }
        Set<String> implementedTitles = new TreeSet<String>();
        List<String> unresolved = new ArrayList<String>();
        for (String id : implemented) {
            if (CardEffects.NON_POOL_FIXTURE_IDS.contains(id)) {
                continue;
            }
            String title = idToTitle.get(id);
            if (title == null) {
                unresolved.add(id);
            } else {
                implementedTitles.add(title);
            }
        }
        if (!unresolved.isEmpty()) {
            // A registry id that resolves to no pool title means the join is
            // broken, so "inRegistry" cannot be computed for it. That is an
            // IO/parse-class error, not a pass.
            System.out.println("  IO ERROR: " + unresolved.size()
                    + " registry id(s) resolve to no pool title: "
                    + unresolved.subList(0, Math.min(5, unresolved.size())));
            return 2;
        }

        // --- 4. the population and the single check ------------------------
        List<String> drift = new ArrayList<String>();
        int behaviourStarter = 0;
        int coveredStarter = 0;
        int inRegistryStarter = 0;
        for (CensusRecord r : census) {
            if (BEHAVIOUR_FREE.contains(r.cardClass) || !r.starter) {
                continue;
            }
            behaviourStarter++;
            boolean inRegistry = implementedTitles.contains(r.title);
            if (r.covered) {
                coveredStarter++;
            }
            if (inRegistry) {
                inRegistryStarter++;
            }
            if (r.covered != inRegistry) {
                drift.add(r.title + " class=" + r.cardClass
                        + " covered=" + r.covered + " inRegistry=" + inRegistry);
            }
        }

        // Watch lines: printed on every run so a reader sees the population the
        // one check covers, even when it passes.
        System.out.println("  behaviour-bearing starter records : " + behaviourStarter);
        System.out.println("  census covered                    : " + coveredStarter);
        System.out.println("  in behaviour registry             : " + inRegistryStarter);
        System.out.println("  census/engine drift               : " + drift.size());
        Collections.sort(drift);
        for (String d : drift) {
            System.out.println("    DRIFT " + d);
        }

        // The single check. Any drift, in any starter card, fails it.
        check("every behaviour-bearing starter card has covered == inRegistry"
                + " (" + behaviourStarter + " records)", drift.isEmpty());
        return 0;
    }

    /** Tiny local asList so the file needs no java.util.Arrays import clash. */
    private static Set<String> ArraysAsList(String... items) {
        Set<String> out = new HashSet<String>();
        for (String s : items) {
            out.add(s);
        }
        return out;
    }

    /** Loads the card pool as an id -> title map, both printings (tripwire's join). */
    private static Map<String, String> loadPoolIdToTitle() {
        Map<String, String> out = new java.util.HashMap<String, String>();
        try {
            addPool(out, "/cards/premiere.json");
            addPool(out, "/cards/deluxe.json");
        } catch (Exception e) {
            System.out.println("  pool load failed: " + e);
        }
        return out;
    }

    private static void addPool(Map<String, String> out, String resource) {
        try {
            List<Map<String, String>> objects = DeckLoader.loadFlatObjects(resource);
            for (Map<String, String> o : objects) {
                String id = o.get("id");
                String title = o.get("title");
                if (id != null && title != null) {
                    out.put(id, title);
                }
            }
        } catch (Exception e) {
            System.out.println("  pool load failed for " + resource + ": " + e);
        }
    }

    // --- the census reader (same deliberately small shape as the tripwire) ---

    private static final class CensusRecord {
        String title;
        String cardClass;
        boolean starter;
        boolean covered;
    }

    private static List<CensusRecord> readCensus() {
        List<CensusRecord> out = new ArrayList<CensusRecord>();
        String json = readCensusResource();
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
            char c = json.charAt(k);
            if (c == '{') {
                if (depth == 0) {
                    objStart = k;
                }
                depth++;
            } else if (c == '}') {
                depth--;
                if (depth == 0 && objStart >= 0) {
                    out.add(parseRecord(json.substring(objStart, k + 1)));
                    objStart = -1;
                }
            } else if (c == ']' && depth == 0) {
                break;
            }
        }
        return out;
    }

    private static String readCensusResource() {
        java.net.URL url = HeadlessWiredStarterCardDriftProbe.class
                .getResource("/census/effect-census.json");
        if (url == null) {
            return null;
        }
        java.io.InputStream is = null;
        try {
            is = url.openStream();
            java.io.ByteArrayOutputStream buf = new java.io.ByteArrayOutputStream();
            byte[] chunk = new byte[4096];
            int n;
            while ((n = is.read(chunk)) != -1) {
                buf.write(chunk, 0, n);
            }
            byte[] raw = buf.toByteArray();
            int off = (raw.length >= 3 && (raw[0] & 0xFF) == 0xEF
                       && (raw[1] & 0xFF) == 0xBB && (raw[2] & 0xFF) == 0xBF)
                      ? 3 : 0;
            return new String(raw, off, raw.length - off, "UTF-8");
        } catch (java.io.IOException e) {
            return null;
        } finally {
            if (is != null) {
                try { is.close(); } catch (java.io.IOException e) { }
            }
        }
    }

    private static CensusRecord parseRecord(String obj) {
        CensusRecord r = new CensusRecord();
        r.title = stringField(obj, "title");
        r.cardClass = stringField(obj, "class");
        r.starter = boolField(obj, "starter");
        r.covered = boolField(obj, "covered");
        return r;
    }

    private static String stringField(String obj, String key) {
        String needle = "\"" + key + "\"";
        int i = obj.indexOf(needle);
        if (i < 0) {
            return "";
        }
        int colon = obj.indexOf(':', i + needle.length());
        if (colon < 0) {
            return "";
        }
        int q1 = obj.indexOf('"', colon);
        if (q1 < 0) {
            return "";
        }
        int q2 = obj.indexOf('"', q1 + 1);
        if (q2 < 0) {
            return "";
        }
        return obj.substring(q1 + 1, q2);
    }

    private static boolean boolField(String obj, String key) {
        String needle = "\"" + key + "\"";
        int i = obj.indexOf(needle);
        if (i < 0) {
            return false;
        }
        int colon = obj.indexOf(':', i + needle.length());
        if (colon < 0) {
            return false;
        }
        int k = colon + 1;
        while (k < obj.length() && Character.isWhitespace(obj.charAt(k))) {
            k++;
        }
        return obj.startsWith("true", k);
    }

    private static void check(String what, boolean ok) {
        checks++;
        if (ok) {
            System.out.println("PASS  " + what);
        } else {
            failures++;
            System.out.println("FAIL  " + what);
        }
    }
}
