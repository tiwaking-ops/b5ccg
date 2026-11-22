---
document:
  title: "Printed text of conf_black_market read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Black Market.jpg.gif"
  pool_record: {id: "conf_black_market", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Black Market

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan.

Title: Black Market
Type line: Intrigue Conflict
Printed numbers: 1
Printed traits: Intrigue Conflict

Rules text:
Your ambassador gains a Doom Mark. If successful, this card becomes a faction enhancement which reduces the cost for you to play or sponsor any card by 1 for each Inner Circle character you rotate when playing the card (including the sponsor).

Flavour text:
Opportunities to make a large profit seem to make the black market a universal fixture among the races.

## Illegible regions

- none

## Pool record text (current, quoted)

> Intrigue conflict. Winner gains 2 Influence and draws 1 card.

## Verdict

CHANGED - printed text differs from pool on every substantive field.

Differences (printed versus pool):
1. type line: printed "Intrigue Conflict", pool "Intrigue conflict conflict" (pool record describes a different conflict type/content).
2. rules text: printed "Your ambassador gains a Doom Mark. If successful, this card becomes a faction enhancement which reduces the cost for you to play or sponsor any card by 1 for each Inner Circle character you rotate when playing the card (including the sponsor).", pool "Intrigue conflict. Winner gains 2 Influence and draws 1 card.".

Checked and not a difference: title (Black Market) agrees.

## Proposed corrected record

```json
{"id":"conf_black_market","type":"INTRIGUE CONFLICT","text":"Your ambassador gains a Doom Mark. If successful, this card becomes a faction enhancement which reduces the cost for you to play or sponsor any card by 1 for each Inner Circle character you rotate when playing the card (including the sponsor)."}
```
