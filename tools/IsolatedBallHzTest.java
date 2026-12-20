import java.util.Arrays;

public final class IsolatedBallHzTest {
    private static final int Q = IsolatedBallHz.Q;

    private static void check(boolean ok, String message) {
        if (!ok) throw new AssertionError(message);
    }

    public static void main(String[] args) {
        for (int hz = 30; hz <= 60; hz++) {
            NativeStepClock clock = new NativeStepClock(hz);
            IsolatedBallHz roll = new IsolatedBallHz(hz, 0, 0, 36, 62, -62, 0, 0, 135);
            IsolatedBallHz bounce = new IsolatedBallHz(hz, 0, 0, 80, 20, 15, -64, 10, 135);
            boolean landed = false, lifted = false;
            for (int id = 1; id <= hz; id++) {
                check(clock.due(clock.nextDeadline(), 4) == 1, "one step due");
                int previousX = roll.stateQ12()[0];
                check(roll.step() && bounce.step(), "both cases accepted");
                check(roll.stateQ12()[0] > previousX && clock.completeStep() == id,
                        "every ID corresponds to new integrated position");
                int[] b = bounce.stateQ12();
                check(b[2] >= IsolatedBallHz.FLOOR, "no floor penetration");
                if (landed && b[2] > IsolatedBallHz.FLOOR) lifted = true;
                if (b[2] == IsolatedBallHz.FLOOR && b[5] > 0) landed = true;
            }
            check(clock.due(1_000_000_000L, 4) == 0 && clock.completed() == hz, "wall time");
            check(Arrays.equals(roll.stateQ12(), new int[] {1000 * Q, -1000 * Q, 36 * Q, 62 * Q, -62 * Q, 0}),
                    "equal elapsed time and no constant-speed drift");
            check(landed && lifted, "floor bounce and lift");
            IsolatedBallHz slow = new IsolatedBallHz(hz, 0, 0, 36, 5, 0, 0, 10, 135);
            for (int i = 0; i < hz; i++) check(slow.step(), "low-speed step");
            check(slow.stateQ12()[3] == 0 && slow.stateQ12()[5] == 0, "stops without spontaneous lift");
            IsolatedBallHz edge = new IsolatedBallHz(hz, 6999, 0, 36, 20, 0, 0, 10, 135);
            int[] before = edge.stateQ12();
            check(!edge.step() && !edge.step() && Arrays.equals(before, edge.stateQ12()), "atomic rejection");
        }
        System.out.println("IsolatedBallHz: 30..60 Hz constant motion, floor/bounce, stop, and rejection PASS");
    }
}
