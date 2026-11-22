package b5ccg.engine.effect.primitives;

import b5ccg.engine.effect.EffectKind;
import b5ccg.engine.effect.EffectLoadException;
import b5ccg.engine.effect.EffectOperation;
import b5ccg.engine.effect.EffectPrimitive;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * WP-10 / B5-0028 (A3) + B5-0149: the damage combat family.
 *
 * <p>Three primitives split from DAMAGE to keep family size <= 3 (B5-0050):
 * {@code DEAL_PRE_COMBAT_DAMAGE}, {@code HALVE_DAMAGE_TAKEN}, {@code REDIRECT_DAMAGE}.</p>
 */
public final class DamageCombatPrimitives {

    /** The family name, as the registry reports it. */
    public static final String FAMILY = "DAMAGE_COMBAT";

    /**
     * Deals damage before combat resolution to fleets in a specific relation to the target.
     *
     * <p>Energy Mines: "All fleets attacking or being attacked by the target fleet
     * suffer 1 point of damage before the attack is resolved." This is symmetric -
     * both attacker and defender of the target fleet take pre-combat damage.</p>
     *
     * <p>Parameters: {@code amount} (integer), {@code targetFilter} (relationToTarget:
     * ATTACKER, DEFENDER, or both).</p>
     */
    public static final EffectPrimitive DEAL_PRE_COMBAT_DAMAGE = new SimplePrimitive(
            "DEAL_PRE_COMBAT_DAMAGE", FAMILY,
            EffectKind.ONGOING, EffectKind.TRIGGERED) {
        @Override
        protected String body(EffectOperation op, String location) throws EffectLoadException {
            String amount = requiredIntAsString(op, "amount", location);
            String targetFilter = optionalText(op, "targetFilter");
            if (targetFilter == null) targetFilter = "{}";
            return "amount=" + amount + ", targetFilter=" + targetFilter;
        }
    };

    /**
     * Halves damage taken (rounded up or down).
     *
     * <p>Stealth Technology: "Target fleet suffers only half damage (rounded up)
     * during all attacks as long as your faction has no Doom Marks."</p>
     *
     * <p>Parameters: {@code rounding} (UP or DOWN).</p>
     */
    public static final EffectPrimitive HALVE_DAMAGE_TAKEN = new SimplePrimitive(
            "HALVE_DAMAGE_TAKEN", FAMILY,
            EffectKind.ONGOING, EffectKind.TRIGGERED) {
        @Override
        protected String body(EffectOperation op, String location) throws EffectLoadException {
            String rounding = requiredEnum(op, "rounding", location, new String[] { "UP", "DOWN" });
            return "rounding=" + rounding;
        }
    };

    /**
     * Redirects damage from one target to another.
     *
     * <p>Security Training: "target character takes damage in place of the protected
     * character when the protected character is attacked during an Intrigue conflict."
     * The damage that would go to the protected character goes to the target
     * character instead.</p>
     *
     * <p>Parameters: {@code from} (PROTECTED_CHARACTER or TARGET), {@code to}
     * (TARGET_CHARACTER or PROTECTOR). The dual-target structure is in the
     * entry's target (protectedCharacter field).</p>
     */
    public static final EffectPrimitive REDIRECT_DAMAGE = new SimplePrimitive(
            "REDIRECT_DAMAGE", FAMILY,
            EffectKind.ONE_SHOT, EffectKind.ONGOING, EffectKind.TRIGGERED) {
        @Override
        protected String body(EffectOperation op, String location) throws EffectLoadException {
            String from = requiredEnum(op, "from", location, new String[] { "PROTECTED_CHARACTER", "TARGET" });
            String to = requiredEnum(op, "to", location, new String[] { "TARGET_CHARACTER", "PROTECTOR" });
            return "from=" + from + ", to=" + to;
        }
    };

    private DamageCombatPrimitives() { }

    /** Every primitive in this family. */
    public static List<EffectPrimitive> all() {
        return Collections.unmodifiableList(Arrays.asList(DEAL_PRE_COMBAT_DAMAGE, HALVE_DAMAGE_TAKEN, REDIRECT_DAMAGE));
    }
}