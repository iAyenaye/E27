import java.awt.image.BufferedImage;
import java.io.File;
import org.recompile.mobile.Mobile;
import org.recompile.mobile.MobilePlatform;

/** Reads IDs at the FreeJ2ME presenter, not queued repaint requests. */
public final class VerifyNativeFpsTiming {
    private static final class Counts {
        int last, distinct, repeats, backwards;
        synchronized void record(int id) {
            if (id <= 0) return;
            if (id == last) { repeats++; return; }
            if (id < last) backwards++;
            last = id;
            distinct++;
        }
        synchronized int[] snapshot() { return new int[] {last, distinct, repeats, backwards}; }
    }
    public static void main(String[] args) throws Exception {
        if (args.length != 2 || !("normal".equals(args[1]) || "stress".equals(args[1]))) {
            System.err.println("usage: VerifyNativeFpsTiming <jar> normal|stress");
            System.exit(2);
        }
        final boolean stress = "stress".equals(args[1]);
        final Counts counts = new Counts();
        final MobilePlatform p = new MobilePlatform(240, 320);
        Mobile.setPlatform(p);
        p.setPainter(new Runnable() { public void run() {
            BufferedImage lcd = p.getLCD();
            int id = 0;
            for (int bit = 0; bit < 20; bit++) {
                int rgb = lcd.getRGB(3 + bit * 4, 3) & 0xFFFFFF;
                if (rgb == 0xFFD044) id |= 1 << bit;
                else if (rgb != 0x223344) return;
            }
            counts.record(id);
        }});
        if (!p.loadJar(new File(args[0]).toURI().toString())) System.exit(2);
        p.runJar();
        Thread.sleep(1200);
        int[] first = counts.snapshot();
        long start = System.nanoTime();
        Thread.sleep(6000);
        int[] end = counts.snapshot();
        double elapsed = (System.nanoTime() - start) / 1e9;
        double stepRate = (end[0] - first[0]) / elapsed;
        double presentRate = (end[1] - first[1]) / elapsed;
        int repeats = end[2] - first[2], backwards = end[3] - first[3];
        System.out.printf("%s %.2fs: %.2f step IDs/s, %.2f distinct presents/s, %d repeats, %d backwards%n",
                          args[1], elapsed, stepRate, presentRate, repeats, backwards);
        boolean valid = first[0] > 0 && backwards == 0 && stepRate >= 29 && stepRate <= 34;
        valid &= stress ? presentRate >= 4 && presentRate <= 8.5 && stepRate > 3 * presentRate
                        : presentRate >= 26 && presentRate <= 34;
        System.exit(valid ? 0 : 3);
    }
}
