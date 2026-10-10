#!/usr/bin/env python3
"""Verify registrations, states, local textures, lang and loot for cocriotfood."""
import json, re, struct, zlib
from pathlib import Path
from geometry import element_vertices, bounds

ROOT = Path(__file__).resolve().parents[1]
NS = 'cocriotfood'
A = ROOT / 'src/main/resources/assets' / NS
D = ROOT / 'src/main/resources/data' / NS
entries = json.loads((A / 'catalog.json').read_text())
assert len(entries) == 44, len(entries)
assert set(entries) == {p.stem for p in (A / 'models/source').glob('*.json')}
total = 0
for bid, entry in entries.items():
    model = json.loads((A / 'models/block' / f'{bid}.json').read_text())
    original = json.loads((A / 'models/source' / f'{bid}.json').read_text())
    if bid in ('panrack', 'panrack_empty'):
        top_model = json.loads((A / 'models/block' / f'{bid}_top.json').read_text())  # racks only
        upper_src = [e for e in original['elements'] if e['from'][1] >= 16]
        lower_src = [e for e in original['elements'] if e['from'][1] < 16]
        assert len(model['elements']) == len(lower_src), bid
        assert len(top_model.get('elements', [])) == len(upper_src), bid
        assert max(e['to'][1] for e in model['elements']) <= 16.001, bid
        assert max(e['to'][1] for e in top_model['elements']) <= 16.001, bid
    else:
        assert len(model['elements']) == len(original['elements']), bid
    if bid in ('panrack', 'panrack_empty'):
        top_bs = json.loads((A / 'blockstates' / f'{bid}_top.json').read_text())['variants']
        assert set(top_bs) == {'yaw=' + str(y) for y in range(8)}, bid
        assert json.loads((D / 'loot_table/blocks' / f'{bid}_top.json').read_text())['pools'] == []
    raw = [v for e in model['elements'] for side in ('from', 'to') for v in e[side]]
    assert all(-16.000001 <= v <= 32.000001 for v in raw), bid
    for ref in model['textures'].values():
        if ref.startswith(NS + ':'):
            assert (A / 'textures' / (ref.split(':', 1)[1] + '.png')).is_file(), (bid, ref)
    pts = [p for e in model['elements'] if e.get('faces') for p in element_vertices(e)]
    bb = bounds(pts)
    assert abs(max(bb[i + 3] - bb[i] for i in range(3)) - entry['extent']) < .00001, bid
    variants = json.loads((A / 'blockstates' / f'{bid}.json').read_text())['variants']
    assert set(variants) == {'yaw=' + str(y) for y in range(8)}, bid
    total += len(variants)
    for v in variants.values():
        assert (A / 'models' / (v['model'].split(':', 1)[1] + '.json')).is_file()
    assert json.loads((A / 'models/item' / f'{bid}.json').read_text())['parent'] == NS + ':block/' + bid
    loot = json.loads((D / 'loot_table/blocks' / f'{bid}.json').read_text())
    assert loot['pools'][0]['entries'][0]['name'] == NS + ':' + bid
    tag = json.loads((ROOT / 'src/main/resources/data/mizunocraft/tags/block/decor_outputs' / f"{entry['category']}.json").read_text())
    assert not tag['replace'] and NS + ':' + bid in tag['values']
    for lang in ('en_us', 'ru_ru'):
        assert 'block.' + NS + '.' + bid in json.loads((A / 'lang' / f'{lang}.json').read_text())
java = (ROOT / 'src/main/java/com/personal/cocriotfood/GeneratedContent.java').read_text()
assert len(re.findall(r'CocriotFoodAddon\.register\(', java)) + len(re.findall(r'CocriotFoodAddon\.registerFrame\(', java)) == len(entries)
assert len(re.findall(r'ContentFrameBlock\.class', java)) == 0
# panrack_empty must be the content frame
assert 'registerFrame("panrack_empty"' in java
assert 'registerTop("panrack_empty_top"' in java and 'registerTop("panrack_top"' in java
assert 'registerPair("panrack_empty", "panrack_empty_top")' in java
print(f'KAYDICRAFT_CHECK_STYLE_OK: {len(entries)} blocks/items, {total} states, loot, langs, tags, catalog')
print('COCRIOTFOOD_CHECK_OK: blocks=%d states=%d content_frames=1' % (len(entries), total))

# Validate actual image encoding, chunk CRCs and compressed pixel data.
for png in (A / 'textures').rglob('*.png'):
    data = png.read_bytes()
    assert data.startswith(b'\x89PNG\r\n\x1a\n'), png
    offset = 8; compressed = b''; ended = False
    while offset < len(data):
        size = struct.unpack('>I', data[offset:offset + 4])[0]
        kind = data[offset + 4:offset + 8]
        payload = data[offset + 8:offset + 8 + size]
        crc = data[offset + 8 + size:offset + 12 + size]
        assert len(crc) == 4 and zlib.crc32(kind + payload) & 0xffffffff == struct.unpack('>I', crc)[0], png
        if kind == b'IDAT':
            compressed += payload
        offset += size + 12
        if kind == b'IEND':
            ended = True
            break
    assert ended and compressed and zlib.decompress(compressed), png
print('COCRIOTFOOD_PNG_OK:', len(list((A / 'textures').rglob('*.png'))), 'textures valid')
