# E27 native FPS — start here

**Start with [checkpoint 29](NATIVE_FPS_CHECKPOINT_29.md).** It contains the tested parity diagnostics, the existing kickoff/replay evidence, and the exact next runtime comparison. The earlier handoff below is retained for history.

**Goal:** up to 60 frames per second, each game-rendered from a freshly advanced game state. No generated/interpolated frames, deliberate repeats, or match speed-up. **Status:** stock live-match and replay have now been measured with state-to-blit tracing; no playable higher-FPS E27 JAR exists. Work on `native-fps`; leave `main`, the stock archive, and startup checks untouched.

## Latest checkpoint

- [Checkpoint 22 — stock live-match and replay state-to-blit baseline](NATIVE_FPS_CHECKPOINT_22.md): first moving-play and forward-replay trace on the unchanged stock JAR. Audited rates: live 623 fresh presents / 38.576 s = 16.150/s; replay 153 / 9.452 s = 16.187/s. Neither window had repeats or stale presents. This is a measurement baseline, not a patch, match-speed parity result, or 60 FPS claim.

## Earlier checkpoints

- [Checkpoint 21 — stock E27 state-to-blit baseline](NATIVE_FPS_CHECKPOINT_21.md): the earlier capture remained at kickoff and had no replay window.
- [Checkpoint 20 — stop point and runtime blocker](NATIVE_FPS_CHECKPOINT_20.md): stock and instrumented KEmulator sources compiled; the sandbox could not start the SWT display at that point.
- [Checkpoint 19 — opt-in KEmulator state-to-blit tracing](NATIVE_FPS_CHECKPOINT_19.md): tracer, source hashes, and capture instructions. Checkpoint 22 used this tracer.
- [Checkpoint 18 — pin stock update and KEmulator display boundaries](NATIVE_FPS_CHECKPOINT_18.md): verified stock bytecode offsets and mapped the screen-copy and SWT display-blit boundaries.
- [Checkpoint 17 — audit game-state IDs at presents](NATIVE_FPS_CHECKPOINT_17.md): offline analyzer separates fresh, repeated, stale, and untracked presents.
- [Checkpoint 16 — KEmulator match and replay reference](NATIVE_FPS_CHECKPOINT_16.md): user recording showed live play and replay; it was not an FPS measurement.
- [Checkpoint 15 — isolated 30–60 Hz ball simulation](NATIVE_FPS_CHECKPOINT_15.md): rolling and bouncing differed from stock; not integrated.
- [Checkpoint 14 — exact step clock](NATIVE_FPS_CHECKPOINT_14.md): deterministic 1–60 Hz deadlines and stall/debt accounting passed offline.
- [Checkpoint 13 — stock setup and hash](NATIVE_FPS_CHECKPOINT_13.md): reference JAR and validation steps. Do not bypass startup checks.
- [Checkpoint 12 — isolated 31 ms ground contact](NATIVE_FPS_CHECKPOINT_12.md): 21 paired fixtures against stock `e.c()`; parity not demonstrated.
- [Checkpoint 10 — emulator present observer](NATIVE_FPS_CHECKPOINT_10.md): changed buffers are not proof of another simulation step.
- [Checkpoint 9 — stock cadence and renderer callers](NATIVE_FPS_CHECKPOINT_9.md): `b.au=16` means a nominal 62 ms interval. Input counters are in `b.paint`; `f.v()` has six direct callers in `b` and mutates state. Neither a cap change nor extra draws qualify.
- [Checkpoint 8 — standalone timing](NATIVE_FPS_CHECKPOINT_8.md), [checkpoint 4 — airborne prototype](NATIVE_FPS_CHECKPOINT_4.md), [stock launch baseline](NATIVE_FPS_BASELINE.md), [initial map](NATIVE_FPS.md).

## Resume in this order

1. Treat Checkpoint 22's match and replay trace as the stock presentation-rate reference. Fix input scenarios and compare match-clock advance, trajectories, and replay transitions against stock; presentation rate alone does not prove parity.
2. At unchanged stock cadence, separate state updates from drawing only after accounting for state writes and ordering at every `f.v()` caller. Verify inputs, match clock vs wall time, camera, motion, collisions, and replay against the original before adding faster updates.
3. Increase cadence only after the stock-cadence refactor passes. Treat offline ball/clock tools as prototypes; cover player contact, ball ownership, boundaries, and replay. Report fresh-state presentations, repeats, skipped states, and match-clock speed independently. Do **not** change the cap to manufacture frame counts.
