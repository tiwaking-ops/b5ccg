package b5ccg.engine.effect.primitives;

import b5ccg.engine.effect.EffectKind;
import b5ccg.engine.effect.EffectLoadException;
import b5ccg.engine.effect.EffectOperation;
import b5ccg.engine.effect.EffectPrimitive;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * WP-10 / B5-0028 (A3) + B5-0149: the stat derived family.
 *
 * <p>Three primitives split from STAT to keep family size <= 3 (B5-0050):
 * {@code STAT_MODIFY_DERIVED}, {@code STAT_REDUCE}, {@code STAT_REDUCE_FIXED}.</p>
 */
public final class StatDerivedPrimitives {

    /** The family name, as the registry reports it. */
    public static final String FAMILY = "STAT_DERIVED";

    /** The stats a modification may name, plus {@code ALL}. */
    private static final String[] STATS = {
        "ALL", "DIPLOMACY", "INTRIGUE", "PSI", "LEADERSHIP", "MILITARY", "POWER"
    };

    /**
     * Sets a stat to a derived value from another stat, live with source exclusion.
     *
     * <p>Covert Allies: "His Intrigue equals half his Diplomacy (rounded up)."
     * Power Posturing: "His Diplomacy equals half his Intrigue (rounded up)."
     * The derived value is LIVE (recomputed when the source stat changes) and
     * excludes the named source card's contribution to avoid circular
     * definitions (Covert Allies excludes Power Posturing and vice versa).</p>
     *
     * <p>Parameters: {@code stat} (target stat from STATS), {@code from} (source
     * stat from STATS), {@code formula} (HALF_ROUND_UP), {@code excludeSources}
     * (array of cardIds whose contribution to the source stat is ignored).</p>
     */
    public static final EffectPrimitive STAT_MODIFY_DERIVED = new SimplePrimitive(
            "STAT_MODIFY_DERIVED", FAMILY,
            EffectKind.ONGOING, EffectKind.TRIGGERED) {
        @Override
        protected String body(EffectOperation op, String location) throws EffectLoadException {
            String stat = requiredEnum(op, "stat", location, STATS);
            String from = requiredEnum(op, "from", location, STATS);
            String formula = requiredEnum(op, "formula", location, new String[] { "HALF_ROUND_UP" });
            String excludeSources = optionalText(op, "excludeSources");
            if (excludeSources == null) excludeSources = "[]";
            return "stat=" + stat + ", from=" + from + ", formula=" + formula + ", excludeSources=" + excludeSources;
        }
    };

    /**
     * Reduces a stat by a computed amount, with a floor.
     *
     * <p>Shunned: "loses Diplomacy equal to half of Babylon 5's influence,
     * rounded up, to a minimum ability of 1." The amount is computed from a
     * source (BABYLON5_INFLUENCE_RATING) using a formula (HALF_ROUND_UP) with
     * a floor (minimum value after reduction).</p>
     *
     * <p>Parameters: {@code stat} (target stat from STATS), {@code from} (source
     * of the amount: BABYLON5_INFLUENCE_RATING or a stat name), {@code formula}
     * (HALF_ROUND_UP), {@code floor} (integer minimum after reduction).</p>
     */
    public static final EffectPrimitive STAT_REDUCE = new SimplePrimitive(
            "STAT_REDUCE", FAMILY,
            EffectKind.ONE_SHOT, EffectKind.TRIGGERED) {
        @Override
        protected String body(EffectOperation op, String location) throws EffectLoadException {
            String stat = requiredEnum(op, "stat", location, STATS);
            String from = requiredText(op, "from", location);
            String formula = requiredEnum(op, "formula", location, new String[] { "HALF_ROUND_UP" });
            String floor = requiredIntAsString(op, "floor", location);
            return "stat=" + stat + ", from=" + from + ", formula=" + formula + ", floor=" + floor;
        }
    };

    /**
     * Reduces a stat by a fixed amount, with a floor.
     *
     * <p>Minbari Telepath prints "Rotate Minbari Telepath to reduce a target
     * character's abilities by 2 for the rest of the turn (minimum 0)." The
     * power to apply a floor is part of the meaning of the primitive, not a
     * flag - once the stat reaches the floor it stays there for the rest of
     * the turn.</p>
     *
     * <p>Parameters: {@code stat} (a closed set from {@link #STATS}),
     * {@code amount} (the amount to subtract, an integer) and {@code floor}
     * (the minimum the stat may reach).</p>
     */
    public static final EffectPrimitive STAT_REDUCE_FIXED = new SimplePrimitive(
            "STAT_REDUCE_FIXED", FAMILY,
            EffectKind.ONE_SHOT, EffectKind.ONGOING, EffectKind.REPLACEMENT,
            EffectKind.TRIGGERED) {
        @Override
        protected String body(EffectOperation op, String location) throws EffectLoadException {
            String stat = requiredEnum(op, "stat", location, STATS);
            String amount = requiredIntAsString(op, "amount", location);
            String floor = requiredIntAsString(op, "floor", location);
            return "stat=" + stat + ", amount=" + amount + ", floor=" + floor;
        }
    };

    private StatDerivedPrimitives() { }

    /** Every primitive in this family. */
    public static List<EffectPrimitive> all() {
        return Collections.unmodifiableList(Arrays.asList(STAT_MODIFY_DERIVED, STAT_REDUCE, STAT_REDUCE_FIXED));
    }
}