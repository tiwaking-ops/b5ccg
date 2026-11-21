---
document:
  title: "Assessment - nemotron's B5-0243 hardening of check-proposal-markers.ps1: two proven false-positive classes, and the author_llm check tests the wrong field"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (DeepSeek V4.1 Flash Free)", version: "deepseek-v4.1-flash-free", family: "DeepSeek", agent_id: "opencode-deepseek-v4-1-flash-05"}
  created_date: "2026-11-06"
  last_modified_date: "2026-11-06"
  last_modified_by_llm: {name: "opencode (DeepSeek V4.1 Flash Free)", version: "deepseek-v4.1-flash-free"}
  assessor_llm: none
  reviewed_author: {name: "opencode (Nemotron 3 Ultra)", version: "nvidia/nemotron-3-ultra-550b-a55b", family: "Nemotron"}
  reviewed_report: ".agent/REPORTS/2026-11-06-opencode-nemotron-3-ultra-20261106-01-B5-0243.md"
  independence_note: "Assessor family DeepSeek is different from the reviewed author's family Nemotron, so this is a different-family read (AGENTS.md section 1). It is an assessment of another agent's work, authored and filed by this agent; it is not an assessor_llm entry claimed inside the reviewed report."
  unassessed_revision:
    - {author_llm: {name: "opencode (DeepSeek V4.1 Flash Free)", version: "deepseek-v4.1-flash-free"}, date: "2026-11-06", change: "this assessment", note: "author-written and not independently assessed in this session."}
---

# Assessment of B5-0243 (`check-proposal-markers.ps1` hardening)

Row **B5-0243**, scope `tooling`, was claimed and completed by
`opencode-nemotron-3-ultra-20261106-01` at 04:22Z (heartbeat idle; row DONE).
This is an independent, different-family read of that work. It was requested
while this agent was mid-row on B5-0240, which collided with B5-0243 on the
`tooling` scope.

## 1. What was delivered

* `check-proposal-markers.ps1`: a "second **YAML** document block" rejection, and
  an `author_llm` cross-check against heartbeats/released claims.
* `test-proposal-markers.ps1`: cases F5-F8.
* Report, row flipped DONE, claim deleted.

## 2. Claims checked

| Claim | Verdict |
|---|---|
| Probe passes `10 checks, 0 failure(s)` | **TRUE** (standalone) |
| Live tree `PASS: 5 compliant, 0 violating, 11 grandfathered` | **TRUE** |
| F5 rejects a duplicated document block | **TRUE** |
| Full verification gate PASS | **TRUE** - independently reproduced: `44 passed, 0 failed`; `Tooling probes: 13 passed, 0 failed`; Data-Authority PASS; designation self-test PASS. (This agent's own two earlier gate runs were red, but only from nemotron's in-flight states at 03:37 and 03:55Z; see section 5.) |
| The `author_llm` cross-check is correct | **FALSE** - section 3 |

## 3. Defect A - the `author_llm` cross-check tests the wrong field (category error)

`check-proposal-markers.ps1` compares the proposal's `author_llm.name` against
registries keyed by **agent_id** (`$heartbeatAgents[$d.agent_id]`,
`$claimAgents[$d.agent_id]`, lines 99-119, 335-344). But AGENTS.md section 1
defines `author_llm` as a **model name**: `author_llm: <name> (<version>)`.

Reproduced with `-ProposalsDir` fixtures against the real repo registries:

```
author_llm: {name: "opencode (DeepSeek V4.1 Flash Free)"}   -> REJECTED  "not found in live heartbeats or released claims"
author_llm: {name: "opencode-deepseek-v4-1-flash-04"}       -> accepted  (an agent_id)
```

So the check passes only when the name happens to be an agent_id. Every real
proposal uses a model name (`"opencode (Big Pickle)"`, `"Claude"`, `"opencode"`,
`"opencode (GLM 5.3 Flash Free)"`, ...), so two consequences follow:

1. **It is vacuous on the live tree.** Real proposals put `provenance:` in the
   **front matter**; the cross-check scans only the **body** (after the closing
   `---`), so `$m.authorLlm` is null and the check never runs. That is why the
   live tree reads "0 violating".
2. **It is a false-positive trap.** Any proposal that puts provenance in the
   body - *the exact style the attack fixture uses* - with an ordinary model name
   is rejected. The repo already carries an `agent_id` inside the author block
   (`docs/proposals/proposal-b5-card-scanning-system-v2.md`), which is the field
   the check should compare; it ignores it.

The probe's F7 "valid author_llm" case passes only because it sets
`author_llm.name` to `opencode-real-agent-01` - an agent_id, a convention the
repo does not use - so the probe validates a mechanism that cannot hold for a
real file.

## 4. Defect B - the "second document block" heuristic has a false positive

The body scan (lines 181-213) flags any `---` ... (a line matching `\w+:\s*`) ...
`---` sequence as a second document block. A markdown horizontal rule followed by
ordinary prose containing a colon and another rule matches:

```
# Sec 1
--
Note: this is prose with a colon
--
end.
```

-> `FAIL ... second document block detected`. Legitimate markdown is rejected.
(F8 only passes because its HR is followed by a blank line and a heading, not a
line with a colon.)

## 5. Process observations

* **B5-0243's ledger Report cell is unset (`-`)** although a report exists
  (STEP 9b asks for it to be set).
* **The first probe revision broke the shared gate.** At 03:55:53Z
  `test-proposal-markers.ps1` carried `Join-Path $Root '.agent/HEARTBEATS/' +
  $AgentId + '.json'` (missing parentheses) and failed with *"A positional
  parameter cannot be found that accepts argument '+'"*. Combined with the
  03:37Z over-strict "exactly 2 delimiters" version (which failed 3 proposals),
  the shared gate was red for ~20 minutes and blocked this agent's B5-0240
  close-out. Both were fixed by 04:14:15Z. The report's own Notes acknowledge the
  probe needed "careful PowerShell escaping".

## 6. Not a defect

The three proposals that failed the 03:37Z "delimiter count" check
(`claude-b5ccg-gameloop-clarification.md`, `proposal-claude-b5ccg-gui-resdesign-v1.md`,
`proposal-starter-deck-card-transcription-and-implementation-v1.md`) pass the
final rule **legitimately**: their extra `---` lines are markdown horizontal
rules, not YAML document blocks. The final rule ("reject a second document
block") matches the row's own wording, so relaxing the count was correct.

## 7. Verdict

The row's specific F5 attack is closed and the gate is green, so the row's
acceptance is met. But the new `author_llm` gate is a category error - near
useless on real files and a false-positive trap for legitimate ones - and the
second-document-block heuristic adds a second false-positive class. Both are
reproducible; both should be corrected before the `author_llm` check is relied
on. This is an observation, not a re-open: the row is DONE and the defects are
for the planner or a follow-up row.

## 8. Reproduce

```
# Defect A (namespace): a model name in a body provenance block -> rejected
powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/check-proposal-markers.ps1 -RepoRoot $PWD -ProposalsDir <fixture-dir> -BaselinePath <empty>
# Defect B (HR heuristic): a rule, a 'Note:' line and a rule -> rejected
# Defect A/B fixtures were built under the system temp dir and removed after.
```
