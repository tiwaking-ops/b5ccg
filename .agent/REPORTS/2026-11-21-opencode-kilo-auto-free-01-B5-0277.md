---
document:
  title: "B5-0277 - card-level race-tag participation filter (design and measurement only)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "kilo-auto-free", version: "kilo-auto-free-01"}
  created_date: "2026-11-21"
  last_modified_date: "2026-11-21"
  last_modified_by_llm: {name: "kilo-auto-free", version: "kilo-auto-free-01"}
  assessor_llm: none
---

# B5-0277 — card-level race-tag participation filter

**Row type:** design and measurement only. No engine, JSON, GOLDEN or rulebook change ships
from this row (acceptance (5)). This report settles the vocabulary question and names the exact
call sites; it does **not** implement them (acceptance (3)).

**Verdict up front:** the seat proxy is wrong in **both** directions, for **both** affected
cards. Recommended option: **add the two arrays `cardRaces` and `playerRaces`** to the
B5-0336 participation vocabulary, filtered in `Participation.allowsCardType` and
`Participation.isPlayerAllowed`. This is an **advisory design recommendation pending
independent assessment** (AGENT_PROMPT STEP 0), not settled meaning.

## 1. Method

- Read `AGENTS.md`, `.agent/00_BOOT.md`, `.agent/TASK_LEDGER.md` (row B5-0277), and the source:
  `b5ccg/src/b5ccg/model/Participation.java`, `b5ccg/src/b5ccg/model/Conflict.java`,
  `b5ccg/src/b5ccg/model/enums/Loyalty.java`, `b5ccg/src/b5ccg/model/enums/Race.java`,
  `b5ccg/src/b5ccg/model/FleetCard.java`, `b5ccg/src/b5ccg/model/Player.java`,
  `b5ccg/src/b5ccg/model/Card.java`, `b5ccg/src/b5ccg/engine/RulesEngine.java`,
  `b5ccg/src/b5ccg/engine/CostRules.java`,
  `b5ccg/src/b5ccg/engine/HeadlessParticipationDataAuditProbe.java` (the GOLDEN map),
  `b5ccg/resources/cards/premiere.json`, `b5ccg/resources/cards/deluxe.json`, and
  `BABYLON5_CCG_RULEBOOK.md`.
- Enumerated every `GOLDEN` entry (108 total = 59 premiere + 49 deluxe) and every conflict
  `text` for race language.
- Enumerated every call site of `Participation.isPlayerAllowed` and
  `Participation.allowsCardType`.

## 2. Acceptance (1): exact cards affected, rulebook quoted by line

### 2.1 The affected cards (and their `de_` twins)

| Card id | Set | Pinned GOLDEN (probe) | Shipped participation |
|---|---|---|---|
| `conf_consolidated_position` | premiere | `{"players":"INITIATOR"}` | *(key absent)* |
| `de_conf_consolidated_position` | deluxe | `{"players":"INITIATOR"}` | `{"players":"INITIATOR"}` |
| `conf_rally_the_people` | premiere | `{"players":"INITIATOR","cardTypes":["CHARACTER"]}` | *(key absent)* |
| `de_conf_rally_the_people` | deluxe | `{"players":"INITIATOR","cardTypes":["CHARACTER"]}` | `{"players":"INITIATOR","cardTypes":["CHARACTER"]}` |

Printed text (identical in both printings; quoted from `premiere.json`/`deluxe.json`):

- `conf_consolidated_position` / `de_conf_consolidated_position`:
  *"Only members of your race may participate in this conflict. If the conflict is
  uncontested and support exceeds at least your unrest times 5, this card becomes an aftermath
  targeting your ambassador. While in effect, no other player may play aftermath cards
  targeting your ambassador."*
- `conf_rally_the_people` / `de_conf_rally_the_people`:
  *"Requires a Destiny Mark for you to initiate this conflict. Each player may only play this
  conflict once per game. Only characters of your race may participate in this conflict. For
  each 15 points by which this conflict succeeds, gain +1 influence."*

### 2.2 Other GOLDEN entries carrying a race restriction

**None.** I enumerated all 108 `GOLDEN` entries in
`HeadlessParticipationDataAuditProbe.java` and searched each JSON value for every race name and
for `race`/`loyal`/`neutral`. No entry encodes a race restriction by any key. The two cards
above are the only GOLDEN entries whose printed text is a participation restriction on race
that the current vocabulary can only approximate.

Nine other conflict texts mention "race" but **not** as a participation restriction, so they
need no race filter (each is noted so the next reader need not re-check):

| Card | Text | Why it needs no race filter |
|---|---|---|
| `conf_complete_support` | "Each character **of your race** gains +1 Diplomacy while this conflict is being resolved." | a stat bonus keyed on card race, not an entry filter |
| `conf_neutrality_treaty` | "Characters of your two races apply double diplomacy…"; "Characters and fleets of your races cannot attack each other." | resolution modifier + attack prohibition, not participation |
| `conf_test_their_mettle` | "Target a faction of another race. Characters of your two races apply double Diplomacy…" | targeting + resolution modifier |
| `conf_trade_pact` | "Target another race…"; "factions of your two races each have +1 influence rating." | targeting + resolution modifier |
| `conf_purge_the_disloyal` | "…force another player to discard one supporting character of your race." | effect target, not participation |
| `conf_technological_espionage` | "Target one race…"; "each of your races…" | targeting + enhancement |
| `conf_raid_shipping` | "Target one race…"; "…tensions toward your race increase by 1." | targeting + effect |

### 2.3 Rulebook quoted by line

- **:663** — *"Characters with a different race name written as part of their card type require
  a faction to apply double the listed influence cost to sponsor. Neutral characters may be
  sponsored by any race at no additional influence cost."*
- **:484** — *"…Sponsoring loyal or neutral characters requires applying their listed influence
  cost. Sponsoring characters loyal to a different race requires applying double the
  character's listed influence cost…"*
- **:693** — *"When an attack is declared, the attacking card becomes (and must be eligible to
  become) a Participant in the conflict. E.g., if a conflict is restricted to Minbari
  characters, no Narn could attack any participant involved in the conflict."*

Line numbers verified against `BABYLON5_CCG_RULEBOOK.md` on disk (single-quoted here; the
rulebook body was not edited).

## 3. Acceptance (2): direction of the proxy error, per card

### 3.1 `conf_consolidated_position` ("Only members of your race may participate")

- **Too narrow: YES.** `{"players":"INITIATOR"}` pins the participant set to the initiator
  alone (`Participation.isPlayerAllowed`, line 105: `"INITIATOR".equals(players) return p ==
  initiator`). The printed text says "members of your race may participate" — the set is *all
  players of the initiator's race*, not the initiator only. A second same-race seat that the
  card permits is excluded.
- **Too wide: YES.** The card-text restriction is on *who may participate* (the seats). The
  seat proxy carries no race, so it does not itself admit a wrong-race seat beyond the
  initiator, but it also does not enforce the race at all: with `players: INITIATOR`, any
  initiator regardless of race is admitted, and the card-text race restriction is simply
  dropped. More concretely for the commit side, `cardTypes` is absent here, so `allowsCardType`
  imposes no restriction and the initiator may commit an other-race character the card text
  ("members of your race") excludes. So the too-wide direction is present as a *missing*
  constraint, not as an over-broad seat set.

### 3.2 `conf_rally_the_people` ("Only characters of your race may participate")

- **Too narrow: YES.** `{"players":"INITIATOR", …}` pins the seat to the initiator, excluding a
  second same-race seat the card text permits ("Only characters of your race may participate"
  — a constraint on *characters*, not on *seats*).
- **Too wide: YES, and this is the concrete defect the row names.** `cardTypes:["CHARACTER"]`
  filters card *kind* only. `Participation.allowsCardType` (lines 118–125) checks
  `cardTypes.contains(c.getType())` and `fleetSubtypes`, and **never looks at the card's
  loyalty**. So the Human initiator of `conf_rally_the_people` may commit a double-paid Narn
  character, which the card forbids ("Only characters of your race"). This is exactly the
  scenario the row's problem statement gives, and it is a direct violation of the :693 anchor
  applied by analogy: a "Minbari characters" conflict admits no Narn.

### 3.3 The underlying cost model, confirmed

The row's claim that an other-race character is **legal but double cost** (not illegal) is
borne out by the code:

- `RulesEngine.isDoubleCostRequired` (lines 429–434) returns true when the card loyalty differs
  from the faction race and is neither `NEUTRAL` nor `ANY`; `baseRecruitCost` (lines 417–423)
  then doubles. So an other-race character is sponsorable at double cost.
- `Loyalty.isPlayableBy` (lines 67–70) returns true for `ANY`/`NEUTRAL` and for a matching
  race; it is the *legality* test used elsewhere (`RulesEngine` lines 587, 683, 1485, 1654,
  1665, 1690), and it does **not** by itself forbid an other-race character — the double cost
  is the rulebook's treatment of that case.

## 4. Acceptance (3): proposed vocabulary and the two call sites (not implemented)

### 4.1 Recommended option — ADD `cardRaces` and `playerRaces`

I considered the two options the row names:

- **(A) Add the arrays.** Two new optional keys on the participation object:
  - `cardRaces` — array of strings, each a `Race` name (`"HUMAN"`, `"MINBARI"`,
    `"CENTAURI"`, `"NARN"`, `"NON_ALIGNED"`, `"VORLON"`). A committed card passes only when
    its `Loyalty` maps to a listed race; `NEUTRAL` and `ANY` cards do **not** match a
    named-race list unless the list names them.
  - `playerRaces` — array of strings, each a `Race` name. A player passes only when
    `Player.getRace()` is one of the listed races.
- **(B) Keep the seat proxy and accept the limitation.** Rejected because it bakes a known
  wrong reading into the card data that B5-0276 is blocked on writing, and the row is
  explicitly the prerequisite whose deliverable must *settle* the vocabulary.

**Recommendation: (A).** Reasoning: (i) it expresses both printed cards correctly with no
seat-proxy residue; (ii) it reuses the existing `Race` enum and the `Card.getLoyalty()`
accessor (`Card.java:69`) rather than inventing a new concept; (iii) `fleetSubtypes` already
establishes the pattern of a second filter inside `allowsCardType`, so `cardRaces` is a
like-for-like addition; (iv) it keeps the change data-side (B5-0276) and engine-side (a future
row) small and reviewable.

### 4.2 Exact JSON key names

- `cardRaces` (camelCase, plural, array of `Race` name strings)
- `playerRaces` (camelCase, plural, array of `Race` name strings)

Proposed GOLDEN shape for the affected entries (to be regenerated, never hand-edited, in the
implementing row):

- `conf_consolidated_position` / `de_conf_consolidated_position`:
  `{"players":"ALL","playerRaces":["<initiator-race>"]}` — with the race **not** baked as a
  literal in the card data. See the open point in §4.5.
- `conf_rally_the_people` / `de_conf_rally_the_people`:
  `{"players":"ALL","cardTypes":["CHARACTER"],"cardRaces":["<initiator-race>"]}` — same open
  point.

### 4.3 The two filter call sites (diffs described, not applied)

**Call site 1 — `Participation.allowsCardType(Card c)`** (`Participation.java:118–125`),
reached from `Conflict.canCommitCard` (`Conflict.java:188`, and the leader branch at
`Conflict.java:185`). Add, after the existing `cardTypes` / `fleetSubtypes` checks:

```
// proposed (not applied in this row)
if (!cardRaces.isEmpty()) {
    Race cardRace = c.getLoyalty().toRace();          // null for NEUTRAL and ANY
    if (cardRace == null || !cardRaces.contains(cardRace)) return false;
}
```

with `cardRaces` a `Set<Race>` parsed from the new `cardRaces` key in
`Participation.parse` (mirroring the `fleetSubtypes` branch at lines 181–183). A `null`
`cardRace` (NEUTRAL/ANY) fails a named-race list, per the row's rule "NEUTRAL and ANY cards do
NOT matching a named-race list unless the list names them" — note `Race` has no `NEUTRAL`/`ANY`
members (`Race.java:28`), so a named-race list can never name them; to admit them a future
extension would need an explicit `"NEUTRAL"`/`"ANY"` token, which this row recommends against
unless a card demands it.

**Call site 2 — `Participation.isPlayerAllowed(Player initiator, Player target, Player p)`**
(`Participation.java:103–111`), reached from `Conflict.canJoinConflict`
(`Conflict.java:167`) and `Conflict.commitMandatory` (`Conflict.java:109`). Add, after the
existing `players` seat check:

```
// proposed (not applied in this row)
if (playerRaces != null && !playerRaces.isEmpty()) {
    Race pr = p.getRace();                             // null-safe
    if (pr == null || !playerRaces.contains(pr)) return false;
}
```

with `playerRaces` a `Set<Race>` parsed from the new `playerRaces` key (same parse shape as
`cardRaces`).

Both filters are *additional* constraints: a card/player must pass the existing dimension **and**
the race dimension. `restricted` (line 69–77) must also OR in `!cardRaces.isEmpty()` and
`playerRaces != null && !playerRaces.isEmpty()` so an otherwise-open conflict carrying only a
race filter still reads as restricted.

### 4.4 Call-site inventory (for the implementing row)

- `isPlayerAllowed`: `Conflict.java:109` (`commitMandatory`), `Conflict.java:167`
  (`canJoinConflict`). No other callers.
- `allowsCardType`: `Conflict.java:185` (leaders-included fleet check) and
  `Conflict.java:188` (main card-kind check). No other callers.

Both filters are reached only through `Conflict.canJoinConflict` / `Conflict.canCommitCard`, so
adding the race dimension there reaches every engine join/commit path at once — the same
lowest-shared-predicate placement B5-1705 used for the status gate.

### 4.5 Open point (recorded, not decided here): whose race, at authoring time

"your race" is the **initiator's** race. The card JSON cannot name a literal race, because the
same conflict card is played by any faction. Two encodings are possible and this row does **not**
choose between them (it is an interpretive point for the implementing row / owner):

- **(i)** `players:"ALL"` + `playerRaces:["<the race the card is restricted to>"]` — bakes a
  literal race into the card data, which is wrong because the card is not race-specific.
- **(ii)** a new boolean/token such as `"playerRaces":"INITIATOR_RACE"` (a symbolic value, not
  a literal list) meaning "the initiator's own race", resolved at play time. This is the
  reading that matches "your race" without baking a literal.

Recommendation: **(ii)**, a symbolic `"INITIATOR"` token inside `playerRaces` (and a parallel
`"INITIATOR"` token inside `cardRaces` for `rally_the_people`'s "characters of your race"),
resolved in the engine to `initiator.getRace()` / the initiator's loyalty. This keeps the card
data race-agnostic and matches the printed "your". This is a recommendation only.

## 5. Acceptance (4): stale `Loyalty.java` javadoc — separate defect, file NOT edited

**Finding:** the row describes a javadoc on `Loyalty.java` that claims "the double-influence-cost
rule … needs a card cost field the model does not carry yet" and calls it STALE and wrong.

**Measured state of the file on disk (authoritative, read 2026-11-21):** that sentence is
**no longer present**. `b5ccg/src/b5ccg/model/enums/Loyalty.java` currently reads (lines 56–62):

> *"A different-race character is legal but costs double influence to sponsor under
> RB:IV/character-cards :663 and :484 (`b5ccg.engine.RulesEngine#baseRecruitCost` doubles via
> `RulesEngine#isDoubleCostRequired`); the cost-side helper is
> `b5ccg.engine.CostRules#withDoubleCost`. NEUTRAL and ANY are exempt from the double-cost
> rule."*

This is the **corrected** text, and it is correct against the code (`RulesEngine.isDoubleCostRequired`
lines 429–434 and `baseRecruitCost` lines 417–423, plus `CostRules.withDoubleCost` at line 162).
A search for `stale` / `does not carry` / `needs a card cost` in the file returns nothing.
`git log` shows the file's last commit is `88a5d46 B5-0020`, and it carries uncommitted
modifications in the working tree, so the correction appears to have landed already.

**Disposition per acceptance (4):** recorded here as a separate defect item, **not** re-filed as
a live defect (the described defect is already resolved on disk), and **the file was not edited**
by this row. If the implementing row or a reviewer finds a surviving stale sentence elsewhere,
it belongs in its own row — this row makes no change to `Loyalty.java`.

## 6. Acceptance (5): no engine, JSON or GOLDEN change ships from this row

Confirmed: this session changed **no** `.java`, **no** card JSON, **no** GOLDEN entry, and
**no** rulebook byte. The only files written are this report, the claim/heartbeat records, and
the ledger row's Report cell. `git diff --stat` at close-out is expected to show only
`.agent/TASK_LEDGER.md` and this report.

## 7. `fleetSubtypes` reuse assessment (row scope item)

`FleetCard` carries loyalty through `Card.getLoyalty()` (inherited; `Card.java:69`), so the
`cardRaces` filter in `allowsCardType` already applies to a `FleetCard` with no special case.
**Recommendation:** do **not** build a separate race mechanism for `fleetSubtypes`.
`fleetSubtypes` filters on `FleetCard.getFleetClass()` (a ship class: PICKET/COLONIAL/UTILITY),
which is a different axis from loyalty; `cardRaces` is the single race axis and it subsumes the
fleet case. The two filters are complementary and both already live in `allowsCardType`.

## 8. Verification

This row is design-only: it adds no behaviour, so the "a task that adds behaviour must add a
probe that fails without the change" rule (AGENTS.md §4) is not triggered — there is no change to
fail. For completeness the gate was still run at close-out:

- Gate: `RUN_TESTS=1 sh compile.sh` on the staged JDK 25 (`javac 25.0.4.1`), `--release 8`.
  Result recorded in §9.

## 9. Gate result — RED (pre-existing, not caused by this row)

Gate: `RUN_TESTS=1 sh compile.sh` on the staged JDK 25 (`javac 25.0.4.1`), `--release 8`,
run from `b5ccg/` with JDK 25 + Git Bash on `PATH`.

- **Summary: 63 passed, 2 failed (of 65 gate classes run).**
- **Failing-name set:** `{ b5ccg.engine.HeadlessConformanceTest, b5ccg.engine.HeadlessWarConflictProbe }`
- **Both fail with the same cause:** `java.lang.NullPointerException: Cannot invoke
  "b5ccg.model.ConflictCard.getId()" because the return value of
  "b5ccg.model.Conflict.getCard()" is null`, at `RulesEngine.resolveConflict`
  (`RulesEngine.java:778` — `int reward = CardEffects.marginReward(conflict.getCard().getId(), margin);`).
  `HeadlessConformanceTest` reaches it via `scenarioDeckOutDuringWar`
  (`HeadlessConformanceTest.java:4520`); `HeadlessWarConflictProbe` via
  `scenarioTensionIncrementClamped` (`HeadlessWarConflictProbe.java:117`). Both are war-conflict
  scenarios where `Conflict.getCard()` is legitimately null (a war conflict has no ConflictCard —
  see `Conflict.canJoinConflict` / `B5-0376` war-conflict branch), so the reward lookup
  dereferences null.

### 9.1 Why this is not my row's red

- This row is **design and measurement only**: it wrote **no** `.java`, **no** JSON, **no**
  GOLDEN, **no** rulebook byte. `git status` shows my only writes are this report plus the
  claim/heartbeat/ledger records; every modified source file in `git status` was already
  modified before this session began.
- The failing line `RulesEngine.java:778` is an **uncommitted working-tree change** that
  predates this session (it appears in `git diff` against HEAD, and I made no edit to
  `RulesEngine.java`).
- **No concurrent writer:** at gate time every other recently-active heartbeat
  (`opencode-beam-12`, `opencode-hermes-solar-mini4-11`, `opencode-hy4-preview-free-07`,
  `opencode-kilo-auto-free-02`, `opencode-nemotron-3-5-super-vl-120b-a12b-01`) is `idle` with
  an empty `live_claims`; my claim is the only live claim. So the red is not another agent's
  in-flight edit either — it is a pre-existing defect in the working tree.

### 9.2 Disposition

Per AGENT_PROMPT STEP 8: the failing-name set is **not** the baseline `{AES, AIJ, MINES-fleet,
MINES-roundtrip}`, and the red is not caused by my change and not by another agent's in-flight
edit. Under STEP 8 this is red, and the row is therefore **BLOCKED**. The failing file
(`RulesEngine.java:778`) and the failing-name set above **are** the report; I did not fix
anything outside my scope and I did not ask about it.

### 9.3 Defect observation for a future row (recorded, not fixed)

The NPE is a real bug in the working tree: `RulesEngine.resolveConflict` computes the
margin reward via `conflict.getCard().getId()` without a null guard, but a B5-0376 war conflict
carries `card == null`. A one-line fix would guard the reward lookup for null `getCard()`
(e.g. reward 0 when there is no card). This is **out of scope** for B5-0277 and is filed here
as an observation for its own row.

## 10. Related rows

- **B5-0276** — the data write this vocabulary feeds; BLOCKED on this row. If this row's
  vocabulary is accepted, B5-0276 re-derives the affected GOLDEN entries (regenerate, never
  hand-edit) and updates the probe in the same row.
- **B5-0272** — DONE; the participation end-to-end wiring probe. Unaffected by this row.
- **B5-0336** — the nine-key participation vocabulary this row extends by two keys.

## 11. Advisory status

Every decision in this report that a reviewer could have taken differently — the choice of
option (A) over (B), the `cardRaces`/`playerRaces` names, the two call-site diffs, and the
`INITIATOR`-symbolic-token recommendation in §4.5 — is an **advisory interpretation pending
independent assessment** (AGENT_PROMPT STEP 0). It is recorded under `unassessed_revision`
semantics: author-written, not independently assessed, and a later reviewer from a different
model family either confirms or overturns it.