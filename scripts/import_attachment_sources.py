#!/usr/bin/env python3
"""One-time recovery from the private 1.0.20 artifact. CI uses committed sources."""
import json,re,zipfile
from attachment_geometry import *

def main():
    jar=ROOT/'build/v1.0.20/MizunoCraft-1.0.20.jar'
    with zipfile.ZipFile(jar) as z:
        prefix='assets/mizunocraft/models/block/'
        def resolve(name,seen=None):
            seen=set() if seen is None else seen
            if name in seen: raise ValueError(name)
            seen.add(name); m=json.loads(z.read(prefix+name+'.json'))
            parent=m.get('parent','')
            if parent.startswith('mizunocraft:block/'):
                base=resolve(parent.split('/',1)[1],seen)
                merged=dict(base); merged.update(m)
                merged['textures']={**base.get('textures',{}),**m.get('textures',{})}
                if not m.get('elements'): merged['elements']=base.get('elements',[])
                m=merged
            return m
        imported=set((ASSETS/'imported_ids.txt').read_text().splitlines())
        foliage=set(re.findall(r'case "([^"]+)"', (ROOT/'src/main/java/com/personal/mizunocraft/FoliageIds.java').read_text()))
        plants={n for n in foliage if not re.search(r'leaves|sapling|stew', n)}
        plants |= {'cornflower_0','cornflower_0_top','cornflower_0_wall','flower_pot_0','flower_pot_0a','flower_pot_0b','flower_pot_1','rose_bush_0','sunflower_0'}
        java=(ROOT/'src/main/java/com/personal/mizunocraft/MizunoCraft.java').read_text()
        registered=set(re.findall(r'registerBlock\(\"([^\"]+)\"',java))
        plants |= {n for n in registered if re.search(r'^(allium|azure_bluet|blue_orchid|cornflower|dandelion|lily_of_the_valley|oxeye_daisy|peony|poppy|red_tulip|orange_tulip|pink_tulip|white_tulip|rose_bush|sunflower|brown_mushroom|red_mushroom)_',n)}
        furniture={n for n in imported if re.search('drawer|cabinet',n)}
        vines={n for n in foliage if 'vine' in n}
        plants |= vines
        for n in sorted(plants|furniture):
            m=resolve(n)
            if not m.get('elements'): raise ValueError(f'No explicit source elements: {n}')
            # Flattened Hananacraft CIT parts use Z for cabinet height.
            b=bounds([p for e in m['elements'] for p in element_vertices(e)])
            spans=[b[i+3]-b[i] for i in range(3)]
            if n in furniture: floor_x=-90 if n.startswith('hananacraft_') and spans[1]<spans[2]*.3 else 0
            else: floor_x=90 if (re.search(r'vine|hanging|wisteria|_wall$',n) and spans[2]<spans[1]*.3) else 0
            # Keep source texture mappings from the working artifact, unmodified.
            data={'kind':'furniture' if n in furniture else 'plant','floor_x':floor_x,'source':'MizunoCraft-1.0.20.jar','model':m}
            (SOURCES/(n+'.json')).write_text(json.dumps(data,separators=(',',':'))+'\n')
        print(f'Recovered sources: {len(plants)} plants, {len(furniture)} drawer/cabinet')
if __name__=='__main__': main()
