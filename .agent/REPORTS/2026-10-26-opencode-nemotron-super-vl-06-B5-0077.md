---
document:
  title: "B5-0077 - Card-pool diff batch 25/49 (CONFLICT, 10 card(s))"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  assessor_llm: none
---

## Task: B5-0077 (scope: card-text/b25)

**Acceptance:** one .agent/CARD-TEXT/<premiere-id>.md per listed card, each carrying the printed rules text transcribed verbatim with the flavour separated from it, every printed number, every printed trait, the pool record quoted, and a MATCH or CHANGED or INCONCLUSIVE verdict naming every field that differs; illegible regions recorded rather than guessed; no pool, census or effect-data file edited.

## Scope note

Vision-required row (scope card-text/b25). Vision test PASSED earlier this session (native read of `Utility Fleet (Human).jpg.gif`); see heartbeat Notes and `.agent/VISION.md`.

## Work performed

Resolved all 10 scan paths via `.agent/tools/find-card-scan.ps1 -CardId <premiere-id>`, read each scan, transcribed printed text verbatim, compared field-by-field against the pool record, and wrote one record file per card under `.agent/CARD-TEXT/`:

| # | Card id | Title | Scan | Verdict |
|---|---------|-------|------|---------|
| 1 | conf_psi_interrogation | Psi Interrogation | Psi Interrogation.jpg.gif | CHANGED |
| 2 | conf_purge_the_disloyal | Purge the Disloyal | Purge the Disloyal.jpg.gif | CHANGED |
| 3 | conf_raid_shipping | Raid Shipping | Raid Shipping.jpg.gif | CHANGED |
| 4 | conf_rally_the_people | Rally the People | Rally the People.jpg.gif | CHANGED |
| 5 | conf_saber_rattling | Saber Rattling | Saber Rattling.jpg.gif | CHANGED |
| 6 | conf_sabotage | Sabotage | Sabotage.jpg.gif | CHANGED |
| 7 | conf_shadow_assault | Shadow Assault | Shadow Assault.jpg.gif | CHANGED |
| 8 | conf_sleeper_personality | Sleeper Personality | Sleeper Personality.jpg.gif | CHANGED |
| 9 | conf_sponsor_rebels | Sponsor Rebels | Sponsor Rebels.jpg.gif | CHANGED |
| 10 | conf_stop_hostilities | Stop Hostilities | Stop Hostilities.jpg.gif | CHANGED |

All 10 cards are CHANGED: the pool records are empty while the printed cards carry full rules text. Every printed number, trait, and field difference is named in each record with printed-vs-pool side-by-side values. No illegible regions; all text boxes were legible at native resolution.

## Files created

- `.agent/CARD-TEXT/conf_psi_interrogation.md`
- `.agent/CARD-TEXT/conf_purge_the_disloyal.md`
- `.agent/CARD-TEXT/conf_raid_shipping.md`
- `.agent/CARD-TEXT/conf_rally_the_people.md`
- `.agent/CARD-TEXT/conf_saber_rattling.md`
- `.agent/CARD-TEXT/conf_sabotage.md`
- `.agent/CARD-TEXT/conf_shadow_assault.md`
- `.agent/CARD-TEXT/conf_sleeper_personality.md`
- `.agent/CARD-TEXT/conf_sponsor_rebels.md`
- `.agent/CARD-TEXT/conf_stop_hostilities.md`

## Verification

Verification gate `RUN_TESTS=1 sh compile.sh` (JDK 25 `javac 25.0.4.1` on PATH, Git Bash): **exit 0, PASS**. 40 gate classes passed, 0 failed; 5 tooling probes passed, 0 failed. No .java files were modified (tooling-scope observation files only).

## Scope note

No `b5ccg/resources/cards/` file edited — per the hard rule, the pool rewrite is a separate gated row. No census or effect-data file edited. No DECISIONS.md entry (no rule interpretation). No pattern file (no novel lesson; followed the established CARD-TEXT method).

## Claim released

B5-0077 left DONE after report write + ledger flip. Claim file deleted, heartbeat refreshed to idle.
