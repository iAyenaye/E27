import java.io.PrintWriter;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/** Isolated CP15 experiment. Never starts the MIDlet or changes the stock JAR. */
public final class Checkpoint15Ball {
    static final int Q = 4096, FLOOR = 36, FRICTION = 10, RESTITUTION = 135, TICKS = 50, MS = 62;
    static final int[] RATES = {2,3,4};
    static final String[] FIXTURE = {"roll", "slow_roll", "bounce"};
    static final int[][] SEED = {{0,0,36,40,30,0}, {0,0,36,5,0,0}, {0,0,80,20,15,-64}};
    // Acceptance criteria fixed before the comparison (units per stock tick for velocity).
    static final double POS_MAX=2, VEL_MAX=2, END_XY_MAX=2, EVENT_MS=31, REST_MS=62;

    record Event(String kind, double ms, double floorChordMs, double x, double y, double vzAfter) {}
    static final class Trace {
        final String model;
        final int n;
        final List<Event> events = new ArrayList<>();
        final List<Long[]> states = new ArrayList<>();
        double rest = Double.NaN;
        boolean sane = true;
        Trace(String model, int n) { this.model=model; this.n=n; }
        void add(long[] s) {
            if (s[2] < FLOOR*Q) sane=false;
            Long[] row = Arrays.stream(s).boxed().toArray(Long[]::new);
            if (!Double.isNaN(rest) && !rowEquals(states.getLast(), row)) sane=false;
            if (Double.isNaN(rest) && s[2]==FLOOR*Q && s[3]==0 && s[4]==0 && s[5]==0)
                rest = MS * states.size() / (double)n;
            states.add(row);
        }
        static boolean rowEquals(Long[] a, Long[] b) { return Arrays.equals(a,b); }
    }
    static final class Stock {
        final Field[] axes = new Field[6];
        final Field owner, spin1, spin2, players, friction, restitution;
        final Object noPlayers;
        final Method step;
        Stock() throws Exception {
            // CP15 initialization only; do not touch startup checks or launch the game.
            Class<?> ball=Class.forName("e"), pitch=Class.forName("f"), player=Class.forName("c");
            noPlayers=Array.newInstance(player,0);
            players=field(pitch,"b",noPlayers.getClass()); owner=field(ball,"a",player);
            spin1=field(ball,"n",int.class); spin2=field(ball,"o",int.class);
            friction=field(pitch,"k",int.class); restitution=field(pitch,"l",int.class);
            String[] names={"a","b","c","h","i","j"};
            for(int i=0;i<axes.length;i++) axes[i]=field(ball,names[i],int.class);
            step=ball.getDeclaredMethod("c");
        }
        static Field field(Class<?> c,String n,Class<?> t) throws Exception {
            for(Field f:c.getDeclaredFields()) if(f.getName().equals(n)&&f.getType()==t) {
                f.setAccessible(true); return f;
            }
            throw new NoSuchFieldException(c+"."+n+":"+t);
        }
        int[] snap() throws Exception {
            int[] s=new int[6];
            for(int i=0;i<6;i++) s[i]=axes[i].getInt(null);
            return s;
        }
        Trace run(int[] seed) throws Exception {
            players.set(null,noPlayers); owner.set(null,null);
            spin1.setInt(null,0); spin2.setInt(null,0);
            friction.setInt(null,FRICTION); restitution.setInt(null,RESTITUTION);
            for(int i=0;i<6;i++) axes[i].setInt(null,seed[i]);
            Trace t=new Trace("stock_class",1);
            int[] s=snap(); t.add(toQ(s));
            for(int k=0;k<TICKS;k++) {
                step.invoke(null); int[] b=snap();
                observeTick(t,k,s,b); t.add(toQ(b)); s=b;
            }
            return t;
        }
    }
    static long[] toQ(int[] s) { return Arrays.stream(s).mapToLong(v->(long)v*Q).toArray(); }
    static long q(double x) { return Math.round(x*Q); } // nearest Q12, ties toward +infinity
    static double units(long x) { return x/(double)Q; }
    static void observeTick(Trace t, int k, int[] s, int[] b) {
        if(s[5]<0 && b[2]==FLOOR) {
            double chord=(s[2]-FLOOR)/-(double)s[5];
            if(chord<0 || chord>1) throw new AssertionError("not a free floor crossing");
            t.events.add(new Event(b[5]>0?"bounce":"land",MS*(k+1),MS*(k+chord),b[0],b[1],b[5]));
        }
    }
    static int norm(int... a) {
        long sum=0; for(int v:a) sum+=(long)v*v;
        return (int)Math.sqrt(sum); // positive fixture range, verified against stock at every tick
    }
    static int[] isolatedTick(int[] s) {
        int x=s[0]+s[3], y=s[1]+s[4], z=s[2]+s[5], vx=s[3], vy=s[4], vz=s[5];
        if(z>FLOOR) {
            vz-=10;
            int speed=norm(vx,vy,vz);
            if(speed>6) {
                vx-=vx*6/speed; vy-=vy*6/speed; vz-=vz*6/speed;
                int after=norm(vx,vy,vz);
                if(after!=0) { vx=(speed-6)*vx/after; vy=(speed-6)*vy/after; vz=(speed-6)*vz/after; }
            } else vx=vy=vz=0;
        } else {
            z=FLOOR; vz=-(vz*RESTITUTION)>>8;
            if(vz<10) vz=0;
            int speed=norm(vx,vy);
            if(speed>FRICTION) { vx-=vx*FRICTION/speed; vy-=vy*FRICTION/speed; }
            else vx=vy=0;
        }
        return new int[]{x,y,z,vx,vy,vz};
    }
    static Trace split(int[] seed,int n) {
        Trace t=new Trace("stock_split_control",n);
        int[] s=seed.clone(); t.add(toQ(s));
        for(int k=0;k<TICKS;k++) {
            // Advance from the current stock state; no future sample needed. This is drift-only
            // between integer stock impulses; clamp the displayed height without bouncing early.
            for(int j=1;j<n;j++) t.add(new long[]{q(s[0]+s[3]*(j/(double)n)),
                q(s[1]+s[4]*(j/(double)n)),q(Math.max(FLOOR,s[2]+s[5]*(j/(double)n))),
                q(s[3]),q(s[4]),q(s[5])});
            int[] b=isolatedTick(s); observeTick(t,k,s,b); t.add(toQ(b)); s=b;
        }
        return t;
    }
    static final int GROUND_LINEAR=0, GROUND_ROOT=1, AIR=2;
    static final class Swept {
        long[] p;
        // Position carry is kept below half a Q12 LSB. Velocity commits round each segment.
        final double[] carry=new double[3];
        int mode;
        double k, gravity;
        final Trace trace;
        Swept(int[] seed,int n) { p=toQ(seed); trace=new Trace("swept_root_q12",n); }
        void anchor() {
            double vx=units(p[3]), vy=units(p[4]), vz=units(p[5]);
            if(p[2]==FLOOR*Q && carry[2]==0 && p[5]==0) {
                double speed=Math.hypot(vx,vy);
                mode=speed>FRICTION?GROUND_ROOT:GROUND_LINEAR;
                if(mode==GROUND_ROOT) k=-Math.log1p(-FRICTION/speed);
                gravity=0;
            } else {
                mode=AIR;
                double ref=Math.hypot(Math.hypot(vx,vy),vz-10);
                double gain=ref>6?Math.max(1.0/256,1-6/ref):1.0/256;
                k=-Math.log(gain);
                gravity=10*gain/a(1); // ensures v_z(1)=gain*(v_z(0)-10) absent a collision
            }
        }
        double a(double dt) { return k<1e-12?dt:-Math.expm1(-k*dt)/k; }
        double cz(double dt) {
            double at=a(dt), second=Math.abs(k*dt)<1e-5
                    ? dt*dt*(0.5-k*dt/6+k*k*dt*dt/24) : (dt-at)/k;
            return units(p[2])+carry[2]+units(p[5])*at-gravity*second;
        }
        void move(int axis,double delta) {
            double exact=carry[axis]+delta; long step=q(exact);
            p[axis]+=step; carry[axis]=exact-units(step);
        }
        void rooted(double dt) {
            double at=a(dt), g=Math.exp(-k*dt); // full-interval gain raised to dt (1/n on a full substep)
            double z=cz(dt);
            move(0,units(p[3])*at); move(1,units(p[4])*at);
            if(mode==AIR) { p[2]=q(z); carry[2]=z-units(p[2]); }
            p[3]=q(units(p[3])*g); p[4]=q(units(p[4])*g);
            if(mode==AIR) p[5]=q(units(p[5])*g-gravity*at);
        }
        void groundLinear(double dt) {
            double vx=units(p[3]), vy=units(p[4]), speed=Math.hypot(vx,vy);
            if(speed==0) return;
            double span=Math.min(dt,speed/FRICTION), gain=Math.max(0,1-FRICTION*span/speed);
            double area=span*(1+gain)*0.5;
            move(0,vx*area); move(1,vy*area);
            p[3]=q(vx*gain); p[4]=q(vy*gain);
        }
        void impact(double ms) {
            p[2]=FLOOR*Q; carry[2]=0;
            // Stock-style whole-unit Q8 restitution on the velocity at contact, not entry velocity.
            long up=Math.floorDiv(-p[5]*RESTITUTION,256L*Q);
            p[5]=up>=10?up*Q:0;
            double speed=Math.hypot(units(p[3]),units(p[4]));
            double gain=speed>FRICTION?1-FRICTION/speed:0;
            p[3]=Math.round(p[3]*gain); p[4]=Math.round(p[4]*gain);
            trace.events.add(new Event(p[5]>0?"bounce":"land",ms,Double.NaN,
                    units(p[0])+carry[0], units(p[1])+carry[1],units(p[5])));
            anchor();
        }
        void step(int index) {
            int n=trace.n;
            if(index%n==0) anchor();
            double rest=1.0/n, spent=0;
            for(int i=0;i<8;i++) {
                if(mode==GROUND_LINEAR) { groundLinear(rest); return; }
                if(mode==GROUND_ROOT || cz(rest)>FLOOR) { rooted(rest); return; }
                double lo=0, hi=rest;
                // A concave rise/fall can have two roots; with a valid initial state and
                // an endpoint at/below floor, this bracket locates the descending root.
                for(int j=0;j<50;j++) {
                    double m=(lo+hi)*0.5;
                    if(cz(m)>FLOOR) lo=m; else hi=m;
                }
                rooted(hi); spent+=hi;
                impact(MS*(index/(double)n+spent));
                rest-=hi;
                if(rest<=1e-13) return;
            }
            throw new AssertionError("contact iteration cap");
        }
        Trace run() {
            trace.add(p);
            for(int i=0;i<TICKS*trace.n;i++) { step(i); trace.add(p); }
            return trace;
        }
    }
    static String number(double v) { return Double.isFinite(v)?String.format(Locale.ROOT,"%.9f",v):""; }
    static void dump(String name,Trace t,PrintWriter tr,PrintWriter ev) {
        for(int i=0;i<t.states.size();i++) {
            tr.printf("%s,%s,%d,%d,%d,%d",name,t.model,t.n,i,MS*i,t.n);
            for(long v:t.states.get(i)) tr.printf(",%d",v);
            tr.println();
        }
        for(int i=0;i<t.events.size();i++) {
            Event e=t.events.get(i);
            ev.printf("%s,%s,%d,%d,%s,%s,%s,%s,%s,%s%n",name,t.model,t.n,i+1,e.kind,
                    number(e.ms),number(e.floorChordMs),number(e.x),number(e.y),number(e.vzAfter));
        }
    }
    static void compare(String name,Trace stock,Trace t,PrintWriter out,boolean exact) {
        double pos=0, vel=0, end=0, eventErr=0;
        boolean eventMatch=stock.events.size()==t.events.size();
        for(int j=0;j<stock.states.size();j++) {
            Long[] a=stock.states.get(j), b=t.states.get(j*t.n);
            for(int i=0;i<6;i++) {
                double d=Math.abs(units(a[i]-b[i]));
                if(i<3) pos=Math.max(pos,d); else vel=Math.max(vel,d);
            }
            if(j==TICKS) end=Math.hypot(units(a[0]-b[0]),units(a[1]-b[1]));
        }
        for(int i=0;i<Math.min(stock.events.size(),t.events.size());i++) {
            Event a=stock.events.get(i), b=t.events.get(i);
            eventMatch &= a.kind.equals(b.kind);
            eventErr=Math.max(eventErr,Math.abs(a.ms-b.ms));
        }
        if(!eventMatch) eventErr=Double.NaN;
        double restErr=Math.abs(stock.rest-t.rest);
        boolean pass=pos<=POS_MAX && vel<=VEL_MAX && end<=END_XY_MAX && eventMatch && eventErr<=EVENT_MS
            && restErr<=REST_MS && stock.sane && t.sane;
        if(exact && (!pass || pos!=0 || vel!=0 || eventErr!=0 || restErr!=0))
            throw new AssertionError("split disagreed with stock: "+name+" at "+t.n);
        Long[] s=t.states.getLast();
        out.printf("%s,%s,%d,%s,%s,%s,%s,%s,%s,%d,%b,%s,%s,%b,%b%n",name,t.model,t.n,
            number(units(s[0])),number(units(s[1])),number(units(s[2])),number(pos),number(vel),number(end),
            t.events.size(),eventMatch,number(eventErr),number(t.rest),t.sane,pass);
    }
    public static void main(String[] args) throws Exception {
        if(args.length!=1) throw new IllegalArgumentException("Supply an output directory.");
        Path out=Path.of(args[0]); Files.createDirectories(out);
        try(PrintWriter tr=new PrintWriter(Files.newBufferedWriter(out.resolve("cp15-trajectories.csv")));
            PrintWriter ev=new PrintWriter(Files.newBufferedWriter(out.resolve("cp15-contacts.csv")));
            PrintWriter sum=new PrintWriter(Files.newBufferedWriter(out.resolve("cp15-summary.csv")))) {
            tr.println("fixture,model,multiplier,step,t_ms_num,t_ms_den,x_q12,y_q12,z_q12,vx_q12,vy_q12,vz_q12");
            ev.println("fixture,model,multiplier,contact,kind,event_ms,stock_chord_ms,x,y,vz_after");
            sum.println("fixture,model,multiplier,end_x,end_y,end_z,max_pos_axis_error,max_vel_axis_error,end_xy_error,contact_count,ordered_contact_match,max_contact_error_ms,first_rest_sample_ms,invariants_pass,gate_pass");
            Stock oracle=new Stock();
            for(int i=0;i<SEED.length;i++) {
                String name=FIXTURE[i]; Trace stock=oracle.run(SEED[i]);
                dump(name,stock,tr,ev); compare(name,stock,stock,sum,true);
                for(int n:RATES) {
                    Trace s=split(SEED[i],n), r=new Swept(SEED[i],n).run();
                    dump(name,s,tr,ev); compare(name,stock,s,sum,true);
                    dump(name,r,tr,ev); compare(name,stock,r,sum,false);
                }
            }
            if(tr.checkError()||ev.checkError()||sum.checkError()) throw new AssertionError("CSV write failed");
        }
    }
}
