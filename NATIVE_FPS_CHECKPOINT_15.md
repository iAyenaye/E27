# Checkpoint 15 — independent ball updates at 30–60 Hz

Offline only: each step integrates position and velocity from the current simulation state, without access to a future state or a rendered frame. Uses Q12 values and carries the position remainder across steps. The one-second test drives each integer rate from 30 to 60 Hz with the checkpoint 14 clock; every moving-case step ID represents a different integrated position. Floor contact, lift after bounce, low-speed stop, and rejection without mutation passed on JDK 21.0.5. This does not measure frame presentation or prove unchanged gameplay.

```sh
mkdir -p build/ball
javac -d build/ball tools/Airborne31.java tools/NativeStepClock.java tools/IsolatedBallHz.java tools/IsolatedBallHzTest.java
java -cp build/ball IsolatedBallHzTest
```

## Stock comparison — fails trajectory parity

50 original `e.c()` steps equal 186 60-Hz candidate steps at 3.1 seconds of nominal simulation time. Friction 10/restitution 135. All three cases stopped at floor height. Positions are final `(x, y)`, rounded to two decimals.

| Case | Stock | 60 Hz candidate |
| --- | --- | --- |
| Roll from `(40,30)` velocity | `(120,90)` | `(105.45,79.09)` |
| Low-speed roll from `vx=5` | `(5,0)` | `(1.97,0)` |
| Bounce from `z=80`, `v=(20,15,-64)` | `(54,35)` | `(62.69,47.02)` |

Reproduce with the pinned FreeJ2ME source and extracted stock JAR from [checkpoint 2](NATIVE_FPS_BASELINE.md), in an offline disposable directory. Run from checkout, with `FREEJ2ME` an absolute path:

```sh
mkdir -p build/stock-compare
find "$FREEJ2ME/src" -name '*.java' > build/stock-compare/sources.txt
javac -d build/stock-compare @build/stock-compare/sources.txt tools/Airborne31.java tools/IsolatedGround31.java tools/IsolatedGround31Test.java tools/IsolatedBallHz.java tools/CompareBallHzToStock.java
java -Djava.awt.headless=true -cp 'build/stock-compare:./eFootball_2027_Fixed.jar' CompareBallHzToStock
```

Do not integrate this candidate yet: floor contact is resolved at step end, there is substantial rate-dependent drift in rolling and bounces, and it does not handle spin, ownership, player contact, pitch boundaries, or replay. Test improvements against matched elapsed time and original trajectories. The supplied JAR is unchanged; obtain a clean stock match and replay run per [checkpoint 13](NATIVE_FPS_CHECKPOINT_13.md).
