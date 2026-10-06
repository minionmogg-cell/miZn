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
MAX_SOURCE = 256
TARGET = 128

def size(path):
    header = path.read_bytes()[:24]
    if header[:8] != b'\x89PNG\r\n\x1a\n': return (0, 0)
    return struct.unpack('>II', header[16:24])

def resize_png(path):
    width, height = size(path)
    if width <= MAX_SOURCE and height <= MAX_SOURCE: return None
    with tempfile.NamedTemporaryFile(suffix='.png', dir=path.parent, delete=False) as tmp:
        temporary = Path(tmp.name)
    try:
        # Many CIT animations are vertical strips of square frames. A
        # square crop preserves one complete frame without stretching it.
        frame = min(width, height)
        filters = f'crop={frame}:{frame}:0:0,scale={TARGET}:{TARGET}:flags=lanczos'
        subprocess.run(['ffmpeg', '-y', '-loglevel', 'error', '-i', str(path),
                        '-vf', filters, str(temporary)], check=True)
        temporary.replace(path)
        return (width, height)
    finally:
        temporary.unlink(missing_ok=True)

def main():
    resized = []
    for path in TEXTURES.rglob('*.png'):
        old = resize_png(path)
        if old: resized.append((str(path.relative_to(ROOT)), old, (TARGET, TARGET)))
    dimensions = [size(path) for path in TEXTURES.rglob('*.png')]
    area = sum(w * h for w, h in dimensions)
    if max((max(w, h) for w, h in dimensions), default=0) > 4096:
        raise SystemExit('Sprite exceeds the 4096 pixel atlas budget')
    if area > 4096 * 4096 // 2:
        raise SystemExit(f'Mod sprites use {area} pixels, more than half a 4096 square atlas')
    print(f'Resized {len(resized)} textures to {TARGET}x{TARGET}')
    print(f'Mod sprite area: {area:,} pixels, {area / (4096 * 4096):.1%} of a 4096x4096 atlas')
    for name, old, new in resized: print(f'  {name}: {old[0]}x{old[1]} -> {new[0]}x{new[1]}')

if __name__ == '__main__': main()
