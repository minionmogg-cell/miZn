#!/usr/bin/env python3
"""Verify all registrations, states, local textures, metadata and loot without private ZIP."""
import json,re,hashlib
from pathlib import Path
from geometry import element_vertices,bounds
ROOT=Path(__file__).resolve().parents[1];A=ROOT/'src/main/resources/assets/freshcitaddon';D=ROOT/'src/main/resources/data/freshcitaddon'
report=json.loads((ROOT/'import_report.json').read_text());entries=json.loads((A/'catalog.json').read_text());retired=set(json.loads((ROOT/'retired_ids.json').read_text()));assert set(entries)=={e['id'] for e in report['transferred']}-retired;assert len(retired)==126
assert not any(bid.startswith('couch') for bid in entries)
vanilla=set();total=0
for bid,entry in entries.items():
 model=json.loads((A/'models/block'/f'{bid}.json').read_text()); original=json.loads((A/'models/source'/f'{bid}.json').read_text())
 raw=[v for e in model['elements'] for side in ('from','to') for v in e[side]];assert all(-16.000001<=v<=32.000001 for v in raw),bid
 for ref in model['textures'].values():
  if ref.startswith('freshcitaddon:'):assert (A/'textures'/(ref.split(':')[1]+'.png')).is_file(),(bid,ref)
  elif ref.startswith('minecraft:'):vanilla.add(ref)
 originalpoints=[p for e in original['elements'] if e.get('faces') for p in element_vertices(e)];bb=bounds(originalpoints)
 assert abs(max(bb[i+3]-bb[i] for i in range(3))-entry['extent'])<.00001,bid
 variants=json.loads((A/'blockstates'/f'{bid}.json').read_text())['variants'];assert set(variants)=={'yaw='+str(y) for y in range(8)},bid;total+=len(variants)
 for v in variants.values():assert (A/'models'/(v['model'].split(':')[1]+'.json')).is_file()
 assert json.loads((A/'models/item'/f'{bid}.json').read_text())['parent']=='freshcitaddon:block/'+bid
 loot=json.loads((D/'loot_table/blocks'/f'{bid}.json').read_text());assert loot['pools'][0]['entries'][0]['name']=='freshcitaddon:'+bid
 tag=json.loads((ROOT/'src/main/resources/data/mizunocraft/tags/block/decor_outputs'/f"{entry['category']}.json").read_text());assert not tag['replace'];assert 'freshcitaddon:'+bid in tag['values']
 for lang in ('en_us','ru_ru'):assert 'block.freshcitaddon.'+bid in json.loads((A/'lang'/f'{lang}.json').read_text())
assert len(report['transferred'])+len(report['untransferred'])+len(report['retired'])==315
java=(ROOT/'src/main/java/com/personal/freshcit/GeneratedContent.java').read_text();assert len(re.findall('FreshCitAddon.register\\(',java))==len(entries)
print(f'PASS: {len(entries)} blocks/items, {total} states, loot, langs, core result tags and catalog; vanilla textures {sorted(vanilla)}')

for bid in ('firewood_1','firewood_2','firewood_3'):
 m=json.loads((A/'models/block'/f'{bid}.json').read_text())
 assert all(len(e['faces'])==6 and all('cullface' not in f and f['texture'] in ('#wood_bark','#wood_end') for f in e['faces'].values()) for e in m['elements'])
m=json.loads((A/'models/block/tripod_1.json').read_text());assert all(f['texture']=='#pot' for e in m['elements'][6:] for f in e['faces'].values())
for bid in ('leaf_pile_1','leaf_pile_1a','leaf_pile_1b'):
 m=json.loads((A/'models/item'/f'{bid}.json').read_text());base=json.loads((A/'models/block'/f'{bid}.json').read_text());assert base['display']['gui']['rotation'][0]==60
print('PASS: complete firewood faces, visible tripod pot texture, leaf GUI transform; couch IDs retired')

# Validate actual image encoding, chunk CRCs and compressed pixel data.
import struct,zlib
for png in (A/'textures').rglob('*.png'):
 data=png.read_bytes();assert data.startswith(b'\x89PNG\r\n\x1a\n'),png
 offset=8;compressed=b'';ended=False
 while offset<len(data):
  size=struct.unpack('>I',data[offset:offset+4])[0];kind=data[offset+4:offset+8]
  payload=data[offset+8:offset+8+size];crc=data[offset+8+size:offset+12+size]
  assert len(crc)==4 and zlib.crc32(kind+payload)&0xffffffff==struct.unpack('>I',crc)[0],png
  if kind==b'IDAT':compressed+=payload
  offset+=size+12
  if kind==b'IEND':ended=True;break
 assert ended and compressed and zlib.decompress(compressed),png
