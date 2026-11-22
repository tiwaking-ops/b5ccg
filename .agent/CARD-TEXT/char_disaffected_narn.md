---
document:
  title: "Printed text of char_disaffected_narn read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "Buffy (Freebuff)", version: "buffy-desktop-fast-2026-10-26"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Disaffected Narn.jpg.gif  (30,478 bytes)"
  pool_record: {id: "char_disaffected_narn", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  supersedes:
    - {author_llm: "opencode-mimo-v2-6-flash-free-01", version: "mimo-v2.6-flash-free", date: "2026-10-23", basis: "LlamaParse OCR, not an image read", note: "earlier record for this card replaced by this one; this reading is a direct image read, and the earlier provenance is preserved here rather than overwritten"}
---

# Disaffected Narn

## Printed text (transcribed verbatim)

Reading method: the scan path was resolved with `.agent/tools/find-card-scan.ps1`. The scan was read
as an image at native size (305x441). No cropping was needed: the badge, cost bubble, rules text and
flavour are legible at native size, and the rules text was re-read line by line against the three
sister cards of this batch, which print the same template with a different faction word. No OCR was
used.

Title: Disaffected Narn
Type line: Neutral Character
Printed numbers: ability badge green "2" (Diplomacy, top of the art frame's left edge); the rules
text prints "1" and "2" exactly as transcribed below. No blue (Intrigue), purple (Psi) or orange
(Leadership) badge is printed. Influence cost bubble orange "6" (lower right).
Printed traits: "Multiple." (first word of the rules box, standing alone as a qualifier).

Rules text:
Multiple. Each player may only have 1 Disaffected Narn in play. While Disaffected Narn is a member of your Inner Circle, you may sponsor Narn characters at normal (instead of double) influence cost. If you use this ability, you cannot apply any other cost reduction.

Flavour text:
After a century of oppression, the Narn intend to never again be subjugated by another power. Some have carried this too far, campaigning for revenge and conquest. Without many sympathizers, the Narn may find themselves without allies.

## Illegible regions

- None. Title, type line, the "Multiple." qualifier, all rules text, the flavour block, the green
  "2" badge and the "6" cost bubble were read.
- Uninterpreted (legible but not adopted as any value): the small coin-shaped emblem left of the
  ability badge.
- Note for the rewrite row: the earlier record for this card recorded the final rules clause as
  "any other card reduction" and flagged that word as unresolved by OCR. This direct read resolves
  it: the card prints "any other cost reduction", the same wording as its three sister cards.

## Pool record text (current, quoted)

Premiere record (the canonical id `char_disaffected_narn`):
> ```json
> {"id":"char_disaffected_narn","title":"Disaffected Narn","type":"CHARACTER","subtype":"CHARACTER_NEUTRAL","rarity":"RARE","faction":"NEUTRAL","set":"PREMIERE","imageKey":"disaffected_narn","text":"May be recruited by any non-Narn faction. While in Inner Circle, cancel 1 Influence gain of the Narn player each round.","diplomacy":3,"intrigue":3,"psi":0,"leadership":1,"isAmbassador":false,"cost":6}
> ```

Deluxe record (`de_char_disaffected_narn`):
> ```json
> {"id":"de_char_disaffected_narn","title":"Disaffected Narn","type":"CHARACTER","subtype":"CHARACTER_NEUTRAL","rarity":"RARE","faction":"NEUTRAL","set":"DELUXE","imageKey":"disaffected_narn","text":"May be recruited by any non-Narn faction. While in Inner Circle, cancel 1 Influence gain of the Narn player each round. (Deluxe major change: now also adds +1 Military to one fleet vs. Narn.)","diplomacy":3,"intrigue":3,"psi":0,"leadership":2,"isAmbassador":false,"cost":6}
> ```

## Verdict

CHANGED — the rules text and three ability ratings differ from the pool records.

Differences (printed versus pool):

1. text: printed "Multiple. Each player may only have 1 Disaffected Narn in play. While Disaffected
   Narn is a member of your Inner Circle, you may sponsor Narn characters at normal (instead of
   double) influence cost. If you use this ability, you cannot apply any other cost reduction.",
   pool "May be recruited by any non-Narn faction. While in Inner Circle, cancel 1 Influence gain of
   the Narn player each round." (premiere); the deluxe record carries that same pool text plus a
   parenthetical "(Deluxe major change: now also adds +1 Military to one fleet vs. Narn.)" that is
   NOT printed on this card.
2. diplomacy: printed 2 (green badge), pool 3 (both records).
3. intrigue: printed 0 — no blue (Intrigue) badge is printed, and `RB:I/anatomy-of-a-card`
   (`BABYLON5_CCG_RULEBOOK.md` line 160) makes an unlisted ability zero — pool 3 (both records).
4. leadership: printed 0 — no orange (Leadership) badge, same rule — pool 1 (premiere), 2 (deluxe).
5. traits: printed "Multiple." exists; the pool has no `traits` field at all, so it is
   unrepresented.

Checked and not a difference: title ("Disaffected Narn"), type/faction ("Neutral Character" =
CHARACTER/NEUTRAL), cost (printed 6 = pool 6, both records), psi (printed 0 = pool 0, both records),
isAmbassador (no ambassador marking printed; pool false). Rarity is not printed on the card face and
was not compared.

Interpretation note (advisory): mapping a printed badge to a stat follows the rulebook's own colour
and position key (`RB:I/anatomy-of-a-card`).

## Proposed corrected record

```json
{"id":"char_disaffected_narn","title":"Disaffected Narn","type":"CHARACTER","subtype":"CHARACTER_NEUTRAL","rarity":"RARE","faction":"NEUTRAL","set":"PREMIERE","imageKey":"disaffected_narn","text":"Multiple. Each player may only have 1 Disaffected Narn in play. While Disaffected Narn is a member of your Inner Circle, you may sponsor Narn characters at normal (instead of double) influence cost. If you use this ability, you cannot apply any other cost reduction.","diplomacy":2,"intrigue":0,"psi":0,"leadership":0,"isAmbassador":false,"cost":6,"traits":["Multiple"]}
```

The same values apply to `de_char_disaffected_narn` (set DELUXE), whose printed text carries no
"(Deluxe ...)" parenthetical. The proposed record is a **proposal**: the rewrite row decides what is
applied, and it is a separate claim on `resources`.
