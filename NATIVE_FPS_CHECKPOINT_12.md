# Checkpoint 12 — isolated native 31 ms ground contact

`tools/IsolatedGround31.java` advances actual ball state twice per stock 62 ms interval. It never samples frames or blends positions between two stock results. It is an **offline experiment, not an E27 patch**: an unowned, zero-spin ball with no nearby players or boundaries. It tests only ground rolling, a small impact, and bounce. The E27 archive, checks, game loop, and `main` have not changed.

## Verified against original bytecode

The comparison harness invokes the original JAR's `e.c():V` once per fixture on an isolated state (empty player array, supplied ground parameters). It does not start the MIDlet. Stock ground height is 36, distinct from the player contact gate at 468. The tested friction/restitution pairs `(10,135)`, `(14,80)`, `(8,160)` are from `f.t()`; the original uses a restitution divisor of 256. See stock `e.c()` offsets 1479–1484 (ground test), 1687–1718 (bounce/clamp/low-bounce cutoff), and 1721–1778 (ground drag).

Use the pinned FreeJ2ME source and JDK 21 from [checkpoint 10](NATIVE_FPS_CHECKPOINT_10.md), plus the extracted original JAR from [the baseline](NATIVE_FPS_BASELINE.md). On a Unix-like system, from the branch checkout:

```sh
mkdir -p build/ground
find "$FREEJ2ME/src" -name '*.java' >build/ground/sources.txt
javac -d build/ground @build/ground/sources.txt tools/Airborne31.java tools/IsolatedGround31.java tools/IsolatedGround31Test.java
java -Djava.awt.headless=true -cp 'build/ground:./eFootball_2027_Fixed.jar' IsolatedGround31Test
```

All 21 fixture checks and the boundary-rejection check passed on Zulu JDK 21.0.5. **These are invariant checks, not stock parity.** Examples for friction/restitution `(10,135)`:

| Fixture at the same 62 ms endpoint | Stock | Two native 31 ms steps |
| --- | --- | --- |
| Roll from `(x,y)=(0,0)` at `(40,30)` | position `(40,30)`; velocity `(32,24)` | position `(38,28.5)`; velocity `(32,24)` |
| Low-speed roll at `vx=5` | `x=5`, stopped | `x=2.5`, stopped |
| Early drop from `z=60`, `vz=-64` | at ground `z=36`, upward `vz=33` | already off ground `z=52.875`, upward `vz=25.750` |

The candidate applies contact at the end of the substep that lands. The next substep can already bounce upward while stock is only just registering the landing. Half-step rolling drag also changes displacement. Neither behavior is automatically acceptable just because the solver runs twice as often. Do not wire this prototype into a playable build until bounce timing and rolling distances have a justified tolerance and have been checked in live stock/candidate matches. This fixture does not exercise player contact, goal/boundary logic, ownership, spin, or replay.

## Resume

Start at [the handoff](NATIVE_FPS_HANDOFF.md). Obtain a working unmodified stock setup before match integration. Then separate the existing draw/tick effects without raising cadence and add ground, player contact, and boundary fixtures to evaluate any genuine 31 ms candidate.
