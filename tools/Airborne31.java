/** Experimental 31 ms ball integrator, not yet wired into the MIDlet. */
public final class Airborne31 {
    static final int ONE = 1 << 12;
    static final int WALL = 7000 * ONE, FLOOR = 468 * ONE;
    private static final int CEILING = 30000 * ONE, SPEED_LIMIT = 4096 * ONE;
    private static final int HALF_GRAVITY = 5 * ONE, HALF_DRAG = 3 * ONE;

    // Velocity is in engine units per nominal stock interval (62 ms).
    private int x, y, z, vx, vy, vz;
    private int rx, ry, rz;  // carried half-LSB integration remainder for each axis

    public Airborne31(int x, int y, int z, int vx, int vy, int vz) {
        if (!inside(x, 7000) || !inside(y, 7000) || z <= 468 || z >= 30000
                || !inside(vx, 4096) || !inside(vy, 4096) || !inside(vz, 4096)) {
            throw new IllegalArgumentException("Outside the isolated airborne domain");
        }
        this.x = x * ONE; this.y = y * ONE; this.z = z * ONE;
        this.vx = vx * ONE; this.vy = vy * ONE; this.vz = vz * ONE;
    }

    /**
     * Advance from the current state, never from a pair of frame endpoints.
     * Call only after independently confirming that the ball is unowned and
     * has zero spin. False means a contact/boundary/out-of-domain case must be
     * handled by a higher-level solver; this object is then unchanged.
     */
    public boolean step31() {
        int dx = vx + rx, dy = vy + ry, dz = vz + rz;
        int nx = x + dx / 2, ny = y + dy / 2, nz = z + dz / 2;
        if (!inside(nx, WALL) || !inside(ny, WALL) || nz <= FLOOR || nz >= CEILING) {
            return false;
        }
        int fall = vz - HALF_GRAVITY;
        long speed = sqrt((long) vx * vx + (long) vy * vy + (long) fall * fall);
        long remaining = speed - HALF_DRAG;
        int nvx = remaining > 0 ? (int) (vx * remaining / speed) : 0;
        int nvy = remaining > 0 ? (int) (vy * remaining / speed) : 0;
        int nvz = remaining > 0 ? (int) (fall * remaining / speed) : 0;
        if (!inside(nvx, SPEED_LIMIT) || !inside(nvy, SPEED_LIMIT) || !inside(nvz, SPEED_LIMIT)) {
            return false;
        }
        x = nx; y = ny; z = nz;
        vx = nvx; vy = nvy; vz = nvz;
        rx = dx % 2; ry = dy % 2; rz = dz % 2;
        return true;
    }

    public int xQ12() { return x; }
    public int yQ12() { return y; }
    public int zQ12() { return z; }
    public int vxQ12() { return vx; }
    public int vyQ12() { return vy; }
    public int vzQ12() { return vz; }

    private static boolean inside(int value, int limit) {
        return value > -limit && value < limit;
    }
    static long sqrt(long value) {
        long root = 0, bit = 1L << 62;
        while (bit > value) bit >>>= 2;
        while (bit != 0) {
            if (value >= root + bit) {
                value -= root + bit;
                root = (root >>> 1) + bit;
            } else {
                root >>>= 1;
            }
            bit >>>= 2;
        }
        return root;
    }
}
