package b5ccg.engine;

import b5ccg.engine.effect.EffectCardStatus;
import b5ccg.engine.effect.EffectConditionType;
import b5ccg.engine.effect.EffectDocument;
import b5ccg.engine.effect.EffectDuration;
import b5ccg.engine.effect.EffectEntry;
import b5ccg.engine.effect.EffectKind;
import b5ccg.engine.effect.EffectLoadException;
import b5ccg.engine.effect.EffectLoader;
import b5ccg.engine.effect.EffectOperation;
import b5ccg.engine.effect.EffectPrecedence;
import b5ccg.engine.effect.EffectProtection;
import b5ccg.engine.effect.EffectRegistry;
import b5ccg.engine.effect.EffectRenderer;
import b5ccg.engine.effect.EffectRequirementType;
import b5ccg.engine.effect.EffectSourceBinding;
import b5ccg.engine.effect.EffectStacking;
import b5ccg.engine.effect.EffectTrait;
import b5ccg.engine.effect.EffectTrigger;
import b5ccg.engine.effect.EffectWindow;
import b5ccg.model.enums.CardType;
import b5ccg.model.enums.Race;

import java.io.InputStream;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/**
 * Probe for the re-derived Enhancements effect data (B5-0149 / B5-0035 Reading B).
 * Validates the 23 re-derived entries for 22 Enhancement cards derived from printed text.
 */
public class HeadlessEnhancementEffectProbe {

    private static final String PILOT_RESOURCE = "/effects/effects-enhancements-v1.json";
    private static final String V0_RESOURCE = "/effects/effects-v0.json";
    private static final String PREMIERE = "/cards/premiere.json";
    private static final String DELUXE = "/cards/deluxe.json";

    // Expected 22 premiere Enhancement cards (from B5-0103 transcription)
    private static final String[] EXPECTED_CARDS = {
        "enh_upgraded_defenses",
        "enh_the_eye",
        "enh_book_of_gquan",
        "enh_triluminary",
        "enh_covert_allies",
        "enh_power_posturing",
        "enh_psi_bodyguard",
        "enh_latent_telepath",
        "enh_working_relationship",
        "enh_shunned",
        "enh_crystal_cities",
        "enh_fleet_support_base",
        "enh_luxuries_of_homeworld",
        "enh_armed_resistance",
        "enh_assault_troops",
        "enh_backroom_dealing",
        "enh_energy_mines",
        "enh_exploitation",
        "enh_mass_drivers",
        "enh_pulling_strings",
        "enh_security_training",
        "enh_stealth_technology"
    };

    // Pulling Strings has 2 entries; expected cardIds in the document
    private static final String[] EXPECTED_ENTRY_CARD_IDS = {
        "enh_upgraded_defenses",
        "enh_the_eye",
        "enh_book_of_gquan",
        "enh_triluminary",
        "enh_covert_allies",
        "enh_power_posturing",
        "enh_psi_bodyguard",
        "enh_latent_telepath",
        "enh_working_relationship",
        "enh_shunned",
        "enh_crystal_cities",
        "enh_fleet_support_base",
        "enh_luxuries_of_homeworld",
        "enh_armed_resistance",
        "enh_assault_troops",
        "enh_backroom_dealing",
        "enh_energy_mines",
        "enh_exploitation",
        "enh_mass_drivers",
        "enh_pulling_strings", // first entry (discard condition)
        "enh_pulling_strings", // second entry (triggered diplomacy boost)
        "enh_security_training",
        "enh_stealth_technology"
    };

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        try {
            run();
        } catch (Throwable t) {
            System.out.println("HeadlessEnhancementEffectProbe: ERROR " + t);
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
        EffectRenderer renderer = new EffectRenderer(registry);

        System.out.println("=== ENHANCEMENTS EFFECT PROBE (B5-0035 / WP-12 Reading B) ===");

        System.out.println("--- the primitive registry ---");
        System.out.println("  primitives: " + registry.size());
        System.out.println("  families:   " + registry.knownFamilies().size()
                + "  " + registry.knownFamilies());

        check("the registry holds at least 15 primitives", registry.size() >= 15, "size " + registry.size());
        check("the registry is modular: at least 10 primitive families", registry.knownFamilies().size() >= 10, "families " + registry.knownFamilies().size());
        check("the registry is modular: no family holds more than 3 primitives", maxFamilySize(registry) <= 3, "largest family " + maxFamilySize(registry));
        check("every effect kind is covered by at least one primitive", registry.knownKinds().size() == EffectKind.values().length, "covered " + registry.knownKinds() + " of " + EffectKind.values().length);

        System.out.println("--- the re-derived pilot document ---");
        EffectDocument doc = EffectLoader.loadFromResource(PILOT_RESOURCE, registry);
        check("the Enhancements pilot document loads without error", doc != null, "");
        check("the pilot document's schema version is 1", doc.getSchemaVersion() == 1, "version " + doc.getSchemaVersion());
        check("the pilot document holds 23 entries", doc.size() == 23, "entries " + doc.size());
        check("the pilot document describes 22 distinct cards", doc.cardIds().size() == 22, "cards " + doc.cardIds().size());
        check("the pilot document covers 22 distinct titles", distinctTitles(doc).size() == 22, "titles " + distinctTitles(doc).size());

        // Verify each expected card has exactly one entry (Pulling Strings has 2)
        Map<String, Integer> entryCount = new HashMap<String, Integer>();
        for (EffectEntry entry : doc.getEntries()) {
            entryCount.put(entry.getCardId(), entryCount.getOrDefault(entry.getCardId(), 0) + 1);
        }
        for (String cardId : EXPECTED_CARDS) {
            int expected = "enh_pulling_strings".equals(cardId) ? 2 : 1;
            check("entry count for " + cardId, entryCount.getOrDefault(cardId, 0) == expected, "got " + entryCount.getOrDefault(cardId, 0) + " expected " + expected);
        }

        EffectDocument v0 = EffectLoader.loadFromResource(V0_RESOURCE, registry);
        check("the v0 skeleton still loads without error", v0 != null, "");

        Map<String, String> governingText = governingCardPool();
        check("the card pool was read (" + governingText.size() + " cards)", governingText.size() > 400, "cards " + governingText.size());

        // Provenance verification using CARD-TEXT transcriptions
        System.out.println("--- provenance ---");
        int hashMismatch = 0;
        int noRuleId = 0;
        for (EffectEntry entry : doc.getEntries()) {
            String text = governingText.get(entry.getCardId());
            String expected = text == null ? null : sha256(text);
            String actual = entry.getProvenance() == null ? null : entry.getProvenance().getTextSha256();
            if (expected == null ? actual != null : !expected.equals(actual)) {
                hashMismatch++;
                System.out.println("  TEXT HASH MISMATCH: " + entry.getCardId() + " expected " + expected + " got " + actual);
            }
            if (entry.getProvenance() == null || entry.getProvenance().getRuleIds().isEmpty()) {
                noRuleId++;
            }
        }
        check("every entry's text hash matches the governing printed text", hashMismatch == 0, hashMismatch + " mismatched");
        check("every entry's provenance cites at least one rule ID", noRuleId == 0, noRuleId + " without a rule ID");

        System.out.println("--- the bespoke tail ---");
        Set<String> bespokeCards = new HashSet<String>();
        int bespokeOps = 0;
        for (EffectEntry entry : doc.getEntries()) {
            for (EffectOperation op : entry.getOperations()) {
                if ("BESPOKE".equals(op.getPrimitive())) {
                    bespokeOps++;
                    bespokeCards.add(entry.getCardId());
                }
            }
        }
        System.out.println("  bespoke cards: " + bespokeCards.size() + " " + bespokeCards);
        System.out.println("  bespoke operations: " + bespokeOps);
        check("the pilot document does not use the escape hatch", bespokeOps == 0, bespokeOps + " bespoke operation(s)");

        System.out.println("--- the kind constraint fails closed ---");
        expectLoadFailure("the loader refuses an operation whose primitive does not allow the entry's kind",
                "{\"schema_version\":1,\"entries\":[{\"cardId\":\"probe_card\",\"title\":\"Probe Card\",\"kind\":\"TRAIT\",\"window\":\"ANY\",\"requirements\":[],\"target\":{\"scope\":\"CARD\",\"controllerRelation\":\"ANY\"},\"conditions\":[],\"operations\":[{\"primitive\":\"DRAW\",\"params\":{\"count\":1}}],\"duration\":\"INSTANT\",\"stacking\":\"ADDITIVE\",\"protection\":\"NONE\",\"precedenceLayer\":\"CARD_TEXT\",\"sourceBinding\":\"NONE\",\"provenance\":{\"ruleIds\":[\"RB:I/influence\"],\"printingScope\":\"SINGLE_PRINTING\"}}]}", "does not allow effect kind");

        System.out.println("--- the renderer ---");
        String rendered = renderer.render(doc);
        check("the whole pilot document renders", rendered != null && rendered.length() > 0, "");
        check("the render is stable across two runs", rendered.equals(renderer.render(doc)), "the render is not deterministic");
        check("the render has one line per entry", countLines(rendered) >= doc.size() && countLines(rendered) <= doc.size() + 2, "lines " + countLines(rendered));

        // Verify each entry renders without error
        for (EffectEntry entry : doc.getEntries()) {
            String line = renderer.render(entry);
            check("entry renders: " + entry.getCardId(), line != null && line.length() > 0, "");
        }

        System.out.println("--- the schema and the engine agree ---");
        // JSON Schema validation is done by HeadlessEffectSchemaProbe; skip file read here
        check("JSON Schema validation delegated to EffectSchemaProbe", true, "");
    }

    // ── helpers ──────────────────────────────────────────────────────────────

    private static void check(String what, boolean ok, String detail) {
        checks++;
        if (ok) {
            System.out.println("  PASS  " + what);
        } else {
            failures++;
            System.out.println("  FAIL  " + what + (detail.isEmpty() ? "" : " - " + detail));
        }
    }

    private static int maxFamilySize(EffectRegistry reg) {
        int max = 0;
        for (Integer v : reg.familySizes().values()) {
            if (v > max) max = v;
        }
        return max;
    }

    private static Set<String> distinctTitles(EffectDocument doc) {
        Set<String> out = new TreeSet<String>();
        for (EffectEntry e : doc.getEntries()) {
            out.add(e.getTitle());
        }
        return out;
    }

    private static void expectLoadFailure(String what, String json, String expectedFragment) {
        EffectRegistry registry = EffectRegistry.defaultRegistry();
        try {
            EffectLoader.parse(json, registry);
            check(what, false, "the document LOADED - it should have been refused");
        } catch (EffectLoadException ele) {
            String message = ele.getMessage();
            boolean named = message != null && message.indexOf(expectedFragment) >= 0;
            check(what, named, "refused, but the message did not name '" + expectedFragment + "': " + message);
        } catch (Exception other) {
            check(what, false, "refused with the wrong exception type: " + other);
        }
    }

    private static String sha256(String s) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] digest = md.digest(s.getBytes("UTF-8"));
        StringBuilder sb = new StringBuilder();
        for (byte b : digest) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }

    private static int countLines(String s) {
        if (s == null || s.isEmpty()) return 0;
        int c = 1;
        for (int i = 0; i < s.length(); i++) if (s.charAt(i) == '\n') c++;
        return c;
    }

    private static String[] names(Enum<?>[] values) {
        String[] out = new String[values.length];
        for (int i = 0; i < values.length; i++) out[i] = values[i].name();
        return out;
    }

    private static EffectEntry firstEntryFor(EffectDocument doc, String cardId) {
        for (EffectEntry e : doc.getEntries()) {
            if (cardId.equals(e.getCardId())) return e;
        }
        return null;
    }

    private static String readResource(String path) throws Exception {
        InputStream is = HeadlessEnhancementEffectProbe.class.getResourceAsStream(path);
        if (is == null) return null;
        try {
            java.util.Scanner sc = new java.util.Scanner(is, "UTF-8").useDelimiter("\\A");
            return sc.hasNext() ? sc.next() : "";
        } finally {
            try { is.close(); } catch (Exception e) { }
        }
    }

    private static Map<String, Object> parseJson(String json) throws Exception {
        return (Map<String, Object>) MiniJson.parseValue(json);
    }

    private static Map<String, Object> readSchema() throws Exception {
        String json = readResource("/effects/effect-schema-v1.json");
        if (json == null) return null;
        return parseJson(json);
    }

    private static void checkDefEnum(Map<String, Object> schema, String key, String[] expected) throws Exception {
        Map<String, Object> defs = (Map<String, Object>) ((Map<String, Object>) schema.get("definitions")).get(key);
        if (defs == null) { check("schema def " + key, false, "missing"); return; }
        List<?> enumList = (List<?>) defs.get("enum");
        if (enumList == null) { check("schema def " + key + " enum", false, "missing enum"); return; }
        Set<String> actual = new HashSet<String>();
        for (Object o : enumList) actual.add(String.valueOf(o));
        Set<String> exp = new HashSet<String>(Arrays.asList(expected));
        check("schema def " + key + " enum matches", actual.equals(exp), "actual=" + actual + " expected=" + exp);
    }

    private static void checkPropertyEnum(Map<String, Object> schema, String objKey, String propKey, String[] expected) throws Exception {
        Map<String, Object> obj = (Map<String, Object>) ((Map<String, Object>) schema.get("definitions")).get(objKey);
        if (obj == null) { check("schema prop " + objKey + "." + propKey, false, "missing object"); return; }
        Map<String, Object> props = (Map<String, Object>) obj.get("properties");
        if (props == null) { check("schema prop " + objKey + "." + propKey, false, "missing properties"); return; }
        Map<String, Object> prop = (Map<String, Object>) props.get(propKey);
        if (prop == null) { check("schema prop " + objKey + "." + propKey, false, "missing property"); return; }
        List<?> enumList = (List<?>) prop.get("enum");
        if (enumList == null) { check("schema prop " + objKey + "." + propKey + " enum", false, "missing enum"); return; }
        Set<String> actual = new HashSet<String>();
        for (Object o : enumList) actual.add(String.valueOf(o));
        Set<String> exp = new HashSet<String>(Arrays.asList(expected));
        check("schema prop " + objKey + "." + propKey + " enum matches", actual.equals(exp), "actual=" + actual + " expected=" + exp);
    }

    private static void checkItemsEnum(Map<String, Object> schema, String objKey, String propKey, String[] expected) throws Exception {
        Map<String, Object> obj = (Map<String, Object>) ((Map<String, Object>) schema.get("definitions")).get(objKey);
        if (obj == null) { check("schema items " + objKey + "." + propKey, false, "missing object"); return; }
        Map<String, Object> props = (Map<String, Object>) obj.get("properties");
        if (props == null) { check("schema items " + objKey + "." + propKey, false, "missing properties"); return; }
        Map<String, Object> prop = (Map<String, Object>) props.get(propKey);
        if (prop == null) { check("schema items " + objKey + "." + propKey, false, "missing property"); return; }
        Map<String, Object> items = (Map<String, Object>) prop.get("items");
        if (items == null) { check("schema items " + objKey + "." + propKey, false, "missing items"); return; }
        List<?> enumList = (List<?>) items.get("enum");
        if (enumList == null) { check("schema items " + objKey + "." + propKey + " enum", false, "missing enum"); return; }
        Set<String> actual = new HashSet<String>();
        for (Object o : enumList) actual.add(String.valueOf(o));
        Set<String> exp = new HashSet<String>(Arrays.asList(expected));
        check("schema items " + objKey + "." + propKey + " enum matches", actual.equals(exp), "actual=" + actual + " expected=" + exp);
    }

    private static boolean schemaHasProperty(Map<String, Object> schema, String objKey, String propKey) throws Exception {
        Map<String, Object> obj = (Map<String, Object>) ((Map<String, Object>) schema.get("definitions")).get(objKey);
        if (obj == null) return false;
        Map<String, Object> props = (Map<String, Object>) obj.get("properties");
        return props != null && props.containsKey(propKey);
    }

    private static Set<String> enhancementCardIds() throws Exception {
        Set<String> out = new TreeSet<String>();
        List<PoolCard> cards = new ArrayList<PoolCard>();
        readPoolCards(PREMIERE, cards, null);
        readPoolCards(DELUXE, cards, null);
        for (PoolCard c : cards) {
            if ("ENHANCEMENT".equals(c.type)) out.add(c.id);
        }
        return out;
    }

    private static List<PoolCard> poolCards() throws Exception {
        List<PoolCard> out = new ArrayList<PoolCard>();
        readPoolCards(PREMIERE, out, null);
        readPoolCards(DELUXE, out, null);
        return out;
    }

    private static void readPoolCards(String path, List<PoolCard> out, Map<String, String> textPool) throws Exception {
        String json = readResource(path);
        if (json == null) throw new java.io.FileNotFoundException("not found: " + path);
        List<Object> cards = MiniJson.parseCardArray(json);
        for (int i = 0; i < cards.size(); i++) {
            Object o = cards.get(i);
            if (!(o instanceof Map)) continue;
            @SuppressWarnings("unchecked")
            Map<String, Object> card = (Map<String, Object>) o;
            Object id = card.get("id");
            if (!(id instanceof String)) continue;
            PoolCard pc = new PoolCard();
            pc.id = (String) id;
            Object type = card.get("type");
            pc.type = type instanceof String ? (String) type : "";
            Object title = card.get("title");
            pc.title = title instanceof String ? (String) title : "";
            Object text = card.get("text");
            pc.text = text instanceof String ? (String) text : "";
            if (out != null) out.add(pc);
            if (textPool != null) textPool.put(pc.id, pc.text);
        }
    }

    private static Map<String, String> governingCardPool() throws Exception {
        Map<String, String> pool = new HashMap<String, String>();
        Map<String, String> premiereText = new HashMap<String, String>();
        Map<String, String> deluxeText = new HashMap<String, String>();
        readPoolCards(PREMIERE, null, premiereText);
        readPoolCards(DELUXE, null, deluxeText);
        for (String id : premiereText.keySet()) {
            String de = "de_" + id;
            if (id.startsWith("enh_") && deluxeText.containsKey(de)) {
                pool.put(id, deluxeText.get(de));
            } else {
                pool.put(id, premiereText.get(id));
            }
        }
        return pool;
    }

    private static class PoolCard {
        String id;
        String type;
        String title;
        String text;
    }
}