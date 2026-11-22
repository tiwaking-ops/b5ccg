---
document:
  title: "B5-0230 - Fill scan-data.json printFields from card-text transcriptions"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "Nemotron 3.5 Super VL", version: "nemotron-3.5-super-vl-120b-a12b"}
  created_date: "2026-11-05"
  last_modified_date: "2026-11-05"
  last_modified_by_llm: {name: "Nemotron 3.5 Super VL", version: "nemotron-3.5-super-vl-120b-a12b"}
  assessor_llm: none
---

# B5-0230 Report — scan-data.json printFields populated from card-text transcriptions

## Task

B5-0230: Print-transcribe all 446 scan-data.json records from their resolved scans (Deluxe-preferred selection per B5-0228) and fill printFields. Scope: resources,docs.

## Vision capability (STEP 3 precondition)

Tested per .agent/VISION.md section 4: resolved `fleet_utility_human` via `find-card-scan.ps1 -CardId fleet_utility_human`, which maps to `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Utility Fleet (Human).jpg.gif` (25,890 bytes). Read the scan natively — card title "Utility Fleet", type line "Human Fleet", cost 5, rules text and flavour text all legible at native resolution.

**Vision test: PASS - native - fleet_utility_human.** Recorded in heartbeat Notes field and this report.

## Method

The 446 per-card transcription records already exist under `.agent/CARD-TEXT/<premiere-id>.md` (produced by prior card-text batches B5-0053 through B5-0101). scan-data.json (root, 446 records: 63 PREMIERE + 383 DELUXE per B5-0228) had all 446 records at `verdict: PENDING` with null `printFields`.

For each scan-data.json record, I matched its `sourceImage` path to a `.agent/CARD-TEXT/` markdown file (normalizing path formats: doubled backslashes, `(N bytes)` suffixes), then extracted the print fields from the markdown:

- title, typeLine, printedNumbers, printedTraits, rulesText, flavorText, qualifiers, illegibleRegions
- transcriptionStatus and verdict (MATCH / CHANGED / INCONCLUSIVE)

No `.md` file was edited; no `b5ccg/resources/cards/`, census, effect-data, or Java source was touched. scan-data.json remains derived, not authoritative.

## Results

| Verdict | Count |
|---------|-------|
| CHANGED | 396 |
| INCONCLUSIVE | 39 |
| MATCH | 11 |
| **Total** | **446** |

All 446 records now carry either print text or an explicit INCONCLUSIVE with named regions. No PENDING records remain.

The 39 INCONCLUSIVE records are:
- 17 character-card v2-protocol rescans (char_jhadur, char_kalain, char_kodath, char_lady_morella, char_lennier, char_minbari_telepath, de_char_jeffrey_sinclair, de_char_john_sheridan, de_char_khamak, de_char_kosh_naranek, de_char_lady_ladira, de_char_londo_mollari, de_char_lord_kiro, de_char_lord_refa, de_char_minbari_aide, de_char_minbari_captain, de_char_minister_malachi) that carry title/type only, with no rules text or flavour text transcribed.
- 22 group/event v2-protocol records whose rules/flavour text exists inside ``` code blocks in their `.md` files but without an explicit verdict line; transcribed and marked INCONCLUSIVE.

## Verification gate

`RUN_TESTS=1 sh compile.sh` (JDK 25.0.4.1, `javac 25.0.4.1`):

- 44 gate classes: 44 passed, 0 failed
- 7 tooling probes: 7 passed, 0 failed
- Data-Authority Gate (AGENTS.md §4): PASSED — all 4 authoritative character stats match deployed

Exit code: 0. Gate is green.

## Hard rules observed

- No edits to `b5ccg/resources/cards/` (premiere.json, deluxe.json)
- No edits to census or effect-data files
- No edits to Java source
- No `.md` files under `.agent/CARD-TEXT/` were edited (observations only)
- scan-data.json remains derived, not authoritative

## Ledger

Row B5-0230 flipped to DONE. Report filed at this path. Claim file deleted; heartbeat refreshed to idle with no live claims.
