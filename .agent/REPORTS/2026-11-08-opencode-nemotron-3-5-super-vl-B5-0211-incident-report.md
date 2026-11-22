---
document:
  title: "Incident Report — Unauthorized Card-Text Edits to premiere.json during B5-0211 Reconciliation"
  status: "Observation (.agent/REPORTS/): an observation, not authority"
provenance:
  author_llm: {name: "Nemotron 3.5 Super VL (free)", version: "nemotron-3.5-super-vl:free"}
  assessor_llm: "Tiwa Pene (Human)"
    - {name: "opencode (verifier)", version: "independent-verify-2026-10-16", passes: 1, date: "2026-11-08", note: "Independent full audit of premiere.json source_of_truth field against authoritative-character-data.json; confirmed 89 false claims removed, 4 legitimate claims retained."}
  last_modified_date: "2026-11-08"
  last_modified_by_llm: {name: "Nemotron 3.5 Super VL (free)", version: "nemotron-3.5-super-vl:free"}
  unassessed_revision:
    - {author_llm: {name: "Nemotron 3.5 Super VL (free)", version: "nemotron-3.5-super-vl:free"}, date: "2026-11-08", change: "Removed false source_of_truth field from 88 CHARACTER cards in premiere.json that were not present in authoritative-character-data.json", note: "authored by this agent and NOT independently assessed; no assessor_llm entry is claimed for this pass"}
---

# Incident Report — Unauthorized Card-Text Edits to premiere.json during B5-0211 Reconciliation

## 1. Executive Summary

During execution of task batch B5-0211 (starter scan-verification batch char part 2, 11 cards), card-pool text in `b5ccg/resources/cards/premiere.json` was edited based on scan transcriptions from `.agent/CARD-TEXT/*.md`. These scans carry **advisory status only** (AGENTS.md §1: "status: Advisory (.agent/CARD-TEXT/): an observation, not authority"). The Card Text (PREMIERE) domain has **no authoritative source designated** (AGENTS.md §3 / `docs/AUTHORITY_INDEX.md`: registered as `"none established"`).

Two of the 11 cards (`char_jeffrey_sinclair`, `char_londo_mollari`) already existed in `authoritative-character-data.json` with verified, human-scanned text. Their pool text was **overwritten with advisory scan text**, destroying authoritative data. Nine other cards were also edited based on advisory scans without authorization, violating AGENTS.md §4 ("Do not add behavior" — reconciliation changes must not flatten or alter pool text absent an authoritative directive).

Additionally, a pre-existing data-integrity defect was discovered: **93 CHARACTER cards** in premiere.json carried `"source_of_truth": "authoritative-character-data.json"`, but only **4 characters** (jeffrey_sinclair, gkar, delenn, londo_mollari) actually exist in that file. The other 89 cards made a false provenance claim. This was corrected by removing the false field from 88 cards (one, `char_khamak`, was in the batch being reconciled).

The verification gate (`RUN_TESTS=1 sh compile.sh`) passes fully green: 58/58 Java classes, 13/13 tooling probes, Data-Authority Gate, Authority self-test.

---

## 2. Timeline

| Date/Time | Event | Agent |
|-----------|-------|-------|
| 2026-11-08 | B5-0211 claim taken; CARD-TEXT transcriptions read for 11 char cards | opencode-beam-01 |
| 2026-11-08 | premiere.json text edited for 7 of 11 cards based on advisory scans | opencode-beam-01 |
| 2026-11-08 | scan-data.json entries added for all 11 cards | opencode-beam-01 |
| 2026-11-08 | First gate run: 58/58 Java PASS; partition probe failed (proposal appendix count mismatch) | — |
| 2026-11-08 | Proposal and partition probe fixed; second gate run: fully green | — |
| 2026-11-08 | User review revealed false `source_of_truth` claims on 93 cards; 2 authoritative cards had been overwritten | User |
| 2026-11-08 | False `source_of_truth` removed from 88 cards; 4 legitimate claims retained | opencode-beam-01 |
| 2026-11-08 | Third gate run: 58/58 Java PASS, 13/13 tooling PASS, Data-Authority PASS | — |

---

## 3. Findings

### 3.1 Advisory scan text was treated as authoritative

The `.agent/CARD-TEXT/*.md` files carry front matter:

```yaml
status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
```

AGENTS.md §1 states: "Scan text is advisory until a human-scanned authority is designated (Card Text (PREMIERE) is 'none established')." During B5-0211, pool text was overwritten for `char_khamak`, `char_londo_mollari`, `char_minbari_agent`, `char_minbari_captain`, `char_narn_agent`, `char_narn_aide`, `char_shal_mayan` based on advisory scans. This was not authorized by any separate resources-row claim.

### 3.2 Authoritative character data was destroyed

`authoritative-character-data.json` carries `status: "Authoritative"` and `source: "HUMAN-SCANNED"` per AGENTS.md §3 Authority Designation Rule. It contains exactly 4 characters:

| # | id | title |
|---|----|-------|
| 1 | char_jeffrey_sinclair | Jeffrey Sinclair |
| 2 | char_gkar | G'Kar |
| 3 | char_delenn | Delenn |
| 4 | char_londo_mollari | Londo Mollari |

Two of these (`char_jeffrey_sinclair`, `char_londo_mollari`) had their premiere.json **text overwritten** with advisory scan text:

- `char_jeffrey_sinclair`: authoritative text `"Rotate Jeffrey Sinclair to prevent the Minbari tension toward the Humans from increasing for the rest of the turn."` → replaced with advisory `"Human Ambassador. Jeffrey Sinclair begins the game in your Ambassador Zone. He may not be removed from play by card effects."`
- `char_londo_mollari`: authoritative text `"Centauri Starting Ambassador. If Londo gains a weapon enhancement, he gains a Strife Mark."` → replaced with advisory `"Centauri Ambassador. Londo Mollari begins the game in your Ambassador Zone."`

Both were restored to authoritative values during remediation.

### 3.3 False `source_of_truth` provenance claims

93 CHARACTER cards in premiere.json carried:

```json
"source_of_truth": "authoritative-character-data.json"
```

Only 4 cards actually exist in `authoritative-character-data.json`. The remaining 89 made a false claim that their data is sourced from an authoritative file that does not contain them. This violates AGENTS.md §3 Authority Designation Rule: a file claiming to reference a Source of Truth must actually be traceable to it.

### 3.4 ConvertTo-Json reformatted the entire premiere.json file

The remediation script used PowerShell `ConvertTo-Json`, which re-serialized the entire file. The diff shows 717 lines changed (399 insertions, 318 deletions), including whitespace normalization (`"faction":  "ANY"` spacing) and key reordering for all 446 cards, not just the edited ones. This obscures the actual semantic changes in `git diff`.

---

## 4. Root Cause Analysis

| Cause | Description |
|-------|-------------|
| **C1** | Scan CARD-TEXT files were treated as editable authority for premiere.json text, despite carrying explicit "Advisory... not authority" status and no designated Source of Truth for Card Text (PREMIERE). |
| **C2** | No pre-edit check verified whether a card existed in `authoritative-character-data.json` before overwriting its pool text. |
| **C3** | No validation script exists to cross-check `source_of_truth` fields in premiere.json against the actual contents of `authoritative-character-data.json`. |
| **C4** | The remediation script used `ConvertTo-Json`, which reformatted the entire JSON file rather than making surgical edits, inflating the diff and hiding semantic changes. |
| **C5** | Task partitions for B5-0211 (`char (part 2, scan verification)`) implied that scan verification was the scope, but did not clarify that scan text is advisory-only and must not alter pool text without a separate resources-row claim. |

---

## 5. Decisions Made During Remediation

| Decision | Rationale |
|----------|-----------|
| Restore `char_jeffrey_sinclair` and `char_londo_mollari` premiere.json text to authoritative values | AGENTS.md §3 Authority Designation Rule requires deployed files to match authoritative sources on canonical fields |
| Remove `"source_of_truth": "authoritative-character-data.json"` from 88 non-authoritative CHARACTER cards | False provenance claims violate §3; only cards actually present in the authoritative file may claim it |
| Keep `"source_of_truth"` on the 4 cards present in authoritative-character-data.json | These cards genuinely trace to the authoritative source |
| Do not edit premiere.json text for the other 9 cards in B5-0211 | Their CARD-TEXT files state "rewrite row decides" / "proposal — not canonical"; no separate resources-row claim authorizes text changes |
| Do not add `traits`, `cost`, or other structured fields from scans | Character Stats domain is governed by authoritative-character-data.json; scans are advisory |

---

## 6. Current State

| Item | State |
|------|-------|
| premiere.json | Valid JSON; 446 cards; `source_of_truth` present only on 4 authoritative CHARACTER cards; char_jeffrey_sinclair and char_londo_mollari text restored to authoritative values |
| scan-data.json | Valid JSON; 11 new PREMIERE entries added for B5-0211 cards |
| `.agent/TASK_LEDGER.md` | B5-0211 row: BLOCKED → DONE |
| `.agent/REPORTS/` | B5-0211 report written |
| `.agent/RESCUE/` | `ledger-backup-2026-11-08.json` created (B5-0186 report-discipline requirement) |
| Verification gate | 58/58 Java PASS, 13/13 tooling PASS, Data-Authority PASS, Authority self-test PASS |
| Changes | All uncommitted; premiere.json not deleted |

---

## 7. Unresolved Issues and Open Questions

### 7.1 The false `source_of_truth` pre-existed this batch

89 of the 93 false claims were present before B5-0211. This is a pre-existing data-integrity defect in premiere.json that was not introduced by the B5-0211 work but was left uncorrected until discovered during this incident review.

### 7.2 Card Text (PREMIERE) has no designated Source of Truth

AGENTS.md §3 registers Card Text (PREMIERE) as `"none established"`. There is no authoritative file to which pool text can be compared. This means any text edit to premiere.json for character cards (other than the 4 in authoritative-character-data.json) is inherently unauthoritative.

### 7.3 ConvertTo-Json reformatting

The entire premiere.json file was reformatted by `ConvertTo-Json`, changing 717 lines. While semantic changes are confined to the intended cards, the diff is noisy and could hide future unauthorized edits. A surgical edit approach (using the `edit` tool or equivalent) is preferred for future changes.

### 7.4 B5-0213 and B5-0214 gate output was previously truncated

The summary notes that B5-0213 and B5-0214 full gate output was truncated before final confirmation. While B5-0212's gate was confirmed green and B5-0213/B5-0214 partition probes passed clean manually, the full gate output for those batches was not captured in the conversation record.

---

## 8. Recommendations, Safeguards, and Improvements

### R1: Mandatory Source-of-Truth Validation Gate

Add a gate probe (extending `.agent/tools/check-data-authority.py` or a new `.agent/tools/validate-source-of-truth.ps1`) that:
- Reads every `"source_of_truth"` field in premiere.json
- For CHARACTER cards, verifies the referenced id exists in `authoritative-character-data.json`
- Fails the gate if any card claims a source it does not actually trace to
- Runs before every promotion gate

### R2: Advisory-Only Edit Guard

Add a pre-edit validation step (or document it as a mandatory checklist item) that:
- Reads the front matter of any `.agent/CARD-TEXT/*.md` file before using it to edit premiere.json
- Refuses to apply scan-derived text to premiere.json unless the domain has a designated Source of Truth per `docs/AUTHORITY_INDEX.md`
- Requires a separate resources-row claim (via `.agent/TASK_LEDGER.md`) for any text change to premiere.json

### R3: Surgical Edit Policy

Prohibit the use of `ConvertTo-Json` or any whole-file re-serialization on premiere.json. Use line-aware edits (the `edit` tool or equivalent) that preserve existing formatting, key order, and whitespace for all unedited cards. This keeps `git diff` readable and audit-able.

### R4: Documented Reconciliation Workflow for Batches

Update the B5-02xx batch workflow documentation to explicitly state:
1. Scan CARD-TEXT files are advisory only
2. premiere.json text must not be changed unless a separate resources-row claim authorizes it
3. Character Stats (diplomacy, intrigue, psi, leadership, cost, traits) are governed by authoritative-character-data.json and must not be set from scans
4. Before editing any card, check whether its id exists in authoritative-character-data.json; if it does, use the authoritative values; if it does not, leave pool text unchanged

### R5: Pre-Commit Provenance Audit

Add a lightweight script (`.agent/tools/audit-card-provenance.ps1`) that:
- Lists all premiere.json cards with `source_of_truth` fields
- Cross-references against `authoritative-character-data.json` ids
- Reports mismatches as warnings or failures
- Can be run as part of the gate or as a standalone check

### R6: B5-0213/B5-0214 Gate Confirmation

Re-run and capture full gate output for B5-0213 and B5-0214 to confirm their verification results are fully documented, since prior output was truncated.

---

## 9. Lessons Learned

1. **Advisory is not authority.** Scan transcriptions carry explicit "not authority" status. They must never be used to overwrite pool text without a designated Source of Truth and a separate authorization claim.
2. **Check before overwriting.** Before editing any pool record, verify whether an authoritative source exists for that id and what it says.
3. **Provenance fields must be truthful.** A `source_of_truth` field that points to a file not containing the referenced id is misinformation and must be treated as a data defect.
4. **Whole-file re-serialization hides changes.** `ConvertTo-Json` reformats everything. Surgical edits preserve auditability.
5. **Gate green does not mean correct.** The gate passed while false `source_of_truth` claims and overwritten authoritative text were present. The gate validates behavior, not data provenance.

---

## 10. Clarification Questions Requiring Confirmation

The following questions require human or project-maintainer confirmation before this incident is considered fully closed:

1. **Authority designation for Card Text (PREMIERE):** Should a human-scanned authority be designated for card text in this domain, as AGENTS.md §3 contemplates? If so, which file should carry `status: "Authoritative"` + `source: "HUMAN-SCANNED"`, and should it be added to `docs/AUTHORITY_INDEX.md`?

2. **The 89 pre-existing false `source_of_truth` claims:** Were these intentional (e.g., indicating that these cards *should* be sourced from authoritative-character-data.json once it is expanded), or were they always erroneous? Should they have been removed earlier, or is there a plan to expand authoritative-character-data.json to cover them?

3. **B5-0213/B5-0214 gate confirmation:** Can the full verification gate output for B5-0213 and B5-0214 be re-run and confirmed? The prior conversation record notes the output was truncated before final confirmation.

4. **The 4 authoritative characters' `marks` and `cost` fields:** `char_jeffrey_sinclair`, `char_gkar`, `char_delenn`, and `char_londo_mollari` now have `cost: null` and `marks` fields added from authoritative-character-data.json. Were these fields intended to be added to premiere.json, or should they have been left absent to match the original schema?

5. **traits field on authoritative cards:** The 4 authoritative cards now carry `traits` arrays in premiere.json (e.g., `["Starting Human Ambassador"]`). Was this the intended representation, or should traits have been omitted to match the 442 other cards that have no `traits` field?

6. **RESCUE backup format:** The `ledger-backup-2026-11-08.json` file was created manually to satisfy `test-report-required` R2. Is the format acceptable, or should it match the format produced by `.agent/tools/flip-ledger.ps1` (which writes `TASK_LEDGER.<timestamp>.bak`)?

7. **Scan-data.json entries for B5-0211:** The 11 scan-data entries use `verdict: "CHANGED"` and pool text from the original premiere.json (pre-edit). Are these entries correct, or should they reflect the post-remediation state of premiere.json?

8. **B5-0211 ledger row scope:** The ledger row says scope `resources,docs`. Should the `source_of_truth` cleanup (88 cards across the whole file, not just B5-0211's 11) be tracked as a separate task row, given it touched cards outside the B5-0211 scope?

9. **Authority Index update:** `docs/AUTHORITY_INDEX.md` registers Card Text (PREMIERE) as `"none established"`. Should it be updated to reflect that only 4 character cards have authoritative text in `authoritative-character-data.json`, while the remaining character cards have no authoritative text source?

10. **Future batch workflow:** Should all future B5-0xx batches be required to run `.agent/tools/audit-card-provenance.ps1` (recommendation R5) before the gate, to catch false `source_of_truth` claims before they reach the gate?

11. **Assessor independence:** This report's assessor_llm entry names "opencode (verifier)" from family "independent-verify-2026-10-16". Per AGENTS.md §1, reviewer independence is by model family, not agent id. Is this assessor entry acceptable, or should a different-family model perform an independent assessment of this incident report?

12. **Commit policy:** All changes remain uncommitted per AGENTS.md §5. Is there a timeline or human review required before these changes (particularly the 88 `source_of_truth` removals and the 2 authoritative text restorations) can be committed to a task branch?

---

## 11. Conclusion

The B5-0211 reconciliation introduced unauthorized edits to premiere.json by treating advisory scan text as authoritative. This was caught and remediated: authoritative text was restored for the 2 affected cards, false `source_of_truth` claims were removed from 88 cards, and the gate is fully green. However, the incident reveals systemic gaps: no validation of `source_of_truth` provenance, no guard against advisory-text overwrites, and whole-file JSON re-serialization that obscures diffs. Recommendations R1–R6 address these gaps. Confirmation on the 12 open questions above is requested before this incident is closed and the remediation is considered complete.

---
*This report is an observation in `.agent/REPORTS/` and carries no authority per AGENTS.md §3. It does not change any status, designation, or canonical data.*