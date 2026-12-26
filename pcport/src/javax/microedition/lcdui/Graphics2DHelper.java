package javax.microedition.lcdui;

import java.awt.geom.AffineTransform;

/** Shared AWT helpers for the MIDP image/graphics implementation. */
final class Graphics2DHelper {

    private Graphics2DHelper() {}

    /**
     * MIDP drawRegion/createImage transform constants (javax.microedition.lcdui.game.Sprite):
     *   0 NONE            1 MIRROR_ROT180     2 MIRROR           3 ROT180
     *   4 MIRROR_ROT270   5 ROT90             6 ROT270           7 MIRROR_ROT90
     * Source region is w x h. Mirroring is applied before rotation (per spec).
     * Pixel-exact dest coordinates (MIDP semantics, integer pixel indices):
     *   0: (x, y)          1: (x, h-1-y)      2: (w-1-x, y)      3: (w-1-x, h-1-y)
     *   4: (y, x)          5: (h-1-y, x)      6: (y, w-1-x)      7: (h-1-y, w-1-x)
     *
     * These are achieved with the CONTINUOUS affine forms below (tx=w not w-1,
     * etc.): AWT nearest-neighbor sampling inverse-maps destination pixel
     * centers through the affine, and center-based sampling of the continuous
     * forms lands exactly on the integer spec mapping. Using w-1/h-1 offsets
     * would shift every mirrored/rotated image by one pixel (verified by
     * TransformTest).
     * AffineTransform constructor is (m00, m10, m01, m11, tx, ty) with
     *   x' = m00*x + m01*y + tx,  y' = m10*x + m11*y + ty.
     */
    static AffineTransform transformFor(int transform, int w, int h) {
        switch (transform) {
            case 0: return new AffineTransform( 1,  0,  0,  1, 0, 0);
            case 1: return new AffineTransform( 1,  0,  0, -1, 0, h);
            case 2: return new AffineTransform(-1,  0,  0,  1, w, 0);
            case 3: return new AffineTransform(-1,  0,  0, -1, w, h);
            case 4: return new AffineTransform( 0,  1,  1,  0, 0, 0);
            case 5: return new AffineTransform( 0,  1, -1,  0, h, 0);
            case 6: return new AffineTransform( 0, -1, 1,  0, 0, w);
            case 7: return new AffineTransform( 0, -1, -1,  0, h, w);
            default: throw new IllegalArgumentException("bad transform: " + transform);
        }
    }

    /** True if the transform swaps width and height (all 90-degree rotations). */
    static boolean swapsDimensions(int transform) {
        return transform == 4 || transform == 5 || transform == 6 || transform == 7;
    }
}
