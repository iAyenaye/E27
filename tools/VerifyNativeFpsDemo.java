import java.io.File;
import java.awt.image.BufferedImage;
import java.util.concurrent.atomic.AtomicInteger;
import org.recompile.mobile.Mobile;
import org.recompile.mobile.MobilePlatform;
public class VerifyNativeFpsDemo {
    public static void main(String[] args) throws Exception {
        final MobilePlatform p = new MobilePlatform(240,320);
        Mobile.setPlatform(p);
        final AtomicInteger last = new AtomicInteger(), distinct = new AtomicInteger(), repeats = new AtomicInteger();
        p.setPainter(new Runnable() { public void run() {
            BufferedImage lcd = p.getLCD();
            int id=0;
            for (int i=0; i<20; i++) {
                int rgb=lcd.getRGB(3+i*4,3)&0xFFFFFF;
                if (rgb==0xFFD044) id |= 1<<i;
                else if (rgb!=0x223344) return;
            }
            if (id>0) { if (last.getAndSet(id)!=id) distinct.incrementAndGet(); else repeats.incrementAndGet(); }
        }});
        if(!p.loadJar(new File(args[0]).toURI().toString())) System.exit(2);
        p.runJar();
        Thread.sleep(1000);
        long start=System.nanoTime(); int first=distinct.get(), firstId=last.get();
        Thread.sleep(6000);
        double elapsed=(System.nanoTime()-start)/1e9;
        int count=distinct.get()-first, steps=last.get()-firstId;
        System.out.printf("%.2fs: %d stepped, %d distinct present IDs, %.2f distinct presents/s; repeated presents (whole launch): %d%n",elapsed,steps,count,count/elapsed,repeats.get());
        System.exit(count/elapsed >= 28 && count/elapsed <= 33 && Math.abs(steps-count) <= 2 ? 0 : 3);
    }
}
