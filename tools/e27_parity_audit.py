#!/usr/bin/env python3
"""Compare matched, stock-cadence E27 runs; not a gameplay parity verdict."""
import argparse
import csv
import json
import sys
from pathlib import Path

from e27_trace_audit import audit, count

SIDECAR = 'ns,phase,state_id,clock_ticks,clock_scale,clock_end,replay_slot'.split(',')
NS = 1_000_000_000


def read_run(path):
    with path.open(encoding='utf-8', newline='') as f:
        reports = audit(f)
        f.seek(0)
        events = list(csv.reader(f, strict=True))[1:]
    sidecar = path.with_name(path.name + '.samples.csv')
    windows = []
    with sidecar.open(encoding='utf-8', newline='') as f:
        samples = csv.reader(f, strict=True)
        if next(samples, None) != SIDECAR:
            raise ValueError('invalid parity sidecar header')
        for ns, event, phase, ident in events:
            if event == 'begin':
                window = dict(phase=phase, samples=[], presents=[])
            elif event == 'end':
                windows.append(window)
            elif event == 'commit':
                row = next(samples, None)
                if row is None or len(row) != 7 or row[:3] != [ns, phase, ident]:
                    raise ValueError(f'sidecar line {samples.line_num}: does not match commit ({ns}, {phase}, {ident})')
                if phase == 'match':
                    if row[6]:
                        raise ValueError('match sample must not have a replay slot')
                    data = tuple(count(v) for v in row[3:6])
                else:
                    if any(row[3:6]):
                        raise ValueError('replay sample must not have a match clock')
                    data = (count(row[6]),)
                    if not 0 <= data[0] < 160:
                        raise ValueError('replay slot out of range')
                window['samples'].append((count(ns), count(ident), *data))
            elif event == 'present':
                window['presents'].append((count(ns), count(ident)))
        if next(samples, None) is not None:
            raise ValueError('sidecar has extra samples')
    return list(zip(windows, reports))


def advancing_spans(samples):
    span = []
    for row in samples:
        _, _, ticks, scale, end = row
        valid = 0 <= ticks < end and scale > 0
        if span and (not valid or ticks != span[-1][2] + 1 or (scale, end) != span[-1][3:]):
            yield span
            span = []
        if valid:
            span.append(row)
    if span:
        yield span


def duration(rows):
    return rows[-1][0] - rows[0][0]


def collect(path, min_wall_ns):
    windows = read_run(path)
    match_choices = []
    replay_choices = []
    for i, (window, audit_report) in enumerate(windows, 1):
        rows = window['samples']
        if window['phase'] == 'match':
            for span in advancing_spans(rows):
                if duration(span) >= min_wall_ns:
                    match_choices.append((duration(span), i, span, window, audit_report))
        elif len(rows) >= 2 and duration(rows) >= min_wall_ns:
            slots = [r[2] for r in rows]
            if all((a + 1) % 160 == b for a, b in zip(slots, slots[1:])):
                replay_choices.append((duration(rows), i, rows, window, audit_report))
    # Require replay after the measured match, not an unrelated earlier replay.
    matches = [(m, r) for m in match_choices for r in replay_choices if m[1] < r[1]]
    if not matches:
        got = f'{len(match_choices)} advancing match span(s), {len(replay_choices)} forward-slot window(s)'
        raise ValueError(f'{path}: need qualifying match followed by replay; found {got}')
    match, replay = max(matches, key=lambda pair: (pair[0][0], pair[1][0]))
    return dict(match=describe(match), replay=describe(replay))


def describe(choice):
    wall, index, rows, window, whole = choice
    t0, first = rows[0][:2]
    t1, last = rows[-1][:2]
    # Count only fresh IDs in the half-open commit interval [t0,t1).
    high = fresh = repeated = stale = untracked = 0
    last_present = -1
    for ns, ident in window['presents']:
        if ns >= t1:
            break
        inside = ns >= t0 and (ident == 0 or first <= ident < last)
        if ident == 0:
            untracked += int(inside)
        elif ident == last_present:
            repeated += int(inside)
        elif ident <= high:
            stale += int(inside)
        else:
            high = ident
            fresh += int(inside)
        last_present = ident
    stats = dict(window=index, interval_start_ns=t0, interval_end_ns=t1, wall_seconds=wall / NS,
                 updates=last-first, fresh_blits=fresh, fresh_blits_per_second=fresh * NS / wall,
                 repeated=repeated, stale=stale, untracked=untracked,
                 not_freshly_presented=last-first-fresh, whole_window=whole)
    if window['phase'] == 'match':
        ticks0, scale, end = rows[0][2:]
        ticks1 = rows[-1][2]
        hud0, hud1 = ticks0*scale//16, ticks1*scale//16
        return dict(stats, start_hud_seconds=hud0, end_hud_seconds=hud1,
                    hud_delta_seconds=hud1-hud0, clock_scale=scale, regular_time_end_ticks=end,
                    sim_ticks_per_wall_second=(ticks1-ticks0)*NS/wall,
                    hud_seconds_per_wall_second=(ticks1-ticks0)*scale*NS/(16*wall))
    return dict(stats, first_slot=rows[0][2], last_slot=rows[-1][2],
                distinct_slots=len({r[2] for r in rows}), slot_advances_per_wall_second=(last-first)*NS/wall)


def compare(stock, split, tolerance):
    if any(stock['match'][k] != split['match'][k] for k in ('clock_scale', 'regular_time_end_ticks')):
        raise ValueError('different match-clock settings or match periods')
    rates = dict(match_clock='hud_seconds_per_wall_second', replay_slots='slot_advances_per_wall_second')
    relative = {phase: split[key][metric] / stock[key][metric] - 1
                for phase, metric in rates.items() for key in [phase.split('_')[0]]}
    return dict(trace_only=stock, full_split=split, rate_delta_fraction=relative,
                within_cadence_tolerance=all(abs(delta) <= tolerance for delta in relative.values()),
                tolerance_fraction=tolerance, gameplay_parity_verified=False,
                visual_checks_required=['kickoff and HUD clock', 'matched player/ball/camera/contact inputs',
                                       'pause/resume', 'forward replay without scrubbing'])


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('trace_only', type=Path)
    parser.add_argument('full_split', type=Path)
    parser.add_argument('--min-seconds', type=int, default=5)
    parser.add_argument('--rate-tolerance', type=float, default=0.03)
    args = parser.parse_args()
    if args.min_seconds < 1 or not 0 <= args.rate_tolerance < 1:
        parser.error('expected min-seconds >= 1 and tolerance in [0,1)')
    try:
        if args.trace_only.samefile(args.full_split):
            raise ValueError('provide two different captures')
        report = compare(collect(args.trace_only, args.min_seconds * NS),
                         collect(args.full_split, args.min_seconds * NS), args.rate_tolerance)
    except (OSError, ValueError, csv.Error) as exc:
        parser.exit(2, f'{exc}\n')
    print(json.dumps(report, indent=2, allow_nan=False))
    return 0 if report['within_cadence_tolerance'] else 1


if __name__ == '__main__':
    sys.exit(main())
