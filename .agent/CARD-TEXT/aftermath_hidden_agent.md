---
document:
  title: "Printed text of aftermath_hidden_agent read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-hermes-solar-mini4-03", version: "solar-mini4:free"}
  source_image: "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Hidden Agent.jpg.gif"
  pool_record: {id: "aftermath_hidden_agent", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Hidden Agent

## Printed text (transcribed verbatim)

Reading method: full-resolution image, no cropping, no upscaling.

Title: Hidden Agent
Type line: Won Intrigue Aftermath
Printed numbers: none
Printed traits: none

Rules text:
Target your ambassador. Select another faction that participated in the conflict. Discard any Hidden Agent that faction has affecting your faction. The selected player must choose and show you his face-down conflict card before you choose conflict each turn.

Flavour text:
Jack, Garibaldi's second-in-command, is secretly an agent for a cabal planning to take over Earth's government. He is allied with those who will attempt to kill President Santiago — and will try to kill Garibaldi if the Chief gets in the way.

## Illegible regions
None.

## Pool record text (current, quoted)

> id: aftermath_hidden_agent
> title: Hidden Agent
> type: AFTERMATH
> subtype: AFTERMATCH_WON_INTRIGUE
> rarity: FIXED
> faction: ANY
> set: PREMIERE
> imageKey: hidden_agent
> text: "Play after winning an Intrigue conflict. Look at one opponent's hand and take 1 card of your choice."
> triggerCondition: WON_INTRIGUE

## Verdict

CHANGED - printed rules text differs from the pool paraphrase on every behaviour field.

Differences (printed versus pool):

1. Rules text: printed "Target your ambassador. Select another faction that participated in the conflict. Discard any Hidden Agent that faction has affecting your faction. The selected player must choose and show you his face-down conflict card before you choose conflict each turn.", pool "Play after winning an Intrigue conflict. Look at one opponent's hand and take 1 card of your choice."
2. triggerCondition: printed none explicit on the card; pool triggerCondition=WON_INTRIGUE.

Checked and not a difference: title ("Hidden Agent"), type (AFTERMATH).

## Proposed corrected record

```json
{
  "id": "aftermath_hidden_agent",
  "title": "Hidden Agent",
  "type": "AFTERMATH",
  "subtype": "AFTERMATCH_WON_INTRIGUE",
  "rarity": "FIXED",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "hidden_agent",
  "text": "Target your ambassador. Select another faction that participated in the conflict. Discard any Hidden Agent that faction has affecting your faction. The selected player must choose and show you his face-down conflict card before you choose conflict each turn.",
  "triggerCondition": "WON_INTRIGUE"
}
```
