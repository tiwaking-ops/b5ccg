---
document:
  title: "Fixed starting setup: ambassador seated, 3-card hand (B5 force-start)"
  status: "Observation / completion report"
provenance:
  author_llm: {name: "opencode (hy4-preview)", version: "hy4-preview-free-2026-10-24-05"}
  created_date: "2026-10-24"
  assessor_llm: []
  note: "Not independently assessed. Per AGENTS.md 1, no assessor entry is claimed."
spec: "prompt-b5-force-start.md"
---

# Fixed starting setup — completion report

Two reported bugs, both fixed and both pinned by tests: the Starting Ambassador
was not reliably placed into play, and the starting hand did not match the fixed
per-race table.

## 1. The fixed procedure now implemented

Per seat, in this order — one routine, used by every seat, human or computer:

1. Build the printed **50**-card deck from
   `resources/decks/premiere-starter-decks.json` (no random extras).
2. Lift **exactly** four named cards out of it — ambassador, assistant,
   homeworld, agenda. A card that cannot be resolved throws a named error. No
   substitute is ever used.
3. Shuffle the remaining **46** → the draw deck.
4. Place the Starting Ambassador in the Inner Circle: **face up, ready, first in
   the row**, and out of hand and deck.
5. The **other three remain the hand**. 
6. Draw nothing further.

The table (verified card-by-card against `premiere.json`; all 16 ids exist at
count 1; every deck is exactly 50 → 46):

| Race | Ambassador | Assistant | Homeworld | Agenda |
|---|---|---|---|---|
| Human | `char_jeffrey_sinclair` | `char_susan_ivanova` | `loc_earth` | `agenda_alliance_of_races` |
| Centauri | `char_londo_mollari` | `char_vir_cotto` | `loc_centauri_prime` | `agenda_knowledge_is_power` |
| Minbari | `char_delenn` | `char_lennier` | `loc_minbar` | `agenda_servants_of_order` |
| Narn | `char_gkar` | `char_kodath` | `loc_narn_homeworld` | `agenda_revenge` |

Two things worth recording because they were load-bearing decisions:

- **Narn's assistant is `char_kodath`, not `char_natoth`.** Both ship with the
  text "Narn Ambassador's Assistant", so the text cannot settle it. Nothing in
  the model records a structural assistant identity either. The table in
  `FixedGameSetup` is therefore the single source, and T4 pins the choice.
- **Comparisons are by resolved title, not printed id.** The deduped pool may
  answer a Premiere id with its Deluxe reprint under a different id. Observed
  live: Human and Centauri and Minbari ambassadors seat as
  `de_char_jeffrey_sinclair`, `de_char_londo_mollari`, `de_char_delenn`. An id
  comparison would have "fixed" nothing.

## 2. Files changed

| File | Change |
|---|---|
| `b5ccg/src/b5ccg/engine/FixedGameSetup.java` | **new** — the whole procedure, the table, and assertions A1–A6 |
| `b5ccg/src/b5ccg/engine/HeadlessFixedSetupTest.java` | **new** — T1–T6 |
| `b5ccg/src/b5ccg/engine/GameController.java` | `setupGame()` replaced (1965 → 1744 lines) with a call into `FixedGameSetup`; the whole duplicate-sweep apparatus and `findAmbassador` deleted |
| `b5ccg/src/b5ccg/Main.java` | the per-player build-and-deal loop removed (dealing is now one place only) |
| `b5ccg/src/b5ccg/engine/HeadlessConformanceTest.java` | `testStartingAmbassadorSetup` and `testStartingSetupSweep` rewritten onto the new spec; `invokeSetup` helper added |
| `b5ccg/compile.sh` | `b5ccg.engine.HeadlessFixedSetupTest` added to `GATE_CLASSES` |

## 3. Behaviours deliberately removed

- Auto-seating the **assistant** into the Inner Circle.
- Auto-placing the **homeworld**.
- Auto-adding the **fleet**.
- Auto-installing the **agenda**.
- The extra **4-card draw** that topped the hand back up.
- The whole **duplicate-sweep** apparatus: setup now builds each seat once from
  the printed list, so there is no second copy to sweep. The sweep existed to
  clean up debris the construction itself produced.
- **Human hand choice** and a **separate computer routine**: none exists. All
  seats run the same code.
- Silent catch: none. A missing card, a wrong-typed ambassador, or a card pool
  that fails to load all throw with the player, the role and the id named.

**NON_ALIGNED seats fail loudly** (owner's call). The resource has no deck for
it and inventing a fifth row would be inventing a rule; the error names the
player, the race and the missing row.

## 4. Assertions A1–A6

Run by `FixedGameSetup.setupPlayers` every time a game starts, for every seat,
after the seats are built — any violation aborts the whole setup rather than
leaving one player correct and another wrong:

- **A1** Inner Circle holds exactly one card: the Starting Ambassador, face up
  and ready, first in the row.
- **A2** The hand is exactly the assistant, homeworld and agenda — each once.
- **A3** The draw deck is exactly 46.
- **A4** Supporting row empty, agenda slot empty, no fleet/location/group/
  enhancement/asylum in play, discard empty.
- **A5** No further copy of the ambassador sits in hand, deck or discard.
- **A6** The three hand cards are of three different types.

## 5. Real test output

### T1–T6 (`HeadlessFixedSetupTest`, 3.3 s)

```
T1  ambassador in play, hand matches the table
  ok   [T1] HUMAN: ambassador Jeffrey Sinclair is the Inner Circle
  ok   [T1] HUMAN: ambassador is face up and ready
  ok   [T1] HUMAN: hand is exactly [Alliance of Races, Earth, Susan Ivanova] and nothing else
      HUMAN resolved de_char_jeffrey_sinclair | char_susan_ivanova | loc_earth | agenda_alliance_of_races
  ok   [T1] CENTAURI: ambassador Londo Mollari is the Inner Circle
  ok   [T1] CENTAURI: hand is exactly [Centauri Prime, Knowledge is Power, Vir Cotto] and nothing else
      CENTAURI resolved de_char_londo_mollari | char_vir_cotto | loc_centauri_prime | de_agenda_knowledge_is_power
  ok   [T1] MINBARI: ambassador Delenn is the Inner Circle
  ok   [T1] MINBARI: hand is exactly [Lennier, Minbar, Servants of Order] and nothing else
  ok   [T1] NARN: ambassador G'Kar is the Inner Circle
  ok   [T1] NARN: hand is exactly [Ko'Dath, Narn Homeworld, Revenge] and nothing else

T2  deck 46, hand 3, inner circle 1          (12 ok, all four races)
T3  two seeds: same hands and ambassadors, different deck order   (12 ok)
T4  Narn assistant is Ko'Dath, not Na'Toth
  ok   [T4] Narn hand holds Ko'Dath
  ok   [T4] Narn hand does not hold Na'Toth
      Narn hand = [Ko'Dath, Narn Homeworld, Revenge]
T5  regression: no location, agenda, fleet or assistant in play   (32 ok)
T6  the human screen at the start of turn 1
  ok   [T6] the game opens on round 1
  ok   [T6] the Inner Circle row shows exactly one card
  ok   [T6] that card is Jeffrey Sinclair (id char_jeffrey_sinclair)
  ok   [T6] Sinclair is face up and ready on screen
  ok   [T6] the hand area shows 3 cards
      human Inner Circle = Jeffrey Sinclair
      human hand         = [Susan Ivanova, Earth, Alliance of Races]
      real Swing panels: built and updated: GameBoardPanel.update(state), HandPanel.update(hand)
  ok   [T6] the real board and hand panels accepted turn-1 state

  76 passed, 0 failed
PASS
```

On T6: the panels were **really constructed and updated** in this run (this
environment is not headless), so this is not a proxy. Note the honesty of what
it proves: the Inner Circle row renders `human.getInnerCircle()` and the hand
area renders `human.getHand()`, so the render assertion is an assertion about
those two lists. No pixel-level check was performed.

### Rewritten conformance tests

```
SETUP-AMB: one Starting Ambassador per faction at setup (B5-2412, fixed table)
  [SETUP-AMB] each faction seat is seated its Starting Ambassador, alone in the Inner Circle: PASS
  [SETUP-AMB] the seated ambassador is face up and ready: PASS
  [SETUP-AMB] no second copy of that ambassador is left in hand, draw pile or discard: PASS
  [SETUP-AMB] a NON_ALIGNED seat fails loudly instead of being invented: PASS
  [SETUP-AMB] that failure names NON_ALIGNED as the reason: PASS
SETUP-SETUP: nothing is seated at setup but the ambassador (fixed table)
  [SETUP-SETUP] no homeworld, fleet, group, enhancement or agenda is seated at setup: PASS
  [SETUP-SETUP] the hand is exactly the fixed 3: PASS
  [SETUP-SETUP] the draw deck is exactly the fixed 46: PASS
  [SETUP-SETUP] setup discards nothing: PASS

CONFORMANCE SUITE PASSED (898 checks)
```

A third test named in the plan, `testStartingAssistantSetup`, no longer exists
in this tree — another writer had already removed it before this pass. Its
subject (the assistant must not be auto-seated) is covered by T5 and by
`SETUP-SETUP`.

### Verification gate

```
RUN_TESTS=1 sh compile.sh
Summary: 39 passed, 0 failed (of 39 gate classes run)
Total gate time: 281071ms
Tooling probes: 4 passed, 0 failed
```

Baseline before the fix: the gate stopped at the first failure and reported
`HeadlessConformanceTest` FAIL with exactly the expected new error — `Fixed
setup: AMBLeague (NON_ALIGNED) has no fixed starting row ... No substitute was
used.` That is the loud failure working, not a regression.

Toolchain: JDK 25.0.4.1 from `b5ccg/scratch/jdk25-win/`, `javac --release 8`,
build clean apart from the three pre-existing obsolete-option warnings.

## 6. Not done — flagged, not silently assumed

- **`StartingGameFlowModel.applyStartingGame` is still live.** It is reachable
  from `MainWindow.runStartingGameFlow()` (a toolbar button) and still trims
  hands to 4 under the old rules. It is not on the normal start path any more,
  so a game started normally is correct; a game started via that button could
  still disagree with the fixed setup. Out of the stated scope ("do not redesign
  anything else") — needs its own task.
- **No `docs/DECISIONS.md` entry written.** Per AGENTS.md §4 a DECISIONS entry
  is part of promotion; I left `docs/` untouched because another writer holds
  that scope and this pass did not claim it. The change is therefore built and
  gate-verified but **not yet promoted** by the governance rule.
- My first two attempts to write `HeadlessFixedSetupTest.java` produced
  corrupted payloads and one wrong `setupGame` rewrite; both were detected by
  compiling and running rather than by inspection, and both are fixed. A
  concurrent writer also reverted my `GameController.java` and `Main.java`
  edits once mid-pass (the tree briefly showed a 1965-line GameController that
  was not mine); the edits were re-applied and the gate re-run clean. Worth
  knowing that this tree has more than one writer in `engine/`.
