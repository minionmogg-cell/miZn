from pathlib import Path
from PIL import Image,ImageDraw
ROOT=Path(__file__).resolve().parents[1]; A=ROOT/'src/main/resources/assets/mizunocraft'; OUT=A/'textures/block/workbench.png'; PRE=ROOT/'preview'
# palette sampled/derived from committed pack textures
sources=['textures/block/ghoulcraft_garden_oak_planks.png','textures/block/ghoulcraft_furniture_dark_oak_planks.png','textures/block/iron_skillet_0.png','textures/block/garden_breeze_led_string.png']
pal=[(181,124,65),(143,87,43),(104,57,31),(70,38,25),(201,151,83),(44,45,43),(116,120,116),(180,181,166),(94,96,91),(117,72,39),(84,48,29)]
im=Image.new('RGBA',(64,64),(0,0,0,0)); d=ImageDraw.Draw(im)
# Four-by-four 16px tiles: irregular wood, end grain, iron, rope and tool handles.
for tile,c in enumerate(pal):
 x=(tile%4)*16; y=(tile//4)*16
 d.rectangle((x,y,x+15,y+15),fill=c+(255,))
 dark=tuple(max(0,v-24) for v in c)+(255,); light=tuple(min(255,v+28) for v in c)+(255,)
 if tile < 5: # plank faces with uneven grain and edge wear
  for j in range(4):
   yy=y+2+j*4+(tile%2); pts=[]
   for xx in range(x,x+16,2): pts.append((xx,yy+((xx+tile*3+j)%3)-1))
   d.line(pts,fill=dark,width=1)
  d.line((x,y,x+15,y),fill=light,width=1); d.line((x,y+15,x+15,y+15),fill=dark,width=1)
  if tile in (1,2,4):
   d.ellipse((x+7,y+5,x+11,y+8),outline=dark); d.point((x+9,y+6),fill=light)
  if tile==0:
   for px,py in ((3,3),(12,11),(5,13)): d.point((x+px,y+py),fill=light)
 elif tile in (5,6,7,8): # iron/rope: highlight and separate handle shades
  d.rectangle((x+2,y+2,x+4,y+13),fill=light); d.line((x+5,y+3,x+13,y+3),fill=light)
  for yy in range(y+6,y+15,3): d.line((x+6,yy,x+14,yy),fill=dark)
 else:
  for j in range(3): d.line((x+2,y+3+j*4,x+13,y+2+j*4),fill=dark)
  d.rectangle((x+2,y+2,x+4,y+4),fill=light)
# nails and tool accents on dedicated tiles
d.point((49,1),fill=(245,220,140,255)); d.point((50,1),fill=(245,220,140,255))
d.rectangle((2,50,5,53),fill=(170,92,42,255)); d.rectangle((2,54,5,57),fill=(104,54,28,255))
# dark iron tile with visible gray highlights
d.rectangle((16,16,31,31),fill=(72,72,68,255)); d.rectangle((18,18,20,29),fill=(126,128,120,255)); d.line((22,19,29,19),fill=(101,103,98,255))
# yellow glass tile for lantern panels
x,y=48,32
d.rectangle((x,y,x+15,y+15),fill=(210,170,62,255)); d.rectangle((x+2,y+2,x+13,y+13),fill=(248,214,102,255)); d.rectangle((x+4,y+3,x+6,y+12),fill=(255,238,155,255)); d.rectangle((x+8,y+3,x+10,y+12),fill=(222,177,55,255))
im.save(OUT)
# Minecraft model UVs address one sprite; export atlas tiles as proper sprites too.
for name, box in {'light':(0,0,16,16),'dark':(16,0,32,16),'iron':(16,16,32,32),'handle':(16,16,32,32),'glass':(48,32,64,48)}.items():
 im.crop(box).save(A/f'textures/block/workbench_{name}.png')
# atlas enlargement
im.resize((512,512),Image.Resampling.NEAREST).save(PRE/'workbench_atlas_8x.png')
print('palette sources:',', '.join(sources)); print(OUT)
# Exact 20-element workbench model specified in NOTES/request.
import json, math
p=A/'models/block/decor_workbench.json'; m=json.loads(p.read_text())
m['textures']={'light':'mizunocraft:block/workbench_light','dark':'mizunocraft:block/workbench_dark','iron':'mizunocraft:block/workbench_iron','handle':'mizunocraft:block/workbench_handle','glass':'mizunocraft:block/workbench_glass','particle':'mizunocraft:block/workbench_light'}
UV={k:[0,0,16,16] for k in ('light','dark','iron','handle','glass')}
def cube(a,b,t):
 return {'from':list(a),'to':list(b),'faces':{s:{'texture':'#'+t,'uv':UV[t]} for s in ('up','down','north','south','east','west')}}
m['elements']=[
 cube((-8,13,1),(24,16,15),'light'), cube((-6,0,3),(-3,13,13),'dark'), cube((-7,0,2),(-2,2,14),'dark'),
 cube((12,0,2),(22,13,14),'dark'), cube((13,8,1),(21,12,2),'light'), cube((13,3,1),(21,7,2),'light'),
 cube((16,9.5,0),(18,10.5,1),'iron'), cube((16,4.5,0),(18,5.5,1),'iron'), cube((-3,4,6),(12,6,10),'dark'),
 cube((-3,2,3),(12,3,13),'light'), cube((0,3,5),(5,7,10),'handle'), cube((7,3,6),(10,6,9),'glass'),
 cube((-8,10,-3),(-4,16,1),'light'), cube((-7,12,-6),(-6,13,-3),'iron'), cube((-9,12,-7),(-3,13,-6),'iron'),
 cube((-8,16,14),(24,28,16),'dark'), cube((-8,26,13),(24,27.5,14),'iron'),
 cube((-5,18,13),(2,25,14),'iron'), cube((-6,21,13),(-4.5,25,14.5),'handle'),
 cube((6,19,13),(7,25,14),'iron'), cube((8.5,19,13),(9.5,25,14),'iron'), cube((11,19,13),(12,25,14),'iron'),
 cube((15,21,13),(16,26,14),'handle'), cube((13.5,24.5,13),(17.5,26,14.5),'iron'),
 cube((-4,16,5),(2,17.5,11),'handle'), cube((8,16,3),(18,18,8),'light'), cube((20,16,9),(22,18.5,11),'glass')]
def hide_internal_faces(elements):
 axes={'west':(0,'from'),'east':(0,'to'),'down':(1,'from'),'up':(1,'to'),'north':(2,'from'),'south':(2,'to')}
 for e in elements:
  for face,(axis,edge) in axes.items():
   coord=e[edge][axis]; other=[i for i in range(3) if i!=axis]
   if any(n is not e and coord in (n['from'][axis],n['to'][axis]) and all(n['from'][i] <= e['from'][i] and n['to'][i] >= e['to'][i] for i in other) for n in elements): e['faces'].pop(face,None)

hide_internal_faces(m['elements'])
p.write_text(json.dumps(m,indent=2)+'\n')
# Textured previews: each projected face is filled from the actual atlas tile.
from PIL import Image,ImageDraw,ImageFont
atlas=Image.open(OUT).convert('RGBA')
def textured_poly(canvas, pts, tile):
 mask=Image.new('L',canvas.size,0); md=ImageDraw.Draw(mask); md.polygon(pts,fill=255)
 x0=int(min(x for x,y in pts)); x1=int(max(x for x,y in pts)); y0=int(min(y for x,y in pts)); y1=int(max(y for x,y in pts))
 if x1<=x0 or y1<=y0:return
 u,v=tile[:2]; crop=atlas.crop((u,v,u+16,v+16)).resize((x1-x0+1,y1-y0+1),Image.Resampling.NEAREST)
 layer=Image.new('RGBA',canvas.size,(0,0,0,0)); layer.paste(crop,(x0,y0)); canvas.alpha_composite(Image.composite(layer,Image.new('RGBA',canvas.size),mask))
def iso(angle):
 canvas=Image.new('RGBA',(384,384),(24,27,30,255)); draw=ImageDraw.Draw(canvas); ca,sa=math.cos(angle),math.sin(angle)
 def proj(p):
  x,y,z=p; qx=ca*x-sa*z; qz=sa*x+ca*z; return (int(qx*8+192),int(260-y*8-qz*4),qz)
 faces=[]
 for e in m['elements']:
  x1,y1,z1=e['from'];x2,y2,z2=e['to']; vs=[(x,y,z) for x in (x1,x2) for y in (y1,y2) for z in (z1,z2)]; I=lambda x,y,z:x*4+y*2+z
  specs=[([I(0,1,0),I(1,1,0),I(1,1,1),I(0,1,1)],e['faces'].get('up')),([I(0,0,1),I(1,0,1),I(1,0,0),I(0,0,0)],e['faces'].get('down')),([I(0,0,0),I(1,0,0),I(1,1,0),I(0,1,0)],e['faces'].get('north')),([I(1,0,1),I(0,0,1),I(0,1,1),I(1,1,1)],e['faces'].get('south')),([I(0,0,1),I(0,1,1),I(0,1,0),I(0,0,0)],e['faces'].get('west')),([I(1,0,0),I(1,1,0),I(1,1,1),I(1,0,1)],e['faces'].get('east'))]
  for ids,f in specs:
   if not f: continue
   ps=[proj(vs[i]) for i in ids]; faces.append((sum(proj(vs[i])[2] for i in ids)/4,[(p[0],p[1]) for p in ps],UV[f['texture'][1:]]))
 for _,pts,tile in sorted(faces,key=lambda a:a[0]): textured_poly(canvas,pts,tile); draw.line(pts+[pts[0]],fill=(230,180,92),width=1)
 return canvas
prev=Image.new('RGBA',(768,768),(18,20,22,255))
for i,a in enumerate((math.radians(35),math.radians(125),math.radians(215),math.radians(305))):prev.paste(iso(a),(i%2*384,i//2*384))
prev.save(PRE/'workbench_model_iso_texture_4view.png')
def orth(kind):
 canvas=Image.new('RGBA',(512,512),(24,27,30,255));d=ImageDraw.Draw(canvas)
 scale=11; ox=120; oy=400
 for e in m['elements']:
  x1,y1,z1=e['from'];x2,y2,z2=e['to']
  if kind=='front': poly=[(ox+x1*scale,oy-y1*scale),(ox+x2*scale,oy-y1*scale),(ox+x2*scale,oy-y2*scale),(ox+x1*scale,oy-y2*scale)]
  else: poly=[(ox+x1*scale,oy-z1*scale),(ox+x2*scale,oy-z1*scale),(ox+x2*scale,oy-z2*scale),(ox+x1*scale,oy-z2*scale)]
  f=e['faces'].get('north' if kind=='front' else 'up')
  if f: textured_poly(canvas,poly,UV[f['texture'][1:]]);d.line(poly+[poly[0]],fill=(230,180,92),width=1)
 d.text((20,20),'X →' if kind=='front' else 'X →',fill='white');d.text((20,40),'Y ↑' if kind=='front' else 'Z ↑',fill='white')
 return canvas
orth('front').save(PRE/'workbench_model_front_axes.png');orth('top').save(PRE/'workbench_model_top_axes.png')
