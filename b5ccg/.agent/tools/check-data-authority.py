#!/usr/bin/env python3
"""
Data-Authority Gate check.
Validates that deployed files match their authoritative sources per AUTHORITY_INDEX.md.
"""

import json
import sys
from pathlib import Path

BASE = Path(r"C:\temp\projects\b5ccg")

def load_json(path):
    with open(path, 'r', encoding='utf-8') as f:
        return json.load(f)

def main():
    # Load authority index (markdown, not JSON - skip parsing)
    auth_index = None
    
    # Load authoritative character data
    auth_chars = load_json(BASE / 'authoritative-character-data.json')
    auth_map = {c['id']: c for c in auth_chars.get('characters', [])}
    
    # Load deployed premiere.json
    deployed = load_json(BASE / 'b5ccg' / 'resources' / 'cards' / 'premiere.json')
    deployed_chars = {c['id']: c for c in deployed.get('cards', []) if c.get('type') == 'CHARACTER'}
    
    # Check each authoritative character
    errors = 0
    for cid, auth_char in auth_map.items():
        if cid not in deployed_chars:
            print(f"ERROR: {cid} missing from deployed")
            errors += 1
            continue
        
        dep_char = deployed_chars[cid]
        
        # Compare stats (diplomacy, intrigue, psi, leadership, cost)
        for stat in ['diplomacy', 'intrigue', 'psi', 'leadership', 'cost']:
            auth_val = auth_char.get(stat)
            dep_val = dep_char.get(stat)
            if auth_val is not None and dep_val != auth_val:
                print(f"ERROR: {cid}.{stat}: authoritative={auth_val}, deployed={dep_val}")
                errors += 1
        
        # Check source_of_truth field
        if dep_char.get('source_of_truth') != 'authoritative-character-data.json':
            print(f"ERROR: {cid}: missing or incorrect source_of_truth")
            errors += 1
    
    if errors == 0:
        print("OK: Character Stats (PREMIERE) - all authoritative characters match deployed")
        return 0
    else:
        print(f"FAILED: {errors} mismatches")
        return 1

if __name__ == '__main__':
    sys.exit(main())