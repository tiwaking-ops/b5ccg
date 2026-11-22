---
_proposal: true
_status: "candidate"
_authority: "authoritative-premiere-card-data.json"
_authority_note: "Applies only to the four FIXED-rarity records this proposal corrects; the wider card-pool census now has a registered Source of Truth: authoritative-premiere-card-data.json (designated 2026-11-13, B5-0262). This proposal's authority reference was repointed 2026-11-13."
_markers_added: "2026-11-06, B5-0236"
document:
  title: "Proposal: rewrite the card pool from the printed cards (card-pool rewrite v1)"
  status: "Candidate - not truth. Requires the rows drafted in section 6 and a green gate to become truth (AGENTS.md section 4)."
provenance:
  author_llm: {name: "opencode (Big Pickle)", version: "big-pickle-2026-10-24-01"}
  created_date: "2026-10-24"
  last_modified_date: "2026-10-24"
  last_modified_by_llm: {name: "opencode (Big Pickle)", version: "big-pickle-2026-10-24-01"}
  evidence:
    - ".agent/REPORTS/2026-10-24-opencode-big-pickle-01-card-text-audit.md"
    - ".agent/CARD-TEXT/.work-audit/card-text-audit.json"
    - ".agent/CARD-TEXT/README.md (the per-card record method)"
  no_assessor: "authored by this agent; no independent assessment claimed"
---

# Card-pool rewrite v1

## 1. Problem

`b5ccg/resources/cards/premiere.json` and `deluxe.json` hold a **hand-authored
paraphrase layer** in the `text` field. Measured over the whole pool on
2026-10-24 against an independent OCR read of all 448 scans:

- **0 of 446** pool texts match the printed card.
- Maximum similarity 0.429, median 0.095, none above 0.50.
- The paraphrase invents mechanics (Peace In Our Time gets a 20-Influence win
  condition it does not print), merges flavour into rules (Deep Space Fleet
  (Human) prints only `Multiple.`), and drops rules.
- One identity field is corrupted by an errata fragment: the title
  `Level the Playing Field 3+9`.

The owner ruled the printed cards are the **text of record**. The game renders
`card.getText()`, so the paraphrase is what players see.

## 2. Why the existing rows did not fix it

| Row | State | Why it gates this work |
|---|---|---|
| B5-0102 | SUPERSEDED | The roll-up that would produce the corrected data was judged broken and marked superseded. It cannot reach DONE, so B5-0103 can never unblock. |
| B5-0103 | BLOCKED | The rewrite, gated on B5-0102. Correct in intent, unopenable as written. |
| B5-0109 | BLOCKED | Re-read the records that are not reads of the scan. No owner; criteria scoped to 90 cards. |
| B5-0107 | BLOCKED | The schema cannot carry printed traits and cannot express mark requirements, stat thresholds or replacements. |

This proposal replaces the unopenable gate with a source the repository
already holds: **the per-card records**, which are reads of the scans, not
paraphrases.

## 3. Source hierarchy - what the rewrite writes

For each of the 446 titles, in this order, and never from the pool's current
`text`:

1. **The `.agent/CARD-TEXT` record**, where the record's rules text agrees with
   an OCR read of the same scan. Audited: 369 records agree, 368 of them at
   similarity >= 0.50 and 350 at >= 0.80. These are the printed text, cleaned
   by a reader that saw the image.
2. **A fresh read of the scan**, for the titles whose record is missing, empty
   or demonstrably wrong (section 5). The read must be a vision read or a
   LlamaParse OCR read per B5-0115, and the record must be repaired first.
3. **Nothing.** A title whose scan cannot be read is left unchanged and is
   named in the report. An unchanged wrong string is a visible gap; a guessed
   correct-looking string is not.

The pool's `text` is never a source, not even for a card where it happens to
look plausible. That is the defect being repaired.

### 3.1 Flavour stays out of `text`

The record separates rules from flavour. `text` receives the **rules text
only**. Flavour is not written to `text`, and a trait printed on its own line
(`Multiple.`, `Human Homeworld.`, `Centauri only.`) is part of the rules text
where it functions as a play qualifier.

### 3.2 Structured fields

The records show the pool's **structured behaviour fields** are wrong wherever
the text is wrong (the audit's own examples: Peace In Our Time carries
`winCondition: INFLUENCE_20` for a card with no win condition; Earth carries
`influencePerRound: 2` for a rotation-triggered bonus). v1 rule:

- A structured field is **removed** when the printed text plainly contradicts
  it and the schema can express the absence (a null/absent field).
- A structured field is **left unchanged and flagged** when expressing the
  printed rule needs vocabulary the schema does not have (B5-0107: mark
  requirements, stat thresholds, replacement operations). Those cards are
  listed in the rewrite report as "text corrected, behaviour field still
  wrong", never silently left as if correct.
- **No new structured field is invented** by this row. The engine owner
  decides what a corrected field means for play.

## 4. Acceptance

1. Every one of the 446 titles has a `text` that is a read of its scan, and no
   `text` equals the current paraphrase unless that paraphrase is also a read
   (expected: zero such cases).
2. A probe re-checks every rewritten record against its scan-derived source
   and reports the per-card result; it fails without the change (AGENTS.md
   section 4).
3. The `Level the Playing Field 3+9` title is corrected to
   `Level the Playing Field`; no other identity field changes except where a
   printed value contradicts it and the report names the field.
4. Every structured field removed under section 3.2 is listed with the printed
   text that contradicts it.
5. Every structured field left unchanged under section 3.2 is listed against
   B5-0107.
6. The 150 deluxe text-change annotations are carried as **unverified claims**
   (the existing B5-0103 wording), not as printed text.
7. `RUN_TESTS=1 sh compile.sh` exits 0 with a JDK 9+ `javac` on `PATH`, and the
   failing-name set is identical to the HEAD baseline.
8. No `.agent/CARD-TEXT` record outside this row's named scope is edited.

## 5. What cannot be sourced yet: 46 titles

The rewrite cannot start on these until the source exists. Counts from the
audit; ids are in
`.agent/CARD-TEXT/.work-audit/card-text-audit.json` under `flag`:

| Class | Count | Examples |
|---|---|---|
| No record at all | 14 | `group_isn`, `group_imperial_telepaths`, 10 AGENDA cards (`agenda_a_rising_power` ... `agenda_finish_the_war`) |
| Record has no rules text where the card prints text | 23 | `char_minbari_aide` (prints `Religious Caste. Multiple.`) |
| Record transcribes flavour as rules | 13 | the whole fleet batch, `char_ashan`, `char_carn_mollari` |
| Record text disagrees materially (record defect, not OCR noise) | ~9 | `char_lennier`, `char_disaffected_human`, `char_disaffected_narn`, `agenda_revenge`, `conf_psi_attack`, `enh_luxuries_of_homeworld`, `event_diplomatic_blunder`, `aftermath_public_apology` |

Some titles fall in two classes, so the classes do not sum to 46. The 369
clean records cover the other 400 titles and are ready to rewrite now.

## 6. The rows this proposal asks for

Neither row exists yet. AGENTS.md section 5 wants rows appended with
`.agent/tools/append-ledger.ps1`; the draft text below is **not appended**, and
no claim has been created. Ids assume the next free sequential id is B5-0119.

### Row A - record repair (does not touch the pool)

```
| B5-0119 | OPEN | Card-text record repair before the pool rewrite: bring the 46 titles whose .agent/CARD-TEXT/ record is not a usable read of its scan up to a usable read, so the rewrite has a source for every title. Classes: 14 with no record, 23 whose rules field is empty where the card prints text, 13 that transcribe flavour as rules, ~9 whose record text disagrees with the scan. Method per .agent/CARD-TEXT/README.md, reading method per B5-0115, ids listed in .agent/CARD-TEXT/.work-audit/card-text-audit.json under flag. Acceptance: every listed title has a record whose rules text is a read of the scan with the flavour separated out, every printed number and trait captured, a verdict naming every differing field, illegible regions recorded rather than guessed, no pool or census file edited, report at .agent/REPORTS/2026-10-<date>-<agent-id>-B5-0119.md. | card-text/repair | - | - |
```

### Row B - the rewrite

```
| B5-0120 | OPEN | Card-pool rewrite v1 from docs/proposals/card-pool-rewrite-v1.md (gated: claim ONLY after B5-0119 is DONE and B5-0120 is next in the queue): write the printed rules text of all 446 titles into b5ccg/resources/cards/premiere.json and deluxe.json, sourced from the per-card records and never from the current paraphrase text, with flavour excluded, the title Level the Playing Field corrected, and structured behaviour fields removed only where the printed text plainly contradicts them and flagged to B5-0107 otherwise. Acceptance: each of the 446 titles carries the text of its scan, a probe re-checks every record against its source and fails without the change, every removed structured field is listed with the printed text that contradicts it, the 150 deluxe text-change annotations are recorded as unverified claims, and the gate is green with the HEAD failing-name set. Supersedes the gate on B5-0103, which stays BLOCKED. | resources, docs | - | .agent/REPORTS/2026-10-<date>-<agent-id>-B5-0120.md |
```

Notes for whoever appends them:

- Scope is `resources, docs` on Row B because it writes the pool and its
  report. A multi-scope row may claim only when no live claim holds any named
  scope; at drafting time (2026-10-24) no claim is live.
- Row B is deliberately **not** gated on B5-0102. That gate is the reason the
  current row cannot move, and the correction data it was waiting for now
  exists in a different form.
- B5-0103 should be **flipped to SUPERSEDED**, not DONE, when Row B claims -
  it never delivered.

## 7. Worked deltas - the five cards the owner reported

Proposed `text` values, with the printed rules above and the current value
below. These are the shape every rewritten record takes.

**`agenda_peace_in_our_time`**

```
text: "Count every 3 points of Babylon 5 influence as 1 power. Target a race. You may apply 10 influence plus 1 per fleet of that race in play to lower that race's tension toward one other race by 1."
structured: winCondition INFLUENCE_20 -> removed (the card prints no win condition; report it, and confirm with the engine owner whether an AGENDA may carry none)
```

**`event_level_the_playing_field`**

```
title: "Level the Playing Field 3+9" -> "Level the Playing Field"
text: "Target character or fleet may apply its highest ability to support or oppose one conflict of your choice (no matter which ability would normally be appropriate.)"
```

**`char_human_captain`**

```
text: "Multiple."
(the pool's "+1 Military to one Human fleet while in Inner Circle" is invented; no structured field carries it, so no structured change)
```

**`loc_earth`**

```
text: "Human Homeworld. Location's Military may only be used to oppose conflicts targeting this location. Whenever you gain influence from a conflict, rotate this location to gain +1 additional influence."
structured: influencePerRound 2 -> removed or expressed as the rotation bonus, engine owner's call (B5-0107)
```

**`fleet_deep_space_human`**

```
text: "Multiple."
(flavour "It takes 4 jumps to get to Babylon 5 from Earth..." is not written to text)
```

## 8. Non-goals

- **Does not add a `traits` field.** The pool has none, the printed cards have
  them, and the schema work is B5-0107. v1 keeps a printed trait inside the
  `text` string where it is a play qualifier, and lists the traits it could not
  structure.
- **Does not re-derive the effect data.** B5-0107 gates that on this row.
- **Does not edit `docs/RULE_INDEX.md`, the rulebook, or the census files.**
- **Does not claim to be an independent assessment of any record.** Records
  are repaired by their own row under their own reader; this proposal only
  says which ones need it.
