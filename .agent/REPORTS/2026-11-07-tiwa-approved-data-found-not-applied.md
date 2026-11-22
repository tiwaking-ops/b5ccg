---
document:
  title: "Archive record: Tiwa-approved card data not applied to live premiere.json until 2026-11-07"
  status: "Evidence / archive note"
provenance:
  author_llm: {name: "opencode (Bale / opencode-cli)", version: "session", date: "2026-11-07"}
  assessor_llm: "Tiwa Pene (Human)"
  reviewer_pending: "Tiwa Pene (Human)"
  source:
    - "verified-character-stats-tiwa.json"
    - "b5-scanned-approved-tiwa.md"
    - "b5ccg/resources/cards/premiere.json"
    - "b5ccg/resources/cards/premiere.json.before-tiwa-approved"
    - "docs/proposals/premiere-scanned-candidate.json"
  notes: "This record documents the discovery date only; it is not an independent assessment."
---

# Archive record â€” Tiwa-approved data and live data divergence

Tiwa manually reviewed and approved 92 character-stat records and 6 card-text corrections in `verified-character-stats-tiwa.json`, including the human-approved report `b5-scanned-approved-tiwa.md`.

Those values remained outside the live game data file (`b5ccg/resources/cards/premiere.json`) until this pass. The approved data was available as candidate and backup material, but only a subset of it had previously been applied:

- tiwa-approved stat changes: 2 fields
- tiwa-approved text changes: 6 fields
- 422 records later entered the scan-candidate overlay
- 19 actual report cards had no usable fenced JSON block and were therefore left untouched

On 2026-11-07 the Tiwa-verified report was reconciled with the live premier data and the following scan-derived text corrections were applied:

- `char_kalain`
- `char_khamak`
- `char_kodath`
- `char_kosh_naranek`
- `char_lady_ladira`
- `char_lady_morella`
- `char_lennier`
- `char_londo_mollari`
- `char_lord_kiro`
- `char_lord_refa`

Archive locations:

- Prior premier snapshot: `b5ccg/resources/cards/premiere.json.backup`
- Pre-Tiwa-promotion snapshot: `b5ccg/resources/cards/premiere.json.before-tiwa-approved`
- Pre-scan-overlay snapshot: `b5ccg/resources/cards/premiere.json.before-scan-overlay`
- Pre-fabricated-text-fix snapshot: `b5ccg/resources/cards/premiere.json.before-fabricated-text-fix`
