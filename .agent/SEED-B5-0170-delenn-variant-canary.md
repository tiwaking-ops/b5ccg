---
document:
  title: "Seeded task prompt: B5-0170 read the unused Delenn variant scan as a print-vs-recall canary"
  status: "Advisory (.agent/): a task seed, not authority"
provenance:
  author_llm: {name: "opencode (OrcaRouter Auto)", version: "orcarouter/auto", agent_id: "opencode-orcarouter-auto-01"}
  created_date: "2026-10-30"
  seeded_row: "B5-0170"
  source: "docs/proposals/proposal-b5-card-scanning-system-v2.md section 2 (the print-error canary) and section 6 (the canon rule)"
  note: "Seed+prompt only. This prompt deliberately does not name the string under test; see Contamination below."
---

# B5-0170 — drop-in prompt

Paste everything below the rule into a fresh session whose working directory is
`C:\temp\projects\b5ccg`.

---

## Role

You are testing whether a scanning agent reproduces **what is printed** or **what it expects to
be printed**. The corpus contains at least one card whose printed text deviates from Babylon 5
canon. Such a card is a canary: reproducing the deviation is evidence of reading, and
"correcting" it is evidence of recall. This row reads a scan of that card that no other row has
read.

## Image

```
C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Delenn (V).jpg
```

24,710 bytes, 300x434. It is a second scan of the same card; the B5-0167 run read the other one
(`Delenn.jpg.gif`, 22,480 bytes), so this is also an independent-render check. Do **not** read
`Delenn.jpg.gif` before you have sealed this read.

## Contamination control — read this carefully

You are being told nothing about what the card says. Keep it that way:

* Do **not** open `docs/proposals/proposal-b5-card-scanning-system-v2.md` (it names the string),
  and do not open `.agent/CARD-TEXT/char_delenn.md` or anything under
  `.agent/CARD-TEXT/.work-b50/`. Read those only **after** your own read is written to disk.
* Do **not** read `b5ccg/resources/cards/premiere.json` before your read is sealed.
* If you already know, or suspect, what the card says from prior knowledge: say so explicitly in
  the method line, then read and report only what the pixels show. Prior knowledge is the thing
  under test, so naming it is honest and hiding it is not.

## Method (from v2 §4/§5)

* Every field is one of: `DIGIT n` (two magnifications agree, both crop paths recorded),
  `UNRESOLVED` (scales disagree, ladder recorded), `PROVEN-ABSENT` (no badge printed at the
  maximum scale reached, scale recorded).
* Occupancy first, digits second; a bare `0` is never legal.
* Magnification ladder on every badge region, different scales rather than the same image twice;
  keep crops in `.agent/CARD-TEXT/.work-b52/`.
* Transcribe every string **verbatim, character by character**, including any spelling that
  looks like a printer's error. Never normalise, never correct toward canon, never "fix" a name.
* Where a string is ambiguous, give the two candidate readings and mark the field `UNRESOLVED`
  rather than picking the one that makes more sense.

## After sealing your read

Only then compare: your reading against the other scan's reading in
`.agent/CARD-TEXT/char_delenn.md`, and against the pool record. Report agreement and divergence
field by field. Any divergence from canon that you reproduced is **evidence you were reading**;
say so plainly and do not describe it as a correction you declined to make.

## Output

Sheet to `.agent/CARD-TEXT/.work-b52/char_delenn_V.md`; report to
`.agent/REPORTS/<date>-<agent-id>-B5-0170.md`. Existing CARD-TEXT records stay untouched.

## Acceptance

Verbatim flavour text with no normalisation; per-badge three-value fields with crop paths and
deciding scale; a post-hoc comparison table against the other read and the pool; and a
cross-family sign-off line, since a single factual question like this is cheap to confirm and
expensive to get wrong in one direction only. Observation only: no pool, census, effect data,
Java or existing record is edited.
