#!/usr/bin/env python3
"""Install the private converter output into the mod and generate registrations."""
import json, re, shutil
from pathlib import Path
from resize_textures import main as resize_textures

ROOT = Path(__file__).resolve().parents[1]
SRC = ROOT / 'src/main/resources/assets/mizunocraft'
CONVERTED = ROOT / 'build/converted_packs'
PACKS = [('ghoulcraft_furniture','Ghoulcraft Furniture'),('ghoulcraft_garden','Ghoulcraft Garden'),('garden_breeze','Garden Breeze'),('hananacraft','Hananacraft')]

def sid(pack, raw):
    value = re.sub(r'[^a-z0-9_]+','_',raw.lower()).strip('_')
    return f'{pack}_{value}'[:100]

def main():
    registrations=[]; tabs=[]
    for pack, title in PACKS:
        manifest=json.loads((CONVERTED/pack/'manifest.json').read_text())
        ids=[]; seen=set()
        for entry in manifest['blocks']:
            block_id=sid(pack,entry['id'])
            if block_id in seen: continue
            seen.add(block_id); ids.append(block_id)
            model=json.loads((CONVERTED/pack/entry['model']).read_text())
            # CIT relative parents point inside the resource pack and are not
            # valid NeoForge model parents after extraction. Elements/textures
            # remain self contained, so discard those references.
            if str(model.get('parent','')).startswith('.'):
                model.pop('parent', None)
            textures=model.get('textures',{})
            for key,value in list(textures.items()):
                if isinstance(value,str) and not value.startswith('#'):
                    name=re.sub(r'[^a-z0-9_.-]+','_',Path(value).name.lower()).removesuffix('.png')
                    source=CONVERTED/pack/'textures'/f'{name}.png'
                    if source.is_file():
                        textures[key]=f'mizunocraft:block/{pack}_{name}'
                    elif value.startswith(('block/','minecraft:block/')):
                        textures[key]=value if ':' in value else f'minecraft:{value}'
                    else:
                        textures[key]='minecraft:block/barrier'
            out_model=SRC/'models/block'/f'{block_id}.json'; out_model.write_text(json.dumps(model,separators=(',',':'))+'\n')
            (SRC/'models/item'/f'{block_id}.json').write_text(json.dumps({'parent':f'mizunocraft:block/{block_id}'})+'\n')
            variants={}
            for orientation in range(24):
                for diagonal in (False,True):
                    key=f'orientation={orientation},diagonal={str(diagonal).lower()}'
                    variants[key]={'model':f'mizunocraft:block/{block_id}' if orientation==0 and not diagonal else 'mizunocraft:block/rotation_empty'}
            (SRC/'blockstates'/f'{block_id}.json').write_text(json.dumps({'variants':variants},separators=(',',':'))+'\n')
            # Copy referenced textures under a unique pack prefix.
            for texture in entry.get('textures',[]):
                source=CONVERTED/pack/'textures'/(re.sub(r'[^a-z0-9_.-]+','_',Path(texture).name.lower()).removesuffix('.png') + '.png')
                if source.is_file(): shutil.copy2(source,SRC/'textures/block'/f'{pack}_{source.name}')
            registrations.append((block_id,pack));
        tabs.append((pack,title,ids))
    old=ROOT/'src/main/java/com/personal/mizunocraft/ImportedPacks.java'
    if old.exists(): old.unlink()
    registration_classes=[]
    for pack,title,ids in tabs:
        for chunk_no in range(0,len(ids),200):
            chunk=ids[chunk_no:chunk_no+200]
            cls=re.sub(r'[^A-Z0-9]+','_',pack.upper())+f'_REG_{chunk_no//200}'
            registration_classes.append(cls)
            lines=['package com.personal.mizunocraft;','','import net.minecraft.world.item.*;','import net.minecraft.world.level.block.*;','import net.minecraft.world.level.block.state.BlockBehaviour;','import net.neoforged.neoforge.registries.*;','','public final class '+cls+' {','    private '+cls+'() {}']
            for block_id in chunk:
                const=re.sub(r'[^A-Z0-9]+','_',block_id.upper()).strip('_')
                lines.append(f'    public static final DeferredBlock<Block> {const} = MizunoCraft.BLOCKS.register("{block_id}", () -> new ModelShapeBlock("{block_id}", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((s,l,p)->false).isViewBlocking((s,l,p)->false)));')
                lines.append(f'    public static final DeferredItem<BlockItem> {const}_ITEM = MizunoCraft.ITEMS.register("{block_id}", () -> new BlockItem({const}.get(), new Item.Properties()));')
            lines.append('    public static void register() {}\n}')
            (ROOT/'src/main/java/com/personal/mizunocraft'/f'{cls}.java').write_text('\n'.join(lines))
    lines=['package com.personal.mizunocraft;','','import net.minecraft.network.chat.Component;','import net.minecraft.world.item.*;','import net.neoforged.neoforge.registries.*;','','public final class ImportedPackTabs {','    private ImportedPackTabs() {}']
    for pack,title,ids in tabs:
        const=re.sub(r'[^A-Z0-9]+','_',pack.upper())
        lines.append(f'    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> {const}_TAB = MizunoCraft.CREATIVE_TABS.register("{pack}", () -> CreativeModeTab.builder().title(Component.literal("{title}")).icon(() -> Items.STICK.getDefaultInstance()).displayItems((p,o) -> {{')
        lines.append(f'        MizunoCraft.ITEMS.getEntries().stream().filter(e -> e.getId().getPath().startsWith("{pack}_")).forEach(e -> o.accept(e.get()));')
        lines.append('    }).build());')
    lines.append('    public static void register() {')
    for cls in registration_classes: lines.append(f'        {cls}.register();')
    lines.append('    }\n}')
    (ROOT/'src/main/java/com/personal/mizunocraft/ImportedPackTabs.java').write_text('\n'.join(lines))
    resize_textures()
    print(f'Integrated {len(registrations)} blocks into four private tabs')
if __name__=='__main__': main()
