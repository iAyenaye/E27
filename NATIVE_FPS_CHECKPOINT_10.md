# Checkpoint 10 — observe actual E27 emulator buffers

The original game binary and startup behavior are unchanged. This tool is measurement infrastructure, **not a native FPS patch**. The separate physics/timing demos do not count as E27 matches.

## Run the observer

Use the FreeJ2ME checkout at `hex007/freej2me@eb4ac87e9a0b212ba701691eb67ee4892b2b1173`, JDK 21, and the original [E27 stock JAR](NATIVE_FPS_BASELINE.md) extracted from the ZIP. Run in a disposable offline working directory; FreeJ2ME is not a sandbox. Set `REPO` and `FREEJ2ME` to absolute checkout paths. Pass the path to the extracted JAR, not the outer ZIP.

```sh
mkdir -p classes
find "$FREEJ2ME/src" -name '*.java' >sources.txt
javac -d classes @sources.txt "$REPO/tools/E27PresentAudit.java"
java -Djava.awt.headless=true -cp classes E27PresentAudit --self-test
java -Djava.awt.headless=true -cp classes E27PresentAudit /path/to/eFootball_2027_Fixed.jar 5
```

For a working setup, optionally pass a text file with rows `offset_ms keycode hold_ms`, in sorted, nonoverlapping order, timed from the return of `startApp`; `#` starts a comment. This uses ordinary emulator key presses. The tested launch uses no key file. The observer includes startup callbacks and normally exits with status 3 if it finds no consecutive changed state-63 buffers (2 if load fails). It does not dismiss alerts automatically.

## What it measures

The observer samples the FreeJ2ME LCD at its painter callback, compares consecutive pixel arrays exactly, and reports the result separately for Alert, E27 `b.h:I==63` (match-loop dispatch), `b.h:I==64` (alternate draw dispatch), and other screens/states. The phase markers are specific to this binary and are not proof of active play. A new screen, phase, or size starts a segment and is not counted as a change. Repeats and changes refer to consecutive buffers, not all-time unique images. Pixel changes can come from overlays, animation, or clock text without a new physics step; identical pixels can also mask a genuine step. The observer has overhead and says nothing about physical monitor refresh. Do not divide a match band's counter by the whole run's duration to claim gameplay FPS.

## Verified result

Under Zulu JDK 21.0.5 and pinned FreeJ2ME at 416x416, the in-memory accounting self-test passed (segment, repeated and changed buffers). The unchanged stock JAR produced one Alert callback, no match or alternate-draw callbacks, and exited with status 3 after a five-second observation window. The final screen said `It appears that the game name or vendor has been modified.` **Zero playable match footage and no measured gameplay FPS.**

## Resume

Obtain a legitimately working stock setup or intact JAR/JAD pair and measure a live match and replay. Don't change startup checks or treat a probe/alert as the baseline. Use [checkpoint 9](NATIVE_FPS_CHECKPOINT_9.md) when auditing stateful render calls. Actual acceptance requires a match-state step ID separate from the framebuffer comparison and paired stock/candidate checks of elapsed clock, player and ball movement, contact, and replay.
