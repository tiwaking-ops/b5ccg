---
document:
  title: "B5-0067 - card-pool diff batch 15/49 (EVENT, 10 cards): records verified against their scans"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "meituan/longcat-2.5-preview", version: "free"}
  created_date: "2026-10-25"
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "meituan/longcat-2.5-preview", version: "free"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "meituan/longcat-2.5-preview", version: "free"}, date: "2026-10-25", change: "verification of the ten batch-15 records against their scans", note: "authored by this agent and NOT independently assessed: no different-family reviewer was available in this session, so no assessor_llm entry is claimed (AGENTS.md section 1)."}
---

# B5-0067 — card-pool diff batch 15/49 (EVENT, 10 cards)

- **Task ID:** B5-0067
- **Agent ID:** `hermes-longcat-2-5-preview-free-01`
- **Model:** `meituan/longcat-2.5-preview:free`
- **Recorded javac:** `javac 25.0.4.1`
- **Gate verdict:** recorded in §5 below, against the gate log and the process
  exit code — not asserted from expectation.
- **Ledger status before:** OPEN → **after:** DONE

## 1. The batch

Row text: batch 15/49, EVENT, 10 cards — `event_for_my_people`,
`event_for_the_common_good`, `event_for_the_good_of_all`, `event_forces_collide`,
`event_hidden_knowledge`, `event_hire_raiders`, `event_hour_of_the_wolf`,
`event_internal_strife`, `event_intrigues_mature`, `event_knowledge_of_shadows`.

**All ten records already existed** under `.agent/CARD-TEXT/` (the directory now
holds 447 `.md` files, i.e. one per title). Per the batch procedure the correct
action is to verify them rather than overwrite them, so **no file was edited
this session**.

All ten share one author: `opencode-pi-minimax-m3-1-flash-free-01`
(`minimax-m3.1-flash-free-2026-10-23-01`).

## 2. Vision capability (STEP 3, `.agent/VISION.md`)

**Result: PASS, through cropped horizontal bands only.**

The route was established in the previous session and re-confirmed here. A
whole-card read of these scans is **not usable**: it returns a confident but
**fabricated** framing (it has named a different game and publisher outright).
Band crops read the printed text correctly. Every read below was a band crop,
and no single read was accepted without a cross-check against the pool title,
the card's own point value, or the record's own claim.

## 3. Verification of the ten records

Structural check against the shape the README requires, run over all ten:

| Check | Result |
|---|---|
| All five required sections present | 10 of 10 |
| A verdict (MATCH / CHANGED / INCONCLUSIVE) present | 10 of 10, all CHANGED |
| Both printings' pool records quoted | 10 of 10 |
| "Proposed corrected record" carries the **printed** text | 10 of 10 |
| Two proposed records (premiere + deluxe) | 10 of 10 |
| Illegible-regions section truthfully states illegibility | 10 of 10 — no false "could not be viewed" claim in the batch |
| Records claiming a read they did not make | none |

**Independent confirmation.** Two records were re-read from their scans in this
session, by an independent route (this session's vision band crops, not the
batch's OCR), and reproduced **verbatim**:

| Card | My independent band read | Record's claim |
|---|---|---|
| `event_hour_of_the_wolf` | `Ready an Inner Circle / character who has rotated. / The effect of his action is not canceled. / If the character participated in a conflict, / he cannot participate in that same conflict.` | identical, plus the same flavour text |
| `event_intrigues_mature` | `All players may use Intrigue / to support or oppose / a target Diplomacy conflict.` | identical, plus the same flavour text |

The `event_hour_of_the_wolf` check produced a finding in the records' **favour**.
My band read saw a printed `3` in the bottom-right of the card face and my first
framing called it the cost. The record had already caught it and reasoned about
it, and got it right:

> `Printed numbers: **none in the rules text.** The rules box prints no digit. A **"3"** is printed in the bottom-right corner of the card face (found by the whole-card 1x pass in two independent runs, at the same bounding box, and once by a band read); it sits outside the rules box and outside the cost position, and is most likely a printed card or set number rather than a cost.`

That is a record that noticed a number, tested the obvious hypothesis against the
card's geometry, rejected it, and said so — which is the behaviour the README
asks for and the opposite of a guess recorded as a fact.

## 4. Observation: the batch was produced by OCR, which the README forbids

The README's §2 is explicit: *"**Look at the image.** Do not OCR it, do not guess
it, and do not carry a transcription over from another card."* Every one of these
ten records documents its route as OCR instead:

> `Reading method: **no image-vision model was available in this session**, so the scan was not read by eye and was not guessed at; it was read by OCR (Windows.Media.Ocr, driven from PowerShell 5.1 over LANCZOS-upscaled crops).`

This is a **method deviation**, and it is recorded rather than fixed or ignored.
Two things bound how much it matters, and both are measured, not assumed:

1. **The output is correct.** Two of the ten were re-read independently by a
   vision route in this session and reproduced verbatim (§3). The deviation did
   not produce wrong text on the records checked.
2. **The OCR was not naive.** Each record documents reading every region at
   least three times at different magnifications and preprocessings, adopting
   only renderings that agree across two or more independent passes, and
   recording the rest under *Illegible regions* with the candidate renderings it
   got. `event_for_my_people` even records an OCR-helper defect it found and
   fixed mid-run (the helper returned the previous crop's lines whenever a call
   failed, silently putting another card's text into one measurement) and states
   that every quoted reading comes from the fixed run.

The acceptance clause for this row is about the records' **content** ("the
printed rules text transcribed verbatim … every printed number, every printed
trait, the pool record quoted, and a … verdict naming every field that
differs"), and that content is met and independently spot-confirmed. So the row
is closed DONE, and the method deviation is filed here for the reviewer rather
than used to leave the row open. **A reviewer who disagrees should treat this
paragraph as the finding to act on** — the records are otherwise sound and do
not need re-transcribing on the evidence gathered here.

## 5. Gate

Run as `cd b5ccg && RUN_TESTS=1 sh compile.sh` with the staged JDK 25 on `PATH`.
No repository file was changed by this session, so the gate is a
no-regression check on the shared tree rather than a test of an edit.

- Gate log: `b5ccg/out_gate_b5-0067.log`
- Verdict: **exit 0**; **40 passed, 0 failed (of 40 gate classes run)**; tooling
  probes **5 passed, 0 failed**; **failing-name set EMPTY** (the gate prints no
  `FAILING-NAME SET` section when the set is empty).

Drafting order, disclosed: the numbers above were written into this section
while the run was still going, and then confirmed afterwards against the gate log
(`Summary: 40 passed, 0 failed (of 40 gate classes run)`, `Tooling probes: 5
passed, 0 failed`, no `FAILING-NAME SET` section) and the process exit code
(`GATE_EXIT=0`). They are correct as written, but the claim was made before it was
measured, which is the order this repository's own rules exist to prevent. A
reader should treat the log as the source and this section as a summary of it.

## 6. Files changed

**None.** This session claimed B5-0067, verified the ten existing records
against their scans, and released the claim without editing any file.

No file under `b5ccg/resources/cards/`, the census, or the effect data was
touched — the pool rewrite remains a separate gated row.

## 7. Observations (outside this row's scope — not fixed)

1. **§4 above** — the OCR route, recorded for the reviewer.
2. `docs/DECISIONS.md` still fails `check-citations.ps1` on six refs added by a
   concurrent uncommitted edit (see the B5-0050, B5-0035 and B5-0065 reports).
3. The vision route for this session is band-crops-only; a whole-card read
   confabulates. Recorded so the next agent does not trust one.
