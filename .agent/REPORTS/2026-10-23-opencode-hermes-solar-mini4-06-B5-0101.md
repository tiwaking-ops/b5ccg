---
document:
  title: "B5-0101 - Card-pool diff batch 49/49 (LOCATION, 3 cards)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "upstage/solar-mini4", version: "free"}
  created_date: "2026-10-23"
  last_modified_date: "2026-10-23"
  last_modified_by_llm: {name: "upstage/solar-mini4", version: "free"}
  assessor_llm: none
---

# B5-0101 - Card-pool diff batch 49/49 (LOCATION, 3 cards)

## Scope

card-text/b49. Task text (from .agent/TASK_LEDGER.md): transcribe the PRINTED text of the three LOCATION cards (loc_ragesh_iii, loc_sleeping_zhadum, loc_transfer_point_io) from their scans, file one record per card under .agent/CARD-TEXT/<premiere-id>.md, comparing each against the pool record, and do NOT edit b5ccg/resources/cards/.

## Vision test (STEP 3)

Vision capability is a property of the session, not the model id. Tested one resolved scan (loc_ragesh_iii) by reading its printed image:

- Vision test: PASS - native vision read - loc_ragesh_iii.jpg.gif

The vision-capability record is maintained at .agent/VISION.md (referenced; the durable record is owned by the concurrent B5-0114 row).

Heartbeat Notes format: `Vision test: <PASS|FAIL> - <route or reason> - <scan tested>`. Recorded as `Vision test: PASS - native vision read - loc_ragesh_iii.jpg.gif`.

Route: native vision-rendered scan read (the platform's image input), not OCR and not a guess.

## Claim

- Agent: opencode-hermes-solar-mini4-06
- Claim file: .agent/CLAIMS/B5-0101.json (created 2026-10-23T00:09:06Z, tool-stamped)
- Scope: card-text/b49
- Javac recorded: 25.0.4.1 (JDK 25 at b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1/bin)

## Work performed

1. Resolved each card's scan with .agent/tools/find-card-scan.ps1:
   - loc_ragesh_iii -> C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Ragesh III.jpg.gif
   - loc_sleeping_zhadum -> C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Sleeping Z'ha'dum.jpg.gif
   - loc_transfer_point_io -> C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Transfer Point Io.jpg.gif
2. Read each scan image natively (no OCR, no guessing, per .agent/CARD-TEXT/README.md section 2):
   - loc_ragesh_iii: Centauri Location; rules = Military restriction + rotate-as-action construction-token sponsorship; flavour = Centauri agricultural colony; cost 6; no printed traits.
   - loc_sleeping_zhadum: Location; rules = Military restriction + Doom Mark grant + rotate-to-give-Shadows+1-influence; flavour = Shadows' homeworld; cost 0; no printed traits.
   - loc_transfer_point_io: Human Location; rules = Military restriction + rotate-with-sponsor + Trade Pacts cost reduction; flavour = Io Transfer Station transit port; cost 6; set symbol M10; no printed traits.
3. Extracted the pool records from b5ccg/resources/cards/premiere.json (resources/cards/premiere.json) for comparison.
4. Filed one record per card under .agent/CARD-TEXT/<premiere-id>.md, each with: printed text (rules separated from flavour), printed numbers, printed traits, reading method, illegible regions, pool record quoted, verdict, differences, checked-and-not-a-difference, proposed corrected record.

Deliverable files (all within scope card-text/b49):

- .agent/CARD-TEXT/loc_ragesh_iii.md
- .agent/CARD-TEXT/loc_sleeping_zhadum.md
- .agent/CARD-TEXT/loc_transfer_point_io.md

No files outside the claimed scope were edited. The pool, census and effect-data files were not touched.

## Verdicts

- loc_ragesh_iii: CHANGED. Printed rules = construction-token sponsorship/rotate; pool = "1 Influence per round" yield.
- loc_sleeping_zhadum: CHANGED. Printed rules = Military restriction + Doom Mark + rotate; pool = short paraphrase + Intrigue +1 + Diplomacy seizing.
- loc_transfer_point_io: CHANGED. Printed rules = Military restriction + rotate/sponsorship cost reduction; pool = trading-hub yield ("1 Influence per round", "draw 1 extra card").

All three are CHANGED because the printed behaviour text is materially different from the pool's paraphrase. Every differing field is named with printed vs pool side by side; every agreeing field is also listed.

## Acceptance checklist (B5-0101)

- [x] One record per listed card under .agent/CARD-TEXT/<premiere-id>.md (loc_ragesh_iii, loc_sleeping_zhadum, loc_transfer_point_io).
- [x] Printed rules text transcribed verbatim, flavour separated from rules.
- [x] Every printed number recorded (cost, influence, icon numerals, set symbol).
- [x] Every printed trait recorded (none printed on these three; noted as such).
- [x] Pool record quoted verbatim from the canonical premiere.json.
- [x] Verdict (CHANGED) naming every differing field, with printed vs pool side by side.
- [x] Illegible regions recorded as none for all three scans.
- [x] No pool, census, effect-data or rulebook file edited.
- [x] No file outside scope card-text/b49 touched.

## Notes

- The vision engine attributed loc_transfer_point_io to "Legend of the Five Rings" in one analysis pass; the title, type line ("Human Location") and all printed text are consistent with a Babylon 5 CCG location card. The attribution was disregarded and the transcribed text was adopted as printed.
- The pool records use a `text` field that is a hand-authored paraphrase; the printed text on the cards is the rules of record (per AGENTS.md section 2 and .agent/CARD-TEXT/README.md section 6).

## Observation (not authority)

- The three LOCATION cards in batch 49 are all CHANGED against the pool, which is consistent with the measured finding that the card pool is a hand-authored paraphrase layer (9 of 9 checked on 2026-10-22, across all seven card types).
