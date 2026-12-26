import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class n {
   static long lT;
   static final int DELAY = 20;
   static Image zm;
   static int s;
   static int x;
   static int y;
   static boolean mv;

   public static void a(int var0, int var1) {
      s = 138;
      x = (var0 - s) / 2;
      y = (var1 - s) / 2;
      mv = false;
      zm = f.a1;
      lT = System.currentTimeMillis();
   }

   public static void c() {
      long var0 = System.currentTimeMillis();
      if (var0 - lT >= 20) {
         if (!f.a_c_3) {
            if (!mv) {
               s += 50;
               if (s >= 300) {
                  s = 300;
                  mv = true;
               }

               x = (352 - s) / 2;
               y = (416 - s) / 2;
               zm = nn.sc(f.a1, s, s);
            } else {
               x += 18;
            }
         }

         lT = var0;
      }
   }

   public static void b(Graphics var0) {
      if (zm != null) {
         var0.drawImage(zm, x, y, 20);
      }
   }
}
