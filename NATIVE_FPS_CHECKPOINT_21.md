# Checkpoint 21 — stock E27 state-to-blit baseline

Stopped here at the user's request. No higher-FPS build was produced. No game bytes, cadence settings, startup checks, or `main` were changed.

## Runtime and provenance

- Got the stock game running past the display blocker in [checkpoint 20](NATIVE_FPS_CHECKPOINT_20.md). The test used Xvfb at 1024×768 with a working XKB compiler and an in-process Debian GdkPixbuf decoder for SWT; OpenJDK 17.0.19; and KEmulator nnx64 2.22.1 at `f4c081e47801dd8dbedaf0e081fa7433dee88fe3`, with its Java launcher agent.
- Verified the original game JAR SHA-256: `74df26f197e80fe6723ec4172f6bfed0e7e6fe5bb6c2e7647cea44b728ef4646`. The original emulator launched it unchanged. For measurement only, used the [checkpoint 19](NATIVE_FPS_CHECKPOINT_19.md) tracer with its pinned source hashes verified: SWT, async flush, 240×320 preset, default 30 FPS emulator limit, 1× speed.
- Started Single Player → Instant Play, skipped the first-run tutorial via the in-game pause menu, then observed the CIV–NZL kickoff screen. The clock showed `00:00` at both sampled endpoints; the ball was not put into play.

## What was measured

`python3 tools/e27_trace_audit.py --trace e27-match-replay.csv` reported a 38.571393215 s match-tagged window at kickoff: **623 completed updates and 623 first-time state IDs presented by SWT**, or **16.151867 fresh-state blits/s**. There were 0 repeated, stale, or untracked blits and 0 committed states without a fresh presentation in that window. The preceding 9.424 s window in that CSV was tutorial time. Another 37.704 s capture was also tutorial time, not a timed match.

This verifies state-to-blit provenance at stock cadence at kickoff. It does not establish distinct on-screen motion, timed gameplay parity, replay cadence, or an FPS increase. Despite the scratch CSV's name, it contains **no replay window**.

## Resume

1. Take kickoff and capture at least 30 seconds of moving play with an advancing match clock. Pause, select Replay, and record a separate forward-playing window with no scrubbing. Retain the source-state CSV and compare game-clock advance against elapsed wall time.
2. Make the update/draw split at stock cadence first; compare input, match clock, camera, ball and player behavior, collisions, and replay transitions. Only then test an increase in genuine simulation cadence. Do not count interpolated, synthetic, or repeated frames as extra FPS.
