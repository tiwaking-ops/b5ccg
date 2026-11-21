---
document:
  title: "Proposal: Import 88 verified character stats into authoritative-character-data.json"
  status: "Approved by owner (2026-11-12); candidate — not yet promoted"
_proposal: true
_status: "candidate"
_authority: "authoritative-premiere-card-data.json"
_authority_note: "Character Stats (PREMIERE) domain. authoritative-premiere-card-data.json is the registered Source of Truth, designated 2026-11-13 (B5-0262) in place of authoritative-character-data.json (scan provenance retained there as evidence; per AUTHORITY_INDEX.md B5-0086/B5-0090/B5-0079, repointed 2026-11-13). This proposal adds 88 new character records to the character domain from already-verified scan data in verified-character-stats-tiwa.json. This proposal's authority reference was repointed 2026-11-13."
owner_approval:
  approved_by: "Tiwa Pene (owner)"
  approved_date: "2026-11-12"
  note: "Owner approved this proposal on 2026-11-12. Approval does not promote it: the verification gate, a DECISIONS entry that agrees with the partition, and claim release are still required before it becomes truth (AGENTS.md §4)."
provenance:
  author_llm: {name: "Nemotron 3.5 Super VL (free)", version: "nemotron-3-5-super-vl:free"}
  created_date: "2026-11-12"
  last_modified_date: "2026-11-12"
  last_modified_by_llm: {name: "Nemotron 3.5 Super VL (free)", version: "nemotron-3-5-super-vl:free"}
  assessor_llm: []
---

# Proposal: import 88 verified character stats into authoritative-character-data.json

## 1. Motivation

`authoritative-character-data.json` (Character Stats PREMIERE, Source of Truth) currently holds **4 character records**: Jeffrey Sinclair, G'Kar, Delenn, Londo Mollari.

`verified-character-stats-tiwa.json` (repo root) already contains **92 verified character records** with scan-verified canonical stats (`diplomacy`, `intrigue`, `psi`, `leadership`, `cost`) — the same 4 plus all **88 characters missing** from the authoritative file. The physical scanning and verification work is already done; no further card rescan is required.

What remains is the governed import: add the 88 verified records to `authoritative-character-data.json`, align `b5ccg/resources/cards/premiere.json` to match, pass the verification gate (including the Data-Authority Gate), log in DECISIONS.md, and release the claim.

## 2. Scope

### In scope

- **Import** the 88 verified character records from `verified-character-stats-tiwa.json` into `authoritative-character-data.json`.
- For each record, set the canonical stat fields only: `diplomacy`, `intrigue`, `psi`, `leadership`, `isAmbassador`, `cost`. Missing abilities default to 0 (per rulebook badge mapping).
- Determine `isAmbassador` for each character (the 4 existing ambassadors are Sinclair, G'Kar, Delenn, Londo; others are false unless verified otherwise).
- Record scan provenance per record (source: `verified-character-stats-tiwa.json`, which itself records physical scan provenance).
- **Update the deployed pool** `b5ccg/resources/cards/premiere.json` so every new character record matches `authoritative-character-data.json` on all canonical fields (required by the Data-Authority Gate).
- **Add a probe** that fails without the change (AGENTS.md §4: behaviour-adding work needs a probe).

### Out of scope

- **Physical rescan.** Already done (92 records in `verified-character-stats-tiwa.json`).
- **Flavour text / effect text / rules text.** As of authoring, Card Text (PREMIERE) had no established Source of Truth (AUTHORITY_INDEX.md §Card Text). Not added to `authoritative-character-data.json`. (Superseded 2026-11-13: the pool text designation landed under B5-0262.)
- **Any stat field outside the canonical six.** `marks`, `traits`, `text`, `rarity`, `faction`, etc. are not canonical for this domain.
- **Behaviour wiring.** Adding stat records does not wire card logic into `CardEffects` or the engine. The 81 unimplemented starter-deck cards remain unimplemented.

## 3. The 88 characters to import

All character IDs present in `verified-character-stats-tiwa.json` but absent from `authoritative-character-data.json`:

`char_adira_tyree`, `char_ashan`, `char_bester`, `char_carn_mollari`, `char_catherine_sakai`, `char_centauri_agent`, `char_centauri_aide`, `char_centauri_captain`, `char_centauri_telepath`, `char_cynthia_torqueman`, `char_dan_randall`, `char_delenn_transformed`, `char_dhaliri`, `char_disaffected_centauri`, `char_disaffected_human`, `char_disaffected_minbari`, `char_disaffected_narn`, `char_draal`, `char_drigo`, `char_dunar`, `char_durog`, `char_durlan`, `char_elric`, `char_emperor_turhan`, `char_frederick_lantz`, `char_gdrog`, `char_general_franklin`, `char_general_hague`, `char_gsten`, `char_hedronn`, `char_human_agent`, `char_human_aide`, `char_human_captain`, `char_jadoc`, `char_jason_ironheart`, `char_jhadur`, `char_john_sheridan`, `char_kalain`, `char_khamak`, `char_kodath`, `char_kosh_naranek`, `char_lady_ladira`, `char_lady_morella`, `char_lennier`, `char_lord_kiro`, `char_lord_refa`, `char_lord_valo`, `char_lovell`, `char_luis_santiago`, `char_lyndisty`, `char_lyta_alexander`, `char_marcus_cole`, `char_mary_ann_cramer`, `char_miagi_hidoshi`, `char_michael_garibaldi`, `char_minbari_agent`, `char_minbari_aide`, `char_minbari_captain`, `char_minbari_telepath`, `char_minister_malachi`, `char_morden`, `char_mr_adams`, `char_nafar`, `char_nakal`, `char_natoth`, `char_narn_agent`, `char_narn_aide`, `char_narn_captain`, `char_neroon`, `char_ngrath`, `char_rathenn`, `char_rogue_soul_hunter`, `char_sandra_hiroshi`, `char_sarah`, `char_senator_voudreau`, `char_shakat`, `char_shal_mayan`, `char_soul_hunter`, `char_stephen_franklin`, `char_susan_ivanova`, `char_talia_winters`, `char_talon`, `char_tupari`, `char_urza_jaddo`, `char_vir_cotto`, `char_warleader_shakiri`, `char_warren_keffer`, `char_zack_allen`

## 4. Method

- Read each verified stat block from `verified-character-stats-tiwa.json` ("verified" section).
- Map to `authoritative-character-data.json` record shape: `id`, `title`, `type`, `subtype`, `rarity`, `faction`, `set`, `imageKey`, `traits`, `diplomacy`, `intrigue`, `psi`, `leadership`, `isAmbassador`, `cost`, plus `source_of_truth`, `source`, `confidence`, `flags`, `notes`.
- `rarity`: "FIXED" for all (matching existing 4 records).
- `set`: "PREMIERE".
- `faction`: from verified record.
- `subtype`: `CHARACTER_<FACTION>`.
- `imageKey`: derived from title (lowercase, spaces to underscores, apostrophes removed).
- `isAmbassador`: true only for Sinclair, G'Kar, Delenn, Londo; false for all others unless evidence indicates otherwise.
- Missing stats default to 0.
- Cross-check each imported value against `premiere-tiwa-claude-edit.json` as a reference; any disagreement flagged `OPEN` and resolved before import.

## 5. Acceptance

- All 88 characters from §3 have a record in `authoritative-character-data.json` with verified canonical stats.
- `b5ccg/resources/cards/premiere.json` matches `authoritative-character-data.json` on all canonical fields for every character present (Data-Authority Gate).
- `RUN_TESTS=1 sh compile.sh` exits 0 (40 gate classes + tooling probes), including Data-Authority Gate PASS.
- A probe exists that fails without the change (e.g., census/registry check that the 88 new IDs now have canonical stat coverage).
- Change logged in `docs/DECISIONS.md` with rule-ID citation.
- Claim released after gate pass.

## 6. Scopes claimed

`model/` (authoritative-character-data.json at repo root) and `resources/` (deployed `b5ccg/resources/cards/premiere.json`). No other live claim may hold either scope while this is open.

## 7. What is NOT promoted by this proposal

This proposal, if accepted as candidate, does **not** make any stat true. The records remain unverified-authoritative until the import task is claimed, executed, passes the gate, and is logged in DECISIONS.md. Until then, `authoritative-character-data.json` remains unchanged at 4 records, and `verified-character-stats-tiwa.json` remains working evidence (not authority).

---

Appendix A is the ID list in §3. End of proposal.
