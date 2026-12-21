# E27 native-cadence work — current status

**Checkpoint date:** 2026-12-21  
**Branch:** `checkpoint/current-status-2026-12-21` (branched from `native-fps`; do not merge or push to `main` without separate review)  
**Purpose:** hand off reproducible findings and next steps. This is not a release note: **no patched game JAR has been built or validated.**

## Current checkpoint — 2026-12-21: Windows stock smoke PASS; Step 2 paused

**Step 1 — verified on Windows by the operator.** With KEmulator and Java 8, the untouched JAR launched normally, reached kickoff and ran through matches with the HUD clock advancing continuously. The operator verified this against video and execution logs and reported the pass here. The video and logs were not attached, so their paths, exact launcher flags/build versions, menu sequence, teams and measured duration were not independently reviewed or reconstructed. The previous Linux startup blocker is historical, not the current stock gate. The archived stock JAR in `eFootball_2027_Fixed.jar.zip` was separately hash-checked here: 8,806,950 bytes, SHA-256 `74df26f197e80fe6723ec4172f6bfed0e7e6fe5bb6c2e7647cea44b728ef4646`.

**Step 2 — paused at the operator’s request before a recorder build.** Read-only audit used Zulu JDK 8u442, `javap -p -c -s -classpath stock.jar b f h`, and the bundled Vineflower source. Session artifact: `e27-stock-javap.txt` (disassembly; not a gameplay trace). No compatible interactive Windows runner was available here. A recorder draft was sketched but was not persisted as a buildable repository tool or validated; no seeded run, trace pair, runtime reseed finding, matched tick count, or mismatch exists. No gameplay, renderer, startup check, stock JAR, or FPS change; no CLDC retry.

### Where to resume Step 2

- **Candidate live commit boundary:** `b.paint(Graphics)` dispatches the current state from `b.h:I` (tableswitch at bytecode PC 7430). Case 63 invokes `bP()` at PC 8202. `bP()` handles replay/pause transitions before `f.o()` at PC 25 and `f.v()` at PC 28, then returns at PC 31. Sample immediately after that return (continuation PC 8205), before the common `b.g()` input bookkeeping at PC 8220. Require live state 63 with neither `f.g:Z` (replay) nor `f.a:Z` (pause), and validate actual runtime ordering and any out-of-boundary writes before treating this as the commit boundary. State 64 calls `bR()` separately; other paths also call `f.v()`. Count `f.o()`/`f.v()` for diagnostics only. `f.R:I` is a HUD clock counter, not a tick counter; it only advances when the clock is enabled.
- **Kickoff and input:** For a short exhibition with two distinct teams, check the candidate tick-0 snapshot on screen: first centered kickoff after the intro with `f.w:I == f.x:I == 1`, `f.R:I == 0`, `e.a:I == e.b:I == 0`, and live state as above. This predicate is not runtime-validated. Match actual team IDs, match options and initial snapshot before counting live matches. For the same input phase on both runs, schedule normal `b.keyPressed(int)` and `b.keyReleased(int)` callbacks immediately before `b.paint()` copies `b.u:I` into `b.c[0]` (PCs 62–69). Do not write input flags directly; for a first probe try MIDP Num 5 (`53`) press at tick 1 and release at tick 2. Verify the callback, latch, and kickoff visually; wall-clock injection is smoke only.
- **Fixture and RNG:** Use the existing CP31 tool below on a separate copy; it changes only the clock-derived seed in `h.a(I)V` to `1`. The stock startup call `h.a(2)` then sets streams 0/1 to `2`/`1`. A separate stock path, `b.ab()` at PC 241, calls `h.a(J)V` with `E` and overwrites stream 0 if taken. Occurrence/value on the chosen menu path is unverified. Leave that reseed and every stock draw intact. Log `h.a(I)V` and `h.a(J)V` and the ordered `h.c(II)I` events with phase, caller, stream, bound, return value and post-state, including setup and any between-commit events.
- **Capture and compare:** Keep instrumentation test-only (an isolated Java 8 observer is one option; loader and callback behavior still need validation). Capture canonical ball, player slots, control/ownership, clock/score, camera and RNG at tick 0 and each validated commit. Preserve both traces, executed commands, emulator/JDK settings, input script and menu notes. Use or extend `handoff/native-fps/checkpoint-31/e27-state-parity.py` (state-only) to require complete, contiguous traces with comparable metadata, then compare ordered input and RNG logs too. Report the count of matching live ticks or the first differing tick, field or event, and the recorder’s omissions. Do not force a match.

### Exact next command (not yet run)

From the checkpoint checkout on the working Windows setup, with Python 3 and the original JAR already extracted to `C:\e27\stock.jar`, create a **new** test fixture (the output must not exist):

```powershell
py -3 .\handoff\native-fps\checkpoint-31\e27-seed-stock-fixture.py 'C:\e27\stock.jar' 'C:\e27\stock-cp31-test.jar'
```

Then build and validate the test-only recorder around the anchors above before recording runs. Replay and FPS work remain deferred. Preserve the eventual requirement that the 62 ms simulation tick be independent of `paint()` and that interpolated values never feed back into gameplay.

---

## Historical Linux smoke attempt — 2026-12-21

**Blocked before launch.** The requested first gate is a normal startup of the untouched JAR followed by an advancing HUD over at least 30 wall-clock seconds of live play. Neither kickoff nor that interval was observed in this run. This was the earlier Linux attempt. The operator’s subsequent Windows pass above is the current status.

### Observed here

- Read this status at `de1d79b94261a54f0334128e2669afd0d7fa2c60` and [Checkpoint 30](https://github.com/iAyenaye/E27/blob/59690f37fb118f87f09b4be06a473aa002dfc1d2/NATIVE_FPS_CHECKPOINT_30.md). The requested branch was at `de1d79b` at preflight. Checkpoint 30 is historical cadence evidence, not a same-team stock-parity result.
- First setup blocker: no eligible paired runner; the fallback Wolfi Linux x86_64 sandbox (`uname -srm`: `Linux 4.19.0-gvisor x86_64`) had no `java`, `Xvfb` or `xvfb-run` on PATH, no `/usr/lib/jvm/*` match and no `DISPLAY`. `command -v` also found no `wine` or `xdotool`. The final optional `getconf LONG_BIT` probe failed (`command not found`, exit 127). Stopped at preflight, within the 30-minute setup limit. No fresh JDK/KEmulator version, JVM flags, launch command executed, stock hash check, startup error/screen, menu inputs or HUD samples exist for this attempt.
- Historical reference: Zulu 8u442, KEmulator source `shinovon/KEmulator@f4c081e47801dd8dbedaf0e081fa7433dee88fe3` with CP30's emulator-side cadence instrumentation, Xvfb `1024x768x24`, SWT/GTK3, clean home with `AutoUpdate=1`, `352x416`, 1×. CP30 trace-only command from the emulator home: `java -XX:ActiveProcessorCount=2 -Xverify:all -De27.trace=/absolute/new-trace.csv -De27.parity=true -jar KEmulator_x64.jar -screen 352x416 -jar stock.jar`. Historical setup, **not** launched here. The earlier missing-Logger/SWT `Invalid image` failure was also not reproduced here.
- No startup checks were bypassed, no CLDC verification was retried, and no harness, gameplay, RNG, replay, FPS or renderer changes were made. No seed/reseed check or gameplay tick commit boundary was verified. No traces, matched tick count or first mismatch exists. `f.o()`/`f.v()` counts cannot define a gameplay tick.

### Original Windows stock smoke handoff (not independently rerun here)

Prerequisites: interactive Windows x64, Windows PowerShell 5.1, full x64 JDK 8 (prefer Zulu 8u442), and a fresh, working Windows x64 KEmulator package with matching SWT/native libraries and `KEmulator_x64.jar`. Set `AutoUpdate=1` in its `property.txt`; use stock settings at 1×. Extract the original JAR from the repository bundle (`eFootball_2027_Fixed.jar.zip`) and point to the extracted JAR matching the stock hash below; a patched JAR will be rejected. This handoff uses native Windows SWT instead of Linux/Xvfb/GTK3 and omits the CP30 trace/parity/split flags. The package version and menu mappings must be observed locally. No emulator patch is installed by the script.

From the repo root in PowerShell (substitute the three local paths):

```powershell
.\handoff\native-fps\e27-stock-smoke.ps1 -JavaExe 'C:\e27\zulu8\bin\java.exe' -EmulatorHome 'C:\e27\KEmulator' -StockJar 'C:\e27\stock.jar'
```

The script prints the fresh `e27-stock-smoke-output/<UTC>-<id>/` folder and logs the actual JVM command, version probe, JAR hashes, stdout/stderr and any script error. Follow the normal UI and record menu/key/selection order and teams. After the lineup and **SKIP** prompt disappear and the 0–0 banner and centered ball are visible, press **Pass** (MIDP Num 5; `I` on the reference Windows keymap). Capture 30+ wall-clock seconds in live play with the advancing HUD, or capture the first error/stuck screen and stop. Send back `environment.txt`, `run-notes.txt`, the `java-version.*.log` and `kemulator.*.log` files if created, `first-error.txt` if present, and the screenshots or clip. A clean process exit alone is not a pass.

Only after smoke passes, use a separate test copy with CP31's `e27-seed-stock-fixture.py`; keep normal reseeds and record whether any replace the injected values. Establish the actual live commit boundary, verify equal kickoff state and deliver identical inputs through the normal input path at the same tick and phase. Compare canonical state and RNG events at that boundary, documenting omissions. If input is wall-clock-only, report smoke evidence, not tick parity. Replay and renderer work stay deferred: the eventual 62 ms simulation tick must not depend on `paint()`, and interpolated values must never feed back into gameplay.

---

## Latest checkpoint update (2026-12-21)

The objective remains: keep the stock simulation tick at 62 ms; target 30 render FPS only after parity gates; preserve `main`, original JAR, and startup checks; no 2x/3x/4x physics candidates; interpolation is confined to the experimental renderer.

### What changed / what passed

- No repository gameplay source, `main`, original JAR, manifest, or startup check was changed. No candidate/release JAR was produced. The test stock JAR remains byte-identical at SHA-256 `74df26f197e80fe6723ec4172f6bfed0e7e6fe5bb6c2e7647cea44b728ef4646` (8,806,950 bytes).
- The prior stock-only CP15 fixture run matched the checkpoint stock rows: 153 trajectory rows, 3 contact rows, 3 summary rows. That is the existing fixture result, not a new full-game gameplay trace; no high-rate physics candidate was run.
- Extracted the ASM JARs to a directory and successfully compiled the existing `tools/kemulator/E27Trace.java` cadence/replay-slot helper using the provided slim JDK 17.0.14. Exact command: `/tmp/jdk/slim/bin/javac -Xlint:all -cp /tmp/asm -d /tmp/trace-classes /tmp/E27Trace.java` — exit 0, no diagnostics. **This is not a gameplay-state or RNG recorder.** No test-only gameplay recorder is yet built, attached to a stock test copy, or run.
- Static bytecode inspection (using `javap -p -c -classpath /tmp/classes`) found `b.paint()` has 3,600 instructions, 198 field-write instructions across 68 distinct fields and 3 calls matching `h.c(II)I`; `f.o()` has 1,427 instructions, 14 writes across 9 fields; `f.v()` has 3,644 instructions, 91 writes across 45 fields and 2 calls matching `h.c(II)I`. This is a partial opcode count, not a complete enumeration of all RNG methods/call paths, fields, or frame-driven counters. The attempted source position-read regex did not produce a valid count; position sites still need manual/bytecode audit before a refactor.
- `b.bP()` transitions state (64/62) before `f.o()` then `f.v()`. Replay dispatch reaches `b.bR()`; `f.v()` also includes replay/state writes. Therefore neither `b.paint()` nor `f.v()` can be moved wholesale without a complete order/side-effect audit. No renderer refactor has been selected or applied.

### Baseline and verification

- Reference stock JAR SHA-256: `74df26f197e80fe6723ec4172f6bfed0e7e6fe5bb6c2e7647cea44b728ef4646` (8,806,950 bytes).
- Strict CLDC verification: tool unavailable; no verifier invocation was made. The one availability probe already used was `command -v preverify` → no path / exit 1. No retry is authorized/needed; KEmulator's bundled `preverify.exe`/`preverify2.exe` are Windows binaries and were not treated as runnable strict verifiers. No CLDC compatibility claim.
- Previous emulator attempts remain blocked before gameplay: FreeJ2ME shows the original name/vendor warning with untouched stock and stays there; KEmulator nnx64 v2.22.1 under Xvfb failed before loading a game (slim JDK lacked `java.util.logging.Logger`; SWT reported `Invalid image`). Startup checks were not bypassed. No compatible-emulator gameplay result.
- No two-run stock gameplay capture has been obtained, live or forward replay; no pause/resume trace, per-tick RNG/state comparison, or first divergent tick/field exists. No measured simulation ticks/sec, successful blits/sec, distinct rendered frames/sec, pacing, screen-space jumps, input latency, or interpolation delay. No 30 FPS or 60 FPS result is claimed. The historical checkpoint-30 ~16.1 fresh blits/sec is stock-only history, not a current run or prototype measurement.

### Existing fixture commands/result

From the isolated checkpoint copy: `slim/bin/javac -cp classes -d classes Checkpoint15Ball.java` then `slim/bin/java -Djava.awt.headless=true -cp classes:src/stock.jar Checkpoint15Ball cp15`. Prior comparison against checkpoint-31 stock rows matched 153 / 3 / 3. Do not interpret it as full-game or renderer parity.

### Exact next step

Continue on this branch with a test-only instrumentation copy, not the original JAR: establish the stock simulation commit boundary and all RNG streams/reseed paths, then build a recorder that captures canonical state plus RNG consumption at that boundary. First inspect the RNG implementation/callers with `javap -p -c -classpath /tmp/classes h`; do not add a hook until the method-to-stream mapping and capture boundary are confirmed. Run stock twice with identical teams, setup, seed and tick-indexed input separately for live and forward replay, then use the existing parity comparator and rerun the stock ball fixtures. If capture cannot reach gameplay without suppressing the original startup warning, stop and report that blocker.

After a reproducible stock baseline, complete the `b.paint()`, `bP()`, `f.v()` audit (gameplay writes, RNG call sites, frame-driven counters, and count of position reads), then proceed through stock parity and draw-independence gates in order. Do not raise render FPS, interpolate, package a release, or claim gameplay parity before those gates pass.

---

## Historical checkpoint context

- The previous checkpoint found no patched game JAR, candidate, or release; only offline analysis/test utilities existed. The original startup/name/vendor checks are to remain intact. Do not use KEmulator hooks or emulator APIs in shipped code.
- The checkpoint-31 stock seed fixture replaces the `System.currentTimeMillis()` seed load in `h.a(I)V` in a separate test fixture; it does not prove setup will not reseed or establish gameplay determinism. The checkpoint-31 parity comparator is a desktop trace comparator, not a recorder; its six synthetic validator tests are not gameplay parity evidence.
- Stock manifest claims CLDC-1.0 / MIDP-2.0, but the checkpoint reported a class-file version 47.0 (`qq.class`) alongside 45.3 classes and malformed legacy StackMap targets. These are unresolved strict-target installability risks, not proof of device failure.
- The checkpoint-31 higher-frequency swept ball candidates at 2x/3x/4x failed predeclared parity gates in all three fixtures. Do not retry them.
- The prior stock CP15/split-control evidence is fixture-level only and does not demonstrate full match determinism or renderer parity.

All claims above distinguish observed evidence from unfinished work. Update this file again with exact new commands/results, any first mismatch, and the next exact command; never describe an unrun test as passed.

---

## Continuation checkpoint — 2026-12-21 04:42 UTC+03

### Work since the preceding checkpoint

- Re-read the checkpoint status, pinned test-only KEmulator tracing source, historical checkpoint-31 comparator, and the supplied decompiled stock source. No repository gameplay files, JARs, startup logic, `main`, or strict-verification tools were changed or invoked in this continuation.
- Source inspection confirms RNG method `h.c(stream, bound)` advances `h`'s per-stream LCG state (`state = state * 25214903917 + 11`, masked to 48 bits) and returns a bounded value. `h.a(int)` initializes a 100-entry seed array from `System.currentTimeMillis()`; `h.a(long)` assigns entry 0. This identifies the generator shape, but does **not** establish every call site, runtime stream mapping, reseed path, or per-tick consumption. No RNG recorder was added.
- Reconfirmed from `b.paint()` that it increments `b.p`, updates key-edge/repeat state in `c[0..9]` (including `c[8]` and `c[2]`), then performs state dispatch that combines transitions, gameplay and draw work. `b.bP()` calls `f.o()` then `f.v()`; those boundaries alone do not establish a safe simulation commit point. No complete gameplay state-field map, frame-counter inventory, or position-read-site count is available.
- Recorder feasibility remains unproven: the existing E27Trace instrumentation tags repaint/replay windows and samples a few HUD clock fields, not complete state or RNG at a consistent tick boundary. No recorder build or trace run occurred. No valid two-run baseline was collected; no mismatch is reported because there are no gameplay traces.

### Exact commands/results in this continuation

- Archive/source review was performed with isolated Python `tarfile` inspections of `e27-ref-inspection.tar.gz` and `e27-checkpoint.tar.gz`; these are read-only analyses, not game/emulator runs. No exact simulator, emulator, comparator, fixture, recorder, or `javap` command was run in this continuation.
- The prior one-shot strict verifier availability check remains the only check: `command -v preverify` → no executable found (exit 1). Do not retry it. No CLDC compatibility claim.

### Stop point and next action

Stopped before editing gameplay or starting an emulator, as requested for this checkpoint. On resumption, first recover/prepare the archived stock bytecode workspace and run `javap -p -c -classpath /tmp/classes h` only if `/tmp/classes` is recreated from the unchanged stock JAR; then enumerate all RNG call sites/reseed operations and verify candidate tick-boundary hooks against exact bytecode control flow. Build a test-only recorder only after the boundary and canonical field mapping are verified. Keep startup checks intact; if no compatible emulator reaches gameplay, report that blocker and do not proceed to FPS changes.

No new live/replay parity result, fixture rerun, measurement, 30 FPS result, or renderer change is claimed.