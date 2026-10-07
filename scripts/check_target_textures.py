#!/usr/bin/env python3
"""Resolve every rendered state and validate referenced PNG chunks, CRC and compressed pixels."""
import json,struct,zlib
from pathlib import Path
R=Path(__file__).resolve().parents[1];A=R/'src/main/resources/assets/mizunocraft'
VALID_VANILLA={'minecraft:block/orange_wool','block/orange_wool'}
seen=set();textures=set()
def inspect(name):
 if name in seen:return
 seen.add(name);d=json.loads((A/'models'/(name.split(':')[1]+'.json')).read_text())
 inherited={}
 parent=d.get('parent','')
 if parent.startswith('mizunocraft:'):
  inspect(parent);inherited.update(resolve(parent))
 inherited.update(d.get('textures',{}))
 particle=inherited.get('particle')
 if particle:
  while particle.startswith('#'):particle=inherited[particle[1:]]
  textures.add(particle)
 for e in d.get('elements',[]):
  for face in e['faces'].values():
   ref=face['texture'];chain=set()
   while ref.startswith('#'):
    assert ref not in chain,(name,ref);chain.add(ref);ref=inherited[ref[1:]]
   textures.add(ref)
def resolve(name):
 d=json.loads((A/'models'/(name.split(':')[1]+'.json')).read_text());p=d.get('parent','')
 return {**(resolve(p) if p.startswith('mizunocraft:') else {}),**d.get('textures',{})}
def png(path):
 data=path.read_bytes();assert data[:8]==b'\x89PNG\r\n\x1a\n',path
 pos=8;compressed=b'';ended=False
 while pos<len(data):
  size=struct.unpack('>I',data[pos:pos+4])[0];kind=data[pos+4:pos+8];chunk=data[pos+8:pos+8+size]
  crc=struct.unpack('>I',data[pos+8+size:pos+12+size])[0];assert zlib.crc32(kind+chunk)&0xffffffff==crc,path
  if kind==b'IDAT':compressed+=chunk
  if kind==b'IEND':ended=True
  pos+=12+size
 assert ended and zlib.decompress(compressed),path
for name in ['hananacraft_orange_wool_2_tablecloth','ghoulcraft_furniture_tablecloth_orange','mushroom_stew_0']:
 inspect('mizunocraft:item/'+name)
 for state in json.loads((A/'blockstates'/f'{name}.json').read_text())['variants'].values():inspect(state['model'])
for tex in textures:
 if tex.startswith('mizunocraft:'):png(A/'textures'/(tex.split(':')[1]+'.png'))
 else:assert tex in VALID_VANILLA,tex
print(f'Texture chains: {len(seen)} models, {len(textures)} textures, PNG CRC and decompression pass')
