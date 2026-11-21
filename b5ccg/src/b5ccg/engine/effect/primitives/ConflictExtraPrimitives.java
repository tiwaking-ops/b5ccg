package b5ccg.engine.effect.primitives;

import b5ccg.engine.effect.EffectKind;
import b5ccg.engine.effect.EffectLoadException;
import b5ccg.engine.effect.EffectOperation;
import b5ccg.engine.effect.EffectPrimitive;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * WP-10 / B5-0028 (A3) + B5-0149: the conflict extras family.
 *
 * <p>Two primitives split from CONFLICT to keep family size <= 3 (B5-0050):
 * {@code GRANT_EXTRA_CONFLICT}, {@code RECONQUER_LOCATION}.</p>
 */
public final class ConflictExtraPrimitives {

    /** The family name, as the registry reports it. */
    public static final String FAMILY = "CONFLICT_EXTRA";

    /** The conflict types a participation grant may name, plus {@code ANY}. */
    private static final String[] CONFLICT_TYPES = {
        "ANY", "DIPLOMACY", "INTRIGUE", "PSI", "MILITARY"
    };

    /**
     * Grants an extra conflict initiation per turn.
     *
     * <p>Armed Resistance: "You may initiate an extra Intrigue conflict each turn."
     * This is a permission to initiate one additional conflict of the named type
     * per turn, beyond the normal limit.</p>
     *
     * <p>Parameters: {@code conflictType} (DIPLOMACY, INTRIGUE, MILITARY, PSI),
     * {@code perTurn} (integer, typically 1).</p>
     */
    public static final EffectPrimitive GRANT_EXTRA_CONFLICT = new SimplePrimitive(
            "GRANT_EXTRA_CONFLICT", FAMILY,
            EffectKind.ONGOING, EffectKind.TRIGGERED) {
        @Override
        protected String body(EffectOperation op, String location) throws EffectLoadException {
            String conflictType = requiredEnum(op, "conflictType", location, CONFLICT_TYPES);
            String perTurn = requiredIntAsString(op, "perTurn", location);
            return "conflictType=" + conflictType + ", perTurn=" + perTurn;
        }
    };

    /**
     * Reconquers a location (returns it to the original player's control).
     *
     * <p>Armed Resistance: "If you win this conflict by 10 or more, you
     * reconquer the location." The target location (from the entry's target)
     * changes control back to the player who originally played it.</p>
     *
     * <p>No parameters; acts on the entry's target location.</p>
     */
    public static final EffectPrimitive RECONQUER_LOCATION = new SimplePrimitive(
            "RECONQUER_LOCATION", FAMILY,
            EffectKind.ONE_SHOT, EffectKind.TRIGGERED) {
        @Override
        protected String body(EffectOperation op, String location) throws EffectLoadException {
            return "";
        }
    };

    private ConflictExtraPrimitives() { }

    /** Every primitive in this family. */
    public static List<EffectPrimitive> all() {
        return Collections.unmodifiableList(Arrays.asList(GRANT_EXTRA_CONFLICT, RECONQUER_LOCATION));
    }
}