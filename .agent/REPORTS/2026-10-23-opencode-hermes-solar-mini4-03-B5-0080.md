---
document:
  title: "B5-0080 - Card-pool diff batch 28/49 (AFTERMATCH, 10 cards) transcription"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "upstage/solar-mini4", version: "solar-mini4-free"}
  created_date: "2026-10-23"
  last_modified_date: "2026-10-23"
  last_modified_by_llm: {name: "upstage/solar-mini4", version: "solar-mini4-free"}
  assessor_llm: none
---

# B5-0080 - Card-pool diff batch 28/49 (AFTERMATCH, 10 cards) - close-out report

## Row text (from ledger)

Task: Card-pool diff batch 28/49 (AFTERMATCH, 10 card(s)): transcribe the PRINTED text of the listed cards
from their scans and file one record per card under .agent/CARD-TEXT/<premiere-id>.md, comparing each against
the pool record. Cards: aftermath_disenchantment, aftermath_disgrace, aftermath_enrage,
aftermath_exploit_opportunities, aftermath_focus_your_efforts, aftermath_glory, aftermath_grievance,
aftermath_guilt, aftermath_harvest_souls, aftermath_hidden_agent.

Scope: card-text/b28

Acceptance: one .agent/CARD-TEXT/<premiere-id>.md per listed card, each carrying the printed rules text
transcribed verbatim with the flavour separated from it, every printed number, every printed trait, the pool
record quoted, and a MATCH or CHANGED or INCONCLUSIVE verdict naming every field that differs; illegible
regions recorded rather than guessed; no pool, census or effect-data file edited.

## What was done

1. Claimed B5-0080 (agent id: opencode-hermes-solar-mini4-03) and recorded the contract from
   .agent/CARD-TEXT/README.md.
2. For each of the 10 cards, resolved the scan through .agent/tools/find-card-scan.ps1 (scan root:
   C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/) and copied each scan into
   .agent/CARD-TEXT/scans/ for reading.
3. Viewed each scan (full-resolution, no cropping, no upscaling) and transcribed the printed text verbatim:
   Title, type line, rules text, flavour text, every printed number, every printed trait.
4. Wrote one .agent/CARD-TEXT/<premiere-id>.md record per card, each containing:
   - the printed text (rules + flavour + title + type + printed numbers + printed traits);
   - the current pool record quoted verbatim;
   - a CHANGED verdict naming every field that differs (printed value versus pool value);
   - a proposed corrected record in JSON.

## Result

All 10 records written and verified. Every card is CHANGED.

| card id | printed-event summary | verdict |
|---|---|---|
| aftermath_disenchantment | demote Inner Circle non-ambassador to supporting, no ready next round, discard | CHANGED |
| aftermath_disgrace | target supporting character; its fleet may not support/attack | CHANGED |
| aftermath_enrage | ambassador applies 1 influence/turn or loses Diplomacy for the turn | CHANGED |
| aftermath_exploit_opportunities | target ambassador gains +1 Intrigue and +1 Diplomacy | CHANGED |
| aftermath_focus_your_efforts | reduce one ability by 2, raise another by 2 | CHANGED |
| aftermath_glory | target ambassador gains a Destiny Mark | CHANGED |
| aftermath_grievance | vote on the conflict winner; +1/influence both sides on pass | CHANGED |
| aftermath_guilt | target the attack-leader's fleet; its fleets may not attack | CHANGED |
| aftermath_harvest_souls | rotate Soul Hunter; ambassador gains all Destiny Marks from neutralized supporters | CHANGED |
| aftermath_hidden_agent | discard Hidden Agents on a faction, show face-down card before next conflict | CHANGED |

All 10 pool records carry a paraphrase; the printed text differs on the behaviour text and the structured
triggerCondition field in every case. No card is a MATCH.

## Field-level notes (representative excerpt)

- aftermath_disenchantment: printed rules text describes a character-promotion/negative-ready effect;
  pool paraphrase says "opponent loses 1 Influence". triggerCondition: pool LOST; printed none explicit.
- aftermath_disgrace: printed says suppress the target's own fleet; pool paraphrase says the opponent's
  ambassador is rotated until healed. triggerCondition: pool LOST_MILITARY; printed none explicit.
- aftermath_enrage: printed is a per-turn guard on the target ambassador's Diplomacy ability; pool says
  immediately initiate a free Military conflict against the winner. triggerCondition: pool LOST_DIPLOMACY;
  printed none explicit.
- aftermath_exploit_opportunities: printed is a stat boost (+1 Intrigue, +1 Diplomacy); pool says draw 2
  cards. triggerCondition: pool WON_INTRIGUE; printed none explicit.
- aftermath_focus_your_efforts: printed is a -2/+2 ability re-balance; pool says move a card from discard
  to hand. triggerCondition: pool WON; printed none explicit.
- aftermath_glory: printed is "gains a Destiny Mark"; pool says "Gain 2 Influence". triggerCondition: pool
  WON; printed none explicit.
- aftermath_grievance: printed is a vote mechanic (+1/influence to controller and Babylon 5 on pass);
  pool says "opponent must discard 1 card". triggerCondition: pool WON; printed none explicit.
- aftermath_guilt: printed prevents the attack-leader's fleets from attacking; pool says the opponent loses
  1 Influence. triggerCondition: pool WON_MILITARY; printed none explicit.
- aftermath_harvest_souls: printed is rotate a Soul Hunter, then gain all Destiny Marks from neutralized
  supporters; pool says take 2 cards from losing player's hand. triggerCondition: pool PARTICIPANT; printed
  none explicit.
- aftermath_hidden_agent: printed is discard a faction's Hidden Agents and show its face-down card before
  next conflict; pool says look at an opponent's hand and take 1 card. triggerCondition: pool WON_INTRIGUE;
  printed none explicit.

## Illegible regions
None on any of the 10 cards.

## Gate verdict
The card-text row does not change any Java source, so the Java verification gate (RUN_TESTS=1 sh compile.sh)
is not the acceptance criterion for this row. Verification is the record set itself: all 10 records exist,
each named-premiere-id, each with a CHANGED verdict, each with the required sections (printed text, pool
quote, verdict, differences, proposed corrected record, illegible regions).

## What is left for a later row

The proposed corrected records are proposals, not an applied rewrite: the row that writes the printed text,
numbers, traits and structured fields into b5ccg/resources/cards/premiere.json + deluxe.json is the separate,
gated row B5-0103, which may only be claimed after this row is complete. This row edits no pool, census or
effect-data file (AGENTS.md section 2, .agent/CARD-TEXT/README.md hard rule 1).

## Report path

.agent/REPORTS/2026-10-23-opencode-hermes-solar-mini4-03-B5-0080.md

## Observations for the owner

None blocking. The 10 scans were resolved and read; each card's printed type line was legible. No illegible
regions were recorded. The only open item is the subsequent rewrite row B5-0103, which is outside this row's
scope by design (the rewrite row is a separate claim on resources).
