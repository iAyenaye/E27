package javax.microedition.lcdui;

public abstract class Displayable {

    Displayable() {}

    Displayable(String title) {}

    public String getTitle() { return null; }
    public void setTitle(String t) {}

    public Ticker getTicker() { return null; }
    public void setTicker(Ticker t) {}

    public boolean isShown() { return Display.current() == this; }

    public void addCommand(Command c) {}
    public void removeCommand(Command c) {}
    public void setCommandListener(CommandListener l) {}

    public int getWidth() { return Display.SCREEN_W; }
    public int getHeight() { return Display.SCREEN_H; }

    protected void sizeChanged(int w, int h) {}
}
