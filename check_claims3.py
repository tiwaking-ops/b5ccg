import json

with open('b5ccg/resources/cards/deluxe-text-claims.json', 'r', encoding='utf-8') as f:
    claims = json.load(f)

print('Annotations len:', len(claims.get('annotations', [])))
for a in claims.get('annotations', []):
    if a.get('id', '').startswith('de_conf_'):
        print("{}: {}".format(a['id'], a.get('text', '')[:300]))
        print('---')