---
document:
  title: "Card-text record repair phase 1 report: 14 missing records created"
  status: "Report for ledger row B5-0119"
provenance:
  author_llm: {name: "opencode (Big Pickle)", version: "big-pickle-2026-10-24-01"}
  created_date: "2026-10-24"
  last_modified_date: "2026-10-24"
  last_modified_by_llm: {name: "opencode (Big Pickle)", version: "big-pickle-2026-10-24-01"}
  no_assessor: "authored by this agent; no independent assessment claimed"
  claim_row: B5-0119
  scope: card-text/repair
---

# B5-0119 Phase 1 - 14 missing records created

## Summary

Created `.agent/CARD-TEXT/<premiere-id>.md` for all 14 titles that had no record
at all. All 14 are CHANGED verdicts — the pool text entirely differs from the
printed text.

## Cards completed

| Card ID | Title | Type | Verdict | Printed rules (summary) |
|---|---|---|---|---|
| agenda_a_rising_power | A Rising Power | AGENDA | CHANGED | Rotate for +5 Diplomacy support; count 10 Diplomacy as +1 power |
| agenda_alliance_of_races | Alliance of Races | AGENDA | CHANGED | Transfer 1 influence/turn to B5; B5 influence = power at 20 |
| agenda_as_it_was_meant_to_be | As It Was Meant To Be | AGENDA | CHANGED | Purge Destiny Mark to retrieve from discard; ambassador gains Marks; count Marks as power |
| agenda_defense_in_depth | Defense in Depth | AGENDA | CHANGED | Fleets +2 Mil when targeted; locations +5 Mil; +1 influence per location |
| agenda_finish_the_war | Finish the War | AGENDA | CHANGED | Lose 1 inf to raise tension to Humans; at tension 5, war conflicts enabled |
| agenda_forced_evolution | Forced Evolution | AGENDA | CHANGED | Requires 5 Shadow Marks; inf minus Vorlon inf = power; transfer to Shadows; neutralize fleet |
| agenda_growth_in_chaos | Growth in Chaos | AGENDA | CHANGED | Gain Shadow Mark; reduce Shadow Mark costs; rotate for Leadership per Mark; 2 Marks = 1 power |
| agenda_higher_calling | Higher Calling | AGENDA | CHANGED | 2 Destiny Marks = 1 power; ambassador +4 in Mark-earning conflicts; Shadow/Vorlon Marks count double |
| agenda_imperialism | Imperialism | AGENDA | CHANGED | Ambassador +2 Leadership; +2 inf per captured location; lose 2 inf per lost location; use captured locations |
| agenda_infiltrate_and_exploit | Infiltrate and Exploit | AGENDA | CHANGED | Apply 5 inf for Intrigue conflict; choose: +1 inf, target -1 inf, or ambassador +1 permanent ability |
| group_imperial_telepaths | Imperial Telepaths | GROUP | CHANGED | Rotate: draw 2, bottom 3 |
| group_influential_lords | Influential Lords | GROUP | CHANGED | If Centauri inf conflict, rotate for +5 Dip or +3 Int support |
| group_interstellar_corporation | Interstellar Corporation | GROUP | CHANGED | Multiple. Other player may apply inf for you; reciprocal obligation |
| group_isn | ISN | GROUP | CHANGED | Media. Rotate to reverse recent tension change |

## Common pattern

Every AGENDA card in the pool carries a fabricated `Win Condition: Reach 20 Influence`
(or `Have the most characters...` for Forced Evolution) and an invented Ongoing
income/bonus effect. The printed cards have **no win condition** and instead
implement unique mechanics (tension manipulation, Mark counting, location
capture, Shadow Mark economy, deck manipulation, etc.).

Every GROUP card in the pool carries an invented income or conflict bonus. The
printed cards implement conditional support, deck manipulation, reciprocal
influence application, or tension reversal.

## Reading method

Windows.Media.Ocr (WinRT, en-GB), 4x HighQualityBicubic upscale, whole-scan
OCR; permitted by owner ruling B5-0115. Flavour blocks (y >= ~370) are
illegible on all 14 scans and recorded as such per hard rule 3.

## Files created

- `.agent/CARD-TEXT/agenda_a_rising_power.md`
- `.agent/CARD-TEXT/agenda_alliance_of_races.md`
- `.agent/CARD-TEXT/agenda_as_it_was_meant_to_be.md`
- `.agent/CARD-TEXT/agenda_defense_in_depth.md`
- `.agent/CARD-TEXT/agenda_finish_the_war.md`
- `.agent/CARD-TEXT/agenda_forced_evolution.md`
- `.agent/CARD-TEXT/agenda_growth_in_chaos.md`
- `.agent/CARD-TEXT/agenda_higher_calling.md`
- `.agent/CARD-TEXT/agenda_imperialism.md`
- `.agent/CARD-TEXT/agenda_infiltrate_and_exploit.md`
- `.agent/CARD-TEXT/group_imperial_telepaths.md`
- `.agent/CARD-TEXT/group_influential_lords.md`
- `.agent/CARD-TEXT/group_interstellar_corporation.md`
- `.agent/CARD-TEXT/group_isn.md`

## Acceptance check

- [x] One `.agent/CARD-TEXT/<premiere-id>.md` per listed title
- [x] Printed rules text transcribed verbatim with flavour separated
- [x] Every printed number and trait captured
- [x] Pool record quoted
- [x] CHANGED verdict naming every field that differs
- [x] Illegible regions recorded rather than guessed
- [x] No pool, census or effect-data file edited
- [x] Report at `.agent/REPORTS/2026-10-24-opencode-big-pickle-01-B5-0119.md`

## Remaining work (Phase 2 of B5-0119)

32 recorded titles whose record is empty or wrong:
- 23 with empty rules field where the card prints text
- 13 that transcribe flavour as rules (fleet batch + 2 characters)
- ~9 whose record text disagrees with the scan materially

These will be addressed in a follow-up session.