# Checkpoint 24 — wire the replay split into the stock-cadence tracer

**Stop point: no higher-FPS build.** The original game archive, launch checks, `main`, and 62 ms game cadence are unchanged. No interpolation, frame generation, or duplicate redraws are used to claim an increase.

## What changed

- The optional `tools/kemulator/install_e27_replay_split.py` prepares the checkpoint 19 tracer plus the checkpoint 23 replay split in a clean, pinned KEmulator checkout. It checks the pin and existing source hashes, and leaves the trace-only installer untouched. At runtime the split visitor wraps the trace visitor so the split's instruction offsets refer to stock bytecode. The tracing and split properties are independent and off by default.
- `tools/kemulator/replay_split/TestReplaySplitIntegration.java` exercises the patched KEmulator class loader against the original game's `f.class` without initializing the game.

## Verified

- Built the pinned KEmulator base and x64 frontend using Zulu JDK 8u442. The stock game JAR SHA-256 was `74df26f197e80fe6723ec4172f6bfed0e7e6fe5bb6c2e7647cea44b728ef4646`.
- `-Xverify:all` passed with both options off, trace only, split only, and both on. `javap` confirmed that trace-only and combined modes emitted the same trace-hook counts. The replay tag still reads the slot selected for drawing before the extracted cursor advancement. This verifies class loading and hook placement, not runtime gameplay parity.
- With both properties on, the unchanged game reached its splash screen on Xvfb/SWT after using a working Debian GdkPixbuf decoder and dismissing the regular emulator setup dialogs. No active match or replay was captured with the split enabled.
- [Checkpoint 21](NATIVE_FPS_CHECKPOINT_21.md) measured kickoff with the match clock at `00:00`. [Checkpoint 22](NATIVE_FPS_CHECKPOINT_22.md) remains the stronger baseline: **16.150 fresh live-state SWT blits/s** during active play and **16.187 fresh replay-slot SWT blits/s** in forward playback. Those were stock measurements, not monitor scanout or evidence of higher FPS.

## Reproduce and resume

1. In a clean checkout of `shinovon/KEmulator@f4c081e47801dd8dbedaf0e081fa7433dee88fe3`, run `python3 tools/kemulator/install_e27_replay_split.py /path/to/KEmulator --check` from the E27 repo. Then run it without `--check` and build KEmulator.
2. For the offline smoke test, compile `TestReplaySplitIntegration.java` against the patched KEmulator JAR and its dependencies (the Apache `zip.jar` is needed if not bundled). Put the test output directory and that same classpath on `java -Xverify:all`; run `emulator.custom.TestReplaySplitIntegration /absolute/path/stock.jar /scratch/new-directory/f.class` from the built emulator's home directory. Use separate JVMs with neither property, `-De27.trace=/scratch/new-trace.csv` only, `-De27.replaySplit=true` only, and both properties; place the properties before the class name. The shutdown hook will report no trace windows for this test because the game does not run.
3. Run a traced live match and forward replay with the split off and on at stock cadence. Use the same device/renderer, async flush, limiter, 1× speed, and matched input sequences. Check game-clock progression vs wall time, ball/player and collision behavior, camera, pause, and replay slot order. Only after parity passes should the remaining state writes be separated from drawing and a faster simulation cadence tested. Count only new game-simulated states carried to successful blits.
