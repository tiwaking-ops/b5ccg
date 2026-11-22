---
document:
  title: "B5-0264 - scan transcriptions promoted to the SoT for four placeholder-text cards, deployed to the pool"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5-5-flash-preview-2026-11-13"}
  created_date: "2026-11-13"
  last_modified_date: "2026-11-13"
  last_modified_by_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5-5-flash-preview-2026-11-13"}
  assessor_llm: none
related_task: "B5-0264"
---

# B5-0264 - promote scan transcriptions for four placeholder-text cards, deploy to the pool

## What the row asked for

Owner-approved 2026-11-13: promote the `.agent/CARD-TEXT/` transcriptions from advisory to
authority for the placeholder-text cards, write them into the Source of Truth, and deploy the
Source of Truth to `b5ccg/resources/cards/premiere.json`, including the owner's Warren Keffer edit.

## What I found before writing anything

The premise of "repair `premiere.json` from the Source of Truth" does not hold on this tree.
Measured on 2026-11-13 before any edit:

| check | result |
|---|---|
| ids in Source of Truth / deployed | 446 / 446, none unique to either |
| differences across the 14 card-facing fields | **0** |
| resolved `conflicts` decisions already reflected in the deployed value | **340 of 341** |

The Source of Truth was generated from the deployed pool (B5-0262), so it inherited the same
placeholder text. It could not correct the text it had copied. The only record of the printed
cards is `.agent/CARD-TEXT/`, which is marked advisory — hence the owner decision this row records.

The single unapplied decision was `char_lady_morella`, and it was correctly left alone: three
records disagree, and the `.agent/CARD-TEXT/` record is INCONCLUSIVE and quotes the pool back
rather than transcribing the card. See "Not done".

## What changed

**Source of Truth** (`authoritative-premiere-card-data.json`) — four cards, text and printed stats:

| card | text before | text after | stats |
|---|---|---|---|
| `char_ashan` | Minbari character. Supporting role only. | Religious Caste. | psi 1 -> 0; `traits` ["Religious Caste"]; Chudomo paragraph moved to `flavorText` |
| `char_miagi_hidoshi` | Human character. Supporting role only. | Earth Alliance Senator. For every 2 influence you apply, Miagi Hidoshi gains +1 Diplomacy for the rest of the turn, up to a maximum ability of 10 Diplomacy. | intrigue 2 -> 0; `traits` ["Earth Alliance Senator"] |
| `char_urza_jaddo` | Centauri character. Supporting role only. | The Centauri player loses 1 power for each 3 Shadow Marks in his faction while Urza Jaddo is in play. | diplomacy 6 -> 5 |
| `char_drigo` | Centauri character. | You may play character enhancements on Drigo at -2 influence cost. | none needed (already matched) |

Each card's `conflicts` block was moved from OPEN to `RESOLVED_BY_USER` with the applied value,
the rejected candidates, and a note where the applied value differs from a raw scan candidate.

**Deployed pool** (`b5ccg/resources/cards/premiere.json`) — the same four cards, plus
`char_warren_keffer`, whose Source of Truth record the owner edited on 2026-11-13 (text
"Any fleet Warren Keffer is leading suffers 1 less damage than normal during each attack.",
0/0/0/2, traits `["FLEET_LEADER_-1_DAMAGE"]`). The deployed pool still carried the placeholder
and the old 1/2/0/2 for Keffer.

**`effects-v0.json`** — three entries were derived from the placeholder text and carried it as
their `RESTRICT` parameter (`"Supporting role only"`, `"Centauri character"`,
`"Human character. Supporting role only."`). Re-pinning the hashes alone would have blessed a
restriction the cards do not print. The file's convention is a verbatim text echo plus
`textSha256` (see `char_centauri_agent`, `char_delenn`, `char_gdrog`), so the three entries were
brought onto it: parameter and hash both restate the corrected text. Entry and card counts are
unchanged (242 / 233), so the probe's pins were not touched.

## Verification

- First gate run: **red**, one class — failing-name set `{b5ccg.engine.HeadlessEffectSchemaProbe}`,
  three text-hash mismatches (`char_ashan`, `char_drigo`, `char_miagi_hidoshi`). Caused by this
  row's change, not a baseline. Log `_b50264-gate.log`.
- After the `effects-v0.json` repair: `HeadlessEffectSchemaProbe` PASS, 60 checks, 0 failures.
- Full gate: `RUN_TESTS=1 sh compile.sh`, staged JDK 25 (`javac 25.0.4.1`), `--release 8` —
  **58 passed, 0 failed of 58 gate classes; tooling probes 14 passed, 0 failed; Data-Authority
  Gate PASSED** ("All 446 authoritative pool cards match deployed on 28 fields"; "All 92
  authoritative characters match deployed"; designation self-test shows its required red state,
  4 rejected / 2 accepted). Log `_b50264-gate2.log`.

## Advisory interpretations (pending independent assessment)

1. **Ashan's qualifier/flavour split.** The original scan record filed the Chudomo paragraph as
   rules text and flavour as "None."; the rescan in the same file reads the paragraph as the
   flavour block below the divider and "Religious Caste." as the printed qualifier. I applied the
   rescan's reading. A reviewer could read the paragraph as rules text.
2. **Keffer's text is owner-supplied, not transcribed.** The scan reads an empty rules box, so the
   applied text is a design decision. The conflict record says so in a rejected-candidate note.

## Not done, and why

- **`char_lady_morella`** — left as `"Seeress."`. No record is a transcription; two Source-of-Truth
  `chosen` values disagree; the scan record is INCONCLUSIVE. Applying any of them would invent text.
- **Six intra-SoT contradictions** (`RESOLVED_BY_USER` vs `RESOLVED_BY_USER_RULE` on Lady Morella
  text, Urza Jaddo diplomacy, Warleader Shakiri diplomacy, N'Grath diplomacy, Narn Captain
  diplomacy and leadership) — an owner call, not a data edit.
- **Ten cards whose entire text is `"Multiple."`** — a keyword, not rules text.
- **33 conflict entries still OPEN** — applying them would be fabrication.
- **Wiring.** The four cards are still not implemented: text now matches the card, but none is
  named by a `CardEffects` behaviour literal, so the census still counts them uncovered.
  `char_miagi_hidoshi` (scaling Diplomacy) and `char_drigo` (enhancement cost reduction) now carry
  real abilities the engine does not execute. They belong in a future wiring batch.
- **Twelve fleet participation restrictions** remain unenforced (`CardEffects.fleetParticipationRestriction*`
  have no caller outside `CardEffects`). Unchanged by this row.

## Limitation worth flagging to a reviewer

I promoted transcriptions authored by other agents. I did not re-read the card images in this
session, so this row's authority claim rests on `.agent/CARD-TEXT/` being correct, not on an
independent read. The owner approved that basis explicitly. A different-family reviewer with
vision should re-read at least `char_ashan` (where the qualifier/flavour split is a judgement) and
`char_miagi_hidoshi` (whose printed numbers change two fields).

## Files touched

- `authoritative-premiere-card-data.json` (4 cards + 5 conflict blocks)
- `b5ccg/resources/cards/premiere.json` (5 cards)
- `b5ccg/resources/effects/effects-v0.json` (3 entries: parameter + hash)
- `docs/DECISIONS.md` (entry appended via `new-decisions-entry.ps1`, verified, 0 unresolved citations)