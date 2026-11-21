---
document:
  title: "Printed text of char_minbari_agent read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "Buffy (Freebuff)", version: "buffy-desktop-fast-2026-10-26"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Minbari Agent.jpg.gif  (22,409 bytes)"
  pool_record: {id: "char_minbari_agent", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  supersedes:
    - {author_llm: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free", date: "2026-10-23", note: "earlier record for this card replaced by this one: it recorded one difference line and an unlabelled number list, where this row's acceptance asks for every printed number, every trait, the pool record quoted and every differing field named. Its readings agree with this one where they overlap; its provenance is preserved here rather than overwritten"}
---

# Minbari Agent

## Printed text (transcribed verbatim)

Reading method: scan resolved with `.agent/tools/find-card-scan.ps1`; read as an image at native size
(305x441). No cropping was needed: the badge, cost bubble, rules text and flavour are legible at
native size. No OCR was used.

Title: Minbari Agent
Type line: Minbari Character
Printed numbers: one ability badge, blue "2" (Intrigue, upper middle of the art frame's left edge). No
green (Diplomacy), purple (Psi) or orange (Leadership) badge is printed. Influence cost bubble orange
"3" (lower right).
Printed traits: "Worker Caste.", "Multiple." (two bold qualifier lines; "Multiple." stands alone).

Rules text:
Worker Caste.
Multiple.

Flavour text:
There's an old saying among the other races: "The Minbari never tell the whole truth." That's especially true when taking into consideration the interests of the three Minbari castes, which may come into conflict.

## Illegible regions

- None. Title, type line, both trait lines, the flavour block, the blue "2" badge and the "3" cost
  bubble were read.
- Uninterpreted (legible but not adopted as any value): the small coin-shaped emblem left of the
  ability badge.

## Pool record text (current, quoted)

Premiere record (the canonical id `char_minbari_agent`):
> ```json
> {"id":"char_minbari_agent","title":"Minbari Agent","type":"CHARACTER","subtype":"CHARACTER_MINBARI","rarity":"FIXED","faction":"MINBARI","set":"PREMIERE","imageKey":"minbari_agent","text":"Generic Minbari agent.","diplomacy":1,"intrigue":2,"psi":1,"leadership":1,"isAmbassador":false,"cost":3}
> ```

Deluxe record (`de_char_minbari_agent`, the printing this scan shows):
> ```json
> {"id":"de_char_minbari_agent","title":"Minbari Agent","type":"CHARACTER","subtype":"CHARACTER_MINBARI","rarity":"FIXED","faction":"MINBARI","set":"DELUXE","imageKey":"minbari_agent","text":"Generic Minbari agent.","diplomacy":1,"intrigue":2,"psi":1,"leadership":1,"isAmbassador":false,"cost":3}
> ```

## Verdict

CHANGED — the rules text and three ability ratings differ from both pool records.

Differences (printed versus pool):

1. text: printed "Worker Caste. Multiple.", pool "Generic Minbari agent." (both records).
2. diplomacy: printed 0 — no green badge, and `RB:I/anatomy-of-a-card` (`BABYLON5_CCG_RULEBOOK.md`
   line 160) makes an unlisted ability zero — pool 1 (both records).
3. psi: printed 0 — no purple badge, same rule — pool 1 (both records).
4. leadership: printed 0 — no orange badge, same rule — pool 1 (both records).
5. traits: printed "Worker Caste." and "Multiple." exist; the pool has no `traits` field at all, so
   neither is represented.

Checked and not a difference: title ("Minbari Agent"), type/faction ("Minbari Character" =
CHARACTER/MINBARI), cost (printed 3 = pool 3, both records), intrigue (printed 2 = pool 2, both
records), isAmbassador (no ambassador marking printed; pool false). Rarity is not printed on the card
face and was not compared.

Interpretation note (advisory): mapping a printed badge to a stat follows the rulebook's own colour
and position key (`RB:I/anatomy-of-a-card`). "Multiple." is recorded as a printed trait because the
card prints it as a standalone qualifier; the rulebook's own meaning of "Multiple" is not decided
here.

## Proposed corrected record

```json
{"id":"char_minbari_agent","title":"Minbari Agent","type":"CHARACTER","subtype":"CHARACTER_MINBARI","rarity":"FIXED","faction":"MINBARI","set":"PREMIERE","imageKey":"minbari_agent","text":"Worker Caste. Multiple.","diplomacy":0,"intrigue":2,"psi":0,"leadership":0,"isAmbassador":false,"cost":3,"traits":["Worker Caste","Multiple"]}
```

The same values apply to `de_char_minbari_agent` (set DELUXE). The proposed record is a
**proposal**: the rewrite row decides what is applied, and it is a separate claim on `resources`.
