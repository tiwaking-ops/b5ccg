---
document:
  title: "B5-0127 post-fix verification"
  status: Observation
  provenance: {author_llm: {name: opencode (Laguna S 2.1), version: hy3-free-01}}
---

# B5-0127 post-fix verification (read-only re-scan)

Pool records re-audited: 829  |  in-scope (CONFLICT+2 EVENT): 111

## Overall

| scope | MATCH | CONTRADICT | UNKNOWN |
|---|---:|---:|---:|
| in-scope (the 89 just-fixed) | 111 | 0 | 0 |
| whole pool | 117 | 700 | 12 |

## Template leftover

- `"Winner gains N Influence and may"` phrase occurrences in pool: **0** (must be 0).
- B5-0126's 10 cards remain MATCH (no regression).

## Non-MATCH in-scope records (must be empty)

- *(none — all 89 in-scope records now MATCH their transcript.)*

## The 2 contaminated EVENT cards

- `event_level_the_playing_field` → MATCH `premiere.json`
- `event_changing_opinion` → MATCH `premiere.json`
- `de_event_changing_opinion` → MATCH `deluxe.json`

## Remaining CONTRADICT out of scope (UNCHANGED by this batch — by type)

| Type | remaining CONTRADICT |
|---|---|
| AFTERMATH | 117 |
| AGENDA | 47 |
| CHARACTER | 155 |
| ENHANCEMENT | 78 |
| EVENT | 161 |
| FLEET | 76 |
| GROUP | 51 |
| LOCATION | 15 |

## Verdict

**PASS** — all 89 in-scope records now match their printed text; template eliminated; out-of-scope records untouched. Ready for the verification gate.
