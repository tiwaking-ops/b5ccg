package b5ccg.engine.effect.primitives;

import b5ccg.engine.effect.EffectKind;
import b5ccg.engine.effect.EffectLoadException;
import b5ccg.engine.effect.EffectOperation;
import b5ccg.engine.effect.EffectPrimitive;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * WP-10 / B5-0028 (A3) + B5-0149: the influence rating family.
 *
 * <p>Two primitives split from INFLUENCE to keep family size <= 3 (B5-0050):
 * {@code INFLUENCE_RATING_MODIFY}, {@code INFLUENCE_CHANGE}.</p>
 *
 * <p><b>Who gains or loses is the target's job, not the primitive's.</b>
 * The target's scope determines whose rating is altered.</p>
 */
public final class InfluenceRatingPrimitives {

    /** The family name, as the registry reports it. */
    public static final String FAMILY = "INFLUENCE_RATING";

    /**
     * An ongoing direct alteration to an influence rating (not a gain/loss event).
     *
     * <p>Rulebook :294: "Some effects directly alter an influence rating while
     * they are in play... this is not a gain or loss, it is a direct alteration."
     * The Eye: "+1 Influence Rating" - this is a direct modification that
     * reverses when the source leaves, not a one-time gain.</p>
     *
     * <p>Parameters: {@code amount} (integer, positive or negative),
     * {@code beneficiary} (optional: TARGET_CONTROLLER, SOURCE_CONTROLLER, ANY).
     * The target's scope determines whose rating is altered (e.g., BABYLON5 for
     * the station's rating).</p>
     */
    public static final EffectPrimitive INFLUENCE_RATING_MODIFY = new SimplePrimitive(
            "INFLUENCE_RATING_MODIFY", FAMILY,
            EffectKind.ONGOING, EffectKind.TRIGGERED) {
        @Override
        protected String body(EffectOperation op, String location) throws EffectLoadException {
            String amount = requiredIntAsString(op, "amount", location);
            String beneficiary = optionalText(op, "beneficiary");
            if (beneficiary == null) beneficiary = "TARGET_CONTROLLER";
            String[] allowed = { "TARGET_CONTROLLER", "SOURCE_CONTROLLER", "ANY" };
            for (String a : allowed) {
                if (a.equals(beneficiary)) break;
            }
            return "amount=" + amount + ", beneficiary=" + beneficiary;
        }
    };

    /**
     * A direct change to an influence pool at a specific scope.
     *
     * <p>Mass Drivers: "Babylon 5 loses 1 influence" - a one-shot change to the
     * BABYLON5 scope. Shunned: "Babylon 5 gains +1 influence" - a one-shot
     * change to the BABYLON5 scope.</p>
     *
     * <p>Parameters: {@code scope} (PLAYER, FACTION, BABYLON5), {@code amount}
     * (integer, positive or negative).</p>
     */
    public static final EffectPrimitive INFLUENCE_CHANGE = new SimplePrimitive(
            "INFLUENCE_CHANGE", FAMILY,
            EffectKind.ONE_SHOT, EffectKind.ONGOING, EffectKind.TRIGGERED) {
        @Override
        protected String body(EffectOperation op, String location) throws EffectLoadException {
            String scope = requiredEnum(op, "scope", location,
                    new String[] { "PLAYER", "FACTION", "BABYLON5" });
            String amount = requiredIntAsString(op, "amount", location);
            return "scope=" + scope + ", amount=" + amount;
        }
    };

    private InfluenceRatingPrimitives() { }

    /** Every primitive in this family. */
    public static List<EffectPrimitive> all() {
        return Collections.unmodifiableList(Arrays.asList(INFLUENCE_RATING_MODIFY, INFLUENCE_CHANGE));
    }
}