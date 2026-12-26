import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.microedition.lcdui.Display;

/**
 * eFootball 2027 PC port launcher.
 *
 *   Main                     normal windowed run
 *   Main --scale 3           bigger window (integer scaling, nearest neighbor)
 *   Main --headless --seconds 8 [--press KEY@sec ...]
 *                            headless smoke test: boots the real game loop,
 *                            drives scripted keys, dumps PNG captures.
 */
public class Main {

    private static final class Press {
        final String key;
        final double at;
        boolean pressed, released;
        Press(String key, double at) { this.key = key; this.at = at; }
    }

    public static void main(String[] args) throws Exception {
        boolean headless = false;
        int scale = 2;
        double seconds = 8.0;
        List<Press> script = new ArrayList<>();

        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "--headless": headless = true; break;
                case "--scale":
                    if (i + 1 < args.length) scale = Integer.parseInt(args[++i]);
                    break;
                case "--seconds":
                    if (i + 1 < args.length) seconds = Double.parseDouble(args[++i]);
                    break;
                case "--press":
                    if (i + 1 < args.length) {
                        String spec = args[++i];
                        int at = spec.lastIndexOf('@');
                        if (at <= 0) throw new IllegalArgumentException("--press KEY@seconds");
                        script.add(new Press(spec.substring(0, at), Double.parseDouble(spec.substring(at + 1))));
                    }
                    break;
                default: // ignore unknown
            }
        }

        if (headless) System.setProperty("java.awt.headless", "true");
        Display.configure(headless, scale);

        // Boot the real MIDlet, exactly like a phone would.
        a midlet = new a();
        midlet.startApp();

        // Dev/test aid only: pretend the player enabled the in-game sound option.
        if ("on".equals(System.getProperty("e27.sound"))) b.b_c_2[6] = 1;

        startWatchdog(headless);

        if (headless) runHeadlessSmoke(seconds, script);
        // Windowed: the device thread keeps the process alive.
    }

    /**
     * Watchdog: if the game stops painting for 6+ seconds (after the first
     * paint), dump every thread's stack to freeze-log.txt so the exact hang
     * point is recorded. In headless mode, exits after the dump.
     */
    private static void startWatchdog(boolean exitOnFreeze) {
        Display display = Display.getDisplay(null);
        Thread t = new Thread(() -> {
            // wait for first paint
            while (display.lastPaintMillis() == 0) {
                try { Thread.sleep(200); } catch (InterruptedException e) { return; }
            }
            while (true) {
                try { Thread.sleep(500); } catch (InterruptedException e) { return; }
                long last = display.lastPaintMillis();
                if (last != 0 && System.currentTimeMillis() - last > 6000) {
                    dumpStacks("no paint for >6s (game frozen)");
                    if (exitOnFreeze) {
                        System.err.println("[watchdog] freeze detected — exiting headless run");
                        System.exit(2);
                    } else {
                        // windowed: dump once per stall, then back off until painting resumes
                        while (display.lastPaintMillis() == last) {
                            try { Thread.sleep(2000); } catch (InterruptedException e) { return; }
                        }
                    }
                }
            }
        }, "freeze-watchdog");
        t.setDaemon(true);
        t.start();
    }

    private static void dumpStacks(String reason) {
        try {
            java.io.PrintWriter w = new java.io.PrintWriter(new java.io.FileWriter("freeze-log.txt"));
            w.println("FREEZE DETECTED: " + reason + "  @ " + new java.util.Date());
            w.println("last paint at millis: " + Display.getDisplay(null).lastPaintMillis()
                + ", now: " + System.currentTimeMillis());
            w.println();
            for (java.lang.management.ThreadInfo ti : java.lang.management.ManagementFactory
                    .getThreadMXBean().dumpAllThreads(true, true)) {
                w.println(ti.toString());
                w.println();
            }
            w.close();
            System.err.println("[watchdog] wrote freeze-log.txt");
        } catch (Throwable ignore) {}
    }

    private static void runHeadlessSmoke(double seconds, List<Press> script) throws Exception {
        Display display = Display.getDisplay(null);
        long start = System.nanoTime();
        File outDir = new File("captures");
        outDir.mkdirs();

        int frameNo = 0;
        long lastDump = 0;

        while ((System.nanoTime() - start) / 1e9 < seconds) {
            double t = (System.nanoTime() - start) / 1e9;

            for (Press p : script) {
                if (!p.pressed && t >= p.at) { pressKey(p.key, true); p.pressed = true; }
                else if (p.pressed && !p.released && t >= p.at + 0.15) { pressKey(p.key, false); p.released = true; }
            }

            long now = System.currentTimeMillis();
            if (now - lastDump >= 1000) {
                lastDump = now;
                display.saveCapture(new File(outDir, String.format("frame_%03d.png", frameNo++)));
            }
            Thread.sleep(10);
        }
        display.saveCapture(new File(outDir, "final.png"));
        System.out.println("[headless] done after " + seconds + "s. captures in " + outDir.getAbsolutePath());
        System.exit(0);
    }

    private static void pressKey(String name, boolean down) {
        b canvas = a.a_c_1;
        if (canvas == null) return;
        int phone = phoneKey(name);
        if (phone == 0) {
            System.err.println("[headless] unknown key: " + name);
            return;
        }
        if (down) canvas.keyPressed(phone);
        else canvas.keyReleased(phone);
    }

    private static int phoneKey(String name) {
        switch (name.toUpperCase()) {
            case "UP": return -1;
            case "DOWN": return -2;
            case "LEFT": return -3;
            case "RIGHT": return -4;
            case "ENTER": case "FIRE": return -5;
            case "SOFT1": case "B": return -6;
            case "SOFT2": case "N": return -7;
            case "1": case "Q": return 49;
            case "2": case "W": return 50;
            case "3": case "E": return 51;
            case "4": case "A": return 52;
            case "5": case "I": return 53;
            case "6": case "D": return 54;
            case "7": case "X": return 55;
            case "8": case "S": return 56;
            case "9": case "C": return 57;
            case "0": case "J": return 48;
            case "STAR": case "K": return 42;
            case "POUND": case "O": return 35;
            default: return 0;
        }
    }
}
