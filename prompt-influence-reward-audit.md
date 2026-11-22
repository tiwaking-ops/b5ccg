# Seed Task: Influence Reward Audit Against Printed Card Text

## Context
The card pool (premiere.json / deluxe.json) has been rewritten from scan-authoritative printed text (.agent/CARD-TEXT/ transcripts). However, the `influenceReward` field on CONFLICT cards has not been audited against the printed rules text.

Each CONFLICT card in the JSON has an `influenceReward` integer (0-4). The printed text on the card may or may not mention a flat "winner gains X Influence" reward. Some cards have completely different mechanics (e.g., Bio-Weapon Discovery, Black Market, Attacking Pawns).

## Required Work
Create a new ledger row (B5-0xxx) for an audit pass that:
1. Reads every CONFLICT card's `influenceReward` from premiere.json and deluxe.json
2. Reads the corresponding .agent/CARD-TEXT/conf_*.md transcript
3. Extracts whether the printed rules text mentions a winner influence gain (and how much)
4. Compares the two and produces a report with:
   - Cards where influenceReward matches printed text
   - Cards where influenceReward differs from printed text
   - Cards where printed text has NO flat winner reward (mechanic is different)
   - Cards where printed text has a CONDITIONAL reward (e.g., "if you succeed by 10+, gain +1 influence")
   - Cards where printed text has a loser penalty instead

## Scope
- All CONFLICT cards (Diplomacy, Military, Intrigue, Psi) in both Premiere and Deluxe
- ~108 CONFLICT records (59 distinct titles × 2 printings)

## Owner Guidance Needed
Before the audit row can be fully specified, the owner must clarify:

### 1. Template vs. Printed Text
Some cards in the original pool carried the generic template: `"Winner gains N Influence and may <action>."`
- **Question**: For cards where the printed text does NOT contain "Winner gains X Influence", is the `influenceReward` field a template error that should be corrected to 0 (or removed), OR does the game rulebook imply a baseline winner reward that isn't printed on the card?

### 2. Cards with Different Mechanics
Examples from CARD-TEXT transcripts:
- **Bio-Weapon Discovery**: No winner influence mentioned. Mechanics: win by 5+ → becomes fleet enhancement; lose by 5+ → discard character.
- **Black Market**: No winner influence mentioned. Mechanics: ambassador gains Doom Mark; if successful → becomes faction enhancement reducing costs.
- **Attacking Pawns**: Printed: "If you succeed by 10 or more, gain +1 influence" (conditional, not flat). Current influenceReward: 1.
- **Court the Rebellious**: Need to check CARD-TEXT.
- **Purge the Disloyal**: Need to check CARD-TEXT.
- **Technological Espionage**: Need to check CARD-TEXT.
- **Establish Base**: Need to check CARD-TEXT.
- **Peacekeeping**: Need to check CARD-TEXT.
- **Raid Shipping**: Need to check CARD-TEXT.
- **Telepathic Scan**: Need to check CARD-TEXT.

**Question**: For cards where the printed mechanic is completely different (no flat winner reward), how should `influenceReward` be handled?
- Option A: Set to 0 (no flat reward)
- Option B: Keep as-is (rulebook implies baseline)
- Option C: Use a special value (e.g., -1 for "conditional/other")
- Option D: Remove the field entirely for these cards

### 3. Conditional Rewards
For cards like Attacking Pawns where the reward is conditional ("succeed by 10+"), should `influenceReward` reflect the conditional amount, the flat amount, or 0?

### 4. Deluxe Annotations
Some Deluxe cards have annotations like "(Deluxe text change: winner may instead gain 3 Influence and not draw a card.)" — these are recorded as unverified claims. Should these affect the `influenceReward` field?

## Deliverable
A report at `.agent/REPORTS/<date>-<agent-id>-B5-XXXX.md` with:
- Summary table of all CONFLICT cards with: card ID, influenceReward (premiere), influenceReward (deluxe), printed winner reward (if any), verdict (MATCH / DIFFERS / NO-FLAT-REWARD / CONDITIONAL)
- Recommendation for each discrepancy
- A proposed corrected influenceReward mapping (for a future rewrite row)

## Dependencies
- All CARD-TEXT transcripts for CONFLICT cards exist (B5-0073 through B5-0078 completed)
- premiere.json and deluxe.json are current (B5-0103 completed)
- No gate changes required for this audit (read-only)

## Next Step
Owner to provide guidance on Questions 1-4 above. Then a ledger row can be created with precise acceptance criteria.