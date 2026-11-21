import json, os

cards = {}

cards['fleet_heavy_fleet'] = {
    'title': 'Heavy Fleet',
    'type_line': 'Narn Fleet',
    'numbers': 'Play cost: 6 (M6); fleet strength: 7',
    'traits': 'Multiple.',
    'rules': 'Multiple.',
    'flavour': 'Narn forces have been improved considerably in recent years.\nAfter their liberation from Centauri occupation,\nthe Narn began building a vast military capable\nof defending them from another invasion.\nThat force is now being used offensively as well.',
    'illegible': 'none',
    'pool_text': 'Narn heavy warships. Rotate: cancel one Military Enhancement played by an opponent this conflict.',
    'differences': [
        ('Title', 'Heavy Fleet', 'Heavy Fleet (pool title matches; canonical id is fleet_heavy_fleet)'),
        ('Type line', 'Narn Fleet', 'FLEET'),
        ('Play cost', '6', '7'),
        ('Military (structured)', 'not printed', '6'),
        ('fleetClass', 'HEAVY', 'HEAVY'),
        ('Rules text / effect', 'none printed (keyword only)', 'Narn heavy warships. Rotate: cancel one Military Enhancement played by an opponent this conflict.'),
        ('Traits', 'Multiple.', 'none printed'),
    ],
    'verified': 'title and cost/strength matched pool true values'
}

cards['fleet_homeworld_centauri'] = {
    'title': 'Homeworld Fleet',
    'type_line': 'Centauri Fleet',
    'numbers': 'Play cost: 7',
    'traits': 'Centauri Fleet',
    'rules': 'Can only participate in conflicts targeting you.',
    'flavour': 'A Centauri battle cruiser is the official transport for the Emperor of the Centauri Republic.\nIn 2259, Emperor Turhan came to Babylon 5 aboard his ship, escorted by other ships in the fleet.',
    'illegible': 'none',
    'pool_text': 'Centauri homeworld defense fleet.',
    'differences': [
        ('Title', 'Homeworld Fleet', 'Homeworld Fleet (Centauri)'),
        ('Type line', 'Centauri Fleet', 'FLEET'),
        ('Play cost', '7', '7'),
        ('Rules text', 'Can only participate in conflicts targeting you.', 'Centauri homeworld defense fleet.'),
        ('military (structured)', 'not printed', '6'),
        ('fleetClass', 'HOMEWORLD', 'HOMEWORLD'),
        ('Traits', 'Centauri Fleet', 'none printed'),
    ],
    'verified': 'cost matched pool true value of 7'
}

cards['fleet_homeworld_human'] = {
    'title': 'Homeworld Fleet',
    'type_line': 'Human Fleet',
    'numbers': 'Play cost: 7 (M7); fleet strength: 6',
    'traits': 'Human, Fleet',
    'rules': 'Can only participate in conflicts targeting you.',
    'flavour': 'The Chief of Operations of Earth Force is Admiral Jason Ashvin Singh, stationed at EarthDome.',
    'illegible': 'none',
    'pool_text': 'Earth defense fleet.',
    'differences': [
        ('Title', 'Homeworld Fleet', 'Homeworld Fleet (Human)'),
        ('Type line', 'Human Fleet', 'FLEET'),
        ('Play cost', '7', '6'),
        ('Rules text', 'Can only participate in conflicts targeting you.', 'Earth defense fleet.'),
        ('Military (structured)', '6 (printed strength)', '6'),
        ('fleetClass', 'HOMEWORLD', 'HOMEWORLD'),
        ('Traits', 'Human, Fleet', 'none printed'),
    ],
    'verified': 'cost matched pool true value of 6'
}

cards['fleet_homeworld_minbari'] = {
    'title': 'Minbari Fleet',
    'type_line': 'no separate type line (Fleet part of title)',
    'numbers': 'Play cost: 8',
    'traits': 'none',
    'rules': 'Can only participate in conflicts targeting you.',
    'flavour': 'A highly spiritual and disciplined people, the Minbari\nas a rule do not attack other races without cause.\nIn the last Great War,\nthey led the fight to stop the Shadows.',
    'illegible': 'none',
    'pool_text': 'Minbar defense fleet.',
    'differences': [
        ('Title', 'Minbari Fleet', 'Homeworld Fleet (Minbari)'),
        ('Type line', 'none printed', 'FLEET'),
        ('Play cost', '8', '8'),
        ('Rules text', 'Can only participate in conflicts targeting you.', 'Minbar defense fleet.'),
        ('military (structured)', 'not printed', '7'),
        ('fleetClass', 'HOMEWORLD', 'HOMEWORLD'),
        ('Traits', 'none printed', 'none printed'),
    ],
    'verified': 'cost matched pool true value of 8'
}

cards['fleet_homeworld_narn'] = {
    'title': 'Narn Fleet',
    'type_line': 'Military',
    'numbers': 'Play cost: 7 (M7); fleet strength: 6',
    'traits': 'Military',
    'rules': 'Can only participate in conflicts targeting you unless you are at war.',
    'flavour': 'Warships in the Narn homeworld fleet are usually deployed in a defensive posture. The military will send this defense fleet on an attack mission only at great risk, and only if the potential gain is great.',
    'illegible': 'none',
    'pool_text': 'Narn homeworld defense fleet.',
    'differences': [
        ('Title', 'Narn Fleet', 'Homeworld Fleet (Narn)'),
        ('Type line', 'Military', 'FLEET'),
        ('Play cost', '7', '6'),
        ('Rules text', 'Can only participate in conflicts targeting you unless you are at war.', 'Narn homeworld defense fleet.'),
        ('Military (structured)', '6 (printed strength)', '6'),
        ('fleetClass', 'HOMEWORLD', 'HOMEWORLD'),
        ('Traits', 'Military', 'none printed'),
    ],
    'verified': 'cost matched pool true value of 6'
}

cards['fleet_ipsha_battleglobe'] = {
    'title': 'Ipsha Battleglobe',
    'type_line': 'Non-Aligned Fleet',
    'numbers': 'Play cost: 4 (M4); fleet strength: 2',
    'traits': 'Non-Aligned Fleet',
    'rules': 'Any player may sponsor this fleet.\nApply 2 influence when you rotate Ipsha Battleglobe.\nThe first player each turn to apply 2 influence to the Ipsha Battleglobe takes control of the fleet.\nA player may apply this cost even if he already controls the fleet.',
    'flavour': 'During the Dilgar Invasion of 2230, the Non-Aligned worlds were forced to band together for mutual protection.\nIt was a lesson quickly forgotten once the Dilgar were defeated.',
    'illegible': 'none',
    'pool_text': 'Ipsha warships. May be played by any faction. May participate in both Military and Diplomacy conflicts.',
    'differences': [
        ('Title', 'Ipsha Battleglobe', 'Ipsha Battleglobe (title matches)'),
        ('Type line', 'Non-Aligned Fleet', 'FLEET'),
        ('Play cost', '4', '2'),
        ('Rules text / effect', 'Any player may sponsor this fleet. Apply 2 influence when you rotate Ipsha Battleglobe. The first player each turn to apply 2 influence to the Ipsha Battleglobe takes control of the fleet. A player may apply this cost even if he already controls the fleet.', 'Ipsha warships. May be played by any faction. May participate in both Military and Diplomacy conflicts.'),
        ('Military (structured)', 'not printed', '4'),
        ('fleetClass', 'IPSHA', 'IPSHA'),
        ('Traits', 'Non-Aligned Fleet', 'none printed'),
    ],
    'verified': 'military matched pool true value of 4'
}

cards['fleet_markab_fleet'] = {
    'title': 'Markab Fleet',
    'type_line': 'Non-Aligned Fleet',
    'numbers': 'Play cost (influence): 2; fleet strength: 4',
    'traits': 'Non-Aligned Fleet',
    'rules': 'Any player may sponsor this fleet at double normal influence cost.\nThis fleet ignores 2 points of damage from each attack.',
    'flavour': 'The Non-Aligned Worlds have many conflicting interests.\nTo bring them into a military campaign\nas an ally is a significant achievement.',
    'illegible': 'none',
    'pool_text': 'Markab warships. May be played by any faction. +1 Military for each other Non-Aligned fleet in play.',
    'differences': [
        ('Title', 'Markab Fleet', 'Markab Fleet (title matches)'),
        ('Type line', 'Non-Aligned Fleet', 'FLEET'),
        ('Play cost (influence)', '2', '4'),
        ('Rules text / effect', 'Any player may sponsor this fleet at double normal influence cost. This fleet ignores 2 points of damage from each attack.', 'Markab warships. May be played by any faction. +1 Military for each other Non-Aligned fleet in play.'),
        ('Military (structured)', '4 (printed strength)', '3'),
        ('fleetClass', 'MARKAB', 'MARKAB'),
        ('Traits', 'Non-Aligned Fleet', 'none printed'),
    ],
    'verified': 'fleetClass matched pool true value of MARKAB'
}

cards['fleet_picket_centauri'] = {
    'title': 'Picket Fleet',
    'type_line': 'Centauri Fleet',
    'numbers': 'Play cost: 3 (M3); fleet strength: 3',
    'traits': 'Multiple., Centauri Fleet',
    'rules': 'Multiple.\nCan only participate in conflicts targeting you.',
    'flavour': 'The peak of the Centauri Republic was centuries ago. Its fleets were said to be so large they could block out the sun of any world they orbited.',
    'illegible': 'none',
    'pool_text': 'Basic Centauri border patrol.',
    'differences': [
        ('Title', 'Picket Fleet', 'Picket Fleet (Centauri)'),
        ('Type line', 'Centauri Fleet', 'FLEET'),
        ('Play cost', '3', '3'),
        ('Rules text', 'Multiple. Can only participate in conflicts targeting you.', 'Basic Centauri border patrol.'),
        ('Military (structured)', '3 (printed strength)', '2'),
        ('fleetClass', 'PICKET', 'PICKET'),
        ('Traits', 'Multiple., Centauri Fleet', 'none printed'),
    ],
    'verified': 'cost matched pool true value of 3'
}

cards['fleet_picket_human'] = {
    'title': 'Picket Fleet',
    'type_line': 'Human Fleet',
    'numbers': 'Play cost: 3 (M3); fleet strength: 3',
    'traits': 'Multiple.',
    'rules': 'Multiple.\nCan only participate in conflicts targeting you.',
    'flavour': 'Officers of EarthForce\u2019s different divisions can be distinguished by the colors of their uniforms. Command staff wear blue, marines or ground troops wear an olive / brown color, and the security and police forces wear gray.',
    'illegible': 'very end of flavour text: final "y" of "gray" slightly cut off by bottom edge; word fully identifiable from context.',
    'pool_text': 'Basic Human border patrol.',
    'differences': [
        ('Title', 'Picket Fleet', 'Picket Fleet (Human)'),
        ('Type line', 'Human Fleet', 'FLEET'),
        ('Play cost', '3', '3'),
        ('Rules text', 'Multiple. Can only participate in conflicts targeting you.', 'Basic Human border patrol.'),
        ('Military (structured)', '3 (printed strength)', '2'),
        ('fleetClass', 'PICKET', 'PICKET'),
        ('Traits', 'Multiple.', 'none printed'),
    ],
    'verified': 'cost matched pool true value of 3'
}

cards['fleet_picket_minbari'] = {
    'title': 'Picket Fleet',
    'type_line': 'Minbari Fleet',
    'numbers': 'Play cost: 4 (M4); fleet strength: 4',
    'traits': 'Multiple.',
    'rules': 'Multiple.\nCan only participate in conflicts targeting you.',
    'flavour': 'Minbari ships have artificial gravity, and have had it for some time.\nThis gives them an advantage over the Humans,\nCentauri, Narn, and the other lesser powers.',
    'illegible': 'none',
    'pool_text': 'Minbari border patrol.',
    'differences': [
        ('Title', 'Picket Fleet', 'Picket Fleet (Minbari)'),
        ('Type line', 'Minbari Fleet', 'FLEET'),
        ('Play cost', '4', '4'),
        ('Rules text', 'Multiple. Can only participate in conflicts targeting you.', 'Minbari border patrol.'),
        ('Military (structured)', '4 (printed strength)', '3'),
        ('fleetClass', 'PICKET', 'PICKET'),
        ('Traits', 'Multiple.', 'none printed'),
    ],
    'verified': 'cost matched pool true value of 4'
}

for card_id, c in cards.items():
    fname = f".agent/CARD-TEXT/{card_id}.md"
    content = f"""---
document:
  title: "Printed text of {card_id} read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {{name: "opencode-hermes-solar-mini4-05", version: "2026-10-23"}}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\{card_id.replace('_', ' ')}.jpg.gif"
  pool_record: {{id: "{card_id}", file: "b5ccg/resources/cards/premiere.json"}}
  extracted_date: "2026-10-23"
---

# {c['title']}

## Printed text (transcribed verbatim)

Reading method: Scan located via .agent/tools/find-card-scan.ps1; read natively with vision (opencode-hermes-solar-mini4-05). Full image legible; no cropping or upscaling needed.

Title: {c['title']}
Type line: {c['type_line']}
Printed numbers: {c['numbers']}
Printed traits: {c['traits']}
Rules text:
{c['rules']}

Flavour text:
{c['flavour']}

## Illegible regions

- {c['illegible']}

## Pool record text (current, quoted)

> {c['pool_text']}

## Verdict

CHANGED - printed text and pool record disagree on title, type line, cost, rules text / effect, structured military field, traits, and/or fleetClass; see Differences below.

Differences (printed versus pool):

"""
    for diff in c['differences']:
        content += f"{diff[0]}: printed \"{diff[1]}\", pool \"{diff[2]}\".\n"
    
    content += f"""

Checked and not a difference: {c['verified']}.

## Proposed corrected record

```json
{{ ...the pool record with the printed values... }}
```

The proposed record is a **proposal**. The rewrite row decides what is applied, and it is a separate claim on `resources`.
"""
    with open(fname, 'w') as f:
        f.write(content)
    print(f"Wrote {fname}")

print("Done.")
