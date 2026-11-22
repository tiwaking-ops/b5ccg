---
document:
  title: "Proposal: card-scanning system v2 — a value-free read contract with proved absence, a magnification ladder, and pool quarantine"
  status: "Provisional proposal - candidate-tier, never truth until adopted through a claimed, gated row (AGENTS.md sections 3 and 4). Observation only: no pool, census, effect, Java or existing CARD-TEXT record was modified by this document."
provenance:
  author_llm: {name: "opencode (OrcaRouter Auto)", version: "orcarouter/auto", agent_id: "opencode-orcarouter-auto-01"}
  created_date: "2026-10-30"
  last_modified_date: "2026-10-30"
  last_modified_by_llm: {name: "freebuff-buffy-14", version: "freebuff-buffy-2026-10-30-assess-v2", note: "assessment pass only; body unchanged and author_llm untouched"}
  assessor_llm:
    - {name: "freebuff-buffy-14", version: "freebuff-buffy-2026-10-30-assess-v2", family: "Buffy/freebuff", passes: 1, date: "2026-10-30", note: "VERIFIED-WITH-DEFECTS. Re-derived the Delenn canary from the scan and checked defects A-E against the B5-0167 sheets, the seed, the pool and 8 of my own pixel reads; 10 defects are named in .agent/REPORTS/2026-10-30-freebuff-buffy-14-assess-v2.md. This entry supersedes the 'No assessor recorded' sentence in assessment_status above. Limits stated plainly: the author's family is unestablished, so cross-family is unproven; three of the four reference reads section 8 elevates are my own family's, so my agreement with them is not independent evidence; and section 6 is REFUSED rather than verified, because it routes work to my family and the repo contradicts its premise."}
  evidence:
    - "docs/proposals/proposal-b5-card-scanning-system-v1.md (the protocol under test)"
    - ".agent/SEED-B5-0167-nemotron-card-scan-AB-test.md (the two-phase test instrument: value-free Appendix P, sealed Appendix R)"
    - ".agent/REPORTS/2026-10-30-opencode-nemotron-3-5-super-vl-free-01-B5-0167.md (the report produced by nemotron-3.5-super-vl:free under that instrument)"
    - ".agent/CARD-TEXT/.work-b50/passA/ and .agent/CARD-TEXT/.work-b50/passB/ (the 8+8 working sheets produced by that run)"
    - ".agent/CARD-TEXT/char_delenn.md, char_gkar.md, char_susan_ivanova.md, char_vir_cotto.md (independent reads by freebuff-buffy-01; used only as comparison, never as injected reference)"
    - "b5ccg/resources/cards/premiere.json (live pool values for the 8 cards, read but not edited)"
    - "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\ (source scans; all verified JPEG ~305x440 despite .jpg.gif naming)"
  owner_input:
    - "2026-10-30: Buffy is 100% accurate (owner statement)."
    - "2026-10-30: the Delenn card prints 'Dukat', not the canon spelling 'Dukhat'; the print misspelling is deliberate test material, and nemotron's 'Dukhat'/'2259' is therefore wrong on both fields."
    - "2026-10-30: v2 of this document approved for filing as a proposal."
  assessment_status: "No assessor recorded. Authored by this agent; the AARS-style independent assessment is OUTSTANDING. Per AGENTS.md section 1 an assessor must be a different model family; this agent runs behind orcarouter/auto and cannot establish its own family, so no 'different family' claim is made here. Recommended assessor: buffy/freebuff (freebuff-buffy-01), which the owner rates 100% accurate."
  stake_disclosure: "This agent authored the B5-0167 instrument (seed prompt and Appendix P). The four-slot checklist in Appendix P is itself implicated in section 3 defect class T (template completion), so this document criticises its own instrument and must not be treated as a neutral measure of the protocol."
---

# Card-scanning system v2 (provisional)

## 1. What v1 got right, and what B5-0167 showed

v1's core move stands: **reading order matters, and the badge inventory must be
established before any digit is read.** The B5-0167 A/B run confirms that the
order change alone moved two cards (Delenn Diplomacy, Sinclair Intrigue) and that
pool-first reading contaminates the result.

But the same run showed five defects that v1 does not prevent:

| # | Defect | Where it is visible |
|---|---|---|
| A | **Pass A was not uncued.** All 8 pass-A sheets carry protocol vocabulary ("Badge-count line", "Empty-slot findings"), although pass A was defined as an uncued baseline. Contamination came from the instrument, not the model. | `.work-b50/passA/*.md` |
| B | **"Two independent renders" was one image read twice.** `char_gkar.md` (pass B) states "two native renders: Pass A + Pass B" — the same native file read twice is presented as render independence. | `.work-b50/passB/char_gkar.md` line 3 |
| C | **"No ≥10x magnification achievable" is false.** The repo already contains 6x/12x/18x/26x/30x crops and 5x/7x-12x corner crops from another agent's reads, kept under `.agent/CARD-TEXT/.work-b36/`. Steps S4 and S6 were therefore never executed, yet the report records cost digits as positive findings. | `.agent/CARD-TEXT/char_gkar.md` method line |
| D | **Internal contradiction went unreported.** The report's summary table row for `char_gkar` reads `5 / 1 / 0 / 0` (Leadership 0) while the sheet feeding that row and the per-card paragraph both read Leadership 3, and the Tier-1/2 reference accepted under B5-0166 is 3. The same table nevertheless reports "none — same answer". | report lines 35-42 |
| E | **Pool coincidences are unexplained.** Ivanova pass B reads D3/I3 = pool exactly, where the independent read is D1/L3/no intrigue. Vir pass B reads D3 = pool, where the independent read is D2. Delenn is three-way: pool 3, pass A 3, pass B 5, independent read 6. | `premiere.json` vs sheets vs `char_*.md` |

v2 addresses these rather than extending v1.

## 2. The Delenn "Dukat" canary — the strongest single finding

The Delenn card prints **"mentored by Dukat"** and **"2239"**. Both are wrong
against Babylon 5 canon: the Minbari leader is **Dukhat**, and the Grey Council
date is later than 2239. The independent read reproduces the print exactly
(`Dukat`, `2239`); the nemotron run produced `Dukhat` and `2259` in **both**
passes.

That is a diagnosis by itself. A scanner reading pixels cannot produce `Dukhat`
from a card that prints `Dukat`. The string was produced from prior knowledge and
written over the image. Two consequences:

1. **Text is not a soft field.** Canon knowledge is a contamination channel for
   transcriptions exactly as dangerous as pool leakage, and far harder to notice,
   because a canon-corrected string reads as *more plausible* than the print.
2. **Print errors are free leak detectors.** Any card whose printed string
   deviates from canon is a canary: reproduce the deviation or you are not
   reading. Cards with known print errors are the cheapest available
   verification set, and the corpus already contains several.

## 3. Why nemotron fails: both, and they reinforce each other

**Processing (it cannot reliably resolve the glyph).** The same image read twice
gave different digit sets for Delenn (3 then 5); digits bind to the wrong colour
and slot (Ivanova read as D3/I3 where the print is D1/L3); numerals substitute
along confusable shapes (2→3, 6→3/5).

**Procedural (nothing forces it to notice).** No magnification was applied after
claiming none was possible; the four-slot template produced confident
*presence* claims (badges that are not printed) *and* confident *absence* claims
("0 by absence") from an unmagnified native render; the resolver printed pool
values into the context before transcription; and no self-consistency check
compared the per-card sheets against the summary table, which is why defect D
reached the report.

The two reinforce: poor resolution produces a guess, and a four-slot template
converts every guess into a well-formed record with no empty field. The failure
looks like completeness.

## 4. The output contract — three legal values, not two

The central change. A field may be reported in exactly one of three ways:

```
DIGIT n          two magnifications at different scales agree on the glyph;
                 both crop paths recorded
UNRESOLVED       scales disagree, or the region never resolves; the ladder
                 tried is recorded (e.g. "native/6x/12x disagree: 3 vs 5")
PROVEN-ABSENT    no badge is printed in that slot at maximum available scale;
                 the maximum scale tried is recorded
```

**"0 by absence" is not a legal output.** `0` is a digit and must be earned like
any other digit. What v1 called "0 by absence" is either `PROVEN-ABSENT` (no
badge printed) or `UNRESOLVED` (a badge is there and its digit does not
resolve). This single rule removes the template pressure that produced defect
class "confident absence".

Slot occupancy and slot value are **separate fields** decided in separate
passes. Occupancy (is a badge printed, in which position, what colour) is a
coarse, high-reliability judgement. Value (which digit) is the fragile one. v1
conflated them by asking for both at once.

## 5. The ladder of steps

**Stage 0 — preflight.** Record file name, bytes, pixel dimensions, and magic
bytes. Confirm the image actually resolves (these files are JPEG despite the
`.jpg.gif` name). Record which file was used when several scans of the same card
exist — `Delenn.jpg.gif` (22,480 bytes) was read in B5-0167, while
`Delenn (V).jpg` (24,710 bytes) is a second, unused scan of the same card.

**Stage 1 — region inventory, no digits.** Name every region on the card: title,
type line, traits, rules box, flavour box, cost corner, each badge slot with its
position and colour. **Emit no numbers at all.** This is v1's S2 kept and
strengthened.

**Stage 2 — digit-masked slot map.** With every digit region masked or
deliberately ignored, state occupancy per slot. Output `PROVEN-ABSENT` where no
badge is printed, with the scale that justifies it.

**Stage 3 — magnification ladder with convergence.** For each occupied slot,
crop and read at ascending scales (native, 6x, 12x, 18x, 30x; keep the crops —
`.work-b36/` sets the precedent). Accept a digit only when two different scales
agree. Record every disagreement as `UNRESOLVED` with the ladder evidence; never
average, never pick the most frequent.

**Stage 4 — named confusable pairs.** For each digit read, explicitly test the
alternatives the corpus actually shows swapping: 1/7, 3/5, 5/6, 2/3. The test is
"What would distinguish 3 from 5 here?" with the crop on screen, not a
confidence score.

**Stage 5 — adversarial re-read and diff.** Re-read each slot at a *different*
scale or from a *different crop origin* (never the same image at the same
resolution a second time — that is defect B). Diff against stage 3 and stage 2.
Any difference forces `UNRESOLVED` unless a third independent read breaks the
tie.

**Stage 6 — text fields under the canon rule.** Transcribe strings verbatim,
including misspellings and non-canon spellings. **Never correct print toward
canon.** When a card's text conflicts with known canon, flag it as a canary and
check it twice. `Dukat` must stay `Dukat`.

**Stage 7 — pool quarantine and coincidence audit.** Read the pool *after*
transcription, never before, using a `-NoPool` resolver mode that suppresses
pool value printing. After the read, diff scan against pool and **explain every
coincidence**: where they agree, cite the crop that establishes it independently.
Unexplained agreement with pool is treated as suspected leakage, not as
corroboration (this is the rule that would have caught defects E).

**Stage 8 — self-consistency before reporting.** Diff the per-card sheets against
the summary table that aggregates them. Any mismatch blocks the report (this is
the rule that would have caught defect D). Machine-checkable: a table cell must
equal the sheet field it cites.

**Stage 9 — sign-off.** Any card carrying an `UNRESOLVED` requires a second read
by a different model family before it can be acted on. Nothing with an
`UNRESOLVED` field goes into `b5ccg/resources/cards/`.

## 6. Routing: which model does the reading

On the evidence available, **route reads to the model the owner rates accurate
(buffy/freebuff).** If a weaker or free-tier vision model such as
`nemotron-3.5-super-vl:free` is used — for cost, for comparison, or because it
is the subject of the test — then:

* its output is **triage, never a record**;
* every card needs sign-off before it can inform anything; and
* the win condition is different. For a weak scanner the protocol's success is
  **accurate uncertainty**: `UNRESOLVED` where it cannot resolve, rather than a
  plausible digit. That is why keeping v1's protocol is still worth it — it pays
  off in honest blanks, not in more right answers.

## 7. Requirements this places on the test instrument itself

B5-0167 contaminated its own baseline (defect A). Future A/B tests must:

1. restate the protocol **value-free** — no card's stats anywhere in the
   appendix the scanning agent sees (Appendix P did this correctly; the leak was
   elsewhere);
2. **seal** the reference values until scoring time (Appendix R did this);
3. deny the scanning agent the proposal file and the existing CARD-TEXT records
   during the scan, because both leak Londo and G'Kar ground truth;
4. not use the four-slot checklist verbatim in the uncued pass — a checklist of
   expected slots *is* a cue (this is Appendix P's own contribution to defect
   T/template completion, and it is my instrument, not the model's fault);
5. add `-NoPool` to `find-card-scan.ps1` so no future baseline is contaminated by
   resolver output.

## 8. Reference tiers — the blocker on scoring

Only three of the eight B5-0167 cards have a reference tier: `char_londo_mollari`
(Tier 1, owner-verified), `char_gkar` (Tier 1/2, owner-approved via B5-0166), and
the comparison reads admit `char_delenn`, `char_susan_ivanova`, `char_vir_cotto`
where Buffy's independent read is the reference. The remaining cards —
`char_jeffrey_sinclair`, `char_lennier`, `char_kodath` — are `UNRESOLVED`, so the
A/B cannot be scored for correctness. Until that is fixed:

* **the pool is barred as reference.** The record corpus already measures the
  pool diverging from print; using it as ground truth scores agreement with the
  pool, which is the defect being tested.
* Recommended next rows: (a) a Buffy reference pass over the outstanding cards to
  establish Tier 3 for them; (b) the `-NoPool` flag row; (c) a read of the unused
  second scan (`Delenn (V).jpg`) as an independent-render check on the canary.

## 9. Adoption path

Nothing here changes truth. Adoption is a separate claimed row that must clear
the verification gate (AGENTS.md section 4), and would consist of:

1. adding `-NoPool` to `.agent/tools/find-card-scan.ps1` and auditing existing
   callers;
2. publishing the three-value contract and the stage list as the card-text
   method in `.agent/CARD-TEXT/README.md`;
3. seeding the Buffy reference rows from section 8;
4. a `docs/DECISIONS.md` entry citing at least one rule ID (`RB:I/anatomy-of-a-card`
   is the natural anchor for badge position and the zero-by-absence rule).

This document itself is observation only and edits nothing.
