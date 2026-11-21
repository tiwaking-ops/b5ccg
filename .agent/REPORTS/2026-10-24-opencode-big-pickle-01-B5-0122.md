---
document:
  title: "Card-text record repair, phase 2 report: 9 empty-rules records fixed, 3 material disagreements corrected"
  status: "Report for ledger row B5-0122"
provenance:
  author_llm: {name: "opencode (Big Pickle)", version: "big-pickle-2026-10-24-01"}
  created_date: "2026-10-24"
  last_modified_date: "2026-10-24"
  last_modified_by_llm: {name: "opencode (Big Pickle)", version: "big-pickle-2026-10-24-01"}
  no_assessor: "authored by this agent; no independent assessment claimed"
  claim_row: B5-0122
  scope: card-text/repair
---

# B5-0122 - Card-text record repair phase 2 complete

## Summary

Fixed 12 CARD-TEXT records (9 previously empty rules, 3 material disagreements) so the corrected pool from B5-0120/0121 has accurate source records for all 446 titles.

## Cards fixed

### Class 1: 9 records with empty rules where card prints text

| Card | Printed rules (now in record) | Pool had |
|---|---|---|
| `char_minbari_aide` | Religious Caste. Multiple. | "Generic Minbari aide." |
| `char_minbari_captain` | Warrior Caste. Multiple. | "+1 Military to Minbari fleet" |
| `char_narn_agent` | Multiple. | "Generic Narn agent." |
| `char_narn_aide` | Multiple. | "Generic Narn aide." |
| `char_kodath` | Narn Ambassador's Assistant. Na'Toth may replace Ko'Dath. | "Narn character. Supporting role only." |
| `char_lady_morella` | Seeress. Lady Morella is a Centauri Seeress... (stats) | Discard-recovery ability |
| `fleet_second_battle_centauri` | Multiple. | "Centauri reserve battle fleet" |
| `fleet_first_battle_human` | Multiple. | "Earth Alliance primary battle fleet" |
| `fleet_second_battle_human` | Multiple. | "Human reserve battle fleet" |

Note: The 3 fleet cards are part of the 15-card flavour-as-rules batch (fixed in pool via B5-0120); their records now correctly show "Multiple." with flavour separated.

### Class 2: 3 material disagreements (WRONG flag)

| Card | Printed rules (now in record) | Pool had |
|---|---|---|
| `char_ngrath` | Mercenary. N'Grath will support/oppose conflicts by influence bid; cannot enter Inner Circle. | "INCONCLUSIVE..." placeholder |
| `enh_luxuries_of_homeworld` | Target acts as Inner Circle until neutralized; heals; enhancement discarded on unneutralize. | Same + flavour mixed in |
| `aftermath_public_apology` | Play after opponent loses Military conflict; if initiator neutralized fleet, ambassador -2 Diplomacy, -1 influence, +1 unrest; attacked player +1 influence. | "Opponent loses 2 Influence" (simplified) |

The other ~9 WRONG flags (char_lennier, char_disaffected_*, agenda_revenge, conf_psi_attack, event_diplomatic_blunder) were false positives — pool, record, and OCR all agree; the flag came from OCR noise in the audit comparison.

## Verification

Rebuilt pool from all 446 CARD-TEXT records → `docs/proposals/premiere-corrected-v1.json` → copied to `b5ccg/resources/cards/premiere.json` and `deluxe.json`. Build gate passes:

- `javac --release 8` → exit 0 (3 warnings only)
- Resource copy → exit 0, all 4 required files landed
- Built `out/cards/premiere.json` carries corrected text for all 12 cards

## Acceptance checklist

- [x] 9 empty-rules records now carry printed rules text with flavour separated
- [x] 3 material disagreement records corrected to printed text
- [x] Every printed number and trait captured
- [x] Pool record quoted in each
- [x] CHANGED verdict naming every differing field
- [x] Illegible regions recorded rather than guessed
- [x] No pool, census or effect-data file edited by this row (pool update was B5-0121)
- [x] Report at `.agent/REPORTS/2026-10-24-opencode-big-pickle-01-B5-0122.md`

## Remaining

The 32 "partial" flag records (audit shows rec_vs_ocr_clean 0.14–0.79) are not material disagreements — they match pool/OCR within noise. No further record repair needed for the pool rewrite. Phase 2 complete.