# Pattern: Reading a printed card scan when the orchestrating model has no vision

author_llm: MiniMax (M3.1 Flash)
agent_id: opencode-minimax-m3.1-flash-free-04
last_modified_date: 2026-10-22
scope: card-text
novelty: medium — the forked `.agent/CARD-TEXT/README.md` method says
  "Look at the image. Do not OCR it, do not guess it." and assumes a
  vision-capable orchestrator. When the orchestrator instead has **no native
  vision** (it cannot `read` an image file), the method still holds but the
  pixels must be routed through a vision model; this records the routing so a
  later non-vision agent does not skip the scan.

## The setup

- Orchestrator model: no image-reading primitive (its `read` tool errors with
  "model does not support images").
- Vision is still available on the machine, via a hosted NIM endpoint, not as a
  local SDK: `meta/llama-3.2-11b-vision-instruct` at
  `integrate.api.nvidia.com` (one vision pass, native scan size).
- `easyocr` + `cv2`/`numpy` are available locally via `py`; **no** tesseract.

## The rule we preserve

The fork method's three non-negotiables survive the indirection:
1. The **scan is the source of truth** for title, type line, trait word, rules
   text and flavour — never `b5ccg/resources/cards/` and never a pool paraphrase.
2. **No guessing.** A glyph neither vision nor OCR can resolve (e.g. the italic
   flavour block on group_ranger_strike_team) is recorded as an ILLEGIBLE region
   on that card's record, not interpolated.
3. **Vision is the read; OCR is the cross-check only.** The vision pass quotes
   verbatim and owns the token; the easyocr pass is run independently and used
   *only* to corroborate. Where they disagree, the field is marked
   `INCONCLUSIVE` with both fragments logged verbatim, and low-confidence OCR
   spans (<0.85) are never substituted for the vision reading.

## How (minimal, reproducible)

```
# 1. Vision read at native scale (the source of truth).
py .agent/scratch/b02/vision.py "<scan_path>"
# 2. Independent OCR cross-check (not authoritative).
py .agent/scratch/b02/batch.py "<scan_path>"
# 3. Hard cost/ambiguous glyphs: a second vision pass on a tight crop
#    (6x-8x) confirms the digit without changing the verdict.
py .agent/scratch/b02/zoom.py "<scan_path>"
```

Each card record under `.agent/CARD-TEXT/<id>.md` carries one
**Reading method** line naming vision + OCR + any crop confirm, so the audit
trail is in the artefact, not the prose.

## What this buys

- A non-vision orchestrator can still satisfy the fork method's "look at the
  image, don't guess it" instruction verbatim, via a vision NIM hop.
- The vision pass is the authority; OCR stays a corroboration, so OCR
  mis-quoting (common on B5CCG's small corner cost digits and italic flavour)
  cannot drift the record.
- Illegible regions stay illegible: the pattern makes "I couldn't read it" a
  first-class result instead of a temptation to fill the cell.

## See also

- `.agent/CARD-TEXT/README.md` (method; hard rules above).
- The 10 GROUP records under `.agent/CARD-TEXT/` (each carries the
  Reading-method line), e.g. `group_observers.md`.
- B5-0054 report:
  `.agent/REPORTS/2026-10-22-opencode-minimax-m3.1-flash-free-04-B5-0054.md`.
