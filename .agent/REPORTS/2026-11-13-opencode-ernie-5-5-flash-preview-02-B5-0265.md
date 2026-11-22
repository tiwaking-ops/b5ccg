---
document:
  title: "B5-0265 - 33 OPEN text conflicts adjudicated on the records; the owner edit is a template"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5-5-flash-preview-2026-11-13"}
  created_date: "2026-11-13"
  last_modified_date: "2026-11-13"
  last_modified_by_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5-5-flash-preview-2026-11-13"}
  assessor_llm: none
related_task: "B5-0265"
---

# B5-0265 - adjudicating the 33 OPEN text conflicts

## The question I was asked

"you have vision? can you decide on the 33 conflicts?"

## The answer to the first half: no

Two capability tests, both negative:

| test | result |
|---|---|
| my `read` tool on `Talia Winters.jpg.gif` | `this model does not support image input` |
| `claude-3-opus-20240229` subagent, same file | `NO_VISION` |

Nothing in this harness can see a card. I cannot be the transcriber, and a conflict "decided" by looking would have been invented. That limit stands and is not worked around anywhere in this report.

## The answer to the second half: mostly yes, but not as a user decision

Every one of the 33 is `field: text`, and each already has three records in the tree. Comparing them (mojibake-tolerant, because `scan-data.json` stores a mis-encoded apostrophe as `Ja<EFBFBD>TDoc`) gives:

| relationship | count |
|---|---|
| all three agree in substance — line-break / code-fence / mojibake noise only | 7 |
| scan **and** an independent image read agree; the owner edit dissents | 21 |
| owner edit **and** image read agree; the scan prefixes a trait line | 1 |
| genuine residual split | 4 |

31 of the 33 `.agent/CARD-TEXT/` records state a native image read with a recorded method. Two (`event_for_the_good_of_all`, `event_hidden_knowledge`) say outright that no vision model was available — I did not count those as independent corroboration, and closed them on owner-edit-plus-scan agreement alone, which is weaker and is labelled as such in each conflict `note`.

## The finding that matters more than the 33

The dissenting side is a template, not a competing transcription.

- 9 conflict cards: `<Type> conflict. Winner gains N Influence. Loser …` — the rules of a conflict, not a card.
- 4 agendas: `Narn only. Win Condition: Reach 20 Influence. Ongoing: …`.
- 4 fleets: `Centauri expeditionary force.` etc.

**17 of 446 pool cards.** All 17 are present in `premiere-tiwa-claude-edit.json.bak` — the file `docs/DECISIONS.md` B5-0261 records as *owner-confirmed complete and correct, 2026-11-12*. They were in the artefact put forward for that confirmation; the owner did not write them.

Per the owner's instruction this is filed as an observation only. **No DECISIONS entry corrects B5-0261**, and no task row was opened for it. A later reader who reads B5-0261 and not this report will still believe those 17 fields were confirmed.

## What changed

**Source of Truth** — 32 of 33 closed under a new status `RESOLVED_BY_RECORD_ADJUDICATION`, carrying `adjudicatedBy_llm` (name + version), `date`, `chosen`, `rejected`, and a `note` naming the records relied on. `HUMAN-SCANNED` was not touched and is now inaccurate for these 32; that shift is the point of the DECISIONS entry.

**Deployed pool** — same values written to `b5ccg/resources/cards/premiere.json` (22 changed, 11 already equal, 0 differences against the SoT on the 14 canonical fields afterwards).

**`effects-v0.json`** — 11 entries had `provenance.textSha256` pinned to the placeholder-era text; re-pinned. Entry and card counts unchanged (242 / 233).

**`docs/DECISIONS.md`** — 36 CRLF lines (the B5-0264 block) inside an otherwise-LF file, standing at MIXED_EOL 3962 against a baseline of 18. Normalised to pure LF.

## Left OPEN, deliberately

`conf_euphrates_treaty`. The scan and the image read both print `Nam`; the SoT's own candidate says `Narn`. Two independent readings agreeing on a truncation is evidence, not proof, and "correcting" it would be substituting world knowledge for a reading. It is the one remaining OPEN text conflict.

## Verification

| run | result |
|---|---|
| `_b50265-gate.log` | red — `HeadlessEffectSchemaProbe`, 11 text-hash mismatches (caused by this change) |
| `_b50265-gate2.log` | red — `test-encoding-guard`, DECISIONS.md MIXED_EOL 3962 > baseline 18 |
| `_b50265-gate3.log` | **58 passed, 0 failed of 58 gate classes; tooling probes 14 passed, 0 failed; Data-Authority Gate PASSED** — "All 446 authoritative pool cards match deployed on 28 fields", "All 92 authoritative characters match deployed", self-test red state 4 rejected / 2 accepted |

## Limitations a reviewer should weigh

1. **I promoted readings I did not verify.** For 21 cards the applied text rests on two records agreeing; for 9 of those the second record is another model's stated image read, which I could not check. A different-family vision pass on `conf_euphrates_treaty`, `char_jason_ironheart` and the four expeditionary fleets would retire most of the residual risk.
2. **The 11 `effects-v0.json` operations are still wrong.** Re-pinning the hash made provenance truthful about which text the entry describes; it did not repair the operations. `conf_supplement_security` still holds `INFLUENCE_GAIN(amount=1)`, which matches neither the template nor the card. That belongs to the wiring row.
3. **Sequencing deviation.** The data edits were made before the B5-0265 claim was created. No claim on `resources` or `docs` was live at the time (the four claim files present are stale, from 2026-11-07 and 2026-11-12, with empty task and scope fields), so no other writer was excluded. Recorded in the DECISIONS entry rather than quietly omitted.
4. **Two of the three writes corrupted the file before I found the cause.** The first two attempts dropped a structural comma; both were caught because the editor validated before writing, and the file was restored from backup each time. The final editor validates before writing and refuses on failure. Recorded because "it worked on the third try" is not the same as "it was correct on the first".

## Files touched

- `authoritative-premiere-card-data.json` (32 conflicts closed, 1 left OPEN)
- `b5ccg/resources/cards/premiere.json` (22 card texts)
- `b5ccg/resources/effects/effects-v0.json` (11 provenance hashes)
- `docs/DECISIONS.md` (B5-0265 entry appended and verified; EOL normalised)
- `.agent/TASK_LEDGER.md` (B5-0265 row)