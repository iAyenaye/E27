package javax.microedition.midlet;

import java.util.Properties;

import javax.microedition.io.ConnectionNotFoundException;

/** PC port MIDlet base class. App properties come from the port's built-in
 *  values (identical to the original JAD) so the game's license check passes. */
public abstract class MIDlet {

    private static final Properties APP_PROPS = new Properties();

    static {
        APP_PROPS.setProperty("MIDlet-Name", "eFootball 2027");
        APP_PROPS.setProperty("MIDlet-Version", "1.0.0");
        APP_PROPS.setProperty("MIDlet-Vendor", "Konami /Mod By Fenosoa");
        APP_PROPS.setProperty("MIDlet-1", "eFootball 2027,/icon.png,a");
        APP_PROPS.setProperty("MIDlet-Icon", "/icon.png");
        APP_PROPS.setProperty("MicroEdition-Profile", "MIDP-2.0");
        APP_PROPS.setProperty("MicroEdition-Configuration", "CLDC-1.0");
    }

    protected MIDlet() {}

    public static void setAppProperty(String key, String value) {
        if (key != null && value != null) APP_PROPS.setProperty(key, value);
    }

    protected abstract void startApp() throws MIDletStateChangeException;
    protected abstract void pauseApp();
    protected abstract void destroyApp(boolean unconditional) throws MIDletStateChangeException;

    public final void notifyDestroyed() {
        System.exit(0);
    }

    public final void notifyPaused() {}

    public final String getAppProperty(String key) {
        return APP_PROPS.getProperty(key);
    }

    public final void resumeRequest() {}

    public final boolean platformRequest(String url) throws ConnectionNotFoundException {
        System.out.println("[midlet] platformRequest: " + url);
        return true;
    }

    public final int checkPermission(String permission) {
        return 1; // ALLOWED
    }
}
