package javax.microedition.media;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import javax.microedition.media.control.VolumeControl;
import javax.sound.midi.InvalidMidiDataException;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.Receiver;
import javax.sound.midi.Sequence;
import javax.sound.midi.Sequencer;
import javax.sound.midi.ShortMessage;
import javax.sound.midi.Synthesizer;
import javax.sound.midi.Transmitter;

/**
 * MIDI Player backed by javax.sound.midi (Gervill, the JDK built-in synth).
 * Volume is applied by scaling Note-On velocity in the MIDI stream, keeping
 * the original MIDI data untouched.
 */
final class MidiPlayer implements Player, VolumeControl {

    private final byte[] data;
    private int state = UNREALIZED;
    private int loopCount = 1;
    private int volumeLevel = 100;
    private boolean muted;

    private Sequencer sequencer;
    private Synthesizer synthesizer;
    private Receiver volumeReceiver;

    private final List<PlayerListener> listeners = new ArrayList<>();

    MidiPlayer(byte[] data) {
        this.data = data;
    }

    /** Runs a blocking MIDI lookup on a worker thread with a hard timeout, so a
     *  wedged Windows MIDI service can never freeze the game (seen in the wild:
     *  MidiSystem.getFirstDevice() blocking the paint thread indefinitely). */
    private static <T> T withTimeout(String what, java.util.concurrent.Callable<T> c) throws MediaException {
        FutureTask<T> task = new FutureTask<>(c);
        Thread worker = new Thread(task, "midi-lookup");
        worker.setDaemon(true);
        worker.start();
        try {
            return task.get(5, TimeUnit.SECONDS);
        } catch (TimeoutException e) {
            throw new MediaException("timed out " + what);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new MediaException("interrupted " + what);
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause instanceof MediaException) throw (MediaException) cause;
            throw new MediaException(String.valueOf(cause));
        }
    }

    private void ensureLoaded() throws MediaException {
        if (sequencer != null) return;
        try {
            Sequence seq = parseSequence(data);
            if (seq == null || seq.getTracks().length == 0 || seq.getMicrosecondLength() == 0) {
                // Some original music slots have an MTrk chunk length that is a few
                // bytes longer than the actual data (tolerated by phone MIDI
                // implementations, rejected/ignored by Java Sound). Repair in memory.
                byte[] repaired = repairTrackLengths(data);
                if (repaired != null) {
                    Sequence fixed = parseSequence(repaired);
                    if (fixed != null && fixed.getTracks().length > 0) seq = fixed;
                }
            }
            if (seq == null || seq.getTracks().length == 0) throw new MediaException("no MIDI tracks");
            synthesizer = withTimeout("opening synthesizer", () -> {
                Synthesizer s = MidiSystem.getSynthesizer();
                s.open();
                return s;
            });
            sequencer = withTimeout("opening sequencer", () -> {
                Sequencer sq = MidiSystem.getSequencer(false);
                sq.open();
                return sq;
            });
            // Chain: sequencer -> velocity-scaling receiver -> synthesizer
            volumeReceiver = new VelocityScalingReceiver(synthesizer.getReceiver());
            Transmitter tx = sequencer.getTransmitter();
            tx.setReceiver(volumeReceiver);
            sequencer.setSequence(seq);
        } catch (javax.sound.midi.MidiUnavailableException | InvalidMidiDataException e) {
            if (Boolean.getBoolean("e27.audio.debug")) System.err.println("[audio] load failed: " + e);
            closeQuietly();
            throw new MediaException("cannot load MIDI: " + e);
        }
    }

    /** Parses a standard MIDI file; returns null if Java Sound rejects it. */
    private static Sequence parseSequence(byte[] bytes) {
        try {
            return MidiSystem.getSequence(new ByteArrayInputStream(bytes));
        } catch (InvalidMidiDataException | IOException e) {
            return null;
        }
    }

    /**
     * If an MTrk chunk declares more bytes than actually exist, clamp its
     * declared length to the available bytes. Returns a repaired copy, or null
     * if nothing needed changing (or the data is not SMF).
     */
    private static byte[] repairTrackLengths(byte[] data) {
        if (data.length < 14 || data[0] != 'M' || data[1] != 'T' || data[2] != 'h' || data[3] != 'd') return null;
        byte[] out = data.clone();
        boolean changed = false;
        int pos = 0;
        while (pos + 8 <= out.length) {
            boolean isTrack = out[pos] == 'M' && out[pos + 1] == 'T' && out[pos + 2] == 'r' && out[pos + 3] == 'k';
            boolean isHeader = out[pos] == 'M' && out[pos + 1] == 'T' && out[pos + 2] == 'h' && out[pos + 3] == 'd';
            if (!isTrack && !isHeader) break;
            int len = ((out[pos + 4] & 0xFF) << 24) | ((out[pos + 5] & 0xFF) << 16)
                    | ((out[pos + 6] & 0xFF) << 8) | (out[pos + 7] & 0xFF);
            int avail = out.length - (pos + 8);
            if (len < 0 || len > avail) {
                if (isTrack) {
                    int newLen = avail;
                    // Trim any bytes after the final End-of-Track meta event.
                    for (int i = pos + 8 + avail - 3; i >= pos + 8; i--) {
                        if (out[i] == (byte) 0xFF && out[i + 1] == 0x2F && out[i + 2] == 0x00) {
                            newLen = i + 3 - (pos + 8);
                            break;
                        }
                    }
                    out[pos + 4] = (byte) (newLen >>> 24);
                    out[pos + 5] = (byte) (newLen >>> 16);
                    out[pos + 6] = (byte) (newLen >>> 8);
                    out[pos + 7] = (byte) newLen;
                    changed = true;
                    pos += 8 + newLen;
                } else {
                    break;
                }
            } else {
                pos += 8 + len;
            }
        }
        return changed ? out : null;
    }

    private void closeQuietly() {
        try { if (sequencer != null) sequencer.close(); } catch (Throwable ignore) {}
        try { if (synthesizer != null) synthesizer.close(); } catch (Throwable ignore) {}
        sequencer = null;
        synthesizer = null;
        volumeReceiver = null;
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
        try {
            if (!sequencer.isOpen()) sequencer.open();
        } catch (javax.sound.midi.MidiUnavailableException e) {
            closeQuietly();
            throw new MediaException("sequencer unavailable: " + e);
        }
        applyLoopCount();
        try {
            sequencer.start();
        } catch (Throwable t) {
            closeQuietly();
            throw new MediaException("sequencer start failed: " + t);
        }
        state = STARTED;
        if (Boolean.getBoolean("e27.audio.debug"))
            System.err.println("[audio] start: dur=" + (sequencer.getMicrosecondLength() / 1000)
                    + "ms loop=" + loopCount + " level=" + volumeLevel);
    }

    @Override
    public void stop() throws MediaException {
        if (sequencer != null && sequencer.isOpen()) sequencer.stop();
        if (state == STARTED) state = PREFETCHED;
    }

    @Override
    public void deallocate() {
        if (sequencer != null && sequencer.isOpen() && state != STARTED) sequencer.close();
    }

    @Override
    public void close() {
        closeQuietly();
        state = CLOSED;
    }

    private void applyLoopCount() {
        if (sequencer == null) return;
        // MIDP setLoopCount(n): n<0 => infinite; 1 => play once. Sequencer: -1 infinite, 0 once.
        int n = loopCount < 0 ? -1 : Math.max(0, loopCount - 1);
        sequencer.setLoopCount(n);
        if (loopCount <= 1) sequencer.setLoopStartPoint(0);
    }

    @Override
    public void setTimeBase(TimeBase base) throws MediaException {}

    @Override
    public TimeBase getTimeBase() { return null; }

    @Override
    public long setMediaTime(long now) throws MediaException {
        if (sequencer != null) {
            long micros = Math.max(0, now);
            if (micros >= sequencer.getMicrosecondLength() && sequencer.getMicrosecondLength() > 0)
                micros = 0;
            sequencer.setMicrosecondPosition(micros);
            return sequencer.getMicrosecondPosition();
        }
        return 0;
    }

    @Override
    public long getMediaTime() {
        return sequencer != null ? sequencer.getMicrosecondPosition() : TIME_UNKNOWN;
    }

    @Override
    public int getState() { return state; }

    @Override
    public long getDuration() {
        return sequencer != null ? sequencer.getMicrosecondLength() : TIME_UNKNOWN;
    }

    @Override
    public String getContentType() { return "audio/midi"; }

    @Override
    public void setLoopCount(int count) {
        if (state == STARTED) throw new IllegalStateException("cannot change loop count while started");
        this.loopCount = count;
    }

    @Override
    public void addPlayerListener(PlayerListener l) { if (l != null) listeners.add(l); }

    @Override
    public void removePlayerListener(PlayerListener l) { listeners.remove(l); }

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
    public void setMute(boolean mute) { this.muted = mute; }

    @Override
    public boolean isMuted() { return muted; }

    @Override
    public int setLevel(int level) {
        this.volumeLevel = Math.max(0, Math.min(100, level));
        return this.volumeLevel;
    }

    @Override
    public int getLevel() { return volumeLevel; }

    /** Scales Note-On velocity by the volume level (level 0..100). */
    private final class VelocityScalingReceiver implements Receiver {

        private final Receiver sink;

        VelocityScalingReceiver(Receiver sink) { this.sink = sink; }

        @Override
        public void send(javax.sound.midi.MidiMessage msg, long timeStamp) {
            int master = Manager.getMasterLevel();
            boolean masterMute = Manager.isMasterMuted();
            if (muted || masterMute || master == 0) {
                if (msg instanceof ShortMessage) {
                    ShortMessage sm = (ShortMessage) msg;
                    if (sm.getCommand() == ShortMessage.NOTE_ON && sm.getData2() > 0) return; // drop audible note-ons
                }
            } else if (msg instanceof ShortMessage) {
                ShortMessage sm = (ShortMessage) msg;
                if (sm.getCommand() == ShortMessage.NOTE_ON && sm.getData2() > 0) {
                    int vel = Math.max(1, (sm.getData2() * volumeLevel * master) / 10000);
                    try {
                        ShortMessage scaled = new ShortMessage(sm.getStatus(), sm.getData1(), vel);
                        sink.send(scaled, timeStamp);
                        return;
                    } catch (InvalidMidiDataException ignore) {
                        // fall through and send the original
                    }
                }
            }
            sink.send(msg, timeStamp);
        }

        @Override
        public void close() { sink.close(); }
    }
}
