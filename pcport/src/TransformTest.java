import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/**
 * Pixel-exact verification of all 8 MIDP drawRegion transforms.
 * Run: java -cp classes TransformTest
 */
public class TransformTest {

    static final int W = 10, H = 6;

    public static void main(String[] args) throws Exception {
        // source image: every pixel a unique color
        int[] px = new int[W * H];
        for (int y = 0; y < H; y++)
            for (int x = 0; x < W; x++)
                px[y * W + x] = 0xFF000000 | (x * 1000 + y);
        Image src = Image.createRGBImage(px, W, H, false);

        int failures = 0;
        for (int t = 0; t <= 7; t++) {
            boolean swap = (t == 4 || t == 5 || t == 6 || t == 7);
            int dw = swap ? H : W;
            int dh = swap ? W : H;
            Image dst = Image.createImage(dw, dh);
            Graphics g = dst.getGraphics();
            g.drawRegion(src, 0, 0, W, H, t, 0, 0, Graphics.LEFT | Graphics.TOP);
            int[] got = new int[dw * dh];
            dst.getRGB(got, 0, dw, 0, 0, dw, dh);

            for (int Y = 0; Y < dh; Y++) {
                for (int X = 0; X < dw; X++) {
                    // expected source pixel at this dest position (inverse of spec table)
                    int sx, sy;
                    switch (t) {
                        case 0: sx = X;         sy = Y;         break;
                        case 1: sx = X;         sy = H - 1 - Y; break;
                        case 2: sx = W - 1 - X; sy = Y;         break;
                        case 3: sx = W - 1 - X; sy = H - 1 - Y; break;
                        case 4: sx = Y;         sy = X;         break;
                        case 5: sx = Y;         sy = H - 1 - X; break;
                        case 6: sx = W - 1 - Y; sy = X;         break;
                        case 7: sx = W - 1 - Y; sy = H - 1 - X; break;
                        default: throw new IllegalStateException();
                    }
                    int expected = 0xFF000000 | (sx * 1000 + sy);
                    int actual = got[Y * dw + X];
                    if (actual != expected) {
                        System.out.printf("transform %d: dest(%d,%d) expected src(%d,%d)=0x%06X got 0x%06X%n",
                                t, X, Y, sx, sy, expected & 0xFFFFFF, actual & 0xFFFFFF);
                        failures++;
                    }
                }
            }
            System.out.println("transform " + t + ": " + (failures == 0 ? "OK" : "FAILURES"));
        }

        // anchor test: drawImage with HCENTER|VCENTER
        {
            Image dst = Image.createImage(50, 50);
            Graphics g = dst.getGraphics();
            g.drawImage(src, 25, 25, Graphics.HCENTER | Graphics.VCENTER);
            int[] got = new int[50 * 50];
            dst.getRGB(got, 0, 50, 0, 0, 50, 50);
            int mid = got[25 * 50 + 25];
            int expectMid = 0xFF000000 | ((W / 2) * 1000 + (H / 2));
            // center pixel: with w=10 even, x offset = 25 - 5 = 20 → src x=5
            int expectExact = 0xFF000000 | (5 * 1000 + 3);
            System.out.println("anchor HCENTER|VCENTER: mid px 0x" + Integer.toHexString(mid & 0xFFFFFF)
                + (mid == expectExact ? " OK" : "  (expected 0x" + Integer.toHexString(expectExact & 0xFFFFFF) + ")"));
            if (mid != expectExact) failures++;
        }

        System.out.println(failures == 0 ? "ALL TRANSFORM TESTS PASSED" : failures + " PIXEL FAILURES");
        System.exit(failures == 0 ? 0 : 1);
    }
}
