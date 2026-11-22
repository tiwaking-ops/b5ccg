---
document:
  title: "CENSUS_TO_RULE_MAP.md — effect-census class to rulebook division"
  status: "Reference (hand-kept map; not a citation source for historical entries)"
  purpose: "Record, once, which rulebook division each effect-census class belongs to, so that implementation batches cite a real anchor instead of a class name."
  relates: "docs/RULE_INDEX.md (generated; authority for which IDs exist), docs/proposals/proposal-starter-deck-card-transcription-and-implementation-v1.md (Appendix B)"
provenance:
  author_llm: {name: "opencode (DeepSeek V4.1 Flash Free)", version: "deepseek-v4.1-flash-free", family: "DeepSeek"}
  created_date: "2026-11-06"
  task: "B5-0232"
  basis: "Counts measured from b5ccg/resources/census/effect-census.json and the implementation rows B5-0217..B5-0224 on 2026-11-06; every anchor verified to resolve in docs/RULE_INDEX.md."
  unassessed_revision: "Authored and not independently assessed. No assessor_llm entry is claimed."
---

# Census class → rulebook division

The `effect-census.json` taxonomy is an **engine** taxonomy: it groups cards by
the mechanic the engine has to implement, not by the chapter the rulebook puts
them in. The two do not line up one-to-one, which is why the 2026-11-05
DECISIONS entry could cite seven class names that were not rulebook slugs and
nothing complained until an assessment read the index.

**Use this map when writing an implementation batch's DECISIONS entry, not as a
substitute for reading the paragraph.** An ID below resolves, but whether it is
the *right* anchor for a particular card is a judgement the batch author makes
and the assessor checks.

## Mapping

Counts are the implementation set only (Appendix B of the starter-deck
proposal): 80 cards, one ledger row per class.

| Census class | Cards | Implementation row | Rulebook anchor(s) |
|---|---:|---|---|
| `AGENDA_WIN` | 7 | B5-0217 | `RB:IV/agenda-cards` |
| `CONFLICT_VARIANT` | 13 | B5-0218 | `RB:IV/conflict-cards`, `RB:IV/type-of-conflict` |
| `COST_MODIFIER` | 1 | B5-0219 | `RB:VI/cards-with-no-printed-cost` |
| `DECK_HAND` | 5 | B5-0220 | `RB:III/draw-round`, `RB:IV/event-cards` |
| `ONE_SHOT` | 18 | B5-0221 | `RB:IV/event-cards`; the 7 aftermath cards also `RB:IV/aftermath-cards` |
| `RESTRICTION` | 3 | B5-0222 | `RB:VI/legal-targets` |
| `STAT_MODIFIER` | 15 | B5-0223 | `RB:VI/bonuses-and-blanking`, `RB:IV/character-cards`, `RB:IV/enhancement-cards` |
| `TRIGGERED` | 18 | B5-0224 | `RB:VI/triggered-effects` |

## Classes with no implementation row

`VANILLA`, `TRAIT_ONLY`, `MARK`, `STATE`, `VOTE` and `BESPOKE` exist in the
taxonomy but hold no card in the starter-deck implementation set. They are listed
in `effect-census.json` and mapped when a batch first needs them; do not invent
an anchor for them here.

## Maintenance

* The **counts** must be regenerated, not edited: `.agent/tools/proposal-census.py`
  computes them and `.agent/tools/check-proposal-partition.ps1` compares this
  table's class totals against the ledger rows.
* The **anchors** are checkable: `.agent/tools/test-citation-ratchet.ps1` runs
  `check-citations.ps1` over this file and fails if any `RB:` reference here does
  not resolve in `docs/RULE_INDEX.md`. A rulebook re-pin that retires an ID must
  update this table in the same change (see `docs/RULEBOOK_PIN.md`).
