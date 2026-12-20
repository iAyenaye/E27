public final class NativeStepClockTest {
    private static void check(boolean ok) { if (!ok) throw new AssertionError(); }

    public static void main(String[] args) {
        for (int hz = 1; hz <= 60; hz++) {
            NativeStepClock clock = new NativeStepClock(hz);
            for (int id = 1; id <= 120 * hz; id++) {
                long deadline = (id * 1_000_000_000L + hz - 1) / hz;
                check(clock.nextDeadline() == deadline);
                check(clock.due(deadline - 1, 4) == 0);
                check(clock.due(deadline, 4) == 1);
                check(clock.completeStep() == id);
                check(clock.due(deadline, 4) == 0);
            }
        }
        NativeStepClock clock = new NativeStepClock(60);
        check(clock.nextDeadline() == 16_666_667L);
        check(clock.due(250_000_000L, 4) == 4);
        for (int id = 1; id <= 15; id++) {
            check(clock.due(250_000_000L, 4) == Math.min(4, 16 - id));
            check(clock.completed() == id - 1);
            check(clock.completeStep() == id);
        }
        check(clock.due(250_000_000L, 4) == 0);
        try { clock.completeStep(); throw new AssertionError(); }
        catch (IllegalStateException expected) { }
        try { clock.due(249_999_999L, 4); throw new AssertionError(); }
        catch (IllegalArgumentException expected) { }
        System.out.println("NativeStepClock: 1..60 Hz exact deadlines for 120 seconds; stall/debt/ID checks PASS");
    }
}
