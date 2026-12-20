import java.awt.image.BufferedImage;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Locale;
import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import org.recompile.mobile.Mobile;
import org.recompile.mobile.MobilePlatform;

/** FreeJ2ME presenter observer. Never writes game state or modifies the MIDlet. */
public final class E27PresentAudit {
    enum Phase { ALERT, MATCH_LOOP_63, DRAW_LOOP_64, OTHER }

    static final class Counts {
        int callbacks, segmentStarts, changed, repeated;
    }

    static final class Trace {
        final EnumMap<Phase, Counts> counts = new EnumMap<>(Phase.class);
        private int[] previous, samples;
        private int width, height;
        private Object screen;
        private Phase phase;
        private boolean closed;

        Trace() {
            for (Phase p : Phase.values()) counts.put(p, new Counts());
        }

        synchronized void present(Phase p, Object current, BufferedImage lcd) {
            if (closed) return;
            int w = lcd.getWidth(), h = lcd.getHeight();
            boolean first = previous == null || current != screen || p != phase || w != width || h != height;
            if (samples == null || w * h != samples.length) {
                previous = new int[w * h];
                samples = new int[w * h];
            }
            lcd.getRGB(0, 0, w, h, samples, 0, w);
            Counts c = counts.get(p);
            c.callbacks++;
            if (first) c.segmentStarts++;
            else if (Arrays.equals(previous, samples)) c.repeated++;
            else c.changed++;
            int[] swap = previous;
            previous = samples;
            samples = swap;
            width = w;
            height = h;
            screen = current;
            phase = p;
        }

        synchronized void closeAndPrint() {
            closed = true;
            for (Phase p : Phase.values()) {
                Counts c = counts.get(p);
                System.out.printf("%s callbacks=%d segment_starts=%d changed=%d repeated=%d%n",
                        p, c.callbacks, c.segmentStarts, c.changed, c.repeated);
            }
        }
    }

    static final class PhaseReader {
        private Class<?> canvasType;
        private Field gamePhase;

        Phase phase(Displayable screen) {
            if (screen instanceof Alert) return Phase.ALERT;
            if (screen == null || !screen.getClass().getName().equals("b")) return Phase.OTHER;
            if (screen.getClass() != canvasType) {
                canvasType = screen.getClass();
                for (Field f : canvasType.getFields()) {
                    // Obfuscation reuses this name for fields with other descriptors.
                    if (f.getName().equals("h") && f.getType() == int.class
                            && Modifier.isStatic(f.getModifiers())) {
                        gamePhase = f;
                        break;
                    }
                }
                if (gamePhase == null) throw new IllegalStateException("missing E27 b.h:I");
            }
            try {
                int value = gamePhase.getInt(null);
                if (value == 63) return Phase.MATCH_LOOP_63;
                if (value == 64) return Phase.DRAW_LOOP_64;
                return Phase.OTHER;
            } catch (IllegalAccessException e) {
                throw new IllegalStateException("cannot read E27 b.h:I", e);
            }
        }
    }

    static Displayable current() {
        Display display = Mobile.getDisplay();
        return display == null ? null : display.getCurrent();
    }

    static void selfTest() {
        Trace trace = new Trace();
        Object screen = new Object();
        BufferedImage image = new BufferedImage(2, 2, BufferedImage.TYPE_INT_ARGB);
        trace.present(Phase.OTHER, screen, image);
        trace.present(Phase.OTHER, screen, image);
        image.setRGB(1, 1, 0xff123456);
        trace.present(Phase.OTHER, screen, image);
        trace.present(Phase.MATCH_LOOP_63, screen, image);
        trace.present(Phase.MATCH_LOOP_63, new Object(), image);
        trace.present(Phase.MATCH_LOOP_63, screen, new BufferedImage(1, 4, BufferedImage.TYPE_INT_ARGB));
        trace.closeAndPrint();
        trace.present(Phase.OTHER, screen, image);
        Counts o = trace.counts.get(Phase.OTHER), m = trace.counts.get(Phase.MATCH_LOOP_63);
        if (o.callbacks != 3 || o.segmentStarts != 1 || o.changed != 1 || o.repeated != 1
                || m.callbacks != 3 || m.segmentStarts != 3 || m.changed != 0 || m.repeated != 0) {
            throw new AssertionError("present accounting");
        }
        System.out.println("present accounting self-test passed");
    }

    public static void main(String[] args) throws Exception {
        if (args.length == 1 && args[0].equals("--self-test")) {
            selfTest();
            return;
        }
        if (args.length < 2 || args.length > 3) {
            throw new IllegalArgumentException("usage: E27PresentAudit JAR SECONDS [KEYS.txt]");
        }
        Path jar = Path.of(args[0]).toAbsolutePath();
        if (!Files.isRegularFile(jar)) throw new IllegalArgumentException("missing JAR: " + jar);
        int seconds = Integer.parseInt(args[1]);
        if (seconds < 1 || seconds > 3600) throw new IllegalArgumentException("seconds: 1..3600");
        long limit = seconds * 1000L;
        long[][] keys = args.length == 3 ? Files.readAllLines(Path.of(args[2])).stream()
                .map(line -> line.split("#", 2)[0].trim()).filter(line -> !line.isEmpty())
                .map(line -> Arrays.stream(line.split("\\s+")).mapToLong(Long::parseLong).toArray())
                .toArray(long[][]::new) : new long[0][];
        long previousEnd = 0;
        for (long[] row : keys) {
            if (row.length != 3 || row[0] < previousEnd || row[0] >= limit
                    || row[1] < Integer.MIN_VALUE || row[1] > Integer.MAX_VALUE
                    || row[2] < 1 || row[2] >= limit - row[0]) {
                throw new IllegalArgumentException("keys: sorted nonoverlapping ms keycode hold_ms rows ending within window");
            }
            previousEnd = row[0] + row[2];
        }
        MobilePlatform platform = new MobilePlatform(416, 416);
        Mobile.setPlatform(platform);
        Trace trace = new Trace();
        PhaseReader phases = new PhaseReader();
        Object callbacks = new Object();
        platform.setPainter(() -> {
            synchronized (callbacks) {
                Displayable screen = current();
                trace.present(phases.phase(screen), screen, platform.getLCD());
            }
        });
        if (!platform.loadJar(jar.toUri().toString())) System.exit(2);
        platform.runJar();
        long start = System.nanoTime();
        for (long[] row : keys) {
            until(start, row[0]);
            if (current() == null || current() instanceof Alert) {
                System.out.println("skipped input: no game screen or active alert");
                continue;
            }
            platform.keyPressed((int)row[1]);
            until(start, row[0] + row[2]);
            if (current() != null) platform.keyReleased((int)row[1]);
        }
        until(start, limit);
        trace.closeAndPrint();
        Displayable end = current();
        System.out.printf(Locale.ROOT, "window_after_startApp_s=%.3f final_screen=%s%n",
                (System.nanoTime() - start) / 1e9, end == null ? "none" : end.getClass().getName());
        if (end instanceof Alert) System.out.println("alert=" + ((Alert) end).getString());
        if (trace.counts.get(Phase.MATCH_LOOP_63).changed == 0) {
            System.out.println("NO MATCH BASELINE: no consecutive changing state-63 buffers observed");
            System.exit(3);
        }
        System.out.println("State-63 changes observed. These are not proof of new simulation steps or monitor FPS.");
        System.exit(0);
    }

    private static void until(long start, long ms) throws InterruptedException {
        while (true) {
            long remain = ms * 1_000_000 - (System.nanoTime() - start);
            if (remain <= 0) return;
            Thread.sleep(Math.max(1, remain / 1_000_000));
        }
    }
}
