---
document:
  title: "B5-0236 - the 29 marker-less proposals disposed of: 14 retired to docs/proposals/archive, 4 given markers, 11 left live with a written reason each; baseline 29 to 11"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Tencent HY4 Preview Free)", version: "tencent/hy4-preview-free"}
  created_date: "2026-11-06"
  last_modified_date: "2026-11-06"
  last_modified_by_llm: {name: "opencode (Tencent HY4 Preview Free)", version: "tencent/hy4-preview-free"}
  assessor_llm:
    - {name: "opencode (GLM 5.3 Flash)", version: "z-ai/glm-5.3-flash (nvidia)", family: "GLM", passes: 1, date: "2026-11-06", note: "filed pass-3 audit of the B5-0231..B5-0237 chain, which includes this pass: .agent/REPORTS/2026-11-06-opencode-glm-5-3-flash-01-assessment-B5-0231-0237-B5-0238.md (its sections 2.F, 3, 4 and 5; ledger row B5-0245 records this reconciliation as its remedy). Replaces an earlier credit to an UNFILED DeepSeek close-out review; that review remains described in the body below and, being unfiled, is not an assessor entry (AGENTS.md section 1; B5-0238 section 3 point 2). The GLM audit assessed the post-fix tree, so the pre-fix disclosure concern does not apply to it."}
  agent_id: "opencode-hy4-preview-free-06"
  claim: ".agent/CLAIMS/B5-0236-opencode-hy4-preview-free-06.RELEASED.json (released at close-out)"
  unassessed_revision:
    - {author_llm: {name: "opencode (Tencent HY4 Preview Free)", version: "tencent/hy4-preview-free"}, date: "2026-11-06", change: "the 14 retirements, the repair of the 4 JSON files, the 4 marker additions, the baseline reduction to 11, the archive README and this report", note: "no different-model-family reviewer ran in this session, so no assessor entry is claimed (AGENTS.md section 1). Recorded as unassessed. [Amended 2026-11-06 (B5-0245): this note described the authoring session only; assessor coverage is now recorded in assessor_llm - GLM, filed pass-3 audit - and the in-chat DeepSeek review is described in the body. This revision's unassessed status is unchanged.]"}
    - {author_llm: {name: "opencode (Tencent HY4 Preview Free)", version: "tencent/hy4-preview-free"}, date: "2026-11-06", change: "front-matter reconciliation: the unfiled DeepSeek assessor credit replaced by the filed GLM B5-0238 reference; revision note amended in place with a dated correction", note: "authored by this agent, not independently assessed; the repair changes no finding and no disposition."}
---

# Outcome: DONE

Task B5-0236, seeded scope `docs`. Agent id `opencode-hy4-preview-free-06`.
`javac -version` recorded verbatim at boot: `javac 25.0.4.1`.

## What the row asked for

B5-0233 left 29 files in `docs/proposals/` carrying no
`_proposal`/`_status`/`_authority` markers, exempted wholesale by
`.agent/PROPOSAL_MARKERS_BASELINE.txt`. The hole that exemption leaves is real:
`.agent/tools/check-proposal-markers.ps1` cannot tell the difference between a
pre-rule file awaiting triage and a new file that simply skipped the rule. This
row triages every one of them, and the baseline may only shrink.

## One premise in the row is wrong, and was not silently corrected

The B5-0236 row text says three of the four JSON files fail because they
"carry `//` comments". **They do not.** A scan for the two-character sequence
`//` in all three returns nothing. They fail because each is a *truncated
excerpt* whose top-level array is never closed. The fourth,
`premiere-corrected-v1.json`, has no comment problem either — its only defect
is a UTF-8 BOM, and it parses as a 446-element list once the BOM is stripped.

I repaired each according to what is actually wrong with it (appended the
missing `]` to the three; stripped the BOM from the fourth) rather than to what
the row expected, and recorded the discrepancy here instead of editing the row
to match the file. The row's disposition still stands; only its diagnosis was
wrong.

## Dispositions

The test applied throughout: retire only where the **file itself** supplies the
evidence (self-declared merger, a strictly later version in the same family, or
a document that is not a proposal at all) **and** no live reference points at
it. Everything else stays live. That is deliberately conservative — retiring on
inference alone would put evidence-destruction decisions in the hands of a pass
whose whole purpose is to make evidence auditable.

### Retired — 10 Markdown, moved to `docs/proposals/archive/`

| File | Evidence it supplies itself |
| --- | --- |
| `2026-10-23-...-ag-toolchain-stopcondition-amendment-v1.md` | Front matter: `status: "Merged per owner approval (2026-10-23)." Kept only as provenance. |
| `b5ccg-Review-of-the-B5-0017-Close-out Report.md` | Not a proposal — an independent review *of* the close-out report. Misfiled. B5-0017 closed. |
| `b5ccg-Review-of-the-B5-0017-Corrected-B5-0017-Report.md` | Not a proposal — the corrected close-out report itself (`status: "Claim done"`). Misfiled. |
| `claude-b5ccg-rule-id-scheme-v1.md` | Scheme landed as `docs/RULE_INDEX.md` + `build-rule-index.ps1` + `check-citations.ps1`. Nothing left to promote. |
| `proposal-claude-b5ccg-post-b5-0034.md` | Self-declares `version: "v1.1"`; live `-v1-3.md` is v1.3. |
| `proposal-claude-b5ccg-post-b5-0034-1v-2.md` | `version: "v1.2"`, same document, name transposed; live v1.3 supersedes. |
| `proposal-claude-b5ccg-post-b5-0034-v1-2.md` | `version: "v1.2"`, same document; live v1.3 supersedes. |
| `reply-...-recommendations-v1.md` | v1; live v2.2 states "Extends ...v1.md; where they differ, this document wins." |
| `reply-...-recommendations-v2.md` | v2; superseded by the live v2.2 of the same document. |
| `reply-...-recommendations-v2-1.md` | v2.1; superseded by the live v2.2 of the same document. |

### Retired — 4 JSON, repaired first, moved to `docs/proposals/archive/`

All four now parse. Both scratch tools are retained in `.agent/tmp/` as this
row's evidence: `.agent/tmp/b5-0236-json-fix.py` (the repair) and
`.agent/tmp/b5-0236-json-probe.py` (the probe that established the diagnosis).
An earlier draft of this report said the fix script had been removed after use.
That was false and is corrected here — nothing was deleted.

| File | Actual defect | After repair |
| --- | --- | --- |
| `premiere-corrected-v1.json` | UTF-8 BOM only | parses, list len 446 |
| `premiere-corrected-v1-with-assessment.json` | truncated array, no `//` | `]` appended, len 2 |
| `card-pool-corrected-premiere-v1-with-assessment.json` | truncated array, no `//` | `]` appended, len 2 |
| `premiere-corrected-v1-with-warning.json` | truncated array, no `//` | `]` appended, len 1 |

### Given markers — 4 Markdown, stay live

Each `_authority` is a bare path registered in `docs/AUTHORITY_INDEX.md`, as
the checker requires. No `_authority` was invented where no honest one exists:
where a file's claim reaches beyond the registered source, an `_authority_note`
records the limit.

| File | `_authority` | Note carried |
| --- | --- | --- |
| `card-pool-diff-rollup-v1.md` | `authoritative-character-data.json` | limited to the four FIXED-rarity records it corrects; the wider census has no registered Source of Truth |
| `card-pool-rewrite-v1.md` | `authoritative-character-data.json` | same limit |
| `claude-b5ccg-gameloop-clarification.md` | `BABYLON5_CCG_RULEBOOK.md` | self-declares the rulebook as primary source; argues an interpretation, carries no data |
| `proposal-claude-b5ccg-gui-resdesign-v1.md` | `BABYLON5_CCG_RULEBOOK.md` | same basis; presentation changes only |

The two rulebook-based files had no front matter at all, so one was prepended.
Marker block added to each: `_proposal`, `_status: "candidate"`, `_authority`,
`_authority_note`, `_markers_added: "2026-11-06, B5-0236"`.

**Incident worth recording.** `card-pool-diff-rollup-v1.md` is a mixed-EOL
file — measured 1270 CRLF terminations against 337 LF-only ones. The first
marker script split the file on a single detected newline, so the whole file
landed in one element and its `assert` fired. No write occurred (verified: the
file was still 182,336 bytes with `---` as line 1 and no `_markers_added`). The
replacement script splits with `re.split(r'(\r\n|\r|\n)', raw)` and re-joins
each line with *its own* terminator; the file is now 182,610 bytes with its
1275 CRLFs (its original 1270 plus the 5 inserted lines) and LF-only count
unchanged at 337. `b5-0236-mark2.py` supersedes `b5-0236-mark.py`, which is
retained in `.agent/tmp/` only as the record of the failure; it must not be
re-run. Had the write succeeded first, the mixed-EOL file would have been
silently normalised.

### Left live and exempt — 11 baseline entries, with reasons

Every remaining baseline line has a written reason, which the row required.

| File | Why it stays |
| --- | --- |
| `b5-0035-kind-question-v1.md` | Poses an open question (two readings for the 42 placeholder kinds) still awaiting an owner answer on B5-0035. No later version exists. |
| `card-pool-corrected-premiere-v1.json` | Its markers were **deliberately removed** by its own promotion entry in `docs/DECISIONS.md` (2026-11-02, line 3538). Re-adding them would reverse a recorded decision, so it stays marked-erased and exempt. |
| `claude-b5ccg-governance-and-ledger-fixes-v1.md` | Candidate with no later version and no self-declared merger. Parts of its content landed by other routes, but the document does not say so, so it is not evidence. |
| `claude-b5ccg-next-task-specs-v1.md` | Candidate with no later version and no self-declared merger. |
| `claude-b5ccggamedesign-system-improvements-v1.md` | The fork's own stated source (`AGENTS.md` names it as the candidate this repo continues from) and itself states "Supersedes nothing." Retiring it would cut the fork's basis. |
| `proposal-b5-card-scanning-system-v1.md` | Live: three DONE ledger rows (B5-0165, B5-0166, B5-0167) reference it, and B5-0166 appended an evidence register inside it. |
| `proposal-b5-card-scanning-system-v2.md` | The later version of that protocol (`document_version: "2.0"`), still candidate; no row has closed it. |
| `proposal-claude-b5ccg-post-b5-0034-v1-3.md` | Newest of its family (v1.3). Nothing supersedes it. |
| `reply-...-recommendations-v2-2.md` | Newest Claude reply (v2.2); it declares itself the winner over v1. |
| `reply-...-recommendations-v3.md` | `supersedes: "Nothing"` — it answers Claude's v2 rather than replacing any file. |
| `reply-...-recommendations-v4.md` | `supersedes: "Corrects one number in ...v3.md. Everything else in v3 stands." Correcting one number does not retire v3, so both stay. |

## Result and evidence

`.agent/PROPOSAL_MARKERS_BASELINE.txt`: **29 entries reduced to 11** (LF, no
BOM, 1375 bytes). Header updated to record the reduction and to point at this
report for the reasons.

Probes, all run after every change:

```
check-proposal-markers.ps1   PASS: 5 compliant, 0 violating, 11 grandfathered   exit 0
test-proposal-markers.ps1    RESULT: PASS (6 checks, 0 failures)                exit 0
                             (still rejects an unregistered _authority: F2)
check-citations.ps1          PASS, unresolved RB: refs: 0                       exit 0
test-encoding-guard.ps1      RESULT: PASS (4 checks, 0 failures)                exit 0
test-citation-ratchet.ps1    RESULT: PASS (5 checks, 0 failures)                exit 0
```

The four marked files first appeared as `NOTE ... now carries markers; remove
it from the baseline` and the 14 retired ones as `WARN baseline entry no longer
exists`; both sets of messages are gone after the baseline rebuild, which is
the red-then-green evidence for this row.

`docs/proposals/` now holds 16 top-level files: 5 with markers, 11
grandfathered. `docs/proposals/archive/README.md` carries the one-line reason
for each of the 14 retired files and states plainly that the three "comment"
JSONs were truncated rather than commented.

## Verification caveat

Most of `docs/proposals/` is untracked (only 17 files are in `git ls-files`),
so git cannot prove the per-file edits. Each edit was verified by byte-length
and head-line comparison instead, and those measurements are recorded above.

## Final gate

Run after close-out (`RUN_TESTS=1 sh b5ccg/compile.sh`, JDK 25.0.4.1 and Git
`usr/bin` on `PATH`, from the repo root):

```
Tooling probes: 12 passed, 0 failed
[PASS] Data-Authority Gate PASSED
[PASS] designation check has a proven red state (4 rejected, 2 accepted)
GATE EXIT=0
```

`test-proposal-partition` also passes, so moving files into
`docs/proposals/archive/` did not disturb whatever partition rule it enforces
(it was written against the top level only).

This closes the third and last item of `prompt-repair-b5-0233.md`: Item 1 is
B5-0234 (DONE), Item 2 is B5-0235 (DONE), Item 3 is this row.

## Review and corrections (2026-11-06)

A close-out review by **DeepSeek V4.1 Flash Free** (different model family from
this pass's author) raised seven discrepancies. [Amended 2026-11-06 (B5-0245):
this review was originally recorded as `assessor_llm` above rather than as an
`unassessed_revision`. That was wrong: the review is UNFILED, so it cannot carry
an assessor entry (B5-0238 section 3 point 2), and the same front matter still
denied that any assessor entry existed. The seven findings below are unchanged.]
Each was re-measured here before being accepted or declined; none was taken on
trust.

**Accepted and fixed (3).** All three were my own errors, and all three were in
this pass's artifacts rather than in the work product.

1. This report claimed `.agent/tmp/b5-0236-json-fix.py` was "removed after
   use". It was not; both it and `-json-probe.py` are still on disk. The claim
   is corrected above. Nothing was deleted.
2. `.agent/CITATION_BASELINE.txt` recorded the B5-0234 repair as "6 retargeted
   … 3 folded … 1 reworded … 2 retired", which sums to 12 against the 18 it
   claims to account for. The true figure is **12 retargeted** (B5-0234's own
   report states it); the header now says 12 and sums to 18. This was an
   arithmetic slip made while writing the comment, not a miscount of the work.
3. The marker block inserted into the mixed-EOL rollup file used LF, the
   terminator of its first line, which added 5 lone LFs to the very file this
   pass had just called fragile. The five lines now use the file's dominant
   CRLF: CRLF 1270 to 1275, LF-only unchanged at 337.

**Recorded with rationale, deliberately not changed (4).**

4. The mojibake tally is incomplete, not wrong. Besides the nine U+FFFD at
   DECISIONS lines 508–518 and 3301 there are two further lines — **3619 and
   3622** — carrying a *double-encoded* em dash (`â€”`, the UTF-8 bytes of
   U+2014 read as cp1252 and re-encoded). They are invisible to
   `test-encoding-guard.ps1` for the same reason U+FFFD is: both are valid
   UTF-8. All eleven predate this pass (3619/3622 sit in the B5-0231 entry
   written 2026-11-06 by another agent, and that entry already records the
   file's mixed encoding at line 3626). Repairing another agent's entry is a
   separate row, not an edit to be smuggled into this one.
5. `B5-0235-…RELEASED.json` and `B5-0236-…RELEASED.json` carry
   `new-claim.ps1` defaults: `scope: ["unspecified"]` and
   `javac: "1.8.0_292"`, against the reports' seeded scopes and the measured
   `javac 25.0.4.1`. The defaults are truthful about the invocation — that
   agent id omitted `-Scope` and `-Javac` on those two calls, while B5-0234 did
   not. Rewriting a finished claim record would make it claim a provenance it
   did not have, so the inconsistency stands documented instead, and future
   claims in this repo should pass both parameters explicitly.
6. The B5-0236 ledger row still says four files "carry `//` comments". That
   remains false. Editing a seeded row's text would need a mechanism the shared
   files protocol does not give this pass (rows are appended, not rewritten),
   and silently trueing it up would hide that the row ever misdiagnosed them.
   The correction is in this report and in the DECISIONS entry, which is where
   the next reader will look.
7. B5-0237 reads SUPERSEDED although the work it names was performed. That is
   the intended reading: the ratchet self-test hunk exists, but it was built
   under B5-0234, so B5-0237 as a row describes nothing that still needs doing.
   `flip-ledger.ps1` accepts only OPEN/DONE/CLAIMED/BLOCKED/SUPERSEDED/VOID,
   and of those SUPERSEDED is the only one that is not a false "completed
   here".

## Front-matter reconciliation, 2026-11-06, B5-0245

This report's front matter previously carried an `assessor_llm` entry naming a
**DeepSeek V4.1 Flash Free** close-out review. That review is real — its seven
findings and their dispositions are the section above — but it was delivered in
chat and **never filed**, so no reader could check its substance, its
measurements, or its voice. In the same front matter, the
`unassessed_revision` note still said that no different-model-family reviewer
had run and that no assessor entry was claimed. Both statements could not be
true at once, and the first one recorded a review whose findings also touched
B5-0234's and B5-0235's artifacts while only this report was marked assessed.

The adjudication is GLM's: `.agent/REPORTS/2026-11-06-opencode-glm-5-3-flash-01-assessment-B5-0231-0237-B5-0238.md`
section 3 rules the entry "INVALID AS RECORDED" for exactly these reasons, and
section 10 shows the precedent — GLM received its own chat review and declined
to record it as an assessor entry, on the same ground, the same day.

Reconciliation applied here (B5-0245), minimum scope plus siblings:

- `assessor_llm` now names the **filed** GLM pass-3 audit (family GLM), which
  covers this pass at sections 2.F, 3, 4 and 5 and was measured against the
  post-fix tree. Family bar met: GLM is a different family from Tencent HY4.
- The old `unassessed_revision` note was amended **in place** with a dated
  bracket, so the history stays visible and the contradiction ends. The
  revision itself remains unassessed.
- The DeepSeek review is **downgraded, not erased**: it stays described in the
  body as history, with all seven dispositions intact.
- The same `assessor_llm` bullet was added to my sibling reports
  B5-0234, B5-0235 and B5-0237, which the same audit covers (section 3 point
  H.4 noted that only B5-0236 was marked assessed).

Nothing else changed. No finding, disposition, artifact or measurement was
touched; `author_llm` is untouched; no file under `docs/` was modified.

## Not done here

This row disposed of files. It did not promote any of them, and it did not
resolve the still-open questions the 11 survivors carry. In particular,
`proposal-b5-card-scanning-system-v1.md` and `-v2.md` remain candidates that
DONE rows already cite, which is its own tension and belongs to a separate row.
