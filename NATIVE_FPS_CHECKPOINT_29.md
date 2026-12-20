# Checkpoint 29 — E27 native-FPS runtime handoff

**Resume here. The diagnostic code is ready; higher FPS is not implemented or verified.** The original game JAR and `main` are unchanged. Count only independently simulated game states that reach a successful emulator blit at normal match speed. No generated/interpolated frames, duplicate redraws, FPS overlay changes, or running the game faster.

## Reuse this evidence; do not ask the player to repeat it

- The player already supplied a stock gameplay recording: kickoff and the match clock advance at 1×; **REPLAY** is visibly highlighted at about **00:47**, and replay mode is visible from roughly **00:48–01:03**. Use this as a navigation reference, not a trace, proof of a particular frame count, or evidence for the patched run.
- The player explicitly confirmed kickoff is **Pass**: physical **I** → MIDP **Num 5**. On the reference Windows install **B** was left softkey, **N** right softkey, **Enter** center, and the arrow keys the directional pad. These are bindings, not a record of which pause/replay keys were pressed. Follow the on-screen menu and highlight **REPLAY** rather than replaying historical blind input sequences. For another emulator keymap use the equivalent MIDP control; don't hardcode the physical I key.
- Reference install: **KEmulator nnx64 2.21.1**, Windows 10 amd64, Eclipse Adoptium Java 25.0.5. This is separate from the pinned instrumented build below. No need to ask for the same version, keymap, log, or video again. The recording, screenshots, and raw log are not needed in the public repository.
- [Checkpoint 28](NATIVE_FPS_CHECKPOINT_28.md) measured **16.159 vs 16.165 fresh successful SWT blits/s** in match-labelled windows (trace only vs full split). It did **not** prove an advancing clock or forward replay in the paired windows. [Checkpoint 22](NATIVE_FPS_CHECKPOINT_22.md) measured a separate stock live/replay reference (~16.150 / 16.187 fresh blits/s). Neither is a higher-FPS result.

## What this checkpoint adds

- [`E27Trace.java`](tools/kemulator/E27Trace.java): with both `-De27.trace=...` and `-De27.parity=true`, writes a companion `<trace>.samples.csv`, using the exact commit timestamp, phase and state ID from the existing trace. It reads `f.R` (ticks), `f.U` (HUD scale), and `f.S` (regular-time end) after stock live updates, and records the replay ring slot on replay commits. The stock HUD uses `R * U / 16` during regular time. No timing changes or game-field writes. Without parity enabled, the normal CSV format and trace behavior stay as before.
- [`e27_parity_audit.py`](tools/e27_parity_audit.py) matches each sample to exactly one commit, requires a continuous advancing regular-time match span and a later forward-slot replay window, and reports clock/slot cadence plus fresh, repeated, stale, untracked and not-freshly-presented counts. Slot order alone does not distinguish automatic playback from manual stepping. A passed rate comparison alone is not gameplay parity. [`test_e27_parity_audit.py`](tools/test_e27_parity_audit.py) covers positive and negative cases.
- **Verified in scratch:** applied the full separation patch (not the installer-only alternative); verified pinned KEmulator source and original game JAR hashes; rebuilt base and x64 with Zulu JDK 8u442. `TestReplaySplitIntegration` passed with `-Xverify:all` for neither flag, trace + parity, split only, and split + trace + parity, in separate JVMs. Disassembly confirmed the probe reads the stock HUD fields; a Java capture smoke test verified the sidecar join, held slot and 159→0 wrap. Python regression tests passed. **Not verified:** active-match and forward-replay runtime capture with this probe or a higher rate. The reported smoke tests do not launch an active match.

## Next action: obtain the two instrumented runs

1. In a scratch checkout of this branch, run `git apply handoff/native-fps/e27-stock-cadence-separation.patch` **once**. The parity diagnostics are already in this commit; no separate diagnostic patch is required. Don't apply `e27-replay-installer.patch` as well. Use clean `shinovon/KEmulator@f4c081e47801dd8dbedaf0e081fa7433dee88fe3` and run `python3 tools/kemulator/install_e27_replay_split.py /path/to/KEmulator --check`, then without `--check`, and build with JDK 8 via upstream `compile.sh`. See [pinned runtime setup notes](handoff/native-fps/checkpoint-28/RUN_NOTES.md) and [checkpoint 24](NATIVE_FPS_CHECKPOINT_24.md) for launch prerequisites and loader smoke-test instructions. Stock JAR SHA-256: `74df26f197e80fe6723ec4172f6bfed0e7e6fe5bb6c2e7647cea44b728ef4646`. Do not rerun loader verification unless relevant code or runtime changes or troubleshooting requires it.
2. Use equivalent separate homes with the same original `stock.jar`, clean/equivalent RMS, same teams and input sequence, device, renderer (SWT), async flush, limiter, and **1×**. Keep x-ray off. Use new absolute trace paths. Launch from each built emulator home:

   ```sh
   java -Xverify:all -De27.trace=/absolute/test/trace-only.csv -De27.parity=true -jar KEmulator_x64.jar -screen 352x416 -jar stock.jar
   java -Xverify:all -De27.trace=/absolute/test/full-split.csv -De27.parity=true -De27.replaySplit=true -jar KEmulator_x64.jar -screen 352x416 -jar stock.jar
   ```

3. In each, enter Instant Play, clear any tutorial or intro, and **press Pass (Num 5)** at kickoff. Verify the ball leaves the centre and the HUD clock advances. Aim for at least 10 s of active play. Check pause/resume, re-pause, visually highlight **REPLAY** before confirming, and let it visibly run forward for at least 6 s without holding controls or scrubbing. Leave replay for a menu, then exit normally to flush the two CSVs per run. Preserve timestamps/clock values, input sequence, replay direction, and observations of ball/player motion, contact, camera, and pause transitions. Check that the probe's HUD readings match what was shown; do not recycle earlier match-labelled kickoff windows.
4. Keep the sidecars beside their traces and run:

   ```sh
   python3 tools/test_e27_parity_audit.py
   python3 tools/e27_parity_audit.py /absolute/test/trace-only.csv /absolute/test/full-split.csv
   ```

   Preserve the raw traces and report. Default check uses ≥5 seconds of qualifying activity per phase and ±3% cadence tolerance, a diagnostic threshold rather than a release rule. Compare match clock versus wall time and replay ordering **as well as** matched visual/behavioral outcomes. The blit count is not monitor scanout. If possible, do this in scratch without another ask to the player; only request a **new instrumented** capture if execution is genuinely blocked, not another stock clip/log/keymap.

## After stock-cadence parity

The live cadence remains `1000 / 16` (integer **62 ms**). `b.run()` gates repaint, `b.paint()` advances input counters, and `b.bP()` calls `f.o()` then `f.v()`. `f.v()` is used by other paths and still contains state writes. Finish isolating simulation/input/timer/physics/replay mutations from drawing; then implement shorter real simulation steps and validate clock speed, physics/contacts, trajectories, input behavior, camera and replay sequencing before judging FPS. Earlier standalone ball tests drifted; don't promote unchanged. Keep the stock trace's hash guard intact; if a candidate changes the instrumented class, explicitly verify and version that candidate's hook boundaries instead of accepting unknown builds. Report fresh successful blits, quality counters, and clock-vs-wall rates separately for live and replay. Do not claim a gain until a measured build passes those checks.
