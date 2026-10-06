"""Draw the simple 16-pixel rotation key without image dependencies."""
from pathlib import Path
import struct
import zlib

ROOT = Path(__file__).resolve().parents[1]
OUTPUT = ROOT / 'src/main/resources/assets/mizunocraft/textures/item/rotation_key.png'
SIZE = 16
pixels = [[(0, 0, 0, 0) for _ in range(SIZE)] for _ in range(SIZE)]
dark = (117, 76, 27, 255)
gold = (220, 169, 54, 255)
light = (255, 228, 117, 255)

for y in range(2, 9):
    for x in range(2, 9):
        distance = (x - 5) ** 2 + (y - 5) ** 2
        if 5 <= distance <= 12:
            pixels[y][x] = dark if x >= 7 or y >= 7 else gold
            if y <= 4 and x <= 6:
                pixels[y][x] = light
for x, y in ((8, 8), (9, 9), (10, 10), (11, 11), (12, 12), (13, 13),
             (10, 11), (11, 12), (12, 13), (11, 10), (12, 11), (13, 12)):
    pixels[y][x] = gold if (x + y) % 2 else dark

raw = b''.join(b'\x00' + b''.join(bytes(pixel) for pixel in row) for row in pixels)

def chunk(kind, content):
    return struct.pack('>I', len(content)) + kind + content + struct.pack('>I', zlib.crc32(kind + content))

png = b'\x89PNG\r\n\x1a\n'
png += chunk(b'IHDR', struct.pack('>IIBBBBB', SIZE, SIZE, 8, 6, 0, 0, 0))
png += chunk(b'IDAT', zlib.compress(raw))
png += chunk(b'IEND', b'')
OUTPUT.parent.mkdir(parents=True, exist_ok=True)
OUTPUT.write_bytes(png)
print(OUTPUT.relative_to(ROOT))
