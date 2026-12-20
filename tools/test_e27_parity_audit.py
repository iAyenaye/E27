#!/usr/bin/env python3
import csv
from pathlib import Path
from tempfile import TemporaryDirectory
import unittest

import e27_parity_audit as parity


def write_run(path, step=62_000_000, *, idle=False, replay=True,
              skip=False, mismatch=False, missing=False, scale=90):
    rows = [['ns', 'event', 'phase', 'state_id']]
    samples = [parity.SIDECAR]
    for phase in ('match', 'replay') if replay else ('match',):
        origin = 0 if phase == 'match' else 12 * parity.NS
        rows.append([origin, 'begin', phase, ''])
        for n in range(120):
            t, i = origin + n * step + 10, n + 1
            rows.extend([[t, 'commit', phase, i], [t + 1, 'present', phase, i]])
            if i == 3 and phase == 'match':
                rows.append([t + 2, 'present', phase, i])
            if phase == 'match':
                data = [0 if idle else n, scale, 1440, '']
            else:
                slot = (150 + n + int(skip and n == 2)) % 160
                data = ['', '', '', slot]
            samples.append([t + int(mismatch and i == 100), phase, i, *data])
        rows.append([origin + 120 * step, 'end', phase, ''])
    if missing:
        samples.pop()
    for p, table in [(path, rows), (path.with_name(path.name + '.samples.csv'), samples)]:
        with p.open('w', newline='', encoding='utf-8') as stream:
            csv.writer(stream).writerows(table)


class ParityTest(unittest.TestCase):
    def setUp(self):
        workspace = TemporaryDirectory()
        self.addCleanup(workspace.cleanup)
        self.path = Path(workspace.name) / 'run.csv'

    def run_case(self, *args, **kwargs):
        write_run(self.path, *args, **kwargs)
        return parity.collect(self.path, 5 * parity.NS)

    def test_counts_and_slot_wrap(self):
        got = self.run_case()
        self.assertEqual(got['match']['fresh_blits'], 119)
        self.assertEqual(got['match']['repeated'], 1)
        self.assertEqual(got['replay']['first_slot'], 150)
        self.assertEqual(got['replay']['last_slot'], 109)
        self.assertEqual(got['replay']['distinct_slots'], 120)

    def test_rates_and_settings(self):
        stock = self.run_case()
        near = parity.compare(stock, self.run_case(63_000_000), .03)
        self.assertTrue(near['within_cadence_tolerance'])
        self.assertFalse(near['gameplay_parity_verified'])
        self.assertFalse(parity.compare(stock, self.run_case(72_000_000), .03)['within_cadence_tolerance'])
        with self.assertRaises(ValueError):
            parity.compare(stock, self.run_case(scale=60), .03)

    def test_rejects_unusable_runs(self):
        for case in [dict(idle=True), dict(replay=False), dict(skip=True),
                     dict(mismatch=True), dict(missing=True)]:
            with self.subTest(case=case), self.assertRaises(ValueError):
                self.run_case(**case)


if __name__ == '__main__':
    unittest.main()
