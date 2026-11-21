---
document:
  title: "Deluxe scan observation — de_event_accident (Accident)"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "Buffy (Freebuff)", version: "not disclosed", agent_id: "freebuff-buffy-20261031-deluxe-01"}
  source_image: "C:\\temp\\projects\\b5ccg\\verify-images\\deluxe\\de_event_accident.jpg"
  extracted_date: "2026-10-31"
  method_line: "LlamaParse agentic tier (version latest) with the card-format custom prompt from .agent/REPORTS/2026-10-31-opencode-inkling-llamaparse-card-scan.md section 5; raw response sealed at b5ccg/scratch/deluxe-scan-raw/de_event_accident.json. Digit readings independently re-read from the image at two crops and two scales; stages executed: 0, 1, 2, 3, 5, 6, 7; -NoPool: yes"
  last_modified_date: "2026-10-31"
  last_modified_by_llm: {name: "Buffy (Freebuff)", version: "not disclosed"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "Buffy (Freebuff)", version: "not disclosed"}, date: "2026-10-31", change: "this observation", note: "one model family produced the parse re-read and the pixel re-read; no different-family assessment ran, so per AGENTS.md section 1 no assessor entry is claimed."}
    - {author_llm: {name: "Buffy (Freebuff)", version: "not disclosed"}, agent_id: "freebuff-buffy-20261031-assess-01", date: "2026-10-31", row: "B5-0181", change: "withdrew the claim that the final flavour word reads 'consequences': the word is now UNRESOLVED. Also unassessed."}
---

# Accident

Reading method: 24,543-byte JPEG, 305x447 px. LlamaParse agentic tier produced the
regional markdown; every printed value below was then re-read directly from the
image. Digits were checked at two crops and two scales (NEAREST 8x narrow origin,
LANCZOS 3x wider origin). Crop files live in `b5ccg/scratch/deluxe-scan-crops/`.

Re-read under B5-0181, after the word below was queried: the final flavour line was
cropped to its own row band (`y=433..447` and `y=436..447`) and read at LANCZOS 14x,
LANCZOS 18x, BICUBIC 18x and NEAREST 24x, from two crop origins, and the region was
also profiled by column-ink counts at thresholds 120/140/160. Those crops are in
`b5ccg/scratch/b5181/`. The re-read did **not** reproduce a legible word.

Type: **Event**

Stat bubbles: not applicable — the type line names an Event. The 8x left-column
crop shows no circles of any colour: **PROVEN-ABSENT** at 8x for Diplomacy,
Intrigue, Psi and Leadership, and no Military bubble either.

Effect / rules text (verbatim, line breaks preserved):

```
Target one character or fleet.
Target suffers 1 point of damage.
```

Flavor text (verbatim):

```
Although highly advanced technology is required to ply the spaceways,
equipment is still subject to the fundamental laws of physics.
Parts do break down, sometimes unexpectedly.
The wrong part malfunctioning at the wrong time
can have disastrous [UNRESOLVED word — see below]
```

Cost / Influence (lower-right orange circle): **DIGIT 3**. The 3x wide LANCZOS
crop and the 8x narrow NEAREST crop show the same circle and the same digit.

Bottom icon / text: **UNRESOLVED**. LlamaParse reported `[icon: star]`; no star or
extra bottom-right line resolved at native resolution or in either cost crop.

Parse/pixel disagreement on the final flavour word — **UNRESOLVED** (corrected
2026-10-31 under B5-0181). LlamaParse transcribed the word as `corsequences`; the
raw response is `b5ccg/scratch/deluxe-scan-raw/de_event_accident.json`, where the
form appears twice.

This observation originally recorded that word as `consequences`, on the strength
of a LANCZOS 10x crop, and called `corsequences` a parser artefact. The B5-0181
re-read could not sustain that. The word sits in a text block about 6 px tall; at
LANCZOS 14x it reads plausibly as `consequences`, at LANCZOS/BICUBIC 18x the third
glyph is ambiguous between `n` and `r`, and the 1:1 ASCII dump is mush. Column-width
arithmetic straddles both candidates: using the same line's own words for scale
(`can` 10 px / 3 glyphs, `disastrous` 43 px / 10 glyphs), a 13-character
`consequences.` and a 14-character `corsequences.` are about 4 px apart, which is
inside the error of that estimate.

So the honest label is UNRESOLVED: the print cannot be settled either way from a
305x447 JPEG, and neither the parse's spelling nor a canon-corrected `consequences`
may be recorded as the card's text. Nothing is corrected toward canon.

Unresolved fields:

- bottom icon / text: UNRESOLVED. Only the cost circle resolved in the bottom-right
  region.
- final flavour word: UNRESOLVED. Candidates `consequences` (parse-independent
  reading) and `corsequences` (parser output); ladder tried is named above.

Canary / print-error check (proposal v2 §6): no misspelling is established on the
print. Whether this word is a print-error canary or a parser artefact is exactly
what UNRESOLVED means here — the two readings differ, and the pixels do not break
the tie. Recording it as a canary would invent a print error; recording it as an
artefact would invent a correct print.

## Pool comparison (second pass, after the transcription above was sealed)

Deployed record: `b5ccg/resources/cards/deluxe.json`, id `de_event_accident`. The
resolver was used only in `-NoPool` mode.

- `title`: pool `Accident`, printed `Accident`. Agrees.
- `type` / `subtype`: pool `EVENT` / `EVENT`, printed type line `Event`. Agrees.
- `text`: pool `Target one character or fleet. Target suffers 1 point of damage.`
vs printed, character for character. Agrees.
- **`cost`: the pool record carries no `cost` field at all, while the card prints
`3` in the lower-right orange circle.** The absence is not `PROVEN-ABSENT` on the
card; it is an absent field in the data.

Verdict: **CHANGED**. Differing field: `cost` (printed 3, absent from the pool record). Title, type and rules text all agree. The unresolved flavour word is not a comparison field for this verdict and plays no part in it.

Independent assessment status: OUTSTANDING (per AGENTS.md §1 — a different model
family must assess; same-family self-assessment is prohibited).
