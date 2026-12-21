#!/usr/bin/env python3
"""Compare two deterministic 62 ms E27 state traces (desktop only).

Each JSONL file starts with a metadata object: schema="e27-state-v1",
period_ms=62, seed (integer), teams (two distinct fixed IDs), script_sha256
(64 lowercase hex digits), scenario (string), and fields (group -> list of
field names in canonical order). Subsequent rows start at tick 0 (pre-input)
and contain tick, ball, players, R, camera. Group values are flat arrays of
stock integer values matching fields exactly (flatten players in slot order).
Capture after each simulation commit, not after repaint; exclude wall time,
render object identity and emulator counters. Use a group with a known field
mapping, never fill in missing fields with zero. Match setup may reseed stream
0; capture/check both streams as a separate diagnostic if states drift.

Exit 0: all captured ticks match; 1: first mismatch (including short trace);
2: invalid inputs. SHA-256 here is only a desktop state fingerprint.
"""
import argparse
import hashlib
import itertools
import json
import re
import sys

GROUPS = ("ball", "players", "R", "camera")
KEYS = {"schema", "period_ms", "seed", "teams", "script_sha256", "scenario", "fields"}


def unique(pairs):
    result = {}
    for k, v in pairs:
        if k in result:
            raise ValueError("duplicate key: " + k)
        result[k] = v
    return result


def item(f, line):
    try:
        return json.loads(next(f), object_pairs_hook=unique)
    except (StopIteration, ValueError) as e:
        raise ValueError(f"{f.name}:{line}: missing or malformed JSON object") from e


def meta(f):
    m = item(f, 1)
    if not isinstance(m, dict) or not KEYS <= set(m):
        raise ValueError(f"{f.name}: incomplete trace header")
    teams, fields = m["teams"], m["fields"]
    if (m["schema"] != "e27-state-v1" or type(m["period_ms"]) is not int or m["period_ms"] != 62
        or type(m["seed"]) is not int or not isinstance(teams, list) or len(teams) != 2
        or any(type(t) not in (str, int) or t == "" for t in teams) or teams[0] == teams[1]
        or not isinstance(m["script_sha256"], str) or not re.fullmatch("[a-f0-9]{64}", m["script_sha256"])
        or not isinstance(m["scenario"], str) or not m["scenario"].strip()
        or not isinstance(fields, dict) or set(fields) != set(GROUPS)):
        raise ValueError(f"{f.name}: invalid trace header")
    for group in GROUPS:
        v = fields[group]
        if (not isinstance(v, list) or not v or any(not isinstance(k, str) or not k for k in v)
            or len(set(v)) != len(v)):
            raise ValueError(f"{f.name}: invalid layout for {group}")
    return {k: m[k] for k in sorted(KEYS)}


def rows(f, fields):
    for tick, line in enumerate(f):
        v = json.loads(line, object_pairs_hook=unique)
        if not isinstance(v, dict) or set(v) != set(GROUPS) | {"tick"} or type(v["tick"]) is not int or v["tick"] != tick:
            raise ValueError(f"{f.name}:{tick+2}: expected canonical row for tick {tick}")
        for g in GROUPS:
            a = v[g]
            if not isinstance(a, list) or len(a) != len(fields[g]) or any(type(x) is not int for x in a):
                raise ValueError(f"{f.name}:{tick+2}: wrong field count/type for {g}")
        yield v


def encode(values):
    return json.dumps(values, separators=(",", ":"), ensure_ascii=True).encode("ascii")


def fingerprint(values):
    return hashlib.sha256(encode(values)).hexdigest()


def compare(a, b):
    ma, mb = meta(a), meta(b)
    mismatch_meta = [k for k in ma if ma[k] != mb[k]]
    if mismatch_meta:
        raise ValueError("trace metadata mismatch: " + ", ".join(mismatch_meta))
    fields = ma["fields"]
    h = [hashlib.sha256(), hashlib.sha256()]
    count, first = 0, None
    for tick, (x, y) in enumerate(itertools.zip_longest(rows(a, fields), rows(b, fields))):
        count += 1
        for f, v in zip(h, (x, y)):
            if v is not None:
                f.update(encode([tick] + [v[g] for g in GROUPS]) + b"\n")
        if first is not None:
            continue
        if x is None or y is None:
            first = {"tick": tick, "reason": "missing stock row" if x is None else "missing candidate row"}
        else:
            diff = {}
            for group in GROUPS:
                xx, yy = x[group], y[group]
                sx, sy = fingerprint(xx), fingerprint(yy)
                if sx != sy or xx != yy:
                    diff[group] = {"stock_sha256": sx, "candidate_sha256": sy,
                        "fields": {k: [v, w] for k, v, w in zip(fields[group], xx, yy) if v != w}}
            if diff:
                first = {"tick": tick, "stock_tick_ms": tick * 62, "groups": diff}
    if count < 2:
        raise ValueError("need tick 0 and at least one simulation commit")
    return {"result": "match" if first is None else "diverge", "aligned_length": count,
        "stock_stream_sha256": h[0].hexdigest(), "candidate_stream_sha256": h[1].hexdigest(),
        "first_difference": first}


def main():
    p = argparse.ArgumentParser(description=__doc__)
    p.add_argument("stock")
    p.add_argument("candidate")
    a = p.parse_args()
    try:
        with open(a.stock, encoding="utf-8") as stock, open(a.candidate, encoding="utf-8") as cand:
            result = compare(stock, cand)
    except (ValueError, OSError) as e:
        print(e, file=sys.stderr)
        return 2
    print(json.dumps(result, indent=2))
    return 0 if result["result"] == "match" else 1


if __name__ == "__main__":
    sys.exit(main())
