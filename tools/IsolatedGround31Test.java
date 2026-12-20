import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Locale;

/** Runs the original e.c():V on isolated fixtures; does not launch the MIDlet. */
public final class IsolatedGround31Test {
    static Field field(Class<?> owner, String name, Class<?> type) throws Exception {
        for (Field f : owner.getDeclaredFields()) {
            if (f.getName().equals(name) && f.getType() == type) {
                f.setAccessible(true);
                return f;
            }
        }
        throw new NoSuchFieldException(owner.getName() + "." + name + " : " + type);
    }

    static void check(boolean passed, String label) {
        if (!passed) throw new AssertionError(label);
    }

    public static void main(String[] args) throws Exception {
        Class<?> ball = Class.forName("e"), match = Class.forName("f"), player = Class.forName("c");
        Object noPlayers = Array.newInstance(player, 0);
        field(match, "b", noPlayers.getClass()).set(null, noPlayers);
        field(ball, "a", player).set(null, null);
        field(ball, "n", int.class).setInt(null, 0);
        field(ball, "o", int.class).setInt(null, 0);
        Field friction = field(match, "k", int.class), restitution = field(match, "l", int.class);
        String[] names = {"a", "b", "c", "h", "i", "j"};
        Field[] axes = new Field[names.length];
        for (int i = 0; i < names.length; i++) axes[i] = field(ball, names[i], int.class);
        Method stockStep = ball.getDeclaredMethod("c");
        stockStep.setAccessible(true);
        int[][] pitches = {{10, 135}, {14, 80}, {8, 160}};
        int[][] seeds = {{0, 0, 36, 40, 30, 0}, {0, 0, 36, -40, -30, 0},
                {0, 0, 36, 5, 0, 0}, {0, 0, 80, 0, 0, -64}, {0, 0, 80, 20, 15, -64},
                {0, 0, 60, 0, 0, -64}, {0, 0, 36, 0, 0, -3}};
        System.out.println("pitch,fixture,stock_after_62ms,candidate_after_two_31ms_steps");
        for (int[] pitch : pitches) {
            friction.setInt(null, pitch[0]);
            restitution.setInt(null, pitch[1]);
            for (int j = 0; j < seeds.length; j++) {
                int[] s = seeds[j];
                for (int i = 0; i < axes.length; i++) axes[i].setInt(null, s[i]);
                stockStep.invoke(null);
                int[] expected = new int[axes.length];
                for (int i = 0; i < axes.length; i++) expected[i] = axes[i].getInt(null);
                IsolatedGround31 trial = new IsolatedGround31(s[0], s[1], s[2], s[3], s[4], s[5], pitch[0], pitch[1]);
                check(trial.step31() && trial.z >= IsolatedGround31.FLOOR, "first 31 ms");
                if (j == 3 || j == 4) {
                    check(trial.z > IsolatedGround31.FLOOR && trial.vz < 0, "still in flight after first step");
                }
                if (j == 5) check(trial.z == IsolatedGround31.FLOOR && trial.vz > 0, "early contact");
                check(trial.step31() && trial.z >= IsolatedGround31.FLOOR, "second 31 ms");
                int[] q = {trial.x, trial.y, trial.z, trial.vx, trial.vy, trial.vz};
                if (j <= 2 || j == 6) {
                    check(trial.z == IsolatedGround31.FLOOR && trial.vz == 0, "no bounce from rest/tiny impact");
                    for (int i = 3; i <= 4; i++) {
                        check(Math.abs(q[i] / (double) IsolatedGround31.Q - expected[i]) <= 1.0,
                                "ground velocity close to stock");
                    }
                }
                if (j == 3 || j == 4) check(trial.z == IsolatedGround31.FLOOR && trial.vz > 0, "late contact");
                if (j == 5) check(trial.z > IsolatedGround31.FLOOR, "lift after early impact");
                System.out.printf(Locale.ROOT, "%d/%d,%d,%s,[", pitch[0], pitch[1], j, Arrays.toString(expected));
                for (int i = 0; i < q.length; i++) System.out.printf(Locale.ROOT, "%s%.3f", i == 0 ? "" : ", ", q[i] / (double) IsolatedGround31.Q);
                System.out.println("]");
            }
        }
        IsolatedGround31 edge = new IsolatedGround31(6999, 0, 36, 20, 0, 0, 10, 135);
        check(!edge.step31() && edge.x == 6999 * IsolatedGround31.Q && edge.vx == 20 * IsolatedGround31.Q,
                "guarded rejection preserves state");
        System.out.println("isolated ground cases PASS");
    }
}
