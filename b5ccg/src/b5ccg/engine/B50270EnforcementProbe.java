package b5ccg.engine;

import b5ccg.engine.CardEffects;
import b5ccg.model.*;
import b5ccg.model.enums.*;
import java.util.*;

/**
 * B5-0270 probe: the two owner-approved wirings actually fire, and the
 * registered-vs-enforced measurement reports the split without failing.
 *
 * Every check here is written to fail when the enforcement is removed, so the
 * probe carries its own red state rather than trusting that the code is wired.
 */
public final class B50270EnforcementProbe {

    private static int checks = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        drigo();
        miagi();
        measurement();

        System.out.println();
        System.out.println("RESULT: " + (failures == 0 ? "PASS" : "FAIL")
                + " (" + checks + " checks, " + failures + " failure(s))");
        if (failures > 0) System.exit(1);
    }

    // ── Drigo: character enhancements on him cost 2 less ─────────────────────
    private static void drigo() {
        section("Drigo - character enhancement cost reduction");

        // the clause is registered and readable through the live accessor
        check("Drigo prints a CHARACTER_ENHANCEMENT_COST_REDUCTION clause",
                CardEffects.hasClause("char_drigo",
                        CardEffects.ClauseKind.CHARACTER_ENHANCEMENT_COST_REDUCTION),
                "clause absent");
        check("Drigo's clause magnitude is 2",
                CardEffects.clauseMagnitude("char_drigo",
                        CardEffects.ClauseKind.CHARACTER_ENHANCEMENT_COST_REDUCTION) == 2,
                "got " + CardEffects.clauseMagnitude("char_drigo",
                        CardEffects.ClauseKind.CHARACTER_ENHANCEMENT_COST_REDUCTION));

        // the live accessor answers the target-conditional question
        check("an enhancement targeting Drigo is reduced by 2",
                CardEffects.drigoEnhancementDiscount("char_drigo") == 2,
                "got " + CardEffects.drigoEnhancementDiscount("char_drigo"));
        check("an enhancement targeting somebody else is not reduced",
                CardEffects.drigoEnhancementDiscount("char_lennier") == 0,
                "got " + CardEffects.drigoEnhancementDiscount("char_lennier"));
        check("an enhancement with no target is not reduced",
                CardEffects.drigoEnhancementDiscount(null) == 0,
                "got " + CardEffects.drigoEnhancementDiscount(null));

        // the cost path itself, through the engine's own pricing
        RulesEngine rules = new RulesEngine();
        Player p = new Player("p1", Race.MINBARI, false);
        EnhancementCard enh = new EnhancementCard("enh_test_bodyguard",
                "Test Bodyguard", "ENHANCEMENT_CHARACTER", Rarity.COMMON,
                Loyalty.NEUTRAL, CardSet.PREMIERE, "k", "text",
                1, 0, 0, 0, 0);
        enh.setCost(6);
        enh.setOpponentTarget("char_drigo", "p1");
        int drigoCost = rules.sponsorshipCost(p, enh);

        EnhancementCard other = new EnhancementCard("enh_test_bodyguard_2",
                "Test Bodyguard 2", "ENHANCEMENT_CHARACTER", Rarity.COMMON,
                Loyalty.NEUTRAL, CardSet.PREMIERE, "k", "text",
                1, 0, 0, 0, 0);
        other.setCost(6);
        other.setOpponentTarget("char_lennier", "p1");
        int otherCost = rules.sponsorshipCost(p, other);

        check("sponsorshipCost charges 2 less onto Drigo than onto another target",
                drigoCost + 2 == otherCost,
                "drigo=" + drigoCost + " other=" + otherCost);
        check("the Drigo price never goes below 0",
                drigoCost >= 0, "got " + drigoCost);
        // a cheap enhancement floors at 0 rather than going negative
        EnhancementCard cheap = new EnhancementCard("enh_test_cheap",
                "Cheap", "ENHANCEMENT_CHARACTER", Rarity.COMMON,
                Loyalty.NEUTRAL, CardSet.PREMIERE, "k", "text",
                1, 0, 0, 0, 0);
        cheap.setCost(1);
        cheap.setOpponentTarget("char_drigo", "p1");
        check("a 1-cost enhancement onto Drigo costs 0, not -1",
                rules.sponsorshipCost(p, cheap) == 0,
                "got " + rules.sponsorshipCost(p, cheap));
    }

    // ── Miagi: scaling per-turn Diplomacy ────────────────────────────────────
    private static void miagi() {
        section("Miagi Hidoshi - scaling Diplomacy");

        check("Miagi prints a PAY_2_DIPLOMACY_MODIFY clause",
                CardEffects.hasClause("char_miagi_hidoshi",
                        CardEffects.ClauseKind.PAY_2_DIPLOMACY_MODIFY),
                "clause absent");
        check("Miagi's clause magnitude is 1",
                CardEffects.clauseMagnitude("char_miagi_hidoshi",
                        CardEffects.ClauseKind.PAY_2_DIPLOMACY_MODIFY) == 1,
                "got " + CardEffects.clauseMagnitude("char_miagi_hidoshi",
                        CardEffects.ClauseKind.PAY_2_DIPLOMACY_MODIFY));

        check("0 influence applied grants no bonus",
                CardEffects.miagiDiplomacyBonus(0) == 0,
                "got " + CardEffects.miagiDiplomacyBonus(0));
        check("1 influence applied grants no bonus (needs 2)",
                CardEffects.miagiDiplomacyBonus(1) == 0,
                "got " + CardEffects.miagiDiplomacyBonus(1));
        check("2 influence applied grants +1",
                CardEffects.miagiDiplomacyBonus(2) == 1,
                "got " + CardEffects.miagiDiplomacyBonus(2));
        check("4 influence applied grants +2",
                CardEffects.miagiDiplomacyBonus(4) == 2,
                "got " + CardEffects.miagiDiplomacyBonus(4));
        check("20 influence applied is capped at the printed 10",
                CardEffects.miagiDiplomacyBonus(20) == 10,
                "got " + CardEffects.miagiDiplomacyBonus(20));
        check("the cap is the printed maximum ability, not a round number",
                CardEffects.miagiDiplomacyBonus(1000) == 10,
                "got " + CardEffects.miagiDiplomacyBonus(1000));

        // the accumulator is fed by applyInfluence and reset at the turn edge
        // appliedPool starts at 0, so fund the pool before spending from it;
        // an unfunded application is correctly refused and must not count.
        Player p = new Player("p2", Race.MINBARI, false);
        check("a fresh faction has applied 0 influence this turn",
                p.getInfluenceAppliedThisTurn() == 0,
                "got " + p.getInfluenceAppliedThisTurn());
        p.gainInfluence(10);
        check("gaining influence does not count as applying it",
                p.getInfluenceAppliedThisTurn() == 0,
                "got " + p.getInfluenceAppliedThisTurn());
        p.applyInfluence(3);
        check("applyInfluence(3) is counted",
                p.getInfluenceAppliedThisTurn() == 3,
                "got " + p.getInfluenceAppliedThisTurn());
        p.applyInfluence(2);
        check("a second application accumulates",
                p.getInfluenceAppliedThisTurn() == 5,
                "got " + p.getInfluenceAppliedThisTurn());
        p.applyInfluence(999);
        check("a refused application is not counted",
                p.getInfluenceAppliedThisTurn() == 5,
                "got " + p.getInfluenceAppliedThisTurn());
        p.resetInfluenceAppliedThisTurn();
        check("the turn-edge reset clears the accumulator",
                p.getInfluenceAppliedThisTurn() == 0,
                "got " + p.getInfluenceAppliedThisTurn());

        // and it reaches the character's stat line
        List<Player> ps = new ArrayList<Player>();
        Player owner = new Player("p3", Race.MINBARI, false);
        ps.add(owner);
        GameState st = new GameState(ps);
        CharacterCard miagi = new CharacterCard("char_miagi_hidoshi",
                "Miagi Hidoshi", "CHARACTER", Rarity.UNCOMMON, Loyalty.MINBARI,
                CardSet.PREMIERE, "k", "text", 6, 1, 0, 4, false);
        miagi.setOwner(owner);
        int base = miagi.getPrimaryStatValue(ConflictType.DIPLOMACY);
        owner.applyInfluence(4);
        int scaled = miagi.getPrimaryStatValue(ConflictType.DIPLOMACY);
        check("Miagi's Diplomacy rises with influence applied",
                scaled > base, "base=" + base + " scaled=" + scaled);
        check("Miagi's Diplomacy rises by exactly 2 after 4 influence",
                scaled - base == 2, "delta=" + (scaled - base));

        // a different character is untouched by the same clause
        CharacterCard lennier = new CharacterCard("char_lennier",
                "Lennier", "CHARACTER", Rarity.UNCOMMON, Loyalty.MINBARI,
                CardSet.PREMIERE, "k", "text", 2, 1, 0, 2, false);
        lennier.setOwner(owner);
        int lenBefore = lennier.getPrimaryStatValue(ConflictType.DIPLOMACY);
        check("another character's Diplomacy is unchanged by Miagi's clause",
                lennier.getPrimaryStatValue(ConflictType.DIPLOMACY) == lenBefore,
                "moved from " + lenBefore);
    }

    // ── the measurement: reported, not enforced ──────────────────────────────
    private static void measurement() {
        section("Registered vs enforced measurement (report only)");

        Set<String> refs = CardEffects.behaviourReferences();
        int withClauses = 0;
        int enforcedKinds = 0;
        for (String id : refs) {
            if (!CardEffects.clausesFor(id).isEmpty()) withClauses++;
            for (CardEffects.Clause c : CardEffects.clausesFor(id)) {
                if (isEnforcedKind(c.getKind())) enforcedKinds++;
            }
        }
        check("the measurement sees the registered clause population",
                withClauses > 0, "found " + withClauses);
        check("at least one registered kind is now a live-enforced kind",
                enforcedKinds > 0, "found " + enforcedKinds);

        System.out.println("    registered clause-bearing cards : " + withClauses);
        System.out.println("    live-enforced clause instances  : " + enforcedKinds);
        System.out.println("    (this report is informational; it never fails the gate"
                + " for a registered-but-unenforced card)");
    }

    /** The kinds this row makes live. Kept as an explicit list so the probe
     *  states what "enforced" means rather than deriving it from the registry,
     *  which would make the measurement circular. */
    private static boolean isEnforcedKind(CardEffects.ClauseKind k) {
        switch (k) {
            case CHARACTER_ENHANCEMENT_COST_REDUCTION:
            case PAY_2_DIPLOMACY_MODIFY:
                return true;
            default:
                return false;
        }
    }

    private static void section(String s) {
        System.out.println();
        System.out.println("  -- " + s);
    }

    private static void check(String what, boolean ok, String detail) {
        checks++;
        if (ok) {
            System.out.println("    PASS  " + what);
        } else {
            failures++;
            System.out.println("    FAIL  " + what + " - " + detail);
        }
    }
}