import java.awt.image.BufferedImage;
import java.io.File;
import java.util.*;
import javax.imageio.ImageIO;

/** Prints top colors and column/row variance to understand a screenshot. */
public class ImgInfo {
    public static void main(String[] a) throws Exception {
        BufferedImage img = ImageIO.read(new File(a[0]));
        int w = img.getWidth(), h = img.getHeight();
        Map<Integer, Integer> hist = new HashMap<>();
        for (int y = 0; y < h; y++) for (int x = 0; x < w; x++) {
            int p = img.getRGB(x, y);
            int rgb = p & 0xFFFFFF;
            hist.merge(rgb, 1, Integer::sum);
        }
        List<Map.Entry<Integer, Integer>> list = new ArrayList<>(hist.entrySet());
        list.sort((p, q) -> q.getValue() - p.getValue());
        System.out.println("image " + w + "x" + h + " unique=" + hist.size());
        for (int i = 0; i < Math.min(20, list.size()); i++) {
            int c = list.get(i).getKey();
            System.out.printf("  #%06X %8d%n", c, list.get(i).getValue());
        }
        // column bands: mean color and variance per 16px column band
        System.out.println("column bands (x: meanRGB / stdLum):");
        int band = 16;
        for (int x0 = 0; x0 < w; x0 += band) {
            long sr = 0, sg = 0, sb = 0; double sl = 0, sl2 = 0; int n = 0;
            for (int y = 0; y < h; y += 2) for (int x = x0; x < Math.min(w, x0 + band); x++) {
                int p = img.getRGB(x, y);
                int r = (p >> 16) & 255, g = (p >> 8) & 255, b = p & 255;
                sr += r; sg += g; sb += b; double l = 0.299 * r + 0.587 * g + 0.114 * b; sl += l; sl2 += l * l; n++;
            }
            double m = sl / n; double sd = Math.sqrt(Math.max(0, sl2 / n - m * m));
            System.out.printf("  x=%4d  #%02X%02X%02X  sd=%5.1f%n", x0, (int) (sr / n), (int) (sg / n), (int) (sb / n), sd);
        }
    }
}
