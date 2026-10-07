#!/usr/bin/env python3
"""Check coverage, grouped recipes, input tags and self-drops (1.21 singular data paths)."""
import json,re
from pathlib import Path
R=Path(__file__).resolve().parents[1]; A=R/'src/main/resources/assets/mizunocraft';D=R/'src/main/resources/data/mizunocraft'
ids=set(re.findall(r'registerBlock\("([^"]+)"',(R/'src/main/java/com/personal/mizunocraft/MizunoCraft.java').read_text()))|set((A/'imported_ids.txt').read_text().splitlines())
c=json.loads((A/'decor_catalog.json').read_text());entries=c['entries'];assert set(entries)==ids-{'decor_workbench'}
recipes=list((D/'recipe/decor_workbench').glob('*.json'));assert len(recipes)==30
covered=set()
for p in recipes:
 r=json.loads(p.read_text());assert r['type']=='mizunocraft:decor_workbench' and r['tier'] in (1,2,3)
 values=json.loads((D/'tags/block'/ (r['results'].split(':')[1]+'.json')).read_text())['values']
 inp=json.loads((D/'tags/item'/ (r['material'].split(':')[1]+'.json')).read_text())['values'];assert inp
 for v in values:
  n=v.split(':')[1];assert n in entries and entries[n]['category']==r['category'];covered.add(n)
assert covered==set(entries)
for n in ids:
 j=json.loads((D/'loot_table/blocks'/f'{n}.json').read_text());assert j['pools'][0]['entries'][0]['name']=='mizunocraft:'+n
plants=json.loads((A/'attachment_ids.json').read_text())
for n,k in plants.items():
 if k=='plant':assert entries[n]['category']=='plants',n
assert json.loads((D/'tags/item/decor_inputs/plants.json').read_text())['values']==['#minecraft:leaves']
assert all(e['extent']==max(e['dimensions']) and e['extent']>0 for e in entries.values())
print(f'Decor check: {len(entries)} outputs, {len(recipes)} grouped recipes, {len(ids)} self-drops, all attachment plants use leaves')
