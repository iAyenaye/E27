/** Offline candidate only: unowned, zero spin, no players, and no pitch boundaries. */
public final class IsolatedGround31 {
    static final int Q = 4096;
    static final int FLOOR = 36 * Q;
    private final int friction, restitution;
    int x, y, z, vx, vy, vz;

    public IsolatedGround31(int x, int y, int z, int vx, int vy, int vz,
                             int friction, int restitution) {
        if (!within(x, 7000) || !within(y, 7000) || z < 36 || z >= 30000
                || !within(vx, 4096) || !within(vy, 4096) || !within(vz, 4096)
                || friction < 0 || friction > 256 || restitution < 0 || restitution >= 256) {
            throw new IllegalArgumentException("outside isolated solver domain");
        }
        this.x = x * Q; this.y = y * Q; this.z = z * Q;
        this.vx = vx * Q; this.vy = vy * Q; this.vz = vz * Q;
        this.friction = friction; this.restitution = restitution;
    }

    // Advance velocities/positions, not pixels. A rejected step leaves state unchanged.
    // Scaled friction/gravity; floor response is applied once at the end of the
    // substep that lands. No within-substep impact-time or player collision solve.
    public boolean step31() {
        int nx = x + vx / 2, ny = y + vy / 2, nz = z + vz / 2;
        if (!within(nx, 7000 * Q) || !within(ny, 7000 * Q) || nz >= 30000 * Q) return false;
        int nvx, nvy, nvz;
        if (nz <= FLOOR) {
            nz = FLOOR;
            nvz = (int) (-(long) vz * restitution / 256);
            if (nvz < 10 * Q) nvz = 0;
            long speed = norm(vx, vy, 0);
            long left = Math.max(0, speed - (long) friction * Q / 2);
            nvx = scaled(vx, speed, left);
            nvy = scaled(vy, speed, left);
        } else {
            int falling = vz - 5 * Q;
            long speed = norm(vx, vy, falling);
            long left = Math.max(0, speed - 3 * Q);
            nvx = scaled(vx, speed, left);
            nvy = scaled(vy, speed, left);
            nvz = scaled(falling, speed, left);
        }
        if (!within(nvx, 4096 * Q) || !within(nvy, 4096 * Q) || !within(nvz, 4096 * Q)) return false;
        x = nx; y = ny; z = nz;
        vx = nvx; vy = nvy; vz = nvz;
        return true;
    }

    private static boolean within(int value, int bound) {
        return value > -bound && value < bound;
    }

    private static long norm(int a, int b, int c) {
        return Airborne31.sqrt((long) a * a + (long) b * b + (long) c * c);
    }

    private static int scaled(int velocity, long speed, long left) {
        return left == 0 ? 0 : (int) (velocity * left / speed);
    }
}
