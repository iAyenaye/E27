# E27 native FPS — checkpoint 26 (handoff)

**Status: no higher-FPS implementation was completed in this checkpoint.** This is a documentation-only handoff for the next contributor. Do not claim 60 FPS or count redraws, generated/interpolated frames, or faster match time as real FPS.

## Branch and scope

- Continue on `native-fps`; leave `main`, the stock game archive, and startup checks untouched.
- No source, archive, limiter, or emulator changes were made by the latest attempt. This checkpoint adds no runtime code.
- The previous attempt did not have a valid coding worktree available and stopped rather than make an unverified game-loop change.

## Evidence status

- The latest attempted screenshots/measurements from that attempt were on the pre-kickoff screen, not live gameplay. **Discard those FPS numbers as evidence of match performance or improvement.**
- Its attempted replay selection opened Formation, so it did not verify replay.
- The latest valid repository handoff remains [NATIVE_FPS_NEXT.md](NATIVE_FPS_NEXT.md), with the background in [NATIVE_FPS_CHECKPOINT_25.md](NATIVE_FPS_CHECKPOINT_25.md). Those records say no playable higher-FPS E27 build exists. Checkpoint 25's split-enabled regular-match capture measured 291 fresh states/blits in 18.001 seconds (16.166/s) at the unchanged nominal 62 ms cadence; it is not a frame-rate gain or parity proof, and split-enabled replay was not captured.
- Earlier stock live/replay baseline and detailed method are in [NATIVE_FPS_HANDOFF.md](NATIVE_FPS_HANDOFF.md).

## Resume requirements

1. Read `NATIVE_FPS_NEXT.md`, checkpoint 25, and checkpoint 24 before editing. Treat their patches as alternatives where noted; use a clean worktree and verify before applying.
2. Obtain a working SWT runtime and reproduce a regular live match and forward replay. Explicitly confirm the Replay option was entered. Compare stock and candidate at 1x speed with the same inputs/settings; audit readable match-clock progression, player/ball motion, contacts, camera, pause, replay order/transitions, and state IDs at successful blits.
3. Keep the stock cadence until update/draw separation and gameplay/replay parity are established. Do not just lower sleep or raise a present cap.
4. Only then test genuinely shorter simulation steps. Report duration, committed simulation updates, distinct new states that reach successful blits, dropped/repeated/stale/untracked states, and match-clock versus wall-time progression separately for live play and replay. No interpolation or frame generation.

This checkpoint records the stop point and invalidated test evidence only; it does not change the implementation status.