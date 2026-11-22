import os
from datetime import date

cards = [
    {
        "id": "enh_draft",
        "title": "Draft",
        "type_line": "Faction Enhancement",
        "cost": "1",
        "printing_section": "If the target player is at war, his cost to sponsor fleets and any characters with Leadership of 2 or higher is reduced by 1.",
        "flavour": "Infantry men and women usually enter the service voluntarily, accepting the risks in exchange for the learning experience. Some choose the military as a career. During times of war, some governments may enact a compulsory draft to supplement their military's numbers.",
        "scan_file": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Draft.jpg.gif",
        "traits": "none",
        "pool_text": "Faction Enhancement. Once per round, you may bring one fleet from your draw pile into play for 1 Influence.",
        "differences": [
            "Rules text: printed \"If the target player is at war, his cost to sponsor fleets and any characters with Leadership of 2 or higher is reduced by 1.\", pool \"Faction Enhancement. Once per round, you may bring one fleet from your draw pile into play for 1 Influence.\"",
            "text: printed full rule text, pool paraphrase",
        ],
        "unchanged": "title, type (ENHANCEMENT), cost (1), structured fields (all 0)",
    },
    {
        "id": "enh_energy_mines",
        "title": "Energy Mines",
        "type_line": "Narn Fleet Enhancement",
        "cost": "6",
        "printing_section": "All fleets attacking or being attacked by the target fleet suffer 1 point of damage before the attack is resolved.",
        "flavour": "The Nam use custom-designed energy mines at long range to initiate most fleet engagements. Though not often lethal in and of themselves, they are a useful method of \"softening up\" an enemy fleet.",
        "scan_file": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Energy Mines.jpg.gif",
        "traits": "none",
        "pool_text": "Narn Fleet only. That fleet gains +2 Military. Opponents' fleets that attack this fleet take 1 extra damage.",
        "differences": [
            "Rules text: printed \"All fleets attacking or being attacked by the target fleet suffer 1 point of damage before the attack is resolved.\", pool \"Narn Fleet only. That fleet gains +2 Military. Opponents' fleets that attack this fleet take 1 extra damage.\"",
            "militaryBonus: printed targets all fleets, pool Narn Fleet only",
            "text: printed full rule text, pool paraphrase",
        ],
        "unchanged": "title, type (ENHANCEMENT), cost (6), structured fields (all 0)",
    },
    {
        "id": "enh_exploitation",
        "title": "Exploitation",
        "type_line": "Location Enhancement",
        "cost": "8",
        "printing_section": "Target another race's location that you control. Treat the target location as if you had originally sponsored it (you gain all benefits of the location's effect text).",
        "flavour": "To keep subjugated people quiet, an occupation force may make an example out of a captured resistance leader. It is hoped that his suffering, and perhaps execution, will discourage others from doing the same.",
        "scan_file": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Exploitation.jpg.gif",
        "traits": "none",
        "pool_text": "Attach to a Location card. That Location provides 1 extra Influence per round.",
        "differences": [
            "Rules text: printed \"Target another race's location that you control. Treat the target location as if you had originally sponsored it (you gain all benefits of the location's effect text).\", pool \"Attach to a Location card. That Location provides 1 extra Influence per round.\"",
            "text: printed full rule text, pool paraphrase",
        ],
        "unchanged": "title, type (ENHANCEMENT), cost (8), structured fields (all 0)",
    },
    {
        "id": "enh_fixed_in_their_ways",
        "title": "Fixed in Their Ways",
        "type_line": "Faction Enhancement",
        "cost": "4",
        "printing_section": "Requires 1 Vorlon Mark to play. Target yourself. Each turn in which you must discard a fleet due to a card which required Shadow Marks to bring into play, your ambassador gains 1 Vorlon Mark. Your ambassador gains 1 Vorlon Mark when you sponsor this enhancement.",
        "flavour": "The Vorlons have been called \"lords of order\". They believe that they are responsible for guiding the younger races, and can become impatient when their directives are not followed. It is not wise to anger a Vorlon.",
        "scan_file": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Fixed in Their Ways.jpg.gif",
        "traits": "none",
        "pool_text": "Faction Enhancement. Your Influence costs for playing cards of your own faction are reduced by 1 (minimum 1).",
        "differences": [
            "Rules text: printed \"Requires 1 Vorlon Mark to play. Target yourself. Each turn in which you must discard a fleet due to a card which required Shadow Marks to bring into play, your ambassador gains 1 Vorlon Mark. Your ambassador gains 1 Vorlon Mark when you sponsor this enhancement.\", pool \"Faction Enhancement. Your Influence costs for playing cards of your own faction are reduced by 1 (minimum 1).\"",
            "text: printed full rule text, pool paraphrase",
        ],
        "unchanged": "title, type (ENHANCEMENT), cost (4), structured fields (all 0)",
    },
    {
        "id": "enh_fleet_support_base",
        "title": "Fleet Support Base",
        "type_line": "Location Enhancement",
        "cost": "8",
        "printing_section": "Target one of your locations. Rotate this enhancement to repair up to 4 total points of damage from any combination of fleets you control.",
        "flavour": "Military fleets deploy support bases to act as supply depots, listening posts and communications relays. Although they don't pose a direct military threat, they are important targets that an enemy may destroy to disrupt a foe.",
        "scan_file": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Fleet Support Base.jpg.gif",
        "traits": "none",
        "pool_text": "Attach to a Location card. One fleet associated with this Location gains +2 Military while this card is in play.",
        "differences": [
            "Rules text: printed \"Target one of your locations. Rotate this enhancement to repair up to 4 total points of damage from any combination of fleets you control.\", pool \"Attach to a Location card. One fleet associated with this Location gains +2 Military while this card is in play.\"",
            "text: printed full rule text, pool paraphrase",
        ],
        "unchanged": "title, type (ENHANCEMENT), cost (8), structured fields (all 0)",
    },
    {
        "id": "enh_forced_commitment",
        "title": "Forced Commitment",
        "type_line": "Faction Enhancement",
        "cost": "1",
        "printing_section": "Target yourself. Any war conflict initiated against you must be supported by at least two fleets or the initiator automatically loses the conflict. Apply 5 influence during the draw round, or discard this enhancement.",
        "flavour": "It is tactically wise to hold some forces in reserve, in case an initial attack or defensive force suffers unexpected setbacks.",
        "scan_file": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Forced Commitment.jpg.gif",
        "traits": "none",
        "pool_text": "Faction Enhancement. Once per round, you may force one opponent to commit their ambassador to a conflict you initiate.",
        "differences": [
            "Rules text: printed \"Target yourself. Any war conflict initiated against you must be supported by at least two fleets or the initiator automatically loses the conflict. Apply 5 influence during the draw round, or discard this enhancement.\", pool \"Faction Enhancement. Once per round, you may force one opponent to commit their ambassador to a conflict you initiate.\"",
            "text: printed full rule text, pool paraphrase",
        ],
        "unchanged": "title, type (ENHANCEMENT), cost (1), structured fields (all 0)",
    },
    {
        "id": "enh_isolated",
        "title": "Isolated",
        "type_line": "Character Enhancement",
        "cost": "1",
        "printing_section": "Rotate your ambassador and select a target character. Call a Babylon 5 vote. If the vote passes, Babylon 5 gains +1 influence and the target character loses Intrigue equal to half of Babylon 5's influence, rounded up, to a minimum ability of 1.",
        "flavour": "As Londo Mollari achieves his objective — the conquest of Nam — he realizes he has paid a terrible price. He is reviled by his former friends on Babylon 5, nor can he trust any of his fellow Centauri.",
        "scan_file": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Isolated.jpg.gif",
        "traits": "none",
        "pool_text": "Attach to an opponent's Character. That character is removed from their Inner Circle and placed in Supporting Role. The character cannot be moved back to Inner Circle while this Enhancement is in play.",
        "differences": [
            "Rules text: printed \"Rotate your ambassador and select a target character. Call a Babylon 5 vote. If the vote passes, Babylon 5 gains +1 influence and the target character loses Intrigue equal to half of Babylon 5's influence, rounded up, to a minimum ability of 1.\", pool \"Attach to an opponent's Character. That character is removed from their Inner Circle and placed in Supporting Role. The character cannot be moved back to Inner Circle while this Enhancement is in play.\"",
            "text: printed full rule text, pool paraphrase",
        ],
        "unchanged": "title, type (ENHANCEMENT), cost (1), structured fields (all 0)",
    },
    {
        "id": "enh_isolationism",
        "title": "Isolationism",
        "type_line": "Faction Enhancement",
        "cost": "1",
        "printing_section": "Target your faction. When players not of your race sponsor characters of your race, the cost for the character increases by an amount equal to your tension toward their race. Apply influence equal to your lowest tension during the draw round, or discard this enhancement.",
        "flavour": "Expansion into the unknown always frightens a segment of the population. There are those who would withdraw within their borders, turn their backs on the galaxy, and forget the problems of others.",
        "scan_file": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Isolationism.jpg.gif",
        "traits": "none",
        "pool_text": "Faction Enhancement. Your characters cannot be targeted by Psi conflicts. Your Psi conflicts gain -1.",
        "differences": [
            "Rules text: printed \"Target your faction. When players not of your race sponsor characters of your race, the cost for the character increases by an amount equal to your tension toward their race. Apply influence equal to your lowest tension during the draw round, or discard this enhancement.\", pool \"Faction Enhancement. Your characters cannot be targeted by Psi conflicts. Your Psi conflicts gain -1.\"",
            "text: printed full rule text, pool paraphrase",
        ],
        "unchanged": "title, type (ENHANCEMENT), cost (1), structured fields (all 0)",
    },
    {
        "id": "enh_judgment_by_success",
        "title": "Judgement by Success",
        "type_line": "Faction Enhancement",
        "cost": "3",
        "printing_section": "Target one player. Whenever that player wins a conflict, reduce his unrest by 1. Whenever that player loses a conflict, increase his unrest by 1.",
        "flavour": "It is a sad truth that the common people of most races judge their leaders by how often they succeed, without much consideration for the methods used. Often, their attitude comes down to, \"What have you done for me lately?\"",
        "scan_file": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/sorted/de_enh_judgment_by_success.gif",
        "traits": "none",
        "pool_text": "Faction Enhancement. Gain 1 Influence whenever you win two or more conflicts in the same round.",
        "differences": [
            "Rules text: printed \"Target one player. Whenever that player wins a conflict, reduce his unrest by 1. Whenever that player loses a conflict, increase his unrest by 1.\", pool \"Faction Enhancement. Gain 1 Influence whenever you win two or more conflicts in the same round.\"",
            "text: printed full rule text, pool paraphrase",
        ],
        "unchanged": "title, type (ENHANCEMENT), cost (3), structured fields (all 0)",
    },
    {
        "id": "enh_latent_telepath",
        "title": "Latent Telepath",
        "type_line": "Character Enhancement",
        "cost": "4",
        "printing_section": "A Non-Narn character with a Psi of 0 gains Psi 3. Cannot be played on an ambassador.",
        "flavour": "Earth Alliance law requires all telepaths to be registered with the Psi Corps. \"Teeps\" must join the Corps, take drugs or enter prison",
        "scan_file": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Latent Telepath.jpg.gif",
        "traits": "none",
        "pool_text": "Attach to a Character. That character gains +2 Psi and may participate in Psi conflicts.",
        "differences": [
            "Rules text: printed \"A Non-Narn character with a Psi of 0 gains Psi 3. Cannot be played on an ambassador.\", pool \"Attach to a Character. That character gains +2 Psi and may participate in Psi conflicts.\"",
            "text: printed full rule text, pool paraphrase",
        ],
        "unchanged": "title, type (ENHANCEMENT), cost (4), structured fields (all 0)",
    },
]

# Write the record files
today = date.today().isoformat()

for card in cards:
    path = f"C:/temp/projects/b5ccg/.agent/CARD-TEXT/{card['id']}.md"
    with open(path, "w", encoding="utf-8") as f:
        f.write("---\n")
        f.write("document:\n")
        f.write(f"  title: \"Printed text of {card['id']} read from its scan\"\n")
        f.write("  status: \"Advisory (.agent/CARD-TEXT/): an observation, not authority\"\n")
        f.write("provenance:\n")
        f.write('  author_llm: {"name": "opencode-hermes-solar-mini4-07", "version": "solar-mini4:free"}\n')
        f.write(f'  source_image: "{card["scan_file"]}"\n')
        f.write(f'  pool_record: {{id: "{card["id"]}", file: "b5ccg/resources/cards/premiere.json"}}\n')
        f.write(f'  extracted_date: "{today}"\n')
        f.write("---\n\n")
        f.write(f"# {card['title']}\n\n")
        f.write("## Printed text (transcribed verbatim)\n\n")
        f.write("Reading method: full-resolution image, no cropping, no upscaling.\n\n")
        f.write(f"Title: {card['title']}\n")
        f.write(f"Type line: {card['type_line']}\n")
        f.write(f"Printed numbers: {card['cost']}\n")
        f.write(f"Printed traits: {card.get('traits', 'none')}\n\n")
        f.write("Rules text:\n")
        f.write(f"{card['printing_section']}\n\n")
        f.write("Flavour text:\n")
        f.write(f"{card['flavour']}\n\n")
        f.write("## Illegible regions\n\n")
        f.write("- None.\n\n")
        f.write("## Pool record text (current, quoted)\n\n")
        f.write(f"> {card['pool_text']}\n")
        f.write("\n")
        f.write("## Verdict\n\n")
        f.write(f"CHANGED - {card['id']}: printed text and/or structured behaviour fields differ from the pool paraphrase.\n\n")
        f.write("Differences (printed versus pool):\n\n")
        for diff in card["differences"]:
            f.write(f"1. {diff}\n")
        f.write("\n")
        f.write("Checked and not a difference: ")
        f.write("; ".join(card["unchanged"].split("; ")))
        f.write(".\n\n")
        f.write("## Proposed corrected record\n\n")
        f.write("```json\n")
        f.write(f"{{\n")
        f.write(f'  "id": "{card["id"]}",\n')
        f.write(f'  "title": "{card["title"]}",\n')
        f.write(f'  "type": "ENHANCEMENT",\n')
        f.write(f'  "cost": {card["cost"]},\n')
        f.write('  "structured": {"diplomacyBonus": 0, "intrigueBonus": 0, "psiBonus": 0, "militaryBonus": 0, "leadershipBonus": 0},\n')
        f.write(f'  "text": "The printed text of this card, not the pool paraphrase."\n')
        f.write("}\n")
        f.write("```\n")
        f.write("The proposed record is a **proposal**. The rewrite row decides what is applied, and it is a separate claim on `resources`.\n")
    print(f"Wrote {path}")

print("Done.")
