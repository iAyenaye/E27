# E27 native FPS — start here

**Goal:** new gameplay states at a higher frame rate, without interpolation or generated frames, and without speeding up a match. **Status:** no playable high-FPS E27 JAR yet. The original archive and `main` are unchanged.

## Latest work

- [Checkpoint 8](NATIVE_FPS_CHECKPOINT_8.md): build recipe, normal and paint-stress results, KEmulator test instructions, and bytecode locations showing why the match draw method cannot simply run twice as often.
- [Checkpoint 6](NATIVE_FPS_CHECKPOINT_6.md): user video of the original standalone probe, not gameplay.
- [Checkpoint 5](NATIVE_FPS_CHECKPOINT_5.md): original standalone probe and FreeJ2ME presenter measurement.
- [Checkpoint 4](NATIVE_FPS_CHECKPOINT_4.md): independently computed fixed-point 31 ms ball steps, with measured drift (airborne only).
- [Checkpoint 3](https://github.com/iAyenaye/E27/blob/d7ac8962068431f6a8bd731c537ee62300f820f6/NATIVE_FPS_HANDOFF.md): stock-vs-candidate airborne test and reproduction recipe.
- [Stock startup and bytecode baseline](NATIVE_FPS_BASELINE.md) and [initial timing map](NATIVE_FPS.md).

## Resume next

1. Run the **untouched original E27 JAR** in the user's normal emulator setup. Record a real match, including replay, and note the clock and visible cadence. FreeJ2ME showed the stock name/vendor alert; the user's video did not test the game. If the original will not open in the user's setup either, use a known-working stock distribution/setup for comparison, with startup checks intact.
2. Run the new standalone probe (`sh tools/test-native-fps-timing.sh` builds it; see checkpoint 8) in KEmulator to distinguish simulation from drawing or presentation limits. This is a separate test from the stock match baseline.
3. Use the checkpoint 8 offsets to begin isolating state mutation from `f.v()` at the old rate first. Then migrate ball and player motion, contacts, camera, and animation to genuine 31 ms simulation steps while preserving the old clock and decision cadence. Compare a patched match against the stock match before making any FPS claim. Do not bump `au` alone or count repaint requests as new gameplay frames.
