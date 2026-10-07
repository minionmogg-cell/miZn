"""Draw a recognisable steel open-ended wrench in the existing pixel icon system."""
from pathlib import Path
import struct,zlib
ROOT=Path(__file__).resolve().parents[1];OUT=ROOT/'src/main/resources/assets/mizunocraft/textures/item/rotation_key.png';SIZE=32
pixels=[[(0,0,0,0) for _ in range(SIZE)] for _ in range(SIZE)]
outline=(38,46,54,255);steel=(153,176,184,255);shade=(87,112,124,255);light=(225,237,231,255);wood=(144,85,43,255);woodlight=(200,132,62,255)
def polygon(points,color):
 for y in range(SIZE):
  for x in range(SIZE):
   inside=False;j=len(points)-1
   for i,p in enumerate(points):
    q=points[j]
    if (p[1]>y+.5)!=(q[1]>y+.5) and x+.5<(q[0]-p[0])*(y+.5-p[1])/(q[1]-p[1])+p[0]:inside=not inside
    j=i
   if inside:pixels[y][x]=color
polygon([(9,10),(13,9),(28,24),(29,27),(26,30),(23,29),(8,14)],outline)
polygon([(11,11),(13,11),(26,24),(27,27),(25,28),(23,27),(10,14)],steel)
polygon([(15,17),(18,15),(27,24),(28,27),(25,29),(22,27)],outline)
polygon([(16,18),(18,17),(25,24),(26,27),(24,27)],wood)
polygon([(17,18),(18,18),(25,25),(24,26)],woodlight)
polygon([(1,5),(3,2),(8,6),(10,4),(8,0),(12,1),(16,5),(16,10),(13,14),(8,16),(3,13),(0,9)],outline)
polygon([(2,6),(3,4),(7,8),(10,8),(12,5),(10,2),(12,3),(14,6),(14,10),(11,13),(8,14),(4,11),(2,9)],steel)
polygon([(3,6),(7,10),(11,10),(14,7),(14,10),(11,13),(8,14),(4,11),(2,9)],shade)
polygon([(3,4),(7,8),(10,8),(12,5),(13,6),(11,9),(7,9),(3,5)],light)
# Hole in the handle's steel cap.
for y in range(25,28):
 for x in range(25,28):
  if (x-26)**2+(y-26)**2<=1:pixels[y][x]=outline
raw=b''.join(b'\0'+b''.join(bytes(p) for p in row) for row in pixels)
def chunk(kind,data):return struct.pack('>I',len(data))+kind+data+struct.pack('>I',zlib.crc32(kind+data))
OUT.write_bytes(b'\x89PNG\r\n\x1a\n'+chunk(b'IHDR',struct.pack('>IIBBBBB',SIZE,SIZE,8,6,0,0,0))+chunk(b'IDAT',zlib.compress(raw))+chunk(b'IEND',b''))
print(OUT.relative_to(ROOT))
