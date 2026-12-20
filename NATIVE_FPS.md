# Native FPS work — checkpoint 1

Goal: raise the rate at which E27 renders actual game states without interpolation, frame generation, or deliberate duplicate frames, and preserve normal match speed. `native-fps` is the working branch. The original ZIP is untouched; no playable FPS patch has been verified yet.

## Starting point

- Original commit: `0e255b562d1d7adbc7e29963dce6e071f61059f3`. The ZIP contains `eFootball_2027_Fixed.jar` (Java ME MIDP 2.0 / CLDC 1.0), plus `Decompiled_Vineflower/` and `src eFootball_2027_Fixed.jar/`. The `.java` files are references, not a verified build. In particular, CFR did not reconstruct `b.paint(Graphics)`; Vineflower supplies a view, but the JAR bytecode is authoritative.
- `Decompiled_Vineflower/b.java:9916–9923`: `b.run()` requests a repaint then busy-yields on `1000 / au`. `au` is set to 16 at lines 935, 1413, 9683, 9739, 9772, so the nominal interval is 62 ms with integer division. `b.paint(Graphics)` increments `b.p`, processes input and state, and queues `b.run()` again with `Display.callSerially` at line 11492. A global cap bump changes more than rendering.
- `b.bP()` (match state 63, lines 9760–9769) invokes `f.o()` (match update) and `f.v()` (match presentation). Public static `f.o()` increments the match tick counter `R` and calls `e.c()`; `e.c()` integrates ball position by adding per-tick integer velocities and resolves collisions. `b.p` also drives AI cooldowns, input windows, animations, and replay timing. `f.v()` is not yet proven side-effect-free.

## Resume here

1. Reproduce the original build in a Java ME emulator, measure repaint cadence, and record match-clock, input, player/ball movement, and replay/pause baselines. Do not modify startup/license checks.
2. Trace match and replay update/draw calls from the original class files. Inventory draw-time state changes and state that must still advance at the original gameplay tick rate.
3. Prototype a higher-rate, genuinely simulated match state, starting at roughly 32 updates/renders per second (two 31 ms steps per original 62 ms interval), while keeping match clock, decision timing, and replay semantics at the old rate. Treat fixed-point movement, forces, collisions, camera, and animation as separate migration work. Redrawing an unchanged old simulation or just changing `au` is not a completed feature.
4. Verify fresh rendered gameplay states and long-run speed, including ball flight/bounces, clock, menus, input, pause, and replays, before shipping a replacement JAR. Preserve MIDP verification metadata or re-preverify any modified classes.
