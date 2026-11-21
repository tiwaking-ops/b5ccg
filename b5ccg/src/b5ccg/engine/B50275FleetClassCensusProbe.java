package b5ccg.engine;

import b5ccg.model.Card;
import b5ccg.model.FleetCard;
import b5ccg.model.Participation;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * B5-0275 — fleetClass completeness census over BOTH card pools.
 *
 * <p>Standalone CLI probe (exit 0 on all-pass, 1 on any failure). Measurement
 * only: no game-logic edit, no card-data edit. The census reads the pools
 * through the loader's own field-level reader, so what is measured is what the
 * engine is served, not a second private parse of the JSON.</p>
 *
 * <p><b>Why this exists.</b> {@code FleetCard.getFleetClass()} returns null
 * for a fleet whose record carries no class, and
 * {@code Participation.allowsCardType} then excludes that fleet from any
 * {@code fleetSubtypes} filter — silently, by design (proposal §3.6, "cannot
 * be proven eligible"). A classless fleet therefore does not fail loudly; it
 * just never joins a restricted conflict. The only way to see the defect is to
 * census every FLEET record in both pools and compare the class values against
 * the classes the {@code fleetSubtypes} filters actually name.</p>
 *
 * <p><b>What it asserts.</b></p>
 * <ol>
 *   <li>every FLEET record in {@code premiere.json} and in {@code deluxe.json}
 *       carries a non-blank {@code fleetClass};</li>
 *   <li>the model objects the loader builds agree: every {@code FleetCard} from
 *       either pool has a non-null class, and the model count equals the record
 *       count (a record skipped by the loader must not read as "complete");</li>
 *   <li>every {@code participation.fleetSubtypes} value in either pool matches
 *       at least one fleet's class (case- and trim-insensitive, the same
 *       normalisation {@code Participation.parse} applies);</li>
 *   <li>the two printings of a shared title carry the same class (the pool rule
 *       serves the Deluxe copy, so a premiere record that disagrees is a latent
 *       defect rather than a live one).</li>
 * </ol>
 *
 * <p><b>Red-then-green (B5-0044).</b> The gate cannot show a red state by
 * editing the shipped pools, because this row is read-only on card data. The
 * checker is therefore also run against three in-memory fixtures: a classless
 * fleet, a subtype value that names no fleet class, and a clean pair. The
 * first two must be reported and the third must not, so a checker that silently
 * accepts anything cannot pass this probe.</p>
 */
public class B50275FleetClassCensusProbe {

    private static final String PREMIERE = "/cards/premiere.json";
    private static final String DELUXE   = "/cards/deluxe.json";

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) throws Exception {
        Map<String, List<Map<String, String>>> pools =
                new LinkedHashMap<String, List<Map<String, String>>>();
        pools.put(PREMIERE, DeckLoader.loadFlatObjects(PREMIERE));
        pools.put(DELUXE, DeckLoader.loadFlatObjects(DELUXE));

        Census census = new Census();
        for (Map.Entry<String, List<Map<String, String>>> e : pools.entrySet()) {
            census.absorb(e.getKey(), e.getValue());
        }
        for (Map.Entry<String, List<Map<String, String>>> e : pools.entrySet()) {
            census.absorbSubtypes(e.getKey(), e.getValue());
        }
        census.resolveSubtypes();
        census.comparePrintings();

        printTable(pools);
        printDistinctClasses(census);
        printSubtypeFilters(census);
        printSubtypeResolution(census);

        check("every FLEET record carries a non-blank fleetClass", census.missingClass.isEmpty());
        for (String m : census.missingClass) {
            System.out.println("       NAMED (no fleetClass): " + m);
        }

        check("every fleetSubtypes value matches at least one fleet's class",
                census.unmatchedSubtype.isEmpty());
        for (String u : census.unmatchedSubtype) {
            System.out.println("       NAMED (fleetSubtypes value matching no fleet): " + u);
        }

        checkModelLoads();

        check("cross-printing fleetClass parity (shared titles agree)", census.printingMismatch.isEmpty());
        for (String m : census.printingMismatch) {
            System.out.println("       NAMED (printings disagree): " + m);
        }

        check("class values referenced by no fleetSubtypes filter are reported only",
                true);
        for (String u : census.unreferencedClasses) {
            System.out.println("       INFO (no filter names this class): " + u);
        }

        selfTest();

        System.out.println();
        System.out.println("distinct fleetClass values: " + census.distinctClasses.size()
                + " " + census.distinctClasses);
        if (failures == 0) {
            System.out.println("B5-0275 PROBE PASSED (" + checks + " checks; "
                    + census.fleetRecords + " FLEET records censused)");
        } else {
            System.out.println("B5-0275 PROBE FAILED: " + failures + " of " + checks + " check(s)");
            System.exit(1);
        }
    }

    // ── the census ────────────────────────────────────────────────────────────

    /** One accumulated census over both pools. */
    private static final class Census {
        /** FLEET records censused, both pools. */
        int fleetRecords = 0;
        /** "<pool> <id> (<title>)" for every FLEET record with no class. */
        final List<String> missingClass = new ArrayList<String>();
        /** "<pool> <conflict id> -> VALUE" for every unmatched subtype value. */
        final List<String> unmatchedSubtype = new ArrayList<String>();
        /** "<title>: premiere=<class> deluxe=<class>" for disagreeing printings. */
        final List<String> printingMismatch = new ArrayList<String>();
        /** class -> "N fleet(s)", sorted. */
        final Map<String, Integer> classCounts = new TreeMap<String, Integer>();
        /** every distinct class value, sorted. */
        final Set<String> distinctClasses = new TreeSet<String>();
        /** class values no fleetSubtypes filter names. */
        final Set<String> unreferencedClasses = new TreeSet<String>();
        /** fleet id -> class, per pool, in record order. */
        final Map<String, Map<String, String>> byId =
                new LinkedHashMap<String, Map<String, String>>();
        /** title -> class, per pool, for the cross-printing comparison. */
        final Map<String, Map<String, String>> byTitle =
                new LinkedHashMap<String, Map<String, String>>();
        /** every (pool, conflict id, subtype value) filter use. */
        final List<String> subtypeUses = new ArrayList<String>();

        void absorb(String pool, List<Map<String, String>> rows) {
            Map<String, String> idToClass = new LinkedHashMap<String, String>();
            Map<String, String> titleToClass = new LinkedHashMap<String, String>();
            for (Map<String, String> row : rows) {
                String type = row.get("type");
                if (type == null || !"FLEET".equals(type.trim())) continue;
                fleetRecords++;
                String id = String.valueOf(row.get("id"));
                String title = String.valueOf(row.get("title"));
                String cls = row.get("fleetClass");
                String shown = (cls == null || cls.trim().length() == 0)
                        ? null : cls.trim();
                idToClass.put(id, shown);
                titleToClass.put(title, shown);
                if (shown == null) {
                    missingClass.add(pool + " " + id + " (" + title + ")");
                    continue;
                }
                distinctClasses.add(shown);
                Integer n = classCounts.get(shown);
                classCounts.put(shown, Integer.valueOf(n == null ? 1 : n.intValue() + 1));
            }
            byId.put(pool, idToClass);
            byTitle.put(pool, titleToClass);
        }

        void absorbSubtypes(String pool, List<Map<String, String>> rows) {
            for (Map<String, String> row : rows) {
                String type = row.get("type");
                if (type == null || !"CONFLICT".equals(type.trim())) continue;
                String frag = row.get("participation");
                if (frag == null || !frag.trim().startsWith("{")) continue;
                Participation p;
                try {
                    p = Participation.parse(frag);
                } catch (RuntimeException re) {
                    continue; // the participation audit probe owns malformed fragments
                }
                for (String v : p.getFleetSubtypes()) {
                    subtypeUses.add(pool + " " + row.get("id") + " -> " + v);
                }
            }
        }

        void resolveSubtypes() {
            Set<String> referenced = new TreeSet<String>();
            for (String use : subtypeUses) {
                String value = use.substring(use.indexOf("-> ") + 3).trim();
                boolean matched = false;
                for (Map<String, String> t : byTitle.values()) {
                    for (Map.Entry<String, String> e : t.entrySet()) {
                        if (e.getValue() == null) continue;
                        if (e.getValue().trim().equalsIgnoreCase(value)) { matched = true; break; }
                    }
                    if (matched) break;
                }
                if (!matched) unmatchedSubtype.add(use + " [matches no fleet class]");
                else referenced.add(value);
            }
            for (String cls : distinctClasses) {
                boolean used = false;
                for (String r : referenced) {
                    if (r.equalsIgnoreCase(cls)) { used = true; break; }
                }
                if (!used) unreferencedClasses.add(cls);
            }
        }

        void comparePrintings() {
            Map<String, String> prem = byTitle.get(PREMIERE);
            Map<String, String> del = byTitle.get(DELUXE);
            if (prem == null || del == null) return;
            for (Map.Entry<String, String> e : prem.entrySet()) {
                String title = e.getKey();
                if (!del.containsKey(title)) continue;
                String a = e.getValue();
                String b = del.get(title);
                boolean same = (a == null && b == null)
                        || (a != null && a.equalsIgnoreCase(b));
                if (!same) {
                    printingMismatch.add(title + ": premiere=" + a + " deluxe=" + b);
                }
            }
        }
    }

    // ── model-level check ─────────────────────────────────────────────────────

    /** The loader must hand the engine a class for every fleet it serves. */
    private static void checkModelLoads() throws Exception {
        int expected = 0;
        int seen = 0;
        List<String> nullClass = new ArrayList<String>();
        String[] pools = { PREMIERE, DELUXE };
        for (String pool : pools) {
            // DeckLoader's field check prints one "UNKNOWN FIELD" line per
            // Deluxe card whose field names the card classes do not know. That
            // noise is pre-existing (HeadlessEffectSchemaProbe documents the
            // same 2 000-line flood and works around it) and would bury this
            // probe's verdict in the gate log, so it is captured, counted, and
            // any line that is NOT that noise is re-printed.
            java.io.PrintStream realErr = System.err;
            java.io.ByteArrayOutputStream captured = new java.io.ByteArrayOutputStream();
            List<Card> cards;
            System.setErr(new java.io.PrintStream(captured, true, "UTF-8"));
            try {
                cards = DeckLoader.loadFromResource(pool);
            } finally {
                System.setErr(realErr);
            }
            String noise = captured.toString("UTF-8");
            int suppressed = 0;
            for (String line : noise.split("\n")) {
                if (line.trim().length() == 0) continue;
                if (line.startsWith("UNKNOWN FIELD:")) { suppressed++; continue; }
                realErr.println("       LOADER SAID: " + line.trim());
            }
            if (suppressed > 0) {
                System.out.println("   INFO (" + pool + "): " + suppressed
                        + " pre-existing UNKNOWN FIELD loader line(s) suppressed");
            }
            for (Card c : cards) {
                if (!(c instanceof FleetCard)) continue;
                expected++;
                String cls = ((FleetCard) c).getFleetClass();
                if (cls == null || cls.trim().length() == 0) {
                    nullClass.add(pool + " " + c.getId());
                } else {
                    seen++;
                }
            }
        }
        check("every loaded FleetCard carries a fleetClass (" + seen + " of " + expected + ")",
                nullClass.isEmpty() && expected > 0 && seen == expected);
        for (String n : nullClass) {
            System.out.println("       NAMED (loaded FleetCard with null fleetClass): " + n);
        }
    }

    // ── red-then-green self test ──────────────────────────────────────────────

    /**
     * The checker must report a classless fleet and an unresolvable subtype
     * value, and must report nothing for a clean pair. Without this the probe
     * could pass by checking nothing at all.
     */
    private static void selfTest() {
        System.out.println("== self-test: the checker has a red state on both defect shapes ==");

        Map<String, String> clean = new java.util.HashMap<String, String>();
        clean.put("id", "fleet_picket_x");
        clean.put("title", "Picket Fleet (X)");
        clean.put("type", "FLEET");
        clean.put("fleetClass", "PICKET");
        Map<String, String> classless = new java.util.HashMap<String, String>(clean);
        classless.put("id", "fleet_broken_x");
        classless.put("fleetClass", "   ");

        List<Map<String, String>> cleanRows = new ArrayList<Map<String, String>>();
        cleanRows.add(clean);
        Census c1 = new Census();
        c1.absorb("fixture-clean", cleanRows);
        c1.subtypeUses.add("fixture-clean conf_x -> PICKET");
        c1.resolveSubtypes();
        c1.comparePrintings();
        check("clean fixture produces no finding", c1.missingClass.isEmpty()
                && c1.unmatchedSubtype.isEmpty() && c1.printingMismatch.isEmpty());

        List<Map<String, String>> brokenRows = new ArrayList<Map<String, String>>();
        brokenRows.add(clean);
        brokenRows.add(classless);
        Census c2 = new Census();
        c2.absorb("fixture-missing", brokenRows);
        c2.subtypeUses.add("fixture-missing conf_x -> PICKET");
        c2.resolveSubtypes();
        c2.comparePrintings();
        check("a fleet that loses its fleetClass is reported (red state 1)",
                c2.missingClass.size() == 1
                        && c2.missingClass.get(0).indexOf("fleet_broken_x") >= 0);

        Census c3 = new Census();
        c3.absorb("fixture-subtype", cleanRows);
        c3.subtypeUses.add("fixture-subtype conf_x -> DESTROYER");
        c3.resolveSubtypes();
        c3.comparePrintings();
        check("a fleetSubtypes value matching no fleet class is reported (red state 2)",
                c3.unmatchedSubtype.size() == 1
                        && c3.unmatchedSubtype.get(0).indexOf("DESTROYER") >= 0);

        List<Map<String, String>> other = new ArrayList<Map<String, String>>();
        Map<String, String> otherRow = new java.util.HashMap<String, String>(clean);
        otherRow.put("id", "fleet_picket_y");
        otherRow.put("fleetClass", "COLONIAL");
        other.add(otherRow);
        List<Map<String, String>> deluxeRows = new ArrayList<Map<String, String>>();
        Map<String, String> deluxeRow = new java.util.HashMap<String, String>(clean);
        deluxeRow.put("fleetClass", "UTILITY");
        deluxeRows.add(deluxeRow);
        Census c4 = new Census();
        c4.absorb(PREMIERE, other);
        c4.absorb(DELUXE, deluxeRows);
        c4.comparePrintings();
        check("a cross-printing class disagreement is reported (red state 3)",
                c4.printingMismatch.size() == 1
                        && c4.printingMismatch.get(0).indexOf("Picket Fleet (X)") >= 0);
    }

    // ── printing ──────────────────────────────────────────────────────────────

    private static void printTable(Map<String, List<Map<String, String>>> pools) {
        for (Map.Entry<String, List<Map<String, String>>> e : pools.entrySet()) {
            String pool = e.getKey();
            int n = 0;
            System.out.println("== fleetClass table: " + pool + " ==");
            for (Map<String, String> row : e.getValue()) {
                String type = row.get("type");
                if (type == null || !"FLEET".equals(type.trim())) continue;
                n++;
                String cls = row.get("fleetClass");
                String shown = (cls == null || cls.trim().length() == 0)
                        ? "ABSENT" : cls.trim();
                System.out.println("   " + row.get("id") + " -> " + shown
                        + "  [" + row.get("title") + "]");
            }
            System.out.println("   -- " + n + " FLEET record(s)");
        }
    }

    private static void printDistinctClasses(Census census) {
        System.out.println("== distinct fleetClass values (" + census.distinctClasses.size() + ") ==");
        for (String cls : census.distinctClasses) {
            System.out.println("   " + cls + " (" + census.classCounts.get(cls) + " record(s))");
        }
    }

    private static void printSubtypeFilters(Census census) {
        System.out.println("== participation.fleetSubtypes filters (" + census.subtypeUses.size() + ") ==");
        if (census.subtypeUses.isEmpty()) {
            System.out.println("   (none)");
        }
        for (String use : census.subtypeUses) {
            System.out.println("   " + use);
        }
    }

    private static void printSubtypeResolution(Census census) {
        Set<String> values = new TreeSet<String>();
        for (String use : census.subtypeUses) {
            values.add(use.substring(use.indexOf("-> ") + 3).trim());
        }
        System.out.println("== subtype value resolution ==");
        if (values.isEmpty()) {
            System.out.println("   (no subtype value to resolve)");
        }
        for (String v : values) {
            int matches = 0;
            for (Map<String, String> t : census.byId.values()) {
                for (String cls : t.values()) {
                    if (cls != null && cls.trim().equalsIgnoreCase(v)) matches++;
                }
            }
            System.out.println("   " + v + " -> " + matches + " fleet record(s)");
        }
    }

    private static void check(String label, boolean ok) {
        checks++;
        if (ok) {
            System.out.println("  [B5-0275] PASS " + label);
        } else {
            failures++;
            System.out.println("  [B5-0275] FAIL " + label);
        }
    }
}