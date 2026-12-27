package javax.microedition.media;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

import javax.microedition.media.control.VolumeControl;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineListener;

/**
 * PCM/WAV sample player (javax.sound.sampled Clip). Used for pre-decoded
 * versions of audio assets that phones played natively but Java SE cannot
 * (the game's AMR-NB crowd/ambience loop). The game still hands the port the
 * original AMR bytes; Manager maps them to the derived WAV resource.
 */
final class SamplePlayer implements Player, VolumeControl {

    private final byte[] wav;
    private int state = UNREALIZED;
    private int loopCount = 1;
    private int volumeLevel = 100;
    private boolean muted;

    private Clip clip;
    private long durationMicros = TIME_UNKNOWN;

    SamplePlayer(byte[] wav) {
        this.wav = wav;
        ACTIVE.add(this);
    }

    private void ensureLoaded() throws MediaException {
        if (clip != null) return;
        try (AudioInputStream in = AudioSystem.getAudioInputStream(new ByteArrayInputStream(wav))) {
            Clip c = AudioSystem.getClip();
            c.open(in);
            c.addLineListener(new LineListener() {
                @Override
                public void update(LineEvent e) {
                    // When a non-looping clip finishes on its own, reflect it in getState().
                    if (e.getType() == LineEvent.Type.STOP && !c.isRunning()
                            && c.getFramePosition() >= c.getFrameLength() - 1
                            && loopCount >= 0 && state == STARTED) {
                        state = PREFETCHED;
                    }
                }
            });
            clip = c;
            durationMicros = c.getMicrosecondLength();
        } catch (Exception e) {
            if (Boolean.getBoolean("e27.audio.debug")) System.err.println("[audio] wav load failed: " + e);
            closeQuietly();
            throw new MediaException("cannot load WAV: " + e);
        }
    }

    private void closeQuietly() {
        if (clip != null) { try { clip.close(); } catch (Throwable ignore) {} clip = null; }
    }

    private void applyVolume() {
        if (clip == null) return;
        try {
            FloatControl gain = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
            float dB;
            int m = Manager.getMasterLevel();
            if (muted || volumeLevel == 0 || Manager.isMasterMuted() || m == 0) {
                dB = gain.getMinimum();
            } else {
                double lvl = (volumeLevel / 100.0) * (m / 100.0);
                dB = (float) (20.0 * Math.log10(Math.max(0.0001, lvl)));
            }
            dB = Math.max(gain.getMinimum(), Math.min(gain.getMaximum(), dB));
            gain.setValue(dB);
        } catch (IllegalArgumentException ignore) {
            // no gain control on this line; leave at hardware default
        }
    }

    // ---- master volume/mute change notification ----
    private static final java.util.List<SamplePlayer> ACTIVE = new java.util.concurrent.CopyOnWriteArrayList<>();

    static void refreshAll() {
        for (SamplePlayer sp : ACTIVE) sp.applyVolume();
    }

    @Override
    public void realize() throws MediaException {
        if (state == CLOSED) throw new IllegalStateException("player closed");
        ensureLoaded();
        if (state == UNREALIZED) state = REALIZED;
    }

    @Override
    public void prefetch() throws MediaException {
        if (state == CLOSED) throw new IllegalStateException("player closed");
        realize();
        if (state == REALIZED) state = PREFETCHED;
    }

    @Override
    public void start() throws MediaException {
        if (state == CLOSED) throw new IllegalStateException("player closed");
        ensureLoaded();
        clip.setFramePosition(0);
        applyVolume();
        // MIDP setLoopCount(n): n<0 => infinite; 1 => play once. Clip.loop: -1 infinite, 0 once.
        clip.loop(loopCount < 0 ? Clip.LOOP_CONTINUOUSLY : Math.max(0, loopCount - 1));
        state = STARTED;
        if (Boolean.getBoolean("e27.audio.debug"))
            System.err.println("[audio] wav start: dur=" + (durationMicros / 1000)
                    + "ms loop=" + loopCount + " level=" + volumeLevel);
    }

    @Override
    public void stop() throws MediaException {
        if (clip != null && clip.isRunning()) clip.stop();
        if (state == STARTED) state = PREFETCHED;
    }

    @Override
    public void deallocate() {
        if (clip != null && clip.isOpen() && state != STARTED) { clip.close(); clip = null; }
    }

    @Override
    public void close() {
        closeQuietly();
        ACTIVE.remove(this);
        state = CLOSED;
    }

    @Override
    public void setTimeBase(TimeBase base) throws MediaException {}

    @Override
    public TimeBase getTimeBase() { return null; }

    @Override
    public long setMediaTime(long now) throws MediaException {
        if (clip != null) {
            long micros = Math.max(0, now);
            if (durationMicros > 0 && micros >= durationMicros) micros = 0;
            long frame = (long) (micros * clip.getFormat().getFrameRate() / 1_000_000.0);
            clip.setFramePosition((int) frame);
            return getMediaTime();
        }
        return 0;
    }

    @Override
    public long getMediaTime() {
        return clip != null ? (long) (clip.getFramePosition() * 1_000_000.0 / clip.getFormat().getFrameRate())
                : TIME_UNKNOWN;
    }

    @Override
    public int getState() { return state; }

    @Override
    public long getDuration() { return durationMicros; }

    @Override
    public String getContentType() { return "audio/amr"; }

    @Override
    public void setLoopCount(int count) {
        if (state == STARTED) throw new IllegalStateException("cannot change loop count while started");
        this.loopCount = count;
    }

    @Override
    public void addPlayerListener(PlayerListener l) {}

    @Override
    public void removePlayerListener(PlayerListener l) {}

    // ---- Controllable ----

    @Override
    public Control getControl(String controlType) {
        if (controlType != null && controlType.endsWith("VolumeControl")) return this;
        return null;
    }

    @Override
    public Control[] getControls() { return new Control[]{ this }; }

    // ---- VolumeControl ----

    @Override
    public void setMute(boolean mute) {
        this.muted = mute;
        applyVolume();
    }

    @Override
    public boolean isMuted() { return muted; }

    @Override
    public int setLevel(int level) {
        this.volumeLevel = Math.max(0, Math.min(100, level));
        applyVolume();
        return this.volumeLevel;
    }

    @Override
    public int getLevel() { return volumeLevel; }

    /** Loads a WAV resource bundled with the port (e.g. /pc/crowd.wav). */
    static byte[] loadResource(String name) throws IOException {
        try (InputStream in = SamplePlayer.class.getResourceAsStream(name)) {
            if (in == null) return null;
            try (java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream()) {
                byte[] buf = new byte[8192];
                int n;
                while ((n = in.read(buf)) != -1) out.write(buf, 0, n);
                return out.toByteArray();
            }
        }
    }
}
