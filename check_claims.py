import json
import re

with open('b5ccg/resources/cards/deluxe-text-claims.json', 'r', encoding='utf-8') as f:
    claims = json.load(f)

for claim in claims.get('claims', []):
    if claim['id'].startswith('de_conf_'):
        text = claim.get('text', '').lower()
        # Look for winner influence gain patterns
        if 'winner' in text and 'influence' in text and 'gain' in text:
            print(f"{claim['id']}: {claim['text'][:200]}")
        # Also check for 'gain' + 'influence' near winner
        if re.search(r'winner.*gain.*influence|gain.*influence.*winner', text):
            print(f"  MATCH: {claim['id']}: {claim['text'][:200]}")