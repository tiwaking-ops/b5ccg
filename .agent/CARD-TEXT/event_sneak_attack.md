---
document:
  title: "Printed text of event_sneak_attack read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Sneak Attack.jpg.gif"
  pool_record: {id: "event_sneak_attack", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Sneak Attack

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Sneak Attack
Type line: Event
Printed numbers: none (no digits printed on the card)
Printed traits: none printed (no traits line on the card)
Rules text:
Play at the same time you rotate one of your fleets to support a conflict. Apply influence equal to the cost of another player's fleet. Rotate that fleet for no effect.

Flavour text:
The element of surprise is one of the most sought after advantages in any military campaign. The result can range from catching an enemy out of position, to utterly devastating a surprised and exposed target.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play before a conflict. The opponent cannot play Event cards in response to this conflict.

## Verdict

CHANGED - the printed text is a fleet-rotation-timed influence application that rotates another player's fleet; the pool text describes a pre-conflict play that blocks the opponent's Event responses. Unrelated mechanics.

Differences (printed versus pool):

1. title: printed "Sneak Attack", pool (not carried in text, type=EVENT). Agrees.
2. type line: printed "Event", pool type=EVENT. Agrees.
3. text: printed "Play at the same time you rotate one of your fleets to support a conflict. Apply influence equal to the cost of another player's fleet. Rotate that fleet for no effect.", pool "Play before a conflict. The opponent cannot play Event cards in response to this conflict." DIFFERS.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.
5. play timing: printed timing ("at the same time you rotate one of your fleets") differs from pool timing ("Play before a conflict"). DIFFERS.

Checked and not a difference: title, type line, cost.

## Proposed corrected record

```json
{
  "id": "event_sneak_attack",
  "title": "Sneak Attack",
  "type": "EVENT",
  "cost": null,
  "text": "Play at the same time you rotate one of your fleets to support a conflict. Apply influence equal to the cost of another player's fleet. Rotate that fleet for no effect.",
  "traits": []
}
```
