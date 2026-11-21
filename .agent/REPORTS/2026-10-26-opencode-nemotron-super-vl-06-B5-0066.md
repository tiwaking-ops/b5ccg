---
document:
  title: "B5-0066 - Card-pool diff batch 14/49 (EVENT, 10 card(s))"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  assessor_llm: none
---

## Task: B5-0066 (scope: card-text/b14)

**Acceptance:** one .agent/CARD-TEXT/<premiere-id>.md per listed card, each carrying the printed rules text transcribed verbatim with the flavour separated from it, every printed number, every printed trait, the pool record quoted, and a MATCH or CHANGED or INCONCLUSIVE verdict naming every field that differs; illegible regions recorded rather than guessed; no pool, census or effect-data file edited.

## Scope note

Vision-required row (scope card-text/b14). Vision test PASSED earlier this session (native read of `Utility Fleet (Human).jpg.gif`); see heartbeat Notes and `.agent/VISION.md`.

## Correction note

Initial claim was mistakenly made against B5-0067 (batch 15/49, scope card-text/b15). The work performed matches B5-0066 (batch 14/49, scope card-text/b14): cards `event_decisive_tactics` through `event_fleets_on_the_border`. B5-0067 was reverted to OPEN; B5-0066 is the row being completed here.

## Work performed

Resolved all 10 scan paths via `.agent/tools/find-card-scan.ps1 -CardId <premiere-id>`, read each scan, transcribed printed text verbatim, compared field-by-field against the pool record, and wrote one record file per card under `.agent/CARD-TEXT/`:

| # | Card id | Title | Scan | Verdict |
|---|---------|-------|------|---------|
| 1 | event_decisive_tactics | Decisive Tactics | Decisive Tactics.jpg.gif | CHANGED |
| 2 | event_declaration_of_war | Declaration of War | Declaration of War.jpg.gif | CHANGED |
| 3 | event_defame_ambassador | Defame Ambassador | Defame Ambassador.jpg.gif | CHANGED |
| 4 | event_destiny_fulfilled | Destiny Fulfilled | Destiny Fulfilled.jpg.gif | CHANGED |
| 5 | event_diplomatic_blunder | Diplomatic Blunder | Diplomatic Blunder.jpg.gif | CHANGED |
| 6 | event_diplomatic_immunity | Diplomatic Immunity | Diplomatic Immunity.jpg.gif | CHANGED |
| 7 | event_early_warning | Early Warning | Early Warning.jpg.gif | CHANGED |
| 8 | event_emergency_military_aid | Emergency Military Aid | Emergency Military Aid.jpg.gif | CHANGED |
| 9 | event_exploration | Exploration | sorted\event_exploration.jpg | CHANGED |
| 10 | event_fleets_on_the_border | Fleets on the Border | Fleets on the Border.jpg.gif | CHANGED |

All 10 cards are CHANGED: the pool records are empty while the printed cards carry full rules text. Every printed number, trait, and field difference is named in each record with printed-vs-pool side-by-side values.

Illegible regions noted (recorded as printed, not guessed):
- event_defame_ambassador: "end of he turn" appears to be a misprint for "end of the turn" — recorded as printed.
- event_destiny_fulfilled: "Destiny Mark they have" appears to be missing a plural marker — recorded as printed.

No illegible regions prevented reading; all text boxes were legible.

## Files created

- `.agent/CARD-TEXT/event_decisive_tactics.md`
- `.agent/CARD-TEXT/event_declaration_of_war.md`
- `.agent/CARD-TEXT/event_defame_ambassador.md`
- `.agent/CARD-TEXT/event_destiny_fulfilled.md`
- `.agent/CARD-TEXT/event_diplomatic_blunder.md`
- `.agent/CARD-TEXT/event_diplomatic_immunity.md`
- `.agent/CARD-TEXT/event_early_warning.md`
- `.agent/CARD-TEXT/event_emergency_military_aid.md`
- `.agent/CARD-TEXT/event_exploration.md`
- `.agent/CARD-TEXT/event_fleets_on_the_border.md`

## Verification

Verification gate `RUN_TESTS=1 sh compile.sh` (JDK 25 `javac 25.0.4.1` on PATH, Git Bash): **exit 0, PASS**. 40 gate classes passed, 0 failed; 5 tooling probes passed, 0 failed. No .java files were modified (tooling-scope observation files only).

## Scope note

No `b5ccg/resources/cards/` file edited — per the hard rule, the pool rewrite is a separate gated row. No census or effect-data file edited. No DECISIONS.md entry (no rule interpretation). No pattern file (no novel lesson; followed the established CARD-TEXT method).

## Claim released

B5-0066 left DONE after report write + ledger flip. Claim file deleted, heartbeat refreshed to idle.
