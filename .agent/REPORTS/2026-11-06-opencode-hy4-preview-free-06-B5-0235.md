---
document:
  title: "B5-0235 - the Authority Designation Rule now holds for the file it designates: authoritative-character-data.json carries status Authoritative, and check-data-authority.py fails (with a proven red state) when a designated file does not"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Tencent HY4 Preview Free)", version: "tencent/hy4-preview-free"}
  created_date: "2026-11-06"
  last_modified_date: "2026-11-06"
  last_modified_by_llm: {name: "opencode (Tencent HY4 Preview Free)", version: "tencent/hy4-preview-free"}
  assessor_llm:
    - {name: "opencode (GLM 5.3 Flash)", version: "z-ai/glm-5.3-flash (nvidia)", family: "GLM", passes: 1, date: "2026-11-06", note: "filed pass-3 audit of the B5-0231..B5-0237 chain, which includes this pass: .agent/REPORTS/2026-11-06-opencode-glm-5-3-flash-01-assessment-B5-0231-0237-B5-0238.md (its sections 2.E and 5; ledger row B5-0245 records this reconciliation as its remedy). Recorded under B5-0245 so coverage is not claimed for B5-0236 alone (B5-0238 section 3 point H.4). The GLM audit assessed the post-fix tree."}
  agent_id: "opencode-hy4-preview-free-06"
  claim: ".agent/CLAIMS/B5-0235-opencode-hy4-preview-free-06.RELEASED.json (released at close-out)"
  unassessed_revision:
    - {author_llm: {name: "opencode (Tencent HY4 Preview Free)", version: "tencent/hy4-preview-free"}, date: "2026-11-06", change: "the metadata fix, the designation check added to check-data-authority.py, its --self-test mode, the compile.sh wiring, the AGENTS.md section 3 enforcement note and this report", note: "no different-model-family reviewer ran in this session, so no assessor entry is claimed (AGENTS.md section 1). Recorded as unassessed. [Amended 2026-11-06 (B5-0245): this note described the authoring session only; assessor coverage is now recorded in assessor_llm - GLM, filed pass-3 audit, which covers this pass together with B5-0234/0236/0237 (B5-0238 section 3 point H.4). This revision's unassessed status is unchanged.]"}
---

# Outcome: DONE

Task B5-0235, seeded scope `docs,tooling,resources`. Agent id
`opencode-hy4-preview-free-06`. `javac -version` recorded verbatim at boot:
`javac 25.0.4.1`.

## What was carried

B5-0233 found that the Authority Designation Rule (AGENTS.md §3) and the single
file the rule designates disagreed: the rule requires
`status: "Authoritative"` plus a provenance `source`, and
`authoritative-character-data.json` carried `status: "HUMAN-SCANNED"` with the
provenance label spent on a descriptive sentence ("Physical card scanning by
multiple AI agents"). Nothing failed. A rule that names one file, describes it
wrongly, and cannot detect the disagreement is a claim, not a rule — the same
shape as the unenforced marker rule B5-0233 had just closed, one paragraph up.

## Fix — Option A only

Two lines inside `metadata`, changed textually (no re-serialisation), so the
`characters` array was never rewritten:

```diff
-    "status": "HUMAN-SCANNED",
-    "source": "Physical card scanning by multiple AI agents",
+    "status": "Authoritative",
+    "source": "HUMAN-SCANNED",
+    "source_description": "Physical card scanning by multiple AI agents",
+    "designation_record": "2026-11-06 (B5-0235): status set to Authoritative and source reduced to the provenance label the Authority Designation Rule (AGENTS.md section 3) requires; the descriptive scan text was moved verbatim to source_description so nothing was lost, and no character value changed.",
```

The descriptive text is preserved verbatim in `source_description`, so nothing
was lost: `source` now carries the provenance label the rule asks for, and the
sentence it used to carry survives one line below. `scan_dates`,
`extraction_date`, `assessor_info`, `authoritative_reports` and `notes` are
untouched.

**No authoritative data value changed.** The `characters` array is untouched:
four records, still byte-identical. The evidence, stated plainly because git
cannot supply it — `authoritative-character-data.json` is **untracked** (`git
ls-files` returns nothing for it), so there is no committed baseline to diff
against, and the file has no duplicate anywhere in the tree (searched: it is the
only copy). What can be shown: the edit was a two-line textual replacement that
touched no other bytes; the array still holds 4 records; and the gate's field
comparison against the *tracked* deployed file still reports
`All 4 authoritative characters match deployed`, which would fail loudly if any
canonical value had moved.

## The check — added to the existing gate, not a new probe

`.agent/tools/check-data-authority.py` gained
`check_authority_designation(domains, root)`, called before the existing domain
comparison. It asserts two halves of the rule:

1. **A registered Source of Truth must conform.** The designated file must live
   at repo root or under `docs/` (never `.agent/`, never `docs/proposals/` — a
   candidate cannot be its own domain's authority), must exist, and, when it is
   JSON, must carry `status: "Authoritative"` and a non-empty `source`. The
   check accepts the field either in a `metadata` block or at top level, because
   the rule says "front matter or top-level field" and the named file uses a
   metadata block. Non-JSON designated files get the location check only:
   `BABYLON5_CCG_RULEBOOK.md` is designated and its body is pinned by
   AGENTS.md §2, so demanding front matter there would demand an edit the
   project has already ruled out.
2. **A "None established" row registers nothing.** Three domains (Card Text,
   Starter Deck Rosters, Card Census) declare that no source exists. Reporting
   those as missing fields invites the next reader to invent an authority, which
   is precisely what the registration exists to prevent; the parser already
   treats them as a recorded position, and this check now fails if such a row
   somehow also yields a path.

### Proven red state — measured before the fix

The check was written while the tree was still non-compliant, so the first run
is the red state rather than a reconstruction of one:

```
=== Data-Authority Gate Check ===
--- Authority Designation Rule (AGENTS.md section 3) ---
  [NO AUTHORITY] Card Text (PREMIERE): registered as 'none established'; no file is designated
  [NO AUTHORITY] Starter Deck Rosters (PREMIERE): registered as 'none established'; no file is designated
  [NO AUTHORITY] Card Census: registered as 'none established'; no file is designated

[FAIL] DATA-AUTHORITY GATE FAILED
  - [Character Stats (PREMIERE)] designated file 'authoritative-character-data.json' carries status 'HUMAN-SCANNED'; AGENTS.md section 3 requires 'Authoritative'
GATE_EXIT=1
```

Then green after the fix:

```
  [OK] Character Stats (PREMIERE): designated file 'authoritative-character-data.json' carries status 'Authoritative' and source 'HUMAN-SCANNED'
  ...
[PASS] Data-Authority Gate PASSED
GATE_EXIT=0
```

### Red state kept alive: `--self-test`

A check observed failing once is not a check that still fails. The script gained
a `--self-test` mode that builds a throwaway index and throwaway designated
files in a temp directory and requires each breakage to be caught:

```
=== check-data-authority.py --self-test (B5-0235) ===
  RED   Fixture Bad Status: rejected as required       (status HUMAN-SCANNED - the live defect)
  RED   Fixture No Source Label: rejected as required  (status right, provenance absent)
  RED   Fixture Missing File: rejected as required
  RED   Fixture Bad Location: rejected as required     (nested/child.json, outside root and docs/)
  GREEN Fixture Good: accepted as required
  GREEN Fixture None Established: accepted as required
[PASS] designation check has a proven red state (4 rejected, 2 accepted)
```

The two GREEN cases matter as much as the four RED ones: a check can buy four
failures by rejecting everything, and the good file plus the "none established"
row prove it does not.

`b5ccg/compile.sh` now runs this in the gate immediately after the check itself:

```sh
python3 ../.agent/tools/check-data-authority.py || exit 1
echo "=== Authority Designation self-test (B5-0235) ==="
python3 ../.agent/tools/check-data-authority.py --self-test || exit 1
```

It was added to the existing invocation rather than to `TOOL_PROBES` because it
is not a new script and not PowerShell — extending the gate's own checker keeps
one enforcement point for the §4 Data-Authority Gate, which now covers both
halves of §3.

## Documentation left truthful

* `docs/AUTHORITY_INDEX.md` line 13 now reads
  `(status: Authoritative, provenance source: HUMAN-SCANNED, verified by B5-0086, B5-0090, B5-0079)`,
  so the registry agrees with the file it registers.
* AGENTS.md §3 records that the first two bullets are checked rather than
  asserted, names the checker and the red state, and notes that before this row
  the rule and its one designated file disagreed without consequence. Recorded
  in `unassessed_revision` with `last_modified_by_llm` updated — an editorial
  record pass, never `assessor_llm` (AGENTS.md §1).

## Left red, deliberately

* **A provenance contradiction survives in the file, and this row did not
  resolve it.** `source` now says `HUMAN-SCANNED` while `source_description`
  says "Physical card scanning by multiple AI agents" — both preserved verbatim
  by design, Option A moves text rather than adjudicating it. `scan-attempt-inventory-report.md`
  already argues the file's own `HUMAN-SCANNED` claim is not established (its
  per-card `source_file` points at a proposal-tier file). That dispute is about
  *whether* these stats warrant the label, which is a human-scan question, not a
  metadata-format question; deciding it here would be deciding it by edit.
  Flagged, not fixed.
* The rule's third and fourth bullets — referenced by name in DECISIONS.md with
  a rule-ID, and every other domain file carrying `source_of_truth` — are *not*
  checked by anything. Only the first two are. A domain file that omits
  `source_of_truth` still passes today; that hole is carried forward, not
  closed here, and it is the next honest increment if someone wants it.
* `metadata.source` losing its descriptive meaning could confuse a reader who
  remembers the old shape; `source_description` sits one line below for that
  reason.

## Verification (this row)

| check | result |
|---|---|
| `check-data-authority.py` (red, pre-fix) | exit 1, names the exact status mismatch |
| `check-data-authority.py` (green, post-fix) | exit 0, `[OK] ... status 'Authoritative' and source 'HUMAN-SCANNED'` |
| `check-data-authority.py --self-test` | exit 0, 4 rejected / 2 accepted |
| `check-proposal-markers.ps1` | exit 0, 1 compliant, 0 violating, 29 grandfathered, 2 registered sources |
| `test-proposal-markers.ps1` | PASS 6/6, still rejects an unregistered `_authority` |
| `test-citation-ratchet.ps1` | PASS 5/5 (tree at 0 unresolved) |
| `test-encoding-guard.ps1` | PASS 4/4 |
| `check-citations.ps1` | 0 unresolved, exit 0 |
| JSON re-parse | valid; `characters` still 4 records |

Full gate `RUN_TESTS=1 sh compile.sh` runs once at close-out of all three rows.

**Amended 2026-11-06 (B5-0245):** `assessor_llm` above was `none`; it now names
the filed GLM pass-3 audit (family GLM, `.agent/REPORTS/2026-11-06-opencode-glm-5-3-flash-01-assessment-B5-0231-0237-B5-0238.md`),
which covers this pass too, and the `unassessed_revision` note gained a dated
correction. No finding, artifact or measurement changed.
