---
_proposal: true
_status: "candidate"
_authority: "BABYLON5_CCG_RULEBOOK.md"
_authority_note: "This proposal self-declares the rulebook as its primary source; it proposes presentation changes and carries no authoritative data of its own."
_markers_added: "2026-11-06, B5-0236"
---
# Babylon 5 CCG: GUI Redesign Proposal

| Field | Value |
|---|---|
| **Title** | Babylon 5 CCG Single-Player GUI: Redesign and Swing Scaffold |
| **Author** | Claude (Anthropic, Claude Sonnet 5.5) |
| **Version** | 1.0 |
| **Date** | 2026-10-25 |
| **Status** | Proposal, ready for review and implementation |
| **Audience** | The developer/playtester (you), then an implementing LLM |
| **Companion documents** | `claude-b5ccg-gameloop-clarification.md` (the correct game loop; this GUI is organised around it) |
| **Visual mockup** | https://claude.ai/artifact/CndEtqB9FP2DC7kgHxgkQU (rendered 1920x1080 board with sample data) |
| **Platform** | Java 6 Swing, standard library only |

---

## 1. Summary

The current GUI shows too much, in the wrong places, and tells the player too little. Everything is visible all the time (three text tables, a tension grid, two pickers, a ten-button toolbar), while the things a player needs every few seconds (what phase it is, what I must do now, how much influence I can still spend, what the opponents just did) are missing or buried. The action panel that holds the remaining functions is hidden on startup. AI opponents act instantly with no record of what they did.

This proposal replaces it with a **board-first layout** at a 1920x1080 reference size that scales smoothly down to 1366x768:

1. A **top bar** with the five-round tracker, turn number, initiative order and global buttons.
2. **Three compact opponent seats** (click to pop out their full cards).
3. A large **arena** that shows the current conflict, a plain-language "what you must do now" prompt, and a **context action bar** that lists only the legal actions for the card you clicked.
4. **Your board** (Inner Circle, Supporting, Agenda) and **your hand**, with real card shapes and cards that overlap instead of overflowing when you have ten or more in play.
5. A right column with the **action log** (every action, including AI actions) and your **stats** (influence available/applied, power race). Tension, unrest and discard piles are one click away, not permanent.

A compiling Java Swing scaffold (16 files, tested headless) and a rendered visual mockup accompany this document. The UI talks to the game only through one interface (`GameFacade`), so it can be wired to the existing engine later.

## 2. Inputs, assumptions and constraints

| Item | Value |
|---|---|
| Reference size | **1920x1080**, scalable. The developer's own screen is 1366x768, so 1366x768 must be fully usable. |
| Toolkit | Java 6 Swing, standard library only |
| Players | 4 always: you (Human) and three computer players (Minbari, Centauri, Narn) |
| Scope | The main board plus dialogs. Menus, deck building and settings are out of scope. |
| Card art | Exists, but card text in the current UI is placeholder text until game logic is fixed. Art loads from `/art/<cardId>.png` when present. |
| Engine access | The current code is not available. The UI is designed against the interface in section 10 and will be wired up later. |
| Game rules | `claude-b5ccg-gameloop-clarification.md` is authoritative for rounds, steps and legal actions. |

Observed facts from the screenshot of the current UI (1366x728 window) that this redesign fixes:

1. A ten-control toolbar where most buttons are unusable at any moment, plus three pickers whose purpose is unclear.
2. Four equal player panels with almost all space empty and cards drawn at about 60x80 px with unreadable text.
3. Overlays that collide: the tension grid sits on top of the Narn panel, and the "Station / Shadow / Vorlon" text overlaps the "Groups/Loc." label.
4. Influence, tension, unrest and conflict-type reference are plain text tables that take half the screen.
5. The hand is cramped in the bottom-left corner with overlapping cards.
6. The arrows in the conflict reference render as garbage ("Ã¢â‚¬â„¢"): a source-file encoding bug. All source files MUST be saved as UTF-8 and compiled with `-encoding UTF-8`, and the UI SHOULD use ASCII (`->`) or `\u2192` escapes.
7. The ambassador is drawn twice per player (once above "Inner Circle", once in it). The rulebook playing-area picture shows the ambassador at the top of the area **and** in the Inner Circle row; the redesign shows it once, in the Inner Circle, as the first card.
8. There is no discard pile, no action log and no indication of whose turn it is or what the AI did.

## 3. Design principles

1. **Board first.** The cards are the interface. Everything else is secondary.
2. **One question at a time.** A prompt line always says what the game wants from the human right now, in plain words.
3. **Only legal actions.** The engine decides legality. The UI shows legal actions for the selected card, with the influence cost, and shows illegal ones disabled with a reason (tooltip). Never show a button that cannot work.
4. **Click, do not configure.** Click a card, then click an action. No pickers or drop-downs. Options that need a target are listed as separate actions ("Lead: Deep Space Fleet").
5. **Glanceable essentials, details on demand.** Always visible: phase, whose turn, available influence, power race, hand, your board, conflict totals. On demand: tension/unrest, discard piles, full log, card detail, an opponent's full board.
6. **Nothing the AI does is invisible.** Every AI action goes in the log, and the acting seat is highlighted.
7. **Scales, never scrolls.** One scale factor (1.0 = 1920x1080) drives sizes and fonts. Card rows overlap when crowded rather than adding scrollbars.

## 4. Screen layout

Reference layout at 1920x1080 (the visual mockup shows it rendered):

```
+--------------------------------------------------------------------------------------+
| BABYLON 5 CCG  Turn 4  [Ready][Conflict][ACTION][Resolution][Draw]  Order: ... [AI][Discards][Log][Menu] |
+----------------------------------------------------------------+---------------------+
| SEAT: Delenn (Minbari)  | SEAT: Londo (Centauri) | SEAT: G'Kar | ACTION LOG          |
|  influence, power bar,  |  influence, power bar  |  (Narn)     |  T4 ACTION G'Kar    |
|  hand/deck, tension,    |  ...                   |  ...        |  passes             |
|  chips of cards in play |                        |             |  T4 ACTION Londo... |
+----------------------------------------------------------------+  (newest on top,    |
| ARENA                                                          |   toggle with Log)  |
|  Conflict name (type)  - declared by, target                   |                     |
|  SUPPORT 7 : 6 OPPOSITION     supporters / opposers lists      |                     |
|                                                                |                     |
|  [YOUR ACTION] prompt line                                     |                     |
|  Selected: <card> [Sponsor - 3 INF] [Heal] ...        [Pass]   +---------------------+
+----------------------------------------------------------------+ YOU - HUMAN         |
| INNER CIRCLE (ambassador first) | SUPPORTING          | AGENDA   | Influence 5  Avail 2|
|  [card][card][card][card]       | [card][card]...     | [card]   | Applied 3  Power 5  |
+----------------------------------------------------------------+ Power race          |
| YOUR HAND (7)   [card][card][card][card][card][card][card]     | [Tension and unrest]|
|                                                                | [Your discard pile] |
+----------------------------------------------------------------+---------------------+
```

### 4.1 Regions and sizes (reference 1920x1080, scale 1.0)

| Region | Size | Behaviour when space is short |
|---|---|---|
| Top bar | full width x 52 | Fixed height. Buttons stay; the initiative text shortens. |
| Seat row | width minus right column x 104 | Three equal seats. |
| Arena | fills the remaining height | Takes all spare space. |
| Your board | x 172 | Cards in each group overlap when crowded. |
| Your hand | x 206 | Cards overlap when more than fit. |
| Right column | 340 wide | Log hidden with the Log button; stats stay. |

Scaling: `scale = min(width/1920, height/1080)`, clamped to 0.6..1.5. Every pixel value goes through `Theme.px()`. Fonts never go below 10 px. At 1366x768 the scale is about 0.71, which is the minimum supported target.

### 4.2 What is always visible vs on demand

| Always visible | On click or hover |
|---|---|
| Round tracker and step, whose turn, initiative order | Tension and unrest (button in stats panel; popup) |
| Prompt: what you must do now | Discard piles (Discards button; popup per player) |
| Your influence: rating, available, applied | Full log (Log button) |
| Power of every player (bar per seat, power race line) | Card detail (tooltip now, large preview later) |
| Conflict support vs opposition, participants | An opponent's full board (click the seat) |
| Your hand, Inner Circle, Supporting, Agenda | B5 / Shadow / Vorlon values stay in the top bar (small text) |
| Last five log lines | Rules reference (Menu) |

## 5. Component specification

### 5.1 Top bar

- **Round tracker**: five chips Ready, Conflict, Action, Resolution, Draw. The current round is amber. Beneath or beside it the engine's `step` text may be shown (for example "Step 2: Restore influence").
- **Turn number**, **initiative order** with the acting player in brackets, B5/Shadow/Vorlon values.
- **AI speed toggle**: "AI: visible pauses" (default) or "AI: fast (instant)". It calls `GameFacade.setAiSpeed`.
- Buttons: Discards, Log, Menu.

### 5.2 Opponent seat

Shows: ambassador name and race (race colour), "acts #n", influence rating, power as a number and a bar to 20, hand count, deck count, tension toward the human, a one-line list of key cards in play. The top border turns amber when the seat is acting. **Click** opens a popup with the full Inner Circle, Supporting and Agenda cards at normal size. Opponent hands are never shown (counts only).

### 5.3 Arena

- **Conflict header**: name, type, initiator, target. The rule "support must be strictly greater than opposition" is stated on screen.
- **Totals**: `Support N : M Opposition`, large, plus lists of participants for each side. During the Resolution round it shows the final result and a button "Continue".
- **Prompt line** (amber): the sentence from `Snapshot.prompt`, such as "YOUR ACTION: choose a card, or pass." The engine writes it; the UI never invents it.
- **Context action bar**: when a card is selected it shows `Selected: <name>` followed by one button per `ActionOption` (label plus cost, such as "Sponsor - 3 INF"). Disabled options stay visible with a tooltip explaining why. Global actions (Pass, and per round: Decline conflict, Buy card, Surrender) are at the right.
- The old toolbar buttons all map here (section 8).

### 5.4 Your board and hand

- Board row: three groups (Inner Circle, Supporting, Agenda) with labels. The **ambassador is the first Inner Circle card**. Cards are `CardPanel`s. Groups share the row width by weight (4 : 8 : 1) and overlap their cards when too many.
- Hand: large cards (118x160 at scale 1.0). Selected cards rise 12 px and get an amber outline. Hovering draws a lighter outline and a tooltip with the full text.
- Card states: **rotated** (tilted 5 degrees and faded), **neutralized** (dark overlay and "NEUTRALIZED"), **damaged** (red badge `-N`), **selected** (amber), **hover**, **face down** (back).
- Card art: if `/art/<cardId>.png` exists it fills the art area; otherwise a striped placeholder is drawn.

### 5.5 Stats panel and log

- Stats: `Influence 5  Available 2  Applied 3`, power, unrest, and a one-line power race. Buttons open Tension and Unrest and your discard pile.
- Log: newest first, format `T<turn> <ROUND>: <text>`. **Every** action by every player is logged, including AI actions and automatic steps. The engine adapter supplies the entries.

### 5.6 Dialogs (all modal-free popups unless noted)

| Dialog | When | Content |
|---|---|---|
| Card detail | Right-click, or hover 400 ms (phase 3) | Large card (about 300x420), full rules text |
| Tension and unrest | Button | Race-vs-race grid (1..5) with state (open, war, trade pact, alliance), and unrest per player, as a small coloured grid, not text rows |
| Discard piles | Button | One tab per player, cards face up |
| Conflict result | Start of Resolution step 1 per conflict | Totals, won/lost, effects applied; "Continue" |
| Aftermath window | Resolution step 2 | Prompt plus the playable aftermath cards in hand highlighted, "Pass" |
| Draw round | Draw steps 2 to 4 | Hand multi-select for discards ("Discard N selected"), "Buy card - 3 INF" with a counter, surrender button only when at war |
| Game over (modal) | Victory or elimination | Winner, reason (standard/major, power numbers), "New game" |

## 6. Interaction model

1. **Select**: click a card; click it again to deselect. Selection is UI state only.
2. **Act**: the context bar lists the legal actions for that card (from `GameFacade.actionsFor`). Clicking one calls `perform(actionId, cardId)`.
3. **Targets**: if an action needs a target, the engine returns **one option per legal target** (for example "Lead: Deep Space Fleet"), which replaces the old pickers. If a card has more than four options, the UI switches to **targeting mode** (legal targets highlighted in amber, click one, Esc cancels) [GUESS: not in the scaffold].
4. **Pass**: always available in the Action round. It is a global action, not tied to a card.
5. **Hotkeys**: Space = Pass, Esc = deselect/cancel, Enter = primary action, 1-9 = select hand card n, L = log, D = discards, T = tension. No global key handler may steal keys from dialogs.
6. **Confirmation**: no confirmation dialogs for normal actions. The only confirmations are surrender and quitting.
7. **Disabled, not hidden**: illegal actions show disabled with a reason, so the player learns the rules.

## 7. AI pacing and the action log

- Two modes: **visible pauses** (default) and **fast** (instant, nothing animated). Toggle in the top bar at any time.
- In visible mode the adapter waits about 700 ms between AI actions, highlights the acting seat, and the new log line flashes briefly. In fast mode actions happen without pauses, but **are still logged**.
- Implementation rule: pacing belongs to the **adapter/engine runner** (a `javax.swing.Timer` stepping the engine), never to a `Thread.sleep` on the Swing event thread. The UI only re-renders when `Listener.changed()` fires.
- Every `LogEntry` carries turn, round and a plain sentence: "Londo sponsors Vir Cotto (-3 INF)", "G'Kar passes", "Border Raid resolved: Support 7 vs 6, G'Kar won".

## 8. Mapping from the current controls to the new design

| Old control | New place |
|---|---|
| Pass Turn | **Pass** in the context bar (Action round). In other rounds the equivalent global action, such as "Decline conflict". |
| Play Card | Select the card, then its legal action ("Play", "Declare conflict", ...) in the context bar |
| Initiate Conflict | Conflict round: select a conflict card in hand, then "Declare (face down)", or the global "Agenda conflict" / "War conflict" buttons. "Decline" is global. |
| Sponsor, Sponsor Group | Select the card in hand, then "Sponsor - N INF" (the engine names the sponsor if several are possible) |
| Promote | Select a Supporting character, then "Promote - N INF" |
| "Select leader" plus the two Sinclair pickers | Select a character, then "Lead: <fleet>" options (one per eligible fleet). No pickers. |
| Build Influence | Select an Inner Circle character, then "Build influence - 3 INF". Shown only when rating is 9 or lower. |
| Buy Card (3 INF) | Draw round only: global "Buy card - 3 INF" with a counter |
| Hidden action panel | Removed. Every function is reachable from the context bar. |
| Influence tracker, tension and unrest tables | Stats panel (always) and Tension/Unrest popup (on demand) |
| Conflict types and abilities legend | Tooltip on the conflict type; removed from the board |

## 9. Visual design

- **Look**: dark Babylon 5 station: deep navy ground, steel panels, amber accents.
- **Palette**: ground `#0B1220`, panel `#121C2E`, line `#2C4062`, chip `#1A2740`, text `#DBE6F5`, muted `#8FA3C0` (4.5:1 on panels), amber `#F0A93B` (primary/active).
- **Race colours** (unchanged in spirit from the current UI): Human `#4AA3FF`, Minbari `#B58CFF`, Centauri `#E6C34A`, Narn `#F07A3C`.
- **Card type colours**: character/ambassador `#4AA3FF`, location `#3EC9A7`, fleet `#B58CFF`, agenda amber, conflict `#F07A3C`, event `#E6C34A`, enhancement `#7EE0FF`. Colour is never the only signal: the type name is printed in the card header.
- **Type**: SansSerif (Java logical font) for everything in the scaffold. Optional: a bundled condensed face for headings (needs a font file; flagged as a later polish step).
- **Card anatomy** (small 96x124, large 118x160 at scale 1.0): type header strip, art area (art image or stripes), name (2 lines max), subtitle (cost/abilities/status). At low scale the type label shortens to four letters when it does not fit.
- **Card art**: PNG, ideally 4:3 landscape or the art-box ratio of the card (about 96x56 at 1x). Supply at 2x (192x112) so it scales cleanly. Loaded from the classpath path `/art/<cardId>.png`; missing art falls back to the placeholder.

## 10. View-model and facade (the contract with the engine)

The UI imports **nothing** from the engine. It sees two types (full source in Appendix A):

- `ViewModel.Snapshot`: turn, round, step, acting seat, prompt, trackers, seats (index 0 is the human), current conflict, global actions, log.
- `GameFacade`: `snapshot()`, `actionsFor(cardId)`, `perform(actionId, cardId)`, `setAiSpeed(speed)`, `addListener(listener)`.

Rules for the adapter (the code you will write to wire this to the existing engine):

1. **The engine is the only judge of legality.** `actionsFor` returns exactly the options the game loop allows now (see section 8 of the game loop specification: Sponsor, Promote, Build Influence, Lead Fleet, Support/Oppose, Attack, Event, Heal, Repair, agenda actions, Pass). The UI never recomputes legality.
2. `Snapshot.prompt` is the game's instruction to the human, for example "Conflict round: declare one conflict, or decline", "Draw round step 2: discard any cards, then continue".
3. Opponent seats carry **counts only** (`handCount`, `deckCount`); only the human seat's `hand` is filled.
4. `Card.id` is a unique instance id (two copies of the same card differ); `Card.cardId` is the catalogue id used for art.
5. Call `Listener.changed()` after any state change. The UI re-renders on the Swing event thread (`BoardPanel.changed()` marshals if needed). Never mutate a `Snapshot` the UI is rendering; build a new one (or copy) per change.
6. `perform("pass", null)` is the global pass. Other action ids are opaque strings the adapter defines.
7. Round and step names come from the game loop specification: READY, CONFLICT, ACTION, RESOLUTION, DRAW.

## 11. Implementation plan

| Phase | Work | Done when |
|---|---|---|
| 0 | Copy `b5ccg/ui2/*.java` into the project; compile; run `DemoMain` and `RenderCheck`. Keep the old UI untouched. | Demo board appears; two PNGs render |
| 1 | Write `EngineFacade implements GameFacade` that builds `Snapshot` from the real game state (read-only first) | Real game renders correctly in the new board |
| 2 | Wire `actionsFor`/`perform` for the Action round actions; wire Pass | A full Action round is playable from the new UI |
| 3 | Conflict round declare UI; Resolution dialog and aftermath window; Draw round discard/buy; surrender | A full turn is playable |
| 4 | AI pacing (Timer), log entries from every AI action, speed toggle | AI actions visible and logged; fast mode works |
| 5 | Popups: tension and unrest grid, discards, card detail, seat pop-out polish; game over dialog | All on-demand views work |
| 6 | Real card art, multi-select discard, targeting mode, hotkeys | Art shown; hotkeys work |
| 7 | Remove the old UI classes and the hidden action panel | Only the new UI remains |

Java 6 rules (the scaffold follows them): no lambdas, no diamond operator, no try-with-resources, no `switch` on strings, no multi-catch, no `@Override` on anything the compiler cannot confirm. Enum `switch` is allowed. Use `javax.swing.Timer` for delays and `SwingUtilities.invokeLater` for off-thread updates.

## 12. Acceptance criteria

1. At 1920x1080 and 1366x768 the whole board is visible without scrolling and no controls overlap (verify with `RenderCheck` PNGs).
2. At any moment the screen answers: what round and step is it, whose turn is it, what must I do, how much influence can I still spend, what is the conflict score.
3. Selecting a card shows only that card's legal actions, each with its cost; illegal ones are disabled with a reason.
4. No picker or drop-down remains in the main UI.
5. With 12 or more cards in the Supporting row, cards overlap and every card name remains partly readable and clickable.
6. Every AI action appears in the log; the AI speed toggle works in both directions during play.
7. Text never renders garbled (UTF-8 build; no mojibake).
8. The new UI package imports no engine classes.

## 13. Guesses and open questions

| # | Topic | Default used | Why |
|---|---|---|---|
| G1 | Ambassador shown once (in Inner Circle) | Yes | The old UI showed it twice; you believe it comes from a rulebook picture |
| G2 | Targeting mode when more than four options | Specified, not in the scaffold | No engine target model known |
| G3 | Tension/unrest as popup grid | Yes | You said these need not be always visible |
| G4 | Pause length for AI | about 700 ms | No preference given |
| G5 | Fonts | Java logical SansSerif | Bundled fonts need files; later polish |
| G6 | Card art ratio and 2x assets | About 96x56 at 1x, supply 2x | Your art dimensions are unknown |
| G7 | Java 6 compatibility | Written to Java 6 rules and compiled with `javac --release 8` on JDK 21 (the oldest target that JDK allows) | I could not run a Java 6 compiler; grep checks found no newer syntax |
| G8 | Hotkey set | As listed in 6.5 | No preference given |
| G9 | Conflict/aftermath/draw dialogs | Specified in 5.6, not in the scaffold | Depend on the engine adapter |
| G10 | `perform` action ids | Opaque strings defined by the adapter | Engine API unknown |

## 14. Verification performed

- All 16 files in Appendix A compile with `javac --release 8` (JDK 21) with no errors.
- `RenderCheck` was run headless at 1920x1080 and 1366x768 and with a card selected; the PNGs were inspected: no overlapping controls, the context action bar appears on selection, text is readable at both sizes. Two defects found and fixed in the scaffold (name/subtitle overlap on cards, off-centre labels).
- The scaffold was not run on a real display or on a Java 6 runtime.

---

## Appendix A: Swing scaffold source (package `b5ccg.ui2`)

Compile and run:

```
javac -encoding UTF-8 -d out b5ccg/ui2/*.java
java -cp out b5ccg.ui2.DemoMain
java -Djava.awt.headless=true -cp out b5ccg.ui2.RenderCheck   # writes board-1920x1080.png, board-1366x768.png, board-selected.png
```

### A.1 `ViewModel.java`: Data handed from engine to UI.

```java
package b5ccg.ui2;

import java.util.ArrayList;
import java.util.List;

/**
 * Plain data handed from the game engine to the UI. The UI never imports engine classes.
 * Public fields are deliberate: these are dumb value holders.
 */
public final class ViewModel {
    private ViewModel() {}

    public enum Round { READY, CONFLICT, ACTION, RESOLUTION, DRAW }
    public enum Kind { AMBASSADOR, CHARACTER, GROUP, FLEET, LOCATION, ENHANCEMENT, EVENT, AGENDA, CONFLICT, AFTERMATH }
    public enum AiSpeed { FAST, VISIBLE }

    public static final class Card {
        public final String id;        // unique instance id (stable for the whole game)
        public final String cardId;    // catalogue id, e.g. "char_susan_ivanova" (art lookup key)
        public final String name;
        public final Kind kind;
        public final String subtitle;  // short: cost, abilities or status
        public String rulesText = "";  // full text for tooltip / detail view
        public boolean rotated, neutralized, faceDown;
        public int damage;

        public Card(String id, String cardId, String name, Kind kind, String subtitle) {
            this.id = id; this.cardId = cardId; this.name = name; this.kind = kind; this.subtitle = subtitle;
        }
    }

    public static final class Seat {
        public String race = "", ambassadorName = "";
        public int colorRgb = 0x4aa3ff;
        public boolean human;
        public int rating, applied, power, handCount, deckCount, discardCount;
        public int initiativeSlot;     // 1 = acts first
        public int tensionToHuman, unrest;
        public List<Card> innerCircle = new ArrayList<Card>();  // ambassador first
        public List<Card> supporting = new ArrayList<Card>();   // characters, groups, fleets, locations
        public Card agenda;                                     // may be null
        public List<Card> hand = new ArrayList<Card>();         // filled for the human seat only
        public int available() { return rating - applied; }
    }

    public static final class Conflict {
        public String name = "", type = "", initiator = "", target = "";
        public int support, opposition;
        public List<String> supporters = new ArrayList<String>();
        public List<String> opposers = new ArrayList<String>();
    }

    /** One thing the human may do right now. The ENGINE decides legality; the UI only shows it. */
    public static final class ActionOption {
        public final String id, label, costLabel;
        public final boolean enabled;
        public final String disabledReason;
        public ActionOption(String id, String label, String costLabel, boolean enabled, String disabledReason) {
            this.id = id; this.label = label; this.costLabel = costLabel;
            this.enabled = enabled; this.disabledReason = disabledReason;
        }
    }

    public static final class LogEntry {
        public final int turn; public final Round round; public final String text;
        public LogEntry(int turn, Round round, String text) { this.turn = turn; this.round = round; this.text = text; }
    }

    public static final class Snapshot {
        public int turn = 1;
        public Round round = Round.READY;
        public String step = "";
        public int actingSeat = -1;                     // index into seats, -1 = nobody
        public String prompt = "";                      // "what you must do now"
        public int b5, shadow, vorlon;
        public List<Seat> seats = new ArrayList<Seat>(); // index 0 = human
        public Conflict conflict;                        // current conflict or null
        public List<ActionOption> globalActions = new ArrayList<ActionOption>(); // e.g. Pass
        public List<LogEntry> log = new ArrayList<LogEntry>();
        public Seat human() { return seats.get(0); }
    }
}
```

### A.2 `GameFacade.java`: The only interface the UI knows. Implement it over the real engine.

```java
package b5ccg.ui2;

import java.util.List;

/** The ONLY thing the new UI knows about the game. Implement it as an adapter over the real engine. */
public interface GameFacade {
    interface Listener { void changed(); }

    ViewModel.Snapshot snapshot();
    List<ViewModel.ActionOption> actionsFor(String cardInstanceId);
    void perform(String actionId, String cardInstanceId);   // cardInstanceId may be null for global actions
    void setAiSpeed(ViewModel.AiSpeed speed);
    void addListener(Listener l);
}
```

### A.3 `Theme.java`: Colours, fonts and the scale factor.

```java
package b5ccg.ui2;

import java.awt.Color;
import java.awt.Font;
import javax.swing.AbstractButton;
import javax.swing.BorderFactory;

/** Colours, fonts and the single scale factor (1.0 = 1920x1080). Never hard-code pixels elsewhere. */
public final class Theme {
    public static final Color BG = new Color(0x0b1220);
    public static final Color PANEL = new Color(0x121c2e);
    public static final Color PANEL_DEEP = new Color(0x0f1828);
    public static final Color LINE = new Color(0x2c4062);
    public static final Color CHIP = new Color(0x1a2740);
    public static final Color TEXT = new Color(0xdbe6f5);
    public static final Color MUTED = new Color(0x8fa3c0);
    public static final Color AMBER = new Color(0xf0a93b);
    public static final Color CARD = new Color(0x17233a);
    public static final Color ART_A = new Color(0x1d2c47);
    public static final Color ART_B = new Color(0x182640);

    private static float scale = 1f;
    private Theme() {}

    public static void setScale(float s) { scale = Math.max(0.6f, Math.min(1.5f, s)); }
    public static float scale() { return scale; }
    public static int px(int base) { return Math.max(1, Math.round(base * scale)); }
    public static Font font(int basePx, boolean bold) {
        return new Font("SansSerif", bold ? Font.BOLD : Font.PLAIN, Math.max(10, px(basePx))); // never below 10 px
    }

    public static Color kind(ViewModel.Kind k) {
        switch (k) {
            case AMBASSADOR: case CHARACTER: case GROUP: return new Color(0x4aa3ff);
            case LOCATION: return new Color(0x3ec9a7);
            case FLEET: return new Color(0xb58cff);
            case AGENDA: return AMBER;
            case CONFLICT: return new Color(0xf07a3c);
            case EVENT: return new Color(0xe6c34a);
            case ENHANCEMENT: return new Color(0x7ee0ff);
            default: return new Color(0xc0a0ff);
        }
    }

    public static void styleButton(AbstractButton b, boolean primary) {
        b.setFont(font(14, primary));
        b.setFocusPainted(false);
        b.setOpaque(true);
        b.setBackground(primary ? AMBER : CHIP);
        b.setForeground(primary ? BG : TEXT);
        b.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(primary ? AMBER : new Color(0x34507a)),
            BorderFactory.createEmptyBorder(px(6), px(12), px(6), px(12))));
    }
}
```

### A.4 `CardArt.java`: Card art lookup with placeholder fallback.

```java
package b5ccg.ui2;

import java.awt.Image;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import javax.swing.ImageIcon;

/** Looks up card art on the classpath at /art/<cardId>.png. Returns null until the art exists (placeholder is drawn). */
public final class CardArt {
    private static final Map<String, Image> CACHE = new HashMap<String, Image>();
    private CardArt() {}

    public static synchronized Image lookup(String cardId) {
        if (cardId == null) return null;
        if (CACHE.containsKey(cardId)) return CACHE.get(cardId);
        URL u = CardArt.class.getResource("/art/" + cardId + ".png");
        Image img = (u == null) ? null : new ImageIcon(u).getImage();
        CACHE.put(cardId, img);
        return img;
    }
}
```

### A.5 `CardPanel.java`: One card.

```java
package b5ccg.ui2;

import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import javax.swing.JComponent;

/** One card. Click = select. Hover = highlight + tooltip with the full rules text. */
public class CardPanel extends JComponent {
    public interface Listener { void cardClicked(ViewModel.Card card); }

    private final ViewModel.Card card;
    private final boolean large;
    private boolean selected, hover;

    public CardPanel(final ViewModel.Card card, boolean large, final Listener listener) {
        this.card = card;
        this.large = large;
        setOpaque(false);
        setToolTipText("<html><b>" + card.name + "</b><br>" + card.subtitle + "<br>" + card.rulesText + "</html>");
        addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) { if (listener != null) listener.cardClicked(card); }
            public void mouseEntered(MouseEvent e) { hover = true; repaint(); }
            public void mouseExited(MouseEvent e) { hover = false; repaint(); }
        });
    }

    public ViewModel.Card getCard() { return card; }
    public boolean isSelected() { return selected; }
    public void setSelected(boolean s) { selected = s; repaint(); }

    public Dimension getPreferredSize() {
        return large ? new Dimension(Theme.px(118), Theme.px(160)) : new Dimension(Theme.px(96), Theme.px(124));
    }

    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        int w = getWidth() - 2, h = getHeight() - 2, arc = Theme.px(10);
        g.translate(1, 1);
        if (card.rotated) {
            g.rotate(Math.toRadians(5), w / 2.0, h / 2.0);
            g.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.6f));
        }
        RoundRectangle2D shape = new RoundRectangle2D.Float(0, 0, w, h, arc, arc);
        g.setColor(Theme.CARD);
        g.fill(shape);
        g.setClip(shape);

        int head = Theme.px(large ? 18 : 16);
        g.setColor(Theme.kind(card.kind));
        g.fillRect(0, 0, w, head);
        g.setColor(Theme.BG);
        g.setFont(Theme.font(large ? 10 : 9, true));
        String kindLabel = card.kind.name();
        if (g.getFontMetrics().stringWidth(kindLabel) > w - Theme.px(12)) kindLabel = kindLabel.substring(0, 4); // short form when tight
        g.drawString(kindLabel, Theme.px(6), head - Theme.px(5));

        int artBottom = h - Theme.px(large ? 58 : 52);
        Image art = CardArt.lookup(card.cardId);
        if (art != null) {
            g.drawImage(art, 0, head, w, artBottom - head, null);
        } else {
            g.setColor(Theme.ART_A);
            g.fillRect(0, head, w, artBottom - head);
            g.setColor(Theme.ART_B);
            for (int x = -h; x < w; x += Theme.px(12)) {
                g.drawLine(x, artBottom, x + (artBottom - head), head);
            }
        }
        g.setColor(Theme.TEXT);
        g.setFont(Theme.font(large ? 12 : 11, true));
        drawWrapped(g, card.name, Theme.px(6), artBottom + Theme.px(13), w - Theme.px(12), 2);
        g.setColor(Theme.MUTED);
        g.setFont(Theme.font(large ? 11 : 10, false));
        g.drawString(card.subtitle, Theme.px(6), h - Theme.px(6));

        if (card.neutralized) {
            g.setColor(new java.awt.Color(0, 0, 0, 150));
            g.fillRect(0, head, w, h);
            g.setColor(Theme.TEXT);
            g.setFont(Theme.font(11, true));
            g.drawString("NEUTRALIZED", Theme.px(8), h / 2);
        }
        if (card.damage > 0) {
            g.setColor(new java.awt.Color(0xd9534f));
            g.fillOval(w - Theme.px(24), head + Theme.px(4), Theme.px(20), Theme.px(20));
            g.setColor(Theme.TEXT);
            g.setFont(Theme.font(11, true));
            g.drawString("-" + card.damage, w - Theme.px(22), head + Theme.px(18));
        }
        g.setClip(null);
        g.setStroke(new BasicStroke(selected ? 3f : 1.2f));
        g.setColor(selected ? Theme.AMBER : hover ? Theme.TEXT : Theme.LINE);
        g.draw(shape);
        g.dispose();
    }

    private static void drawWrapped(Graphics2D g, String text, int x, int y, int maxW, int maxLines) {
        FontMetrics fm = g.getFontMetrics();
        String[] words = text.split(" ");
        StringBuilder line = new StringBuilder();
        int lines = 0;
        for (int i = 0; i < words.length; i++) {
            String trial = line.length() == 0 ? words[i] : line + " " + words[i];
            if (fm.stringWidth(trial) > maxW && line.length() > 0) {
                g.drawString(line.toString(), x, y + lines * fm.getHeight());
                lines++;
                line = new StringBuilder(words[i]);
                if (lines >= maxLines) return;
            } else {
                line = new StringBuilder(trial);
            }
        }
        g.drawString(line.toString(), x, y + lines * fm.getHeight());
    }
}
```

### A.6 `CardRow.java`: A row of cards that overlaps when crowded.

```java
package b5ccg.ui2;

import java.awt.Dimension;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JPanel;

/** A horizontal row of cards. When there are too many to fit, the cards overlap instead of scrolling. */
public class CardRow extends JPanel {
    private final List<CardPanel> cards = new ArrayList<CardPanel>();
    private boolean large;

    public CardRow() { super(null); setOpaque(false); }

    public void setCards(List<ViewModel.Card> list, boolean large, CardPanel.Listener l, String selectedId) {
        this.large = large;
        removeAll();
        cards.clear();
        for (ViewModel.Card c : list) {
            CardPanel p = new CardPanel(c, large, l);
            p.setSelected(c.id.equals(selectedId));
            cards.add(p);
            add(p, 0);              // later cards are painted on top when overlapping
        }
        revalidate();
        repaint();
    }

    private int cardW() { return Theme.px(large ? 118 : 96); }
    private int cardH() { return Theme.px(large ? 160 : 124); }

    public Dimension getPreferredSize() {
        int n = Math.max(1, cards.size());
        return new Dimension(n * (cardW() + Theme.px(6)), cardH() + Theme.px(12));
    }
    public Dimension getMinimumSize() { return new Dimension(cardW(), cardH() + Theme.px(12)); }

    public void doLayout() {
        int n = cards.size();
        if (n == 0) return;
        int w = cardW(), h = cardH(), lift = Theme.px(12);
        int step = w + Theme.px(6);
        if (n > 1 && (n - 1) * step + w > getWidth()) {
            step = Math.max(Theme.px(22), (getWidth() - w) / (n - 1));
        }
        for (int i = 0; i < n; i++) {
            CardPanel c = cards.get(i);
            c.setBounds(i * step, c.isSelected() ? 0 : lift, w, h);
        }
    }
}
```

### A.7 `SeatPanel.java`: Opponent seat with click-to-expand.

```java
package b5ccg.ui2;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;

/** Compact opponent seat. Click it to pop out that player's full Inner Circle and supporting cards. */
public class SeatPanel extends JPanel {
    private final JLabel header = new JLabel(), stats = new JLabel(), stats2 = new JLabel(), chips = new JLabel();
    private final PowerBar bar = new PowerBar();
    private ViewModel.Seat seat;
    private final CardPanel.Listener listener;

    public SeatPanel(CardPanel.Listener listener) {
        this.listener = listener;
        setBackground(Theme.PANEL);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(header); add(stats); add(stats2); add(bar); add(chips);
        for (JComponent c : new JComponent[] { header, stats, stats2, bar, chips }) c.setAlignmentX(LEFT_ALIGNMENT);
        addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) { showDetail(); }
        });
    }

    public void update(ViewModel.Seat s, boolean acting) {
        this.seat = s;
        Color c = new Color(s.colorRgb);
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(Theme.px(3), 0, 0, 0, acting ? Theme.AMBER : c),
            BorderFactory.createEmptyBorder(Theme.px(6), Theme.px(10), Theme.px(6), Theme.px(10))));
        header.setFont(Theme.font(16, true));
        header.setForeground(c);
        header.setText(s.ambassadorName + "  -  " + s.race + (acting ? "   [ACTING]" : "")
            + "   (acts #" + s.initiativeSlot + ")");
        stats.setFont(Theme.font(13, false));
        stats.setForeground(Theme.MUTED);
        stats.setText("Influence " + s.rating + "   |   Power " + s.power + " / 20");
        stats2.setFont(Theme.font(13, false));
        stats2.setForeground(Theme.MUTED);
        stats2.setText("Hand " + s.handCount + "   |   Deck " + s.deckCount + "   |   Tension to you " + s.tensionToHuman);
        bar.set(s.power, c);
        List<String> names = new ArrayList<String>();
        for (ViewModel.Card k : s.innerCircle) names.add(k.name);
        for (ViewModel.Card k : s.supporting) names.add(k.name);
        if (s.agenda != null) names.add(s.agenda.name);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < names.size() && i < 4; i++) { if (i > 0) sb.append("  |  "); sb.append(names.get(i)); }
        if (names.size() > 4) sb.append("  |  +" + (names.size() - 4) + " more (click)");
        chips.setFont(Theme.font(12, false));
        chips.setForeground(Theme.TEXT);
        chips.setText(sb.toString());
        revalidate();
        repaint();
    }

    private void showDetail() {
        if (seat == null) return;
        List<ViewModel.Card> all = new ArrayList<ViewModel.Card>(seat.innerCircle);
        all.addAll(seat.supporting);
        if (seat.agenda != null) all.add(seat.agenda);
        CardRow row = new CardRow();
        row.setCards(all, false, listener, null);
        JPopupMenu pop = new JPopupMenu();
        pop.setBackground(Theme.PANEL);
        row.setPreferredSize(new Dimension(Math.min(Theme.px(1100), row.getPreferredSize().width), row.getPreferredSize().height));
        pop.add(row);
        pop.show(this, 0, getHeight());
    }

    private static class PowerBar extends JComponent {
        private int power; private Color color = Color.BLUE;
        void set(int p, Color c) { power = p; color = c; repaint(); }
        public Dimension getPreferredSize() { return new Dimension(100, Theme.px(14)); }
        public Dimension getMaximumSize() { return new Dimension(Integer.MAX_VALUE, Theme.px(14)); }
        protected void paintComponent(Graphics g) {
            int h = Theme.px(8), y = (getHeight() - h) / 2;
            g.setColor(Theme.CHIP); g.fillRoundRect(0, y, getWidth(), h, h, h);
            g.setColor(color);
            g.fillRoundRect(0, y, Math.max(h, getWidth() * Math.min(power, 20) / 20), h, h, h);
        }
    }
}
```

### A.8 `TopBar.java`: Round tracker and global buttons.

```java
package b5ccg.ui2;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JToggleButton;

/** Title, round tracker (always shows where you are in the turn), initiative, trackers and a few global buttons. */
public class TopBar extends JPanel {
    public final JToggleButton aiSpeed = new JToggleButton("AI: visible pauses");
    public final JButton discards = new JButton("Discards");
    public final JButton log = new JButton("Log");
    public final JButton menu = new JButton("Menu");
    private final JLabel title = new JLabel("BABYLON 5 CCG"), turn = new JLabel(), info = new JLabel(), trackers = new JLabel();
    private final RoundTracker tracker = new RoundTracker();

    public TopBar() {
        super(new FlowLayout(FlowLayout.LEFT, 14, 6));
        setBackground(Theme.PANEL);
        add(title); add(turn); add(tracker); add(info); add(trackers);
        add(aiSpeed); add(discards); add(log); add(menu);
    }

    public void update(ViewModel.Snapshot s) {
        setBorder(BorderFactory.createLineBorder(Theme.LINE));
        title.setFont(Theme.font(20, true)); title.setForeground(Theme.TEXT);
        turn.setFont(Theme.font(14, false)); turn.setForeground(Theme.MUTED); turn.setText("Turn " + s.turn);
        tracker.set(s.round);
        StringBuilder sb = new StringBuilder("Order: ");
        for (int slot = 1; slot <= s.seats.size(); slot++) {
            for (int i = 0; i < s.seats.size(); i++) {
                ViewModel.Seat st = s.seats.get(i);
                if (st.initiativeSlot == slot) {
                    sb.append(slot > 1 ? "  >  " : "").append(i == s.actingSeat ? "[" + st.ambassadorName + "]" : st.ambassadorName);
                }
            }
        }
        info.setFont(Theme.font(14, false)); info.setForeground(Theme.MUTED); info.setText(sb.toString());
        trackers.setFont(Theme.font(14, false)); trackers.setForeground(Theme.MUTED);
        trackers.setText("B5 " + s.b5 + "  Shadow " + s.shadow + "  Vorlon " + s.vorlon);
        Theme.styleButton(aiSpeed, false); Theme.styleButton(discards, false);
        Theme.styleButton(log, false); Theme.styleButton(menu, false);
        revalidate();
    }

    private static class RoundTracker extends JComponent {
        private ViewModel.Round current = ViewModel.Round.READY;
        void set(ViewModel.Round r) { current = r; repaint(); }
        public Dimension getPreferredSize() { return new Dimension(Theme.px(480), Theme.px(32)); }
        protected void paintComponent(Graphics g) {
            ViewModel.Round[] all = ViewModel.Round.values();
            int gap = Theme.px(4), w = (getWidth() - gap * (all.length - 1)) / all.length;
            g.setFont(Theme.font(13, true));
            for (int i = 0; i < all.length; i++) {
                boolean on = all[i] == current;
                g.setColor(on ? Theme.AMBER : Theme.CHIP);
                g.fillRoundRect(i * (w + gap), 0, w, getHeight(), 8, 8);
                g.setColor(on ? Theme.BG : Theme.MUTED);
                String t = all[i].name().charAt(0) + all[i].name().substring(1).toLowerCase();
                g.drawString(t, i * (w + gap) + (w - g.getFontMetrics().stringWidth(t)) / 2, getHeight() / 2 + Theme.px(5));
            }
        }
    }
}
```

### A.9 `ArenaPanel.java`: Conflict, prompt and context action bar.

```java
package b5ccg.ui2;

import java.awt.Color;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

/** Centre of the board: the current conflict, the "what you must do now" prompt, and the context action bar. */
public class ArenaPanel extends JPanel {
    public interface Handler { void action(String actionId); }

    private final JLabel title = new JLabel(), detail = new JLabel(), totals = new JLabel(), prompt = new JLabel(),
        sup = new JLabel(), opp = new JLabel();
    private final JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
    private final Handler handler;
    private ViewModel.Snapshot snap;
    private ViewModel.Card selected;
    private List<ViewModel.ActionOption> selectedOptions;

    public ArenaPanel(Handler handler) {
        this.handler = handler;
        setBackground(Theme.PANEL);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        JPanel promptBox = new JPanel();
        promptBox.setLayout(new BoxLayout(promptBox, BoxLayout.Y_AXIS));
        promptBox.setBackground(Theme.PANEL_DEEP);
        promptBox.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        promptBox.add(prompt); promptBox.add(actions);
        actions.setOpaque(false);
        for (JLabel l : new JLabel[] { title, detail, totals, sup, opp }) l.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        promptBox.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        add(title); add(detail); add(totals); add(sup); add(opp); add(javax.swing.Box.createVerticalGlue()); add(promptBox);
    }

    public void update(ViewModel.Snapshot s) {
        this.snap = s;
        setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Theme.LINE),
            BorderFactory.createEmptyBorder(Theme.px(8), Theme.px(10), Theme.px(8), Theme.px(10))));
        ViewModel.Conflict c = s.conflict;
        title.setFont(Theme.font(18, true)); title.setForeground(Theme.TEXT);
        detail.setFont(Theme.font(13, false)); detail.setForeground(Theme.MUTED);
        totals.setFont(Theme.font(40, true)); totals.setForeground(Theme.AMBER);
        if (c == null) {
            title.setText("No conflict in play"); detail.setText(" "); totals.setText(" "); sup.setText(" "); opp.setText(" ");
        } else {
            title.setText(c.name + "  (" + c.type + ")");
            detail.setText("Declared by " + c.initiator + "  |  Target: " + c.target
                + "  |  Support must be STRICTLY greater than opposition");
            totals.setText("Support " + c.support + "  :  " + c.opposition + " Opposition");
            sup.setText("Supporting: " + join(c.supporters));
            opp.setText("Opposing: " + join(c.opposers));
        }
        sup.setFont(Theme.font(14, false)); sup.setForeground(Theme.TEXT);
        opp.setFont(Theme.font(14, false)); opp.setForeground(Theme.TEXT);
        prompt.setFont(Theme.font(15, true)); prompt.setForeground(Theme.AMBER);
        prompt.setText(s.prompt);
        rebuildActions();
    }

    private static String join(List<String> items) {
        if (items.isEmpty()) return "nobody yet";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < items.size(); i++) { if (i > 0) sb.append(",  "); sb.append(items.get(i)); }
        return sb.toString();
    }

    public void showCardActions(ViewModel.Card card, List<ViewModel.ActionOption> options) {
        this.selected = card;
        this.selectedOptions = options;
        rebuildActions();
    }

    private void rebuildActions() {
        actions.removeAll();
        if (selected != null) {
            JLabel l = new JLabel("Selected: " + selected.name);
            l.setFont(Theme.font(14, true)); l.setForeground(Theme.TEXT);
            actions.add(l);
            for (ViewModel.ActionOption o : selectedOptions) actions.add(button(o));
        }
        if (snap != null) for (ViewModel.ActionOption o : snap.globalActions) actions.add(button(o));
        actions.revalidate();
        actions.repaint();
    }

    private JButton button(final ViewModel.ActionOption o) {
        JButton b = new JButton(o.costLabel.length() > 0 ? o.label + "  -  " + o.costLabel : o.label);
        Theme.styleButton(b, o.enabled && o.id.equals("pass") == false && selected != null);
        b.setEnabled(o.enabled);
        if (!o.enabled) b.setToolTipText(o.disabledReason);
        b.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) { handler.action(o.id); }
        });
        return b;
    }
}
```

### A.10 `LogPanel.java`: Action log.

```java
package b5ccg.ui2;

import javax.swing.BorderFactory;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JPanel;
import javax.swing.JLabel;
import java.awt.BorderLayout;

/** Action log: every action, including each AI action. Newest at the top. */
public class LogPanel extends JPanel {
    private final JTextArea text = new JTextArea();
    private final JLabel heading = new JLabel("ACTION LOG");

    public LogPanel() {
        super(new BorderLayout());
        setBackground(Theme.PANEL);
        text.setEditable(false); text.setLineWrap(true); text.setWrapStyleWord(true);
        text.setBackground(Theme.PANEL); text.setForeground(Theme.TEXT);
        add(heading, BorderLayout.NORTH);
        JScrollPane sp = new JScrollPane(text);
        sp.setBorder(null);
        add(sp, BorderLayout.CENTER);
    }

    public void update(ViewModel.Snapshot s) {
        setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Theme.LINE),
            BorderFactory.createEmptyBorder(Theme.px(8), Theme.px(10), Theme.px(8), Theme.px(10))));
        heading.setFont(Theme.font(16, true)); heading.setForeground(Theme.TEXT);
        text.setFont(Theme.font(13, false));
        StringBuilder sb = new StringBuilder();
        for (int i = s.log.size() - 1; i >= 0; i--) {
            ViewModel.LogEntry e = s.log.get(i);
            sb.append("T").append(e.turn).append(" ").append(e.round).append(": ").append(e.text).append("\n");
        }
        text.setText(sb.toString());
        text.setCaretPosition(0);
    }
}
```

### A.11 `PlayerZone.java`: Your Inner Circle, Supporting, Agenda and hand.

```java
package b5ccg.ui2;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

/** The human's board: Inner Circle | Supporting | Agenda on one row, then the hand. */
public class PlayerZone {
    public final JPanel boardPanel = new JPanel(new GridBagLayout());
    public final JPanel handPanel = new JPanel(new BorderLayout());
    private final CardRow inner = new CardRow(), supporting = new CardRow(), agenda = new CardRow(), hand = new CardRow();
    private final JLabel lInner = new JLabel("INNER CIRCLE"), lSup = new JLabel("SUPPORTING"),
        lAg = new JLabel("AGENDA"), lHand = new JLabel();

    public PlayerZone() {
        boardPanel.setBackground(Theme.PANEL);
        handPanel.setBackground(Theme.PANEL);
        boardPanel.add(group(lInner, inner), gc(0, 4));
        boardPanel.add(group(lSup, supporting), gc(1, 8));
        boardPanel.add(group(lAg, agenda), gc(2, 1));
        handPanel.add(lHand, BorderLayout.NORTH);
        handPanel.add(hand, BorderLayout.CENTER);
    }

    private static JPanel group(JLabel label, CardRow row) {
        JPanel p = new JPanel(new BorderLayout());
        p.setOpaque(false);
        p.add(label, BorderLayout.NORTH);
        p.add(row, BorderLayout.CENTER);
        return p;
    }

    private static GridBagConstraints gc(int x, double weight) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = x; c.weightx = weight; c.weighty = 1; c.fill = GridBagConstraints.BOTH;
        c.insets = new java.awt.Insets(0, 4, 0, 4);
        return c;
    }

    public void update(ViewModel.Seat me, CardPanel.Listener l, String selectedId) {
        for (JLabel x : new JLabel[] { lInner, lSup, lAg, lHand }) { x.setFont(Theme.font(12, true)); x.setForeground(Theme.MUTED); }
        lHand.setText("YOUR HAND (" + me.hand.size() + ")");
        boardPanel.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Theme.LINE),
            BorderFactory.createEmptyBorder(Theme.px(4), Theme.px(6), Theme.px(4), Theme.px(6))));
        handPanel.setBorder(boardPanel.getBorder());
        inner.setCards(me.innerCircle, false, l, selectedId);
        supporting.setCards(me.supporting, false, l, selectedId);
        java.util.List<ViewModel.Card> ag = new java.util.ArrayList<ViewModel.Card>();
        if (me.agenda != null) ag.add(me.agenda);
        agenda.setCards(ag, false, l, selectedId);
        hand.setCards(me.hand, true, l, selectedId);
    }
}
```

### A.12 `StatsPanel.java`: Influence and power essentials.

```java
package b5ccg.ui2;

import java.awt.Component;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

/** The few numbers you always need: influence (available vs applied), power race. Details open on demand. */
public class StatsPanel extends JPanel {
    public final JButton tension = new JButton("Tension and unrest");
    public final JButton discard = new JButton("Your discard pile");
    private final JLabel title = new JLabel(), infl = new JLabel(), power = new JLabel(), race = new JLabel();

    public StatsPanel() {
        setBackground(Theme.PANEL);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(title); add(infl); add(power); add(race); add(Box.createVerticalGlue()); add(tension); add(discard);
    }

    public void update(ViewModel.Snapshot s) {
        ViewModel.Seat me = s.human();
        setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Theme.LINE),
            BorderFactory.createEmptyBorder(Theme.px(8), Theme.px(10), Theme.px(8), Theme.px(10))));
        title.setText("YOU - " + me.race.toUpperCase());
        infl.setText("Influence " + me.rating + "   Available " + me.available() + "   Applied " + me.applied);
        power.setText("Power " + me.power + " / 20   Unrest " + me.unrest);
        StringBuilder sb = new StringBuilder("<html><body style='width:" + Theme.px(290) + "px'>Power race: ");
        for (ViewModel.Seat st : s.seats) sb.append(st.ambassadorName).append(" ").append(st.power).append("&nbsp; ");
        race.setText(sb.append("</body></html>").toString());
        for (JLabel l : new JLabel[] { title, infl, power, race }) {
            l.setFont(Theme.font(l == title ? 16 : 14, l == title)); l.setForeground(Theme.TEXT);
            l.setAlignmentX(Component.LEFT_ALIGNMENT);
        }
        Theme.styleButton(tension, false); Theme.styleButton(discard, false);
        tension.setAlignmentX(Component.LEFT_ALIGNMENT); discard.setAlignmentX(Component.LEFT_ALIGNMENT);
    }
}
```

### A.13 `BoardPanel.java`: The whole board; handles selection and scaling.

```java
package b5ccg.ui2;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/**
 * The whole board. Layout (1920x1080 reference, scales down/up):
 *   top bar | opponent seats (3) | arena (conflict, prompt, actions) | your board | your hand
 *   right column: action log (toggle) and your stats.
 */
public class BoardPanel extends JPanel implements GameFacade.Listener, CardPanel.Listener, ArenaPanel.Handler {
    private final GameFacade game;
    private final TopBar top = new TopBar();
    private final SeatPanel[] seats = new SeatPanel[3];
    private final JPanel seatRow = new JPanel(new GridLayout(1, 3, 8, 0));
    private final ArenaPanel arena = new ArenaPanel(this);
    private final PlayerZone zone = new PlayerZone();
    private final StatsPanel stats = new StatsPanel();
    private final LogPanel log = new LogPanel();
    private String selectedId;

    public BoardPanel(GameFacade game) {
        this.game = game;
        setBackground(Theme.BG);
        setLayout(new GridBagLayout());
        seatRow.setOpaque(false);
        for (int i = 0; i < seats.length; i++) { seats[i] = new SeatPanel(this); seatRow.add(seats[i]); }
        add(top, gc(0, 0, 2, 1, 1, 0));
        add(seatRow, gc(0, 1, 1, 1, 1, 0));
        add(log, gc(1, 1, 1, 2, 0, 1));
        add(arena, gc(0, 2, 1, 1, 1, 1));
        add(zone.boardPanel, gc(0, 3, 1, 1, 1, 0));
        add(stats, gc(1, 3, 1, 2, 0, 0));
        add(zone.handPanel, gc(0, 4, 1, 1, 1, 0));

        top.aiSpeed.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                boolean fast = top.aiSpeed.isSelected();
                top.aiSpeed.setText(fast ? "AI: fast (instant)" : "AI: visible pauses");
                BoardPanel.this.game.setAiSpeed(fast ? ViewModel.AiSpeed.FAST : ViewModel.AiSpeed.VISIBLE);
            }
        });
        top.log.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { log.setVisible(!log.isVisible()); revalidate(); }
        });
        addComponentListener(new ComponentAdapter() {
            public void componentResized(ComponentEvent e) {
                if (Math.abs(rescale() - Theme.scale()) > 0.01f) refresh();
            }
        });
        game.addListener(this);
        refresh();
    }

    private static GridBagConstraints gc(int x, int y, int w, int h, double wx, double wy) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = x; c.gridy = y; c.gridwidth = w; c.gridheight = h; c.weightx = wx; c.weighty = wy;
        c.fill = GridBagConstraints.BOTH; c.insets = new Insets(4, 4, 4, 4);
        return c;
    }

    private float rescale() { return Math.min(getWidth() / 1920f, getHeight() / 1080f); }

    public void changed() {
        if (SwingUtilities.isEventDispatchThread()) refresh();
        else SwingUtilities.invokeLater(new Runnable() { public void run() { refresh(); } });
    }

    public void refresh() {
        if (getWidth() > 0 && getHeight() > 0) Theme.setScale(rescale());
        ViewModel.Snapshot s = game.snapshot();
        top.setPreferredSize(new Dimension(10, Theme.px(52)));
        seatRow.setPreferredSize(new Dimension(10, Theme.px(104)));
        zone.boardPanel.setPreferredSize(new Dimension(10, Theme.px(172)));
        zone.handPanel.setPreferredSize(new Dimension(10, Theme.px(206)));
        log.setPreferredSize(new Dimension(Theme.px(340), 10));
        stats.setPreferredSize(new Dimension(Theme.px(340), 10));
        top.update(s);
        for (int i = 0; i < seats.length; i++) seats[i].update(s.seats.get(i + 1), s.actingSeat == i + 1);
        arena.update(s);
        zone.update(s.human(), this, selectedId);
        stats.update(s);
        log.update(s);
        ViewModel.Card sel = findHumanCard(s, selectedId);
        if (sel == null) selectedId = null;
        arena.showCardActions(sel, sel == null ? null : game.actionsFor(sel.id));
        revalidate();
        repaint();
    }

    private static ViewModel.Card findHumanCard(ViewModel.Snapshot s, String id) {
        if (id == null) return null;
        List<ViewModel.Card> all = new ArrayList<ViewModel.Card>(s.human().hand);
        all.addAll(s.human().innerCircle);
        all.addAll(s.human().supporting);
        if (s.human().agenda != null) all.add(s.human().agenda);
        for (ViewModel.Card c : all) if (c.id.equals(id)) return c;
        return null;
    }

    /** A card was clicked: select it (or deselect on a second click) and show only its legal actions. */
    public void cardClicked(ViewModel.Card card) {
        selectedId = card.id.equals(selectedId) ? null : card.id;
        refresh();
    }

    /** An action button was pressed. The engine does the work; the UI just forwards. */
    public void action(String actionId) {
        String id = selectedId;
        if (!"pass".equals(actionId) && id == null) return;
        selectedId = null;
        game.perform(actionId, "pass".equals(actionId) ? null : id);
    }
}
```

### A.14 `DemoFacade.java`: Fake data for layout work (replace with an engine adapter).

```java
package b5ccg.ui2;

import java.util.ArrayList;
import java.util.List;

/** Fake game data so the layout can be seen and tuned without the engine. Replace with an adapter later. */
public class DemoFacade implements GameFacade {
    private final ViewModel.Snapshot snap = new ViewModel.Snapshot();
    private final List<Listener> listeners = new ArrayList<Listener>();

    public DemoFacade() {
        snap.turn = 4; snap.round = ViewModel.Round.ACTION; snap.actingSeat = 0;
        snap.b5 = 4; snap.shadow = 4; snap.vorlon = 4;
        snap.prompt = "YOUR ACTION: choose a card, or pass. (Round ends when all four players pass in a row.)";
        snap.globalActions.add(new ViewModel.ActionOption("pass", "Pass", "", true, ""));
        ViewModel.Seat me = seat("Jeffrey Sinclair", "Human", 0x4aa3ff, true, 5, 3, 5, 7, 38, 4, 0);
        me.innerCircle.add(card("h1", "char_jeffrey_sinclair", "Jeffrey Sinclair", ViewModel.Kind.AMBASSADOR, "D5 I3 L4"));
        ViewModel.Card iva = card("h2", "char_susan_ivanova", "Susan Ivanova", ViewModel.Kind.CHARACTER, "rotated");
        iva.rotated = true;
        me.innerCircle.add(iva);
        me.innerCircle.add(card("h3", "char_michael_garibaldi", "Michael Garibaldi", ViewModel.Kind.CHARACTER, "I5"));
        me.innerCircle.add(card("h4", "char_stephen_franklin", "Stephen Franklin", ViewModel.Kind.CHARACTER, "D3"));
        me.supporting.add(card("h5", "loc_earth", "Earth", ViewModel.Kind.LOCATION, "Homeworld"));
        me.supporting.add(card("h6", "loc_mars_colony", "Mars Colony", ViewModel.Kind.LOCATION, "damaged"));
        me.supporting.add(card("h7", "fleet_deep_space_human", "Deep Space Fleet", ViewModel.Kind.FLEET, "led by Ivanova"));
        me.supporting.add(card("h8", "char_lyta_alexander", "Lyta Alexander", ViewModel.Kind.CHARACTER, "Supporting"));
        me.agenda = card("h9", "agenda_alliance_of_races", "Alliance of Races", ViewModel.Kind.AGENDA, "in play");
        me.hand.add(card("c1", "char_talia_winters", "Talia Winters", ViewModel.Kind.CHARACTER, "Cost 3"));
        me.hand.add(card("c2", "char_miagi_hidoshi", "Miagi Hidoshi", ViewModel.Kind.CHARACTER, "Cost 2"));
        me.hand.add(card("c3", "conf_test_their_mettle", "Test Their Mettle", ViewModel.Kind.CONFLICT, "Next turn"));
        me.hand.add(card("c4", "event_popular_support", "Popular Support", ViewModel.Kind.EVENT, "Action"));
        me.hand.add(card("c5", "event_level_the_playing_field", "Level the Playing Field", ViewModel.Kind.EVENT, "Action"));
        me.hand.add(card("c6", "enh_upgraded_defenses", "Upgraded Defenses", ViewModel.Kind.ENHANCEMENT, "Needs target"));
        me.hand.add(card("c7", "conf_limited_strike", "Limited Strike", ViewModel.Kind.CONFLICT, "Next turn"));
        snap.seats.add(me);
        snap.seats.add(opponent("Delenn", "Minbari", 0xb58cff, 4, 5, 5, 3, "Lennier", "Minbar", "Servants of Order"));
        snap.seats.add(opponent("Londo Mollari", "Centauri", 0xe6c34a, 3, 6, 4, 1, "Vir Cotto", "Centauri Prime", "Knowledge is Power"));
        snap.seats.add(opponent("G'Kar", "Narn", 0xf07a3c, 1, 5, 5, 2, "Ko'Dath", "Narn Homeworld", "Revenge"));
        ViewModel.Conflict c = new ViewModel.Conflict();
        c.name = "Border Raid"; c.type = "Military"; c.initiator = "G'Kar (Narn)"; c.target = "Human Mars Colony";
        c.support = 7; c.opposition = 6;
        c.supporters.add("Narn Deep Space Fleet (4)"); c.supporters.add("Narn Colonial Fleet (3)");
        c.opposers.add("Human Deep Space Fleet (6), led by Ivanova");
        snap.conflict = c;
        log(ViewModel.Round.READY, "Initiative set: G'Kar, You, Londo, Delenn");
        log(ViewModel.Round.CONFLICT, "G'Kar declares Border Raid on Human");
        log(ViewModel.Round.ACTION, "Delenn builds influence (+1)");
        log(ViewModel.Round.ACTION, "Londo sponsors Vir Cotto (-3 INF)");
        log(ViewModel.Round.ACTION, "G'Kar passes");
    }

    private static ViewModel.Card card(String id, String cardId, String name, ViewModel.Kind k, String sub) {
        return new ViewModel.Card(id, cardId, name, k, sub);
    }

    private static ViewModel.Seat seat(String amb, String race, int rgb, boolean human, int rating, int applied,
                                       int power, int hand, int deck, int slot, int tension) {
        ViewModel.Seat s = new ViewModel.Seat();
        s.ambassadorName = amb; s.race = race; s.colorRgb = rgb; s.human = human; s.rating = rating; s.applied = applied;
        s.power = power; s.handCount = hand; s.deckCount = deck; s.initiativeSlot = slot; s.tensionToHuman = tension; s.unrest = 1;
        return s;
    }

    private ViewModel.Seat opponent(String amb, String race, int rgb, int slot, int power, int hand, int tension,
                                    String assistant, String home, String agenda) {
        ViewModel.Seat s = seat(amb, race, rgb, false, 4, 0, power, hand, 41, slot, tension);
        s.innerCircle.add(card(race + "1", "", amb, ViewModel.Kind.AMBASSADOR, "Ambassador"));
        s.innerCircle.add(card(race + "2", "", assistant, ViewModel.Kind.CHARACTER, "Assistant"));
        s.supporting.add(card(race + "3", "", home, ViewModel.Kind.LOCATION, "Homeworld"));
        s.agenda = card(race + "4", "", agenda, ViewModel.Kind.AGENDA, "in play");
        return s;
    }

    private void log(ViewModel.Round r, String text) { snap.log.add(new ViewModel.LogEntry(snap.turn, r, text)); }

    public ViewModel.Snapshot snapshot() { return snap; }

    public List<ViewModel.ActionOption> actionsFor(String id) {
        List<ViewModel.ActionOption> out = new ArrayList<ViewModel.ActionOption>();
        for (ViewModel.Card c : snap.human().hand) {
            if (c.id.equals(id)) {
                if (c.kind == ViewModel.Kind.CHARACTER) {
                    out.add(new ViewModel.ActionOption("sponsor", "Sponsor", "3 INF", true, ""));
                } else {
                    out.add(new ViewModel.ActionOption("play", "Play", "", false, "Not legal in this round"));
                }
            }
        }
        for (ViewModel.Card c : snap.human().innerCircle) {
            if (c.id.equals(id)) {
                out.add(new ViewModel.ActionOption("build", "Build influence", "3 INF", true, ""));
                out.add(new ViewModel.ActionOption("heal", "Heal", "", c.rotated == false, "Card is rotated"));
            }
        }
        return out;
    }

    public void perform(String actionId, String cardId) {
        log(ViewModel.Round.ACTION, "You: " + actionId + (cardId == null ? "" : " (" + cardId + ")"));
        fire();
    }

    public void setAiSpeed(ViewModel.AiSpeed speed) { log(snap.round, "AI speed set to " + speed); fire(); }
    public void addListener(Listener l) { listeners.add(l); }
    private void fire() { for (Listener l : listeners) l.changed(); }
}
```

### A.15 `DemoMain.java`: Runs the demo window.

```java
package b5ccg.ui2;

import java.awt.Dimension;
import java.awt.Toolkit;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/** Run this to see the new board with fake data: java -cp out b5ccg.ui2.DemoMain */
public class DemoMain {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                JFrame f = new JFrame("Babylon 5 CCG");
                f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                f.setContentPane(new BoardPanel(new DemoFacade()));
                Dimension s = Toolkit.getDefaultToolkit().getScreenSize();
                f.setSize(Math.min(1920, s.width), Math.min(1080, s.height - 40));
                f.setMinimumSize(new Dimension(1100, 640));
                f.setLocationRelativeTo(null);
                f.setVisible(true);
            }
        });
    }
}
```

### A.16 `RenderCheck.java`: Headless PNG render for layout checks.

```java
package b5ccg.ui2;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.JPanel;

/** Headless layout check: renders the board to PNG files at two sizes. java -Djava.awt.headless=true b5ccg.ui2.RenderCheck */
public class RenderCheck {
    public static void main(String[] args) throws Exception {
        int[][] sizes = { { 1920, 1080 }, { 1366, 768 } };
        for (int i = 0; i < sizes.length; i++) {
            GameFacade demo = new DemoFacade();
            JPanel p = new BoardPanel(demo);
            p.setSize(sizes[i][0], sizes[i][1]);
            layoutAll(p);
            ((BoardPanel) p).refresh();
            layoutAll(p);
            BufferedImage img = new BufferedImage(sizes[i][0], sizes[i][1], BufferedImage.TYPE_INT_RGB);
            Graphics2D g = img.createGraphics();
            p.paint(g);
            g.dispose();
            ImageIO.write(img, "png", new File("board-" + sizes[i][0] + "x" + sizes[i][1] + ".png"));
            if (i == 0) {   // second shot: a hand card selected, to check the context action bar
                ((BoardPanel) p).cardClicked(((DemoFacade) demo).snapshot().human().hand.get(0));
                layoutAll(p);
                BufferedImage img2 = new BufferedImage(sizes[i][0], sizes[i][1], BufferedImage.TYPE_INT_RGB);
                Graphics2D g2 = img2.createGraphics();
                p.paint(g2);
                g2.dispose();
                ImageIO.write(img2, "png", new File("board-selected.png"));
            }
        }
    }

    private static void layoutAll(java.awt.Component c) {
        c.doLayout();
        if (c instanceof java.awt.Container) {
            for (java.awt.Component k : ((java.awt.Container) c).getComponents()) layoutAll(k);
        }
    }
}
```


## Appendix B: How the visual mockup maps to the scaffold

The rendered mockup (link in the header) uses the same regions, colours and sample data as `DemoFacade`. Where they differ, the mockup is a design intent: the scaffold draws plain Swing equivalents (for example, round chips in the top bar and a text list in the log).
