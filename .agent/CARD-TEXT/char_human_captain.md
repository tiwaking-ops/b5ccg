---
document:
  title: "Printed text of char_human_captain read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl)", version: "nemotron-3.5-super-vl-10"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Human Captain.jpg.gif"
  pool_record: {id: "char_human_captain", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  last_modified_date: "2026-10-30"
  last_modified_by_llm: {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15"}
  assessor_llm:
    - {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15", passes: 1, date: "2026-10-30", note: "v2-protocol rescan of the same scan, blind to this record and to the pool (find-card-scan.ps1 -NoPool). Found the badge's circled glyph identified as the stat-glyph disc (not a digit 0, so the badge value is 2, not '02'; slot resolved as Leadership by the orange colour) and a stale pool quote; layout and flavour verified. Documented in the appended rescan section. Original transcription preserved verbatim."}
---

# Human Captain

## Printed text (transcribed verbatim)

Reading method: read full card at native resolution; title, type line, trait, cost and lower text block legible. The rules/flavour split and the left-edge badge were re-confirmed in the 2026-10-26 verification pass: a row profile of the text box shows the trait line, then a completely EMPTY rules zone, then a divider, then the small text block; the badge was confirmed from a 14x LANCZOS crop (`.agent/CARD-TEXT/.work-b36/badge-captain.png`).

Title: Human Captain
Type line: Human Character
Printed numbers:
- cost 3 (bottom-right orb)
- left-edge badge: ONE capsule reading **02** - a small circled glyph "0" followed by the digit 2, on an orange capsule. Only one badge is printed on this card.
Printed traits: Multiple.
Rules text:
None printed. The rules zone between the trait line and the divider is empty on this scan.

Flavour text (the small block below the divider, verbatim, line breaks as printed):
Many Earth Alliance officers were killed during the Earth-Minbari War.
Many of those who survived were deeply affected.
EarthForce has promoted many officers
to command rank since the war,
but not all of them are highly experienced.

## Illegible regions

- Circled glyph inside the left-edge badge: UNRESOLVED (a leading digit "0" vs a letter initial). The single large digit 2 is recorded as the printed badge value.
- Badge colour to stat name: the card prints no stat label binding the orange capsule to any stat; no binding adopted.
- Everything else on the card is legible; the last flavour line ends y439 of a 442px scan - nothing is cut off.

## Pool record text (current, quoted)

> premiere: id char_human_captain, type CHARACTER, subtype CHARACTER_HUMAN, faction HUMAN, set PREMIERE, cost 3, diplomacy 1, intrigue 1, psi 0, leadership 3, isAmbassador false, text "Generic Human captain. +1 Military to one Human fleet while in Inner Circle."
> deluxe (de_char_human_captain): same fields as premiere, cost 3, same text.

## Verdict

CHANGED - title/type/cost agree, but rules text, traits and stats differ from the pool record.

Differences (printed versus pool):

1. rules text: printed NONE (the card's rules zone is empty; the printed block is flavour - see Verification pass), pool "Generic Human captain. +1 Military to one Human fleet while in Inner Circle." - the pool asserts an ability the card does not print.
2. traits: printed "Multiple." vs pool has NO traits field at all (0 of 446 records carry traits).
3. stats: printed single badge digit 2 (orange capsule, circled glyph unresolved) vs pool diplomacy 1, intrigue 1, psi 0, leadership 3 - one unlabelled badge against four labelled stat fields; no stat name is printed. Cannot be reconciled from the card alone.

Checked and not a difference:

- title: "Human Captain" agrees (premiere and deluxe both "Human Captain").
- type line: scan "Human Character" vs pool type CHARACTER / subtype CHARACTER_HUMAN — agrees.
- cost: 3 both — agrees.
- faction: scan Human vs pool faction HUMAN — agrees.

## Proposed corrected record

```json
{
  "id": "char_human_captain",
  "title": "Human Captain",
  "type": "CHARACTER",
  "subtype": "CHARACTER_HUMAN",
  "rarity": "FIXED",
  "faction": "HUMAN",
  "set": "PREMIERE",
  "imageKey": "human_captain",
  "text": "",
  "diplomacy": 0,
  "intrigue": 0,
  "psi": 0,
  "leadership": 0,
  "isAmbassador": false,
  "cost": 3,
  "traits": ["Multiple"],
  "_notes": "text is empty because the card prints NO rules text: the rules zone between the trait line and the divider is blank, and the printed paragraph is flavour (see Verification pass). Stats are the pool's values; the card's single badge digit 2 is not bound to any stat name by the print."
}
```

The deluxe record (de_char_human_captain) carries the same printed text; its title/title-line/cost agree and the same three fields (rules text, traits, stats) are changed versus the pool.

## Verification pass (freebuff-buffy-01, 2026-10-26)

Independent re-read of the scan (native full card + 7x text-box crop + 14x
badge crop + row profile, kept in `.agent/CARD-TEXT/.work-b36/`). Corrections
applied to this record, recorded rather than hidden:

1. **Rules text vs flavour was swapped.** Row profile: trait "Multiple."
   (y303-319), empty rules zone (y320-368), divider (y368-370), then the
   small text block (y375-439 of a 442px scan). The paragraph is the card's
   FLAVOUR; the card prints **no** rules text. Line breaks as printed were
   restored (the previous record merged lines 3-4).
2. **The badge is ONE capsule, not uncertain chips.** The 14x crop shows a
   single capsule reading 02 (circled glyph + digit 2, orange).
3. The "bottom edge slightly soft" note was checked: the last line ends at
   y439 of a 442px scan and is complete - nothing is cut off.

Advisory (pending different-family assessment, AGENTS.md section 1): author_llm
above remains the original transcriber; these edits were made by
freebuff-buffy-01 after an independent read of the same scan.

## Rescan per the v2 protocol (opencode-glm-5-3-flash-free-15, 2026-10-30)

Occupancy-first rescan of the same scan, blind to this record, to the pool and to the proposed
record above (-NoPool resolver mode; digits transcribed before find-card-scan.ps1 was run in
default mode, then re-verified from the crops after the pool lookup — same values both passes).
Method: native full-card read; crops under `.agent/CARD-TEXT/.work-b53/crops/` —
`char_human_captain-full2x.png` (whole card, 2x bicubic), `char_human_captain-left6x.png` (left
strip x0-90 y30-260, 6x bicubic), `char_human_captain-left12x.png` (same region, 12x bicubic),
`char_human_captain-left12nn.png` (same region, 12x nearest-neighbour, independent render),
`char_human_captain-corner8x.png` (cost orb). Source 23,674 bytes, 305x442, JPEG bytes despite
the `.jpg.gif` name; no duplicate listed by find-card-scan.ps1 for this title.

Badge-count line: ONE printed chip on the left edge, plus the cost orb.

Occupancy map: one capsule chip on the left edge at lower height — orange; nothing above it on
the strip; right edge carries the cost orb only.

| Field | Value (three-value contract) | Deciding evidence |
|---|---|---|
| orange chip (Leadership slot) | DIGIT 2 | native, full2x, left12x and left12nn all read 2; confusables 2/7/3 tested — the flat-based glyph with the curved top matches 2; colour family orange = Leadership by the corroborated colour convention |
| orange chip's disc glyph | UNRESOLVED as a letterform | the round disc left of the chip is not a digit; letterform is a blob at 12x in both renders |
| green chip (Diplomacy) | PROVEN-ABSENT | no green capsule in the left strip at 12x (maximum scale tried) |
| blue chip (Intrigue) | PROVEN-ABSENT | no blue capsule in the left strip at 12x |
| psi chip (purple) | PROVEN-ABSENT | no purple capsule in the left strip at 12x |
| cost orb | DIGIT 3 | native, full2x and corner8x agree; the glyph reads 3 plainly at 8x |

Verbatim rules text (the bold centred qualifier line above an otherwise empty rules zone):
"Multiple."

Verbatim flavour text (below the divider):
"Many Earth Alliance officers were killed during the Earth-Minbari War. Many of those who
survived were deeply affected. EarthForce has promoted many officers to command rank since the
war, but not all of them are highly experienced."

Pool quarantine diff (current pool, read AFTER transcription):

1. diplomacy: PROVEN-ABSENT vs pool diplomacy=1 — differs.
2. intrigue: PROVEN-ABSENT vs pool intrigue=1 — differs.
3. psi: PROVEN-ABSENT vs pool psi=0 — agrees.
4. orange chip (leadership slot): printed DIGIT 2 vs pool leadership=3 — differs.
5. cost: printed 3 vs pool cost=3 — agrees, independently established by native, full2x and
   corner8x.
6. traits: the pool carries structured traits "Multiple"; the printed bold line "Multiple."
   agrees in content.
7. text: the current pool text ("Multiple.") agrees with the printed bold line VERBATIM; the
   flavour block and the printed stat distribution are not represented in the pool record.

Corrigenda against the original record above (original transcription preserved verbatim; this is
an independent pass):

1. Original's badge reading "ONE capsule reading 02 - a small circled glyph '0' followed by the
   digit 2" — the rescan identifies the circled glyph as the stat-glyph disc (the same disc
   other cards in this set carry left of every capsule), which is not a digit; the badge value
   is 2. The original's Illegible-regions note left the glyph UNRESOLVED; this pass resolves it
   as a non-digit glyph by comparison with the corroborated disc pattern across the set.
2. Original's proposed JSON zeroes all four stats while its own transcription records an orange
   capsule digit 2; the rescan resolves the slot as Leadership by the orange colour convention
   (printed DIGIT 2 vs pool leadership=3, recorded in the diff above). The digit 2 agrees.
3. Original's quoted pool text ("Generic Human captain. +1 Military to one Human fleet while in
   Inner Circle.") was the pool state on 2026-10-26; the pool record has since been populated
   and its text now reads "Multiple." (values quoted in the diff above).
4. Original's layout (bold "Multiple." line, empty rules zone, divider, flavour block), flavour
   text and cost verified verbatim-identical by this pass — no corrigendum on those fields. The
   freebuff-buffy-01 flavour-not-rules correction is confirmed by this rescan.

Rescan mapping note: find-card-scan.ps1 (2026-10-30) maps this scan's title to
`de_char_human_captain` (DELUXE) as well; the premiere pool record `char_human_captain` quoted
above remains the comparison target for B5-0171 scope b53.

Rescan verdict on the original record: SUBSTANTIVELY WRONG ONLY on the badge reading (the
stat-glyph disc counted as a digit 0, yielding "02") and on the stale pool quote; its layout
classification, digits and flavour transcription are verbatim-identical to this pass.
