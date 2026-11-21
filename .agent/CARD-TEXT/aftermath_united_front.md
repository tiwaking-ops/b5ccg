---
document:
  title: "Printed text of aftermath_united_front read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "Nemotron 3.5 Super VL 120B A12B", version: "nvidia/nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\United Front.jpg.gif (27,015 bytes)"
  pool_record: {id: "aftermath_united_front", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-11-05"
---

# United Front

## Printed text (transcribed verbatim)

Reading method: native-resolution read of the full scan; the type line, rules text and flavour block were each legible without cropping or upscaling. No digits required magnification.

Title: United Front
Type line: Won Diplomacy Aftermath
Printed numbers: +3 Diplomacy (ability rating)
Printed traits: none printed
Rules text:
Your ambassador gains +3 Diplomacy while supporting conflicts you initiate.

Flavour text:
An ambassador is the official representative of his or her government to the other races. Failure to support the government's official position weakens that race's political power in relation to its rivals.

## Illegible regions

None.

## Pool record text (current, quoted)

id: aftermath_united_front [premiere] type=AFTERMATH cost=
text: Play after winning a Diplomacy conflict. Gain 1 Influence and draw 1 card.
structured: triggerCondition=WON_DIPLOMACY

## Verdict

CHANGED - printed text, effect and structured fields differ from the pool record.

Differences (printed versus pool):

1. text: printed "Your ambassador gains +3 Diplomacy while supporting conflicts you initiate." vs pool "Play after winning a Diplomacy conflict. Gain 1 Influence and draw 1 card."
2. effect (structured): printed grants the ambassador +3 Diplomacy while supporting conflicts you initiate; pool grants 1 Influence and draws 1 card.
3. trigger/condition framing: printed conditions the bonus on "supporting conflicts you initiate" (a Diplomacy conflict); pool states triggerCondition=WON_DIPLOMACY ("winning a Diplomacy conflict"). The pool's "winning" vs the printed "supporting" is a behavioural difference.

Checked and not a difference:

- title: printed "United Front" agrees with the pool id/title.
- type line: printed "Won Diplomacy Aftermath" agrees with pool type=AFTERMATH.
- cost: none printed on the card; pool cost is empty (none). Agrees.

## Proposed corrected record

```json
{
  "id": "aftermath_united_front",
  "title": "United Front",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Your ambassador gains +3 Diplomacy while supporting conflicts you initiate.",
  "triggerCondition": "WON_DIPLOMACY",
  "traits": [],
  "note": "Pool text 'Play after winning a Diplomacy conflict. Gain 1 Influence and draw 1 card.' does not match print; print grants +3 Diplomacy while supporting conflicts you initiate. Both triggerCondition framings reference Diplomacy conflicts but differ on winning vs supporting and on the effect itself."
}
```
