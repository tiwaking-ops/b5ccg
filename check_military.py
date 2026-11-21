import json

with open(r'C:\temp\projects\b5ccg\b5ccg\resources\cards\premiere.json', 'r') as f:
    premiere = json.load(f)

with open(r'C:\temp\projects\b5ccg\b5ccg\resources\cards\deluxe.json', 'r') as f:
    deluxe = json.load(f)

military_conflicts = []

for card in premiere:
    if card.get('conflictType') == 'MILITARY':
        has_participation = 'participation' in card
        military_conflicts.append({
            'set': 'PREMIERE',
            'id': card.get('id'),
            'title': card.get('title'),
            'has_participation': has_participation,
        })

for card in deluxe:
    if card.get('conflictType') == 'MILITARY':
        has_participation = 'participation' in card
        military_conflicts.append({
            'set': 'DELUXE',
            'id': card.get('id'),
            'title': card.get('title'),
            'has_participation': has_participation,
        })

military_conflicts.sort(key=lambda x: (x['set'], x['id']))

for mc in military_conflicts:
    status = 'OK' if mc['has_participation'] else 'MISSING'
    print(f"{mc['set']:8} | {mc['id']:35} | {status:7} | {mc['title']}")