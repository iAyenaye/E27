# E27 offline stock-cadence extraction plan

**Decision:** The six extraction regions are structurally suitable for an offline `f.class` edit. Strict CLDC/MIDP compatibility and runtime parity are **not established**. This handoff is a plan and stock audit, not a patcher or a release JAR. It does not change startup checks, `a.class`, `main`, the call schedule, or anything on GitHub.

## Inputs and audit

- [Pinned game ZIP](https://raw.githubusercontent.com/iAyenaye/E27/0e255b562d1d7adbc7e29963dce6e071f61059f3/eFootball_2027_Fixed.jar.zip): SHA-256 `88f97b75a8704c8321fcbacc114ec579859daf3e9207604d6b014aa62f9c958d`.
- Inner `eFootball_2027_Fixed.jar`: SHA-256 `74df26f197e80fe6723ec4172f6bfed0e7e6fe5bb6c2e7647cea44b728ef4646`; `f.class`: `52135c0d48e8f96708fa9479cddecc83fda36199d68460f2ae6dc21c7aee5ac0`.
- [Pinned handoff diff](https://raw.githubusercontent.com/iAyenaye/E27/59690f37fb118f87f09b4be06a473aa002dfc1d2/handoff/native-fps/e27-stock-cadence-separation.patch): SHA-256 `8e47af0f491b19ca53de21af12dcbc62732c2dae53ed9b544a5c7e37887a012f`. It patches a KEmulator class-loader integration and its tests. Its extracted instructions are useful as a map; the loader, host properties and harness are not MIDlet dependencies and should not be ported into the game.

Run `python3 e27_audit.py eFootball_2027_Fixed.jar.zip --handoff e27-stock-cadence-separation.patch --disassemble`. The optional `--handoff` flag checks the source diff's hash; it does not apply or execute the diff. `--disassemble` adds the six stock instruction listings and their joins. The tool also accepts the byte-identical inner JAR. Tested against both archive forms and against altered-input/wrong-handoff rejection. `e27_stock_map.json` is the audited output with disassembly enabled. The audit checks stack **slot heights**, explicit and fall-through control-flow edges, and live-in/dead-at-join local usage, not verification types or gameplay parity.

## Exact map

Owner `f`; `v()V` is `public static final` (`0x0019`), `M()V` is `private static` (`0x000a`). Neither has an exception table. Every new helper is `private static` (`0x000a`) in `f`. PCs are byte offsets in the original `Code` array. Ordinals are zero-based real instructions (not labels or frames); both interval columns are half-open. The right endpoint stays in the parent. All six regions have zero stack height at entry and join. Every external incoming edge hits the first instruction, every outgoing edge reaches the join, and only the replay advance region writes a JVM local that needs remapping.

| Parent | Stock PC interval | Opcode ordinals | Helper and descriptor | Parent local → helper local | Retained join opcode |
|---|---:|---:|---|---|---|
| `v()V` | `[1660, 1942)` | `[740, 864)` | `e27$advanceReplay(ZZZZ)V` | 13→0, 15→1, 16→2, 17→3, 18→4 | `getstatic` |
| `v()V` | `[4238, 4301)` | `[1933, 1964)` | `e27$recordReplay([I)V` | 4→0 | `getstatic` |
| `v()V` | `[7066, 7088)` | `[3302, 3312)` | `e27$tickOverlayCountdown()V` | — | `invokestatic` |
| `v()V` | `[7662, 7683)` | `[3556, 3565)` | `e27$tickNotificationCountdown()V` | — | `getstatic` |
| `v()V` | `[7808, 7823)` | `[3620, 3628)` | `e27$applyPauseInput()V` | — | `return` |
| `M()V` | `[82, 90)` | `[42, 46)` | `e27$tickFadeCountdown()V` | — | `return` |


### Ordering is part of the behavior

- **Replay advance:** Keep this after the replay drawing that precedes PC 1660 and before the original `getstatic f.a:Z` at PC 1942. Push `iload 13`, `iload 15`, `iload 16`, `iload 17` in that order. These are JVM integer loads for boolean parameters. Slot 18 is helper-only scratch, initialized before reads and dead at the parent join. Preserve every conditional state write and the `% 160` and `b.p & 1` logic. Do not move advancement before drawing, retime it, or make it unconditional.
- **Replay recording:** Keep parent `iload 5; ifeq 4301` at PCs 4233/4235 and pass `aload 4` only on its fall-through. `e27$recordReplay` must publish the **same** array into `f.f[f.ax]`, advance `f.ax` modulo 160, compute `f.s` via `h.a:(II)I`, then write elements 3–6 in the original order. Leave the `f.w:I` follow-up at the join. Do not copy the array or move element writes ahead of publication.
- **Overlay:** Keep the five branches to original entry 7066 targeting the new call site. Inside the helper, only `!f.a` decrements `f.ap` then `f.b_`; the parent still calls `f.M()V` unconditionally when that join is reached, at stock PC 7088. Keep this distinct from the notification decrement, even though both touch `f.b_`.
- **Fade:** Leave the guard, image selection and draw loop in `M()V`. Redirect both branches to PC 82 (from 47 and 62) to the fade helper call. The helper performs the original `fadeCounter--`; the original parent return stays at the join. Do not move the decrement from after drawing to before it.
- **Notification:** Preserve the check `f.j_ && f.b_ >= 1`, the existing incoming paths and the ordering before the notification image at PC 7683. Do not reuse the overlay helper or add a once-per-frame guard.
- **Pause input:** Leave the other tail path's `return` at PC 7807 intact. At stock PC 7808, test `b.c[4] & 64` and set `f.a = true` only on the original path. Keep the parent return at 7823.
- **Callers:** Stock direct bytecode has six calls to `f.v()V`, all in `b.class`: `ak`, `aw`, `bx`, `bN`, `bP`, `bR` (all `()V`; their PCs are in the JSON). Leave all untouched, including the ordering of `f.o()` before `f.v()` in `bP`. The only direct call to `f.M()V` is the retained one from `f.v()V`. No helper is a new standalone render/tick entry point.

## Offline transform design

1. Fail closed on a stock hash, class version, method flag, reserved helper name, instruction fingerprint, local map, or CFG mismatch. Work in a separate local staging directory. Use a symbolic classfile editor such as ASM on the **build host only**. Read stock code without trusting its frames (ASM `SKIP_FRAMES`); keep the original constant-pool prefix and do not inject emulator types or any new game-side library references.
2. Analyze unmodified parents. Resolve all six windows by both ordinal and PC before editing; or, if indexing a live method, edit each parent from its latest offset to earliest. Clone each region into a helper with independent labels, remap locals, and redirect cloned branches to the old join to a helper-local `return` label. Keep all labels originally targeting the slice start on the parent call stub and all join labels in the parent. Insert only the listed load(s) and `invokestatic f.<helper>:<descriptor>` at the stub. Do not retarget branches that bypass the entire old slice. Let the writer reconstruct branch displacements and switch padding and derive `max_stack`/`max_locals`; do not splice raw code by offset or copy any changed method's code-relative metadata. Reject a serializer that alters unrelated behavior.
3. Compare normalized bytecode before and after. Use symbolic constants, local indices and instruction-labeled jumps/switches. For the two parents, substitute each stock region with its exact call stub and compare the whole parent against the candidate. For each helper compare to its stock slice plus local remap and return, including all jump targets. Require exactly six new methods, no change to fields, interfaces, method signatures/flags, or unrelated methods' code and exception tables. Prefer raw preservation of untouched methods on the first pass; if a later verifier rewrites metadata or constant indexes, compare again semantically and reject unexpected non-metadata differences. Check untouched JAR entries by name and uncompressed bytes, particularly `a.class`, the manifest and resources.

**Tradeoff:** Mechanical extraction reduces coupling for future work but adds six same-class static calls and can change CPU cost, frame timing under load, or stack traces. Static equivalence is about behavior in stock call order, not improved FPS. Moving Game/Replay logic onto a timer, adding render-only re-entry, or allowing calls on a different phase/thread would be a different change requiring new parity evidence.

## CLDC preverification: baseline first

The manifest says `CLDC-1.0` / `MIDP-2.0`. Fifteen stock classes, including `f.class`, are version **45.3**; `qq.class` is **47.0**. Do not upgrade version numbers or assume support for the stock 47.0 class on a strict target. The archive contains no JAD; preserve the manifest. Stock uses legacy `Code.StackMap`, not desktop `StackMapTable`, and the two are not interchangeable.

There is a stock problem independent of the extraction: in `v()V`, **136 of 248** frame offsets do not point to instructions and **241 distinct nonzero branch targets** have no frame at their exact PC. `M()V` has four frame offsets, all on instruction boundaries. The same non-boundary defect occurs in **70 methods across six stock classes**, including 13 methods of `f.class`. A freshly verified pair of parent methods would not establish that the rest of the shipped application verifies. Existing emulator loading does not establish that either.

1. Use a local CLDC/MIDP SDK with target-compatible boot/API JARs and a legacy `preverify` tool that emits CLDC `StackMap` (for example, the matching Sun Java Wireless Toolkit). Create throwaway **class-only** inputs from stock and candidate. Supply unchanged game classes and any legitimately supplied device API stubs needed for type resolution. Use the same verifier, classpath order, and flags for both. No desktop JDK substitute for the target APIs. Record verifier version, SDK, and the first failure from each pass.
2. Example command shape for a WTK-style CLI (use the actual SDK jar filenames and the platform path separator; enable `-cldc1.0` if supported by that tool): `preverify -classpath "$CLDC_JAR:$MIDP_JAR:$GAME_DEPS" -d "$OUT_DIR" "$INPUT_CLASSES"`. Preverify stock first in scratch; then stage a candidate with freshly generated frames for the changed methods and helpers, not re-used stock maps. If the verifier needs a whole-class map refresh, compare non-target code and metadata; leave unrelated JAR bytes untouched in any isolated emulator comparison. Never substitute ASM `COMPUTE_FRAMES`, desktop JVM class loading, or disabling device verification for this step.
3. Inspect verifier output for legacy `StackMap`, layout-valid targets, compatible class versions, and unchanged non-target semantics. Run strict verification and installation/launch on the intended target, with verification and original startup checks enabled. If making the whole JAR verifiable would require changing non-target classes, changing startup behavior, replacing APIs, or otherwise broadening the authorized edit, stop and record the baseline failure rather than packaging a “fixed” JAR. If a legitimate deployment JAD is later supplied, update its size metadata only after authorized packaging.

## Runtime parity gate (not run)

Use the same device or emulator configuration, initial state, recorded inputs and number/order of stock `f.v()` calls. Collect comparable stock/candidate traces with emulator-side observation or equivalent external instrumentation; keep instrumentation out of release classes. Compare at each parent entry, helper region entry and join (or corresponding stock points), and parent exit. Record state, replay row identity/content, and draw call order; equivalent screenshots alone are insufficient.

| Case | Minimum observables |
|---|---|
| Regular match, replay recording skipped and taken, ring wraps 159 → 0 | `f.ax`, `f.s`, replay row reference/contents, writes of slots 3–6, call count and order |
| Replay playing/paused/step and end boundaries, odd/even `b.p`, backward/forward and wrap paths | `f.aw`, `f.ax`, `f.az`, `f.g`, `f.l`, `f.n`, `f.ao`, draw-before-advance order |
| Overlay + notification both reachable, pause flag both ways, countdowns at 0/1, notification off/on | `f.ap`, `f.b_`, `f.a`, `f.j_`, ordered countdown writes and image draw |
| Fade active/inactive and threshold/expiry paths, pause bit present/absent | fade draw order and `fadeCounter` change; `b.c[4] & 64` and `f.a` transition |
| Every caller mode, including normal startup and screen transitions | ordered caller/parent/helper counts, clip/draw ordering, unchanged startup outcome |

Pass requires the structural comparison, target verification, and parity on the same target; measure performance separately. Java and CLDC `preverify` were not available in the audit sandbox. No transformed class was emitted and no candidate JAR was built or run.
