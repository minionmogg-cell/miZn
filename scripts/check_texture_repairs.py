"""Check recovered frames against private-source pixel hashes, without Pillow in CI."""
import hashlib,json,struct,zlib
from pathlib import Path
ROOT=Path(__file__).resolve().parents[1];A=ROOT/'src/main/resources/assets/mizunocraft'
def rgba_png(path):
 data=path.read_bytes();pos=8;compressed=b''
 while pos<len(data):
  length=struct.unpack('>I',data[pos:pos+4])[0];kind=data[pos+4:pos+8];chunk=data[pos+8:pos+8+length];pos+=12+length
  if kind==b'IHDR':w,h,depth,color,_,_,interlace=struct.unpack('>IIBBBBB',chunk);assert (depth,color,interlace)==(8,6,0)
  elif kind==b'IDAT':compressed+=chunk
 raw=zlib.decompress(compressed);stride=w*4;previous=bytearray(stride);rows=[];offset=0
 for _ in range(h):
  mode=raw[offset];offset+=1;row=bytearray(raw[offset:offset+stride]);offset+=stride
  for i in range(stride):
   left=row[i-4] if i>=4 else 0;up=previous[i];diagonal=previous[i-4] if i>=4 else 0
   if mode==1:row[i]=(row[i]+left)&255
   elif mode==2:row[i]=(row[i]+up)&255
   elif mode==3:row[i]=(row[i]+((left+up)//2))&255
   elif mode==4:
    p=left+up-diagonal;pa,pb,pc=abs(p-left),abs(p-up),abs(p-diagonal)
    row[i]=(row[i]+(left if pa<=pb and pa<=pc else up if pb<=pc else diagonal))&255
   else:assert mode==0
  rows.append(bytes(row));previous=row
 return w,h,b''.join(rows)
report=json.loads((ROOT/'texture_repair_report.json').read_text());checked=0
for name,tex in [('ghoulcraft_furniture_fireplace_dark_plain','fireplace_dark_1'),('ghoulcraft_furniture_fp_brown_plain','fp_brown_1'),('ghoulcraft_furniture_fireplace_white_plain','fp_white_p_1')]:
 path=A/'textures/block'/('ghoulcraft_furniture_'+tex+'.png');w,h,pixels=rgba_png(path);assert (w,h)==(256,4096)
 hashes=[hashlib.sha256(pixels[i*256*256*4:(i+1)*256*256*4]).hexdigest() for i in range(16)]
 assert hashes==report[name]['frames_pixel_sha256'],name
 assert len(set(hashes))>1,name+' is static'
 metadata=json.loads(path.with_name(path.name+'.mcmeta').read_text())['animation'];indices={i if isinstance(i,int) else i['index'] for i in metadata['frames']};assert indices==set(range(16))
 model=json.loads((A/'models/block'/(name+'.json')).read_text());assert len(model['elements'])==31
 checked+=16
for name,d in report.items():
 model=json.loads((A/'models/block'/(name+'.json')).read_text())
 assert all(f['texture']!='#missing' for e in model.get('elements',[]) for f in e.get('faces',{}).values()),name
 diagonal=json.loads((A/'models/block'/(name+'_y45.json')).read_text());assert diagonal.get('parent')=='mizunocraft:block/'+name and 'matrix' in diagonal.get('transform',{}),name
print(f'Verified {checked} lossless animated frames, {len(report)} repaired models; missing placeholder faces: 0')
