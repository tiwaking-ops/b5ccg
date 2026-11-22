---
document:
  title: "B5-0306 - Reclassify and wire the 25 R-06 misroutes - DONE"
  status: "Report"
provenance:
  author_llm: {name: "opencode (Hy4 flash Free)", version: "hy4-flash-free-2026-11-22"}
  created_date: "2026-11-22"
  last_modified_date: "2026-11-22"
  last_modified_by_llm: {name: "opencode (Hy4 flash Free)", version: "hy4-flash-free-2026-11-22"}
  assessor_llm: none
  note: "Author-written and NOT independently assessed. No assessor entry is claimed."
---

# B5-0306 - Reclassify and wire the 25 R-06 misroutes - DONE

## 1. Authority and prerequisite

B5-0290 recorded the independent reclassification of the 25 B5-0263 Bucket B
misroutes from the printed text of `authoritative-premiere-card-data.json` (SoT
per B5-0262). R-05 chose the relaxed flag-equality join and B5-0305 gave that
ruling effect. This row is the wiring half: it reclassifies the census records,
registers the engine literals, and proves all three lands together.

## 2. Changes

`b5ccg/resources/census/effect-census.json`:

- 25 records moved out of VANILLA/TRAIT_ONLY into their B5-0290 derived class:
  RESTRICTION 15, ONE_SHOT 4, COST_MODIFIER 2, DECK_HAND 1, TRIGGERED 1,
  STAT_MODIFIER 1, BESPOKE 1.
- `covered` flipped false to true for the same 25 titles.
- Measured after the change: 446 records, 413 covered (was 388); remaining
  behaviour-free records VANILLA 29 + TRAIT_ONLY 8 = 37.

`b5ccg/src/b5ccg/engine/CardEffects.java`:

- 25 ids added to `CHARACTER_BEHAVIOUR_REFERENCES`.
- 25 clauses added to `BEHAVIOUR_CLAUSES`, each carrying the printed text from
  the designated SoT. `ClauseKind.STAT_MODIFIER` magnitude 0 is an advisory
  placeholder, as in B5-0302/B5-0303: no v0 primitive expresses these effects
  exactly and `clausesFor` is not yet a game-code consumer for these ids. The
  printed text is the record; no behaviour is claimed to be enforced in play.

`b5ccg/src/b5ccg/engine/B50306MisrouteWiringProbe.java` (new, registered in
`b5ccg/compile.sh`) checks, for all 25: census class equals the B5-0290
derivation, `covered` is true, the id is in `behaviourReferences()`, the id is in
`BEHAVIOUR_CLAUSES`, `clausesFor(id)` is non-empty and carries printed text.
Locally it passes 178/178 checks. Before this change the probe fails: the ids,
clauses, class flips and covered flips are all absent.

## 3. Starter visibility

14 of the 25 are starter cards (the 12 Colonial/Homeworld/Picket fleets, Ja'Doc
and Talia Winters). They are now behaviour-bearing and covered, and are named in
`behaviourReferences()`, so `HeadlessUnimplementedTextTripwire` sees them as
implemented rather than hiding them behind `BEHAVIOUR_FREE`. No baseline or
drift check was changed.

## 4. Verification

`RUN_TESTS=1 sh compile.sh` on staged JDK 25 (`javac 25.0.4.1`), session-private
output dir: **exit 0**, 77/77 gate classes (up from 76 with the new probe),
16/16 tooling probes, Data-Authority Gate PASS, failing-name set empty.
`B50306MisrouteWiringProbe`, `EffectCensusChecker` and
`HeadlessUnimplementedTextTripwire` all PASS. Evidence: `gate_b50306.log`.

## 5. Scope boundary

No rulebook, SoT, deck list, scan-data or evidence file was edited. The 37
remaining VANILLA/TRAIT_ONLY records keep their classes and `covered=false`;
under the R-05 ruling and B5-0305 they are exempt from the equality join while
the tripwire still skips them.
