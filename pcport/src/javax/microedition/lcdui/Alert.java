package javax.microedition.lcdui;

public class Alert extends Screen {

    public static final int FOREVER = -2;
    public static final Command DISMISS_COMMAND = new Command("Dismiss", Command.OK, 0);

    private String title;
    private String text;
    private Image image;
    private AlertType type;
    private int timeout = FOREVER; // implementation default is typically FOREVER for modal alerts

    public Alert(String title) {
        this.title = title;
    }

    public Alert(String title, String text, Image image, AlertType type) {
        this.title = title;
        this.text = text;
        this.image = image;
        this.type = type;
    }

    public int getDefaultTimeout() { return FOREVER; }
    public int getTimeout() { return timeout; }
    public void setTimeout(int t) { if (t != FOREVER && t <= 0) throw new IllegalArgumentException(); timeout = t; }
    public AlertType getType() { return type; }
    public void setType(AlertType t) { type = t; }
    public String getTitle() { return title; }
    public String getString() { return text; }
    public void setString(String s) { text = s; }
    public Image getImage() { return image; }
    public void setImage(Image i) { image = i; }
    public Gauge getIndicator() { return null; }
    public void setIndicator(Gauge g) {}
    public void addCommand(Command c) {}
    public void removeCommand(Command c) {}
    public void setCommandListener(CommandListener l) {}
}
