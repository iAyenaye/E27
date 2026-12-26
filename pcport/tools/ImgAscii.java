import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

/** Pixel-grid visualiser for screenshots (no external deps). */
public class ImgAscii {
    public static void main(String[] a) throws Exception {
        BufferedImage img = ImageIO.read(new File(a[0]));
        int cols = a.length > 1 ? Integer.parseInt(a[1]) : 88;
        int rows = a.length > 2 ? Integer.parseInt(a[2]) : 52;
        boolean color = a.length > 3 && a[3].equals("color");
        int x0 = a.length > 5 ? Integer.parseInt(a[4]) : 0;
        int y0 = a.length > 5 ? Integer.parseInt(a[5]) : 0;
        int x1 = a.length > 7 ? Integer.parseInt(a[6]) : img.getWidth();
        int y1 = a.length > 7 ? Integer.parseInt(a[7]) : img.getHeight();
        System.out.println("image " + img.getWidth() + "x" + img.getHeight() + " crop [" + x0 + "," + y0 + "]-[" + x1 + "," + y1 + "]");
        String chars = " .:-=+*#%@";
        for (int r = 0; r < rows; r++) {
            StringBuilder sb = new StringBuilder();
            for (int c = 0; c < cols; c++) {
                int xa = x0 + (int) Math.floor(c * (x1 - x0) / (double) cols);
                int xb = x0 + (int) Math.floor((c + 1) * (x1 - x0) / (double) cols);
                int ya = y0 + (int) Math.floor(r * (y1 - y0) / (double) rows);
                int yb = y0 + (int) Math.floor((r + 1) * (y1 - y0) / (double) rows);
                if (xb <= xa) xb = xa + 1;
                if (yb <= ya) yb = ya + 1;
                xb = Math.min(xb, x1); yb = Math.min(yb, y1);
                double sr = 0, sg = 0, sbl = 0; int n = 0;
                for (int y = ya; y < yb; y += 2) for (int x = xa; x < xb; x += 2) {
                    int p = img.getRGB(x, y);
                    sr += (p >> 16) & 255; sg += (p >> 8) & 255; sbl += p & 255; n++;
                }
                if (n == 0) n = 1;
                double R = sr / n, G = sg / n, B = sbl / n;
                double lum = 0.299 * R + 0.587 * G + 0.114 * B;
                char ch;
                if (color) {
                    if (lum > 210) ch = 'W';
                    else if (lum < 26) ch = ' ';
                    else if (R > 150 && G < 110 && B < 110) ch = 'R';
                    else if (G > 120 && R < 110 && B < 110) ch = 'G';
                    else if (B > 130 && R < 110 && G < 130) ch = 'B';
                    else if (R > 140 && G > 120 && B < 95) ch = 'Y';
                    else if (R > 120 && G > 60 && B < 70) ch = 'o';
                    else if (G > 150 && B > 150 && R < 120) ch = 'C';
                    else if (R > 110 && G < 95 && B > 95) ch = 'M';
                    else if (lum > 110) ch = 'w';
                    else if (lum > 60) ch = 'g';
                    else ch = '.';
                } else {
                    int idx = (int) Math.min(9, Math.max(0, lum / 256 * 10));
                    ch = chars.charAt(idx);
                }
                sb.append(ch);
            }
            System.out.println(sb);
        }
    }
}

