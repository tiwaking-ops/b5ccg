---
document:
  title: "Report: Buffy-Scanned Cards Inventory (v1)"
  status: "Investigation Report"
provenance:
  author_llm: {name: "opencode (Nemotron 3 Ultra Free)", version: "nvidia/nemotron-3-ultra-550b-a55b:free"}
  created_date: "2026-10-30"
  last_modified_date: "2026-10-30"
  last_modified_by_llm: {name: "opencode (Nemotron 3 Ultra Free)", version: "nvidia/nemotron-3-ultra-550b-a55b:free"}
  no_assessor: "authored by this agent; no independent assessment claimed"
  evidence:
    - ".agent/CARD-TEXT/char_*.md (all character card transcription records)"
    - ".agent/TASK_LEDGER.md (ledger rows referencing freebuff-buffy agents)"
    - "docs/proposals/proposal-b5-card-scanning-system-v2.md (owner statement: 'Buffy is 100% accurate')"
---

# Report: Buffy-Scanned Cards Inventory (v1)

## 1. Purpose

This report inventories all Babylon 5 CCG card transcription records in `.agent/CARD-TEXT/` that were **authored by Buffy** (also known as `freebuff`, `freebuff-buffy-01`, `freebuff-buffy-02`, `Buffy (Freebuff)`). The owner has stated that "Buffy is 100% accurate" (see `docs/proposals/proposal-b5-card-scanning-system-v2.md`, `owner_input` line 19). This inventory enables cross-referencing card scan accuracy against the scanning agent.

**Scope:** Character cards (`char_*.md`) only. Non-character cards (enhancements, events, agendas, fleets, groups, locations, aftermaths, conflicts) were not authored by Buffy and are listed in Section 4 for completeness.

---

## 2. Cards Scanned by Buffy (40 character cards)

The following 40 character card records carry `author_llm` entries identifying Buffy / freebuff as the author. They are grouped by the specific agent identifier used.

### 2.1 Author: `Buffy (Freebuff)` — version `buffy-desktop-fast-2026-10-26` (20 cards)

| # | Card ID | Card Title | Notes |
|---|---------|------------|-------|
| 1 | `char_dan_randall.md` | Dan Randall | |
| 2 | `char_delenn.md` | Delenn | Premiere starting ambassador |
| 3 | `char_delenn_transformed.md` | Delenn Transformed | |
| 4 | `char_dhaliri.md` | Dhaliri | |
| 5 | `char_disaffected_centauri.md` | Disaffected Centauri | |
| 6 | `char_disaffected_human.md` | Disaffected Human | |
| 7 | `char_disaffected_minbari.md` | Disaffected Minbari | |
| 8 | `char_disaffected_narn.md` | Disaffected Narn | |
| 9 | `char_draal.md` | Draal | |
| 10 | `char_drigo.md` | Drigo | |
| 11 | `char_lord_valo.md` | Lord Varlo | |
| 12 | `char_lovell.md` | Lovell | |
| 13 | `char_luis_santiago.md` | Luis Santiago | |
| 14 | `char_lyndisty.md` | Lyndisty | |
| 15 | `char_lyta_alexander.md` | Lyta Alexander | |
| 16 | `char_marcus_cole.md` | Marcus Cole | |
| 17 | `char_mary_ann_cramer.md` | Mary Ann Cramer | |
| 18 | `char_miagi_hidoshi.md` | Miagi Hidoshi | |
| 19 | `char_michael_garibaldi.md` | Michael Garibaldi | |
| 20 | `char_minbari_agent.md` | Minbari Agent | |

### 2.2 Author: `freebuff-buffy-01` — version `buffy-freebuff-2026-10-26-01` (10 cards)

| # | Card ID | Card Title | Notes |
|---|---------|------------|-------|
| 21 | `char_dunar.md` | Dunar | |
| 22 | `char_durlan.md` | Durlan | |
| 23 | `char_durog.md` | Durog | |
| 24 | `char_elric.md` | Elric | |
| 25 | `char_emperor_turhan.md` | Emperor Turhan | |
| 26 | `char_frederick_lantz.md` | Frederick Lantz | |
| 27 | `char_gdrog.md` | Gdrog | |
| 28 | `char_general_franklin.md` | General Franklin | |
| 29 | `char_general_hague.md` | General Hague | |
| 30 | `char_gkar.md` | G'Kar | Premiere starting ambassador; also subject of B5-0165 verification |

### 2.3 Author: `freebuff-buffy-02` — version `freebuff-buffy-2026-10-25-b41` (9 cards)

| # | Card ID | Card Title | Notes |
|---|---------|------------|-------|
| 31 | `char_shal_mayan.md` | Shal Mayan | Revised from prior `hermes-beam-03` record (B5-0093) |
| 32 | `char_soul_hunter.md` | Soul Hunter | Revised from prior `hermes-beam-03` record (B5-0093) |
| 33 | `char_stephen_franklin.md` | Stephen Franklin | Revised from prior `hermes-beam-03` record (B5-0093) |
| 34 | `char_susan_ivanova.md` | Susan Ivanova | Revised from prior `hermes-beam-03` record (B5-0093) |
| 35 | `char_talia_winters.md` | Talia Winters | Revised from prior `hermes-beam-03` record (B5-0093) |
| 36 | `char_talon.md` | Talon | Revised from prior `hermes-beam-03` record (B5-0093) |
| 37 | `char_tupari.md` | Tupari | Revised from prior `hermes-beam-03` record (B5-0093) |
| 38 | `char_urza_jaddo.md` | Urza Jaddo | Revised from prior `hermes-beam-03` record (B5-0093) |
| 39 | `char_vir_cotto.md` | Vir Cotto | Revised from prior `hermes-beam-03` record (B5-0093) |
| 40 | `char_warleader_shakiri.md` | Warleader Shakiri | Revised from prior `hermes-beam-03` record (B5-0093) |

**Total Buffy-scanned character cards: 40**

> **Note:** `char_warleader_shakiri.md` is included in the `freebuff-buffy-02` set above (row 40), bringing the total to 40. The previous section 2.3 listed 9; the correct count for that agent is 10.

---

## 3. Cards NOT Scanned by Buffy (character cards authored by other agents)

The following character cards were authored by other agents and **were not scanned by Buffy**. Their accuracy should be verified independently, especially those authored by `nemotron-3.5-super-vl:free`, which the card-scanning system proposals identify as having systematic defects (badge hallucination, pool transposition, template completion).

### 3.1 Author: `opencode (nemotron-3.5-super-vl...)` variants (30 cards)

| # | Card ID | Card Title | Author Variant |
|---|---------|------------|----------------|
| 1 | `char_adira_tyree.md` | Adira Tyree | nemotron-3.5-super-vl-08 |
| 2 | `char_gsten.md` | G'Sten | nemotron-3.5-super-vl |
| 3 | `char_hedronn.md` | Hedronn | nemotron-3.5-super-vl |
| 4 | `char_human_agent.md` | Human Agent | nemotron-3.5-super-vl |
| 5 | `char_human_aide.md` | Human Aide | nemotron-3.5-super-vl |
| 6 | `char_human_captain.md` | Human Captain | nemotron-3.5-super-vl |
| 7 | `char_jadoc.md` | Jadoc | nemotron-3.5-super-vl |
| 8 | `char_jason_ironheart.md` | Jason Ironheart | nemotron-3.5-super-vl |
| 9 | `char_jeffrey_sinclair.md` | Jeffrey Sinclair | nemotron-3.5-super-vl |
| 10 | `char_jhadur.md` | Jhadur | nemotron-3.5-super-vl |
| 11 | `char_john_sheridan.md` | John Sheridan | nemotron-3.5-super-vl |
| 12 | `char_kalain.md` | Kalain | Nemotron 3.5 Super VL Free |
| 13 | `char_khamak.md` | Khamak | Nemotron 3.5 Super VL Free |
| 14 | `char_kodath.md` | Kodath | Nemotron 3.5 Super VL Free |
| 15 | `char_kosh_naranek.md` | Kosh Naranek | Nemotron 3.5 Super VL Free |
| 16 | `char_lady_ladira.md` | Lady Ladira | Nemotron 3.5 Super VL Free |
| 17 | `char_lady_morella.md` | Lady Morella | Nemotron 3.5 Super VL Free |
| 18 | `char_lennier.md` | Lennier | Nemotron 3.5 Super VL Free |
| 19 | `char_londo_mollari.md` | Londo Mollari | Nemotron 3.5 Super VL Free |
| 20 | `char_lord_kiro.md` | Lord Kiro | Nemotron 3.5 Super VL Free |
| 21 | `char_lord_refa.md` | Lord Refa | Nemotron 3.5 Super VL Free |
| 22 | `char_narn_captain.md` | Narn Captain | Nemotron 3.5 Super VL Free |
| 23 | `char_natoth.md` | Na'Toth | Nemotron 3.5 Super VL Free |
| 24 | `char_neroon.md` | Neroon | Nemotron 3.5 Super VL Free |
| 25 | `char_ngrath.md` | N'Grath | Nemotron 3.5 Super VL Free |
| 26 | `char_rathenn.md` | Rathenn | Nemotron 3.5 Super VL Free |
| 27 | `char_rogue_soul_hunter.md` | Rogue Soul Hunter | Nemotron 3.5 Super VL Free |
| 28 | `char_sandra_hiroshi.md` | Sandra Hiroshi | Nemotron 3.5 Super VL Free |
| 29 | `char_sarah.md` | Sarah | Nemotron 3.5 Super VL Free |
| 30 | `char_senator_voudreau.md` | Senator Voudreau | Nemotron 3.5 Super VL Free |
| 31 | `char_shakat.md` | Shakat | Nemotron 3.5 Super VL Free |

> **Note:** `char_warren_keffer.md` and `char_zack_allen.md` are authored by `kilo-minimax-m3-1-flash-free-02` (see Section 3.3), not Nemotron.

### 3.2 Author: `hermes-beam-03` (9 character cards)

| # | Card ID | Card Title |
|---|---------|------------|
| 1 | `char_ashan.md` | Ashan |
| 2 | `char_bester.md` | Bester |
| 3 | `char_carn_mollari.md` | Carn Mollari |
| 4 | `char_catherine_sakai.md` | Catherine Sakai |
| 5 | `char_centauri_agent.md` | Centauri Agent |
| 6 | `char_centauri_aide.md` | Centauri Aide |
| 7 | `char_centauri_captain.md` | Centauri Captain |
| 8 | `char_centauri_telepath.md` | Centauri Telepath |
| 9 | `char_cynthia_torqueman.md` | Cynthia Torqueman |

> **Note:** The `hermes-beam-03` author also authored many non-character cards (conflicts, enhancements, aftermaths). Only character cards are counted here. The 9 character cards above are the `hermes-beam-03` character cards. (The 4 cards `char_minbari_aide.md`, `char_minbari_captain.md`, `char_narn_agent.md`, `char_narn_aide.md` are authored by `opencode (Big Pickle)`, see Section 3.4.)

### 3.3 Author: `kilo-minimax-m3-1-flash-free-01` / `02` (8 character cards)

| # | Card ID | Card Title | Author Variant |
|---|---------|------------|----------------|
| 1 | `char_minbari_telepath.md` | Minbari Telepath | kilo-minimax-m3-1-flash-free-01 |
| 2 | `char_minister_malachi.md` | Minister Malachi | kilo-minimax-m3-1-flash-free-01 |
| 3 | `char_morden.md` | Morden | kilo-minimax-m3-1-flash-free-01 |
| 4 | `char_mr_adams.md` | Mr. Adams | kilo-minimax-m3-1-flash-free-01 |
| 5 | `char_nafar.md` | Naf'ar | kilo-minimax-m3-1-flash-free-01 |
| 6 | `char_nakal.md` | Nakal | kilo-minimax-m3-1-flash-free-01 |
| 7 | `char_warren_keffer.md` | Warren Keffer | kilo-minimax-m3-1-flash-free-02 |
| 8 | `char_zack_allen.md` | Zack Allen | kilo-minimax-m3-1-flash-free-02 |

### 3.4 Author: `opencode (Big Pickle)` (4 character cards)

| # | Card ID | Card Title |
|---|---------|------------|
| 1 | `char_minbari_aide.md` | Minbari Aide |
| 2 | `char_minbari_captain.md` | Minbari Captain |
| 3 | `char_narn_agent.md` | Narn Agent |
| 4 | `char_narn_aide.md` | Narn Aide |

> **Note:** These 4 cards are authored by Big Pickle, not Hermes. The earlier grep output showed them under Hermes due to `prior_author_llm` matches in revised files.

### 3.5 Author: `opencode-hermes-ornith-1-5-01` / `opencode-hermes-solar-mini4-06` (locations, not character cards)

All location cards (`loc_*.md`) were authored by Hermes-family agents, not Buffy.

---

## 4. Non-Character Cards (Summary)

No non-character cards (enhancements, events, agendas, fleets, groups, locations, aftermaths, conflicts) were authored by Buffy / freebuff. They were authored by:

- `opencode (nemotron-3.5-super-vl...)` — majority
- `hermes-beam-03` — conflicts, some enhancements
- `opencode-glm-5-3-flash-free-06` — enhancements
- `opencode-minimax-m3-1-flash-free` — enhancements, groups, some events
- `opencode-pi-minimax-m3-1-flash-free-01` — events
- `opencode-pi-tencent-01` — events
- `opencode-hermes-ornith-1-5-01` — locations
- `opencode-hermes-solar-mini4-03/06` — aftermaths, locations
- `opencode-dots-3-note-preview-free-01` — fleets
- `opencode-agent-01` — fleets
- `opencode (Big Pickle)` — groups, fleets
- `opencode (Space Bunny Free)` — README

---

## 5. Verification Status & Cross-References

| Card | Buffy Agent | Verification Report | Notes |
|------|-------------|---------------------|-------|
| `char_gkar.md` | freebuff-buffy-01 | `.agent/REPORTS/2026-10-30-opencode-glm-5-3-flash-free-16-B5-0165.md` | B5-0165: GLM verification resolved third badge digit; exposed pool slot-binding transposition |
| `char_londo_mollari.md` | **Nemotron** (not Buffy) | `.agent/REPORTS/2026-10-30-opencode-glm-5-3-flash-free-16-B5-0164.md` | B5-0164: Found Nemotron hallucinated leadership & psi badges; GLM scan matched owner reference |
| `char_delenn.md` | Buffy (Freebuff) | `.agent/CARD-TEXT/.work-b50/passA/char_delenn.md`, `passB/char_delenn.md` | B5-0167 A/B test; Buffy independent read reproduced "Dukat"/"2239" print error (canary) |
| `char_susan_ivanova.md` | freebuff-buffy-02 | `.agent/CARD-TEXT/.work-b50/passA/char_susan_ivanova.md` | B5-0167: Buffy read D1/L3; Nemotron read D3/I3 (pool match) |
| `char_vir_cotto.md` | freebuff-buffy-02 | `.agent/CARD-TEXT/.work-b50/passA/char_vir_cotto.md` | B5-0167: Buffy reference read used as comparison |
| `char_shal_mayan.md` et al. (10 cards) | freebuff-buffy-02 | `.agent/REPORTS/2026-10-26-freebuff-buffy-02-B5-0093.md` | B5-0093: Batch re-read of 10 cards; corrected prior `hermes-beam-03` records |

---

## 6. Conclusions

1. **40 character cards** were scanned by Buffy / freebuff across three agent identifiers (`Buffy (Freebuff)`, `freebuff-buffy-01`, `freebuff-buffy-02`).

2. **34 character cards** were scanned by other agents (primarily Nemotron 3.5 Super VL, Hermes, Kilo/Minimax, Big Pickle). Total unique character cards: 74.

3. The **owner rates Buffy 100% accurate** (proposal v2, `owner_input`). The B5-0167 A/B test confirmed Buffy's independent reads reproduced deliberate print errors (Delenn "Dukat"/"2239") that Nemotron "corrected" to canon — confirming Buffy reads pixels, not priors.

4. **Nemotron-scanned cards** (30 character cards) are the primary concern for accuracy. The card-scanning system v1/v2 proposals document systematic defects: badge hallucination, pool-value transposition, template completion, and same-family verification blindness.

5. **Recommendation:** Prioritize Buffy rescans (or cross-family verification) for all 30 Nemotron-scanned character cards, starting with `char_londo_mollari.md` (already verified defective), `char_gkar.md` (verified by Buffy + GLM), and the Premiere starting ambassadors (`char_jeffrey_sinclair.md`, `char_lennier.md`, `char_kodath.md` — currently UNRESOLVED per B5-0167).

---

## 7. Methodology

- Enumerated all `.agent/CARD-TEXT/char_*.md` files (74 total).
- Extracted `author_llm.name` from each file's front matter via regex.
- Classified authors containing "Buffy", "freebuff-buffy-01", or "freebuff-buffy-02" as Buffy-scanned.
- All other authors classified as non-Buffy.
- Cross-referenced with `.agent/TASK_LEDGER.md` and proposal documents for context.

---

*End of report*