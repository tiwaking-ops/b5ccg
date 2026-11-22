---
document:
  title: "B5-0164 — independent verification re-read of the Londo Mollari scan (correction to B5-0163's record)"
  status: "Observation (.agent/REPORTS/): no authority"
provenance:
  author_llm: {name: "opencode (GLM 5.3 Flash Free)", version: "z-ai/glm-5.3-flash"}
  created_date: "2026-10-30"
  task: "B5-0164"
  scope: "card-text/b37"
  claim_stamped_utc: "2026-10-29T19:20:49Z (host runs UTC+13; local date 2026-10-30)"
---

# B5-0164 — Londo Mollari scan verification

## Why this row exists

The literal scan-and-record task already existed: **B5-0163** (DONE; the ledger
row's Report cell is empty, but an unreferenced, untracked report file exists on
disk — see the Reconciliation section below) names exactly this scan path and
`.agent/CARD-TEXT/char_londo_mollari.md` as its deliverable. That record was
authored 2026-10-26 by a Nemotron-family agent inside batch B5-0089 and carries
a printed-numbers claim I could not reproduce. Seeding a second transcription
row would have duplicated the work and tripped the duplicate census, so
**B5-0164** was seeded instead as an independent verification/correction row.
The assessment is cross-family (GLM assessor, Nemotron author), which AGENTS.md
section 1 requires for independence.

## Method

1. Scan resolved through the sanctioned tool:
   `find-card-scan.ps1 -CardId char_londo_mollari` →
   `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Londo Mollari.jpg.gif`
   (20,306 bytes, 305x440, 24bpp). Pool record printed for comparison.
2. The image was read natively, then re-read three ways: a 6x high-quality
   bicubic strip of the art frame's left edge (x 0-75, y 20-300), a 2x render
   of the full card, and 14x nearest-neighbour contrast crops plus 10x bicubic
   crops of each badge. Average pixel colours of both badge shields were
   sampled as a cross-check.
3. The stat-to-colour mapping was taken from the pinned rulebook,
   `RB:I/anatomy-of-a-card` (lines 140-164; the abilities paragraph states that
   a character with no listed rating in an ability has rating 0 in it, and that
   Diplomacy is Green (Top), Intrigue Blue (Upper Middle), Psi Purple (Lower
   Middle), Leadership Orange (Bottom)).
4. Calibration against sibling records that describe the same badge system
   (`char_disaffected_centauri.md`, `char_dhaliri.md`,
   `char_delenn_transformed.md`): green=Diplomacy, blue=Intrigue, purple=Psi,
   orange=Leadership; an absent badge means the stat prints nothing and reads 0.

## Findings — the scan, as read 2026-10-30

| What | Reading |
|---|---|
| Title | Londo Mollari |
| Type line | Centauri Character |
| Ability badges | Exactly TWO, art frame's left edge: green "4" (top) = Diplomacy 4; blue "4" (below) = Intrigue 4 |
| Psi | No purple badge printed → 0 by absence (`RB:I/anatomy-of-a-card`) |
| Leadership | No orange badge printed → 0 by absence (`RB:I/anatomy-of-a-card`) |
| Influence cost | No cost bubble printed anywhere on the card |
| Bold rank in text box | Centauri Starting Ambassador. |
| Rules text | Centauri Starting Ambassador. If Londo gains a weapon enhancement, he gains a Strife Mark. |
| Flavour | "I want it all back, the way it was." — Londo Mollari |
| Initial marks | None printed (the Strife Mark is conditional via the text, not an initial mark) |

The digits 4 and 4 were confirmed on all three independent renders; the two
badges are the only stat icons on the card (left edge, right edge and full card
checked).

## Verdict on the B5-0163 deliverable

* **CONFIRMED**: title, type line, diplomacy 4, intrigue 4, rules text, bold
  trait sentence, flavour.
* **CORRECTED**: the record's Printed numbers line claims four circles
  (diplomacy 4, intrigue 4, psi 0, leadership 4). The scan prints two. There is
  no psi circle and no leadership circle; printed psi and printed leadership
  are 0 **by absence of a badge**, not by printed circles. The record's
  proposed corrected record carried `leadership: 4`, which would have carried
  the pool's unprinted value into any rewrite; the appended Correction section
  in the record supersedes that field with `leadership: 0`.
* **STALE (not an error when written)**: the record's pool quote omits the
  traits field and its diff item 5 states the pool has no traits field; the
  pool was rewritten afterwards (B5-0103) and now carries
  `traits: ["Centauri Starting Ambassador"]`. The refreshed comparison is in
  the record's Correction section.

## Current pool versus print (premiere.json `char_londo_mollari`, via find-card-scan.ps1)

| Field | Printed | Pool | Verdict |
|---|---|---|---|
| title | Londo Mollari | Londo Mollari | agree |
| type line | Centauri Character | CHARACTER / CHARACTER_CENTAURI | agree |
| cost | none printed | blank | agree |
| diplomacy | 4 | 5 | DIFFERS |
| intrigue | 4 | 6 | DIFFERS |
| psi | 0 (no badge) | 0 | agree |
| leadership | 0 (no badge) | 4 | DIFFERS — no printed basis on this scan |
| traits | Centauri Starting Ambassador (bold) | Centauri Starting Ambassador | agree |
| isAmbassador | supported by printed bold rank | true | agree |
| text | Centauri Starting Ambassador. If Londo gains a weapon enhancement, he gains a Strife Mark. | If Londo gains a weapon enhancement, he gains a Strife Mark | DIFFERS — pool omits the bold sentence and trailing period |

Deluxe note (recorded, not resolved): the store does not label which printing
this scan is. The scanned rules text matches the pool's `de_char_londo_mollari`
text exactly, while `deluxe-text-claims.json` carries a contrary unverified
claim for the Deluxe text. One record per card is filed under the canonical
premiere id per the CARD-TEXT convention.

## Reconciliation with the two 2026-10-29 reports (found on disk, untracked)

Both were located after this row's work was done; neither is referenced from
the B5-0163 ledger row, whose Report cell is empty.

1. `.agent/REPORTS/2026-10-29-opencode-b5-londo-scan-01-B5-0163.md` — a second
   read of the same scan, verdict **MATCH** with the B5-0089 record, repeating
   "Leadership 4" and "Psi 0". **It is not an independent confirmation**: its
   author is a Nemotron-family model, the same family as the original record's
   author, and AGENTS.md section 1 records exactly why a same-family review
   reproduces the author's blind spots by construction. My cross-family,
   pixel-level read (three renders, badge positions checked against the
   rulebook's four-slot scheme — top/upper-middle occupied, lower-middle and
   bottom empty) contradicts the leadership-4 claim and stands as the differing
   observation of record.

2. `.agent/REPORTS/2026-10-29-opencode-glm-4-5-flash-character-card-correction.md`
   — a mass update of `b5ccg/resources/cards/premiere.json` (299 of 446
   characters) sourced from `docs/proposals/premiere-corrected-v1.json`. That
   file is a **proposal**: AGENTS.md section 3 makes proposals candidates that
   are never truth until merged and gated, and the report itself flags
   "Source Authority" as an unresolved issue and names no ledger row. This
   explains the pool state this row measured: Londo now carries diplomacy 5,
   intrigue 6, psi 0, leadership 4 — moving AWAY from the printed card on
   diplomacy (5 vs printed 4) and intrigue (6 vs printed 4), and keeping a
   leadership value with no printed basis on the scan. Recorded as an
   observation; the pool fix is a separate gated row (CARD-TEXT hard rule 1),
   and the escalation belongs to the owner.

## Provenance and authority

This is an observation and carries no authority (AGENTS.md section 3). Files
touched by B5-0164:

* `.agent/CARD-TEXT/char_londo_mollari.md` — appended, attributed Correction
  section plus an `assessor_llm` front-matter entry; the original transcription
  is preserved verbatim and its authorship untouched.
* This report.
* Ledger row B5-0164 (seeded OPEN, flipped DONE), claim and heartbeat files.

No pool, census, effect or Java file was edited; the pool fix is a separate
gated row (CARD-TEXT hard rule 1). No gate was run: `javac 1.8.0_292` (JDK 8)
on PATH is the recorded stop condition for building, and this row touches
nothing compiled. The staged JDK 25 was not needed and not used.
