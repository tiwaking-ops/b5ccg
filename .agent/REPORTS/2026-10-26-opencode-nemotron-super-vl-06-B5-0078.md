---
document:
  title: "B5-0078 - Card-pool diff batch 26/49 (CONFLICT, 9 card(s))"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  assessor_llm: none
---

## Task: B5-0078 (scope: card-text/b26)

**Acceptance:** one .agent/CARD-TEXT/<premiere-id>.md per listed card, each carrying the printed rules text transcribed verbatim with the flavour separated from it, every printed number, every printed trait, the pool record quoted, and a MATCH or CHANGED or INCONCLUSIVE verdict naming every field that differs; illegible regions recorded rather than guessed; no pool, census or effect-data file edited.

## Scope note

Vision-required row (scope card-text/b26). Vision test PASSED earlier this session (native read of `Utility Fleet (Human).jpg.gif`); see heartbeat Notes and `.agent/VISION.md`.

## Work performed

Resolved all 9 scan paths via `.agent/tools/find-card-scan.ps1 -CardId <premiere-id>`, read each scan, transcribed printed text verbatim, compared field-by-field against the pool record, and wrote one record file per card under `.agent/CARD-TEXT/`:

| # | Card id | Title | Scan | Verdict |
|---|---------|-------|------|---------|
| 1 | conf_supplement_security | Supplement Security | Supplement Security.jpg.gif | CHANGED |
| 2 | conf_technological_espionage | Technological Espionage | Technological Espionage.jpg.gif | CHANGED |
| 3 | conf_telepathic_scan | Telepathic Scan | Telepathic Scan.jpg.gif | CHANGED |
| 4 | conf_temptations | Temptations | Temptations.jpg.gif | CHANGED |
| 5 | conf_terrorist_bombings | Terrorist Bombings | Terrorist Bombings.jpg.gif | CHANGED |
| 6 | conf_test_their_mettle | Test Their Mettle | Test Their Mettle.jpg.gif | CHANGED |
| 7 | conf_the_great_machine | The Great Machine | The Great Machine.jpg.gif | CHANGED |
| 8 | conf_trade_pact | Trade Pact | Trade Pact.jpg.gif | CHANGED |
| 9 | conf_witness_protection | Witness Protection | Witness Protection.jpg.gif | CHANGED |

All 9 cards are CHANGED: the pool records are empty while the printed cards carry full rules text. Every printed number, trait, and field difference is named in each record with printed-vs-pool side-by-side values. No illegible regions; all text boxes were legible at native resolution.

## Files created

- `.agent/CARD-TEXT/conf_supplement_security.md`
- `.agent/CARD-TEXT/conf_technological_espionage.md`
- `.agent/CARD-TEXT/conf_telepathic_scan.md`
- `.agent/CARD-TEXT/conf_temptations.md`
- `.agent/CARD-TEXT/conf_terrorist_bombings.md`
- `.agent/CARD-TEXT/conf_test_their_mettle.md`
- `.agent/CARD-TEXT/conf_the_great_machine.md`
- `.agent/CARD-TEXT/conf_trade_pact.md`
- `.agent/CARD-TEXT/conf_witness_protection.md`

## Verification

Verification gate `RUN_TESTS=1 sh compile.sh` (JDK 25 `javac 25.0.4.1` on PATH, Git Bash): **exit 0, PASS**. 40 gate classes passed, 0 failed; 5 tooling probes passed, 0 failed. No .java files were modified (tooling-scope observation files only).

## Scope note

No `b5ccg/resources/cards/` file edited — per the hard rule, the pool rewrite is a separate gated row. No census or effect-data file edited. No DECISIONS.md entry (no rule interpretation). No pattern file (no novel lesson; followed the established CARD-TEXT method).

## Claim released

B5-0078 left DONE after report write + ledger flip. Claim file deleted, heartbeat refreshed to idle.
