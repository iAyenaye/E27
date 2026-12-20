package emulator.custom;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Map;
import java.util.WeakHashMap;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;

/** Opt-in stock E27 diagnostics; no game timing or rendering changes. */
public final class E27Trace implements Opcodes {
    private static final String OWNER = "emulator/custom/E27Trace";
    private static final String F_SHA = "52135c0d48e8f96708fa9479cddecc83fda36199d68460f2ae6dc21c7aee5ac0";
    private static final ThreadLocal<Paint> PAINT = new ThreadLocal<>();
    private static final String FILE = System.getProperty("e27.trace");
    private static final boolean PARITY = FILE != null && Boolean.getBoolean("e27.parity");
    private static final Capture CAPTURE = FILE == null ? null : new Capture(200_000, PARITY);
    public static final Object BUFFER_LOCK = new Object();
    // Called only under BUFFER_LOCK, together with the corresponding pixel copy/blit.
    private static final Map<Object, Tag> BUFFER_TAGS = new WeakHashMap<>();

    public static void bind(Object buffer, Tag tag) {
        if (tag == null) BUFFER_TAGS.remove(buffer);
        else BUFFER_TAGS.put(buffer, tag);
    }

    public static Tag tag(Object buffer) { return BUFFER_TAGS.get(buffer); }

    static {
        if (CAPTURE != null) Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            try { CAPTURE.save(Paths.get(FILE)); }
            catch (IOException e) { System.err.println("E27 trace was not saved: " + e); }
        }, "E27 trace writer"));
    }

    private E27Trace() {}

    public static boolean enabled() { return CAPTURE != null; }

    private static class Paint {
        Tag update, rendered;
        int slot = -1;
    }

    public static final class Tag {
        private final long epoch;
        private final int id;
        private Tag(long epoch, int id) { this.epoch = epoch; this.id = id; }
    }

    public static void beginPaint() {
        if (CAPTURE != null) PAINT.set(new Paint());
    }

    public static Tag endPaint(boolean success) {
        Paint paint = PAINT.get();
        PAINT.remove();
        if (paint == null) return null;
        if (!success || paint.rendered == null) {
            CAPTURE.close();
            return null;
        }
        return paint.rendered;
    }

    public static void endWindow() {
        if (CAPTURE != null) CAPTURE.close();
    }

    public static void liveUpdate() {
        Paint paint = PAINT.get();
        if (paint != null) paint.update = CAPTURE.live();
    }

    /** Samples only stock fields used by the regular-time HUD, after a live update. */
    public static void liveUpdate(int ticks, int scale, int end) {
        Paint paint = PAINT.get();
        if (paint != null) paint.update = CAPTURE.live(ticks, scale, end);
    }

    public static void liveDraw() {
        Paint paint = PAINT.get();
        if (paint != null) paint.rendered = paint.update;
    }

    public static void replaySlot(int slot) {
        Paint paint = PAINT.get();
        if (paint != null) paint.slot = slot;
    }

    public static void replayDraw() {
        Paint paint = PAINT.get();
        if (paint != null) paint.rendered = CAPTURE.replay(paint.slot);
    }

    public static void presented(Tag tag) {
        if (CAPTURE != null) CAPTURE.present(tag);
    }

    static ClassVisitor instrument(String className, byte[] raw, ClassVisitor sink) {
        if (!enabled() || !"f".equals(className)) return sink;
        if (!F_SHA.equals(digest(raw))) {
            System.err.println("E27 trace: f.class does not match stock; gameplay hooks disabled");
            return sink;
        }
        return visitor(sink);
    }

    private static String digest(byte[] raw) {
        try {
            byte[] hash = MessageDigest.getInstance("SHA-256").digest(raw);
            StringBuilder hex = new StringBuilder();
            for (byte b : hash) hex.append(Character.forDigit((b >>> 4) & 15, 16))
                                   .append(Character.forDigit(b & 15, 16));
            return hex.toString();
        } catch (NoSuchAlgorithmException e) { throw new AssertionError(e); }
    }

    // Shape anchors verified against the hashed class; never instrument an unknown build.
    private static ClassVisitor visitor(ClassVisitor sink) {
        return new ClassVisitor(ASM5, sink) {
            @Override public MethodVisitor visitMethod(int access, String name, String desc,
                    String signature, String[] exceptions) {
                MethodVisitor out = super.visitMethod(access, name, desc, signature, exceptions);
                if (out == null || (access & ACC_STATIC) == 0 || !"()V".equals(desc)
                        || !("o".equals(name) || "v".equals(name))) return out;
                final boolean update = "o".equals(name);
                return new MethodVisitor(ASM5, out) {
                    int returns, slots;
                    private void hook(String method, String type) {
                        super.visitMethodInsn(INVOKESTATIC, OWNER, method, type, false);
                    }
                    @Override public void visitFieldInsn(int opcode, String owner, String member, String type) {
                        super.visitFieldInsn(opcode, owner, member, type);
                        if (!update && opcode == GETSTATIC && owner.equals("f")
                                && member.equals("aw") && type.equals("I") && ++slots == 1) {
                            super.visitInsn(DUP);
                            hook("replaySlot", "(I)V");
                        }
                    }
                    @Override public void visitInsn(int opcode) {
                        if (opcode == RETURN) {
                            ++returns;
                            if (update) {
                                if (returns == 3) {
                                    if (PARITY) {
                                        super.visitFieldInsn(GETSTATIC, "f", "R", "I");
                                        super.visitFieldInsn(GETSTATIC, "f", "U", "I");
                                        super.visitFieldInsn(GETSTATIC, "f", "S", "I");
                                        hook("liveUpdate", "(III)V");
                                    } else hook("liveUpdate", "()V");
                                }
                            } else hook(returns == 1 ? "replayDraw" : "liveDraw", "()V");
                        }
                        super.visitInsn(opcode);
                    }
                    @Override public void visitMaxs(int stack, int locals) {
                        if (returns != 3 || (!update && slots == 0))
                            throw new IllegalStateException("E27 trace hook shape changed");
                        super.visitMaxs(stack + (update ? (PARITY ? 3 : 0) : 1), locals);
                    }
                };
            }
        };
    }

    static final class Capture {
        private final int limit;
        private final ArrayList<String> rows = new ArrayList<>();
        private final ArrayList<String> samples;
        private final long origin = System.nanoTime();
        private long epoch, start;
        private String phase;
        private int id, slot = -1;
        private boolean overflow, stopped;

        Capture(int limit) { this(limit, false); }

        Capture(int limit, boolean parity) {
            this.limit = limit;
            rows.add("ns,event,phase,state_id");
            samples = parity ? new ArrayList<>() : null;
            if (samples != null) samples.add("ns,phase,state_id,clock_ticks,clock_scale,clock_end,replay_slot");
        }

        private long now() { return System.nanoTime() - origin; }

        private void row(long ns, String event, String value) {
            if (stopped || overflow) return;
            if (rows.size() == limit) {
                overflow = true;
                rows.clear();
                if (samples != null) samples.clear();
                return;
            }
            rows.add(ns + "," + event + "," + phase + "," + value);
        }

        private void open(String next) {
            if (next.equals(phase)) return;
            close();
            phase = next;
            ++epoch;
            id = 0;
            slot = -1;
            start = now();
            row(start, "begin", "");
        }

        private Tag commit(int ticks, int scale, int end) {
            long ns = now();
            row(ns, "commit", Integer.toString(++id));
            if (samples != null && !stopped && !overflow) {
                String payload = slot < 0 ? ticks + "," + scale + "," + end + "," : ",,," + slot;
                samples.add(ns + "," + phase + "," + id + "," + payload);
            }
            return new Tag(epoch, id);
        }

        synchronized Tag live() { return live(0, 0, 0); }

        synchronized Tag live(int ticks, int scale, int end) {
            open("match");
            return commit(ticks, scale, end);
        }

        synchronized Tag replay(int index) {
            if (index < 0 || index >= 160) { close(); return null; }
            // Split rewinds, restarts and jumps. A hold keeps the same ID.
            if ("replay".equals(phase) && slot != index && (slot + 1) % 160 != index) close();
            open("replay");
            if (slot == index) return new Tag(epoch, id);
            slot = index;
            return commit(0, 0, 0);
        }

        synchronized void present(Tag tag) {
            if (phase != null)
                row(now(), "present", Integer.toString(tag != null && tag.epoch == epoch ? tag.id : 0));
        }

        synchronized void close() {
            if (phase == null) return;
            long end = now();
            while (end == start) end = now();
            row(end, "end", "");
            phase = null;
        }

        synchronized void save(Path target) throws IOException {
            close();
            stopped = true;
            if (overflow) throw new IOException("overrun; discard the capture");
            if (rows.size() <= 1) throw new IOException("no gameplay or replay windows captured");
            if (samples == null) {
                Files.write(target, rows, StandardCharsets.UTF_8, java.nio.file.StandardOpenOption.CREATE_NEW,
                        java.nio.file.StandardOpenOption.WRITE);
            } else {
                Path sidecar = target.resolveSibling(target.getFileName().toString() + ".samples.csv");
                try (java.io.BufferedWriter trace = Files.newBufferedWriter(target, StandardCharsets.UTF_8,
                        java.nio.file.StandardOpenOption.CREATE_NEW, java.nio.file.StandardOpenOption.WRITE);
                     java.io.BufferedWriter state = Files.newBufferedWriter(sidecar, StandardCharsets.UTF_8,
                        java.nio.file.StandardOpenOption.CREATE_NEW, java.nio.file.StandardOpenOption.WRITE)) {
                    for (String line : rows) { trace.write(line); trace.newLine(); }
                    for (String line : samples) { state.write(line); state.newLine(); }
                }
            }
        }
    }
}
