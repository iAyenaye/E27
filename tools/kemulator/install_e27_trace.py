#!/usr/bin/env python3
"""Prepare an opt-in E27 trace build in a clean, pinned KEmulator source checkout."""
import argparse
import hashlib
from pathlib import Path
import subprocess

PIN = 'f4c081e47801dd8dbedaf0e081fa7433dee88fe3'
BASE = Path('src/main/emulator')
HOOK = Path(__file__).with_name('E27Trace.java')


def replace(text, old, new):
    if text.count(old) != 1:
        raise ValueError('expected one source anchor: ' + repr(old[:120]))
    return text.replace(old, new, 1)


def prepare(root):
    def read(name):
        return (root / BASE / name).read_text(encoding='utf-8')

    dest = BASE / 'custom/E27Trace.java'
    if (root / dest).exists():
        raise ValueError(f'existing {dest}; use a clean checkout')

    name = 'custom/CustomClassLoader.java'
    loader = replace(read(name),
        '\t\t\tfinal ClassReader classReader = new ClassReader(inputStream);',
        '\t\t\tbyte[] e27Bytes = null;\n'
        '\t\t\tif ("f".equals(s) && E27Trace.enabled()) {\n'
        '\t\t\t\ttry (InputStream in = inputStream; java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream()) {\n'
        '\t\t\t\t\tbyte[] chunk = new byte[8192];\n'
        '\t\t\t\t\tfor (int n; (n = in.read(chunk)) != -1;) out.write(chunk, 0, n);\n'
        '\t\t\t\t\te27Bytes = out.toByteArray();\n'
        '\t\t\t\t}\n'
        '\t\t\t\tinputStream = new java.io.ByteArrayInputStream(e27Bytes);\n'
        '\t\t\t}\n'
        '\t\t\tfinal ClassReader classReader = new ClassReader(inputStream);')
    loader = replace(loader, 'classReader.accept(new CustomClassAdapter(classWriter, s),',
        'ClassVisitor visitor = new CustomClassAdapter(classWriter, s);\n'
        '\t\t\t\tif (e27Bytes != null) visitor = E27Trace.instrument(s, e27Bytes, visitor);\n'
        '\t\t\t\tclassReader.accept(visitor,')
    files = {BASE / name: loader, dest: HOOK.read_text(encoding='utf-8')}

    name = 'EventQueue.java'
    queue = replace(read(name), 'package emulator;\n', 'package emulator;\n\nimport emulator.custom.E27Trace;\n')
    start = queue.index('\tprivate void internalRepaint(')
    before, game = queue[:start], queue[start:]
    game = replace(game, '\t\t\ttry {\n\t\t\t\tif (x == -1)',
        '\t\t\tboolean tagged = E27Trace.enabled() && AppSettings.asyncFlush && !AppSettings.xrayView\n'
        '\t\t\t\t\t&& canvas.getClass().getName().equals("b")\n'
        '\t\t\t\t\t&& (x == -1 || (x == 0 && y == 0 && w == canvas.getWidth() && h == canvas.getHeight()));\n'
        '\t\t\tboolean painted = false;\n'
        '\t\t\tE27Trace.Tag state = null;\n'
        '\t\t\tif (tagged) E27Trace.beginPaint();\n'
        '\t\t\ttry {\n\t\t\t\tif (x == -1)')
    game = replace(game, '\t\t\t} catch (Exception ex) {\n\t\t\t\tex.printStackTrace();\n\t\t\t}\n\t\t\tif (canvas instanceof SpriteCanvas)',
        '\t\t\t\tpainted = true;\n'
        '\t\t\t} catch (Exception ex) {\n\t\t\t\tex.printStackTrace();\n'
        '\t\t\t} finally {\n'
        '\t\t\t\tif (tagged) state = E27Trace.endPaint(painted);\n'
        '\t\t\t\telse if (E27Trace.enabled()) E27Trace.endWindow();\n'
        '\t\t\t}\n\t\t\tif (canvas instanceof SpriteCanvas)')
    # Clear provenance on every non-canvas screen write; do not hold this lock across repaint/syncExec.
    before = replace(before,
        '(AppSettings.xrayView ? xRayScreenImage2 : backBufferImage2).cloneImage(screenImage);',
        'e27Copy((AppSettings.xrayView ? xRayScreenImage2 : backBufferImage2), screenImage, null);')
    before = replace(before,
        '(AppSettings.xrayView ? xRayScreenImage2 : backBufferImage2).cloneImage(screenImage, x, y, w, h);',
        'if (!E27Trace.enabled()) {\n'
        '\t\t\t\t\t(AppSettings.xrayView ? xRayScreenImage2 : backBufferImage2).cloneImage(screenImage, x, y, w, h);\n'
        '\t\t\t\t} else synchronized (E27Trace.BUFFER_LOCK) {\n'
        '\t\t\t\t\tE27Trace.bind(screenImage, null);\n'
        '\t\t\t\t\t(AppSettings.xrayView ? xRayScreenImage2 : backBufferImage2).cloneImage(screenImage, x, y, w, h);\n'
        '\t\t\t\t}')
    before = replace(before,
        '(AppSettings.xrayView ? xRayScreenImage3 : backBufferImage3)\n\t\t\t\t\t\t\t\t\t\t\t.cloneImage(scr.getScreenImg());',
        'e27Copy((AppSettings.xrayView ? xRayScreenImage3 : backBufferImage3), scr.getScreenImg(), null);')
    before = replace(before, 'if (!(d instanceof Screen)) break;',
        'if (!(d instanceof Screen)) break;\n\t\t\t\t\t\t\tif (E27Trace.enabled()) E27Trace.endWindow();')
    game = replace(game, 'backBufferImage.cloneImage(scr.getScreenImg());',
        'e27Copy(backBufferImage, scr.getScreenImg(), null);')
    game = replace(game, '(AppSettings.xrayView ? xRayScreenImage : backBufferImage)\n\t\t\t\t\t\t.cloneImage(scr.getScreenImg());',
        'e27Copy((AppSettings.xrayView ? xRayScreenImage : backBufferImage), scr.getScreenImg(), state);')
    files[BASE / name] = before + game

    name = 'ui/swt/EmulatorScreen.java'
    screen = replace(read(name), 'package emulator.ui.swt;\n', 'package emulator.ui.swt;\n\nimport emulator.custom.E27Trace;\n')
    for pair in (('screenImageSwt', 'screenCopySwt'), ('screenImageAwt', 'screenCopyAwt')):
        src, dst = pair
        screen = replace(screen, f'this.{src}.cloneImage(this.{dst});',
                         f'e27Snapshot(this.{src}, this.{dst});')
    point = '\tprivate long lastStatusUpdate;'
    screen = replace(screen, point,
        '\tprivate static void e27Snapshot(IImage from, IImage to) {\n'
        '\t\tif (!E27Trace.enabled()) { from.cloneImage(to); return; }\n'
        '\t\tsynchronized (E27Trace.BUFFER_LOCK) {\n'
        '\t\t\tE27Trace.bind(to, null);\n'
        '\t\t\tfrom.cloneImage(to);\n'
        '\t\t\tif (AppSettings.asyncFlush && !AppSettings.xrayView) E27Trace.bind(to, E27Trace.tag(from));\n'
        '\t\t}\n\t}\n\n' + point)
    screen = replace(screen,
        '\t\t\t\t\tif (screenX == 0 && screenY == 0 && origWidth == screenWidth && origHeight == screenHeight) {\n'
        '\t\t\t\t\t\tbuf.copyToScreen(gc);\n'
        '\t\t\t\t\t} else {\n'
        '\t\t\t\t\t\tbuf.copyToScreen(gc, 0, 0, origWidth, origHeight, 0, 0, screenWidth, screenHeight);\n'
        '\t\t\t\t\t}',
        '\t\t\t\t\tif (E27Trace.enabled() && pauseState == 1 && AppSettings.asyncFlush && !AppSettings.xrayView) {\n'
        '\t\t\t\t\t\tsynchronized (E27Trace.BUFFER_LOCK) {\n'
        '\t\t\t\t\t\t\te27Blit(gc, buf, origWidth, origHeight);\n'
        '\t\t\t\t\t\t\tE27Trace.presented(E27Trace.tag(buf));\n'
        '\t\t\t\t\t\t}\n'
        '\t\t\t\t\t} else e27Blit(gc, buf, origWidth, origHeight);')
    screen = replace(screen, '\tpublic void paintControl(final PaintEvent paintEvent) {',
        '\tprivate void e27Blit(GC gc, IImage buf, int origWidth, int origHeight) {\n'
        '\t\tif (screenX == 0 && screenY == 0 && origWidth == screenWidth && origHeight == screenHeight)\n'
        '\t\t\tbuf.copyToScreen(gc);\n'
        '\t\telse buf.copyToScreen(gc, 0, 0, origWidth, origHeight, 0, 0, screenWidth, screenHeight);\n'
        '\t}\n\n\tpublic void paintControl(final PaintEvent paintEvent) {')
    # Force paint copies the back buffer without going through the tagged screen buffer.
    screen = replace(screen, 'if (menuItem == this.forcePaintMenuItem) {',
        'if (menuItem == this.forcePaintMenuItem) {\n'
        '\t\t\tif (E27Trace.enabled()) synchronized (E27Trace.BUFFER_LOCK) {\n'
        '\t\t\t\tE27Trace.bind(screenCopySwt, null);\n'
        '\t\t\t\tE27Trace.bind(screenCopyAwt, null);\n'
        '\t\t\t}')
    files[BASE / name] = screen

    name = 'EventQueue.java'
    files[BASE / name] = replace(files[BASE / name], '\tprivate void internalRepaint(',
        '\tprivate static void e27Copy(IImage from, IImage to, E27Trace.Tag state) {\n'
        '\t\tif (!E27Trace.enabled()) { from.cloneImage(to); return; }\n'
        '\t\tsynchronized (E27Trace.BUFFER_LOCK) {\n'
        '\t\t\tE27Trace.bind(to, null);\n'
        '\t\t\tfrom.cloneImage(to);\n'
        '\t\t\tE27Trace.bind(to, state);\n'
        '\t\t}\n\t}\n\n\tprivate void internalRepaint(')
    return files


def main():
    p = argparse.ArgumentParser(description=__doc__)
    p.add_argument('kemulator', type=Path)
    p.add_argument('--check', action='store_true', help='validate without editing the checkout')
    args = p.parse_args()
    root = args.kemulator.resolve()
    try:
        revision = subprocess.check_output(['git', '-C', str(root), 'rev-parse', 'HEAD'], text=True).strip()
        if revision != PIN:
            raise ValueError('checkout must be at ' + PIN)
        for name, expected in SOURCE_SHA256.items():
            if hashlib.sha256((root / BASE / name).read_bytes()).hexdigest() != expected:
                raise ValueError('source changed: ' + name)
        files = prepare(root)
        if not args.check:
            for path, text in files.items():
                (root / path).write_bytes(text.encode('utf-8'))
        print(('Checked' if args.check else 'Installed') + f' E27 trace integration ({len(files)} files)')
    except (ValueError, OSError, subprocess.CalledProcessError) as exc:
        p.exit(2, str(exc) + '\n')


SOURCE_SHA256 = {
    'custom/CustomClassLoader.java': '40c896d82ea4f87eed400c40551a78ff21f1e92347a9042b23b07d795473de1d',
    'EventQueue.java': '60ff405074d5050f5bdcafb07703f10b3c86a68e34e0ec6e95515bd9d71693cc',
    'ui/swt/EmulatorScreen.java': 'dd4576ea4f93af2ad03362f809c584293e7e09adf13df82fd26bf40399eacc4b',
}

if __name__ == '__main__':
    main()
