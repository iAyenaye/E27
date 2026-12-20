# E27 native FPS — checkpoint 25

**Stop point: the replay-split installer is repaired and the split runs in a regular match at stock cadence. No higher-FPS build exists.** These are historical results from the installer-only patch; start with the [current handoff](NATIVE_FPS_NEXT.md).

## Base and changes

- E27 `native-fps` base: `1918bee75eab169c908e359da3214568c41407bc` ([checkpoint 24](https://github.com/iAyenaye/E27/blob/1918bee75eab169c908e359da3214568c41407bc/NATIVE_FPS_CHECKPOINT_24.md)).
- `e27-replay-installer.patch` fixes malformed Python string literals in `tools/kemulator/install_e27_replay_split.py`. It does not change the visitor order, default flags, pin checks, original archive, game startup checks, or 62 ms game cadence.
- Rebuilt the base and x64 frontend from pinned KEmulator `f4c081e47801dd8dbedaf0e081fa7433dee88fe3` with JDK 8. The stock JAR SHA-256 was `74df26f197e80fe6723ec4172f6bfed0e7e6fe5bb6c2e7647cea44b728ef4646`.
- The checkpoint 24 class-loader test passed `-Xverify:all` in all four trace/split flag combinations. Trace-only and combined mode both emitted 1 `liveUpdate`, 2 `liveDraw`, 1 `replaySlot` and 1 `replayDraw` hook in `f.class`.

## Runtime evidence

In the Xvfb/SWT run at stock game cadence with the optional split enabled, the game passed through the tutorial into Instant Play. The pause screen showed **Resume Match**. The audited CSV had two closed match-labelled windows; only the later window is used as regular-match evidence.

| Window | Duration | Completed states | Fresh SWT blits | Fresh/s | Repeat / stale / untracked |
|---|---:|---:|---:|---:|---:|
| Early transition (excluded) | 4.092 s | 66 | 66 | 16.129 | 0 / 0 / 1 |
| Regular match | 18.001 s | 291 | 291 | 16.166 | 0 / 0 / 0 |

[The raw trace](handoff/native-fps/e27-split-live.csv) and [the input sequence](handoff/native-fps/e27-capture-actions.txt) are in this repository. The screenshot sequence from the original checkpoint archive was not copied here. The screenshots show the pause menu's Replay option, but the scripted selection opened Formation, not Replay. No split-enabled replay was captured. The match clock could not be read reliably from the screenshots. These are successful SWT blits carrying fresh state IDs, not monitor scanout, a stock-vs-split parity result, or a frame-rate gain. [Checkpoint 22](https://github.com/iAyenaye/E27/blob/1918bee75eab169c908e359da3214568c41407bc/NATIVE_FPS_CHECKPOINT_22.md) remains the separate stock reference (16.150 live and 16.187 forward-replay fresh blits/s).

## Resume here

1. Apply the installer patch on top of checkpoint 24 and follow its pinned build and four-mode verification instructions. The patch is against the E27 repository, not KEmulator.
2. Repeat the same live-match sequence with tracing and split off/on in otherwise identical settings. Select **Replay** explicitly in both runs and audit forward playback. Capture readable match clock against wall time, replay slot order and transitions, camera, ball/player behavior and contacts. Do not infer parity from similar rates.
3. Keep the stock cadence until that parity check and the remaining update/draw separation pass. Then test shorter game-simulation steps and report fresh states that reach successful blits, along with dropped states and match-clock speed. Repaints, generated/interpolated frames and faster match time do not count toward 60 FPS.
