# Checkpoint 19 — KEmulator stock state-to-blit tracing

**Status:** instrumentation compiled; no live gameplay capture yet. No change to the stored game JAR, stock timing cap, launch checks, or `main`. This is measurement code, not a native FPS patch.

## Run on a desktop that can already launch stock E27

1. Make a separate, clean checkout of `shinovon/KEmulator` at `f4c081e47801dd8dbedaf0e081fa7433dee88fe3` (nnmod), then from E27 run `python3 tools/kemulator/install_e27_trace.py /path/to/KEmulator --check` followed by the same command without `--check`. The script validates source hashes before editing. Build the resulting KEmulator source with its upstream build setup for your platform.
2. Start the **SWT** frontend with the JVM property `-De27.trace=/absolute/path/stock-e27.csv` (place it **before** `-jar` if launching with `java -jar`). Choose a new output path; existing files are not overwritten. Enable **async flush**, keep X-ray disabled, and keep renderer/profile/window settings fixed throughout play. This version does not trace the bridge frontend. Verify that the stock E27 JAR actually reaches a match without altering the startup checks.
3. Enter a match, play for at least 30 seconds, then play forward through a replay. Don't pause, scrub or use forced paint during measurement. Finish by exiting KEmulator normally so the capture flushes. Record the JAR SHA-256, platform, device/screen profile, speed/limiter and renderer settings. Run `python3 tools/e27_trace_audit.py --trace /absolute/path/stock-e27.csv`. Do not claim a rate from a menu, startup alert, recording FPS, or a very short transition window.

## What is traced

- The in-memory hook is keyed to the stock `f.class` hash. It logs the normal `f.o()` return only, then associates that update with the successful live draw in that paint. Two guarded early returns are not counted. Replays report the **slot drawn**, taken before later replay controls mutate it. Holds retain the same ID; nonsequential jumps split the window. The first observed slot seeds a replay window; exclude window-boundary effects when evaluating rates.
- Full-canvas draws carry a tag through back-buffer clone, UI snapshot clone, and actual active SWT `copyToScreen`. Same pixels or same mutable buffer object are not sufficient. Non-game/unqualified copies clear the corresponding tag. Blits from an old phase are untracked. This measures successful emulator blits, not physical monitor scanout or match-clock parity.
- Bounded capture never silently drops records: overflow refuses to write a trace. The JVM property is opt-in. A crash or hard kill may leave no trace. Do not use an empty or missing trace as evidence of performance.

## Verified offline

- Patched all expected source anchors on the pinned nnmod archive; successfully compiled its complete base source set with JDK 21, target 8, and its bundled Linux SWT/Java dependencies.
- Transformed the hashed stock `f.class` with ASM 5.2 and used `javap` to verify one live-update, two live-draw, one replay-slot and one replay-draw call site. Synthetic recorder→analyzer tests passed for delayed presentation, duplicate presentation, replay hold and wrap, and rejecting cross-window tags. The synthetic counts are not gameplay measurements.

Next: capture an actual stock match and replay on the user's working setup (or the pinned source build if it launches stock); verify the tags at transitions. Then perform the stock-cadence update/draw split and compare gameplay before increasing the simulation cadence. Do **not** change the cap to manufacture frame counts.
