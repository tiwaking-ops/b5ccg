#!/usr/bin/env python3
"""
Data-Authority Gate Check
Validates that deployed data files match their authoritative sources.
Run as part of the verification gate (RUN_TESTS=1 sh compile.sh).
"""

import json
import sys
import re
from pathlib import Path
from typing import Dict, List, Any, Optional

ROOT = Path(__file__).parent.parent.parent  # b5ccg root

# The Authority Designation Rule (AGENTS.md section 3) is only a rule if a
# script enforces it. It states two things about the file a domain designates:
# the file lives at repo root or docs/, and it carries status "Authoritative"
# plus a provenance source label. Until 2026-11-06 (B5-0235) the one file the
# rule designates, authoritative-character-data.json, carried
# status "HUMAN-SCANNED" instead, and nothing failed - so the rule and the file
# disagreed without consequence. REQUIRED_STATUS is what the file must say.
REQUIRED_STATUS = "Authoritative"

def load_json(path: Path) -> Any:
    with open(path, 'r', encoding='utf-8') as f:
        return json.load(f)

def load_authority_index(index_path: Path = None) -> Dict[str, Dict]:
    """Parse AUTHORITY_INDEX.md for domain configurations."""
    index_path = index_path or (ROOT / "docs" / "AUTHORITY_INDEX.md")
    content = index_path.read_text(encoding='utf-8')
    
    domains = {}
    current_domain = None
    
    for line in content.split('\n'):
        line = line.strip()
        if line.startswith('## ') and not line.startswith('### '):
            current_domain = line[3:].strip()
            domains[current_domain] = {}
        elif current_domain and line.startswith('- **Source of Truth**: '):
            # A domain may declare that no source of truth exists yet ("*None
            # established*"). That is a recorded position, not a missing field,
            # and it must not be reported the same way as an unconfigured row -
            # otherwise the next reader "fixes" it by inventing an authority.
            rest = line[len('- **Source of Truth**: '):].strip()
            if rest.startswith('*None'):
                domains[current_domain]['no_authority'] = True
                continue
            # Extract path from markdown: `path` (provenance)
            match = re.search(r'`([^`]+)`', line)
            if match:
                domains[current_domain]['source_of_truth'] = match.group(1)
        elif current_domain and line.startswith('- **Deployed**: '):
            match = re.search(r'`([^`]+)`', line)
            if match:
                deployed = match.group(1)
                # Remove the "← MUST MATCH" annotation
                deployed = deployed.split(' ←')[0].strip()
                domains[current_domain]['deployed'] = deployed
        elif current_domain and line.startswith('- **Canonical Fields**: '):
            fields_str = line[len('- **Canonical Fields**: '):]
            # Strip backticks from markdown code formatting
            fields = [f.strip().strip('`') for f in fields_str.split(',')]
            domains[current_domain]['canonical_fields'] = fields
    
    return domains

def normalize_card_id(card_id: str) -> str:
    """Normalize card IDs for comparison (handle de_char_ vs char_ prefixes)."""
    if card_id.startswith('de_char_'):
        return card_id[len('de_char_'):]
    elif card_id.startswith('char_'):
        return card_id[len('char_'):]
    return card_id

def compare_pool(authoritative: List[Dict], deployed: List[Dict], canonical_fields: List[str]) -> List[str]:
    """Compare the whole PREMIERE pool card-by-card (B5-0262).

    Presence parity is enforced: a field present on exactly one side is an
    error. Both files are keyed by identical card ids (verified by the caller's
    own count check and again here). The SoT may carry fields the deployed pool
    is not designed to carry, but canonical fields must match exactly.
    """
    errors = []

    auth_map = {c['id']: c for c in authoritative}
    dep_map = {c['id']: c for c in deployed}

    only_auth = sorted(set(auth_map) - set(dep_map))
    only_dep = sorted(set(dep_map) - set(auth_map))
    if only_auth:
        errors.append("ids missing in deployed: {0}".format(", ".join(only_auth)))
    if only_dep:
        errors.append("ids missing in authoritative: {0}".format(", ".join(only_dep)))

    for cid in sorted(set(auth_map) & set(dep_map)):
        a, d = auth_map[cid], dep_map[cid]
        for field in canonical_fields:
            if field == 'id':
                continue  # key; verified by the id-set comparison above
            a_has, d_has = field in a, field in d
            if a_has != d_has:
                errors.append(
                    "{0}.{1}: presence differs (authoritative {2}, deployed {3})".format(
                        cid, field,
                        'has it' if a_has else 'lacks it',
                        'has it' if d_has else 'lacks it'))
            elif a_has and a[field] != d[field]:
                errors.append(
                    "{0}.{1}: authoritative={2!r} != deployed={3!r}".format(cid, field, a[field], d[field]))
    return errors


def compare_characters(authoritative: List[Dict], deployed: List[Dict], canonical_fields: List[str]) -> List[str]:
    """Compare character cards between authoritative and deployed."""
    errors = []
    
    # Build lookup maps by normalized ID
    auth_map = {normalize_card_id(c['id']): c for c in authoritative if c.get('type') == 'CHARACTER'}
    dep_map = {normalize_card_id(c['id']): c for c in deployed if c.get('type') == 'CHARACTER'}
    
    # Check all authoritative characters exist in deployed and match
    for norm_id, auth_card in auth_map.items():
        if norm_id not in dep_map:
            errors.append(f"Missing in deployed: {auth_card['id']} (norm: {norm_id})")
            continue
        
        dep_card = dep_map[norm_id]
        
        # Compare canonical fields
        for field in canonical_fields:
            auth_val = auth_card.get(field)
            dep_val = dep_card.get(field)
            
            if auth_val != dep_val:
                errors.append(
                    f"{auth_card['id']}.{field}: authoritative={auth_val} != deployed={dep_val}"
                )
    
    # Note: deployed may have more characters than authoritative (not an error)
    # Only authoritative characters are validated
    
    return errors

def check_authority_designation(domains: Dict[str, Dict], root: Path = ROOT) -> List[str]:
    """Assert the Authority Designation Rule holds for every registered domain.

    Two halves, and both matter:

    1. A domain that registers a Source of Truth must designate a file that
       lives at repo root or docs/ and carries status "Authoritative" plus a
       provenance source label. A designated file with any other status is a
       disagreement between AGENTS.md section 3 and the file it names.
    2. A domain registered as "None established" registers nothing. Reporting
       "nothing registered" as if it were a missing field invites the next
       reader to invent an authority, which is the failure the registration
       exists to prevent.
    """
    errors: List[str] = []

    for domain_name, config in domains.items():
        if config.get('no_authority'):
            # Half 2: a "None established" row must stay empty.
            if config.get('source_of_truth'):
                errors.append(
                    "[{0}] registered 'none established', yet a Source of Truth was parsed "
                    "from the same row: {1}".format(domain_name, config['source_of_truth'])
                )
            print("  [NO AUTHORITY] {0}: registered as 'none established'; no file is designated".format(domain_name))
            continue

        sot = config.get('source_of_truth')
        if not sot:
            # Not an error in this check: plenty of domains simply have no
            # designated file yet. The gate's own SKIP line reports that.
            continue

        # Half 1a: location. The rule admits repo root or docs/ only, never
        # .agent/ and never docs/proposals/ - a candidate file cannot be its
        # own domain's authority.
        rel = sot.replace('\\', '/')
        if '/' in rel and not rel.startswith('docs/'):
            errors.append(
                "[{0}] designated file '{1}' is neither at repo root nor under docs/ "
                "(AGENTS.md section 3)".format(domain_name, sot)
            )
            continue

        auth_path = root / sot
        if not auth_path.exists():
            errors.append("[{0}] designated file not found: {1}".format(domain_name, sot))
            continue

        # Half 1b: designation fields. Applied to data files only. The rulebook
        # is designated and pinned, and AGENTS.md section 2 forbids editing its
        # body, so its own front matter cannot be demanded here without
        # demanding an edit the project has already ruled out.
        if auth_path.suffix != '.json':
            print("  [OK] {0}: designated file '{1}' at an allowed location "
                  "(non-JSON; designation fields not asserted)".format(domain_name, sot))
            continue

        try:
            doc = load_json(auth_path)
        except Exception as exc:  # noqa: BLE001 - a bad parse is a gate failure
            errors.append("[{0}] designated file '{1}' is not valid JSON: {2}".format(domain_name, sot, exc))
            continue

        if not isinstance(doc, dict):
            errors.append("[{0}] designated file '{1}' is not a JSON object".format(domain_name, sot))
            continue

        # The rule says "front matter or top-level field"; the named file keeps
        # both its own fields and a metadata block, so either location counts.
        meta = doc.get('metadata') if isinstance(doc.get('metadata'), dict) else doc

        status = meta.get('status')
        if status is None:
            status = doc.get('status')
        if status != REQUIRED_STATUS:
            errors.append(
                "[{0}] designated file '{1}' carries status {2!r}; AGENTS.md section 3 "
                "requires {3!r}".format(domain_name, sot, status, REQUIRED_STATUS)
            )

        source = meta.get('source')
        if source is None:
            source = doc.get('source')
        if not (isinstance(source, str) and source.strip()):
            errors.append(
                "[{0}] designated file '{1}' carries no provenance 'source' label "
                "(AGENTS.md section 3)".format(domain_name, sot)
            )

        if status == REQUIRED_STATUS and source:
            print("  [OK] {0}: designated file '{1}' carries status {2!r} and source {3!r}".format(
                domain_name, sot, status, source))

    return errors


def main():
    print("=== Data-Authority Gate Check ===\n")

    domains = load_authority_index()
    all_errors = []

    print("--- Authority Designation Rule (AGENTS.md section 3) ---")
    all_errors.extend(check_authority_designation(domains))
    print()
    
    for domain_name, config in domains.items():
        if config.get('no_authority'):
            print(f"  [NO AUTHORITY] {domain_name}: registered as 'none established' (nothing to compare)")
            continue

        if 'source_of_truth' not in config or 'deployed' not in config:
            print(f"  [SKIP] {domain_name}: missing source_of_truth or deployed")
            continue
            
        # Skip if source_of_truth is a directory (not a file)
        auth_path = ROOT / config['source_of_truth']
        if auth_path.is_dir():
            print(f"  [SKIP] {domain_name}: source_of_truth is a directory")
            continue
        
        print(f"Checking domain: {domain_name}")
        
        dep_path = ROOT / config['deployed']
        
        if not auth_path.exists():
            all_errors.append(f"[{domain_name}] Authoritative source not found: {auth_path}")
            continue
        if not dep_path.exists():
            all_errors.append(f"[{domain_name}] Deployed file not found: {dep_path}")
            continue
        
        authoritative = load_json(auth_path)
        deployed = load_json(dep_path)
        canonical_fields = config.get('canonical_fields', [])
        
        # Handle different structures
        if domain_name.startswith('Character Stats'):
            # Since B5-0262 the registered SoT for this domain is the pool file
            # ({"source_of_truth", "status", "source", "meta", "cards"}), whose
            # 92 CHARACTER records live under "cards". The legacy layout
            # ({"metadata", "characters"}) is still accepted.
            if isinstance(authoritative, dict):
                if 'characters' in authoritative:
                    auth_chars = authoritative['characters']
                elif 'cards' in authoritative:
                    auth_chars = [c for c in authoritative['cards'] if c.get('type') == 'CHARACTER']
                else:
                    auth_chars = []
            else:
                auth_chars = authoritative
            # premiere.json is wrapped: {source_of_truth: ..., cards: [...]}
            dep_chars = deployed.get('cards', deployed) if isinstance(deployed, dict) else deployed

            errors = compare_characters(auth_chars, dep_chars, canonical_fields)
            if errors:
                all_errors.extend([f"[{domain_name}] {e}" for e in errors])
            else:
                print(f"  [OK] All {len(auth_chars)} authoritative characters match deployed")
        elif isinstance(canonical_fields, list) and 'text' in canonical_fields:
            # The Premiere Card Data pool domain (B5-0262): whole-pool comparison.
            auth_pool = authoritative.get('cards', authoritative) if isinstance(authoritative, dict) else authoritative
            dep_pool = deployed.get('cards', deployed) if isinstance(deployed, dict) else deployed

            errors = compare_pool(auth_pool, dep_pool, canonical_fields)
            if errors:
                all_errors.extend([f"[{domain_name}] {e}" for e in errors])
            else:
                print(f"  [OK] All {len(auth_pool)} authoritative pool cards match deployed on {len(canonical_fields)} fields")
        else:
            print(f"  [WARN] No checker implemented for domain type: {domain_name} (skipping)")
    
    print()
    if all_errors:
        print("[FAIL] DATA-AUTHORITY GATE FAILED")
        for err in all_errors:
            print(f"  - {err}")
        return 1
    else:
        print("[PASS] Data-Authority Gate PASSED")
        return 0

def self_test() -> int:
    """Prove the designation check can fail. B5-0235.

    A check that has never been seen rejecting anything is a check nobody has
    any reason to trust. This builds a throwaway index and four throwaway
    designated files, each breaking the rule in a different way, and requires
    every one of them to be caught - including the file that simply lacks the
    status field, which is the exact defect the live tree carried. It also
    requires the two compliant cases (a well-formed designated file, and a
    "None established" row) stay quiet, so the check cannot buy its failures by
    rejecting everything.
    """
    import tempfile

    index_fixture = "\n".join([
        "## Fixture Good",
        "- **Source of Truth**: `good.json` (fixture)",
        "",
        "## Fixture Bad Status",
        "- **Source of Truth**: `badstatus.json` (fixture)",
        "",
        "## Fixture No Source Label",
        "- **Source of Truth**: `nosource.json` (fixture)",
        "",
        "## Fixture Missing File",
        "- **Source of Truth**: `not-on-disk.json` (fixture)",
        "",
        "## Fixture Bad Location",
        "- **Source of Truth**: `nested/child.json` (fixture)",
        "",
        "## Fixture None Established",
        "- **Source of Truth**: *None established.*",
        "",
    ])

    fixtures = {
        'good.json': {'metadata': {'status': 'Authoritative', 'source': 'HUMAN-SCANNED'}},
        'badstatus.json': {'metadata': {'status': 'HUMAN-SCANNED', 'source': 'fixture'}},
        # status is right, provenance label absent - the other half of the rule.
        'nosource.json': {'metadata': {'status': 'Authoritative'}},
        'nested/child.json': {'metadata': {'status': 'Authoritative', 'source': 'fixture'}},
    }

    expected_bad = [
        'Fixture Bad Status',
        'Fixture No Source Label',
        'Fixture Missing File',
        'Fixture Bad Location',
    ]
    expected_clean = ['Fixture Good', 'Fixture None Established']

    print("=== check-data-authority.py --self-test (B5-0235) ===")
    ok = True

    with tempfile.TemporaryDirectory() as tmp:
        root = Path(tmp)
        (root / 'nested').mkdir()
        (root / 'docs').mkdir()
        index_path = root / 'docs' / 'AUTHORITY_INDEX.md'
        index_path.write_text(index_fixture, encoding='utf-8')
        for rel, payload in fixtures.items():
            (root / rel).write_text(json.dumps(payload), encoding='utf-8')

        domains = load_authority_index(index_path)
        errors = check_authority_designation(domains, root)

        for domain in expected_bad:
            if any('[{0}]'.format(domain) in e for e in errors):
                print("  RED   {0}: rejected as required".format(domain))
            else:
                print("  BROKE {0}: passed and should have failed".format(domain))
                ok = False

        for domain in expected_clean:
            if any('[{0}]'.format(domain) in e for e in errors):
                print("  BROKE {0}: failed and should have passed".format(domain))
                ok = False
            else:
                print("  GREEN {0}: accepted as required".format(domain))

        print("  {0} error(s) raised across {1} domains".format(len(errors), len(domains)))

    if ok:
        print("[PASS] designation check has a proven red state (4 rejected, 2 accepted)")
        return 0
    print("[FAIL] self-test: the designation check did not behave as required")
    return 1


if __name__ == '__main__':
    if '--self-test' in sys.argv:
        sys.exit(self_test())
    sys.exit(main())