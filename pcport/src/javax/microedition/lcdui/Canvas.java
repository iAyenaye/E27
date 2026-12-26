package javax.microedition.lcdui;

public abstract class Canvas extends Displayable {

    public static final int UP = -1;
    public static final int DOWN = -2;
    public static final int LEFT = -3;
    public static final int RIGHT = -4;
    public static final int FIRE = -5;
    public static final int GAME_A = -9;
    public static final int GAME_B = -10;
    public static final int GAME_C = -11;
    public static final int GAME_D = -12;
    public static final int KEY_NUM0 = 48;
    public static final int KEY_NUM1 = 49;
    public static final int KEY_NUM2 = 50;
    public static final int KEY_NUM3 = 51;
    public static final int KEY_NUM4 = 52;
    public static final int KEY_NUM5 = 53;
    public static final int KEY_NUM6 = 54;
    public static final int KEY_NUM7 = 55;
    public static final int KEY_NUM8 = 56;
    public static final int KEY_NUM9 = 57;
    public static final int KEY_STAR = 42;
    public static final int KEY_POUND = 35;

    protected Canvas() {}

    public boolean isDoubleBuffered() { return true; }
    public boolean hasPointerEvents() { return false; }
    public boolean hasPointerMotionEvents() { return false; }
    public boolean hasRepeatEvents() { return false; }

    public int getKeyCode(int gameAction) { return gameAction; }
    public String getKeyName(int keyCode) { return String.valueOf(keyCode); }
    public int getGameAction(int keyCode) { return keyCode; }

    public void setFullScreenMode(boolean on) {}

    // Public in this implementation so the device loop (other package) can dispatch.
    public void keyPressed(int keyCode) {}
    public void keyReleased(int keyCode) {}
    public void keyRepeated(int keyCode) {}
    public void pointerPressed(int x, int y) {}
    public void pointerReleased(int x, int y) {}
    public void pointerDragged(int x, int y) {}
    public void showNotify() {}
    public void hideNotify() {}

    public void repaint() { Display.getDisplay(null).requestRepaint(); }
    public void repaint(int x, int y, int w, int h) { repaint(); }
    public void serviceRepaints() { Display.getDisplay(null).serviceRepaints(); }

    public abstract void paint(Graphics g);
}
