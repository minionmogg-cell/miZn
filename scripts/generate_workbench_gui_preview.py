from pathlib import Path
from PIL import Image, ImageDraw
ROOT=Path(__file__).resolve().parents[1]
OUT=ROOT/'src/main/resources/assets/mizunocraft/textures/gui/decor_workbench.png'
PRE=ROOT/'preview/decor_workbench_screen.png'
W,H=270,232
wood=(126,82,48); wood_hi=(174,123,73); wood_dark=(73,43,30); panel=(43,35,31); slot=(91,72,57); gold=(231,183,73); cream=(232,216,178); ink=(36,25,20); muted=(152,128,99)
im=Image.new('RGBA',(W,H),wood_dark+(255,)); d=ImageDraw.Draw(im)
# thick frame and inset dark panel
d.rectangle((0,0,W-1,H-1),fill=wood_dark+(255,),outline=wood_hi+(255,))
d.rectangle((4,4,W-5,H-5),fill=wood+(255,),outline=wood_hi+(255,))
d.rectangle((7,7,W-8,H-8),fill=panel+(255,),outline=wood_dark+(255,))
# header/search
d.rectangle((10,10,91,27),fill=wood_dark+(255,)); d.rectangle((96,10,262,26),fill=(54,44,38,255),outline=wood_hi+(255,))
# tabs wooden plaques
for i in range(10):
 x=8+(i%5)*51; y=27+(i//5)*25
 d.rounded_rectangle((x,y,x+49,y+22),radius=3,fill=(145,94,52,255),outline=wood_hi+(255,))
 if i==0:d.rectangle((x+1,y+1,x+48,y+20),outline=gold+(255,))
# recipe panel and cells
d.rectangle((63,76,236,132),fill=(34,28,25,255),outline=wood+(255,))
for i in range(14):
 x=66+(i%7)*24; y=80+(i//7)*24
 d.rectangle((x,y,x+22,y+22),fill=(101,78,58,255),outline=(180,146,99,255))
 if i==0:d.rectangle((x,y,x+22,y+22),outline=gold+(255,),width=2)
# input/output slots
d.rectangle((14,90,37,113),fill=slot+(255,),outline=cream+(255,)); d.rectangle((14,118,37,141),fill=slot+(255,),outline=cream+(255,))
# arrows and price
d.line((45,102,58,102),fill=gold+(255,),width=2); d.polygon([(58,102),(53,98),(53,106)],fill=gold+(255,))
d.rectangle((177,136,234,151),fill=wood_dark+(255,),outline=wood_hi+(255,))
# inventory
d.rectangle((49,144,219,225),fill=(61,48,39,255),outline=wood+(255,))
for yy in (147,165,183,205):
 for xx in range(53,215,18): d.rectangle((xx,yy,xx+15,yy+15),outline=(100,79,61,255))
# Game texture is a compact square sprite; the screen restores the 270x232 aspect.
im.save(OUT)
# Native background preview, without debugging overlays.
im.resize((810,696),Image.Resampling.NEAREST).save(PRE)
print(OUT, PRE)
