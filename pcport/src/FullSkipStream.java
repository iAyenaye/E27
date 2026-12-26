import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/**
 * PC port helper: InputStream with phone-accurate skip semantics.
 *
 * J2ME devices guaranteed that InputStream.skip(n) blocks until exactly n
 * bytes are skipped (or EOF). The game's resource loader (b.a) relies on this.
 * The JDK's BufferedInputStream.skip can return fewer bytes without blocking,
 * which desynchronizes the game's file pointer tracking. This wrapper restores
 * the phone behavior. Pixel data and game logic are untouched.
 */
public class FullSkipStream extends FilterInputStream {

    public FullSkipStream(InputStream in) { super(in); }

    @Override
    public long skip(long n) throws IOException {
        if (n <= 0) return 0;
        long remaining = n;
        while (remaining > 0) {
            long s = in.skip(remaining);
            if (s > 0) {
                remaining -= s;
            } else if (in.read() < 0) {
                break; // EOF
            } else {
                remaining--;
            }
        }
        return n - remaining;
    }
}
