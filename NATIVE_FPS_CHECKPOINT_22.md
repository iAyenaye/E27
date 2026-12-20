# Checkpoint 22 — stock live-match and replay state-to-blit baseline

**Status:** stock measurement completed; higher-FPS support is not implemented. No game code, original JAR, startup checks, or `main` branch was changed. No candidate build is claimed.

## Goal and integrity

Continue only toward fresh, game-simulated states rendered at a higher rate. Do not count duplicate, interpolated, generated, or merely repainted frames; do not accelerate the match to inflate FPS. This checkpoint records a stock baseline for the next implementation and comparison.

## Runtime and provenance

- Repository state under test: `native-fps` at `278435d78000b73df24daa6fb014a8a8ad8b003a`.
- Original E27 JAR SHA-256: `74df26f197e80fe6723ec4172f6bfed0e7e6fe5bb6c2e7647cea44b728ef4646`; launched without game-byte changes.
- Pinned KEmulator nnmod source: `f4c081e47801dd8dbedaf0e081fa7433dee88fe3`; used the checkpoint 19 SWT state-to-blit tracer, with its source-hash checks.
- Test settings: Xvfb 1024×768, SWT, 240×320 game preset, async flush, KEmulator default 30 FPS limiter, 1× emulator speed.
- The trace assigns IDs at completed live-update/replay-slot boundaries and carries their provenance to a successful SWT blit. It is a successful emulator blit measurement, not physical monitor scanout.

## Capture and audit

The trace was audited with `python3 tools/e27_trace_audit.py --trace e27-stock-motion.csv`. It has three closed observation windows:

| Window | Duration | Completed state IDs | Fresh presents | Fresh state presents/s | Repeated / stale / untracked |
|---|---:|---:|---:|---:|---:|
| Short pre-play/transition window (excluded) | 7.006 s | 113 | 113 | 16.129 | 0 / 0 / 1 |
| Live match, from play through pause | 38.576 s | 623 | 623 | 16.150 | 0 / 0 / 0 |
| Forward replay, no scrubbing | 9.452 s | 153 | 153 | 16.187 | 0 / 0 / 0 |

The live window had no completed IDs left without a fresh presentation. The replay window also presented every observed replay slot as a fresh state; the capture began and ended within that replay, so it does not characterize all replay transitions. The lone untracked present belongs to the excluded short window.

The screenshot sequence records active play at `00:16` and later `10:04`, then the pause menu’s Replay selection and forward-playback scenes sampled at approximately +2, +5 and +8 seconds. This confirms that the capture reached moving play and forward replay, rather than an idle kickoff. The clock readings are observations, **not** a parity result: there was no same-input stock-vs-candidate comparison, and the match clock must be separately compared with wall time before claiming gameplay-speed preservation.

## Artifacts and reproducibility

The measured raw trace was `e27-stock-motion.csv`; the companion overview image was `e27-stock-motion.png`. In this conversation the files are named `e27-stock-motion.csv` and `e27-stock-motion.png`. The trace contains the exact event timestamps and IDs underlying the table. Repeat the pinned checkpoint 19 tracer procedure with a fresh CSV path; enter a match, skip the tutorial, take kickoff, play without forced paint, pause, select Replay, let it play forward without scrubbing, and exit normally to flush the trace. Keep emulator speed, limiter, profile, renderer, and game JAR fixed and record them.

## What this does and does not establish

It establishes a stock live-match and forward-replay state-to-successful-SWT-blit baseline of about 16.15 fresh states/s under this recorded setup, with no repeats or stale presents in the measured gameplay windows. It does **not** implement or demonstrate higher FPS, prove match-clock parity, establish frame-monitor scanout, or show a stock-cadence update/render refactor. The archive has decompiled Java as reference, not a verified original source build; stock `f.v()` is called from several paths and contains state writes. Raising the global cap or invoking that stateful path more often remains unsafe. The isolated higher-rate ball prototype also has trajectory drift.

## Resume from here

1. Preserve this trace as the stock baseline; record fixed inputs and comparable match/replay checkpoints. Do not interpret presentation count alone as gameplay parity.
2. First derive and test a stock-cadence update/draw separation against input semantics, match clock vs wall time, camera, players, ball, contacts, boundaries, pause, and replay. Use state snapshots or deterministic repeated scenarios where possible. Do not promote a prototype that changes game behavior.
3. Only after that gate passes, implement genuinely advanced simulation states at a higher cadence while preserving gameplay time. Rebuild/preverify the MIDP classes as required, then run the same tracer and matched gameplay/replay tests. Report fresh-state rate, repeats, skipped states, clock progression, and trajectory parity separately.

**No higher-FPS game build was produced in this checkpoint.**