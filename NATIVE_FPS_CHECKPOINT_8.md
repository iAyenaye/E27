# Checkpoint 8 — independent timing probe validation

[Checkpoint 6](NATIVE_FPS_CHECKPOINT_6.md) records the user video. [Checkpoint 7](https://github.com/iAyenaye/E27/commit/bd474316ccd0062b1efa3a9706f6c0995724911a) adds a standalone CLDC diagnostic with a 31 ms physics clock and a separate repaint request thread. Paint copies the step ID and ball position under a short lock. Slow painting can skip IDs instead of holding up simulation; no interpolation, synthetic frames, or intentional duplication. The clock catches up at most four steps at a time and counts any additional elapsed steps as missed. This is a diagnostic, not a suitable policy for silently dropping E27 match updates.

## Reproduce and interpret

From the branch checkout, use JDK 8 (Zulu 8.86.0.25 / 8u452 tested), ECJ 4.6.1, and FreeJ2ME source commit `eb4ac87e9a0b212ba701691eb67ee4892b2b1173`. Run `FREEJ2ME=/path/to/freej2me ECJ_JAR=/path/to/ecj-4.6.1.jar sh tools/test-native-fps-timing.sh`. The script builds the normal and stress JARs in `build/` and runs both tests at 240x320. The downloaded normal test JAR has SHA-256 `a6422398cb9f92c69df23bc5a047d8270b30ae4c0ec36392b14a7eb30a8797d5` (rebuilt archives may differ in ZIP timestamps).

| FreeJ2ME mode | Step IDs advanced/s | Distinct present IDs/s | Repeats / backwards |
|---|---:|---:|---:|
| Normal (6 s) | 32.33 | 32.33 | 0 / 0 |
| Added 125 ms paint delay (6 s) | 32.50 | 6.50 | 0 / 0 |

Present IDs are decoded from the emulator's buffer at its presenter callback, not physical monitor refreshes. Step rate here is the change in the presented ID over the sample window, not a separately sampled internal counter; the stress sample has a correspondingly larger endpoint uncertainty. On the MIDlet HUD, `sim/s` is the clock's update count, `paint/s` counts paint callbacks with a new ID, and `missed` counts clock slots dropped in that window. The HUD can only refresh when a paint runs. These are not KEmulator or E27 match results.

On KEmulator, run `build/e27-native-timing-probe.jar` separately from E27, leave the window visible for ten seconds, and record all three HUD values and the emulator FPS. If simulation stays near 32 but paint/presentation is low, start by checking the display path; if both fall, check clock/thread scheduling and the `missed` count. Compare with and without screen recording at the same emulator settings.

## Match-loop audit and next integration step

In the unmodified archive (JAR SHA-256 in [baseline](NATIVE_FPS_BASELINE.md)), `javap -classpath eFootball_2027_Fixed.jar -c -p b f` confirms that match branch `b.bP()` invokes `f.o()` and `f.v()`. `f.o()` increments `R` at bytecode offset 25 conditionally and calls `e.c()` at 50. `f.v()` is not pure rendering: its guarded path decrements `ap` and `b_` at 7077/7085; there is a separate guarded `b_` decrement at 7680; and the path near 7808 reads `b.c[4]` and writes `a:Z` at 7820. These offsets are for this exact JAR and are starting points, not an exhaustive separation plan. Do not invoke either method wholesale at twice the old rate. Preserve side-effect ordering and the original 62 ms match clock/input/replay cadence while separating drawing from state changes. Then advance actual motion at 31 ms per step and draw fresh states; confirm ball, player, camera, replay and normal elapsed match speed against a working stock match.

No E27 classes, startup checks, archive, or `main` were changed. No playable high-FPS game is available yet.
