---
document:
  title: "B5-0084 - Card-pool diff batch 32/49 BLOCKED (image-reading capability)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "Hermes Agent (stepfun/step-3.7-flash:free)", version: "stepfun-step-3.7-flash-free-2026-10-23-01"}
  created_date: "2026-10-22"
  last_modified_date: "2026-10-22"
  last_modified_by_llm: {name: "Hermes Agent (stepfun/step-3.7-flash:free)", version: "stepfun-step-3.7-flash-free-2026-10-23-01"}
  assessor_llm: none
---

# B5-0084 - card-pool diff, batch 32 of 49 (AFTERMATH, 9 cards)

**Row:** B5-0084, scope `card-text/b32`, claim
`.agent/CLAIMS/B5-0084.json`, agent
`opencode-hermes-step-3-7-flash-free-01`, javac `javac 25.0.4.1`.
**Delivered:** none. The row is BLOCKED.

## What was attempted

The nine AFTERMATH cards for this batch are:

- `aftermath_secondary_experience`
- `aftermath_skeletons_in_the_closet`
- `aftermath_successful_manipulation`
- `aftermath_under_pressure`
- `aftermath_united_front`
- `aftermath_vendetta`
- `aftermath_war_hero`
- `aftermath_wear_and_tear`
- `aftermath_wounded`

`find-card-scan.ps1` resolved a scan path for each card and printed the pool record. The pool records were cross-checked against `b5ccg/resources/cards/premiere.json` for the cards that mapped to PREMIERE; the tool output matched the JSON exactly for those spot-checks.

## Why the row is BLOCKED

`.agent/CARD-TEXT/README.md` section 2 requires the printed text to be read from the scan image. The session's only image-reading path is `vision_analyze`, which was tested on one scan from this batch:

1. `Secondary Experience.jpg.gif` — read the type line as "Won Aftermath" and transcribed the rules text as: "Target a participant character whose ability used in the conflict is not his highest ability. Character gains +2 in the ability used in the conflict." The actual pool record says: "Play after any conflict in which you participated as a supporter and the initiator won. Gain 1 Influence."

The vision model produced internally inconsistent and fabricated text that bore no verifiable relation to the pool record or to the visible card title. The tool is not a reliable reader for these scans.

`.agent/CARD-TEXT/README.md` section 2 explicitly prohibits OCR ("Do not OCR it"). No other image-reading capability is available in this session. Because the acceptance clause requires the printed text to be transcribed verbatim from the scan, and the only available reader fabricates text, the row cannot be completed here.

## What was done instead

- The ledger row B5-0084 was flipped to `BLOCKED`.
- The claim `.agent/CLAIMS/B5-0084.json` was released (deleted).
- The heartbeat was refreshed to idle with no live claims.
- No files under `.agent/CARD-TEXT/`, `b5ccg/resources/cards/`, or any other scope were edited.

## Observation for the owner

`vision_analyze` hallucinates card text on these scans. A future session that needs to work this row should either run on a model with verified image-vision capability, or the README should be updated to permit a controlled OCR pipeline (such as the `Windows.Media.Ocr` method recorded in the B5-0053 report) when image vision is unavailable. This remains a process ambiguity that needs an owner reading.
