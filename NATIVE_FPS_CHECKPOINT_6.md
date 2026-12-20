# Checkpoint 6 — user emulator capture (probe only)

Starting point: [checkpoint 5](NATIVE_FPS_CHECKPOINT_5.md). This capture runs the **standalone Native 31 ms probe**, not E27 gameplay. The clip's HUD reads `14 sim/s 14 draw/s` near 2 s, drops to `2 sim/s 2 draw/s` around 5 s, and is mostly 1–3/s thereafter. Around 16 s the step counter is 63. The submitted MP4 has 99 video samples over a 17.933 s container duration and irregular video timestamps; its nominal 30 fps is not the emulator's distinct-present rate. Source: user's `bandicam 2026-12-20 20-06-08-382.mp4`; not stored in Git.

The original probe schedules the simulation via `Display.callSerially` and computes both rates inside `paint`. Low simultaneous values do not distinguish a delayed timer, serial callback backlog, slow painting, or an emulator display bottleneck. They also do not supersede the checkpoint 5 FreeJ2ME result, which used a separate present counter and a different runtime.

Next: test a separate clock-thread probe with bounded simulation state, compare simulation/paint/present rates, and retain the frozen checkpoint 5 probe for A/B comparison. Do not change the game's frame cap or claim a match result until the unmodified game reaches a match with its startup checks intact. No interpolation, generated frames, or stock JAR changes in this checkpoint.
