# E27 native FPS — start here

**Goal:** new game-rendered frames from new simulation states at a higher cadence, without frame generation, interpolation, intentional repeats, or faster gameplay. **Status:** no playable high-FPS E27 JAR yet. The original archive and `main` are unchanged.

## Latest working checkpoints

- [Checkpoint 12 — isolated ground contact](NATIVE_FPS_CHECKPOINT_12.md): independent 31 ms ball steps, paired with 21 fixtures invoking the original `e.c()` bytecode. Invariant checks pass; there is measurable rolling/bounce drift and no stock parity claim. The prototype is not integrated.
- [Checkpoint 10 — present observer](NATIVE_FPS_CHECKPOINT_10.md): `tools/E27PresentAudit.java` builds against pinned FreeJ2ME, passes its accounting test and distinguishes changed match-loop buffers from repeats, menus, and alerts. On the original JAR it saw one startup-alert buffer and no gameplay. Changed pixels are not proof of a new simulation step.
- [Checkpoint 9 — verified match-loop timing](NATIVE_FPS_CHECKPOINT_9.md): all direct writes set `b.au` to 16 (nominal 62 ms interval); input counters live in `b.paint`; `f.v()` has six direct callers in `b` and multiple guarded state writes. A cap-only change or a second call to `f.v()` cannot qualify.
- [Checkpoint 8 — standalone 31 ms probe](NATIVE_FPS_CHECKPOINT_8.md): separate simulation/repaint stress results. Roughly 32 distinct presenter IDs/s in the standalone demo are not E27 match FPS. [Checkpoint 6](NATIVE_FPS_CHECKPOINT_6.md) is also a standalone test, not the game.
- [Checkpoint 4 — airborne ball prototype](NATIVE_FPS_CHECKPOINT_4.md): independently stepped 31 ms fixed-point motion; airborne only, not integrated. [Stock launch baseline](NATIVE_FPS_BASELINE.md) and [initial map](NATIVE_FPS.md).

## Resume in this order

1. **Get a stock match running.** Open the untouched E27 JAR in the user's real emulator setup. Record emulator/version/settings and whether a JAD is needed. Enter a match, play, and run a replay. If the supplied JAR produces the name/vendor alert there too, use a legitimately working stock package/setup instead. Do not patch startup checks. A short recording helps verify the setup but its video FPS is not game FPS.
2. **Baseline, then refactor without raising the cap.** Capture matched clock, input, camera, ball/player position and contacts, and replay evidence. Use checkpoint 9 to preserve the original side-effect order at all `f.v()` call sites, including non-match call sites. If using FreeJ2ME, build the checkpoint 10 observer and use the same emulator settings for stock and candidate.
3. **Raise actual state update cadence.** Keep legacy match clock, input/decision semantics and replay behavior comparable to stock. Advance movement and contact from genuine 31 ms simulation steps, and draw only the current independently computed state; no halfway frames. Use checkpoint 12 as a regression harness for isolated contacts, not as a drop-in solver. Instrument simulation step IDs independently from presents and measure fresh presented IDs in the actual match window. Report skipped updates, duplicate presents, and unchanged buffers separately. Verify a playable match and replay before claiming an FPS gain.
