package javax.microedition.lcdui;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/** PC port implementation of MIDP Image, backed by java.awt.image.BufferedImage. */
public class Image {
    static {
        // Decode images with an in-memory cache instead of ImageIO's default
        // disk-backed FileCacheImageInputStream, which copies every image
        // through a temp file and can stall for seconds on some systems
        // (antivirus etc.), freezing the paint thread during match loading.
        javax.imageio.ImageIO.setUseCache(false);
    }


    BufferedImage bmp;
    boolean mutable;

    private Image(BufferedImage b, boolean mutable) {
        this.bmp = b;
        this.mutable = mutable;
    }

    /** Decodes PNG (or other ImageIO-supported) data. Immutable image.
     *  PNG chunk CRCs are repaired first (assets ship with corrupted CRCs). */
    public static Image createImage(byte[] data, int offset, int length) {
        try {
            byte[] fixed = PngCrcFixer.fix(data, offset, length);
            java.awt.image.BufferedImage decoded =
                javax.imageio.ImageIO.read(new ByteArrayInputStream(fixed));
            if (decoded == null) {
                throw new IOException("no decoder for image data (head="
                    + java.util.HexFormat.of().formatHex(java.util.Arrays.copyOfRange(fixed, 0, Math.min(16, fixed.length))) + ")");
            }
            return new Image(copyToIntArgb(decoded), false);
        } catch (IOException e) {
            throw new IllegalArgumentException("bad image data: " + e);
        }
    }

    public static Image createImage(InputStream in) throws IOException {
        byte[] all = in.readAllBytes();
        java.awt.image.BufferedImage decoded = javax.imageio.ImageIO.read(new ByteArrayInputStream(PngCrcFixer.fix(all, 0, all.length)));
        if (decoded == null) throw new IOException("no decoder for image stream");
        return new Image(copyToIntArgb(decoded), false);
    }

    public static Image createImage(String name) throws IOException {
        InputStream in = Image.class.getResourceAsStream(name);
        if (in == null) throw new IOException("resource not found: " + name);
        try {
            return createImage(in);
        } finally {
            try { in.close(); } catch (IOException ignore) {}
        }
    }

    /** Mutable image initialized to opaque white, per MIDP spec. */
    public static Image createImage(int width, int height) {
        if (width <= 0 || height <= 0) throw new IllegalArgumentException();
        BufferedImage b = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D g = b.createGraphics();
        g.setColor(java.awt.Color.WHITE);
        g.fillRect(0, 0, width, height);
        g.dispose();
        return new Image(b, true);
    }

    public static Image createImage(Image src) {
        BufferedImage b = new BufferedImage(src.getWidth(), src.getHeight(), BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D g = b.createGraphics();
        g.drawImage(src.bmp, 0, 0, null);
        g.dispose();
        return new Image(b, false);
    }

    public static Image createImage(Image src, int x, int y, int w, int h, int transform) {
        // clip region, apply transform, produce immutable image of transformed size
        boolean swap = Graphics2DHelper.swapsDimensions(transform);
        int tw = swap ? h : w;
        int th = swap ? w : h;
        BufferedImage sub = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D sg = sub.createGraphics();
        sg.drawImage(src.bmp, -x, -y, null);
        sg.dispose();
        BufferedImage out = new BufferedImage(Math.max(tw, 1), Math.max(th, 1), BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D g = out.createGraphics();
        g.setRenderingHint(java.awt.RenderingHints.KEY_INTERPOLATION,
                           java.awt.RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
        g.setTransform(Graphics2DHelper.transformFor(transform, w, h));
        g.drawImage(sub, 0, 0, null);
        g.dispose();
        return new Image(out, false);
    }

    public static Image createRGBImage(int[] rgb, int width, int height, boolean processAlpha) {
        if (width <= 0 || height <= 0 || rgb == null || rgb.length < width * height)
            throw new IllegalArgumentException();
        BufferedImage b = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        int[] px = new int[width * height];
        for (int i = 0; i < px.length; i++) {
            int p = rgb[i] & 0xFFFFFF;
            px[i] = processAlpha ? (rgb[i] & 0xFF000000) | p : 0xFF000000 | p;
        }
        b.setRGB(0, 0, width, height, px, 0, width);
        return new Image(b, false);
    }

    public Graphics getGraphics() {
        if (!mutable) throw new IllegalStateException("image is immutable");
        return new Graphics(bmp.createGraphics());
    }

    public int getWidth()  { return bmp.getWidth(); }
    public int getHeight() { return bmp.getHeight(); }
    public boolean isMutable() { return mutable; }

    public void getRGB(int[] rgbData, int offset, int scanlength, int x, int y, int width, int height) {
        if (width <= 0 || height <= 0) return;
        if (scanlength < width || rgbData.length < offset + (height - 1) * scanlength + width)
            throw new ArrayIndexOutOfBoundsException();
        int[] got = bmp.getRGB(x, y, width, height, null, 0, width);
        for (int row = 0; row < height; row++)
            System.arraycopy(got, row * width, rgbData, offset + row * scanlength, width);
    }

    /** Re-encode any decoded image into TYPE_INT_ARGB so pixel math is uniform. */
    static BufferedImage copyToIntArgb(BufferedImage src) {
        if (src.getType() == BufferedImage.TYPE_INT_ARGB) return src;
        BufferedImage b = new BufferedImage(src.getWidth(), src.getHeight(), BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D g = b.createGraphics();
        g.drawImage(src, 0, 0, null);
        g.dispose();
        return b;
    }
}
