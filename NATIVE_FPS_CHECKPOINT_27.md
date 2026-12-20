# E27 native FPS — checkpoint 27

**Stopped for handoff. Higher FPS is not implemented or verified.** The stock archive, startup checks, 62 ms cadence and `main` are unchanged. Only independently simulated states presented at normal match speed count. Do not count interpolation, generated frames, duplicate redraws, or updates that never reach a successful blit.

## What was verified

- Base: E27 `native-fps` at `1731d00f8903964384762b1afa3f41fbb732a8e4`. See [the existing implementation handoff](NATIVE_FPS_NEXT.md) and [checkpoints 24](NATIVE_FPS_CHECKPOINT_24.md), [25](NATIVE_FPS_CHECKPOINT_25.md), and [26](NATIVE_FPS_CHECKPOINT_26.md).
- Applied [the existing full stock-cadence separation patch](handoff/native-fps/e27-stock-cadence-separation.patch) in scratch only. It is an **alternative** to the installer-only patch, not a patch to apply on top of it. No runtime code or binary is changed by this checkpoint.
- Verified emulator source hashes and stock JAR SHA-256 `74df26f197e80fe6723ec4172f6bfed0e7e6fe5bb6c2e7647cea44b728ef4646`. Built pinned `shinovon/KEmulator@f4c081e47801dd8dbedaf0e081fa7433dee88fe3` base and x64 with Zulu JDK 8u442. `TestReplaySplitIntegration` passed with `-Xverify:all` in four separate modes: both flags off, trace only, split only, and both on. This verifies loading, not gameplay parity.
- Started SWT on 1024×768 Xvfb after supplying Debian GdkPixbuf 2.42.10 and its matching `libjpeg.so.62`. For the first run, setting `AutoUpdate=1` in KEmulator's working `home/property.txt` selected manual emulator updates. Accepted the separate Application Settings dialog and explicitly focused the game window before sending keys. The full patch booted to the game menus.
- The [navigation probe](handoff/native-fps/checkpoint-27/e27-single-player.py) reached into the menu sequence but did not yield an auditable live-match or forward-replay window. It requires Linux X11/XTest, Python with Pillow, the companion [input helper](handoff/native-fps/checkpoint-27/uitest.py), and the original 1024×768 Xvfb layout on `DISPLAY=:99`; adjust dialog coordinates as needed. It is not a match/replay test.

## Evidence and resume point

Historical only: [checkpoint 22](NATIVE_FPS_CHECKPOINT_22.md) measured **16.150 fresh-state SWT blits/s live** and **16.187/s in forward replay** on stock. [Checkpoint 25](NATIVE_FPS_CHECKPOINT_25.md) got **16.166/s live** with the **installer-only** split at stock cadence. These are not new measurements, monitor scanout, or evidence of a rate increase.

1. Follow checkpoint 24's pinned build instructions, using the full patch in a clean scratch worktree. Repeat the same Instant Play match twice, trace-only and full split, with the same inputs, renderer, limiter, and 1× speed. Confirm kickoff and a readable advancing match clock, then explicitly select **Replay** (not Formation) and confirm forward playback.
2. Verify stock-cadence parity before changing time steps: match clock versus wall time, player and ball motion, contact, camera, pause and transitions, and replay slot order. Audit closed windows with `tools/e27_trace_audit.py`.
3. Finish separating state mutations from drawing, then test genuinely shorter simulation steps. `b.run()` schedules repaint using `1000 / au`, but `b.paint()` advances input counters, `f.o()` advances live state, and `f.v()` still mutates state at multiple call sites. Raising the cap or shortening the wait alone is not a fix. Earlier standalone higher-rate ball tests drifted from stock.
4. Report live play and replay separately: capture duration, committed updates, distinct new states that reach successful blits, dropped/repeated/stale/untracked states, and match clock versus wall time. Do not claim higher FPS until measured.
