public final class h {
   private static final short[] a_c = new short[]{
      0,
      6,
      13,
      19,
      25,
      31,
      38,
      44,
      50,
      56,
      62,
      68,
      74,
      80,
      86,
      92,
      98,
      104,
      109,
      115,
      121,
      126,
      132,
      137,
      142,
      147,
      152,
      157,
      162,
      167,
      172,
      177,
      181,
      185,
      190,
      194,
      198,
      202,
      206,
      209,
      213,
      216,
      220,
      223,
      226,
      229,
      231,
      234,
      237,
      239,
      241,
      243,
      245,
      247,
      248,
      250,
      251,
      252,
      253,
      254,
      255,
      255,
      256,
      256,
      256,
      256,
      256,
      255,
      255,
      254,
      253,
      252,
      251,
      250,
      248,
      247,
      245,
      243,
      241,
      239,
      237,
      234,
      231,
      229,
      226,
      223,
      220,
      216,
      213,
      209,
      206,
      202,
      198,
      194,
      190,
      185,
      181,
      177,
      172,
      167,
      162,
      157,
      152,
      147,
      142,
      137,
      132,
      126,
      121,
      115,
      109,
      104,
      98,
      92,
      86,
      80,
      74,
      68,
      62,
      56,
      50,
      44,
      38,
      31,
      25,
      19,
      13,
      6,
      0,
      -6,
      -13,
      -19,
      -25,
      -31,
      -38,
      -44,
      -50,
      -56,
      -62,
      -68,
      -74,
      -80,
      -86,
      -92,
      -98,
      -104,
      -109,
      -115,
      -121,
      -126,
      -132,
      -137,
      -142,
      -147,
      -152,
      -157,
      -162,
      -167,
      -172,
      -177,
      -181,
      -185,
      -190,
      -194,
      -198,
      -202,
      -206,
      -209,
      -213,
      -216,
      -220,
      -223,
      -226,
      -229,
      -231,
      -234,
      -237,
      -239,
      -241,
      -243,
      -245,
      -247,
      -248,
      -250,
      -251,
      -252,
      -253,
      -254,
      -255,
      -255,
      -256,
      -256,
      -256,
      -256,
      -256,
      -255,
      -255,
      -254,
      -253,
      -252,
      -251,
      -250,
      -248,
      -247,
      -245,
      -243,
      -241,
      -239,
      -237,
      -234,
      -231,
      -229,
      -226,
      -223,
      -220,
      -216,
      -213,
      -209,
      -206,
      -202,
      -198,
      -194,
      -190,
      -185,
      -181,
      -177,
      -172,
      -167,
      -162,
      -157,
      -152,
      -147,
      -142,
      -137,
      -132,
      -126,
      -121,
      -115,
      -109,
      -104,
      -98,
      -92,
      -86,
      -80,
      -74,
      -68,
      -62,
      -56,
      -50,
      -44,
      -38,
      -31,
      -25,
      -19,
      -13,
      -6
   };
   private static long[] a_c_1;

   public static final int a(int var0) {
      return var0 >= 0 ? var0 : -var0;
   }

   public static final int a(int var0, int var1) {
      return var0 >= var1 ? var0 : var1;
   }

   public static final int b(int var0, int var1) {
      return var0 < var1 ? var0 : var1;
   }

   public static final void a_1(int var0) {
      a_c_1 = new long[100];
      long var1 = System.currentTimeMillis();

      while (var0-- > 0) {
         a_c_1[var0] = var1++;
      }
   }

   public static final void a(long var0) {
      a_c_1[0] = var0;
   }

   public static final int c(int var0, int var1) {
      long var2 = a_c_1[var0] * 25214903917L + 11L & 281474976710655L;
      a_c_1[var0] = var2;
      return (int)(var2 >>> 17) % var1;
   }

   public static final int b(int var0) {
      var0 &= 255;
      return a_c[var0];
   }

   public static final int c(int var0) {
      var0 = var0 + 64 & 0xFF;
      return a_c[var0];
   }

   public static final int d(int var0) {
      int var2 = 0;
      int var3 = 32;
      int var4 = 64;
      boolean var1;
      if (var0 > 0) {
         var1 = false;
      } else {
         var0 = -var0;
         var1 = true;
      }

      do {
         if (a_c[var3] >= var0) {
            var4 = var3;
         } else {
            var2 = var3;
         }
      } while ((var3 = var2 + var4 >> 1) != var2);

      return var1 ? 256 - var3 : var3;
   }

   public static final int d(int var0, int var1) {
      int var2;
      if ((var2 = f(var0, var1)) == 0) {
         return 0;
      } else {
         var1 = d((var1 << 9) / var2 + 1 >> 1);
         return var0 >= 0 ? var1 : 128 - var1;
      }
   }

   public static final int e(int var0, int var1) {
      short var2;
      int var3;
      if (var1 > 0 ^ var0 > 0) {
         if (var1 > 0) {
            var2 = 96;
         } else {
            var2 = 224;
         }

         var3 = var0 + var1;
         var0 -= var1;
      } else {
         if (var1 > 0) {
            var2 = 32;
         } else {
            var2 = 160;
         }

         var3 = var1 - var0;
         var0 = var1 + var0;
      }

      return var0 == 0 ? var2 : var2 + (var3 << 5) / var0 & 0xFF;
   }

   public static final int e(int var0) {
      int var2;
      if (var0 >= 1073741824) {
         var0 -= 1073741824;
         var2 = 65536;
      } else {
         var2 = 0;
      }

      int var1 = (var2 | 16384) << 14;
      if (var0 >= var1) {
         var0 -= var1;
         var2 |= 32768;
      }

      var1 = (var2 | 8192) << 13;
      if (var0 >= var1) {
         var0 -= var1;
         var2 |= 16384;
      }

      var1 = (var2 | 4096) << 12;
      if (var0 >= var1) {
         var0 -= var1;
         var2 |= 8192;
      }

      var1 = (var2 | 2048) << 11;
      if (var0 >= var1) {
         var0 -= var1;
         var2 |= 4096;
      }

      var1 = (var2 | 1024) << 10;
      if (var0 >= var1) {
         var0 -= var1;
         var2 |= 2048;
      }

      var1 = (var2 | 512) << 9;
      if (var0 >= var1) {
         var0 -= var1;
         var2 |= 1024;
      }

      var1 = (var2 | 256) << 8;
      if (var0 >= var1) {
         var0 -= var1;
         var2 |= 512;
      }

      var1 = (var2 | 128) << 7;
      if (var0 >= var1) {
         var0 -= var1;
         var2 |= 256;
      }

      var1 = (var2 | 64) << 6;
      if (var0 >= var1) {
         var0 -= var1;
         var2 |= 128;
      }

      var1 = (var2 | 32) << 5;
      if (var0 >= var1) {
         var0 -= var1;
         var2 |= 64;
      }

      var1 = (var2 | 16) << 4;
      if (var0 >= var1) {
         var0 -= var1;
         var2 |= 32;
      }

      var1 = (var2 | 8) << 3;
      if (var0 >= var1) {
         var0 -= var1;
         var2 |= 16;
      }

      var1 = (var2 | 4) << 2;
      if (var0 >= var1) {
         var0 -= var1;
         var2 |= 8;
      }

      var1 = (var2 | 2) << 1;
      if (var0 >= var1) {
         var0 -= var1;
         var2 |= 4;
      }

      if (var0 >= (var2 | 1)) {
         var2 |= 2;
      }

      return var2 >> 1;
   }

   public static final long a_1(long var0) {
      int var2 = 0;

      for (long var3 = var0; var3 > 3L; var2++) {
         var3 >>= 2;
      }

      long var7;
      for (var7 = 0L; var2 >= 0; var2--) {
         long var5 = (var7 | 1 << var2) << var2;
         if (var0 >= var5) {
            var0 -= var5;
            var7 |= 2 << var2;
         }
      }

      return var7 >> 1;
   }

   public static final int f(int var0, int var1) {
      return e(var0 * var0 + var1 * var1);
   }

   public static final int a(int var0, int var1, int var2) {
      return e(var0 * var0 + var1 * var1 + var2 * var2);
   }

   public static final int g(int var0, int var1) {
      if (var0 < 0) {
         var0 = -var0;
      }

      if (var1 < 0) {
         var1 = -var1;
      }

      return var0 > var1 ? var0 : var1;
   }

   public static final int h(int var0, int var1) {
      if (var0 < 0) {
         var0 = -var0;
      }

      if (var1 < 0) {
         var1 = -var1;
      }

      return var0 > var1 ? var0 * 123 + var1 * 51 >> 7 : var1 * 123 + var0 * 51 >> 7;
   }

   public static final int b(int var0, int var1, int var2) {
      if (var0 < 0) {
         var0 = -var0;
      }

      if (var1 < 0) {
         var1 = -var1;
      }

      if (var2 < 0) {
         var2 = -var2;
      }

      if (var0 > var1) {
         var0 = var0 * 123 + var1 * 51 >> 7;
      } else {
         var0 = var1 * 123 + var0 * 51 >> 7;
      }

      return var2 > var0 ? var2 * 123 + var0 * 51 >> 7 : var0 * 123 + var2 * 51 >> 7;
   }

   public static final boolean a(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int var8 = var3 - var1;
      int var9 = var0 - var2;
      int var10 = var8 * var0 + var9 * var1;
      int var11;
      if ((var11 = var8 * var4 + var9 * var5 - var10) != 0 && (var8 = var8 * var6 + var9 * var7 - var10) != 0 && var11 < 0 ^ var8 > 0) {
         return false;
      } else {
         var8 = var7 - var5;
         var9 = var4 - var6;
         var10 = var8 * var4 + var9 * var5;
         int var14;
         return (var11 = var8 * var0 + var9 * var1 - var10) == 0 || (var14 = var8 * var2 + var9 * var3 - var10) == 0 || !(var11 < 0 ^ var14 > 0);
      }
   }

   public static final boolean b(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      var4 = var6 * (var1 - var5) - var7 * (var0 - var4);
      var0 = var7 * (var2 - var0) - var6 * (var3 - var1);
      return (var4 & -2147483648) == (var0 & -2147483648) && a(var4) < a(var0);
   }

   public static final boolean a(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      var0 = var4 - var2;
      var6 = var3 - var5;
      var2 = 13440 - var2;
      var3 = var1 - var3;
      if (var0 == 0 && var6 == 0) {
         return h(var2, var3) < 62;
      } else {
         return var0 * var2 < var6 * var3 || var0 * (13440 - var4) > var6 * (var1 - var5) ? false : a(var0 * var3 + var6 * var2) < 62 * h(var0, var6);
      }
   }

   public static final boolean a(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      var0 -= var3;
      var1 -= var4;
      var2 -= var5;
      var3 -= var6;
      var4 -= var7;
      var5 -= var8;
      var6 = var0 * var0 + var1 * var1 + var2 * var2 >> 8;
      var7 = var3 * var3 + var4 * var4 + var5 * var5 >> 8;
      var0 = var0 * var3 + var1 * var4 + var2 * var5 >> 8;
      return var7 * var6 - var0 * var0 < var6 * (var9 * var9 >> 8);
   }

   public static final int[] a_1(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      var2 -= var0;
      var3 -= var1;
      var6 -= var4;
      var7 -= var5;
      int var8 = var2 * var7 >> 8;
      int var9;
      int var10 = (var9 = var6 * var3 >> 8) - var8;
      int[] var11 = new int[2];
      if (var10 != 0) {
         var11[0] = (var9 * var0 - var8 * var4 + (var2 * var6 >> 8) * (var5 - var1)) / var10;
         var11[1] = (var9 * var5 - var8 * var1 + (var3 * var7 >> 8) * (var4 - var0)) / var10;
      }

      return var11;
   }
}
