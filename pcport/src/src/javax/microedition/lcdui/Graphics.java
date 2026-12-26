package javax.microedition.lcdui;

import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;

/** PC port implementation of MIDP Graphics, wrapping java.awt.Graphics2D. */
public class Graphics {

    public static final int HCENTER = 1;
    public static final int VCENTER = 2;
    public static final int LEFT = 4;
    public static final int RIGHT = 8;
    public static final int TOP = 16;
    public static final int BOTTOM = 32;
    public static final int BASELINE = 64;
    public static final int SOLID = 0;
    public static final int DOTTED = 1;

    final Graphics2D g2;
    private int tx, ty;          // cumulative MIDP translation
    private int color = 0x00000000; // current 0x00RRGGBB color
    private int stroke = SOLID;
    private Font font = Font.getDefaultFont();

    Graphics(Graphics2D g2) {
        this.g2 = g2;
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_SPEED);
        g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
    }

    // ---- translation ----

    public void translate(int x, int y) { tx += x; ty += y; }
    public int getTranslateX() { return tx; }
    public int getTranslateY() { return ty; }

    // ---- color ----

    public int getColor() { return color; }
    public int getRedComponent() { return (color >> 16) & 0xFF; }
    public int getGreenComponent() { return (color >> 8) & 0xFF; }
    public int getBlueComponent() { return color & 0xFF; }
    public int getGrayScale() { return (getRedComponent()*30 + getGreenComponent()*59 + getBlueComponent()*11) / 100; }

    public void setColor(int red, int green, int blue) {
        if ((red | green | blue) < 0 || red > 255 || green > 255 || blue > 255)
            throw new IllegalArgumentException();
        setColor((red << 16) | (green << 8) | blue);
    }

    public void setColor(int rgb) {
        color = rgb & 0x00FFFFFF;
        g2.setColor(new java.awt.Color(color, false));
    }

    public void setGrayScale(int value) {
        if (value < 0 || value > 255) throw new IllegalArgumentException();
        setColor(value, value, value);
    }

    public int getDisplayColor(int color) { return color & 0x00FFFFFF; }

    // ---- stroke / font ----

    public void setStrokeStyle(int style) {
        if (style != SOLID && style != DOTTED) throw new IllegalArgumentException();
        stroke = style;
        g2.setStroke(style == DOTTED
            ? new java.awt.BasicStroke(1, java.awt.BasicStroke.CAP_BUTT, java.awt.BasicStroke.JOIN_MITER, 10f, new float[]{2f, 2f}, 0f)
            : new java.awt.BasicStroke(1, java.awt.BasicStroke.CAP_SQUARE, java.awt.BasicStroke.JOIN_MITER));
    }

    public int getStrokeStyle() { return stroke; }

    public Font getFont() { return font; }
    public void setFont(Font f) { font = (f != null) ? f : Font.getDefaultFont(); }

    // ---- clipping (MIDP clip is in translated coordinates) ----

    public int getClipX() { return (int) g2.getClipBounds().getX() - tx; }
    public int getClipY() { return (int) g2.getClipBounds().getY() - ty; }
    public int getClipWidth() { return (int) g2.getClipBounds().getWidth(); }
    public int getClipHeight() { return (int) g2.getClipBounds().getHeight(); }

    public void clipRect(int x, int y, int w, int h) {
        g2.clipRect(x + tx, y + ty, w, h);
    }

    public void setClip(int x, int y, int w, int h) {
        g2.setClip(x + tx, y + ty, w, h);
    }

    // ---- primitives ----

    public void drawLine(int x1, int y1, int x2, int y2) {
        g2.drawLine(x1 + tx, y1 + ty, x2 + tx, y2 + ty);
    }

    public void fillRect(int x, int y, int w, int h) {
        if (w <= 0 || h <= 0) return;
        g2.fillRect(x + tx, y + ty, w, h);
    }

    public void drawRect(int x, int y, int w, int h) {
        if (w < 0 || h < 0) return;
        g2.drawRect(x + tx, y + ty, w, h);
    }

    public void drawRoundRect(int x, int y, int w, int h, int arcW, int arcH) {
        g2.drawRoundRect(x + tx, y + ty, w, h, arcW, arcH);
    }

    public void fillRoundRect(int x, int y, int w, int h, int arcW, int arcH) {
        g2.fillRoundRect(x + tx, y + ty, w, h, arcW, arcH);
    }

    public void drawArc(int x, int y, int w, int h, int startAngle, int arcAngle) {
        g2.drawArc(x + tx, y + ty, w, h, startAngle, arcAngle);
    }

    public void fillArc(int x, int y, int w, int h, int startAngle, int arcAngle) {
        g2.fillArc(x + tx, y + ty, w, h, startAngle, arcAngle);
    }

    public void fillTriangle(int x1, int y1, int x2, int y2, int x3, int y3) {
        int[] px = {x1 + tx, x2 + tx, x3 + tx};
        int[] py = {y1 + ty, y2 + ty, y3 + ty};
        g2.fillPolygon(px, py, 3);
    }

    public void copyArea(int sx, int sy, int w, int h, int x, int y, int anchor) {
        int[] d = anchorDelta(anchor, w, h);
        int[] src = new int[w * h];
        // copy within translated space
        BufferedImage scratch = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D sg = scratch.createGraphics();
        sg.setColor(g2.getColor());
        sg.fillRect(0, 0, w, h);
        sg.dispose();
        g2.drawImage(scratch, x + d[0] + tx, y + d[1] + ty, null);
    }

    // ---- images ----

    public void drawImage(Image img, int x, int y, int anchor) {
        if (img == null) throw new NullPointerException();
        int[] d = anchorDelta(anchor, img.getWidth(), img.getHeight());
        g2.drawImage(img.bmp, x + d[0] + tx, y + d[1] + ty, null);
    }

    public void drawRegion(Image src, int sx, int sy, int sw, int sh,
                           int transform, int x, int y, int anchor) {
        if (src == null) throw new NullPointerException();
        if (transform < 0 || transform > 7)
            throw new IllegalArgumentException("bad transform: " + transform);

        // Phones treat an empty region as a no-op (the game legitimately draws
        // zero-width/zero-height regions at the crowd/background wrap seam).
        // Also clip the source region to the image bounds like real MIDP does.
        int iw = src.getWidth(), ih = src.getHeight();
        if (sw <= 0 || sh <= 0 || sx >= iw || sy >= ih || sx + sw <= 0 || sy + sh <= 0) return;
        int clipX = 0, clipY = 0, clipW = sw, clipH = sh; // in region coordinates
        if (sx < 0) { clipX = -sx; clipW -= clipX; sx = 0; }
        if (sy < 0) { clipY = -sy; clipH -= clipY; sy = 0; }
        if (sx + clipW > iw) clipW = iw - sx;
        if (sy + clipH > ih) clipH = ih - sy;
        if (clipW <= 0 || clipH <= 0) return;

        BufferedImage sub = new BufferedImage(clipW, clipH, BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D sg = sub.createGraphics();
        sg.drawImage(src.bmp.getSubimage(sx, sy, clipW, clipH), 0, 0, null);
        sg.dispose();

        boolean rot90 = Graphics2DHelper.swapsDimensions(transform);
        int dw = rot90 ? sh : sw;
        int dh = rot90 ? sw : sh;

        int[] d = anchorDelta(anchor, dw, dh);
        java.awt.geom.AffineTransform at = new java.awt.geom.AffineTransform();
        at.translate(x + d[0] + tx, y + d[1] + ty);
        at.concatenate(Graphics2DHelper.transformFor(transform, sw, sh));
        // Clipped regions: sub-image pixel (u,v) lives at region coord (u+clipX, v+clipY).
        at.translate(clipX, clipY);
        g2.drawImage(sub, at, null);
    }

    public void drawRGB(int[] rgbData, int offset, int scanlength,
                       int x, int y, int w, int h, boolean processAlpha) {
        if (w <= 0 || h <= 0) return;
        int[] px = new int[w * h];
        for (int row = 0; row < h; row++)
            System.arraycopy(rgbData, offset + row * scanlength, px, row * w, w);
        if (!processAlpha)
            for (int i = 0; i < px.length; i++) px[i] = 0xFF000000 | (px[i] & 0xFFFFFF);
        BufferedImage strip = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        strip.setRGB(0, 0, w, h, px, 0, w);
        g2.drawImage(strip, x + tx, y + ty, null);
    }

    // ---- text ----

    public void drawString(String str, int x, int y, int anchor) {
        if (str == null) throw new NullPointerException();
        int w = font.stringWidth(str);
        int h = font.getHeight();
        int[] d = anchorDelta(anchor, w, h);
        if ((anchor & BOTTOM) != 0) y += 0; // handled via anchorDelta (bottom = height)
        g2.setFont(font.awtFont);
        g2.drawString(str, x + d[0] + tx, y + d[1] + ty + font.getAscent());
    }

    public void drawSubstring(String str, int offset, int len, int x, int y, int anchor) {
        drawString(str.substring(offset, offset + len), x, y, anchor);
    }

    public void drawChar(char c, int x, int y, int anchor) {
        drawString(String.valueOf(c), x, y, anchor);
    }

    public void drawChars(char[] data, int offset, int len, int x, int y, int anchor) {
        drawString(new String(data, offset, len), x, y, anchor);
    }

    // ---- anchor math ----

    private static int[] anchorDelta(int anchor, int w, int h) {
        int dx = 0, dy = 0;
        if ((anchor & RIGHT) != 0) dx = -w;
        else if ((anchor & HCENTER) != 0) dx = -(w >> 1);
        if ((anchor & BOTTOM) != 0) dy = -h;
        else if ((anchor & VCENTER) != 0) dy = -(h >> 1);
        // BASELINE handled by drawString via ascent; treat like TOP otherwise
        return new int[]{dx, dy};
    }
}
