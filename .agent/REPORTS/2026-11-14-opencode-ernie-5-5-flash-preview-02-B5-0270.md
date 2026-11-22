---
document:
  title: "B5-0270 - Miagi and Drigo enforced, first live BEHAVIOUR_CLAUSES consumer, registered-vs-enforced report"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5-5-flash-preview-2026-11-14"}
  created_date: "2026-11-14"
  last_modified_date: "2026-11-14"
  last_modified_by_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5-5-flash-preview-2026-11-14"}
  assessor_llm: none
related_task: "B5-0270"
---

# Report: B5-0270 - enforcement lands for two cards, and the measurement that shows the rest

## 1. The audit, and why it changed the plan

The question was "how many of the 138 covered cards actually work?" Answering it
required a definition, because the repo has two words for two different things:

- **registered** - the card's id is a key in some `CardEffects` table, so a
  probe can read the clause.
- **enforced** - a reachable code path reads that clause and changes the game.

Measured three ways, agreeing each time: reflection on the compiled class to
enumerate the tables and their keys; a call-site census classifying every
`CardEffects.x(...)` site as game code or gate code; and transitive reachability
from game entry points.

| | cards |
|---|---|
| census `covered = true` | 138 |
| **enforced** | **53** |
| registered-only | 85 |

The cause is structural. `ClauseKind` is a descriptive tag - **no game code
dispatches on it**. Enforcement lives in 46 typed tables, each with its own
accessor. Eight have no reachable accessor:

| dead table | keys | only reader |
|---|---|---|
| `BEHAVIOUR_CLAUSES` | 82 | `clausesFor`, `hasClause` - probe callers only |
| `LOCATION_MILITARY_RESTRICTED` | 13 | `isLocationMilitaryRestricted` - probe only |
| `CHARACTER_BEHAVIOUR_REFERENCES` | 5 | populated, read by nothing but `behaviourReferences()` |
| `DELUXE_CHARACTER_EFFECTS` | 5 | same |
| `FLEET_PARTICIPATION_RESTRICTED` | 4 | zero callers |
| `FLEET_INITIATION_RESTRICTED` | 1 | zero callers |
| `FLEET_PARTICIPATION_RESTRICTED_AT_WAR` | 1 | zero callers |
| `NON_POOL_FIXTURE_IDS` | 3 | gate fixture, not game data |

`BEHAVIOUR_CLAUSES` is the whole B5-0217 through B5-0268 batch series - 82 cards
across eight tasks - and **79 of them have no other table claiming them**. That is
the largest body of registered-but-inert work in the repo, and it is the exact
mechanism used for Miagi Hidoshi and Drigo.

The starter slice: 146 starter cards, 106 `covered`, **22 enforced**.

One correction to an earlier statement of mine: I had told the owner the fleet
and location restriction helpers had "no game-code callers - only probes." That
was right and is re-confirmed here. What was wrong was the implication that the
rest of the 136 were mostly enforced. They were not.

I also discarded one false measurement. A first call graph claimed `clausesFor`
was reachable from `Main.main`. That was a regex defect: it read the method's own
declaration (`public static List<Clause> clausesFor(`) as an invocation. The
call-site census is the reliable measurement, and the two disagreeing results are
recorded here rather than quietly dropped.

## 2. Drigo

Printed: "You may play character enhancements on Drigo at -2 influence cost."

The reduction is conditional on the **target**, not on the enhancement. The hook
is `RulesEngine.sponsorshipCost` - the single place enhancements are priced -
reading `CardEffects.drigoEnhancementDiscount(targetCardId)`.

- enhancement naming Drigo: cost - 2
- same enhancement naming anybody else: full price
- no target: full price
- magnitude read from the registry, price floored at 0

## 3. Miagi Hidoshi

Printed: "For every 2 influence you apply, Miagi Hidoshi gains +1 Diplomacy for
the rest of the turn, up to a maximum ability of 10 Diplomacy."

Scaling needed a number the engine did not have. `Player.applyInfluence` is the
single funnel every influence payment passes through, so the per-turn accumulator
is incremented there. It is a **counter**, not a derived value: applied influence
is spent down from the pool, so the pool alone cannot recover the total applied.
It resets at the turn and round boundaries.

`CharacterCard.getPrimaryStatValue` adds the bonus on the Diplomacy line only.
The cap is parsed from the clause's own printed sentence ("maximum ability of
N") rather than written as a literal, so the number lives in the card text and
nowhere else.

## 4. The first live BEHAVIOUR_CLAUSES consumer

`clauseMagnitude(cardId, kind)` and `drigoEnhancementDiscount(targetCardId)`. Not
a general clause interpreter - 46 kinds is a large surface and several are
single-card - but the first code path that makes registration mean something.

## 5. The report

`B50270EnforcementReport` prints the split and **exits 0 whatever it finds**,
per the owner's approval. It derives the enforced set from live accessors rather
than a typed list, and its live-kind list is explicit so the report cannot be
made circular by querying the registry it exists to check.

```
behaviourReferences() ids        : 172
cards with printed clauses       : 82
clauses of a live-enforced kind  : 4
cards with >=1 live clause       : 4
cards registered but not enforced: 78
```

## 6. Verification

`RUN_TESTS=1 sh compile.sh`, staged JDK 25 (`javac 25.0.4.1`), `--release 8`,
log `_b50270-gate.log`:

```
Summary: 61 passed, 0 failed (of 61 gate classes run)
Tooling probes: 15 passed, 0 failed
Tooling probe coverage: 15 of 15 declared probes ran
[OK] All 446 authoritative pool cards match deployed on 28 fields
[OK] All 92 authoritative characters match deployed
[PASS] Data-Authority Gate PASSED
```

The red state was measured, not assumed. With all four enforcement points
stripped - Drigo accessor forced to 0, Miagi scaling forced to 0, the influence
counter not incremented, the `RulesEngine` discount dropped - the probe reports
**12 failures of 27** and exits 1:

```
FAIL  an enhancement targeting Drigo is reduced by 2 - got 0
FAIL  sponsorshipCost charges 2 less onto Drigo than onto another target - drigo=6 other=6
FAIL  a 1-cost enhancement onto Drigo costs 0, not -1 - got 1
FAIL  2 influence applied grants +1 - got 0
FAIL  applyInfluence(3) is counted - got 0
FAIL  Miagi's Diplomacy rises with influence applied - base=6 scaled=6
RESULT: FAIL (27 checks, 12 failure(s))
```

Restored: 27 of 27.

Two failures during development were the probe's own errors, and both are now
asserted rather than worked around: a fresh `Player` has `appliedPool = 0`, so an
unfunded `applyInfluence` is correctly refused and must not count; and `Card.cost`
defaults to 0, so the first cost comparison was 0 vs 0 until the test cards were
given a real cost.

## 7. A note on a change I made and reverted

While reordering a static initialiser I converted `CardEffects.java` from CRLF
to LF. The file is CRLF in `HEAD`, so that would have turned a ~130-line change
into a 694-line one and buried the real edit. I detected it by diffing against
`HEAD` and restored CRLF. `git diff --stat` on the file is back to showing only
the branch's own accumulated changes. Every modified `.java` file was then
checked for mixed endings; none has any.

## 8. What is still open

- 78 registered cards in `BEHAVIOUR_CLAUSES` remain unenforced, plus the other
  seven dead tables. The report measures this; it does not reduce it.
- `B5-0263` is untouched. `EffectCensusChecker` still enforces strict equality
  between the census `covered` set and `behaviourReferences()`, so the 35
  VANILLA/TRAIT_ONLY flips remain blocked pending an owner decision on what
  `covered` means.
- `effects-v0.json` (242 entries) and the `engine.effect` primitive package
  (43 files) are a **second** unwired system: `EffectLoader` is called only by
  probes, never at runtime. That is a separate and larger question than this row.

## Files touched

- `b5ccg/src/b5ccg/engine/CardEffects.java` (three accessors: `clauseMagnitude`, `drigoEnhancementDiscount`, `miagiDiplomacyBonus`)
- `b5ccg/src/b5ccg/engine/RulesEngine.java` (`sponsorshipCost` enhancement branch + `enhancementCostReduction`)
- `b5ccg/src/b5ccg/model/Player.java` (per-turn applied-influence accumulator)
- `b5ccg/src/b5ccg/model/CharacterCard.java` (`printedClauseBonus` on the Diplomacy line)
- `b5ccg/src/b5ccg/model/GameState.java` (accumulator reset at turn and round boundaries)
- `b5ccg/src/b5ccg/engine/B50270EnforcementProbe.java` (new, 27 checks)
- `b5ccg/src/b5ccg/engine/B50270EnforcementReport.java` (new, report-only)
- `b5ccg/compile.sh` (two gate classes registered: 59 -> 61)
- `docs/DECISIONS.md` (B5-0270 entry)
- `.agent/TASK_LEDGER.md` (B5-0270 row)