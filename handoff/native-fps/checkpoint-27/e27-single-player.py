"""Scratch E27 menu navigation probe; not a live-match or replay test."""
import ctypes as C
import os
import time

if os.environ.get('DISPLAY') != ':99':
    raise SystemExit('Run only on the dedicated local E27 Xvfb display :99')

from uitest import X, d, click, key, snap

W = C.c_ulong
P = C.c_void_p
I = C.c_int
X.XDefaultRootWindow.argtypes = [P]
X.XDefaultRootWindow.restype = W
X.XQueryTree.argtypes = [P, W, C.POINTER(W), C.POINTER(W), C.POINTER(C.POINTER(W)), C.POINTER(C.c_uint)]
X.XFetchName.argtypes = [P, W, C.POINTER(C.c_char_p)]
X.XSetInputFocus.argtypes = [P, W, I, W]
X.XGetGeometry.argtypes = [P, W, C.POINTER(W), C.POINTER(I), C.POINTER(I)] + [C.POINTER(C.c_uint)] * 4
X.XFree.argtypes = [P]

def game_window():
    root = X.XDefaultRootWindow(d)
    children = C.POINTER(W)()
    count = C.c_uint()
    a, b = W(), W()
    if not X.XQueryTree(d, root, C.byref(a), C.byref(b), C.byref(children), C.byref(count)):
        raise RuntimeError('Cannot list X11 windows')
    try:
        for w in reversed(children[:count.value]):
            title = C.c_char_p()
            if not X.XFetchName(d, w, C.byref(title)):
                continue
            try:
                title_bytes = title.value or b''
            finally:
                X.XFree(title)
            pos = [I(), I()]
            size = [C.c_uint() for _ in range(4)]
            if X.XGetGeometry(d, w, C.byref(a), *[C.byref(v) for v in pos + size]):
                if b'KEmu' in title_bytes and b'eFootball' in title_bytes and size[0].value >= 230 and size[1].value >= 300:
                    return w
    finally:
        if children:
            X.XFree(children)
    raise RuntimeError('E27 game window not found; check the setup dialog and Xvfb layout')

if __name__ == '__main__':
    time.sleep(5)
    click(673, 550)
    time.sleep(7)
    X.XSetInputFocus(d, game_window(), 1, 0)
    X.XFlush(d)
    click(502, 356)
    time.sleep(2)
    for name in '5 5 5 F1 5 5 5 5'.split():
        key(name)
        time.sleep(1.5)
    time.sleep(5)
    for i, name in enumerate('F2 5 5 5 5 5 5 F2'.split()):
        key(name)
        time.sleep(1.5 if i < 5 else 3)
        snap(f'q{i}')
