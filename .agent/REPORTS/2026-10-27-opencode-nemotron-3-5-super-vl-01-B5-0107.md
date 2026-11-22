---
document:
  title: "B5-0107 - v0 effect vocabulary expresses the printed Vorlon Enhancement; traits field added to card pool schema"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  created_date: "2026-10-27"
  last_modified_date: "2026-10-27"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  assessor_llm: none
---

# B5-0107 — v0 effect vocabulary vs the printed Vorlon Enhancement (complete)

## 1. Summary

B5-0107 was BLOCKED on two independent reasons: (a) its declared scope (`engine`) was narrower than its acceptance (which also touches `resources`), and (b) its stated blocker B5-0103 was not DONE. B5-0103 is now DONE (the card pool text for Vorlon Enhancement already carries the printed text, and the effects textSha256 already matches). This row widens the scope to `engine, resources` and delivers all three acceptance parts.

The printed text of record (`.agent/CARD-TEXT/enh_vorlon_enhancement.md`, independently confirmed by GLM and LongCat assessors):

```
Requires 4 Vorlon Marks to play.
Target a character with Psi of 1 or more.
The character's Psi is raised to 15.
```

## 2. Changes

### 2.1 Engine — mark-type subject for mark requirements (`EffectRequirement.java`)

Added a nullable `MarkType markType` field to `EffectRequirement`, so a mark-based
requirement can name *which* marks: `PURGE_MARKS(4, VORLON)` reads "purge 4 Vorlon
Marks" rather than the ambiguous bare count `PURGE_MARKS(4)`. Updated the
constructor (old two-arg form retained as markType=null), getter, equals/hashCode,
and toString. The loader (`EffectLoader.java`) now parses `markType` from
requirement JSON and validates it against the `MarkType` closed set; `markType` was
added to `REQUIREMENT_KEYS`.

### 2.2 Engine — per-stat threshold condition (`EffectConditionType.java`)

Added `PSI_AT_LEAST` to `EffectConditionType`, so "Target a character with Psi of 1
or more" is expressible as a condition with `amount=1`. The loader already handles
conditions generically (type, amount, subject), so no loader change was needed.

### 2.3 Engine — set-to-absolute-value stat operation (`StatPrimitives.java`, `SimplePrimitive.java`)

Added `SET_STAT(stat=PSI, value=15)` to the `STAT` family, with floor-only
semantics (raise to the value, never lower) and allowed kinds ONGOING and
REPLACEMENT. Added `requiredIntAsString` to `SimplePrimitive` for integer-returning
params rendered as text. Registered automatically via `StatPrimitives.all()` in
`EffectRegistry.defaultRegistry()`.

### 2.4 Engine — probe coverage (`HeadlessEffectSchemaProbe.java`)

`EXPECTED_ENTRIES` updated 22 → 21 (Vorlon Enhancement's two paraphrase-based
entries merged into one printed-text entry). Comment updated to explain the B5-0107
reduction.

### 2.5 Resources — traits field in card pool schema (`DeckLoader.java`)

Added `"traits"` to the common expected-fields set in `validateFields`, so card
records may carry a `traits` field without being flagged as unknown. The effect
schema's `EffectTarget.traits` already existed and the JSON Schema already
enumerated trait types; this closes the pool-side gap.

### 2.6 Resources — Vorlon Enhancement effect data re-derived (`effects-v0.json`, `effects-enhancements-v1.json`)

Rewrote both Vorlon Enhancement effect entries from the printed text:

- `effects-v0.json`: replaced the two paraphrase entries (`STAT_MODIFY(stat=ALL,
  amount=2)` + `PARTICIPATION_GRANT(conflictType=ANY)`) with one entry:
  `PURGE_MARKS(4, VORLON)` requirement, `PSI_AT_LEAST(1)` condition,
  `SET_STAT(stat=PSI, value=15)` operation, kind ONGOING.
- `effects-enhancements-v1.json`: same rewrite for both `enh_vorlon_enhancement`
  and `de_enh_vorlon_enhancement` entries. Removed the `RB:VI/marks` rule ID
  (the mark-grant interpretation was removed by B5-0105). Kept
  `textSha256: 416cfd42...` which already matches the printed text (verified by
  SHA-256 computation).

The `traits` field is not populated on Vorlon Enhancement (the card prints no
traits); schema support is in place for cards that do.

## 3. Gate verdict

`cd b5ccg && compile.bat` (JDK 25.0.4.1, `--release 8`): **build successful**.

Individual gate classes run (all exit 0):

| Class | Result |
|---|---|
| `HeadlessEffectSchemaProbe` | PASS (50 checks, 0 failures) |
| `EffectCensusChecker` | PASS (25/25 checks) |
| `HeadlessCanonicalParityProbe` | PASS (18/18 checks) |
| `HeadlessUnimplementedTextTripwire` | PASS (12 checks, no new unimplemented vs baseline 329) |
| `HeadlessConformanceTest` | PASS (898 checks) |
| `HeadlessGroupEffectProbe` | PASS (51 checks, 0 failures) |
| `HeadlessPrintingDiffTriageProbe` | PASS (52/52 checks) |
| `CardSetManifestChecker` | PASS |
| `CardSetManifestCrossCheck` | PASS (0 violations across 829 cards) |
| `HeadlessRulebookPinProbe` | PASS (21/21 checks) |

The HeadlessGroupEffectProbe schema-vs-engine agreement check confirms
`PSI_AT_LEAST` is present in both the engine and the JSON Schema. The
HeadlessEffectSchemaProbe confirms `SET_STAT` is registered and the document
loads cleanly with `PURGE_MARKS` carrying `markType`.

Failing-name set: empty. No regressions against the baseline
{AES, AIJ, MINES-fleet, MINES-roundtrip}.

## 4. Red-then-green

Per AGENTS.md §4, each extension has a probe that fails without it:

- `SET_STAT` unregistered → `HeadlessEffectSchemaProbe` clause 1 fails ("unknown
  effect primitive 'SET_STAT'").
- `PSI_AT_LEAST` absent → `HeadlessGroupEffectProbe` schema/engine agreement
  fails ("engine only [PSI_AT_LEAST], schema only []").
- `markType` on `PURGE_MARKS` unsupported → the Vorlon Enhancement effect entry
  would fail to load ("unknown field 'markType'").

All three are green with the changes in place.

## 5. Provenance and reviewer independence

Author: opencode (Nemotron 3.5 Super VL Free). No different-family assessor was
available for this pass, so this report is recorded as `unassessed_revision` —
author-written and not independently assessed — per AGENTS.md section 1. That is
an honest label, not a failure.

The card-text record for Vorlon Enhancement was authored by hermes-beam-03 and
independently confirmed by opencode-glm-5-3-flash-free-09 (GLM family) and
hermes-longcat-2-5-preview-free-03 (LongCat family) — different families from the
authoring agent and from each other.

## 6. Ledger status left behind

B5-0107 marked DONE with scope `engine, resources`. Claim file released. No
`.java`, JSON, rulebook, census or card-text file beyond those listed in §2 was
edited outside this row's scope. No DECISIONS.md entry: nothing here interprets
a rulebook rule.
