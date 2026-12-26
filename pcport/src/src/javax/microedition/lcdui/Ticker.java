package javax.microedition.lcdui;

public class Ticker {
    private String text;
    public Ticker(String text) { this.text = text; }
    public String getString() { return text; }
    public void setString(String s) { text = s; }
}
