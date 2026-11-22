---
document:
  title: "Printed text of agenda_total_war read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Total War.jpg.gif"
  pool_record: {id: "agenda_total_war", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Total War

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Total War
Type line: Agenda
Printed numbers: 2 (Diplomacy lost), +2 (Leadership gained while at war), +1 (influence on successful contested war conflict), 1 (target loses 1 influence), +1 (Military to other players' fleets)
Printed traits: none printed (no traits line on the card)
Rules text:
Your ambassador loses 2 Diplomacy and gains a Doom Mark, but gains +2 Leadership while you are at war. If a war conflict you initiate is contested but successful, you gain +1 influence and your target loses 1 influence. While opposing your conflicts or attacking your fleets, all other players' fleets gain +1 Military.

Flavour text:
War is not a zero-sum game. Some wars do not end with a victor or vanquished, but only with significant losses on both sides.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Win Condition: Have strictly more total Military than every other player. Ongoing: Your fleets gain +1 Military. You may not play Diplomacy conflict cards.
> structured: isMajorAgenda=False; winCondition=MILITARY_SUPREMACY

## Verdict

CHANGED - the printed text is an ambassador-war agenda granting Leadership and Military effects; the pool asserts a MILITARY_SUPREMACY win condition and a "may not play Diplomacy conflict cards" restriction that do not appear on the card at all.

Differences (printed versus pool):

1. title: printed "Total War", pool (not carried in text, type=AGENDA). Agrees.
2. type line: printed "Agenda", pool type=AGENDA. Agrees.
3. text: printed "Your ambassador loses 2 Diplomacy and gains a Doom Mark, but gains +2 Leadership while you are at war. If a war conflict you initiate is contested but successful, you gain +1 influence and your target loses 1 influence. While opposing your conflicts or attacking your fleets, all other players' fleets gain +1 Military.", pool "Win Condition: Have strictly more total Military than every other player. Ongoing: Your fleets gain +1 Military. You may not play Diplomacy conflict cards." DIFFERS.
4. winCondition: printed has no win condition, pool winCondition=MILITARY_SUPREMACY. DIFFERS.
5. isMajorAgenda: printed card is just "Agenda", pool isMajorAgenda=False. Agrees.
6. cost: printed cost= (none stated), pool cost= (blank). Agrees.

Checked and not a difference: title, type line, isMajorAgenda, cost.

## Proposed corrected record

```json
{
  "id": "agenda_total_war",
  "title": "Total War",
  "type": "AGENDA",
  "cost": null,
  "text": "Your ambassador loses 2 Diplomacy and gains a Doom Mark, but gains +2 Leadership while you are at war. If a war conflict you initiate is contested but successful, you gain +1 influence and your target loses 1 influence. While opposing your conflicts or attacking your fleets, all other players' fleets gain +1 Military.",
  "isMajorAgenda": false,
  "winCondition": null,
  "traits": []
}
```
