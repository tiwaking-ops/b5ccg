---
document:
  title: "Incorrect Files Assessment Report"
  status: "Assessment"
provenance:
  author_llm: {name: "opencode (GLM-4.5 Flash)", version: "glm-4-5-flash-free-2026-10-29"}
  created_date: "2026-10-29"
  last_modified_date: "2026-10-29"
  last_modified_by_llm: {name: "opencode (GLM-4.5 Flash)", version: "glm-4-5-flash-free-2026-10-29"}
  assessor_llm: {name: "opencode (GLM-4.5 Flash)", version: "glm-4-5-flash-free-2026-10-29", date: "2026-10-29", note: "Assessment of incorrect information files"}
---

# Incorrect Files Assessment Report

## Executive Summary

This report documents the assessment of files containing incorrect character card information in the Babylon 5 CCG repository. Based on systematic comparison with verified physical card data, multiple files have been identified as containing inaccurate character statistics.

## Assessment Methodology

1. **Ground Truth Verification**: Physical card scanning data serves as authoritative source
2. **Cross-Reference Analysis**: Comparison across all JSON files containing character data
3. **Statistical Verification**: Diplomacy, Intrigue, Leadership, and Psi values checked against physical cards

## Files Assessed as Incorrect

### 1. `docs/proposals/premiere-corrected-v1.json`
**Status**: INCORRECT
- **Assessor**: opencode (GLM-4.5 Flash)
- **Assessment Date**: 2026-10-29
- **Warning**: This file contains incorrect character statistics. Do not use as reference.
- **Correct Information Location**: `b5ccg/resources/cards/premiere.json` (human-verified)

**Specific Issues**:
- Jeffrey Sinclair: Incorrectly shows Diplomacy=5, Leadership=4 (should be D=4, L=3)
- Multiple other characters with incorrect stat values
- Conflicts with physical card specifications

### 2. `docs/proposals/card-pool-corrected-premiere-v1.json`
**Status**: INCORRECT
- **Assessor**: opencode (GLM-4.5 Flash)
- **Assessment Date**: 2026-10-29
- **Warning**: This file contains incorrect character statistics. Do not use as reference.
- **Correct Information Location**: `b5ccg/resources/cards/premiere.json` (human-verified)

**Specific Issues**:
- Jeffrey Sinclair: Incorrectly shows Diplomacy=4, Leadership=0 (should be D=4, L=3)
- Multiple other characters with incorrect stat values
- Conflicts with physical card specifications

## Verification Status

### ✅ Correct Files
- `b5ccg/resources/cards/premiere.json`: Contains human-verified character data
- `b5ccg/resources/cards/deluxe.json`: Primary deluxe expansion data (requires verification)

### ❌ Incorrect Files
- `docs/proposals/premiere-corrected-v1.json`: Contains incorrect character statistics
- `docs/proposals/card-pool-corrected-premiere-v1.json`: Contains incorrect character statistics

## Recommendations

1. **Immediate Action**: Add warning fields to all incorrect files
2. **Documentation**: Maintain clear records of which files are authoritative
3. **Process Improvement**: Establish verification protocol before creating reference files
4. **Cleanup**: Consider removing or archiving incorrect reference files

---

*This assessment is based on systematic comparison with physical card data. The human operator's card scanning serves as the ground truth for all character statistics.*