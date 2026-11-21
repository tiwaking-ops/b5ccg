package b5ccg.model.enums;
import b5ccg.model.enums.Race;

/**
 * B5-0010 (WP-19/A7.0, owner D1 single-human): card loyalty.
 *
 * Split out of the old {@code Loyalty} enum alongside {@link Race}.
 * {@code Loyalty} carries the card-data meaning: the race a card is loyal
 * to, {@code NEUTRAL} for printed Neutral cards, or {@code ANY} for cards
 * with no marked loyalty (531 of the 829 loaded records). It is the type
 * of every card's loyalty ({@code Card} upward) and of the hand/editor
 * loyalty filters, which range over exactly these values.
 *
 * <p>Declaration order is byte-identical to the old {@code Loyalty}
 * order, so every ordinal-indexed structure (hand loyalty filters)
 * keeps working unchanged.
 *
 * <p>Zero-behaviour-change bridges to {@link Race}:
 * {@link #fromRace} (null-safe), {@link #toRace} (NEUTRAL/ANY map to
 * null), and {@link #isPlayableBy}, whose truth table matches the old
 * {@code Loyalty.isPlayableBy} for every loyalty, including a null
 * player race.
 *
 * <p>Java 6 only, stdlib only.
 */
public enum Loyalty {
    HUMAN, MINBARI, CENTAURI, NARN, NEUTRAL, NON_ALIGNED, VORLON, ANY;

    /**
     * The loyalty of a card loyal to the given race, or null when the
     * race is null. Loyalty constants share the race names, so this is
     * an exact mapping, never a guess: NEUTRAL and ANY are never equal
     * to any race's loyalty.
     */
    public static Loyalty fromRace(Race race) {
        if (race == null) return null;
        return Loyalty.valueOf(race.name());
    }

    /**
     * This loyalty as a race, or null for NEUTRAL and ANY, which address
     * no race. Null-safe on the caller side: compare with
     * {@code == Loyalty.fromRace(race)} rather than dereferencing this.
     */
    public Race toRace() {
        if (this == NEUTRAL || this == ANY) return null;
        return Race.valueOf(name());
    }

    /**
     * Legality test only: returns true if a card of this loyalty may be
     * sponsored by a player of the given race. ANY and NEUTRAL are
     * playable by any race (including a null one); a race loyalty is
     * playable only by that same race. NON_ALIGNED cards are loyal to
     * the League race and are NOT universally playable.
     *
     * <p>A different-race character is legal but costs double influence
     * to sponsor under RB:IV/character-cards :663 and :484
     * ({@code b5ccg.engine.RulesEngine#baseRecruitCost} doubles via
     * {@code RulesEngine#isDoubleCostRequired}); the cost-side helper
     * is {@link b5ccg.engine.CostRules#withDoubleCost}. NEUTRAL and ANY
     * are exempt from the double-cost rule.
     *
     * <p>Truth table identical to the old
     * {@code Loyalty.isPlayableBy}.
     */
    public boolean isPlayableBy(Race playerRace) {
        if (this == ANY || this == NEUTRAL) return true;
        return playerRace != null && this == fromRace(playerRace);
    }
}
