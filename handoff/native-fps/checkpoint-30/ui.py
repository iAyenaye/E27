import time,sys
from PIL import ImageGrab,Image,ImageDraw
from pathlib import Path
sys.path.insert(0, str(Path(__file__).resolve().parents[1] / "checkpoint-27"))
from uitest import key,click,X,d,C

X.XDefaultRootWindow.argtypes=[C.c_void_p]; X.XDefaultRootWindow.restype=C.c_ulong
X.XQueryTree.argtypes=[C.c_void_p,C.c_ulong,C.POINTER(C.c_ulong),C.POINTER(C.c_ulong),C.POINTER(C.POINTER(C.c_ulong)),C.POINTER(C.c_uint)]
X.XFetchName.argtypes=[C.c_void_p,C.c_ulong,C.POINTER(C.c_char_p)]
X.XFree.argtypes=[C.c_void_p]
X.XSetInputFocus.argtypes=[C.c_void_p,C.c_ulong,C.c_int,C.c_ulong]
root=X.XDefaultRootWindow(d)

def focus():
 r,p,c,n=C.c_ulong(),C.c_ulong(),C.POINTER(C.c_ulong)(),C.c_uint()
 X.XQueryTree(d,root,C.byref(r),C.byref(p),C.byref(c),C.byref(n))
 for i in range(n.value-1,-1,-1):
  s=C.c_char_p()
  if X.XFetchName(d,c[i],C.byref(s)):
   label=s.value; X.XFree(s)
   print('window',i,label,flush=True)
   if label.startswith(b'KEmu') and b'eFootball' in label:
    X.XSetInputFocus(d,c[i],1,0); X.XFlush(d); break
 if c: X.XFree(c)

shots=[]
def cap(label):
 im=ImageGrab.grab(xdisplay=':99').convert('RGB'); print('capture',label,flush=True)
 shots.append((label,im.crop((220,75,805,700))))
def save(path):
 w,h=585,650
 im=Image.new('RGB',(w*3,h*((len(shots)+2)//3)), '#222222'); dr=ImageDraw.Draw(im)
 for n,(label,shot) in enumerate(shots):
  x,y=n%3*w,n//3*h; im.paste(shot,(x,y+25)); dr.text((x+8,y+5),label,fill='white')
 im.save(path)

def press(n,t=.75,hold=.13):
 key(n,hold); time.sleep(t)

