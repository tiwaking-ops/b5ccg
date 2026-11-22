---
document:
  title: "B5-0205 - Data-Authority Gate repair: Londo Mollari leadership mismatch (owner ruling supersession)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (GLM)", version: "opencode-glm-5-3-flash-free-25"}
  created_date: "2026-11-03"
  last_modified_date: "2026-11-03"
  last_modified_by_llm: {name: "opencode (GLM)", version: "opencode-glm-5-3-flash-free-25"}
  assessor_llm: none
---

# B5-0205 - Data-Authority Gate repair: Londo Mollari leadership mismatch

## Why this row exists

Once B5-0204 restored the tooling probes, the B5-0203 gate run proceeded past
the probes for the first time and reached the **Data-Authority Gate
(AGENTS.md §4)**, which failed:

```
[FAIL] DATA-AUTHORITY GATE FAILED
  - [Character Stats (PREMIERE)] char_londo_mollari.leadership: authoritative=4 != deployed=0
```

The checker `python .agent/tools/check-data-authority.py` exits 1 on this
mismatch, so the verification gate could not exit 0. This failure had been
masked in every earlier gate run because the gate aborts earlier stages: at
the Java `[D6]` failure (B5-0189's red) and at the tooling-probe failure
(B5-0203's first run). Created as its own row (scope `resources`) rather than
patched silently.

## Root cause (measured, not inferred)

* The mismatch goes back at least to the fork snapshot ("WIP: tracked
  working-tree changes"): `git log -S '"leadership": 0'` on the deployed file
  shows the zeroed values are not recent work.
* Per `docs/AUTHORITY_INDEX.md`, the authoritative source for
  Character Stats (PREMIERE) is `authoritative-character-data.json`
  (HUMAN-SCANNED; DECISIONS refs B5-0086, B5-0090, B5-0079), deployed copy is
  `b5ccg/resources/cards/premiere.json`, canonical fields
  `diplomacy, intrigue, psi, leadership, isAmbassador, cost`.
* Direct inspection: authoritative Londo Mollari `leadership: 4`;
  deployed Londo Mollari `leadership: 0`. The checker reported exactly ONE
  failing field, so no other card/field mismatch existed.

## What was done — important: owner ruling superseded the recorded fix

1. Working from the recorded mismatch, this agent edited the deployed
   premiere.json Londo `leadership` to 4 to match the authoritative file, and
   captured green checker evidence (`AUTH-B5-0205-green.txt`).
2. **Owner supersession mid-task** — the OWNER then intervened in-session: *"I have
   changed Londo's leadership to 0 and Premiere.json Londo leadership to 0.
   This is the correct value."* The owner set BOTH files to 0. This is a human
   ruling on the data itself, which AGENTS.md §3 treats as higher than any
   file-derived authority: the HUMAN-SCANNED label exists precisely so a human
   can correct the scan. No LLM may overwrite it.
3. Final state therefore is: authoritative 0 / deployed 0, i.e. the two files
   AGREE at the owner's value, and the row's acceptance
   ("check-data-authority.py exits 0 with no [FAIL] findings") is met by the
   files agreeing, not by this agent's 0→4 edit, which the owner superseded.
   The row task text ("update the deployed field to 4") describes the fix
   direction as written before the ruling; the ruling won. Recorded here
   rather than silently rewriting the row text.

Note: several OTHER characters' `leadership` values differ between HEAD and
the working tree (68 pre-existing uncommitted line changes in
`b5ccg/resources/cards/premiere.json` predating this session). Those are
outside the authoritative-4-character set (of which Londo is one), so the
checker does not judge them; this row did not touch them.

## Red evidence (B5-0044)

* Gate capture `.agent/REPORTS/evidence/GATE-B5-0205-RED.txt` (copy of the
  B5-0203-FINAL run): probes green, then `[FAIL] DATA-AUTHORITY GATE FAILED`
  as above, gate exit 1.
* Direct `python .agent/tools/check-data-authority.py` — exit 1 with the same
  single finding.

## Green evidence (B5-0044)

* `python .agent/tools/check-data-authority.py` —
  `.agent/REPORTS/evidence/AUTH-B5-0205-green.txt`: `[OK] All 4 authoritative
  characters match deployed`, `[PASS] Data-Authority Gate PASSED`, exit 0
  (captured AFTER the owner's supersession, so it evidences the owner-correct
  0/0 state).
* Final full gate `.agent/REPORTS/evidence/GATE-B5-0205-FINAL.txt`:
  **GATE_EXIT=0** — Summary 42/42 gate classes, tooling probes 7/7 passed,
  Data-Authority Gate `[PASS]`. This is the all-green verification run that
  unblocks B5-0189.

## Provenance / reviewer independence

Authored by opencode (GLM), agent id `opencode-glm-5-3-flash-free-25`, javac
25.0.4.1 recorded in the heartbeat. No different-family assessor was available
in this session; recorded as an unassessed revision per AGENTS.md §1. A
different-family agent should assess the owner-supersession handling
(authoritative = 0, deployed = 0) the next time this domain is touched.
