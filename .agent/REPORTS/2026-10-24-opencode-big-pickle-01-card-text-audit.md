---
document:
  title: "Card-text audit: all 446 titles, pool text against an independent OCR read of the scans"
  status: "Observation (.agent/REPORTS/) - no authority"
provenance:
  author_llm: {name: "opencode (Big Pickle)", version: "big-pickle-2026-10-24-01"}
  created_date: "2026-10-24"
  last_modified_date: "2026-10-24"
  last_modified_by_llm: {name: "opencode (Big Pickle)", version: "big-pickle-2026-10-24-01"}
  reading_method: "Windows.Media.Ocr (WinRT, en-GB), 4x LANCZOS upscale, whole-scan OCR of all 448 files; OCR permitted as a reading method by the owner ruling in docs/DECISIONS.md B5-0115"
  scale: "446 premiere titles, 448 scan files, 443 existing .agent/CARD-TEXT/ records"
  no_assessor: "authored and measured by this agent in this session; no independent assessment is claimed"
---

# Card-text audit - all 446 titles

## 0. Why this exists

The owner reported five cards showing the wrong text in the game - **Peace In
Our Time**, **Level the Playing Field**, **Human Captain**, **Earth**, **Deep
Space Fleet** - and asked whether *all* card text could be checked. This pass
checks all of them, not just the five.

Result in one line: **446 of 446 pool records carry text that is not the
printed text of the card.** Not one title matches. The five the owner spotted
are a sample, not a set of exceptions.

## 1. Method, and what it can and cannot prove

1. **Scans.** The 448 files in
   `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\sorted\`
   were read with the local Windows OCR engine (`Windows.Media.Ocr`, en-GB,
   `OcrEngine.MaxImageDimension`-safe 4x LANCZOS upscale). Output keeps every
   line with its bounding box: `.agent/tmp/ocr-all.json`.
2. **Title-to-scan mapping.** Resolved by title through `MAPPING.json`, not by
   constructing a path, because the sorted directory uses `de_` deluxe stems
   for 383 files and premiere stems for 64, and the AFTERMATH pair uses
   different stems in the two printings (B5-0104). **446 of 446 titles
   resolved**; no title was left unmapped.
3. **Rules text versus flavour.** On these cards the rules box sits above the
   italic flavour block. The split is the largest vertical gap at `y >= 252`,
   with a 12 px threshold. This is a heuristic: on cards with very short rules
   text (notably the bare trait `Multiple.`) the split can mis-assign a line,
   and the affected cards are named in section 4 rather than silently trusted.
4. **Comparison.** Pool `text` from `b5ccg/resources/cards/premiere.json`
   against the OCR rules text, normalised (case, punctuation, whitespace) and
   scored character-wise. Scores are **indicative, not adjudicative**: OCR
   noise depresses them, so a low score alone does not prove a difference.
   The hard finding is the opposite direction - **no card reaches a match**,
   and no card's pool text is a plausible mis-OCR of its printed text.
5. **What this is not.** This is not a vision read, and it is not a
   transcription pass. It is a *screen* that says which cards deserve a record
   re-read. A verdict recorded as CHANGED still needs the record-level
   side-by-side comparison that `.agent/CARD-TEXT/README.md` section 4
   requires. Where the OCR is visibly wrong (`Babybn 5`, `lover`, `rece`) the
   existing record is right and the OCR is the defect - the five cards in
   section 3 show this, and the records for four of them survive the audit
   intact.

## 2. Headline: the pool is a paraphrase layer, and it is nothing else

Measured over all 446 titles (`pool_vs_ocr`, 0.0 = no shared substring,
1.0 = identical):

| Statistic | Value |
|---|---|
| Titles where pool text matches the printed text | **0 / 446** |
| Maximum similarity | 0.429 |
| Mean | 0.101 |
| Median | 0.095 |
| Below 0.20 | 401 |
| Below 0.35 | 442 |
| Above 0.50 | 0 |

The distribution is the shape of a rewrite, not of transcription error. A copy
with OCR noise clusters near 1.0 with a tail downward; this clusters at a tenth
with a hard ceiling at 0.43. The pool is a hand-authored paraphrase layer, as
`.agent/CARD-TEXT/README.md` already states, and this measures how far it is
from the cards across the whole set rather than the nine-card sample that
established it.

The failure modes, in descending order of how badly they mislead a player:

1. **Invented mechanics.** The pool gives a rule the card does not have. Peace
   In Our Time is handed a 20-Influence win condition and an income clause;
   neither is printed.
2. **Merged flavour.** Text that is italic colour on the card is presented as a
   rule. Deep Space Fleet (Human) is the clean example: the card prints
   `Multiple.` and nothing else, and the pool invents a patrol-fleet
   description.
3. **Dropped rules.** The card's actual rule is missing entirely.
4. **Corrupted identity fields.** Level the Playing Field's pool title is
   `Level the Playing Field 3+9` - an errata note glued onto the title string.

## 3. The five cards the owner named

Printed rules text below is the OCR read, with the record's cleaner text where
the record is confirmed correct. Flavour is separated out.

### 1. Peace In Our Time - `agenda_peace_in_our_time`

- **Printed rules:** "Count every 3 points of Babylon 5 influence as 1 power.
  Target a race. You may apply 10 influence plus 1 per fleet of that race in
  play to lower that race's tension toward one other race by 1."
- **Pool says:** "Win Condition: Reach 20 Influence. Ongoing: Gain 1 Influence
  for each round in which no Military conflict occurs."
- **Record:** already correct (`agenda_peace_in_our_time.md`, similarity 0.925
  to OCR - the gap is OCR noise in `Babybn`/`lover`/`rece`).
- **Verdict:** the game's paraphrase is **invented text with an invented win
  condition**. The card is a tension-manipulation agenda with no win condition
  at all.

### 2. Level the Playing Field - `event_level_the_playing_field`

- **Printed rules:** "Target character or fleet may apply its highest ability
  to support or oppose one conflict of your choice (no matter which ability
  would normally be appropriate.)"
- **Pool says:** "Play any time. The player with the most Influence gives 3
  Influence to the player with the least. (Errata: triggering condition is a
  spread of 9 or more Influence between highest and lowest.)"
- **Record:** already correct (`event_level_the_playing_field.md`).
- **Verdict:** two different cards. The pool's "3 Influence / spread of 9"
  text is the **errata note**, not the card. Also the pool title carries the
  `3+9` fragment.

### 3. Human Captain - `char_human_captain`

- **Printed rules:** "Multiple." - that is the whole rules box. Everything
  else on the card is flavour (war-time promotion text).
- **Pool says:** "Generic Human captain. +1 Military to one Human fleet while
  in Inner Circle."
- **Record:** already correct (`char_human_captain.md`).
- **Verdict:** the pool **invents a +1 Military ability**. The card has no
  ability text.

### 4. Earth - `loc_earth`

- **Printed rules:** "Human Homeworld. Location's Military may only be used to
  oppose conflicts targeting this location. Whenever you gain influence from a
  conflict, rotate this location to gain +1 additional influence."
- **Pool says:** "Human homeworld. Human only. Provides 2 Influence per round.
  Cannot be seized by Military conflict."
- **Record:** already correct (`loc_earth.md`).
- **Verdict:** the pool converts a **rotation-triggered bonus** into flat
  income and invents an immunity. Both clauses are wrong and they point in
  opposite directions (the printed card is weaker on defence, stronger on
  payoff).

### 5. Deep Space Fleet (Human) - `fleet_deep_space_human`

- **Printed rules:** "Multiple." Again the whole rules box.
- **Printed flavour:** "It takes 4 jumps to get to Babylon 5 from Earth. Fast
  fleets can make it in three jumps by using a shortcut through Sirius."
- **Pool says:** "Human deep-space patrol fleet."
- **Record:** **defective** - `fleet_deep_space_human.md` prints the flavour
  block under its rules heading, producing
  "Multiple. It takes 4 jumps to get to Babylon 5 from Earth..."
- **Verdict:** the pool text is a description, not a rule; the record also
  needs its rules/flavour split corrected.

## 4. The record layer - 443 files audited

The records are the input a rewrite row would act on, so they were audited
against OCR as well. Counts:

| Status | Count | Meaning |
|---|---|---|
| ok | 369 | rules text agrees with OCR within OCR noise |
| partial | 32 | agrees in part; a clause is dropped or garbled beyond noise |
| missing rules text | 23 | an empty or placeholder rules field where OCR reads text |
| WRONG | 22 | record text disagrees with OCR materially |
| **no record** | **14** | 446 titles against 443 files |

Fourteen titles have **no record at all**, which the ledger's DONE statuses do
not reflect:

- **10 AGENDA cards** with an empty printed-text field:
  `agenda_a_rising_power`, `agenda_as_it_was_meant_to_be`,
  `agenda_defense_in_depth`, `agenda_higher_calling`, `agenda_imperialism`,
  `agenda_infiltrate_and_exploit`, `agenda_growth_in_chaos`,
  `agenda_alliance_of_races`, `agenda_forced_evolution`,
  `agenda_finish_the_war`. (Batch 9 / B5-0061 is ledger-DONE with
  `-` owner and `-` report.)
- **4 GROUP cards**: `group_interstellar_corporation`, `group_isn`,
  `group_imperial_telepaths`, `group_influential_lords`.

Of the 22 WRONG, several are OCR false positives rather than record defects
(the OCR is the weaker reader on small print). The ones that are structural
record defects, not noise:

- **Flavour transcribed as rules** on the whole fleet batch and two characters:
  `fleet_deep_space_centauri`, `fleet_deep_space_human`, `fleet_deep_space_minbari`,
  `fleet_deep_space_narn`, `fleet_utility_human`, `fleet_first_battle_centauri`,
  `fleet_first_battle_minbari`, `fleet_first_battle_narn`,
  `fleet_second_battle_minbari`, `fleet_second_battle_narn`,
  `fleet_third_battle_minbari`, `char_ashan`, `char_carn_mollari`.
- **"No rules text" claimed where the card prints text**: `char_minbari_aide`
  (prints "Religious Caste. Multiple."), `char_narn_agent`, `char_narn_aide`,
  `char_kodath`, `char_lady_morella`.

## 5. Why the game still shows the wrong text

Nothing in this pass wrote to the pool. The rewrite is gated:

- **B5-0103** (rewrite `premiere.json` / `deluxe.json`) is **BLOCKED** on
  B5-0102 being DONE.
- **B5-0102** (the roll-up) is **SUPERSEDED** - its deliverables were judged
  broken by the B5-0108 repair, so the gate it holds can never open as written.
- **B5-0109** (re-read the records that are not reads of the scan) is
  **BLOCKED** with no owner. This audit supplies exactly the evidence its
  acceptance criteria need: 14 missing records, 23 missing rules fields, 13
  flavour-as-rules records, and a whole-pool measurement to bound the work.

So the chain is: no roll-up, therefore no rewrite, therefore the paraphrase
layer stays in the game. Reporting the five cards again will not move it; the
blocker is the missing roll-up.

## 6. Proposed rows (not created - a proposed row belongs in the report, per
B5-0113)

1. **Roll-up, re-scoped to the measurement that exists.** Replace the
   superseded B5-0102 with a row that takes the per-card records *plus* an
   OCR-derived rules text for every card as a second column, and produces the
   corrected pool proposal file. Acceptance: 446 titles exactly once, every
   differing field named, written to `docs/proposals/`, never to
   `b5ccg/resources/cards/`.
2. **Record repair.** Split out the 14 missing records, 23 empty rules fields
   and 13 flavour-as-rules records as a bounded row with those card ids named,
   so B5-0109 does not have to carry all 90 at once.
3. **Defect in the pool's identity fields.** `event_level_the_playing_field`
   carries the errata fragment `3+9` inside its title. This is not a text
   difference and the text rewrite row would not catch it.

The rows drafted from this audit are in `docs/proposals/card-pool-rewrite-v1.md`
section 6 (B5-0119 record repair, B5-0120 rewrite). Neither has been appended to
the ledger and no claim exists.

## 7. Files produced

| Path | Contents |
|---|---|
| `.agent/CARD-TEXT/.work-audit/card-text-audit.csv` | one row per title: pool text, OCR rules, OCR flavour, record text, flag |
| `.agent/CARD-TEXT/.work-audit/card-text-audit.json` | same, with the scores and the per-card flags |
| `.agent/tmp/ocr-all.json` | raw OCR lines with bounding boxes for all 448 scans |
| `.agent/tmp/ocr-all.ps1` | batch OCR script (reusable) |
| `.agent/tmp/ocr-card.ps1` | single-card OCR with coordinates |

No pool file, no census, no effect data and no other agent's card-text record
was edited by this pass. `.agent/CARD-TEXT/.work-audit/` is this pass's own
scratch.
