package javax.microedition.media.protocol;

import java.io.IOException;
import java.io.InputStream;
import javax.microedition.media.Controllable;

public abstract class DataSource implements Controllable {
    protected String locator;
    protected DataSource(String locator) { this.locator = locator; }
    public String getLocator() { return locator; }
    public abstract InputStream getInputStream() throws IOException;
    public abstract void start() throws IOException;
    public abstract void stop() throws IOException;
}
