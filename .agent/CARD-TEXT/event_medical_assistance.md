---
document:
  title: "Printed text of event_medical_assistance read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Medical Assistance.jpg.gif"
  pool_record: {id: "event_medical_assistance", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Medical Assistance

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Medical Assistance
Type line: Event
Printed numbers: cost number "1" printed in red circle at bottom-right corner
Printed traits: none printed (no traits line on the card)
Rules text:
Target a neutralized supporting character. Treat him as an Inner Circle character until he is unneutralized.

Flavour text:
Babylon 5 has several Medlabs. Each Medlab is equipped to handle everything from emergency calls to routine exams for all species. Patients are expected to pay for treatment, although Dr. Franklin can make arrangements for the indigent.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play any time. Heal one face-down character in your Inner Circle.

## Verdict

CHANGED - the printed text reclassifies a neutralized supporting character as Inner Circle until unneutralized; the pool text heals a face-down Inner Circle character. Related domain (character recovery) but different mechanics.

Differences (printed versus pool):

1. title: printed "Medical Assistance", pool (not carried in text, type=EVENT). Agrees.
2. type line: printed "Event", pool type=EVENT. Agrees.
3. text: printed "Target a neutralized supporting character. Treat him as an Inner Circle character until he is unneutralized.", pool "Play any time. Heal one face-down character in your Inner Circle." DIFFERS.
4. cost: printed cost=1 (red circle "1" at bottom-right), pool cost= (blank). DIFFERS.
5. play timing: printed card states no "Play any time" timing, pool carries it. DIFFERS.

Checked and not a difference: title, type line.

## Proposed corrected record

```json
{
  "id": "event_medical_assistance",
  "title": "Medical Assistance",
  "type": "EVENT",
  "cost": 1,
  "text": "Target a neutralized supporting character. Treat him as an Inner Circle character until he is unneutralized.",
  "traits": []
}
```
