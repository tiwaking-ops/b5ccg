---
document:
  title: "B5-0061 report - card-pool diff batch 9/49 (AGENDA, 10 cards)"
  status: "Advisory (.agent/REPORTS/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (tencent/hy4-preview-free)", version: "opencode-pi-hy4-preview-free-01"}
  task: "B5-0061"
  date: "2026-10-22"
---

# B5-0061 - card-pool diff, batch 9 (AGENDA, 10 cards)

Ten records written, one per card, under `.agent/CARD-TEXT/`:

| premiere id | verdict | record |
| --- | --- | --- |
| `agenda_a_rising_power` | CHANGED | `.agent/CARD-TEXT/agenda_a_rising_power.md` |
| `agenda_alliance_of_races` | CHANGED | `.agent/CARD-TEXT/agenda_alliance_of_races.md` |
| `agenda_as_it_was_meant_to_be` | CHANGED | `.agent/CARD-TEXT/agenda_as_it_was_meant_to_be.md` |
| `agenda_defense_in_depth` | CHANGED | `.agent/CARD-TEXT/agenda_defense_in_depth.md` |
| `agenda_finish_the_war` | CHANGED | `.agent/CARD-TEXT/agenda_finish_the_war.md` |
| `agenda_forced_evolution` | CHANGED | `.agent/CARD-TEXT/agenda_forced_evolution.md` |
| `agenda_growth_in_chaos` | CHANGED | `.agent/CARD-TEXT/agenda_growth_in_chaos.md` |
| `agenda_higher_calling` | CHANGED | `.agent/CARD-TEXT/agenda_higher_calling.md` |
| `agenda_imperialism` | CHANGED | `.agent/CARD-TEXT/agenda_imperialism.md` |
| `agenda_infiltrate_and_exploit` | CHANGED | `.agent/CARD-TEXT/agenda_infiltrate_and_exploit.md` |

**0 MATCH, 10 CHANGED, 0 INCONCLUSIVE.** No `resources`, census or effect-data
file was touched.

## Reading method, and why this row is slow

**No image-vision model was available in this session.** The model driving it
returned "Current model does not support images" for the first scan. Rather than
guess, each card was read by OCR: **easyocr 1.7.2** (`Reader(['en'], gpu=False)`,
CPU, `paragraph=False`) over LANCZOS upscales.

Per card: **six full-card passes** (3x and 4x, each plain / autocontrast /
unsharp-mask) plus a **seventh `detail=1` coordinates pass** at 4x sharp whose
bounding boxes order the lines and recover tokens the full passes dropped. Where
those seven disagreed, extra **8x targeted crops** were taken (three each on
`Growth in Chaos` and `Higher Calling`).

A reading was adopted only where **two or more independent passes agreed**.
Roughly 100 easyocr passes were spent on ten cards; that is why this row took
about two and a half hours of wall clock. Nothing was transcribed from memory,
from the pool, or carried over from another card.

The two hard cases are worth naming, because they are where the method's limits
showed:

* Tokens that OCR loses **entirely** - `gain`/`gains` (`Defense in Depth` twice,
  `Growth in Chaos`), `Your` (`Imperialism`), `top`/`put` (`As It Was Meant To
  Be`), `they` (`Finish the War`), `goals,` (`Infiltrate and Exploit`) - were
  recovered **only** by the coordinates pass, some at confidence 1.00. Every one
  of those lines is ungrammatical without its lost token, which is why they were
  adopted; each recovery is noted in its record.
* Two glyph-level questions survived nine (`Higher Calling`) and nine
  (`Growth in Chaos`) passes unresolved and were recorded as unresolved: the
  word before "questions" in the `Higher Calling` flavour, and whether the bar
  glyph before "power" on `Growth in Chaos` is `1`. The bar glyph is *adopted*
  as `1` (the clause needs a number and the same face prints a flagged `1`
  elsewhere on the card); the flavour word is **not** adopted, even though
  "these" would fit the franchise quote, because that would be guessing.

Where a word was a shape reconstruction rather than a reading - very common: the
face drops `r` and confuses `l`/`I`, so `turn` reads `tum`, `control` reads
`contol`, `target` reads `targel` - the record says so, and flags it. This is
agreement by six passes about the same misread glyphs, which is weaker than six
readings of a clean word, and the reports should not be quoted as if it were.

Every record in this batch is new work from its own scan. The only prior file
consulted was the format template `.agent/CARD-TEXT/group_secret_police.md`;
its transcription-multipass convention is what this row follows, and no reading
was taken from it.

## Findings across the batch

1. **The `text` field is wrong for all ten cards, and wrong in the same way.**
   Every pool record states a win condition and one passive "Ongoing" ability;
   no printed card does. Instead the printed cards carry concrete mechanics -
   rotate-to-use agendas, resource counters, conditional conversions.
2. **No card in this batch prints a "Win Condition" sentence.** Ten of ten carry
   `winCondition: INFLUENCE_20` (or `MOST_INNER_CIRCLE` for `Forced
   Evolution`); none has printed support. This is corroborated externally for
   `Finish the War` by DE-Bukkit-0818, as the task row itself notes.
3. **Three resources exist that the pool has never been told about**: Destiny
   Marks (`As It Was Meant To Be`, `Higher Calling`), Shadow Marks (`Forced
   Evolution`, `Growth in Chaos`), Vorlon Marks (`Higher Calling`). Eleven
   printed references between them, zero in the pool text. Whatever else the
   rewrite does, the **vocabulary** is missing.
4. **Four of ten cards have costs of use** that the pool does not model:
   rotation (`A Rising Power`, `Forced Evolution`, `Growth in Chaos`), actions
   (`As It Was Meant To Be`), spent influence (`Infiltrate and Exploit`: "Apply
   5 influence"), or spent counters (`Forced Evolution`: purge 1 Shadow Mark).
   The pool's templates are all free, always-on "Ongoing" effects.
5. **Two of ten cards have printed **requirements** ("Requires 5 Shadow Marks",
   Forced Evolution) or prerequisites ("cards requiring Shadow Marks", Growth in
   Chaos). No card in the pool has a field for that.
6. **One disjunctive card**: `Infiltrate and Exploit` prints "Choose one of the
   following goals" with three outcomes. It cannot be represented honestly as one
   `text` string, and the rewrite row needs to decide how.
7. **The type line carries information the pool puts in `text`.** Five cards
   print a qualifier on the type line - `Major Agenda` (two), `Human Agenda`,
   `Minbari Agenda`, `Centauri Agenda` - where the pool either writes it as a
   prefix sentence ("Major Agenda.", "Human only.", "Centauri only.") or has
   nothing at all. The qualifiers agree with `subtype` and `faction` in those
   five cases, so this is a *form* difference, not a substance one - except for
   `Higher Calling`, below.
8. **`isMajorAgenda` is confirmed from the print for two cards** (`As It Was
   Meant To Be`, `Forced Evolution`, both printing "Major Agenda") and
   **contradicted for one** (`Higher Calling`, whose type line is a bare
   "Agenda" at confidence 1.00 while the pool says `true`, `subtype`
   `AGENDA_MAJOR`, and even annotates the deluxe printing as "now explicitly
   labelled Major Agenda"). This is the batch's most consequential observation
   and the one most likely to be wrong for a mundane reason: there is one image
   for both printings, so it cannot distinguish "the label was never printed"
   from "this image is the other printing". The record recommends against
   applying that change on one image alone.
9. **The deluxe annotations are largely unsupported.** Four of the ten titles
   carry `(Deluxe text change: ...)` annotations, and every one of them
   annotates text that the printed card does not have (bonus increases to 3;
   also applies when you support the winner; also triggers on Aftermath cards;
   now explicitly labelled Major Agenda). Since each title has a **single**
   image covering both printings, printing differences simply cannot be read off
   this scan set - that is a limit of the evidence, not a finding about the
   annotations.
10. **Identity fields hold up.** Title agrees on all ten cards (one of them only
    after resolving a **file-name defect**: the scan for `Defense in Depth` is
    catalogued as `Defense of Depth.jpg.gif`, found through a verified alias -
    the *card* prints "Defense in Depth" against the pool title). `type`,
    `faction` (via the printed qualifier, or via its absence for `faction: ANY`)
    and the absence of `cost` agree everywhere. **`Higher Calling` is the single
    exception**, on `subtype`/`isMajorAgenda`.
11. Two titles have **no deluxe record at all** (`Alliance of Races`) or none
    found; one title (`Finish the War`) has **two pool records that already
    disagree with each other**, and the printed card matches neither. Both are
    noted in their records as things the rewrite row must settle.

## Two defects seen incidentally, neither fixed here (out of scope: `resources`)

* `b5ccg/resources/cards/deluxe.json` contains a literal **U+FFFD REPLACEMENT
  CHARACTER** inside the `Forced Evolution` record's withdrawn annotation, where
  an em dash used to be: `[WITHDRAWN \ufffd not legal for tournament play.]`.
  Recorded in that card's record as a data observation.
* `agenda_finish_the_war`: the premiere record opens "Minbari agenda." and the
  deluxe record for the same card does not, while both set `subtype`/
  `faction` to the same values. An internal inconsistency in the pool.

## Process observations (not findings about cards)

* My claim (`B5-0061`, scope `card-text/b09`) started at 09:10:32Z against a
  30-min TTL, and this row needed about **two and a half hours** because OCR
  replaces one image look with ~10 passes per card. Liveness was kept by
  heartbeats at 11:33Z and 12:00Z under the three-signal rule. Anyone else doing
  an OCR-only row should expect the same ratio: **a card-text row is not a
  30-minute row once image input is unavailable**, and the honest options are to
  heartbeat diligently or to say up front that the row will overrun its TTL.
* Row `B5-2400` reaped this task's stale claim earlier in the day (before this
  took it), and another agent's claim `B5-0074` now holds scope **`card-text`**
  wholesale, which overlaps the per-batch scopes this row uses
  (`card-text/b09`, alongside `card-text/b15`, `b21`, `b25`). A claim on the
  parent scope and claims on child scopes coexisting is not resolvable by either
  holder; it is reported so the planner can say which is intended.

## Scope and hard rules

Read and followed `.agent/CARD-TEXT/README.md` §6: nothing under
`b5ccg/resources/cards/` touched; no other agent's record edited; no guesses -
illegible regions are recorded as illegible; no reading carried from another
card; one record per card even though none turned out to be a MATCH; the printed
text treated as the specification, with every proposal marked as a proposal for
the separate gated rewrite row.
