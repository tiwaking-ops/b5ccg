import json

with open('b5ccg/resources/cards/deluxe-text-claims.json', 'r', encoding='utf-8') as f:
    claims = json.load(f)

for claim in claims.get('claims', []):
    if claim['id'].startswith('de_conf_'):
        print(f"{claim['id']}: {claim['text'][:300]}")
        print("---")