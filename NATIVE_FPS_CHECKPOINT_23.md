# Checkpoint 23 — isolate replay recording and control from the renderer

**Status: experimental stock-cadence refactor, not higher FPS.** The stock E27 JAR and the 62 ms loop are unchanged. This checkpoint does not generate, interpolate, duplicate, or speed up game states. It is source and offline validation only, not an installable game build. `main` is unchanged.

## Verified on this run

- Baseline: [checkpoint 22](NATIVE_FPS_CHECKPOINT_22.md) measured 16.150 newly simulated state presentations/s over 38.576 s of live match and 16.187 fresh replay-slot presentations/s over 9.452 s of forward playback, at 1× speed. These are successful SWT blits, not hardware scanout. No higher-FPS run has been validated.
- `f.v()` mixes drawing and state changes. The opt-in visitor in `tools/kemulator/replay_split/` extracts two regions, preserving the original call sites and order. `[1660,1942)` moves replay cursor/control updates into `e27$advanceReplay(ZZZZ)V`. `[4238,4301)` moves replay slot commit into `e27$recordReplay([I)V`. Those offsets refer to stock `javap -c -p` output for `f.v()`. The class hash gate rejects unsupported inputs.
- On Zulu JDK 8u442 / ASM 5.2, the offline test passed the opt-in and wrong-hash checks and loaded the transformed class using `-Xverify:all` without initializing the game. The `javap` comparison matched every non-target method's instructions, both helper bodies, and the remaining renderer instructions including call placement and branch targets. This is an instruction check, not a gameplay or CLDC preverification test.
- The scratch KEmulator build reached the SWT first-run update prompt after using a working GdkPixbuf decoder. This run did **not** reach a live match with the refactor or produce an A/B trace. The stock play measurement above is from checkpoint 22.

## Reproduce the offline check

Use a trusted copy of ASM 5.2 (`lib/asm-all-5.2.jar` in the pinned KEmulator source), a built KEmulator JAR for MIDP classes, JDK 8, and the original E27 JAR extracted from the outer ZIP as `stock.jar`. Its SHA-256 is `74df26f197e80fe6723ec4172f6bfed0e7e6fe5bb6c2e7647cea44b728ef4646`. From the repo root set `ASM` and `KEM` to the absolute JAR paths:

```sh
mkdir -p build/replay-split output
javac -cp "$ASM:$KEM" -d build/replay-split tools/kemulator/replay_split/*.java
java -Xverify:all -cp "build/replay-split:$ASM:$KEM" emulator.custom.TestSplit stock.jar
javap -c -p -classpath stock.jar f > build/replay-split/stock.txt
javap -c -p -classpath output f > build/replay-split/candidate.txt
python3 tools/kemulator/replay_split/verify_replay_split.py build/replay-split/{stock,candidate}.txt
```

`output/f.class` is only the smoke-test artifact. Do not ship it or replace the original JAR with it. The existing checkpoint 19 installer does not apply the refactor.

## Resume here

1. Integrate this visitor in a scratch checkout of `shinovon/KEmulator@f4c081e47801dd8dbedaf0e081fa7433dee88fe3` with the checkpoint 19 tracer. Copy `E27ReplaySplit.java` into `src/main/emulator/custom/`. In `CustomClassLoader`, read stock `f` bytes if tracing **or** `Boolean.getBoolean("e27.replaySplit")` is on. Apply `E27Trace.instrument` first, then wrap that visitor with `E27ReplaySplit.instrument` before `ClassReader.accept`; the split must see original bytecode ordinals. Test with the same input and traced settings with and without `-De27.replaySplit=true` at the stock cap. On a first run, dismiss the normal emulator update prompt. Do not alter the game’s launch checks.
2. Compare live match clock versus wall time, input, ball movement/collisions, camera, and going into/out of replay. Confirm the trace still tags the slot actually drawn, not the next slot. This refactor leaves other state writes in `f.v()`; it does not make rendering reentrant or safe to call faster.
3. Separate the remaining writes, then make player/ball/collision and time-dependent logic handle a shorter fixed step without accelerating the match. The earlier isolated high-rate ball prototype failed stock trajectory parity ([checkpoint 15](NATIVE_FPS_CHECKPOINT_15.md)); do not integrate it wholesale. At the higher rate, demonstrate more completed simulation steps reaching actual presentation per wall-clock second, with the same match-clock pace. Report live and forward replay independently; the stock replay buffer has 160 slots, so preserve replay duration separately from live cadence. No synthetic/interpolated/repeated frames count toward the gain.
