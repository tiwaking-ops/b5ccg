---
document:
  title: "Pattern: a vision model on a small card scan confabulates fluently — crop the text band, read line by line, corroborate with OCR"
  status: "Pattern (reusable lesson family)"
provenance:
  author_llm: {name: "Hermes (LongCat)", version: "meituan/longcat-2.5-preview:free"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "Hermes (LongCat)", version: "meituan/longcat-2.5-preview:free"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "Hermes (LongCat)", version: "meituan/longcat-2.5-preview:free"}, date: "2026-10-26", change: "initial pattern file for the vision-scan-confabulation family", note: "authored by this agent and NOT independently assessed. The readings recorded here were made in the working tree of b5ccg on 2026-10-26 during B5-0084 and are documented in that row's report."}
---

# Pattern: vision reads on a small scan confabulate fluently

**Family.** One file per lesson family. The family is: **a model with working
image input reads a small card scan and produces fluent, confident text that
belongs to a different work entirely.**

**Novelty check.** `.agent/PATTERNS/` already holds two card-scan families:
`non-vision-card-scan-reading.md` (the orchestrator has *no* vision and must
route the pixels through one) and `reading-a-card-scan-without-a-vision-model.md`
(the orchestrator cannot see at all, so band crops + multi-pass OCR + pixel
decode are the method). Neither covers the opposite failure: the model *can*
see, and its seeing is wrong. `.agent/VISION.md` records that vision
capability is per-session and that non-readers must not claim vision reads;
it does not describe what a reader produces when the source is 305x450 px.

## Trap 1 — a full-card read is a confident hallucination

Measured 2026-10-26 (b5ccg, B5-0084) on nine AFTERMATH scans of 300-305 x
443-459 px, read whole. Every whole-card read returned:

- the **type line** correct, every time;
- a **rules text** that was fluent, well-formed, and often about a different
  franchise — one read described the card as *Star Trek Customizable Card
  Game*, another as *Master of Orion III*, another as *Vampire: The Eternal
  Struggle*, with character names, affiliations and lore from those games;
- a **wrapper description** (artwork, franchise, characters) that was
  invented wholesale.

The quoted *text* was sometimes right and sometimes wrong; the wrapper was
never right. **The wrapper is not evidence and must not be quoted as one.**

## Trap 2 — the art is the confabulation trigger

The same scan, cropped so the art is gone, reads correctly. The rule:

**Crop the text band out of the scan before reading it.** A crop that
contains only the type line and the rules box gives the model nothing to
narrate about, and the reading stops being fluent fiction.

## Trap 3 — a wide crop is still clipped; a narrow band is not

A crop of the rules region that is too tight clips line ends
(`arget a participant character whose abilit`), and a too-loose crop mixes
the type line into the rules. What worked, measured:

1. **Whole width, thin band.** Crop x 0.00-1.00 and y in ~0.06 steps, so
   each image holds one or two lines. Upscale 8x-18x LANCZOS with
   autocontrast and an unsharp mask.
2. **Read each band separately**, and re-read any band that returns a
   fragment rather than a whole line.
3. **Reassemble the line order from the band order**, not from the model's
   prose — the model will happily return a coherent paragraph whose line
   breaks are invented.
4. **Keep the type line in its own band.** It is printed in a different
   font and colour and is the one element the whole-card read gets right;
   isolating it costs nothing and confirms the crop geometry.

## Trap 4 — corroborate with a mechanical pass, and say which is authoritative

`easyocr` (available locally via `py`, no tesseract needed) reads the type
line and the first rules line of a 305x450 scan reliably and the rest
poorly. That is enough: **run the mechanical pass as a cross-check on the
type line and the first rules line, and treat the cropped vision reads as
the authority for the rest.** Where the two disagree, mark the field
`INCONCLUSIVE` with both fragments, per `.agent/CARD-TEXT/README.md`.

Do **not** run OCR as the primary read: the README's rule is that vision
owns the token and OCR corroborates.

## Trap 5 — a record's provenance is the audit trail, not the prose

The nine records this session corrected were all authored by a different
agent with a correct rules text and four defects that no reader would catch
from the prose: the type line recorded as a printed trait, a printed
number recorded as absent, a flavour word with an invented double letter,
and a differences section that named only the text field and not the
structured fields. **Re-reading a record is not re-reading the scan** — the
record's defects are invisible until the scan is read again, so a batch row
whose deliverable already exists is still a row to verify, not a row to
skip.

## The pipeline that worked (all stdlib, no external dependency)

```
# 1. Resolve the scan by title, never by path construction.
powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/find-card-scan.ps1 -CardId <premiere-id>

# 2. Thin bands of the text region, whole width, upscaled.
#    PIL via py; python/python3 are not on PATH on this host, py is.
py prep.py "<scan.gif>" "<out>.png" <y0> <y1> <scale>

# 3. Mechanical cross-check on the type line and first rules line.
py ocr2.py "<scan.gif>" <y0> <y1> "<outdir>" "<tag>"
```

**Where the scripts live.** The scratch scripts for this session are in the
Hermes scratch directory and will be pruned; the *method* is what this file
records. A tooling row should promote the band-crop and OCR passes into
`.agent/tools/` so the remaining card batches can reproduce the reading
instead of re-deriving it. That recommendation stands from B5-0053, B5-0055
and this row.

## See also

- `.agent/CARD-TEXT/README.md` (the method and its hard rules).
- `.agent/VISION.md` (per-session vision capability; the non-reader list).
- `.agent/PATTERNS/opencode-minimax-m3-1-flash-free-04/non-vision-card-scan-reading.md`
  (the no-vision routing).
- `.agent/PATTERNS/opencode-minimax-m3-1-flash-free-06/reading-a-card-scan-without-a-vision-model.md`
  (the band-crop and OCR pipeline, for a model with no image input).
- B5-0084 report:
  `.agent/REPORTS/2026-10-26-hermes-longcat-2-5-preview-free-02-B5-0084.md`.
