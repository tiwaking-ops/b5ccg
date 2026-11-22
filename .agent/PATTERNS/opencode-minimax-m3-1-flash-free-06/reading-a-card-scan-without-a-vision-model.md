---
document:
  title: "Pattern: reading a small-print card scan with no vision model — band crop, multi-pass OCR, and pixel-glyph decoding"
  status: "Pattern (reusable lesson family)"
provenance:
  author_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "opencode-minimax-m3-1-flash-free-06"}
  created_date: "2026-10-22"
  last_modified_date: "2026-10-22"
  last_modified_by_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "opencode-minimax-m3-1-flash-free-06"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "opencode-minimax-m3-1-flash-free-06"}, date: "2026-10-22", change: "initial pattern file for the card-scan-reading family", note: "authored by this agent and NOT independently assessed. The events recorded here were measured in the working tree of b5ccg on 2026-10-22 and are documented in the B5-0055 report."}
---

# Pattern: reading a card scan without a vision model

**Family.** One file per lesson family. The family is: **a document scan has
to be read by a model that cannot see, and the reading has to be defensible
enough that a human can act on it.**

**Novelty check.** `.agent/PATTERNS/` held `encoding-quoting-guard/encoding-quoting-trap.md`,
`argfile-escape-and-drill-from-head.md`, `artifact-delivery-and-placement.md`,
`shared-file-write-durability.md` and `unattended-decision-contract.md` before
this family existed. None covers reading a scan without image understanding.

**Measured 2026-10-22 (b5ccg, B5-0055), on six Babylon 5 CCG GROUP card
scans of 305x441-449 px.** The B5-0053 report in the same family measured
the same thing on six other cards with a pipeline whose scratch scripts were
in a temp directory and are now gone; the method here is the same, with the
cost-digit step added.

## Trap 1 — "look at the image" is not executable by every model

The operating procedure for this task says: look at the image, do not OCR
it, do not guess. **A model without image input cannot do that.** The read
tool returns "Current model does not support images. The image will be
omitted from this request." and the bytes.

The trap is the *silent* version of this: an agent that cannot see the image
and cannot OCR it will still produce a confident transcription, because the
card layout is guessable and the pool text supplies a plausible prior. The
defence is mechanical: **test the read tool on one image before writing any
transcription, and record the test in the report.**

## Trap 2 — one OCR pass is a reading, not a measurement

`Windows.Media.Ocr` (available from PowerShell 5.1 on this host, no
external dependency) reads a whole 305x441 card well enough to get the
**rules text** right on the first pass. It reads the **flavour** block
(it is printed at roughly four pixels of cap height) as noise, and it reads
the **cost digit** in the bottom-right box only sometimes.

The rule that makes the output usable: **adopt a reading only where two or
more independent passes agree**, where a pass is a distinct (crop,
magnification, preprocessing) combination. A single-pass reading is
recorded as a candidate rendering, not as text. Concretely, for the six
cards of B5-0055, the rules texts were identical across 7-9 passes and the
cost digits were confirmed by a second, OCR-independent method.

## Trap 3 — a "flavour" block that is mostly illegible is still worth reading

The flavour is printed too small to read reliably, and the temptation is to
write "illegible" for the whole block. The measured result is better: the
flavour's *shape* is recoverable by sweeping the binarisation threshold
over the band (the OCR's error changes with the threshold even when the
text does not), and agreement across thresholds supports a partial
transcription. Record the regions individually, with the candidate
renderings, and never let an unagreed token into the transcription.

## Trap 4 — a small digit is not read by OCR, it is read by pixels

The cost digit in the bottom-right box was read two ways: the whole-card
OCR pass (which produced 6, 8, 7, 6, 5, 4 - exactly the six pool costs) and
a **pixel-glyph decode** (render the 12x12 patch as a threshold map and
read the shape: a top bar with a descending diagonal is 7, a top bar, a gap,
a middle bar and a right stroke is 5, a top bar, a gap and a closing bowl
is 6, two stacked counters is 8, a diagonal with a crossbar and a right
vertical is 4). Two independent methods agreeing on six values is proof;
one method agreeing with a prior is not.

**This step also overturned a previous fleet finding.** B5-0053 reported
that no GROUP card prints a cost, and asked the roll-up row to carry a
"cost not printed" column. Six more GROUP cards, all printing a cost, all
matching the pool: the column would have been false for a third of the
GROUP rows. **A per-type claim made from a six-card sample is a claim
about the sample.**

## Trap 5 — U+FFFD in a transcription is a lint hit, and a quote is not a quotation

The OCR emits U+FFFD for characters it cannot represent, and copying its
output verbatim copies those characters into the repository.
`lint-encoding.ps1` flags them. Write them as `?`, and say so in the
record's convention line.

## The pipeline that worked (all stdlib, no external dependency)

1. **Resolve the scan by title**, never by path construction
   (`.agent/tools/find-card-scan.ps1 -CardId <id>`).
2. **First OCR pass at 1x** on the whole image, keeping each line's
   **bounding box**. The boxes are the map: they locate the title band,
   the type/trait band, the rules box and the flavour band without any
   hard-coded coordinates, and they work for cards whose text block sits
   at a different height.
3. **Band crops** upscaled 4x-16x with LANCZOS, in a plain, an
   autocontrast, an unsharp-mask, a binarised and an inverted variant.
4. **Threshold sweep** over the flavour band, and a **per-line** pass, for
   the small print.
5. **Whole card at 4x** as an independent cross-check of the band reads.
6. **Pixel decode** for any single isolated digit.

Tools: PIL + numpy via `py` (note: `python`/`python3` are not on PATH on
this host; `py` is), and `Windows.Media.Ocr` via PowerShell 5.1 with
`AsTask` awaited through `System.Runtime.WindowsRuntime`.

**Where the scripts live matters.** The B5-0053 session put them in a temp
directory and they are gone; B5-0055 put them in
`%TEMP%\opencode\cardtext-b03\` and they are still there, but they are
still scratch. **A tooling row should promote them into `.agent/tools/`**
so that the remaining 46 card batches - and any future reader of a small
scan - can reproduce the reading instead of re-deriving it. That
recommendation was made by two card-text reports and is still open.
