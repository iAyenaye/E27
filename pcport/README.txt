eFootball 2027 — PC PORT (first playable build)
=====================================================================

WHAT THIS IS
------------
Your J2ME game running as a real PC app. No emulator. The original 16 game
classes (a.java ... qq.java, byte-for-byte logic) run on a hand-written PC
implementation of the phone APIs they use (Canvas/Graphics/Image, MIDlet,
RMS saves, MIDI music). Original resources, untouched.

Files:
  eFootball2027-PC.jar   the game — everything in one file
  run.bat [scale]        launch it (default 2 = 704x832 window)
  test-headless.bat      boots the game with no window, saves 1 screenshot
                         per second into captures\
  build.ps1              rebuilds the jar from game\ + src\ sources
  game\                  the game's own source (only change: resource stream
                         gets phone-accurate skip() semantics — see NOTES)
  src\                   the PC phone-API implementation (javax.microedition.*)
  resources\             extracted resources (NOTE: files "r" and "s" can't
                         live here — Windows collides them with the R/ and
                         S/ folders — they are taken from the original jar at
                         build time; use the jar, not this folder, if in doubt)

HOW TO LAUNCH
-------------
  run.bat            (or:  java -jar eFootball2027-PC.jar)
  The window now auto-fits your screen and is freely resizable — the game
  image always scales to the window with correct aspect ratio.
  Close the window to quit. Saves go into the .\rms folder.

CONTROLS (matches your KEmulator settings exactly)
--------------------------------------------------
  PC key          phone input
  --------------  ---------------------------------
  Arrow keys      D-pad up/down/left/right
  Enter           D-pad center (Fire)
  B               Left soft key
  N               Right soft key
  Q / W / E       1 / 2 / 3
  A / I / D       4 / 5 / 6      (I = phone key 5, separate from Enter)
  X / S / C       7 / 8 / 9
  J               0
  K               * (star)
  O               # (pound)

WHAT'S VERIFIED SO FAR
----------------------
- Boots clean: headless runs, zero exceptions, all resources load
- License/integrity self-checks pass (name/vendor properties supplied)
- All game images decode (PNG checksums repaired in memory at load)
- Screen responds to key presses (state transitions confirmed in captures)
- Full match playable: kickoff → final whistle, match clock runs,
  goals/score update, crowd ambience slot plays when the match starts
- Loading bar + text now visible while the match loads (previously blank)
- Pause menu opens via window minimize/restore (phone app hide/show)
- Windowed mode runs without crashing; window auto-fits/resizable,
  aspect-preserving nearest-neighbor scaling
- Saves (RMS) persist to .\rms
- Sound: original MIDI music plays via the JDK synthesizer; the one AMR
  crowd/ambience track (slot 9) now plays from a pre-decoded WAV copy
  (see NOTES). Sound is OFF by default — turn it ON in-game.

KNOWN ISSUES / NOT DONE YET
--------------------------
0. FIXED since first build:
   - rotated/mirrored sprites (radar markers, crowd tiles, UI arrows) were
     corrupted by wrong transform math; now pixel-verified for all 8
     transforms (see TransformTest).
   - crash at the crowd/background wrap seam: the game draws zero-width
     regions there; phones treat that as a no-op, the port now does too.
   - freeze on fresh boot: run.bat used -cp classes;resources, where Windows
     resolves resource "r" to the R\ sprite folder. Both launchers now run
     the jar (zip entries are case-sensitive and keep r and R/ separate).
   - Window fits the screen and is resizable.
   If the game ever freezes, it writes freeze-log.txt (all thread stacks)
   and game-error.log (any internal errors) next to the jar — send those.
1. Crowd/ambience audio: sound slot 9 is an AMR recording ('#!AMR' chunk)
   which Java SE cannot decode. The port now ships a pre-decoded WAV copy
   of that one asset (extras/crowd.wav → pc/crowd.wav in the jar; see
   tools\amr\AmrToWav.java) and substitutes it when the game requests the
   AMR track. All other slots are MIDI and play via the JDK synthesizer.
   Slot 10 (main theme) ships with an MTrk length 4 bytes too long for
   Java Sound, so the port clamps it in memory at load; the original
   resource is untouched. Sound is OFF by default — turn it ON in the
   game's audio/settings choice or you will hear nothing.
2. The intro/boot sequence was only verified by screenshots + pixel stats —
   I have not visually confirmed the screens look right. Check them.
3. Full match (kickoff to final whistle) is now playable — goals/score,
   match clock, and all match screens verified via headless captures. If
   you hit a crash or a wrong-looking screen mid-match, tell me exactly
   what you did and I'll fix it.
 4. Window resolution is up to you now: View > Window Size (presets up to
    4K) + Fullscreen (F11) + scaling filter/aspect in the menu bar.
5. Frame rate: the port presents at the game's native 16 ticks/s cadence.
   Higher FPS is a later milestone, and per your earlier verdict only if it
   can be done without changing how the game plays.
6. Sound ON/OFF follows the game's own settings (slot b_c_2[6]) — no
   the menu bar adds master volume / mute on top of it.

TECHNICAL NOTES (what was needed to make it run)
-----------------------------------------------
- Full-skip streams: J2ME guaranteed InputStream.skip(n) actually skips n
  bytes; JDK streams may skip fewer. The game's resource loader depends on
  the phone behavior, so its one stream-open call wraps the stream with a
  phone-accurate skip. This was the cause of image corruption on first run.
- PNG CRC repair: the game's assets ship with deliberately corrupted PNG
  checksums (anti-tamper). Phones ignored them. Java SE refuses to decode
  such PNGs, so the port recomputes CRCs at load time. Pixel data untouched.
- Missing files r and s: the original jar contains root-level files "r"
  (808 bytes) and "s" (366 bytes) that were lost in earlier extractions
  because Windows collides them with the R/ and S/ folders. The port takes
  them from the original jar (zip entries are case-sensitive). They are
  required — without "r" the game crashes loading player data.
- MIDlet app properties (MIDlet-Name eFootball 2027, MIDlet-Vendor
  Konami /Mod By Fenosoa, MIDlet-1) are supplied by the launcher so the
  game's own anti-tamper check passes.
- Music: MIDI played via the JDK synth; the game sets VolumeControl level
  50, which the port implements by scaling MIDI note velocities.

RECENT FIXES (this session)
---------------------------
- native menu bar: File / View / Audio / Controls / Help with settings
  (window size presets up to 4K, fullscreen F11, scaling filter, aspect,
  FPS counter toggle, master volume + mute, key mapping dialog, F12
  screenshot, controls reference). Settings persist via java.util.prefs.
- display tearing/flicker fixed: window now paints from a stable snapshot
  (game thread never races the window repaint); smooth scaling pre-composes
  over opaque black so transparent edges can't halo. Default filter is
  Nearest (sharp) — bilinear/bicubic shimmer animated pixel art at the
  bottom HUD, so use them only if you prefer smooth.
- match loading bar/text now visible: the 200ms frame-pacing sleep ran
  before the bar was drawn (so it flashed for milliseconds); it now runs
  after the bar, so the progress bar shows for the whole frame while the
  match loads.
- match loading no longer hangs: ImageIO decodes were going through a
  disk-backed temp file (could stall for seconds, tripping the freeze
  watchdog). The port now decodes with an in-memory cache
  (ImageIO.setUseCache(false)).
- crowd/ambience audio: the AMR-NB track (slot 9) now plays from a
  pre-decoded WAV copy bundled in the jar (pc/crowd.wav), decoded offline
  once from the original asset. Original resources untouched.
- removed dev-only debug hooks (e27.dbg.* / --hide/--show) from the release
  build; sound still gated by the in-game setting and -De27.sound=on.

REBUILDING
----------
  powershell -ExecutionPolicy Bypass -File build.ps1
(needs the original eFootball_2027_Fixed.jar in the parent folder)
