TASK: FIX BABYLON 5 CCG GAME SETUP. THIS IS A HARD REQUIREMENT, NOT A SUGGESTION.

You previously implemented setup wrongly. Two confirmed bugs:
  BUG 1: The Starting Ambassador is NOT being placed into play during setup.
  BUG 2: The starting hand does NOT match the fixed hands below.
Fix both. Do not redesign anything else. Do not "improve" rules. Do not touch
the game loop, UI layout or card effects beyond what is needed here.

=====================================================================
1. THE FIXED STARTING HAND (NO CHOICE, NO RANDOMNESS, NO SELECTION UI)
=====================================================================
Every player, human and computer, starts with exactly these 4 cards taken
out of their own starter deck. There is no "choose your hand" screen and no
random starting draw. These cards are fixed by race:

| Race     | Starting Ambassador    | Ambassador's Assistant | Homeworld             | Agenda                       |
|----------|------------------------|------------------------|-----------------------|------------------------------|
| Human    | char_jeffrey_sinclair  | (see rule A below)     | loc_earth             | agenda_alliance_of_races     |
| Centauri | char_londo_mollari     | char_vir_cotto         | loc_centauri_prime    | agenda_knowledge_is_power    |
| Minbari  | char_delenn            | char_lennier           | loc_minbar            | agenda_servants_of_order     |
| Narn     | char_gkar              | char_kodath            | loc_narn_homeworld    | agenda_revenge               |

Rule A (assistant lookup, do not guess): for Human, and to double-check every
other row, find the assistant by the card database's "Ambassador's Assistant"
trait/text naming that ambassador. If your lookup disagrees with the table for
Centauri, Minbari or Narn, the table wins. Narn's assistant is Ko'Dath
(char_kodath), NOT Na'Toth, because Narn has two candidates. For Human: if
the database gives exactly one assistant for Sinclair, use it. If it gives
zero or several, STOP and report the candidates to the user. Do not pick one.
Do not substitute char_human_aide or any generic card.

All card ids above exist in premiere-starter-decks.json. Only cards from that
file may exist in the game.

=====================================================================
2. THE EXACT SETUP PROCEDURE (IMPLEMENT IN THIS ORDER)
=====================================================================
For each of the 4 players (Human, Centauri, Minbari, Narn):

  1. Build the 50-card deck from premiere-starter-decks.json
     (expand each {id,count} into `count` card instances).
  2. REMOVE exactly these 4 cards from the deck, one copy each:
     the Starting Ambassador, the Assistant, the Homeworld, the Agenda
     (ids from the table). If any of the 4 is missing from the deck,
     raise an error and stop. Never fall back to another card.
  3. SHUFFLE the remaining 46 cards. This is the draw deck.
  4. PLACE THE STARTING AMBASSADOR INTO PLAY: put it in the Inner Circle,
     face up and READY. It must be visible on the board and it must be the
     first card in that player's Inner Circle row. Move it out of the
     hand (it must not remain in the hand or the deck).
  5. The player's hand is now exactly the other 3 cards:
     Assistant, Homeworld, Agenda. They stay IN HAND.
  6. Do NOT draw any additional cards.

Then initialise the status tracker (these were already correct, keep them):
  influence rating 4, applied 0, for every player; Babylon 5, Shadow and
  Vorlon influence 4 each; unrest 1 each; tensions Narn<->Centauri 4,
  Human<->Centauri 1, Human<->Minbari 3, all other pairs 2.

=====================================================================
3. WHAT MUST NOT HAPPEN AT SETUP (COMMON MISTAKES TO REMOVE)
=====================================================================
  - Do NOT place the Assistant, Homeworld, Agenda or any fleet into play
    during setup. They stay in the hand and are brought into play later by
    SPONSORING them during the Action round (rotate a ready Inner Circle
    character, apply the card's influence cost). Remove any code that
    auto-seats the assistant, auto-places the homeworld, auto-installs the
    agenda, or auto-adds a starting fleet.
  - Do NOT draw 4 cards. Do NOT draw 5 cards. The hand is the 3 cards above.
  - Do NOT leave the ambassador in the hand or deck. Do NOT let anyone
    sponsor an ambassador card.
  - Do NOT let the human pick a different hand. Do NOT randomise the hand.
  - Do NOT give computer players a different hand-building routine. All
    four players use this same function with the table above.
  - Do NOT silently catch errors in setup. If something is wrong, fail loudly
    with a message naming the player and the missing/invalid card.

=====================================================================
4. REQUIRED POST-SETUP ASSERTIONS (RUN THEM EVERY TIME A GAME STARTS)
=====================================================================
After setup, assert for EACH player, and abort with a clear error if any fails:

  A1. Inner Circle contains exactly 1 card and it is the Starting Ambassador
      from the table, face up and ready.
  A2. Hand contains exactly 3 cards: the Assistant, the Homeworld, the Agenda
      from the table (in any order).
  A3. Draw deck size is exactly 46.
  A4. Supporting row is empty. Agenda slot is empty. Nothing else is in play.
      Discard pile is empty.
  A5. The Starting Ambassador id appears nowhere else (not in hand, deck,
      or discard).
  A6. The three hand cards are of three different card types
      (character, location, agenda).

=====================================================================
5. REQUIRED TESTS (WRITE THEM, RUN THEM, SHOW ME THE OUTPUT)
=====================================================================
  T1. For each of the 4 races: after setup, the ambassador is in play and
      the hand matches the table exactly (check by card id).
  T2. For each race: deck count 46, hand count 3, inner circle count 1.
  T3. Setup with a different random seed gives the SAME hands and
      ambassadors (only the deck order differs).
  T4. Narn's hand contains char_kodath and not char_natoth.
  T5. Regression: no player has a location, agenda, fleet or assistant in
      play right after setup.
  T6. The human player's screen shows the Inner Circle with Sinclair in it
      at the start of turn 1, and 3 cards in the hand area.

=====================================================================
6. HOW TO WORK
=====================================================================
  1. First, find where setup happens. Report the file and function names and
     list every place that currently places the homeworld/fleet/agenda/
     assistant in play or draws a starting hand. Do not edit yet.
  2. Then change only the setup code (and its UI binding) to match sections
     1-3. Remove the wrong logic instead of working around it.
  3. Add the assertions (section 4) and tests (section 5). Run them.
  4. Finish with a report containing: files changed, the removed wrong
     behaviours, and the real test output. If any test cannot be run, say so.
     Do not claim success without showing the output.
  5. If anything in these instructions is ambiguous or conflicts with the
     existing code, STOP and ask me. Do not guess and do not invent rules.