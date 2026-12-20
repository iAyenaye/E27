"""Check stock and transformed javap -c -p output (Python 3.8+)."""
import re
import sys

def methods(path):
    out = {}
    key = None
    for line in open(path, encoding='utf-8'):
        if re.match(r'^  (?!\s)(?:.*\(.*\)(?: throws .*)?|static \{\});\s*$', line):
            key = line.strip().replace(' throws ;', ';')
            out[key] = []
        elif key and (m := re.match(r'^\s+(default|-?\d+):\s+(\d+)\s*$', line)):
            addr, op = out[key][-1]
            out[key][-1] = (addr, op + f' {m[1]}:{m[2]}')
        elif key and (m := re.match(r'^\s+(\d+):\s+(.*)$', line)):
            out[key].append((int(m[1]), m[2].strip()))
    return {key: value for key, value in out.items() if value}

def normalize(code, remap=None):
    remap = remap or {}
    indices = {offset: i for i, (offset, _) in enumerate(code)}
    result = []
    for _, text in code:
        opcode, *rest = text.split(maxsplit=1)
        arg = rest[0] if rest else ''
        if arg.startswith('#') and '//' in arg:
            arg = arg.split('//', 1)[-1].strip()
        if opcode == 'ldc_w':
            opcode = 'ldc'
        if opcode.startswith(('if', 'goto')):
            arg = indices[int(arg)]
        if 'switch' in opcode:
            arg = [(k, indices[int(v)]) for k, v in re.findall(r'(default|-?\d+):(\d+)', arg)]
        if m := re.fullmatch(r'(i|a)(load|store)(?:_([0-3]))?', opcode):
            local = int(m[3] or arg)
            opcode, arg = m[1]+m[2], remap.get(local, local)
        result.append((opcode, arg))
    return result

def main(stock, candidate):
    a, b = methods(stock), methods(candidate)
    assert len(b) == len(a)+2 and a.keys() <= b.keys(), (set(a)-set(b), set(b)-set(a))
    v = 'public static final void v();'
    for key in a:
        if key != v:
            assert normalize(a[key]) == normalize(b[key]), key
    parent = a[v][:]
    for low, high, key, remap, load, call in [
        (1660, 1942, 'private static void e27$advanceReplay(boolean, boolean, boolean, boolean);',
         {13:0,15:1,16:2,17:3,18:4}, ['iload 13','iload 15','iload 16','iload 17'], 'e27$advanceReplay:(ZZZZ)V'),
        (4238, 4301, 'private static void e27$recordReplay(int[]);',
         {4:0}, ['aload 4'], 'e27$recordReplay:([I)V'),
    ]:
        stock_region = [(o,s) for o,s in a[v] if low <= o < high] + [(high,'return')]
        assert normalize(stock_region, remap) == normalize(b[key]), key
        i = next(i for i,(o,_) in enumerate(parent) if o == low)
        j = next(i for i,(o,_) in enumerate(parent) if o == high)
        parent[i:j] = [(low+n,s) for n,s in enumerate(load+['invokestatic #0 // Method '+call])]
    assert normalize(parent) == normalize(b[v]), v
    print(f'{len(a)-1} unchanged methods; both extracted regions and call positions match stock.')

if __name__ == '__main__':
    main(*sys.argv[1:])
