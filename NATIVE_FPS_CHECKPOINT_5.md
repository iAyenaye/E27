# Checkpoint 5 — standalone MIDP rendering probe

**Not an E27 gameplay patch.** See [checkpoint 4](NATIVE_FPS_CHECKPOINT_4.md) for the fixed-point simulation and its measured drift versus stock. Neither the original archive nor `main` has changed.

The probe independently advances the ball model at nominal 31 ms intervals and draws the stepped state, without interpolation or frame generation. It starts a fresh trajectory on leaving the isolated airborne domain. The paint callback draws a 20-bit step ID into the top-left pixels. The FreeJ2ME verification tool decodes that ID from the LCD buffer on each present; it does not count queued repaints. The MIDlet's on-screen `draw/s` instead counts paint calls with a new ID, not external display presents.

Verified at 240x320 on FreeJ2ME: **171 new IDs in 6 seconds (28.50/s)**, with no repeated presents observed. The nominal 31 ms schedule is about 32.26 updates/s; scheduling and UI overhead lowered the measured rate. The probe deliberately drops pending work under load, so it is not a game clock implementation. This measurement is not E27 gameplay FPS or a KEmulator result.

## Build and verify

Use JDK 8, Eclipse ECJ 4.6.1 (`ECJ_JAR`), and FreeJ2ME source (`FREEJ2ME`). Run from the checkout (POSIX shell):

```sh
mkdir -p build/emu build/probe
find "$FREEJ2ME/src" -name '*.java' > build/emu-sources
javac -d build/emu @build/emu-sources tools/VerifyNativeFpsDemo.java
java -jar "$ECJ_JAR" -1.3 -target cldc1.1 -classpath build/emu -d build/probe tools/NativeFpsDemo.java tools/Airborne31.java
jar cfm build/e27-native-fps-probe.jar tools/native-fps-demo.mf -C build/probe .
java -Djava.awt.headless=true -cp build/emu VerifyNativeFpsDemo build/e27-native-fps-probe.jar
```

All four separately built MIDlet classfiles had version 45.3 and CLDC `StackMap` attributes. Only the demo classes go into this JAR. In KEmulator, open the demo JAR separately from E27 and wait a few seconds for the `sim/s` and `draw/s` counters.

## Next steps for E27

1. Try the stock JAR in KEmulator and record whether a match starts. If not, obtain a known-working original release and descriptor. Stock FreeJ2ME hits the game name/vendor alert; keep launch checks unchanged.
2. Capture stock wall-clock match clock, motion, inputs, and replay. Then split `b.paint`/`b.bP` and `f.v` before scheduling any additional match paints. Vineflower `f.java` is a map, not source of truth: inspect bytecode around replay save/restore (2309–2428), replay cursor/timers (2511–2564), replay ring writes (2909–2910), and event timers and random animation (2967–3336). Rendering must not advance those effects twice.
3. Integrate fresh player, camera, animation, and collision updates as well as ball updates; sample completed state IDs at presents in a running match. Do not count duplicate frames or bump `au` alone.
