package javax.microedition.lcdui;

public abstract class Item {
    Item() {}
    public String getLabel() { return null; }
    public void setLabel(String l) {}
    public void addCommand(Command c) {}
    public void removeCommand(Command c) {}
    public void setDefaultCommand(Command c) {}
    public void setItemCommandListener(ItemCommandListener l) {}
    public interface ItemCommandListener { void commandAction(Command c, Item item); }
}
