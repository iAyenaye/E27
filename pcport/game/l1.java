public class l1 {
   static int[] c_c = new int[22];
   static boolean[] f_c = new boolean[22];

   public static int a(int var0, int var1, int var2, int var3) {
      if (f_c[var0]) {
         return (var2 - 1) * var1;
      } else {
         c_c[var0]++;
         int var4 = c_c[var0] / var3;
         if (var4 >= var2 - 1) {
            f_c[var0] = true;
            var4 = var2 - 1;
         }

         return var4 * var1;
      }
   }

   public static void b(int var0) {
      c_c[var0] = 0;
      f_c[var0] = false;
   }
}
