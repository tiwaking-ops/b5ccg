---
document:
  title: "B5-0175 - Premiere and Deluxe character-printing census: 104 sealed reads, 161 reconciled records, 182-row mechanical comparison; row closed BLOCKED on a RED gate"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode-glm-5-3-flash-free-18", version: "glm-5.3-flash-free-2026-10-31"}
  created_date: "2026-10-31"
  last_modified_date: "2026-10-31"
  last_modified_by_llm: {name: "opencode-glm-5-3-flash-free-18", version: "glm-5.3-flash-free-2026-10-31"}
  assessor_llm: none
  agent_id: "opencode-glm-5-3-flash-free-18"
  claim: ".agent/CLAIMS/B5-0175.json (released at close-out as B5-0175-opencode-glm-5-3-flash-free-18.RELEASED.json)"
  unassessed_revision:
    - {author_llm: {name: "opencode-glm-5-3-flash-free-18", version: "glm-5.3-flash-free-2026-10-31"}, date: "2026-10-31", change: "all verification passes, the census workspace and this report", note: "no different-model-family reviewer ran in this session, so no assessor entry is claimed (AGENTS.md section 1). All reads are one family's (GLM)."}
---

# B5-0175 — Premiere and Deluxe character-printing scan

## Outcome: BLOCKED

The census deliverable itself is complete and re-runnable (below). The required
verification gate is **RED** (`RUN_TESTS=1 sh compile.sh`, exit 1, 16 of 42 gate
classes failing; evidence at `.agent/REPORTS/evidence/GATE-B5-0175.txt`). The
seed instructs not to mark DONE while a required gate is red, so the ledger row
is flipped **BLOCKED** with partial-progress reporting, per precedent
(B5-0173 closed BLOCKED on the same red gate on this date).

Attribution summary: this task edited no file under `b5ccg/`; 9 of the 16
failing classes were already failing in the most recent prior gate
(GATE-B5-0161, 2026-10-30); the 7 additional failures all share one symptom —
the working tree's `b5ccg/resources/cards/premiere.json` is a single-JSON-object
wrapper while HEAD's is an array ("registry declares cardCount=446 but the file
holds 1 cards", "expected JSON array in /cards/premiere.json"). That conversion,
plus working-tree edits to `effects-v0.json`, `effects-groups-v1.json` and
`docs/DECISIONS.md`, predate this session (premiere.json last written
2026-10-31 13:14:56 local; this session's claim started 2026-10-31T00:24:24Z =
13:24 local) and belong to another lane's uncommitted work.

## What was produced

All under `.agent/CARD-TEXT/.work-b175/` (observation, not authority):

| Artifact | Count / shape |
|---|---|
| `read/*.md` — sealed canonical read sheets | 104 (70 legacy convention, 34 new convention) |
| `out/premiere/*.md` — per-printing sheets | 92 |
| `out/deluxe/*.md` — per-printing sheets | 69 |
| `MANIFEST-readable.csv` — record→scan mapping | 161 rows, columns `set,id,title,imageKey,via,candidates` |
| `comparison.csv` — mechanical comparison | 182 rows (104 premiere + 78 deluxe) |
| `dimensions.csv` — scan dimensions | 104 rows, 0 failures, all ≥ 200 px |
| Re-runnable checks | `check-complete.ps1`, `inspect-dups.ps1`, `extend-manifest.ps1`, `capture-dimensions.ps1`, `assemble.ps1`, `report-digest.ps1` |

Reconciliation: every one of the 161 pool records (92 premiere + 69 deluxe) is
paired with at least one scan — 0 no-candidate, 0 orphans. The assembly plan has
127 rows: 104 fresh reads + 23 records whose best scan is a byte-shared
duplicate and therefore cites one canonical read sheet. 19 records pair with
more than one distinct scan (11 premiere, 8 deluxe), including char_gkar
(3 scans: base, -V, -AS) and two-scan records such as char_jeffrey_sinclair,
char_delenn, char_londo_mollari, char_bester, char_warren_keffer, char_lennier,
char_ashan, char_carn_mollari, char_gdrog, char_natoth.

## Comparison results (comparison.csv, 182 rows)

| Field | MATCH | CHANGED | REVIEW |
|---|---|---|---|
| title | 182/182 | 0 | 0 |
| type line | 182/182 | 0 | 0 |
| bottom-right orb | 170 | 11 | 1 |
| text (rules-only OR rules+flavour exact) | 50 | 132 | 0 |
| overall (union) | 49 | 133 | 0 |

- All 50 text-MATCH rows are deluxe; zero premiere rows match pool text. The 49
  fully-MATCH rows (all four fields) are all deluxe. The one text-MATCH row that
  is not fully-MATCH is `de_char_delenn_transformed` (text MATCH, bottom-right
  CHANGED: observed ABSENT vs pool 0).
- Mark column values across all rows: digits, `ABSENT` ×24 (observed absent on
  the scan) and `NONDIGIT:B` ×1 (char_minbari_telepath, whose printed orb glyph
  reads `B`; pool expects 8 — the single bottom-right REVIEW).
- The 11 bottom-right CHANGED rows (sheet vs pool `cost`):
  char_bester ABSENT vs 12 (premiere and deluxe), char_delenn_transformed ABSENT
  vs 0 (both), char_kalain ABSENT vs 9, char_lyta_alexander ABSENT vs 8,
  char_neroon 8 vs 4, char_gdrog 5 vs 6 (both), char_natoth 4 vs 5 (both).
- 27 of the 132 text-CHANGED rows have rules-only similarity 0 (19 premiere,
  8 deluxe) — e.g. char_centauri_agent/aide, char_carn_mollari,
  char_human_aide/agent/captain, char_lady_morella, char_lord_valo,
  char_lady_ladira, char_warren_keffer (both scans), char_lennier (-V),
  char_miagi_hidoshi, char_sandra_hiroshi, char_ashan, char_shakat, char_jadoc,
  char_minbari_agent, char_centauri_captain, plus deluxe
  de_char_jeffrey_sinclair (-AS), de_char_minbari_aide, de_char_narn_agent/aide.
  Full list re-derivable via `report-digest.ps1`.

## Mapping and acceptance evidence

- Manifest carries the seed-required fields (set, id, title, imageKey, mapped
  printing) for 161/161 records. The legacy-shaped manifest lacked `imageKey`;
  it was rebuilt via `extend-manifest.ps1` rather than hand-edited.
- Duplicate/alias flags: 0 duplicate ids, 0 duplicate imageKeys, 0 duplicate
  titles across both pools (`inspect-dups.ps1`). All 92 pre-existing top-level
  `.agent/CARD-TEXT/char_*.md` transcriptions overlap only premiere record ids;
  none was touched or overwritten by this task.
- Scan quality gate: 104 distinct scans measured (`capture-dimensions.ps1` →
  `dimensions.csv`), 0 failures, none under 200 px.
- Resolver recheck: `find-card-scan.ps1 -CardId char_gkar -NoPool` exits 0
  (resolves `G Kar.jpg.gif`, 305x439) — the seed's warning case is resolved.
- Input provenance: scan paths per record are in `MANIFEST-readable.csv`
  (`via`, `candidates`). Pool files compared against, never edited. Working-tree
  hashes at comparison time: premiere.json
  `bb3b5bad64d2cb723adb6897b8dd5bf9b04e6128f35c757a18e24afae99943c6`, deluxe.json
  `4acdba1faa0b65e56689d660e5dbb3336733dc6c713d8d2ded1ac0307c08d817`.

## Gate evidence and attribution

- Run: JDK 25 (`b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1`) on PATH, `RUN_TESTS=1`
  via `C:\Program Files\Git\bin\sh.exe compile.sh` from `b5ccg/`; log tee'd to
  `.agent/REPORTS/evidence/GATE-B5-0175.txt`. Build succeeded (253 files);
  gate summary: 26 passed, 16 failed of 42 classes; exit 1.
- Failing classes already red in GATE-B5-0161 (2026-10-30, 9 classes):
  HeadlessConformanceTest, HeadlessFixedSetupTest, HeadlessDrawCadenceTest,
  HeadlessSmokeTest, HeadlessDoubleRunProbe, HeadlessHumanSeatProbe,
  HeadlessGroupEffectProbe, HeadlessEnhancementEffectProbe,
  EffectCensusChecker.
- New failures (7), all with the wrapper symptom: CardSetManifestChecker,
  CardSetManifestCrossCheck, HeadlessCardIdNamespaceProbe,
  HeadlessCanonicalParityProbe, HeadlessUnimplementedTextTripwire,
  HeadlessEffectSchemaProbe, HeadlessParticipationGatesProbe
  (the last via "conflict card not found in loaded data: Limited Strike" after
  the pool failed to load: `event_affirm_alliance` unresolvable).
- Not this session's work: `git diff --stat` shows working-tree modifications
  to `premiere.json` (12,387 lines), `effects-v0.json` (74),
  `effects-groups-v1.json` (70), `docs/DECISIONS.md` (579); HEAD's premiere.json
  begins `[` (array), the working tree begins `{` (wrapper). File mtime
  13:14:56 predates this session's claim (13:24 local). This task's writes are
  confined to `.agent/CARD-TEXT/.work-b175/` and `.agent/REPORTS/`.

## Contract checks

- `run-dup-census.ps1`: PASS (0 duplicate task IDs).
- `lint-ledger.ps1`: PASS (151 rows), exit 0.
- `check-citations.ps1`: exit 1. B5-1925 check PASS; **WP-18b FAIL: 17
  unresolved `RB:` citations**, all in the working-tree `docs/DECISIONS.md`
  (e.g. `RB:III/conflict-participation`, `RB:IV/targeting-conflicts`). This
  task's workspace contains 0 `RB:` references; `docs/DECISIONS.md` is outside a
  scan task's permitted edits (seed: "Do not ... edit docs/DECISIONS.md"), and
  the specific unresolved refs are part of the same foreign lane's uncommitted
  working-tree changes (they are absent from HEAD's DECISIONS.md). Recorded here
  as pre-existing baseline for this row, not fixed.

## Contamination disclosure

Two records were **pool-exposed-before-seal**: for char_morden and
char_emperor_turhan, the pool `text` field was printed into the session before
those scans were read. Both sealed sheets carry the disclosure. The remaining
102 reads were pool-blind; the census order (seal all reads → build the
comparison pipeline → compare) was otherwise maintained.

## Known limitations of the mechanical comparison

- `abilities_status` is hardcoded REVIEW on all 182 rows: the badge-to-field
  assignment was never mechanically established, so the pool `abilities` column
  was not field-compared. It deliberately does not escalate `overall`.
- Pool `cost` semantics were established empirically after sealing: it is the
  bottom-right orb digit, empty for ambassadors. Pool `text` is treated as
  matched when it equals either the rules-only or the rules+flavour reading.
- New-convention sheets record `Cost:` as the raw top-left orb observation; it
  is surfaced in the output uninterpreted, not compared.
- Known broken aux artifacts (pre-existing): `MANIFEST.csv` `paths` column
  (`System.Object[]`) and `scan-usage.csv`; only `MANIFEST-readable.csv` is
  usable. `.agent/SHELL.knowledge.md` references `AGENT_LOOP.md`, which does
  not exist — stale pointer for the next session.

## Highest-value follow-ups (advisory, no authority)

1. Land or revert the foreign lane's wrapper conversion + DECISIONS edits, then
   re-run the gate and compare the failing-name set against the 9-class
   GATE-B5-0161 baseline.
2. Human review of the 27 similarity-0 text rows and the 12 bottom-right
   non-MATCH rows (sheets under `.agent/CARD-TEXT/.work-b175/out/`).
3. Establish the badge-to-field mapping so `abilities` can be compared and the
   hardcoded REVIEW retired.

## Close-out actions taken

Ledger row B5-0175 flipped OPEN → BLOCKED with report cell set; claim released
as `B5-0175-opencode-glm-5-3-flash-free-18.RELEASED.json`; heartbeat refreshed
to idle. Pool files, rulebook, existing transcriptions and sibling claims
untouched.
