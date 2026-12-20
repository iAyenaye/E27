# Native FPS — checkpoint 13: KEmulator stock launch gate

**Purpose:** use the user's offer to test the actual unmodified game in KEmulator. This checkpoint is a launch/baseline investigation, not an FPS patch.

## Test package

The supplied stock JAR was copied without modification into `eFootball_2027_Fixed_stock_baseline.jar`. SHA-256 was verified as `74df26f197e80fe6723ec4172f6bfed0e7e6fe5bb6c2e7647cea44b728ef4646`, matching the stock archive recorded in checkpoint 2. The downloadable ZIP has that JAR plus a short KEmulator readme and a results template.

No match-ready FPS JAR is being claimed or supplied. No frame generation, interpolation, deliberate duplicate frames, timing changes, or startup-check bypass was introduced. `main` and the original archive remain untouched.

## Why test stock first

Verified bytecode and the prior baseline audit show: `b.run()` repaints then waits on `1000 / b.au` (nominal 62 ms with `b.au=16`); match path `b.bP()` calls `f.o()` then `f.v()`; `f.v()` has state writes and is not a render-only function. A cap-only change or extra call could change game speed/state and would not be an honest high-FPS test. FreeJ2ME displayed `It appears that the game name or vendor has been modified.` for the supplied archive. That finding is specific to that setup; KEmulator behavior is not yet known. Do not patch the check.

## Ask the user to report

- KEmulator version, device/profile and screen settings.
- Exact launch result, including exception or alert text.
- Whether the title/menu appears; whether a playable match starts; whether a replay runs.
- Optional screenshot/recording (recording FPS by itself is not game FPS).

If KEmulator reaches real gameplay, capture a stock match/replay baseline before any timing change. Then continue the controlled simulation-step/present instrumentation and verify current independently simulated states. If it shows the same alert, stop and request a legitimately working stock package or documented setup; do not create a bypass.

## Reproduce the artifact hash

`sha256sum eFootball_2027_Fixed_stock_baseline.jar` should print:

```text
74df26f197e80fe6723ec4172f6bfed0e7e6fe5bb6c2e7647cea44b728ef4646  eFootball_2027_Fixed_stock_baseline.jar
```
