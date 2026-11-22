---
document:
  title: "Printed text of char_disaffected_minbari read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "Buffy (Freebuff)", version: "buffy-desktop-fast-2026-10-26"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Disaffected Minbari.jpg.gif  (32,128 bytes)"
  pool_record: {id: "char_disaffected_minbari", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  supersedes:
    - {author_llm: "opencode-mimo-v2-6-flash-free-01", version: "mimo-v2.6-flash-free", date: "2026-10-23", basis: "LlamaParse OCR, not an image read", note: "earlier record for this card replaced by this one; this reading is a direct image read, and the earlier provenance is preserved here rather than overwritten"}
---

# Disaffected Minbari

## Printed text (transcribed verbatim)

Reading method: the scan path was resolved with `.agent/tools/find-card-scan.ps1`. The scan was read
as an image at native size (305x441). No cropping was needed: the badge, cost bubble, rules text and
flavour are legible at native size, and the rules text was re-read line by line against the three
sister cards of this batch, which print the same template with a different faction word. No OCR was
used.

Title: Disaffected Minbari
Type line: Neutral Character
Printed numbers: ability badge green "2" (Diplomacy, top of the art frame's left edge); the rules
text prints "1" and "2" exactly as transcribed below, and the flavour prints "1,000". No blue
(Intrigue), purple (Psi) or orange (Leadership) badge is printed. Influence cost bubble orange "6"
(lower right).
Printed traits: "Multiple." (first word of the rules box, standing alone as a qualifier).

Rules text:
Multiple. Each player may only have 1 Disaffected Minbari in play. While Disaffected Minbari is a member of your Inner Circle, you may sponsor Minbari characters at normal (instead of double) influence cost. If you use this ability, you cannot apply any other cost reduction.

Flavour text:
Valen created 1,000 years of peace among the Minbari by laying down rigid rules, rites and traditions. But signs and portents that ancient prophecy is being fulfilled has created fear and uncertainty, reviving old hatreds and mistrusts.

## Illegible regions

- None. Title, type line, the "Multiple." qualifier, all rules text, the flavour block, the green
  "2" badge and the "6" cost bubble were read.
- Uninterpreted (legible but not adopted as any value): the small coin-shaped emblem left of the
  ability badge.

## Pool record text (current, quoted)

Premiere record (the canonical id `char_disaffected_minbari`):
> ```json
> {"id":"char_disaffected_minbari","title":"Disaffected Minbari","type":"CHARACTER","subtype":"CHARACTER_NEUTRAL","rarity":"RARE","faction":"NEUTRAL","set":"PREMIERE","imageKey":"disaffected_minbari","text":"May be recruited by any non-Minbari faction. While in Inner Circle, cancel 1 Influence gain of the Minbari player each round.","diplomacy":3,"intrigue":3,"psi":0,"leadership":1,"isAmbassador":false,"cost":6}
> ```

Deluxe record (`de_char_disaffected_minbari`):
> ```json
> {"id":"de_char_disaffected_minbari","title":"Disaffected Minbari","type":"CHARACTER","subtype":"CHARACTER_NEUTRAL","rarity":"RARE","faction":"NEUTRAL","set":"DELUXE","imageKey":"disaffected_minbari","text":"May be recruited by any non-Minbari faction. While in Inner Circle, cancel 1 Influence gain of the Minbari player each round. (Deluxe major change: now also adds +1 Psi vs. Minbari.)","diplomacy":3,"intrigue":3,"psi":2,"leadership":1,"isAmbassador":false,"cost":6}
> ```

## Verdict

CHANGED — the rules text and three ability ratings differ from the pool records.

Differences (printed versus pool):

1. text: printed "Multiple. Each player may only have 1 Disaffected Minbari in play. While
   Disaffected Minbari is a member of your Inner Circle, you may sponsor Minbari characters at
   normal (instead of double) influence cost. If you use this ability, you cannot apply any other
   cost reduction.", pool "May be recruited by any non-Minbari faction. While in Inner Circle, cancel
   1 Influence gain of the Minbari player each round." (premiere); the deluxe record carries that
   same pool text plus a parenthetical "(Deluxe major change: now also adds +1 Psi vs. Minbari.)"
   that is NOT printed on this card.
2. diplomacy: printed 2 (green badge), pool 3 (both records).
3. intrigue: printed 0 — no blue (Intrigue) badge is printed, and `RB:I/anatomy-of-a-card`
   (`BABYLON5_CCG_RULEBOOK.md` line 160) makes an unlisted ability zero — pool 3 (both records).
4. psi: printed 0 — no purple (Psi) badge, same rule — pool 0 (premiere) but 2 (deluxe).
5. leadership: printed 0 — no orange (Leadership) badge, same rule — pool 1 (both records).
6. traits: printed "Multiple." exists; the pool has no `traits` field at all, so it is
   unrepresented.

Checked and not a difference: title ("Disaffected Minbari"), type/faction ("Neutral Character" =
CHARACTER/NEUTRAL), cost (printed 6 = pool 6, both records), isAmbassador (no ambassador marking
printed; pool false). Rarity is not printed on the card face and was not compared.

Interpretation note (advisory): mapping a printed badge to a stat follows the rulebook's own colour
and position key (`RB:I/anatomy-of-a-card`).

## Proposed corrected record

```json
{"id":"char_disaffected_minbari","title":"Disaffected Minbari","type":"CHARACTER","subtype":"CHARACTER_NEUTRAL","rarity":"RARE","faction":"NEUTRAL","set":"PREMIERE","imageKey":"disaffected_minbari","text":"Multiple. Each player may only have 1 Disaffected Minbari in play. While Disaffected Minbari is a member of your Inner Circle, you may sponsor Minbari characters at normal (instead of double) influence cost. If you use this ability, you cannot apply any other cost reduction.","diplomacy":2,"intrigue":0,"psi":0,"leadership":0,"isAmbassador":false,"cost":6,"traits":["Multiple"]}
```

The same values apply to `de_char_disaffected_minbari` (set DELUXE), whose printed text carries no
"(Deluxe ...)" parenthetical — in particular the printed card does NOT carry the deluxe record's
"+1 Psi" clause. The proposed record is a **proposal**: the rewrite row decides what is applied, and
it is a separate claim on `resources`.
