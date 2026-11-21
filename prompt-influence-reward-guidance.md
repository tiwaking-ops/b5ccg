# Seed Task: Request Owner Guidance on Influence Reward Audit

## Purpose
Before creating the audit ledger row, we need owner decisions on four key questions about how to interpret `influenceReward` vs. printed card text.

## Questions for Owner

### Q1: Template vs. Printed Text
The original pool used a generic template: `"Winner gains N Influence and may <action>."` for many CONFLICT cards.
- **Reality**: Many scanned cards do NOT have "Winner gains X Influence" in their printed rules text.
- **Decision needed**: When printed text lacks a flat winner reward, is the `influenceReward` a template error (should be 0/removed), or does the rulebook imply a baseline winner reward not printed on the card?

### Q2: Cards with Completely Different Mechanics
Examples from CARD-TEXT transcripts:
| Card | Printed Mechanic | Current influenceReward |
|------|------------------|------------------------|
| Bio-Weapon Discovery | Win by 5+ → fleet enhancement; Lose by 5+ → discard character | 3 |
| Black Market | Ambassador gains Doom Mark; success → faction enhancement (cost reduction) | 2 |
| Attacking Pawns | "If you succeed by 10 or more, gain +1 influence" (conditional) | 1 |
| Court the Rebellious | [check CARD-TEXT] | [check JSON] |
| Purge the Disloyal | [check CARD-TEXT] | [check JSON] |
| Technological Espionage | [check CARD-TEXT] | [check JSON] |
| Establish Base | [check CARD-TEXT] | [check JSON] |
| Peacekeeping | [check CARD-TEXT] | [check JSON] |
| Raid Shipping | [check CARD-TEXT] | [check JSON] |
| Telepathic Scan | [check CARD-TEXT] | [check JSON] |

**Decision needed**: For cards where printed mechanic ≠ flat winner reward:
- Option A: Set influenceReward = 0 (no flat reward)
- Option B: Keep current value (rulebook baseline)
- Option C: Special marker (e.g., -1 = "conditional/other mechanic")
- Option D: Remove field for these cards

### Q3: Conditional Rewards
For cards like Attacking Pawns ("succeed by 10+ → gain +1 influence"):
- Should influenceReward reflect the conditional amount (1)?
- Should it be 0 (no flat reward)?
- Should there be a separate field for conditional rewards?

### Q4: Deluxe Annotations
Some Deluxe cards have annotations like: `(Deluxe text change: winner may instead gain 3 Influence and not draw a card.)`
- These are recorded as unverified claims in deluxe-text-claims.json
- Should they affect the influenceReward field?
- Or stay as annotations only?

## Required Owner Response
Please provide a decision on each question. The decisions will be recorded in DECISIONS.md and will become the acceptance criteria for the audit ledger row (B5-XXXX).

## Files to Review
- `.agent/CARD-TEXT/conf_bio_weapon_discovery.md` — example of completely different mechanic
- `.agent/CARD-TEXT/conf_black_market.md` — example of completely different mechanic
- `.agent/CARD-TEXT/conf_attacking_pawns.md` — example of conditional reward
- `b5ccg/resources/cards/premiere.json` — influenceReward field on CONFLICT cards
- `b5ccg/resources/cards/deluxe.json` — influenceReward field on Deluxe CONFLICT cards