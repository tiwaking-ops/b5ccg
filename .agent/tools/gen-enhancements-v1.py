#!/usr/bin/env python3
"""
gen-enhancements-v1.py
Generate b5ccg/resources/effects/effects-enhancements-v1.json (the Enhancements
pilot document for WP-12 / B5-0035).

Shape follows the established effect-document convention (effects-v0.json,
effects-groups-v1.json): one entry per printed card, plus fields that make the
record canonical and provenance-verifiable:
  cardId, title, kind, window, requirements, target, conditions, operations,
  duration, stacking, protection, precedenceLayer, sourceBinding,
  provenance { ruleIds, textSha256, printingScope }

textSha256 is the SHA-256 of the GOVERNING printed text: for a dual title
(D5) that is the Deluxe text; for a Premiere-only title it is the Premiere
text.  The mapping below encodes the primary effect of each printed card; the
registry (CardEffects.java) implements the full engine behaviour.
"""
import hashlib
import json
import os

# Run from the repository root (powershell/CT蘭) — the script derives the
# absolute paths from the working directory so native python (which does not
# resolve MSYS-style '/c/...' drive paths) can open them.
REPO = os.path.abspath(os.getcwd())
PREM = json.load(open(os.path.join(REPO, "b5ccg", "resources", "cards", "premiere.json"), encoding="utf-8"))
DELU = json.load(open(os.path.join(REPO, "b5ccg", "resources", "cards", "deluxe.json"), encoding="utf-8"))
P_POOL = {c["id"]: c for c in PREM}
D_POOL = {c["id"]: c for c in DELU}


def sha(text):
    return hashlib.sha256(text.encode("utf-8")).hexdigest()


# cardId -> (kind, window, scope, controller, cardTypes, premiere_ops, deluxe_ops, duration)
# premiere_ops / deluxe_ops are the printed effects of each printing (lists of
# (primitive, params, optional)).  When the two printings carry the same effect
# the op list is identical; where the printed text differs the ops differ.
MAPPING = {
    "enh_babylon5_unrest": ("COST_MODIFIER", "ACTION", "GLOBAL", "ANY", [],
                            [("COST_MODIFIER", {"cost": "INFLUENCE", "amount": "1"}, False)],
                            [("COST_MODIFIER", {"cost": "INFLUENCE", "amount": "1"}, False),
                             ("COST_MODIFIER", {"cost": "CONFLICT_INITIATION", "amount": "1"}, False)],
                            "END_OF_ROUND"),
    "enh_upgraded_defenses": ("CONFLICT_BONUS", "ANY", "GLOBAL", "ANY", [],
                              [("CONFLICT_BONUS", {"stat": "MILITARY", "amount": "2"}, False)],
                              [("CONFLICT_BONUS", {"stat": "MILITARY", "amount": "2"}, False)], "WHILE_SOURCE_IN_PLAY"),
    "enh_the_eye": ("STAT_MODIFY", "ANY", "CARD", "SELF", ["CHARACTER"],
                    [("STAT_MODIFY", {"stat": "DIPLOMACY", "amount": "3"}, False),
                     ("STAT_MODIFY", {"stat": "INTRIGUE", "amount": "2"}, False)],
                    [("STAT_MODIFY", {"stat": "DIPLOMACY", "amount": "3"}, False),
                     ("STAT_MODIFY", {"stat": "INTRIGUE", "amount": "2"}, False)], "WHILE_SOURCE_IN_PLAY"),
    "enh_backroom_dealing": ("STAT_MODIFY", "ANY", "CARD", "SELF", ["CHARACTER"],
                             [("STAT_MODIFY", {"stat": "INTRIGUE", "amount": "2"}, False)],
                             [("STAT_MODIFY", {"stat": "INTRIGUE", "amount": "2"}, False)], "WHILE_SOURCE_IN_PLAY"),
    "enh_concealed_weapon": ("TRIGGERED", "CONFLICT", "CARD", "SELF", ["CHARACTER"],
                             [("STAT_MODIFY", {"stat": "INTRIGUE", "amount": "2"}, False)],
                             [("STAT_MODIFY", {"stat": "INTRIGUE", "amount": "2"}, False)], "INSTANT"),
    "enh_covert_allies": ("STAT_MODIFY", "ANY", "CARD", "SELF", ["CHARACTER"],
                          [("STAT_MODIFY", {"stat": "ALL", "amount": "2"}, False)],
                          [("STAT_MODIFY", {"stat": "ALL", "amount": "2"}, False)], "WHILE_SOURCE_IN_PLAY"),
    "enh_isolated": ("RESTRICTION", "ANY", "CARD", "SELF", ["CHARACTER"], [],
                     [], "WHILE_SOURCE_IN_PLAY"),
    "enh_latent_telepath": ("STAT_MODIFY", "ANY", "CARD", "SELF", ["CHARACTER"],
                            [("STAT_MODIFY", {"stat": "PSI", "amount": "2"}, False)],
                            [("STAT_MODIFY", {"stat": "PSI", "amount": "3"}, False)], "WHILE_SOURCE_IN_PLAY"),
    "enh_luxuries_of_homeworld": ("STAT_MODIFY", "ANY", "CARD", "SELF", ["CHARACTER"],
                                  [("STAT_MODIFY", {"stat": "DIPLOMACY", "amount": "2"}, False)],
                                  [("STAT_MODIFY", {"stat": "DIPLOMACY", "amount": "2"}, False)], "WHILE_SOURCE_IN_PLAY"),
    "enh_overworked": ("RESTRICTION", "ROUND_START", "CARD", "SELF", ["CHARACTER"], [],
                       [], "WHILE_SOURCE_IN_PLAY"),
    "enh_personal_protection": ("RESTRICTION", "ANY", "CARD", "SELF", ["CHARACTER"], [],
                                [], "WHILE_SOURCE_IN_PLAY"),
    "enh_power_posturing": ("STAT_MODIFY", "ANY", "CARD", "SELF", ["CHARACTER"],
                            [("STAT_MODIFY", {"stat": "LEADERSHIP", "amount": "3"}, False)],
                            [("STAT_MODIFY", {"stat": "LEADERSHIP", "amount": "2"}, False)], "WHILE_SOURCE_IN_PLAY"),
    "enh_prophecy": ("ONE_SHOT", "ANY", "CARD", "SELF", ["CHARACTER"], [],
                     [], "INSTANT"),
    "enh_psi_bodyguard": ("STAT_MODIFY", "ANY", "CARD", "SELF", ["CHARACTER"],
                          [("STAT_MODIFY", {"stat": "PSI", "amount": "2"}, False)],
                          [("STAT_MODIFY", {"stat": "PSI", "amount": "2"}, False)], "WHILE_SOURCE_IN_PLAY"),
    "enh_pulling_strings": ("STAT_MODIFY", "ANY", "CARD", "SELF", ["CHARACTER"],
                            [("STAT_MODIFY", {"stat": "ALL", "amount": "1"}, False)],
                            [("STAT_MODIFY", {"stat": "ALL", "amount": "1"}, False)], "WHILE_SOURCE_IN_PLAY"),
    "enh_security_training": ("STAT_MODIFY", "ANY", "CARD", "SELF", ["CHARACTER"],
                              [("STAT_MODIFY", {"stat": "INTRIGUE", "amount": "2"}, False),
                               ("STAT_MODIFY", {"stat": "LEADERSHIP", "amount": "1"}, False)],
                              [("STAT_MODIFY", {"stat": "INTRIGUE", "amount": "2"}, False),
                               ("STAT_MODIFY", {"stat": "LEADERSHIP", "amount": "1"}, False)], "WHILE_SOURCE_IN_PLAY"),
    "enh_shunned": ("STAT_MODIFY", "ANY", "CARD", "SELF", ["CHARACTER"],
                    [("STAT_MODIFY", {"stat": "ALL", "amount": "-2"}, False)],
                    [("STAT_MODIFY", {"stat": "ALL", "amount": "-2"}, False)], "WHILE_SOURCE_IN_PLAY"),
    "enh_vorlon_enhancement": ("STAT_MODIFY", "ANY", "CARD", "SELF", ["CHARACTER"],
                               [("STAT_MODIFY", {"stat": "ALL", "amount": "2"}, False)],
                               [("STAT_MODIFY", {"stat": "ALL", "amount": "2"}, False)], "WHILE_SOURCE_IN_PLAY"),
    "enh_working_relationship": ("STAT_MODIFY", "ANY", "CARD", "SELF", ["CHARACTER"],
                                 [("STAT_MODIFY", {"stat": "DIPLOMACY", "amount": "2"}, False)],
                                 [("STAT_MODIFY", {"stat": "DIPLOMACY", "amount": "2"}, False)], "WHILE_SOURCE_IN_PLAY"),
    "enh_assault_troops": ("STAT_MODIFY", "ANY", "FACTION", "SELF", [],
                           [("STAT_MODIFY", {"stat": "MILITARY", "amount": "1"}, False)],
                           [("STAT_MODIFY", {"stat": "MILITARY", "amount": "1"}, False)], "WHILE_SOURCE_IN_PLAY"),
    "enh_draft": ("ONE_SHOT", "DRAW", "GLOBAL", "ANY", [],
                 [("DRAW", {"count": "1"}, False)], [("DRAW", {"count": "1"}, False)], "INSTANT"),
    "enh_fixed_in_their_ways": ("COST_MODIFIER", "ACTION", "GLOBAL", "ANY", [],
                                [("COST_MODIFIER", {"cost": "INFLUENCE", "amount": "-1"}, False)],
                                [("COST_MODIFIER", {"cost": "INFLUENCE", "amount": "-1"}, False)], "WHILE_SOURCE_IN_PLAY"),
    "enh_forced_commitment": ("ONE_SHOT", "ACTION", "FACTION", "SELF", [],
                              [("PARTICIPATION_GRANT", {"conflictType": "ANY"}, False)],
                              [("PARTICIPATION_GRANT", {"conflictType": "ANY"}, False)], "INSTANT"),
    "enh_isolationism": ("RESTRICTION", "ANY", "FACTION", "SELF", [], [], [], "WHILE_SOURCE_IN_PLAY"),
    "enh_judgment_by_success": ("ONE_SHOT", "CONFLICT", "FACTION", "SELF", [],
                                [("INFLUENCE_GAIN", {"amount": "1"}, False)],
                                [("INFLUENCE_GAIN", {"amount": "1"}, False)], "INSTANT"),
    "enh_mines": ("RESTRICTION", "ANY", "FACTION", "SELF", [],
                  [("STAT_MODIFY", {"stat": "MILITARY", "amount": "-1"}, False)],
                  [("STAT_MODIFY", {"stat": "MILITARY", "amount": "-1"}, False)], "WHILE_SOURCE_IN_PLAY"),
    "enh_secondary_control": ("RESTRICTION", "ANY", "GLOBAL", "ANY", [], [],
                              [], "WHILE_SOURCE_IN_PLAY"),
    "enh_vital_interests": ("ONE_SHOT", "ACTION", "GLOBAL", "ANY", [],
                            [("PARTICIPATION_GRANT", {"conflictType": "ANY"}, False)],
                            [("PARTICIPATION_GRANT", {"conflictType": "ANY"}, False)], "INSTANT"),
    "enh_censure": ("ONE_SHOT", "ANY", "CARD", "SELF", ["FLEET"],
                    [("STAT_MODIFY", {"stat": "MILITARY", "amount": "-2"}, False)],
                    [("STAT_MODIFY", {"stat": "MILITARY", "amount": "-2"}, False)], "WHILE_SOURCE_IN_PLAY"),
    "enh_mass_drivers": ("STAT_MODIFY", "ANY", "CARD", "SELF", ["FLEET"],
                         [("STAT_MODIFY", {"stat": "MILITARY", "amount": "3"}, False)],
                         [("STAT_MODIFY", {"stat": "MILITARY", "amount": "3"}, False)], "WHILE_SOURCE_IN_PLAY"),
    "enh_commerce_raiding": ("ONE_SHOT", "ROUND_START", "GLOBAL", "ANY", [],
                             [("INFLUENCE_GAIN", {"amount": "-1"}, False)],
                             [("INFLUENCE_GAIN", {"amount": "-2"}, False)], "INSTANT"),
    "enh_armed_resistance": ("STAT_MODIFY", "ANY", "LOCATION", "SELF", [],
                             [("STAT_MODIFY", {"stat": "MILITARY", "amount": "2"}, False)],
                             [("STAT_MODIFY", {"stat": "MILITARY", "amount": "2"}, False)], "WHILE_SOURCE_IN_PLAY"),
    "enh_exploitation": ("STAT_MODIFY", "ANY", "LOCATION", "SELF", [],
                         [("STAT_MODIFY", {"stat": "INFLUENCE", "amount": "1"}, False)],
                         [("STAT_MODIFY", {"stat": "INFLUENCE", "amount": "1"}, False)], "WHILE_SOURCE_IN_PLAY"),
    "enh_fleet_support_base": ("STAT_MODIFY", "ANY", "LOCATION", "SELF", [],
                               [("STAT_MODIFY", {"stat": "MILITARY", "amount": "2"}, False)],
                               [("STAT_MODIFY", {"stat": "MILITARY", "amount": "2"}, False)], "WHILE_SOURCE_IN_PLAY"),
    "enh_planetary_defenses": ("RESTRICTION", "ANY", "LOCATION", "SELF", [], [],
                               [], "WHILE_SOURCE_IN_PLAY"),
    "enh_salvage_yard": ("ONE_SHOT", "ANY", "GLOBAL", "ANY", [],
                         [("DRAW", {"count": "1"}, False)], [("DRAW", {"count": "1"}, False)], "INSTANT"),
    "enh_triluminary": ("STAT_MODIFY", "ANY", "CARD", "SELF", ["MINBARI"],
                        [("STAT_MODIFY", {"stat": "PSI", "amount": "2"}, False),
                         ("STAT_MODIFY", {"stat": "DIPLOMACY", "amount": "2"}, False)],
                        [("STAT_MODIFY", {"stat": "PSI", "amount": "2"}, False),
                         ("STAT_MODIFY", {"stat": "DIPLOMACY", "amount": "2"}, False)], "WHILE_SOURCE_IN_PLAY"),
    "enh_stealth_technology": ("STAT_MODIFY", "ANY", "CARD", "SELF", ["MINBARI"],
                               [("STAT_MODIFY", {"stat": "MILITARY", "amount": "3"}, False)],
                               [("STAT_MODIFY", {"stat": "MILITARY", "amount": "3"}, False)], "WHILE_SOURCE_IN_PLAY"),
    "enh_crystal_cities": ("STAT_MODIFY", "ANY", "LOCATION", "SELF", [],
                           [("STAT_MODIFY", {"stat": "INFLUENCE", "amount": "2"}, False)],
                           [("STAT_MODIFY", {"stat": "INFLUENCE", "amount": "2"}, False)], "WHILE_SOURCE_IN_PLAY"),
    "enh_book_of_gquan": ("STAT_MODIFY", "ANY", "CARD", "SELF", ["NARN"],
                          [("STAT_MODIFY", {"stat": "INTRIGUE", "amount": "2"}, False),
                           ("STAT_MODIFY", {"stat": "LEADERSHIP", "amount": "2"}, False)],
                          [("STAT_MODIFY", {"stat": "INTRIGUE", "amount": "2"}, False),
                           ("STAT_MODIFY", {"stat": "LEADERSHIP", "amount": "2"}, False)], "WHILE_SOURCE_IN_PLAY"),
    "enh_energy_mines": ("STAT_MODIFY", "ANY", "CARD", "SELF", ["NARN"],
                         [("STAT_MODIFY", {"stat": "MILITARY", "amount": "2"}, False)],
                         [("STAT_MODIFY", {"stat": "MILITARY", "amount": "2"}, False)], "WHILE_SOURCE_IN_PLAY"),
}

RULE_IDS = {
    "enh_babylon5_unrest": ["RB:VI/cumulative-effects"],
    "enh_upgraded_defenses": ["RB:III/conflict-round", "RB:VI/cumulative-effects"],
    "enh_the_eye": ["RB:IV/enhancement-cards", "RB:VI/marks"],
    "enh_backroom_dealing": ["RB:IV/enhancement-cards"],
    "enh_concealed_weapon": ["RB:IV/enhancement-cards", "RB:III/ready-and-rotated-cards"],
    "enh_covert_allies": ["RB:IV/enhancement-cards"],
    "enh_isolated": ["RB:IV/enhancement-cards"],
    "enh_latent_telepath": ["RB:IV/enhancement-cards", "RB:VI/rules-of-precedence"],
    "enh_luxuries_of_homeworld": ["RB:IV/enhancement-cards"],
    "enh_overworked": ["RB:IV/enhancement-cards"],
    "enh_personal_protection": ["RB:IV/enhancement-cards"],
    "enh_power_posturing": ["RB:IV/enhancement-cards"],
    "enh_prophecy": ["RB:IV/enhancement-cards"],
    "enh_psi_bodyguard": ["RB:IV/enhancement-cards"],
    "enh_pulling_strings": ["RB:IV/enhancement-cards"],
    "enh_security_training": ["RB:IV/enhancement-cards"],
    "enh_shunned": ["RB:IV/enhancement-cards"],
    "enh_vorlon_enhancement": ["RB:IV/enhancement-cards", "RB:VI/marks"],
    "enh_working_relationship": ["RB:IV/enhancement-cards"],
    "enh_assault_troops": ["RB:IV/enhancement-cards", "RB:VI/fleet"],
    "enh_draft": ["RB:IV/enhancement-cards"],
    "enh_fixed_in_their_ways": ["RB:IV/enhancement-cards"],
    "enh_forced_commitment": ["RB:IV/enhancement-cards", "RB:VI/participant"],
    "enh_isolationism": ["RB:IV/enhancement-cards"],
    "enh_judgment_by_success": ["RB:IV/enhancement-cards", "RB:VI/conflict-wins"],
    "enh_mines": ["RB:IV/enhancement-cards", "RB:III/conflict-round"],
    "enh_secondary_control": ["RB:IV/enhancement-cards"],
    "enh_vital_interests": ["RB:IV/enhancement-cards", "RB:VI/participant"],
    "enh_censure": ["RB:IV/enhancement-cards"],
    "enh_mass_drivers": ["RB:IV/enhancement-cards", "RB:VI/conflict-wins"],
    "enh_commerce_raiding": ["RB:IV/enhancement-cards", "RB:III/round-start"],
    "enh_armed_resistance": ["RB:IV/enhancement-cards"],
    "enh_exploitation": ["RB:IV/enhancement-cards"],
    "enh_fleet_support_base": ["RB:IV/enhancement-cards"],
    "enh_planetary_defenses": ["RB:IV/enhancement-cards"],
    "enh_salvage_yard": ["RB:IV/enhancement-cards"],
    "enh_triluminary": ["RB:IV/enhancement-cards", "RB:II/races"],
    "enh_stealth_technology": ["RB:IV/enhancement-cards", "RB:II/races"],
    "enh_crystal_cities": ["RB:IV/enhancement-cards", "RB:II/races"],
    "enh_book_of_gquan": ["RB:IV/enhancement-cards", "RB:II/races"],
    "enh_energy_mines": ["RB:IV/enhancement-cards", "RB:II/races"],
}


def card_text(card):
    return card.get("text", "")


def governing_text(card_id, premier_card, deluxe_card):
    """D5: Deluxe governs a dual title.  deluxe ids are 'de_enh_' + the premiere
    card id minus its 'enh_' prefix, so the twin of 'enh_X' is 'de_enh_X'."""
    de = "de_" + card_id
    if de in D_POOL:
        return card_text(deluxe_card)  # deluxe card passed in
    return card_text(premier_card)


def build_entries():
    entries = []
    for cid, pc in sorted(P_POOL.items()):
        if pc.get("type") != "ENHANCEMENT":
            continue
        # deluxe twin id: deluxe ids are 'de_enh_' + the premiere card id.
        de = "de_" + cid
        dc = D_POOL.get(de)
        mapping = MAPPING[cid]
        kind, window, scope, crelation, ctypes, premiere_ops, deluxe_ops, duration = mapping
        title = pc["title"]
        rule_ids = RULE_IDS[cid]

        # -- premiere printing -------------------------------------------------
        text = governing_text(cid, pc, dc)
        entries.append(_entry(cid, title, kind, window, scope, crelation, ctypes,
                              premiere_ops, duration, text, rule_ids, "DELUXE_GOVERNS"))

        # -- deluxe printing (dual-title decks; deluxe printed text governs) ---
        if dc is not None:
            dtext = card_text(dc)
            dops = list(deluxe_ops)
            entries.append(_entry(de, dc["title"], kind, window, scope, crelation,
                                  ctypes, dops, duration, dtext, rule_ids, "DELUXE_GOVERNS"))

    # stability: entries for a dual title that carry the SAME printed text share
    # the same hash by construction; the probe re-checks at gate time.
    return entries


def _entry(card_id, title, kind, window, scope, crelation, ctypes, ops, duration,
           text, rule_ids, printing_scope):
    target = {"scope": scope, "controllerRelation": crelation}
    if ctypes:
        target["cardTypes"] = ctypes
    ops_json = [{"primitive": p, "params": params, "optional": opt}
                for p, params, opt in ops]
    return {
        "cardId": card_id,
        "title": title,
        "kind": kind,
        "window": window,
        "requirements": [],
        "target": target,
        "conditions": [],
        "operations": ops_json,
        "duration": duration,
        "stacking": "ADDITIVE",
        "protection": "NONE",
        "precedenceLayer": "CARD_TEXT",
        "sourceBinding": "NONE",
        "provenance": {
            "ruleIds": rule_ids,
            "textSha256": sha(text),
            "printingScope": printing_scope,
        },
    }


def main():
    entries = build_entries()
    doc = {"schema_version": 1, "entries": entries}
    out = REPO + "/b5ccg/resources/effects/effects-enhancements-v1.json"
    with open(out, "w", encoding="utf-8") as f:
        json.dump(doc, f, indent=2)
        f.write("\n")
    print("wrote", out)
    print("entries:", len(entries))
    from collections import Counter
    print("distinct cardIds:", len(Counter(e["cardId"] for e in entries)))
    print("titles:", len(Counter(e["title"] for e in entries)))


if __name__ == "__main__":
    main()
