import json

with open(r'C:\temp\projects\b5ccg\b5ccg\resources\cards\premiere.json', 'r') as f:
    premiere = json.load(f)

with open(r'C:\temp\projects\b5ccg\b5ccg\resources\cards\deluxe.json', 'r') as f:
    deluxe = json.load(f)

all_conflicts = []

for card in premiere:
    if card.get('type') == 'CONFLICT':
        has_participation = 'participation' in card
        all_conflicts.append({
            'set': 'PREMIERE',
            'id': card.get('id'),
            'title': card.get('title'),
            'subtype': card.get('subtype'),
            'conflictType': card.get('conflictType'),
            'has_participation': has_participation,
            'text': card.get('text', '')[:120]
        })

for card in deluxe:
    if card.get('type') == 'CONFLICT':
        has_participation = 'participation' in card
        all_conflicts.append({
            'set': 'DELUXE',
            'id': card.get('id'),
            'title': card.get('title'),
            'subtype': card.get('subtype'),
            'conflictType': card.get('conflictType'),
            'has_participation': has_participation,
            'text': card.get('text', '')[:120]
        })

all_conflicts.sort(key=lambda x: (x['set'], x['conflictType'], x['id']))

# Print grouped by conflictType
current_type = None
for mc in all_conflicts:
    if mc['conflictType'] != current_type:
        current_type = mc['conflictType']
        print(f"\n=== {current_type} ===")
    status = 'OK' if mc['has_participation'] else 'MISSING'
    print(f"{mc['set']:8} | {mc['id']:35} | {status:7} | {mc['subtype']:20} | {mc['title']}")

# Summary
total = len(all_conflicts)
with_part = sum(1 for c in all_conflicts if c['has_participation'])
without_part = total - with_part
print(f"\n=== SUMMARY ===")
print(f"Total CONFLICT cards: {total}")
print(f"With participation:   {with_part}")
print(f"Missing participation: {without_part}")