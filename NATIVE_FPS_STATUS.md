# E27 native-cadence work — current status

**Checkpoint date:** 2026-12-21  
**Branch:** `checkpoint/current-status-2026-12-21` (branched from `native-fps`; do not merge or push to `main` without separate review)  
**Purpose:** hand off reproducible findings and next steps. This is not a release note: **no patched game JAR has been built or validated.**

## Latest run update (2026-12-21)

This update supersedes earlier continuation suggestions where they conflict with the current request: preserve the original startup checks and original JAR, keep the simulation tick at 62 ms, do not retry the 2x/3x/4x physics candidates, and do not begin interpolation or a faster render cadence until all parity gates pass.

### What changed / what passed

- No repository gameplay source, `main`, original JAR, manifest, or startup check was changed. No release/candidate JAR was produced. The test stock JAR extracted from the checkpoint archive was byte-identical to SHA-256 `74df26f197e80fe6723ec4172f6bfed0e7e6fe5bb6c2e7647cea44b728ef4646` (8,806,950 bytes).
- The stock-only CP15 fixture run reproduced the checkpoint's stock rows exactly: 153 trajectory rows, 3 contact rows and 3 summary rows. The run intentionally omitted all higher-frequency candidate loops; no 2x/3x/4x candidate was retried. Result: `e27-ball-fixture-results.txt` in the work session (not committed to this repo).
- Partial static inspection confirmed `b.paint()` increments `b.p` and mutates `b.c[0..9]`; `b.bP()` conditionally changes state 64/62 then calls `f.o()` followed by `f.v()`; replay dispatch reaches `b.bR()`, which calls `f.v()` while replay is active. `f.v()` contains replay-slot advancement/recording and other writes, so it cannot be moved wholesale to an unconditional update helper. This is not yet the requested full audit: gameplay writes, every RNG call, frame counters, and the full count of position read sites have not been enumerated. No renderer refactor was chosen.

### Baseline, verification and emulator results

- Exact untouched-stock check: SHA-256 above; original manifest and startup checks left intact.
- Strict CLDC verification: **tool unavailable; no verifier attempt was run.** Exact availability check: `command -v preverify` → no path / exit 1. A 30-minute CLDC verification session could not be started because no CLDC `preverify` tool and target API classpath are installed. KEmulator's bundled `preverify.exe`/`preverify2.exe` are Windows executables and were not treated as a runnable strict verifier here. No CLDC compatibility claim is made.
- FreeJ2ME pinned source `eb4ac87e9a0b212ba701691eb67ee4892b2b1173`, launched headless with the untouched stock JAR using the test harness (`timeout 24s slim/bin/java -Djava.awt.headless=true -cp classes Smoke`). Result: FreeJ2ME displayed the game's original `It appears that the game name or vendor has been modified.` alert and stayed there. Startup checks were not bypassed; this yielded no gameplay.
- KEmulator nnx64 v2.22.1 was also launched under an Xvfb display with `-XX:ActiveProcessorCount=2 -Xverify:all` and the stock JAR. It started the emulator shell but failed before a game run: the slim Java image lacked `java.util.logging.Logger`, and SWT also reported `SWTException: Invalid image`. This is an environment/emulator launch failure, not a gameplay result or a strict CLDC check. No compatible-emulator gameplay run is complete.
- No two-run stock gameplay trace, live-play or forward-replay state/RNG comparison, or pause/resume capture was obtained. No first divergent tick/field exists because capture did not reach the match. No simulation tick rate, successful blits/sec, distinct rendered frames/sec, frame pacing, input-to-screen latency, or interpolation delay was measured. No 30 FPS or 60 FPS result is claimed.
- No recorder source was successfully built or saved. The first instrumentation compile failed because the slim JDK could not read ASM JARs (`error: No file system provider is available to handle this file: input/asm.jar` and `input/asm-tree.jar`; `jdk.zipfs` was not linked). Do not mistake the failed draft for a working recorder.

### Exact commands/results and next step

Existing stock-only fixture commands (from the isolated checkpoint copy; the local `Checkpoint15Ball.java` test copy removed the higher-frequency loop):

```sh
slim/bin/javac -cp classes -d classes Checkpoint15Ball.java
slim/bin/java -Djava.awt.headless=true -cp classes:src/stock.jar Checkpoint15Ball cp15
```

Row comparison against `handoff/native-fps/checkpoint-31/cp15-trajectories.csv.part01` through `.part03`, `cp15-contacts.csv`, and `cp15-summary.csv` selected only `model=stock_class`; all rows matched: 153 / 3 / 3. The splitter oracle did not run any rate candidates.

Next exact command: extract and verify the original stock JAR, then create the existing fixed-seed **test-only** fixture (do not overwrite the stock file):

```sh
unzip -p eFootball_2027_Fixed.jar.zip eFootball_2027_Fixed.jar > /tmp/e27-stock.jar && python3 handoff/native-fps/checkpoint-31/e27-seed-stock-fixture.py /tmp/e27-stock.jar /tmp/e27-stock-seeded-test.jar
```

After this checkpoint, first make ASM usable with the installed Java toolchain (or use a full JDK including `jdk.zipfs`), then build a fail-closed test-only recorder for a tick boundary and RNG/replay consumption. Before any renderer work: run stock twice with matching fixed teams, initial setup, seed and tick-indexed inputs in live play and separately in forward replay; compare every tick; diagnose any harness mismatch; then complete the audit and validate the stock ball fixtures. If emulator startup remains blocked, stop at the last passing stage. Keep `main`, startup checks and original JAR untouched; do not claim parity or FPS without observed measurements.

---

## Executive status

The stock game JAR remains the only runnable game artifact in this work. Offline analyses and test utilities exist, but no deterministic full-match stock/candidate capture, production bytecode rewrite, CLDC preverification, or two-emulator candidate test has been completed. Preserve the original startup/name/vendor checks and leave `main` untouched. Do not use KEmulator hooks or emulator APIs in the shipped code; KEmulator is only one possible external test bench.

The repo inventory at the checkpoint found 29 root-level `NATIVE_FPS*.md` notes (25 numbered notes and four overview/baseline/handoff/next notes), not 30. They are superseded by this status document on this branch; their prior versions remain in Git history. CSVs were not at the repository root: existing cadence/parity CSVs are already under `handoff/native-fps/checkpoint-30/`. The three CP15 ball traces in this handoff are stored under `handoff/native-fps/checkpoint-31/`.

## Baseline and safety constraints

- Reference stock JAR SHA-256: `74df26f197e80fe6723ec4172f6bfed0e7e6fe5bb6c2e7647cea44b728ef4646` (8,806,950 bytes). Keep this byte-identical as the reference; no candidate or release JAR was produced.
- Intended runtime is MIDP 2.0 / CLDC 1.0 on ordinary devices. Any ASM use is build-host/offline only. No runtime ASM, `System.nanoTime`, KEmulator hooks, or emulator-specific game API.
- Keep original startup checks intact. `main` is not a patch target. Test fixture/RNG changes are strictly test-only and must not silently become release changes.
- Establish stock verifier behavior before modifying classes. Stock manifest claims CLDC-1.0 / MIDP-2.0, but the archive includes a class-file version 47.0 (`qq.class`) alongside 45.3 classes, and malformed legacy StackMap targets were observed in 70 methods across six classes. In `f.v()V`, 136 of 248 frame offsets are not instruction boundaries; 241 distinct nonzero branch targets lack a frame at their exact PC. These observations mean strict-target installability is an unresolved baseline risk, not proof a device will fail. A desktop verifier/emulator load is not a substitute for CLDC preverification.
- FreeJ2ME displayed its built-in name/vendor modification alert with the stock build before gameplay. Do not suppress or bypass it.

## What is in this checkpoint

### Deterministic seed and state comparison utilities

- `handoff/native-fps/checkpoint-31/e27-seed-stock-fixture.py` creates a separate, same-width test fixture by replacing the `System.currentTimeMillis()` seed load in `h.a(I)V` with a fixed seed; stream derivation is preserved and instruction/frame offsets do not move. The tool fails closed against stock and class hashes. It does **not** patch a candidate, alter `h.a(J)V`, prove match setup will not reseed, or establish gameplay determinism. Check/record all RNG streams and setup reseeds in the actual harness.
- `handoff/native-fps/checkpoint-31/e27-state-parity.py` compares canonical JSONL state rows at 62 ms cadence for ball, players, match clock `R`, and camera. Six synthetic validator tests passed. It is a desktop trace comparator, not a trace recorder; no actual stock-vs-candidate gameplay trace or first-divergence result exists.
- A fixed-team recorded input script and an external state capture/instrumentation method still need to be defined and run. Capture at simulation commits, not repaint. Match seed, teams, input bytes/hash, setup, cadence, and field layout must agree. Do not represent missing fields as zero.

### Offline bytecode extraction investigation

- `handoff/native-fps/checkpoint-31/e27_offline_patch_plan.md` documents a fail-closed, offline-only plan for extracting six `f.class` update/draw subregions into same-class private static helpers while preserving caller order. It is an audit and design, **not an applied transformer**.
- No classes `b`, `f`, or `e` were rewritten; no JAR manifest/size metadata was changed; no `preverify` output or candidate archive exists. First test the exact target-compatible CLDC preverify tool and API classpath against untouched stock, recording tool version and first failure. If whole-archive compatibility cannot be established without unrelated behavior changes, stop and document the blocker rather than claiming a valid CLDC JAR.
- The plan requires semantic bytecode comparison, preserving untouched entries/resources and startup checks, generated legacy CLDC `StackMap` (not Java 6+ `StackMapTable`), and target verification with checks enabled.

### CP15 ball substep experiment

`handoff/native-fps/checkpoint-31/` contains `Checkpoint15Ball.java`, its README, and generated contact/summary CSVs. The large trajectory CSV is stored as three ordered text parts (`cp15-trajectories.csv.part01` through `.part03`) to fit GitHub tool payload limits; concatenate them in filename order to reconstruct the original CSV. This is an isolated offline experiment over three ball fixtures, not a game-JAR patch and not full gameplay.

- The split control agrees with stock at all 459 stock 62 ms boundaries; it is not higher-frequency physics.
- Swept Q12 candidates at 2x, 3x and 4x failed the predeclared parity gate (maximum axis/final XY error <= 2 units, ordered contacts within 31 ms, rest within 62 ms, no floor penetration or movement after rest) in all three fixtures.
- At 3.1 s, stock roll ended at `(120,90)` while the candidate was `(98.93,74.20)`; slow roll was `(5,0)` vs `(1.25,0)`; bounce was `(54,35)` vs `(34.06,25.54)`. Bounce impulses did not align (stock 62/620/868 ms). **Do not promote these substep candidates.**
- Before another candidate, reproduce the exact checkpoint-15 stock comparison from the included README, inspect contact/timing semantics, and keep the predeclared tolerance fixed unless a reasoned new gate is separately documented. Do not infer success from the split control.

### Existing cadence measurements

Checkpoint-30 KEmulator figures (about 16.1 fresh states/blits per second at the 62 ms interval; zero repeats/skips in the recorded windows) are historical stock observations only, under that checkpoint's conditions. They are not candidate results, not cross-emulator measurements, and not 60 FPS evidence. The corresponding historical CSVs remain in `handoff/native-fps/checkpoint-30/`.

## Recommended continuation sequence

1. **Lock the baseline.** Verify stock archive checksum and inventory. On the intended toolchain, preverify and launch stock with original verification and startup checks enabled. Record the exact CLDC/MIDP SDK, preverify version/flags, API classpath, target/emulator, and errors. Resolve whether CLDC 1.0 support is actually possible before spending effort on a release JAR.
2. **Make the full-game run reproducible.** Select fixed teams and initial match/setup options; define a recorded input script and its hash; confirm all random streams and reseed paths are controlled. Capture stock state after each simulation commit at the stock 62 ms cadence. Validate trace schema, teams, seed, input hash, and field map.
3. **Establish stock parity data.** Run identical stock captures and use the parity comparator for repeatability. Then compare a candidate only after its deterministic inputs and capture point match. Report exact first divergent tick and fields, or a full aligned match; hashes are fingerprints, not substitutes for correct instrumentation.
4. **Make only offline, staged bytecode edits.** Preserve startup checks and `main`; keep changes limited and auditable. First establish a structurally equivalent extraction with no simulation retiming. Compare normalized bytecode and untouched JAR entries before preverification. Do not introduce runtime libraries/APIs.
5. **Stage shorter simulation steps carefully.** Test exact integer multiples of 62 ms (2x, then 3x, then 4x) against the ball fixtures and the fixed full-game trace. A target-step constant may be useful, but do not skip contact/bounce, integer rounding, drag, or ground-rest fidelity. Only after the ball gate passes, add player movement, frame-counted input timers (`c[8] == 5`, `c[2] = 12`), AI cooldowns and `b.p` one at a time. Keep match-clock progression tied to wall time and comparable with stock.
6. **Use a bounded wall-clock scheduler.** On CLDC use `currentTimeMillis`; account for 10–16 ms timer granularity, emulator throttling, and clock jitter. Cap catch-up work and let overload reduce toward roughly 16 Hz rather than spiral. Measure rather than assume cadence.
7. **Test two independent runtimes.** At minimum KEmulator plus FreeJ2ME or J2ME-Loader, with configuration recorded. For each cadence and runtime report fresh blits/s, repeated frames, skipped simulation/render states, match-clock progress versus wall time, and state-hash diff/first divergent tick versus stock. Do not label a result “60 FPS” without those numbers.
8. **Package only after gates pass.** Verify manifest and any JAD size fields against final archive bytes; inspect final compressed/uncompressed size and memory use against old-phone constraints. Run strict CLDC/MIDP verification and both emulator/device smoke tests. Keep stock, fixtures, candidate and release artifacts distinctly named and checksummed.

## Included reproducibility files

- `handoff/native-fps/checkpoint-31/README.md`
- `handoff/native-fps/checkpoint-31/e27-seed-stock-fixture.py`
- `handoff/native-fps/checkpoint-31/e27-state-parity.py`
- `handoff/native-fps/checkpoint-31/e27_offline_patch_plan.md`
- `handoff/native-fps/checkpoint-31/Checkpoint15Ball.java`
- `handoff/native-fps/checkpoint-31/cp15-trajectories.csv`
- `handoff/native-fps/checkpoint-31/cp15-contacts.csv`
- `handoff/native-fps/checkpoint-31/cp15-summary.csv`

All claims in this note describe analysis/tool runs already observed in the handoff inputs. The next AI should update this status with exact new evidence and hashes, not turn planned work into completed claims.
