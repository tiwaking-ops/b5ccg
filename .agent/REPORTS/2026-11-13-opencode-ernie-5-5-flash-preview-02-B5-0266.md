---
document:
  title: "B5-0266 - owner ruling that the card prints Narn, not Nam; last OPEN text conflict closed"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5-5-flash-preview-2026-11-13"}
  created_date: "2026-11-13"
  last_modified_date: "2026-11-13"
  last_modified_by_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5-5-flash-preview-2026-11-13"}
  assessor_llm: none
related_task: "B5-0266"
---

# B5-0266 - the last OPEN text conflict

## What the owner ruled

That the card prints **Narn**, not `Nam`, and that the font is poor enough that the lettering meshes and defeats vision LLMs.

## Why the earlier reasoning was wrong

B5-0265 left `conf_euphrates_treaty` OPEN on this basis: `scan-data.json` and the `.agent/CARD-TEXT/` native image read both print `Nam`, and two independent readings agreeing looked like corroboration, so substituting `Narn` would have been inventing a reading.

That treats agreement as strength without asking whether the two readers could fail the same way. A font defect is a shared failure mode: two reads of the same degraded glyphs reproduce the same misread, and the agreement count goes up while the accuracy does not. The case is a clean counterexample to the rule I applied.

The practical test for the transcription pipeline: **agreement between records corroborates only when the failure modes are independent.** Two reads of the same scan through the same kind of degradation are one read, counted twice.

## What changed

`conf_euphrates_treaty` text set to the scan candidate with its mojibake dash restored to U+2014:

> Unique. Target the Narn or the Centauri. Narn — Centauri tension drops by 1. Narn and Centauri characters gain +2 Diplomacy while participating in this conflict. If successful, the target race gains +1 influence, and gains +1 additional influence for each 10 strength with which the conflict succeeded. If it fails, the other race gains both these benefits.

Conflict status `RESOLVED_BY_USER`, `approvedBy` "Tiwa Pene (Human)", dated 2026-11-13, with both rejected candidates and the ruling in `note`. The same text is deployed to `premiere.json`.

`effects-v0.json`: the entry's `provenance.textSha256` was re-pinned (its operation is `TENSION_CHANGE_ALL_OTHERS`). Counts unchanged, 242 / 233.

**0 OPEN text conflicts remain in the Source of Truth.**

## Verification

| run | result |
|---|---|
| `_b50266-gate.log` | not run — stale build lock from a killed process |
| `_b50266-gate2.log` | red — `HeadlessEffectSchemaProbe`, 1 hash mismatch (`conf_euphrates_treaty`) |
| `_b50266-gate3.log` | **58 passed, 0 failed of 58 gate classes; tooling probes 14 passed, 0 failed; Data-Authority Gate PASSED** — 446 cards on 28 fields, 92 characters |

## Limitations

1. The applied text is the scan candidate, not a fresh read. I still cannot see the card; the ruling supplies the one word that was in doubt, and everything else is the existing record.
2. The `effects-v0.json` operation (`TENSION_CHANGE_ALL_OTHERS`) was written against the template text. It is plausible for the printed card but was not re-derived. It belongs to the wiring row, alongside the 11 operations flagged in the B5-0265 report.
3. Two earlier edits in this task produced invalid JSON (a dropped closing quote, and before that a dropped structural comma). Both were caught by validating before writing and rolled back from backups. Recorded in the B5-0265 report; repeated here because the same class of mistake recurred.

## Files touched

- `authoritative-premiere-card-data.json` (1 card, 1 conflict closed)
- `b5ccg/resources/cards/premiere.json` (1 card text)
- `b5ccg/resources/effects/effects-v0.json` (1 provenance hash)
- `docs/DECISIONS.md` (B5-0266 entry appended and verified; CRLF normalised again — see below)
- `.agent/TASK_LEDGER.md` (B5-0266 row)

## Tool defect confirmed twice

`new-decisions-entry.ps1` appends with CRLF regardless of the file's existing convention. It added 19 CRLF lines to an LF file this time, after adding 44 in B5-0265. Each time the encoding guard caught it and each time I normalised afterwards. The tool that exists to prevent encoding damage is a reliable source of it; it needs its own row.