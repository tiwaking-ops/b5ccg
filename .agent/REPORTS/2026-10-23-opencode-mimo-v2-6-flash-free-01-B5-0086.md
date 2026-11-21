---
document:
  title: "B5-0086 card-text batch 34/49 - printed text transcribed for 10 CHARACTER cards"
  status: "Report"
provenance:
  author_llm: {name: "opencode-mimo-v2-6-flash-free-01", version: "mimo-v2.6-flash-free"}
  assessor_llm: none
  created_date: "2026-10-23"
  last_modified_date: "2026-10-23"
  last_modified_by_llm: {name: "opencode-mimo-v2-6-flash-free-01", version: "mimo-v2.6-flash-free"}
---

# B5-0086 - card-text batch 34/49 (CHARACTER, 10 cards)

Agent id: `opencode-mimo-v2-6-flash-free-01`. Task claimed 2026-10-22T20:29:18Z, scope
`card-text/b34`. All 10 listed cards transcribed; one record per card under
`.agent/CARD-TEXT/<premiere-id>.md`. No pool/census/effect-data file was edited.

## Cards processed

| # | Card (premiere id) | Verdict | Printed (dip/intr/psi/lead) | Pool (premiere) | Printed text summary |
|---|---|---|---|---|---|
| 1 | char_dan_randall | CHANGED | 1/0/0/0 | 2/2/0/1 | differs |
| 2 | char_delenn | CHANGED | 3/0/0/3 | 7/3/2/5 | differs |
| 3 | char_delenn_transformed | CHANGED | 8/0/0/6 | 8/3/5/6 | differs |
| 4 | char_dhaliri | CHANGED | 6/2/0/0 | 3/2/2/2 | differs |
| 5 | char_disaffected_centauri | CHANGED | 2/0/0/0 | 3/3/0/1 | differs |
| 6 | char_disaffected_human | CHANGED | 2/0/0/0 | 3/3/0/1 | differs |
| 7 | char_disaffected_minbari | CHANGED | 2/0/0/0 | 3/3/0/1 | differs |
| 8 | char_disaffected_narn | CHANGED | 2/0/0/0 | 3/3/0/1 | differs |
| 9 | char_draal | CHANGED | 0/0/0/3 | 5/2/4/3 | differs |
| 10 | char_drigo | CHANGED | 2/0/0/0 | 2/3/0/1 | differs |

All ten cards are CHANGED. The pool is a paraphrase layer and the printed cards carry different
rules text and (usually) lower ability ratings than the pool; unlisted abilities are recorded as 0
per the rulebook's card-anatomy rule (RB:II/card-anatomy, line 160). Traits are recorded as
findings (the pool has no `traits` field, 0 of 446 records); every card in this batch prints at
least one qualifier ("Religious Caste", "Grey Council Member", "Multiple", etc.).

## Digit forensics (method)

Per the settled method for this batch: bilinear upscales invent shapes and were NOT relied on;
nearest-neighbour montages at identical scale against known calibration digits (a known "1", "2",
"3") plus raw pixel dumps (`.agent/CARD-TEXT/.work-b34/pixdump.ps1`) were treated as authoritative,
with a colour-classification pass (`colorbox.ps1`, average RGB of each badge box) to confirm the
ability family. Notable corrections during this pass:
- Delenn Transformed green badge: bilinear suggested "7"; raw pixel dump shows two loops -> "8"
  (matches pool dip 8).
- Delenn Transformed orange badge: bilinear suggested "4"; raw pixel dump shows top curve + bottom
  loop -> "6" (matches pool lead 6).
- Dhaliri green badge: raw pixel dump -> "6" (pool says 3; recorded as CHANGED).
- Disaffected Narn cost bubble: LlamaParse OCR misread "6" as "2"; raw pixel dump + templated cost
  of 6 confirm "6".

## Text transcription method

Cards 1-5 in this batch (dan_randall, delenn, disaffected_centauri, delenn_transformed, dhaliri)
were transcribed by eye from the native scans. Cards 6-10 (disaffected_human, disaffected_minbari,
disaffected_narn, draal, drigo) were transcribed by LlamaParse (document OCR) and cross-checked
against the templated structure of the sister cards; LlamaParse is accurate on text but OCR'd a
single word in the Narn card ("card reduction" vs the sister cards' "cost reduction"), which is
flagged in that record's Illegible regions section for human verification.

## Verification gate

`RUN_TESTS=1 sh compile.sh` run with JDK 25 (`b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1`) and Git Bash
on PATH, from `b5ccg/`. Result: build successful (243 sources, 670 classes), 36 of 38 gate classes
passed. The 2 failures are pre-existing baseline failures recorded in docs/DECISIONS.md and unrelated
to this task:
- b5ccg.engine.HeadlessUnimplementedTextTripwire
- b5ccg.model.EffectCensusChecker
(both fail on "Vorlon Enhancement" census/engine-registry mismatch, which predates this fork). No new
failures were introduced; this task edited only Markdown under `.agent/CARD-TEXT/`.

## Scope compliance

- No edit to `b5ccg/resources/cards/`, census, or effect data.
- No new `.md` at repo root; report filed under `.agent/REPORTS/`.
- assessor_llm: none (no different-model-family assessment was performed; this report is authored
  by the same model family as the records and is not an independent assessment).

## Close-out

Claim file `.agent/CLAIMS/B5-0086.json` to be removed; heartbeat returned to idle; row flipped to
DONE via flip-ledger.ps1. Ledger row verified post-flip.
