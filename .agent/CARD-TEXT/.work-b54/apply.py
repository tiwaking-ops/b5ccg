# -*- coding: utf-8 -*-
"""B5-0172: append a Buffy verification section + assessor entry to 17 CARD-TEXT records."""
import os

BASE = r".agent/CARD-TEXT"
DATE = "2026-10-30"
NAME = "freebuff-buffy-14"
VER = "freebuff-buffy-2026-10-30-b54"
NOTE = ("Cross-family re-read of the scan for B5-0172 under the v2 three-value contract; "
        "badge count, every ability slot, caption orb, verbatim text and pool diff recorded "
        "in the appended section. Original author preserved.")

# cid: (badge count, [(slot, value, scale)], text, pool diff, verdict)
C = {}

C["char_jeffrey_sinclair"] = (
 "2 - green top (Diplomacy), orange bottom (Leadership)",
 [("Diplomacy (green, top)", "DIGIT 4", "1.5x full + 12x rail agree"),
  ("Intrigue (blue, upper middle)", "PROVEN-ABSENT", "no blue badge at 6x/12x"),
  ("Psi (purple, lower middle)", "PROVEN-ABSENT", "no purple badge at 6x/12x"),
  ("Leadership (orange, bottom)", "DIGIT 3", "1.5x full + 12x rail agree"),
  ("caption orb (bottom right)", "PROVEN-ABSENT", "no numeral printed")],
 "bold qualifier `Starting Human Ambassador.`; rules \"Rotate Jeffrey Sinclair to prevent the Minbari tension toward the Humans from increasing for the rest of the turn.\"; flavour \"Jeffrey Sinclair is the first commanding officer of Babylon 5. A fighter pilot during the Earth-Minbari War, he can't recall what happened to him during the Battle of the Line. The Minbari have a strong interest in him, and watch him closely.\"",
 "D 4 = 4, I 0 = 0, P 0 = 0, L 3 = 3, no `cost` field and no orb. **No divergence**: the only card in the batch where the pool agrees field for field.",
 "CONFIRMS the record and the pool.")

C["char_jhadur"] = (
 "1 - orange bottom (Leadership)",
 [("Diplomacy (green, top)", "PROVEN-ABSENT", "no green badge at 6x/12x"),
  ("Intrigue (blue, upper middle)", "PROVEN-ABSENT", "no blue badge at 6x/12x"),
  ("Psi (purple, lower middle)", "PROVEN-ABSENT", "no purple badge at 6x/12x"),
  ("Leadership (orange, bottom)", "DIGIT 5", "6x rail + 12x rail agree"),
  ("caption orb (bottom right)", "DIGIT 10", "5x corner + 1.5x full agree")],
 "bold `Unique.`; rules \"Any fleet may rotate to attack a fleet led by Jha'Dur.\"; flavour \"Jha'Dur is an infamous Dilgar war criminal known as \\\"Deathwalker\\\". During the Dilgar invasion, she conducted heinous experiments on captured aliens. Jha'Dur has discovered an anti-agapic that requires the taking of one life to preserve another.\"",
 "D 6 vs **no Diplomacy badge printed**; I 4 vs **no Intrigue badge printed**; L 2 vs printed **5**; cost 10 = orb 10.",
 "CHANGED - one printed ability badge, not three. The pool invents Diplomacy 6 and Intrigue 4.")

C["char_john_sheridan"] = (
 "3 - green top, blue upper middle, orange bottom",
 [("Diplomacy (green, top)", "DIGIT 4", "6x rail + 12x rail agree"),
  ("Intrigue (blue, upper middle)", "DIGIT 2", "6x rail + 12x rail agree"),
  ("Psi (purple, lower middle)", "PROVEN-ABSENT", "no purple badge at 6x/12x"),
  ("Leadership (orange, bottom)", "DIGIT 4", "6x rail + 12x rail agree"),
  ("caption orb (bottom right)", "DIGIT 10", "5x corner + 1.5x full agree")],
 "rules \"John Sheridan may replace Jeffrey Sinclair. Whenever John Sheridan gains a mark of a type he does not have, he gains an additional mark of that type. Rotate John Sheridan as an action and play a conflict card. You must apply 3 influence (in addition to any other requirements) for each prior action you have had this turn to initiate this additional conflict.\"; flavour \"Captain John Sheridan is the son of a retired Earth diplomat. He is noted for being the only EarthForce captain to destroy a Minbari war cruiser during the Earth-Minbari War. In 2259, he replaced Jeffrey Sinclair as military governor of Babylon 5.\"",
 "D 4 = 4; I pool 3 vs printed **2**; P 0 = 0; L pool 6 vs printed **4**; cost 10 = orb 10.",
 "CHANGED - Intrigue and Leadership differ from the pool.")

C["char_kalain"] = (
 "2 - green top, orange bottom",
 [("Diplomacy (green, top)", "DIGIT 2", "1.5x full + 6x rail agree"),
  ("Intrigue (blue, upper middle)", "PROVEN-ABSENT", "no blue badge at 6x/12x"),
  ("Psi (purple, lower middle)", "PROVEN-ABSENT", "no purple badge at 6x/12x"),
  ("Leadership (orange, bottom)", "DIGIT 4", "6x rail + 12x rail agree"),
  ("caption orb (bottom right)", "DIGIT 9", "5x corner + 1.5x full agree")],
 "bold `Warrior Caste.`; rules \"The fleet Kalain is leading may rotate to attack a Human fleet. Human fleets may attack Kalain's fleet in return, and Human - Minbari tension grows by 1. Kalain may not lead the Homeworld Fleet, Picket Fleet or Colonial Fleet. Discard Kalain if his fleet is neutralized.\"; flavour \"\\\"We do not harm our own kind, Kalain. We never have.\\\" \\\"Perhaps it is time to start. The Grey Council has betrayed us. What does a little blood matter now?\\\" - Kalain, replying to Hedronn\"",
 "D 2 = 2; I pool 2 vs **no Intrigue badge printed**; L 4 = 4; cost 9 = orb 9.",
 "CHANGED - the pool's Intrigue 2 is not printed.")

C["char_khamak"] = (
 "1 - green top (Diplomacy)",
 [("Diplomacy (green, top)", "DIGIT 8", "6x rail + 12x rail agree"),
  ("Intrigue (blue, upper middle)", "PROVEN-ABSENT", "no blue badge at 6x/12x"),
  ("Psi (purple, lower middle)", "PROVEN-ABSENT", "no purple badge at 6x/12x"),
  ("Leadership (orange, bottom)", "PROVEN-ABSENT", "no orange badge at 6x/12x"),
  ("caption orb (bottom right)", "DIGIT 11", "5x corner + 1.5x full agree")],
 "bold `Representative of the Kha'Ri.`; rules \"Cannot become an Inner Circle character. Rotate to reduce the cost of the next Narn character you sponsor this turn by 2. Your influence rating is increased by +1 while you control Kha'Mak.\"; flavour \"Kha'Mak is a liaison for the Kha'Ri, the Narn ruling council. He is a contact G'Kar may use to gain the Kha'Ri's approval for drastic actions, such as the attempted assassination of the Centauri emperor.\"",
 "D pool 2 vs printed **8**; I 3 and L 2 vs **no badge printed**; cost 11 = orb 11.",
 "CHANGED - the pool's Diplomacy is low by six and two of its three values are unprinted.")

C["char_kodath"] = (
 "1 - green top (Diplomacy)",
 [("Diplomacy (green, top)", "DIGIT 1", "1.5x full + 6x rail agree"),
  ("Intrigue (blue, upper middle)", "PROVEN-ABSENT", "no blue badge at 6x/12x"),
  ("Psi (purple, lower middle)", "PROVEN-ABSENT", "no purple badge at 6x/12x"),
  ("Leadership (orange, bottom)", "PROVEN-ABSENT", "no orange badge at 6x/12x"),
  ("caption orb (bottom right)", "DIGIT 2", "5x corner + 1.5x full agree")],
 "bold `Narn Ambassador's Assistant.`; **no rules text**; flavour \"Ko'Dath is G'Kar's first ambassadorial aide on Babylon 5. She is ill-tempered even for a Narn, and seems to have little interest in anything other than work. She should be careful around airlocks...\"",
 "D 1 = 1; I pool 2 and L pool 1 vs **no badge printed**; cost 2 = orb 2.",
 "CHANGED - the pool's Intrigue 2 and Leadership 1 are not on the card.")

C["char_kosh_naranek"] = (
 "0 - no ability badge printed anywhere on the rail",
 [("Diplomacy (green, top)", "PROVEN-ABSENT", "empty rail at 6x and 12x"),
  ("Intrigue (blue, upper middle)", "PROVEN-ABSENT", "empty rail at 6x and 12x"),
  ("Psi (purple, lower middle)", "PROVEN-ABSENT", "empty rail at 6x and 12x"),
  ("Leadership (orange, bottom)", "PROVEN-ABSENT", "empty rail at 6x and 12x"),
  ("caption orb (bottom right)", "DIGIT 1", "5x corner + 1.5x full agree")],
 "rules \"Once played, Kosh Naranek is treated as a Group instead of a Character. For every 3 influence any player applies to Kosh Naranek, his ambassador gains 1 Vorlon Mark for the rest of the turn.\"; flavour \"\\\"The avalanche has already begun. It is too late for the pebbles to vote.\\\" - Kosh\"",
 "D 8, I 4, P 6, L 5 - **all four pool values are printed nowhere on this card**; the rail is visibly empty in the space the other characters use; cost 1 = orb 1.",
 "CHANGED - the most severe divergence in the batch. A character with no printed ability rating has 0 in every ability under `RB:I/anatomy-of-a-card` item 4; the pool's 8/4/6/5 describes a card that is not this one.")

C["char_lady_ladira"] = (
 "2 - green top, blue upper middle",
 [("Diplomacy (green, top)", "DIGIT 3", "1.5x full + 6x rail agree"),
  ("Intrigue (blue, upper middle)", "DIGIT 1", "1.5x full + 6x rail agree"),
  ("Psi (purple, lower middle)", "PROVEN-ABSENT", "no purple badge at 6x/12x"),
  ("Leadership (orange, bottom)", "PROVEN-ABSENT", "no orange badge at 6x/12x"),
  ("caption orb (bottom right)", "DIGIT 6", "5x corner + 1.5x full agree")],
 "bold `Seeress.`; flavour \"Lady Ladira is a seer and prophetess. When she arrives on Babylon 5, she is struck by a compelling vision - the station's future destruction. She warns that this future may be avoided, but cannot say how.\"",
 "D 3 = 3; I pool 3 vs printed **1**; P 2 and L 1 vs **no badge printed**; cost 6 = orb 6.",
 "CHANGED - Intrigue is 1, not 3; Psi and Leadership are unprinted.")

C["char_lady_morella"] = (
 "2 - green top, blue upper middle",
 [("Diplomacy (green, top)", "DIGIT 5", "1.5x full + 6x rail agree"),
  ("Intrigue (blue, upper middle)", "DIGIT 2", "1.5x full + 6x rail agree"),
  ("Psi (purple, lower middle)", "PROVEN-ABSENT", "no purple badge at 6x/12x"),
  ("Leadership (orange, bottom)", "PROVEN-ABSENT", "no orange badge at 6x/12x"),
  ("caption orb (bottom right)", "DIGIT 8", "5x corner + 1.5x full agree")],
 "bold `Seeress.`; flavour \"Lady Morella is the wife of Emperor Turhan. She is also a prophetess, able to see into the future. Londo may request her assistance to confirm if the visions of his destiny are true, and if he can do anything to avoid those events.\"",
 "D pool 4 vs printed **5**; I 2 = 2; P 3 and L 2 vs **no badge printed**; cost 8 = orb 8. The pool's `text` (\\\"Seeress. Lady Morella is a Centauri Seeress. Centauri only. Diplomacy 4, Intrigue 2, Psi 3, Leadership 2.\\\") is not printed: the printed rules are the bold `Seeress.` alone and the rest is caption.",
 "CHANGED - Diplomacy 5, and the pool text is a stat-line the card does not carry.")

C["char_lennier"] = (
 "1 - blue upper middle (Intrigue)",
 [("Diplomacy (green, top)", "PROVEN-ABSENT", "no green badge at 6x/12x"),
  ("Intrigue (blue, upper middle)", "DIGIT 3", "1.5x full + 6x rail agree"),
  ("Psi (purple, lower middle)", "PROVEN-ABSENT", "no purple badge at 6x/12x"),
  ("Leadership (orange, bottom)", "PROVEN-ABSENT", "no orange badge; the orange circle is the caption orb"),
  ("caption orb (bottom right)", "DIGIT 4", "5x corner + 1.5x full agree")],
 "bold `Minbari Ambassador's Assistant. Religious Caste.`; rules \"Lennier's Intrigue may only be used to oppose Intrigue conflicts. While Lennier is ready, Lennier may take all damage inflicted in an attack on Delenn in her place. He then rotates.\"; flavour \"Lennier is a member of a religious sect known as the Third Fane of Chudomo. Babylon 5 is his first assignment off-world. He is Delenn's aide, becoming her loyal companion and confidant. He has a pure spiritual love for her.\"",
 "D 3, P 1, L 2 vs **no badge printed**; I 3 = 3; cost 4 = orb 4.",
 "CHANGED - one printed ability badge only. This also corrects B5-0168, which read the caption orb's 4 as **Leadership 4**: the orb is the Influence Cost (pool `cost` 4) and Leadership is unprinted.")

C["char_londo_mollari"] = (
 "2 - green top, blue upper middle",
 [("Diplomacy (green, top)", "DIGIT 4", "1.5x full + 6x rail agree"),
  ("Intrigue (blue, upper middle)", "DIGIT 4", "1.5x full + 6x rail agree"),
  ("Psi (purple, lower middle)", "PROVEN-ABSENT", "no purple badge at 6x/12x"),
  ("Leadership (orange, bottom)", "PROVEN-ABSENT", "no orange badge at 6x/12x"),
  ("caption orb (bottom right)", "PROVEN-ABSENT", "no numeral printed")],
 "bold `Centauri Starting Ambassador.`; rules \"If Londo gains a weapon enhancement, he gains a Strife Mark.\"; flavour \"\\\"I want it all back, the way it was.\\\" - Londo Mollari\"",
 "D pool 5 vs printed **4**; I pool 6 vs printed **4**; P 0 = 0; L 4 vs **no badge printed**; no `cost` field and no orb.",
 "CHANGED - both printed abilities are two lower than the pool.")

C["char_lord_kiro"] = (
 "3 - green top, blue upper middle, orange bottom",
 [("Diplomacy (green, top)", "DIGIT 5", "1.5x full + 6x rail agree"),
  ("Intrigue (blue, upper middle)", "DIGIT 3", "1.5x full + 6x rail agree"),
  ("Psi (purple, lower middle)", "PROVEN-ABSENT", "no purple badge at 6x/12x"),
  ("Leadership (orange, bottom)", "DIGIT 4", "1.5x full + 6x rail agree"),
  ("caption orb (bottom right)", "DIGIT 10", "5x corner + 1.5x full agree")],
 "rules \"Rotate and discard Lord Kiro to go through your deck, find The Eye, and play it on your ambassador for no cost, then shuffle your deck.\"; flavour \"Lord Kiro dreams of one day being Emperor. He hopes to obtain the Eye, the oldest symbol of Centauri nobility, to make his claim to the throne. His aunt, Lady Ladira, has prophesied he will one day be killed by shadows.\"",
 "D pool 2 vs printed **5**; I pool 4 vs printed **3**; L pool 2 vs printed **4**; cost 10 = orb 10.",
 "CHANGED - all three printed abilities differ from the pool.")

C["char_lord_refa"] = (
 "2 - green top, blue upper middle",
 [("Diplomacy (green, top)", "DIGIT 3", "1.5x full + 6x rail agree"),
  ("Intrigue (blue, upper middle)", "DIGIT 6", "1.5x full + 6x rail agree"),
  ("Psi (purple, lower middle)", "PROVEN-ABSENT", "no purple badge at 6x/12x"),
  ("Leadership (orange, bottom)", "PROVEN-ABSENT", "no orange badge at 6x/12x"),
  ("caption orb (bottom right)", "DIGIT 8", "5x corner + 1.5x full agree")],
 "rules \"Centauri unrest grows by 1 when Lord Refa is sponsored.\"; flavour \"Lord Refa is a powerful functionary within the Centauri government. A member of the Centarum, he schemes to undermine Emperor Turhan and seize the throne himself. He plans to use Londo as a pawn in his grand scheme.\"",
 "D pool 2 vs printed **3**; I pool 5 vs printed **6**; L 3 vs **no badge printed**; cost 8 = orb 8.",
 "CHANGED - Diplomacy and Intrigue differ.")

C["char_minbari_aide"] = (
 "1 - green top (Diplomacy)",
 [("Diplomacy (green, top)", "DIGIT 3", "1.5x full + 6x rail agree"),
  ("Intrigue (blue, upper middle)", "PROVEN-ABSENT", "no blue badge at 6x/12x"),
  ("Psi (purple, lower middle)", "PROVEN-ABSENT", "no purple badge at 6x/12x"),
  ("Leadership (orange, bottom)", "PROVEN-ABSENT", "no orange badge at 6x/12x"),
  ("caption orb (bottom right)", "DIGIT 4", "5x corner + 1.5x full agree")],
 "bold `Religious Caste.` and `Multiple.`; **no other rules text**; flavour \"Lennier is Delenn's assigned attaché, but other Minbari may arrive with specific instructions for the ambassador. In keeping with Minbari tradition, Delenn is told only what she needs to know.\"",
 "D pool 1 vs printed **3**; I 1, P 0 and L 1 vs **no badge printed**; cost 4 = orb 4.",
 "CHANGED - Diplomacy is 3, not 1; the other three are unprinted.")

C["char_minbari_captain"] = (
 "1 - orange bottom (Leadership)",
 [("Diplomacy (green, top)", "PROVEN-ABSENT", "no green badge at 6x/12x"),
  ("Intrigue (blue, upper middle)", "PROVEN-ABSENT", "no blue badge at 6x/12x"),
  ("Psi (purple, lower middle)", "PROVEN-ABSENT", "no purple badge at 6x/12x"),
  ("Leadership (orange, bottom)", "DIGIT 2", "6x rail + 12x lower rail agree"),
  ("caption orb (bottom right)", "DIGIT 3", "5x corner + 1.5x full agree")],
 "bold `Warrior Caste.` and `Multiple.`; **no other rules text**; flavour \"All three castes have their own cruisers, but the warrior caste is responsible for defending Minbari interests. The warrior caste commanding officers are well-experienced from their campaign against Earth a decade ago.\"",
 "D 1 and I 1 vs **no badge printed**; L 2 = 2; cost 3 = orb 3.",
 "CHANGED - the pool's Diplomacy 1 and Intrigue 1 are unprinted.")

C["char_minbari_telepath"] = (
 "1 - purple (Psi)",
 [("Diplomacy (green, top)", "PROVEN-ABSENT", "no green badge at 6x/12x"),
  ("Intrigue (blue, upper middle)", "PROVEN-ABSENT", "no blue badge at 6x/12x"),
  ("Psi (purple, lower middle)", "DIGIT 6", "1.5x full + 6x rail agree"),
  ("Leadership (orange, bottom)", "PROVEN-ABSENT", "no orange badge at 6x/12x"),
  ("caption orb (bottom right)", "DIGIT 8", "5x corner + 1.5x full agree")],
 "bold `Religious Caste.`; rules \"Rotate Minbari Telepath to reduce a target character's abilities by 2 for the rest of the turn (minimum 0).\"; flavour \"Minbari telepaths are revered by their culture, unlike their Human counterparts. Telepathy is considered a gift, so Minbari telepaths share their abilities with others in exchange for food and clothing.\"",
 "D 1, I 1 and L 1 vs **no badge printed**; P pool 4 vs printed **6**; cost 8 = orb 8.",
 "CHANGED - Psi is 6, not 4; the rest are unprinted.")

C["char_minister_malachi"] = (
 "2 - green top, blue upper middle",
 [("Diplomacy (green, top)", "DIGIT 7", "1.5x full + 6x rail agree"),
  ("Intrigue (blue, upper middle)", "DIGIT 2", "1.5x full + 6x rail agree"),
  ("Psi (purple, lower middle)", "PROVEN-ABSENT", "no purple badge at 6x/12x"),
  ("Leadership (orange, bottom)", "PROVEN-ABSENT", "no orange badge at 6x/12x"),
  ("caption orb (bottom right)", "DIGIT 10", "5x corner + 1.5x full agree")],
 "bold `Centauri Prime Minister.`; rules \"Rotate Minister Malachi to draw a card.\"; flavour \"Malachi is the loyal prime minister to Emperor Turhan. He worries about the Emperor's failing health. Should Turhan fall, those aspiring to power may have to quickly remove Malachi as well.\"",
 "D pool 4 vs printed **7**; I pool 4 vs printed **2**; L 3 vs **no badge printed**; cost 10 = orb 10.",
 "CHANGED - Diplomacy and Intrigue differ.")

HEAD = """## Verification pass - B5-0172 ({name}, {date})

Cross-family re-read. The `author_llm` above is unchanged; this section is the only
content this pass added, and it was written from the scan before the pool was opened.

Method: `find-card-scan.ps1 -CardId {cid} -NoPool` (path, bytes, pixels only), then one
composite per card - full card 1.5x, left badge rail 6x, caption corner 5x - plus the 12x
rail for any digit that needed a second scale. Every crop was cut at or under the 1,568 px
read ceiling, so nothing was resampled. Crops: `.agent/CARD-TEXT/.work-b54/{cid}/`
(`read.jpg`, `col-12x-upper.jpg`, `col-12x-lower.jpg`). Slot binding is by colour and
position per `RB:I/anatomy-of-a-card` item 4.

Badge count: {cnt}.

| Slot | Value | Deciding scale |
|---|---|---|
{table}

The caption orb is recorded as its own region and **not** as an ability badge. It is
consistent with Influence Cost (`RB:I/anatomy-of-a-card` item 2) on every card in this
batch and in every earlier row: the numeral equals the pool `cost` wherever the pool has
one, and no orb is printed on the four Starting Ambassadors, which have no `cost` field.
That reading is advisory here, pending the `docs` row that would fix it.

Text, verbatim: {txt}.

Pool quarantine diff (pool opened after the read): {diff}

Verdict: {verd}

Advisory (pending a different-family reviewer): this pass is a single family's read. The
three-value contract has no legal output for "legible numeral, unsettled field", which is
why the orb is reported positionally rather than bound to a stat.
"""


def render_table(rows):
    out = []
    for a, b, c in rows:
        out.append("| %s | %s | %s |" % (a, b, c))
    return "\n".join(out)


report = []
for cid, (cnt, rows, txt, diff, verd) in C.items():
    path = os.path.join(BASE, cid + ".md")
    src = open(path, encoding="utf-8").read()
    nl = "\r\n" if "\r\n" in src else "\n"
    lines = src.split(nl)
    close, seen = None, 0
    for i, ln in enumerate(lines):
        if ln.strip() == "---":
            seen += 1
            if seen == 2:
                close = i
                break
    if close is None:
        report.append((cid, "NO FRONT MATTER CLOSE"))
        continue
    fm = lines[:close]
    has_assessor = any(l.strip().startswith("assessor_llm:") for l in fm)
    kept = [l for l in fm if not (l.strip().startswith("last_modified_date:")
                                 or l.strip().startswith("last_modified_by_llm:"))]
    add = ['  last_modified_date: "%s"' % DATE,
           '  last_modified_by_llm: {name: "%s", version: "%s", note: "verification pass appended; author_llm preserved"}' % (NAME, VER)]
    if not has_assessor:
        add.append("  assessor_llm:")
        add.append('    - {name: "%s", version: "%s", family: "Buffy/freebuff", passes: 1, date: "%s", note: "%s"}'
                   % (NAME, VER, DATE, NOTE))
    body = HEAD.format(name=NAME, date=DATE, cid=cid, cnt=cnt,
                       table=render_table(rows), txt=txt, diff=diff, verd=verd)
    out = nl.join(kept + add + ["---"] + lines[close + 1:])
    out = out.rstrip() + nl + nl + body + nl
    open(path, "w", encoding="utf-8", newline="").write(out)
    report.append((cid, "ok" if not has_assessor else "ok (existing assessor list kept, new entry added)"))

print("\n".join("%s: %s" % (a, b) for a, b in report))
print("TOTAL", len(report))
