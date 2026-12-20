# Checkpoint 4 — fixed-point airborne step

No playable high-FPS E27 build yet. The original JAR, launch checks, and `main` are unchanged. See [previous handoff](NATIVE_FPS_HANDOFF.md).

`tools/Airborne31.java` advances unowned, zero-spin, isolated airborne motion every 31 ms using Q12 position and velocity and signed subpixel remainders. It consumes only current physical state, not stock end states or rendered frames. Leave contact, spin, field bounds, owned ball, ground, player motion, camera, and rendering out of this prototype. An out-of-domain step rejects atomically rather than skipping a collision.

With JDK 17 and the stock JAR extracted from the repo ZIP (POSIX; `FREEJ2ME` is the extracted emulator source directory):

```sh
mkdir -p classes
find "$FREEJ2ME/src" -name '*.java' > javafiles
javac -d classes @javafiles tools/Airborne31.java tools/Airborne31Test.java
java -Djava.awt.headless=true -cp 'classes:eFootball_2027_Fixed.jar' Airborne31Test
```

Verified 19,200 independent 31 ms substeps. Max component error against a floating-point 31 ms reference was 0.01144. Against original 62 ms gameplay physics: position drift max 3.988 after 62 ms, mean/max 23.746/44.454 after 496 ms; max velocity differences 2.002/9.496 (engine units per old tick). Fixed-point arithmetic preserves subpixel information; it does not eliminate the gameplay model drift. The previous 9,600-transition stock oracle also reran successfully.

Stock E27 on FreeJ2ME again stayed at a name/vendor alert for the 8-second capture with one flush and zero match frames. Test the untouched original on KEmulator or obtain a known-working original JAR/JAD and emulator setup, without changing checks. Then collect gameplay baseline data before claiming compatibility.

Next: separate stock discrete gameplay decisions/clocks from motion, migrate player motion and contacts, inventory `f.v()` writes before calling any part of it on a 31 ms schedule, and independently count distinct rendered simulation samples on a running match. Don't raise `au` by itself.
