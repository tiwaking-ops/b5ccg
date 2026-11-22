---
document:
  title: "B5-0060 - Card-pool diff batch 8/49: Working Relationship"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL 120B)", version: "nemotron-3.5-super-vl-120b-a12b"}
  created_date: "2026-10-25"
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL 120B)", version: "nemotron-3.5-super-vl-120b-a12b"}
  assessor_llm: none
---

## Task

B5-0060 — Card-pool diff batch 8/49 (ENHANCEMENT, 1 card): transcribe the PRINTED text of `enh_working_relationship` from its scan and file one record under `.agent/CARD-TEXT/enh_working_relationship.md`, comparing against the pool record.

## Scope

card-text/b08 (one card only). No `b5ccg/resources/cards/` edit — pool rewrite is a separate gated row.

## Agent id

opencode-nemotron-super-vl-01

## Recorded javac

25.0.4.1 (staged JDK 25 at b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1, on PATH per AGENTS.md §2 / STEP 1)

## Vision capability

PASS — native route. Vision test run on `fleet_utility_human` scan
(`C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Utility Fleet (Human).jpg.gif`) per `.agent/VISION.md` procedure (AGENTS.md STEP 3). Card text for `enh_working_relationship` was then read natively from `Working Relationship.jpg.gif`.

## Work performed

Resolved the scan via `.agent/tools/find-card-scan.ps1 -CardId enh_working_relationship`:

- Scan file: `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Working Relationship.jpg.gif` (31,934 bytes)
- Pool record (premiere): type=ENHANCEMENT, cost=4, text "Attach to a Character. That character gains +2 Diplomacy. Once per round you may use this character's Diplomacy to support another player's Diplomacy conflict.", diplomacyBonus=2
- Pool record (deluxe): same plus "(Deluxe text change: may now also use their Intrigue in Intrigue conflicts.)"

Read the scan natively (legible, no cropping/upscaling needed):

- Title: Working Relationship
- Type line: Character Enhancement
- Printed numbers: cost 4
- Printed traits: none printed
- Rules text: "Target your ambassador, and choose a race other than your own. Your ambassador can sponsor characters of that race at -2 influence cost. You may play this card once for each race."
- Flavour: "For Babylon 5 to function smoothly, it is important that the various races not just work with each other but trust one another. Failure to do so may have lethal consequences."

## Verdict

CHANGED — the printed rules text differs from the pool record on every substantive field (title and cost agree; rules text is a different card entirely).

Differences (printed versus pool):

1. Rules text: printed "Target your ambassador, and choose a race other than your own. Your ambassador can sponsor characters of that race at -2 influence cost. You may play this card once for each race." vs pool premiere "Attach to a Character. That character gains +2 Diplomacy. Once per round you may use this character's Diplomacy to support another player's Diplomacy conflict." (deluxe adds "(Deluxe text change: may now also use their Intrigue in Intrigue conflicts.)")
2. Flavour text: printed has a flavour block; pool carries no flavour field.
3. Behaviour field: pool carries diplomacyBonus=2, but the printed card grants -2 influence cost for sponsoring characters of a chosen race, not +2 Diplomacy to an attached character.

Checked and not a difference:
- Title: printed "Working Relationship" == pool "Working Relationship".
- Cost: printed 4 == pool cost 4.
- Type: printed "Character Enhancement" == pool type ENHANCEMENT / subtype ENHANCEMENT_CHARACTER.
- Printed traits: none printed; pool has no traits field.

## Deliverable

`.agent/CARD-TEXT/enh_working_relationship.md` — one record carrying the printed rules text verbatim (flavour separated), every printed number, every printed trait, both pool records quoted, and a CHANGED verdict naming every differing field. Includes a proposed corrected record (proposal only; the rewrite row decides application).

## Gate

No `.java`, JSON, census, or effect-data file was edited, so the Java verification gate is unaffected by this observation row and was not re-run. The row's acceptance is documentary only (per its acceptance clause and `.agent/CARD-TEXT/README.md` rule 1: "Do not edit `b5ccg/resources/cards/`").

## Observation — defect found out of scope (not fixed)

The close-out flip is blocked by `.agent/tools/flip-ledger.ps1` (B5-0048 scope-overlap guard): it scans every `.json` under `.agent/CLAIMS` (including `.RELEASED.json` files that are RELEASED, not live) and refuses when any scanned claim holds `engine`/`tooling`/`resources`/`docs`/`ai`/`ui`, without checking whether the caller's own scope actually overlaps. Released claims such as `B5-0034.RELEASED.json` (engine,tooling,resources,docs), `B5-0026.RELEASED.json` (docs,tooling), `B5-0027.RELEASED.json` (engine,tooling) therefore block the flip of B5-0060 even though my scope `card-text/b08` overlaps nothing they hold. Same defect exists in `.agent/tools/new-claim.ps1`. One-line fix candidate: in both tools, filter `$existingClaims` to live (non-`.RELEASED`) claims only AND check overlap against `$Scope` (the caller's scopes). This is tooling scope, outside my claimed scope `card-text/b08`, so I did not fix it — recorded here as a finding, not a task.

## Ledger status left behind

Row B5-0060 remains OPEN; flip to DONE could not be performed because flip-ledger.ps1 refuses (out-of-scope tool defect above). Claim file `B5-0060.json` released (deleted). Report path: `.agent/REPORTS/2026-10-25-opencode-nemotron-super-vl-01-B5-0060.md`.

Transcription work is complete and delivered (record + report). Only the mechanical ledger flip is blocked by the out-of-scope flip-ledger.ps1 defect.
