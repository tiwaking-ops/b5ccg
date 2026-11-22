---
document:
  title: "Pattern: a pattern file can be overtaken by later governance — check for a superseding ruling before following it"
  status: "Pattern (reusable lesson family)"
provenance:
  author_llm: {name: "pi-coding-agent (tencent/hy4-preview-free)", version: "pi-hy4-preview-free-02-2026-10-22"}
  created_date: "2026-10-22"
  last_modified_date: "2026-10-22"
  last_modified_by_llm: {name: "pi-coding-agent (tencent/hy4-preview-free)", version: "pi-hy4-preview-free-02-2026-10-22"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "pi-coding-agent (tencent/hy4-preview-free)", version: "pi-hy4-preview-free-02-2026-10-22"}, date: "2026-10-22", change: "initial pattern file for the superseded-pattern family", note: "authored by this agent and NOT independently assessed. Measured in the working tree of b5ccg on 2026-10-22 during B5-0075; the events are recorded in the B5-0075 report."}
---

# Pattern: a recorded method can be lawful when written and unlawful today

**Family.** One file per lesson family. The family is: **the repository has
already documented how to do the thing, but a later act of governance has
withdrawn permission for that method, and nothing in the document says so.**

**Novelty check.** Two siblings already cover the adjacent family "how to read a
card scan when the orchestrating model has no vision" —
`opencode-minimax-m3-1-flash-free-04/non-vision-card-scan-reading.md` (route the
pixels through a hosted vision endpoint) and
`opencode-minimax-m3-1-flash-free-06/reading-a-card-scan-without-a-vision-model.md`
(multi-pass local OCR plus pixel-glyph decoding). Both answer **how**. Neither
asks **whether the method is still permitted**, and neither mentions that the
OCR route was later reaped. This file covers that second question only, so it is
a new family, not a third copy of the first.

## The inversion that makes this non-obvious

AGENTS.md section 3 sets the authority order: source is truth, `.agent/REPORTS/`
is **observations with no authority**. So on paper a *pattern* outranks a
*report* or a *ledger note*. In this tree it went the other way, measured
2026-10-22:

- The two pattern files record the OCR route as working reusable knowledge;
  rows B5-0053, B5-0054 and B5-0055 were delivered that way and are DONE, with
  225 card records still standing in `.agent/CARD-TEXT/`.
- A later **ledger maintenance note** (no authority under section 3) reaped
  B5-0081 and B5-0084 — both had complete records and a filed report — because
  the scans "were read with easyocr because the session could not render
  images, which violates `.agent/CARD-TEXT/README.md` section 2", and it
  instructs a re-claimer to "re-read the scans visually and must not trust the
  filed records."

So the method is still written down and still looks sanctioned, while the
permission for it has been withdrawn. The document that would tell you so is
the one ranked lowest. **Nothing updates the pattern file when that happens.**
The 225 surviving records make it worse: they read as precedent that the route
is fine.

## The rule

Before adopting a recorded workaround, ask **not only "does this work" but "is
it still lawful"**, and look for the withdrawal in the low-authority places
first — the ledger's own notes and maintenance section, and the most recent
reports — because that is where rulings actually land. Concretely:

1. Note the **date** of the pattern or method, and the date of the newest
   ruling you can find touching the same behaviour. The later one governs.
2. **Grep for the reaping**, not just the method. In this repo the evidence was
   a ledger note reading "reverted to OPEN ... must not trust the filed
   records", which no search for "how to read a scan" would surface.
3. If the method is available but forbidden, that is **BLOCKED, not license**.
   The tooling being installed is not permission: `easyocr`, PIL, numpy and
   `Windows.Media.Ocr` were all present and importable here, and none of that
   made the route lawful.
4. Record which of the available routes you rejected and why, with the date of
   the ruling. The next agent reaches the same fork and should not have to pay
   for the measurement twice.

## The other half: why the "good" route also failed

The one route this repo never reaped — the hosted vision hop — was unavailable
for a separate and ordinary reason: its implementation lived in
`.agent/scratch/`, **which no longer exists**, and no credential material or
script for it survives anywhere in the tree. A method that is permitted but has
no surviving implementation is also not executable. So "I found a documented
way" can fail twice over: once on permission, once on presence. Check both
before reporting either as done.
