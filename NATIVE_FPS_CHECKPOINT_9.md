# Checkpoint 9 — stock timing and renderer callers

This is a bytecode audit of the original game, not a new JAR or a gameplay FPS result. No changes to the archive, startup checks, or `main`. See [checkpoint 8](NATIVE_FPS_CHECKPOINT_8.md) for the independent timing probe.

## Reproduce

Extract the original JAR from the repository ZIP. Verify its SHA-256 is `74df26f197e80fe6723ec4172f6bfed0e7e6fe5bb6c2e7647cea44b728ef4646`, then run `javap -classpath eFootball_2027_Fixed.jar -c -p b f e c`. Verified with Zulu JDK 21.0.5. Offsets below are method-relative decimal bytecode offsets, not source lines.

## What the stock loop actually does

- `b.run()` requests a Canvas repaint at offset 1; offsets 4–16 calculate a deadline from the previous timestamp plus integer `1000 / au`. Offsets 17–29 yield and sample `currentTimeMillis()` until the deadline. All five direct writes to `b.au:I` use 16: constructor at 318, `c(boolean)` at 31, `bM()` at 356, `bO()` at 6, `bQ()` at 2. The nominal stock interval is 62 ms (~16.13 Hz), not a measurement of gameplay or display FPS.
- `b.paint(Graphics)` increments `b.p:I` at 59 on its regular path and updates input state, including tick-based input counters, before dispatching. The call to `bP()` is at 8202; `bR()` is at 8208. Thus `b.p` is a paint counter, not proof of a new game update.
- `bP()` checks transition flags before calling `f.o()` at 25 and `f.v()` at 28. `bR()` calls `f.v()` at 6 if `f.g` is set and otherwise calls `b.a(-1)`. Only `bP()` directly calls `f.o()` in `b`; there are six direct `f.v()` call sites in `b`.

| `b` method | Offset of `f.v()` call |
| --- | ---: |
| `ak()` | 44 |
| `aw()` | 51 |
| `bx()` | 16 |
| `bN()` | 209 |
| `bP()` | 28 |
| `bR()` | 6 |

`f.o()` writes match counter `f.R:I` at 25 on a guarded path and calls `e.c()` at 50. `f.v()` has guarded writes to `ap` (7077), `b_` (7085 and 7680), and `a:Z` (7820). Those writes are examples, not an exhaustive list. The renderer is shared across multiple states: moving its writes to `bP()` only would not preserve behavior for all callers.

## Resume

1. Establish a working stock match and replay baseline. The prior FreeJ2ME launch stops at a name/vendor alert; keep the checks intact.
2. Audit side effects at each `f.v()` caller and keep them in original order and at original cadence in the first refactor. A repaint-only or cap-only change cannot qualify.
3. For higher FPS, step motion and contacts at the new cadence and render the newly simulated state; keep match clock, input semantics, and replay behavior comparable to stock. Count gameplay presentations separately from menus, callbacks and unchanged buffers. Report clock and trajectory comparisons alongside the rate.
