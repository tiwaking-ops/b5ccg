---
document:
  title: "Printed text of conf_alliance read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Alliance.jpg.gif"
  pool_record: {id: "conf_alliance", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Alliance

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan.

Title: Alliance
Type line: Diplomacy Conflict
Printed numbers: 1, +1, 5, 1, 5
Printed traits: Diplomacy Conflict

Rules text:
Target another race with whom you have a mutual tension of 1 and no Alliance. If successful, there is a state of Alliance between your two races. You each gain +1 influence for each 5 influence your ally has. If your two races ever go to war, the state of Alliance ends and you each lose 1 influence for each 5 influence your ally has.

Flavour text:
When forming an alliance with other races, you can never be sure on what grounds they will judge your race or its actions. The Lumati, for example, will establish an alliance only with races that practice a strict policy of evolution.

## Illegible regions

- none

## Pool record text (current, quoted)

> Diplomacy conflict. Winner gains 1 Influence. One other player may join this conflict as a supporter.

## Verdict

CHANGED - printed text differs from pool on every substantive field.

Differences (printed versus pool):
1. type line: printed "Diplomacy Conflict", pool "Diplomacy conflict conflict" (pool record describes a different conflict type/content).
2. rules text: printed "Target another race with whom you have a mutual tension of 1 and no Alliance. If successful, there is a state of Alliance between your two races. You each gain +1 influence for each 5 influence your ally has. If your two races ever go to war, the state of Alliance ends and you each lose 1 influence for each 5 influence your ally has.", pool "Diplomacy conflict. Winner gains 1 Influence. One other player may join this conflict as a supporter.".

Checked and not a difference: title (Alliance) agrees.

## Proposed corrected record

```json
{"id":"conf_alliance","type":"DIPLOMACY CONFLICT","text":"Target another race with whom you have a mutual tension of 1 and no Alliance. If successful, there is a state of Alliance between your two races. You each gain +1 influence for each 5 influence your ally has. If your two races ever go to war, the state of Alliance ends and you each lose 1 influence for each 5 influence your ally has."}
```
