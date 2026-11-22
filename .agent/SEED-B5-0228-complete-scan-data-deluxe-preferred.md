---
document:
  title: "Seeded prompt: generate complete Deluxe-preferred scan-data.json from physical scans (B5-0228)"
  status: "Advisory (.agent/): implementation seed for B5-0228"
provenance:
  author_llm: {name: "opencode (Pulse Alpha Free)", version: "pulse-alpha-free"}
  created_date: "2026-11-05"
  seeded_row: "B5-0228"
---

# B5-0228 — complete Deluxe-preferred card scan-data

## Owner ruling (2026-11-05)

**Do not scan a Premiere printing when a Deluxe printing supersedes it.**

The output covers one record per unique card design:

- 383 Deluxe printings where both printings exist;
- 63 Premiere-only printings;
- **total: 446 records**;
- 0 Deluxe-only printings were found in the current pools;
- no Premiere scan is used for an overlapping card unless the Deluxe scan is missing and the owner explicitly approves a fallback.

## Goal

Create a reproducible tooling pipeline that generates the complete root
`scan-data.json` from the physical card scans. The task is not a card-pool
rewrite, an engine implementation, or an authority promotion.

## Source material

- Card pools: `b5ccg/resources/cards/premiere.json` and `b5ccg/resources/cards/deluxe.json`
- Owner scan mapping: `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\sorted\MAPPING.json`
- Scan root: `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images`
- Resolution helper: `.agent/tools/find-card-scan.ps1` (or the same resolution logic factored into the new tool)
- Existing derived data: root `scan-data.json` (92 Premiere-character records only)
- Existing observations: `.agent/CARD-TEXT/<id>.md`

`.agent/CARD-TEXT/` is advisory and may guide verification, but a record copied
without checking the image is not a verified transcription. If an existing
record is reused, the report must say which source image and hash were checked.

## Required phases

### 1. Inventory and printing selection

1. Load both pools.
2. Pair Premiere/Deluxe printings by normalized printed title, the owner's
   `MAPPING.json`, and the canonical-key behaviour in `CardSetManifestChecker`.
   Do **not** assume `de_` + Premiere id; aftermath ids differ.
3. For every pair, select the Deluxe printing.
4. Emit a deterministic manifest listing all 446 selected printings and the
   63 selected Premiere-only cards.
5. Stop and report on ambiguous pairing, missing mapping, or duplicate
   selection. Do not guess.

Expected inventory:

- 383 selected `DELUXE`
- 63 selected `PREMIERE`
- 446 total

### 2. Scan resolution and provenance

For each selected printing, resolve the scan path through the owner mapping.
Record:

- source image path;
- SHA-256;
- byte size;
- pixel dimensions;
- mapped title / alias, if any;
- resolution status.

Missing or unreadable scans must be listed explicitly. They are findings, not
reasons to fabricate a record.

### 3. Verbatim transcription

For each selected image, record:

- title;
- type line;
- printed numbers, including absence of printed cost where applicable;
- printed traits;
- rules text, separately from flavour;
- flavour text;
- qualifiers and unresolved/illegible regions;
- reading method and magnification/cropping used;
- extractor identity and extraction date.

Physical printed cards are the text of record. The pool is comparison input
only. Do not let pool text influence the transcription.

### 4. Deterministic output

Generate root `scan-data.json` programmatically; do not hand-maintain it.
Use stable key ordering and UTF-8. Preserve or deliberately migrate the
existing 92-record character schema. A compatible shape is preferred, but any
schema change must include a migration note and a validation report.

Each record should carry at least:

- `cardId` and `printing`;
- source image path/hash;
- extraction provenance and date;
- printed fields above;
- verdict against the pool, where a pool record exists;
- illegible-region list.

Keep the generated file separate from any manifest unless the manifest is
small and intentionally part of the output contract.

### 5. Validation

The generator or validator must exit non-zero unless:

- the JSON parses;
- exactly 446 unique cards are present;
- exactly 383 are Deluxe and 63 Premiere-only;
- no overlapping card contributes a Premiere record;
- every source image exists and matches its recorded SHA-256;
- missing scans are reported, not hidden;
- output is reproducible from unchanged inputs.

Produce a comparison against the existing root `scan-data.json`:

- which existing 92 records are superseded by Deluxe scans;
- which selected Premiere-only records carry forward;
- which records cannot be reproduced and why.

Never silently discard an existing record.

## Scope boundary

Allowed:

- `.agent/tools/` generator/validator;
- root `scan-data.json` as the generated artifact;
- `.agent/` manifest/report/seed files;
- docs only if the owner approves an authority/schema note or DECISIONS entry.

Not allowed:

- edits to `b5ccg/resources/cards/`, census, effects or Java;
- rewriting pool text;
- implementing cards;
- designating `scan-data.json` authoritative without an owner ruling and
  DECISIONS entry;
- using `compile.bat` as promotion evidence;
- scanning all 829 printings contrary to the owner ruling;
- hand-editing generated output instead of fixing the generator.

## Acceptance

1. Inventory report shows 446 selected printings: 383 Deluxe, 63 Premiere-only.
2. Every selected scan is resolved or explicitly reported missing/unreadable;
   nothing is silently skipped.
3. `scan-data.json` parses and is reproducible from the recorded inputs.
4. Every record carries source image, SHA-256, extractor provenance and reading
   method; illegible regions are named.
5. Existing 92 records are reconciled through a written migration report.
6. No card-pool, census, effects or Java files are edited.
7. Any Java change, if unexpectedly required, keeps `RUN_TESTS=1 sh compile.sh`
   green under JDK 25 on PATH; tooling self-tests are recorded otherwise.
8. Report at `.agent/REPORTS/<date>-<agent-id>-B5-0228.md`; claim released;
   ledger flipped only after review.

## Promotion note

Generating a more complete derived artifact does **not** make it authoritative.
Authority requires a separate owner decision and, if adopted, a DECISIONS entry.
Until then, `scan-data.json` remains an observation/derived work product.

## First action

Run only the inventory/dry-run phase and publish the 446-card selection report.
Stop there if any pairing or mapping is ambiguous.
