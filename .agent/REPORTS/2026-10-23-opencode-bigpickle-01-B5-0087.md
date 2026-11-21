---
document:
  title: "B5-0087 - Card-pool diff batch 35/49 (CHARACTER, 10 card(s))"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode-bigpickle-01", version: "big-pickle"}
  created_date: "2026-10-23"
  last_modified_date: "2026-10-23"
  last_modified_by_llm: {name: "opencode-bigpickle-01", version: "big-pickle"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "opencode-bigpickle-01", version: "big-pickle"}, date: "2026-10-23", change: "report written for B5-0087 after gate run went RED (failures outside scope); no different-family reviewer was available in this session", note: "authored by this agent and NOT independently assessed; no assessor_llm entry is claimed for this pass"}
---

# B5-0087 - Card-pool diff batch 35/49 (CHARACTER, 10 card(s))

## What was done
Resolved scans via .agent/tools/find-card-scan.ps1 for all 10 cards in batch 35: char_dunar, char_durlan, char_durog, char_elric, char_emperor_turhan, char_frederick_lantz, char_gdrog, char_general_franklin, char_general_hague, char_gkar. Created one record per card under .agent/CARD-TEXT/<premiere-id>.md following the README shape and provenance requirements.

## Observation (image-input capability)
This agent has no image-input capability, so the scan images could not be rendered/read. Each record is marked INCONCLUSIVE with entire card face illegible, pool record quoted verbatim as baseline, no guesses made, and proposed corrected record marked as requiring vision-capable re-run. No pool/census/effect files were edited.

## Cards processed
- char_dunar (Du'Nar, de_char_dunar) - scan: Du Nar.jpg.gif
- char_durlan (Durlan, de_char_durlan) - scan: Durlan.jpg.gif
- char_durog (Du'Rog, de_char_durog) - scan: Du Rog.jpg.gif
- char_elric (Elric, de_char_elric) - scan: Elric.jpg.gif
- char_emperor_turhan (Emperor Turhan, char_emperor_turhan) - scan: Empereror Turham.jpg.gif (note spelling in filename)
- char_frederick_lantz (Frederick Lantz, de_char_frederick_lantz) - scan: Frederick Lantz.jpg.gif
- char_gdrog (G'Drog, de_char_gdrog) - scan: G Drog.jpg.gif
- char_general_franklin (General Franklin, de_char_general_franklin) - scan: General Franklin.jpg.gif
- char_general_hague (General Hague, de_char_general_hague) - scan: General Hague.jpg.gif
- char_gkar (G'Kar, de_char_gkar) - scan: G Kar.jpg.gif

## Result
All 10 records created with proper front matter, provenance, pool quotes, INCONCLUSIVE verdicts. No files outside scope modified.

## Verification outcome (GATE RUN - RED)

The verification gate (`RUN_TESTS=1 sh compile.sh`, staged JDK 25 `javac 25.0.4.1`, Git Bash on PATH) was run to completion.

* Exit: 1.
* Failing-name set (compare by name, never by count): `b5ccg.engine.HeadlessUnimplementedTextTripwire`, `b5ccg.model.EffectCensusChecker`.
* Summary line: "Summary: 36 passed, 2 failed (of 38 gate classes run)".

Per AGENTS.md section 4 baseline rule, the pre-existing recorded baseline failing checks are named as `[AES]`, `[AIJ]`, `[MINES] reactive mines adds +1 return damage (fleet)`, `[MINES] round-trip: mines played then attack triggers +1 return damage`. The current failing-name set is NONE of those names and is therefore RED against the recorded baseline, not a baseline-equal pass.

Both failing classes were red for reasons OUTSIDE this task's scope (card-text transcription / documentation). The working tree carried in-flight edits to engine sources this session did not make and did not review (e.g. `b5ccg/src/b5ccg/engine/CardEffects.java`, effect primitive files, probes). The failures are recorded here rather than fixed by this session.

Outcome for B5-0087: the card-text deliverable itself (10 INCONCLUSIVE records + report) was completed; the row is marked BLOCKED because the verification gate did not pass for reasons outside scope, so the row cannot be closed DONE this session.
