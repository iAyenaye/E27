# E27 native-cadence work — current status

**Checkpoint date:** 2026-12-21  
**Branch:** `checkpoint/current-status-2026-12-21` (branched from `native-fps`; do not merge or push to `main` without separate review)  
**Purpose:** hand off reproducible findings and next steps. This is not a release note: **no patched game JAR has been built or validated.**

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