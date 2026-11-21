package b5ccg.engine;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * B5-0206: starter text reconciliation probe (aftermath batch 1, 10 cards).
 *
 * <p>Verifies that the premiere.json pool records for the B5-0206 cards carry
 * the scan-verified printed text and a {@code _text_source} provenance marker,
 * per the reconciliation performed for B5-0206 (Approval of the Grey,
 * Exploit Opportunities, Hidden Agent, Hunted, Lamentations, Personal
 * Involvement, Personal Sacrifice, Refugees, Renowned Victory, Repairing the
 * Past).</p>
 *
 * <p><b>Fail-without-the-change contract.</b> Before the B5-0206 reconciliation
 * none of these records carried {@code _text_source}, and {@code
 * aftermath_lamentations} / {@code aftermath_refugees} held single-line pool
 * paraphrases instead of the scan's line-broken printed text. This probe fails
 * on that pre-reconciliation state and passes only after it.</p>
 *
 * <p>Gate tier: pure 0/1 exit contract — 0 clean, 1 findings present. Wired
 * into the {@code RUN_TESTS=1} gate in compile.sh.</p>
 *
 * <p>Java 6 (javac -source 6 -target 6), stdlib only.</p>
 */
public class HeadlessB50206TextReconcileProbe {

    private static int checks = 0;
    private static int failures = 0;

    // B5-0206 card ids (premiere pool).
    private static final String[] IDS = {
        "aftermath_approval_of_the_grey",
        "aftermath_exploit_opportunities",
        "aftermath_hidden_agent",
        "aftermath_hunted",
        "aftermath_lamentations",
        "aftermath_personal_involvement",
        "aftermath_personal_sacrifice",
        "aftermath_refugees",
        "aftermath_renowned_victory",
        "aftermath_repairing_the_past",
    };

    // Scan-verified printed text (from scan-data.json printFields.rulesText,
    // read natively from the card scans). Line breaks preserved as printed.
    private static final String LAMENTATIONS_TEXT =
        "Target ambassador cannot\n" +
        "participate in any conflict.\n" +
        "Discard this aftermath at the\n" +
        "beginning of the next aftermath round.";
    private static final String REFUGEES_TEXT =
        "Play after a war conflict.\n" +
        "Target player loses 1 influence,\n" +
        "and Babylon 5 gains 1 influence.\n" +
        "(Discard this aftermath after play.)";

    public static void main(String[] args) {
        try {
            run();
        } catch (Throwable th) {
            th.printStackTrace(System.err);
            System.out.println("HeadlessB50206TextReconcileProbe: FAILED with exception");
            System.exit(1);
        }
        System.out.println("HeadlessB50206TextReconcileProbe: " + (checks - failures)
            + "/" + checks + " checks passed");
        if (failures > 0) {
            System.out.println("HeadlessB50206TextReconcileProbe: FAILED (" + failures + ")");
            System.exit(1);
        }
        System.out.println("HeadlessB50206TextReconcileProbe: PASSED");
    }

    private static void run() throws IOException {
        System.out.println("B5-0206 TEXT RECONCILE PROBE");

        List<Map<String, String>> cards =
            CardSetManifestChecker.loadFlatObjects("/cards/premiere.json");
        Map<String, Map<String, String>> byId = new java.util.HashMap<String, Map<String, String>>();
        for (int i = 0; i < cards.size(); i++) {
            Map<String, String> c = cards.get(i);
            String id = c.get("id");
            if (id != null) byId.put(id, c);
        }
        check("pool loads all 446 premiere cards", byId.size() == 446,
            "got " + byId.size() + " ids");

        for (int i = 0; i < IDS.length; i++) {
            String id = IDS[i];
            Map<String, String> c = byId.get(id);
            check("[" + id + "] premiere record present", c != null,
                id + " absent from premiere.json");
            if (c == null) continue;

            // Every reconciled card carries a _text_source provenance marker.
            String src = c.get("_text_source");
            check("[" + id + "] carries _text_source provenance",
                src != null && !src.isEmpty(), "_text_source missing or empty");

            // The two line-broken records must match the scan-verified text.
            if ("aftermath_lamentations".equals(id)) {
                check("[" + id + "] text matches scan-verified line breaks",
                    LAMENTATIONS_TEXT.equals(c.get("text")),
                    "got " + repr(c.get("text")));
            }
            if ("aftermath_refugees".equals(id)) {
                check("[" + id + "] text matches scan-verified line breaks",
                    REFUGEES_TEXT.equals(c.get("text")),
                    "got " + repr(c.get("text")));
            }

            // Cards whose scan supplies flavour text must carry it in the pool.
            if ("aftermath_approval_of_the_grey".equals(id)
                || "aftermath_exploit_opportunities".equals(id)
                || "aftermath_hidden_agent".equals(id)
                || "aftermath_refugees".equals(id)) {
                check("[" + id + "] carries scan flavour_text",
                    c.get("flavor_text") != null && !c.get("flavor_text").isEmpty(),
                    "flavor_text missing or empty");
            }
        }
    }

    private static String repr(String s) {
        if (s == null) return "null";
        StringBuilder b = new StringBuilder();
        b.append('"');
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '\n') b.append("\\n");
            else if (ch == '"') b.append("\\\"");
            else b.append(ch);
        }
        b.append('"');
        return b.toString();
    }

    private static void check(String what, boolean ok, String detail) {
        checks++;
        if (ok) {
            System.out.println("[B5-0206] " + what + ": PASS");
        } else {
            failures++;
            System.out.println("[B5-0206] " + what + ": FAIL -- " + detail);
        }
    }
}
