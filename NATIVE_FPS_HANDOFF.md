# E27 native FPS — start here

**Goal:** up to 60 frames per second, each game-rendered from a freshly advanced game state. No generated/interpolated frames, deliberate repeats, or match speed-up. **Status:** working KEmulator reference and offline prototypes; no playable high-FPS E27 JAR. Work on `native-fps`; leave `main` and the stock archive untouched.

## Checkpoints

- [Checkpoint 16 — KEmulator match and replay reference](NATIVE_FPS_CHECKPOINT_16.md): user recording shows a live match, replay, and return to play. Not a measured native FPS result; exact JAR/profile still to record.
- [Checkpoint 15 — isolated 30–60 Hz ball simulation](NATIVE_FPS_CHECKPOINT_15.md): independently integrates ball state at every step, but rolling/bounce trajectories differ from stock. Not integrated.
- [Checkpoint 14 — exact step clock](NATIVE_FPS_CHECKPOINT_14.md): deterministic 1–60 Hz deadlines and stall/debt accounting passed offline.
- [Checkpoint 13 — stock setup and hash](NATIVE_FPS_CHECKPOINT_13.md): repo reference JAR and validation instructions. FreeJ2ME had an alert before gameplay; leave startup checks intact.
- [Checkpoint 12 — isolated 31 ms ground contact](NATIVE_FPS_CHECKPOINT_12.md): 21 paired fixtures against stock `e.c()`; parity not demonstrated.
- [Checkpoint 10 — emulator present observer](NATIVE_FPS_CHECKPOINT_10.md): changed buffers are not proof of another simulation step.
- [Checkpoint 9 — stock cadence and renderer calls](NATIVE_FPS_CHECKPOINT_9.md): `b.au=16` means a nominal 62 ms interval. Input counters are in `b.paint`; `f.v()` has six direct callers in `b` and mutates match state. Neither a cap change nor extra draws qualify.
- [Checkpoint 8 — standalone timing](NATIVE_FPS_CHECKPOINT_8.md), [checkpoint 4 — airborne prototype](NATIVE_FPS_CHECKPOINT_4.md), [stock launch baseline](NATIVE_FPS_BASELINE.md), [initial map](NATIVE_FPS.md).

## Resume in this order

1. Use the working KEmulator setup. Record the actual JAR hash, emulator version/profile, speed/cap settings, and separate stock live/replay traces (match clock, inputs, camera, motion and contacts). The user's clip is already enough for a visual reference.
2. At stock cadence, separate state updates from drawing while preserving side effects and order at every `f.v()` caller. Compare instrumented stock with the refactor before changing the rate. Count completed simulation states at real presents, not paint callbacks, overlay FPS, changed pixels or video frames.
3. Raise cadence only when genuine steps preserve gameplay. Treat the offline clock/ball tools as prototypes and cover player/contact, ownership, boundaries and replay. Report native presents with new state IDs, repeats, skipped states and match-clock speed, with match and replay separate.
