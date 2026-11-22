
import json
repo = 'C:/temp/projects/b5ccg'
with open(repo + '/b5ccg/resources/cards/premiere.json', 'r', encoding='utf-8') as f:
    premiere = json.load(f)
with open(repo + '/authoritative-character-data.json', 'r', encoding='utf-8') as f:
    auth = json.load(f)
    auth_chars = {c['id']: c for c in auth['characters']}

aligned = []
for card in premiere['cards']:
    auth_char = auth_chars.get(card['id'])
    if auth_char and card.get('type') == 'CHARACTER':
        new_card = dict(card)
        for f in ['isAmbassador', 'cost', 'diplomacy']:
            if f in auth_char:
                new_card[f] = auth_char[f]
        aligned.append(new_card)
    else:
        aligned.append(card)

premiere['cards'] = aligned
with open(repo + '/b5ccg/resources/cards/premiere.json', 'w', encoding='utf-8') as f:
    json.dump(premiere, f, ensure_ascii=False, indent=2)
print('Updated premiere.json with authoritative character data')
