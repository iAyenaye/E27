import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

/** Summarizes captures: dominant color class fractions. */
public class FrameInfo {
    public static void main(String[] a) throws Exception {
        File[] files = new File(a[0]).listFiles((d, n) -> n.endsWith(".png"));
        java.util.Arrays.sort(files, (x, y) -> x.getName().compareTo(y.getName()));
        for (File f : files) {
            BufferedImage img = ImageIO.read(f);
            int w = img.getWidth(), h = img.getHeight();
            long sr = 0, sg = 0, sb = 0; int n = 0, green = 0, dark = 0, bright = 0, blue = 0;
            StringBuilder sig = new StringBuilder();
            for (int y = 0; y < h; y += 2) for (int x = 0; x < w; x += 2) {
                int p = img.getRGB(x, y);
                int r = (p >> 16) & 255, g = (p >> 8) & 255, b = p & 255;
                sr += r; sg += g; sb += b; n++;
                if (g > r + 15 && g > b + 15 && g > 50) green++;
                if (r < 30 && g < 30 && b < 30) dark++;
                if (r > 180 && g > 180 && b > 180) bright++;
                if (b > r + 20 && b > g + 10) blue++;
            }
            // sample 8x8 grid, map to letters
            for (int gy = 0; gy < 8; gy++) {
                for (int gx = 0; gx < 8; gx++) {
                    int x0 = gx * w / 8, x1 = (gx + 1) * w / 8, y0 = gy * h / 8, y1 = (gy + 1) * h / 8;
                    long ar = 0, ag = 0, ab = 0; int c = 0;
                    for (int y = y0; y < y1; y += 3) for (int x = x0; x < x1; x += 3) {
                        int p = img.getRGB(x, y); ar += (p >> 16) & 255; ag += (p >> 8) & 255; ab += p & 255; c++;
                    }
                    int r = (int) (ar / c), g = (int) (ag / c), b = (int) (ab / c);
                    int lum = (r + g + b) / 3;
                    char ch;
                    if (lum < 25) ch = ' ';
                    else if (g > r + 12 && g > b + 12) ch = 'G';
                    else if (b > r + 15) ch = 'B';
                    else if (lum > 170) ch = 'W';
                    else if (r > g + 25) ch = 'R';
                    else ch = '.';
                    sig.append(ch);
                }
                if (gy < 7) sig.append('/');
            }
            System.out.printf("%s %6d  avg#%02X%02X%02X grn=%2d%% dark=%2d%% brt=%2d%% blu=%2d%%  %s%n",
                f.getName(), f.length(), (int) (sr / n), (int) (sg / n), (int) (sb / n),
                100 * green / n, 100 * dark / n, 100 * bright / n, 100 * blue / n, sig);
        }
    }
}
