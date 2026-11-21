---
document:
  title: "B5-0104 - Fix aftermath id-stem asymmetry: canonicalKey now collapses de_am_X onto aftermath_X"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3-5-super-vl-free-2026-10-26-01"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3-5-super-vl-free-2026-10-26-01"}
  assessor_llm: none
---

## B5-0104 — AFTERMATH id-stem asymmetry (engine scope)

### Task
Fix `CardIdNamespaceGuard.canonicalKey` so all 58 AFTERMATH deluxe records (`de_am_X`) canonicalise to their premiere twins (`aftermath_X`). Previously `canonicalKey` only stripped `de_`, yielding `am_X` for deluxe aftermath ids, which never matched `aftermath_X`.

### Change (engine scope only, small diff)

1. **`b5ccg/src/b5ccg/engine/CardIdNamespaceGuard.java`** — `canonicalKey` now strips `de_am_` → `aftermath_` before falling through to the `de_` strip:
   - `canonicalKey("de_am_x")` → `aftermath_x` (was `am_x`)
   - `canonicalKey("aftermath_x")` → `aftermath_x` (unchanged)
   - `canonicalKey("de_x")` → `x` (unchanged)
   - `canonicalKey(null)` → `null` (unchanged)

2. **`b5ccg/src/b5ccg/engine/CardSetManifestChecker.java`** — removed the aftermath workaround (`deluxe.startsWith("de_am_") && kb.equals("aftermath_" + deluxe.substring(6))`) that let non-collapsing aftermath pairs pass. `canonicalKey` now makes them match natively, so the special case is dead code.

3. **`b5ccg/src/b5ccg/engine/HeadlessCanonicalParityProbe.java`** — replaced the `de_am_` workaround in the non-canonical-literal check with a `poolIds.contains(canonicalKey(r))` test; added an assertion that `canonicalKey("de_am_x")` equals `aftermath_x`.

4. **`b5ccg/src/b5ccg/engine/HeadlessPrintingDiffTriageProbe.java`** — flipped the §4 negative control ("aftermath must NOT collapse") to a positive convergence assertion ("canonical keys match; `canon(de_am_X)` yields `aftermath_X`").

5. **`b5ccg/src/b5ccg/engine/CardEffects.java`** — updated the `behaviourReferences()` javadoc to record that aftermath slugs now converge under `canonicalKey`.

### Verification gate
- `RUN_TESTS=1 sh compile.sh` exit 0.
- 40/40 gate classes PASS, failing-name set = empty.
- 5/5 tooling probes PASS.
- Key classes: `HeadlessCanonicalParityProbe` PASS, `HeadlessPrintingDiffTriageProbe` PASS, `CardSetManifestChecker` PASS, `HeadlessCardIdNamespaceProbe` PASS, `HeadlessAftermathDetachProbe` PASS.
- Recorded javac: `javac 25.0.4.1`.

### Why this is safe
- The change is purely additive to `canonicalKey`: it only *adds* a new mapping (`de_am_X` → `aftermath_X`) and leaves all existing mappings (`de_X` → `X`, bare → bare, null → null) intact.
- No CardEffects behaviour sets were edited; the existing `aftermath_X`/`de_am_X` dual entries in the aftermath sets now resolve through the shared canonical key instead of requiring both literals.
- No card data (JSON), census, or rulebook files were edited.
- The probe edits turn the old negative control into a positive assertion, so the gate now *requires* collapse rather than forbidding it.

### Ambiguity / scope notes
- No vision required (engine scope, not card-text). No card-text rows were claimed.
- This is a bug fix, not a rules/governance interpretation, so no `docs/DECISIONS.md` entry is required (STEP 9c condition not met).
- No novel pattern-family lesson identified (STEP 9d skipped).
- One task per session; no second row claimed.
