"""Local Xvfb input/capture helper for the E27 menu probe."""
import ctypes as C
import time
from PIL import ImageGrab

X = C.CDLL('libX11.so.6')
T = C.CDLL('libXtst.so.6')
X.XOpenDisplay.argtypes = [C.c_char_p]
X.XOpenDisplay.restype = C.c_void_p
d = X.XOpenDisplay(None)
if not d:
    raise RuntimeError('Cannot open DISPLAY; start the local Xvfb session first')
X.XFlush.argtypes = [C.c_void_p]
X.XStringToKeysym.argtypes = [C.c_char_p]
X.XStringToKeysym.restype = C.c_ulong
X.XKeysymToKeycode.argtypes = [C.c_void_p, C.c_ulong]
X.XKeysymToKeycode.restype = C.c_uint
T.XTestFakeKeyEvent.argtypes = [C.c_void_p, C.c_uint, C.c_int, C.c_ulong]
T.XTestFakeButtonEvent.argtypes = T.XTestFakeKeyEvent.argtypes
T.XTestFakeMotionEvent.argtypes = [C.c_void_p, C.c_int, C.c_int, C.c_int, C.c_ulong]

def key(name, hold=.22):
    code = X.XKeysymToKeycode(d, X.XStringToKeysym(name.encode()))
    if not code:
        raise ValueError(name)
    T.XTestFakeKeyEvent(d, code, 1, 0)
    X.XFlush(d)
    time.sleep(hold)
    T.XTestFakeKeyEvent(d, code, 0, 0)
    X.XFlush(d)

def click(x, y):
    T.XTestFakeMotionEvent(d, 0, x, y, 0)
    T.XTestFakeButtonEvent(d, 1, 1, 0)
    T.XTestFakeButtonEvent(d, 1, 0, 0)
    X.XFlush(d)

def snap(name):
    ImageGrab.grab(xdisplay=':99').save('/tmp/' + name + '.png')
