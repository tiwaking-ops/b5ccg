package b5ccg.engine.effect.primitives;

import b5ccg.engine.effect.EffectKind;
import b5ccg.engine.effect.EffectLoadException;
import b5ccg.engine.effect.EffectOperation;
import b5ccg.engine.effect.EffectPrimitive;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * WP-10 / B5-0028 (A3) + B5-0149: the grant/state family.
 *
 * <p>Two primitives: {@code GRANT_SPONSORSHIP_BENEFITS} and
 * {@code GRANT_INNER_CIRCLE_TAG}.</p>
 *
 * <p>{@code GRANT_SPONSORSHIP_BENEFITS}: Exploitation - "Treat the target
 * location as if you had originally sponsored it (you gain all benefits of the
 * location's effect text)." Parameters: {@code to} (CONTROLLER or
 * ORIGINAL_SPONSOR).</p>
 *
 * <p>{@code GRANT_INNER_CIRCLE_TAG}: Luxuries of Homeworld - "The target may
 * act as an Inner Circle character until he is neutralized. Then, the
 * character is not discarded and heals as an Inner Circle character, but once
 * unneutralized, this enhancement must be discarded." Parameters:
 * {@code whileNeutralized} (HEAL_AS_INNER_CIRCLE or NONE),
 * {@code onUnneutralized} (DISCARD_SOURCE or NONE). The supporting character
 * gains the Inner Circle tag while the source is in play.</p>
 */
public final class GrantPrimitives {

    /** The family name, as the registry reports it. */
    public static final String FAMILY = "GRANT";

    /**
     * Grants the sponsorship benefits of a location to the controller.
     *
     * <p>Exploitation: "Target another race's location that you control. Treat
     * the target location as if you had originally sponsored it (you gain all
     * benefits of the location's effect text)."</p>
     *
     * <p>Parameters: {@code to} (CONTROLLER or ORIGINAL_SPONSOR).</p>
     */
    public static final EffectPrimitive GRANT_SPONSORSHIP_BENEFITS = new SimplePrimitive(
            "GRANT_SPONSORSHIP_BENEFITS", FAMILY,
            EffectKind.ONGOING, EffectKind.TRIGGERED) {
        @Override
        protected String body(EffectOperation op, String location) throws EffectLoadException {
            String to = requiredEnum(op, "to", location, new String[] { "CONTROLLER", "ORIGINAL_SPONSOR" });
            return "to=" + to;
        }
    };

    /**
     * Grants the Inner Circle tag to a supporting character with neutralized behavior.
     *
     * <p>Luxuries of Homeworld: "Target a supporting character. The target may
     * act as an Inner Circle character until he is neutralized. Then, the
     * character is not discarded and heals as an Inner Circle character, but
     * once unneutralized, this enhancement must be discarded."</p>
     *
     * <p>Parameters: {@code whileNeutralized} (HEAL_AS_INNER_CIRCLE or NONE),
     * {@code onUnneutralized} (DISCARD_SOURCE or NONE).</p>
     */
    public static final EffectPrimitive GRANT_INNER_CIRCLE_TAG = new SimplePrimitive(
            "GRANT_INNER_CIRCLE_TAG", FAMILY,
            EffectKind.ONGOING, EffectKind.TRIGGERED) {
        @Override
        protected String body(EffectOperation op, String location) throws EffectLoadException {
            String whileNeutralized = requiredEnum(op, "whileNeutralized", location,
                    new String[] { "HEAL_AS_INNER_CIRCLE", "NONE" });
            String onUnneutralized = requiredEnum(op, "onUnneutralized", location,
                    new String[] { "DISCARD_SOURCE", "NONE" });
            return "whileNeutralized=" + whileNeutralized + ", onUnneutralized=" + onUnneutralized;
        }
    };

    private GrantPrimitives() { }

    /** Every primitive in this family. */
    public static List<EffectPrimitive> all() {
        return Collections.unmodifiableList(Arrays.asList(GRANT_SPONSORSHIP_BENEFITS, GRANT_INNER_CIRCLE_TAG));
    }
}