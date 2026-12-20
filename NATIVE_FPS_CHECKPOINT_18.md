# Checkpoint 18 — pin the stock capture boundaries

This is a verified bytecode/source map, not a gameplay trace or an FPS patch. `main`, the stock archive, and launch checks are unchanged.

## Stock update provenance

Disassembled the archive's JAR with JDK 21 `javap -p -c`, SHA-256 `74df26f197e80fe6723ec4172f6bfed0e7e6fe5bb6c2e7647cea44b728ef4646`. Offsets below refer only to that artifact.

- `b.paint(Graphics)` dispatches state 63 to `bP()` at 8202 and state 64 to `bR()` at 8208. Neither paint entry nor dispatch is a completed-state signal.
- `bP()` calls `f.o()` at 25 before `f.v()` at 28. `f.o()` returns early at 6 and 13 (replay/transition guards). The sole normal `return` at 2782 is the completed live-update hook, after the player update loop; `f.R` at 25 is conditional and must not stand in for this hook.
- The replay branch of `f.v()` loads `f[aw]` at offsets 20–26, temporarily substitutes recorded values, renders, then restores live values at 710–751. It can mutate `aw` *later* in playback-control logic and returns at 1987. Record the slot that was actually loaded, not `aw` at exit; only publish a replay tag on successful replay draw. A hold on the same replay slot is not a new advance. Do not count a restart/rewind across a single forward-play observation window. A match update followed by a replay draw must not tag the replay buffer as live.

## KEmulator reference

Inspected public `shinovon/KEmulator` (nnmod) at `f4c081e47801dd8dbedaf0e081fa7433dee88fe3`; this is a target for instrumentation, not proof that the capture in checkpoint 16 used this revision. In `src/main/emulator/EventQueue.java`, `internalRepaint()` draws into a back buffer and, with async flush, copies to `scr.getScreenImg()` before requesting repaint. In `src/main/emulator/ui/swt/EmulatorScreen.java`, the active SWT blit is `buf.copyToScreen(gc, ...)` (or `buf.copyToScreen(gc)`) in `paintControl()`. The adjacent `gc.drawImage(this.screenImg, ...)` branch is the paused hold image, **not** active gameplay. Couple screen-copy and provenance publication under the same synchronization as the display snapshot; clear provenance on other screen writers or unsupported copies and count only actual blits. Distinguish emulator blits from physical monitor refresh.

Next: implement those hooks and capture stock live play and separate forward replay. Do not change the cap before obtaining that baseline.
