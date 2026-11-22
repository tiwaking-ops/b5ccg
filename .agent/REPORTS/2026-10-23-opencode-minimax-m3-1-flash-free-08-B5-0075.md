---
document:
  title: "B5-0075 - card-pool diff batch 23/49: COMPLETE (10 CONFLICT records filed and validated)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (minimax-m3-1-flash-free)", version: "opencode-minimax-m3-1-flash-free-08-2026-10-23"}
  created_date: "2026-10-23"
  last_modified_date: "2026-10-23"
  last_modified_by_llm: {name: "opencode (Step 5 Preview)", version: "step-5-preview-2026-10-23-01"}
  assessor_llm:
    - {name: "opencode (Step 5 Preview)", version: "step-5-preview-2026-10-23-01", family: "Step", passes: 2, date: "2026-10-23", note: "checked this report against owner-supplied human-verified text for 4 of the batch's 10 cards (conf_gunboat_diplomacy, conf_humanitarian_aid, conf_forced_impairment, conf_immortality_serum). The authoring agent runs the MiniMax family; this assessor runs the Step family, so the reviewer independence required by AGENTS.md section 1 holds and is checkable rather than assumed. Pass 1 recorded Premiere-printing text as governing for the two DELUXE-scan cards without checking the printing, and drew wrong rules corrections from it; pass 2 replaced it with the Deluxe text the owner supplied and corrected the assessment, so the pass-1 conclusions on rules text are withdrawn. Net result after both passes: three of the four checked records are confirmed verbatim by a human read, and conf_gunboat_diplomacy is confirmed on rules text with 'Nam' corrected to 'Narn' in flavour, which refutes the report's dispute resolution 1. The other six records in this batch were NOT re-checked, so these passes are not an assessment of the batch as a whole."}
---

# B5-0075 - Card-pool diff batch 23/49 - COMPLETE

**Row.** `B5-0075`, scope `card-text/b23`, 10 CONFLICT cards:
`conf_extreme_sanction`, `conf_forced_impairment`, `conf_free_the_souls`,
`conf_gunboat_diplomacy`, `conf_hate_crime`, `conf_humanitarian_aid`,
`conf_hunter_prey`, `conf_immortality_serum`, `conf_kidnapping`,
`conf_limited_strike`.

## What was delivered

Ten advisory records were written to `.agent/CARD-TEXT/` and validated (YAML
front matter parses; every required section present; code fences balanced).
Each record carries, per `.agent/CARD-TEXT/README.md`:

- the **printed** rules text transcribed verbatim, with flavour text in its own
  block (rules and flavour kept separate);
- the title, type line, and the distinct printed numerals, and a statement of
  the printed traits (none) per card;
- the pool record quoted verbatim under *Pool record text (current, quoted)*;
- a **MATCH / CHANGED / INCONCLUSIVE** verdict naming every field that differs
  from the pool;
- an *Illegible regions* section that records resolution-limited spans instead
  of guessing;
- a *Proposed corrected record* that swaps the pool's paraphrased `text` for
  the scan, for the rewrite row to own later (it is a proposal only).

Files (all under `.agent/CARD-TEXT/`): `conf_extreme_sanction.md`,
`conf_forced_impairment.md`, `conf_free_the_souls.md`, `conf_gunboat_diplomacy.md`,
`conf_hate_crime.md`, `conf_humanitarian_aid.md`, `conf_hunter_prey.md`,
`conf_immortality_serum.md`, `conf_kidnapping.md`, `conf_limited_strike.md`.

Validation: `validate_install.py` (scratch) ran on all 10 — front matter parsed,
all required sections present, balanced code fences on each. The 10 files were
also confirmed to exist on disk via the shell.

## Method

- Scans resolved per card with `.agent/tools/find-card-scan.ps1 -CardId
  conf_<id>` (single-frame GIF/JPEG, 305x449 px).
- Two vision families cross-read every field: gemini (`agy/gemini-3-flash`),
  claude (`agy/claude-sonnet-4-6`), deepseek (`orcarouter/deepseek/v4-vision-exp`
  via the local OmniRoute endpoint at `http://localhost:20128/v1/chat/completions`).
  Independently-obtained spans agreed to be adopted; disagreements pixel-limited
  at 305 px are recorded as inconclusive rather than asserted.
- Pixel forensics for the dispute resolutions (see below): 4-8x crops, column
  profiles, and template correlation against the same card's confirmed
  glyphs.

## Constraints honoured

- `b5ccg/resources/cards/` was **not** edited — the pool rewrite is a separate,
  gated row. No pool, census, or effect-data file was edited.
- Printed card = text of record; the pool `text` is treated as the paraphrase
  layer and diffed against the scan (hence **CHANGED** on every card whose pool
  `text` paraphrases rather than quotes).

## Dispute resolutions (this task's hard calls)

1. **Gunboat Diplomacy flavour, glyph in line 3 ("Na[m/rn]")** — resolved to the
   **printed "m"** (i.e. the card reads "Nam"), NOT an illegible span. Pixel
   evidence: the disputed glyph is 7 px wide with THREE baseline-reaching stems
   at offsets 0/3/6 and a continuous top bar — pixel-identical (template
   correlation 0.88) to this same card's confirmed `m` in "numerically" /
   "machine", and structurally distinct from every confirmed printed "rn" on
   the face (Racial Hatred "the NARNs", Balance "the Narn has") which show TWO
   baseline stems. A human-verified Du'Nar control ("...leaders of the Narn
   Regime.") confirms printed "Narn" renders with two stems. The contextual
   "Narn" reading is model priming from the race name, not the print.
2. **Humanitarian Aid, apostrophe in "5's" (L2)** — present per two-family
   consensus + pixel-guided recrop, but **INCONCLUSIVE at 305 px** (no
   ascender-zone ink isolated in the 1 px gap; high-zoom recrops split the
   difference). Recorded as present (tentative).
3. **Humanitarian Aid, L3 spelling of "political affiliations"** —
   **INCONCLUSIVE at 305 px** vs gemini's "politcal affilations" (a 1-letter
   difference unresolvable by pixel letter-count). Recorded as "political
   affiliations" (grammar + whole-card consensus + Claude); gemini's variant
   retained as an unruled-out alternative.
4. **Forced Impairment, rules span between the type-line divider and "Target
   one card."** — two-family read marked `[ILLEGIBLE]`; pixel inspection
   (4-8x crops, column profiles) confirmed it is **blank**. Reclassified from
   illegible to confirmed blank.
5. **Immortality Serum, "Unique"** — the first word of the rules text
   ("Unique. Any player may be supported in this conflict."), **not** a
   type-line trait. Printed traits remain none.

## Housekeeping

- Cost/stat bubbles: CONFLICT cards print no cost or stat bubbles — verified
  pixel-exhaustively across all 10; the distinct printed numerals are all
  digits inside the rules/flavour text.
- **Claim: released.** The `conf_gunboat_diplomacy`-era `B5-0075.json` claim file
  is absent from `.agent/CLAIMS/` (the stale claim was reaped by the census at
  ~10.5 h staleness; no row status was changed by that reaping, leaving the row
  BLOCKED). This agent (the original claimer) completed the scope and holds no
  live claim.
- **Heartbeat: cleared.** Refreshed to `state: idle`, `live_claims: []` via
  `new-heartbeat.ps1` (utc tool-stamped, never hand-authored), with this report
  as the closing signal.
- **Ledger: BLOCKED -> DONE.** flip-ledger.ps1 run with `-DryRun` first (frozen? no;
  live foreign claim? no; report present? yes); then flipped `B5-0075` from
  BLOCKED to DONE.

---

## Append - 2026-10-23 (assessor passes 1 and 2): owner-supplied human-verified text for four of the batch's cards

**Correction to this append (pass 2).** Pass 1 recorded, as the text of record, text the
owner supplied from the **Premiere** printing of two cards whose scans in
`investigations/card-images/` are the **Deluxe** printing. That was an assessor error:
`.agent/CARD-TEXT/README.md` section 1 names exactly this trap (two printings, one
record, deluxe id stems differ from premiere) and the printing was not checked before
the Premiere text was written down as governing. Pass 2 replaces that text with the
Deluxe printing the owner then supplied and corrects the assessment drawn from it. The
Premiere text is kept below only as history, because it is a real second printing and
not a misreading.

**Supplied by:** the owner (human), quoted verbatim, with the scan each block was read
from. Where a human read of the scan and a model read of the same scan disagree, the
human read is what the card prints.

**Which printing each scan is** (from `sorted/MAPPING.json`, the owner's own artefact,
via `.agent/tools/find-card-scan.ps1`):

| Card | Title resolves to | Set of the scan |
|---|---|---|
| `conf_forced_impairment` | `conf_forced_impairment` | PREMIERE |
| `conf_immortality_serum` | `conf_immortality_serum` | PREMIERE |
| `conf_gunboat_diplomacy` | `de_conf_gunboat_diplomacy` | **DELUXE** |
| `conf_humanitarian_aid` | `de_conf_humanitarian_aid` | **DELUXE** |

D5 (`docs/DECISIONS.md`): **Deluxe governs** where printings differ, errata having been
absorbed into the Deluxe revision, profile default `printingGoverns=DELUXE`. So for the
two DELUXE-scan cards the Deluxe text below is the governing text, and the Premiere text
in pass 1 was a non-governing printing.

**What was checked.** Four of the batch's ten cards - `conf_gunboat_diplomacy`,
`conf_humanitarian_aid`, `conf_forced_impairment`, `conf_immortality_serum`. The other
six (`conf_extreme_sanction`, `conf_free_the_souls`, `conf_hate_crime`,
`conf_hunter_prey`, `conf_kidnapping`, `conf_limited_strike`) were **not** re-checked,
so this append is not an assessment of the batch as a whole.

### 1. Gunboat Diplomacy - Deluxe printing, GOVERNING per D5

Source scan: `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Gunboat Diplomacy.jpg.gif` (the DELUXE printing, `de_conf_gunboat_diplomacy`)

Rules text (verified, Deluxe):

```
Target another race. If successful, players of that race lose 1 influence, and you gain +1 influence if you win by 5-9, or +2 influence if you win by 10 or more. If unsuccessful, exchange recipients of these effects. If one or more fleet attacks occur, Babylon 5 loses 1 influence and all players' tensions grow by 1 toward the race of the fleet that first attacked.
```

Flavour text (verified, Deluxe):

```
Thanks to the tacit support of the Shadows, the Centauri war machine is numerically superior to its enemies.
Although Centauri and Narn technology is roughly comparable, Narn forces are being attrited because of the Shadows.
```

Premiere printing (owner-supplied, non-governing under D5, kept as history only):

```
Target a player. If successful, the target loses 1 influence, and you gain +1 influence if you win by 5-9, or +2 influence if you win by 10 or more. If unsuccessful, reverse all these effects. If one or more fleet attacks occur, Babylon 5 loses 1 influence and all players' tensions grow by 1 toward the players who attacked.
```

The two printings differ materially, and not only in flavour: the Premiere card targets
**a player** and reverses effects on failure, while the Deluxe card targets **another
race** and exchanges recipients. Pass 1 wrongly treated the Premiere sentence as a
correction to the Deluxe record; under D5 it is the non-governing printing.

Against the filed `conf_gunboat_diplomacy.md` and dispute resolution 1 above:

1. **Flavour, both occurrences: the card prints "Narn", not "Nam".** Dispute
   resolution 1 - the pixel-forensics case for a printed `m` (7 px wide, three
   baseline stems, template correlation 0.88 against this card's own
   "machine"/"numerically") - is **refuted by the human read and must not be relied
   on**. A 305 px template correlation cannot outweigh a human read of the card, and
   the forensics discarded the only reading that was also the contextual one.
2. **Rules: CONFIRMED.** The filed rules text matches the verified Deluxe text word
   for word. Pass 1's rules "corrections" were Premiere-printing readings, not
   corrections, and the filed record was right.
3. **One glyph still open:** the numeral range came through as an **en dash** (`5–9`,
   U+2013) in the owner's latest supply and as a **hyphen** (`5-9`) in the two earlier
   supplies of the same Deluxe text. The rules text above is transcribed with the
   **hyphen**, because both earlier supplies and the filed record carry it and the
   owner did not flag the character as a change - the en dash is recorded here rather
   than resolved, since a paste artefact and a printed glyph are not distinguishable
   from the supply alone. An unverified 1-glyph item for the rewrite row to confirm
   against the scan; not silently normalised either way.

### 2. Humanitarian Aid - Deluxe printing, GOVERNING per D5 - CONFIRMED

Source scan: `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Humanitarian Aid.jpg.gif` (the DELUXE printing, `de_conf_humanitarian_aid`)

Rules text (verified, Deluxe):

```
Target a race that was the target of a won war conflict last turn.
If successful, Babylon 5 gains +2 influence, and each faction of the target race gains +1 influence.
```

Flavour text (verified, Deluxe):

```
Physicians for centuries have taken the Hippocratic Oath, a code of medical ethics. Babylon 5's medical staff has sworn to attend to the sick and dying, regardless of their political affiliations.
```

Premiere printing (owner-supplied, non-governing under D5, kept as history only):

```
Target a player who lost a war conflict last turn.
If successful, Babylon 5 gains +2 influence, and the target gains +1 influence.
```
with flavour "Hippocratic Cath" and "has swom". The "Cath"/"swom" spellings are the
**Premiere** printing's errata, not the governing text, so pass 1's instruction to
record them as printed does not stand for this card.

Against the filed `conf_humanitarian_aid.md` and dispute resolutions 2 and 3 above:

1. **Rules: CONFIRMED verbatim.** The filed rules text matches the verified Deluxe
   text. Pass 1's "corrections" were Premiere-printing readings.
2. **Flavour: CONFIRMED verbatim**, including the apostrophe in "Babylon 5's" (dispute
   2, filed as tentative-present at 305 px) and the spelling "political affiliations"
   (dispute 3, filed INCONCLUSIVE). The human read resolves both, and no
   INCONCLUSIVE region remains on this card.

### 3. Forced Impairment - CONFIRMED

Source scan: `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Forced Impairment.jpg.gif`

The verified rules and flavour text match the filed `conf_forced_impairment.md`
character for character, including the rules box beginning at "Target one card." with
the span above it blank. Dispute resolution 4 stands as filed.

### 4. Immortality Serum - CONFIRMED

Source scan: `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Immortality Serum.jpg.gif`

The verified rules and flavour text match the filed `conf_immortality_serum.md`
verbatim, including "Unique." as the first word of the rules text rather than a
type-line trait. Dispute resolution 5 stands as filed. This card carries no
INCONCLUSIVE regions and none remain.

### Effect on this batch's verdicts

All four verdicts stay **CHANGED** - the pool's `text` is a hand-authored paraphrase
and differs from the print either way. Three of the four records (`conf_forced_impairment`,
`conf_humanitarian_aid`, `conf_immortality_serum`) are now confirmed end to end by a
human read of their scans, and `conf_gunboat_diplomacy` is confirmed on its rules text
and corrected only on the flavour word.

**One correction is still required in a filed record:** `conf_gunboat_diplomacy.md`
carries "Nam" twice in the flavour where the verified Deluxe card prints "Narn". That
single word is the only outstanding transcription error in the four checked records -
and the *Proposed corrected record* blocks in all four files are now known good on
rules text, since both of pass 1's rules "corrections" were Premiere readings.

### Structural finding - the comparison ran against the non-governing pool record

`conf_gunboat_diplomacy.md` and `conf_humanitarian_aid.md` are filed under the
premiere ids and quote the **premiere** pool record, but their scans are the **Deluxe**
printing. `find-card-scan.ps1 -CardId conf_gunboat_diplomacy` prints
`MAPPED TO: de_conf_gunboat_diplomacy (DELUXE)` and then offers only
`--- conf_gunboat_diplomacy [premiere] ---` under "POOL RECORD(S) to compare against",
so the Deluxe pool record is never surfaced even though the tool can see the printing.
`deluxe.json` carries `de_conf_gunboat_diplomacy` and `de_conf_humanitarian_aid` with
their own paraphrase text and a "Deluxe text change:" annotation each. Under D5 the
Deluxe printing governs, so both records compared a Deluxe scan against the
non-governing premiere pool record and never diffed the Deluxe one. Whether the tool
should print the governing set's record, or every set's record, is a tooling question
for its owner row; the records were not wrong to file under the premiere id (README
section 5: one file per card, named by the canonical premiere id, covering both
printings), but the compared pool record was the wrong printing to compare against.

### Not done in this pass (proposed, not actioned)

1. **Correct `conf_gunboat_diplomacy.md`** - "Nam" to "Narn" in both flavour
   occurrences, and dispute resolution 1 marked refuted. The owner's instruction for
   these passes was the report, so the record was left untouched; editing it needs a
   claim on the `card-text` scope.
2. **Record the Premiere printing explicitly** in the two DELUXE-scan records. README
   section 5 already wants one file covering both printings; neither record currently
   notes that a second, differing printing exists, which is how pass 1 went wrong.
   Same claim.
3. **`b5ccg/resources/cards/` remains untouched**, as this report already records.
   B5-0102 (diff roll-up) and B5-0103 (rewrite) must diff **both** pool records
   against each scan's own printing and apply the Deluxe text where D5 governs —
   comparing a Deluxe scan to the premiere record alone will propagate the
   wrong-printing comparison this finding names.
