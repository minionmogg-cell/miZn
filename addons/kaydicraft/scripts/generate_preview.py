import json, math
from pathlib import Path
ROOT=Path(__file__).resolve().parents[1]; A=ROOT/'src/main/resources/assets/kaydicraft/models/source'; OUT=ROOT/'preview/kaydicraft_geometry_preview.svg'
ids=[('narrowshutters / bot','narrowshutters_oak_narrowshutterbot_oak',0),('narrowshutters / small (Y-16)','narrowshutters_oak_narrowshuttersmall_oak',-16),('narrowshutters / full','narrowshutters_oak_narrowshutter_oak',0),('shutters / left (обычная)','shutters_left_oak_l_shutters',-16),('shutters / right (обычная)','shutters_right_oak_r_shutters',-16)]
def boxes(n):
 d=json.loads((A/(n+'.json')).read_text());return [(e['from'],e['to']) for e in d.get('elements',[]) if e.get('faces')]
def proj(b,ang,cx,cy,scale):
 a=math.radians(-ang);c=math.cos(a);s=math.sin(a); pts=[]
 for x in (b[0][0],b[1][0]):
  for z in (b[0][2],b[1][2]):
   X=c*(x-8)-s*(z-8)+8; Z=s*(x-8)+c*(z-8)+8
   pts.append((cx+X*scale,cy+(16-(b[0][1] if len(pts)<4 else b[1][1]))*scale))
 return pts
W,H=1280,1120; parts=[f'<svg xmlns="http://www.w3.org/2000/svg" width="{W}" height="{H}" viewBox="0 0 {W} {H}"><rect width="100%" height="100%" fill="#171a20"/><style>text{{font-family:sans-serif;fill:#eee}} .wall{{fill:#252b33;stroke:#58616d;stroke-width:1}} .cell{{stroke:#dcb478;stroke-width:2;fill:none}} .box{{fill:#bd8759;fill-opacity:.72;stroke:#f0c48c;stroke-width:1}}</style><text x="32" y="38" font-size="24">Kaydicraft shutters — source-pack 1.4.5 geometry</text><text x="32" y="60" font-size="13">Each row: one source model at yaw 0/90/180/270; small/ordinary shifted Y -16</text>']
for r,(label,n,yoff) in enumerate(ids):
 y0=70+r*205; parts.append(f'<text x="32" y="{y0+28}" font-size="18">{label} — {n}.json</text>')
 for col,ang in enumerate((0,90,180,270)):
  cx=230+col*250;cy=y0+100;parts.append(f'<text x="{cx-20}" y="{y0+52}" font-size="14">yaw {ang}</text><rect class="wall" x="{cx-82}" y="{cy-82}" width="164" height="164"/><rect class="cell" x="{cx-82}" y="{cy-82}" width="80" height="80"/><text x="{cx-78}" y="{cy-68}" font-size="10" fill="#dcb478">0..16</text>')
  for b in boxes(n):
   # draw projected X/Y face; Z rotation changes X extent and keeps Y exact
   a=math.radians(-ang);c=math.cos(a);s=math.sin(a); xs=[]
   for x in (b[0][0],b[1][0]):
    for z in (b[0][2],b[1][2]): xs.append(c*(x-8)-s*(z-8)+8)
   x1,x2=min(xs),max(xs); y1=16-(b[1][1]+yoff); y2=16-(b[0][1]+yoff)
   parts.append(f'<rect class="box" x="{cx-82+x1*5}" y="{cy-82+y1*5}" width="{max(1,(x2-x1)*5)}" height="{max(1,(y2-y1)*5)}"/>')
parts.append('</svg>');OUT.parent.mkdir(exist_ok=True);OUT.write_text(''.join(parts));print(OUT)
# Also emit a lightweight PNG for environments that cannot render SVG.
import struct,zlib
png=OUT.with_suffix('.png'); scale=5; pw,ph=W,H; pix=[bytearray([23,26,32])*pw for _ in range(ph)]
def rect(x,y,w,h,color):
 x0=max(0,int(x));y0=max(0,int(y));x1=min(pw,int(x+w));y1=min(ph,int(y+h))
 for yy in range(y0,y1):
  row=pix[yy]
  for xx in range(x0,x1): row[xx*3:xx*3+3]=bytes(color)
def linebox(x,y,w,h,color=(220,180,120)):
 rect(x,y,w,2,color);rect(x,y+h-2,w,2,color);rect(x,y,2,h,color);rect(x+w-2,y,2,h,color)
def poly(points,color):
 # scanline fill for the small wall-depth polygons
 miny=max(0,int(min(y for x,y in points))); maxy=min(ph-1,int(max(y for x,y in points)))
 for yy in range(miny,maxy+1):
  xs=[]
  for (x1,y1),(x2,y2) in zip(points,points[1:]+points[:1]):
   if (y1<=yy<y2) or (y2<=yy<y1): xs.append(x1+(yy-y1)*(x2-x1)/(y2-y1))
  xs.sort()
  for i in range(0,len(xs)-1,2): rect(xs[i],yy,xs[i+1]-xs[i]+1,1,color)
for r,(label,n,yoff) in enumerate(ids):
 y0=70+r*205
 for col,ang in enumerate((0,90,180,270)):
  cx=230+col*250;cy=y0+100
  # wall cube behind the assembly: front face plus a shallow top and side
  rect(cx-82,cy-82,164,164,(38,43,51))
  poly([(cx-82,cy-82),(cx-68,cy-94),(cx+96,cy-94),(cx+82,cy-82)],(50,57,67))
  poly([(cx+82,cy-82),(cx+96,cy-94),(cx+96,cy+70),(cx+82,cy+82)],(30,35,42))
  linebox(cx-82,cy-82,164,164,(88,97,109))
  # explicit 0..16 cell outline (16 blocks at 5 px/block)
  linebox(cx-82,cy-82,80,80,(220,180,120))
  for b in boxes(n):
   a=math.radians(-ang);c=math.cos(a);s=math.sin(a);xs=[]
   for x in (b[0][0],b[1][0]):
    for z in (b[0][2],b[1][2]):xs.append(c*(x-8)-s*(z-8)+8)
   x1,x2=min(xs),max(xs);y1=16-(b[1][1]+yoff);y2=16-(b[0][1]+yoff);rect(cx-82+x1*5,cy-82+y1*5,max(1,(x2-x1)*5),max(1,(y2-y1)*5),(189,135,89))
def chunk(t,d): return struct.pack('>I',len(d))+t+d+struct.pack('>I',zlib.crc32(t+d)&0xffffffff)
raw=b''.join(b'\x00'+bytes(row) for row in pix);png.write_bytes(b'\x89PNG\r\n\x1a\n'+chunk(b'IHDR',struct.pack('>IIBBBBB',pw,ph,8,2,0,0,0))+chunk(b'IDAT',zlib.compress(raw,6))+chunk(b'IEND',b''));print(png)
