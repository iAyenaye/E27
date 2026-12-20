#!/usr/bin/env python3
"""Audit E27 simulation IDs at presents; never infer IDs from video or paint counts."""
import argparse
import csv
import io
import json
from pathlib import Path

HEADER = ['ns', 'event', 'phase', 'state_id']
PHASES = ('match', 'replay')
RATE_WINDOW_NS = 1_000_000_000


def count(text):
    if len(text) > 19 or not text.isascii() or not text.isdecimal():
        raise ValueError('expected a nonnegative decimal integer of at most 19 digits')
    return int(text)


def audit(source):
    """Return one report per explicit observation window, or reject the whole trace."""
    rows = csv.reader(source, strict=True)
    if next(rows, None) != HEADER:
        raise ValueError('expected CSV header: ' + ','.join(HEADER))
    reports, phase, previous_ns = [], None, -1
    for row in rows:
        try:
            if len(row) != 4:
                raise ValueError('expected four columns')
            ns, event, label, raw_id = row
            ns = count(ns)
            if ns < previous_ns or label not in PHASES:
                raise ValueError('non-monotonic timestamp or unknown phase')
            previous_ns = ns
            if event == 'begin':
                if phase is not None or raw_id != '':
                    raise ValueError('nested begin or unexpected state ID')
                phase, start = label, ns
                commits = high = last = fresh = repeated = stale = untracked = 0
                continue
            if phase != label:
                raise ValueError('event outside its phase window')
            if event == 'end':
                elapsed = ns - start
                if raw_id != '' or elapsed <= 0:
                    raise ValueError('end needs blank ID and positive window duration')
                reports.append(dict(
                    phase=phase, duration_ns=elapsed, updates=commits,
                    presents=fresh + repeated + stale + untracked,
                    fresh=fresh, repeated=repeated, stale=stale, untracked=untracked,
                    not_freshly_presented=commits - fresh,
                    fresh_presents_per_second=round(fresh * RATE_WINDOW_NS / elapsed, 6),
                ))
                phase = None
                continue
            state = count(raw_id)
            if event == 'commit':
                if state != commits + 1:
                    raise ValueError('commit IDs must start at 1 and be consecutive')
                commits = state
            elif event == 'present':
                if state > commits:
                    raise ValueError('present references a state not yet committed')
                if state == 0:
                    untracked += 1
                elif state == last:
                    repeated += 1
                elif state <= high:
                    stale += 1
                else:
                    fresh += 1
                    high = state
                last = state
            else:
                raise ValueError('unknown event')
        except ValueError as exc:
            raise ValueError(f'CSV line {rows.line_num}: {exc}') from exc
    if phase is not None or not reports:
        raise ValueError('trace must contain at least one window and close every window')
    return reports


def self_test():
    def run(*events):
        return audit(io.StringIO(','.join(HEADER) + '\n' + '\n'.join(events) + '\n'))

    events = ['0,begin,match,']
    for state in range(1, 61):
        now = (state * RATE_WINDOW_NS + 59) // 60
        events.extend((f'{now},commit,match,{state}', f'{now},present,match,{state}'))
    events.append(f'{RATE_WINDOW_NS},end,match,')
    (ideal,) = run(*events)
    if ideal['fresh_presents_per_second'] != 60 or ideal['fresh'] != 60:
        raise AssertionError(ideal)

    match, replay = run(
        '0,begin,match,', '0,present,match,0',
        '1,commit,match,1', '1,present,match,1', '2,present,match,1',
        '3,commit,match,2', '3,commit,match,3', '4,present,match,3',
        '5,present,match,2', '6,present,match,2', '7,present,match,3',
        '8,commit,match,4', '1000000000,end,match,',
        '1000000000,begin,replay,', '1000000001,commit,replay,1',
        '1000000001,present,replay,1', '2000000000,end,replay,',
    )
    actual = (match['updates'], match['presents'], match['fresh'], match['repeated'],
              match['stale'], match['untracked'], match['not_freshly_presented'],
              match['fresh_presents_per_second'], replay['fresh'])
    if actual != (4, 7, 2, 2, 2, 1, 2, 2, 1):
        raise AssertionError((match, replay))

    for bad in (
        ('0,begin,match,', '1,present,match,1', '2,end,match,'),
        ('0,begin,match,', '1,commit,match,2', '2,end,match,'),
        ('0,begin,match,', '2,commit,match,1', '1,end,match,'),
        ('0,begin,match,', '1,present,replay,0', '2,end,match,'),
        ('0,begin,match,',),
        ('0,begin,match,', '0,end,match,'),
        ('0,present,match,0',),
        ('0,begin,match,', '1,begin,match,', '2,end,match,'),
    ):
        try:
            run(*bad)
        except ValueError:
            pass
        else:
            raise AssertionError(f'accepted malformed trace: {bad}')
    print('PASS: synthetic 60 Hz, repeat/stale/missing presents, replay, malformed traces')


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    modes = parser.add_mutually_exclusive_group(required=True)
    modes.add_argument('--self-test', action='store_true')
    modes.add_argument('--trace', type=Path, metavar='FILE.csv')
    args = parser.parse_args()
    if args.self_test:
        self_test()
        return
    try:
        with args.trace.open(encoding='utf-8', newline='') as source:
            print(json.dumps(audit(source), indent=2))
    except (ValueError, csv.Error, OSError) as exc:
        parser.exit(2, f'{exc}\n')


if __name__ == '__main__':
    main()
