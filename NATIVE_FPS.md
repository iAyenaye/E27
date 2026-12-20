# Native FPS work — checkpoint 1

Goal: raise the rate at which E27 renders actual game states without interpolation, frame generation, or deliberate duplicate frames, and preserve normal match speed. `native-fps` is the working branch. The original ZIP is untouched; no playable FPS patch has been verified yet.

## Starting point

- Original commit: `0e255b562d1d7adbc7e29963dce6e071f61059f3`. The ZIP contains `eFootball_2027_Fixed.jar` (Java ME MIDP 2.0 / CLDC 1.0), plus `Decompiled_Vineflower/` and `src eFootball_2027_Fixed.jar/`. The `.java` files are references, not a verified build. In particular, CFR did not reconstruct `b.paint(Graphics)`; Vineflower supplies a view, but the JAR bytecode is authoritative.
- `Decompiled_Vineflower/b.java:9916–9923`: `b.run()` requests a repaint then busy-yields on `1000 / au`. `au` is set to 16 at lines 935, 1413, 9683, 9739, 9772, so the nominal interval is 62 ms with integer division. `b.paint(Graphics)` increments `b.p`, processes input and state, and queues `b.run()` again with `Display.callSerially` at line 11492. A global cap bump changes more than rendering.
- `b.bP()` (match state 63, lines 9760–9769) invokes `f.o()` (match update) and `f.v()` (match presentation). Public static `f.o()` increments the match tick counter `R` and calls `e.c()`; `e.c()` integrates ball position by adding per-tick integer velocities and resolves collisions. `b.p` also drives AI cooldowns, input windows, animations, and replay timing. `f.v()` is not yet proven side-effect-free.

## Latest verified checkpoint

[Checkpoint 22 — stock live-match and replay state-to-blit baseline](NATIVE_FPS_CHECKPOINT_22.md) records the first moving-match and forward-replay tracer run. Under the pinned stock setup, the audited windows measured 623 fresh live-match presents in 38.576 s (16.150/s) and 153 fresh replay presents in 9.452 s (16.187/s), with no repeated or stale presents in either window. This is a stock measurement only: no higher-FPS implementation or gameplay-parity refactor has been produced.

## Resume here

1. Keep the Checkpoint 22 CSV and screenshots as the stock reference. Capture matched inputs and compare clock progression against wall time; the observed clock readings alone do not prove timing parity.
2. Work on a stock-cadence update/draw separation first. Preserve original ordering and side effects across every caller; test input, match clock, players, ball, collisions, camera, pause, and forward replay against the unmodified JAR. The decompiled source is a reference; verify edits against original bytecode.
3. Only after parity passes, raise the genuine simulation/render cadence. Do not just change `au`, call a stateful renderer more often, or count redraws/interpolated/generated frames. Compare fresh state IDs per second, repeats, skipped states, clock speed, and trajectories. Rebuild/preverify modified MIDP classes as required before claiming a playable build.
