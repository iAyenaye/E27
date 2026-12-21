# CP15 offline ball comparison

This reproduces the three fixtures in CompareBallHzToStock.java at E27 commit
59690f37fb118f87f09b4be06a473aa002dfc1d2, at 2×/3×/4× the original
nominal 62 ms tick. Only e.c() is invoked; no MIDlet, JAR edits, or workflow.

## Reproduction

Use a disposable offline directory. The source and the generated CSVs are in
this ZIP. Separately obtain the pinned public inputs and extract them locally:

- Stock ZIP: https://raw.githubusercontent.com/iAyenaye/E27/0e255b562d1d7adbc7e29963dce6e071f61059f3/eFootball_2027_Fixed.jar.zip
- FreeJ2ME source: https://codeload.github.com/hex007/freej2me/tar.gz/eb4ac87e9a0b212ba701691eb67ee4892b2b1173
- Tested JDK (Linux x64): https://cdn.azul.com/zulu/bin/zulu21.40.17-ca-jdk21.0.6-linux_x64.tar.gz

Expected SHA-256: stock ZIP `88f97b75a8704c8321fcbacc114ec579859daf3e9207604d6b014aa62f9c958d`, extracted JAR `74df26f197e80fe6723ec4172f6bfed0e7e6fe5bb6c2e7647cea44b728ef4646`.

With JDK 21 on PATH, FREEJ2ME pointing to the extracted source, and the stock
JAR next to Checkpoint15Ball.java:

```sh
mkdir -p classes
find "$FREEJ2ME/src" -name '*.java' > sources.txt
printf '%s\n' Checkpoint15Ball.java >> sources.txt
javac -d classes @sources.txt
java -Djava.awt.headless=true -cp 'classes:eFootball_2027_Fixed.jar' Checkpoint15Ball results
```

## Reading the output

- `cp15-trajectories.csv`: Q12 state (divide columns ending `_q12` by 4096;
  velocity is per 62 ms) at rational time `t_ms_num / t_ms_den`, including t=0.
- `cp15-contacts.csv`: observed stock impulse time and stock drift-chord floor
  estimate in separate columns; stock x/y is where the step commits. Swept
  contacts report their solved impact time and position. Floor support for a
  roll is not logged as an impact.
- `cp15-summary.csv`: worst absolute axis errors over all 51 matched times,
  endpoint Euclidean xy error, and first rest sample on each model's own grid.
  Contact time error is blank when the ordered kinds/counts disagree. The gate
  requires <=2 for both worst-axis errors and endpoint xy error, same ordered
  contacts within 31 ms of stock impulses, rest within 62 ms, and no sampled
  floor penetration or movement after rest. It was defined before candidate runs.

The split control uses drift and a height clamp before the stock boundary and
applies the unowned, spin-free integer map at that boundary. It is not
higher-frequency physics. The swept candidate freezes a local drag gain per
stock interval (reanchored at impact), applies its fractional root, integrates
gravity and drag, solves the floor crossing, applies one Q8 rebound with a
whole-unit cutoff, and continues with any time left. Low-speed ground stopping
uses finite linear deceleration. State is Q12 with position carry; analytical
flow and the contact search use double, not a full integer solver. Neither
candidate covers ownership, players, spin, pitch boundaries, or replay.


The repository handoff stores `cp15-trajectories.csv` as three ordered chunks named `cp15-trajectories.csv.part01`, `.part02`, `.part03` due to upload payload limits. Reconstruct exactly with `cat cp15-trajectories.csv.part0* > cp15-trajectories.csv`. The other CSVs are stored whole.
