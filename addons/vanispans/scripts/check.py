#!/usr/bin/env python3
"""Verify all registrations, states, local textures, metadata and loot without private ZIP."""
import json,re,hashlib
from pathlib import Path
from geometry import element_vertices,bounds
ROOT=Path(__file__).resolve().parents[1];A=ROOT/'src/main/resources/assets/vanispansaddon';D=ROOT/'src/main/resources/data/vanispansaddon'
report=json.loads((ROOT/'import_report.json').read_text());entries=json.loads((A/'catalog.json').read_text());assert set(entries)=={e['id'] for e in report['transferred']}
vanilla=set();total=0
for bid,entry in entries.items():
 model=json.loads((A/'models/block'/f'{bid}.json').read_text()); original=json.loads((A/'models/source'/f'{bid}.json').read_text())
 raw=[v for e in model['elements'] for side in ('from','to') for v in e[side]];assert all(-16.000001<=v<=32.000001 for v in raw),bid
 for ref in model['textures'].values():
  if ref.startswith('vanispansaddon:'):assert (A/'textures'/(ref.split(':')[1]+'.png')).is_file(),(bid,ref)
  elif ref.startswith('minecraft:'):vanilla.add(ref)
 originalpoints=[p for e in original['elements'] if e.get('faces') for p in element_vertices(e)];bb=bounds(originalpoints)
 assert abs(max(bb[i+3]-bb[i] for i in range(3))-entry['extent'])<.00001,bid
 variants=json.loads((A/'blockstates'/f'{bid}.json').read_text())['variants'];assert set(variants)=={'yaw='+str(y) for y in range(8)},bid;total+=len(variants)
 for v in variants.values():assert (A/'models'/(v['model'].split(':')[1]+'.json')).is_file()
 assert json.loads((A/'models/item'/f'{bid}.json').read_text())['parent']=='vanispansaddon:block/'+bid
 loot=json.loads((D/'loot_table/blocks'/f'{bid}.json').read_text());assert loot['pools'][0]['entries'][0]['name']=='vanispansaddon:'+bid
 tag=json.loads((ROOT/'src/main/resources/data/mizunocraft/tags/block/decor_outputs'/f"{entry['category']}.json").read_text());assert not tag['replace'];assert 'vanispansaddon:'+bid in tag['values']
 for lang in ('en_us','ru_ru'):assert 'block.vanispansaddon.'+bid in json.loads((A/'lang'/f'{lang}.json').read_text())
assert len(report['transferred'])+len(report['untransferred'])==report['source_models']
java=(ROOT/'src/main/java/com/personal/vanispans/GeneratedContent.java').read_text();assert len(re.findall('VanisPansAddon.register\\(',java))==len(entries)
print(f'PASS: {len(entries)} blocks/items, {total} states, loot, langs, core result tags and catalog; vanilla textures {sorted(vanilla)}')
