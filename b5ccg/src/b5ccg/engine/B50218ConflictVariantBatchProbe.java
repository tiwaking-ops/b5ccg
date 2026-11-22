package b5ccg.engine;

import b5ccg.engine.effect.EffectDocument;
import b5ccg.engine.effect.EffectEntry;
import b5ccg.engine.effect.EffectLoader;
import b5ccg.engine.effect.EffectRegistry;
import b5ccg.model.CharacterCard;
import b5ccg.model.Conflict;
import b5ccg.model.ConflictCard;
import b5ccg.model.GameState;
import b5ccg.model.Player;
import b5ccg.model.enums.CardSet;
import b5ccg.model.enums.ConflictType;
import b5ccg.model.enums.Loyalty;
import b5ccg.model.enums.Race;
import b5ccg.model.enums.Rarity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * B5-0218 Starter implementation batch CONFLICT_VARIANT: 13 behavior-bearing
 * cards uncovered (Appendix B, proposal-starter-deck-card-transcription-and-implementation-v1).
 * Classes CONFLICT_VARIANT.
 *
 * Validates that the v0 effect data includes entries for these 13 CONFLICT_VARIANT
 * cards, each with a declarative operation per printed text and provenance
 * citing rule IDs.
 *
 * Cards in this batch:
 * - conf_affirmation_of_power: influence gain/loss based on success/failure margin
 * - conf_border_raid: fleet participation, target loses 1 influence, tension +1
 * - conf_euphrates_treaty: unique, tension drop, diplomacy bonus, strength-based influence
 * - conf_gunboat_diplomacy: players of target race lose 1 influence
 * - conf_kidnapping: damage equal to win margin, doom mark on failure
 * - conf_limited_strike: tension requirement, B5 loses 1 influence, target loses 2 if uncontested
 * - conf_sabotage: fleet takes damage equal to success margin
 * - conf_sleeper_personality: initiates Intrigue + Psi conflict, character demotion/takeover
 * - conf_stop_hostilities: Babylon 5 vote, war ends, tension drop
 * - conf_supplement_security: becomes faction enhancement, damage reduction by 2
 * - conf_telepathic_scan: hand inspection based on Psi, discard one card
 * - conf_test_their_mettle: double Diplomacy, +1 influence, -1 influence if win by 5+
 * - conf_trade_pact: Free Trade state, double Diplomacy, +1 influence rating
 *
 * Depends on B5-0178 (v0 effect system skeleton + HeadlessEffectSchemaProbe).
 * Depends on B5-0209 (conf transcription batch, DONE - scan-data exists for all conf cards).
 */
public class B50218ConflictVariantBatchProbe {

    private static final String V0_RESOURCE = "/effects/effects-v0.json";
    private static final String[] BATCH_CARD_IDS = {
        "conf_affirmation_of_power",
        "conf_border_raid",
        "conf_euphrates_treaty",
        "conf_gunboat_diplomacy",
        "conf_kidnapping",
        "conf_limited_strike",
        "conf_sabotage",
        "conf_sleeper_personality",
        "conf_stop_hostilities",
        "conf_supplement_security",
        "conf_telepathic_scan",
        "conf_test_their_mettle",
        "conf_trade_pact"
    };

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        try {
            run();
        } catch (Throwable t) {
            System.out.println("B50218ConflictVariantBatchProbe: ERROR " + t);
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

        Set<String> v0CardIds = new HashSet<String>();
        for (EffectEntry entry : v0.getEntries()) {
            v0CardIds.add(entry.getCardId());
        }

        System.out.println("=== B5-0218 Starter implementation batch CONFLICT_VARIANT ===");
        System.out.println("v0 document has " + v0CardIds.size() + " distinct card IDs");

        // Check each card in the batch has at least one entry in v0
        for (String cardId : BATCH_CARD_IDS) {
            check("v0 contains entry for " + cardId, v0CardIds.contains(cardId), "missing from v0");
        }

        // Check entries have at least one operation
        for (String cardId : BATCH_CARD_IDS) {
            int entryCount = 0;
            int totalOps = 0;
            for (EffectEntry entry : v0.getEntries()) {
                if (cardId.equals(entry.getCardId())) {
                    entryCount++;
                    totalOps += entry.getOperations().size();
                }
            }
            check(cardId + " has at least one effect entry", entryCount > 0, "entries: " + entryCount);
            check(cardId + " has at least one operation", totalOps > 0, "operations: " + totalOps);
        }

        // Verify provenance
        int missingProvenance = 0;
        for (EffectEntry entry : v0.getEntries()) {
            for (String cardId : BATCH_CARD_IDS) {
                if (cardId.equals(entry.getCardId())) {
                    if (entry.getProvenance() == null || entry.getProvenance().getRuleIds().isEmpty()) {
                        missingProvenance++;
                    }
                }
            }
        }
        check("all batch entries have provenance with rule IDs", missingProvenance == 0,
                missingProvenance + " missing");

        // ── B5-0251 behaviour lane ────────────────────────────────────────────
        // The data lane above (v0 entries) does not move the engine registry.
        // B5-0251 wires the batch into CardEffects: each id behaviour-referenced,
        // each title covered in the census, each id carrying its printed clauses,
        // and the uncontested clause live-enforced in resolution. These checks
        // fail without the B5-0251 change (red) and pass with it (green).

        Set<String> refs = CardEffects.behaviourReferences();
        for (String cardId : BATCH_CARD_IDS) {
            check("behaviour registry names " + cardId, refs.contains(cardId),
                    "absent from CardEffects.behaviourReferences()");
        }

        Map<String, String> titleById = new HashMap<String, String>();
        titleById.put("conf_affirmation_of_power", "Affirmation of Power");
        titleById.put("conf_border_raid", "Border Raid");
        titleById.put("conf_euphrates_treaty", "Euphrates Treaty");
        titleById.put("conf_gunboat_diplomacy", "Gunboat Diplomacy");
        titleById.put("conf_kidnapping", "Kidnapping");
        titleById.put("conf_limited_strike", "Limited Strike");
        titleById.put("conf_sabotage", "Sabotage");
        titleById.put("conf_sleeper_personality", "Sleeper Personality");
        titleById.put("conf_stop_hostilities", "Stop Hostilities");
        titleById.put("conf_supplement_security", "Supplement Security");
        titleById.put("conf_telepathic_scan", "Telepathic Scan");
        titleById.put("conf_test_their_mettle", "Test Their Mettle");
        titleById.put("conf_trade_pact", "Trade Pact");

        Set<String> coveredTitles = readCensusCoveredTitles();
        check("the census was read (" + coveredTitles.size() + " covered titles)",
                !coveredTitles.isEmpty(), "census unreadable");
        for (String cardId : BATCH_CARD_IDS) {
            String title = titleById.get(cardId);
            check("census marks " + title + " covered", coveredTitles.contains(title),
                    "covered=false in effect-census.json");
        }

        for (String cardId : BATCH_CARD_IDS) {
            check("printed clauses registered for " + cardId,
                    !CardEffects.clausesFor(cardId).isEmpty(),
                    "no clause registered in CardEffects.BEHAVIOUR_CLAUSES");
        }

        // The live-enforced subset: the uncontested clause. Magnitudes are
        // per printed text; the resolution scenarios below prove consumption.
        Integer borderRaid = CardEffects.uncontestedTargetInfluenceLoss("conf_border_raid");
        check("Border Raid uncontested clause = 1", borderRaid != null && borderRaid.intValue() == 1,
                "got " + borderRaid);
        Integer limitedStrike = CardEffects.uncontestedTargetInfluenceLoss("conf_limited_strike");
        check("Limited Strike uncontested clause = 2",
                limitedStrike != null && limitedStrike.intValue() == 2, "got " + limitedStrike);
        // Deluxe twins route through the canonical key to the same entry.
        Integer borderRaidDe = CardEffects.uncontestedTargetInfluenceLoss("de_conf_border_raid");
        check("Deluxe Border Raid twin routes to the same clause",
                borderRaidDe != null && borderRaidDe.intValue() == 1, "got " + borderRaidDe);

        resolveUncontestedScenario("conf_border_raid", 1);
        resolveUncontestedScenario("conf_limited_strike", 2);
    }

    /**
     * B5-0251 red-then-green consumption evidence: an uncontested resolution
     * of the named conflict must cost the target N influence (printed "If
     * this conflict is uncontested, the target loses N influence"). The
     * standard loser path never fires here - with no opposers the target is
     * not a participant and primaryLoser is null - so the clause needs its
     * own consumption point in RulesEngine.resolveConflict. Without that
     * consumption (or the registry entry) this scenario fails red.
     */
    private static void resolveUncontestedScenario(String cardId, int expectedLoss) {
        Player init = new Player("Init-" + cardId, Race.HUMAN, false);
        Player target = new Player("Target-" + cardId, Race.NARN, false);
        List<Player> players = new ArrayList<Player>();
        players.add(init);
        players.add(target);
        GameState g = new GameState(players);

        amb("iamb-" + cardId, "Init Amb", Race.HUMAN, 4, init);
        amb("tamb-" + cardId, "Target Amb", Race.NARN, 4, target);
        init.gainInfluence(5);
        target.gainInfluence(5);

        ConflictCard cc = new ConflictCard(cardId, "Probe " + cardId, "CONFLICT_MILITARY",
                Rarity.COMMON, Loyalty.fromRace(Race.HUMAN), CardSet.PREMIERE,
                "x", "", ConflictType.MILITARY, 0);
        Conflict c = new Conflict(cc, init, target);
        c.commitCard(init, init.getAmbassador(), true);
        c.addParticipant(init, true);
        g.setActiveConflict(c);

        // Snapshot AFTER setup and BEFORE resolution: the card reward is 0,
        // so the only influence movement must be the uncontested clause.
        int targetBefore = target.getInfluence();
        int initBefore = init.getInfluence();

        Player winner = new RulesEngine().resolveConflict(c, g);
        check(cardId + ": uncontested resolution crowns the initiator", winner == init,
                "winner: " + winner);
        check(cardId + ": target lost " + expectedLoss + " influence (uncontested clause)",
                target.getInfluence() == targetBefore - expectedLoss,
                "target influence: " + target.getInfluence() + ", expected "
                        + (targetBefore - expectedLoss));
        check(cardId + ": initiator influence untouched by the clause",
                init.getInfluence() == initBefore,
                "initiator influence: " + init.getInfluence());
    }

    private static CharacterCard amb(String id, String title, Race faction,
            int leadership, Player owner) {
        CharacterCard c = new CharacterCard(id, title, "CHARACTER_" + faction.name(),
                Rarity.COMMON, Loyalty.fromRace(faction), CardSet.PREMIERE,
                "x", "", 1, 1, 0, leadership, false);
        c.setRotated(true);
        owner.getInnerCircle().add(c);
        owner.setAmbassador(c);
        return c;
    }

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
            java.net.URL url = B50218ConflictVariantBatchProbe.class.getResource(path);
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
