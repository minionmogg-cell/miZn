#!/usr/bin/env python3
"""Keep imported PNGs from forcing a giant vanilla blocks atlas.

NeoForge JSON block models use the vanilla blocks atlas. Custom atlas JSON
files cannot redirect those models without a custom baked model renderer, so
the safe solution is to bound source images before Minecraft sees them.
"""
from pathlib import Path
import struct, subprocess, tempfile

ROOT = Path(__file__).resolve().parents[1]
TEXTURES = ROOT / 'src/main/resources/assets/mizunocraft/textures'
ALLOWED_SIZES = (16, 32, 64, 128)

def size(path):
    header = path.read_bytes()[:24]
    if header[:8] != b'\x89PNG\r\n\x1a\n': return (0, 0)
    return struct.unpack('>II', header[16:24])

def resize_png(path):
    width, height = size(path)
    if (width, height) in {(side, side) for side in ALLOWED_SIZES}: return None
    vertical_strip = height >= width * 3 and height % width == 0
    horizontal_strip = width >= height * 3 and width % height == 0
    frame = min(width, height)
    needed = frame if (vertical_strip or horizontal_strip) and max(width, height) <= 128 else max(width, height)
    target = next((side for side in ALLOWED_SIZES if needed <= side), 128)
    with tempfile.NamedTemporaryFile(suffix='.png', dir=path.parent, delete=False) as tmp:
        temporary = Path(tmp.name)
    try:
        # A CIT animation strip is a row/column of square frames. Use one
        # complete frame; otherwise preserve the image with transparent pad.
        if vertical_strip or horizontal_strip:
            filters = f'crop={frame}:{frame}:0:0,scale={target}:{target}:flags=lanczos'
        else:
            filters = (f'scale={target}:{target}:force_original_aspect_ratio=decrease:flags=lanczos,'
                       f'pad={target}:{target}:(ow-iw)/2:(oh-ih)/2:color=0x00000000')
        subprocess.run(['ffmpeg', '-y', '-loglevel', 'error', '-i', str(path),
                        '-vf', filters, str(temporary)], check=True)
        temporary.replace(path)
        return (width, height), target
    finally:
        temporary.unlink(missing_ok=True)

def main():
    resized = []
    for path in TEXTURES.rglob('*.png'):
        result = resize_png(path)
        if result:
            old, target = result
            resized.append((str(path.relative_to(ROOT)), old, (target, target)))
    dimensions = [size(path) for path in TEXTURES.rglob('*.png')]
    area = sum(w * h for w, h in dimensions)
    if any((w, h) not in {(side, side) for side in ALLOWED_SIZES} for w, h in dimensions):
        raise SystemExit('Every mod texture must be a square power-of-two PNG of 16, 32, 64 or 128 pixels')
    if area > 4096 * 4096 // 2:
        raise SystemExit(f'Mod sprites use {area} pixels, more than half a 4096 square atlas')
    print(f'Normalized {len(resized)} textures to square power-of-two sizes')
    print(f'Mod sprite area: {area:,} pixels, {area / (4096 * 4096):.1%} of a 4096x4096 atlas')
    for name, old, new in resized: print(f'  {name}: {old[0]}x{old[1]} -> {new[0]}x{new[1]}')

if __name__ == '__main__': main()
