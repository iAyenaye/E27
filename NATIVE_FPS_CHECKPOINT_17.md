# Checkpoint 17 — audit fresh game-state presents

Added `tools/e27_trace_audit.py`, an offline CSV analyzer. The game JAR is unchanged. No emulator hook or real game trace exists in this checkpoint; the 60 Hz self-test is synthetic tool validation, not gameplay evidence.

```sh
python3 tools/e27_trace_audit.py --self-test
python3 tools/e27_trace_audit.py --trace trace.csv
```

## Trace contract

```csv
ns,event,phase,state_id
0,begin,match,
16666667,commit,match,1
17500000,present,match,1
34000000,present,match,1
1000000000,end,match,
```

Use ordered monotonic nanoseconds from one clock, with row order breaking equal-timestamp ties. Use nonoverlapping `begin`/`end` windows labeled `match` or `replay`; reset IDs per window. Emit `commit` with the consecutive ID of each actually completed state advance, starting at 1. Live-match IDs represent completed match updates; replay IDs represent original replay state advances, not pause paints or synthetic frames. At real emulator buffer presentation, emit `present` with the ID carried by that specific game-rendered buffer, not the latest global ID. Use 0 when provenance is unknown or outside the window. Do not tag generated frames with simulation IDs. Commit must precede its first present. Keep a lossless bounded capture and discard the run if any records were dropped.

Fresh means a newer ID than any previous valid present in the window. A consecutive same-ID present is repeated; a nonconsecutive ID at/below the high-water mark is stale; zero is untracked. None of those count toward the fresh rate. `not_freshly_presented` also includes updates still pending at the end of the window. The example reports two presents but just one fresh present in one second. The tool does not assess gameplay parity, match-clock speed or frame pacing, and cannot independently verify instrumentation provenance.

## Validation and next step

Self-test passed on a synthetic one-second 60 Hz trace, repeat/stale/untracked events, dropped or pending states, a separate replay window and malformed traces. CLI example produced 1 fresh and 1 repeat; future/uncommitted IDs were rejected with exit status 2 and no JSON.

Next: run unchanged game cadence in the working KEmulator setup from [checkpoint 16](NATIVE_FPS_CHECKPOINT_16.md), record the version/profile and JAR hash, and identify a completed match-update hook plus the actual presentation boundary. Handle replay as a separate producer. Compare uninstrumented and instrumented stock behavior before attempting the update/draw split or changing the cap. Do not infer any of these events from Bandicam.
