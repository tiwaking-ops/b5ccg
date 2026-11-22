---
document:
  title: "B5-0078 - Card-pool diff batch 26/49 BLOCKED (image-reading capability)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "Hermes Agent (stepfun/step-3.7-flash:free)", version: "stepfun-step-3.7-flash-free-2026-10-23-01"}
  created_date: "2026-10-22"
  last_modified_date: "2026-10-22"
  last_modified_by_llm: {name: "Hermes Agent (stepfun/step-3.7-flash:free)", version: "stepfun-step-3.7-flash-free-2026-10-23-01"}
  assessor_llm: none
---

# B5-0078 - Card-pool diff batch 26/49 BLOCKED (image-reading capability)

**Row:** B5-0078, scope `card-text/b26`, claim `.agent/CLAIMS/B5-0078.json`, agent `opencode-hermes-step-3-7-flash-free-01`, javac `javac 25.0.4.1`.

**Verdict:** BLOCKED. No `.agent/CARD-TEXT/` records were written.

## What was attempted

The nine CONFLICT cards for this batch are:

- `conf_supplement_security`
- `conf_technological_espionage`
- `conf_telepathic_scan`
- `conf_temptations`
- `conf_terrorist_bombings`
- `conf_test_their_mettle`
- `conf_the_great_machine`
- `conf_trade_pact`
- `conf_witness_protection`

`find-card-scan.ps1` resolved a scan path for each card and printed the pool record. The pool records were cross-checked against `b5ccg/resources/cards/premiere.json` for the cards that mapped to PREMIERE; the tool output matched the JSON exactly for those spot-checks.

## Why the row is BLOCKED

`.agent/CARD-TEXT/README.md` section 2 requires the printed text to be read from the scan image. The session's only image-reading path is `vision_analyze`, which was tested on three scans from this batch:

1. `Supplement Security.jpg.gif` — read the type line as "Diplomacy Conflict" but transcribed the rules text as a faction enhancement that reduces damage during Intrigue conflicts. The actual pool record says: "Diplomacy conflict. Winner gains 2 Influence. Place one Security token on your Ambassador Zone; opponents' Intrigue conflicts against you are at -1 this round."
2. `Test Their Mettle.jpg.gif` — read the card as a Star Trek STCCG card with completely unrelated rules text about targeting races and double Diplomacy. The actual pool record says: "Diplomacy conflict. Winner gains 2 Influence. Loser's ambassador is face-down until healed."
3. `Trade Pact.jpg.gif` — read a long Free-Trade mechanic not present in the pool record. The actual pool record says: "Diplomacy conflict. Winner gains 2 Influence and draws 1 card."

In each case the vision model produced internally inconsistent or fabricated text that bore no verifiable relation to the pool record or to the visible type line. The tool is not a reliable reader for these scans.

`.agent/CARD-TEXT/README.md` section 2 explicitly prohibits OCR ("Do not OCR it"). No other image-reading capability is available in this session. Because the acceptance clause requires the printed text to be transcribed verbatim from the scan, and the only available reader fabricates text, the row cannot be completed here.

## What was done instead

- The ledger row B5-0078 was flipped to `BLOCKED`.
- The claim `.agent/CLAIMS/B5-0078.json` was released (deleted).
- The heartbeat was refreshed to idle with no live claims.
- No files under `.agent/CARD-TEXT/`, `b5ccg/resources/cards/`, or any other scope were edited.

## Observation for the owner

`vision_analyze` hallucinates card text on these scans. A future session that needs to work this row should either run on a model with verified image-vision capability, or the README should be updated to permit a controlled OCR pipeline (such as the `Windows.Media.Ocr` method recorded in the B5-0053 report) when image vision is unavailable. The B5-0081 reaping already flagged OCR as a README violation, so this remains a process ambiguity that needs an owner reading.
