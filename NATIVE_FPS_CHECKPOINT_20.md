# Checkpoint 20 — stop point and runtime blocker

**Stopped here at the user's request.** Checkpoint 19 (`2485b2279b753d2f2f7f24287f851a32cdf6bfb1`) contains the tracer and setup instructions. No playable higher-FPS build or live FPS measurement exists yet. `main`, the stock archive, and startup checks were not changed.

## What ran

- The pinned KEmulator nnmod base sources (`f4c081e47801dd8dbedaf0e081fa7433dee88fe3`) compiled with JDK 21 targeting Java 8, both stock and with the checkpoint 19 tracing changes. The tracer was checked against actual stock class bytecode and tested with synthetic events.
- An unmodified local KEmulator build was launched against the unmodified stock JAR (SHA-256 `74df26f197e80fe6723ec4172f6bfed0e7e6fe5bb6c2e7647cea44b728ef4646`). In this sandbox it stopped creating the SWT display (`gtk_init_check() failed`) before the MIDlet ran. The launcher exit code was not evidence of launch success.
- The scratch Xvfb attempt did not start: it could not invoke its XKB compiler from the expected path; a relocated attempt also lacked a shared library (`libaudit.so.1`). No match or replay was tested in either run. This says nothing about stock compatibility on a correctly configured desktop. Bridge mode is not a drop-in replacement for the SWT trace.

## First action on resume

Use the user's known working KEmulator setup, or the pinned nnmod build on a desktop/runner with working SWT display services. Confirm the original JAR starts unchanged. Follow [checkpoint 19](NATIVE_FPS_CHECKPOINT_19.md) to capture at least 30 seconds of stock match play and a separate forward replay with the state-to-blit tracer. Check IDs and clock behavior against the stock run before splitting simulation from drawing. Increase the real simulation cadence only after the stock-cadence refactor passes; do not substitute duplicated, interpolated or synthetic frames.
