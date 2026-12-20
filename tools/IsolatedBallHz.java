/** Offline fixed-point candidate, not an E27 replacement. Unowned, zero-spin, no players. */
public final class IsolatedBallHz {
    static final int Q = 4096, FLOOR = 36 * Q;
    private final int denominator, friction, restitution;
    private int x, y, z, vx, vy, vz;
    private int rx, ry, rz;

    public IsolatedBallHz(int hz, int x, int y, int z, int vx, int vy, int vz,
                          int friction, int restitution) {
        if (hz < 30 || hz > 60 || !inside(x, 7000) || !inside(y, 7000)
                || z < 36 || z >= 30000 || !inside(vx, 4096) || !inside(vy, 4096)
                || !inside(vz, 4096) || friction < 0 || friction > 256
                || restitution < 0 || restitution >= 256) throw new IllegalArgumentException();
        denominator = 62 * hz;
        this.x = x * Q; this.y = y * Q; this.z = z * Q;
        this.vx = vx * Q; this.vy = vy * Q; this.vz = vz * Q;
        this.friction = friction; this.restitution = restitution;
    }

    // Velocity is in Q12 pitch units per nominal 62 ms stock interval.
    // A step spans exactly 1000 / (62 * hz) stock intervals. Carry positional
    // division remainder so constant velocity does not bleed motion each step.
    // Like checkpoint 12, contact is resolved at step end, not swept to impact.
    public boolean step() {
        long dx = vx * 1000L + rx, dy = vy * 1000L + ry, dz = vz * 1000L + rz;
        int nx = x + (int) (dx / denominator), ny = y + (int) (dy / denominator);
        int nz = z + (int) (dz / denominator);
        if (!inside(nx, 7000 * Q) || !inside(ny, 7000 * Q) || nz >= 30000 * Q) return false;
        boolean ground = nz <= FLOOR && dz <= 0;
        int nvx, nvy, nvz;
        if (ground) {
            nz = FLOOR;
            nvz = (int) (-(long) vz * restitution / 256);
            if (nvz < 10 * Q) nvz = 0;
            long speed = norm(vx, vy, 0), left = Math.max(0, speed - perStep(friction));
            nvx = scaled(vx, speed, left); nvy = scaled(vy, speed, left);
        } else {
            int falling = vz - perStep(10);
            long speed = norm(vx, vy, falling), left = Math.max(0, speed - perStep(6));
            nvx = scaled(vx, speed, left); nvy = scaled(vy, speed, left);
            nvz = scaled(falling, speed, left);
        }
        if (!inside(nvx, 4096 * Q) || !inside(nvy, 4096 * Q) || !inside(nvz, 4096 * Q)) return false;
        x = nx; y = ny; z = nz; vx = nvx; vy = nvy; vz = nvz;
        rx = (int) (dx % denominator); ry = (int) (dy % denominator);
        rz = ground ? 0 : (int) (dz % denominator);
        return true;
    }

    public int[] stateQ12() { return new int[] {x, y, z, vx, vy, vz}; }
    private int perStep(int units) { return units * Q * 1000 / denominator; }
    private static boolean inside(int n, int limit) { return n > -limit && n < limit; }
    private static long norm(int x, int y, int z) {
        return Airborne31.sqrt((long) x * x + (long) y * y + (long) z * z);
    }
    private static int scaled(int v, long speed, long left) {
        return left == 0 ? 0 : (int) (v * left / speed);
    }
}
