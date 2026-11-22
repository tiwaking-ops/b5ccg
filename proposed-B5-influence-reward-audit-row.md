# Proposed Ledger Row: Influence Reward Audit (to be created after owner guidance)

## Template for B5-XXXX

Once owner guidance is received, the ledger row will look like:

| ID | Status | Task | Scope | Claim | Report |
|---|---|---|---|---|---|
| B5-XXXX | OPEN | Audit all CONFLICT cards' influenceReward against printed rules text from .agent/CARD-TEXT/ transcripts. Compare premiere.json/deluxe.json influenceReward field with whether printed text mentions a flat winner influence gain. Produce discrepancy report with owner-decision-based classification. | resources, docs | | |

## Acceptance Criteria (to be finalized after owner decisions)

1. **Read all CONFLICT records** from premiere.json and deluxe.json (expect ~108 records, 59 distinct titles)
2. **Read corresponding CARD-TEXT transcripts** from .agent/CARD-TEXT/conf_*.md
3. **Extract printed winner reward** from each transcript:
   - FLAT: "Winner gains X Influence" or similar flat statement
   - CONDITIONAL: "If you succeed by N+, gain X influence" 
   - NONE: No winner influence mentioned (different mechanic)
   - LOSER_PENALTY: Only loser loses influence
4. **Compare** influenceReward (JSON) vs printed reward (transcript)
5. **Classify each card** per owner decisions:
   - MATCH: influenceReward matches printed flat reward
   - TEMPLATE_ERROR: influenceReward > 0 but printed has NO flat reward (per Q1 decision)
   - CONDITIONAL_MISMATCH: influenceReward doesn't match conditional reward (per Q3 decision)
   - MECHANIC_DIFFERENT: Printed mechanic completely different (per Q2 decision)
   - DELUXE_ANNOTATION: Deluxe-only annotation affects reward (per Q4 decision)
6. **Produce report** at `.agent/REPORTS/<date>-<agent-id>-B5-XXXX.md` with:
   - Summary counts by classification
   - Full table: card ID | premiere influenceReward | deluxe influenceReward | printed reward type | printed reward value | classification | recommended action
   - Proposed corrected influenceReward values for a future rewrite row
7. **No edits** to premiere.json, deluxe.json, or CARD-TEXT transcripts (read-only audit)
8. **Gate**: RUN_TESTS=1 sh compile.sh exits 0 with HEAD failing-name set unchanged

## Owner Decisions Required (from prompt-influence-reward-guidance.md)

- [ ] Q1: Template vs printed text — baseline reward implied or template error?
- [ ] Q2: Different mechanic cards — Option A/B/C/D?
- [ ] Q3: Conditional rewards — how to reflect in influenceReward?
- [ ] Q4: Deluxe annotations — affect influenceReward or stay as claims?

## Notes
- This is a SEPARATE task from the card-pool rewrite (B5-0103) and the conflict text corrections (B5-0124 through B5-0127)
- The audit is read-only; any corrections would be a future gated rewrite row
- B5-0124 (Border Raid) precedent: influenceReward frozen and escalated to B5-0107 where print states no baseline win reward
- This audit should cover ALL CONFLICT cards, not just the 10 templated ones from B5-0125