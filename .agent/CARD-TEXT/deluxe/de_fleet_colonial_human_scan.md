---
document:
  title: "Deluxe scan observation — de_fleet_colonial_human (Colonial Fleet)"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "Buffy (Freebuff)", version: "not disclosed", agent_id: "freebuff-buffy-20261031-deluxe-01"}
  source_image: "C:\\temp\\projects\\b5ccg\\verify-images\\deluxe\\de_fleet_colonial_human.jpg"
  extracted_date: "2026-10-31"
  method_line: "LlamaParse agentic tier (version latest) with the card-format custom prompt from .agent/REPORTS/2026-10-31-opencode-inkling-llamaparse-card-scan.md section 5; raw response sealed at b5ccg/scratch/deluxe-scan-raw/de_fleet_colonial_human.json. Digit readings independently re-read from the image at two crops and two scales; stages executed: 0, 1, 2, 3, 5, 6, 7; -NoPool: yes (find-card-scan.ps1 -NoPool -CardId de_fleet_colonial_human resolves the scan without printing pool values)"
  last_modified_date: "2026-10-31"
  last_modified_by_llm: {name: "Buffy (Freebuff)", version: "not disclosed"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "Buffy (Freebuff)", version: "not disclosed"}, date: "2026-10-31", change: "this observation", note: "one model family (the vignette-reading author) produced both the parse and the re-read; no different-family assessment ran, so per AGENTS.md section 1 no assessor entry is claimed."}
    - {author_llm: {name: "Buffy (Freebuff)", version: "not disclosed"}, agent_id: "freebuff-buffy-20261031-assess-01", date: "2026-10-31", row: "B5-0181", change: "added the bubble-role robustness check; re-read both 4s at 12x and 24x. Also unassessed."}
---

# Colonial Fleet

Reading method: 25,955-byte JPEG, 305x436 px. LlamaParse agentic tier produced the
regional markdown; every printed value below was then re-read directly from the
image, and each digit was checked at two different crops at two different scales
(NEAREST 8x on a narrow origin, LANCZOS 3x on a wider origin). Crop files live in
`b5ccg/scratch/deluxe-scan-crops/`.

Type: **Human Fleet**

Stat bubbles — the four-bubble Character rule does not apply, because the type
line names a Fleet. The single orange Military bubble is present on the left edge
of the art frame:

- Military (orange, single): **DIGIT 4** — the 8x left-column crop shows the red
  `Military` marker with `4`, and the native-resolution read agrees. No green,
  blue or purple bubble is printed.
- Diplomacy / Intrigue / Psi / Leadership: not applicable to this card type; the
  8x left-column crop shows no such circles.

Effect / rules text (verbatim, line breaks preserved):

```
Multiple.
Can only participate
in conflicts targeting you
unless you are at war.
```

Flavor text (verbatim):

```
The Earth-Minbari War began because an Earth war cruiser,
the Prometheus, mistook the Minbari's open gunports as danger.
Under normal circumstances,
Minbari technology is far superior
and Earth ships are no match.
```

Cost / Influence (lower-right orange circle, separate from the left-edge Military
stat): **DIGIT 4**. The 3x wide LANCZOS crop and the 8x narrow NEAREST crop show
the same circle and the same digit from different origins and scales.

Bottom icon / text (separate from cost): **UNRESOLVED**. LlamaParse reported
`icon: star`; no star or extra bottom-right text resolved at native resolution or
in either cost crop. It is not recorded as present, because a parse claim alone
does not earn a value.

Unresolved fields:

- bottom icon / text: UNRESOLVED. Native read plus 3x wide and 8x narrow cost
  crops showed only the cost circle; the parse's `star` was not reproduced by the
  pixel read.

Canary / print-error check (proposal v2 §6): no misspelling or non-canon spelling
was observed in the transcribed text. Nothing was corrected toward canon.

## Pool comparison (second pass, after the transcription above was sealed)

Deployed record: `b5ccg/resources/cards/deluxe.json`, id `de_fleet_colonial_human`.
No pool value was read before the text above was written, and the resolver was
used only in `-NoPool` mode.

- `title`: pool `Colonial Fleet (Human)` vs printed `Colonial Fleet`. The printed
title carries no parenthetical.
- `type` / `subtype`: pool `FLEET` / `FLEET_HUMAN` vs printed type line
`Human Fleet`. Agrees in substance.
- **`military`: pool `2` vs printed `4`.** This is the material difference: the
deft edge Military bubble prints a 4, verified at 8x on its own crop, and the
deployed record says 2.
- `cost`: pool `4` vs printed `4`. Agrees.
- `text`: pool `Can only participate in conflicts targeting you unless you are at
war.` vs printed `Multiple.` followed by that sentence. Agrees once `Multiple.`
is read as the printed trait line, which the pool stores as `traits: ["Multiple"]`.
- `fleetClass`: pool `COLONIAL`. Not printed as a word; consistent with the title.

Verdict: **CHANGED**. Differing fields: `military` (printed 4, pool 2) and
`title` (printed `Colonial Fleet`, pool `Colonial Fleet (Human)`). Every other
printed field agrees.

Role check, added 2026-10-31 under B5-0181: this card prints **two** separate
`4`s — the left-edge bubble at about `(0,163)-(35,215)` and the lower-right circle
at about `(273,400)-(300,436)`. The finding does not depend on which of the two is
called Military. If the left-edge bubble is Military and the corner is cost, then
`military` prints 4 against a pool 2 and `cost` prints 4 against a pool 4. If the
roles are swapped, `cost` prints 4 against a pool 4 and `military` prints 4
against a pool 2. Either assignment leaves `military` contradicted by a printed 4
and `cost` agreeing, so the difference survives a mis-assigned role.

Independent assessment status: OUTSTANDING (per AGENTS.md §1 — a different model
family must assess; same-family self-assessment is prohibited).
