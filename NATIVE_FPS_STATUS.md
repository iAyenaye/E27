# E27 native-cadence work — current status

**Checkpoint date:** 2026-12-21  
**Branch:** `checkpoint/current-status-2026-12-21` (branched from `native-fps`; do not merge or push to `main` without separate review)  
**Purpose:** hand off reproducible findings and next steps. This is not a release note: **no patched game JAR has been built or validated.**

## Executive status

The stock game JAR remains the only runnable artifact in this work. Offline analyses and test utilities exist, but no deterministic full-match stock/candidate capture, production bytecode rewrite, CLDC preverification, or two-emulator candidate test has been completed. Preserve the original startup/name/vendor checks and leave `main` untouched. Do not use KEmulator hooks or emulator APIs in the shipped code; KEmulator is only one possible external test bench.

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
