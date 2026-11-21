package b5ccg.engine.effect.primitives;

import b5ccg.engine.effect.EffectKind;
import b5ccg.engine.effect.EffectLoadException;
import b5ccg.engine.effect.EffectOperation;
import b5ccg.engine.effect.EffectPrimitive;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * WP-10 / B5-0028 (A3) + B5-0149: the vote family.
 *
 * <p>Two primitives: {@code BABYLON5_VOTE} and {@code VOTE_ALTER}. The rulebook
 * at :789-:797 ({@code RB:V/votes}) defines Babylon 5 Council votes: 5 race
 * ambassadors + League (tie-break), Yes/No/Abstain, at least one more Yes
 * than No to pass.</p>
 *
 * <p>{@code BABYLON5_VOTE}: triggers the vote protocol. Parameters:
 * {@code onPass} (array of operations), {@code onFail} (array of operations).
 * The vote resolution is handled by the engine; the entry declares what
 * happens on each outcome.</p>
 *
 * <p>{@code VOTE_ALTER}: alters a vote during resolution. Backroom Dealing:
 * "During a vote, you may alter one 'abstain' vote cast by an ambassador
 * besides the Vorlons to a 'yes' or 'no'. Apply any amount of influence when
 * you do this. Any player may apply 1 more influence than you applied to
 * return the vote to 'abstain'." Parameters: {@code fromVote} (ABSTAIN),
 * {@code toVote} (YES, NO), {@code excludedAmbassadors} (array of races),
 * {@code cost} (APPLY_INFLUENCE with amount ANY), {@code counter} (object with
 * anyPlayerMay, applyInfluence AMOUNT_PLUS_1, revertsTo ABSTAIN).</p>
 */
public final class VotePrimitives {

    /** The family name, as the registry reports it. */
    public static final String FAMILY = "VOTE";

    /** Triggers a Babylon 5 Council vote with branch outcomes. */
    public static final EffectPrimitive BABYLON5_VOTE = new SimplePrimitive(
            "BABYLON5_VOTE", FAMILY,
            EffectKind.ONE_SHOT, EffectKind.TRIGGERED) {
        @Override
        protected String body(EffectOperation op, String location) throws EffectLoadException {
            String onPass = optionalText(op, "onPass");
            String onFail = optionalText(op, "onFail");
            return "onPass=" + (onPass != null ? onPass : "[]") + ", onFail=" + (onFail != null ? onFail : "[]");
        }
    };

    /** Alters a vote during resolution. */
    public static final EffectPrimitive VOTE_ALTER = new SimplePrimitive(
            "VOTE_ALTER", FAMILY,
            EffectKind.ONGOING, EffectKind.TRIGGERED) {
        @Override
        protected String body(EffectOperation op, String location) throws EffectLoadException {
            String fromVote = requiredEnum(op, "fromVote", location, new String[] { "ABSTAIN" });
            String toVote = requiredText(op, "toVote", location);
            String excluded = optionalText(op, "excludedAmbassadors");
            String cost = optionalText(op, "cost");
            String counter = optionalText(op, "counter");
            return "fromVote=" + fromVote + ", toVote=" + toVote +
                    ", excludedAmbassadors=" + (excluded != null ? excluded : "[]") +
                    ", cost=" + (cost != null ? cost : "{}") +
                    ", counter=" + (counter != null ? counter : "{}");
        }
    };

    private VotePrimitives() { }

    /** Every primitive in this family. */
    public static List<EffectPrimitive> all() {
        return Collections.unmodifiableList(Arrays.asList(BABYLON5_VOTE, VOTE_ALTER));
    }
}