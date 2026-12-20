# E27 native FPS — start here

**Goal:** up to 60 frames per second, each game-rendered from a freshly advanced game state. No generated/interpolated frames, deliberate repeats, or match speed-up. **Status:** working KEmulator reference and offline tools; no playable high-FPS E27 JAR. Work on `native-fps`; leave `main`, the stock archive, and startup checks untouched.

## Checkpoints

- [Checkpoint 20 — stop point and runtime blocker](NATIVE_FPS_CHECKPOINT_20.md): stock and instrumented KEmulator sources compiled; the sandbox could not start the SWT display, so no actual gameplay trace yet. Resume on the working KEmulator setup.
- [Checkpoint 19 — opt-in KEmulator state-to-blit tracing](NATIVE_FPS_CHECKPOINT_19.md): installer and in-memory hooks built against pinned nnmod source. No stock gameplay trace or higher-FPS build yet.
- [Checkpoint 18 — pin stock update and KEmulator display boundaries](NATIVE_FPS_CHECKPOINT_18.md): verified stock bytecode offsets and mapped the screen-copy and SWT display-blit boundaries on a pinned KEmulator source revision. No runtime trace yet.
- [Checkpoint 17 — audit game-state IDs at presents](NATIVE_FPS_CHECKPOINT_17.md): tested offline analyzer separates fresh, repeated, stale, and untracked presents for match and replay. The missing piece is an actual emulator trace with completed update IDs attached to the specific buffers presented.
- [Checkpoint 16 — KEmulator match and replay reference](NATIVE_FPS_CHECKPOINT_16.md): user recording shows live play, replay, and return to play. Not a native FPS measurement; exact JAR/profile still to record. The clip was not uploaded to GitHub.
- [Checkpoint 15 — isolated 30–60 Hz ball simulation](NATIVE_FPS_CHECKPOINT_15.md): independent steps work offline, but rolling and bouncing differ from stock. Not integrated.
- [Checkpoint 14 — exact step clock](NATIVE_FPS_CHECKPOINT_14.md): deterministic 1–60 Hz deadlines and stall/debt accounting passed offline.
- [Checkpoint 13 — stock setup and hash](NATIVE_FPS_CHECKPOINT_13.md): reference JAR and validation steps. FreeJ2ME had an alert before gameplay; the working KEmulator run is a separate result.
- [Checkpoint 12 — isolated 31 ms ground contact](NATIVE_FPS_CHECKPOINT_12.md): 21 paired fixtures against stock `e.c()`; parity not demonstrated.
- [Checkpoint 10 — emulator present observer](NATIVE_FPS_CHECKPOINT_10.md): changed buffers are not proof of another simulation step.
- [Checkpoint 9 — stock cadence and renderer calls](NATIVE_FPS_CHECKPOINT_9.md): `b.au=16` means a nominal 62 ms interval. Input counters are in `b.paint`; `f.v()` has six direct callers in `b` and mutates state. Neither a cap change nor extra draws qualify.
- [Checkpoint 8 — standalone timing](NATIVE_FPS_CHECKPOINT_8.md), [checkpoint 4 — airborne prototype](NATIVE_FPS_CHECKPOINT_4.md), [stock launch baseline](NATIVE_FPS_BASELINE.md), [initial map](NATIVE_FPS.md).

## Resume in this order

1. Use the working KEmulator setup. Record the JAR hash, emulator version/profile and configured speed/cap. Apply the checkpoint 19 tracer to pinned KEmulator nnmod and capture stock cadence. Carry the originating state ID with the specific buffer and log replay separately; validate the trace with `python3 tools/e27_trace_audit.py --trace trace.csv`. Do not infer IDs from paint callbacks, overlay FPS, changed pixels or video frames.
2. At stock cadence, separate state updates from drawing while preserving side effects and order at every `f.v()` caller. Compare instrumented stock with the refactor: inputs, match clock vs wall time, camera, motion, collisions and replay transitions.
3. Raise cadence only after the split preserves gameplay. Treat offline ball/clock tools as prototypes; cover player contact, ball ownership, boundaries and replay. Report fresh-state presentations per second, repeats, skipped states and match-clock speed independently; test live play and replay before claiming any FPS target.
