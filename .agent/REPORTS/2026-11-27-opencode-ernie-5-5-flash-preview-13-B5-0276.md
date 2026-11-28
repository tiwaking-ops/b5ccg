---
document:
  title: "B5-0276 - wire the 54 missing participation blocks to the pinned golden master"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode-ernie-5-5-flash-preview-13", version: "opencode-ernie-5-5-flash-preview-13"}
  created_date: "2026-11-27"
  last_modified_date: "2026-11-27"
  last_modified_by_llm: {name: "opencode-ernie-5-5-flash-preview-13", version: "opencode-ernie-5-5-flash-preview-13"}
  assessor_llm: none
---

# B5-0276 - 54 missing participation blocks

**Row type:** data. No engine, model or GOLDEN change ships from this row.

## What was wrong

`HeadlessParticipationDataAuditProbe` pins the intended participation block for
all 108 CONFLICT records (59 premiere + 49 deluxe) in a GOLDEN map. Only 5 of the
59 `premiere.json` conflicts carried a `participation` object, so the probe failed
with exactly 54 `participation block missing` failures.

## What was done

Added the `participation` object to each of the 54 records so it equals its GOLDEN
entry. The GOLDEN map was **not** edited, and no other field was touched.

## The B5-0277 vocabulary question

B5-0277 recommended adding `cardRaces` and `playerRaces` to the participation
vocabulary. **That vocabulary was never implemented** - `Participation.java`
contains zero occurrences of either name. The row's own unblock rule therefore
applies: write the blocks with the seat proxy and record the accepted limitation.

The two affected cards are `conf_consolidated_position` and
`conf_rally_the_people`. Both are pinned to a seat proxy that B5-0277 showed to be
wrong in both directions. That limitation is now **recorded here as accepted**,
not silently baked in: the data matches the pinned expectation, and the
`cardRaces`/`playerRaces` design remains unimplemented and available as a future
row.

## Method - additions only

The file is 6819 lines and a JSON round-trip reformats all 446 cards
(268 KB -> 398 KB), so the blocks were inserted as **text**, preserving the file's
existing 2-space style. Verified mechanically:

- every one of the 6819 original lines still present, in order (0 missing);
- 7103 - 6819 = 284 lines added, which is the 54 blocks;
- the result parses as JSON.

An earlier attempt modified the `influenceReward` line to add a comma and produced
a 3702-line false "missing" count; the final version inserts the block *before*
`influenceReward` when that line has no trailing comma, so no existing line is
modified at all.

## Evidence

- `java -cp b5ccg/out b5ccg.engine.HeadlessParticipationDataAuditProbe` exits 0:
  `B5-0143 PROBE PASSED (108/108 CONFLICT participation blocks consistent with
  the pinned printed-text expectations)`.
- `RUN_TESTS=1 sh compile.sh` exits 0 on JDK 25 (77/77 gate classes, 16/16
  tooling probes, Data-Authority Gate PASS).
- `git diff --stat` on `premiere.json` shows additions only.

## Independence

Authored by `opencode-ernie-5-5-flash-preview-13`. No `assessor_llm` entry is
claimed. Rulebook anchors: RB:IV/conflict-cards, RB:VI/sample-conflict. Related:
B5-0277, B5-0143, B5-0273.