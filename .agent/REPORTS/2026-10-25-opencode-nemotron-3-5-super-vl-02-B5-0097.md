---
document:
  title: "B5-0097 - Card-pool diff batch 44/49 (FLEET, 10 cards) transcribed from scans"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL)", version: "nemotron-3.5-super-vl-free"}
  created_date: "2026-10-25"
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL)", version: "nemotron-3.5-super-vl-free"}
  assessor_llm: none
---

# B5-0097 report — Card-pool diff batch 44/49 (FLEET)

## Task

B5-0097: Card-pool diff batch 44/49 (FLEET, 10 card(s)): transcribe the PRINTED text of the listed cards from their scans and file one record per card under .agent/CARD-TEXT/<premiere-id>.md, comparing each against the pool record.

Cards: fleet_heavy_fleet, fleet_homeworld_centauri, fleet_homeworld_human, fleet_homeworld_minbari, fleet_homeworld_narn, fleet_ipsha_battleglobe, fleet_markab_fleet, fleet_picket_centauri, fleet_picket_human, fleet_picket_minbari.

Scope: card-text/b45 (observations only; no pool, census, or effect-data file edited).

## Vision capability

Vision test: PASS - native - scan fleet_utility_human read natively at full resolution (see .agent/VISION.md and heartbeat Notes). All 10 scans in this batch read natively; no upscaling or cropping was needed because all print is legible.

## Method

For each card: resolved the scan path via .agent/tools/find-card-scan.ps1 (446-of-446 resolver, verified on fleet_utility_human first), read the printed image natively, transcribed verbatim (title, type line, printed numbers, printed traits, rules text separated from flavour), compared field-by-field against the pool record printed by the tool, and rendered a MATCH/CHANGED/INCONCLUSIVE verdict. One record per card under .agent/CARD-TEXT/. No pool, census, or effect-data file was edited (hard rule 1 of .agent/CARD-TEXT/README.md).

## Results — all 10 cards CHANGED

Every card in this batch has a CHANGED verdict: in every case the printed rules text differs from the pool paraphrase, and cost/military values agree in all cases.

| # | Card id | Pool text | Printed rules text | Cost match | Military match | Trait diff |
|---|---------|-----------|--------------------|------------|----------------|------------|
| 1 | fleet_heavy_fleet | "Narn heavy warships. Rotate: cancel one Military Enhancement played by an opponent this conflict." (military=6) | "Narn forces have been improved considerably in recent years. After their liberation from Centauri occupation, the Narn began building a vast military capable of defending them from another invasion. That force is now being used offensively as well." (military=7) | 7=7 | 7 vs 6 — DIFFERS | printed "Multiple.", pool none |
| 2 | fleet_homeworld_centauri | "Centauri homeworld defense fleet." (military=6) | "Can only participate in conflicts targeting you." (military=6) | 7=7 | 6=6 | none |
| 3 | fleet_homeworld_human | "Earth defense fleet." (military=6) | "Can only participate in conflicts targeting you." (military=6) | 6=6 | 6=6 | none |
| 4 | fleet_homeworld_minbari | "Minbar defense fleet." (military=7) | "Can only participate in conflicts targeting you." (military=7) | 8=8 | 7=7 | none |
| 5 | fleet_homeworld_narn | "Narn homeworld defense fleet." (military=6) | "Can only participate in conflicts targeting you unless you are at war." (military=6) | 6=6 | 6=6 | none |
| 6 | fleet_ipsha_battleglobe | "Ipsha warships. May be played by any faction. May participate in both Military and Diplomacy conflicts." (military=4) | "Any player may sponsor this fleet. Apply 2 influence when you rotate Ipsha Battleglobe. The first player each turn to apply 2 influence to the Ipsha Battleglobe takes control of the fleet. A player may apply this cost even if he already controls the fleet." (military=4) | 2=2 | 4=4 | none |
| 7 | fleet_markab_fleet | "Markab warships. May be played by any faction. +1 Military for each other Non-Aligned fleet in play." (military=3) | "Any player may sponsor this fleet at double normal influence cost. This fleet ignores 2 points of damage from each attack." (military=3) | 4=4 | 3=3 | none |
| 8 | fleet_picket_centauri | "Basic Centauri border patrol." (military=2) | "Can only participate in conflicts targeting you." (military=2) | 3=3 | 2=2 | printed "Multiple.", pool none |
| 9 | fleet_picket_human | "Basic Human border patrol." (military=2) | "Can only participate in conflicts targeting you." (military=2) | 3=3 | 2=2 | printed "Multiple.", pool none |
| 10 | fleet_picket_minbari | "Minbari border patrol." (military=3) | "Can only participate in conflicts targeting you." (military=3) | 4=4 | 3=3 | printed "Multiple.", pool none |

Summary: 10 cards, 10 CHANGED, 0 MATCH, 0 INCONCLUSIVE, 0 illegible regions.

## File inventory (one record per card)

1. .agent/CARD-TEXT/fleet_heavy_fleet.md
2. .agent/CARD-TEXT/fleet_homeworld_centauri.md
3. .agent/CARD-TEXT/fleet_homeworld_human.md
4. .agent/CARD-TEXT/fleet_homeworld_minbari.md
5. .agent/CARD-TEXT/fleet_homeworld_narn.md
6. .agent/CARD-TEXT/fleet_ipsha_battleglobe.md
7. .agent/CARD-TEXT/fleet_markab_fleet.md
8. .agent/CARD-TEXT/fleet_picket_centauri.md
9. .agent/CARD-TEXT/fleet_picket_human.md
10. .agent/CARD-TEXT/fleet_picket_minbari.md

Each record carries: printed text verbatim (rules separated from flavour), pool record quoted verbatim, a CHANGED verdict naming every differing field, "checked and not a difference" lines, and a proposed corrected record (JSON, proposal only — not applied to the pool).

## Gate verification

Verification gate `RUN_TESTS=1 sh compile.sh` run on JDK 25.0.4.1 (javac 25.0.4.1, on PATH per AGENTS.md §2 / AGENT_PROMPT.md STEP 1):

- 40 gate classes: 40 passed, 0 failed
- Tooling probes: 5 passed, 0 failed
- Exit 0. Failing-name set: empty (no baseline failures; B5-0017 repaired the four pre-existing baseline checks).

No Java or card-data files were changed by this row, so the gate result is unchanged from baseline.

## Notes

- All 10 scan paths resolved by find-card-scan.ps1; all printed text legible natively; no guesses recorded.
- The pool has no `traits` field on any record (0 of 446), so printed traits ("Multiple." on 3 cards) are recorded as differences and carried as findings, not silently dropped.
- Proposed corrected records are proposals only; the pool rewrite is a separate gated row (B5-0103, gated on B5-0102).

## Ledger status left behind

Row B5-0097: DONE (flip via flip-ledger.ps1 pending this report's existence). Claim file .agent/CLAIMS/B5-0097.json held by opencode-nemotron-3-5-super-vl-02, to be deleted after flip verification.

## Could not complete

Nothing — all 10 cards transcribed, verdicts rendered, gate green.
