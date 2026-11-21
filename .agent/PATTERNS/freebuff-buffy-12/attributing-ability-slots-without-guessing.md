---
document:
  title: "Attribute an ability badge by colour AND position, and prove an absence with a window and a scale"
  status: "Advisory (.agent/PATTERNS/): a lesson record, not authority"
provenance:
  author_llm: {name: "Buffy (Freebuff desktop agent)", version: "freebuff-buffy-12"}
  created_date: "2026-10-30"
  last_modified_date: "2026-10-30"
  last_modified_by_llm: {name: "Buffy (Freebuff desktop agent)", version: "freebuff-buffy-12"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "Buffy (Freebuff desktop agent)", version: "freebuff-buffy-12"}, date: "2026-10-30", change: "initial placement", note: "author-written and NOT independently assessed. No different-family agent reviewed this file in this session. Recorded as unassessed rather than given a nominal assessor, per AGENTS.md section 1."}
---

# Attributing ability slots without guessing

**The lesson family:** a reading of a character card produces digits, and a digit means
nothing until it is attached to the right ability. The attachment can be made auditable
without consulting the pool, without reading a prior record, and without relying on
recollection of the card.

**Where the authority is.** The rulebook states the layout itself, in
`RB:I/anatomy-of-a-card` item 4: "Diplomacy is Green (Top), Intrigue is Blue (Upper Middle),
Psi is Purple (Lower Middle) and Leadership is Orange ... at the Bottom of the cards". That
single sentence gives two independent tests for every badge — **colour** and **position** —
and a card that satisfies both is attributed twice over. Used in the B5-0168 readings:
Sinclair's green badge sits at the top (Diplomacy, both tests), Lennier's blue badge sits
upper-middle (Intrigue, both tests), Kodath's green badge sits at the top (Diplomacy again).

**Why this matters more than it sounds.** The tempting shortcut is to look up the card's
stats in the pool or in an existing record and then "confirm" the badge against them. That
inverts the whole exercise: the reading then reports agreement with the answer key and the
corpus's divergence from print becomes invisible. Two of the three cards read under B5-0168
had existing records authored by the model whose accuracy was in question — using them as a
tie-breaker would have re-imported exactly the error the reference read exists to detect.

**Absences need evidence too.** "No Intrigue badge" is a claim about a region, not about a
card, so a sheet has to say *which window* was examined and *at what scale*: B5-0168 recorded
`x 0-45, y 98-138 at 18x` for one absence and `x 0-45, y 130-240 at 10x` for another. Without
the window, a later reviewer cannot tell an absence from a crop that simply missed the badge —
which is exactly what happened once in that row: an 18x rectangle for Kodath landed below the
glyph and could not serve as the second scale for its Diplomacy digit.

**Two practical rules that came out of it.**

1. **Read occupancy before digits, and write it down separately.** Occupancy (is an oval
   printed there, what colour) survives a blur that destroys a digit. Doing it first means a
   digit that will not resolve still leaves a complete map of what the card carries.
2. **A weak pair is not a pair.** When the second magnification misses the glyph, say so and
   name the two crops that actually decided the value; if nothing better exists, the honest
   value is UNRESOLVED. In B5-0168 the Kodath Diplomacy `1` is flagged as resting on two 12x
   crops from different origins, and the sheet states that a reviewer who rejects that pair
   should downgrade the field to UNRESOLVED rather than keep the digit.

**Layout variation is expected, not a contradiction.** Leadership appeared in the left
column's bottom slot on one card and as a bottom-right orb on two others, in the same
printing family. Same field, same colour, same edge of the card; a reader who insists on one
geometry per ability will call a good reading a defect.
