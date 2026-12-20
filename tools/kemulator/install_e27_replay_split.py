#!/usr/bin/env python3
"""Install the pinned E27 tracer, optionally adding the stock-cadence replay split."""
import argparse
import hashlib
import subprocess
from pathlib import Path

from install_e27_trace import BASE, PIN, SOURCE_SHA256, prepare, replace

SPLIT = BASE / 'custom/E27ReplaySplit.java'


def prepare_replay_split(root):
    if (root / SPLIT).exists():
        raise ValueError(f'existing {SPLIT}; use a clean checkout')
    files = prepare(root)
    loader = BASE / 'custom/CustomClassLoader.java'
    text = replace(files[loader],
        'if ("f".equals(s) && E27Trace.enabled()) {',
        'if ("f".equals(s) && (E27Trace.enabled() || Boolean.getBoolean("e27.replaySplit"))) {')
    text = replace(text,
        'if (e27Bytes != null) visitor = E27Trace.instrument(s, e27Bytes, visitor);',
        'if (e27Bytes != null) {
'
        '					visitor = E27Trace.instrument(s, e27Bytes, visitor);
'
        '					visitor = E27ReplaySplit.instrument(s, e27Bytes, visitor);
'
        '				}')
    files[loader] = text
    files[SPLIT] = (Path(__file__).parent / 'replay_split' / SPLIT.name).read_text(encoding='utf-8')
    return files


def main():
    p = argparse.ArgumentParser(description=__doc__)
    p.add_argument('kemulator', type=Path, help='clean pinned KEmulator checkout')
    p.add_argument('--check', action='store_true', help='validate without writing')
    args = p.parse_args()
    root = args.kemulator.resolve()
    try:
        revision = subprocess.check_output(['git', '-C', str(root), 'rev-parse', 'HEAD'], text=True).strip()
        if revision != PIN:
            raise ValueError('checkout must be at ' + PIN)
        for name, expected in SOURCE_SHA256.items():
            if hashlib.sha256((root / BASE / name).read_bytes()).hexdigest() != expected:
                raise ValueError('source changed: ' + name)
        files = prepare_replay_split(root)
        if not args.check:
            for path, text in files.items():
                (root / path).write_bytes(text.encode('utf-8'))
        print(('Checked' if args.check else 'Installed') + f' E27 replay-split and trace integration ({len(files)} files)')
    except (ValueError, OSError, subprocess.CalledProcessError) as exc:
        p.exit(2, str(exc) + '
')


if __name__ == '__main__':
    main()
