---
document:
  title: "Printed text of fleet_deep_space_minbari read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-dots-3-note-preview-free-01", version: "dots-3-note-preview-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Deep Space Fleet.jpg.gif"
  pool_record: {id: "fleet_deep_space_minbari", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Deep Space Fleet (Minbari)

## Printed text (transcribed verbatim)

Reading method: native image read of the resolved scan at 1x (per .agent/VISION.md vision test, PASS). No cropping or upscaling needed; all type lines and the flavour box were legible at native resolution. The rules box is EMPTY on this card - there is no rules text printed.

Title: Deep Space Fleet
Type line: Minbari Fleet
Printed numbers: M6 (military strength, left of art), 7 (cost, bottom right)
Printed traits: Multiple.
Rules text: (none - the rules box is blank)

Flavour text:
Though the Minbari fleet and technology is superior to that of the other "younger" races, space is vast and the fleet remains alert against any threats. Who knows when an ancient enemy may return?

## Illegible regions

- none

## Pool record text (current, quoted)

> {"id": "fleet_deep_space_minbari", "set": "premiere", "title": "Deep Space Fleet (Minbari)", "type": "FLEET", "subtype": "FLEET_MINBARI", "rarity": "COMMON", "faction": "MINBARI", "cost": 7, "text": "Minbari deep-space warships.", "extra": ["military=4", "fleetClass=DEEP_SPACE"]}

## Verdict

CHANGED - the pool invents a rules-text paraphrase ("Minbari deep-space warships.") that the printed card does not carry; the printed card's rules box is blank, and the real content is the flavour block and the "Multiple." trait. The pool's COMMON rarity is also unsupported by the scan.

Differences (printed versus pool):

1. text: printed (blank - no rules text on the card), pool "Minbari deep-space warships.". The pool's text is a paraphrase with no printed counterpart.
2. flavour: printed "Though the Minbari fleet and technology is superior to that of the other \"younger\" races, space is vast and the fleet remains alert against any threats. Who knows when an ancient enemy may return?" - the pool carries no flavour field at all.
3. printed trait: "Multiple." - the pool has no traits field at all (0 of 446 records carry one), so this printed trait is not represented anywhere in the pool record.
4. military: printed M6, pool extra "military=4". The printed strength digit reads 6; the pool records 4.
5. rarity: printed FIXED (no rarity banner on the card, consistent with the FIXED Deep Space Fleet set), pool records "COMMON". The card shows no rarity marking; the pool's COMMON is not supported by the scan.

Checked and not a difference: title ("Deep Space Fleet (Minbari)"), type (FLEET), subtype (FLEET_MINBARI), faction (MINBARI), cost (7), fleetClass (DEEP_SPACE) all agree.

## Proposed corrected record

```json
{
  "id": "fleet_deep_space_minbari",
  "set": "premiere",
  "title": "Deep Space Fleet (Minbari)",
  "type": "FLEET",
  "subtype": "FLEET_MINBARI",
  "rarity": "FIXED",
  "faction": "MINBARI",
  "cost": 7,
  "military": 6,
  "fleetClass": "DEEP_SPACE",
  "traits": ["Multiple"],
  "text": "",
  "flavour": "Though the Minbari fleet and technology is superior to that of the other \"younger\" races, space is vast and the fleet remains alert against any threats. Who knows when an ancient enemy may return?"
}
```