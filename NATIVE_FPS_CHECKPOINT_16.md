# Checkpoint 16 — working KEmulator reference

**Status:** User reports that E27 runs well in KEmulator. Their submitted 92.834-second Bandicam clip confirms live gameplay and replay on that setup. This clears the functional match/replay check on the user's setup; it is not a byte-for-byte verification of the repo JAR or a native FPS measurement. No gameplay files changed. The recording itself is not in this repository.

| Approx. video time | Visible behavior |
| --- | --- |
| 0:00–0:08 | Match settings and loading |
| 0:09–1:12 | Live match |
| 1:13–1:24 | Replay (R marker and playback controls) |
| 1:25–1:33 | Return to live match |

Keep this as a visual reference for match-clock behavior, camera, motion and the return from replay. The clip's encoding rate and the emulator overlay are not counts of newly simulated game states presented by the game. The exact KEmulator version/device profile and checksum of the JAR used in the clip are not known. For a controlled A/B run, record these plus emulator speed/limiter settings, use the same teams/settings/inputs, and time uninterrupted play and replay separately. Repo reference JAR SHA-256 and launch steps: [checkpoint 13](NATIVE_FPS_CHECKPOINT_13.md). The FreeJ2ME startup alert remains a separate result; leave startup checks intact.

## Next implementation gate

At unchanged stock cadence, trace completed active updates and actual buffer presents separately. `b.bP()` calls `f.o()` at bytecode offset 25 and `f.v()` at 28; `f.o()` has early returns at 6 and 13, and `f.v()` also mutates state. Neither entries to `f.o()` nor calls to `f.v()` alone are valid frame counters. Capture match/replay traces separately. Before any rate change, verify that a split preserves the original ordering, state transitions, input behavior and match clock.
