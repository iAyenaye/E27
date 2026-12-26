import java.io.ByteArrayInputStream;
import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.AlertType;
import javax.microedition.lcdui.Display;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;
import javax.microedition.midlet.MIDlet;

public final class a extends MIDlet {
   public static Display a_c;
   public static b a_c_1;
   private static Thread a_c_2;
   private static final int[] a_c_3 = new int[]{
      9022,
      455,
      9477,
      429,
      9906,
      476,
      10382,
      280,
      10662,
      175,
      10837,
      193,
      11030,
      416,
      11446,
      128,
      11574,
      102,
      11676,
      5173,
      16849,
      125596,
      142445,
      3148,
      145593,
      1427,
      147020,
      916,
      147936,
      3023
   };
   private static final byte[] a_c_4 = new byte[7827];
   private static int a_c_5 = -1;
   private static Player a_c_6;
   private static boolean a_c_7;
   public static a ah;

   public a() {
      a_c = Display.getDisplay(this);
      a_c_1 = new b(this);
      h.a_1(2);
      ah = this;
   }

   public final void startApp() {
      j.a();
      if (k.a(this)) {
         if (!this.ff()) {
            this.ef();
         } else {
            if (a_c_2 == null) {
               a_c.setCurrent(a_c_1);
               (a_c_2 = new Thread(a_c_1)).start();
            }
         }
      }
   }

   public final void pauseApp() {
   }

   public final void destroyApp(boolean var1) {
      a_c_2 = null;
   }

   public static final int a() {
      return a_c_5;
   }

   private static final Player a(int var0, byte[] var1, boolean var2) {
      int var2i;
      if (var2) {
         var2i = 0;
      } else {
         var2i = a_c_3[var0 << 1] - a_c_3[0];
      }

      String var3;
      if (var1[var2i] == 0) {
         var3 = "audio/midi";
      } else {
         var3 = "audio/amr";
      }

      try {
         return Manager.createPlayer(new ByteArrayInputStream(var1, var2i + 1, a_c_3[(var0 << 1) + 1]), var3);
      } catch (Throwable var4) {
         return null;
      }
   }

   public static final void a_1() {
      try {
         int var0 = 0;

         for (int var1 = 0; var1 != 10; var1++) {
            int var2 = var1 << 1;
            int var3 = a_c_3[var2 + 1];
            System.arraycopy(b.a(a_c_3[var2], var3), 0, a_c_4, var0, var3);
            var0 += var3;
         }
      } catch (Throwable var4) {
      }
   }

   public static final void a(int var0, boolean var1) {
      if (b.b_c_2[6] == 1 && (f.w_c_2 == -1 || !f.a_c_3)) {
         if ((a_c_5 != 10 || var0 == 11) && a_c_5 != 9 && a_c_5 != 11 || a_c_6 == null || a_c_6.getState() != 400) {
            if (!a_c_7) {
               a_c_7 = true;

               try {
                  if (a_c_5 != -1 && a_c_6 != null) {
                     a_c_6.close();
                     a_c_6 = null;
                  }

                  if (var0 >= 10) {
                     b.a("/0");
                     b.a_1(a_c_3[var0 << 1], a_c_3[(var0 << 1) + 1]);
                     a_c_6 = a(var0, b.a_c_9, true);
                     b.b();
                  } else {
                     a_c_6 = a(var0, a_c_4, false);
                  }

                  a_c_6.realize();
                  a_c_6.prefetch();
                  if (!var1) {
                     a_c_6.setLoopCount(1);
                  } else {
                     a_c_6.setLoopCount(-1);
                  }

                  a_c_5 = var0;
                  a_c_6.start();
                  VolumeControl var3;
                  if ((var3 = (VolumeControl)a_c_6.getControl("VolumeControl")) != null) {
                     var3.setLevel(50);
                  }
               } catch (Throwable var2) {
               }

               a_c_7 = false;
            }
         }
      }
   }

   public static final void a(int var0) {
      a(var0, false);
   }

   public static final void b() {
      if (b.b_c_2[6] == 1 && a_c_5 >= 10) {
         if (null == a_c_6) {
            a(a_c_5, false);
         } else {
            try {
               if (400 != a_c_6.getState()) {
                  a_c_6.start();
               }
            } catch (Throwable var0) {
            }
         }
      }
   }

   public static final void c() {
      if (a_c_5 >= 0) {
         if (a_c_5 >= 10 && (a_c_6 == null || 400 != a_c_6.getState())) {
            a_c_5 = -1;
         }

         if (a_c_6 != null && a_c_6.getState() != 0) {
            a_c_6.close();
            a_c_6 = null;
         }
      }
   }

   public boolean ff() {
      String var1 = j.b(74);
      String var2 = j.b(89);
      String var3 = this.getAppProperty(j.b(177));
      String var4 = this.getAppProperty(j.b(189));
      String var5 = this.getAppProperty(j.b(203));
      if (var3 == null || var4 == null || var5 == null) {
         return false;
      } else if (!var1.equals(var3)) {
         return false;
      } else {
         return !var2.equals(var4) ? false : var5.indexOf(var1) >= 0;
      }
   }

   public void ef() {
      String var1 = j.b(112);
      String var2 = j.b(118);
      Alert var3 = new Alert(var1, var2, null, AlertType.ERROR);
      var3.setTimeout(-2);
      Display.getDisplay(this).setCurrent(var3);
   }
}
