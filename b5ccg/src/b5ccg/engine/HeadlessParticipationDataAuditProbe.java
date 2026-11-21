package b5ccg.engine;

import b5ccg.model.Participation;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * B5-0143 — participation-consistency DATA audit probe (standalone CLI, never
 * wired into RUN_TESTS; exit 0 on all-pass, 1 on any failure).
 *
 * <p>Unlike HeadlessParticipationGatesProbe (B5-0383), which drives three
 * restricted cards through the live engine, this probe audits the card DATA:
 * every CONFLICT record in resources/cards/{premiere,deluxe}.json must carry
 * a participation block that</p>
 *
 * <ul>
 *   <li>(a) exists, and</li>
 *   <li>(b) equals a pinned golden master derived from the printed text of
 *       each card (the B5-0143 audit; some card JSON "text" fields are
 *       abridged, so expectations are pinned here rather than re-derived by
 *       keyword matching at runtime), and</li>
 *   <li>(c) uses only the nine-key B5-0336 vocabulary — players,
 *       requiresTarget, cardTypes, fleetSubtypes, perPlayerQuota,
 *       leadersIncluded, mustCommitAmbassador, allPlayersMustCommit,
 *       mustTakeSide — with strictly typed values.</li>
 * </ul>
 *
 * <p>The raw card files are read directly with MiniJson, NOT via DeckLoader:
 * DeckLoader dedups shared titles by keeping the deluxe copy, which would
 * hide the premiere printings this audit must also see. Every pinned block
 * is additionally fed through {@link Participation#parse} inside a captured
 * stderr stream, so the engine's own parser must accept each block without
 * a single warning.</p>
 *
 * <p>The golden master below was generated mechanically from the audited
 * B5-0143 dump (see the B5-0143 report in .agent/REPORTS/); do not hand-edit
 * individual entries — regenerate instead.</p>
 *
 * <p>Run from b5ccg/ (or the repo root):</p>
 * <pre>java -cp out b5ccg.engine.HeadlessParticipationDataAuditProbe</pre>
 */
public final class HeadlessParticipationDataAuditProbe {

    private static final int EXPECTED_PREMIERE = 59;
    private static final int EXPECTED_DELUXE   = 49;
    private static final int EXPECTED_TOTAL    = EXPECTED_PREMIERE + EXPECTED_DELUXE;

    /** The nine-key B5-0336 participation vocabulary. */
    private static final Set<String> VOCAB = new HashSet<String>(Arrays.asList(
            "players", "requiresTarget", "cardTypes", "fleetSubtypes",
            "perPlayerQuota", "leadersIncluded", "mustCommitAmbassador",
            "allPlayersMustCommit", "mustTakeSide"));

    /** Legal "players" values (Participation.isPlayerAllowed). */
    private static final Set<String> PLAYERS_VALUES = new HashSet<String>(Arrays.asList(
            "ALL", "INITIATOR_TARGET", "INITIATOR", "TARGET"));

    private static int failures = 0;

    // ── Golden master: expected participation JSON per CONFLICT card id ──────

    private static final Map<String, String> GOLDEN = new LinkedHashMap<String, String>();
    static {

        GOLDEN.put("conf_a_brighter_future", "{\"players\":\"ALL\"}");
        GOLDEN.put("conf_affirmation_of_peace", "{\"players\":\"ALL\"}");
        GOLDEN.put("conf_affirmation_of_power", "{\"players\":\"ALL\"}");
        GOLDEN.put("conf_alliance", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("conf_campaign_for_support", "{\"players\":\"ALL\"}");
        GOLDEN.put("conf_compatible_goals", "{\"players\":\"ALL\"}");
        GOLDEN.put("conf_complete_support", "{\"mustTakeSide\":true}");
        GOLDEN.put("conf_condemn_deportations", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("conf_consolidated_position", "{\"players\":\"INITIATOR\"}");
        GOLDEN.put("conf_demonstrative_victory", "{\"players\":\"ALL\"}");
        GOLDEN.put("conf_euphrates_treaty", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("conf_extreme_sanction", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("conf_humanitarian_aid", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("conf_immortality_serum", "{\"mustCommitAmbassador\":true}");
        GOLDEN.put("conf_loss_of_support", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("conf_neutrality_treaty", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("conf_non_aggression_pact", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("conf_non_aligned_support", "{\"players\":\"ALL\"}");
        GOLDEN.put("conf_parliament_of_dreams", "{\"players\":\"ALL\"}");
        GOLDEN.put("conf_rally_the_people", "{\"players\":\"INITIATOR\",\"cardTypes\":[\"CHARACTER\"]}");
        GOLDEN.put("conf_saber_rattling", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("conf_stop_hostilities", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("conf_supplement_security", "{\"players\":\"ALL\"}");
        GOLDEN.put("conf_test_their_mettle", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("conf_trade_pact", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("conf_attacking_pawns", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("conf_bio_weapon_discovery", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("conf_black_market", "{\"players\":\"ALL\"}");
        GOLDEN.put("conf_court_the_rebellious", "{\"players\":\"ALL\"}");
        GOLDEN.put("conf_dishonor", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("conf_forced_impairment", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("conf_free_the_souls", "{\"players\":\"ALL\"}");
        GOLDEN.put("conf_hate_crime", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("conf_hunter_prey", "{\"players\":\"ALL\"}");
        GOLDEN.put("conf_kidnapping", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("conf_muddy_the_waters", "{\"players\":\"ALL\"}");
        GOLDEN.put("conf_nakalen_feeder", "{\"players\":\"ALL\"}");
        GOLDEN.put("conf_precision_strike", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("conf_psi_interrogation", "{\"players\":\"ALL\"}");
        GOLDEN.put("conf_purge_the_disloyal", "{\"players\":\"ALL\"}");
        GOLDEN.put("conf_sabotage", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true,\"cardTypes\":[\"FLEET\"],\"perPlayerQuota\":{\"FLEET\":1},\"leadersIncluded\":true}");
        GOLDEN.put("conf_sponsor_rebels", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("conf_technological_espionage", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("conf_temptations", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true,\"cardTypes\":[\"CHARACTER\"],\"perPlayerQuota\":{\"CHARACTER\":1},\"leadersIncluded\":false}");
        GOLDEN.put("conf_terrorist_bombings", "{\"players\":\"ALL\"}");
        GOLDEN.put("conf_witness_protection", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true,\"cardTypes\":[\"CHARACTER\"],\"perPlayerQuota\":{\"CHARACTER\":1},\"leadersIncluded\":false}");
        GOLDEN.put("conf_blockade", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true,\"cardTypes\":[\"FLEET\"],\"perPlayerQuota\":{\"FLEET\":1},\"leadersIncluded\":true}");
        GOLDEN.put("conf_border_raid", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true,\"cardTypes\":[\"FLEET\"],\"perPlayerQuota\":{\"FLEET\":1},\"leadersIncluded\":true}");
        GOLDEN.put("conf_crusade", "{\"players\":\"ALL\",\"cardTypes\":[\"FLEET\"],\"perPlayerQuota\":{\"FLEET\":1},\"leadersIncluded\":true}");
        GOLDEN.put("conf_establish_base", "{\"players\":\"ALL\",\"cardTypes\":[\"FLEET\"],\"perPlayerQuota\":{\"FLEET\":1},\"leadersIncluded\":true}");
        GOLDEN.put("conf_gunboat_diplomacy", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true,\"cardTypes\":[\"FLEET\"],\"perPlayerQuota\":{\"FLEET\":1},\"leadersIncluded\":true}");
        GOLDEN.put("conf_limited_strike", "{\"cardTypes\":[\"FLEET\"],\"fleetSubtypes\":[\"PICKET\",\"COLONIAL\",\"UTILITY\"]}");
        GOLDEN.put("conf_peacekeeping", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true,\"cardTypes\":[\"FLEET\"],\"perPlayerQuota\":{\"FLEET\":1},\"leadersIncluded\":true}");
        GOLDEN.put("conf_raid_shipping", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true,\"cardTypes\":[\"FLEET\"],\"perPlayerQuota\":{\"FLEET\":1},\"leadersIncluded\":true}");
        GOLDEN.put("conf_shadow_assault", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true,\"cardTypes\":[\"FLEET\"],\"perPlayerQuota\":{\"FLEET\":1},\"leadersIncluded\":true}");
        GOLDEN.put("conf_psi_attack", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true,\"cardTypes\":[\"CHARACTER\"],\"perPlayerQuota\":{\"CHARACTER\":1},\"leadersIncluded\":false}");
        GOLDEN.put("conf_telepathic_scan", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true,\"cardTypes\":[\"CHARACTER\"]}");
        GOLDEN.put("conf_sleeper_personality", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true,\"cardTypes\":[\"CHARACTER\"],\"perPlayerQuota\":{\"CHARACTER\":1},\"leadersIncluded\":false}");
        GOLDEN.put("conf_the_great_machine", "{\"allPlayersMustCommit\":{\"cardType\":\"CHARACTER\",\"count\":1}}");
        GOLDEN.put("de_conf_a_brighter_future", "{\"players\":\"ALL\"}");
        GOLDEN.put("de_conf_affirmation_of_power", "{\"players\":\"ALL\"}");
        GOLDEN.put("de_conf_alliance", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("de_conf_attacking_pawns", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("de_conf_bio_weapon_discovery", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("de_conf_black_market", "{\"players\":\"ALL\"}");
        GOLDEN.put("de_conf_blockade", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true,\"cardTypes\":[\"FLEET\"],\"perPlayerQuota\":{\"FLEET\":1},\"leadersIncluded\":true}");
        GOLDEN.put("de_conf_border_raid", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true,\"cardTypes\":[\"FLEET\"],\"perPlayerQuota\":{\"FLEET\":1},\"leadersIncluded\":true}");
        GOLDEN.put("de_conf_campaign_for_support", "{\"players\":\"ALL\"}");
        GOLDEN.put("de_conf_compatible_goals", "{\"players\":\"ALL\"}");
        GOLDEN.put("de_conf_complete_support", "{\"mustTakeSide\":true}");
        GOLDEN.put("de_conf_condemn_deportations", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("de_conf_consolidated_position", "{\"players\":\"INITIATOR\"}");
        GOLDEN.put("de_conf_court_the_rebellious", "{\"players\":\"ALL\"}");
        GOLDEN.put("de_conf_crusade", "{\"players\":\"ALL\",\"cardTypes\":[\"FLEET\"],\"perPlayerQuota\":{\"FLEET\":1},\"leadersIncluded\":true}");
        GOLDEN.put("de_conf_demonstrative_victory", "{\"players\":\"ALL\"}");
        GOLDEN.put("de_conf_establish_base", "{\"players\":\"ALL\",\"cardTypes\":[\"FLEET\"],\"perPlayerQuota\":{\"FLEET\":1},\"leadersIncluded\":true}");
        GOLDEN.put("de_conf_extreme_sanction", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("de_conf_gunboat_diplomacy", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true,\"cardTypes\":[\"FLEET\"],\"perPlayerQuota\":{\"FLEET\":1},\"leadersIncluded\":true}");
        GOLDEN.put("de_conf_hate_crime", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("de_conf_humanitarian_aid", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("de_conf_hunter_prey", "{\"players\":\"ALL\"}");
        GOLDEN.put("de_conf_loss_of_support", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("de_conf_muddy_the_waters", "{\"players\":\"ALL\"}");
        GOLDEN.put("de_conf_nakalen_feeder", "{\"players\":\"ALL\"}");
        GOLDEN.put("de_conf_neutrality_treaty", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("de_conf_non_aggression_pact", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("de_conf_non_aligned_support", "{\"players\":\"ALL\"}");
        GOLDEN.put("de_conf_parliament_of_dreams", "{\"players\":\"ALL\"}");
        GOLDEN.put("de_conf_peacekeeping", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true,\"cardTypes\":[\"FLEET\"],\"perPlayerQuota\":{\"FLEET\":1},\"leadersIncluded\":true}");
        GOLDEN.put("de_conf_precision_strike", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("de_conf_psi_attack", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true,\"cardTypes\":[\"CHARACTER\"],\"perPlayerQuota\":{\"CHARACTER\":1},\"leadersIncluded\":false}");
        GOLDEN.put("de_conf_psi_interrogation", "{\"players\":\"ALL\"}");
        GOLDEN.put("de_conf_purge_the_disloyal", "{\"players\":\"ALL\"}");
        GOLDEN.put("de_conf_raid_shipping", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true,\"cardTypes\":[\"FLEET\"],\"perPlayerQuota\":{\"FLEET\":1},\"leadersIncluded\":true}");
        GOLDEN.put("de_conf_rally_the_people", "{\"players\":\"INITIATOR\",\"cardTypes\":[\"CHARACTER\"]}");
        GOLDEN.put("de_conf_saber_rattling", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("de_conf_sabotage", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true,\"cardTypes\":[\"FLEET\"],\"perPlayerQuota\":{\"FLEET\":1},\"leadersIncluded\":true}");
        GOLDEN.put("de_conf_shadow_assault", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true,\"cardTypes\":[\"FLEET\"],\"perPlayerQuota\":{\"FLEET\":1},\"leadersIncluded\":true}");
        GOLDEN.put("de_conf_sleeper_personality", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true,\"cardTypes\":[\"CHARACTER\"],\"perPlayerQuota\":{\"CHARACTER\":1},\"leadersIncluded\":false}");
        GOLDEN.put("de_conf_sponsor_rebels", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("de_conf_stop_hostilities", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("de_conf_technological_espionage", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("de_conf_telepathic_scan", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true,\"cardTypes\":[\"CHARACTER\"]}");
        GOLDEN.put("de_conf_temptations", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true,\"cardTypes\":[\"CHARACTER\"],\"perPlayerQuota\":{\"CHARACTER\":1},\"leadersIncluded\":false}");
        GOLDEN.put("de_conf_terrorist_bombings", "{\"players\":\"ALL\"}");
        GOLDEN.put("de_conf_test_their_mettle", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("de_conf_trade_pact", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true}");
        GOLDEN.put("de_conf_witness_protection", "{\"players\":\"INITIATOR_TARGET\",\"requiresTarget\":true,\"cardTypes\":[\"CHARACTER\"],\"perPlayerQuota\":{\"CHARACTER\":1},\"leadersIncluded\":false}");
    }

    // ── Audit driver ──────────────────────────────────────────────────────────

    public static void main(String[] args) throws Exception {
        Path cards = resolveCardsDir();
        System.out.println("B5-0143 participation data audit over " + cards.toUri());
        Map<String, Map<String, Object>> data =
                new LinkedHashMap<String, Map<String, Object>>();
        int premiere = loadSet(cards.resolve("premiere.json"), data);
        int deluxe   = loadSet(cards.resolve("deluxe.json"), data);

        check("premiere CONFLICT record count " + premiere + " == " + EXPECTED_PREMIERE,
                premiere == EXPECTED_PREMIERE);
        check("deluxe CONFLICT record count " + deluxe + " == " + EXPECTED_DELUXE,
                deluxe == EXPECTED_DELUXE);
        check("total CONFLICT record count " + (premiere + deluxe) + " == " + EXPECTED_TOTAL,
                premiere + deluxe == EXPECTED_TOTAL);
        check("golden master entry count " + GOLDEN.size() + " == " + EXPECTED_TOTAL,
                GOLDEN.size() == EXPECTED_TOTAL);

        // Per-record audit, in file order; then coverage in both directions.
        for (Map.Entry<String, Map<String, Object>> e : data.entrySet()) {
            if (!GOLDEN.containsKey(e.getKey())) {
                fail("CONFLICT id in data but missing from golden master: " + e.getKey());
                continue;
            }
            audit(e.getKey(), e.getValue());
        }
        for (String id : GOLDEN.keySet()) {
            if (!data.containsKey(id)) fail("golden master id absent from card data: " + id);
        }

        System.out.println();
        if (failures == 0) {
            System.out.println("B5-0143 PROBE PASSED (" + data.size() + "/"
                    + EXPECTED_TOTAL + " CONFLICT participation blocks consistent"
                    + " with the pinned printed-text expectations)");
        } else {
            System.out.println("B5-0143 PROBE FAILED: " + failures + " failure(s)");
            System.exit(1);
        }
    }

    /** Loads one card file; returns its CONFLICT record count. */
    private static int loadSet(Path file, Map<String, Map<String, Object>> data)
            throws IOException {
        List<Object> cards = MiniJson.parseCardArray(
                new String(Files.readAllBytes(file), StandardCharsets.UTF_8));
        int count = 0;
        for (Object o : cards) {
            if (!(o instanceof Map)) {
                fail(file.getFileName() + ": card record is not a JSON object");
                continue;
            }
            @SuppressWarnings("unchecked")
            Map<String, Object> card = (Map<String, Object>) o;
            if (!"CONFLICT".equals(card.get("type"))) continue;
            String id = str(card.get("id"));
            if (id == null) {
                fail(file.getFileName() + ": CONFLICT record without an id");
                continue;
            }
            if (data.containsKey(id)) fail("duplicate CONFLICT id across sets: " + id);
            Object part = card.get("participation");
            Map<String, Object> partMap = null;
            if (part instanceof Map) {
                @SuppressWarnings("unchecked")
                Map<String, Object> m = (Map<String, Object>) part;
                partMap = m;
            } else if (part != null) {
                fail(id + ": participation is " + disp(part) + ", expected a JSON object");
            }
            data.put(id, partMap);
            count++;
        }
        return count;
    }

    // ── Per-record checks ─────────────────────────────────────────────────────

    /** Full (a)+(b)+(c) audit of one CONFLICT record's participation block. */
    private static void audit(String id, Map<String, Object> part) throws IOException {
        if (part == null) {
            fail(id + ": participation block missing");
            return;
        }

        // (c) vocabulary: no key outside the nine-key set.
        for (String k : part.keySet()) {
            if (!VOCAB.contains(k)) fail(id + ": unknown participation key: " + k);
        }

        // (c) strictly typed values per key (presence optional — absence is
        // the B5-0336 default — but a present key must be well typed).
        if (part.containsKey("players")) {
            Object v = part.get("players");
            if (!(v instanceof String) || !PLAYERS_VALUES.contains(v))
                fail(id + ": participation.players must be one of ALL, INITIATOR,"
                        + " TARGET, INITIATOR_TARGET, found " + disp(v));
        }
        expectBoolean(id, part, "requiresTarget");
        expectStringArray(id, part, "cardTypes");
        expectStringArray(id, part, "fleetSubtypes");
        if (part.containsKey("perPlayerQuota")) {
            Object v = part.get("perPlayerQuota");
            if (!(v instanceof Map)) {
                fail(id + ": participation.perPlayerQuota must be an object, found " + disp(v));
            } else {
                for (Map.Entry<?, ?> e : ((Map<?, ?>) v).entrySet()) {
                    if (!(e.getKey() instanceof String))
                        fail(id + ": participation.perPlayerQuota key not a string: "
                                + disp(e.getKey()));
                    if (!(e.getValue() instanceof Integer))
                        fail(id + ": participation.perPlayerQuota." + e.getKey()
                                + " must be an integer, found " + disp(e.getValue()));
                }
            }
        }
        expectBoolean(id, part, "leadersIncluded");
        expectBoolean(id, part, "mustCommitAmbassador");
        if (part.containsKey("allPlayersMustCommit")) {
            Object v = part.get("allPlayersMustCommit");
            if (!(v instanceof Map)) {
                fail(id + ": participation.allPlayersMustCommit must be an object, found "
                        + disp(v));
            } else {
                Map<?, ?> m = (Map<?, ?>) v;
                for (Object k : m.keySet()) {
                    if (!"cardType".equals(k) && !"count".equals(k))
                        fail(id + ": participation.allPlayersMustCommit unknown key: " + k);
                }
                if (!(m.get("cardType") instanceof String))
                    fail(id + ": participation.allPlayersMustCommit.cardType must be a"
                            + " string, found " + disp(m.get("cardType")));
                if (!(m.get("count") instanceof Integer))
                    fail(id + ": participation.allPlayersMustCommit.count must be an"
                            + " integer, found " + disp(m.get("count")));
            }
        }
        expectBoolean(id, part, "mustTakeSide");

        // (b) golden master: the data block must equal the pinned expectation.
        String goldenJson = GOLDEN.get(id);
        Object golden;
        try {
            golden = MiniJson.parseValue(goldenJson);
        } catch (IOException e) {
            fail(id + ": golden master entry does not parse: " + e);
            return;
        }
        String diff = firstDiff("participation", golden, part);
        if (diff != null) fail(id + ": " + diff);

        // (c) engine cross-check: the pinned block must flow through the
        // engine's own parser without a single System.err warning.
        parseCrossCheck(id, goldenJson);
    }

    /** Feeds one pinned block through Participation.parse with stderr captured. */
    private static void parseCrossCheck(String id, String goldenJson) throws IOException {
        PrintStream realErr = System.err;
        ByteArrayOutputStream buf = new ByteArrayOutputStream();
        System.setErr(new PrintStream(buf, true, StandardCharsets.UTF_8.name()));
        try {
            Participation p = Participation.parse(goldenJson);
            if (p == null) fail(id + ": Participation.parse returned null");
        } catch (RuntimeException e) {
            fail(id + ": Participation.parse threw " + e);
        } finally {
            System.setErr(realErr);
        }
        String warned = new String(buf.toByteArray(), StandardCharsets.UTF_8).trim();
        if (!warned.isEmpty())
            fail(id + ": Participation.parse warned: "
                    + warned.replace("\r", "").replace("\n", " | "));
    }

    private static void expectBoolean(String id, Map<String, Object> part, String key) {
        if (!part.containsKey(key)) return;
        if (!(part.get(key) instanceof Boolean))
            fail(id + ": participation." + key + " must be a boolean, found "
                    + disp(part.get(key)));
    }

    private static void expectStringArray(String id, Map<String, Object> part, String key) {
        if (!part.containsKey(key)) return;
        Object v = part.get(key);
        if (!(v instanceof List)) {
            fail(id + ": participation." + key + " must be an array of strings, found "
                    + disp(v));
            return;
        }
        for (Object e : (List<?>) v) {
            if (!(e instanceof String))
                fail(id + ": participation." + key + " element not a string: " + disp(e));
        }
    }

    // ── Structural comparison ─────────────────────────────────────────────────

    /** First structural difference between the golden and data values, or null. */
    private static String firstDiff(String path, Object golden, Object data) {
        if (golden instanceof Map && data instanceof Map) {
            Map<?, ?> g = (Map<?, ?>) golden;
            Map<?, ?> d = (Map<?, ?>) data;
            for (Map.Entry<?, ?> e : g.entrySet()) {
                if (!d.containsKey(e.getKey()))
                    return path + "." + e.getKey() + " missing (pinned by golden master)";
                String deeper = firstDiff(path + "." + e.getKey(), e.getValue(), d.get(e.getKey()));
                if (deeper != null) return deeper;
            }
            for (Object k : d.keySet()) {
                if (!g.containsKey(k)) return path + "." + k + " not pinned by golden master";
            }
            return null;
        }
        if (golden instanceof List && data instanceof List) {
            List<?> g = (List<?>) golden;
            List<?> d = (List<?>) data;
            if (g.size() != d.size())
                return path + " has " + d.size() + " element(s), golden master pins "
                        + g.size();
            for (int i = 0; i < g.size(); i++) {
                String deeper = firstDiff(path + "[" + i + "]", g.get(i), d.get(i));
                if (deeper != null) return deeper;
            }
            return null;
        }
        if (golden == null || data == null) {
            return (golden == null && data == null) ? null
                    : path + " is " + disp(data) + ", golden master pins " + disp(golden);
        }
        return golden.equals(data) ? null
                : path + " is " + disp(data) + ", golden master pins " + disp(golden);
    }

    // ── Small helpers ─────────────────────────────────────────────────────────

    private static Path resolveCardsDir() {
        Path[] candidates = { Paths.get("resources", "cards"),
                              Paths.get("b5ccg", "resources", "cards") };
        for (Path p : candidates) {
            if (Files.isDirectory(p)) return p;
        }
        throw new IllegalStateException(
                "cannot locate resources/cards; run from b5ccg/ or the repo root");
    }

    private static String str(Object v) {
        return v instanceof String ? (String) v : null;
    }

    private static String disp(Object v) {
        return v instanceof String ? "\"" + v + "\"" : String.valueOf(v);
    }

    private static void check(String label, boolean ok) {
        if (!ok) {
            fail(label);
            return;
        }
        System.out.println("  [PDA] " + label + ": PASS");
    }

    private static void fail(String why) {
        System.out.println("  [PDA] FAIL — " + why);
        failures++;
    }
}
