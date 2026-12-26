package javax.microedition.lcdui;

import java.io.ByteArrayOutputStream;
import java.util.zip.CRC32;

/**
 * Repairs PNG chunk CRCs in a byte stream.
 *
 * The game's assets contain deliberately corrupted chunk checksums (anti
 * tamper). MIDP phone decoders ignored CRC mismatches, so the images rendered
 * fine there. The game itself repairs some CRCs at runtime (b.a(int)) but not
 * all — e.g. the IHDR CRCs. Java SE's ImageIO is strict about CRCs, so we
 * recompute and rewrite every chunk CRC before decoding. The pixel data is
 * untouched.
 */
final class PngCrcFixer {

    private static final byte[] PNG_SIG = {(byte) 0x89, 0x50, 0x4E, 0x47, 0x0D, 0x0A, 0x1A, 0x0A};

    private PngCrcFixer() {}

    static boolean isPng(byte[] data, int off, int len) {
        if (len < 8) return false;
        for (int i = 0; i < 8; i++)
            if (data[off + i] != PNG_SIG[i]) return false;
        return true;
    }

    /** Returns the input if all CRCs already match, otherwise a repaired copy. */
    static byte[] fix(byte[] data, int off, int len) {
        if (!isPng(data, off, len)) return java.util.Arrays.copyOfRange(data, off, off + len);

        ByteArrayOutputStream out = new ByteArrayOutputStream(len);
        CRC32 crc = new CRC32();
        out.write(data, off, 8); // signature

        int pos = off + 8;
        int end = off + len;
        boolean changed = false;
        while (pos + 8 <= end) {
            long chunkLen = readInt(data, pos) & 0xFFFFFFFFL;
            if (pos + 12 + chunkLen > end) {
                // trailing garbage / truncated chunk: copy the rest as-is
                out.write(data, pos, end - pos);
                break;
            }
            out.write(data, pos, 8); // length + type
            out.write(data, pos + 8, (int) chunkLen); // data
            crc.reset();
            crc.update(data, pos + 4, (int) chunkLen + 4); // type + data
            long computed = crc.getValue();
            int posCrc = pos + 8 + (int) chunkLen;
            int stored = (int) readInt(data, posCrc);
            if (stored != (int) computed) {
                writeInt(out, (int) computed);
                changed = true;
            } else {
                out.write(data, posCrc, 4);
            }
            pos += 12 + (int) chunkLen;
        }

        byte[] result = out.toByteArray();
        return changed ? result : java.util.Arrays.copyOfRange(data, off, off + len);
    }

    private static long readInt(byte[] d, int p) {
        return ((d[p] & 0xFFL) << 24) | ((d[p + 1] & 0xFFL) << 16) | ((d[p + 2] & 0xFFL) << 8) | (d[p + 3] & 0xFFL);
    }

    private static void writeInt(ByteArrayOutputStream o, int v) {
        o.write((v >>> 24) & 0xFF);
        o.write((v >>> 16) & 0xFF);
        o.write((v >>> 8) & 0xFF);
        o.write(v & 0xFF);
    }
}
