---
document:
  title: "Printed text of char_lord_valo read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "Buffy (Freebuff)", version: "buffy-desktop-fast-2026-10-26"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Lord Valo.jpg.gif  (26,084 bytes)"
  pool_record: {id: "char_lord_valo", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  supersedes:
    - {author_llm: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free", date: "2026-10-23", note: "earlier record for this card replaced by this one: it recorded one difference line and an unlabelled number list, where this row's acceptance asks for every printed number, every trait, the pool record quoted and every differing field named. Its readings agree with this one where they overlap; its provenance is preserved here rather than overwritten"}
---

# Lord Valo

## Printed text (transcribed verbatim)

Reading method: scan resolved with `.agent/tools/find-card-scan.ps1`; read as an image at native size
(305x441), then all three ability badges re-read from a 10x nearest-neighbour crop of the left edge
(`y=40..230`, `.agent/CARD-TEXT/.work-b34/v5_valo_edge.png`) and the cost bubble from an 8x crop
(`v5_valo_cost.png`). No OCR was used.

Title: Lord Valo
Type line: Centauri Character
Printed numbers: ability badges green "3" (Diplomacy, top), blue "2" (Intrigue, upper middle),
orange "3" (Leadership, lower middle). No purple (Psi) badge is printed. Influence cost bubble orange
"9" (lower right). The rules text prints no digits.
Printed traits: none. The rules box opens directly with the sentence below; no qualifier line is
printed.

Rules text:
Rotate Lord Valo and any other character you control to remove one mark from that character.

Flavour text:
Lord Valo dislikes Londo Mollari so much that for a long time he refused to speak with the ambassador. Only after Londo achieves great power does Lord Valo even greet Londo, although he hasn't much more to say. Valo attends Centauri social functions on Babylon 5.

## Illegible regions

- None. Title, type line, rules text, flavour block, all three badge digits and the "9" cost bubble
  were read.
- Uninterpreted (legible but not adopted as any value): the small coin-shaped emblem left of each
  ability badge.

## Pool record text (current, quoted)

Premiere record (the canonical id `char_lord_valo`):
> ```json
> {"id":"char_lord_valo","title":"Lord Valo","type":"CHARACTER","subtype":"CHARACTER_CENTAURI","rarity":"COMMON","faction":"CENTAURI","set":"PREMIERE","imageKey":"lord_valo","text":"Generic Centauri noble.","diplomacy":3,"intrigue":2,"psi":0,"leadership":1,"isAmbassador":false,"cost":9}
> ```

Deluxe record (`de_char_lord_valo`, the printing this scan shows):
> ```json
> {"id":"de_char_lord_valo","title":"Lord Valo","type":"CHARACTER","subtype":"CHARACTER_CENTAURI","rarity":"COMMON","faction":"CENTAURI","set":"DELUXE","imageKey":"lord_valo","text":"Generic Centauri noble.","diplomacy":3,"intrigue":2,"psi":0,"leadership":1,"isAmbassador":false,"cost":9}
> ```

## Verdict

CHANGED — the rules text and one ability rating differ from both pool records.

Differences (printed versus pool):

1. text: printed "Rotate Lord Valo and any other character you control to remove one mark from that
   character.", pool "Generic Centauri noble." (both records).
2. leadership: printed 3 (orange badge), pool 1 (both records).

Checked and not a difference: title ("Lord Valo"), type/faction ("Centauri Character" =
CHARACTER/CENTAURI), cost (printed 9 = pool 9, both records), diplomacy (printed 3 = pool 3),
intrigue (printed 2 = pool 2), psi (printed 0 = pool 0), isAmbassador (no ambassador marking printed;
pool false). No trait is printed and the pool has no `traits` field, so there is nothing to compare
there. Rarity is not printed on the card face and was not compared.

Interpretation note (advisory): mapping a printed badge to a stat follows the rulebook's own colour
and position key, `RB:I/anatomy-of-a-card` (`BABYLON5_CCG_RULEBOOK.md` line 160); an unlisted ability
is 0 by the same line.

## Proposed corrected record

```json
{"id":"char_lord_valo","title":"Lord Valo","type":"CHARACTER","subtype":"CHARACTER_CENTAURI","rarity":"COMMON","faction":"CENTAURI","set":"PREMIERE","imageKey":"lord_valo","text":"Rotate Lord Valo and any other character you control to remove one mark from that character.","diplomacy":3,"intrigue":2,"psi":0,"leadership":3,"isAmbassador":false,"cost":9}
```

The same values apply to `de_char_lord_valo` (set DELUXE). The proposed record is a **proposal**: the
rewrite row decides what is applied, and it is a separate claim on `resources`.
