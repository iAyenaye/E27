# E27 native FPS — start here

**Goal:** new game-rendered frames from new simulation states at a higher cadence, without frame generation, interpolation, intentional repeats, or faster gameplay. **Status:** no playable high-FPS E27 JAR yet. The original archive and `main` are unchanged.

## Latest working checkpoints

- [Checkpoint 13 — KEmulator stock launch gate](NATIVE_FPS_CHECKPOINT_13.md): exact-hash stock JAR test bundle prepared. No FPS modifications; the purpose is to find out whether the untouched game reaches a match in KEmulator so we can get a valid baseline.
- [Checkpoint 12 — isolated ground contact](NATIVE_FPS_CHECKPOINT_12.md): independent 31 ms ball steps, paired with 21 fixtures invoking the original `e.c()` bytecode. Invariant checks pass; there is measurable rolling/bounce drift and no stock parity claim. The prototype is not integrated.
- [Checkpoint 10 — present observer](NATIVE_FPS_CHECKPOINT_10.md): `tools/E27PresentAudit.java` builds against pinned FreeJ2ME, passes its accounting test and distinguishes changed match-loop buffers from repeats, menus, and alerts. On the original JAR it saw one startup-alert buffer and no gameplay. Changed pixels are not proof of a new simulation step.
- [Checkpoint 9 — verified match-loop timing](NATIVE_FPS_CHECKPOINT_9.md): all direct writes set `b.au` to 16 (nominal 62 ms interval); input counters live in `b.paint`; `f.v()` has six direct callers in `b` and multiple guarded state writes. A cap-only change or a second call to `f.v()` cannot qualify.
- [Checkpoint 8 — standalone 31 ms probe](NATIVE_FPS_CHECKPOINT_8.md): separate simulation/repaint stress results. Roughly 32 distinct presenter IDs/s in the standalone demo are not E27 match FPS. [Checkpoint 6](NATIVE_FPS_CHECKPOINT_6.md) is also a standalone test, not the game.
- [Checkpoint 4 — airborne ball prototype](NATIVE_FPS_CHECKPOINT_4.md): independently stepped 31 ms fixed-point motion; airborne only, not integrated. [Stock launch baseline](NATIVE_FPS_BASELINE.md) and [initial map](NATIVE_FPS.md).

## Resume in this order

1. **Run the untouched KEmulator test in checkpoint 13.** Record KEmulator version/profile/settings, exact startup result and any alert/exception. If it launches, enter a match, play briefly, and try a replay. Do not patch or bypass startup checks.
2. **Establish the stock match baseline.** Capture matched clock, input, camera, ball/player positions and contacts, plus replay evidence. The prior FreeJ2ME startup alert is a blocker only for that tested setup, not proof that all distributions fail.
3. **Refactor without raising the cap.** Preserve original side-effect order at all `f.v()` call sites, including non-match call sites. `f.v()` writes state; extra calls or a global cap change are not safe FPS patches.
4. **Raise actual state-update cadence.** Keep legacy match clock, input/decision semantics and replay behavior comparable to stock. Advance movement/contact from genuine 31 ms simulation steps and draw only independently computed current states—no halfway frames. Use checkpoint 12 as an isolated regression harness, not a drop-in solver. Instrument simulation step IDs independently from presents. Verify a playable match and replay before claiming an FPS gain.
