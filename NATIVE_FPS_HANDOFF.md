# E27 native FPS — checkpoint 3 / handoff

**Status: no playable high-FPS build.** The original archive is unchanged. [Checkpoint 1](NATIVE_FPS.md) maps the update/draw loop; [checkpoint 2](NATIVE_FPS_BASELINE.md) records the stock FreeJ2ME startup error and how to reproduce it. This checkpoint adds an isolated stock-vs-candidate physics test, not a game patch.

## Verified test

`tools/AirborneStepProbe.java` calls the original `e.c()` unit with deterministic, unowned, zero-spin test states chosen to stay away from collision branches. An independent integer reference matched original position and velocity exactly in 9,600 transitions. A separate candidate advances gravity, drag and position independently at 31 ms per step; it does not interpolate. Its position error relative to one stock 62 ms tick was at most 3.99 engine units. At 496 ms, its mean error was 23.75 and its maximum error was 44.46 engine units. This is **measured drift**, not equivalence. The candidate is desktop-only test code, not CLDC-ready, and it does not render, cover contact/spin, or advance players.

To rerun, use the same inputs as checkpoint 2. In that build recipe, add `tools/AirborneStepProbe.java` to the `javac` command, then run (POSIX):

```sh
java -Djava.awt.headless=true -cp 'classes:eFootball_2027_Fixed.jar' AirborneStepProbe
```

## Continue from here

1. Keep this test as a regression oracle; expand the fixture suite to low-speed motion, spin, ground bounce, field bounds, and player contact. Prototype a fixed-point half-step with fractional remainders and compare both positions and velocities at the same wall-clock instants.
2. Trace per-tick player movement, camera and animation independently. Keep match clocks and AI-decision cadence at the old rate until their assumptions are covered, while advancing and drawing fresh motion states at the higher rate. Separate persistent effects from render-only operations in `f.v()`. Do not bump `au` on its own.
3. For integration testing, use a copy or emulator setup that runs the stock distribution as supplied, with startup checks intact. Record the stock match and replay before measuring unique rendered gameplay states and comparing match speed in a candidate. No test so far establishes actual gameplay FPS.
