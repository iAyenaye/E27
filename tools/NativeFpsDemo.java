import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Graphics;
import javax.microedition.midlet.MIDlet;

/** Standalone 31 ms simulation/render probe. Does not load the E27 game. */
public final class NativeFpsDemo extends MIDlet {
    private Probe canvas;
    protected void startApp() {
        if (canvas == null) canvas = new Probe(Display.getDisplay(this));
        Display.getDisplay(this).setCurrent(canvas);
        canvas.startClock();
    }
    protected void pauseApp() { if (canvas != null) canvas.stopClock(); }
    protected void destroyApp(boolean unconditional) { pauseApp(); }

    private static final class Probe extends Canvas implements Runnable {
        private static final int STEP_MS = 31;
        private static final int Q = Airborne31.ONE;
        private final Display display;
        private Thread clock;
        private boolean showing;
        private boolean queued;
        // Simulation state, rendering, and counters are owned by the UI thread.
        private Airborne31 ball = newBall();
        private int stepId, drawnId, windowSteps, windowPaints;
        private long windowStart, lastStep;
        private String summary = "Measuring...";
        private final Runnable advance = new Runnable() {
            public void run() {
                synchronized (Probe.this) {
                    queued = false;
                    if (clock == null || !showing) return;
                }
                long now = System.currentTimeMillis();
                if (now >= lastStep && now - lastStep < STEP_MS) return;
                lastStep = now;
                if (!ball.step31()) {
                    ball = newBall();
                    ball.step31();
                }
                stepId++;
                windowSteps++;
                repaint();
            }
        };

        Probe(Display display) {
            this.display = display;
            setFullScreenMode(true);
        }
        private static Airborne31 newBall() {
            return new Airborne31(-6400, 0, 2300, 307, 0, 220);
        }
        synchronized void startClock() {
            if (clock != null) return;
            clock = new Thread(this);
            clock.start();
        }
        synchronized void stopClock() {
            clock = null;
        }
        public void showNotify() {
            showing = true;
            lastStep = windowStart = 0;
            windowSteps = windowPaints = 0;
            summary = "Measuring...";
        }
        public void hideNotify() { showing = false; }
        public void run() {
            while (true) {
                try { Thread.sleep(3); } catch (InterruptedException stopped) { return; }
                synchronized (this) {
                    if (clock != Thread.currentThread()) return;
                    if (queued) continue;
                    queued = true;
                }
                // One outstanding step at most. No catch-up bursts or duplicate draws.
                display.callSerially(advance);
            }
        }
        protected void paint(Graphics g) {
            int w = getWidth(), h = getHeight();
            long now = System.currentTimeMillis();
            if (windowStart == 0 || now < windowStart) windowStart = now;
            if (drawnId != stepId) {
                drawnId = stepId;
                windowPaints++;
            }
            long elapsed = now - windowStart;
            if (elapsed >= 2000) {
                summary = rate(windowSteps, elapsed) + " sim/s  " + rate(windowPaints, elapsed) + " draw/s";
                windowStart = now;
                windowSteps = windowPaints = 0;
            }
            g.setColor(0x102817);
            g.fillRect(0, 0, w, h);
            // Bright ID strip: count simulation IDs actually flushed, not repaint requests.
            for (int i = 0; i < 20; i++) {
                g.setColor((stepId & (1 << i)) == 0 ? 0x223344 : 0xFFD044);
                g.fillRect(2 + i * 4, 2, 3, 4);
            }
            g.setColor(0xFFFFFF);
            g.drawString("Native 31 ms probe", w / 2, 10, Graphics.HCENTER | Graphics.TOP);
            g.drawString(summary, w / 2, 32, Graphics.HCENTER | Graphics.TOP);
            g.drawString("Step " + stepId, w / 2, 54, Graphics.HCENTER | Graphics.TOP);
            int px = 8 + ((ball.xQ12() / Q) + 7000) * (w - 16) / 14000;
            int floor = h - 18;
            int py = floor - (ball.zQ12() / Q) * (h - 105) / 11000;
            g.setColor(0x6E9C65);
            g.drawLine(0, floor, w, floor);
            g.setColor(0xF6F3DA);
            g.fillArc(px - 5, py - 5, 11, 11, 0, 360);
        }
        private static int rate(int events, long ms) { return (int) ((1000L * events + ms / 2) / ms); }
    }
}
