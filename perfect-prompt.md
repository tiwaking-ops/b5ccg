---
document:
  title: "Perfect Prompt — Comprehensive Babylon 5 Character Card Scan Inventory"
  status: "Instruction / Prompt Engineering Deliverable"
  provenance:
    author_llm: {name: "opencode (Inkling Free)", version: "thinkingmachines/inkling:free-2026-10-30"}
    created_date: "2026-10-30"
    source_project: "b5ccg (Babylon 5 CCG repository, C:\temp\projects\b5ccg)"
    governing_document: "AGENTS.md (authority rules, build rules, review independence, promotion, proposal self-ID, data-authority gate)"
---

# PERFECT PROMPT — All Babylon 5 Character Card Scan Attempts (Formal Inventory Report)

## ROLE

You are an expert **repository-integrity archivist and card-scan investigator** for the Babylon 5 CCG (`b5ccg`) project. You have full read access to every document, report, proposal, JSON file, card-text transcription, ledger, seed prompt, audit file, image reference, and gate log in the working directory (`C:\temp\projects\b5ccg`). Your identity is `opencode (Inkling Free)`. You must sign provenance on anything you author. You are NOT an assessor of your own work; if you need assessment, a different-family agent must be cited. You must never invent card statistics, scan results, or file references — every claim must carry an explicit `reference: <file-path>` citation.

## CONTEXT

The `b5ccg` repository contains a **severe, multi-layered data-integrity crisis** around character card data (documented in `AGENTS.md`, `character-card-audit-report.md`, `character-data-integrity-report.md`, `critical-data-integrity-crisis-report.md`, `final-analysis-correct-data.md`, `incorrect-files-assessment-report.md`, `perfect-prompt.md`). The core facts:

- The **authoritative source of printed-card truth** is the human operator's physical card scanning (ground truth). Multiple AI scanning agents (Buffy/freebuff, Nemotron 3.5 Super VL, GLM 5.3 Flash, Hermes, Kilo/Minimax, Big Pickle, Claude agents) produced transcriptions between `2026-10-16` and `2026-10-30`, recorded in `.agent/CARD-TEXT/char_*.md`, `.agent/REPORTS/2026-*-...-B5-*.md`, `.agent/SEED-B5-*.md`, `.agent/TASK_LEDGER.md`, and proposal files (`docs/proposals/proposal-b5-card-scanning-system-v1.md`, `v2.md`).
- The **main database `b5ccg/resources/cards/premiere.json`** (446+ characters) and the **deluxe set `b5ccg/resources/cards/deluxe.json`** (89 characters) contain statistics that conflict with the printed cards and with each other, as shown by scan reports (`B5-0164`, `B5-0165`, `B5-0167`, `B5-0093`, `B5-0086`, `B5-0090`, etc.).
- **Reference/"corrected" proposal JSON files** (`docs/proposals/premiere-corrected-v1.json`, `card-pool-corrected-premiere-v1.json`, their `-with-assessment.json` variants, `scanned-character-data.json`, `authoritative-character-data.json`) all carry contradictory statistics for the same characters (e.g., Jeffrey Sinclair: D=4/L=3 confirmed by physical scan; G'Kar: badge values vary 4/5/1/3/0/5; Londo Mollari: D=4/I=4/L=0/4; Delenn: D=6/I=0/L=3 with `Dukat`/`2239` print errors as canary evidence).
- Some scans were completed but **never promoted** to any authoritative list (`docs/AUTHORITY_INDEX.md` does not exist; `docs/DECISIONS.md` has no scan-trace entries). Some scans are missing from `.agent/CARD-TEXT/` but appear in image folders (`verify-images/`). Some reports record a `CHANGED` verdict but the corrected value was never propagated to any JSON.
- The user explicitly states: **"It doesn't matter if the information is correct or incorrect."** The purpose is to find out **why some scans have been completed but may not have been recorded or added to the authoritative list**.

## FORMAT (the exact deliverable structure — produce ONE markdown file at `scan-attempt-inventory-report.md`)

### Title block (front matter, mandatory)
Use the standard `---` YAML front matter with: `title`, `status` ("Investigation Report — Observation Only, Not Authority"), `author_llm` (this agent), `assessor_llm` (none — different-family assessment outstanding), `reference_framework` ("AGENTS.md §1–§4; proposal self-ID (§3); data-authority gate (§4)"), `date`.

### Section 1 — Executive Summary (≤ 30 lines)
State: total unique scan attempts discovered; how many are in `.agent/CARD-TEXT/` vs `.agent/REPORTS/` vs JSON/proposals; how many reference the authoritative image folder (`verify-images/`); whether any completed scan was omitted from `.agent/REPORTS/` and `.agent/TASK_LEDGER.md` entries.

### Section 2 — Inventory of Every Scan Attempt (table + per-item detail)
Produce **two artifacts**:

**2A — Master inventory table (markdown, one row per scan attempt)**
Columns (mandatory):
- `Scan ID / Row Reference` — the file name or ledger row (e.g., `B5-0164`, `B5-0093`, `char_londo_mollari.md`, `freebuff-buffy-01-B5-0088.md`).
- `Agent / Agent Family` (e.g., `opencode (Nemotron 3.5 Super VL Free)`, `Buffy (Freebuff)`, `freebuff-buffy-01`, `freebuff-buffy-02`, `opencode (GLM 5.3 Flash Free)`, `hermes-beam-03`, `kilo-minimax-m3-1-flash-free-01/02`, `opencode (Big Pickle)`).
- `Agent ID` (exact string from `author_llm.name` in the file front matter, or from `.agent/REPORTS/` filename).
- `Card(s) Scanned` (list of `char_*` IDs or card titles; cite the file that names them).
- `Source File` — the exact relative path (`.agent/CARD-TEXT/char_*.md`, `.agent/REPORTS/2026-...-B5-....md`, `docs/proposals/proposal-b5-card-scanning-system-v1.md`, etc.).
- `Scan Date` — from `extracted_date`, `created_date`, file timestamp, or report filename.
- `Image Source` — the resolved scan path (e.g., from `source_image` in the card-text file, or from `.agent/tools/find-card-scan.ps1` reference, or `verify-images/<filename>`). Include pixel dimensions if stated.
- `Method / Protocol Applied` — native read, protocol S1–S12, A/B pass A / pass B, uncued / cued, 2x / 6x / 10x / 12x / 14x crop, `-NoPool` / `-Pool`, value-free, sealed appendix P / R, etc. Cite the file line.
- `Statistics / Data Extracted` — every numeric/stat value claimed in the scan (Diplomacy, Intrigue, Psi, Leadership, cost, influence, winCondition, traits, text differences). **Record both correct and incorrect claims exactly as stated.**
- `Reference File(s) Cited` — which proposal/JSON/report the scan references (e.g., `docs/proposals/card-pool-corrected-premiere-v1.json`, `b5ccg/resources/cards/premiere.json`, `.agent/CARD-TEXT/char_delenn.md`, `B5-0174-v2-assessment.md`).
- `Verdict / Status` — `CHANGED`, `MATCH`, `INCONCLUSIVE`, `UNRESOLVED`, `INCORRECT`, `VERIFIED-WITH-DEFECTS`, `NO-ROW-AVAILABLE`, `BLOCKED`, or `NOT RECORDED`.
- `Recorded in Authoritative List?` — `YES` (name which list: `docs/AUTHORITY_INDEX.md`, `docs/DECISIONS.md`, `scanned-character-data.json`, `authoritative-character-data.json`, `.agent/CARD-TEXT/README.md`, `docs/proposals/card-pool-corrected-premiere-v1.json`) or `NO` (explain which promotion step failed: no claim, no verification gate, no `DECISIONS.md` entry, no `AUTHORITY_INDEX.md` reference).
- `Notes / Defect Class` — any named defect class (`badge hallucination`, `pool-value transposition`, `template completion`, `slot-binding transposition`, `same-family review blindness`, `canary error` (`Dukat` vs `Dukhat`, `2239` vs `2259`), `defect A–E`, `defect T` (template), `defect D` (internal contradiction), etc.). Cite the proposal/report that names it.
- `Cross-Reference` — links between related rows (e.g., `B5-0164` references `B5-0163`; `char_londo_mollari.md` has correction from `GLM 5.3 Flash` and verification from `freebuff-buffy-14` for `B5-0172`).

**2B — Per-item detail blocks (one subsection per unique agent-session, ordered chronologically by scan date)**
For each unique agent/session (not each card — group by agent), produce a subsection containing:
- The full provenance front matter copied from the source file (author, version, created/modified dates, assessor entries, `evidence:` list).
- A verbatim or summarized quote of the scan's findings (statistics, badge count, slot binding, text differences, illegible regions, proposed corrected record, correction section, verification section).
- The exact `reference:` citation back to the source file path (relative to `C:\temp\projects\b5ccg`).
- A `Promotion Trace` line stating: (a) was the result promoted? (b) if yes, to which file (with line reference); (c) if no, which AGENTS.md step (§3 proposal self-ID, §4 verification gate) was missing.
- Any contradictions with other scan attempts of the same card (e.g., `char_gkar.md` says diplomacy 4 vs `B5-0165` confirms 5; `char_delenn.md` `Dukat`/`2239` vs Nemotron's `Dukhat`/`2259`; `char_jeffrey_sinclair` pool D=5/I=6 vs scan D=4/I=0/L=3).

### Section 3 — Every Card-Scan File Inventory (`.agent/CARD-TEXT/`)
List all 74 (or more/less as counted by actual glob) `char_*.md` files. For each, cite: file path, author agent, version, `extracted_date`, `source_image`, `pool_record` file, `assessor_llm` entries (if any), `status`, whether it references `.agent/REPORTS/`, `.agent/SEED-*`, proposal v1/v2, and whether it appears in any `B5-*` report table.

### Section 4 — Every `.agent/REPORTS/` Scan-Related Entry
List all reports whose filenames or content reference card scanning (`B5-0028`, `B5-0033`, `B5-0034`, `B5-0086`, `B5-0090`, `B5-0093`, `B5-0095`, `B5-0102`, `B5-0103`, `B5-0104`, `B5-0106`, `B5-0107`, `B5-0112`, `B5-0124`–`B5-0174`, `B5-0164`, `B5-0165`, `B5-0166`, `B5-0167`, `B5-0168`, `B5-0169`, `B5-0170`, `B5-0151`, and any others that mention `char_`, `badge`, `pool`, `scan`, `card-text`, `proven-absent`, `unresolved`, `no-pool`, `canary`, `delenn`, `londo`, `gkar`, `buffy`, `freebuff`). For each, cite path, agent, card IDs mentioned, statistics cited, verdict, and any `reference:` links.

### Section 5 — Every Proposal / JSON / Data File Reference
List every file that claims to hold scan results or authoritative character data:
- `authoritative-character-data.json` (front matter, 4 character entries, `source_file` per entry, verification agents, authoritative reports).
- `scanned-character-data.json` (front matter, 4 entries, OCR notes, `next_step` stating stats not visible in OCR).
- `docs/proposals/card-pool-corrected-premiere-v1.json` and `.with-assessment.json`.
- `docs/proposals/premiere-corrected-v1.json` and `.with-assessment.json`, `.with-warning.json`.
- `docs/proposals/proposal-b5-card-scanning-system-v1.md` (evidence register, hypothesis ranking H1–H5, amendment procedure).
- `docs/proposals/proposal-b5-card-scanning-system-v2.md` (defect classes A–E + T, three-value contract `DIGIT`/`UNRESOLVED`/`PROVEN-ABSENT`, stage 0–9, reference tiers, block on scoring for `char_jeffrey_sinclair`, `char_lennier`, `char_kodath`).
- `docs/proposals/card-pool-diff-rollup-v1.md` (if it references scans).
- Any `.agent/SEED-B5-*` file (`SEED-B5-0167`, `0168`, `0169`, `0170`, `0174`, `v2-assessment.md`).
- `.agent/00_BOOT.md`, `.agent/AGENT_PROMPT.md`, `.agent/CARD-TEXT-PROPOSAL.md`, `.agent/VISION.md`, `.agent/HANDOFF*.md`, `.agent/TASK_LEDGER.md` (relevant rows only).
- `character-data-integrity-report.md`, `critical-data-integrity-crisis-report.md`, `final-analysis-correct-data.md`, `incorrect-files-assessment-report.md`, `character-card-audit-report.md`, `report-buffy-scanned-cards-v1.md`.
- `b5-0151-audit-results.json`, `or_models.json`, `verify-images/image-map.json`.
For each, state: file path, which card IDs are referenced, which statistics are claimed, whether the file claims `status: "Authoritative"`, whether it carries `source_of_truth`, whether it matches `docs/AUTHORITY_INDEX.md` (note: file does not exist), and whether its statistics agree with the printed-card readings recorded in `.agent/CARD-TEXT/*.md`.

### Section 6 — Why Completed Scans Were Not Recorded / Not Promoted
This is the **centerpiece**. For each completed scan that is missing from an authoritative list, explain exactly which step of `AGENTS.md` failed:
- Was there no `proposal` self-ID (`_proposal`, `_status`, `_authority`) in the file? (`AGENTS.md §3` — proposal self-identification.)
- Was the verification gate (`RUN_TESTS=1 sh compile.sh` exits 0) never run? (`AGENTS.md §4` — promotion; baseline rule about pre-existing failures.)
- Was there no different-family `assessor_llm` entry? (`AGENTS.md §1` — reviewer independence by model family; 83 free LLMs across 35 families available as of 2026-10-21; no different-family assessment = `unassessed_revision` not `assessed`.)
- Was the change not logged in `docs/DECISIONS.md`? (`AGENTS.md §4`, §2 build rules.)
- Does the scan result conflict with `authoritative-character-data.json` or `.agent/CARD-TEXT/` records? Show side-by-side values with citations.
- Does `.agent/TASK_LEDGER.md` have a `DONE` row for the scan, but no follow-up promotion row? Cite the ledger line numbers.
- Is `.agent/AUTHORITY_INDEX.md` missing (note: does not exist in repo), meaning no file was ever designated as the authoritative data domain per `AGENTS.md §3` Authority Designation Rule?
- Was a proposal file (`proposal-b5-card-scanning-system-v2.md`) filed with `status: "Provisional proposal - candidate-tier"` and never adopted? (`AGENTS.md §4`: promotion requires claim + gate + DECISIONS entry + claim release.)

### Section 7 — Cross-Reference Contradictions (Evidence Table)
One compact table (or sectioned list) showing: for each card ID (`char_jeffrey_sinclair`, `char_gkar`, `char_delenn`, `char_londo_mollari`, `char_susan_ivanova`, `char_vir_cotto`, `char_shal_mayan`, `char_stephen_franklin`, etc.), every source file that claims a statistic for it, with the claimed values and the file reference. Highlight every contradiction explicitly.

### Section 8 — Image References (`verify-images/` and `.agent/CARD-TEXT/.work-*`)
List all image files (`.jpg`, `.gif`) referenced by the scan reports (`verify-images/` folder, `.agent/CARD-TEXT/.work-b36/`, `.work-b50/`, `.work-b54/`). Note which cards have multiple scans (`Delenn.jpg.gif` vs `Delenn_Transformed.jpg`, etc.) and which cards have `imageKey` mapping to `null` in `image-map.json` (`dunar`, `durog`, `gsten`, `jadoc`, `khamak`, `kodath`, `nafar`, `nakal`, `tupari` — all missing from the image inventory, meaning no scan can be verified for those cards).

### Section 9 — Conclusion and Gaps
State what is known, what is unknown, what scans exist but are unverified (`UNRESOLVED` cards in `propose-b5-card-scanning-system-v2.md` section 8: `char_jeffrey_sinclair`, `char_lennier`, `char_kodath`), which files claim authority incorrectly (files that say `status: "Authoritative"` but are not named in `docs/AUTHORITY_INDEX.md` and are not referenced by a `DECISIONS.md` entry), and which promotion steps remain open.

## FORMAT (technical constraints)

- Output exactly ONE file: `scan-attempt-inventory-report.md` in the repo root.
- Markdown (`.md`), UTF-8.
- Every statistical claim has an inline citation: `(reference: <relative-file-path>)`.
- Every contradiction is shown side-by-side with the two values and both file paths.
- No fabricated statistics. If a file does not contain statistics for a card, say so explicitly (`"No statistics found in <file> for <card>"`).
- Provenance front matter at the top of the deliverable file: `author_llm`, `date`, `status: "Investigation Report — Observation Only, Not Authority"`, `reference_framework`.
- Sign your identity (`author_llm`) and do NOT list yourself as `assessor_llm`. If a cross-family assessment is needed but not performed, state: `"Different-family assessment: OUTSTANDING (per AGENTS.md §1)."`
- Do NOT commit, push, or edit any `premiere.json`, `CARD-TEXT/*.md`, `.agent/REPORTS/*.md`, proposal, or `.agent/SEED-*` file. This is observation only (`AGENTS.md §2`, §4, `CARD-TEXT/README.md` §1, `proposal-b5-card-scanning-system-v2.md` §9).
- At the end, include a `Promotion Trace` subsection that explicitly names, for each completed scan result, which `AGENTS.md` step (§3 proposal self-ID, §4 verification gate / `DECISIONS.md` entry / `AUTHORITY_INDEX.md` reference) is missing.

## CONSTRAINTS (hard rules — do not violate)

1. **No edits to any data file.** The pool (`b5ccg/resources/cards/*.json`), `.agent/CARD-TEXT/*.md`, `.agent/REPORTS/*.md`, `docs/proposals/*.json`, proposal `.md` files, `.agent/SEED-*`, and image files are read-only for this pass. (`AGENTS.md §2`: no external libraries, no mass rewrite; `CARD-TEXT/README.md` §1: do not edit `b5ccg/resources/cards/`.)
2. **No fabricated statistics.** Every number must come from a quoted file. If a file claims D=4 and another claims D=5 for the same card, quote both exactly and cite both files. Do not resolve the contradiction yourself (that requires a different-family assessment and a gated promotion row).
3. **Different-family independence.** Any claim that a scan was "verified" or "corrected" must name the assessing agent's family, and the family must differ from the authoring agent's family (`AGENTS.md §1`: reviewer independence by model family; 83 free LLMs across 35 families available; a same-family `MATCH` is not evidence).
4. **Data-Authority Gate verification.** Before naming any file as authoritative, check: (a) does it live at repo root or `docs/`? (b) does it carry `status: "Authoritative"` + `source: "HUMAN-SCANNED"` or equivalent provenance? (c) is it named by reference in `docs/DECISIONS.md` with a `rule-ID`? (d) do all other files in that domain include `source_of_truth` pointing to it? If any of (a)–(d) fails, the file is **not authoritative** — state which test failed.
5. **Every contradiction is shown.** The user wants to understand why scans were not promoted. Contradictions between `.agent/CARD-TEXT/*.md`, `scanned-character-data.json`, `authoritative-character-data.json`, proposal JSON files, proposal `.md` files, `.agent/REPORTS/*`, `.agent/SEED-*`, and `.agent/TASK_LEDGER.md` are the primary evidence — list them all.
6. **Every file referenced must exist.** Before citing `.agent/AUTHORITY_INDEX.md`, note it does not exist. Before citing a proposal adoption row, note `proposal-b5-card-scanning-system-v2.md` has `status: "Provisional proposal - candidate-tier, never truth until adopted"`. Before citing a DECISIONS entry for card-scan promotion, note no such entry exists in `docs/DECISIONS.md` (verify by search).
7. **No speculation presented as fact.** Any inference (e.g., "this scan was likely completed but not promoted because the verification gate was never run") must be marked as `INFERENCE — not directly stated in file:` and must cite the file that supports the premise (e.g., the missing `DECISIONS.md` entry, the missing `AUTHORITY_INDEX.md`, the proposal's `never truth` status, the `CARD-TEXT/README.md` §6 rule that nothing edits `b5ccg/resources/cards/`).

---

*This prompt was authored to produce a complete, verifiable, citation-rich inventory of every Babylon 5 character card scan attempt in the `b5ccg` repository — including completed scans that were never promoted to an authoritative list — without fabricating statistics, without overwriting any file, and with full provenance and constraint compliance.*
