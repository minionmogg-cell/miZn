#!/usr/bin/env python3
"""Derive tray planes, hit solids and two daybed seats from original geometry."""
import hashlib,json
from pathlib import Path
ROOT=Path(__file__).resolve().parents[1]
A=ROOT/'src/main/resources/assets/marcraftaddon'
J=ROOT/'src/main/java/com/personal/marcraft'

def literal(e):
 r=e.get('rotation',{}); values=e['from']+e['to']+r.get('origin',[0,0,0])+[{'x':0,'y':1,'z':2}[r.get('axis','y')],r.get('angle',0)]
 assert not r.get('rescale'), 'Furniture currently has no rescaled elements'
 return 'part('+','.join(str(v) for v in values)+')'

def generate():
 out=['package com.personal.marcraft;','import java.util.Map;','import net.minecraft.world.phys.Vec3;','import static com.personal.marcraft.FurnitureLayout.*;','/** Generated from original shelf planes and cushion surfaces; do not hand-edit. */','final class GeneratedFurniture {']
 entries=[];report={}
 for p in sorted((A/'models/source').glob('*.json')):
  if not (p.stem.startswith('tray_rack') or '_daybed_' in p.stem):continue
  model=json.loads(p.read_text());els=[e for e in model['elements'] if e.get('faces')]
  if p.stem.startswith('tray_rack'):
   boards=[e for e in els if e.get('name')=='Trays' and e['to'][0]-e['from'][0]>10 and abs(e['to'][1]-e['from'][1]-.5)<1e-6 and e['to'][2]-e['from'][2]>8]
   boards.sort(key=lambda e:e['from'][1]); assert len(boards)==4,p.stem
   cols=3 if max(e['to'][0]-e['from'][0] for e in boards)>16 else 1
   shelves='new Board[]{'+','.join('new Board('+literal(e)+','+str(cols)+')' for e in boards)+'}'
   seats='new Vec3[0]';capacity=4*cols
  else:
   cushions=[e for e in els if abs(e['to'][1]-e['from'][1]-.25)<1e-6 and e['to'][0]-e['from'][0]==16 and e['to'][2]-e['from'][2]==16]
   cushions.sort(key=lambda e:e['from'][0]);assert len(cushions)==2,p.stem
   shelves='new Board[0]';seats='new Vec3[]{'+','.join('new Vec3('+','.join(str(v) for v in ((e['from'][0]+e['to'][0])/2,e['to'][1],(e['from'][2]+e['to'][2])/2))+')' for e in cushions)+'}';capacity=2
  out+=['    private static FurnitureLayout '+p.stem+'() {','        return new FurnitureLayout(new Part[]{'+','.join(literal(e) for e in els)+'},'+shelves+','+seats+');','    }']
  entries.append('Map.entry("'+p.stem+'",'+p.stem+'())')
  report[p.stem]={'capacity':capacity,'shelves':4 if p.stem.startswith('tray_rack') else 0,'source_sha256':hashlib.sha256(p.read_bytes()).hexdigest()}
 out+=['    static final Map<String,FurnitureLayout> ALL = Map.ofEntries('+','.join(entries)+');','}']
 (J/'GeneratedFurniture.java').write_text('\n'.join(out)+'\n')
 (ROOT/'furniture_report.json').write_text(json.dumps(report,indent=2)+'\n')
 print('Furniture layouts:', {k:v['capacity'] for k,v in report.items()})
if __name__=='__main__':generate()
