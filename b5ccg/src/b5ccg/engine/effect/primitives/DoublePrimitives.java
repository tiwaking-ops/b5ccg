package b5ccg.engine.effect.primitives;

import b5ccg.engine.effect.EffectKind;
import b5ccg.engine.effect.EffectLoadException;
import b5ccg.engine.effect.EffectOperation;
import b5ccg.engine.effect.EffectPrimitive;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * WP-12 / B5-0261: the conditional-double family.
 *
 * Michael Garibaldi is printed with an Intrigue value that doubles while he
 * is opposing an Intrigue conflict, or while he is attacked. The primitive
 * carries its own duration; the entry's duration controls the attack window.
 */
public final class DoublePrimitives {

    /** The family name, as the registry reports it. */
    public static final String FAMILY = "DOUBLE";

    private static final String[] STATS = {
        "ALL", "DIPLOMACY", "INTRIGUE", "PSI", "LEADERSHIP", "MILITARY", "POWER"
    };

    public static final EffectPrimitive DOUBLE_STAT_WHEN = new SimplePrimitive(
            "DOUBLE_STAT_WHEN", FAMILY,
            EffectKind.ONGOING) {
        @Override
        protected String body(EffectOperation op, String location) throws EffectLoadException {
            String stat = requiredEnum(op, "stat", location, STATS);
            String when = requiredEnum(op, "when", location,
                    new String[] { "OPPOSING_INTRIGUE_CONFLICT_OR_ATTACKED" });
            return "stat=" + stat + ", when=" + when;
        }
    };

    private DoublePrimitives() { }

    /** Every primitive in this family. */
    public static List<EffectPrimitive> all() {
        return Collections.unmodifiableList(Arrays.asList(DOUBLE_STAT_WHEN));
    }
}
