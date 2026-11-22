---
_proposal: true
_status: "candidate"
_authority: "BABYLON5_CCG_RULEBOOK.md"
_authority_note: "This proposal self-declares the rulebook as its primary source; it argues an interpretation and carries no authoritative data of its own."
_markers_added: "2026-11-06, B5-0236"
---
# Babylon 5 CCG: Game Loop Clarification and Implementation Specification

| Field | Value |
|---|---|
| **Title** | Babylon 5 CCG: Correct Game Loop (Setup, Turn Structure, Victory) |
| **Author** | Claude (Anthropic, Claude Sonnet 5.5) |
| **Version** | 1.0 |
| **Date** | 2026-10-24 |
| **Status** | Proposal, ready for implementation by an LLM coding agent |
| **Primary source** | `BABYLON5_CCG_RULEBOOK.md` (rulebook v1.3, plus Severed Dreams / Wheel of Fire clarifications) |
| **Card pool** | Only the cards in `premiere-starter-decks.json` (Premiere/Deluxe 3rd edition starter decks) |
| **Audience** | An implementing LLM first, then the human tester |
| **Companion output** | None. This document is self-contained. |

---

## 0. How to read this document

1. This document defines **only the game loop**: setup, rounds, steps, turn order, the action catalogue (preconditions, costs, effects), conflict and combat resolution, the draw round, elimination, surrender and victory. It does **not** define individual card effects. Card effects plug into the loop through the hooks in section 14.
2. The keywords **MUST**, **MUST NOT**, **SHOULD**, **MAY** are normative. Anything marked **[GUESS]** is a place where the rulebook is silent or ambiguous and this document picks a default. Every guess is collected in section 19 so the human can overrule it.
3. Rule references look like `[RB: Draw Round]`. They name the rulebook section that supports the statement.
4. If this document and the rulebook ever disagree, **the rulebook wins**, except that the scope exclusions in section 1.3 apply. Report the conflict instead of silently picking one. If a card's printed text conflicts with a general rule here, the **card text wins** [RB: Rules of Precedence], except for the rules governing how an ambassador can leave play.
5. **Do not invent rules.** If a situation is not covered here or in the rulebook, stop, record it in an `OPEN_QUESTIONS` log, and use the stated default. Never improvise a rule and present it as official.

---

## 1. Scope and authority

### 1.1 Purpose

An earlier implementation contains hallucinated rules and a wrong game loop. The goal of this specification is that a fresh implementation follows the real rules of the game, in the real order, with the real costs. Section 3 lists the known and likely deviations to remove.

### 1.2 Fixed parameters of this build

| Parameter | Value |
|---|---|
| Edition / rules | Babylon 5 CCG, 3rd edition (Deluxe) rules, rulebook v1.3 |
| Players | **Exactly 4**, always |
| Seats | Human (a real person) plays **Human** (Earth Alliance). **Centauri, Minbari, Narn** are computer players. |
| Decks | The four fixed starter decks in `premiere-starter-decks.json`. No deckbuilding. |
| Starting hand | Fixed procedure in section 5 (4 cards, includes the Starting Ambassador) |
| Races in play | Human, Centauri, Minbari, Narn |
| Future | More players/decks later, only after this loop is proven. Do not hard-code "4" in places where a constant `PLAYER_COUNT` is trivially usable, but do not build features for other counts now. |

### 1.3 Explicitly OUT of scope (do not implement; leave clearly-marked stubs only)

- League of Non-Aligned Worlds, Alternate Factions, Dual Races, Civil War, Captured-Location rules beyond war conflicts, Drakh, Interstellar Alliance, Psi Corps expansion rules, Kha'Ri.
- "Fast and loose" play and timing-dispute procedures [RB: Playing Fast and Loose].
- The optional "Power & Victory" rule.
- Mercenary bidding: implement `MERCENARY_PHASE` as a no-op hook (no starter-deck card needs it). The action "Offer Influence to a Mercenary" MUST NOT appear in the legal action list while no mercenary card exists.
- Contingency cards: **none exist in the starter decks.** Implement the action as a stub that is never legal. Do not build contingency timing logic now.
- Tournament rules.

### 1.4 Still IN scope (needed by cards in the decks)

- Shadow, Vorlon and Babylon 5 influence tracks (cards such as `event_contact_with_vorlons`, `event_support_babylon5`, `enh_prophecy`, `agenda_servants_of_order` use them), and the Shadow War victory shift.
- Marks (Strife, Vorlon, Shadow, Destiny, etc.) as data on cards, including the rule that a faction cannot hold both Shadow and Vorlon marks.
- Tension (race to race), unrest (per faction), states (war, alliance, trade pact), war conflicts.
- Unconditional surrender.

---

## 2. Terminology and data model

### 2.1 Zones per player

`deck` (ordered), `hand`, `discard` (face up, public), `inPlay`, `removedFromGame`.

`inPlay` is divided into:

- **Inner Circle** (ordered list): always contains the Ambassador. Other characters join by being **promoted**.
- **Supporting row**: sponsored characters (not yet promoted), groups, fleets, locations. Enhancements and aftermaths attach to the card they modify (or to the faction / the game if global).
- **Agenda slot**: at most 1 (face up or face down).

### 2.2 Card attributes needed by the loop

For every card: `id`, `type` (character, group, fleet, location, enhancement, event, agenda, conflict, aftermath; contingency unused), `raceType` (race name or neutral/none), `influenceCost` (nullable: "no printed cost" is **undefined, not zero** [RB: Cards With No Printed Cost]), `abilities {diplomacy, intrigue, psi, leadership, military}` (missing = 0), `marks`, `limited/unique/multiple`, `traits` (e.g. Starting Ambassador, Ambassador's Assistant, Homeworld), and for conflicts/aftermaths: `conflictType` (Military, Diplomatic, Intrigue, Psi) and play conditions.

Card text effects are data/code attached through hooks (section 14). The loop MUST NOT hard-code any specific card's effect.

> **Data dependency.** `premiere-starter-decks.json` provides only `{deck, id, count}`. Costs, abilities, types, conflict types and effect text must come from the project's card database. If a required attribute is missing from it, the implementer MUST log `MISSING_CARD_DATA(id, field)` and MUST NOT invent a value.

### 2.3 Per-card dynamic state

`ready/rotated` (a card is **Ready** only if face up AND not rotated; a neutralized card counts as ready only for healing and for effects that say so [RB: Glossary, Ready]), `faceUp/neutralized`, `damage` (normal tokens), `severeDamage`, `marks`, `attachments[]`, `sustaining` (bool), `leadingFleet` / `ledBy` links, `participantInConflict` info (section 9.5).

### 2.4 Global state

```
turnNumber
round            ∈ {READY, CONFLICT, ACTION, RESOLUTION, DRAW}
step             (per round)
initiativeOrder  : ordered list of players, lowest initiative FIRST (fixed for the whole turn)
influence[p]     : { rating, applied }       // available = rating - applied
influenceB5, influenceShadow, influenceVorlon  // each starts at 4
tension[a][b]    : 1..5   // a's tension toward b (directional)
unrest[p]        : 1..5
states           : set of (race,race,kind) e.g. WAR, ALLIANCE, TRADE_PACT
conflictsThisTurn: ordered list of conflict objects
shadowWarActive  : bool
activePlayers    : players not eliminated / not surrendered
```

Rating floor for a faction is **3** [RB: Set Influence Tokens]. Tension and unrest are clamped to 1..5.

---

## 3. Known and likely deviations from the real rules (remove these)

Each row is something an LLM commonly gets wrong for this game. The first block is the **confirmed** bug.

### 3.1 Confirmed setup bug

The faulty implementation used this setup order, which is **wrong**:

1. Ambassador in play (correct)
2. Homeworld placed in play (**WRONG**)
3. Starting fleet placed in play (**WRONG**)
4. Agenda installed (**WRONG**)
5. Assistant seated (**WRONG**)
6. Draw 4 cards as the starting hand (**WRONG**)

The real setup (section 5) is: the player **selects** a 4-card starting hand (one Starting Ambassador plus three other cards of three different types), the ambassador is played, nothing else starts in play, and the faction "begins the game with no fleets under its direct control" [RB: Fleet Cards]. Homeworlds, fleets, agendas and the Ambassador's Assistant all enter play only by being **sponsored** during the Action round like any other card (cost, rotation of an Inner Circle character, one action each). There is **no** separate "draw 4" step: the 4-card hand already contains the ambassador, so after it is played the opening hand is **3 cards**.

### 3.2 Likely traps (verify the implementation against each)

| # | Wrong behavior to look for | Correct behavior |
|---|---|---|
| T1 | Turn has a separate "Aftermath round" with its own global window | Aftermath cards are played inside the **Resolution round**, once per conflict, immediately after that conflict resolves (section 11). The rulebook overview lists "AFTERMATH" as a round name, but the detailed rules place it as Step 2 of each conflict's resolution. |
| T2 | Players act simultaneously in the Action round, or the player with the **highest** initiative acts first | Action round is strictly alternating, **lowest initiative first**, one action per visit. |
| T3 | Action round ends when every player has passed once (any order) or when a timer ends | Ends immediately when passes occur **consecutively** by all active players. Any non-pass action resets the count. A player who passed may act later if the round has not ended. |
| T4 | Influence is a permanent spend, or a per-turn mana pool that refills with a different amount | Influence is **applied** (moved to the applied area) and **all restored** in Ready step 2. Only **gains/losses** change the Influence Rating. |
| T5 | Players draw several cards each turn up to a hand size | Draw round: discard any number, draw **1 free** card, then optionally buy **1 extra card per 3 influence applied**. No hand limit is in the rules. |
| T6 | Initiative order highest-first or random each round | Computed **once per turn** (Ready step 3), lowest Influence Rating first; ties broken by ambassador Diplomacy, then Intrigue, Psi, Leadership (higher acts **later**), then random. |
| T7 | Conflicts are declared by spending influence on a conflict card | A conflict **card** is declared face down at no influence cost unless the card says so. Agenda conflicts apply influence on the agenda. War conflicts cost nothing. One conflict per faction per turn. |
| T8 | A conflict is resolved immediately after being played | Conflicts are declared and revealed in the Conflict round, supported/opposed/attacked during the Action round, and **resolved in the Resolution round** in initiative order of their initiators. |
| T9 | Conflict wins on ties, or on "greater than or equal" | Support must **strictly exceed** opposition. Equal means the initiator **lost**. |
| T10 | Neutralized cards are discarded immediately | Neutralized **Supporting** cards are discarded in **Draw round step 1**. Neutralized **Inner Circle** cards stay (flipped). A card neutralized this turn cannot take further actions this turn. |
| T11 | Ambassador can be discarded, demoted or killed | Never, except by an explicit "Replace" effect. If the ambassador is the only Inner Circle card and the deck is empty at draw time, the player **loses**. |
| T12 | Standard victory checked at any moment | Victory is checked in **Draw round step 5** (plus elimination/surrender wins as they happen). |
| T13 | Sponsoring needs no rotation, or any character may sponsor | Only a **ready, unneutralized Inner Circle** character may rotate to sponsor. |
| T14 | Promotion costs the printed cost only | Cost = printed cost (doubled for another race's character) **plus 1 per character already in the Inner Circle (the ambassador counts)**. |
| T15 | Ready round skipped entirely on turn 1 | Turn 1 effectively has nothing to ready/restore, but **initiative must still be determined**. Play then begins at the Conflict round. |
| T16 | Deck-out reshuffles the discard pile | **No reshuffle.** If a player must draw and the deck is empty, they discard 1 non-ambassador Inner Circle character instead; if none, they lose. |
| T17 | Attacks hurt only the target | **Both** attacker and target take damage equal to the other's current rating in the ability used (plus Strife bonuses). |
| T18 | Characters can use Military | Characters have no Military. They add **Leadership** to a fleet by leading it. |

---

## 4. Round and step map (authoritative)

```
TURN n:
  READY       step 1 Ready cards
              step 2 Restore influence
              step 3 Determine initiative
  CONFLICT    step 1 Declare conflicts (initiative order, face down)
              step 2 Reveal and initiate conflicts (details/targets declared)
  ACTION      repeated alternating actions (initiative order) until all active players pass consecutively
              [mercenary phase: no-op in this build]
              [end-of-action-round effects: ambassador full heal check]
  RESOLUTION  for each conflict, in initiative order of the initiator:
                step 1 Resolve the conflict
                step 2 Aftermath window (initiative order, one aftermath or pass, until all pass consecutively)
                step 3 Discard conflict card and "discard after play" aftermaths
  DRAW        step 1 Discard neutralized Supporting cards
              step 2 Discard any cards from hand (unconditional surrender may be declared here)
              step 3 Draw 1 free card (deck-out rule)
              step 4 Buy more cards (1 per 3 influence applied)
              step 5 Check victory
  -> end of turn: "until end of turn" effects expire; next turn begins at READY.
```

All players take part in every round. Within the Ready, Conflict-declaration and Draw rounds, "simultaneous" is implemented as sequential-by-initiative with **no information leakage** (section 15.3).

Turn 1 begins with the full structure above. READY steps 1 and 2 are trivially empty, step 3 computes initiative, and play proceeds to CONFLICT [RB: Beginning Play].

---

## 5. Game setup (exact procedure)

### 5.1 Inputs

Four decks from `premiere-starter-decks.json`: `HUMAN`, `CENTAURI`, `MINBARI`, `NARN`. Expand each `{id, count}` into `count` physical card instances. Each deck has 50 cards. Each deck contains exactly one Starting Ambassador (see the table below).

| Race | Starting Ambassador (`id`) |
|---|---|
| Human (Earth Alliance) | `char_jeffrey_sinclair` |
| Centauri | `char_londo_mollari` |
| Minbari | `char_delenn` |
| Narn | `char_gkar` |

A card designated Starting Ambassador cannot be sponsored by anyone [RB: Your Starting Ambassador].

### 5.2 Procedure

```
for each player p:
    1. Choose starting hand H (4 cards) from p's deck:
         - exactly 1 card = p's Starting Ambassador
         - 3 other cards; no two of these 3 may share a card type
           (e.g. at most one character, one fleet, one agenda, ...)    [RB: Your Starting Hand]
       Remove H from the deck.
    2. Shuffle the remaining deck. (The "opponent cuts" step has no software equivalent: skip it.)
    3. Place the Starting Ambassador face up and ready in the Inner Circle.
       The hand is now the other 3 cards.
create status tracker:
    4. influence rating = 4, applied = 0, for every player
    5. influenceB5 = influenceShadow = influenceVorlon = 4
    6. unrest[p] = 1 for every player
    7. tension (directional, a toward b):
         Narn<->Centauri = 4 (both directions)
         Human<->Centauri = 1 (both directions)
         Human<->Minbari = 3 (both directions)
         all other pairs = 2 (both directions)
    8. states = {} ; shadowWarActive = false ; turnNumber = 1
begin turn 1 at READY (initiative step) then CONFLICT.   [RB: Beginning Play]
```

### 5.3 Things that MUST NOT happen at setup

- No Homeworld/location, fleet, agenda, group, enhancement or assistant is placed in play automatically.
- No additional cards are drawn.
- The Ambassador's Assistant is a **normal character card** in the deck. It is not seated at setup. Code that assumes the assistant exists in play (for example the ambassador bonus ability) MUST handle "assistant not in play".
- No influence is applied at setup.

### 5.4 Choosing the starting hand

- **Human player**: UI presents the legal choices and enforces the "3 different types" rule with the ambassador pre-selected.
- **Computer players**: deterministic **[GUESS]** policy `chooseStartingHand(deck)`: the Starting Ambassador, plus one character (not the ambassador), one agenda, one fleet or location or group, preferring the cheapest influence cost within each type; ties broken by card id alphabetical. The policy must always return a legal hand. Provide a validator `isLegalStartingHand(hand)` used for both human and computer hands.
- The rule text says the three other cards "may not be of the same type". This spec interprets that as **pairwise different types** among the three [GUESS], matching the rulebook's example of one character, one fleet and one agenda.

---

## 6. READY round

```
READY:
  step 1: for every card in play: if rotated AND NOT marked "sustaining" -> set ready.
          (Neutralized cards stay neutralized; readying does not flip them.)
  step 2: for every player: applied := 0  (all applied influence restored; available = rating)
  step 3: compute initiativeOrder and store it for the whole turn.
```

Notes:

- **Sustained actions** [RB: Sustained Actions]: a card MAY remain rotated into the next turn if it is continuing an action that has no cost besides rotating and gives a bonus to another card (typically a character leading a fleet, or the assistant bonus). A sustaining card is **not** readied in step 1, and the bonus it provides **does not lapse** across the turn boundary. The loop MUST give the player the option (a flag `sustaining` set when the action is taken, cleared when the player releases it or when the effect ends).
- **Initiative (step 3)** [RB: Determine Initiative]:
  1. Sort players by Influence Rating ascending. The lowest acts **first** in every round of this turn; the highest acts **last**.
  2. Tie: the player whose ambassador has the **higher Diplomacy** is later in order; further ties: Intrigue, then Psi, then Leadership.
  3. Still tied: random (use a seeded RNG recorded in the game log).
  4. Ambassador abilities used for the comparison are the ambassador's **current modified** abilities at the moment of step 3 **[GUESS]** (the rulebook says "abilities of their ambassadors").
- Initiative is **not recomputed** mid-turn even if Influence Ratings change.

---

## 7. CONFLICT round

### 7.1 Step 1: Declare conflicts

```
for p in initiativeOrder (lowest first):
    p may declare AT MOST ONE conflict this turn, choosing one of:
      (a) play a Conflict card from hand FACE DOWN
          - no influence applied unless the card says otherwise        [GUESS: card data decides]
          - race-restricted conflicts only by that race
      (b) initiate an agenda-based conflict using the faction's agenda
          - apply the influence the agenda requires; place it on the agenda (visible to all)
      (c) declare a WAR CONFLICT (free; requires the player's race to be at war with another race);
          counts as the player's conflict for the turn
    or decline.
```

- One conflict per faction per turn **even if** several sources are available [RB: Conflict Cards; Agenda Cards]. Some cards may allow more. Such cards are hook-driven.
- Face-down conflict cards are hidden information. Other players see **that** a conflict was declared, not which card. Agenda and war conflicts are public immediately.
- A conflict card that is Unique, or Limited and already declared/in play by someone else, is handled by the **Limited** rule: if two players initiate the same Limited conflict in the same turn, the extra copy is discarded [RB: Glossary, Limited].

### 7.2 Step 2: Reveal and initiate

```
after every player has decided:
  reveal all face-down conflicts
  for each conflict in declaration order (= initiative order of declarers):
      the initiator declares required details: targets, chosen type options, etc.
      legal-target rule: the target must exist in play, or the card cannot be played at all  [RB: Legal Targets]
      the conflict becomes INITIATED and is added to conflictsThisTurn
```

- If a conflict card is revealed but its required target cannot be legally declared, treat the conflict as **canceled** and discard the card **[GUESS]** (no rulebook text covers a card revealed with no legal target, since the rules say it must not be played).
- Conflict type (Diplomatic, Intrigue, Military, Psi) comes from the card. A **war conflict** is a Military conflict [RB: War].
- A conflict that does not resolve on the turn it was initiated is **canceled** unless the card says it continues [RB: Glossary, Canceled].

### 7.3 War conflict details

- Targets either the opposing **race** (at war) or a specific **location** controlled by a faction of that race.
- Resolved in the Resolution round like any conflict (section 11). Capturing a location and the uncontested-race effect are described in section 13.4.

---

## 8. ACTION round

### 8.1 Turn-taking algorithm

```
consecutivePasses = 0
idx = 0
loop:
    p = initiativeOrder[idx % len(activeInOrder)]   // skip players who are out of the game
    action = chooseAction(p, legalActions(p))       // pass is always legal
    if action == PASS:
        consecutivePasses += 1
    else:
        execute(action)
        consecutivePasses = 0
    if consecutivePasses == len(activePlayers):     // everybody passed in a row
        break
    idx += 1
end loop
[mercenary phase: no-op]
[end-of-action-round effects: ambassador full heal (section 8.4)]
```

Rules:

- A player takes **exactly one action per visit**. After a player passes, they are still visited again later (a pass is not permanent) unless the round has ended [RB: The Action Round].
- Triggered effects and "free" effects are **not actions** and do not consume the player's visit or reset the pass count [RB: Triggered Effects]. Cards effects that explicitly say they are played "along with another action" ride on that action.
- An action is "anything that requires you to play or rotate a card, or to apply influence".
- Performing an action that requires a card to rotate **requires that card to be Ready** (face up, not rotated) unless the card says otherwise.
- UI convenience: if a player has no legal action besides pass, the engine MAY auto-pass but MUST still count it as a pass in order.

### 8.2 Action catalogue

For each action: **Preconditions → Cost → Effect**.

#### A1. Sponsor a Supporting Card

- **Pre**: a Ready, unneutralized **Inner Circle** character to rotate; a card in hand of type Character, Enhancement, Group, Location or Fleet that is legal to play (race restrictions, Limited/Unique, valid target for enhancements); enough available influence.
- **Cost**: apply influence equal to the printed influence cost. Character loyal to a **different race** costs **double**. Neutral characters cost normal. Cost modifiers come only from cards (including the assistant, A1-assistant below).
- **Effect**: rotate the sponsor; move the card into the Supporting row (enhancements attach to their target instead); it is **Ready and can act the same turn**.
- Restrictions:
  - Race-restricted cards (race name in card type) can only be played by that race. Restricted **enhancements** require a sponsor of that race and a target of that race [RB: Sponsor a Supporting Card].
  - Fleets and groups, locations and non-Ambassador characters are Limited unless "Multiple"; fleets are Limited only **within the same race**.
  - Each race may have only **one Homeworld** in play [RB: Additional Rules and Clarifications].
  - A card with **no printed cost** has an undefined cost; it cannot be paid by "apply X influence" effects that refer to cost (section 2.2).
- **Assistant discount**: the player may rotate their Ambassador's Assistant (ready, unneutralized) to let the ambassador apply **1 influence less** when sponsoring a card **later that turn**, or to give the ambassador +1 Diplomacy, Intrigue and Leadership while the assistant stays rotated (sustainable) [RB: Your Ambassador's Assistant]. The assistant is bound to its own ambassador.

#### A2. Promote a Supporting Character to the Inner Circle

- **Pre**: a Ready Inner Circle character to rotate; a **Ready** (face up, not rotated), unneutralized Supporting **character** (not group/fleet/location); no "cannot be promoted" restriction on it.
- **Cost**: printed cost (doubled if loyal to another race) **+ 1 for each character already in the Inner Circle** (the ambassador counts). Example from the rulebook: ambassador plus one other in the Inner Circle, promoting a cost-3 character costs 5. Sponsor discounts do **not** reduce promotion cost unless the card says so.
- **Effect**: rotate the promoter; move the target into the Inner Circle row. The target's own ready/rotated state is unchanged.

#### A3. Rotate to Build Influence

- **Pre**: faction Influence Rating **≤ 9**; a Ready Inner Circle character to rotate.
- **Cost**: apply 3 influence.
- **Effect**: rotate the character; Influence Rating **+1** and the new influence token is **immediately available**. This is a protected action, not an influence "gain" [RB: Influence Changes].
- Rating ≥ 10: the action is illegal.

#### A4. Use an Effect That Requires Rotating a Card

- **Pre/Cost/Effect**: defined by the card. The loop only guarantees: the card is Ready, the effect's cost is paid, the card rotates.

#### A5. Lead a Fleet

- **Pre**: a Ready character with Leadership > 0; one of the faction's fleets that has no leader. A fleet can have **one leader at a time**.
- **Effect**: rotate the character; the fleet's Military is increased by the character's Leadership **while the character leads it** (the character may sustain). If the fleet is neutralized, its leader is **automatically neutralized** (flipped, no severe damage).

#### A6. Support or Oppose a Conflict

- **Pre**: a conflict has been initiated this turn; a Ready, unneutralized card with a **non-zero** rating in the conflict's ability type (Diplomacy for Diplomatic, Intrigue for Intrigue, Psi for Psi, Military for Military). Characters cannot use Military directly. Locations only act on conflicts that target them (usually to oppose). The card must also satisfy any restriction on the conflict (for example, a race restriction).
- **Effect**: rotate the card; it becomes a **Participant** in that conflict. The ability used is recorded (needed for attacks). **Support** adds the card's current rating to the support total, **Oppose** adds to the opposition total.
- Any player may support or oppose any conflict, including someone else's. For "any player may be supported" conflicts, each faction supports sides and **no opposition is allowed** (section 11.2).
- The final totals use **current** values at resolution (post-damage, post-modifiers), not the value at rotation time.

#### A7. Attack a Conflict Participant

- **Pre**:
  1. The target is a card that has **already rotated this conflict to support, oppose, or attack** (a character who only led a participant fleet is **not** a legal target).
  2. The target is not neutralized and not in the attacker's own faction.
  3. The attacker is Ready, unneutralized, and has a **non-zero** rating in the **same ability the target applied** in that conflict (the attacker's rating in that ability must be > 0).
  4. The attacker must be **eligible to become a participant** in that conflict (for example, a race-restricted conflict).
- **Effect**: rotate the attacker; it becomes a Participant. Resolve damage simultaneously (section 9).

#### A8. Play an Event

- **Pre**: an event card in hand with a legal target and satisfied requirements.
- **Effect**: as the card says, immediately. Modifiers to other cards last **until end of turn** unless the card says otherwise. Then the card is discarded (to its owner's discard pile) when the effect has expired.
- Some events are played "along with another action". Those do not consume an extra visit.

#### A9. Play a Contingency

- Stub. Never legal in this build (none in the decks).

#### A10. Agenda actions (Discard, Replace, Reveal, Sponsor)

- Only **one** agenda may be in play.
- **Sponsor an agenda** (none in play): rotate a Ready Inner Circle character, pay the agenda's cost, place it **face up or face down** (hidden agenda; no effect until revealed).
- **Reveal a hidden agenda**: an action; effect begins immediately. If it could not have been legally sponsored at that moment, it is discarded instead.
- **Discard the current agenda**: an action.
- **Replace** (rotate a Ready Inner Circle character): the old agenda is **removed from the game**, the new one comes from hand. Major agendas cannot be discarded and can only be replaced by another Major agenda. Having a Major agenda in play makes the player **ineligible for a Standard victory** [RB: Agenda Cards].
- When an agenda leaves play, bonuses granted "while" it is in play expire. Bonuses that occur "when" a condition is met are permanent. If the agenda was the source of a mark, a character must purge a mark of that type [RB: Marks; Bonuses and Blanking].

#### A11. Heal a Character

- **Face-up ready character**: rotate it to remove **all** damage tokens.
- **Neutralized Inner Circle card** that is ready (for healing purposes): rotate to remove **one severe damage token**, or if it has none left, flip it face up (remove any remaining normal damage).
- No other neutralized card may normally heal.
- See section 8.4 for the ambassador full-heal rule.

#### A12. Repair a Fleet or Location

- **Pre**: a **non-neutralized** damaged fleet or location that is Ready.
- **Cost**: apply **1 influence per damage token** removed (any amount up to the damage on it).
- **Effect**: rotate the card; remove that much damage. This does **not** unneutralize it or remove severe damage.

#### A13. Offer Influence to a Mercenary

- Stub (never legal in this build).

#### A14. Pass

- Always legal.

### 8.3 Influence application rules (all actions)

- A player may apply influence only up to their **available** influence (`rating - applied`). Applied influence does not change the rating.
- **Gain** influence: rating +1 and available +1 immediately. **Lose** influence: remove a token, **from applied first**, otherwise from available; rating never below 3.
- A direct ongoing modification of rating (for example from a character in play) is **not** a gain or loss [RB: Influence Changes]. Keep a flag on rating modifications (`kind = gain | loss | directAlteration`) so card hooks (such as a "reverse a gain" effect) can distinguish them.
- Temporary influence (for example a bonus usable "on the current turn or next turn") is tracked separately and **never** becomes part of the rating or power.

### 8.4 End of Action round: ambassador full heal

If **all** of a player's Inner Circle characters rotated to heal during this Action round, that player's ambassador is **fully healed** (face up, no damage, no severe damage) at the end of the Action round. A player may rotate undamaged characters for this purpose [RB: Heal a Character]. **[GUESS]**: "all Inner Circle characters" includes the ambassador itself (the ambassador's own heal rotation counts).

---

## 9. Attacks and damage (rules the loop must implement exactly)

### 9.1 Resolving an attack

```
attacker A, target T, ability X (the ability T applied this conflict)
dmgToT = A.currentRating(X) + 2 * A.strifeMarks   // apply multipliers (halve/double) before additive changes [RB: Glossary Double]
dmgToA = T.currentRating(X) + 2 * T.strifeMarks
apply both simultaneously (damage resistance, if any, reduces each hit).
```

- Both cards take damage. Damage is **normal** damage unless specified [RB: Glossary, Damage].
- The attacker's and target's ratings are their **current** values (after existing damage).

### 9.2 Effect of damage

- Each damage token reduces **all** of that card's abilities by 1 (never below 0).
- A card has a **neutralization threshold** `T = its greatest ability rating before damage` (including bonuses, excluding damage). If `totalDamage >= T` and `totalDamage >= 1`, the card is **Neutralized**: flip it face down; remove `T` damage tokens from play; every damage point **beyond** `T` becomes a **severe damage token** placed on the back.
- Worked examples from the rulebook (use as tests):
  - Londo, Diplomacy 4, takes 6 damage from Delenn's Diplomacy 6: neutralized, **2 severe**. Delenn takes 4 and is not neutralized (greatest ability higher than 4).
  - Carn, Diplomacy 1, attacked by G'Kar (Diplomacy 5 + Strife bonus 2 = 7): neutralized, **6 severe**; G'Kar takes 1.
- Normal damage applied to an **already neutralized** card has no further effect. Only the act of neutralizing converts normal damage to severe.
- A card that loses a bonus (modifier expires) may become neutralized or severely damaged **at that moment**. Re-check thresholds whenever modifiers change.
- A neutralized card **cannot take any more actions this turn**, even if healed or readied.
- A neutralized fleet neutralizes its leader (no severe tokens to the leader).
- Marks on neutralized characters still count and persist; effects of a neutralized card that are ongoing are **not** interrupted.
- **[GUESS]** When a card already has damage and takes more, `totalDamage = existing + new`, then the neutralization check above applies once.

### 9.3 Ability use rule

- Attacks must use the **same ability the target used** in the conflict. Normally, no ability may be used as another ability unless a card says so; if it does, "used as" abilities behave per the Glossary example [RB: Glossary, Used As].

### 9.4 Strife marks

- Each Strife mark adds **+2** damage inflicted by that card during an attack.

### 9.5 Participant tracking

For each conflict keep: `participants` (cards that supported/opposed/attacked, with the ability used and the side), `leadersOfParticipantFleets`, and which faction each belongs to. A leader of a participant fleet is a **participant character** for aftermath purposes but **not** a legal attack target [RB: Participants].

---

## 10. (Reserved for mid-turn systems)

No mercenary or contingency timing in this build. Reserve the integration points listed in section 14.

---

## 11. RESOLUTION round

Conflicts resolve **one at a time** in the initiative order of their initiators. If one player initiated several (only through card effects), that player picks their order [RB: The Resolution Round].

### 11.1 Step 1: Resolve the conflict

```
support    = sum over supporters of currentRating(abilityUsed)   // neutralized cards count 0
opposition = sum over opposers of currentRating(abilityUsed)
conflict-level bonuses (for example "double participants' ability") apply HERE only (not during the action round or attacks)
SUCCESS    = support > opposition          // strictly greater
Initiator "WON" iff support > opposition (more than any other side for multi-side conflicts)
```

- Apply the conflict card's printed effects for success or failure (for example "win by 5 or more" thresholds are **card effects**). Falling short of a card's bonus threshold still counts as **Won** for aftermath purposes (rulebook example: winning by 3 when 5 was needed is still "Won").
- A conflict with zero support is not a success. Equal support and opposition is a loss.
- Immediately after resolving, apply any effects triggered by the conflict resolving (for example homeworld triggers). These are triggered effects, not actions.
- **Uncontested** (used by war conflicts and several cards): the initiator won and no participant opposed or attacked [RB: Glossary, Uncontested].

### 11.2 Multi-side conflicts ("any player may be supported")

Each faction is a separate side with its own total; nobody can oppose; players may attack. The initiator has **Won** only if their total is higher than every other side. Others may still benefit from the card's text per its wording [RB: Conflict Cards].

### 11.3 Step 2: Aftermath window

```
passesInARow = 0
loop in initiative order, starting with the lowest:
    p may play ONE valid aftermath card from hand, or pass
    if pass: passesInARow += 1 else passesInARow = 0
    if passesInARow == number of active players: break
```

- Playing an aftermath is **not** a Action-round action. It only happens in this window.
- Valid targets [RB: Aftermath Cards]:
  - By default an aftermath may only target the **initiating faction's** cards.
  - If its Play Conditions include **Participant**, it may target cards in any faction that supported, opposed or attacked (for characters: also those who led a participant fleet).
  - **Won** requires the initiator to have won; **Lost** requires the initiator to have lost; **Any** works either way. A **Conflict Type** condition (Military, Diplomatic, Intrigue, Psi) requires the conflict to be of that type.
  - The card's text may narrow targets further (for example "characters who attacked").
- Only **one copy of a named aftermath** may affect a target at the same time; a "discard after play" aftermath can be played only once per target per conflict.
- Aftermaths that do not name a target affect all cards they directly affect (Global). Costs and requirements of an aftermath come from the card.
- Permanent aftermaths attach to their target and are discarded if the target is discarded. Immediate effects are not undone when the aftermath later leaves play.

### 11.4 Step 3: Cleanup of this conflict

- If the conflict came from a **conflict card**, discard it (to its owner's discard pile). Discard "discard after play" aftermaths from this window.
- Then, if more conflicts remain, resolve the next one (go to Step 1). Otherwise go to the Draw round.

---

## 12. DRAW round

```
step 1: for every player, discard (from play, to owner's discard pile, along with attached enhancements and aftermaths)
        every NEUTRALIZED SUPPORTING card.  Do NOT discard neutralized Inner Circle cards.
step 2: each player may discard any number of cards from hand (face up on their discard pile).
        Unconditional surrender may be declared now (section 13.6).
step 3: each player draws 1 free card.
        if the draw pile is empty: the player instead discards 1 Inner Circle character (not the ambassador);
        if there is none: the player LOSES and leaves the game.  No reshuffle, ever.
step 4: players with available influence may draw 1 more card for each 3 influence they apply for this purpose.
        [GUESS] stop drawing when the deck is empty; no penalty for failing an optional draw. Do not allow applying influence for a draw that cannot happen.
step 5: check victory (section 13).
end of turn: effects "until end of turn" expire. turnNumber += 1 and go to READY.
```

Notes:

- There is **no hand size limit** in the rules.
- Discards go on the **owner's** discard pile (the player whose deck the card started in).
- "Players who draw through their entire play deck are out of new options": they never reshuffle.

---

## 13. Systems used by the loop

### 13.1 Power

`power(p) = influenceRating(p) + sum of card-provided power bonuses (hooks)`. Base Power equals the current Influence Rating [RB: Victory]. A card that says "count only influence as power" cannot affect a player whose power is lower than their influence.

### 13.2 Victory (checked in Draw round step 5)

```
standardEligible(p) = NOT shadowWarActive AND p has no Major Agenda in play AND no card says otherwise
shadowWar: becomes active when influenceShadow >= 20 OR influenceVorlon >= 20   // [GUESS] latch: stays active once begun

Standard Victory (any one):
  (S1) power(p) >= 20 AND power(p) > power(q) for every other active player q
  (S2) influenceB5 >= 20 AND exactly one player who is standardEligible is strictly leading in power -> that player wins
Major Victory (any one):
  (M1) power(p) >= 20 AND power(p) >= power(q) + 10 for every other active player q
  (M2) the requirements printed on a Major Agenda the player has in play
```

- During the Shadow War, or if a Major Agenda is in play, only a **Major Victory** can win.
- Strictly more power is required for S1 and S2. A tie for the lead means no standard winner.
- **Reducing the power needed to win** (cards): if a card lowers the required Power and the player has enough, they win even without having more power than others (several players could win at once) [RB: Severed Dreams]. Implement the required-power value as a function so cards can modify it.
- Victory is checked **only** in Draw step 5, plus the immediate end-of-game cases in 13.5 and 13.6.

### 13.3 Tension, unrest, states

- `tension[a][b]` is directional. "Mutual" effects change both directions. Clamp 1..5.
- Unrest is per faction, clamp 1..5. The loop only stores and clamps. Effects come from cards.
- **States** (War, Alliance, Trade Pact...) are set by card effects. **When two races enter War, all other states between them end**, with penalties applied per card text [RB: War].

### 13.4 War conflicts

- Any player whose race is at war may declare a **war conflict** in Conflict step 1 (free). It counts as their one conflict.
- Target: the enemy race, or a specific location in play for a faction of that race.
- **If it targets a location and the initiator wins**: the location is **captured immediately**. Its inherent effects and abilities are suppressed while captured; if the original owner recaptures it, they are restored. Enhancements on the location are discarded on capture or recapture.
- **If it targets a race**: if the initiator wins **and** the conflict is **uncontested**, the target loses 1 influence and the initiator gains 1. If it was contested (anyone opposed or attacked), it has **no effect**. Aftermath eligibility still follows Won/Lost.
- **Whenever a war conflict resolves** (win or lose), the **target's tension toward the initiator +1** (max 5).

### 13.5 Elimination

- A player loses if forced to discard an Inner Circle character and has none besides the ambassador (Draw step 3). Remove them from `activePlayers`; **[GUESS]** their cards leave play and the initiative order skips them. Do not recompute initiative mid-turn.
- If only one player remains active, that player wins (Major Victory) immediately.

### 13.6 Unconditional surrender

- Allowed in Draw round step 2 (the rulebook calls it the "discard round") for a player **at war** with the target. Surrender is to a player whose race they are at war with.
- The player surrendered **to** gains **3 influence**. The surrendering player leaves the game. Their ambassador requests asylum from **one** player of the surrendering player's choice; that player **may** put a copy of the ambassador card into play as a Supporting character (card may come from outside their deck, "clean" with no attachments, cannot ever be promoted).
- If all other players surrendered, the remaining player wins a Major Victory.
- **Default for computer players: never surrender [GUESS].** Human may.

### 13.7 Marks

- Marks attach to characters (or occasionally fleets/locations). A faction cannot hold both Shadow and Vorlon marks; effects attaching the opposing mark are **ignored**. Marks on neutralized characters count. When a source of a mark is removed (agenda replaced, enhancement or aftermath discarded), a character must purge a mark of that type if it has one [RB: Marks].

### 13.8 Ownership and limits

- Limited cards: only one in play at a time (per race for fleets). A second copy that appears is discarded.
- A card goes to its **owner's** discard pile or hand, regardless of controller [RB: Glossary, Owner].
- The ambassador can never be discarded or demoted. It can only be **replaced** by a card that says so.

---

## 14. Card-effect integration (hooks)

The loop is generic. Provide an event/hook interface so card effects can be added without touching the loop. The loop MUST publish these events with the context shown and MUST let handlers (a) veto, (b) modify numeric values, (c) add triggered effects (not actions).

| Event | When | Context |
|---|---|---|
| `onSetupComplete` | after setup | players |
| `onReadyStep(1..3)` | start of each Ready step | player |
| `onConflictDeclared` | Conflict step 1 | player, source |
| `onConflictInitiated` | Conflict step 2 | conflict |
| `onActionAttempt` | before each action executes | player, action, cost (modifiable) |
| `onActionExecuted` | after each action | player, action |
| `onSponsor`, `onPromote`, `onBuildInfluence` | after resolution of that action | card, player |
| `onSupportOppose`, `onAttackDeclared`, `onDamageApplied`, `onNeutralized` | combat | cards, ability, amount (modifiable) |
| `onConflictResolving` | Resolution step 1, before totals | conflict, totals (modifiable) |
| `onConflictResolved` | after effects | conflict, won/lost |
| `onAftermathPlayed` | Resolution step 2 | card, target |
| `onDrawStep(1..5)` | each Draw step | player |
| `onInfluenceChange` | gain/loss/direct | player, amount, kind |
| `onTensionChange`, `onStateChange`, `onMarkChange` | tracker changes | |
| `onTurnEnd` | after Draw step 5 | expire "until end of turn" effects |

Rules for hooks:

- Ability values are always computed through `currentRating(card, ability)` that applies, in order: base, multipliers (halve/double), then additive modifiers, then damage, floor 0.
- Effects "until end of turn" expire at `onTurnEnd` **[GUESS]** (after the Draw round), unless a card says a different time (rulebook errata for Consultants refers to "end of the Resolution Round" as a distinct point).
- Hook handlers MUST NOT change the round or step order.

---

## 15. Player interface contract (human and computer)

### 15.1 Decision API

Every decision goes through one function so human and computer seats behave identically:

```
decide(player, decisionType, legalOptions[], publicStateView, privateStateView) -> chosenOption
```

`decisionType` includes: `STARTING_HAND`, `DECLARE_CONFLICT`, `CONFLICT_DETAILS`, `ACTION`, `ACTION_PARAMS`, `AFTERMATH`, `DISCARD_FROM_HAND`, `SURRENDER`, `BUY_CARDS`, `SUSTAIN_CHOICE`, `NEUTRALIZED_INNER_CIRCLE_DISCARD`.

The engine, **not** the player, generates `legalOptions` using the preconditions in section 8. A decision outside `legalOptions` MUST be rejected. The Human UI MUST only show options from `legalOptions` (no illegal buttons), and show the cost before confirming.

### 15.2 Computer-player minimum

Computer players must always pick a legal option. A trivial valid policy is acceptable for loop testing: pick random legal actions, with a bias to pass when nothing useful exists. Strategy quality is out of scope. Computer players may need `SUSTAIN_CHOICE` to default to "release" **[GUESS]**.

### 15.3 Hidden information

- Hands, face-down conflict cards, hidden agendas and the deck order are private.
- Discard piles, applied influence, in-play cards, damage, tensions, and the status tracker are public.
- Computer players MUST NOT read other players' private state.
- In Conflict step 1, later players know a conflict was declared but not which card.

### 15.4 Logging

Write a structured log: `{turn, round, step, player, action, cost, result}`. Log the RNG seed. The log is the primary test artifact (section 17).

---

## 16. Invariants (assert at every step; fail loudly)

1. Exactly one Starting Ambassador per active player in their Inner Circle at all times (unless replaced by an effect).
2. `applied <= rating` and `rating >= 3` for every faction.
3. `1 <= tension, unrest <= 5`.
4. Round/step order matches section 4. No transition skips a step except as stated (turn 1 Ready steps 1-2 are empty).
5. In the Action round, the actor is always the next active player in `initiativeOrder`, and `consecutivePasses` resets on every non-pass action.
6. A rotated card never takes another rotating action this turn (unless sustaining or the card says otherwise).
7. A neutralized card takes no actions this turn.
8. Setup leaves exactly: ambassador in play, 3 cards in hand, deck size = deck total minus 4, nothing else in play.
9. No card in hand/deck/play belongs to a deck other than its owner's starter deck (the only card IDs in the game are those in `premiere-starter-decks.json`).
10. Victory is evaluated only in Draw step 5 (and the immediate end-game cases).
11. An ambassador is never in a discard pile.
12. A Supporting card is never promoted if it is a group, fleet or location.

---

## 17. Acceptance tests (the implementation is correct when these pass)

Write these as automated tests against the engine (no GUI). Use a fixed RNG seed.

### Setup

- **S1** Start a game. For every player: Inner Circle = [ambassador]; supporting row empty; agenda slot empty; hand = 3 cards; deck = 46 cards (50 − 4); discard empty.
- **S2** The 3 non-ambassador hand cards have 3 different card types.
- **S3** No `loc_*`, `fleet_*`, `agenda_*`, `group_*`, `enh_*` card is in play after setup. The assistant (for example `char_vir_cotto` for Centauri) is **not** in play.
- **S4** Tensions: Narn→Centauri 4 and Centauri→Narn 4; Human↔Centauri 1; Human↔Minbari 3; Human↔Narn 2; Minbari↔Centauri 2; Minbari↔Narn 2. Unrest 1 each. Ratings 4, applied 0. B5/Shadow/Vorlon 4.
- **S5** An illegal starting hand (two characters, or no ambassador, or ambassador from the wrong deck) is rejected.

### Ready and initiative

- **R1** Turn 1 runs READY step 3 and computes initiative; all ratings 4, so order comes from ambassador abilities: lower Diplomacy acts first.
- **R2** After a turn in which a player applied 3 influence and rotated two cards, READY restores `applied = 0` and readies non-sustaining cards.
- **R3** A sustaining card stays rotated through READY and its bonus does not lapse.
- **R4** Initiative: ratings 4, 5, 6, 7 → the rating-4 player acts first, the rating-7 player last.

### Conflict round

- **C1** Each player may declare at most one conflict; a second attempt is rejected.
- **C2** Face-down conflicts are hidden from other seats until step 2; war conflicts are public.
- **C3** A war conflict is only legal if the player's race is at war; it costs no influence and uses up the player's conflict.
- **C4** A conflict with no legal target cannot be played.

### Action round

- **A1** Order is lowest initiative first, alternating. A pass followed by three other passes ends the round (4 players). A non-pass action between passes resets the count.
- **A2** A player who passed earlier may act in a later visit.
- **A3** Sponsor: needs a Ready Inner Circle character; a cost-3 same-race character applies 3; another race's character applies 6; neutral applies the printed cost. The new card is Ready and can act this turn. The sponsor is rotated.
- **A4** Promote: ambassador + one other in the Inner Circle, promoting a cost-3 character requires **5** influence. With only the ambassador it would be 4.
- **A5** Build Influence: rating 9 → allowed (rating becomes 10, available +1, rotates a character, applies 3). Rating 10 → not offered.
- **A6** Lead a fleet: Leadership 3 on a fleet with Military 2 → fleet Military 5. Second leader on the same fleet is rejected. Neutralizing the fleet neutralizes the leader with no severe damage.
- **A7** Support requires a non-zero ability of the right type; a character cannot support a Military conflict.
- **A8** Heal: a face-up ready character removes all damage. A neutralized Inner Circle card removes one severe token per rotation, then flips up.
- **A9** Repair: fleet with 3 damage, apply 2 influence → 2 damage removed.
- **A10** All Inner Circle characters rotating to heal fully heals the ambassador at the end of the Action round.
- **A11** The player cannot apply more influence than available.

### Combat

- **X1** Londo (Dip 4) supports a Diplomacy conflict. Delenn (Dip 6) attacks Londo with Diplomacy: Londo neutralized with **2 severe**, Delenn takes **4 damage**, is not neutralized.
- **X2** G'Kar (Dip 5, 1 Strife mark) attacks Carn (Dip 1): Carn neutralized with **6 severe**; G'Kar takes 1.
- **X3** Attacking with a different ability than the target applied is illegal. Attacking a card in your own faction is illegal. Attacking a card that only led a fleet is illegal. Attacking a neutralized card is illegal.
- **X4** A card neutralized this turn cannot rotate to act again this turn even if readied.

### Resolution

- **V1** Support 10 vs opposition 6 → success. Support 6 vs 6 → **lost**.
- **V2** Rulebook example: diplomatic conflict needing +5, final difference +4 → the card's bonus is not applied, but the initiator is "Won" for aftermath eligibility.
- **V3** Conflicts resolve in initiative order of the initiators; each conflict gets its own aftermath window before the next.
- **V4** An aftermath without Participant cannot target a non-initiator's cards. An aftermath marked Won cannot be played after a lost conflict.
- **V5** War conflict, uncontested, vs race: target −1 influence, initiator +1. Contested: no effect. Either way the target's tension toward the initiator +1 (clamped at 5).
- **V6** The conflict card is discarded after its resolution.

### Draw round

- **D1** A neutralized Supporting card is discarded in step 1. A neutralized Inner Circle card is **not**.
- **D2** Every player draws exactly 1 free card. With 6 available influence, a player can buy up to 2 more cards.
- **D3** Empty deck at draw time: the player discards 1 non-ambassador Inner Circle character; with none, the player loses.
- **D4** No reshuffle of the discard pile occurs, ever.
- **D5** Victory is not evaluated before step 5.

### Victory

- **W1** Power 20 vs others 19 → standard victory. Power 20 vs another 20 → none.
- **W2** Major Agenda in play → no standard victory. Power 20 and others ≤ 10 → major victory.
- **W3** Shadow influence 20 → Shadow War begins; the 20-power standard victory no longer wins; a 10-point lead does.
- **W4** B5 influence ≥ 20 at end of turn and exactly one eligible power leader → that player wins even below 20 power.
- **W5** Last active player wins immediately.

### Regression of the confirmed bug

- **G1** After setup, the Human player's `inPlay` contains only `char_jeffrey_sinclair`, and `hand.size == 3`.
- **G2** The Human player's first successful sponsor of `loc_earth`, a fleet, or an agenda happens only via A1/A10 during an Action round.

---

## 18. Implementation plan for the LLM

Work in this order. Each phase ends when its tests pass. Do not start the next phase until they do.

1. **Phase 0, inventory.** Read the current game loop and setup code. Produce a table mapping each existing function to the section here it should correspond to, and list every deviation (use section 3). Do not edit yet.
2. **Phase 1, state model.** Implement the data model (section 2) and invariants (section 16) with unit tests. No card effects.
3. **Phase 2, setup.** Implement section 5 exactly. Tests S1 to S5, G1.
4. **Phase 3, turn skeleton.** READY, CONFLICT (declaration and reveal), ACTION turn-taking, RESOLUTION loop, DRAW with empty hooks. Use only `PASS` as an action to prove the loop runs for many turns with 4 seats. Tests R1 to R4, C1 to C4, A1, A2, D2 to D5.
5. **Phase 4, action catalogue.** Implement A1 to A14 (stubs for contingency/mercenary). Tests A3 to A11.
6. **Phase 5, combat and conflicts.** Section 9 and 11. Tests X1 to X4, V1 to V6.
7. **Phase 6, victory, elimination, surrender.** Section 13. Tests W1 to W5.
8. **Phase 7, hooks.** Section 14. Wire existing card-effect code into hooks without altering the loop. Report any card effect that assumed the old loop.
9. **Phase 8, soak test.** Run 100 full games with random legal computer policies for all 4 seats and a fixed seed set. Zero invariant violations, zero crashes, every game ends in a win, elimination, or a recorded turn cap. The turn cap is a test-only safeguard and MUST NOT be a game rule.

Rules for the implementer:

- Change the loop **only** to match this document. Do not "improve" rules.
- Keep each phase in its own commit/PR-sized unit with the tests it satisfies.
- When something is ambiguous, log it to `OPEN_QUESTIONS` and use the stated default. Do not ask the human for decisions mid-implementation.

---

## 19. Guesses and open questions (the human should review)

Defaults are used unless overruled.

| # | Topic | Default used here | Why it is a guess |
|---|---|---|---|
| G1 | Starting hand type rule | The 3 non-ambassador cards must be **pairwise different types** | Rulebook says "may not be of the same type" with an example only |
| G2 | Computer starting-hand policy | Ambassador + one character + one agenda + one fleet/location/group, cheapest, ties by id | Rulebook gives no AI policy |
| G3 | Hand/ambassador order | The 4-card hand is chosen from the deck **before** the shuffle; the ambassador is played from it | Rulebook lists selection, then shuffle & cut, then placing the ambassador |
| G4 | Initiative ability comparison | Ambassador's **current modified** abilities at Ready step 3 | Rulebook says "abilities of their ambassadors" |
| G5 | Conflict card declaration cost | **No** influence unless the card says | Rulebook mentions influence only for agenda conflicts |
| G6 | Conflict with no legal target at reveal | Canceled and discarded | No text for this case |
| G7 | Neutralization threshold with pre-existing damage | `existing + new damage` against the greatest ability before damage | Rulebook gives examples only for fresh cards |
| G8 | Ambassador full heal | "All Inner Circle characters" includes the ambassador | Wording is ambiguous |
| G9 | Optional draws when the deck runs out | Stop; no penalty; do not apply influence for a draw that cannot happen | Rulebook only penalizes failing the **mandatory** draw |
| G10 | Shadow War | Latches once begun | Rulebook says it "begins", never says it ends |
| G11 | S2 victory ties | A tie for the power lead means no S2 winner | Rulebook says "is leading in Power" |
| G12 | Eliminated players' cards | Leave play; initiative skips them | Not specified |
| G13 | "Until end of turn" expiry | At `onTurnEnd` after Draw step 5 | Errata hints end of turn ≠ end of Resolution |
| G14 | Computer surrender / sustain defaults | Never surrender; release sustained actions | Rulebook is a human game |
| G15 | Assistant identities | Only Vir Cotto → Londo is stated in the rulebook. The other three must come from card data (trait "Ambassador's Assistant"). The engine must not hard-code them. | The JSON has no traits |
| G16 | Conflict types of starter-deck conflict cards, costs of events/aftermaths/agendas, which agendas are Major | Must come from card data, never assumed | The JSON has IDs only |
| G17 | Rulebook v1.3 vs 3rd edition Deluxe text | Rulebook wins; log differences | Deluxe revision text for some cards may differ from the rulebook's errata |
| G18 | Rulebook overview lists AFTERMATH as its own round | Treated as Step 2 of each conflict's Resolution (matches the detailed rules) | Overview and detailed text differ |

If the human has the real Deluxe-edition ruling on any of these, update this document to version 1.1 and re-run the acceptance tests.

---

## Appendix A: Starter deck composition (from `premiere-starter-decks.json`)

| Deck | Total | Characters | Events | Conflicts | Aftermaths | Fleets | Locations | Agendas | Enhancements | Groups |
|---|---|---|---|---|---|---|---|---|---|---|
| HUMAN | 50 | 12 | 9 | 10 | 4 | 7 | 2 | 3 | 2 | 1 |
| CENTAURI | 50 | 11 | 13 | 7 | 6 | 7 | 2 | 3 | 1 | 0 |
| MINBARI | 50 | 11 | 15 | 7 | 6 | 6 | 1 | 3 | 1 | 0 |
| NARN | 50 | 11 | 10 | 8 | 5 | 8 | 2 | 3 | 3 | 0 |

- ID prefixes in the file: `char_`, `event_`, `conf_`, `aftermath_`, `fleet_`, `loc_`, `agenda_`, `enh_`, `group_`. **No contingency or mercenary cards exist.**
- Some cards appear in more than one deck (for example `event_level_the_playing_field` ×3 in every deck). Each physical copy belongs to the deck it was listed under. Ownership for discards follows [RB: Glossary, Owner].
- Starter decks are 50 cards, above the 45-card minimum. The "max 3 copies" limit is respected by the file. No deck validation is needed beyond a load-time check that each deck contains its Starting Ambassador exactly once.

## Appendix B: Rulebook section map

| Topic | Rulebook section |
|---|---|
| Starting hand, setup, tension, influence tokens | II. Preparing to Play |
| Rounds and steps | III. Playing the Game |
| Card types, Ambassador, Assistant, Conflicts, Aftermaths | IV. Card Details |
| Action details, attacks, damage, healing | V. Action Details |
| War, surrender, marks, discards, precedence | VI. Additional Rules |
| Victory | I. Introduction → Victory |
| Glossary terms (Won, Uncontested, Participant, Owner, Ready...) | Glossary |
