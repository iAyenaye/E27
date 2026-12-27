package javax.microedition.media;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

import javax.microedition.media.protocol.DataSource;

/**
 * PC port Manager. Supports "audio/midi" (and "audio/x-midi"/"sp-midi") via the
 * JDK built-in synthesizer. Everything else (including the broken SFX chunks
 * and the one AMR track, which never played on phones either) throws
 * MediaException, which the game silently swallows — matching original behavior.
 */
public final class Manager {

    public static final String TONE_DEVICE_LOCATOR = "device://tone";
    public static final String MIDI_DEVICE_LOCATOR = "device://midi";

    private Manager() {}

    public static String[] getSupportedContentTypes(String protocol) {
        return new String[]{ "audio/midi", "audio/x-midi", "sp-midi" };
    }

    public static String[] getSupportedProtocols(String content_type) {
        return new String[]{ "http", "file", "resource" };
    }

    public static Player createPlayer(String locator) throws IOException, MediaException {
        throw new MediaException("locator players not supported: " + locator);
    }

    public static Player createPlayer(DataSource source) throws IOException, MediaException {
        try (InputStream in = source.getInputStream()) {
            return createPlayer(in, source.getLocator());
        }
    }

    public static Player createPlayer(InputStream stream, String type) throws IOException, MediaException {
        if (stream == null) throw new IllegalArgumentException("null stream");
        byte[] data;
        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            byte[] buf = new byte[8192];
            int n;
            while ((n = stream.read(buf)) != -1) out.write(buf, 0, n);
            data = out.toByteArray();
        }
        if (Boolean.getBoolean("e27.audio.debug"))
            System.err.println("[audio] createPlayer type=" + type + " bytes=" + data.length);
        if (type != null && (type.indexOf("midi") >= 0 || type.indexOf("sp-midi") >= 0)) {
            return new MidiPlayer(data);
        }
        // The game's crowd/ambience loop is AMR-NB, which phones played
        // natively but Java SE cannot decode. We ship a pre-decoded WAV copy
        // of that one asset (see tools\amr\AmrToWav.java) and substitute it.
        if ("audio/amr".equals(type)
                && data.length >= 6 && data[0]=='#' && data[1]=='!' && data[2]=='A' && data[3]=='M' && data[4]=='R') {
            byte[] wav = SamplePlayer.loadResource("/pc/crowd.wav");
            if (wav != null) return new SamplePlayer(wav);
            if (Boolean.getBoolean("e27.audio.debug"))
                System.err.println("[audio] AMR asset has no pre-decoded WAV; staying silent");
        }
        throw new MediaException("unsupported content type: " + type);
    }

    public static void playTone(int note, int duration, int volume) throws MediaException {
        throw new MediaException("tones not supported");
    }

    public static TimeBase getSystemTimeBase() {
        return () -> System.nanoTime() / 1000;
    }

    // ---- Ayenaye: master volume/mute for in-game options ----
    private static volatile int masterLevel = 100;
    private static volatile boolean masterMuted = false;

    public static void setMaster(int level, boolean muted) {
        masterLevel = Math.max(0, Math.min(100, level));
        masterMuted = muted;
        SamplePlayer.refreshAll();
    }

    public static int getMasterLevel() { return masterLevel; }
    public static boolean isMasterMuted() { return masterMuted; }

}
