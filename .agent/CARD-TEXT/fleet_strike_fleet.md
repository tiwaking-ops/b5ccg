---
document:
  title: "Printed text of fleet_strike_fleet read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Strike Fleet (Narn).jpg.gif"
  pool_record: {id: "fleet_strike_fleet", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Strike Fleet

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Strike Fleet
Type line: Narn Fleet
Printed numbers: 6 (cost, red circle bottom-right)
Printed traits: Multiple
Rules text:
Nam warships are formidable opponents. They are roughly equal in technology to the Humans and Centauri, and certainly superior to lesser powers such as the Drazi, the Pak'ma'ra, or the Brakiri.

Flavour text:
None separate from the rules text block (no flavour block present).

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Narn strike force. This fleet may participate in Intrigue conflicts in addition to Military.
> structured: military=4; fleetClass=STRIKE

## Verdict

CHANGED - the printed text differs completely from the pool text; printed cost is 6 while pool cost is blank; printed traits include Multiple while pool carries no traits field; printed text describes Nam warship capabilities while pool text describes Intrigue conflict participation.

Differences (printed versus pool):

1. title: printed "Strike Fleet", pool (not carried in text, type=FLEET). Agrees.
2. type line: printed "Narn Fleet", pool type=FLEET. PARTIAL: pool type is generic FLEET while printed type line is more specific "Narn Fleet".
3. text: printed "Nam warships are formidable opponents. They are roughly equal in technology to the Humans and Centauri, and certainly superior to lesser powers such as the Drazi, the Pak'ma'ra, or the Brakiri.", pool "Narn strike force. This fleet may participate in Intrigue conflicts in addition to Military." DIFFERS.
4. cost: printed cost=6 (red circle "6" bottom-right), pool cost=blank. DIFFERS.
5. traits: printed "Multiple", pool has no traits field. DIFFERS.
6. stats: printed military=4 (from pool structure); pool military=4; fleetClass=STRIKE. PARTIAL where visible.

Checked and not a difference: title.

## Proposed corrected record

```json
{
  "id": "fleet_strike_fleet",
  "title": "Strike Fleet",
  "type": "FLEET",
  "cost": 6,
  "text": "Nam warships are formidable opponents. They are roughly equal in technology to the Humans and Centauri, and certainly superior to lesser powers such as the Drazi, the Pak'ma'ra, or the Brakiri.",
  "traits": ["Multiple"],
  "military": 4,
  "fleetClass": "STRIKE",
  "isAmbassador": false
}
```
