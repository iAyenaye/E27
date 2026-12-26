public class qq {
   private static long lastUpdateTime = 0L;
   public static int index = f.index;
   private static int maxIndex = f.maxIndex;
   private static boolean[] affiches = new boolean[22];
   public static int index2 = 0;
   private static long lut;
   private static boolean[] affiches2 = new boolean[11];
   public static int maxIndex2 = 11;

   public static void a(int var0) {
      long var2 = System.currentTimeMillis();
      if (var2 - lastUpdateTime >= 1000L && index < maxIndex) {
         affiches[index] = true;
         lastUpdateTime = var2;
         index++;
      }

      int var4 = var0;
      int var5 = 107;

      for (int var6 = 98; var4 < maxIndex; var4++) {
         if (affiches[var4]) {
            int var10002 = var6;
            var6 += 19;
            b.c(f.b_c_6[var4].g_c, 10, var10002);
            var10002 = var5;
            var5 += 19;
            b(f.b_c_6[var4].a_c_4, 57, var10002, 6);
         }
      }
   }

   public static void b(String var0, int var1, int var2, int var3) {
      b.a(var0, var1, var2, var3);
   }

   public static void c(int var0, int var1) {
      index = var0;
      maxIndex = var1;
      lastUpdateTime = System.currentTimeMillis();

      for (int var2 = 0; var2 < affiches.length; var2++) {
         affiches[var2] = false;
      }
   }

   public static void d(int var0) {
      long var2 = System.currentTimeMillis();
      if (var2 - lut >= 1000L && index2 < maxIndex2) {
         affiches2[index2] = true;
         lut = var2;
         index2++;
         l1.b(index2 - 1);
      }

      for (int var4 = 0; var4 < 11; var4++) {
         if (affiches2[var4]) {
            f.f8[var4] = l1.a(var4, 8, 4, 1);
            f.f6 = index2;
            f.b(var0, 271, 140, 0, false);
         }
      }
   }

   public static void e(int var0, int var1) {
      index2 = var0;
      maxIndex2 = var1;
      lut = System.currentTimeMillis();

      for (int var2 = 0; var2 < affiches2.length; var2++) {
         affiches2[var2] = false;
      }
   }
}
