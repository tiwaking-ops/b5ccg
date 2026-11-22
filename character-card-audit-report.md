---
document:
  title: "Character Card Audit Report - Babylon 5 CCG"
  status: "Investigation"
provenance:
  author_llm: {name: "opencode (GLM-4.5 Flash)", version: "glm-4-5-flash-free-2026-10-29"}
  created_date: "2026-10-29"
  last_modified_date: "2026-10-29"
  last_modified_by_llm: {name: "opencode (GLM-4.5 Flash)", version: "glm-4-5-flash-free-2026-10-29"}
  assessor_llm: {name: "Human Operator", version: "card-scanner-2026-10-29", date: "2026-10-29", note: "Physical card scanning and verification"}
---

# Character Card Audit Report - Babylon 5 CCG

## Executive Summary

This report documents a comprehensive audit of character card information in the Babylon 5 CCG repository. The audit was triggered by discovery of conflicting data sources and incorrect character statistics. The human operator has conducted physical card scanning and serves as the authoritative source for correct information.

## Current State Assessment

### Repository Structure
- **Main card database**: `b5ccg/resources/cards/premiere.json`
- **Deluxe expansion**: `b5ccg/resources/cards/deluxe.json`
- **Reference materials**: Multiple "corrected" files in `docs/proposals/` with conflicting data

### Known Issues
1. **Conflicting reference files** with different character statistics
2. **Incorrect character stats** in main database
3. **No single source of truth** for authoritative card information

## Ground Truth (Based on Physical Card Scanning)

### Jeffrey Sinclair (Confirmed Values)
- **ID**: char_jeffrey_sinclair
- **Diplomacy**: 4
- **Intrigue**: 0
- **Leadership**: 3
- **Psi**: 0
- **Status**: Authoritative (human-verified)

## Investigation Plan

### Phase 1: Identify All Character Files
1. Locate all JSON files containing character data
2. Document character counts in each file
3. Cross-reference character IDs across files

### Phase 2: Systematic Verification
1. Compare each character's stats across all files
2. Identify discrepancies with ground truth
3. Document all corrections needed

### Phase 3: Create Authoritative Database
1. Establish single source of truth
2. Update all character statistics to match physical cards
3. Implement verification process

## Files to Investigate

### Primary Files
- `b5ccg/resources/cards/premiere.json` (446 characters)
- `b5ccg/resources/cards/deluxe.json` (Deluxe expansion)

### Reference Files (Conflicting Data)
- `docs/proposals/premiere-corrected-v1.json`
- `docs/proposals/card-pool-corrected-premiere-v1.json`

### Supporting Files
- `b5ccg/resources/decks/premiere-starter-decks.json`
- `.agent/tmp/` (various comparison files)

## Next Steps

1. **Complete file inventory** - Locate all character data files
2. **Ground truth verification** - Compare all stats against physical cards
3. **Correction implementation** - Update databases with verified information
4. **Process establishment** - Create protocol for future card data updates

## Critical Issues Identified

1. **Data Integrity Crisis**: Multiple conflicting sources with no clear authority
2. **Previous Corrections**: Based on incorrect reference materials
3. **Verification Gap**: No systematic validation against physical cards
4. **Documentation Failure**: No clear record of how reference files were created

## Recommendations

1. **Immediate Action**: Use human-scanned data as ground truth
2. **Database Cleanup**: Resolve all conflicting character statistics
3. **Process Implementation**: Create formal card data verification protocol
4. **Documentation**: Maintain clear records of data sources and verification methods

---

*This report marks the beginning of a comprehensive audit to ensure all character card data accurately reflects the physical cards. The human operator's physical card scanning serves as the authoritative source for all corrections.*