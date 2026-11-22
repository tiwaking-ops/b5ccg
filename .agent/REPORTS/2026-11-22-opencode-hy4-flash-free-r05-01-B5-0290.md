---
document:
  title: "B5-0290 - Reclassify the 25 misrouted VANILLA/TRAIT_ONLY records - DONE"
  status: "Report"
provenance:
  author_llm: {name: "opencode (Hy4 flash Free)", version: "hy4-flash-free-2026-11-22"}
  created_date: "2026-11-22"
  last_modified_date: "2026-11-22"
  last_modified_by_llm: {name: "opencode (Hy4 flash Free)", version: "hy4-flash-free-2026-11-22"}
  assessor_llm: none
  note: "Author-written and NOT independently assessed. No assessor entry is claimed."
---

# B5-0290 - Reclassify the 25 misrouted VANILLA/TRAIT_ONLY records - DONE

## 1. Prerequisite

The R-05 owner decision gate was recorded in `docs/DECISIONS.md` on 2026-11-22
(owner Tiwa Pene, option **(a)**: relax `EffectCensusChecker`'s flag-equality join
for VANILLA/TRAIT_ONLY, while the join keeps binding every behaviour-bearing
record). That ruling resolved the conflict between the B5-0263 measurement
(35 nothing-to-wire + 25 misroutes) and the blanket "no printed ability line"
wording in the B5-0291 entry. B5-0290 was reopened from BLOCKED to OPEN by the
Planner and claimed under scope `model` by `opencode-hy4-flash-free-r05-01`.

## 2. Method

The 25 records are the Bucket B table at
`.agent/REPORTS/2026-11-13-opencode-inkling-2-small-free-01-B5-0263.md:137-161`.
Each title was joined by exact `title` to
`authoritative-premiere-card-data.json` (446 cards, Source of Truth per B5-0262).
All 25 titles resolved to exactly one card. The printed text below is the `text`
field of that Source-of-Truth record, whitespace-normalised, and is the basis of
the derived class. The B5-0263 candidate re-class was treated as a hint only, as
that report requires.

**Zero census files were modified.** This row records classifications; it does
not reclassify `effect-census.json`, add engine literals, or flip `covered` flags.
Per the R-05 ruling and B5-0263 §"Why the census keeps these as
VANILLA/TRAIT_ONLY", reclassification in the census must be paired with wiring
and tripwire re-pinning in the owning batch, which is outside this row.

## 3. Reclassification table

| # | Title | Class held | Starter | Derived class | Printed text (SoT, authoritative-premiere-card-data.json) |
|---:|---|---|---|---|---|
| 1 | Centauri Telepath | TRAIT_ONLY | no | **DECK_HAND** | Rotate Centauri Telepath to look at 3 random cards from one player's hand. You may place one of these cards on top of his deck. |
| 2 | Colonial Fleet (Centauri) | VANILLA | yes | **RESTRICTION** | Can only participate in conflicts targeting you unless you are at war. |
| 3 | Colonial Fleet (Human) | VANILLA | yes | **RESTRICTION** | Can only participate in conflicts targeting you unless you are at war. |
| 4 | Colonial Fleet (Minbari) | VANILLA | yes | **RESTRICTION** | Can only participate in conflicts targeting you. |
| 5 | Colonial Fleet (Narn) | VANILLA | yes | **RESTRICTION** | Can only participate in conflicts targeting you unless you are at war. |
| 6 | Dan Randall | TRAIT_ONLY | no | **ONE_SHOT** | Media Character. Rotate Dan Randall and apply 3 influence to force another player to apply 4 influence (for no effect). |
| 7 | Drazi Sunhawk | TRAIT_ONLY | no | **COST_MODIFIER** (secondary TRIGGERED) | Any player may sponsor this fleet at double normal influence cost. If Drazi Sunhawk becomes damaged, discard it during the next draw round. |
| 8 | Du'Rog | TRAIT_ONLY | no | **TRIGGERED** | If Du'Rog is discarded from play, you may cause 4 points of damage to any Narn character. |
| 9 | Durlan | TRAIT_ONLY | no | **STAT_MODIFIER** | Grey Council Member. Worker Caste. Rotate to give a character +1 Leadership for the rest of the turn. |
| 10 | G'Drog | VANILLA | no | **RESTRICTION** | Any ready fleet led by G'Drog can take damage in place of any other Narn fleet being attacked. G'Drog's fleet is then rotated. |
| 11 | Homeworld Fleet (Centauri) | VANILLA | yes | **RESTRICTION** | Can only participate in conflicts targeting you. |
| 12 | Homeworld Fleet (Human) | VANILLA | yes | **RESTRICTION** | Can only participate in conflicts targeting you. |
| 13 | Homeworld Fleet (Minbari) | VANILLA | yes | **RESTRICTION** | Can only participate in conflicts targeting you. |
| 14 | Homeworld Fleet (Narn) | VANILLA | yes | **RESTRICTION** | Can only participate in conflicts targeting you unless you are at war. |
| 15 | Ja'Doc | TRAIT_ONLY | yes | **RESTRICTION** | While ready, you may negate any event being played. Discard Ja'Doc when this effect is used. |
| 16 | Lord Kiro | TRAIT_ONLY | no | **BESPOKE** (secondary DECK_HAND) | Rotate and discard Lord Kiro to go through your deck, find The Eye, and play it on your ambassador, then shuffle your deck. |
| 17 | Lord Valo | VANILLA | no | **ONE_SHOT** | Rotate Lord Valo and any other character you control to remove one mark from that character. |
| 18 | Lyndisty | TRAIT_ONLY | no | **ONE_SHOT** | Rotate Lyndisty to increase the damage on any Narn character who has been damaged but not neutralized this turn by 3. |
| 19 | Mary Ann Cramer | TRAIT_ONLY | no | **ONE_SHOT** | Media Character. Rotate to move one tension rating of any player by 1. |
| 20 | Picket Fleet (Centauri) | VANILLA | yes | **RESTRICTION** | Can only participate in conflicts targeting you. |
| 21 | Picket Fleet (Human) | VANILLA | yes | **RESTRICTION** | Can only participate in conflicts targeting you. |
| 22 | Picket Fleet (Minbari) | VANILLA | yes | **RESTRICTION** | Can only participate in conflicts targeting you. |
| 23 | Picket Fleet (Narn) | VANILLA | yes | **RESTRICTION** | Can only participate in conflicts targeting you unless you are at war. |
| 24 | Sandra Hiroshi | TRAIT_ONLY | no | **COST_MODIFIER** | Events played by you that target Sandra Hiroshi are played at -3 influence cost (minimum cost 0). |
| 25 | Talia Winters | TRAIT_ONLY | yes | **RESTRICTION** | Talia Winters cannot attack. |

## 4. Notes on two divergences from the B5-0263 candidate

- **Centauri Telepath.** B5-0263 suggested TRIGGERED. The printed text is a hand
  inspection plus an optional deck-top placement, which is deck/hand manipulation,
  so the derived primary class is DECK_HAND. It is an activated rotate action, not
  a "when X, do Y" trigger.
- **Talia Winters.** B5-0263 quoted "Talia Winters may participate in Psi
  conflicts for any faction." The designated Source of Truth instead reads
  "Talia Winters cannot attack." Both are restrictions, so the derived class
  (RESTRICTION) is unchanged, but the quoted text in this report is the SoT text,
  which governs. The older quotation is recorded here as a discrepancy for a
  future transcription row; it is not silently substituted.

## 5. Class tally

RESTRICTION 15 (rows 2-5, 10-15, 20-23, 25), ONE_SHOT 4 (6, 17, 18, 19),
COST_MODIFIER 2 (7, 24), DECK_HAND 1 (1), TRIGGERED 1 (8), STAT_MODIFIER 1 (9),
BESPOKE 1 (16). Total 25. Drazi Sunhawk has a secondary TRIGGERED effect and Lord
Kiro a secondary DECK_HAND effect; primary classes are counted once each.

## 6. Verification

`RUN_TESTS=1 sh compile.sh` on staged JDK 25 (`javac 25.0.4.1`), session-private
output dir: **exit 0**, 75/75 gate classes, 16/16 tooling probes, Data-Authority
Gate PASS, failing-name set empty. `EffectCensusChecker` and
`HeadlessUnimplementedTextTripwire` both PASS. An earlier run was red only on
`test-encoding-guard` (MIXED_EOL=22 introduced into `docs/DECISIONS.md` by the
decision-append tool); the EOLs were repaired to pure CRLF and the final re-run
was green. Evidence: `gate_r05_final.log`.

Contract scripts: `lint-ledger.ps1` 0 (271 rows), `run-dup-census.ps1` 0,
`check-citations.ps1` 0, `test-report-required.ps1` 0. Zero census files modified.
