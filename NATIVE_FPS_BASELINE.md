# Native FPS — checkpoint 2: unmodified emulator baseline

See [checkpoint 1](NATIVE_FPS.md) for the timing and simulation split. The game JAR is unchanged. No higher-FPS build or live match baseline has been verified.

## Reproduce

Inputs: E27 ZIP at commit `0e255b562d1d7adbc7e29963dce6e071f61059f3`, FreeJ2ME at `hex007/freej2me@eb4ac87e9a0b212ba701691eb67ee4892b2b1173`, and JDK 21 (tested with Zulu 21.0.5). The ZIP SHA-256 is `88f97b75a8704c8321fcbacc114ec579859daf3e9207604d6b014aa62f9c958d`. Its bundled JAR SHA-256 is `74df26f197e80fe6723ec4172f6bfed0e7e6fe5bb6c2e7647cea44b728ef4646`. Use a disposable, offline directory when running the game; FreeJ2ME is not a security boundary.

From this branch's checkout, extract `eFootball_2027_Fixed.jar` from the ZIP and set `FREEJ2ME` to the extracted FreeJ2ME source directory. Then run:

```sh
mkdir -p classes
find "$FREEJ2ME/src" -name '*.java' > javafiles
javac -d classes @javafiles tools/E27Baseline.java
java -Djava.awt.headless=true -cp classes E27Baseline ./eFootball_2027_Fixed.jar 8 baseline.png
javap -classpath ./eFootball_2027_Fixed.jar -c -p b f e c
```

Observed at 416x416: the unmodified MIDlet constructs a Canvas, then shows the built-in error `It appears that the game name or vendor has been modified.` The active display stays `javax.microedition.lcdui.Alert` and the platform present counter stays at one for eight seconds. The outer ZIP contains no `.jad` descriptor. This result is specific to the bundled JAR in the test setup; it does not determine whether a working distribution or another setup exists. The harness counts platform flushes, not unique gameplay frames. Do not treat an alert flush as gameplay FPS or use a bypass as a baseline.

## Bytecode checks

- `b.run()` reads `au:I`, divides 1000 by it and waits; `b.bP()` invokes `f.o:()V` then `f.v:()V`. These were checked against original bytecode, not just decompiled Java.
- `b`, `c`, `e` and `f` are classfile version 45.3 with CLDC `StackMap` attributes. A replacement class needs correct verification metadata.
- `f.v:()V` is not pure rendering: its bytecode includes 91 direct field-write instructions (including temporary sprite state as well as persistent counters and flags). Calling it extra times without reviewing its effects is not a safe way to raise FPS. `b.paint(Graphics)` also performs input and state updates.

## Next checkpoint

Obtain an unmodified JAR/JAD or documented emulator setup that starts and enters a match, then capture wall-clock match speed, actual match presents, player/ball trajectories and replay behavior before modifying pacing. Keep startup checks intact. Work on timing and gameplay changes independently of the launch issue.
