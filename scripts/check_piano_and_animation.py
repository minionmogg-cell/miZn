#!/usr/bin/env python3
"""Validate piano texture slots and animated fire metadata."""
import json
from pathlib import Path
root = Path(__file__).resolve().parents[1]
assets = root / 'src/main/resources/assets/mizunocraft'
errors=[]
for name in ('ghoulcraft_furniture_uprightpiano_wood','ghoulcraft_furniture_uprightpiano_black','ghoulcraft_furniture_uprightpiano_white'):
    model=json.loads((assets/'models/block'/f'{name}.json').read_text())
    for slot, value in model.get('textures',{}).items():
        if value.startswith('mizunocraft:') and not (assets/'textures'/(value.split(':',1)[1]+'.png')).is_file():
            errors.append(f'{name}: missing texture {slot}={value}')
    if model.get('render_type') not in ('minecraft:cutout','minecraft:translucent'):
        errors.append(f'{name}: missing transparent render type')
for name in ('ghoulcraft_furniture_fireplace_dark_1','ghoulcraft_furniture_fp_brown_1','ghoulcraft_furniture_fp_white_p_1'):
    png=assets/'textures/block'/f'{name}.png'; meta=png.with_name(png.name+'.mcmeta')
    if not meta.is_file(): errors.append(f'{name}: missing animation metadata')
    else:
        data=json.loads(meta.read_text())
        if not data.get('animation'): errors.append(f'{name}: invalid animation metadata')
for name in ('ghoulcraft_furniture_fireplace_dark_plain','ghoulcraft_furniture_fireplace_white_plain'):
    model=json.loads((assets/'models/block'/f'{name}.json').read_text())
    if model.get('render_type') not in ('minecraft:cutout','minecraft:translucent'):
        errors.append(f'{name}: missing transparent render type')
if errors: raise SystemExit('\n'.join(errors))
print('Piano texture paths and fireplace animation metadata are valid')
