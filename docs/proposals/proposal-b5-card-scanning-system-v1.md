---
document:
  title: "Proposal: a structured card-scan transcription protocol (b5 card-scanning system v1)"
  status: "Provisional proposal - candidate-tier, never truth until adopted through a claimed, gated row (AGENTS.md sections 3 and 4). Expected to be AMENDED by the owner with further evidence."
provenance:
  author_llm: {name: "opencode (GLM 5.3 Flash Free)", version: "z-ai/glm-5.3-flash"}
  created_date: "2026-10-30"
  last_modified_date: "2026-10-30"
  last_modified_by_llm: {name: "opencode (GLM 5.3 Flash Free)", version: "z-ai/glm-5.3-flash"}
  evidence:
    - ".agent/REPORTS/2026-10-30-opencode-glm-5-3-flash-free-16-B5-0164.md (the verification report this proposal formalises)"
    - ".agent/CARD-TEXT/char_londo_mollari.md (original Nemotron transcription 2026-10-26 plus the GLM Correction section 2026-10-30)"
    - ".agent/REPORTS/2026-10-29-opencode-b5-londo-scan-01-B5-0163.md (the same-family MATCH verdict this proposal explains)"
    - ".agent/REPORTS/2026-10-29-opencode-glm-4-5-flash-character-card-correction.md (the ungated proposal-sourced pool mass-update that motivates section 7)"
    - ".agent/CARD-TEXT/README.md (the per-card record method this protocol extends)"
    - ".agent/REPORTS/2026-10-30-opencode-glm-5-3-flash-free-16-B5-0165.md (G'Kar verification: first protocol application; resolves the unresolved third badge digit and exposes the pool slot-binding transposition, evidence register row 2)"
    - "docs/RULE_INDEX.md ID RB:I/anatomy-of-a-card (rulebook lines 140-164, the badge colour and position table and the zero-by-absence rule)"
  owner_input: "Human-verified reference values for Londo Mollari provided by the owner on 2026-10-30 (D 4, I 4, Centauri Character, Centauri Starting Ambassador rules text, flavour, no cost; no psi or leadership listed). The 2026-10-30 GLM scan matches the reference on every field; the 2026-10-26 Nemotron transcription does not."
  amendment_plan: "The owner will amend this proposal with further cards scanned incorrectly by nemotron-3.5-super-vl:free and rescanned by glm-5.3-flash. Each amendment appends an evidence row (section 3) and re-ranks the hypotheses (section 4)."
  no_assessor: "authored by this agent; no independent assessment claimed yet"
---

# Card-scanning system v1 (provisional)

## 1. Purpose

`nemotron-3.5-super-vl:free` has produced card transcriptions that do not match
the physical cards. One confirmed instance (Londo Mollari, below) shows a
specific, repeatable failure shape: the model **invents ability badges that are
not printed** and **transcribes pool values into the scan reading**. Single-card
fixes do not stop the class. This proposal defines:

1. the recorded evidence for the failure (section 2 and 3),
2. named hypotheses for why the model fails (section 4),
3. a structured scanning protocol that makes the failure class detectable and
   preventable for ANY scanning agent (section 5),
4. the amendment procedure the owner will use as more misread cards are
   discovered and rescanned (section 6),
5. the adoption path (section 7).

This proposal is **provisional by design**: section 6 exists because more
evidence is coming. Nothing here is truth; adoption is a separate, gated row.

## 2. The Londo Mollari case (the founding evidence)

One scan:
`C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Londo Mollari.jpg.gif`
(20,306 bytes, 305x440). Three readings exist:

| Field | Nemotron record (2026-10-26, B5-0089) | GLM 5.3 Flash scan (2026-10-30, B5-0164) | Owner reference (2026-10-30) |
|---|---|---|---|
| Title | Londo Mollari | Londo Mollari | Londo Mollari |
| Type line | Centauri Character | Centauri Character | Centauri Character |
| Badge count | four circles implied | **exactly two badges** | two stats listed (D, I) |
| Diplomacy | 4 | 4 (green top badge) | 4 |
| Intrigue | 4 | 4 (blue upper-middle badge) | 4 |
| Psi | "0 (psi circle)" — a printed circle claimed | **no purple badge printed**; 0 by absence (`RB:I/anatomy-of-a-card`) | not listed |
| Leadership | "4 (leadership circle)" | **no orange badge printed**; 0 by absence | not listed |
| Proposed record | `leadership: 4` | `leadership: 0` | — |
| Rules text | correct | correct (confirmed) | as quoted |
| Flavour | correct | correct (confirmed) | as quoted |
| Cost | none printed | none printed (confirmed) | "No cost" |

The GLM scan matches the owner's reference on **all seven** fields. The Nemotron
transcription carries **two fabricated print claims**: a leadership circle
printing 4 (no such badge exists anywhere on the card) and a psi circle (no
purple badge is printed). The card prints two badges, top and upper-middle;
the lower-middle and bottom badge slots are empty frame.

**The transposition signature.** The Nemotron record's `leadership: 4` equals
the pool record's then-current `leadership: 4` exactly — the pool structured
line (`diplomacy=5; intrigue=6; psi=0; leadership=4`) sat directly above the
transcription in the same tool output. The invented value is not a plausible
pixel misread; it is the pool value attributed to the scan.

**The verification failure.** The 2026-10-29 B5-0163 "verification" report was
written by a second Nemotron-family agent and returned MATCH. Under AGENTS.md
section 1, a same-family review reproduces the author's blind spots by
construction; it confirmed the fabrication instead of catching it.

## 3. Evidence register (amended per card)

Each newly discovered misread appends one row here and re-ranks section 4.

| # | Card | Nemotron claim | Ground truth | Defect class | Source |
|---|---|---|---|---|---|
| 1 | char_londo_mollari | printed leadership circle "4"; printed psi circle "0" | two badges only: D 4, I 4; no psi, no leadership badge; no cost | badge hallucination + pool transposition | B5-0164 report; owner reference 2026-10-30 |
| 2 | char_gkar | pool claim: diplomacy 4, intrigue 5 | three badges: green D 5, blue I 1, orange L 3; no purple badge (psi 0 by absence) | slot-binding transposition in the pool record (top badge's value filed under Intrigue; the 4 unexplained by the scan); badge digits themselves resolve cleanly to [5, 1, 3] | B5-0165 report; official rules PDFs (G'Kar "Diplomacy of 5") and an intro-game transcript ("Intrigue only of value one", "leadership of three"), both model-free |

*(further rows are appended by the owner's amendments)*

## 4. Why nemotron-3.5-super-vl:free fails (hypotheses, ranked)

Ranked by current evidence; re-ranked as section 3 grows.

- **H1 — Template completion (primary).** The model knows character cards
  "should" have four stat circles and completes the template, reporting
  badges that were never printed. Supported by row 1: two of four reported
  circles do not exist.
- **H2 — Pool anchoring / transposition.** Values from the pool record the
  tool prints are attributed to the scan. Supported by row 1: the invented
  leadership 4 equals the pool's leadership 4. Also supported by row 2 in the
  pool's own right: the printed badge slot values 5 and 1 appear in
  the pool as intrigue 5 (slot-binding transposition) and diplomacy 4
  (unexplained by any printed badge). The model's own record quotes
  the pool structured line immediately above its transcription.
- **H3 — No magnification.** The Nemotron records claim "all print legible at
  native resolution, no cropping or upscaling needed". Badge digits are
  roughly 10-14 px tall at 305x440; a single native-scale read is below the
  reliability threshold for the small badge glyphs, and skipping the zoom
  step removes the only chance to notice an empty badge slot.
- **H4 — Absence-as-zero not applied.** The rulebook states a character with
  no listed rating in an ability has rating 0, and fixes the badge colour and
  position table (`RB:I/anatomy-of-a-card`, lines 140-164). The Nemotron
  record reframes absent stats as printed circles ("0 (psi circle)") instead
  of recording absence — hiding the difference between "the card prints 0 in
  a circle" (which no B5 card does) and "the card prints no badge".
- **H5 — Same-family review blindness.** Nemotron-on-Nemotron verification
  (B5-0163) returned MATCH on a fabricated field. Cross-family review
  (GLM-on-Nemotron, B5-0164) caught it on first read with pixel evidence.

## 5. The structured scanning protocol (the proposed method)

To be applied by ANY agent transcribing a card from its scan; extends
`.agent/CARD-TEXT/README.md` section 2 without superseding it.

**S1. Resolve, never construct.** Find the scan through
`.agent/tools/find-card-scan.ps1 -CardId <premiere-id>`; record bytes and
pixel dimensions. If the tool cannot resolve the title, that is a finding,
not a stop.

**S2. Badge-count first.** Render the FULL card at 2x. Enumerate every ability
badge on the art frame's left edge and record the COUNT and the SLOT POSITIONS
(top / upper-middle / lower-middle / bottom) BEFORE reading any digit. The
four slots and their colours are fixed by the rulebook: Diplomacy Green (Top),
Intrigue Blue (Upper Middle), Psi Purple (Lower Middle), Leadership Orange
(Bottom); Military Red for fleets and locations. A count statement ("this card
prints exactly N badges") is a REQUIRED line in every record.

**S3. Empty slot = absence finding.** For every empty slot, write "no
<colour> (<stat>) badge is printed". Never write "<stat> 0 (circle)". The
stat's zero comes from the rulebook's absence rule, not from ink.

**S4. Per-badge digit, double-render.** For each badge: crop at 10x or more
(high-quality bicubic) AND at least one independent second render (different
scale or nearest-neighbour with contrast). The digit is recorded only if at
least two independent renders agree. Record the letter glyph in the small
circled prefix if legible; if not, record it unresolved — the colour/position
binding is the authority.

**S5. Pool-blind first pass.** Transcribe title, type line, badges, bold
traits, rules text and flavour from the image BEFORE quoting the pool record.
The pool quote then happens once, and every pool value is compared against the
transcription — never copied into it. If the tool prints pool values before
the read is complete (it does), the record's method line must say so.

**S6. Cost orb check.** Render the lower-right corner at 7x-12x. Record
"cost orb printed: <digit>" or "NO COST ORB IS PRINTED" as a positive finding
with the crop evidence.

**S7. Illegibility is recorded, never guessed.** For any region that cannot be
resolved after the protocol's magnification ladder: name the region, list the
magnifications and preprocessing tried, list candidate readings, adopt none,
and mark the affected comparison as not turning on that region. (Existing
model: `.agent/CARD-TEXT/char_gkar.md` section Illegible regions.)

**S8. Method line is mandatory.** Every record states what was done: renders,
scales, crops, where crop artefacts live. A transcription without a method
line is not acceptable evidence.

**S9. Cross-family verification.** Any verification or correction of a record
must come from a different model family (AGENTS.md section 1). A same-family
MATCH verdict is not evidence and must not be cited as confirmation. If no
different-family agent is available, the work is recorded unassessed — never
same-family-confirmed.

**S10. Field-by-field verdict.** MATCH requires naming the fields compared; a
bare MATCH is not a finding (README section 4). Every numeric, badge, trait
and text difference is named with both values side by side.

**S11. Human-reference corpus outranks models.** Where the owner supplies
verified values for a card, they are the ground truth of record; model reads
are scored against them and disagreements are recorded as evidence rows in
section 3.

**S12. Rescans are seeded rows.** A card flagged by this protocol is re-scanned
under a new seeded ledger row (scope card-text/bNN of its batch), producing an
append-only correction or confirmation section in the existing record — the
original transcription is preserved verbatim and its authorship untouched.

## 6. Amendment procedure (how this proposal grows)

1. A misread is discovered (by rescan, human reference, or cross-check).
2. One evidence row is appended to section 3: card, wrong claim, ground truth,
   defect class, source.
3. Section 4 hypotheses are re-ranked against the full table. A hypothesis is
   PROMOTED when it explains the new row, WEAKENED when the row contradicts
   it, and a new hypothesis is added when no current one explains the row.
4. The protocol (section 5) is extended only when a defect class appears that
   the current steps cannot detect. Each extension names the evidence row that
   demands it.
5. Amendments are recorded in `last_modified_by_llm`/`last_modified_date` with
   the author named; the original authorship of section 1 is never overwritten.

First amendment queue (owner-designated): cards scanned incorrectly by
`nemotron-3.5-super-vl:free`, rescanned by `glm-5.3-flash`, starting with the
G'Kar rescan seeded as the first application of this protocol (B5-0165,
scope card-text/b35).

## 7. Scope and adoption

- This proposal edits nothing: no pool, no census, no effect data, no
  CARD-TEXT record, no Java. Each application of the protocol is its own
  claimed, observation-only row.
- Adoption into `.agent/CARD-TEXT/README.md` (making sections S1-S10 the
  standard method) requires a separate claimed docs row and, per AGENTS.md
  section 4, the owner's go-ahead.
- Separately noted for the owner (evidence, not part of this proposal's ask):
  the 2026-10-29 GLM-4.5 Flash report records an ungated mass-update of
  `b5ccg/resources/cards/premiere.json` sourced from a proposal file; the
  printed-vs-pool divergences this creates (Londo among them) need a gated
  resources row to resolve.
