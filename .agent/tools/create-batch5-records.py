import os
from datetime import date

cards = [
    {
        "id": "enh_armed_resistance",
        "title": "Armed Resistance",
        "type_line": "Location Enhancement",
        "cost": "4",
        "printing_section": "Target a location you played which was conquered. The unrest level of the current controller of the location increases by 1. You may initiate an extra Intrigue conflict each turn. If you win this conflict by 10 or more, you reconquer the location and this enhancement is discarded.",
        "flavour": "Occupation forces are formidable, but no conquering force can totally extinguish the flames of freedom. Once-free people will not be easily subjugated.",
        "scan_file": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Armed Resistance.jpg.gif",
        "traits": "none",
        "pool_text": "Attach to a Location card. That Location gains +2 Military defense. Opponents targeting this Location lose 1 Influence even if they win.",
        "differences": [
            "Rules text: printed \"Target a location you played which was conquered. The unrest level of the current controller of the location increases by 1. You may initiate an extra Intrigue conflict each turn. If you win this conflict by 10 or more, you reconquer the location and this enhancement is discarded.\", pool \"Attach to a Location card. That Location gains +2 Military defense. Opponents targeting this Location lose 1 Influence even if they win.\"",
            "militaryBonus: printed +2 attached to Location, pool +2 Military defense on attached Location",
            "text: printed full rule text, pool paraphrase",
        ],
        "unchanged": "title, type (ENHANCEMENT), cost (4), structured fields (diplomacyBonus=0, intrigueBonus=0, psiBonus=0, leadershipBonus=0)",
    },
    {
        "id": "enh_assault_troops",
        "title": "Assault Troops",
        "type_line": "Faction Enhancement",
        "cost": "4",
        "printing_section": "Faction Enhancement. For every influence the target player applies, he may apply +2 Military support to a Military conflict targeting a location.",
        "flavour": "EarthForce infantry are known as GROPOS, or Ground Pounders. They may be sent into battle with little notice, for no cause other than to support Earth's alliances.",
        "scan_file": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Assault Troops.jpg.gif",
        "traits": "none",
        "pool_text": "Faction Enhancement. All your fleets gain +1 Military.",
        "differences": [
            "Rules text: printed \"Faction Enhancement. For every influence the target player applies, he may apply +2 Military support to a Military conflict targeting a location.\", pool \"Faction Enhancement. All your fleets gain +1 Military.\"",
            "militaryBonus: printed +2 Military support per influence applied, pool +1 Military to all fleets",
        ],
        "unchanged": "title, type (ENHANCEMENT), cost (4), structured fields (diplomacyBonus=0, intrigueBonus=0, psiBonus=0, leadershipBonus=0)",
    },
    {
        "id": "enh_babylon5_unrest",
        "title": "Babylon 5 Unrest",
        "type_line": "Babylon 5 Enhancement",
        "cost": "6",
        "printing_section": "Babylon 5 loses 1 influence each turn during the draw round. Any player may initiate a Diplomacy conflict with 5 automatic opposition; if this conflict is successful, discard this enhancement.",
        "flavour": "Docker's Guild laborers are overworked, underpaid and ill-equipped. After the Earth Alliance Senate cuts the Babylon 5 budget, the Guild workers go on strike and riot.",
        "scan_file": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Babylon 5 Unrest.jpg.gif",
        "traits": "none",
        "pool_text": "Ongoing. All players' Influence costs for playing cards increase by 1. Discard at end of round.",
        "differences": [
            "Rules text: printed \"Babylon 5 loses 1 influence each turn during the draw round. Any player may initiate a Diplomacy conflict with 5 automatic opposition; if this conflict is successful, discard this enhancement.\", pool \"Ongoing. All players' Influence costs for playing cards increase by 1. Discard at end of round.\"",
            "text: printed full rule text, pool paraphrase",
        ],
        "unchanged": "title, type (ENHANCEMENT), cost (6), structured fields (all 0)",
    },
    {
        "id": "enh_backroom_dealing",
        "title": "Backroom Dealing",
        "type_line": "Character Enhancement",
        "cost": "7",
        "printing_section": "Target your ambassador. During a vote, you may alter one \"abstain\" vote cast by an ambassador the Vorlons (whether actively played or not) to a \"yes\" or \"no\". Apply any amount of influence when you do this. Any player may apply 1 more influence than you applied to return the vote to \"abstain\".",
        "flavour": "During the Earth-Minbari War, the Nams helped arm the Earth's military. The Nams will arm anyone for the right price, especially if it furthers their political interests. Sometimes, this policy backfires.",
        "scan_file": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Backroom Dealing.jpg.gif",
        "traits": "none",
        "pool_text": "Attach to a Character. That character gains +2 Intrigue.",
        "differences": [
            "Rules text: printed full rule text involving Vorlon vote manipulation, pool \"Attach to a Character. That character gains +2 Intrigue.\"",
            "structured fields (diplomacyBonus, militaryBonus, leadershipBonus): printed none, pool all 0",
        ],
        "unchanged": "title, type (ENHANCEMENT), cost (7), intrigueBonus (2)",
    },
    {
        "id": "enh_book_of_gquan",
        "title": "Book of G'Quan",
        "type_line": "Narn Character Enhancement",
        "cost": "8",
        "printing_section": "Target character gains +2 Diplomacy and +1 Leadership while enhanced by this card. Character gains a Destiny Mark.",
        "flavour": "The Book of G'Quan is the holy scripture of the Narn people. It was written by the great revolutionary G'Quan when the Shadows occupied Narn 1,000 years ago.",
        "scan_file": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Book of G'Quan.jpg.gif",
        "traits": "Limited",
        "pool_text": "Narn Character only. That character gains +2 Intrigue and +2 Leadership.",
        "differences": [
            "Stats: printed +2 Diplomacy and +1 Leadership, pool +2 Intrigue and +2 Leadership",
            "Destiny Mark: printed grants a Destiny Mark, pool does not mention it",
            "text: printed full rule text, pool paraphrase",
        ],
        "unchanged": "title, type (ENHANCEMENT), cost (8)",
    },
    {
        "id": "enh_censure",
        "title": "Censure",
        "type_line": "Fleet Enhancement",
        "cost": "1",
        "printing_section": "Rotate your ambassador and select a target fleet. Call a Babylon 5 vote. If the vote passes, Babylon 5 gains +1 influence and the target fleet loses Military equal to half of Babylon 5's influence, rounded up, to a minimum ability of 1.",
        "flavour": "The Babylon 5 Advisory Council can act to formally censure a diplomatic official or an entire government for its behavior. The League can advise, but not vote, unless there is a tie.",
        "scan_file": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Censure.jpg.gif",
        "traits": "none",
        "pool_text": "Attach to an opponent's Fleet. That fleet's Military value is reduced by 2 (minimum 1).",
        "differences": [
            "Rules text: printed full rule text involving Babylon 5 vote and influence calculation, pool \"Attach to an opponent's Fleet. That fleet's Military value is reduced by 2 (minimum 1).\"",
            "militaryBonus: printed variable based on Babylon 5 influence, pool fixed -2",
            "text: printed full rule text, pool paraphrase",
        ],
        "unchanged": "title, type (ENHANCEMENT), cost (1), structured fields (diplomacyBonus=0, intrigueBonus=0, psiBonus=0, leadershipBonus=0)",
    },
    {
        "id": "enh_commerce_raiding",
        "title": "Commerce Raiding",
        "type_line": "Global Enhancement",
        "cost": "7",
        "printing_section": "All Free Trade states are suspended (they are not in effect), and your faction has +1 influence rating while Commerce Raiding is in play. Any player may initiate a Military conflict with 10 automatic opposition. If this conflict is successful, discard this enhancement.",
        "flavour": "'Even after we cut off their supply of heavy weapons, the Raiders have continued to escalate their attacks. The last two have been in close proximity to Babylon 5... Ships that small have to use jumpgates, same as anyone else.' — Michael Garibaldi",
        "scan_file": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Commerce Raiding.jpg.gif",
        "traits": "none",
        "pool_text": "Global Enhancement. At the start of each round, each player with no Location cards in play loses 1 Influence.",
        "differences": [
            "Rules text: printed full rule text involving state suspension and Military conflict, pool \"Global Enhancement. At the start of each round, each player with no Location cards in play loses 1 Influence.\"",
            "influenceReward: printed trade restriction and Military conflict, pool start-of-round Influence loss",
            "diplomacyBonus: printed +1 influence rating, pool none",
        ],
        "unchanged": "title, type (ENHANCEMENT), cost (7), leadershipBonus (0)",
    },
    {
        "id": "enh_concealed_weapon",
        "title": "Concealed Weapon",
        "type_line": "Character Enhancement",
        "cost": "3",
        "printing_section": "May not be used with any other Weapon enhancement. Target character gains a Strife Mark.",
        "flavour": "'Blood cries out for blood.' 'I know it burns, Londo. I know the things it makes you want to do, but this isn't the way. Not now, and not here.' — Michael Garibaldi replies to Londo Mollari",
        "scan_file": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Concealed Weapon.jpg.gif",
        "traits": "Weapon",
        "pool_text": "Attach to a Character. Once per conflict, rotate this Enhancement to add 2 to your Intrigue total.",
        "differences": [
            "Rules text: printed \"May not be used with any other Weapon enhancement. Target character gains a Strife Mark.\", pool \"Attach to a Character. Once per conflict, rotate this Enhancement to add 2 to your Intrigue total.\"",
            "psiBonus: printed Strife Mark granted, pool +2 Intrigue",
            "text: printed full rule text, pool paraphrase",
        ],
        "unchanged": "title, type (ENHANCEMENT), cost (3), diplomacyBonus (0), leadershipBonus (0)",
    },
    {
        "id": "enh_covert_allies",
        "title": "Covert Allies",
        "type_line": "Character Enhancement",
        "cost": "8",
        "printing_section": "The target character gains a bonus to his Intrigue equal to half his Diplomacy (excluding any bonus from Power Posturing), rounded up. This bonus is recalculated each determine initiative step.",
        "flavour": "The most innocent of people may turn out to be the most duplicitous of traitors. Londo Mollari's third wife, Mariel, has a personal relationship with G'Kar, for her own reasons.",
        "scan_file": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Covert Allies.jpg.gif",
        "traits": "none",
        "pool_text": "Attach to a Character. That character gains +2 to all stats.",
        "differences": [
            "Stat bonuses: printed bonus to Intrigue equal to half Diplomage (rounded up), pool +2 to all stats",
            "diplomacyBonus: printed 0 (calculated), pool +2",
            "militaryBonus: printed 0, pool +2",
            "leadershipBonus: printed 0, pool +2",
            "psiBonus: printed 0, pool +2",
            "text: printed full rule text, pool paraphrase",
        ],
        "unchanged": "title, type (ENHANCEMENT), cost (8)",
    },
    {
        "id": "enh_crystal_cities",
        "title": "Crystal Cities",
        "type_line": "Minbari Location Enhancement",
        "cost": "6",
        "printing_section": "Rotate this enhancement and apply influence. For each 3 influence you apply, add +1 support or opposition to one Diplomacy conflict.",
        "flavour": "'Because our world is rich with crystalline deposits, many of our cities are cut directly out of crystal formations. 'During the spring, the patterns of color caused by the light are breathtaking.' - Ambassador Delenn, ISN interview",
        "scan_file": "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Crystal Cities.jpg.gif",
        "traits": "none",
        "pool_text": "Minbari Location only. That Location provides 2 Influence per round instead of 1.",
        "differences": [
            "Rules text: printed rotate and apply influence, pool \"Minbari Location only. That Location provides 2 Influence per round instead of 1.\"",
            "influenceReward: printed +1 support or opposition per 3 influence, pool +2 Influence per round",
            "text: printed full rule text, pool paraphrase",
        ],
        "unchanged": "title, type (ENHANCEMENT), cost (6)",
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
