package b5ccg.engine;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * B5-0251 self-enforcing guard: any ledger row marked DONE whose acceptance
 * text claims behavior work ("Wire CardEffects", "implementation", "wire")
 * must actually register its card IDs in {@link CardEffects#behaviourReferences()}.
 *
 * <p>This probe exists to catch the claim/acceptance mismatch that let
 * B5-0217 and B5-0218 flip to DONE on declarative v0 data entries while their
 * acceptance text promised CardEffects wiring and census covered flags that
 * were never delivered. A row that claims behavior implementation but names
 * no card in the behavior registry is a finding.
 *
 * <p>The probe only flags tokens that are (a) extracted from a DONE row's
 * task text, (b) real card IDs present in the shipped premiere pool
 * (premiere.json), and (c) absent from
 * {@link CardEffects#behaviourReferences()}. Tokens that are not real card IDs
 * (proposal filenames, "RUN_TESTS", "effects-v0", etc.) are ignored, which
 * eliminates the false positives a naive token regex would produce.
 *
 * <p><b>Pool scope and the narrowing note (2026-11-07 honesty pass).</b> The
 * pool is read from {@code premiere.json} only - repo path candidates first,
 * classpath resource as fallback - and is read once per JVM run. That is
 * NARROWER than the tripwire's premiere+deluxe union, so a DONE row that
 * claims a Deluxe-only card id would otherwise be checked against nothing and
 * pass in silence. To keep the narrowing visible instead of silent, every
 * id-like token (lowercase snake_case, the card-id shape) that this pool
 * excludes is PRINTED per row as {@code EXCLUDED (not a premiere id, not
 * checked): <token>}. An excluded token is not evidence of anything; it is a
 * declared gap in coverage, recorded so a reader can widen the pool rather
 * than trust a quiet pass.
 *
 * <p>Gate tier: pure 0/1/2 exit contract - 0 clean, 1 findings present,
 * 2 the ledger or premiere pool could not be read (an INCOMPLETE measurement,
 * never clean and never reported as a finding).
 *
 * <p>Java 8 source level (javac --release 8), stdlib only.
 */
public class HeadlessDoneRowBehaviorCheckProbe {

    /** Candidate ledger paths, tried in order. */
    private static final String[] LEDGER_CANDIDATES = {
        ".agent/TASK_LEDGER.md",
        "../.agent/TASK_LEDGER.md",
        "b5ccg/.agent/TASK_LEDGER.md",
        "/.agent/TASK_LEDGER.md"
    };

    /** Language in a row's task/acceptance text that claims behavior implementation. */
    private static final String[] BEHAVIOR_CLAIM_MARKERS = {
        "Wire CardEffects",
        "wire CardEffects",
        "behaviourReferences",
        "behavior implementation",
        "behaviour implementation",
        "update census covered",
        "flip census covered"
    };

    /** Card ID token pattern. */
    private static final java.util.regex.Pattern CARD_ID_PATTERN =
            java.util.regex.Pattern.compile("\\b[a-zA-Z][a-zA-Z0-9_\\-]*\\b");

    /** Id-like token pattern (the card-id shape): lowercase snake_case. */
    private static final java.util.regex.Pattern ID_LIKE_PATTERN =
            java.util.regex.Pattern.compile("\\b[a-z][a-z0-9]*_[a-z0-9_]+\\b");

    /**
     * premiere.json id pool, read once per JVM run (repo path candidates
     * first, classpath resource as fallback). Null until first read; an
     * empty-but-set value means the pool was located but held no ids.
     */
    private static Set<String> premiereIdCache;

    /** True when the ledger or the premiere pool could not be read (exit 2). */
    private static boolean incomplete = false;

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        try {
            run();
        } catch (Throwable t) {
            System.out.println("HeadlessDoneRowBehaviorCheckProbe: ERROR " + t);
            System.out.println("RESULT: FAIL (exception)");
            System.exit(2);
            return;
        }
        if (incomplete) {
            // Documented contract: an unreadable ledger or pool is exit 2 -
            // an incomplete measurement. Reporting it as exit 1 would claim
            // "findings present" for a run that found nothing, which is the
            // same dishonesty class as a silent pass.
            System.out.println("RESULT: INCOMPLETE (ledger or premiere pool unreadable) - exit 2, no verdict");
            System.exit(2);
            return;
        }
        System.out.println("RESULT: " + (failures == 0 ? "PASS" : "FAIL")
                + " (" + checks + " checks, " + failures + " failures)");
        System.exit(failures == 0 ? 0 : 1);
    }

    private static void run() throws IOException {
        File ledger = findLedger();
        check("the ledger is readable", ledger != null, "");
        if (ledger == null) {
            incomplete = true;
            System.out.println("  tried: " + String.join(", ", LEDGER_CANDIDATES));
            return;
        }
        System.out.println("  ledger found at: " + ledger.getPath());

        // Real card IDs from premiere.json - the only tokens worth checking.
        Set<String> poolCardIds = loadPremiereIds();
        check("the premiere.json id pool was read (" + poolCardIds.size() + " ids)",
                !poolCardIds.isEmpty(), "");
        if (poolCardIds.isEmpty()) {
            incomplete = true;
            return;
        }

        Set<String> implementedIds = CardEffects.behaviourReferences();
        check("the behavior registry is non-empty", implementedIds != null && !implementedIds.isEmpty(), "");

        List<String> doneRowLines = readDoneRowLines(ledger);
        System.out.println("  DONE rows found: " + doneRowLines.size());

        int behaviorClaimRows = 0;
        int unregisteredClaims = 0;
        int excludedTokens = 0;

        for (String line : doneRowLines) {
            String taskText = extractTaskCell(line);
            if (taskText == null) {
                continue;
            }
            if (!claimsBehavior(taskText)) {
                continue;
            }
            behaviorClaimRows++;
            System.out.println("  DONE row claims behavior: " + truncate(taskText, 120));

            Set<String> claimedIds = extractCardIds(taskText, poolCardIds);
            for (String id : claimedIds) {
                if (!implementedIds.contains(id)) {
                    unregisteredClaims++;
                    System.out.println("    UNREGISTERED: " + id
                            + " not in CardEffects.behaviourReferences()");
                }
            }

            // The narrowing is declared, never silent: id-like tokens this
            // premiere-only pool refuses to check are printed per row so a
            // hidden claim (a Deluxe-only id, a typo) shows up as a note
            // rather than as an absence.
            for (String token : idLikeTokens(taskText)) {
                if (!poolCardIds.contains(token)) {
                    excludedTokens++;
                    System.out.println("    EXCLUDED (not a premiere id, not checked): " + token);
                }
            }
        }
        System.out.println("  id-like tokens excluded from checking this run: " + excludedTokens
                + " (premiere.json-only pool; see report open issues)");

        check("every DONE row claiming behavior registers its card IDs",
                unregisteredClaims == 0,
                unregisteredClaims + " unregistered claim(s) across " + behaviorClaimRows
                        + " behavior-claiming DONE row(s)");
    }

    /**
     * Finds the ledger file by trying each candidate path.
     */
    private static File findLedger() {
        for (String candidate : LEDGER_CANDIDATES) {
            File f = new File(candidate);
            if (f.exists() && f.canRead()) {
                return f;
            }
        }
        return null;
    }

    /** Repo-relative candidate paths for premiere.json, tried in order. */
    private static final String[] PREMIERE_CANDIDATES = {
        "resources/cards/premiere.json",
        "../resources/cards/premiere.json",
        "../../resources/cards/premiere.json",
        "b5ccg/resources/cards/premiere.json",
        "out/cards/premiere.json",
        "../out/cards/premiere.json"
    };

    /**
     * Loads card IDs from premiere.json only, once per JVM run: repo path
     * candidates first (so the SOURCE file is preferred over a build copy),
     * classpath resource as fallback. The cache makes every row in one run
     * compare against the same pool, and the source preference keeps a stale
     * out/ copy from disagreeing with the tree the ledger claims about.
     *
     * <p>Deliberately narrower than HeadlessUnimplementedTextTripwire's
     * premiere+deluxe union: this probe filters tokens MENTIONED in ledger
     * text, and the narrowing is declared by printing every excluded id-like
     * token (see run()). The deluxe-claim coverage reduction is an open issue
     * recorded in the 2026-11-07 wiring-remediation report.
     */
    private static Set<String> loadPremiereIds() throws IOException {
        if (premiereIdCache != null) {
            return premiereIdCache;
        }
        Set<String> ids = new HashSet<String>();
        String json = null;
        String source = null;
        for (String candidate : PREMIERE_CANDIDATES) {
            File f = new File(candidate);
            if (f.exists() && f.canRead()) {
                json = readFileText(f);
                source = candidate;
                break;
            }
        }
        if (json == null) {
            URL url = HeadlessDoneRowBehaviorCheckProbe.class.getResource("/cards/premiere.json");
            if (url != null) {
                json = readText(url);
                source = "classpath:/cards/premiere.json";
            }
        }
        if (json == null) {
            premiereIdCache = ids;
            System.out.println("  premiere.json not found; tried: "
                    + String.join(", ", PREMIERE_CANDIDATES) + ", classpath:/cards/premiere.json");
            return ids;
        }
        // Minimal extraction of "id" fields from the JSON array.
        int i = 0;
        while ((i = json.indexOf("\"id\"", i)) >= 0) {
            i = json.indexOf(':', i);
            if (i < 0) break;
            i++;
            while (i < json.length() && Character.isWhitespace(json.charAt(i))) i++;
            if (i < json.length() && json.charAt(i) == '"') {
                i++;
                int end = json.indexOf('"', i);
                if (end < 0) break;
                String id = json.substring(i, end).trim();
                if (!id.isEmpty()) {
                    ids.add(id);
                }
                i = end + 1;
            }
        }
        premiereIdCache = ids;
        System.out.println("  premiere.json id pool read from: " + source + " (" + ids.size() + " ids)");
        return ids;
    }

    private static String readFileText(File f) throws IOException {
        InputStream is = null;
        try {
            is = new java.io.FileInputStream(f);
            StringBuilder sb = new StringBuilder();
            byte[] buf = new byte[4096];
            int n;
            while ((n = is.read(buf)) != -1) {
                sb.append(new String(buf, 0, n, "UTF-8"));
            }
            return sb.toString();
        } finally {
            if (is != null) {
                try { is.close(); } catch (IOException e) { }
            }
        }
    }

    private static String readText(URL url) throws IOException {
        InputStream is = null;
        try {
            is = url.openStream();
            StringBuilder sb = new StringBuilder();
            byte[] buf = new byte[4096];
            int n;
            while ((n = is.read(buf)) != -1) {
                sb.append(new String(buf, 0, n, "UTF-8"));
            }
            return sb.toString();
        } finally {
            if (is != null) {
                try { is.close(); } catch (IOException e) { }
            }
        }
    }

    /**
     * Reads the ledger and returns the full row lines of every row whose status is DONE.
     */
    private static List<String> readDoneRowLines(File ledger) throws IOException {
        List<String> rows = new ArrayList<String>();
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(ledger));
            String line;
            while ((line = reader.readLine()) != null) {
                if (isDoneRow(line)) {
                    rows.add(line);
                }
            }
        } finally {
            if (reader != null) {
                try { reader.close(); } catch (IOException e) { }
            }
        }
        return rows;
    }

    private static boolean isDoneRow(String line) {
        if (line == null || !line.startsWith("|")) {
            return false;
        }
        return line.contains("| DONE |");
    }

    /**
     * Extracts the task cell (3rd cell) from a ledger row line.
     */
    private static String extractTaskCell(String line) {
        if (line == null) {
            return null;
        }
        String[] cells = line.split("\\|", -1);
        if (cells.length < 4) {
            return null;
        }
        String task = cells[3].trim();
        return task.isEmpty() ? null : task;
    }

    private static boolean claimsBehavior(String taskText) {
        if (taskText == null) {
            return false;
        }
        String lower = taskText.toLowerCase();
        for (String marker : BEHAVIOR_CLAIM_MARKERS) {
            if (lower.contains(marker.toLowerCase())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Extracts card-id-like tokens from the task text, but only returns tokens
     * that are real card IDs present in the premiere.json pool. This eliminates
     * false positives from proposal filenames, "RUN_TESTS", "effects-v0", etc.
     * Tokens dropped here are surfaced separately by {@link #idLikeTokens} so
     * the filter cannot hide a claim in silence.
     */
    private static Set<String> extractCardIds(String taskText, Set<String> poolCardIds) {
        Set<String> ids = new HashSet<String>();
        java.util.regex.Matcher m = CARD_ID_PATTERN.matcher(taskText);
        while (m.find()) {
            String token = m.group();
            if (poolCardIds.contains(token)) {
                ids.add(token);
            }
        }
        return ids;
    }

    /**
     * Returns the id-LIKE tokens of the task text: lowercase snake_case, the
     * shape card ids in this project use. Plain English words, task ids
     * (B5-0219), shouting constants (RUN_TESTS) and hyphenated filenames do
     * not match, so the exclusion note stays signal rather than noise.
     */
    private static Set<String> idLikeTokens(String taskText) {
        Set<String> out = new HashSet<String>();
        if (taskText == null) {
            return out;
        }
        java.util.regex.Matcher m = ID_LIKE_PATTERN.matcher(taskText);
        while (m.find()) {
            out.add(m.group());
        }
        return out;
    }

    private static String truncate(String s, int max) {
        if (s == null || s.length() <= max) {
            return s;
        }
        return s.substring(0, max) + "...";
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
