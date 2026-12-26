package javax.microedition.lcdui;

/** Minimal MIDP Font. The game renders text with its own bitmap fonts; this
 *  exists to satisfy the API and provide sane default metrics. */
public class Font {

    public static final int STYLE_PLAIN = 0;
    public static final int STYLE_BOLD = 1;
    public static final int STYLE_ITALIC = 2;
    public static final int STYLE_UNDERLINED = 4;
    public static final int SIZE_SMALL = 8;
    public static final int SIZE_MEDIUM = 0;
    public static final int SIZE_LARGE = 16;

    private static final Font DEFAULT = new Font(
        new java.awt.Font(java.awt.Font.SANS_SERIF, java.awt.Font.PLAIN, 12));

    final java.awt.Font awtFont;

    private Font(java.awt.Font f) { awtFont = f; }

    public static Font getFont(int face, int style, int size) { return getDefaultFont(); }
    public static Font getDefaultFont() { return DEFAULT; }

    public int getStyle() { return awtFont.isBold() ? STYLE_BOLD : STYLE_PLAIN; }
    public int getSize() { return SIZE_MEDIUM; }
    public int getFace() { return 0; }
    public boolean isBold() { return awtFont.isBold(); }
    public boolean isItalic() { return awtFont.isItalic(); }
    public boolean isUnderlined() { return false; }

    public int getHeight() {
        java.awt.FontMetrics fm = java.awt.Toolkit.getDefaultToolkit().getFontMetrics(awtFont);
        return fm.getHeight();
    }

    int getAscent() {
        java.awt.FontMetrics fm = java.awt.Toolkit.getDefaultToolkit().getFontMetrics(awtFont);
        return fm.getAscent();
    }

    public int getBaselinePosition() { return getAscent(); }

    public int charWidth(char c) { return stringWidth(String.valueOf(c)); }

    public int stringWidth(String s) {
        java.awt.FontMetrics fm = java.awt.Toolkit.getDefaultToolkit().getFontMetrics(awtFont);
        return fm.stringWidth(s);
    }

    public int charsWidth(char[] c, int off, int len) {
        return stringWidth(new String(c, off, len));
    }

    public int substringWidth(String s, int off, int len) {
        return stringWidth(s.substring(off, off + len));
    }
}
