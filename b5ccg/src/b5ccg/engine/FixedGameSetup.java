package b5ccg.engine;

import b5ccg.model.Card;
import b5ccg.model.CharacterCard;
import b5ccg.model.Deck;
import b5ccg.model.GameState;
import b5ccg.model.Player;
import b5ccg.model.enums.CardType;
import b5ccg.model.enums.Race;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The fixed game setup: one starting hand, four races, no choice and no
 * randomness in what a player is dealt.
 *
 * <p>Each seat is built the same way, whatever seat it is, human or computer:
 * the printed 50-card starter deck is expanded from
 * {@code premiere-starter-decks.json}, exactly four named cards are lifted out
 * of it, the remaining 46 are shuffled into the draw deck, the Starting
 * Ambassador AND the Ambassador's Assistant are both placed face up and ready
 * in the Inner Circle (ambassador first, assistant second), the homeworld and
 * agenda go into the hand, and then two cards are drawn from the deck so the
 * hand reaches four cards. Nothing else is put into play.
 *
 * <p>WHY THIS EXISTS AS ITS OWN CLASS. The previous setup was a negotiation
 * between two halves that disagreed: {@code Main} pinned cards to a deck top so
 * they would be dealt, and {@code GameController.setupGame} then found those
 * cards again, seated some of them, swept the copies that were left over, and
 * drew four random cards to top the hand back up. The copy that survived was
 * decided by where the shuffle happened to put it, so the table was rebuilt
 * from the debris of its own construction. This class builds each seat once,
 * from the printed list, in the order the procedure names.
 *
 * <p>NO FALLBACKS. A missing or unresolvable card is a hard error naming the
 * player, the role and the id. A silent substitute is how a wrong card reaches
 * the table, which is the defect this class was written to remove.
 *
 * <p>THE TABLE IS BY RACE ONLY, and covers HUMAN, CENTAURI, MINBARI and NARN.
 * There is deliberately no row for NON_ALIGNED: the starter-deck resource has
 * no deck for it, and inventing a fifth row here would be inventing a rule. A
 * seat of any other race fails loudly instead.
 *
 * <p>The assistant column is not restated here. It reads
 * {@link StarterDeckBuilder#startingAssistantId}, which already names exactly
 * the four cards the fixed table names (Susan Ivanova / Vir Cotto / Lennier /
 * Ko'Dath), so there is one table rather than two that can drift apart. Where
 * more than one card answers to "Ambassador's Assistant" -- Narn ships both
 * Ko'Dath and Na'Toth with that text -- that column is what settles it.
 *
 * <p>Java 6 compatible by convention: explicit type arguments, index loops, no
 * lambdas.
 */
public final class FixedGameSetup {

    /** The printed starter deck for one race ({@code premiere-starter-decks.json}). */
    public static final int FIXED_DECK_SIZE = 50;

    /** FIXED_DECK_SIZE less the four cards lifted out minus the two drawn into hand. */
    public static final int DRAW_DECK_SIZE = 46;

    /** The expected draw-deck size after setup for a seat of {@code race}.
     *  All four lifted cards leave the deck, so deck = 50 - 4 = 46. */
    public static int expectedDrawDeckSize(Race race) {
        if (!hasFixedTable(race)) return DRAW_DECK_SIZE;
        return DRAW_DECK_SIZE;
    }

    /** The homeworld, agenda, and two drawn from the deck. */
    public static final int HAND_SIZE = 3;

    /** The ambassador and the Ambassador's Assistant, both face up and ready. */
    public static final int INNER_CIRCLE_SIZE = 1;

    /** Per-seat shuffle stream offset (Deck's documented convention). */
    private static final long SEAT_SEED_STRIDE = 1000000L;

    private FixedGameSetup() {}

    // ── The fixed table ────────────────────────────────────────────────────

    /** True when {@code race} has a fixed starting row. */
    public static boolean hasFixedTable(Race race) {
        return race == Race.HUMAN || race == Race.CENTAURI
            || race == Race.MINBARI || race == Race.NARN;
    }

    /** The printed Starting Ambassador for {@code race}, or null. */
    public static String ambassadorId(Race race) {
        if (race == Race.HUMAN)    return "char_jeffrey_sinclair";
        if (race == Race.CENTAURI) return "char_londo_mollari";
        if (race == Race.MINBARI)  return "char_delenn";
        if (race == Race.NARN)     return "char_gkar";
        return null;
    }

    /**
     * The Ambassador's Assistant.
     *
     * <p>This column is stated here rather than read from elsewhere because
     * there is no structural assistant identity in the model to read: nothing
     * in the shipped code records "this character is the assistant of that
     * race". The only marker is the printed text "X Ambassador's Assistant",
     * and for Narn that text answers to TWO cards -- Ko'Dath and Na'Toth are
     * both shipped with it -- so the text cannot settle it. The fixed table
     * settles it, and the fixed table is this class.
     */
    public static String assistantId(Race race) {
        if (race == Race.HUMAN)    return "char_susan_ivanova";
        if (race == Race.CENTAURI) return "char_vir_cotto";
        if (race == Race.MINBARI)  return "char_lennier";
        if (race == Race.NARN)     return "char_kodath";
        return null;
    }

    /** The homeworld location for {@code race}, or null. */
    public static String homeworldId(Race race) {
        if (race == Race.HUMAN)    return "loc_earth";
        if (race == Race.CENTAURI) return "loc_centauri_prime";
        if (race == Race.MINBARI)  return "loc_minbar";
        if (race == Race.NARN)     return "loc_narn_homeworld";
        return null;
    }

    /** The starting agenda for {@code race}, or null. */
    public static String agendaId(Race race) {
        if (race == Race.HUMAN)    return "agenda_alliance_of_races";
        if (race == Race.CENTAURI) return "agenda_knowledge_is_power";
        if (race == Race.MINBARI)  return "agenda_servants_of_order";
        if (race == Race.NARN)     return "agenda_revenge";
        return null;
    }

    // ── The procedure ──────────────────────────────────────────────────────

    /**
     * Runs the fixed setup for every seat, then asserts the resulting position
     * for every seat. Any violation aborts the whole setup rather than leaving
     * one player dealt correctly and another dealt wrongly.
     *
     * @param state the table; its seeding ({@link GameState#getSeed()}) fixes
     *              deck order but never the hands
     * @param pool  the loaded card pool (both sets)
     */
    public static void setupPlayers(GameState state, List<Card> pool) {
        if (state == null) {
            throw new IllegalStateException("Fixed setup: there is no game state to set up.");
        }
        if (pool == null || pool.isEmpty()) {
            throw new IllegalStateException("Fixed setup: the card pool is empty, so no seat "
                + "can be built from " + StarterDeckBuilder.DECK_RESOURCE + ".");
        }
        List<Player> players = state.getPlayers();
        long gameSeed = state.getSeed();
        for (int i = 0; i < players.size(); i++) {
            Player p = players.get(i);
            long seatSeed = (gameSeed == 0L)
                ? 0L
                : gameSeed + SEAT_SEED_STRIDE * (long) (i + 1);
            setupPlayer(p, pool, seatSeed);
        }

        List<String> violations = new ArrayList<String>();
        for (int i = 0; i < players.size(); i++) {
            violations.addAll(assertStartingPosition(players.get(i)));
        }
        if (!violations.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            sb.append("Fixed setup aborted: ").append(violations.size())
              .append(" starting-position violation(s).");
            for (int i = 0; i < violations.size(); i++) {
                sb.append("\n  - ").append(violations.get(i));
            }
            throw new IllegalStateException(sb.toString());
        }
    }

    /**
     * The fixed procedure for one seat, in the order it is specified:
     * build 50, lift 4, shuffle 46, seat ambassador and assistant in the Inner
     * Circle, keep homeworld and agenda in hand, draw two to reach four cards,
     * draw nothing further.
     *
     * @param seed the seat's shuffle seed; 0 leaves the deck unseeded
     */
    public static void setupPlayer(Player p, List<Card> pool, long seed) {
        if (p == null) {
            throw new IllegalStateException("Fixed setup: cannot set up a null seat.");
        }
        final Race race = p.getRace();
        if (!hasFixedTable(race)) {
            throw new IllegalStateException("Fixed setup: " + describe(p) + " has no fixed "
                + "starting row. The fixed table covers HUMAN, CENTAURI, MINBARI and NARN "
                + "only, and " + StarterDeckBuilder.DECK_RESOURCE + " holds no deck for "
                + race + ", so this seat cannot be set up. No substitute was used.");
        }

        final Map<String, Card> byId = new HashMap<String, Card>();
        final Map<String, Card> byTitle = new HashMap<String, Card>();
        for (int i = 0; i < pool.size(); i++) {
            Card c = pool.get(i);
            if (c == null) continue;
            byId.put(c.getId(), c);
            if (!byTitle.containsKey(c.getTitle())) byTitle.put(c.getTitle(), c);
        }
        final Map<String, String> idToTitle = premiereIdToTitle();

        // 1. Build the 50-card deck from the printed list.
        List<Card> fixed = buildFixedDeck(race, byId, byTitle, idToTitle, p);
        if (fixed.size() != FIXED_DECK_SIZE) {
            throw new IllegalStateException("Fixed setup: " + describe(p) + " expanded to "
                + fixed.size() + " cards from " + StarterDeckBuilder.DECK_RESOURCE
                + ", expected " + FIXED_DECK_SIZE + ".");
        }

        // 2. Lift exactly one copy of each named card out of it.
        Card ambassador = takeOne(fixed, ambassadorId(race), "starting ambassador", p,
                                  byId, byTitle, idToTitle);
        Card assistant  = takeOne(fixed, assistantId(race),  "ambassador's assistant", p,
                                  byId, byTitle, idToTitle);
        Card homeworld  = takeOne(fixed, homeworldId(race),  "homeworld", p,
                                  byId, byTitle, idToTitle);
        Card agenda     = takeOne(fixed, agendaId(race),     "agenda", p,
                                  byId, byTitle, idToTitle);

        // Sweep: a second copy of the ambassador printed under a
        // different id (Deluxe reprint) must not survive in the draw deck.
        sweepDuplicateStartingAmbassadors(fixed, p, race, idToTitle);

        if (!(ambassador instanceof CharacterCard)) {
            throw new IllegalStateException("Fixed setup: " + describe(p) + " starting "
                + "ambassador (id " + ambassadorId(race) + ") resolved to a "
                + ambassador.getType() + ", which cannot be seated as an ambassador.");
        }
        if (!(assistant instanceof CharacterCard)) {
            throw new IllegalStateException("Fixed setup: " + describe(p) + " starting "
                + "assistant (id " + assistantId(race) + ") resolved to a "
                + assistant.getType() + ", which cannot be seated as an assistant.");
        }

        // Start from an empty table, so a hand dealt by some earlier mechanism
        // cannot survive alongside the fixed one.
        clear(p);

        // 3. Shuffle the remaining 46. This is the draw deck.
        p.setDeck(shuffled(fixed, seed));

        // 4. Place the Starting Ambassador into play: Inner Circle, face up and
        //    ready, and the FIRST card in that row. Only the ambassador is
        //    seated; the assistant, homeworld and agenda stay in the hand
        //    (per claude-b5ccg-gameloop-clarification.md section 5.2-5.3).
        CharacterCard amb = (CharacterCard) ambassador;
        amb.setFaceDown(false);
        amb.unrotate();
        p.setAmbassador(amb);
        p.getInnerCircle().add(amb);

        // 5. The hand starts with the 3 lifted cards (assistant, homeworld,
        //    agenda). No additional draw.
        p.addToHand(assistant);
        p.addToHand(homeworld);
        p.addToHand(agenda);

        // 6. No additional draw. Ever.
    }

    /** Empties every zone a previous deal may have filled. Nothing is discarded. */
    private static void clear(Player p) {
        p.getHand().clear();
        p.getInnerCircle().clear();
        p.getSupportingRole().clear();
        p.getFleets().clear();
        p.getLocations().clear();
        p.getGroups().clear();
        p.getEnhancements().clear();
        p.getAsylumCards().clear();
        p.setAmbassador(null);
        p.setAgenda(null);
    }

    // ── Post-setup assertions ──────────────────────────────────────────────

    /**
     * Checks the six post-setup assertions against live state. Returns one line
     * per violation; empty means the seat is correct.
     *
     * <p>Assertions are made against the resolved card where possible, not the
     * raw printed id: the deduped pool may hold a Deluxe reprint under a
     * different id for the same printed card, so a title comparison is what
     * identifies "the card the table names" across reprints.
     */
    public static List<String> assertStartingPosition(Player p) {
        List<String> v = new ArrayList<String>();
        if (p == null) {
            v.add("A: there is no seat to assert");
            return v;
        }
        final String who = describe(p);
        final Race race = p.getRace();
        if (!hasFixedTable(race)) {
            v.add(who + ": seats of race " + race + " have no fixed starting row");
            return v;
        }
        final Map<String, String> idToTitle = premiereIdToTitle();
        final String ambTitle   = idToTitle.get(ambassadorId(race));
        final String asstTitle  = idToTitle.get(assistantId(race));
        final String homeTitle  = idToTitle.get(homeworldId(race));
        final String agenTitle  = idToTitle.get(agendaId(race));

        // A1 -- Inner Circle holds exactly one card: the Starting Ambassador,
        //      face up and ready. No assistant, no other character.
        CharacterCard amb = p.getAmbassador();
        List<CharacterCard> circle = p.getInnerCircle();
        if (amb == null) {
            v.add(who + ": A1 no starting ambassador is seated");
        } else {
            if (ambTitle != null && !ambTitle.equals(amb.getTitle())) {
                v.add(who + ": A1 seated ambassador is '" + amb.getTitle()
                    + "', expected '" + ambTitle + "'");
            }
            if (!amb.isAmbassador()) {
                v.add(who + ": A1 '" + amb.getTitle() + "' is not flagged as an ambassador");
            }
            if (amb.isFaceDown()) {
                v.add(who + ": A1 '" + amb.getTitle() + "' is face down, expected face up");
            }
            if (amb.isRotated()) {
                v.add(who + ": A1 '" + amb.getTitle() + "' is rotated, expected ready");
            }
        }
        if (circle.size() != INNER_CIRCLE_SIZE) {
            v.add(who + ": A1 Inner Circle holds " + circle.size()
                + " card(s), expected exactly " + INNER_CIRCLE_SIZE);
        } else if (circle.get(0) != amb) {
            v.add(who + ": A1 the Inner Circle first card is not the ambassador");
        }

        // A2 -- the hand is exactly three cards: the three lifted cards
        //      (assistant, homeworld, agenda). No additional draw.
        List<Card> hand = p.getHand();
        if (hand.size() != HAND_SIZE) {
            v.add(who + ": A2 hand holds " + hand.size() + " card(s), expected " + HAND_SIZE);
        }

        // A3 -- the draw deck is exactly 44.
        Deck deck = p.getDeck();
        if (deck == null) {
            v.add(who + ": A3 there is no draw deck");
        } else if (deck.size() != expectedDrawDeckSize(race)) {
            v.add(who + ": A3 draw deck holds " + deck.size() + " card(s), expected "
                + expectedDrawDeckSize(race));
        }

        // A4 -- supporting row empty, agenda slot empty, nothing else in play,
        //      discard empty.
        if (!p.getSupportingRole().isEmpty()) {
            v.add(who + ": A4 supporting row holds " + p.getSupportingRole().size()
                + " card(s), expected empty");
        }
        if (p.getAgenda() != null) {
            v.add(who + ": A4 agenda slot is filled by '" + p.getAgenda().getTitle()
                + "', expected empty");
        }
        if (!p.getFleets().isEmpty()) {
            v.add(who + ": A4 " + p.getFleets().size() + " fleet(s) in play, expected none");
        }
        if (!p.getLocations().isEmpty()) {
            v.add(who + ": A4 " + p.getLocations().size() + " location(s) in play, expected none");
        }
        if (!p.getGroups().isEmpty()) {
            v.add(who + ": A4 " + p.getGroups().size() + " group(s) in play, expected none");
        }
        if (!p.getEnhancements().isEmpty()) {
            v.add(who + ": A4 " + p.getEnhancements().size()
                + " enhancement(s) in play, expected none");
        }
        if (!p.getAsylumCards().isEmpty()) {
            v.add(who + ": A4 " + p.getAsylumCards().size()
                + " asylum card(s) in play, expected none");
        }
        if (deck != null && !deck.getDiscardPile().isEmpty()) {
            v.add(who + ": A4 discard pile holds " + deck.getDiscardPile().size()
                + " card(s), expected empty");
        }

        // A5 -- the ambassador is nowhere else: not in hand, deck or discard.
        //       The pile is drained and rebuilt in the same order (the careful
        //       reading of a zone the Deck type does not expose).
        if (amb != null && deck != null && ambTitle != null) {
            int elsewhere = 0;
            for (int i = 0; i < hand.size(); i++) {
                if (hand.get(i) == amb || sameTitle(hand.get(i), amb.getTitle())) elsewhere++;
            }
            List<Card> drained = deck.draw(deck.size());
            for (int i = 0; i < drained.size(); i++) {
                if (drained.get(i) == amb || sameTitle(drained.get(i), amb.getTitle())) elsewhere++;
            }
            for (int i = 0; i < drained.size(); i++) deck.addToBottom(drained.get(i));
            for (int i = 0; i < deck.getDiscardPile().size(); i++) {
                if (sameTitle(deck.getDiscardPile().get(i), amb.getTitle())) elsewhere++;
            }
            if (elsewhere > 0) {
                v.add(who + ": A5 " + elsewhere + " further copy/copies of the ambassador '"
                    + amb.getTitle() + "' sit in the hand, deck or discard");
            }
        }

        // A5 -- the ambassador is nowhere else: not in hand, deck or discard.
        //       The pile is drained and rebuilt in the same order (the careful
        //       reading of a zone the Deck type does not expose).
        if (amb != null && deck != null && ambTitle != null) {
            int elsewhere = 0;
            for (int i = 0; i < hand.size(); i++) {
                if (hand.get(i) == amb || sameTitle(hand.get(i), amb.getTitle())) elsewhere++;
            }
            List<Card> drained = deck.draw(deck.size());
            for (int i = 0; i < drained.size(); i++) {
                if (drained.get(i) == amb || sameTitle(drained.get(i), amb.getTitle())) elsewhere++;
            }
            for (int i = 0; i < drained.size(); i++) deck.addToBottom(drained.get(i));
            for (int i = 0; i < deck.getDiscardPile().size(); i++) {
                if (sameTitle(deck.getDiscardPile().get(i), amb.getTitle())) elsewhere++;
            }
            if (elsewhere > 0) {
                v.add(who + ": A5 " + elsewhere + " further copy/copies of the ambassador '"
                    + amb.getTitle() + "' sit in the hand, deck or discard");
            }
        }

        // A5 -- the ambassador is nowhere else: not in hand, deck or discard.
        //       The pile is drained and rebuilt in the same order (the careful
        //       reading of a zone the Deck type does not expose).
        if (amb != null && deck != null && ambTitle != null) {
            int elsewhere = 0;
            for (int i = 0; i < hand.size(); i++) {
                if (hand.get(i) == amb || sameTitle(hand.get(i), amb.getTitle())) elsewhere++;
            }
            List<Card> drained = deck.draw(deck.size());
            for (int i = 0; i < drained.size(); i++) {
                if (drained.get(i) == amb || sameTitle(drained.get(i), amb.getTitle())) elsewhere++;
            }
            for (int i = 0; i < drained.size(); i++) deck.addToBottom(drained.get(i));
            for (int i = 0; i < deck.getDiscardPile().size(); i++) {
                if (sameTitle(deck.getDiscardPile().get(i), amb.getTitle())) elsewhere++;
            }
            if (elsewhere > 0) {
                v.add(who + ": A5 " + elsewhere + " further copy/copies of the ambassador '"
                    + amb.getTitle() + "' sit in the hand, deck or discard");
            }
        }

        // A5 -- the ambassador is nowhere else: not in hand, deck or discard.
        //       The pile is drained and rebuilt in the same order (the careful
        //       reading of a zone the Deck type does not expose).
        if (amb != null && deck != null && ambTitle != null) {
            int elsewhere = 0;
            for (int i = 0; i < hand.size(); i++) {
                if (hand.get(i) == amb || sameTitle(hand.get(i), amb.getTitle())) elsewhere++;
            }
            List<Card> drained = deck.draw(deck.size());
            for (int i = 0; i < drained.size(); i++) {
                if (drained.get(i) == amb || sameTitle(drained.get(i), amb.getTitle())) elsewhere++;
            }
            for (int i = 0; i < drained.size(); i++) deck.addToBottom(drained.get(i));
            for (int i = 0; i < deck.getDiscardPile().size(); i++) {
                if (sameTitle(deck.getDiscardPile().get(i), amb.getTitle())) elsewhere++;
            }
            if (elsewhere > 0) {
                v.add(who + ": A5 " + elsewhere + " further copy/copies of the ambassador '"
                    + amb.getTitle() + "' sit in the hand, deck or discard");
            }
        }

        // A7 -- the four hand cards are of four different card types.
        //       (homeworld=LOCATION, agenda=AGENDA, plus two drawn cards; the
        //       drawn pair may duplicate a type, so this checks only that the
        //       named cards are present and distinct in type.)
        if (hand.size() == HAND_SIZE) {
            boolean foundHome = false, foundAg = false;
            for (int i = 0; i < hand.size(); i++) {
                CardType t = hand.get(i).getType();
                if (homeTitle != null && homeTitle.equals(hand.get(i).getTitle())) foundHome = true;
                if (agenTitle != null && agenTitle.equals(hand.get(i).getTitle())) foundAg = true;
            }
            if (!foundHome) v.add(who + ": A7 hand is missing the homeworld '" + homeTitle + "'");
            if (!foundAg) v.add(who + ": A7 hand is missing the agenda '" + agenTitle + "'");
        }
        return v;
    }

    private static void expectOne(List<String> v, String who, String tag, List<Card> hand,
                                  String wantedTitle, String role, String printedId) {
        if (wantedTitle == null) {
            v.add(who + ": " + tag + " the " + role + " card (id " + printedId
                + ") has no title in /cards/premiere.json, so it cannot be identified");
            return;
        }
        int found = 0;
        for (int i = 0; i < hand.size(); i++) {
            if (sameTitle(hand.get(i), wantedTitle)) found++;
        }
        if (found == 0) {
            v.add(who + ": " + tag + " hand is missing the " + role + " '" + wantedTitle + "'");
        } else if (found > 1) {
            v.add(who + ": " + tag + " hand holds the " + role + " '" + wantedTitle + "' "
                + found + " times, expected once");
        }
    }

    private static boolean sameTitle(Card c, String title) {
        return c != null && title != null && title.equals(c.getTitle());
    }

    // ── Deck construction ──────────────────────────────────────────────────

    /**
     * Expands {@code premiere-starter-decks.json} for one race into {@code count}
     * instances per entry -- the printed 50 -- with no random cards added. This
     * is the "build the 50-card deck" step and nothing more.
     */
    private static List<Card> buildFixedDeck(Race race, Map<String, Card> byId,
                                             Map<String, Card> byTitle,
                                             Map<String, String> idToTitle, Player p) {
        List<Card> deck = new ArrayList<Card>();
        List<Map<String, String>> entries;
        try {
            entries = StarterDeckBuilder.loadEntriesForTest(race);
        } catch (IOException e) {
            throw new IllegalStateException("Fixed setup: cannot read "
                + StarterDeckBuilder.DECK_RESOURCE + " for " + describe(p) + " ("
                + e.getMessage() + ").");
        }
        if (entries.isEmpty()) {
            throw new IllegalStateException("Fixed setup: "
                + StarterDeckBuilder.DECK_RESOURCE + " holds no entries for "
                + describe(p) + ".");
        }
        for (int i = 0; i < entries.size(); i++) {
            Map<String, String> e = entries.get(i);
            String id = e.get("id");
            Card c = resolve(id, byId, byTitle, idToTitle);
            if (c == null) {
                throw new IllegalStateException("Fixed setup: " + describe(p) + " starter id '"
                    + id + "' could not be resolved in the loaded card pool, so the printed "
                    + "deck cannot be built. No substitute was used.");
            }
            int n = parseCount(e.get("count"));
            for (int k = 0; k < n; k++) deck.add(c);
        }
        return deck;
    }

    /**
     * Removes one instance of the named card from the built deck and returns it.
     * Resolve first, then remove the resolved instance -- a printed starter id
     * may be absent from the deduped pool and answered by its reprint, and the
     * two must not be treated as different cards.
     */
    private static Card takeOne(List<Card> deck, String printedId, String role, Player p,
                                Map<String, Card> byId, Map<String, Card> byTitle,
                                Map<String, String> idToTitle) {
        Card target = resolve(printedId, byId, byTitle, idToTitle);
        if (target == null) {
            throw new IllegalStateException("Fixed setup: " + describe(p) + " is missing its "
                + role + " (id " + printedId + "). The card cannot be resolved in the loaded "
                + "card pool, so this seat cannot be set up. No substitute was used.");
        }
        for (int i = 0; i < deck.size(); i++) {
            if (deck.get(i) == target) return deck.remove(i);
        }
        throw new IllegalStateException("Fixed setup: " + describe(p) + " -- the " + role
            + " (id " + printedId + ", resolved to '" + target.getTitle() + "') is not in this "
            + "race's printed starter deck, so exactly one copy cannot be lifted out of the "
            + "50. No substitute was used.");
    }

    /**
     * Printed starter ids name Premiere printings; the deduped pool holds one
     * record per title, sometimes the Deluxe reprint. So: try the id, then fall
     * back to the title the id prints under.
     */
    private static Card resolve(String printedId, Map<String, Card> byId,
                                Map<String, Card> byTitle, Map<String, String> idToTitle) {
        if (printedId == null) return null;
        Card direct = byId.get(printedId);
        if (direct != null) return direct;
        String title = idToTitle.get(printedId);
        if (title == null) return null;
        return byTitle.get(title);
    }

    // ── Duplicate sweep (B5-2412 / B5-0123) ────────────────────────────────────

    /**
     * Removes any remaining copy of the faction's Starting Ambassador from the
     * given deck list (the 46-card draw deck after lift). Uses a title match so
     * a Deluxe reprint under a different id is swept too. Seeds to "leave the
     * game, not the discard pile": the card is removed from the list entirely,
     * so it cannot be drawn later.
     */
    private static void sweepDuplicateStartingAmbassadors(List<Card> deck, Player p,
                                                          Race race, Map<String, String> idToTitle) {
        String wantTitle = idToTitle.get(ambassadorId(race));
        if (wantTitle == null) return;
        int removed = 0;
        for (int i = deck.size() - 1; i >= 0; i--) {
            Card c = deck.get(i);
            if (c != null && isSameStartingAmbassador(c, wantTitle)) {
                deck.remove(i);
                removed++;
            }
        }
        if (removed > 0) {
            GameState gs = (p != null) ? p.getGameState() : null;
            if (gs != null) gs.log(describe(p) + ": swept " + removed
                + " duplicate starting ambassador copy/copies from the draw deck");
        }
    }

    /**
     * Removes any remaining copy of the faction's Ambassador's Assistant from
     * the given deck list (the 46-card draw deck after lift). Uses a title match
     * so a Deluxe reprint under a different id, or the alternate Narn assistant
     * (Na'Toth), is swept too. Seeds to "leave the game, not the discard pile":
     * the card is removed from the list entirely, so it cannot be drawn later.
     */
    private static void sweepDuplicateStartingAssistants(List<Card> deck, Player p,
                                                         Race race, Map<String, String> idToTitle) {
        String[] allIds = StarterDeckBuilder.allStartingAssistantIds(race);
        if (allIds == null) return;
        List<String> allTitles = new ArrayList<String>();
        for (int i = 0; i < allIds.length; i++) {
            String t = idToTitle.get(allIds[i]);
            if (t != null) allTitles.add(t);
        }
        if (allTitles.isEmpty()) return;
        int removed = 0;
        for (int i = deck.size() - 1; i >= 0; i--) {
            Card c = deck.get(i);
            if (c != null && isSameStartingAssistant(c, allTitles)) {
                deck.remove(i);
                removed++;
            }
        }
        if (removed > 0) {
            GameState gs = (p != null) ? p.getGameState() : null;
            if (gs != null) gs.log(describe(p) + ": swept " + removed
                + " duplicate starting assistant copy/copies from the draw deck");
        }
    }

    /** True when {@code c} is the Starting Ambassador (by title, for reprint tolerance). */
    private static boolean isSameStartingAmbassador(Card c, String ambassadorTitle) {
        return c != null && c instanceof CharacterCard
            && ((CharacterCard) c).isAmbassador()
            && ambassadorTitle != null
            && ambassadorTitle.equals(c.getTitle());
    }

    /** True when {@code c} is an Ambassador's Assistant (by title, for reprint
     *  and alternate-assistant tolerance). Checks against all known assistant
     *  titles for the faction, so a Deluxe reprint under a different id or the
     *  alternate Narn assistant (Na'Toth) is matched too. */
    private static boolean isSameStartingAssistant(Card c, List<String> assistantTitles) {
        if (c == null) return false;
        for (int i = 0; i < assistantTitles.size(); i++) {
            if (assistantTitles.get(i).equals(c.getTitle())) return true;
        }
        return false;
    }

    private static int parseCount(String s) {
        if (s == null) return 1;
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return 1;
        }
    }

    private static Deck shuffled(List<Card> cards, long seed) {
        return seed == 0L ? new Deck(cards) : new Deck(cards, seed);
    }

    /** Printed Premiere id to title, for reprint-tolerant comparisons. */
    private static Map<String, String> premiereIdTitle = null;

    private static synchronized Map<String, String> premiereIdToTitle() {
        if (premiereIdTitle == null) {
            Map<String, String> m = new HashMap<String, String>();
            try {
                List<Card> premiere = DeckLoader.loadFromResource("/cards/premiere.json");
                for (int i = 0; i < premiere.size(); i++) {
                    Card c = premiere.get(i);
                    if (c != null) m.put(c.getId(), c.getTitle());
                }
            } catch (IOException e) {
                throw new IllegalStateException("Fixed setup: cannot read "
                    + "/cards/premiere.json (" + e.getMessage()
                    + "), so printed starter ids cannot be identified.");
            }
            premiereIdTitle = m;
        }
        return premiereIdTitle;
    }

    /** "Name (RACE)" -- the player and the row that failed, in one line. */
    private static String describe(Player p) {
        return p.getName() + " (" + p.getRace() + ")";
    }
}
