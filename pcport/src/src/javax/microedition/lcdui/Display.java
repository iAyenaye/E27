package javax.microedition.lcdui;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.prefs.Preferences;

import javax.microedition.midlet.MIDlet;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.KeyStroke;

/**
 * PC implementation of MIDP Display. Owns the screen (backbuffer), the device
 * event thread (faithful repaint -> callSerially loop), the AWT window,
 * keyboard dispatch, and the native menu bar (settings/features).
 */
public class Display {

    public static final int SCREEN_W = 352;
    public static final int SCREEN_H = 416;

    private static Display instance;

    private Displayable current;
    private final BufferedImage backbuffer = new BufferedImage(SCREEN_W, SCREEN_H, BufferedImage.TYPE_INT_ARGB);
    /** Stable copy handed to the window; the device thread keeps painting into
     *  backbuffer without racing the EDT (prevents tearing/flicker). */
    private final BufferedImage snap = new BufferedImage(SCREEN_W, SCREEN_H, BufferedImage.TYPE_INT_ARGB);
    private final Queue<Runnable> serially = new ArrayDeque<>();

    private final Object lock = new Object();
    private boolean repaintPending;
    private boolean started;
    private boolean headless;
    private int windowScale = 2;
    private long lastPaintMillis;

    // FPS counter overlay (drawn on backbuffer, top-left corner)
    private int fpsFrames;
    private long fpsLastTime;
    private String fpsText = "FPS: --";

    // ---- user settings (persisted via java.util.prefs) ----
    private final Preferences prefs = Preferences.userNodeForPackage(Display.class);
    private boolean showFps = true;
    private int scalingMode = 0; // 0=nearest 1=bilinear 2=bicubic
    private boolean keepAspect = true;
    private boolean fullscreen = false;
    private int masterVolume = 100;
    private boolean muted = false;
    private final Map<Integer, Integer> keyMap = new HashMap<>();

    public long lastPaintMillis() { return lastPaintMillis; }

    private JFrame window;
    private java.awt.Component screen;
    private java.awt.GraphicsDevice graphicsDevice;
    private java.awt.DisplayMode savedDisplayMode;

    Display() {
        loadPrefs();
    }

    public static Display getDisplay(MIDlet midlet) {
        if (instance == null) instance = new Display();
        return instance;
    }

    static Displayable current() { return instance != null ? instance.current : null; }

    public static void configure(boolean headless, int windowScale) {
        Display d = getDisplay(null);
        d.headless = headless;
        if (windowScale > 0) d.windowScale = windowScale;
    }

    Displayable getCurrent() { return current; }

    public void setCurrent(Displayable d) {
        current = d;
        ensureStarted();
        if (window != null && screen != null) screen.repaint();
    }

    /** Grabs the current backbuffer contents (headless testing / screenshots). */
    public BufferedImage capture() {
        BufferedImage copy = new BufferedImage(SCREEN_W, SCREEN_H, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = copy.createGraphics();
        g.drawImage(backbuffer, 0, 0, null);
        g.dispose();
        return copy;
    }

    public void saveCapture(File file) throws java.io.IOException {
        javax.imageio.ImageIO.write(capture(), "png", file);
    }

    // ---- preferences ----
    private void loadPrefs() {
        showFps = prefs.getBoolean("showFps", true);
        scalingMode = prefs.getInt("scalingMode", 0);
        if (scalingMode < 0 || scalingMode > 1) scalingMode = 0; // bicubic was removed (glitchy)
        prefs.putInt("scalingMode", scalingMode);
        keepAspect = prefs.getBoolean("keepAspect", true);
        fullscreen = prefs.getBoolean("fullscreen", false);
        masterVolume = prefs.getInt("masterVolume", 100);
        muted = prefs.getBoolean("muted", false);
        String km = prefs.get("keymap", null);
        if (km != null && !km.isEmpty()) {
            for (String part : km.split(";")) {
                String[] kv = part.split("=");
                if (kv.length == 2) {
                    try { keyMap.put(Integer.parseInt(kv[0]), Integer.parseInt(kv[1])); }
                    catch (NumberFormatException ignore) {}
                }
            }
        }
        if (keyMap.isEmpty()) {
            // defaults (KEmulator mapping)
            keyMap.put(KeyEvent.VK_UP, Canvas.UP);
            keyMap.put(KeyEvent.VK_DOWN, Canvas.DOWN);
            keyMap.put(KeyEvent.VK_LEFT, Canvas.LEFT);
            keyMap.put(KeyEvent.VK_RIGHT, Canvas.RIGHT);
            keyMap.put(KeyEvent.VK_ENTER, Canvas.FIRE);
            keyMap.put(KeyEvent.VK_B, -6);
            keyMap.put(KeyEvent.VK_N, -7);
            keyMap.put(KeyEvent.VK_Q, 49);
            keyMap.put(KeyEvent.VK_W, 50);
            keyMap.put(KeyEvent.VK_E, 51);
            keyMap.put(KeyEvent.VK_A, 52);
            keyMap.put(KeyEvent.VK_I, 53);
            keyMap.put(KeyEvent.VK_D, 54);
            keyMap.put(KeyEvent.VK_X, 55);
            keyMap.put(KeyEvent.VK_S, 56);
            keyMap.put(KeyEvent.VK_C, 57);
            keyMap.put(KeyEvent.VK_J, 48);
            keyMap.put(KeyEvent.VK_K, 42);
            keyMap.put(KeyEvent.VK_O, 35);
        }
    }

    private void savePrefs() {
        prefs.putBoolean("showFps", showFps);
        prefs.putInt("scalingMode", scalingMode);
        prefs.putBoolean("keepAspect", keepAspect);
        prefs.putBoolean("fullscreen", fullscreen);
        prefs.putInt("masterVolume", masterVolume);
        prefs.putBoolean("muted", muted);
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<Integer,Integer> e : keyMap.entrySet()) {
            if (sb.length() > 0) sb.append(';');
            sb.append(e.getKey()).append('=').append(e.getValue());
        }
        prefs.put("keymap", sb.toString());
        try { prefs.flush(); } catch (Exception ignore) {}
    }

    // ---- window ----
    private void buildWindow() {
        window = new JFrame("eFootball 2027 (PC port)");
        try {
            java.awt.Image icon = java.awt.Toolkit.getDefaultToolkit()
                .createImage(Display.class.getResource("/icon.png"));
            if (icon != null) window.setIconImage(icon);
        } catch (Throwable ignore) {}

        graphicsDevice = java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();

        screen = new java.awt.Component() {
            @Override
            public void paint(java.awt.Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                Object hint;
                switch (scalingMode) {
                    case 1: hint = java.awt.RenderingHints.VALUE_INTERPOLATION_BILINEAR; break;
                    default: hint = java.awt.RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR; break;
                }
                g2.setRenderingHint(java.awt.RenderingHints.KEY_INTERPOLATION, hint);
                int cw = getWidth(), ch = getHeight();
                if (cw <= 0 || ch <= 0) return;
                double sx = cw / (double) SCREEN_W;
                double sy = ch / (double) SCREEN_H;
                double s = keepAspect ? Math.min(sx, sy) : Math.max(sx, sy);
                int dw = (int) Math.round(SCREEN_W * s);
                int dh = (int) Math.round(SCREEN_H * s);
                int ox = (cw - dw) / 2, oy = (ch - dh) / 2;
                g2.setColor(java.awt.Color.BLACK);
                g2.fillRect(0, 0, cw, ch);
                g2.drawImage(snap, ox, oy, dw, dh, null);
            }
        };
        screen.setFocusable(true);
        screen.addKeyListener(new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e)   { dispatchKey(e, true); }
            @Override public void keyReleased(KeyEvent e)  { dispatchKey(e, false); }
        });

        window.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        window.addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) { savePrefs(); System.exit(0); }
            @Override public void windowIconified(WindowEvent e) { if (current instanceof Canvas) ((Canvas) current).hideNotify(); }
            @Override public void windowDeiconified(WindowEvent e) { if (current instanceof Canvas) ((Canvas) current).showNotify(); }
            @Override public void windowOpened(WindowEvent e) {
                // the menu bar + window decorations eat client space: grow the
                // frame once so the game area is exactly the requested size
                java.awt.Container cp = window.getContentPane();
                int dw = window.getWidth() - cp.getWidth();
                int dh = window.getHeight() - cp.getHeight();
                if (dw > 0 || dh > 0) window.setSize(window.getWidth() + dw, window.getHeight() + dh);
            }
        });

        // ---- menu bar (emulator-style settings/features) ----
        window.setJMenuBar(buildMenuBar());

        window.setLayout(new java.awt.BorderLayout());
        window.add(screen, java.awt.BorderLayout.CENTER);

        // Default size: largest 352x416 fit inside the usable screen area.
        Dimension max;
        try {
            max = java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment()
                    .getMaximumWindowBounds().getSize();
        } catch (Throwable t) {
            max = java.awt.Toolkit.getDefaultToolkit().getScreenSize();
        }
        double fit = Math.min((max.width - 24) / (double) SCREEN_W,
                              (max.height - 48) / (double) SCREEN_H);
        if (windowScale > 0 && windowScale != 2) fit = windowScale; // explicit --scale override
        int w = (int) Math.round(SCREEN_W * fit);
        int h = (int) Math.round(SCREEN_H * fit);
        window.setSize(Math.max(200, w), Math.max(240, h));
        window.setMinimumSize(new Dimension(240, 280));
        window.setResizable(true);
        window.setLocationRelativeTo(null);
        window.setVisible(true);
        screen.requestFocusInWindow();

        if (fullscreen) applyFullscreen(true);
    }

    private JMenuBar buildMenuBar() {
        JMenuBar bar = new JMenuBar();

        // ---- File ----
        JMenu file = new JMenu("File");
        JMenuItem shot = new JMenuItem("Screenshot...");
        shot.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F12, 0));
        shot.addActionListener(e -> doScreenshot());
        file.add(shot);
        file.addSeparator();
        JMenuItem exit = new JMenuItem("Exit");
        exit.addActionListener(e -> { savePrefs(); System.exit(0); });
        file.add(exit);
        bar.add(file);

        // ---- View ----
        JMenu view = new JMenu("View");
        JMenu size = new JMenu("Window Size");
        int[] scales = {1, 2, 3, 4};
        for (int sc : scales) {
            JMenuItem mi = new JMenuItem(sc + "x (" + (SCREEN_W*sc) + "x" + (SCREEN_H*sc) + ")");
            final int s = sc;
            mi.addActionListener(e -> setWindowSize(SCREEN_W*s, SCREEN_H*s));
            size.add(mi);
        }
        size.addSeparator();
        int[][] presets = { {1280,720}, {1920,1080}, {2560,1440}, {3840,2160} };
        String[] pnames = { "720p", "1080p", "1440p", "4K" };
        for (int i = 0; i < presets.length; i++) {
            JMenuItem mi = new JMenuItem(pnames[i] + " (" + presets[i][0] + "x" + presets[i][1] + ")");
            final int pw = presets[i][0], ph = presets[i][1];
            mi.addActionListener(e -> setWindowSize(pw, ph));
            size.add(mi);
        }
        view.add(size);

        JMenuItem fs = new JMenuItem("Fullscreen (F11)");
        fs.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F11, 0));
        fs.addActionListener(e -> toggleFullscreen());
        view.add(fs);

        JMenu scale = new JMenu("Scaling Filter");
        javax.swing.ButtonGroup group = new javax.swing.ButtonGroup();
        String[] snames = { "Nearest Neighbor (sharp)", "Bilinear (smooth)" };
        for (int i = 0; i < snames.length; i++) {
            final int idx = i;
            javax.swing.JRadioButtonMenuItem rb = new javax.swing.JRadioButtonMenuItem(snames[i], scalingMode == i);
            group.add(rb);
            rb.addActionListener(e -> { scalingMode = idx; savePrefs(); if (screen != null) screen.repaint(); });
            scale.add(rb);
        }
        view.add(scale);

        javax.swing.JCheckBoxMenuItem aspect = new javax.swing.JCheckBoxMenuItem("Keep Aspect Ratio", keepAspect);
        aspect.addActionListener(e -> { keepAspect = aspect.isSelected(); savePrefs(); if (screen != null) screen.repaint(); });
        view.add(aspect);

        javax.swing.JCheckBoxMenuItem fps = new javax.swing.JCheckBoxMenuItem("Show FPS Counter", showFps);
        fps.addActionListener(e -> { showFps = fps.isSelected(); savePrefs(); });
        view.add(fps);

        bar.add(view);

        // ---- Audio ----
        JMenu audio = new JMenu("Audio");
        javax.swing.JCheckBoxMenuItem muteItem = new javax.swing.JCheckBoxMenuItem("Mute", muted);
        muteItem.addActionListener(e -> { muted = muteItem.isSelected(); savePrefs(); });
        audio.add(muteItem);
        JMenuItem vol = new JMenuItem("Master Volume...");
        vol.addActionListener(e -> {
            javax.swing.JSlider sl = new javax.swing.JSlider(0, 100, masterVolume);
            sl.setMajorTickSpacing(25); sl.setMinorTickSpacing(5); sl.setPaintTicks(true); sl.setPaintLabels(true);
            int r = JOptionPane.showConfirmDialog(window, sl, "Master Volume", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (r == JOptionPane.OK_OPTION) { masterVolume = sl.getValue(); savePrefs(); }
        });
        audio.add(vol);
        audio.addSeparator();
        audio.add(new javax.swing.JLabel("  (in-game Sound ON/OFF is separate)"));
        bar.add(audio);

        // ---- Controls ----
        JMenu ctrl = new JMenu("Controls");
        JMenuItem remap = new JMenuItem("Key Mapping...");
        remap.addActionListener(e -> openKeyMapDialog());
        ctrl.add(remap);
        JMenuItem resetKeys = new JMenuItem("Reset Keys to Default");
        resetKeys.addActionListener(e -> { keyMap.clear(); loadPrefs(); keyMap.clear(); loadPrefs(); savePrefs(); JOptionPane.showMessageDialog(window, "Key mapping reset."); });
        ctrl.add(resetKeys);
        bar.add(ctrl);

        // ---- Help ----
        JMenu help = new JMenu("Help");
        JMenuItem controls = new JMenuItem("Controls Reference");
        controls.addActionListener(e -> JOptionPane.showMessageDialog(window,
            "Arrow keys = D-pad\nEnter = Fire (center)\nB / N = left / right soft key\nQ W E = 1 2 3\nA I D = 4 5 6 (I = 5)\nX S C = 7 8 9\nJ = 0\nK = *\nO = #\n\nF11 = fullscreen\nF12 = screenshot",
            "Controls", JOptionPane.INFORMATION_MESSAGE));
        help.add(controls);
        JMenuItem about = new JMenuItem("About");
        about.addActionListener(e -> JOptionPane.showMessageDialog(window,
            "eFootball 2027 — PC port\nNative Java SE port (no emulator).\nOriginal 352x416 J2ME canvas, upscaled.\nEngine cadence ~16 ticks/s (unchanged).",
            "About", JOptionPane.INFORMATION_MESSAGE));
        help.add(about);
        bar.add(help);

        return bar;
    }

    private void setWindowSize(int w, int h) {
        if (fullscreen) applyFullscreen(false);
        if (window != null) {
            window.setSize(Math.max(200, w), Math.max(240, h));
            window.setLocationRelativeTo(null);
        }
    }

    private void toggleFullscreen() {
        applyFullscreen(!fullscreen);
    }

    private void applyFullscreen(boolean on) {
        fullscreen = on;
        savePrefs();
        if (window == null) return;
        if (on) {
            savedDisplayMode = graphicsDevice.getDisplayMode();
            window.dispose();
            window.setUndecorated(true);
            graphicsDevice.setFullScreenWindow(window);
            window.setVisible(true);
        } else {
            graphicsDevice.setFullScreenWindow(null);
            window.dispose();
            window.setUndecorated(false);
            window.setVisible(true);
            window.setSize(Math.max(200, SCREEN_W * 2), Math.max(240, SCREEN_H * 2));
            window.setLocationRelativeTo(null);
        }
        if (screen != null) screen.requestFocusInWindow();
    }

    private void doScreenshot() {
        try {
            File f = new File("screenshot-" + System.currentTimeMillis() + ".png");
            saveCapture(f);
            JOptionPane.showMessageDialog(window, "Saved " + f.getName());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(window, "Screenshot failed: " + ex);
        }
    }

    private void openKeyMapDialog() {
        // Build a simple dialog: list of actions with current key, press-to-set.
        String[] actions = { "Up", "Down", "Left", "Right", "Fire", "Soft1", "Soft2",
                "Key1", "Key2", "Key3", "Key4", "Key5", "Key6", "Key7", "Key8", "Key9",
                "Key0", "Star", "Pound" };
        int[] codes = { Canvas.UP, Canvas.DOWN, Canvas.LEFT, Canvas.RIGHT, Canvas.FIRE, -6, -7,
                49, 50, 51, 52, 53, 54, 55, 56, 57, 48, 42, 35 };
        javax.swing.DefaultListModel<String> model = new javax.swing.DefaultListModel<>();
        for (int i = 0; i < actions.length; i++) {
            int curVk = findVkForPhone(codes[i]);
            model.addElement(actions[i] + "  ->  " + (curVk == 0 ? "(unmapped)" : KeyEvent.getKeyText(curVk)));
        }
        javax.swing.JList<String> list = new javax.swing.JList<>(model);
        javax.swing.JScrollPane sp = new javax.swing.JScrollPane(list);
        sp.setPreferredSize(new java.awt.Dimension(320, 260));
        int r = JOptionPane.showConfirmDialog(window, sp, "Key Mapping (select an action, then press a key)",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (r != JOptionPane.OK_OPTION) return;
        int sel = list.getSelectedIndex();
        if (sel < 0) return;
        // capture next key
        javax.swing.JDialog dlg = new javax.swing.JDialog(window, "Press a key for " + actions[sel], true);
        javax.swing.JLabel lbl = new javax.swing.JLabel("Press any key...", javax.swing.SwingConstants.CENTER);
        lbl.setFont(new Font("Monospaced", Font.BOLD, 16));
        dlg.add(lbl);
        dlg.setSize(300, 120);
        dlg.setLocationRelativeTo(window);
        final int[] captured = { 0 };
        dlg.addKeyListener(new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e) {
                captured[0] = e.getKeyCode();
                dlg.dispose();
            }
        });
        dlg.setVisible(true);
        if (captured[0] != 0) {
            // remove any existing mapping to this vk for cleanliness? keep simple: overwrite target
            keyMap.put(captured[0], codes[sel]);
            savePrefs();
            JOptionPane.showMessageDialog(window, actions[sel] + " mapped to " + KeyEvent.getKeyText(captured[0]));
        }
    }

    private int findVkForPhone(int phoneCode) {
        for (Map.Entry<Integer,Integer> e : keyMap.entrySet()) {
            if (e.getValue() == phoneCode) return e.getKey();
        }
        return 0;
    }

    /** Call once per frame from the device loop to update the FPS counter. */
    void tickFps() {
        long now = System.currentTimeMillis();
        fpsFrames++;
        if (fpsLastTime == 0) fpsLastTime = now;
        if (now - fpsLastTime >= 1000) {
            fpsText = "FPS: " + fpsFrames;
            fpsFrames = 0;
            fpsLastTime = now;
        }
    }

    /** Draws the FPS overlay on the backbuffer before present(). */
    void drawFpsOverlay(Graphics2D g2) {
        if (!showFps) return;
        g2.setFont(new Font("Monospaced", Font.BOLD, 14));
        g2.setColor(java.awt.Color.YELLOW);
        g2.drawString(fpsText, 4, 16);
        g2.setColor(java.awt.Color.BLACK);
        g2.drawString(fpsText, 5, 15);
    }

    void requestRepaint() {
        synchronized (lock) {
            repaintPending = true;
            lock.notifyAll();
        }
    }

    public static void callSerially(Runnable r) {
        if (instance != null) instance.seriallyAdd(r);
    }

    void serviceRepaints() {
        synchronized (lock) {
            if (!repaintPending) return;
            repaintPending = false;
            paintLocked();
            drainSeriallyLocked();
        }
    }

    private void ensureStarted() {
        synchronized (this) {
            if (started) return;
            started = true;
            if (!headless) buildWindow();
            new Thread(() -> deviceLoop(), "midp-device").start();
        }
    }

    private void deviceLoop() {
        for (;;) {
            Runnable r;
            synchronized (lock) {
                while (!repaintPending && serially.isEmpty()) {
                    try { lock.wait(); } catch (InterruptedException e) { return; }
                }
                boolean doPaint = repaintPending;
                repaintPending = false;
                if (doPaint) {
                    paintLocked();
                    drainSeriallyLocked();
                    continue;
                }
                r = serially.poll();
            }
            if (r != null) r.run();
        }
    }

    private void paintLocked() {
        try {
            Graphics2D awt = backbuffer.createGraphics();
            Graphics g = new Graphics(awt);
            awt.setClip(0, 0, SCREEN_W, SCREEN_H);
            ((Canvas) current).paint(g);
            drawFpsOverlay(awt);
            awt.dispose();
            lastPaintMillis = System.currentTimeMillis();
            // stable copy for the window (no tearing with the EDT), pre-composed
            // over opaque black so smooth scaling cannot halo transparent edges
            java.awt.Graphics2D sg = snap.createGraphics();
            sg.setColor(java.awt.Color.BLACK);
            sg.fillRect(0, 0, SCREEN_W, SCREEN_H);
            sg.drawImage(backbuffer, 0, 0, null);
            sg.dispose();
        } catch (Throwable t) {
            logThrowable("paint()", t);
        }
        present();
        tickFps();
    }

    private void present() {
        if (headless) return;
        if (window != null && screen != null) screen.repaint();
    }

    private static void logThrowable(String where, Throwable t) {
        System.err.println("[device] exception escaped " + where + ":");
        t.printStackTrace();
        try {
            java.io.PrintWriter w = new java.io.PrintWriter(
                new java.io.FileWriter("game-error.log", true));
            w.println("---- " + new java.util.Date() + " — escaped " + where + " ----");
            t.printStackTrace(w);
            w.close();
        } catch (Throwable ignore) {}
    }

    private void drainSeriallyLocked() {
        while (!serially.isEmpty()) {
            Runnable r = serially.poll();
            try {
                r.run();
            } catch (Throwable t) {
                logThrowable("callSerially", t);
            }
        }
    }

    private void seriallyAdd(Runnable r) {
        synchronized (lock) {
            serially.add(r);
            lock.notifyAll();
        }
    }

    private int phoneKeyFor(int vk) {
        Integer m = keyMap.get(vk);
        if (m != null) return m;
        return 0;
    }

    private void dispatchKey(KeyEvent e, boolean pressed) {
        int phone = phoneKeyFor(e.getKeyCode());
        if (phone != 0 && current instanceof Canvas) {
            if (pressed) ((Canvas) current).keyPressed(phone);
            else ((Canvas) current).keyReleased(phone);
        }
    }
}