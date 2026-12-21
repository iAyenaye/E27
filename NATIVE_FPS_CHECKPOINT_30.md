# Checkpoint 30 — E27 live/replay cadence baseline

**Resume here. No higher-FPS build was implemented.** This commit adds tested captures, a repeatable input sequence, and handoff notes only. Keep the original game archive, startup checks and `main` unchanged. Count only newly simulated states that reach a successful blit at normal match speed. No interpolation, generation, repeat blits or accelerated match clock.

## Measured, not inferred from the FPS counter

| Qualified interval | Trace only: fresh blits / wall time | Full split: fresh blits / wall time |
| --- | ---: | ---: |
| Active match, advancing HUD clock | 136 / 8.432 s (16.129/s) | 135 / 8.377 s (16.115/s) |
| Automatic forward replay | 104 / 6.441 s (16.148/s) | 103 / 6.383 s (16.137/s) |

The paired audit passed its ±3% tolerance (match-clock rate delta −0.0853%, replay-slot rate delta −0.0635%). Both qualified intervals had zero repeats, stale/untracked blits, and commits without a fresh blit. The terminal commit is excluded from the half-open qualified intervals; the whole trace-only replay window includes one unmatched terminal commit. This is successful SWT presentation, not monitor scanout. Screens confirmed kickoff, the HUD advancing (01:18 to 02:30 stock, 01:17 to 02:30 split), pause, the highlighted **REPLAY** option, and the replay controls. The automation sent no input during playback; samples show forward slots 20→124 and 20→123 inclusive.

**Cadence check only, not gameplay parity.** Instant Play selected different teams (Stade Brestois–Fulham vs Parma–Nürnberg). Same input sequence and settings do not establish matched trajectories, contacts, camera, or a successful pause-to-live resume. No higher rate was tested.

## Reproduce

- E27 `51c78fe5936cd5d0d200240426afc78570c05c4b` plus this evidence-only commit. Follow [Checkpoint 29](NATIVE_FPS_CHECKPOINT_29.md). In a scratch checkout apply `handoff/native-fps/e27-stock-cadence-separation.patch` once, **not** the installer-only alternative. Use a clean `shinovon/KEmulator@f4c081e47801dd8dbedaf0e081fa7433dee88fe3`; run the installer with `--check`, then install and compile with JDK 8. The tested setup was Zulu 8u442, Linux Xvfb 1024×768×24 and SWT/GTK3, 352×416 game screen, 1×. Use separate clean homes with `AutoUpdate=1`, identical limiter/flush settings, and identical unmodified `stock.jar` (SHA-256 `74df26f197e80fe6723ec4172f6bfed0e7e6fe5bb6c2e7647cea44b728ef4646`).
- From each emulator home: `java -XX:ActiveProcessorCount=2 -Xverify:all -De27.trace=/absolute/new-trace.csv -De27.parity=true -jar KEmulator_x64.jar -screen 352x416 -jar stock.jar`. Use different trace paths, and for full split add `-De27.replaySplit=true` before the first `-jar`. The game cadence remains 62 ms.
- **Kickoff fix:** Wait until the lineup animation and **SKIP** prompt disappear and the 0–0 pre-kickoff banner is visible with the ball at center. *Then* press Pass (MIDP Num 5; physical **I** on the user's reference Windows setup). The Linux sequence followed Pass with a short Up hold. Confirm the HUD advances. Pause with right softkey (F2 in this setup), tap Down once, visually confirm **REPLAY** is selected, and confirm with Num 5. Let it play for at least 6 s without scrubbing. Exit normally to flush traces; the isolated test used SIGTERM's JVM shutdown hook. Don't request the prior stock clip/keymap again.
- The [recorded X11 driver](handoff/native-fps/checkpoint-30/e27-parity-drive.py) and [helpers](handoff/native-fps/checkpoint-30/ui.py) document the observed wait/key sequence. Coordinates and waits are for this sandbox layout, not a portable macro. For the next run select fixed teams. Retained raw traces and their `.samples.csv` companions are under `handoff/native-fps/checkpoint-30/`.

```sh
D=handoff/native-fps/checkpoint-30
python3 tools/test_e27_parity_audit.py
python3 tools/e27_parity_audit.py "$D/parity-stock.csv" "$D/parity-split.csv"
```

[Machine-readable checkpoint report](handoff/native-fps/checkpoint-30/e27-cadence-report.json).

## Next implementation step

1. Validate both modes at stock cadence with fixed teams and repeatable inputs. Include pause/resume, contact, camera response, and forward replay; compare actual game state, not just the counter.
2. Finish separating draw from simulation/input state at 62 ms. `b.run()` schedules repaint, `b.paint()` advances input counters, and `b.bP()` calls `f.o()` then `f.v()`. Five other call sites in `b` invoke `f.v()` too, including menu and replay paths. In pinned stock `f.v()` (see `javap -p -c`), the `aq` counter increments at bytecode offset 4573, `am` is written at 4646 and 4686, and the nearby particle path writes offsets and consumes RNG. The current six-helper split preserves original mutation call sites; it is not a pure-render separation. Preserve path-specific behavior, and do not move these mutations into `f.o()` unconditionally.
3. After the separation passes, run shorter real simulation steps with the same wall-time progression. Validate clock, players, ball, contacts, camera, input and replay; previous isolated ball prototypes drifted. Preserve pinned stock class hashing and explicitly verify candidate hook boundaries rather than accepting unrecognized builds. Report fresh blits and quality counters for live and replay before claiming any increase.
