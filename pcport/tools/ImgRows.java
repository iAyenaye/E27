import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class ImgRows {
    public static void main(String[] a) throws Exception {
        BufferedImage img = ImageIO.read(new File(a[0]));
        int w = img.getWidth(), h = img.getHeight();
        // find rows with bright pixels (>200) and colored pixels
        System.out.println("rows with bright pixels:");
        int start = -1;
        for (int y = 0; y <= h; y++) {
            int bright = 0, colored = 0, nonblack = 0;
            if (y < h) for (int x = 0; x < w; x++) {
                int p = img.getRGB(x, y);
                int r = (p >> 16) & 255, g = (p >> 8) & 255, b = p & 255;
                int mx = Math.max(r, Math.max(g, b));
                if (mx > 180) bright++;
                if (mx > 40) colored++;
                if (mx > 20) nonblack++;
            }
            boolean has = bright > 2;
            if (has && start < 0) start = y;
            if (!has && start >= 0) {
                // summarize band lines: compute x extent of bright pixels across band
                int minx = w, maxx = -1;
                for (int yy = start; yy < y; yy++) for (int x = 0; x < w; x++) {
                    int p = img.getRGB(x, yy); int r = (p >> 16) & 255, g = (p >> 8) & 255, b = p & 255;
                    if (Math.max(r, Math.max(g, b)) > 180) { if (x < minx) minx = x; if (x > maxx) maxx = x; }
                }
                System.out.println("  bright rows " + start + ".." + (y - 1) + "  x=" + minx + ".." + maxx);
                start = -1;
            }
        }
        System.out.println("row bands (nonblack count max channel>30):");
        for (int y0 = 0; y0 < h; y0 += 8) {
            long sr = 0, sg = 0, sb = 0; int n = 0, nb = 0; int minx = w, maxx = -1;
            for (int y = y0; y < Math.min(h, y0 + 8); y++) for (int x = 0; x < w; x++) {
                int p = img.getRGB(x, y); int r = (p >> 16) & 255, g = (p >> 8) & 255, b = p & 255;
                sr += r; sg += g; sb += b; n++;
                if (Math.max(r, Math.max(g, b)) > 30) { nb++; if (x < minx) minx = x; if (x > maxx) maxx = x; }
            }
            System.out.printf("  y=%3d  avg #%02X%02X%02X  nonblack=%5d%s%n", y0, (int) (sr / n), (int) (sg / n), (int) (sb / n), nb, nb > 0 ? "  x=" + minx + ".." + maxx : "");
        }
    }
}
