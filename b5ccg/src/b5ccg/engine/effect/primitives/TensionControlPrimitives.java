package b5ccg.engine.effect.primitives;

import b5ccg.engine.effect.EffectKind;
import b5ccg.engine.effect.EffectLoadException;
import b5ccg.engine.effect.EffectOperation;
import b5ccg.engine.effect.EffectPrimitive;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * WP-10 / B5-0028 (A3) + B5-0149: the tension control family.
 *
 * <p>Two primitives split from TENSION to keep family size <= 3 (B5-0050):
 * {@code TENSION_CAP}, {@code TENSION_CHANGE_ALL_OTHERS}.</p>
 */
public final class TensionControlPrimitives {

    /** The family name, as the registry reports it. */
    public static final String FAMILY = "TENSION_CONTROL";

    /**
     * Caps a specific tension tracker at a maximum value.
     *
     * <p>Triluminary: "All tensions of Minbari toward Human are capped at 4."
     * This blocks ALL sources of tension increase for that specific tracker
     * (Minbari→Human) at value 4. Not a change, a hard ceiling.</p>
     *
     * <p>Parameters: {@code race} (the race whose tension is capped),
     * {@code toward} (the race toward which the tension is tracked),
     * {@code value} (integer 1-5).</p>
     */
    public static final EffectPrimitive TENSION_CAP = new SimplePrimitive(
            "TENSION_CAP", FAMILY,
            EffectKind.ONGOING, EffectKind.TRIGGERED) {
        @Override
        protected String body(EffectOperation op, String location) throws EffectLoadException {
            String race = requiredText(op, "race", location);
            String toward = requiredText(op, "toward", location);
            String value = requiredIntAsString(op, "value", location);
            return "race=" + race + ", toward=" + toward + ", value=" + value;
        }
    };

    /**
     * Changes tension for all players except the source controller toward a
     * specific race.
     *
     * <p>Mass Drivers: "Each time this bonus is applied, all other players'
     * tensions toward the controller of the fleet increase by 1." This is a
     * bulk tension change excluding the source controller.</p>
     *
     * <p>Parameters: {@code toward} (CONTROLLER_OF_FLEET or SOURCE_CONTROLLER),
     * {@code amount} (integer).</p>
     */
    public static final EffectPrimitive TENSION_CHANGE_ALL_OTHERS = new SimplePrimitive(
            "TENSION_CHANGE_ALL_OTHERS", FAMILY,
            EffectKind.ONE_SHOT, EffectKind.ONGOING, EffectKind.TRIGGERED) {
        @Override
        protected String body(EffectOperation op, String location) throws EffectLoadException {
            String[] allowedToward = { "CONTROLLER_OF_FLEET", "SOURCE_CONTROLLER" };
            String toward = requiredEnum(op, "toward", location, allowedToward);
            String amount = requiredIntAsString(op, "amount", location);
            return "toward=" + toward + ", amount=" + amount;
        }
    };

    private TensionControlPrimitives() { }

    /** Every primitive in this family. */
    public static List<EffectPrimitive> all() {
        return Collections.unmodifiableList(Arrays.asList(TENSION_CAP, TENSION_CHANGE_ALL_OTHERS));
    }
}