import javax.microedition.lcdui.Image;

public final class e {
   private static int l_c = 4;
   private static int m = 36 / l_c;
   public static int a_c;
   public static int b_c;
   public static int c_c;
   public static int d_c;
   public static int e_c;
   public static int f_c;
   public static int g_c;
   private static int[] a_c_1;
   public static int h_c;
   public static int i_c;
   public static int j_c;
   public static c a_c_2;
   public static int k_c;
   private static int n_c;
   private static int o;
   private static int p;
   private static int q;
   private static int r;
   private static int s;
   private static int t;
   private static boolean a_c_3;
   private static byte[] b_c_1;
   private static short[] a_c_4;
   public static Image a_c_5;
   public static byte[] a_c_6;
   private static Image b_c_2;
   public static d a_c_7;

   public static final void a() {
      a_c = 0;
      b_c = 0;
      c_c = 36;
      k_c = 0;
      h_c = 0;
      i_c = 0;
      j_c = 0;
      a_c_2 = null;
      a_c_1 = new int[60];
      f.a(d_c = f.a_4(a_c, b_c), (short)32);
      b.a(l.a(105, 99, true));
      if (b.b_c_2[38] == 1) {
         b.a_1(0, 164);
         b.b(164, 15);
         a_c_5 = f.a(41, 0, 15);
      } else if (b.b_c_2[38] == 2) {
         b.a_1(0, 164);
         b.b(179, 15);
         a_c_5 = f.a(41, 0, 15);
      } else if (b.b_c_2[38] == 3) {
         b.a_1(0, 164);
         b.b(194, 15);
         a_c_5 = f.a(41, 0, 15);
      } else if (b.b_c_2[38] == 4) {
         b.a_1(0, 164);
         b.b(209, 15);
         a_c_5 = f.a(41, 0, 15);
      } else if (b.b_c_2[38] == 5) {
         b.a_1(0, 164);
         b.b(224, 15);
         a_c_5 = f.a(41, 0, 15);
      } else {
         a_c_5 = f.a_2(0, 164);
      }

      a_c_6 = f.a(239, 32);
      if (b_c_1 == null) {
         b_c_1 = f.a(271, 20);
         a_c_4 = f.a_1(291, 4);
      }

      b.b();
      b.a(l.a(124, 48, false));
      b_c_2 = b.a_2(3560, 122);
      b.b();
      d var10000 = a_c_7 = new d(1, b_c_1, a_c_4);
      Image var0 = a_c_5;
      var10000.a_c_4[0] = var0;
      byte[] var1 = a_c_6;
      a_c_7.a_c_2[0] = var1;
      a_c_7.a(0, true);
      a_c_7.a(0, 1);
   }

   public static final void b() {
      a_c_2 = null;
      a_c_1 = null;
      b_c_1 = null;
      a_c_4 = null;
      b_c_2 = null;
      a_c_7 = null;
      a_c_5 = null;
      a_c_6 = null;
   }

   public static final void a(int var0, int var1, int var2, boolean var3) {
      a_c_2 = null;
      a_c = var0;
      b_c = var1;
      c_c = var2;
      h_c = 0;
      i_c = 0;
      j_c = 0;
      k_c = a_1(a_c, b_c, c_c, false);
      if (var3) {
         f.b_c_7 = null;
         f.a_c_8 = null;
         f.c_c_5 = false;
      }
   }

   public static final void a(c var0, boolean var1) {
      if (a_c_2 == null || a_c_2 == var0 || (a_c_2.j_c & 1) == 0) {
         h_c = var0.C;
         i_c = var0.D;
         j_c = var0.E;
         n_c = 0;
         o = 0;
         if (var0 == f.c_c_4 && c_c <= 312) {
            if (h_c >= 0) {
               if (i_c >= 0) {
                  q = 1;
               } else {
                  q = 8;
               }
            } else if (i_c >= 0) {
               q = 2;
            } else {
               q = 4;
            }

            int var2 = h.b(8, h.a(0, var0.a_c_1[1] - 4));
            if (var0.a_c_9.f_c == 0 ^ f.b_c_4) {
               r = -var2 >> 3;
               s = var2 << 2 >> 3;
            } else {
               r = -(var2 << 2) >> 3;
               s = var2 >> 3;
            }

            t = var2 * 7 >> 3;
            p = 7;
         } else {
            p = 0;
         }

         int var4;
         if ((var4 = h.b(h_c, i_c, j_c)) != 0) {
            a_c_2 = null;
            int var3 = 576 * (49 + var0.a_c_1[3]) >> 6;
            if (var4 > var3) {
               var3 = (var3 << 8) / var4;
               h_c = h_c * var3 >> 8;
               i_c = i_c * var3 >> 8;
               j_c = j_c * var3 >> 8;
            }

            var3 = 16 - var0.a_c_1[1];
            var3 = h.c(0, (var3 << 1) + 1) - var3;
            if (var4 > 400) {
               var3 *= 3;
            } else if (var4 > 288 || c_c > 140) {
               var3 <<= 1;
            }

            h_c = h_c + (var0.D * var3 >> 7);
            i_c = i_c - (var0.C * var3 >> 7);
         }

         f.a(var0);
         f.a_c_8 = var0;
         if (16 == b.a_c_17
            && 38 == var0.H
            && b.i_c_3 == var0.a_c
            && (8 == f.n_c_1 && 23 == var0.O || 10 == f.n_c_1 && 24 <= var0.O && var0.O <= 26)
            && 0 == f.q_c_1) {
            f.q_c_1 = 1;
            a.a(0, false);
         }

         f.c_c_5 = false;
         f.f(var0);
         a_c_1[0] = 0;
         if (var1 && var4 >= 400) {
            a.a(7, false);
         }

         if (f.w_c_2 != 14 && f.w_c_2 != 15) {
            if (var4 >= 288) {
               short var8;
               if (var0.a_c == 0) {
                  if (var0.k_c < 4480) {
                     return;
                  }

                  var8 = 13440;
               } else {
                  if (var0.k_c > -4480) {
                     return;
                  }

                  var8 = -13440;
               }

               if (h.b(var8, -5161, var8, 5161, a_c, b_c, h_c, i_c)) {
                  f.b_c_1[3 + var0.a_c]++;
                  if ((b(32) & 12) != 0) {
                     f.b_c_1[6 + var0.a_c]++;
                  }
               }
            }
         }
      }
   }

   public static final void a(c var0) {
      if ((var0.j_c & 1) != 0 && (f.z_c_1 & 48) == 0) {
         int var1;
         if ((var1 = h.b(h_c, i_c, j_c)) < 368) {
            a_c_2 = var0;
            h_c = 0;
            i_c = 0;
            j_c = 0;
         } else {
            int var2 = 16;
            int var3 = 192;
            if (var1 < 400) {
               var2 = 16 - ((400 - var1) * -32768 >> 16);
               var3 = 192 - (400 - var1 << 9 >> 8);
            }

            var2 += h.d((j_c << 8) / var1);
            int var6;
            j_c = (var6 = var1 * var3 >> 8) * h.b(var2) >> 8;
            int var4;
            h_c = (var4 = (h.e(var6 * var6 - j_c * j_c) << 8) / var1) * h_c >> 8;
            i_c = var4 * i_c >> 8;
         }

         f.a(var0);
         f.c_c_5 = false;
         f.f(var0);
      }
   }

   private static final int a_1(int var0, int var1, int var2, boolean var3) {
      if (var1 > 8704) {
         return 1;
      } else if (var1 < -8704) {
         return 2;
      } else {
         boolean var4;
         if (var0 >= 13466) {
            var4 = false;
         } else {
            if (var0 > -13466) {
               return 0;
            }

            var0 = -var0;
            var4 = true;
         }

         int var3i;
         short var5;
         if (var3) {
            var3i = 881;
            var5 = 1349;
         } else {
            var3i = 625;
            var5 = 1093;
         }

         if (var2 < var3i && var0 < 14040 && var1 > -var5 && var1 < var5) {
            return var4 ? 4 : 8;
         } else if (var1 > 0) {
            return var4 ? 80 : 96;
         } else {
            return var4 ? 144 : 160;
         }
      }
   }

   public static final int a(int var0) {
      if (var0 >= 1 && a_c_2 == null) {
         if (a_c_1[0] != b.p_c_3) {
            a_c_1[0] = b.p_c_3;
            int var1 = 1;
            int var2 = h_c;
            int var3 = i_c;
            int var4 = j_c;
            int var5 = a_c + var2;
            int var6 = b_c + var3;
            int var7;
            if ((var7 = c_c + var4) <= 36) {
               var7 = 36;
               var4 = var4 * f.l_c_2 >> 8;
            }

            if (var7 > 36 || var4 >= 10) {
               int var8;
               int var9;
               int var10;
               if ((var8 = h.a(var2, var3, var4)) != 0) {
                  var9 = var2 * 6 / var8;
                  var10 = var3 * 6 / var8;
                  var8 = var4 * 6 / var8 + 10;
               } else {
                  var9 = 0;
                  var10 = 0;
                  var8 = 10;
               }

               int var11 = h.e(var4 * var4 + (var8 * (var7 - 36) << 1));
               int var12 = (var4 + var11 << 8) / var8;
               int var13 = a_c_1.length - 16;

               while (var1 < var13) {
                  a_c_1[var1++] = var12;
                  a_c_1[var1++] = var5;
                  a_c_1[var1++] = var6;
                  a_c_1[var1++] = var7;
                  a_c_1[var1++] = var2;
                  a_c_1[var1++] = var3;
                  a_c_1[var1++] = var4;
                  a_c_1[var1++] = var9;
                  a_c_1[var1++] = var10;
                  a_c_1[var1++] = var8;
                  int var14 = var12 * var12 >> 8;
                  var5 += (var2 * var12 >> 8) - (var9 * var14 >> 9);
                  var6 += (var3 * var12 >> 8) - (var10 * var14 >> 9);
                  var2 -= var9 * var12 >> 8;
                  var3 -= var10 * var12 >> 8;
                  if (var7 > 36) {
                     var7 = 36;
                     var12 = ((var4 = var11 * f.l_c_2 >> 8) << 9) / var8;
                  } else {
                     var4 = var4 * f.l_c_2 >> 8;
                     var12 = var12 * f.l_c_2 >> 8;
                  }

                  if (var4 < 10) {
                     break;
                  }

                  var8 = h.a(var2, var3, var4);
                  var9 = var2 * 6 / var8;
                  var10 = var3 * 6 / var8;
                  var8 = var4 * 6 / var8 + 10;
               }
            }

            a_c_1[var1++] = -1;
            a_c_1[var1++] = var5;
            a_c_1[var1++] = var6;
            a_c_1[var1++] = var2;
            a_c_1[var1++] = var3;
            a_c_1[var1] = h.f(var2, var3);
         }

         var0 = var0 - 1 << 8;

         int var30;
         int var46;
         for (var30 = 1; (var46 = a_c_1[var30]) != -1; var30 += 10) {
            if (var0 <= var46) {
               e_c = a_c_1[++var30];
               f_c = a_c_1[++var30];
               g_c = a_c_1[++var30];
               var46 = a_c_1[++var30];
               int var50 = a_c_1[++var30];
               int var53 = a_c_1[++var30];
               int var55 = a_c_1[++var30];
               int var58 = a_c_1[++var30];
               var30 = a_c_1[++var30];
               int var59 = var0 * var0 >> 8;
               e_c += (var46 * var0 >> 8) - (var55 * var59 >> 9);
               f_c += (var50 * var0 >> 8) - (var58 * var59 >> 9);
               g_c += (var53 * var0 >> 8) - (var30 * var59 >> 9);
               return a_1(e_c, f_c, g_c, true);
            }

            var0 -= var46;
         }

         e_c = a_c_1[++var30];
         f_c = a_c_1[++var30];
         var46 = a_c_1[++var30];
         int var51 = a_c_1[++var30];
         int var54;
         if ((var54 = a_c_1[++var30]) != 0) {
            int var56;
            if ((var56 = var0 * f.k_c_2 >> 8) < var54) {
               var46 = var46 * var0 >> 8;
               var51 = var51 * var0 >> 8;
               var56 >>= 1;
               e_c += var46 - var46 * var56 / var54;
               f_c += var51 - var51 * var56 / var54;
            } else {
               e_c = e_c + var46 * var54 / (f.k_c_2 << 1);
               f_c = f_c + var51 * var54 / (f.k_c_2 << 1);
            }
         }

         g_c = 36;
         return a_1(e_c, f_c, g_c, true);
      } else {
         e_c = a_c;
         f_c = b_c;
         g_c = c_c;
         return k_c;
      }
   }

   public static final int b(int var0) {
      if (((var0 = a(32)) & 195) == 0) {
         return var0;
      } else {
         int var1 = 0;
         int var2 = 32;

         int var3;
         int var4;
         while (((var4 = a(var3 = var1 + var2 >> 1)) & 12) == 0) {
            if (var1 == var3) {
               return var0;
            }

            if (var4 != 0) {
               var2 = var3;
            } else {
               var1 = var3;
            }
         }

         return var4;
      }
   }

   public static final void c() {
      if (a_c_2 != null) {
         if (!a_c_2.a_c_5) {
            f.b_c_7 = a_c_2;
            f.c_c_5 = false;
            k_c = a_1(a_c, b_c, c_c, false);
            return;
         }

         a_c_2 = null;
      }

      e_c = a_c + h_c;
      f_c = b_c + i_c;
      g_c = c_c + j_c;
      byte var10000;
      if (f_c <= 8704 && b_c <= 8704) {
         if (f_c >= -8704 && b_c >= -8704) {
            var10000 = 0;
         } else {
            if (h.a(-9870, -256, -9870, 304, b_c, c_c, f_c, g_c)
               && (
                  b.a_c_17 != 2048 && h.a(-13340, -9870, 13590, -9870, a_c, b_c, e_c, f_c)
                     || b.a_c_12 == 4 && h.a(-11870, -9870, 12715, -9870, a_c, b_c, e_c, f_c)
                     || b.a_c_12 == 5 && h.a(-12450, -9870, 11845, -9870, a_c, b_c, e_c, f_c)
               )) {
               f_c = -19740 - f_c;
               i_c = -(i_c << 7) >> 8;
            }

            var10000 = 2;
         }
      } else {
         if (h.a(9510, -256, 9510, 304, b_c, c_c, f_c, g_c)
            && (
               h.a(13220, 9510, 7850, 9510, a_c, b_c, e_c, f_c)
                  || h.a(-13220, 9510, -7850, 9510, a_c, b_c, e_c, f_c)
                  || b.a_c_12 == 4 && (h.a(4200, 9510, 2010, 9510, a_c, b_c, e_c, f_c) || h.a(-4200, 9510, -2010, 9510, a_c, b_c, e_c, f_c))
                  || b.a_c_17 != 2048 && (h.a(4200, 9510, 2450, 9510, a_c, b_c, e_c, f_c) || h.a(-4200, 9510, -2450, 9510, a_c, b_c, e_c, f_c))
            )) {
            f_c = 19020 - f_c;
            i_c = -(i_c << 7) >> 8;
         }

         if (h.a(9741, -256, 9741, 530, b_c, c_c, f_c, g_c)
            && (h.a(6945, 9741, 4290, 9741, a_c, b_c, e_c, f_c) || h.a(-6945, 9741, -4290, 9741, a_c, b_c, e_c, f_c))) {
            f_c = 19482 - f_c;
            i_c = -(i_c << 7) >> 8;
         }

         if (f_c > 11450) {
            if (f_c > 13950 || h.a(e_c) > 2100) {
               h_c = 0;
               i_c = 0;
               j_c = 10;
            } else if (e_c > 0) {
               g();
            } else {
               a_c = -a_c;
               e_c = -e_c;
               h_c = -h_c;
               g();
               a_c = -a_c;
               e_c = -e_c;
               h_c = -h_c;
            }
         }

         var10000 = 1;
      }

      k_c = var10000;
      if (e_c > 13404 || a_c > 13404) {
         k_c = k_c | a(false);
      } else if (e_c < -13404 || a_c < -13404) {
         a_c = -a_c;
         e_c = -e_c;
         h_c = -h_c;
         k_c = k_c | a(true);
         a_c = -a_c;
         e_c = -e_c;
         h_c = -h_c;
      }

      if (c_c <= 468 || g_c <= 468) {
         int var0 = f.b_c_6.length;

         while (var0-- > 0) {
            c var1 = f.b_c_6[var0];
            if ((f.a_c_8 != var1 || f.b_c_7 != var1) && !var1.a_c_5) {
               int var2 = a_c - (var1.k_c - var1.o);
               int var3 = b_c - (var1.l_c - var1.p);
               int var4 = h_c - var1.o;
               int var5 = i_c - var1.p;
               long var8;
               if ((var8 = var2 * var4 + var3 * var5 >> 8) <= 0L) {
                  int var6;
                  int var7;
                  long var10;
                  if ((var10 = var2 * var2 + var3 * var3 - 25600 >> 8) <= 0L) {
                     var6 = 0;
                     var7 = g_c;
                  } else {
                     long var12;
                     long var14;
                     long var16;
                     if ((var12 = var4 * var4 + var5 * var5 >> 8) == 0L || (var14 = var8 * var8 - var12 * var10) < 0L || (var16 = -var8 - h.a_1(var14)) > var12
                        )
                      {
                        continue;
                     }

                     var6 = (int)((var16 << 8) / var12);
                     var7 = c_c + (var6 * j_c >> 8);
                  }

                  if (var7 <= 468) {
                     f.g(var1);
                     if (var7 > 140 && (var1.B & 8) == 0) {
                        byte var23;
                        if (var2 * h.c(var1.r) + var3 * h.b(var1.r) >= 0) {
                           if (var7 > 405
                              || (var1.j_c & 1) != 0
                                 && (f.a_c_8 == null || f.a_c_8.a_c != var1.a_c)
                                 && var1.l_c < 3753
                                 && var1.l_c > -3753
                                 && (var1.k_c > 10624 || var1.k_c < -10624)) {
                              continue;
                           }

                           var23 = 20;
                           if (h.h(var4, var5) >= 128) {
                              var1.a_1(38, 22, var1.H);
                           }
                        } else {
                           var23 = 80;
                        }

                        if (var10 <= 0L) {
                           int var24;
                           if ((var24 = h.h(var2, var3)) != 0) {
                              var24 = 40960 / var24;
                              e_c = var1.k_c + (var2 * var24 >> 8);
                              f_c = var1.l_c + (var3 * var24 >> 8);
                           } else {
                              e_c = var1.k_c + (160 * h.c(var1.r) >> 8);
                              f_c = var1.l_c + (160 * h.b(var1.r) >> 8);
                           }
                        } else {
                           e_c = a_c + (var6 * h_c >> 8);
                           f_c = b_c + (var6 * i_c >> 8);
                           g_c = var7;
                        }

                        h_c = -(h_c * var23) >> 8;
                        i_c = -(i_c * var23) >> 8;
                        if (j_c > 0) {
                           j_c = j_c * var23 >> 8;
                        }

                        f.a(var1);
                        f.c_c_5 = false;
                        if ((var1.j_c & 1) == 0) {
                           f.a_c_8 = null;
                        }
                     }
                  }
               }
            }
         }
      }

      if (g_c > 36) {
         j_c -= 10;
         int var18;
         if ((var18 = h.a(h_c, i_c, j_c)) > 6) {
            h_c = h_c - h_c * 6 / var18;
            i_c = i_c - i_c * 6 / var18;
            j_c = j_c - j_c * 6 / var18;
            var18 -= 6;
            int var21 = h_c;
            h_c = h_c - (n_c * i_c * var18 >> 15);
            i_c = i_c + (n_c * var21 * var18 >> 15);
            j_c = j_c - (o * j_c * var18 >> 15);
            if ((var21 = h.a(h_c, i_c, j_c)) != 0) {
               h_c = var18 * h_c / var21;
               i_c = var18 * i_c / var21;
               j_c = var18 * j_c / var21;
            }
         } else {
            h_c = 0;
            i_c = 0;
            j_c = 0;
         }
      } else {
         p = -9;
         g_c = 36;
         if ((j_c = -(j_c * f.l_c_2) >> 8) < 10) {
            j_c = 0;
         }

         int var20;
         if ((var20 = h.f(h_c, i_c)) > f.k_c_2) {
            h_c = h_c - h_c * f.k_c_2 / var20;
            i_c = i_c - i_c * f.k_c_2 / var20;
         } else {
            h_c = 0;
            i_c = 0;
         }
      }

      a_c = e_c;
      b_c = f_c;
      c_c = g_c;
   }

   public static final void d() {
      if (p <= -9) {
         n_c = 0;
         o = 0;
      } else if (--p >= 0) {
         if (f.a_c_8 == null) {
            p = 0;
         } else {
            c.c_1();
            short var0 = 4112;
            if (!f.d_c_3) {
               var0 = 4240;
            }

            if ((b.c_c_1[0] & var0) != 0) {
               o++;
            }

            switch (q) {
               case 1:
                  if (h.a(c.b_c_5[4]) > h.a(c.b_c_5[5])) {
                     n_c = c.b_c_5[4];
                  } else {
                     n_c = -c.b_c_5[5];
                  }
                  break;
               case 2:
                  if (h.a(c.b_c_5[4]) > h.a(c.b_c_5[5])) {
                     n_c = -c.b_c_5[4];
                  } else {
                     n_c = -c.b_c_5[5];
                  }
                  break;
               case 8:
                  if (h.a(c.b_c_5[4]) > h.a(c.b_c_5[5])) {
                     n_c = c.b_c_5[4];
                  } else {
                     n_c = c.b_c_5[5];
                  }
                  break;
               default:
                  if (h.a(c.b_c_5[4]) > h.a(c.b_c_5[5])) {
                     n_c = -c.b_c_5[4];
                  } else {
                     n_c = c.b_c_5[5];
                  }
            }

            if (n_c < r) {
               n_c = r;
            } else if (n_c > s) {
               n_c = s;
            }

            if (o > t) {
               o = t;
            }
         }
      }
   }

   private static final void f() {
      if (h.a(1093, -256, 1093, 625, b_c, c_c, f_c, g_c)) {
         if (h.a(13440, 1093, a_c, b_c, e_c, f_c, 62)) {
            a_c_3 = true;
            if (h.a(a_c - 13440) > h.a(b_c - 1093)) {
               e_c = 26880 - e_c;
               h_c = -(h_c * 100) >> 8;
            } else {
               f_c = 2186 - f_c;
               i_c = -(i_c * 100) >> 8;
            }

            f.a_c_8 = null;
            a.a(8, false);
         }

         if (h.a(13440, 1093, 14040, 1093, a_c, b_c, e_c, f_c)) {
            a_c_3 = true;
            f_c = 2186 - f_c;
            if (i_c < 0) {
               if (f_c < 1129) {
                  f_c = 1129;
               }
            } else if (i_c > 0 && f_c > 1057) {
               f_c = 1057;
            }

            i_c = -(i_c * 26) >> 8;
         }
      }
   }

   private static final int a(boolean var0) {
      boolean var1 = false;
      boolean var2 = false;
      int var3 = 3;

      do {
         a_c_3 = false;
         if (h.a(-1093, 625, 1093, 625, b_c, c_c, f_c, g_c)) {
            if (h.a(13440, 625, a_c, c_c, e_c, g_c, 62)) {
               a_c_3 = true;
               if (h.a(a_c - 13440) > h.a(c_c - 625)) {
                  e_c = 26880 - e_c;
                  h_c = -(h_c * 100) >> 8;
               } else {
                  g_c = 1250 - g_c;
                  j_c = -(j_c * 100) >> 8;
               }

               f.a_c_8 = null;
               a.a(8, false);
            }

            if (h.a(13440, 625, 14040, 625, a_c, c_c, e_c, g_c)) {
               a_c_3 = true;
               g_c = 1250 - g_c;
               if (j_c < 0) {
                  if (g_c < 661) {
                     g_c = 661;
                  }
               } else if (j_c > 0 && g_c > 589) {
                  g_c = 589;
               }

               j_c = -(j_c * 26) >> 8;
            }
         }

         f();
         b_c = -b_c;
         f_c = -f_c;
         i_c = -i_c;
         f();
         b_c = -b_c;
         f_c = -f_c;
         i_c = -i_c;
         if (h.a(14040, -256, 14040, 625, a_c, c_c, e_c, g_c) && h.a(14040, -1093, 14040, 1093, a_c, b_c, e_c, f_c)) {
            var1 = true;
            var2 = h_c > 160;
            a_c_3 = true;
            e_c = 28080 - e_c;
            if (h_c < 0) {
               if (e_c < 14076) {
                  e_c = 14076;
               }
            } else if (h_c > 0 && e_c > 14004) {
               e_c = 14004;
            }

            h_c = -(h_c * 26) >> 8;
         }
      } while (a_c_3 && var3-- > 0);

      int[] var4;
      if (h.a(14950, 7130, 14560, -7730, a_c, b_c, e_c, f_c)
         && h.a((var4 = h.a_1(14950, 7130, 14560, -7730, a_c, b_c, e_c, f_c))[0], 0, var4[0], 304, a_c, c_c, e_c, g_c)) {
         e_c = (var4[0] << 1) - e_c;
         h_c = -(h_c << 7) >> 8;
      }

      if (e_c < 13466) {
         return 0;
      } else if (g_c < 625 && e_c < 14040 && f_c > -1093 && f_c < 1093) {
         if (var1) {
            f.b(var2);
         }

         return var0 ? 4 : 8;
      } else if (f_c > 0) {
         return var0 ? 80 : 96;
      } else {
         return var0 ? 144 : 160;
      }
   }

   private static final void g() {
      int[] var0;
      if (h.a(2100, 11450, 1560, 13950, a_c, b_c, e_c, f_c)
         && h.a((var0 = h.a_1(2100, 11450, 1560, 13950, a_c, b_c, e_c, f_c))[0], 0, var0[0], 550, a_c, c_c, e_c, g_c)) {
         e_c = (var0[0] << 1) - e_c;
         h_c = -(h_c << 8) >> 8;
      }
   }

   public static final boolean a_1() {
      return b_c > 13950 && c_c < 640 && h.a(a_c) < 1560
         ? false
         : b_c >= -9470
            || b_c <= -9870
            || c_c * 400 >= 304 * (-9470 - b_c)
            || (b.a_c_12 != 4 || a_c <= -11870 || a_c >= 12715) && (b.a_c_12 != 5 || a_c <= -12450 || a_c >= 11845) && b.a_c_17 == 2048;
   }

   public static final void a(int var0, int var1) {
      int var2;
      if (!f.a_c_3 && (var2 = h.g(h_c, i_c)) != 0) {
         var2 = h.a(0, 400 / var2 - 1);
         a_c_7.a(var2, false);
         a_c_7.a_1();
      }

      a_c_7.a(var0, var1, 0, true);
   }

   public static final void e() {
      if (b_c <= -9870 || b_c >= -9470) {
         if (b_c <= 13950 && (b_c <= 11450 || h.a(a_c) <= 2100)) {
            f.a(a_c, b_c, 0, f.b_c_4);
            int var0 = f.e_c_1 - (m >> 1);
            int var1 = f.f_c_1 - 3;
            int var2 = h.b(l_c * c_c / 1280, l_c - 1);
            b.a_c_4.drawRegion(b_c_2, var2 * m, 0, m, 6, 0, var0, var1, 20);
         }
      }
   }
}
