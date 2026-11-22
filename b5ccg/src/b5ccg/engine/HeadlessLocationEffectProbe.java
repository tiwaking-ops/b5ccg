package b5ccg.engine;

import b5ccg.engine.effect.EffectDocument;
import b5ccg.engine.effect.EffectEntry;
import b5ccg.engine.effect.EffectKind;
import b5ccg.engine.effect.EffectLoader;
import b5ccg.engine.effect.EffectRegistry;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/**
 * Batch probe for B5-0195: Location cards (13 cards, 7 starters).
 *
 * Validates the Location card effect data in effects-v0.json and the
 * CardEffects military-restriction registry against the printed text of record
 * (.agent/CARD-TEXT/loc_*.md transcripts).
 *
 * Usage:  java -cp b5ccg/out b5ccg.engine.HeadlessLocationEffectProbe
 * Exit: 0 all-pass, 1 failure, 2 harness error.
 */
public class HeadlessLocationEffectProbe {

    private static int checks = 0;
    private static int failures = 0;

    // All 13 Location card IDs from premiere.json (B5-0195 scope)
    private static final String[] LOCATION_IDS = {
        "loc_centauri_prime", "loc_earth", "loc_immolan_v", "loc_mars_colony",
        "loc_minbari_protectorate", "loc_minbar", "loc_narn_homeworld",
        "loc_proxima_iii", "loc_quadrant_14", "loc_quadrant_37",
        "loc_ragesh_iii", "loc_sleeping_zhadum", "loc_transfer_point_io"
    };

    // Homeworld cards: share the "Whenever you gain influence from a conflict,
    // rotate this location to gain +1 additional influence." ability.
    private static final String[] HOMEWORLD_IDS = {
        "loc_centauri_prime", "loc_earth", "loc_minbar", "loc_narn_homeworld"
    };

    public static void main(String[] args) {
        try {
            run();
        } catch (Throwable t) {
            System.out.println("HeadlessLocationEffectProbe: ERROR " + t);
            System.out.println("RESULT: FAIL (exception)");
            System.exit(2);
            return;
        }
        System.out.println("RESULT: " + (failures == 0 ? "PASS" : "FAIL")
                + " (" + checks + " checks, " + failures + " failures)");
        System.exit(failures == 0 ? 0 : 1);
    }

    private static void check(String name, boolean ok, String detail) {
        checks++;
        if (ok) {
            System.out.println("  [PASS] " + name + (detail.isEmpty() ? "" : " (" + detail + ")"));
        } else {
            failures++;
            System.out.println("  [FAIL] " + name + (detail.isEmpty() ? "" : " (" + detail + ")"));
        }
    }

    private static void check(String name, boolean ok) {
        check(name, ok, "");
    }

    private static void run() throws Exception {
        EffectRegistry registry = EffectRegistry.defaultRegistry();

        System.out.println("=== B5-0195 LOCATION EFFECT PROBE ===");

        // ── 1. CardEffects military-restriction registry ────────────────────

        System.out.println("--- CardEffects military restriction registry ---");

        for (String id : LOCATION_IDS) {
            check("isLocationMilitaryRestricted(" + id + ")",
                    CardEffects.isLocationMilitaryRestricted(id));
        }
        check("locationMilitaryRestriction returns non-null text for all locations",
                locationRestrictionsNonNull());
        check("isLocationMilitaryRestricted returns false for non-location id",
                !CardEffects.isLocationMilitaryRestricted("enh_vorlon_enhancement"));
        check("isLocationMilitaryRestricted returns false for null",
                !CardEffects.isLocationMilitaryRestricted(null));
        check("locationMilitaryRestriction returns null for non-location id",
                CardEffects.locationMilitaryRestriction("event_affirm_alliance") == null);

        // ── 2. effects-v0.json loads with Location entries ──────────────────

        System.out.println("--- effects-v0.json Location entries ---");

        EffectDocument doc = EffectLoader.loadFromResource("/effects/effects-v0.json", registry);
        check("effects-v0.json loads without error", doc != null);

        Map<String, Integer> entryCount = new HashMap<String, Integer>();
        for (EffectEntry entry : doc.getEntries()) {
            entryCount.put(entry.getCardId(),
                    entryCount.getOrDefault(entry.getCardId(), 0) + 1);
        }

        for (String id : LOCATION_IDS) {
            int count = entryCount.getOrDefault(id, 0);
            check("Location card " + id + " has at least one effect entry", count >= 1,
                    "got " + count);
        }

        int totalLocEntries = 0;
        for (String id : LOCATION_IDS) {
            totalLocEntries += entryCount.getOrDefault(id, 0);
        }
        check("at least 13 Location entries (one RESTRICT per card)", totalLocEntries >= 13,
                "got " + totalLocEntries);

        // ── 3. Homeworld cards have rotate + influence gain entries ─────────

        System.out.println("--- Homeworld rotate-for-influence entries ---");

        for (String id : HOMEWORLD_IDS) {
            check("homeworld " + id + " has ROTATE_TARGET operation",
                    hasPrimitive(id, "ROTATE_TARGET", doc));
            check("homeworld " + id + " has INFLUENCE_GAIN operation",
                    hasPrimitive(id, "INFLUENCE_GAIN", doc));
        }

        // ── 4. Immolan V: rotate + STAT_MODIFY INTRIGUE ─────────────────────

        System.out.println("--- Immolan V entries ---");

        check("Immolan V has ROTATE_TARGET operation",
                hasPrimitive("loc_immolan_v", "ROTATE_TARGET", doc));
        check("Immolan V has STAT_MODIFY INTRIGUE operation",
                hasStatModify("loc_immolan_v", "INTRIGUE", 3, doc));

        // ── 5. Mars Colony: rotate + STAT_MODIFY DIPLOMACY ──────────────────

        System.out.println("--- Mars Colony entries ---");

        check("Mars Colony has ROTATE_TARGET operation",
                hasPrimitive("loc_mars_colony", "ROTATE_TARGET", doc));
        check("Mars Colony has STAT_MODIFY DIPLOMACY operation",
                hasStatModify("loc_mars_colony", "DIPLOMACY", 2, doc));

        // ── 6. Proxima III: COST_MODIFIER SPONSOR -2 ────────────────────────

        System.out.println("--- Proxima III entries ---");

        check("Proxima III has COST_MODIFIER SPONSOR -2 operation",
                hasCostModifier("loc_proxima_iii", "SPONSOR", -2, doc));

        // ── 7. Sleeping Z'ha'dum: MARK_GRANT DOOM + rotate + INFLUENCE_GAIN ─

        System.out.println("--- Sleeping Z'ha'dum entries ---");

        check("Sleeping Z'ha'dum has MARK_GRANT DOOM operation",
                hasMarkGrant("loc_sleeping_zhadum", "DOOM", doc));
        check("Sleeping Z'ha'dum has ROTATE_TARGET + INFLUENCE_GAIN entry",
                hasRotatePlusInfluneceGain("loc_sleeping_zhadum", doc));

        // ── 8. RESTRICT entries for all cards ───────────────────────────────

        System.out.println("--- RESTRICT entries for all Location cards ---");

        for (String id : LOCATION_IDS) {
            check(id + " has RESTRICT military restriction entry",
                    hasRestrict(id, doc));
        }

        System.out.println("  checks=" + checks + " failures=" + failures);
    }

    /** Every Location card's locationMilitaryRestriction returns non-null text. */
    private static boolean locationRestrictionsNonNull() {
        for (String id : LOCATION_IDS) {
            if (CardEffects.locationMilitaryRestriction(id) == null) return false;
        }
        return true;
    }

    /** Does the document have an entry for cardId with an operation named primitive? */
    private static boolean hasPrimitive(String cardId, String primitive, EffectDocument doc) {
        for (EffectEntry entry : doc.getEntries()) {
            if (!cardId.equals(entry.getCardId())) continue;
            for (b5ccg.engine.effect.EffectOperation op : entry.getOperations()) {
                if (primitive.equals(op.getPrimitive())) return true;
            }
        }
        return false;
    }

    /** Parse an operation param that MiniJson may return as String or Number. */
    private static int asInt(Object v) {
        if (v == null) return 0;
        if (v instanceof Number) return ((Number) v).intValue();
        return Integer.parseInt(String.valueOf(v));
    }

    /** Does the document have a STAT_MODIFY operation for cardId with the given stat and amount? */
    private static boolean hasStatModify(String cardId, String stat, int amount, EffectDocument doc) {
        for (EffectEntry entry : doc.getEntries()) {
            if (!cardId.equals(entry.getCardId())) continue;
            for (b5ccg.engine.effect.EffectOperation op : entry.getOperations()) {
                if (!"STAT_MODIFY".equals(op.getPrimitive())) continue;
                Object s = op.get("stat");
                if (stat.equals(s) && amount == asInt(op.get("amount"))) return true;
            }
        }
        return false;
    }

    /** Does the document have a COST_MODIFIER operation for cardId with the given cost and amount? */
    private static boolean hasCostModifier(String cardId, String cost, int amount, EffectDocument doc) {
        for (EffectEntry entry : doc.getEntries()) {
            if (!cardId.equals(entry.getCardId())) continue;
            for (b5ccg.engine.effect.EffectOperation op : entry.getOperations()) {
                if (!"COST_MODIFIER".equals(op.getPrimitive())) continue;
                Object c = op.get("cost");
                if (cost.equals(c) && amount == asInt(op.get("amount"))) return true;
            }
        }
        return false;
    }

    /** Does the document have a MARK_GRANT operation for cardId with the given mark? */
    private static boolean hasMarkGrant(String cardId, String mark, EffectDocument doc) {
        for (EffectEntry entry : doc.getEntries()) {
            if (!cardId.equals(entry.getCardId())) continue;
            for (b5ccg.engine.effect.EffectOperation op : entry.getOperations()) {
                if (!"MARK_GRANT".equals(op.getPrimitive())) continue;
                Object m = op.get("mark");
                if (mark.equals(m)) return true;
            }
        }
        return false;
    }

    /** Does the document have a TRIGGERED entry for cardId with both ROTATE_TARGET and INFLUENCE_GAIN? */
    private static boolean hasRotatePlusInfluneceGain(String cardId, EffectDocument doc) {
        for (EffectEntry entry : doc.getEntries()) {
            if (!cardId.equals(entry.getCardId())) continue;
            if (entry.getKind() != EffectKind.TRIGGERED) continue;
            boolean hasRotate = false;
            boolean hasInfl = false;
            for (b5ccg.engine.effect.EffectOperation op : entry.getOperations()) {
                if ("ROTATE_TARGET".equals(op.getPrimitive())) hasRotate = true;
                if ("INFLUENCE_GAIN".equals(op.getPrimitive())) hasInfl = true;
            }
            if (hasRotate && hasInfl) return true;
        }
        return false;
    }

    /** Does the document have a RESTRICT operation for cardId? */
    private static boolean hasRestrict(String cardId, EffectDocument doc) {
        for (EffectEntry entry : doc.getEntries()) {
            if (!cardId.equals(entry.getCardId())) continue;
            for (b5ccg.engine.effect.EffectOperation op : entry.getOperations()) {
                if ("RESTRICT".equals(op.getPrimitive())) return true;
            }
        }
        return false;
    }
}
