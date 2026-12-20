import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Graphics;
import javax.microedition.midlet.MIDlet;

/** Standalone timing diagnostic; does not load E27. */
public final class NativeFpsTiming extends MIDlet {
    private Probe probe;
    protected void startApp() {
        if (probe == null) probe = new Probe("yes".equals(getAppProperty("Stress-Paint")));
        Display.getDisplay(this).setCurrent(probe);
        probe.setActive(true);
    }
    protected void pauseApp() { if (probe != null) probe.setActive(false); }
    protected void destroyApp(boolean unconditional) { pauseApp(); }

    private static final class Probe extends Canvas {
        private static final int STEP_MS = 31, MAX_STEPS = 4, RETRY_MS = 250;
        private final boolean stress;
        private final Object lock = new Object();
        private boolean active, visible;
        private Thread clock, pump;
        // Only the clock mutates physics. Paint copies one coherent ID/position snapshot.
        private Airborne31 ball = newBall();
        private int id, painted, paints, missed, requested;
        private long lastRequest, windowStart;
        private int baseId, basePaints, baseMissed;
        private String summary = "Measuring...";

        Probe(boolean stress) { this.stress = stress; setFullScreenMode(true); }
        private static Airborne31 newBall() { return new Airborne31(-6400, 0, 2300, 307, 0, 220); }
        void setActive(boolean value) { synchronized (lock) { active = value; reconcile(); } }
        public void showNotify() { synchronized (lock) { visible = true; reconcile(); } }
        public void hideNotify() { synchronized (lock) { visible = false; reconcile(); } }
        // lock held; retired workers exit when they next check their identities.
        private void reconcile() {
            if (!active || !visible) { clock = pump = null; return; }
            if (clock != null) return;
            requested = painted;
            windowStart = 0;
            summary = "Measuring...";
            clock = new Thread(new Runnable() { public void run() { simulate(); } });
            pump = new Thread(new Runnable() { public void run() { requestPaints(); } });
            clock.start();
            pump.start();
        }
        private void simulate() {
            Thread self = Thread.currentThread();
            long last = System.currentTimeMillis(), due = last + STEP_MS;
            for (;;) {
                long now = System.currentTimeMillis();
                if (now < last) due = now + STEP_MS;
                last = now;
                synchronized (lock) {
                    if (clock != self) return;
                    if (now >= due) {
                        long owed = (now - due) / STEP_MS + 1;
                        int count = owed > MAX_STEPS ? MAX_STEPS : (int) owed;
                        missed += (int) (owed - count);
                        for (int i = 0; i < count; i++) {
                            if (!ball.step31()) { ball = newBall(); ball.step31(); }
                            id++;
                        }
                        due += owed * STEP_MS;
                    }
                }
                try { Thread.sleep(due - now); } catch (InterruptedException stop) { return; }
            }
        }
        private void requestPaints() {
            Thread self = Thread.currentThread();
            for (;;) {
                long now = System.currentTimeMillis();
                boolean send;
                synchronized (lock) {
                    if (pump != self) return;
                    send = id != painted && (requested <= painted || now < lastRequest
                            || now - lastRequest >= RETRY_MS);
                    if (send) { requested = id; lastRequest = now; }
                }
                // Never invoke emulator display APIs on the simulation thread.
                if (send) repaint();
                try { Thread.sleep(5); } catch (InterruptedException stop) { return; }
            }
        }
        protected void paint(Graphics g) {
            if (stress) {
                try { Thread.sleep(125); } catch (InterruptedException stop) { return; }
            }
            final int frameId, x, z;
            final String stats;
            synchronized (lock) {
                frameId = id;
                x = ball.xQ12() / Airborne31.ONE;
                z = ball.zQ12() / Airborne31.ONE;
                if (painted != frameId) { painted = frameId; paints++; }
                long now = System.currentTimeMillis();
                if (windowStart == 0 || now < windowStart) resetWindow(now);
                long elapsed = now - windowStart;
                if (elapsed >= 2000) {
                    summary = rate(id - baseId, elapsed) + " sim/s  "
                              + rate(paints - basePaints, elapsed) + " paint/s  "
                              + (missed - baseMissed) + " missed";
                    resetWindow(now);
                }
                stats = summary;
            }
            int w = getWidth(), h = getHeight();
            g.setColor(0x102817);
            g.fillRect(0, 0, w, h);
            for (int i = 0; i < 20; i++) {
                g.setColor((frameId & (1 << i)) == 0 ? 0x223344 : 0xFFD044);
                g.fillRect(2 + i * 4, 2, 3, 4);
            }
            g.setColor(0xFFFFFF);
            g.drawString(stress ? "125 ms paint stress" : "E27 independent 31 ms probe",
                         w / 2, 10, Graphics.HCENTER | Graphics.TOP);
            g.drawString(stats, w / 2, 32, Graphics.HCENTER | Graphics.TOP);
            g.drawString("Step " + frameId, w / 2, 54, Graphics.HCENTER | Graphics.TOP);
            int px = 8 + (x + 7000) * (w - 16) / 14000;
            int floor = h - 18, py = floor - z * (h - 105) / 11000;
            g.setColor(0x6E9C65);
            g.drawLine(0, floor, w, floor);
            g.setColor(0xF6F3DA);
            g.fillArc(px - 5, py - 5, 11, 11, 0, 360);
        }
        private void resetWindow(long now) {
            windowStart = now;
            baseId = id;
            basePaints = paints;
            baseMissed = missed;
        }
        private static int rate(int count, long ms) { return (int) ((1000L * count + ms / 2) / ms); }
    }
}
