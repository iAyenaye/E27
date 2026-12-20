import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.Random;

/** Reproducible desktop tests with the stock JAR as the gameplay oracle. */
public final class Airborne31Test {
    private static final int TRIALS = 1200, TICKS = 8;
    public static void main(String[] args) throws Exception {
        structuralTests();
        Class<?> stock = Class.forName("e");
        Method update = stock.getMethod("c");
        Field[] fields = new Field[6];
        for (int i = 0; i < fields.length; i++) fields[i] = stock.getField("abchij".substring(i, i + 1));
        Random random = new Random(27);
        double fixedRef = 0, firstPos = 0, firstVel = 0, endPos = 0, endVel = 0, sumPos = 0;
        for (int trial = 0; trial < TRIALS; trial++) {
            int vx = random.nextInt(1001) - 500, vy = random.nextInt(1001) - 500;
            int vz = random.nextInt(501) - 250;
            int[] s = {0, 0, 6000, vx, vy, vz};
            double[] ref = {0, 0, 6000, vx, vy, vz};
            Airborne31 fixed = new Airborne31(0, 0, 6000, vx, vy, vz);
            for (int i = 0; i < fields.length; i++) fields[i].setInt(null, s[i]);
            for (int tick = 1; tick <= TICKS; tick++) {
                for (int half = 0; half < 2; half++) {
                    check(fixed.step31(), "seeded fixture exited isolated domain");
                    stepReference(ref);
                    int[] a = state(fixed);
                    for (int i = 0; i < a.length; i++) {
                        fixedRef = Math.max(fixedRef, Math.abs(a[i] / (double) Airborne31.ONE - ref[i]));
                    }
                }
                update.invoke(null);
                for (int i = 0; i < fields.length; i++) s[i] = fields[i].getInt(null);
                int[] a = state(fixed);
                double pos = distance(a, s, 0), vel = distance(a, s, 3);
                if (tick == 1) { firstPos = Math.max(firstPos, pos); firstVel = Math.max(firstVel, vel); }
                if (tick == TICKS) { endPos = Math.max(endPos, pos); endVel = Math.max(endVel, vel); sumPos += pos; }
            }
        }
        check(fixedRef < 0.025, "fixed-point numerical error versus independent double model");
        check(firstPos < 4.01 && endPos < 44.50, "stock position regression against prior candidate");
        System.out.printf(Locale.ROOT, "%d native substeps; max coordinate/velocity-component error vs double model %.5f.%n",
                TRIALS * TICKS * 2, fixedRef);
        System.out.printf(Locale.ROOT, "Stock comparison: 62 ms max position %.3f, velocity %.3f; "
                + "496 ms mean/max position %.3f/%.3f, max velocity %.3f.%n",
                firstPos, firstVel, sumPos / TRIALS, endPos, endVel);
    }
    private static void structuralTests() {
        for (int j = 0; j <= 65536; j++) {
            check(Airborne31.sqrt(j) == (int) Math.sqrt(j), "integer sqrt");
        }
        check(Airborne31.sqrt(Long.MAX_VALUE) == 3037000499L, "wide integer sqrt");
        Airborne31 left = new Airborne31(0, 0, 6000, -17, 13, 11);
        Airborne31 right = new Airborne31(0, 0, 6000, 17, -13, 11);
        check(left.step31() && right.step31(), "first step");
        check(left.xQ12() == -(17 * Airborne31.ONE) / 2, "first signed half displacement");
        int oldX = left.xQ12(), oldVX = left.vxQ12();
        check(left.step31() && right.step31(), "second step");
        check(left.xQ12() == oldX + oldVX / 2 && oldVX != -17 * Airborne31.ONE,
                "second displacement uses newly integrated velocity, not original velocity");
        for (int j = 0; j < 60; j++) {
            check(left.xQ12() == -right.xQ12() && left.yQ12() == -right.yQ12()
                    && left.zQ12() == right.zQ12(), "horizontal sign symmetry");
            check(left.step31() && right.step31(), "mirrored fixtures");
        }
        unchangedOnReject(new Airborne31(6999, 0, 6000, 12, 0, 0));
        unchangedOnReject(new Airborne31(-6999, 0, 6000, -12, 0, 0));
        unchangedOnReject(new Airborne31(0, 0, 469, 0, 0, -2));
        unchangedOnReject(new Airborne31(0, 0, 29999, 0, 0, 2));
        unchangedOnReject(new Airborne31(0, 0, 6000, 0, 0, -4095));
        Airborne31 slow = new Airborne31(0, 0, 6000, 1, -1, 5);
        check(slow.step31() && slow.vxQ12() == 0 && slow.vyQ12() == 0 && slow.vzQ12() == 0,
                "drag clamps low speed without reversing direction");
        try {
            new Airborne31(Integer.MIN_VALUE, 0, 6000, 0, 0, 0);
            throw new AssertionError("constructor should reject before conversion");
        } catch (IllegalArgumentException expected) { }
    }
    private static int[] state(Airborne31 b) {
        return new int[]{b.xQ12(), b.yQ12(), b.zQ12(), b.vxQ12(), b.vyQ12(), b.vzQ12()};
    }
    private static void unchangedOnReject(Airborne31 b) {
        int[] before = state(b);
        check(!b.step31() && !b.step31(), "out-of-domain step accepted");
        check(java.util.Arrays.equals(before, state(b)), "rejected step changed state");
    }
    private static void stepReference(double[] s) {
        for (int i = 0; i < 3; i++) s[i] += s[i + 3] * 0.5;
        s[5] -= 5;
        double speed = Math.sqrt(s[3]*s[3] + s[4]*s[4] + s[5]*s[5]);
        double scale = speed <= 3 ? 0 : 1 - 3 / speed;
        for (int i = 3; i < 6; i++) s[i] *= scale;
    }
    private static double distance(int[] a, int[] b, int offset) {
        double sum = 0;
        for (int i = offset; i < offset + 3; i++) {
            double d = a[i] / (double) Airborne31.ONE - b[i];
            sum += d * d;
        }
        return Math.sqrt(sum);
    }
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}
