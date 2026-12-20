import java.nio.file.Path;
import java.util.concurrent.atomic.AtomicLong;
import javax.imageio.ImageIO;
import javax.microedition.lcdui.Displayable;
import org.recompile.mobile.Mobile;
import org.recompile.mobile.MobilePlatform;

public final class E27Baseline {
  public static void main(String[] args) throws Exception {
    int seconds = args.length > 1 ? Integer.parseInt(args[1]) : 8;
    MobilePlatform platform = new MobilePlatform(416, 416);
    Mobile.setPlatform(platform);
    AtomicLong presents = new AtomicLong();
    platform.setPainter(presents::incrementAndGet);
    if (!platform.loadJar(Path.of(args[0]).toAbsolutePath().toUri().toString())) System.exit(2);
    long start = System.nanoTime();
    platform.runJar();
    for (int i = 0; i < seconds; i++) {
      Thread.sleep(1000);
      Displayable current = Mobile.getDisplay() == null ? null : Mobile.getDisplay().getCurrent();
      System.out.printf("elapsed=%.2fs screen=%s presents=%d%n", (System.nanoTime()-start)/1e9, current == null ? "none" : current.getClass().getName(), presents.get());
    }
    if (args.length > 2) ImageIO.write(platform.getLCD(), "png", Path.of(args[2]).toFile());
    System.exit(0);
  }
}
