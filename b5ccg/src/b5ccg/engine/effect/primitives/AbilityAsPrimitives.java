package b5ccg.engine.effect.primitives;

import b5ccg.engine.effect.EffectKind;
import b5ccg.engine.effect.EffectLoadException;
import b5ccg.engine.effect.EffectOperation;
import b5ccg.engine.effect.EffectPrimitive;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * WP-10 / B5-0028 (A3) + B5-0149: the "use stat as another stat" family.
 *
 * <p>One primitive: {@code ABILITY_AS}. Psi Bodyguard: "He may use half his
 * Psi (rounded up) as Intrigue to oppose Intrigue conflicts against any of
 * your characters." This is a PERMISSION, not a stat modification - it grants
 * the ability to use one stat's value (with a formula) as another stat for a
 * specific purpose (opposing/attacking in a specific conflict type).</p>
 *
 * <p>Parameters: {@code from} (source stat: PSI), {@code formula} (HALF_ROUND_UP or FULL),
 * {@code as} (target stat: INTRIGUE), {@code use} (OPPOSE, ATTACK or ANY),
 * {@code conflictType} (INTRIGUE, MILITARY, DIPLOMACY, PSI), {@code targetFilter}
 * (ANY_OF_YOUR_CHARACTERS, TARGET, ALL), {@code optional} (boolean, defaults
 * to true - it's a permission the player may choose to use).</p>
 */
public final class AbilityAsPrimitives {

    /** The family name, as the registry reports it. */
    public static final String FAMILY = "ABILITY_AS";

    /** Use one stat as another for a specific purpose. */
    public static final EffectPrimitive ABILITY_AS = new SimplePrimitive(
            "ABILITY_AS", FAMILY,
            EffectKind.ONGOING, EffectKind.TRIGGERED) {
        @Override
        protected String body(EffectOperation op, String location) throws EffectLoadException {
            String from = requiredEnum(op, "from", location,
                    new String[] { "PSI", "DIPLOMACY", "INTRIGUE", "LEADERSHIP", "MILITARY" });
            String formula = requiredEnum(op, "formula", location, new String[] { "HALF_ROUND_UP", "FULL" });
            String as = requiredEnum(op, "as", location,
                    new String[] { "PSI", "DIPLOMACY", "INTRIGUE", "LEADERSHIP", "MILITARY" });
            String use = requiredEnum(op, "use", location, new String[] { "OPPOSE", "ATTACK", "ANY" });
            String conflictType = requiredEnum(op, "conflictType", location,
                    new String[] { "INTRIGUE", "MILITARY", "DIPLOMACY", "PSI" });
            String targetFilter = requiredEnum(op, "targetFilter", location,
                    new String[] { "ANY_OF_YOUR_CHARACTERS", "TARGET", "ALL" });
            String optional = op.get("optional");
            if (optional == null) optional = "true";
            return "from=" + from + ", formula=" + formula + ", as=" + as + ", use=" + use +
                    ", conflictType=" + conflictType + ", targetFilter=" + targetFilter +
                    ", optional=" + optional;
        }
    };

    private AbilityAsPrimitives() { }

    /** Every primitive in this family. */
    public static List<EffectPrimitive> all() {
        return Collections.unmodifiableList(Arrays.asList(ABILITY_AS));
    }
}