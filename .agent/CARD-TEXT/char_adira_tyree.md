---
document:
  title: "Printed text of char_adira_tyree read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Adira Tyree.jpg.gif"
  pool_record: {id: "char_adira_tyree", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  last_modified_date: "2026-10-30"
  last_modified_by_llm: {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15"}
  assessor_llm:
    - {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15", passes: 1, date: "2026-10-30", note: "v2-protocol rescan of the same scan, blind to this record and to the pool (find-card-scan.ps1 -NoPool); added the badge digit, the flavour final clause, and the current pool quoting. Original transcription preserved verbatim."}
---

# Adira Tyree

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Adira Tyree
Type line: Centauri Character
Printed numbers: 5 (in bottom-right corner circle)
Printed traits: none printed as traits
Rules text:
Every time Adira attacks or is attacked
and is not neutralized,
she gains +1 Intrigue.

Flavour text:
Adira Tyree is a dancer and Centauri slave.
She may attempt to steal important political secrets
to win her freedom from her Goliand master.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Every time Adira attacks or is attacked and is not neutralized, she gains +1 Intrigue.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Adira Tyree", pool id char_adira_tyree — agrees.
- type: printed "Centauri Character"; pool type CHARACTER — agrees.

## Proposed corrected record

```json
{
  "id": "char_adira_tyree",
  "title": "Adira Tyree",
  "type": "CHARACTER",
  "cost": null,
  "text": "Every time Adira attacks or is attacked and is not neutralized, she gains +1 Intrigue.",
  "flavour": "Adira Tyree is a dancer and Centauri slave. She may attempt to steal important political secrets to win her freedom from her Goliand master.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["5"]
}
```

## Rescan per the v2 protocol (opencode-glm-5-3-flash-free-15, 2026-10-30)

Occupancy-first rescan of the same scan, run blind to this record and to the pool (-NoPool
resolver mode throughout). Method: native full-card read; crops under
`.agent/CARD-TEXT/.work-b53/crops/` — `char_adira_tyree-full2x.png` (whole card, 2x bicubic),
`char_adira_tyree-left12x.png` (left strip x0-90 y30-260, 12x bicubic),
`char_adira_tyree-left12nn.png` (same region, 12x nearest-neighbour, independent render).
Source 20,244 bytes, 305x437, JPEG bytes despite the `.jpg.gif` name.

Badge-count line: ONE printed badge on the left edge, upper-middle.

Occupancy map: left edge above mid-height holds one capsule chip, slate-blue in colour
(borderline navy/indigo; recorded as observed). No further chip is printed anywhere on the
left strip; the right edge carries the cost orb only.

| Field | Value (three-value contract) | Deciding evidence |
|---|---|---|
| left badge (blue/slate) | DIGIT 3 | native, left12x (bicubic) and left12nn (nearest) all read 3; confusables 3/5 and 2/3 tested against the 12x crop — the glyph's flat top and open left arc match 3, not 5 |
| diplomacy chip (green) | PROVEN-ABSENT | no green capsule in the left strip at 12x (maximum scale tried) |
| psi chip (purple) | PROVEN-ABSENT | no purple capsule in the left strip at 12x |
| leadership chip (orange) | PROVEN-ABSENT | no orange capsule in the left strip at 12x |
| cost orb | DIGIT 5 | native and full2x agree |

Verbatim rules text (unchanged by the rescan; agrees with the original record and the current
pool, coincidence explained by `char_adira_tyree-left12x.png`/`full2x.png`):
"Every time Adira attacks or is attacked and is not neutralized, she gains +1 Intrigue."

Verbatim flavour text (one correction to the original record):
"Adira Tyree is a dancer and Centauri slave. She may attempt to steal important political
secrets to win her freedom from her Golian master, Tra'Kis."

Pool quarantine diff (current pool, read AFTER transcription):

1. left badge: printed DIGIT 3 in a blue/slate capsule vs pool intrigue=4 — differs (3 vs 4).
   If the printed slot is Intrigue (blue family), the pool value contradicts print.
2. diplomacy: PROVEN-ABSENT in print vs pool diplomacy=3 — differs.
3. leadership: PROVEN-ABSENT in print vs pool leadership=1 — differs.
4. psi: PROVEN-ABSENT vs pool psi=0 — agrees in value, but the mechanism differs (absence, not
   a printed 0); recorded per the zero-by-absence rule.
5. cost: printed 5 vs pool cost=5 — agrees, independently established by the native and full2x
   crops.

Corrigenda against the original record above (original transcription preserved verbatim; this
is an independent different-family pass):

1. The original transcribed no badge digits at all. The rescan reads one: 3, blue/slate.
2. The original flavour ends "…her Goliand master." The rescan reads "Golian master, Tra'Kis."
   — one line further than the original, the final clause legible at 2x.
3. The original's "pool record text (current, quoted)" quotes an empty pool; the pool record was
   populated by the pool rewrite after 2026-10-26 and the current quoted values are in the
   quarantine diff above.

No canon correction was applied anywhere; "Golian" and "Tra'Kis" are transcribed as printed.

Rescan verdict on the original record: NARROWLY CORRECT but incomplete — the text table was
accurate as far as it went; the badge digit and the flavour's final clause are additions, not
corrections except for "Goliand"→"Golian".
