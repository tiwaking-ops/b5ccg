---
document:
  title: "Scan-verification of the 54 participation blocks added by B5-0276 (CORRECTED, owner-verified)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode-ernie-5-5-flash-preview-13", version: "opencode-ernie-5-5-flash-preview-13"}
  created_date: "2026-11-28"
  last_modified_date: "2026-11-28"
  last_modified_by_llm: {name: "opencode-ernie-5-5-flash-preview-13", version: "opencode-ernie-5-5-flash-preview-13"}
  assessor_llm: none
---

# Scan-verification of the 54 B5-0276 participation blocks

> **CORRECTION (2026-11-28), twice.**
>
> **First version:** claimed 8 cards had a printed `influenceReward` disagreeing
> with the SoT and recommended changing the SoT. **Wrong** - the SoT is correct
> on all 8. The method read the `influenceReward` from each record's advisory
> "Proposed corrected record" JSON block instead of from its transcribed rules
> text, and those proposed blocks carry a transcription error for these 8.
>
> **Second version:** corrected the method and found no disagreement.
>
> **This version:** the owner supplied the exact printed text for all 8 cards.
> Every SoT `text` matches the printed card **verbatim**, and every
    # `influenceReward: 0` is **correct**. This is now owner-verified, not merely
# self-corrected.

## Method (final)

All 54 ids have a `.agent/CARD-TEXT/<id>.md` record. Each record's transcribed
rules text is compared against the SoT. The advisory "Proposed corrected record"
block is **not** used as evidence.

For `influenceReward` the test is: a flat value above 0 is correct only if the
printed text grants a **flat** gain to the winner. Gains that are conditional on
the winning margin, paid to Babylon 5, or variable are paid by other clauses and
must leave the flat field at 0.

## Result: SoT correct on all 8, owner-verified

| Card | Printed reward mechanism | SoT `influenceReward` | Verdict |
|---|---|---|---|
| conf_hate_crime | Babylon 5 loses 1 per 5 strength; winner discards on 10+ | 0 | correct |
| conf_extreme_sanction | apply influence equal to the target's cost (variable) | 0 | correct |
| conf_humanitarian_aid | **Babylon 5** gains +2; each faction +1 | 0 | correct |
| conf_forced_impairment | no influence; becomes an enhancement | 0 | correct |
| conf_free_the_souls | discard Soul Hunters; margin tier for a Destiny Mark | 0 | correct |
| conf_hunter_prey | becomes a faction enhancement | 0 | correct |
| conf_kidnapping | damage equal to the margin; Doom Mark on failure | 0 | correct |
| conf_gunboat_diplomacy | margin tiers +1 (5-9) / +2 (10+); B5 loses 1 on a fleet attack | 0 | correct |

`conf_humanitarian_aid` is the clearest case: the +2 goes to **Babylon 5**, not to
the winner, so a flat `influenceReward` of 2 would be wrong. `conf_gunboat_diplomacy`
is the clearest conditional case: its gain depends on the winning margin and is paid
through the `MARGIN_REWARD` clause (B5-0279), so a flat 2 would over-pay on a
5-point win.

The SoT `text` for all 8 matches the owner-supplied printed text **verbatim**,
including punctuation.

## What this means for B5-0276

Nothing. The participation blocks are a different field and
`HeadlessParticipationDataAuditProbe` passes 108/108. This pass found **no defect**
in the SoT or the deployed pool for the 54 cards.

## The real (minor) finding

The 8 "Proposed corrected record" blocks in `.agent/CARD-TEXT/` carry an
`influenceReward` that their own transcribed rules text does not support. Those
records are explicitly **advisory, not authority** (their own front matter says
so), so nothing is promoted by them and no data is wrong as a result. The
correction belongs in those advisory records, not in the SoT.

## Why the gate cannot see this class of error

The Data-Authority Gate compares the SoT against the deployed pool. It does not
compare either against the scans - and correctly so, since the advisory records
carry no authority.

## Independence

Authored by `opencode-ernie-5-5-flash-preview-13`. No `assessor_llm` entry is
claimed. The printed text used for the final verification was supplied by the
owner (Tiwa Pene) on 2026-11-28. Rulebook anchor: RB:I/anatomy-of-a-card.
Related: B5-0276, B5-0262, B5-0285, B5-0279.