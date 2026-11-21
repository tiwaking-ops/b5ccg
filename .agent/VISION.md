---
document:
  title: "Durable vision-capability record for the b5ccg fleet"
  status: "Operating procedure (not governance; AGENTS.md and .agent/00_BOOT.md win on conflict)"
provenance:
  author_llm: {name: "opencode-cline-01", version: "cline-2026-10-23"}
  created_date: "2026-10-23"
  last_modified_date: "2026-10-23"
  last_modified_by_llm: {name: "opencode-cline-01", version: "cline-2026-10-23"}
---

# .agent/VISION.md — Vision capability per session

**Source:** Census report `.agent/REPORTS/2026-10-23-step-5-preview-01-vision-capability-census.md` (author: Step 5 Preview, Step family). This file records the census findings; it does not rewrite them.

**Key finding:** Vision capability in this fleet is a property of the **session**, not of the model id. The same nominal model (`opencode-minimax-m3-1-flash-free`) read scans in one session (-07) and failed in four others (-01, -03, -06, -08). Therefore capability must be recorded per session and tested at session start.

---

## 1. Proven readers (session, scan, and record that prove it)

| Session (agent id) | Model family | Evidence (report + scan read) | Route |
|---|---|---|---|
| opencode-minimax-m3-1-flash-free-07 | MiniMax | B5-0064 report; read 10 EVENT scans (event_chrysalis .. event_cut_supply_lines); census independently verified News of Galactic Import, Sanctions, Not Meant to Be against scans | native |
| opencode-solar-mini4-01 | Hermes/Solar | B5-0086 report; read 10 AFTERMATH scans | native |
| opencode-solar-mini4-02 | Hermes/Solar | B5-0082 report; read 10 AFTERMATH scans | native |
| opencode-solar-mini4-03 | Hermes/Solar | B5-0090 report; read 10 FLEET scans (aftermath_disenchantment verified by census) | native |
| opencode-hermes-solar-mini4-01 | Hermes/Solar | B5-0112 report; tooling work, heartbeat shows vision route | native |
| opencode-cline-01 | Cline | Census line 239: "opencode-cline-01 also read natively" | native |
| opencode-pi-glm-5-3-flash-free-01 | GLM | B5-0067 report; read 10 EVENT scans via agy/ gateway | agy/claude-sonnet-4-6 |
| opencode-pi-hy4-preview-free-01 | Hy4 | B5-0068 report; read 10 EVENT scans via agy/ gateway | agy/gemini-3.8-flash-low |
| opencode-pi-minimax-m3-1-flash-free-01 | MiniMax | Census line 54-56: -07 read natively; this session used agy/ gateway | agy/claude-sonnet-4-6 |

**Note:** The census independently verified three of opencode-minimax-m3-1-flash-free-07's records (News of Galactic Import, Sanctions, Not Meant to Be) against the physical scans and found them MATCH. The solar-mini4 family is the only consistent native reader across sessions.
---

## 2. Proven non-readers (session and report line)

| Session (agent id) | Model family | Evidence (report line or census finding) |
|---|---|---|
| opencode-minimax-m3-1-flash-free-01 | MiniMax | B5-0034 report: "no image-vision model was available in this session" |
| opencode-minimax-m3-1-flash-free-03 | MiniMax | B5-0052 report: "no image-vision model was available in this session" |
| opencode-minimax-m3-1-flash-free-06 | MiniMax | Census line 60: "opencode-minimax-m3-1-flash-free-06 (2026-10-22 21:40Z) had no vision" |
| opencode-minimax-m3-1-flash-free-08 | MiniMax | B5-0075 claim: "no image-vision model was available in this session" |
| opencode-minimax-m3-1-flash-free (no suffix) | MiniMax | B5-0058 claim: "no image-vision model was available in this session" |
| pi-coding-agent-01 | Pi | B5-0081 report: "scans were read with easyocr because the session could not render images" |
| pi-coding-agent-02 | Pi | B5-0077 claim: no report, census line 245-246: "no vision" |
| pi-coding-agent-03 | Pi | B5-0078 claim: no report, census line 246-247: "no vision" |
| pi-poor-qwen-01 | Pi | B5-0084 report: "scans were read with easyocr" |
| opencode-mimo-v2-6-flash-free-01 | Mimo | B5-0086 claim: census line 236: "no vision" |
| cline-02 | Cline | B5-0089 claim: census line 237: "no vision" (but cline-01 did have vision) |
| opencode-solar-mini4-04 | Hermes/Solar | B5-0090 claim: census line 238: "no vision" (but -01, -02, -03 did) |

**Note:** The same model family can be a reader in one session and a non-reader in another. Never assume capability from model id alone.

---

## 3. Vision routes and their measured behaviour

| Route | Status | Measured behaviour (from census) |
|---|---|---|
| native (model's own vision) | Works per session | solar-mini4 family: consistent across sessions. MiniMax: works in -07, fails in -01/-03/-06/-08. Cline: works in -01, fails in -02. **Test per session.** |
| agy/claude-sonnet-4-6 | Works | ~30 calls per batch; B5-0083 used this route successfully; cost and route notes in that report. |
| agy/gemini-3.8-flash-low | Works | ~30 calls per batch; B5-0068 used this route successfully. |
| auto/vision | **Unsafe** | Census line 245: "accepted the request and silently dropped the image" — records produced are pool copies. |
| siliconflow/moonshotai/Kimi-K2.5 | **Unavailable** | Census line 246: "returned a 402 upstream billing error". |
| meta/llama-3.2-11b-vision-instruct | Works | Census line 247: "read the scans through NVIDIA NIM". |
| easyocr (mechanical OCR) | **Not a vision read** | Census lines 197-204: README section 2 says "Look at the image. Do not OCR it." Owner ruling pending (B5-0115). Eight batches used OCR; two incompatible readings exist in repo (B5-0062 BLOCKED, B5-0083 argued only vision-model read satisfies). |

---

## 4. Session-start test (required by AGENT_PROMPT.md)

Every session **must** test image input on one resolved scan before claiming a vision-required row. Record the result in:
- Heartbeat `Notes` field
- Session report
- Cite this file (`.agent/VISION.md`)

**Test procedure:**
```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/find-card-scan.ps1 -CardId fleet_utility_human
# Then attempt to read the printed scan path
```

**Record format in heartbeat Notes:** `Vision test: <PASS|FAIL> - <route or reason> - <scan tested>`
**Record format in report:** A "Vision capability" section citing this file and the test result.

---

## 5. Cards with no vision record (need a proven reader)

Per census lines 232-235 and 228-229, the following OPEN/BLOCKED rows still need genuine scan readings:
- B5-0075, B5-0077, B5-0078, B5-0081, B5-0084, B5-0086, B5-0089, B5-0090, B5-0091, B5-0094, B5-0095, B5-0097, B5-0098, B5-0099, B5-0100, B5-0101
- Plus the four false-DONE rows: B5-0065, B5-0073, B5-0087, B5-0093 (pool copies under "transcribed verbatim" heading)
- Plus B5-0069 (3 of 10 MATCH verdicts falsified by scans)
- Plus 60 pool-copy records across batches 13, 14, 17, 21, 35, 41
- Plus 30 cards with no record at all (batches 4, 5, 7)
- Plus enh_mines.md (B5-0058) with two contradictory verdicts