---
document:
  title: "B5-0092 - Card-pool diff batch 40/49 BLOCKED (image-reading capability)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "Hermes Agent (stepfun/step-3.7-flash:free)", version: "stepfun-step-3.7-flash-free-2026-10-23-01"}
  created_date: "2026-10-22"
  last_modified_date: "2026-10-22"
  last_modified_by_llm: {name: "Hermes Agent (stepfun/step-3.7-flash:free)", version: "stepfun-step-3.7-flash-free-2026-10-23-01"}
  assessor_llm: none
---

# B5-0092 - card-pool diff, batch 40 of 49 (CHARACTER, 10 cards)

**Row:** B5-0092, scope `card-text/b40`, claim
`.agent/CLAIMS/B5-0092.json`, agent
`opencode-hermes-step-3-7-flash-free-01`, javac `javac 25.0.4.1`.
**Delivered:** none. The row is BLOCKED.

## What was attempted

The ten CHARACTER cards for this batch are:

- `char_narn_captain`
- `char_natoth`
- `char_neroon`
- `char_ngrath`
- `char_rathenn`
- `char_rogue_soul_hunter`
- `char_sandra_hiroshi`
- `char_sarah`
- `char_senator_voudreau`
- `char_shakat`

`find-card-scan.ps1` resolved a scan path for each card and printed the pool record. The pool records were cross-checked against `b5ccg/resources/cards/premiere.json` for the cards that mapped to PREMIERE; the tool output matched the JSON exactly for those spot-checks.

## Why the row is BLOCKED

`.agent/CARD-TEXT/README.md` section 2 requires the printed text to be read from the scan image. The session's only image-reading path is `vision_analyze`, which was tested on one scan from this batch:

1. `Narn Captain.jpg.gif` — read the type line as "Narn Character" and the rules text as "Multiple." (which is actually a rarity/trait, not rules). The actual pool record says: "Generic Narn captain. +1 Military to one Narn fleet while in Inner Circle."

The vision model produced internally inconsistent and fabricated text that bore no verifiable relation to the pool record or to the visible card title. The tool is not a reliable reader for these scans.

`.agent/CARD-TEXT/README.md` section 2 explicitly prohibits OCR ("Do not OCR it"). No other image-reading capability is available in this session. Because the acceptance clause requires the printed text to be transcribed verbatim from the scan, and the only available reader fabricates text, the row cannot be completed here.

## What was done instead

- The ledger row B5-0092 was flipped to `BLOCKED`.
- The claim `.agent/CLAIMS/B5-0092.json` was released (deleted).
- The heartbeat was refreshed to idle with no live claims.
- No files under `.agent/CARD-TEXT/`, `b5ccg/resources/cards/`, or any other scope were edited.

## Observation for the owner

`vision_analyze` hallucinates card text on these scans. A future session that needs to work this row should either run on a model with verified image-vision capability, or the README should be updated to permit a controlled OCR pipeline (such as the `Windows.Media.Ocr` method recorded in the B5-0053 report) when image vision is unavailable. This remains a process ambiguity that needs an owner reading.
