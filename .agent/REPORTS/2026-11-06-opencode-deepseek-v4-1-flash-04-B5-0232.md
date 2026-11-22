---
document:
  title: "B5-0232 - repair the starter-deck proposal after assessment pass 2: counted section 4(4), 91-id batch partition, corrected DECISIONS block re-filed as UTF-8, authority index"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (DeepSeek V4.1 Flash Free)", version: "deepseek-v4.1-flash-free"}
  created_date: "2026-11-06"
  last_modified_date: "2026-11-06"
  last_modified_by_llm: {name: "opencode (DeepSeek V4.1 Flash Free)", version: "deepseek-v4.1-flash-free"}
  assessor_llm: none
  agent_id: "opencode-deepseek-v4-1-flash-04"
  claim: ".agent/CLAIMS/B5-0232-opencode-deepseek-v4-1-flash-04.RELEASED.json (released at close-out)"
  unassessed_revision:
    - {author_llm: {name: "opencode (DeepSeek V4.1 Flash Free)", version: "deepseek-v4.1-flash-free"}, date: "2026-11-06", change: "the proposal repair, the ledger re-partition, the DECISIONS re-filing, AUTHORITY_INDEX and CENSUS_TO_RULE_MAP, the AGENTS.md amendments, and this report", note: "no different-model-family reviewer ran in this session, so no assessor entry is claimed (AGENTS.md section 1). This is one family's work (DeepSeek) and is recorded as unassessed; a different-family pass 3 is the outstanding obligation."}
---

# Outcome: DONE

Task B5-0232, scope `docs`. Agent id `opencode-deepseek-v4-1-flash-04`.
`javac -version` recorded verbatim (boot step 2): `javac 25.0.4.1` (staged JDK 25
at `b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1/bin`, first on PATH).

Report for the repair half of the pass-2 remediation. The tooling half is
B5-0233 (`.agent/REPORTS/2026-11-06-opencode-deepseek-v4-1-flash-04-B5-0233.md`).

## Why this row exists

Assessment pass 2
(`.agent/REPORTS/2026-11-06-opencode-deepseek-v4-1-flash-04-assessment-starter-deck-proposal-v2.md`)
scored the pass-1 corrections: 4 of 6 verified, 2 defective, and 1 obligation
skipped. The defects were not data errors so much as statements that had drifted
from the data:

| Defect | What was wrong | Fix |
|---|---|---|
| D1 | Section 4(4) said "21 seed rows + 2 remediation rows", double-counting `B5-0225`/`B5-0226`; it called all rows `BLOCKED` when `B5-0217` is `DONE`; the ledger still encoded the stale 102 ids, sharing 56 with Appendix B instead of 44 | Section 4(4) rewritten from counted facts; new section 4.1 partition table; ledger rows `B5-0206..B5-0214` re-scoped to the live 91; `B5-0215`/`B5-0216` retired |
| D2 | The 23 `char_*` ids were called transcription work | Reclassified as **scan verification** — all 23 already carry pool text and lack only a `scan-data.json` record |
| D3 | Seven of eight `RB:` citations were census class names with an `RB:` prefix, and were absent from `docs/RULE_INDEX.md` | Citation set shrunk to one that resolves; the class mapping moved to `docs/CENSUS_TO_RULE_MAP.md` |
| D4 | The 2026-11-05 DECISIONS entry was appended as UTF-16LE into a UTF-8 file, so `check-citations.ps1` could not see any citation inside it | Entry re-filed as UTF-8 in place (6,400 bytes of the file, nothing else), with a corrected body |
| — | `AUTHORITY_INDEX.md` registered no domain for the data the proposal actually rests on; the card-census row was registered as a Source of Truth although the file is derived | Card Text and Starter Deck Rosters registered as **no authority established**; Card Census corrected to derived |

## What changed, file by file

**`docs/proposals/proposal-starter-deck-card-transcription-and-implementation-v1.md`**
15,870 → 21,101 bytes, 8 hunks, +69 / −20 lines, still UTF-8 with CRLF and no BOM.
Front matter: `_authority` reduced to the bare registered path plus a new
`_authority_note`; `last_modified_by_llm` updated; the DeepSeek pass-2 entry
appended to `assessor_llm`; the Nemotron entry **moved out of `assessor_llm` into
a new `editorial_passes` block**, because it was an edit and not an independent
assessment. Body: the section 3 note extended with the re-partition; section 4(4)
replaced with the counted version and the new section 4.1; section 6 rewritten
in the past tense with the ten duplicate ids now enumerated; section 7 rewritten
to point at the DECISIONS entry and `docs/CENSUS_TO_RULE_MAP.md`.

Section 4.1 is generated from the live data, not typed:

| Row | Cards | | Row | Cards |
|---|---:|---|---|---:|
| B5-0206 aftermath | 10 | | B5-0211 char (scan verification) | 11 |
| B5-0207 aftermath + loc | 8 | | B5-0212 event | 14 |
| B5-0208 agenda + enh | 8 | | B5-0213 fleet | 10 |
| B5-0209 conf | 9 | | B5-0214 fleet | 9 |
| B5-0210 char (scan verification) | 12 | | B5-0215 / B5-0216 | retired |

**`.agent/TASK_LEDGER.md`** 182,452 → 183,457 bytes, UTF-8, CRLF, no BOM.
`B5-0206..B5-0214` re-scoped; `B5-0215` and `B5-0216` marked
`MERGED INTO PRIMARY BATCHES` with no unique scope, following the existing
`B5-0225`/`B5-0226` precedent rather than inventing a new state; `B5-0225`
re-stated as 7 remaining ids (`enh_upgraded_defenses` gained a scan record).
Every row was rewritten through `append-ledger.ps1`-style whole-file writes, never
`Add-Content` (AGENTS.md section 5). Pre-edit copy at
`%TEMP%\TASK_LEDGER.b5-0232.bak`.

**`docs/DECISIONS.md`** 261,990 → 263,183 bytes, now **pure UTF-8, zero NUL
bytes**. The conversion was surgical: bytes `[252715..259115]` (the UTF-16LE
block plus the lone `0A` separator) were replaced with UTF-8 bytes ending in
`CRLF`; the prefix and the following 2026-11-06 entry are byte-identical. The
entry body was rewritten with the corrected counts, the citation set reduced to
`RB:IV/aftermath-cards`, an explicit statement that the census class is an engine
taxonomy and not a rulebook division, and a new six-point amendment recording
this repair. Line numbers **after** the entry shift by −6; nothing before it
moves.

**`docs/AUTHORITY_INDEX.md`** — Card Text (PREMIERE) rewritten: the old row
named a directory under `.agent/` as a Source of Truth, which the Authority
Designation Rule forbids; it now records *none established* and labels
`scan-data.json` (446 records, LLM-extracted, `extractionProvenance` per record)
as working evidence. Starter Deck Rosters (PREMIERE) added on the same terms.
Card Census corrected from "Source of Truth" to a derived artefact — a proposal
could previously have named it in `_authority` and passed. Each new domain cites
B5-0232.

**`docs/CENSUS_TO_RULE_MAP.md`** (new, 3,330 bytes) — the eight census classes
with their live counts and a rulebook anchor that resolves in
`docs/RULE_INDEX.md`. This is the artefact D3 was missing: it makes the correct
citation available once, instead of each author inventing one.

**`AGENTS.md`** — section 1 gains the editorial-pass rule (an edit belongs in
`last_modified_by_llm`/`unassessed_revision`, never `assessor_llm`); section 3
replaces the enforcement claim that no script performed with the checker and
probe that now do. Front matter `last_modified_by_llm`/`last_modified_date`
updated and an `unassessed_revision` entry appended.

## Verification

Independently recomputed from live data with `.agent/tools/proposal-census.py`
and re-checked by `.agent/tools/check-proposal-partition.ps1` (11 checks, 0
failures):

```
starters=146  A=91  B=80  overlap=44
P1  Appendix A equals computed A (91)                 PASS
P2  Appendix B equals computed B (80)                 PASS
P3  every Appendix B census class matches the census  PASS
P4  Appendix A heading states 91                      PASS
P5  Appendix B heading states 80                      PASS
P6  section 4.1 union equals Appendix A (91)          PASS
P7  no id appears in two section 4.1 rows             PASS
P8  every section 4.1 row count equals its id count   PASS
P9  no section 4.1 row exceeds 15 ids                 PASS
P10 every section 4.1 row equals its ledger row       PASS
P11 ledger implementation rows union to Appendix B    PASS
```

`check-citations.ps1`: 18 unresolved `RB:` citations, unchanged from the
pre-change baseline and now pinned by `.agent/CITATION_BASELINE.txt`. Before
this task the tool could not read the 2026-11-05 entry at all; afterwards it
reads it and finds the single citation it contains resolves. Dangling report
citations went from 1 to 0 once the two reports for this task were filed.

Full gate, re-run on the final close-out tree (after the ledger rows were flipped
to `DONE` and the correction note was added to the 2026-11-06 B5-0231 entry):
`RUN_TESTS=1 sh compile.sh` exit 0, `Summary: 44 passed, 0 failed (of 44 gate
classes run)`, `Tooling probes: 12 passed, 0 failed`, `Data-Authority Gate
PASSED`.

## Carried, not fixed

* **18 pre-existing unresolved citations**, all in DECISIONS entries older than
  `docs/RULE_INDEX.md` (baseline rule, AGENTS.md section 4). Itemised in
  `.agent/CITATION_BASELINE.txt`.
* **One of them is recent:** `RB:V/agenda-cards` inside the 2026-11-06 B5-0231
  entry. It is the same class name that D3 removed from the starter-deck entry
  (agenda cards live in division IV, not V). It is left in place because the
  B5-0231 entry is a closed, logged record and a later pass can fix it while
  lowering the ratchet count; it is not left in place because it is correct.
* **`authoritative-character-data.json` carries `status: "HUMAN-SCANNED"` rather
  than `status: "Authoritative"`** in its `metadata` block. It is designated by
  `AUTHORITY_INDEX.md` and `docs/DECISIONS.md`, so the designation exists; the
  literal field does not match the rule's wording. Not touched — it is
  human-scanned source data and outside this claim.
* **29 pre-existing proposals have no `_proposal` marker.** They are listed in
  `.agent/PROPOSAL_MARKERS_BASELINE.txt` and exempt. Four of them are not even
  valid JSON (three contain `//` comments, one begins with a UTF-8 BOM). The
  list may only shrink.

## Reproduce

```
python .agent/tools/proposal-census.py --check
powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/check-proposal-partition.ps1
powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/check-proposal-markers.ps1
powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/test-encoding-guard.ps1
powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/test-citation-ratchet.ps1
```

Rule-ID touched: `RB:IV/aftermath-cards` (the division the transcription scope
consumes; see `docs/CENSUS_TO_RULE_MAP.md`).
