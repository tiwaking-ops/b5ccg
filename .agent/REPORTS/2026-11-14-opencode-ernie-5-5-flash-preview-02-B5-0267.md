---
document:
  title: "B5-0267 - owner rulings: Urza Jaddo diplomacy is 6, Lady Morella's text is Seeress"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5-5-flash-preview-2026-11-13"}
  created_date: "2026-11-14"
  last_modified_date: "2026-11-14"
  last_modified_by_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5-5-flash-preview-2026-11-13"}
  assessor_llm: none
related_task: "B5-0267"
---

# Report: B5-0267 - two owner rulings on card facts

## The rulings

The owner settled both from the physical cards:

- **Urza Jaddo's diplomacy is 6**, overriding the scan reading of 5.
- **Lady Morella's text is `"Seeress."`**

## Why each needed a ruling

### Urza Jaddo

Two diplomacy entries in the Source of Truth, disagreeing:

| entry | status | chosen | cited |
|---|---|---|---|
| earlier | `RESOLVED_BY_USER_RULE` | 5 | "Deluxe/printed value correct (Premiere scan char_urza_jaddo)" |
| later | `RESOLVED_BY_USER` | 6 | `premiere-tiwa-claude-edit.json v1.0` |

Deployed was 5, matching the rule entry. So the applied value and the record
agreed, and nothing failed — the gate compares applied values to the pool, never
one record to another. The contradiction was only visible by reading the
conflict records side by side.

My earlier assessment was that the `_USER`=6 entry was "probably stale", on the
grounds that the scan corroborates 5. The owner ruled otherwise. The scan reading
is kept as a rejected candidate rather than deleted: a scan reading 5 against an
owner reading 6 is evidence about the card, not noise.

### Lady Morella

Two `text` entries, and the second was not a reading of the text at all:

- `"Seeress."` (dated 2026-11-12)
- `"Seeress. Lady Morella is a Centauri Seeress. Centauri only. Diplomacy 5, Intrigue 2, Psi 0, Leadership 0."`

The second is a summary string that carries the whole stat line inside the text
field. Comparing it to `"Seeress."` as if both were readings of the printed text
was a category error — the card prints a role word, and everything after it is
data that belongs in the stat fields, which already hold it (diplomacy 5,
intrigue 2, psi 0, leadership 0). The owner confirmed the text; the compound
string is retained as a rejected candidate.

## What changed

- `char_urza_jaddo`: the two diplomacy conflict entries collapsed into one
  `RESOLVED_BY_USER` record, `approvedBy: "Tiwa Pene (Human)"`, `chosen: 6`, with
  the 5-reading kept as a rejected candidate and the ruling in `note`. Body
  diplomacy and the deployed pool both now read 6.
- `char_lady_morella`: the two text entries collapsed into one
  `RESOLVED_BY_USER` record, `chosen: "Seeress."`, the compound string kept as a
  rejected candidate with the reason in `note`.
- `b5ccg/resources/cards/premiere.json`: Urza Jaddo diplomacy 5 → 6. (Lady
  Morella's deployed text already read `"Seeress."`.)

## Verification

- 0 canonical-field differences between the Source of Truth and the deployed pool
  across all 446 cards.
- 0 OPEN text conflicts.
- Intra-SoT contradictions for these two cards: 0 (was 2 card/field pairs).
- Gate: `RUN_TESTS=1 sh compile.sh`, staged JDK 25 `--release 8` —
  **58 passed, 0 failed of 58 gate classes; tooling probes 14 passed, 0 failed;
  Data-Authority Gate PASSED** (446 cards on 28 fields, 92 characters). Log
  `_b50267-gate.log`.

## Limitations

1. I still cannot see the cards. Both values come from the owner's ruling; the
   records supply everything else. This row resolves a contradiction between
   records, it does not verify the card.
2. Four intra-SoT contradictions remain elsewhere and are not this row's scope:
   Warleader Shakiri diplomacy (5 vs 6, deployed 6), Narn Captain diplomacy
   (3 vs 0, deployed 0), Narn Captain leadership (0 vs 3, deployed 3), N'Grath
   diplomacy (5 vs 0, deployed 0). The gate cannot see any of them for the same
   reason it could not see these two.
3. Two writes during this task produced invalid JSON (a dropped closing quote,
   then a dropped structural comma). Both were caught by validating before
   writing and rolled back from backups; the recurring cause was hand-building
   JSON by string concatenation instead of editing a parsed structure.

## Files touched

- `authoritative-premiere-card-data.json` (2 cards, 2 conflicts collapsed)
- `b5ccg/resources/cards/premiere.json` (1 stat)
- `docs/DECISIONS.md` (B5-0267 entry)
- `.agent/TASK_LEDGER.md` (B5-0267 row)