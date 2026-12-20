# Checkpoint 14 — exact fixed-step clock through 60 Hz

This is timing infrastructure, not a playable 60 FPS patch. No game or emulator binary was modified. The clock schedules absolute deadlines using an exact rational rate instead of using 16 or 17 ms as a fixed 60 Hz interval. It only advances its step ID after the caller completes a real simulation update. It does not render or fill missed frames. Catch-up is bounded per pump; remaining debt stays pending and needs an explicit pause/backlog policy before integration.

```sh
mkdir -p build/clock
javac -d build/clock tools/NativeStepClock.java tools/NativeStepClockTest.java
java -cp build/clock NativeStepClockTest
```

Passed on JDK 21.0.5: all integer rates 1–60 Hz for 120 simulated seconds each, exact deadline boundaries, 250 ms stall with capped batches and retained debt, and rejection of double commits and backward elapsed time. No host sleep/jitter or gameplay performance is inferred from this test.

Also reran the original JAR (SHA-256 `74df26f197e80fe6723ec4172f6bfed0e7e6fe5bb6c2e7647cea44b728ef4646`) in pinned FreeJ2ME: the name/vendor alert stayed visible for the full 8-second sample, with only one platform present and no gameplay. The existing isolated ground fixture suite still passes. [Checkpoint 13](NATIVE_FPS_CHECKPOINT_13.md) remains the KEmulator stock launch/match/replay gate.
