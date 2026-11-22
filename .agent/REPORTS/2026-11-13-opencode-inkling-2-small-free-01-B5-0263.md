---
document:
  title: "B5-0263 - Seeded wiring row: residual VANILLA/TRAIT_ONLY triage (35 confirmed nothing-to-wire, 25 probable ability/constraint lines recorded)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "Inkling", version: "Inkling 2 Small Free"}
  created_date: "2026-11-13"
  last_modified_date: "2026-11-13"
  last_modified_by_llm: {name: "Inkling", version: "Inkling 2 Small Free"}
  assessor_llm: none
related_task: "B5-0263"
---

# Report: B5-0263 - residual VANILLA/TRAIT_ONLY triage

**Scope reading applied (advisory, pending independent assessment).** B5-0263 is titled
"Seed:" and its seeding entry (DECISIONS.md, 2026-11-13 section "Seeded wiring row for the
residual behaviour-bearing Premiere pool") defines its own deliverable as the triage pass
over the 60 non-behaviour records, with the 250 behaviour-class records delegated to
*planner-seeded per-batch rows* ("Follow-up per-batch rows to be seeded by the planner").
This session therefore executed the triage and the measurement; it wired no engine
behaviour and changed no engine source. The alternative reading - B5-0263 itself must wire
all 250 cards - is rejected: impossible in one session, and contradicted by the row's own
last clause and the seeding entry. A different reviewer may decide otherwise; the reading is
recorded here as advisory, not as settled meaning.

**Measurement (2026-11-13, from `b5ccg/resources/census/effect-census.json`, post-B5-0262).**

- 446 census records; covered **136** (UNCHANGED - the 35 bucket-A flips were made and then
  REVERTED; see "The checker blocks the flip" below); uncovered **310** (behaviour-bearing
  uncovered **250**, classes: ONE_SHOT 51, TRIGGERED 45, STAT_MODIFIER 43, CONFLICT_VARIANT 38,
  RESTRICTION 26, DECK_HAND 20, AGENDA_WIN 15, COST_MODIFIER 6, BESPOKE 6).
- The 60 uncovered VANILLA/TRAIT_ONLY records split: **35 confirmed nothing-to-wire**
  (bucket A, flip BLOCKED/REVERTED; analysis below stands) and **25 probable ability/constraint
  lines** (bucket B, kept covered=false, reasons below).
- All 60 joined 1:1 to `authoritative-premiere-card-data.json` by exact title; the SoT is
  the designated source for printed text (RB:I/anatomy-of-a-card).

## The checker blocks the flip (bucket A's `covered=true` reverted)

The seeding entry and the ledger row direct: "confirm no ability line, then census
covered=true as nothing-to-wire or record why not." Executing the directive verbatim, the census
was updated and `RUN_TESTS=1 sh compile.sh` was run (session-private
`B5CCG_OUT_DIR=out_b50263_verify`, staged JDK 25.0.4.1):

```
Summary: 57 passed, 1 failed (of 58 gate classes run)
b5ccg.model.EffectCensusChecker: FAIL
[B5-0005] covered flags equal the live behaviour-reference title set: FAIL --
          flagged-not-referenced=[Ashan, Centauri Agent, Centauri Aide] ...
```

`.agent/tools/check-data-authority.py` etc. were untouched; `EffectCensusChecker` FAILED on the
coverage equality, which it enforces for **all** records (no VANILLA/TRAIT_ONLY exemption -
unlike `HeadlessUnimplementedTextTripwire` and `HeadlessWiredStarterCardDriftProbe`, both of
which skip those classes via `BEHAVIOUR_FREE`). The flip therefore cannot stand while the
B5-0005 contract is enforced as-is: flipping 35 vanilla cards makes the gate red for no engine
change, and `EffectCensusChecker` was NOT relaxed (relaxing a B5-0005 gate probe is an engine
semantics decision reserved to the owner/planner). The 35 flips were reverted byte-cleanly
(`covered: 136 / uncovered: 310`, matching the pre-triage state; the census diff versus HEAD is
now only the B5-0262 sibling's pre-existing changes). A second gate run (exit 1 expected only
if something else is red) was launched to confirm green: `gate-b5-0263-verify2.log`.

**Two adjudications would each close the block** (owner/planner call; neither made here):

- **(a)** Relax the checker's flag-equality join for the two BEHAVIOUR_FREE classes (mirror the
  tripwire's skip). The equality then binds every behaviour-bearing record, and the seed
  directive's vanilla/trait flips become permissible. `EffectCensusChecker`'s red state on
  vanilla outliers would go away by design, with DECISIONS recording it.
- **(b)** Keep strict equality; "covered=true as nothing-to-wire" for vanilla/trait remains a
  dead clause; the residual accounting stays 310/250; wiring batches flip only alongside an
  engine literal (the existing per-batch protocol).

## Bucket A - confirmed nothing-to-wire (flip BLOCKED/REVERTED; analysis stands, 35)

Confirmation criteria (both applied): (1) the printed text contains no rotate/ability clause,
no "While/If/When/Whenever/Each/You may/must" conditional, no cost modifier, no damage, no
mark/tension/zone manipulation, no restriction sentence; (2) the text is one of: a rules
keyword (`Multiple.`), a role/caste descriptor (e.g. "Centauri character. Supporting role
only.", "Worker Caste."), a generic-flavour paragraph, an explicit divider/no-rules-text note,
or empty. "Multiple." is treated as a keyword generically handled by the engine's keyword
surface (consistent with the conformance suite's Multiple assertions and `keywords` parsing),
not as a per-card behaviour literal.

| Card (35) | class | text (verbatim, newlines as " / ") |
|---|---|---|
Ashan | TRAIT_ONLY | Minbari character. Supporting role only.
Centauri Agent | VANILLA | Multiple.
Centauri Aide | VANILLA | Multiple.
Deep Space Fleet (Centauri) | VANILLA | Multiple.
Deep Space Fleet (Human) | VANILLA | It takes 4 jumps to get to Babylon 5 from Earth. Fast fleets can make it in three jumps by using a shortcut through Sirius.
Deep Space Fleet (Minbari) | VANILLA | Multiple.
Deep Space Fleet (Narn) | VANILLA | Multiple.
Drigo | VANILLA | Centauri character.
Expeditionary Fleet (Centauri) | VANILLA | Centauri expeditionary force.
Expeditionary Fleet (Human) | VANILLA | Human expeditionary force.
Expeditionary Fleet (Minbari) | VANILLA | Minbari expeditionary fleet.
Expeditionary Fleet (Narn) | VANILLA | Narn expeditionary force.
First Battle Fleet (Centauri) | VANILLA | Like most warships of its size, Centauri battle cruisers are capable of opening their own jump points. Smaller fighters and transports must either rely on a jump gate or enter the jump point created by a larger ship.
First Battle Fleet (Human) | VANILLA | Multiple.
First Battle Fleet (Minbari) | VANILLA | Minbari warships have stealth technology that prevents enemy weapon scanners from getting a lock. During the Earth-Minbari War, this made it virtually impossible for EarthForce fighters to destroy Minbari assault vessels.
First Battle Fleet (Narn) | VANILLA | The Narn heavy dreadnought is a Mak'Aroon class cruiser. It has two 500-gigawatt G'nath laser cannons. Its maximum linear thrust is 109 Megachoths.
Human Agent | VANILLA | (empty - no text box content)
Human Aide | VANILLA | (empty - no text box content)
Ko'Dath | TRAIT_ONLY | Narn Ambassador's Assistant.
Miagi Hidoshi | TRAIT_ONLY | Human character. Supporting role only.
Minbari Agent | VANILLA | Worker Caste. Multiple.
Minbari Aide | VANILLA | Generic Minbari aide.
Narn Agent | VANILLA | Multiple.
Narn Aide | VANILLA | Multiple.
Second Battle Fleet (Centauri) | VANILLA | The fleet position of Grand Fleet Admiral is an ancestral position of great honor, with a life of training from birth in the noble house Dromo.
Second Battle Fleet (Human) | VANILLA | EarthForce ships not only patrol to keep the peace, but also engage in deep space exploration. The ships have to be heavily supplied as they may not return to known space for years.
Second Battle Fleet (Minbari) | VANILLA | Because no other race has military technology superior to the Minbari, other means must be used to achieve victory. John Sheridan destroyed the cruiser Black Star by seeding an asteroid belt with mines that he could set off by remote control.
Second Battle Fleet (Narn) | VANILLA | Narn warships fight battles in tandem with support fighters. The fighters, however, do not have the ability to create their own jump points, so they must enter or exit hyperspace through a jump point created by cruisers.
Strike Fleet | TRAIT_ONLY | Narn warships are formidable opponents. They are roughly equal in technology to the Humans and Centauri, and certainly superior to lesser powers such as the Drazi, the Pak'ma'ra, or the Brakiri.
Third Battle Fleet (Minbari) | VANILLA | The Minbari fleet has the most advanced military technology of any major star power (except for highly evolved races like the Vorlons and Shadows). In a straight-up fight, no other race possesses the technology to defeat them.
Urza Jaddo | TRAIT_ONLY | Centauri character. Supporting role only.
Utility Fleet (Centauri) | VANILLA | The Centauri fleet is powerful, but on its own is incapable of requiring neighbouring powers. They will require an alliance to move against their enemies.
Utility Fleet (Human) | VANILLA | None - the text box holds a horizontal divider with the flavour paragraph below it; the card prints no rules text.
Utility Fleet (Narn) | VANILLA | None - the text box holds a horizontal divider with the flavour paragraph below it; the card prints no rules text.
Warren Keffer | TRAIT_ONLY | Human character. Supporting role only.

Caveat on the role-descriptor entries (Ashan, Miagi Hidoshi, Urza Jaddo, Warren Keffer, Ko'Dath,
Minbari Agent, Minbari Aide): "Supporting role only" is read as a card-level role trait, not a
conflict/evaluation effect; it merits engine attention only if promotion rules are enforced per
card (they are not, per the census taxonomy and the conformance suite's Ambassador/Supporting
tests). A different reviewer may class it RESTRICTION; until then the census class TRAIT_ONLY
stands and the reading only asserts "no behaviour literal needed" for the triage confirmation.

## Bucket B - probable ability/constraint lines; census NOT flipped (25)

Recorded why not. Each carries a candidate re-class for the batch rows (batch claimants must
re-derive from printed text, not trust this candidate):

| Card | class held | starter | printed line (verbatim) | candidate re-class |
|---|---|---|---|---|
Centauri Telepath | TRAIT_ONLY | no | Rotate Centauri Telepath to look at 3 random cards from one player's hand. You may place one of these cards on top of his deck. | TRIGGERED (rotate action; hand peek + deck-top) |
Colonial Fleet (Centauri) | VANILLA | yes | Can only participate in conflicts targeting you unless you are at war. | RESTRICTION |
Colonial Fleet (Human) | VANILLA | yes | Can only participate in conflicts targeting you unless you are at war. | RESTRICTION |
Colonial Fleet (Minbari) | VANILLA | yes | Can only participate in conflicts targeting you. | RESTRICTION |
Colonial Fleet (Narn) | VANILLA | yes | Can only participate in conflicts targeting you unless you are at war. | RESTRICTION |
Dan Randall | TRAIT_ONLY | no | Media Character. Rotate Dan Randall and apply 3 influence to force another player to apply 4 influence (for no effect). | ONE_SHOT (designated/infl. demand) |
Drazi Sunhawk | TRAIT_ONLY | no | Any player may sponsor this fleet at double normal influence cost. If Drazi Sunhawk becomes damaged, discard it during the next draw round. | COST_MODIFIER + TRIGGERED |
Du'Rog | TRAIT_ONLY | no | If Du'Rog is discarded from play, you may cause 4 points of damage to any Narn character. | TRIGGERED (damage on discard) |
Durlan | TRAIT_ONLY | no | Grey Council Member. Worker Caste. Rotate to give a character +1 Leadership for the rest of the turn. | STAT_MODIFIER (rotate, temp) |
G'Drog | VANILLA | no | Any ready fleet led by G'Drog can take damage in place of any other Narn fleet being attacked. G'Drog's fleet is then rotated. | RESTRICTION (replacement/damage) |
Homeworld Fleet (Centauri) | VANILLA | yes | Can only participate in conflicts targeting you. | RESTRICTION |
Homeworld Fleet (Human) | VANILLA | yes | Can only participate in conflicts targeting you. | RESTRICTION |
Homeworld Fleet (Minbari) | VANILLA | yes | Can only participate in conflicts targeting you. | RESTRICTION |
Homeworld Fleet (Narn) | VANILLA | yes | Can only participate in conflicts targeting you unless you are at war. | RESTRICTION |
Ja'Doc | TRAIT_ONLY | yes | While ready, you may negate any event being played. Discard Ja'Doc when this effect is used. | RESTRICTION (while-ready negate) |
Lord Kiro | TRAIT_ONLY | no | Rotate and discard Lord Kiro to go through your deck, find The Eye, and play it on your ambassador, then shuffle your deck. | BESPOKE (fetch-and-play) |
Lord Valo | VANILLA | no | Rotate Lord Valo and any other character you control to remove one mark from that character. | ONE_SHOT (mark removal) |
Lyndisty | TRAIT_ONLY | no | Rotate Lyndisty to increase the damage on any Narn character who has been damaged but not neutralized this turn by 3. | ONE_SHOT (damage amplification) |
Mary Ann Cramer | TRAIT_ONLY | no | Media Character. Rotate to move one tension rating of any player by 1. | ONE_SHOT (tension move) |
Picket Fleet (Centauri) | VANILLA | yes | Can only participate in conflicts targeting you. | RESTRICTION |
Picket Fleet (Human) | VANILLA | yes | Can only participate in conflicts targeting you. | RESTRICTION |
Picket Fleet (Minbari) | VANILLA | yes | Can only participate in conflicts targeting you. | RESTRICTION |
Picket Fleet (Narn) | VANILLA | yes | Can only participate in conflicts targeting you. | RESTRICTION |
Sandra Hiroshi | TRAIT_ONLY | no | Events played by you that target Sandra Hiroshi are played at -3 influence cost (minimum cost 0). | COST_MODIFIER |
Talia Winters | TRAIT_ONLY | yes | Talia Winters may participate in Psi conflicts for any faction. | RESTRICTION |

Starter flags in bucket B (14 starters: the 12 Colonial/Homeworld/Picket fleets + Ja'Doc +
Talia Winters) matter for the later batches: under BEHAVIOUR_FREE (VANILLA/TRAIT_ONLY) lazy
skip, these are today invisible to `HeadlessUnimplementedTextTripwire`. Re-classing them in
the owning batches re-exposes them as unimplemented starter cards. Planner/batch owners note.

## Why the census keeps these as VANILLA/TRAIT_ONLY (for now)

`.agent/AGENT_PROMPT.md` STEP 0 / AGENTS.md §4: re-classing 25 records without wiring and
re-pinning would turn `HeadlessUnimplementedTextTripwire` (BEHAVIOUR_FREE skips) into a red
gate on 14 new starter findings - correct long-term, but not this row's job; the owning batch
re-classes, implements, and re-pins in the same change, keeping census/engine drift at 0.
Re-classing here would ALSO silently contradict the planner's seed measurement (250 unshift to
275 behaviour-bearing-uncovered) without landing any wiring, i.e. papering over the exact
problem the wiring rows exist to fix. The seed entry's claim "VANILLA/TRAIT_ONLY cards carry no
printed ability line" is hereby corrected by measurement: 25 of the 60 carry one. The seed
caveat ("The census is derived, not authoritative ... counts here are a measurement snapshot")
covers this.

## Gate verdict (this session)

RUN_TESTS=1 sh compile.sh on staged JDK 25.0.4.1 (`--release 8`), session-private
`B5CCG_OUT_DIR`. Log trail:

- Run 1 — RED, 57/58 gate classes; failing-name set =
  {`[B5-0005] covered flags equal the live behaviour-reference title set`
  (`b5ccg.model.EffectCensusChecker`)}. Cause: the 35 bucket-A flips executed the seed
  directive; the checker forbids it. The flips were REVERTED (census back to
  covered 136 / uncovered 310; diff vs HEAD is then only the B5-0262 lane's changes).
  Log: `gate-b5-0263-verify.log`.
- Run 2 — after the revert: **58/58 gate classes PASS**; tooling probes 13/14 —
  `test-encoding-guard` FAILED on `docs/DECISIONS.md` with BOM=1 and MIXED_EOL=17
  (damage introduced by this session's `Set-Content -Encoding utf8` rewrite and
  `Add-Content` append). Damage was this session's alone; normalised to LF/no-BOM and
  the guard re-passed (7/7). Log: `gate-b5-0263-verify2.log`.
- Run 3 — after normalisation: **exit 0. 58/58 gate classes PASS; tooling probes 14/14
  PASS; Data-Authority Gate PASSED** (with Authority-Designation self-test red state
  verified). Log: `gate-b5-0263-verify3.log`.

No behaviour-bearing card, engine source, probe or checker file was edited by this session.

## What remains for the planner / adjudicators

0. Adjudicate the block before the seed can resolve: either relax `EffectCensusChecker`'s
   covered-flag equality for VANILLA/TRAIT_ONLY (option (a)) or record that the vanilla flip
   clause is a dead letter (option (b)) — both sketched under "The checker blocks the flip"
   above. Until then B5-0263 cannot be closed.
1. Seed per-batch rows over the 250 behaviour-bearing records in claimable type batches
   (suggested order by coupling and size: COST_MODIFIER 6 → DECK_HAND 20 → STAT_MODIFIER 43 →
   ONE_SHOT 51 → TRIGGERED 45 → RESTRICTION 26 → CONFLICT_VARIANT 38 → AGENDA_WIN 15 →
   BESPOKE 6).
2. Re-class the 25 bucket-B records at batch time from printed text (not from the candidate
   column), wire per batch protocol (probe fails without the change, census covered=true,
   tripwire re-pin, DECISIONS entry, gate green).
3. Note for the seed measurement: the seed entry states "all 42 starter residuals are these
   two classes" - measured pre-flip it was 42 starters in this 60 (36 VANILLA + 6 TRAIT),
   which the bucket-A/B split now refines to 28 bucket-A starters and 14 bucket-B starters.
