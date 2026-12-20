# E27 native FPS — start here

**Goal:** up to 60 newly game-rendered frames per second from independently updated simulation states. No generated, interpolated, or intentionally repeated frames; no speed-up of match time. **Status:** tooling and offline simulation only. No playable high-FPS E27 JAR. `main` and the stock archive are unchanged; continue checkpointing on `native-fps`.

## Latest checkpoints

- [Checkpoint 15 — isolated 30–60 Hz ball simulation](NATIVE_FPS_CHECKPOINT_15.md): independently integrates ball state at each step. Invariants pass; the 60 Hz candidate fails stock rolling and bounce parity and is not integrated.
- [Checkpoint 14 — exact step clock](NATIVE_FPS_CHECKPOINT_14.md): deterministic 1–60 Hz deadlines and stall/debt accounting passed. Not a measured gameplay FPS result. FreeJ2ME stock rerun saw one startup-alert buffer and no gameplay.
- [Checkpoint 13 — KEmulator stock launch gate](NATIVE_FPS_CHECKPOINT_13.md): run the untouched extracted JAR in KEmulator and record the version, device/profile, exact launch result, match and replay behavior. No KEmulator result was available at checkpoint 15.
- [Checkpoint 12 — isolated 31 ms ground contact](NATIVE_FPS_CHECKPOINT_12.md): 21 paired fixtures against original `e.c()`; invariants pass, parity not demonstrated.
- [Checkpoint 10 — emulator present observer](NATIVE_FPS_CHECKPOINT_10.md): changed buffers are not proof of another simulation step. The observer distinguishes match-loop buffers from alerts, other phases, and consecutive repeats.
- [Checkpoint 9 — stock cadence and renderer calls](NATIVE_FPS_CHECKPOINT_9.md): `b.au=16` implies a nominal 62 ms interval; input counters live in `b.paint`; `f.v()` has six direct callers in `b` and writes camera, ball and other match state. A cap-only change or repeated draw cannot qualify.
- [Checkpoint 8 — standalone 31 ms timing probe](NATIVE_FPS_CHECKPOINT_8.md), [checkpoint 4 — airborne prototype](NATIVE_FPS_CHECKPOINT_4.md), [stock launch baseline](NATIVE_FPS_BASELINE.md), [initial map](NATIVE_FPS.md). Standalone results are not E27 match FPS.

## Resume in this order

1. **Launch the untouched stock JAR in KEmulator first.** Enter a match and try a replay. If it reports the same name/vendor alert as FreeJ2ME, obtain a legitimately working distribution or documented setup. Leave startup checks intact.
2. **Record a stock baseline** for match and replay: match clock versus elapsed time, inputs, camera, ball/player motion, bounces and contacts, and actual presents.
3. **Separate update and draw at stock cadence.** Preserve order and side effects at every `f.v()` caller, including replay and non-match paths. Verify the refactor against stock before changing the rate.
4. **Raise simulation cadence only when genuine steps preserve gameplay.** Use the clock and ball tests as prototypes, not drop-in replacements. Address the stock fixture discrepancies and add player/contact, ownership, boundary and replay cases. Preserve input/decision timing and gameplay speed.
5. **Verify native match FPS.** Log independently completed simulation IDs at actual presents; report presents without a new ID, skipped IDs, and elapsed time separately. Don’t count the desktop capture rate, extra paints, menu callbacks or synthetic frames as gameplay FPS. Test an active match and replay before advertising a rate.
