import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;

/** Offline comparison, not a parity test. Reuses the CP12 stock fixture setup. */
public final class CompareBallHzToStock {
    public static void main(String[] args) throws Exception {
        Class<?> e = Class.forName("e"), f = Class.forName("f"), c = Class.forName("c");
        Object none = Array.newInstance(c, 0);
        IsolatedGround31Test.field(f, "b", none.getClass()).set(null, none);
        IsolatedGround31Test.field(e, "a", c).set(null, null);
        IsolatedGround31Test.field(e, "n", int.class).setInt(null, 0);
        IsolatedGround31Test.field(e, "o", int.class).setInt(null, 0);
        IsolatedGround31Test.field(f, "k", int.class).setInt(null, 10);
        IsolatedGround31Test.field(f, "l", int.class).setInt(null, 135);
        String[] names = {"a", "b", "c", "h", "i", "j"};
        Field[] axes = new Field[6];
        for (int i = 0; i < 6; i++) axes[i] = IsolatedGround31Test.field(e, names[i], int.class);
        Method step = e.getDeclaredMethod("c");
        step.setAccessible(true);
        int[][] seeds = {{0, 0, 36, 40, 30, 0}, {0, 0, 36, 5, 0, 0}, {0, 0, 80, 20, 15, -64}};
        for (int[] s : seeds) {
            for (int i = 0; i < 6; i++) axes[i].setInt(null, s[i]);
            for (int i = 0; i < 50; i++) step.invoke(null);
            int[] end = new int[6];
            for (int i = 0; i < 6; i++) end[i] = axes[i].getInt(null);
            System.out.println("seed=" + Arrays.toString(s) + "  stock@3.1s=" + Arrays.toString(end));
            for (int hz = 30; hz <= 60; hz += 10) {
                IsolatedBallHz b = new IsolatedBallHz(hz, s[0], s[1], s[2], s[3], s[4], s[5], 10, 135);
                for (int i = 0; i < 31 * hz / 10; i++) if (!b.step()) throw new AssertionError();
                double[] q = Arrays.stream(b.stateQ12()).mapToDouble(v -> v / (double) IsolatedBallHz.Q).toArray();
                System.out.println(hz + "Hz: " + Arrays.toString(q));
            }
        }
    }
}
