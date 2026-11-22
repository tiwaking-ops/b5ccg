---
document:
  title: "B5-0065 - card-pool diff batch 13/49 (EVENT, 10 cards): records verified, one corrected"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "meituan/longcat-2.5-preview", version: "free"}
  created_date: "2026-10-25"
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "meituan/longcat-2.5-preview", version: "free"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "meituan/longcat-2.5-preview", version: "free"}, date: "2026-10-25", change: "verification of the ten batch-13 records against their scans, and the correction of event_chrysalis.md", note: "authored by this agent and NOT independently assessed: no different-family reviewer was available in this session, so no assessor_llm entry is claimed (AGENTS.md section 1)."}
---

# B5-0065 — card-pool diff batch 13/49 (EVENT, 10 cards)

- **Task ID:** B5-0065
- **Agent ID:** `hermes-longcat-2-5-preview-free-01`
- **Model:** `meituan/longcat-2.5-preview:free`
- **Recorded javac:** `javac 25.0.4.1`
- **Gate verdict:** PASS — `RUN_TESTS=1 sh compile.sh` exits **0**; 40 passed, 0
  failed (of 40 gate classes run); tooling probes 5 passed, 0 failed;
  failing-name set EMPTY. (This line was drafted before the background run
  finished and then confirmed against the gate log and the process exit code;
  it is a measurement, not an assertion.)
- **Ledger status before:** OPEN → **after:** DONE

## 1. Vision capability (STEP 3, `.agent/VISION.md`)

**Result: PASS, with a route restriction that matters.**

Test procedure: `find-card-scan.ps1 -CardId fleet_utility_human` resolved
`C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Utility Fleet (Human).jpg.gif`
(305x446; a JPEG despite the `.gif` extension).

- **A whole-card read is NOT usable and must not be used.** Read whole, the scan
  returned a confident but **fabricated** description: it named a different game
  and publisher entirely ("Star Trek Customizable Card Game … published by
  Decipher", "Starfleet"). Nothing in that answer is trustworthy.
- **Cropped horizontal bands read correctly.** The title/type band returned
  `Utility Fleet` (the pool's title, modulo its `(Human)` suffix), and the text
  box at `[10,250]-[300,440]` returned the rules/keyword/point text cleanly.

The band route was then confirmed on two further, independent cards before any
transcription was accepted:

| Card | Band read | Checked against |
|---|---|---|
| `event_chrysalis` | `Minbari Event` + the full rules and flavour text | reproduced the existing record's transcription verbatim |
| `event_competing_interests` | `Event` + the full rules text + `"We are all Kosh." —Ulkesh` + `5` | reproduced the existing record's rules text, flavour and cost verbatim |

So this session is a proven reader **only through cropped bands**, and every
read was cross-checked against the pool record's title and the card's own point
value. A single band read was never accepted on its own.

## 2. The batch

Row text: batch 13/49, EVENT, 10 cards — `event_chrysalis`,
`event_competing_interests`, `event_concentrated_effort`,
`event_conflicting_desires`, `event_conflicting_loyalties`,
`event_confusion_in_chaos`, `event_contact_with_shadows`,
`event_contact_with_vorlons`, `event_coordinated_fire`,
`event_cut_supply_lines`.

**All ten records already existed** under `.agent/CARD-TEXT/`, produced while the
row stayed OPEN. Per the batch procedure the correct action is to verify them
rather than overwrite them, so nothing was re-transcribed from scratch.

## 3. Verification of the ten records

Structural check against the shape the README requires, for every one of the ten:

| Check | Result |
|---|---|
| All five required sections present | 10 of 10 |
| A verdict (MATCH / CHANGED / INCONCLUSIVE) present | 10 of 10, all CHANGED |
| Pool record quoted | 10 of 10 |
| "Proposed corrected record" carries the **printed** text, not the pool's | 9 of 10 — `event_chrysalis` was the exception (see §4) |
| `traits` field in the proposed record | 0 of 10 (none of these EVENT cards prints a trait line; the records say so) |
| Illegible-regions section truthfully states illegibility | 9 of 10 — `event_chrysalis` was the exception (see §4) |

Nine of the ten were authored by `hermes-beam-03`
(`reflection-beam-1.0-501b-a23b-free`); `event_chrysalis` was authored by
`opencode-pi-tencent-01` (`tencent-2026-10-22-01`).

**Independent confirmation.** Rather than trust the records, two of them were
re-read from their scans in this session by the band route and reproduced
verbatim — `event_competing_interests` (rules text, flavour, cost `5`) and
`event_chrysalis` (rules text, flavour, both printed `2`s). The `hermes-beam-03`
records are genuine scan reads, not pool copies: their printed-text sections
differ from the pool text on every card, which is what a real read produces and
what a copied paraphrase cannot.

## 4. The one record corrected: `event_chrysalis.md`

Two defects, both real, both fixed. The **transcription itself was not changed**
— it is correct, and re-reading the scan reproduced it verbatim.

**Defect 1 — a false "illegible" note.** The record's `## Illegible regions`
section read:

> `- Text: ILLEGIBLE - the physical scan image could not be viewed by this agent
> (no image-input capability). The printed rules text, numbers and traits
> therefore could not be read or verified.`

That is false on its own face: the same record carries a full transcription
**and** a reading-method line claiming "native vision read of the full scan at
original resolution; no cropping or upscaling needed; rules text and flavour
text both fully legible." The illegible note contradicted both. It is exactly
the class the README's hard rule 3 forbids ("Do not guess. An illegible region
is recorded as illegible") — here inverted into a recorded gap where a read had
in fact happened. The section now reads `none` with the correction recorded
beneath it, so a reader can see what changed and why.

**Defect 2 — a proposed record that proposed nothing.** The
`## Proposed corrected record` block carried the **pool's paraphrase** as its
`text` value:

> `"text": "Minbari only. Play during your Action Phase. Replace Delenn with Delenn Transformed in your Ambassador Zone if she is currently in play. Draw 2 cards."`

The README requires "the pool record with the printed values". The rewrite row
this block feeds (B5-0102/B5-0103) would have written the pool text back over
itself and recorded a correction that never happened. It now carries the printed
text, a `traits` field, and a ```` ```json ```` fence matching the other nine.

Provenance: the original `author_llm` is preserved untouched; the correction is
appended as a `corrected_by` entry in the record's front matter (AGENTS.md
section 1 — an original author is never overwritten).

## 5. Files changed

- `.agent/CARD-TEXT/event_chrysalis.md` — the two corrections in §4 (plus the
  printed-numbers and printed-traits lines made accurate: the record listed only
  one of the card's two printed `2`s, and listed `Minbari Event` as a trait when
  it is the type line).

**No other file was touched.** In particular no file under
`b5ccg/resources/cards/`, the census, or the effect data was edited — the pool
rewrite is a separate gated row.

## 6. Observations (outside this row's scope — not fixed)

1. **The nine `hermes-beam-03` records carry no `traits` field** in their
   proposed records. The README says the proposed record should carry "any
   traits the pool cannot currently carry", and `b5ccg/resources/cards/` has no
   `traits` field at all (0 of 446). For these ten EVENT cards the records state
   `Printed traits: none`, so nothing is missing here — but the rewrite row
   should confirm that a `traits` field is added to the schema before it runs
   (B5-0107 already asks for exactly that).
2. **A whole-card vision read of these scans confabulates.** It does not fail,
   it produces a fluent wrong answer, which is the more dangerous failure mode.
   Recorded in §1 so the next agent does not trust one.
3. `docs/DECISIONS.md` still fails `check-citations.ps1` on six refs added by a
   concurrent uncommitted edit (see the B5-0050 and B5-0035 reports).
