package b5ccg.engine.effect.primitives;

import b5ccg.engine.effect.EffectKind;
import b5ccg.engine.effect.EffectLoadException;
import b5ccg.engine.effect.EffectOperation;
import b5ccg.engine.effect.EffectPrimitive;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * WP-10 / B5-0028 (A3) + B5-0149: the influence conversion family.
 *
 * <p>One primitive: {@code CONVERT_INFLUENCE_TO_SUPPORT}. Crystal Cities:
 * "Rotate this enhancement and apply influence. For each 3 influence you
 * apply, add +1 support or opposition to one Diplomacy conflict." Assault
 * Troops: "For every influence the target player applies, he may apply +2
 * Military support to a Military conflict targeting a location."</p>
 *
 * <p>Parameters: {@code ratio} (influence per bundle, e.g., 3), {@code
 * supportPerInfluence} (support per bundle, e.g., 1 for Crystal Cities, 2 for
 * Assault Troops), {@code conflictType} (DIPLOMACY, MILITARY, INTRIGUE, PSI),
 * {@code targetConflictFilter} (TARGETING_LOCATION or ANY), {@code
 * maxRecipients} (integer, max conflicts to receive support, 1 for Crystal
 * Cities).</p>
 */
public final class ConvertInfluencePrimitives {

    /** The family name, as the registry reports it. */
    public static final String FAMILY = "CONVERT_INFLUENCE";

    /**
     * Converts applied influence into support/opposition tokens for a conflict.
     *
     * <p>Crystal Cities: ratio=3, supportPerInfluence=1, conflictType=DIPLOMACY,
     * targetConflictFilter=ANY, maxRecipients=1.</p>
     * <p>Assault Troops: ratio=1, supportPerInfluence=2, conflictType=MILITARY,
     * targetConflictFilter=TARGETING_LOCATION, maxRecipients=1.</p>
     *
     * <p>Parameters: {@code ratio} (integer), {@code supportPerInfluence} (integer),
     * {@code conflictType} (DIPLOMACY, MILITARY, INTRIGUE, PSI),
     * {@code targetConflictFilter} (TARGETING_LOCATION, ANY),
     * {@code maxRecipients} (integer).</p>
     */
    public static final EffectPrimitive CONVERT_INFLUENCE_TO_SUPPORT = new SimplePrimitive(
            "CONVERT_INFLUENCE_TO_SUPPORT", FAMILY,
            EffectKind.ONGOING, EffectKind.TRIGGERED) {
        @Override
        protected String body(EffectOperation op, String location) throws EffectLoadException {
            String ratio = requiredIntAsString(op, "ratio", location);
            String supportPerInfluence = requiredIntAsString(op, "supportPerInfluence", location);
            String conflictType = requiredEnum(op, "conflictType", location,
                    new String[] { "DIPLOMACY", "MILITARY", "INTRIGUE", "PSI" });
            String targetConflictFilter = requiredEnum(op, "targetConflictFilter", location,
                    new String[] { "TARGETING_LOCATION", "ANY" });
            String maxRecipients = requiredIntAsString(op, "maxRecipients", location);
            return "ratio=" + ratio + ", supportPerInfluence=" + supportPerInfluence +
                    ", conflictType=" + conflictType + ", targetConflictFilter=" + targetConflictFilter +
                    ", maxRecipients=" + maxRecipients;
        }
    };

    private ConvertInfluencePrimitives() { }

    /** Every primitive in this family. */
    public static List<EffectPrimitive> all() {
        return Collections.unmodifiableList(Arrays.asList(CONVERT_INFLUENCE_TO_SUPPORT));
    }
}