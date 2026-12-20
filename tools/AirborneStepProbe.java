import java.lang.reflect.Field;
import java.util.Random;

/** Standalone model comparison: no MIDlet startup, renderer, game patch, or generated frames. */
public final class AirborneStepProbe {
  private static final int TRIALS = 1200, TICKS = 8;
  private static final int COLLISION_HEIGHT = 468;
  private static final double HALF = 0.5; // 31 ms of the stock nominal 62 ms tick
  private static final int GRAVITY = 10, DRAG = 6;

  private static final class Ball {
    double x, y, z, vx, vy, vz;
    Ball(int x, int y, int z, int vx, int vy, int vz) {
      this.x=x; this.y=y; this.z=z; this.vx=vx; this.vy=vy; this.vz=vz;
    }
    void halfStep() {
      // Integrate from current state, not between rendered or simulated endpoints.
      x += vx*HALF; y += vy*HALF; z += vz*HALF;
      if (Math.abs(x) >= 7000 || Math.abs(y) >= 7000 || z <= COLLISION_HEIGHT)
        throw new IllegalStateException("Outside isolated airborne domain");
      vz -= GRAVITY*HALF;
      double speed = Math.sqrt(vx*vx + vy*vy + vz*vz);
      double scale = speed <= DRAG*HALF ? 0 : 1 - DRAG*HALF/speed;
      vx *= scale; vy *= scale; vz *= scale;
    }
  }

  // Independent translation of the stock unowned, zero-spin, airborne branch.
  private static void stockStep(int[] s) {
    s[0]+=s[3]; s[1]+=s[4]; s[2]+=s[5];
    if (Math.abs(s[0]) >= 7000 || Math.abs(s[1]) >= 7000 || s[2] <= COLLISION_HEIGHT)
      throw new IllegalStateException("Outside isolated airborne domain");
    s[5]-=GRAVITY;
    int speed = norm(s);
    if (speed <= DRAG) { s[3]=s[4]=s[5]=0; return; }
    for (int i=3;i<6;i++) s[i]-=s[i]*DRAG/speed;
    int reducedSpeed = norm(s);
    if (reducedSpeed != 0)
      for (int i=3;i<6;i++) s[i]=(speed-DRAG)*s[i]/reducedSpeed;
  }

  private static int norm(int[] s) {
    return (int)Math.sqrt(s[3]*s[3]+s[4]*s[4]+s[5]*s[5]);
  }

  public static void main(String[] args) throws Exception {
    // Exercise only the original e.c() physics unit on controlled airborne test states.
    Class<?> e = Class.forName("e");
    var update = e.getMethod("c");
    Field[] fields = new Field[6];
    String names = "abchij";
    for (int i=0;i<fields.length;i++) fields[i]=e.getField(names.substring(i,i+1));
    var random = new Random(27);
    double maxOne=0, maxEight=0, totalEight=0;
    for (int trial=0;trial<TRIALS;trial++) {
      int[] s = {0,0,6000,random.nextInt(1001)-500,random.nextInt(1001)-500,random.nextInt(501)-250};
      Ball candidate = new Ball(s[0],s[1],s[2],s[3],s[4],s[5]);
      for (int i=0;i<fields.length;i++) fields[i].setInt(null,s[i]);
      for (int tick=1;tick<=TICKS;tick++) {
        update.invoke(null);
        stockStep(s);
        for (int i=0;i<fields.length;i++) {
          int actual = fields[i].getInt(null);
          if (actual != s[i]) throw new AssertionError("Stock mismatch: trial="+trial+" tick="+tick+" field="+fields[i].getName()+" actual="+actual+" expected="+s[i]);
        }
        candidate.halfStep(); candidate.halfStep();
        double error = Math.hypot(Math.hypot(candidate.x-s[0],candidate.y-s[1]),candidate.z-s[2]);
        if (tick==1) maxOne=Math.max(maxOne,error);
        if (tick==TICKS) { maxEight=Math.max(maxEight,error); totalEight+=error; }
      }
    }
    System.out.printf(java.util.Locale.ROOT,"Stock oracle matched %d transitions. Two half-steps: max error after 62 ms %.2f; after 496 ms mean %.2f, max %.2f (engine units).%n", TRIALS*TICKS,maxOne,totalEight/TRIALS,maxEight);
  }
}
