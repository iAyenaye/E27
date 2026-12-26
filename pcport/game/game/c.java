import javax.microedition.lcdui.Image;

public final class c {
   private static int P = h.e(5120);
   private static int Q = h.e(3355443);
   private static final int R = h.c(80);
   private static final int S = h.c(32);
   private static final int T;
   private static final int U = ((T = h.c(32)) - R << 8) / 160;
   private static final int V = h.c(32);
   private static final int W = h.b(32);
   private static final int X = h.c(36);
   public int a_c;
   public int b_c;
   public int c_c;
   public int d_c;
   public final int e_c;
   public byte[] a_c_1 = new byte[6];
   public int f_c;
   public int g_c;
   public byte a_c_2;
   public byte b_c_1;
   public c a_c_3;
   public String a_c_4;
   public static int h_c;
   public static int i_c;
   public int j_c;
   public int k_c;
   public int l_c;
   public int m;
   public int n_c;
   public int o;
   public int p;
   public int q;
   public int r;
   public int s;
   private static int Y;
   private int Z;
   private int aa;
   public int t;
   private static int ab;
   public c b_c_2;
   public byte c_c_1;
   public boolean a_c_5;
   public int u;
   public static final int[] a_c_6 = new int[2];
   public static byte[] b_c_3;
   private static final byte[][] a_c_7 = new byte[2][];
   private static final int[][] b_c_4 = new int[2][];
   public static final int[][] a_c_8 = new int[2][4];
   public int v;
   public int w;
   private int ac;
   private int ad;
   private boolean c_c_2;
   private boolean d_c_1;
   private boolean e_c_1;
   private static int ae;
   private static boolean f_c_1;
   public static int x;
   public static int y;
   public static int z;
   public static int A;
   public int B;
   public static final int[] b_c_5 = new int[6];
   private static int af;
   private static c d_c_2;
   private static boolean g_c_1;
   private static int ag;
   private static int ah;
   private static int ai;
   private static int aj;
   private static int ak;
   private static int al;
   public int C;
   public int D;
   public int E;
   private static c e_c_2;
   private static c f_c_2;
   private static int[] d_c_3 = new int[2];
   public byte d_c_4;
   public int F;
   public boolean b_c_6;
   public d a_c_9;
   private int am = 2;
   private static byte[] c_c_3;
   private static byte[] d_c_5;
   private static short[] a_c_10;
   private static short[] b_c_7;
   public int G = -1;
   public int H = -1;
   public int I = -1;
   private int an = -1;
   private int ao;
   public int J;
   private static final int[] e_c_3 = new int[]{1024, 0, -512, 512, 0, -1024, -512, 512};
   public static c c_c_4;
   public int K;
   public static int L;
   public static int M;
   public static int N;
   public static final int[] c_c_5 = new int[]{9, 8, 7, 6, 5, 4, 3, 2, 1, 0, 10};
   private static final int[][] c_c_6 = new int[][]{
      {-650, -10500, 650, -10500, -650, -8750, 650, -8750, -650, -4772, 650, -4772},
      {-650, -10500, 650, -10500, -650, -8750, 650, -8750, -650, -4772, 650, -4772}
   };
   private static int ap;
   private static int aq;
   public int O;
   private static short[][][] a_c_11;
   private int ar;
   private int as;
   private int at;
   private static int[] f_c_3 = new int[2];
   private c g_c_2;
   private int au;
   private int av;
   private int aw;
   private int ax;
   private static int ay;
   private int az;
   private int aA;
   private boolean h_c_1;
   private boolean i_c_1;
   private int aB;
   private int aC;
   private int aD;
   private int aE;
   private int aF;
   private int aG;
   private int aH;
   private int aI;
   private static final int[][] d_c_6 = new int[2][4];
   private static int aJ;
   private static final int[] g_c_3 = new int[2];
   private static int aK;
   private static int aL;
   public static Image a3;
   public static int[] a_ = new int[]{-64, -80, -80, -80, -80, -80, -80, -80, -80, -80, -64, -64, -80, -80, -80, -80, -80, -80, -80, -80, -80, -64};

   public c(int var1) {
      this.e_c = var1;
      this.F = 65536;
   }

   public final void a(int var1) {
      if (var1 < 11) {
         this.c_c = var1;
      } else {
         this.c_c = var1 - 11;
      }

      if (this.c_c == 0) {
         this.j_c |= 1;
      }

      this.h();
      this.k_c = 14592;
      this.l_c = 10200;
      this.s = -1;
      this.o = 0;
      this.p = 0;
      this.aw = 2;
   }

   public static final void a() {
      d_c_2 = null;
      e_c_2 = null;
      f_c_2 = null;
      c_c_4 = null;
      c_c_3 = null;
      a_c_10 = null;
      d_c_5 = null;
      b_c_7 = null;
      a_c_7[0] = null;
      a_c_7[1] = null;
      b_c_4[0] = null;
      b_c_4[1] = null;
      b_c_3 = null;
      a_c_11 = null;
   }

   public final void b() {
      if (this.a_c_5) {
         if (this.H == -1) {
            int var56 = ~(1 << this.c_c + this.b_c);
            aJ &= var56;
            aK &= var56;
            aL &= var56;
            return;
         }

         this.a_1(-1, true);
      }

      this.n();
      label1132:
      if (this.I != this.H) {
         switch (this.H) {
            case 0:
               Object var83 = null;
               this.aw = 2;
            case 1:
            case 9:
            case 14:
            case 15:
            case 16:
            case 17:
            case 24:
            case 26:
            case 34:
            default:
               break;
            case 2:
               Object var82 = null;
               this.aw = 2;
               break;
            case 3:
               Object var81 = null;
               byte var90 = 0;
               this.at = var90;
               break;
            case 4:
               Object var80 = null;
               byte var3 = 0;
               this.at = var3;
               break;
            case 5:
               e();
               this.j();
               this.c_1(0);
               break;
            case 6:
               f.d_c_4 = null;
               break;
            case 7:
               Object var79 = null;
               this.c_1(0);
               break;
            case 8:
               Object var78 = null;
               this.c_1(0);
               break;
            case 10:
               Object var77 = null;
               this.K();
               break;
            case 11:
               Object var76 = null;
               this.c_1(0);
               break;
            case 12:
               Object var75 = null;
               this.c_1(0);
               break;
            case 13:
               Object var74 = null;
               this.j();
               break;
            case 18:
               Object var73 = null;
               this.j();
               break;
            case 19:
               ap = -1;
               this.c_1(0);
               break;
            case 20:
               Object var72 = null;
               this.c_1(0);
               break;
            case 21:
               Object var71 = null;
               this.c_1(0);
               break;
            case 22:
               Object var70 = null;
               this.c_1(0);
               break;
            case 23:
               Object var69 = null;
               this.c_1(0);
               break;
            case 25:
               this.j();
               this.c_1(0);
               break;
            case 27:
               f.d_c_4 = null;
               break;
            case 28:
               Object var68 = null;
               this.c_1(0);
               break;
            case 29:
               Object var67 = null;
               this.c_1(0);
               break;
            case 30:
               Object var66 = null;
               this.c_1(0);
               break;
            case 31:
               Object var65 = null;
               this.c_1(0);
               break;
            case 32:
               this.j();
               this.c_1(0);
               break;
            case 33:
               Object var64 = null;
               this.j();
               break;
            case 35:
               this.K();
               break;
            case 36:
               Object var2 = null;
               this.c_1(0);
               break;
            case 37:
               this.j();
               this.c_1(0);
               break;
            case 38:
               this.P();
         }

         this.G = this.H;
         this.H = this.I;
         c var84;
         switch (this.H) {
            case 0:
               Object var88 = null;
               this.j_1(1);
               break label1132;
            case 1:
               this.j_1(1);
               this.k_1(0);
               e();
               if (f_c_2 != null && f_c_2.a_c == this.a_c) {
                  f_c_2 = null;
               }

               if (e_c_2 != null && e_c_2.a_c == this.a_c) {
                  e_c_2 = null;
               }
               break label1132;
            case 2:
               Object var87 = null;
               this.j_1(1);
               break label1132;
            case 3:
               this.r();
               this.j_1(1);
               this.k_1(37);
               this.a_1(this.k_c, this.l_c, true, true);
               this.ao = 0;
               break label1132;
            case 4:
               this.t();
               this.ao = 0;
               break label1132;
            case 5:
               this.u();
               this.ao = 0;
               break label1132;
            case 6:
               this.j_1(1);
               f.d_c_4 = this;
               break label1132;
            case 7:
               this.c_1(-1);
               this.o = 0;
               this.p = 0;
               e();
               break label1132;
            case 8:
               this.c_1(96);
               this.o = 0;
               this.p = 0;
               this.j_1(1);
               this.k_1(37);
               this.a_1(this.k_c, this.l_c, true, true);
               aq = this.r;
               break label1132;
            case 9:
               this.s();
               this.j_1(1);
               this.k_1(37);
               this.a_1(this.k_c, this.l_c, true, true);
               break label1132;
            case 10:
               if (this.G != 35) {
                  this.I = 35;
                  this.H = this.I;
                  this.I();
               } else {
                  e();
                  this.c_1(-2);
                  this.k_1(37);
               }
               break label1132;
            case 11:
               this.c_1(-1);
               this.j_1(1);
               this.k_1(37);
               this.o = 0;
               this.p = 0;
               ae = 0;
               this.ao = 32;
               f_c_1 = false;
               break label1132;
            case 12:
               this.c_1(-1);
               this.b_c_6 = false;
               this.J = 0;
               this.k_c = this.c_c + this.b_c - 11 << 8;
               this.l_c = 8704;
               break label1132;
            case 13:
               this.j_1(1);
               this.k_1(93);
               this.ao = -f.d_c_2[this.a_c][10];
               if (16 == b.a_c_17 && 7 <= f.n_c_1) {
                  f.m();
               }
               break label1132;
            case 14:
               this.j_1(1);
               this.j();
               this.ao = f.d_c_2[this.a_c][8];
               if (f_c_2 != null && f_c_2.a_c == this.a_c) {
                  f_c_2 = null;
               }

               if (e_c_2 != null && e_c_2.a_c == this.a_c) {
                  e_c_2 = null;
               }
               break label1132;
            case 15:
               Object var86 = null;
               this.j_1(1);
            case 16:
            default:
               break label1132;
            case 17:
               Object var85 = null;
               this.j_1(1);
               break label1132;
            case 18:
               this.ao = 8;
               int var92 = 4 - (this.a_c_1[3] >> 2);
               this.ao -= 8 >> var92;
               this.k_1(0);
               this.j_1(1);
               this.f(this.k_c + h.c(this.r), this.l_c + h.b(this.r));
               break label1132;
            case 19:
               this.j_1(1);
               this.c_1(-1);
               this.a_1(e.a_c, e.b_c, true, true);
               this.k_1(93);
               break label1132;
            case 20:
               this.r();
               this.j_1(0);
               this.ao = 40;
               break label1132;
            case 21:
               var84 = this;
               break;
            case 22:
               this.t();
               this.ao = 40;
               break label1132;
            case 23:
               this.j_1(0);
               this.c_1(16);
               this.k_c = 0;
               if (this.a_c == 0) {
                  this.l_c = 960;
                  this.r = -64;
               } else {
                  this.l_c = -960;
                  this.r = 64;
               }

               this.n();
               this.o = 0;
               this.p = 0;
               this.ao = 0;
               break label1132;
            case 24:
               this.c_1(0);
               this.j_1(32);
               if (f.a_c_8 == null) {
                  this.k_c = this.v + h.c(0, 128) - 64;
                  this.l_c = this.w + h.c(0, 128) - 64;
                  this.o = 0;
                  this.p = 0;
                  int var10000 = (this.as | f_c_3[this.a_c]) & ~this.at;
                  boolean var108 = false;
                  if ((var10000 & 32) != 0 && h.h(this.k_c, this.l_c) < g_c_3[this.a_c]) {
                     if (this.a_c == 0) {
                        this.k_c = -g_c_3[this.a_c];
                     } else {
                        this.k_c = g_c_3[this.a_c];
                     }
                  }

                  this.n();
                  this.r = h.e(this.Z, this.aa);
               }
               break label1132;
            case 25:
               this.u();
               this.ao = 40;
               break label1132;
            case 26:
               this.j_1(1);
               this.k_1(37);
               this.c_1(0);
               this.ao = 8;
               this.a_1(0, 0, false, false);
               break label1132;
            case 27:
               this.j_1(1);
               this.k_1(93);
               this.c_1(0);
               this.a_1(0, 0, false, false);
               f.d_c_4 = this;
               break label1132;
            case 28:
               this.c_1(-1);
               this.o = 0;
               this.p = 0;
               this.ao = 40;
               break label1132;
            case 29:
               this.c_1(-1);
               this.o = 0;
               this.p = 0;
               this.ao = 16;
               break label1132;
            case 30:
               this.j_1(1);
               this.c_1(8);
               this.k_1(93);
               this.J = h.c(0, e_c_3.length) & -2;
               this.ao = h.c(0, 16);
               break label1132;
            case 31:
               this.c_1(-1);
               this.ao = 40;
               break label1132;
            case 32:
               this.j_1(1);
               this.c_1(64);
               break label1132;
            case 33:
               this.j_1(1);
               this.ao = 0;
               break label1132;
            case 34:
               this.s();
               this.j_1(0);
               this.ao = 40;
               break label1132;
            case 35:
               this.I();
               break label1132;
            case 36:
               this.c_1(-1);
               this.j_1(1);
               this.k_1(37);
               this.o = 0;
               this.p = 0;
               ae = h.c(0, 5);
               this.ao = 32;
               f_c_1 = false;
               break label1132;
            case 37:
               var84 = this;
               if (f.w_c_2 == 16) {
                  if (this.a_c == (f.d_c_1 & 3)) {
                     int var4;
                     int var91;
                     if (c_c_4 == this) {
                        var91 = L;
                        var4 = M;
                        this.j_1(1);
                        this.c_1(66);
                     } else {
                        if (h.c(0, 2) == 0) {
                           var91 = L - 1280 + h.c(0, 1024);
                        } else {
                           var91 = L + 256 + h.c(0, 1280);
                        }

                        var4 = M - h.c(0, 2560);
                        this.j_1(3);
                        this.c_1(64);
                     }

                     this.a_1(var91, var4, true, true);
                     this.f(var91, var4 << 1);
                     this.k_1(125);
                     break label1132;
                  }
               } else if (f.c_c_3 != 4 && f.c_c_3 != 5 && this.a_c == 0 ^ (f.z_c_1 & 4) != 0) {
                  this.j_1(3);
                  this.c_1(64);
                  if (c_c_4 == this) {
                     this.a_1(L, M, true, true);
                  } else {
                     if ((N = -N) >= 0) {
                        N += 800;
                     }

                     this.a_1(L + N, M, true, true);
                  }

                  this.f(L, M << 1);
                  this.k_1(125);
                  break label1132;
               }
         }

         var84.c_1(-1);
         var84.o = 0;
         var84.p = 0;
      }

      label1118:
      switch (this.H) {
         case 0:
            if (f.c_c_4 != this) {
               if ((this.j_c & 1) != 0) {
                  this.a_1(32, true);
               } else if (f.i_c_3 == this.a_c) {
                  this.a_1(16, true);
               } else {
                  this.a_1(17, true);
               }
            } else {
               if (f.w_c_2 != 3) {
                  if (f.i_c_3 != this.a_c) {
                     this.a_1(1, true);
                     break;
                  }

                  if ((this.B & 2) == 0) {
                     this.a_1(2, true);
                     break;
                  }
               }

               if (16 == b.a_c_17) {
                  if (0 != b.f_c_4) {
                     break;
                  }

                  if (8 != f.n_c_1 && 10 != f.n_c_1) {
                     if (9 == f.n_c_1) {
                        f.m();
                     }
                  } else if (1 == f.q_c_1) {
                     f.n();
                  } else {
                     f.m();
                  }
               }

               this.g(-1);
               this.p();
               this.o();
               if (f.w_c_2 == 3) {
                  b_c_5[1] = 1;
               } else if (!this.b(this.H)) {
                  int var107 = this.aa;
                  if (b_c_5[1] == 512 && ag * h.c(this.r) + ah * h.b(this.r) < -(ak * T)) {
                     if (ah > 0) {
                        var107 -= 120;
                     } else {
                        var107 += 120;
                     }

                     if (this.a_c == 0) {
                        this.f(13440, 0);
                     } else {
                        this.f(-13440, 0);
                     }

                     this.B &= -5;
                  }

                  this.a_1(this.Z, var107, false, false);
               }
            }
            break;
         case 1:
            if (f.c_c_4 != this) {
               if ((this.j_c & 1) != 0) {
                  this.a_1(32, true);
               } else if (f.i_c_3 == this.a_c) {
                  this.a_1(16, true);
               } else {
                  this.a_1(17, true);
               }
            } else if (e.c_c >= 405) {
               this.a_1(2, true);
            } else if ((f.d_c_3 && (b.c_c_1[6] & 4112) != 0 || !f.d_c_3 && (b.c_c_1[4] & 128) != 0) && this.i(2)) {
               b_c_5[1] = 1;
            } else if (this.a_c == b.i_c_3 && !f.d_c_3 && (b.c_c_1[4] & 262144) != 0) {
               f.b(9);
               c[] var106 = f.a(this.a_c, 2, 0, true, true);
               c var120;
               if (this == var106[0]) {
                  var120 = var106[1];
               } else {
                  var120 = var106[0];
               }

               if (null != var120) {
                  f.b(var120);
                  f.c_c_5 = true;
                  f.j_c_3 = 8;
               }
            } else if ((b.c_c_1[0] & 4112) == 0) {
               if (!this.e(0)) {
                  this.p();
                  this.o();
               }
            } else {
               if (f.b_c_7 != null && f.b_c_7.a_c != this.a_c && !f.b_c_7.a_c_5 && (f.b_c_7.B & 2) != 0) {
                  if (this.k(2)) {
                     break;
                  }

                  int var103 = f.b_c_7.k_c - this.k_c;
                  int var118 = f.b_c_7.l_c - this.l_c;
                  int var61 = f.b_c_7.o * f.b_c_7.o + f.b_c_7.p * f.b_c_7.p - 15625 >> 8;
                  int var124 = f.b_c_7.o * var103 + f.b_c_7.p * var118 >> 8;
                  int var128 = var103 * var103 + var118 * var118 >> 8;
                  if (var61 == 0) {
                     if (var124 != 0) {
                        var61 = -var128 / var124;
                     } else {
                        var61 = -1;
                     }
                  } else if ((var103 = var124 * var124 - (var61 * var128 << 2)) < 0) {
                     var61 = -1;
                  } else if (var103 == 0) {
                     var61 = -var124 / (var61 << 1);
                  } else if (var61 > 0) {
                     var61 = (-var124 + h.e(var103)) / (var61 << 1);
                  } else {
                     var61 = (-var124 - h.e(var103)) / (var61 << 1);
                  }

                  if (var61 > 0) {
                     var103 = f.b_c_7.k_c + f.b_c_7.o * var61 - this.k_c;
                     var61 = f.b_c_7.l_c + f.b_c_7.p * var61 - this.l_c;
                  } else {
                     var103 = this.Z;
                     var61 = this.aa;
                  }

                  var118 = f.b_c_7.k_c - this.k_c;
                  var124 = f.b_c_7.l_c - this.l_c;
                  if (f.b_c_7.Z * var118 + f.b_c_7.aa * var124 > 0 && f.b_c_7.t != 0) {
                     var128 = 51200 / f.b_c_7.t;
                     if (f.b_c_7.Z * var124 < f.b_c_7.aa * var118) {
                        var103 -= f.b_c_7.aa * var128 >> 8;
                        var61 += f.b_c_7.Z * var128 >> 8;
                     } else {
                        var103 += f.b_c_7.aa * var128 >> 8;
                        var61 -= f.b_c_7.Z * var128 >> 8;
                     }
                  }

                  this.a_1(var103, var61, false, false);
                  if (h.h(var103, var61) < 1024) {
                     this.k_1(f.g_c_2[0]);
                  } else {
                     this.k_1(125);
                  }
               } else {
                  if (this.e(0)) {
                     break;
                  }

                  if (f.c_c_9[this.a_c] == this) {
                     this.a_1(f.g_c_5[this.a_c][0], f.g_c_5[this.a_c][1], true, false);
                  } else {
                     this.a_1(this.Z, this.aa, false, false);
                  }

                  this.k_1(125);
               }

               this.h_1(-8);
            }
            break;
         case 2:
            if (f.c_c_4 != this) {
               if ((this.j_c & 1) != 0) {
                  this.a_1(32, true);
               } else if (f.i_c_3 == this.a_c) {
                  this.a_1(16, true);
               } else {
                  this.a_1(17, true);
               }
            } else if (f.w_c_2 == 3) {
               this.a_1(0, true);
            } else if (f.c_c_9[this.a_c] != null && (f.c_c_9[this.a_c].j_c & 1) != 0) {
               this.a_1(1, true);
            } else if (!this.c_2()) {
               if (f.g_c_5[1 - this.a_c][5] == 1 && e.c_c < 405) {
                  this.a_1(1, true);
               } else {
                  this.g(-1);
                  if ((this.B & 1) != 0 && (b_c_5[1] == 256 || b_c_5[1] == 512)) {
                     short var101;
                     if (this.a_c == 0) {
                        var101 = 13440;
                     } else {
                        var101 = -13440;
                     }

                     int var60 = h.e(e.a_c - this.k_c, e.b_c - this.l_c);
                     int var123 = h.e(var101 - this.k_c, 0 - this.l_c);
                     this.f(this.k_c + h.c(var60) + h.c(var123), this.l_c + h.b(var60) + h.b(var123));
                  } else {
                     this.j();
                  }

                  if ((b_c_5[1] != 1 && b_c_5[1] != 2 && b_c_5[1] != 32 && b_c_5[1] != 256 || !this.e(0)) && !this.b(0)) {
                     this.k_1(125);
                     if (b_c_5[1] == 1 && (b.c_c_1[0] & 126735) != 0) {
                        short var102 = 0;
                        short var117 = 0;
                        if ((b.c_c_1[0] & h_c) != 0) {
                           var102 = -256;
                        } else if ((b.c_c_1[0] & i_c) != 0) {
                           var102 = 256;
                        }

                        if ((b.c_c_1[0] & 1793) != 0) {
                           var117 = 256;
                        } else if ((b.c_c_1[0] & 114690) != 0) {
                           var117 = -256;
                        }

                        if (this.Z > 0 ^ var102 < 0 || this.aa > 0 ^ var117 < 0) {
                           this.a_1(e.a_c, e.b_c, true, true);
                           break;
                        }
                     }

                     if (!this.d_1()) {
                        if (f.c_c_9[this.a_c] == this) {
                           this.a_1(f.g_c_5[this.a_c][0], f.g_c_5[this.a_c][1], true, true);
                        } else {
                           this.a_1(e.a_c, e.b_c, true, true);
                        }
                     }
                  }
               }
            }
            break;
         case 3:
            label1028:
            if (f.y_c_1 >= 3 && b.f_c_4 == 0) {
               if ((b.c_c_1[0] & h_c) != 0) {
                  if (this.l_c > 0) {
                     if (this.k_c < 0 && aq < 192 || this.k_c > 0 && aq < 224) {
                        aq += 4;
                     }
                  } else if (this.k_c < 0 && aq > 64 || this.k_c > 0 && aq > 32) {
                     aq -= 4;
                  }
               } else if ((b.c_c_1[0] & i_c) != 0) {
                  if (this.l_c > 0) {
                     if (this.k_c < 0 && aq > 160 || this.k_c > 0 && aq > 192) {
                        aq -= 4;
                     }
                  } else if (this.k_c < 0 && aq < 96 || this.k_c > 0 && aq < 64) {
                     aq += 4;
                  }
               }

               this.a_1(e.a_c - (512 * h.c(aq) >> 8), e.b_c - (512 * h.b(aq) >> 8), true, true);
               if (aK == 0) {
                  this.ao = 12;
               } else {
                  if (this.ao == 0) {
                     break label1028;
                  }

                  this.ao--;
               }

               this.g(68);
               if (b_c_5[1] == 4) {
                  this.i_1(0);
               } else if (b_c_5[1] == 64) {
                  this.i_1(3);
               }
            }
            break;
         case 4:
            label979:
            if (0 == b.f_c_4) {
               if (aJ == 0 && aK == 0 && aL == 0) {
                  this.ao = 12;
               } else {
                  if (this.ao == 0) {
                     break label979;
                  }

                  this.ao--;
               }

               this.g(4);
               if (b_c_5[1] == 4 || 16 == b.a_c_17) {
                  if (this.a_c == 0) {
                     this.a(43, 106);
                  } else {
                     this.a(-43, -106);
                  }
               }
            }
            break;
         case 5:
            this.a_1(f.c_c_4);
            if (aK == 0) {
               this.ao = 12;
            } else {
               if (this.ao == 0) {
                  break;
               }

               this.ao--;
            }

            this.g(68);
            if (b_c_5[1] == 4) {
               this.c(f.c_c_4, false, 29);
            } else if (b_c_5[1] == 64) {
               this.a(712, 144 + (b_c_5[3] * 208 >> 8), 29);
            }
            break;
         case 6:
            if (f.w_c_2 == 2) {
               this.a_1(0, true);
            } else {
               if ((b.c_c_1[1] & 126735) == 0) {
                  this.k_1(0);
               } else if ((b.c_c_1[6] & 126735) != 0) {
                  this.k_1(125);
               } else if (this.ax < 93) {
                  this.k_1(93);
               }

               if ((b.c_c_1[1] & 126735) != 0) {
                  short var100;
                  if ((b.c_c_1[1] & h_c) != 0 && this.k_c > e.a_c - 2560) {
                     var100 = -256;
                  } else if ((b.c_c_1[1] & i_c) != 0 && this.k_c < e.a_c + 2560) {
                     var100 = 256;
                  } else {
                     var100 = 0;
                  }

                  short var116;
                  if ((b.c_c_1[1] & 114690) != 0) {
                     var116 = -256;
                  } else if ((b.c_c_1[1] & 1793) != 0) {
                     var116 = 256;
                  } else {
                     var116 = 0;
                  }

                  this.a_1(var100, var116, false, false);
               }
            }
            break;
         case 7:
            if (0 == b.f_c_4) {
               this.g(512);
               if (b_c_5[1] == 512) {
                  f_c_1 = true;
                  this.i_1(5);
               }
            }
            break;
         case 8:
            if (f.y_c_1 >= 3 && b.f_c_4 == 0) {
               int var99;
               if (this.a_c == 0) {
                  var99 = e.a_c - 13440;
               } else {
                  var99 = e.a_c + 13440;
               }

               int var115 = aq;
               if (e.b_c > 0 && h.a(var99) < e.b_c) {
                  if ((b.c_c_1[0] & h_c) != 0) {
                     var115 += 2;
                  } else if ((b.c_c_1[0] & i_c) != 0) {
                     var115 -= 2;
                  }
               } else if (e.b_c < 0 && h.a(var99) < -e.b_c) {
                  if ((b.c_c_1[0] & h_c) != 0) {
                     var115 -= 2;
                  } else if ((b.c_c_1[0] & i_c) != 0) {
                     var115 += 2;
                  }
               } else if (this.a_c == 0) {
                  if ((b.c_c_1[0] & 114690) != 0) {
                     var115 += 2;
                  } else if ((b.c_c_1[0] & 1793) != 0) {
                     var115 -= 2;
                  }
               } else if ((b.c_c_1[0] & 114690) != 0) {
                  var115 -= 2;
               } else if ((b.c_c_1[0] & 1793) != 0) {
                  var115 += 2;
               }

               int var59 = h.c(var115);
               int var122 = h.b(var115);
               if (var99 * var59 + e.b_c * var122 < -h.c(32) * h.h(var99, e.b_c)) {
                  int var127;
                  if ((var127 = e.b_c - (var122 * 1280 >> 8)) < -9270) {
                     var127 = -9270;
                  } else if (var127 > 9310) {
                     var127 = 9310;
                  }

                  this.a_1(e.a_c - (var59 * 1280 >> 8), var127, true, true);
                  aq = var115;
               }

               this.g(580);
               if (b_c_5[1] == 4) {
                  this.i_1(8);
               } else if (b_c_5[1] == 64) {
                  this.i_1(9);
               } else if (b_c_5[1] == 512) {
                  this.i_1(7);
               }
            }
            break;
         case 9:
            label1207: {
               int var98 = h.b(aq);
               if ((b.c_c_1[0] & 1793) != 0 && var98 > -W) {
                  if (this.a_c != 0) {
                     aq += 4;
                     break label1207;
                  }
               } else {
                  if ((b.c_c_1[0] & 114690) == 0 || var98 >= W) {
                     break label1207;
                  }

                  if (this.a_c == 0) {
                     aq += 4;
                     break label1207;
                  }
               }

               aq -= 4;
            }

            this.a_1(e.a_c - (240 * h.c(aq) >> 6), e.b_c - (240 * h.b(aq) >> 6), true, true);
            this.g(516);
            if (b_c_5[1] == 4) {
               this.i_1(0);
            } else if (b_c_5[1] == 512) {
               this.i_1(1);
            }
            break;
         case 10:
            this.ao++;
            if (f.c_c_4 == this && this.ao <= 96) {
               if ((b.c_c_1[0] & h_c) != 0) {
                  if (this.a_c == 0 && this.k_c > -12672 || this.a_c == 1 && this.k_c > 10624) {
                     this.a_1(this.k_c - 256, this.l_c, true, true);
                  }
               } else if ((b.c_c_1[0] & i_c) != 0 && (this.a_c == 0 && this.k_c < -10624 || this.a_c == 1 && this.k_c < 12672)) {
                  this.a_1(this.k_c + 256, this.l_c, true, true);
               }

               if (f.w_c_2 == 8) {
                  this.g(516);
                  if (b_c_5[1] == 4) {
                     this.a(e.c_c, 224, 0, 32);
                  } else if (b_c_5[1] == 512) {
                     int var97;
                     short var114;
                     if ((var97 = 288 + (b_c_5[3] * 288 >> 8)) > 400) {
                        var114 = 2000;
                     } else {
                        var114 = 1100;
                     }

                     this.b(var114, var97, 32);
                  }
               }
            } else {
               this.a_1(35, true);
            }
            break;
         case 11:
            if (f_c_1) {
               this.c_1(-2);
               if (this.a_c == 0) {
                  this.a_1(-13184, 0, true, true);
               } else {
                  this.a_1(13184, 0, true, true);
               }
            }

            if (f.b_c_7 == null) {
               if ((b.c_c_1[4] & 1793) != 0) {
                  ae = 1 + h.c(0, 2);
               } else if ((b.c_c_1[4] & 114690) != 0) {
                  ae = 3 + h.c(0, 2);
               }
            } else if (ae == 0) {
               if (this.ao != 0) {
                  this.ao--;
                  this.f();
               } else {
                  this.a_1(32, true);
               }
            } else {
               if ((ae == 1 || ae == 2) ^ this.a_c == 0) {
                  this.ac = this.r - 64 & 0xFF;
               } else {
                  this.ac = this.r + 64 & 0xFF;
               }

               this.ad = 256;
               switch (ae) {
                  case 1:
                     this.a_1(38, 35, 38);
                     break label1118;
                  case 2:
                     this.a_1(38, 34, 38);
                     break label1118;
                  case 3:
                     this.a_1(38, 36, 38);
                     break label1118;
                  case 4:
                     this.a_1(38, 33, 38);
               }
            }
            break;
         case 12:
            c var89 = this;
            label955:
            if (f.y_c_1 >= 2) {
               int var96 = c_c_5.length;

               c var111;
               while (var96-- > 0 && (var111 = f.b_c_6[var89.b_c + c_c_5[var96]]) != var89) {
                  if (!var111.a_c_5 && var111.J < 2) {
                     break label955;
                  }
               }

               if (var89.J != c_c_6[f.r_c_2].length >> 2) {
                  int var112 = (var89.a_c << 1) + (var89.J << 2);
                  if (var89.J == 0) {
                     var89.b_c_6 = true;
                     var89.k_c = c_c_6[f.r_c_2][var112];
                     var89.l_c = c_c_6[f.r_c_2][var112 + 1];
                     var89.j_1(1);
                     var89.c_1(-2);
                     var89.k_1(93);
                  }

                  if (h.a(var89.k_c - c_c_6[f.r_c_2][var112]) < 93 && h.a(var89.l_c - c_c_6[f.r_c_2][var112 + 1]) < 93) {
                     var89.J++;
                     if (var89.J < c_c_6[f.r_c_2].length >> 2) {
                        int var113 = (var89.a_c << 1) + (var89.J << 2);
                        var89.a_1(c_c_6[f.r_c_2][var113], c_c_6[f.r_c_2][var113 + 1], true, false);
                        break;
                     }

                     if (var89.a_c == 0) {
                        var89.a_1((var96 << 8) - 3328, -3772, true, true);
                        break;
                     }

                     var89.a_1(3328 - (var96 << 8), -3772, true, true);
                  }
               }
            }

            for (int var55 = 0; var55 < 22; var55++) {
               if (f.b_c_6[var55].l_c >= -3763) {
                  f.b_c_6[var55].r = a_[var55];
               }
            }
            break;
         case 13:
            this.v();
            break;
         case 14:
            if (f.c_c_4 == this) {
               this.a_1(0, true);
            } else if (f.b_c_7 == this) {
               this.a_1(13, true);
            } else if (f.c_c_9[this.a_c] != this) {
               if (f.i_c_3 == this.a_c) {
                  this.a_1(16, true);
               } else {
                  this.a_1(17, true);
               }
            } else if (e.a_c_2 != null && (e.a_c_2.j_c & 1) != 0) {
               this.ao = f.d_c_2[this.a_c][8];
            } else if (f.a_c_8 == null || f.a_c_8.a_c == this.a_c || ab + f.d_c_2[this.a_c][9] <= b.p_c_3) {
               if ((this.B & 1) == 0) {
                  this.k_1(0);
                  this.j();
               } else if (f.b_c_7 != null && f.b_c_7.a_c != this.a_c && !f.b_c_7.a_c_5 && (f.b_c_7.B & 2) != 0) {
                  if (this.ao != 0) {
                     this.ao--;
                     int var93;
                     if (this.a_c == 0) {
                        var93 = -13440;
                     } else {
                        var93 = 13440;
                     }

                     int var109 = f.b_c_7.k_c - this.k_c;
                     int var1 = f.b_c_7.l_c - this.l_c;
                     if ((f.b_c_7.k_c - var93) * var109 + f.b_c_7.l_c * var1 > 0) {
                        int var121;
                        if ((var121 = f.b_c_7.Z * var109 + f.b_c_7.aa * var1) > 0) {
                           if (this.t > 1024) {
                              this.a_1(f.g_c_5[this.a_c][0], f.g_c_5[this.a_c][1], true, true);
                              this.k_1(93);
                              this.ao = f.d_c_2[this.a_c][8];
                           } else {
                              this.k_1(0);
                           }
                        } else {
                           int var126 = h.h(var109, var1) * f.b_c_7.t >> 8;
                           if (var121 < -h.c(32) * var126) {
                              this.k_1(0);
                           } else {
                              var1 = h.c(f.b_c_7.r) * f.d_c_2[this.a_c][7] >> 8;
                              var93 = h.b(f.b_c_7.r) * f.d_c_2[this.a_c][7] >> 8;
                              this.a_1(f.b_c_7.k_c + var1, f.b_c_7.l_c + var93, true, true);
                              this.k_1(93);
                              this.ao = f.d_c_2[this.a_c][8];
                           }
                        }
                        break;
                     }
                  }

                  if ((this.l(2) && ((this.B & 4) != 0 || f.b_c_7 == null || f.b_c_7.q <= 0) ? !this.k(15) : true)
                     && (
                        this.a_c != b.i_c_3
                              && f.g_c_5[1 - this.a_c][5] != 0
                              && this.t <= 540
                              && e.c_c <= 72
                              && ab + f.d_c_2[this.a_c][11] <= b.p_c_3
                              && this.l(2)
                              && h.c(this.r) * this.Z + h.b(this.r) * this.aa >= 32 * this.t
                           ? !this.i(15)
                           : true
                     )
                     && !this.e(13)) {
                     int var94 = this.Z;
                     int var110 = this.aa;
                     int var57 = f.b_c_7.k_c - this.k_c;
                     int var5 = f.b_c_7.l_c - this.l_c;
                     if (f.b_c_7.Z * var57 + f.b_c_7.aa * var5 > 0 && f.b_c_7.t != 0) {
                        int var6 = 51200 / f.b_c_7.t;
                        if (f.b_c_7.Z * var5 < f.b_c_7.aa * var57) {
                           var94 -= f.b_c_7.aa * var6 >> 8;
                           var110 += f.b_c_7.Z * var6 >> 8;
                        } else {
                           var94 += f.b_c_7.aa * var6 >> 8;
                           var110 -= f.b_c_7.Z * var6 >> 8;
                        }
                     }

                     this.a_1(var94, var110, false, false);
                     this.k_1(f.d_c_2[this.a_c][6]);
                     this.h_1(-8);
                  }
               } else {
                  this.a_1(15, true);
               }
            }
            break;
         case 15:
            this.w();
            break;
         case 16:
            this.x();
            break;
         case 17:
            this.y();
            break;
         case 18:
            this.ao--;
            if (this.ao <= 0) {
               if ((this.j_c & 1) != 0) {
                  this.a_1(32, true);
               } else if (f.c_c_4 == this) {
                  this.a_1(1, true);
               } else {
                  this.a_1(17, true);
               }
            }
            break;
         case 19:
            this.N();
            break;
         case 20:
            if (this.ao != 0) {
               this.ao--;
            } else if (f.y_c_1 >= 3 && aK == 0) {
               this.i_1(4);
            }
            break;
         case 21:
            if (f.a_c_8 != null) {
               if ((this.j_c & 1) != 0) {
                  this.a_1(32, true);
               } else if (f.i_c_3 == this.a_c) {
                  this.a_1(16, true);
               } else {
                  this.a_1(17, true);
               }
            }
            break;
         case 22:
            if (this.ao != 0) {
               this.ao--;
            } else if (aJ == 0 && aK == 0 && aL == 0) {
               if (this.a_c == 0) {
                  this.a(43, 106);
               } else {
                  this.a(-43, -106);
               }
            }
            break;
         case 23:
            if ((this.B & 4) != 0) {
               this.a_1(13, true);
               f.e(2);
            } else if (this.ao == 0 && f.a_c_8 != null) {
               this.ao = 1;
               this.as = 1;
               this.ax = 93;
            }

            this.a_1(e.a_c, e.b_c, true, false);
            f.d_c_8[this.a_c] = this;
            break;
         case 24:
            if (f.w_c_2 == 2) {
               if ((this.j_c & 1) != 0) {
                  this.a_1(32, true);
               } else {
                  this.a_1(17, true);
               }
            }
            break;
         case 25:
            if (this.ao != 0) {
               this.ao--;
               if (this.ao >= 16 || aK != 0 || !this.c(null, true, 29)) {
                  this.a_1(this.a(528, 224, false, false));
               }
            } else if (aK == 0) {
               this.c(null, false, 29);
            }
            break;
         case 26:
            this.z();
            break;
         case 27:
            this.A();
            break;
         case 28:
            this.B();
            break;
         case 29:
            this.C();
            break;
         case 30:
            this.D();
            break;
         case 31:
            this.E();
            break;
         case 32:
            this.G();
            break;
         case 33:
            this.F();
            break;
         case 34:
            this.H();
            break;
         case 35:
            this.J();
            break;
         case 36:
            this.L();
            break;
         case 37:
            this.M();
            break;
         case 38:
            this.O();
      }

      if (this.H != 38 && this.I != 38) {
         this.R();
      }
   }

   private final int c() {
      int var1;
      if (this.a_c == 0) {
         var1 = this.k_c;
      } else {
         var1 = -this.k_c;
      }

      byte var4;
      if (var1 < -6720) {
         var4 = 1;
      } else if (var1 <= 6400 || this.l_c >= -5161 && this.l_c <= 5161) {
         if (var1 > 8320) {
            var4 = 16;
         } else if (var1 > 4480) {
            var4 = 8;
         } else {
            var4 = 2;
         }
      } else {
         var4 = 4;
      }

      int var2 = 1 - this.a_c;
      c var3;
      boolean var5 = (var3 = f.c_c_9[var2]) != null && var3.H != 18 && (f.g_c_5[var2][3] - f.g_c_5[this.a_c][3]) * 125 <= 1792;
      if (var4 != 1 || !var5 && e.c_c < 405) {
         if (!var5) {
            return var4 | 32;
         } else {
            return h.c(this.r) * (var3.k_c - this.k_c) + h.b(this.r) * (var3.l_c - this.l_c) > 0 ? var4 | 64 : var4 | 128;
         }
      } else {
         return var4 | 256;
      }
   }

   private final int[] a(int var1, int var2, int var3, boolean var4, boolean var5) {
      int[] var6 = new int[3];
      int var7 = 0;
      if (this.am == 0) {
         var7 = this.am;
      } else if (this.am < 4) {
         var7 = this.am - 1;
      } else {
         var7 = this.am - 2;
      }

      if (var4 && var5) {
         var7 = 288 + var7 * 60 + var1 * 6;
      } else if (!var4 && var5) {
         var7 = 108 + var7 * 60 + var1 * 6;
      } else if (var4 && !var5) {
         var7 = 612 + var7 * 48 + var1 * 6;
      } else {
         var7 = 468 + var7 * 48 + var1 * 6;
      }

      var1 = var7 + 3;
      int var4i = f.b_c_8[var1];
      int var5i = f.b_c_8[var1 + 1];
      byte var9 = f.b_c_8[var1 + 2];
      if (this.a_c == 1) {
         var4i = -var4i;
      }

      var6[2] = (var9 << 16) / 4197;
      var6[1] = var3 + (var5i * -37744 << 8) / (var5i * 208 + 77482682 >> 8);
      var6[0] = var2 + var4i * (var6[1] * 208 - -9662464) / 520018;
      return var6;
   }

   private final boolean a_1() {
      if (!f.d_c_3 && (b.c_c_1[0] & 131072) != 0 && this.a_c == b.i_c_3 && f.g_c_5[this.a_c][5] == 0) {
         return true;
      } else {
         int var1;
         if (this.a_c == 1) {
            var1 = 13440;
         } else {
            var1 = -13440;
         }

         int var2 = h.h(e.a_c - var1, e.b_c);
         var1 = h.h(this.k_c - var1, this.l_c);
         if (var2 >= var1 || f.c_c_9[this.a_c] != null && f.c_c_9[this.a_c] != this && (f.c_c_9[this.a_c].B & 4) != 0) {
            if (f.c_c_9[this.a_c] == this) {
               if (this.a_c == 0) {
                  var1 = f.c_c_9[this.a_c].k_c - -13440;
               } else {
                  var1 = f.c_c_9[this.a_c].k_c - 13440;
               }

               var2 = f.c_c_9[this.a_c].l_c;
               int var9 = h.h(var1, var2);
               return f.c_c_9[1 - this.a_c] == null
                  || f.g_c_5[this.a_c][3] < f.g_c_5[1 - this.a_c][3]
                  || f.g_c_5[this.a_c][3] == 40 && f.g_c_5[this.a_c][4] < f.g_c_5[1 - this.a_c][4]
                  || (var1 << 8 < -var9 * h.c(32) && this.a_c == 1 || var1 << 8 > var9 * h.c(32) && this.a_c == 0)
                     && var1 * h.c(f.c_c_9[1 - this.a_c].r) + var2 * h.b(f.c_c_9[1 - this.a_c].r) < 0
                     && ((b.a_c_17 & 20) == 0 || var9 < 1536 + b.b_c_2[22] * 6144 / 11);
            } else if (f.c_c_9[1 - this.a_c] != null) {
               if (this.a_c == 0) {
                  var1 = -(f.c_c_9[1 - this.a_c].k_c - -13440);
               } else {
                  var1 = f.c_c_9[1 - this.a_c].k_c - 13440;
               }

               var2 = f.c_c_9[1 - this.a_c].l_c;
               int var3 = h.h(var1, var2);
               return f.c_c_9[this.a_c] != this
                  && f.c_c_9[this.a_c] != null
                  && (this.a_c == 0 && e.a_c < -7808 || this.a_c == 1 && e.a_c > 7808)
                  && (f.c_c_9[1 - this.a_c].B & 2) != 0
                  && (var1 << 8 < -var3 * h.c(32) && this.a_c == 1 || var1 << 8 > var3 * h.c(32) && this.a_c == 0)
                  && e.a_c < f.e_c[1 - this.a_c] + 256
                  && e.a_c > f.e_c[1 - this.a_c] - 256
                  && h.h(f.c_c_9[1 - this.a_c].k_c - this.k_c, f.c_c_9[1 - this.a_c].l_c - this.l_c)
                     < h.h(f.c_c_9[this.a_c].k_c - this.k_c, f.c_c_9[this.a_c].l_c - this.l_c);
            } else {
               return false;
            }
         } else {
            return true;
         }
      }
   }

   private final void n() {
      this.Z = e.a_c - this.k_c;
      this.aa = e.b_c - this.l_c;
      this.t = h.h(this.Z, this.aa);
      this.B = 0;
      this.m = this.k_c;
      this.n_c = this.l_c;
      if (this.ax != 0) {
         int var1;
         int var2;
         if (this.h_c_1) {
            var1 = this.az - this.k_c;
            var2 = this.aA - this.l_c;
         } else {
            var1 = this.az;
            var2 = this.aA;
         }

         this.aB = h.h(var1, var2);
         if (this.aB != 0) {
            int var3 = (this.ax * 6 << 8) / this.aB;
            this.m += var1 * var3 >> 8;
            this.n_c += var2 * var3 >> 8;
         }
      }

      int var4;
      if ((var4 = this.Z * h.c(this.r) + this.aa * h.b(this.r)) >= 0 || this.t <= 240) {
         this.B |= 1;
      }

      if (this.t <= 960 && (var4 >= 0 || this.t <= 480)) {
         this.B |= 2;
         if (e.c_c <= 202 && this.t <= 240 && (var4 >= 0 || this.t <= 120) && (e.a_c_2 == null || e.a_c_2 == this)) {
            this.B |= 4;
         }
      }
   }

   public final int a_2() {
      if ((this.j_c & 6) != 0) {
         return 3840;
      } else if ((this.j_c & 56) != 0) {
         return 3840;
      } else {
         return (this.j_c & 192) != 0 ? 1280 : 0;
      }
   }

   public final int b_1() {
      if ((this.j_c & 6) != 0) {
         return 4352;
      } else if ((this.j_c & 56) != 0) {
         return 4352;
      } else {
         return (this.j_c & 192) != 0 ? 4352 : 0;
      }
   }

   private final void o() {
      if (f.c_c_4 == this) {
         if ((b.c_c_1[1] & 126735) != 0 || b_c_5[1] != 1 && (this.B & 2) != 0 && (this.B & 4) == 0) {
            if ((b.c_c_1[6] & 126735) != 0) {
               Y = 0;
               this.ax = 125;
               f.b(2);
            } else if (this.ax >= 125 && Y < 16) {
               Y++;
               this.ax = 125;
            } else {
               this.ax = 93;
            }
         } else {
            this.ax = 0;
         }
      }
   }

   private final void p() {
      if (f.c_c_4 == this && b_c_5[1] == 1 && (b.c_c_1[1] & 126735) != 0) {
         int var1;
         if ((b.c_c_1[1] & h_c) != 0) {
            var1 = -256;
         } else if ((b.c_c_1[1] & i_c) != 0) {
            var1 = 256;
         } else {
            var1 = 0;
         }

         short var2;
         if ((b.c_c_1[1] & 114690) != 0) {
            var2 = -256;
         } else if ((b.c_c_1[1] & 1793) != 0) {
            var2 = 256;
         } else {
            var2 = 0;
         }

         if (0 != var1 || 0 != var2) {
            this.a_1(var1, var2, false, false);
            if (16 == b.a_c_17 && 1 == f.n_c_1) {
               int var3 = f.q_c_1;
               if (0 < var1) {
                  if (0 < var2) {
                     f.q_c_1 |= 1;
                  } else if (var2 < 0) {
                     f.q_c_1 |= 2;
                  } else {
                     f.q_c_1 |= 4;
                  }
               } else if (var1 < 0) {
                  if (0 < var2) {
                     f.q_c_1 |= 8;
                  } else if (var2 < 0) {
                     f.q_c_1 |= 16;
                  } else {
                     f.q_c_1 |= 32;
                  }
               } else if (0 < var2) {
                  f.q_c_1 |= 64;
               } else if (var2 < 0) {
                  f.q_c_1 |= 128;
               }

               var1 = 0;

               for (int var5 = 1; 256 != var5; var5 <<= 1) {
                  if (0 != (f.q_c_1 & var5)) {
                     var1++;
                  }
               }

               if (var3 != f.q_c_1) {
                  a.a(0, false);
               }

               if (5 <= var1) {
                  f.n();
               }
            }
         }
      }
   }

   private final void g(int var1) {
      if (f.c_c_4 == this || this.H == 5) {
         if (f.d_c_3) {
            if ((b.c_c_1[4] & 4112) != 0) {
               if (b_c_5[1] == 4 && (b.c_c_1[6] & 4112) != 0 && (var1 & 16) != 0) {
                  b_c_5[1] = 16;
               } else if (b_c_5[1] != 256 && b_c_5[1] != 512 && b_c_5[1] != 32 && b_c_5[1] != 64) {
                  b_c_5[1] = 2;
                  b_c_5[3] = 0;
                  b_c_5[2] = 0;
               } else {
                  b_c_5[1] = 1;
                  b_c_5[3] = 0;
                  b_c_5[2] = 0;
               }

               b_c_5[0] = b.p_c_3;
               return;
            }

            if (b_c_5[1] == 2) {
               if ((b.c_c_1[0] & 4112) != 0) {
                  boolean var2 = f.f_c_6[this.a_c] != null && (var1 & 128) != 0;
                  boolean var4 = (
                        this.a_c == 0 && this.k_c < 4480 && (this.k_c > -4480 || h.c(this.r) >= 0)
                           || this.a_c == 1 && this.k_c > -4480 && (this.k_c < 4480 || h.c(this.r) <= 0)
                           || (var1 & 512) == 0
                     )
                     && (var1 & 64) != 0;
                  byte var3;
                  if (!var2 && !var4) {
                     var3 = 2;
                  } else {
                     var3 = 3;
                  }

                  if (b_c_5[2] < var3) {
                     b_c_5[2]++;
                  } else if (var2) {
                     b_c_5[1] = 128;
                  } else if (var4) {
                     b_c_5[1] = 32;
                  } else if ((var1 & 512) != 0) {
                     b_c_5[1] = 256;
                  }

                  b_c_5[0] = b.p_c_3;
                  return;
               }

               if ((b.c_c_1[9] & 4112) != 0 && (var1 & 4) != 0) {
                  b_c_5[1] = 4;
                  b_c_5[0] = b.p_c_3;
                  return;
               }
            } else if (b_c_5[1] == 32) {
               if ((b.c_c_1[9] & 4112) != 0 || b_c_5[3] >= 256) {
                  b_c_5[1] = 64;
                  b_c_5[0] = b.p_c_3;
                  return;
               }

               if ((b.c_c_1[0] & 4112) != 0) {
                  b_c_5[3] = b_c_5[3] + 25;
                  if (b_c_5[3] > 256) {
                     b_c_5[3] = 256;
                  }

                  b_c_5[0] = b.p_c_3;
                  return;
               }
            } else if (b_c_5[1] == 256) {
               label286: {
                  if ((b.c_c_1[9] & 4112) == 0 && b_c_5[3] < 256) {
                     if ((b.c_c_1[0] & 4112) == 0) {
                        break label286;
                     }

                     b_c_5[3] = b_c_5[3] + 51;
                     if (b_c_5[3] > 256) {
                        b_c_5[3] = 256;
                     }
                  } else {
                     b_c_5[1] = 512;
                  }

                  b_c_5[0] = b.p_c_3;
               }

               c_1();
               return;
            }
         } else {
            if ((b.c_c_1[4] & 4112) != 0) {
               if (b_c_5[1] == 4 && (b.c_c_1[6] & 4112) != 0 && (var1 & 8) != 0) {
                  b_c_5[1] = 8;
               } else if ((b_c_5[1] == 256 || b_c_5[1] == 512) && (this.B & 2) != 0 && e.c_c < 72 && (var1 & 1024) != 0) {
                  b_c_5[1] = 1024;
               } else if (b_c_5[1] != 256 && b_c_5[1] != 512 && b_c_5[1] != 32 && b_c_5[1] != 64) {
                  b_c_5[1] = 2;
                  b_c_5[3] = 0;
                  b_c_5[2] = 0;
               } else {
                  b_c_5[1] = 1;
                  b_c_5[3] = 0;
                  b_c_5[2] = 0;
               }

               b_c_5[0] = b.p_c_3;
               return;
            }

            if ((b.c_c_1[4] & 128) != 0 && (var1 & 512) != 0) {
               b_c_5[1] = 256;
               b_c_5[3] = 0;
               b_c_5[2] = 0;
               b_c_5[0] = b.p_c_3;
               return;
            }

            if ((b.c_c_1[4] & 393216) != 0 && (var1 & 16) != 0) {
               b_c_5[1] = 16;
               b_c_5[3] = 0;
               b_c_5[2] = 0;
               b_c_5[0] = b.p_c_3;
               return;
            }

            if (b_c_5[1] == 2) {
               if ((b.c_c_1[9] & 4112) != 0 && (var1 & 4) != 0) {
                  b_c_5[1] = 4;
                  b_c_5[0] = b.p_c_3;
                  return;
               }

               if ((b.c_c_1[0] & 4112) != 0) {
                  if (b_c_5[2] < 3) {
                     b_c_5[2]++;
                  } else if (f.f_c_6[this.a_c] != null && (var1 & 128) != 0) {
                     b_c_5[1] = 128;
                  } else if ((var1 & 64) != 0) {
                     b_c_5[1] = 32;
                     b_c_5[3] = 0;
                  }

                  b_c_5[0] = b.p_c_3;
                  return;
               }
            } else if (b_c_5[1] == 32) {
               if ((b.c_c_1[9] & 4112) != 0 || b_c_5[3] >= 256) {
                  b_c_5[1] = 64;
                  b_c_5[0] = b.p_c_3;
                  return;
               }

               if ((b.c_c_1[0] & 4112) != 0) {
                  b_c_5[3] = b_c_5[3] + 25;
                  if (b_c_5[3] > 256) {
                     b_c_5[3] = 256;
                  }

                  b_c_5[0] = b.p_c_3;
                  return;
               }
            } else if (b_c_5[1] == 256) {
               label289: {
                  if ((b.c_c_1[9] & 128) == 0 && b_c_5[3] < 256) {
                     if ((b.c_c_1[0] & 4240) == 0) {
                        break label289;
                     }

                     b_c_5[3] = b_c_5[3] + 51;
                     if (b_c_5[3] > 256) {
                        b_c_5[3] = 256;
                     }
                  } else {
                     b_c_5[1] = 512;
                  }

                  b_c_5[0] = b.p_c_3;
               }

               c_1();
            }
         }
      }
   }

   private final void q() {
      if (f.c_c_4 == this && b_c_5[1] == 4) {
         if (!f.d_c_3 && (b.c_c_1[6] & 4112) != 0) {
            this.a(f.d_c_8[this.a_c]);
         }
      }
   }

   public static void c_1() {
      if ((b.c_c_1[0] & 1793) != 0) {
         b_c_5[4]++;
      } else if ((b.c_c_1[0] & 114690) != 0) {
         b_c_5[4]--;
      }

      if ((b.c_c_1[0] & i_c) != 0) {
         b_c_5[5]++;
      } else {
         if ((b.c_c_1[0] & h_c) != 0) {
            b_c_5[5]--;
         }
      }
   }

   private final boolean b(int var1) {
      if (f.c_c_4 != this) {
         return false;
      } else {
         switch (b_c_5[1]) {
            case 4:
               if (this.a(f.d_c_8[this.a_c], 0, 400, false, var1)) {
                  f.c(3);
                  return true;
               }
               break;
            case 8:
               if (this.b(f.d_c_8[this.a_c], false, var1)) {
                  return true;
               }
               break;
            case 16:
               if (this.a(f.d_c_8[this.a_c], false, var1)) {
                  f.c(4);
                  return true;
               }
               break;
            case 64:
               if (this.b(950, 288 + (b_c_5[3] * 112 >> 8), var1)) {
                  f.c(5);
                  return true;
               }
               break;
            case 128:
               if (this.f(var1)) {
                  f.c(5);
                  return true;
               }
               break;
            case 512:
               if (this.g_1(var1)) {
                  return true;
               }
               break;
            case 1024:
               if (this.h(var1)) {
                  this.a_1(38, 21, var1);
                  return true;
               }
         }

         if (this.q != 0 || b_c_5[1] == 1) {
            boolean var10000;
            if (this.b_2() && (this.B & 4) != 0) {
               int var2;
               int var3;
               if (this.h_c_1) {
                  var2 = this.az - this.k_c;
                  var3 = this.aA - this.l_c;
               } else {
                  var2 = this.az;
                  var3 = this.aA;
               }

               int var4;
               if ((var4 = h.h(var2, var3)) == 0) {
                  var10000 = false;
               } else {
                  label82: {
                     int var5;
                     if ((b.c_c_1[0] & 126735) == 0) {
                        if ((var5 = h.e((f.k_c_2 << 1) * this.q * b.c_c_1[2])) < 38) {
                           var10000 = false;
                           break label82;
                        }
                     } else if (this.q >= 109) {
                        var5 = 176;
                     } else if (this.q > 37) {
                        var5 = 128;
                     } else if (this.q > 17) {
                        var5 = 64;
                     } else {
                        var5 = 0;
                     }

                     var4 = (var5 << 8) / var4;
                     this.C = var2 * var4 >> 8;
                     this.D = var3 * var4 >> 8;
                     this.E = 0;
                     this.j(17);
                     e.a(this, false);
                     this.a_1(var1, true);
                     var10000 = true;
                  }
               }
            } else {
               var10000 = false;
            }

            if (var10000) {
               return true;
            }
         }

         return false;
      }
   }

   public static final void d() {
      if (b_c_5[0] + 24 <= b.p_c_3) {
         e();
      }
   }

   public static final void e() {
      b_c_5[1] = 1;
      b_c_5[3] = 0;
      b_c_5[2] = 0;
      b_c_5[0] = b.p_c_3;
      b_c_5[4] = 0;
      b_c_5[5] = 0;
      f.j_c_3 = 0;
   }

   public final int a(int var1, int var2, int var3, int var4, int var5, boolean var6) {
      ag = var1 - this.k_c;
      ah = var2 - this.l_c;
      if ((ak = h.h(ag, ah)) == 0) {
         ai = 0;
         aj = 0;
         return 4;
      } else {
         al = (ag * h.c(this.r) + ah * h.b(this.r)) / ak;
         int var7 = e.c_c;
         if (ak <= y && var7 <= 36 && var3 <= 36) {
            if (ak > x) {
               int var9 = (h.e((f.k_c_2 << 1) * ak + z) - A << 8) / ak;
               ag = ag * var9 >> 8;
               ah = ah * var9 >> 8;
               ai = 48;
               aj = h.b(ag, ah, ai);
            } else {
               int var10 = ((aj = h.e((f.k_c_2 << 1) * ak + 20736)) << 8) / ak;
               ag = ag * var10 >> 8;
               ah = ah * var10 >> 8;
               ai = 0;
            }
         } else {
            if (ak <= y && var3 <= 36) {
               var4 = var7 + 64;
            } else {
               if (var4 <= 36) {
                  if (var7 <= 36 && var3 <= 36) {
                     if (var6 && !c(var5)) {
                        return 1;
                     }

                     ai = 0;
                     aj = ak;
                     return 3;
                  }

                  return 2;
               }

               if (var4 < var7 || var4 < var3) {
                  return 2;
               }
            }

            int var8 = h.e(var4 - var7 << 8);
            var1 = h.e(var4 - var3 << 8);
            var1 = (var8 + var1) * Q >> 8;
            ag = (ag << 8) / var1;
            ah = (ah << 8) / var1;
            ai = var8 * P >> 8;
            if ((aj = h.b(ag, ah, ai)) > var5) {
               if (var6 && !c(var5)) {
                  return 1;
               }

               return 3;
            }
         }

         return var6 && !c(aj) ? 1 : 0;
      }
   }

   private final boolean b_2() {
      if (af != b.p_c_3) {
         af = b.p_c_3;
      } else if (d_c_2 == this) {
         return g_c_1;
      }

      d_c_2 = this;
      boolean var10000;
      if (b.f_c_4 == 0 && f.a_c_7 == null) {
         if (e.a_c_2 != null) {
            g_c_1 = e.a_c_2 == this;
            return g_c_1;
         }

         if (this.Z * e.h_c + this.aa * e.i_c > 0) {
            g_c_1 = this.t <= 646;
            return g_c_1;
         }

         var10000 = this.t <= 646 + h.h(e.h_c, e.i_c) * 15;
      } else {
         var10000 = false;
      }

      g_c_1 = var10000;
      return g_c_1;
   }

   public final boolean a_1(int var1) {
      int var2 = ak / aj;
      int var3 = aj * aj - 15625 >> 8;

      int var4;
      for (int var5 = (var4 = 11 - this.b_c) + 11; var4 != var5; var4++) {
         c var6;
         if (!(var6 = f.b_c_6[var4]).a_c_5) {
            int var7 = var6.k_c - this.k_c;
            int var9 = var6.l_c - this.l_c;
            int var8;
            if ((var8 = var7 * ag + var9 * ah + 30000 >> 8) >= 0 || var3 <= 0) {
               int var10 = var7 * var7 + var9 * var9 - 57600 >> 8;
               int var11;
               if (var3 == 0) {
                  if (var8 == 0) {
                     continue;
                  }

                  var11 = var10 / (var8 << 1);
               } else {
                  int var12;
                  if ((var12 = var8 * var8 - var3 * var10) < 0) {
                     continue;
                  }

                  var11 = (var8 - h.e(var12)) / var3;
               }

               if ((var11 - var2) * 125 < var1) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   private static boolean c(int var0) {
      if (var0 < 192) {
         return true;
      } else {
         int var1;
         if (var0 > 400) {
            var1 = T;
         } else {
            var1 = R;
            if (var0 > 240) {
               var1 += (var0 - 240) * U >> 8;
            }
         }

         return al >= var1;
      }
   }

   private final boolean d(int var1) {
      int var3 = h.c(this.r);
      int var4 = h.b(this.r);
      int var2;
      if (this.H == 5 || this.H == 25) {
         var2 = 27;
      } else if (this.H != 35 && this.H != 10) {
         boolean var10000;
         if ((this.k_c <= -9216 || this.k_c >= 9216) && this.l_c <= 5161 && this.l_c >= -5161) {
            label377:
            if (!(var3 >= 0 ^ ag > 0) && h.a(var4) < h.a(var3 << 1) && (!(var3 >= 0 ^ e.h_c > 0) || h.a(e.i_c) > h.a(e.h_c))) {
               if (this.a_c_9.a(28)) {
                  e.a(4);
                  int var7 = e.e_c - this.k_c;
                  int var5 = e.f_c - this.l_c;
                  int var6;
                  if ((var6 = h.h(var7, var5)) < 240 || var7 >= 0 ^ ag > 0 || h.a(var5) >= h.a(var7 << 1)) {
                     var10000 = false;
                     break label377;
                  }

                  boolean var8 = false;
                  var6 = 23808 / var6;
                  var7 = var7 * var6 >> 8;
                  var5 = var5 * var6 >> 8;
                  var6 = this.k_c + (var7 << 2) + (var7 * 660 >> 8);
                  var2 = this.l_c + (var5 << 2) + (var5 * 660 >> 8);

                  for (int var9 = 4; var9 < 8; var9++) {
                     int var10000i = h.h(e.e_c - var6, e.f_c - var2);
                     boolean var10 = false;
                     if (var10000i <= 160) {
                        if (var9 < 6) {
                           if (e.g_c >= 312 && e.g_c <= 405) {
                              var8 = true;
                              break;
                           }
                        } else if (e.g_c >= 140 && e.g_c <= 312) {
                           var8 = true;
                           break;
                        }
                     }

                     if (var9 < 8) {
                        e.a(var9 + 1);
                        var6 += var7;
                        var2 += var5;
                     }
                  }

                  if (var8) {
                     int var31 = h.b(e.h_c, e.i_c, e.j_c) + 160;
                     if (aj > var31) {
                        int var34 = (var31 << 8) / aj;
                        ag = ag * var34 >> 8;
                        ah = ah * var34 >> 8;
                        ai = ai * var34 >> 8;
                        aj = var31;
                     }

                     var10000 = true;
                     break label377;
                  }
               }

               var10000 = false;
            } else {
               var10000 = false;
            }
         } else {
            var10000 = false;
         }

         if (var10000) {
            var2 = 18;
         } else {
            boolean var39;
            if (this.k_c > -4480 && this.k_c < 4480) {
               var39 = false;
            } else if (!this.a_c_9.a(36)) {
               var39 = false;
            } else if (this.a_c_1[0] + this.a_c_1[1] >= 28 && aj > 400 && !(var3 >= 0 ^ ag < 0)) {
               e.a(6);
               var39 = e.g_c >= 405 && e.g_c <= 468;
            } else {
               var39 = false;
            }

            int var15;
            if (var39) {
               var15 = 6;
               var2 = 20;
            } else {
               if (this.a_c_9.a(25) && this.a_c_9.a(26)) {
                  if (var3 * e.h_c + var4 * e.i_c > 0) {
                     var39 = false;
                  } else {
                     e.a(3);
                     if (e.g_c >= 405 && e.g_c <= 468) {
                        int var23 = h.b(e.h_c, e.i_c, e.j_c);
                        if (!(var3 >= 0 ^ this.C < 0) && h.a(var4) < h.a(var3 << 1)) {
                           var23 += 80;
                        } else {
                           var23 += 160;
                        }

                        if (var23 > 400) {
                           var23 = 400;
                        }

                        if (aj > var23) {
                           var15 = (var23 << 8) / aj;
                           ag = ag * var15 >> 8;
                           ah = ah * var15 >> 8;
                           ai = ai * var15 >> 8;
                           aj = var23;
                        }

                        var39 = true;
                     } else {
                        var39 = false;
                     }
                  }
               } else {
                  var39 = false;
               }

               if (var39) {
                  var15 = 3;
                  var2 = 16;
               } else {
                  if (this.a_c_9.a(24) && this.a_c_9.a(27)) {
                     if (var3 * e.h_c + var4 * e.i_c > 0) {
                        var39 = false;
                     } else {
                        e.a(3);
                        if (e.g_c >= 468 && e.g_c <= 530) {
                           int var25 = h.b(e.h_c, e.i_c, e.j_c);
                           if (!(var3 >= 0 ^ this.C < 0) && h.a(var4) < h.a(var3 << 1)) {
                              var25 += 80;
                           } else {
                              var25 += 160;
                           }

                           if (var25 > 400) {
                              var25 = 400;
                           }

                           if (aj > var25) {
                              var15 = (var25 << 8) / aj;
                              ag = ag * var15 >> 8;
                              ah = ah * var15 >> 8;
                              ai = ai * var15 >> 8;
                              aj = var25;
                           }

                           var39 = true;
                        } else {
                           var39 = false;
                        }
                     }
                  } else {
                     var39 = false;
                  }

                  if (var39) {
                     var15 = 3;
                     var2 = 17;
                  } else {
                     if (aj <= 400 || var3 >= 0 ^ ag > 0) {
                        var39 = false;
                     } else if (!this.a_c_9.a(35)) {
                        var39 = false;
                     } else {
                        e.a(3);
                        var39 = e.g_c >= 140 && e.g_c <= 312;
                     }

                     if (var39) {
                        var15 = 3;
                        var2 = 19;
                     } else {
                        if (ai > 48) {
                           int var20 = ag * var3 + ah * var4;
                           int var27 = h.h(ag, ah);
                           if (var20 > var27 * T) {
                              if (aj < 400 && this.a_c_9.a(19)) {
                                 var15 = 4;
                                 var2 = 7;
                              } else {
                                 if (!this.a_c_9.a(11)) {
                                    return false;
                                 }

                                 var15 = 3;
                                 var2 = 5;
                              }
                           } else {
                              if (var20 < -var27 * T) {
                                 return false;
                              }

                              if (aj < 400 && h.a(var4) < h.a(var3 >> 1) && this.a_c_9.a(20) && this.a_c_9.a(21)) {
                                 var15 = 5;
                                 var2 = 8;
                              } else {
                                 if (!this.a_c_9.a(17) || !this.a_c_9.a(18)) {
                                    return false;
                                 }

                                 var15 = 4;
                                 var2 = 6;
                              }
                           }
                        } else if (this.q > 37 && this.a_c_9.a(10)) {
                           var15 = 1;
                           var2 = 9;
                        } else {
                           if (!this.a_c_9.a(9)) {
                              return false;
                           }

                           var15 = 1;
                           var2 = 15;
                        }

                        e.a(var15);
                        if (e.g_c > 140) {
                           return false;
                        }
                     }
                  }
               }
            }

            int var21 = this.k_c;
            int var28 = this.l_c;
            if (var2 <= 13) {
               short var29 = 0;
               short var32 = 0;
               short[][] var35 = a_c_11[var2];

               for (int var11 = 0; var11 < var15; var11++) {
                  var29 += var35[var11][0];
                  var32 += var35[var11][1];
               }

               var21 += var3 * var29 - var4 * var32 >> 8;
               var28 += var4 * var29 + var3 * var32 >> 8;
            }

            int var30 = e.e_c - var21;
            int var33 = e.f_c - var28;
            short var36;
            if (var30 * var3 + var33 * var4 < 0) {
               var36 = 120;
            } else {
               var36 = 240;
            }

            int var37;
            if ((var37 = h.h(var30, var33)) > var36 - 20) {
               if (var37 > var36 + 150) {
                  return false;
               }

               var3 = (var37 - var36 + 20 << 8) / var37;
               this.k_c += var30 * var3 >> 8;
               this.l_c += var33 * var3 >> 8;
               this.n();
            }
         }
      } else if (aj <= 400 && ai <= 48) {
         var2 = 12;
      } else {
         var2 = 11;
      }

      this.C = ag;
      this.D = ah;
      this.E = ai;
      this.a_1(38, var2, var1);
      return true;
   }

   public final c a(int var1, int var2, boolean var3, boolean var4) {
      c var5 = null;
      int var6 = 8388607;
      boolean var7 = false;
      int var8 = 0;
      int var9 = 0;
      int var10 = 0;
      int var11 = 0;
      byte[] var12 = f.b_c_11[this.a_c];
      int var13 = 0;

      while (true) {
         label78: {
            if (var13 < 11) {
               c var14;
               if ((var14 = f.b_c_6[var12[var13]]) == this) {
                  if (!var3) {
                     break label78;
                  }
               } else if (!var14.a_c_5) {
                  if (var14.H != 29 && (!var3 || (var14.j_c & 1) == 0) && var14.m <= 13440 && var14.m >= -13440 && var14.n_c <= 8704 && var14.n_c >= -8704) {
                     int var15;
                     if ((var15 = this.a(var14.m, var14.n_c, 0, var1, var2, var4)) == 0) {
                        boolean var16;
                        if ((var16 = this.a_1(1024)) && (var3 || al > V)) {
                           return var14;
                        }

                        if (!var7 && (var16 || !var3 && ak < var6)) {
                           var5 = var14;
                           var6 = ak;
                           var7 = var16;
                           var8 = ag;
                           var9 = ah;
                           var10 = ai;
                           var11 = aj;
                        }
                     } else if (var15 == 3 && !var7 && !var3 && ak < var6) {
                        var5 = var14;
                        var6 = ak;
                        var15 = (var2 << 8) / aj;
                        var8 = ag * var15 >> 8;
                        var9 = ah * var15 >> 8;
                        var10 = ai * var15 >> 8;
                        var11 = var2;
                     }
                  }
                  break label78;
               }
            }

            if (var5 != null) {
               ag = var8;
               ah = var9;
               ai = var10;
               aj = var11;
            }

            return var5;
         }

         var13++;
      }
   }

   private final boolean a(int var1, int var2) {
      if (!this.b_2()) {
         return false;
      } else {
         ag = var1;
         ah = var2;
         ai = 0;
         aj = h.b(var1, var2, 0);
         return this.d(24);
      }
   }

   private final boolean a(int var1, int var2, int var3) {
      if (!this.b_2()) {
         return false;
      } else {
         if (var1 <= e.c_c) {
            var1 = var2;
            ai = 0;
         } else {
            int var4 = (var1 - e.c_c) * 10 << 1;
            var1 = h.e(var2 * var2 - var4);
            ai = h.e(var4);
         }

         ag = var1 * h.c(this.r) >> 8;
         ah = var1 * h.b(this.r) >> 8;
         aj = var2;
         return this.d(var3);
      }
   }

   private final boolean a(int var1, boolean var2) {
      if (!this.b_2()) {
         return false;
      } else {
         short var3;
         short var4;
         if ((this.j_c & 1) != 0) {
            var3 = 2000;
            var4 = 576;
         } else if (e.c_c > 405) {
            var3 = 950;
            var4 = 288;
         } else {
            var3 = 1100;
            var4 = 400;
         }

         int var5 = h.e(var3 - e.c_c << 8);
         int var6 = h.e(var3 - 467 << 8);
         var6 = (var5 + var6) * Q >> 8;
         var5 = var5 * P >> 8;
         int var7 = h.e(var4 * var4 - var5 * var5);
         var6 = var6 * var7 >> 8;
         short var8;
         short var9;
         short var10;
         short var11;
         short var12;
         if (this.a_c == 0) {
            var8 = -32767;
            var9 = -32767;
            var10 = -32767;
            var11 = 225;
            var12 = 257;
         } else {
            var8 = 32767;
            var9 = 32767;
            var10 = 32767;
            var11 = 254;
            var12 = 286;
         }

         int var13 = 0;
         int var14 = 0;
         int var15 = 0;
         int var16 = h.c(this.r);
         int var17 = h.b(this.r);

         for (int var18 = 32; var18 < 480; var18++) {
            short var19;
            if (var18 != var11 && var18 != var12 && (var19 = (short)(var18 & 31)) != 0 && var19 != 31) {
               short var20 = (short)(f.a_c_15[var18] + 512);
               if (this.a_c == 0 && (var19 >= var10 && var20 > var8 || var19 <= var10 && var20 > var9)
                  || this.a_c == 1 && (var19 <= var10 && var20 < var9 || var19 >= var10 && var20 < var8)) {
                  f.d(var18);
                  int var21 = f.t_c_2 - this.k_c;
                  int var22 = f.u_c_2 - this.l_c;
                  int var23;
                  if ((var23 = h.h(var21, var22)) < var6) {
                     int var24;
                     if (var2) {
                        var24 = S;
                     } else {
                        var24 = R;
                     }

                     if (var21 * var16 + var22 * var17 > var23 * var24) {
                        var8 = (short)(var20 * 3 / 4);
                        var9 = (short)((var20 << 2) / 3);
                        var10 = var19;
                        var13 = var21;
                        var14 = var22;
                        var15 = var23;
                     }
                  }
               }
            }
         }

         if (var15 == 0) {
            return false;
         } else {
            if (var2 || this.a(this.k_c + var13, this.l_c + var14, 468, var3, var4, false) != 0) {
               int var28 = (var7 << 8) / var15;
               ag = var13 * var28 >> 8;
               ah = var14 * var28 >> 8;
               ai = var5;
               aj = var4;
            }

            return this.d(var1);
         }
      }
   }

   private final boolean e(int var1) {
      if ((this.B & 4) != 0 && h.h(e.h_c, e.i_c) <= 288) {
         this.ax = 0;
         this.C = 0;
         this.D = 0;
         this.E = 0;
         e.a(this, false);
         this.a_1(var1, true);
         return true;
      } else {
         return false;
      }
   }

   private final boolean a(c var1, int var2, int var3, boolean var4, int var5) {
      if (!this.b_2()) {
         return false;
      } else {
         if (var1 != null && var1 != this) {
            int var6;
            if ((var6 = this.a(var1.m, var1.n_c, 0, var2, var3, true)) == 0) {
               if ((!var4 || this.a_1(1024)) && this.d(var5)) {
                  return true;
               }

               return false;
            }

            if (var4) {
               return false;
            }

            if (var6 == 3) {
               int var7 = (var3 << 8) / aj;
               ag = ag * var7 >> 8;
               ah = ah * var7 >> 8;
               ai = ai * var7 >> 8;
               aj = var3;
               return this.d(var5);
            }
         } else if (var4) {
            return false;
         }

         return this.a(0, 288, var5);
      }
   }

   private final boolean a(c var1, boolean var2, int var3) {
      if (!this.b_2()) {
         return false;
      } else {
         int var4;
         int var5;
         if (var1 != null && var1 != this) {
            var4 = var1.k_c;
            var5 = var1.l_c;
         } else {
            if (var2) {
               return false;
            }

            var4 = this.k_c;
            var5 = this.l_c;
         }

         int var6;
         if (this.a_c == 0) {
            var6 = var4 + 1792;
         } else {
            var6 = var4 - 1792;
         }

         int var10000 = var5 + 1536;
         int var7 = 0;
         int var8 = var10000;
         int var9 = 0;
         int var10 = 0;
         int var11 = 0;
         int var12 = -8388607;

         for (int var13 = 0; var13 < 3; var13++) {
            var7 = var8;

            for (int var14 = 0; var14 < 5; var14++) {
               if (this.a_c == 0 && var6 > 11904) {
                  var6 = 11904;
               } else if (this.a_c == 1 && var6 < -11904) {
                  var6 = -11904;
               }

               if (var7 > 7168) {
                  var7 = 7168;
               } else if (var7 < -7168) {
                  var7 = -7168;
               }

               var9 = h.h(var6 - this.k_c, var7 - this.l_c);
               int var15 = var6 - var4;
               int var16 = var7 - var5;
               var15 = h.h(var15, var16);
               if (var9 > var15 && this.a(var6, var7, 0, 0, 288, true) == 0) {
                  int var17 = var7;
                  var16 = var6;
                  c var27 = this;
                  int var19 = 8388607;
                  int var20 = aj * aj - 15625 >> 8;

                  int var21;
                  for (int var22 = (var21 = 11 - this.b_c) + 11; var21 != var22; var21++) {
                     c var23;
                     if (!(var23 = f.b_c_6[var21]).a_c_5) {
                        int var18 = var16 - var23.k_c;
                        int var24 = var17 - var23.l_c;
                        if ((var18 = h.h(var18, var24) / 125) < var19) {
                           var19 = var18;
                        }

                        var18 = var23.k_c - var27.k_c;
                        int var39 = var23.l_c - var27.l_c;
                        if ((var24 = var18 * ag + var39 * ah + 30000 >> 8) >= 0 || var20 <= 0) {
                           var18 = var18 * var18 + var39 * var39 - 57600 >> 8;
                           if (var20 == 0) {
                              if (var24 == 0) {
                                 continue;
                              }

                              var18 /= var24 << 1;
                           } else {
                              if ((var18 = var24 * var24 - var20 * var18) < 0) {
                                 continue;
                              }

                              var18 = (var24 - h.e(var18)) / var20;
                           }

                           if (var18 > 0 && var18 < var19) {
                              var19 = var18;
                           }
                        }
                     }
                  }

                  var15 = h.a(var15 / 93, ak / aj);
                  if ((var9 = var19 - var15) >= var12) {
                     var12 = var9;
                     var10 = var6;
                     var11 = var7;
                  }
               }

               var7 -= 768;
            }

            if (this.a_c == 0) {
               var6 += 768;
            } else {
               var6 -= 768;
            }
         }

         if (var2 && var12 <= 0) {
            return false;
         } else {
            if (var12 != -8388607) {
               if ((var9 = this.a(var10, var11, 0, 0, 288, true)) == 0) {
                  if (!this.d(var3)) {
                     return false;
                  }

                  if (var1 != null) {
                     d_c_3[0] = var10;
                     d_c_3[1] = var11;
                     f_c_2 = var1;
                  }

                  return true;
               }

               if (var2) {
                  return false;
               }

               if (var9 == 3) {
                  int var30 = 73728 / aj;
                  ag = ag * var30 >> 8;
                  ah = ah * var30 >> 8;
                  ai = ai * var30 >> 8;
                  aj = 288;
                  return this.d(var3);
               }
            }

            return this.a(var1, 0, 288, var2, var3);
         }
      }
   }

   private final boolean a(int var1, int var2, int var3, int var4) {
      if (!this.b_2()) {
         return false;
      } else if (this.a(var1, var2, var3 == 2, true) != null) {
         return this.d(var4);
      } else {
         return var3 != 0 ? false : this.a(0, 288, var4);
      }
   }

   private final boolean f(int var1) {
      if (!this.b_2()) {
         return false;
      } else {
         int var3;
         if (f.f_c_6[this.a_c] != null && f.f_c_6[this.a_c] != this) {
            var3 = this.a(f.f_c_6[this.a_c].m, f.f_c_6[this.a_c].n_c, 467, 900, 448, false);
         } else {
            short var2;
            if (this.a_c == 0) {
               var2 = 10624;
            } else {
               var2 = -10624;
            }

            var3 = this.a(var2, 0, 467, 900, 448, false);
         }

         if (var3 == 3) {
            var3 = 114688 / aj;
            ag = ag * var3 >> 8;
            ah = ah * var3 >> 8;
            ai = ai * var3 >> 8;
            aj = 448;
         } else if (al < -T && f.c_c_4 == this) {
            return this.a(900, 448, var1);
         }

         return this.d(var1);
      }
   }

   private final boolean b(int var1, int var2, int var3) {
      if (!this.b_2()) {
         return false;
      } else {
         int var4 = h.e(var1 - e.c_c << 8);
         var1 = h.e(var1 - 468 << 8);
         var1 = (var4 + var1) * Q >> 8;
         ai = var4 * P >> 8;
         aj = var2;
         var2 = h.e(var2 * var2 - ai * ai);
         var1 = var1 * var2 >> 8;
         var4 = h.c(this.r);
         int var5 = h.b(this.r);
         byte[] var6 = f.b_c_11[this.a_c];

         c var8;
         for (int var7 = 0; var7 < 11 && !(var8 = f.b_c_6[var6[var7]]).a_c_5; var7++) {
            ag = var8.k_c - this.k_c;
            ah = var8.l_c - this.l_c;
            if ((ak = h.h(ag, ah)) != 0 && h.a(ak - var1) <= 512 && ag * var4 + ah * var5 >= ak * T) {
               ag = (var1 = (var2 << 8) / ak) * ag >> 8;
               ah = var1 * ah >> 8;
               return this.d(var3);
            }
         }

         ag = var2 * var4 >> 8;
         ah = var2 * var5 >> 8;
         return this.d(var3);
      }
   }

   private final boolean b(c var1, boolean var2, int var3) {
      if (this.a_c != b.i_c_3 && !this.l(0)) {
         return false;
      } else if (!this.b_2()) {
         return false;
      } else {
         if (var1 != null && var1 != this) {
            int var4;
            if ((var4 = this.a(var1.m, var1.n_c, 0, 0, 400, true)) == 0) {
               if ((!var2 || this.a_1(1024)) && this.d(var3)) {
                  this.a(var1);
                  return true;
               }

               return false;
            }

            if (var2) {
               return false;
            }

            if (var4 == 3) {
               int var5 = 102400 / aj;
               ag = ag * var5 >> 8;
               ah = ah * var5 >> 8;
               ai = ai * var5 >> 8;
               aj = 400;
               return this.d(var3);
            }
         }

         return var2 ? false : this.a(0, 288, var3);
      }
   }

   private final boolean a(c var1) {
      if (var1 != null && var1 != this) {
         e_c_2 = this;
         if (this.a_c == 0) {
            d_c_3[0] = this.k_c + 3840;
            if (d_c_3[0] > f.e_c[this.a_c]) {
               d_c_3[0] = f.e_c[this.a_c];
            }
         } else if (this.a_c == 1) {
            d_c_3[0] = this.k_c - 3840;
            if (d_c_3[0] < f.e_c[this.a_c]) {
               d_c_3[0] = f.e_c[this.a_c];
            }
         }

         if (var1.l_c - this.l_c >= 0) {
            d_c_3[1] = var1.l_c - 2560;
         } else {
            d_c_3[1] = var1.l_c + 2560;
         }

         if (d_c_3[1] > 8704) {
            d_c_3[1] = 8704;
         } else if (d_c_3[1] < -8704) {
            d_c_3[1] = -8704;
         }

         f_c_2 = this;
         return true;
      } else {
         return false;
      }
   }

   private final boolean c_2() {
      if (e_c_2 != null && e_c_2.a_c == this.a_c && e_c_2 != this) {
         if (this.a(e_c_2, false, 16)) {
            e_c_2 = null;
            return true;
         }

         this.ax = 125;
         if (f.c_c_9[this.a_c] == this) {
            this.a_1(f.g_c_5[this.a_c][0], f.g_c_5[this.a_c][1], true, true);
         } else {
            this.a_1(e.a_c, e.b_c, true, true);
         }
      }

      return false;
   }

   private final boolean d_1() {
      if (f_c_2 == this) {
         if (h.h(d_c_3[0] - this.k_c, d_c_3[1] - this.l_c) >= 1024) {
            int var1 = d_c_3[0] - e.a_c;
            int var2 = d_c_3[1] - e.b_c;
            if (var1 * e.h_c + var2 * e.i_c >= 0 || e_c_2 != null) {
               this.a_1(d_c_3[0], d_c_3[1], true, false);
               this.ax = 125;
               this.as = 1;
               return true;
            }
         }

         f_c_2 = null;
      }

      return false;
   }

   private final boolean c(c var1, boolean var2, int var3) {
      if (!this.b_2()) {
         return false;
      } else {
         if (var1 != null) {
            if (this.a(var1.k_c, var1.l_c, 202, 528, 224, true) == 0) {
               if ((!var2 || this.a_1(1024)) && this.d(29)) {
                  return true;
               }

               return false;
            }
         } else {
            byte[] var5 = f.b_c_11[this.a_c];

            c var4;
            for (int var6 = 0; var6 < 11 && !(var4 = f.b_c_6[var5[var6]]).a_c_5; var6++) {
               if (var4.m <= 13440 && var4.m >= -13440 && var4 != this && this.a(var4.k_c, var4.l_c, 202, 528, 224, true) == 0 && (!var2 || this.a_1(1024))) {
                  return this.d(29);
               }
            }
         }

         return var2 ? false : this.a(528, 224, 29);
      }
   }

   private final boolean g_1(int var1) {
      if (!this.b_2()) {
         return false;
      } else {
         int var2 = 13440;
         if (this.a_c == 1) {
            var2 = -13440;
         }

         if (f.m_c_1 == 0 && b_c_5[4] == 0) {
            b_c_5[4] = h.c(0, 3) - 1;
         }

         int var3 = 0;
         if (b_c_5[4] > 0) {
            var3 += 837;
         } else if (b_c_5[4] < 0) {
            var3 -= 837;
         }

         int var4;
         if (b_c_5[3] < 153) {
            var4 = 400 + (b_c_5[3] * 133 >> 8);
         } else {
            var4 = 480;
         }

         ag = var2 - this.k_c;
         ah = var3 - this.l_c;
         if ((ak = h.h(ag, ah)) == 0) {
            return false;
         } else if (ag * h.c(this.r) + ah * h.b(this.r) < -ak * T && this.t > this.ax) {
            return false;
         } else {
            if (b_c_5[3] <= 153) {
               var2 = 28 + (b_c_5[3] * 47 >> 8);
            } else {
               var2 = 66 + ((b_c_5[3] - 153) * 69 >> 8);
            }

            if (e.c_c > 405) {
               var2 -= 28;
            }

            var3 = (var4 << 8) / ak;
            ag = ag * var3 >> 8;
            ah = ah * var3 >> 8;
            ai = var2 * var4 >> 8;
            if ((var3 = h.b(ag, ah, ai)) == 0) {
               return false;
            } else {
               var3 = (var4 << 8) / var3;
               ag = ag * var3 >> 8;
               ah = ah * var3 >> 8;
               ai = ai * var3 >> 8;
               aj = var4;
               if (this.d(var1)) {
                  b_c_5[4] = 0;
                  b_c_5[5] = 0;
                  return true;
               } else {
                  return false;
               }
            }
         }
      }
   }

   private final boolean a(boolean var1, int var2, int var3) {
      if (var2 >= 0 && !this.l(0)) {
         return false;
      } else if (!this.b_2()) {
         return false;
      } else {
         int var4;
         if (this.a_c == 0) {
            var4 = 13440;
         } else {
            var4 = -13440;
         }

         if (var4 > this.k_c ^ this.a_c == 0) {
            return false;
         } else {
            int var1i;
            if (var1) {
               if (h.c(0, 2) == 0) {
                  var1i = 546 + h.c(0, 546);
               } else {
                  var1i = -546 - h.c(0, 546);
               }
            } else {
               var1i = h.c(0, 2186) - 1093;
            }

            ag = var4 - this.k_c;
            ah = var1i - this.l_c;
            if ((ak = h.h(ag, ah)) > 1408) {
               var1i = h.c(0, 468) + 156 + 36;
            } else {
               var1i = h.c(0, 156) + 36;
            }

            ai = var1i - e.c_c;
            var1i = ak * 10 >> 8;
            var4 = ai * 10 >> 7;
            if ((var1i = 900 * (900 - var4) - var1i * var1i) < 0) {
               return false;
            } else {
               int var9;
               var4 = h.e(var9 = 900 - (var4 >> 1) + h.e(var1i) << 7);
               ag = ag * var4 / ak;
               ah = ah * var4 / ak;
               ai = h.e(230400 - var9);
               aj = 480;
               return var2 >= 0 && !this.a_1(var2) ? false : this.d(var3);
            }
         }
      }
   }

   private final boolean h(int var1) {
      if (!this.b_2()) {
         return false;
      } else if (this.a_c_9.a(37) && this.a_c_9.a(38)) {
         e.a(4);
         if (e.g_c <= 72 && h.h(e.e_c - this.k_c - (this.o << 1), e.f_c - this.l_c - (this.p << 1)) < 240) {
            this.a_1(38, 21, var1);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private final boolean e_1() {
      if (this.b_2() && (this.B & 4) != 0) {
         int var1 = 0;
         int var2 = 0;
         int var3;
         if (this.a_c == 0) {
            var3 = 13440;
         } else {
            var3 = -13440;
         }

         int var4;
         if ((var4 = h.h(var3 = var3 - e.a_c, e.b_c)) != 0) {
            var4 = 32768 / var4;
            var1 = 0 + (var3 * var4 >> 8);
            var2 = 0 - (e.b_c * var4 >> 8);
         }

         for (int var5 = (var3 = 11 - this.b_c) + 11; var3 != var5; var3++) {
            c var11;
            int var6 = (var11 = f.b_c_6[var3]).k_c - this.k_c;
            int var7 = var11.l_c - this.l_c;
            if ((var4 = var6 * var6 + var7 * var7 >> 8) != 0) {
               var4 = 131072 / var4;
               var1 -= var6 * var4 >> 8;
               var2 -= var7 * var4 >> 8;
            }
         }

         if (e.a_c <= -12416) {
            var1 = h.a(var1, 0);
         } else if (e.a_c >= 12416) {
            var1 = h.b(var1, 0);
         }

         if (e.b_c <= -7680) {
            var2 = h.a(var2, 0);
         } else if (e.b_c >= 7680) {
            var2 = h.b(var2, 0);
         }

         if ((var4 = h.h(var1, var2)) < 38) {
            return false;
         } else {
            short var16;
            if (var1 * h.c(this.r) + var2 * h.b(this.r) < 0) {
               var16 = 64;
            } else if (this.q < 109) {
               var16 = 128;
            } else {
               var16 = 176;
            }

            var4 = (var16 << 8) / var4;
            this.C = var1 * var4 >> 8;
            this.D = var2 * var4 >> 8;
            this.E = 0;
            this.j(17);
            e.a(this, false);
            return true;
         }
      } else {
         return false;
      }
   }

   private final boolean i(int var1) {
      if (f.b_c_7 != null && f.b_c_7.a_c != this.a_c && f.g_c_5[this.a_c][5] != 1 && (this.B & 4) == 0 && (this.j_c & 1) == 0 && (this.B & 1) != 0) {
         if (h.c(this.r) * this.Z + h.b(this.r) * this.aa > 32 * this.t) {
            this.r = h.e(this.Z, this.aa);
            this.o = h.c(this.r) * this.q >> 8;
            this.p = h.b(this.r) * this.q >> 8;
         }

         if (this.t > 240 && this.t < 540) {
            int var2 = f.b_c_7.k_c - this.k_c;
            int var3 = f.b_c_7.l_c - this.l_c;
            int var4;
            if ((var4 = h.h(var2, var3)) > 200 && var4 < 480) {
               var4 = h.c(this.r);
               int var5 = h.b(this.r);
               if (var4 * var2 + var5 * var3 > 0 && var4 * h.c(f.b_c_7.r) + var5 * h.b(f.b_c_7.r) >> 8 > h.c(32)) {
                  if (h.c(this.r) * var3 < h.b(this.r) * var2) {
                     this.a_1(38, 26, var1);
                     return true;
                  }

                  this.a_1(38, 25, var1);
                  return true;
               }
            }
         }

         this.a_1(38, 24, var1);
         return true;
      } else {
         return false;
      }
   }

   private final boolean b(int var1, int var2) {
      if (16 == b.a_c_17) {
         return false;
      } else {
         boolean var3 = false;
         int var4 = h.h(var1 - e.a_c, var2 - e.b_c);
         int var5 = f.b_c_6.length;

         while (var5-- > 0) {
            c var6;
            if ((var6 = f.b_c_6[var5]) != this && (var6.j_c & 1) == 0 && (var6.H != 38 || var6.O != 14 && var6.O != 10)) {
               int var10 = h.h(var1 - var6.k_c, var2 - var6.l_c);
               int var7 = 0;
               if (var10 < 160) {
                  var7 = h.c(this.r) * h.c(var6.r) + h.b(this.r) * h.b(var6.r) >> 8;
                  if (var6.a_c != this.a_c && (f.b_c_7 != this || var7 > h.c(16))) {
                     var3 = true;
                     byte var9;
                     if (var7 <= h.c(21) && (f.b_c_7 == this || var4 <= 240)) {
                        if (var7 > h.c(42)) {
                           var9 = 1;
                        } else {
                           var9 = 0;
                        }
                     } else {
                        var9 = 2;
                     }

                     f.a(this, var1, var2, var9);
                     var6.a_1(38, 14, 18);
                  } else {
                     var6.a_1(38, 10, 18);
                  }
               }
            }
         }

         return var3;
      }
   }

   private final boolean j(int var1) {
      boolean var6 = false;

      int var2;
      for (int var3 = (var2 = 11 - this.b_c) + 11; var2 != var3; var2++) {
         c var4;
         if (!(var4 = f.b_c_6[var2]).a_c_5) {
            boolean var10000;
            if (var4 == null || var4.a_c == this.a_c || (var4.B & 4) == 0 || var4.a_c_5) {
               var10000 = false;
            } else if ((var4.j_c & 1) == 0 && (var4.H != 38 || var4.O != 10 && var4.O != 14 && var4.O != 24 && var4.O != 25 && var4.O != 26)) {
               if (h.h(var4.k_c - this.k_c, var4.l_c - this.l_c) <= 480 && this.a_c_1[3] >> 2 >= var4.a_c_1[3] >> 2) {
                  var4.a_1(38, 10, 17);
                  var10000 = true;
               } else {
                  var10000 = false;
               }
            } else {
               var10000 = false;
            }

            if (var10000) {
               var6 = true;
            }
         }
      }

      return var6;
   }

   private final boolean k(int var1) {
      if (f.b_c_7 != null && f.b_c_7.a_c != this.a_c && (f.b_c_7.B & 2) != 0 && e.c_c <= 72 && (this.B & 1) != 0) {
         if (this.t < 420 && h.c(this.r) * this.Z + h.b(this.r) * this.aa > h.c(42) * this.t) {
            this.r = h.e(this.Z, this.aa);
            this.o = h.c(this.r) * this.q >> 8;
            this.p = h.b(this.r) * this.q >> 8;
            this.a_1(38, 23, var1);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private final boolean f() {
      if (f.a_c_8 != null && f.a_c_8.a_c == this.a_c) {
         return false;
      } else {
         e.a(2);
         if (e.g_c <= 405 && e.g_c >= 140 && h.h(this.k_c - e.e_c, this.l_c - e.f_c) < 240) {
            this.a_1(38, 29, 35);
            return true;
         } else {
            e.a(4);
            if (e.g_c <= 140 && h.h(this.k_c - e.e_c, this.l_c - e.f_c) < 240) {
               this.a_1(38, 28, 35);
               return true;
            } else {
               e.a(2);
               if (e.g_c > 405 && e.g_c <= 546 && h.h(this.k_c - e.e_c, this.l_c - e.f_c) < 240) {
                  this.a_1(38, 31, 35);
                  return true;
               } else {
                  e.a(6);
                  if (e.g_c > 546 && e.g_c <= 687 && h.h(this.k_c - e.e_c, this.l_c - e.f_c) < 240) {
                     this.a_1(38, 32, 35);
                     return true;
                  } else {
                     return false;
                  }
               }
            }
         }
      }
   }

   private final boolean g() {
      if (e.a_c < 0 ^ this.a_c == 0) {
         return false;
      } else {
         if (this.l_c < 3753 && this.l_c > -3753 && (this.k_c > 10624 || this.k_c < -10624) && (f.a_c_8 == null || f.a_c_8.a_c != this.a_c)) {
            if (this.f()) {
               return true;
            }

            if (!this.e_c_1) {
               c var1 = this;
               if ((e.b(32) & 12) != 0 && (this.a_c != 0 || h.c(this.r) > 0) && (this.a_c != 1 || h.c(this.r) < 0)) {
                  int var2;
                  int var3;
                  if ((this.a_c == 0 && this.k_c < -12032 && this.k_c > -13440 || this.a_c == 1 && this.k_c > 12032 && this.k_c < 13440)
                     && this.l_c < 2345
                     && this.l_c > -2345) {
                     var2 = h.c(64);
                     var3 = h.b(64);
                  } else {
                     var2 = h.c(this.r + 64);
                     var3 = h.b(this.r + 64);
                  }

                  int[] var5 = new int[3];
                  int var6 = -1;
                  e.a(0);
                  int var7 = e.e_c;
                  int var8 = e.f_c;
                  int var9 = e.g_c;

                  for (int var4 = 0; var4 < 15; var4++) {
                     e.a(var4 + 1);
                     int var10 = e.e_c;
                     int var11 = e.f_c;
                     int var12 = e.g_c;
                     if (h.b(var7, var8, var10, var11, var1.k_c, var1.l_c, var2, var3)) {
                        var5[0] = var7 + var10 >> 1;
                        var5[1] = var8 + var11 >> 1;
                        var5[2] = var9 + var12 >> 1;
                        var6 = var4;
                        break;
                     }

                     var7 = var10;
                     var8 = var11;
                     var9 = var12;
                  }

                  if (var6 != -1) {
                     int var25 = var5[0] - var1.k_c;
                     int var38 = var5[1] - var1.l_c;
                     int var41 = h.h(var25, var38);
                     int var43 = var1.k_c;
                     var2 = var1.l_c;
                     if (var41 != 0) {
                        var3 = (f.d_c_2[var1.a_c][13] << 8) * var6 / var41;
                        var43 += var25 * var3 >> 8;
                        var2 += var38 * var3 >> 8;
                     }

                     if (var5[0] <= 13440 && var5[0] >= -13440 && var41 >= 240 && var41 >= h.h(var1.k_c - var43, var1.l_c - var2)) {
                        var3 = h.e(var25, var38);
                        boolean var20 = var1.a_c == 0 ^ h.b(var3 - var1.r) < 0;
                        var7 = h.c(var3);
                        var8 = h.b(var3);
                        if (var7 >= 0) {
                           var25 = var7;
                        } else {
                           var25 = -var7;
                        }

                        if (var8 >= 0) {
                           if (var8 < var25 >> 1) {
                              var25 = 2;
                           } else {
                              var25 = 3;
                           }
                        } else if (var8 > -(var25 >> 1)) {
                           var25 = 2;
                        } else {
                           var25 = 1;
                        }

                        if (var25 != 0) {
                           if (var25 < 4) {
                              var25--;
                           } else {
                              var25 -= 2;
                           }
                        }

                        var9 = var1.k_c;
                        var38 = var1.l_c;
                        var41 = 8388607;
                        var43 = -1;
                        int var13 = -1;
                        int var14 = -1;
                        boolean var15 = false;

                        for (int var16 = 0; var16 < 10; var16++) {
                           int var17 = 60 + (var25 << 4) + var16;
                           var9 += f.b_c_8[var17] * var7 >> 8;
                           var38 += f.b_c_8[var17] * var8 >> 8;
                           int[] var46 = var1.a(var16 >> 1, var9, var38, var20, false);
                           if (h.h(var1.k_c - var46[0], var1.l_c - var46[1]) > h.h(var1.k_c - var5[0], var1.l_c - var5[1]) && h.a(var46[2] - var5[2]) < var41) {
                              var13 = h.h(var46[0] - var1.k_c, var46[1] - var1.l_c);
                              var14 = h.h(var5[0] - var1.k_c, var5[1] - var1.l_c);
                              var15 = false;
                              var43 = var16;
                              var41 = h.a(var46[2] - var5[2]);
                           }
                        }

                        var9 = var1.k_c;
                        var38 = var1.l_c;

                        for (int var45 = 4; var45 < 10; var45++) {
                           int var47 = 0 + var25 * 20 + var45;
                           var9 += f.b_c_8[var47] * var7 >> 8;
                           var38 += f.b_c_8[var47] * var8 >> 8;
                           int[] var48 = var1.a(var45 >> 1, var9, var38, var20, true);
                           if (h.h(var1.k_c - var48[0], var1.l_c - var48[1]) > h.h(var1.k_c - var5[0], var1.l_c - var5[1])
                              && var5[2] > var48[2]
                              && h.a(var48[2] - var5[2]) < var41) {
                              var13 = h.h(var48[0] - var1.k_c, var48[1] - var1.l_c);
                              var14 = h.h(var5[0] - var1.k_c, var5[1] - var1.l_c);
                              var43 = var45;
                              var15 = true;
                              var41 = h.a(var48[2] - var5[2]);
                           }
                        }

                        if (var6 < var43) {
                           var1.ac = var3;
                           if (var13 != -1) {
                              var1.ad = (var14 << 8) / var13;
                           }

                           var1.c_c_2 = var15;
                           var1.d_c_1 = var20;
                           var1.e_c_1 = true;
                        }
                     }
                  }
               }
            }

            if (this.e_c_1 && b.p_c_3 >= ab + (1 * (15 - this.a_c_1[5]) >> 2)) {
               if (this.c_c_2) {
                  if (this.d_c_1) {
                     this.a_1(38, 34, 38);
                  } else {
                     this.a_1(38, 33, 38);
                  }
               } else if (this.d_c_1) {
                  this.a_1(38, 35, 38);
               } else {
                  this.a_1(38, 36, 38);
               }

               this.e_c_1 = false;
               return true;
            }

            c var18 = this;
            c var21 = f.a_c_8;
            boolean var10000;
            if (f.a_c_8 != null
               && var21.a_c != this.a_c
               && (var21.B & 2) != 0
               && e.c_c <= 140
               && e.b_c <= 5161
               && e.b_c >= -5161
               && (e.a_c <= -9216 || e.a_c >= 9216)) {
               if (this.l_c <= 3753 && this.l_c >= -3753 && (this.a_c != 0 || this.k_c <= -10624) && (this.a_c != 1 || this.k_c >= 10624)) {
                  int var24 = e.a_c + 6 * var21.o - this.k_c;
                  int var28 = e.b_c + 6 * var21.p - this.l_c;
                  if (var24 * h.c(this.r) + var28 * h.b(this.r) < 0) {
                     var10000 = false;
                  } else {
                     int var29 = 8388607;

                     for (int var30 = 0; var30 <= 6; var30++) {
                        int var32;
                        int var34;
                        if (var30 == 6) {
                           var32 = var24;
                           var34 = var28;
                        } else {
                           var32 = e.a_c + var30 * var21.o - var18.k_c;
                           var34 = e.b_c + var30 * var21.p - var18.l_c;
                        }

                        int var37;
                        if ((var37 = h.h(var32, var34)) < var29) {
                           var29 = var37;
                        }
                     }

                     if (var29 > 558) {
                        var10000 = false;
                     } else {
                        var18.a_1(38, 13, 38);
                        var10000 = true;
                     }
                  }
               } else {
                  var10000 = false;
               }
            } else {
               var10000 = false;
            }

            if (var10000) {
               return true;
            }
         }

         if (f.z_c_1 != 0) {
            return false;
         } else if (this.a(1100, 400, 2, 32)) {
            return true;
         } else if (f.c_c_9[1 - this.a_c] != null
            && f.c_c_9[this.a_c] != null
            && f.b_c_7 != null
            && f.b_c_7.a_c == this.a_c
            && f.g_c_5[1 - this.a_c][3] - f.g_c_5[this.a_c][3] < 15
            && this.a(32, true)) {
            return true;
         } else {
            return (this.a_c == 0 && this.k_c > -10624 || this.a_c == 1 && this.k_c < 10624 || this.l_c > 4649 || this.l_c < -4649) && this.a(32, false)
               ? true
               : this.e_1();
         }
      }
   }

   private final boolean l(int var1) {
      return h.c(0, 4 - (this.a_c_1[var1] >> 2)) == 0;
   }

   private final void h_1(int var1) {
      var1 *= f.b_c_3;
      this.F += var1;
      this.F = this.F + (h.a(var1) * f.e_c_2[this.a_c][this.d_c_4] >> 8);
      if (this.F < 0) {
         this.F = 0;
      } else {
         if (this.F > 65536) {
            this.F = 65536;
         }
      }
   }

   public static final void b_1(int var0) {
      int var1 = f.b_c_6.length;

      while (var1-- > 0) {
         c var2 = f.b_c_6[var1];
         int var3 = (var0 << 2) * (256 + f.e_c_2[var2.a_c][var2.d_c_4]);
         var2.F = h.b(65536, var2.F + var3);
      }
   }

   public final void a_1(int var1, int var2) {
      boolean var3 = false;
      int var5 = var2;
      int var4 = var1;
      d var8 = this.a_c_9;

      for (int var6 = 1; var6 < 6; var6++) {
         var8.a(var4, var5, var6, true);
      }

      if (this.a(true)) {
         this.a_c_9.a(var1, var2, 6, true);
      }

      this.a_c_9.a(var1, var2, 7, true);
      if ((this.j_c & 1) != 0) {
         this.a_c_9.a(var1, var2, this.a_c_9.i_c - 1, true);
      }

      if (!f.a_c_3) {
         this.a_c_9.a_1();
      }

      byte var7;
      if (f.e_c_3 && this == f.c_c_4) {
         var7 = 0;
         if (b.b_c_2[36] == 1) {
            b.a(f.c_c_4.a_c_4.trim(), var1, var2 - 48, 17);
            if ((f.c_c_4.c_c_1 & 8) != 0) {
               b.a(b.g_c_7, b.hh);
               b.a(f.c_c_4.a_c_4.trim(), var1, var2 - 48, 17);
               b.a(b.a_c_14, b.c_c_10);
            }
         }

         f.x[18] = var1;
         f.x[19] = var2;
      } else {
         if (!f.e_c_3 || this != f.c_c_9[b.j_c_3]) {
            return;
         }

         if ((this.u & 1) == 0) {
            var7 = 6;
            if (b.b_c_2[36] == 1) {
               b.a(f.c_c_9[b.j_c_3].a_c_4.trim(), var1, var2 - 48, 17);
               if ((f.c_c_9[b.j_c_3].c_c_1 & 8) != 0) {
                  b.a(b.g_c_7, b.hh);
                  b.a(f.c_c_9[b.j_c_3].a_c_4.trim(), var1, var2 - 48, 17);
                  b.a(b.a_c_14, b.c_c_10);
               }
            }
         } else {
            var7 = 12;
         }
      }

      b.a_c_4.drawRegion(f.d_c_6, 0, var7, 10, 6, 0, var1, var2 - 36, 17);
   }

   public final void f_1() {
      this.a(false);
      if (!f.a_c_3) {
         this.a_c_9.a_1();
      }
   }

   private final boolean a(boolean var1) {
      if (e.a_c_2 != this) {
         return false;
      } else if (this.a_c_9.a_3(6) == 0) {
         e.a_c_2 = null;
         if (var1) {
            f.a(e.a_c, e.b_c, e.c_c, f.b_c_4);
            e.a(f.e_c_1, f.f_c_1);
         }

         return false;
      } else {
         int var1i = (this.a_c_9.a_2(6) << 1) + this.a_c_9.a_3(6);
         int var2 = (this.a_c_9.b(6) << 1) + this.a_c_9.b_1(6);
         int var5;
         var2 = (var5 = (e.c_c * 4197 >> 8) + (var2 << 7)) * -37744 / (var5 * 208 + 77482682 >> 8);
         var1i = var1i * (var2 * 208 - -9662464) / 1040036;
         if (f.b_c_4) {
            e.a_c = this.k_c - var1i;
         } else {
            e.a_c = this.k_c + var1i;
         }

         e.b_c = this.l_c + var2;
         return true;
      }
   }

   public final void b_1(int var1, int var2) {
      this.a_c_9.a_1(this.am);
      this.a_c_9.a(var1, var2, 0, true);
   }

   public final void g_1() {
      int var1 = h.c(this.r);
      int var2 = h.b(this.r);
      Object var3 = null;
      long var9 = 1L << (this.a_c_9.c_c >> 1);
      boolean var5 = (4599021225291808768L & var9) != 0L;
      boolean var6 = (79965384744108032L & var9) != 0L;
      boolean var7 = (26422651387904L & var9) != 0L;
      int var8 = h.a(var1);
      if (var2 >= 0) {
         if ((var2 < var8 >> 1 || var6) && !var7) {
            this.am = 2;
         } else if ((var2 < var8 << 1 || var5) && !var6) {
            this.am = 3;
         } else {
            this.am = 4;
            if ((517530419200L & var9) == 0L) {
               this.a_c_9.f_c = 0;
               return;
            }
         }
      } else if ((var2 > -(var8 >> 1) || var6) && !var7) {
         this.am = 2;
      } else if ((var2 > -(var8 << 1) || var5) && !var6) {
         this.am = 1;
      } else {
         this.am = 0;
         if ((517530419200L & var9) == 0L) {
            this.a_c_9.f_c = 0;
            return;
         }
      }

      if (var1 >= 0 ^ f.b_c_4) {
         this.a_c_9.f_c = 0;
      } else {
         this.a_c_9.f_c = 2;
      }
   }

   public final void h() {
      int var1;
      if ((this.j_c & 1) != 0) {
         var1 = 2;
         if (d_c_5 == null && b_c_7 == null) {
            d_c_5 = f.a(59637, 19980);
            b_c_7 = f.a_1(79617, 248);
         }

         this.a_c_9 = new d(9, d_c_5, b_c_7);
         int var10001 = this.a_c_9.i_c - 1;
         Image var4 = f.c_c_8;
         int var2 = var10001;
         this.a_c_9.a_c_4[var2] = var4;
         var10001 = this.a_c_9.i_c - 1;
         byte[] var9 = f.f_c_4;
         var2 = var10001;
         this.a_c_9.a_c_2[var2] = var9;
      } else {
         var1 = this.a_c;
         if (c_c_3 == null) {
            c_c_3 = f.a(22297, 37152);
            a_c_10 = f.a_1(59449, 188);
         }

         this.a_c_9 = new d(8, c_c_3, a_c_10);
      }

      int var6 = 0;
      Object var7 = null;
      this.a_c_9.e_c = 33;
      var6 = (this.f_c & 12) >> 2;
      int var3;
      if ((var3 = this.f_c & 3) >= 3) {
         var3 = 2;
      }

      Image var10 = f.b_c_10;
      this.a_c_9.a_c_4[0] = var10;
      var10 = f.c_c_7[var1];
      this.a_c_9.a_c_4[1] = var10;
      var10 = f.a_c_10[var3];
      this.a_c_9.a_c_4[2] = var10;
      var10 = f.c_c_7[var1];
      this.a_c_9.a_c_4[3] = var10;
      var10 = f.b_c_9[var6];
      this.a_c_9.a_c_4[4] = var10;
      var10 = f.a_c_10[var3];
      this.a_c_9.a_c_4[5] = var10;
      var10 = e.a_c_5;
      this.a_c_9.a_c_4[6] = var10;
      var10 = f.a_c_10[var3];
      this.a_c_9.a_c_4[7] = var10;
      byte[] var18 = f.e_c_4;
      this.a_c_9.a_c_2[0] = var18;
      byte[] var19 = f.a_c_11[var1];
      this.a_c_9.a_c_2[1] = var19;
      byte[] var20 = f.c_c_6;
      this.a_c_9.a_c_2[2] = var20;
      byte[] var21 = f.a_c_11[var1];
      this.a_c_9.a_c_2[3] = var21;
      byte[] var22 = f.d_c_5;
      this.a_c_9.a_c_2[4] = var22;
      byte[] var23 = f.c_c_6;
      this.a_c_9.a_c_2[5] = var23;
      byte[] var24 = e.a_c_6;
      this.a_c_9.a_c_2[6] = var24;
      byte[] var25 = f.c_c_6;
      this.a_c_9.a_c_2[7] = var25;
   }

   private final void r() {
      this.at = 96;
      this.o = 0;
      this.p = 0;
      if ((f.z_c_1 & 16) != 0) {
         aq = 80;
      } else {
         aq = 48;
      }

      if ((f.z_c_1 & 64) != 0) {
         aq = -aq;
      }

      aq &= 255;
      this.k_c = e.a_c - (512 * h.c(aq) >> 8);
      this.l_c = e.b_c - (512 * h.b(aq) >> 8);
      this.n();
   }

   private final void s() {
      this.o = 0;
      this.p = 0;
      if ((f.z_c_1 & 16) != 0) {
         this.k_c = e.a_c - 960;
         aq = 0;
      } else {
         this.k_c = e.a_c + 960;
         aq = 128;
      }

      this.l_c = e.b_c;
      this.n();
   }

   private final void t() {
      this.at = -1;
      this.o = 0;
      this.p = 0;
      if (this.a_c == 0) {
         this.k_c = -160;
         this.r = 0;
      } else {
         this.k_c = 160;
         this.r = 128;
      }

      this.l_c = 0;
      this.n();
   }

   private final void u() {
      this.at = -1;
      this.o = 0;
      this.p = 0;
      this.k_c = e.a_c;
      this.l_c = e.b_c;
      this.n();
      e.a_c_2 = this;
      e.c_c = 512;
      if ((f.z_c_1 & 2) != 0) {
         this.r = 64;
      } else {
         this.r = -64;
      }

      if ((f.z_c_1 & 2) != 0) {
         this.f(this.k_c, this.l_c + 256);
      } else {
         this.f(this.k_c, this.l_c - 256);
      }
   }

   public final void c(int var1, int var2) {
      this.k_c = e.a_c + var1;
      this.l_c = e.b_c;
      if (this.l_c < 0) {
         this.l_c += var2;
      } else {
         this.l_c -= var2;
      }

      this.n();
   }

   private final void v() {
      if (f.c_c_4 == this) {
         this.a_1(0, true);
      } else if (f.b_c_7 != this) {
         if (f.i_c_3 == this.a_c) {
            this.a_1(16, true);
         } else {
            this.a_1(17, true);
         }
      } else if (f.w_c_2 == 3) {
         boolean var10 = false;
         Object var8 = null;
         this.ax = 0;
      } else if (f.w_c_2 != 9) {
         this.ao++;
         int var1 = this.c();
         boolean var2 = f.d_c_8[this.a_c] != null && f.d_c_8[this.a_c] != this;
         if ((this.ao >= 0 || (var1 & 256) != 0) && this.a_c != b.i_c_3) {
            boolean var3;
            int var4;
            if (var3 = this.ao < 8388607) {
               var4 = 2;
            } else {
               var4 = 1;
            }

            int var5 = !var3 || (var1 & 256) != 0 ? 1 : 0;
            boolean var6 = !var3 || (var1 & 32) == 0;
            boolean var7 = !var3 || (var1 & 64) != 0;
            if ((var1 & 1) != 0) {
               if (var5 != 0 && this.a(16, false)) {
                  return;
               }

               if (var2 && (this.a(f.d_c_8[this.a_c], 0, 448, var3, 16) || this.a(f.d_c_8[this.a_c], true, 16))) {
                  return;
               }

               c var11;
               if ((var11 = this.a(0, 448, true, true)) != null && (this.a(var11, 0, 448, var3, 16) || this.a(var11, true, 16))) {
                  return;
               }
            } else if ((var1 & 2) != 0) {
               if (var2 && (this.a(f.d_c_8[this.a_c], true, 16) || this.a(f.d_c_8[this.a_c], 0, 448, true, 16))) {
                  return;
               }

               c var12;
               if ((var12 = this.a(0, 448, true, true)) != null) {
                  if (this.a(var12, true, 16)) {
                     return;
                  }

                  if (var7 && this.b(var12, true, 16)) {
                     return;
                  }
               }

               if (this.a(0, 448, 2, 16)) {
                  return;
               }

               if (var7 && this.a(1100, 448, var4, 16)) {
                  return;
               }

               if (var6 && this.q >= 62 && this.a_c == 1 ^ this.o < 0 && this.a(1100, 448, 1, 16)) {
                  return;
               }
            } else if ((var1 & 4) != 0) {
               if (f.f_c_6[this.a_c] != null && f.f_c_6[this.a_c] != this && this.f(16)) {
                  return;
               }

               if (var2 && (this.a(f.d_c_8[this.a_c], true, 16) || this.a(f.d_c_8[this.a_c], 0, 448, true, 16))) {
                  return;
               }

               c var13;
               if ((var13 = this.a(0, 448, true, true)) != null) {
                  if (this.a(var13, true, 16)) {
                     return;
                  }

                  if (var7 && this.b(var13, true, 16)) {
                     return;
                  }
               }

               if (this.a(0, 448, 2, 16)) {
                  return;
               }

               if (var7 && this.a(1100, 448, var4, 16)) {
                  return;
               }
            } else if ((var1 & 8) != 0) {
               if (var2 && (this.a(f.d_c_8[this.a_c], true, 16) || this.a(f.d_c_8[this.a_c], 0, 448, true, 16))) {
                  return;
               }

               c var14;
               if ((var14 = this.a(0, 448, true, true)) != null && (this.a(var14, true, 16) || this.b(var14, true, 16))) {
                  return;
               }

               if (this.a(0, 448, 2, 16)) {
                  return;
               }

               if (var6 && this.a(1100, 448, var4, 16)) {
                  return;
               }

               if (var7 && this.a_c_1[3] >= 12 && this.a(true, 1024, 16)) {
                  return;
               }
            } else if ((var1 & 16) != 0) {
               if (this.a(true, 0, 16)) {
                  return;
               }

               if (var7) {
                  boolean var10000;
                  if (this.a_c_1[0] < 10) {
                     var10000 = false;
                  } else if ((this.a_c != 0 || this.k_c <= 12032) && (this.a_c != 1 || this.k_c >= -12032)) {
                     var4 = h.c(this.r);
                     var5 = h.b(this.r);
                     var10000 = !(this.a_c == 1 ^ var4 < 0) && h.a(var5) < h.a(var4 << 1) ? this.h(15) : false;
                  } else {
                     var10000 = false;
                  }

                  if (var10000) {
                     return;
                  }
               }

               if (var2 && (this.a(f.d_c_8[this.a_c], true, 16) || this.a(f.d_c_8[this.a_c], 1100, 448, true, 16))) {
                  return;
               }

               c var16;
               if ((var16 = this.a(0, 448, true, true)) != null && this.a(var16, true, 16)) {
                  return;
               }

               if ((var6 || h.a(this.k_c) > 10624 && h.a(this.l_c) < 2345) && this.a(true, -1, 16)) {
                  return;
               }
            }
         }

         if (h.a(this.k_c + 9 * h.c(this.r)) <= 13440 && h.a(this.l_c + 9 * h.b(this.r)) <= 8704 && (var1 & 64) == 0) {
            this.ax = 125;
         } else {
            this.ax = 93;
         }

         if (!this.e_1()) {
            if ((this.B & 4) != 0) {
               this.ax = 0;
               if ((var1 & 16) != 0) {
                  if (this.a_c == 0) {
                     this.f(13440, 0);
                  } else {
                     this.f(-13440, 0);
                  }
               } else if (var2) {
                  this.a_1(f.d_c_8[this.a_c]);
               } else {
                  this.a_1(this.a(1100, 448, false, false));
               }

               this.ao = 8388607;
            } else {
               this.aw = 2;
               if (f.c_c_9[this.a_c] == this) {
                  this.a_1(f.g_c_5[this.a_c][0] - this.k_c, f.g_c_5[this.a_c][1] - this.l_c, false, false);
               } else {
                  this.a_1(this.Z, this.aa, false, false);
               }
            }
         }
      }
   }

   private final void w() {
      if ((this.j_c & 1) != 0) {
         this.a_1(32, true);
      } else if (f.c_c_4 == this) {
         this.a_1(2, true);
      } else if (!this.c_2()) {
         if (!this.e(13)) {
            if (f.c_c_9[this.a_c] != this) {
               if (f.i_c_3 == this.a_c) {
                  this.a_1(16, true);
               } else {
                  this.a_1(17, true);
               }
            } else if (!this.d_1()) {
               if (f.a_c_8 == null || f.a_c_8.a_c == this.a_c || ab + f.d_c_2[this.a_c][9] <= b.p_c_3) {
                  if (f.b_c_7 != null && f.b_c_7.a_c != this.a_c && !f.b_c_7.a_c_5 && (f.b_c_7.B & 2) != 0) {
                     this.a_1(14, true);
                  } else {
                     if (this.a_c != b.i_c_3) {
                        int var1;
                        if (((var1 = this.c()) & 16) != 0 || e.c_c >= 140 && (var1 & 8) != 0) {
                           byte var2;
                           if ((var1 & 16) != 0) {
                              var2 = -1;
                           } else {
                              var2 = 0;
                           }

                           if (this.a(true, var2, 16)) {
                              return;
                           }
                        }

                        if ((var1 & 256) != 0 && this.a(16, false)) {
                           return;
                        }

                        if (e.c_c > 405 && this.a(e.c_c + 256, 288, 1, 16)) {
                           return;
                        }
                     }

                     this.a_1(f.g_c_5[this.a_c][0], f.g_c_5[this.a_c][1], true, true);
                     this.aw = 2;
                     this.ax = 125;
                  }
               }
            }
         }
      }
   }

   private final void x() {
      if (f.c_c_4 == this) {
         this.a_1(2, true);
      } else if (f.c_c_9[this.a_c] == this) {
         this.a_1(15, true);
      } else if (f.i_c_3 != this.a_c) {
         this.a_1(17, true);
      } else if (!this.d_1()) {
         int var1 = f.f_c[this.a_c];
         int var3 = this.s & 31;
         int var4 = this.s & -32;
         int var2;
         if (this.b_c == 0) {
            var2 = -1;
         } else {
            var2 = 1;
         }

         if ((this.a_c != 0 || this.k_c <= f.e_c[this.a_c]) && (this.a_c != 1 || this.k_c >= f.e_c[this.a_c])) {
            if (f.e_c_6[0] != this && f.e_c_6[1] != this) {
               if ((this.j_c & 192) != 0 && f.b_c_7 != null) {
                  if (this.s != -1) {
                     int var18 = this.s;
                     boolean var6 = false;
                     byte var7;
                     if (this.b_c == 0) {
                        var7 = 1;
                     } else {
                        var7 = -1;
                     }

                     if (var3 != var1 + var2) {
                        if (this.a_c == 0) {
                           var2 = var4 + 32 - 1;
                        } else {
                           var2 = var4;
                        }

                        short var15;
                        if (f.f_c_6[this.a_c] != null) {
                           var15 = 12032;
                        } else {
                           var15 = 10624;
                        }

                        for (int var8 = this.s; var2 != var8; var8 += var7) {
                           int var9 = (var8 & 31) * 896 - 14336;
                           if (var8 != this.s && f.g_c_6[var8] <= 0 && (var9 <= var15 || this.a_c != 0) && (var9 >= -var15 || this.a_c != 1)) {
                              short var10;
                              int var11;
                              int var12;
                              short var20;
                              if (this.a_c == 0) {
                                 var20 = f.a_c_15[var8];
                                 var10 = f.a_c_15[this.s];
                                 var11 = var8 & 31;
                                 var12 = var1 - 4;
                              } else {
                                 var20 = f.a_c_15[this.s];
                                 var10 = f.a_c_15[var8];
                                 var11 = var1 + 4;
                                 var12 = var8 & 31;
                              }

                              if (var20 > var10 && var11 > var12) {
                                 var18 = var8;
                                 var6 = false;
                                 break;
                              }
                           }
                        }
                     }

                     if (b_c_3[(this.b_c + this.c_c << 1) + 1] > 0) {
                        var2 = var3 + 32;
                        var4 = var3 + 256;
                     } else {
                        var2 = var3 + 256;
                        var4 = var3 + 512 - 32;
                     }

                     for (int var19 = var2; var4 != var19; var19 += 32) {
                        if (var19 != this.s && f.g_c_6[var19] <= 0 && f.a_c_15[var19] != f.a_c_15[var18] && f.a_c_15[var19] > f.a_c_15[var18] ^ this.a_c != 0) {
                           var18 = var19;
                           var6 = true;
                           break;
                        }
                     }

                     if (var18 != this.s) {
                        this.b(var18, var6);
                        this.as = 1;
                     } else {
                        this.as = 4;
                     }

                     if (f.f_c_6[this.a_c] == null
                        && (this.a_c != 0 || this.k_c >= f.e_c[this.a_c] - 1280)
                        && (this.a_c != 1 || this.k_c <= f.e_c[this.a_c] + 1280)) {
                        this.ax = 93;
                     } else {
                        this.ax = 125;
                     }
                  }
               } else {
                  int var17;
                  if ((this.j_c & 4) != 0) {
                     var17 = f.h_c_4[this.a_c][1];
                  } else if ((this.j_c & 16) != 0) {
                     var17 = f.h_c_4[this.a_c][2];
                  } else {
                     var17 = this.v;
                  }

                  this.a_1(var17, this.w, true, true);
                  if (h.g(var17 - this.k_c, this.w - this.l_c) < 1280) {
                     this.as = 9;
                     this.ax = 37;
                  } else {
                     this.as = 1;
                     this.ax = 93;
                  }
               }
            } else {
               int var5;
               if (f.e_c_6[0] == this) {
                  var5 = f.h_c_3[0];
               } else {
                  var5 = f.h_c_3[1];
               }

               if (this.s == var5) {
                  this.ax = 37;
                  this.as = 4;
               } else {
                  this.b(var5, true);
                  if (h.g(f.t_c_2 - this.k_c, f.u_c_2 - this.l_c) < 1280 && f.f_c_6[this.a_c] == null && f.e_c_7.ax != 125) {
                     this.ax = 93;
                  } else {
                     this.ax = 125;
                  }

                  this.as = 1;
               }
            }
         } else {
            this.b(var4 + var1 + var2, false);
            this.ax = 125;
            this.as = 1;
         }
      }
   }

   private final void y() {
      if (f.c_c_4 == this) {
         this.a_1(1, true);
      } else if (f.c_c_9[this.a_c] == this) {
         this.a_1(14, true);
      } else if (f.i_c_3 == this.a_c) {
         this.a_1(16, true);
      } else {
         if (this.b_c_2 != null) {
            if ((b.p_c_3 & 3) == 0) {
               int var1;
               int var2;
               if (this.b_c_2 == f.c_c_9[1 - this.a_c]) {
                  var1 = f.g_c_5[1 - this.a_c][0];
                  var2 = f.g_c_5[1 - this.a_c][1];
                  int var17 = f.d_c_2[this.a_c][4];
                  Object var12 = null;
                  this.ax = var17;
               } else {
                  var1 = this.b_c_2.k_c;
                  var2 = this.b_c_2.l_c;
                  if (f.f_c_6[1 - this.a_c] == null && !(this.a_c == 1 ^ this.k_c >= this.b_c_2.k_c)) {
                     int var16 = h.b(h.a(this.b_c_2.q, 37), f.d_c_2[this.a_c][4]);
                     Object var11 = null;
                     this.ax = var16;
                  } else {
                     int var4 = f.d_c_2[this.a_c][4];
                     Object var3 = null;
                     this.ax = var4;
                  }
               }

               int var13;
               if (this.a_c == 0) {
                  var13 = -13440;
               } else {
                  var13 = 13440;
               }

               int var5;
               int var18;
               int var10000;
               var13 -= var1;
               var18 = 0 - var2;
               var5 = h.h(var13, var18);
               label91:
               if (f.w_c_2 != 10 && f.w_c_2 != 6 && f.w_c_2 != 9) {
                  int var7 = 0;
                  if ((this.j_c & 6) != 0) {
                     var7 = f.d_c_2[this.a_c][1];
                  } else if ((this.j_c & 56) != 0) {
                     var7 = f.d_c_2[this.a_c][2];
                  } else {
                     if ((this.j_c & 192) == 0) {
                        var10000 = 0;
                        break label91;
                     }

                     var7 = f.d_c_2[this.a_c][3];
                  }

                  var10000 = var7 + (512 - (this.a_c_1[2] << 5));
               } else {
                  var10000 = (this.j_c & 6) != 0 ? 768 : ((this.j_c & 56) != 0 ? 768 : ((this.j_c & 192) != 0 ? 768 : 0));
               }

               int var6 = var10000;
               var13 = var13 * var6 / var5;
               var18 = var18 * var6 / var5;
               var1 += var13;
               var2 += var18;
               this.a_1(var1, var2, true, true);
               this.as = 1;
            }
         } else {
            if (f.w_c_2 == 6) {
               this.a_1(30, true);
               return;
            }

            this.a_1(this.v, this.w, true, true);
            if (f.f_c_6[1 - this.a_c] == null && h.h(this.v - this.k_c, this.w - this.l_c) <= 2560 && e.a_c != f.e_c[1 - this.a_c]) {
               this.ax = 37;
               this.as = 9;
            } else {
               this.ax = f.d_c_2[this.a_c][4];
               this.as = 1;
            }
         }

         int var9 = this.az;
         if (this.a_c == 0 && var9 < -12032) {
            var9 = -12032;
            this.as = 1;
         } else if (this.a_c == 1 && var9 > 12032) {
            var9 = 12032;
            this.as = 1;
         }

         this.a_1(var9, this.aA, true, true);
      }
   }

   private final void z() {
      if (f.w_c_2 == 2) {
         this.a_1(16, true);
      } else if (f.d_c_4 == null) {
         this.a_1(0, 0, false, false);
      } else {
         int var1 = this.k_c;
         int var2 = this.l_c;
         boolean var3 = false;
         if (f.d_c_4.k_c > e.a_c ^ this.k_c < e.a_c) {
            if (this.k_c < e.a_c) {
               var3 = true;
               var1 = e.a_c + 768;
            } else if (this.k_c > e.a_c) {
               var3 = true;
               var1 = e.a_c - 768;
            }
         }

         if (e.b_c > 0) {
            if (f.d_c_4.l_c > e.b_c - 2560 ^ this.l_c < e.b_c - 2560) {
               if (this.l_c > e.b_c - 2560) {
                  var3 = true;
                  var2 = e.b_c - 3840;
               } else if (this.l_c < e.b_c - 2560) {
                  var3 = true;
                  var2 = e.b_c - 1280;
               }
            }
         } else if (f.d_c_4.l_c > e.b_c + 2560 ^ this.l_c < e.b_c + 2560) {
            if (this.l_c < e.b_c + 2560) {
               var3 = true;
               var2 = e.b_c + 3840;
            } else if (this.l_c > e.b_c + 2560) {
               var3 = true;
               var2 = e.b_c + 1280;
            }
         }

         if (var3) {
            this.a_1(var1, var2, true, true);
         }

         if (this.a_c == b.i_c_3) {
            if (this.ao != 0) {
               this.ao--;
               return;
            }

            if ((b.c_c_1[4] & 393216) != 0) {
               f.c_c_4.a_1(26, false);
               f.c_c_4 = this;
               this.a_1(6, true);
            }
         }
      }
   }

   private final void A() {
      if (e.i_c != 0) {
         this.a_1(16, true);
      } else {
         if (f.b_c_7 != null) {
            f.b_c_7.a(this.k_c, this.l_c, 0, 528, 224, false);
            if (f.b_c_7.a_1(0)) {
               boolean var8 = false;
               Object var7 = null;
               this.ax = 0;
               this.a_1(0, 0, false, false);
               return;
            }

            int var1 = f.a_4(f.b_c_7.k_c, f.b_c_7.l_c);
            byte var2;
            if (e.b_c > 0) {
               var2 = 1;
            } else {
               var2 = -1;
            }

            byte var3;
            if (this.a_c == 0) {
               var3 = 1;
            } else {
               var3 = -1;
            }

            for (int var4 = 0; var4 < f.a_c.length; var4 += 2) {
               int var5 = var3 * f.a_c[var4];
               int var6 = var2 * f.a_c[var4 + 1];
               f.d(var1 + var5 + (var6 << 5));
               if (h.a(f.t_c_2) < 13440) {
                  f.b_c_7.a(f.t_c_2, f.u_c_2, 0, 528, 224, false);
                  if (f.b_c_7.a_1(0)) {
                     this.ax = 93;
                     this.a_1(f.t_c_2, f.u_c_2, true, true);
                     return;
                  }
               }
            }
         }
      }
   }

   private final void B() {
      if (this.ao != 0) {
         this.ao--;
      } else {
         f_c_1 = true;
         this.i_1(6);
      }
   }

   private final void C() {
      if (f.b_c_7 != null) {
         if ((this.j_c & 1) != 0 || f.c_c_3 != 4 && f.c_c_3 != 5) {
            if (f.w_c_2 != 6 || (this.j_c & 1) != 0 || f.c_c_9[this.a_c] == this) {
               if (b.a_c_17 != 32) {
                  if (this.ao == 0 || f.v_c_2 != 9 && f.w_c_2 != 9 && f.v_c_2 != 10 && f.w_c_2 != 10) {
                     if ((this.j_c & 1) != 0) {
                        this.a_1(32, true);
                     } else if (f.i_c_3 == this.a_c) {
                        this.a_1(16, true);
                     } else {
                        this.a_1(17, true);
                     }
                  } else {
                     this.ao--;
                  }
               }
            }
         }
      }
   }

   private final void D() {
      boolean var1;
      switch (f.w_c_2) {
         case 6:
            var1 = e.a_c > -10624 && e.a_c < 10624 || f.c_c_9[this.a_c] == this;
            break;
         case 10:
            var1 = f.a_c_8 != null;
            break;
         default:
            var1 = true;
      }

      if (var1) {
         this.a_1(16, false);
      } else if ((this.J & 1) == 0) {
         this.a_1(this.k_c + e_c_3[this.J], this.l_c + e_c_3[this.J + 1], true, true);
         this.J++;
      } else {
         if (this.aB < 256) {
            if (this.ao != 0) {
               this.ao--;
               return;
            }

            this.ao = h.c(0, 16);
            this.J = ++this.J % e_c_3.length;
         }
      }
   }

   private final void E() {
      if (this.ao != 0) {
         this.ao--;
      } else if (f.y_c_1 >= 3) {
         this.i_1(10);
      }
   }

   private final void F() {
      if (e.k_c != 0) {
         this.ax = 0;
      } else if (!this.g()) {
         if ((this.B & 4) != 0) {
            if (this.ao < 4) {
               this.ao++;
            } else {
               this.ao = 0;
               this.a_1(this.a(1100, 400, false, false));
            }
         } else {
            int var1;
            int var2;
            if (f.c_c_9[this.a_c] == this) {
               var1 = f.g_c_5[this.a_c][0];
               var2 = f.g_c_5[this.a_c][1];
               if ((var1 - this.k_c) * h.c(this.r) + (var2 - this.l_c) * h.b(this.r) > h.h(var1 - this.k_c, var2 - this.l_c) * X) {
                  this.ax = f.d_c_2[this.a_c][14];
               } else {
                  this.ax = f.d_c_2[this.a_c][13];
               }
            } else if (f.c_c_9[1 - this.a_c] != null) {
               var1 = f.g_c_5[1 - this.a_c][0];
               var2 = f.g_c_5[1 - this.a_c][1];
               this.ax = f.d_c_2[this.a_c][14];
            } else {
               var1 = e.a_c;
               var2 = e.b_c;
               this.ax = f.d_c_2[this.a_c][14];
            }

            this.a_1(var1, var2, true, false);
            if (!this.a_1()) {
               this.a_1(32, true);
            }
         }
      }
   }

   private final void G() {
      if (e.k_c != 0) {
         boolean var19 = false;
         Object var15 = null;
         this.ax = 0;
         this.aw = 2;
      } else if (!this.g()) {
         int var1;
         if (this.a_c == 0) {
            var1 = -13440;
         } else {
            var1 = 13440;
         }

         int var2;
         int var3;
         if (f.c_c_9[this.a_c] == null
            || f.c_c_9[1 - this.a_c] != null
               && f.g_c_5[this.a_c][3] >= f.g_c_5[1 - this.a_c][3]
               && (f.g_c_5[this.a_c][3] != 40 || f.g_c_5[this.a_c][4] >= f.g_c_5[1 - this.a_c][4])) {
            if (f.c_c_9[1 - this.a_c] != null) {
               var2 = f.c_c_9[1 - this.a_c].k_c;
               var3 = f.c_c_9[1 - this.a_c].l_c;
            } else {
               var2 = e.a_c;
               var3 = e.b_c;
            }
         } else {
            var2 = f.c_c_9[this.a_c].k_c;
            var3 = f.c_c_9[this.a_c].l_c;
         }

         var2 -= var1;
         this.f(this.k_c + var2, this.l_c + var3);
         if (this.o * var1 > 0) {
            boolean var5 = false;
            Object var4 = null;
            this.ax = 93;
         } else {
            int var16 = f.d_c_2[this.a_c][13];
            Object var12 = null;
            this.ax = var16;
         }

         if (h.a(var2) < 256 && h.a(var3) < 256) {
            this.a_1(this.Z, this.aa, false, false);
         } else {
            int var13;
            if ((this.a_c == 0 && e.a_c < f.e_c[1] + 256 || this.a_c == 1 && e.a_c > f.e_c[0] - 256)
               && f.c_c_9[1 - this.a_c] != null
               && (f.c_c_9[1 - this.a_c].B & 2) != 0) {
               var13 = f.d_c_2[this.a_c][15];
            } else if ((this.a_c != 0 || f.e_c[1] <= -2560) && (this.a_c != 1 || f.e_c[0] >= 2560)) {
               if (this.a_c == 0 && f.e_c[1] < -7680 || this.a_c == 1 && f.e_c[0] > 7680) {
                  if (b.a_c_17 == 32) {
                     var13 = 384;
                  } else {
                     var13 = 768;
                  }
               } else {
                  int var17;
                  if (this.a_c == 0) {
                     var17 = (2560 + f.e_c[1] << 8) / -5120;
                  } else {
                     var17 = (2560 - f.e_c[0] << 8) / -5120;
                  }

                  var13 = 3072 + (var17 * -2304 >> 8);
               }
            } else {
               var13 = 3072;
            }

            var2 >>= 4;
            var3 >>= 4;
            int var18 = var2 << 10 >> 8;
            int var6 = var3 * var13 >> 8;
            int var14;
            var1 = ((var14 = (var13 << 10) / h.e(var18 * var18 + var6 * var6)) * var2 >> 8) + var1;
            var2 = var14 * var3 >> 8;
            this.a_1(var1, var2, true, true);
            if (b.p_c_3 >= ab + (1 * (15 - this.a_c_1[5]) >> 2) && this.a_1()) {
               this.a_1(33, true);
            }
         }
      }
   }

   private final void H() {
      if (this.ao != 0) {
         this.ao--;
      } else {
         if (aJ == 0) {
            this.i_1(2);
         }
      }
   }

   private final void I() {
      this.at = -1;
      this.o = 0;
      this.p = 0;
      this.f(0, this.l_c);
      this.as = 1;
      this.ax = 62;
      if (this.a_c == 0) {
         this.a_1(-12288, this.l_c, true, true);
      } else {
         this.a_1(12288, this.l_c, true, true);
      }

      e.a_c_2 = this;
      e.c_c = 31;
      if (this.G != 10) {
         this.ao = 0;
      }

      if (f.w_c_2 == 2 || f.w_c_2 == 6) {
         f.a(this.a_c, false);
         f.e(8);
      }
   }

   private final void J() {
      this.ao++;
      int var1 = h.c(this.r);
      if ((this.a_c != 0 || var1 > h.c(32)) && (this.a_c != 1 || var1 < -h.c(32))) {
         if ((this.a_c != 0 || this.k_c <= -11776) && (this.a_c != 1 || this.k_c >= 11776)) {
            if (this.ao > 48) {
               if (f.w_c_2 == 2) {
                  this.a_1(32, true);
                  return;
               }

               if (f.w_c_2 == 8 && (h.c(0, 4) != 0 || !this.a(e.c_c, 224, 2, 32))) {
                  this.a(32, false);
                  return;
               }
            } else if (f.c_c_4 == this) {
               this.a_1(10, true);
            }
         } else {
            this.at = -2;
         }
      }
   }

   private final void K() {
      if (this.I != 10 && this.I != 35) {
         this.aw = 2;
         this.at = 0;
         if (f.w_c_2 == 8) {
            f.e(2);
         }
      }
   }

   private final void L() {
      if (f_c_1) {
         this.at = -2;
         if (this.a_c == 0) {
            this.a_1(-13184, 0, true, true);
         } else {
            this.a_1(13184, 0, true, true);
         }
      }

      if (f.b_c_7 != null) {
         if (ae == 0) {
            if (this.ao != 0) {
               this.ao--;
               this.f();
            } else {
               this.a_1(32, true);
            }
         } else {
            if ((ae == 1 || ae == 2) ^ this.a_c == 0) {
               this.ac = this.r - 64 & 0xFF;
            } else {
               this.ac = this.r + 64 & 0xFF;
            }

            this.ad = 256;
            switch (ae) {
               case 1:
                  this.a_1(38, 35, 38);
                  return;
               case 2:
                  this.a_1(38, 34, 38);
                  return;
               case 3:
                  this.a_1(38, 36, 38);
                  return;
               case 4:
                  this.a_1(38, 33, 38);
            }
         }
      }
   }

   public final void a_1(int var1, boolean var2) {
      if (var1 != 38 && var1 != 19) {
         if (this.I == 38 && !var2) {
            this.an = var1;
         } else {
            this.I = var1;
            if (b.a_c_17 == 16 && 7 <= f.n_c_1 && this.a_c == b.j_c_3 && b.j_c_3 == f.i_c_3 && (17 == var1 || 13 == var1)) {
               this.I = 30;
               return;
            }
         }
      }
   }

   public final void a_1(boolean var1) {
      if (var1) {
         int var1i = h.c(0, 6);
         if (var1i < 2) {
            if (var1i == 0) {
               this.K = 0;
               return;
            }

            this.K = 1;
            return;
         }

         if (var1i >= 4) {
            this.K = 5;
            return;
         }
      } else if (h.c(0, 5) == 0) {
         this.K = 1;
         return;
      }

      this.K = 3;
   }

   private final void M() {
      if (this.at != -1) {
         if (f.w_c_2 != 16 && c_c_4 != null && c_c_4 != this) {
            if (this.aB > this.ax || c_c_4.at != -1) {
               int var1 = (this.e_c & 3) << 6;
               if (M > 0) {
                  var1 = -var1;
               }

               this.a_1(this.az, c_c_4.l_c + var1, true, true);
               return;
            }
         } else if (this.aB > this.ax) {
            return;
         }

         this.at = -1;
         this.o = 0;
         this.p = 0;
      }
   }

   private final void i_1(int var1) {
      this.I = 19;
      ap = var1;
   }

   private final void N() {
      if ((this.at & 1) != 0) {
         if (b.f_c_4 != 0 || f.a_c_7 != null) {
            return;
         }

         boolean var2 = false;
         Object var1 = null;
         this.at = -2;
      }

      byte var4;
      if (f.c_c_3 == 4 || f.c_c_3 == 5) {
         var4 = 29;
      } else if ((this.j_c & 1) != 0) {
         var4 = 32;
      } else {
         var4 = 16;
      }

      c_1();
      switch (ap) {
         case 0:
            this.a(0, 400, 0, var4);
            return;
         case 1:
            int var8;
            short var11;
            if ((var8 = 288 + (b_c_5[3] * 288 >> 8)) > 400) {
               var11 = 2000;
            } else {
               var11 = 1100;
            }

            this.b(var11, var8, var4);
            return;
         case 2:
            if (h.c(0, 4) != 0 || !this.a(0, 400, 2, var4)) {
               this.a(var4, false);
               return;
            }
            break;
         case 3:
            int var7 = this.r;
            this.r = aq;
            if (this.k_c < 0 ^ this.l_c > 0) {
               this.r -= 25;
            } else {
               this.r += 25;
            }

            this.a(1400, 288 + (b_c_5[3] * 288 >> 8), var4);
            this.r = var7;
            return;
         case 4:
            int var6 = this.r;
            if (this.k_c < 0 ^ this.l_c > 0) {
               this.r -= 25;
            } else {
               this.r += 25;
            }

            this.a(1400, 576, 0, var4);
            this.r = var6;
            return;
         case 5:
            this.g_1(var4);
            return;
         case 6:
            this.a(false, -1, var4);
            return;
         case 7:
            if (this.b_2()) {
               int var5;
               if (b_c_5[3] < 153) {
                  var5 = 400 + (b_c_5[3] * 133 >> 8);
               } else {
                  var5 = 480;
               }

               int var3;
               if (b_c_5[3] <= 153) {
                  var3 = 28 + (b_c_5[3] * 47 >> 8);
               } else {
                  var3 = 66 + ((b_c_5[3] - 153) * 69 >> 8);
               }

               ag = h.c(this.r);
               ah = h.b(this.r);
               ai = var3;
               if ((var3 = h.b(ag, ah, ai)) != 0) {
                  var3 = (var5 << 8) / var3;
                  ag = ag * var3 >> 8;
                  ah = ah * var3 >> 8;
                  ai = ai * var3 >> 8;
                  aj = var5;
                  this.d(var4);
               }
            }

            return;
         case 8:
            this.a(0, 400, 0, var4);
            return;
         case 9:
            this.b(1100, 288 + (b_c_5[3] * 160 >> 8), var4);
            return;
         case 10:
            if (this.a_c == 0 && this.k_c < 4480 || this.a_c == 1 && this.k_c > -4480 || !this.a(true, 0, var4)) {
               this.a(1100, 400, 0, var4);
               return;
            }
            break;
         default:
            this.a_1(var4, true);
      }
   }

   public static final void i() {
      b.a_1(0, 866);
      int var3 = 0;
      var3++;
      int var10000 = (b.a_c_9[0] & 255) << 8;
      var3++;
      short var0;
      a_c_11 = new short[var0 = (short)(var10000 | b.a_c_9[1] & 255)][][];

      for (int var4 = 0; var4 < var0; var4++) {
         short var1 = (short)((b.a_c_9[var3++] & 255) << 8 | b.a_c_9[var3++] & 255);
         a_c_11[var4] = new short[var1][];
         short var2 = (short)((b.a_c_9[var3++] & 255) << 8 | b.a_c_9[var3++] & 255);

         for (int var5 = 0; var5 != var1; var5++) {
            a_c_11[var4][var5] = new short[var2];

            for (int var6 = 0; var6 < var2; var6++) {
               a_c_11[var4][var5][var6] = (short)((b.a_c_9[var3++] & 255) << 8 | b.a_c_9[var3++] & 255);
            }
         }
      }
   }

   private final void O() {
      boolean var1 = this.a_c_9.a();
      Object var4 = null;
      int var2 = this.a_c_9.h_c;
      boolean var3 = false;
      switch (this.O) {
         case 0:
         case 1:
         case 2:
         case 3:
            if (var1 && e.a_c_2 == this) {
               this.C = this.o >> 1;
               this.D = this.p >> 1;
               this.E = 0;
               e.a(this, false);
            }

            this.g(-1);
            break;
         case 4:
         case 5:
            if (var2 == 3) {
               if ((this.B & 4) != 0) {
                  e.a(this, true);
                  ab = b.p_c_3;
               }

               var3 = true;
            } else if (var2 == 12) {
               this.a_c_9.a(2, true);
            }
            break;
         case 6:
            if (var2 == 4) {
               if ((this.B & 4) != 0) {
                  e.a(this, true);
                  ab = b.p_c_3;
               }

               var3 = true;
            }
            break;
         case 7:
            if (var2 == 4) {
               if ((this.B & 4) != 0) {
                  e.a(this, true);
                  ab = b.p_c_3;
               }

               var3 = true;
            }
            break;
         case 8:
            if (var2 == 5) {
               if ((this.B & 4) != 0) {
                  e.a(this, true);
                  ab = b.p_c_3;
               }

               var3 = true;
            }
            break;
         case 9:
            if (var2 <= 1) {
               this.q();
               if (var2 == 1) {
                  if ((this.B & 4) != 0) {
                     e.a(this, true);
                     ab = b.p_c_3;
                  }

                  var3 = true;
               }
            }
            break;
         case 10:
            if (var2 == 12) {
               this.a_c_9.a(1, true);
            }
            break;
         case 11:
            if (var2 == 14 && e.a_c_2 == this) {
               e.a(this, true);
            }
            break;
         case 12:
            if (var2 == 13 && e.a_c_2 == this) {
               e.a(this, false);
            }
            break;
         case 13:
            int var22 = f.b_c_6.length;

            while (var22-- > 0) {
               c var31;
               if ((var31 = f.b_c_6[var22]) != this && (var31.j_c & 1) == 0 && (var31.H != 38 || var31.O != 14 && var31.O != 10)) {
                  int var53 = this.k_c - var31.k_c;
                  int var62 = this.l_c - var31.l_c;
                  if (h.h(var53, var62) < 480) {
                     if (var31.a_c != this.a_c) {
                        if (e.a_c_2 != this && var31.H == 38 && var31.O == 21) {
                           f.a(this, this.k_c, this.l_c, 1);
                           var31.a_1(38, 14, 18);
                        } else {
                           var31.a_1(38, 10, 18);
                        }
                     } else {
                        var31.a_1(38, 10, 18);
                     }
                  }
               }
            }

            this.B |= 8;
            if (this.t < 480 && e.c_c < 140) {
               e.a_c_2 = this;
               e.h_c = 0;
               e.i_c = 0;
               e.j_c = 0;
            }

            if (var1) {
               if (e.a_c_2 != this) {
                  this.a_1(38, 30, 32);
                  return;
               }

               this.a_1(38, 30, 35);
               return;
            }
            break;
         case 14:
            if (var1) {
               this.a_1(38, 30, this.an);
               return;
            }

            if (var2 >= 12) {
               if (var2 == 15) {
                  this.a_c_9.a(16, true);
               }
            } else {
               this.k_c = this.k_c + this.o;
               this.l_c = this.l_c + this.p;
            }
            break;
         case 15:
            if (var2 <= 1) {
               this.q();
               if (var2 == 1) {
                  if ((this.B & 4) != 0) {
                     e.a(this, true);
                     ab = b.p_c_3;
                  }

                  var3 = true;
               }
            }
            break;
         case 16:
            if (var2 <= 3) {
               this.q();
               this.B |= 8;
               if (var2 == 3) {
                  if (e.c_c >= 405 && e.c_c <= 468 && this.t <= 240) {
                     e.a(this, true);
                     ab = b.p_c_3;
                  }

                  var3 = true;
               }
            }
            break;
         case 17:
            if (var2 <= 3) {
               this.q();
               this.B |= 8;
               if (var2 == 3) {
                  if (e.c_c > 405 && e.c_c <= 530 && this.t <= 240) {
                     e.a(this, true);
                     ab = b.p_c_3;
                  }

                  var3 = true;
               }
            }
            break;
         case 18:
            if (var1) {
               this.a_1(38, 30, this.an);
               return;
            }

            this.k_c = this.k_c + this.o;
            this.l_c = this.l_c + this.p;
            if (var2 <= 9) {
               this.B |= 8;
               if (var2 >= 4) {
                  boolean var21 = false;
                  int var30 = 61440 / this.q;
                  int var52 = this.k_c + (this.o * var30 >> 8);
                  int var61 = this.l_c + (this.p * var30 >> 8);
                  if (h.h(e.a_c - var52, e.b_c - var61) <= 200) {
                     if (var2 < 6) {
                        if (e.c_c >= 312 && e.c_c <= 405) {
                           var21 = true;
                        }
                     } else if (var2 < 8) {
                        if (e.c_c >= 140 && e.c_c <= 312) {
                           var21 = true;
                        }
                     } else if (e.c_c >= 72 && e.c_c <= 202) {
                        var21 = true;
                     }
                  }

                  if (var21) {
                     e.a(this, true);
                     ab = b.p_c_3;
                     var3 = true;
                  }

                  if (var2 <= 9 && f.a_c_8 != this) {
                     var3 = true;
                  }
               }
            } else if (this.q >= 37) {
               this.o >>= 1;
               this.p >>= 1;
               this.q >>= 1;
            } else {
               this.q = 0;
               this.o = 0;
               this.p = 0;
            }
            break;
         case 19:
            if (var2 <= 3) {
               this.B |= 8;
               if (var2 == 3) {
                  if (e.c_c > 0 && e.c_c <= 405 && this.t <= 240) {
                     e.a(this, true);
                     ab = b.p_c_3;
                  }

                  var3 = true;
               }
            }
            break;
         case 20:
            this.B |= 8;
            if (var1) {
               this.a_1(38, 30, this.an);
               return;
            }

            if (var2 == 6) {
               if (e.c_c > 405 && e.c_c < 468 && this.t <= 240 && h.c(0, 4) != 0) {
                  e.a(this, true);
                  ab = b.p_c_3;
               }

               var3 = true;
            }
            break;
         case 21:
            if (var2 == 4) {
               int var19 = h.c(this.r);
               int var29 = h.b(this.r);
               Object var70 = null;
               int var51;
               int var60;
               if (this.a_c_9.c_c >> 1 == 37 ^ h.c(this.r) < 0) {
                  var51 = var19 - var29 >> 1;
                  var60 = var29 + var19 >> 1;
               } else {
                  var51 = var19 + var29 >> 1;
                  var60 = var29 - var19 >> 1;
               }

               this.o = var51 * 125 >> 8;
               this.p = var60 * 125 >> 8;
               ab = b.p_c_3;
               if ((this.B & 4) != 0) {
                  this.j(17);
                  e.a_c_2 = this;
                  e.c_c = 36;
               }

               var3 = true;
            }

            if (var2 < 2 || var2 >= 6) {
               this.k_c = this.k_c + this.o;
               this.l_c = this.l_c + this.p;
            }

            if (var2 > 4) {
               this.g(-1);
            }

            if (var1 && e.a_c_2 == this) {
               int var20;
               if ((var20 = (this.a_c_1[1] >> 2) - 1) < 0) {
                  var20 = 0;
               }

               this.C = this.o + (this.o >> var20);
               this.D = this.p + (this.p >> var20);
               this.E = 0;
               e.a(this, true);
            }
         case 22:
         case 30:
         default:
            break;
         case 23:
            if (var2 >= 1 && this.t <= 276 && e.c_c <= 72 && this.l(2)) {
               if (f.b_c_7 != null && f.b_c_7 != this) {
                  int var18 = this.k_c - f.b_c_7.k_c;
                  int var28 = this.l_c - f.b_c_7.l_c;
                  int var10000 = h.h(var18, var28);
                  boolean var50 = false;
                  if (var10000 <= 640) {
                     if (h.c(this.r) * h.c(f.b_c_7.r) + h.b(this.r) * h.b(f.b_c_7.r) > 0 && f.a_c_1[f.m_c_1][12] > 0 && h.c(0, f.a_c_1[f.m_c_1][12]) == 0) {
                        f.a(this, this.k_c, this.l_c, 0);
                     }

                     f.b_c_7.a_1(38, 10, 18);
                  }
               }

               this.C = h.c(this.r) << 7 >> 8;
               this.D = h.b(this.r) << 7 >> 8;
               if (this.a_c == 0 && h.c(this.r) < 0 || this.a_c == 1 && h.c(this.r) > 0) {
                  this.C = -this.C;
                  this.D = -this.D;
               }

               this.E = 0;
               e.a(this, true);
               ab = b.p_c_3;
            }
            break;
         case 24:
            this.k_c = this.k_c + this.o;
            this.l_c = this.l_c + this.p;
            int var17 = this.k_c + (h.c(this.r) * 160 >> 8);
            int var27 = this.l_c + (h.b(this.r) * 160 >> 8);
            if (var2 >= 1 && var2 <= 6) {
               int var46 = var17 - e.a_c;
               int var59 = var27 - e.b_c;
               var46 = h.h(var46, var59);
               if (e.a_c_2 == null && var46 <= 196 && e.c_c <= 72) {
                  this.C = 0;
                  this.D = 0;
                  if (this.q > 0) {
                     int var67 = 32 + (this.q * 242 >> 8);
                     this.C = this.o * var67 / this.q;
                     this.D = this.p * var67 / this.q;
                  }

                  this.E = 0;
                  e.a(this, true);
               }
            }

            if (var2 <= 6) {
               this.b(var17, var27);
            }

            if (this.q > 0) {
               int var48 = this.q;
               this.q = this.q - this.ar / 6;
               if (this.q < 0) {
                  this.q = 0;
                  this.o = 0;
                  this.p = 0;
               } else {
                  var48 = (this.q << 8) / var48;
                  this.o = this.o * var48 >> 8;
                  this.p = this.p * var48 >> 8;
               }
            }
            break;
         case 25:
         case 26:
            this.k_c = this.k_c + this.o;
            this.l_c = this.l_c + this.p;
            int var43;
            if (var2 < 5) {
               var43 = var2 * 12;
            } else {
               var43 = 60;
            }

            if (this.O == 25) {
               var43 = this.r + var43;
            } else {
               var43 = this.r - var43;
            }

            int var58 = this.k_c + (h.c(var43) * 160 >> 8);
            var43 = this.l_c + (h.b(var43) * 160 >> 8);
            int var66 = var58 - e.a_c;
            int var13 = var43 - e.b_c;
            int var14 = h.h(var66, var13);
            if (var2 >= 2 && var2 <= 5) {
               if (e.a_c_2 == null && var14 <= 196 && e.c_c <= 72) {
                  e.a(var58, var43, 36, false);
                  this.C = 0;
                  this.D = 0;
                  this.E = 0;
                  e.a(this, true);
               }

               this.b(var58, var43);
            }

            if (var2 <= 5) {
               int var15 = this.q;
               this.q = this.q - this.ar / 5;
               if (this.q <= 0) {
                  this.q = 0;
                  this.o = 0;
                  this.p = 0;
               } else {
                  int var16 = (this.q << 8) / var15;
                  this.o = this.o * var16 >> 8;
                  this.p = this.p * var16 >> 8;
               }
            }
            break;
         case 27:
            if (var2 == 3) {
               this.B |= 8;
               e.a(this, false);
            }
            break;
         case 28:
            if (e.c_c < 268 && this.t < 240) {
               e.a_c_2 = this;
               e.h_c = 0;
               e.i_c = 0;
               e.j_c = 0;
            }

            if (var1) {
               if (e.a_c_2 != this) {
                  this.an = 32;
               } else {
                  this.an = 35;
               }
            }
            break;
         case 29:
            if (e.a_c_2 != this && var2 >= 2 && e.c_c > 12 && e.c_c < 533 && this.t < 240) {
               e.a_c_2 = this;
               e.h_c = 0;
               e.i_c = 0;
               e.j_c = 0;
            }

            if (var1) {
               if (e.a_c_2 != this) {
                  this.an = 32;
               } else {
                  this.an = 35;
               }
            }
            break;
         case 31:
            if (var2 == 2) {
               if (e.c_c > 277 && e.c_c < 674 && this.t < 240) {
                  e.a(this);
               }
            } else if (var1) {
               if (e.a_c_2 != this) {
                  this.an = 32;
               } else {
                  this.an = 35;
               }
            }
            break;
         case 32:
            if (var2 == 6) {
               if (e.c_c > 418 && e.c_c < 687 && this.t < 240) {
                  e.a(this);
               }
            } else if (var1) {
               if (e.a_c_2 != this) {
                  this.an = 32;
               } else {
                  this.an = 35;
               }
            }
            break;
         case 33:
         case 34:
         case 35:
         case 36:
            this.B |= 8;
            int var12 = h.c(this.ac);
            int var5 = h.b(this.ac);
            int var6;
            if (var12 >= 0) {
               var6 = var12;
            } else {
               var6 = -var12;
            }

            if (var5 >= 0) {
               if (var5 < var6 >> 1) {
                  var6 = 2;
               } else {
                  var6 = 3;
               }
            } else if (var5 > -(var6 >> 1)) {
               var6 = 2;
            } else {
               var6 = 1;
            }

            var6--;
            if (this.O != 34 && this.O != 33) {
               var6 = 60 + (var6 << 4) + var2;
            } else {
               var6 = 0 + var6 * 20 + var2;
            }

            var6 = (f.b_c_8[var6] * this.ad >> 8) * f.d_c_2[this.a_c][17] >> 8;
            this.k_c += var6 * var12 >> 8;
            this.l_c += var6 * var5 >> 8;
            if (h.c(this.r) * e.h_c + h.b(this.r) * e.i_c < 0 && f.a_c_8 != this) {
               Object var37 = null;
               var6 = this.a_c_9.a_c;
               int var7 = 0;
               int var8;
               if (this.am == 0) {
                  var8 = this.am;
               } else if (this.am < 4) {
                  var8 = this.am - 1;
               } else {
                  var8 = this.am - 2;
               }

               Object var9 = null;
               if (this.a_c_9.c_c >> 1 == 59) {
                  var7 = 288 + var8 * 60 + var6 * 6;
               } else if (this.a_c_9.c_c >> 1 == 58) {
                  var7 = 108 + var8 * 60 + var6 * 6;
               } else if (this.a_c_9.c_c >> 1 == 60) {
                  var7 = 612 + var8 * 48 + var6 * 6;
               } else if (this.a_c_9.c_c >> 1 == 57) {
                  var7 = 468 + var8 * 48 + var6 * 6;
               }

               var6 = var7 + 3;
               var8 = f.b_c_8[var6];
               byte var68 = f.b_c_8[var6 + 1];
               int var40 = f.b_c_8[var6 + 2];
               int var10 = f.b_c_8[var7];
               int var11 = f.b_c_8[var7 + 1];
               int var55 = f.b_c_8[var7 + 2];
               if (this.a_c == 1) {
                  var8 = -var8;
                  var10 = -var10;
               }

               var40 = (var40 << 16) / 4197;
               int var69 = this.l_c + (var68 * -37744 << 8) / (var68 * 208 + 77482682 >> 8);
               var8 = this.k_c + var8 * (var69 * 208 - -9662464) / 520018;
               var55 = (var55 << 16) / 4197;
               var11 = this.l_c + (var11 * -37744 << 8) / (var11 * 208 + 77482682 >> 8);
               var10 = this.k_c + var10 * (var11 * 208 - -9662464) / 520018;
               e.e_c = var8 + var10 >> 1;
               e.f_c = var69 + var11 >> 1;
               e.g_c = var40 + var55 >> 1;
               if ((e.a_c - var10) * (var8 - var10) + (e.b_c - var11) * (var69 - var11) + (e.c_c - var55) * (var40 - var55) > 0
                  && (e.a_c - var8) * (var10 - var8) + (e.b_c - var69) * (var11 - var69) + (e.c_c - var40) * (var55 - var40) > 0
                  && h.a(var10, var11, var55, var8, var69, var40, e.a_c, e.b_c, e.c_c, f.d_c_2[this.a_c][16])) {
                  if ((this.O != 34 && this.O != 33 || var2 >= 11) && h.b(e.h_c, e.i_c, e.j_c) <= 288) {
                     e.a_c_2 = this;
                     e.h_c = 0;
                     e.i_c = 0;
                     e.j_c = 0;
                     e.a_c = e.e_c;
                     e.b_c = e.f_c;
                     e.c_c = e.g_c;
                  } else {
                     var5 = var8 - var10;
                     var40 = var69 - var11;
                     var55 = h.h(e.h_c, e.i_c);
                     var5 = h.e(var5, var40);
                     if ((this.a_c_9.c_c >> 1 == 59 || this.a_c_9.c_c >> 1 == 60) ^ this.a_c == 1) {
                        var5 -= 32;
                     } else {
                        var5 += 32;
                     }

                     e.h_c = h.c(var5) * (var55 >> 1) >> 8;
                     e.i_c = h.b(var5) * (var55 >> 1) >> 8;
                     f.a(this);
                     f.c_c_5 = false;
                  }
               }
            }

            if (var1) {
               if (e.a_c_2 == this && f.z_c_1 == 0) {
                  this.a_1(38, 30, 35);
                  return;
               }

               this.a_1(38, 30, 33);
               return;
            }
      }

      if (this.O <= 13) {
         short var23 = a_c_11[this.O][var2][0];
         short var32 = a_c_11[this.O][var2][1];
         int var54 = h.c(this.r);
         int var63 = h.b(this.r);
         this.k_c += var54 * var23 - var63 * var32 >> 8;
         this.l_c += var63 * var23 + var54 * var32 >> 8;
         var1 = var2 == a_c_11[this.O].length - 1;
      }

      if (var3 && f.c_c_4 == this) {
         e();
      }

      if (var1) {
         this.a_1(this.an, true);
      }
   }

   private final void P() {
      switch (this.O) {
         case 0:
         case 1:
         case 2:
         case 3:
            this.r = h.e(this.o, this.p);
         case 4:
         case 5:
         case 7:
         case 9:
         case 11:
         case 12:
         case 13:
         case 15:
         case 16:
         case 17:
         case 19:
         case 22:
         case 24:
         case 27:
         default:
            break;
         case 6:
         case 8:
            this.r = h.e(this.C, this.D);
            this.o = 0;
            this.p = 0;
            this.q = 0;
            break;
         case 10:
         case 14:
         case 23:
         case 28:
         case 29:
         case 30:
            this.o = 0;
            this.p = 0;
            this.q = 0;
            break;
         case 18:
            this.o = 0;
            this.p = 0;
            this.q = 0;
            break;
         case 20:
            if (h.c(this.r) >= 0) {
               this.r = 128;
            } else {
               this.r = 0;
            }

            this.o = 0;
            this.p = 0;
            this.q = 0;
            break;
         case 21:
            this.r = h.e(this.o, this.p);
            if (f.b_c_7 == this) {
               if (f.c_c_4 == this) {
                  this.a_1(2, true);
               } else {
                  this.a_1(15, true);
               }
            }
            break;
         case 25:
            this.r = h.e(-h.b(this.r), h.c(this.r));
            break;
         case 26:
            this.r = h.e(h.b(this.r), -h.c(this.r));
      }

      this.O = -1;
   }

   public final void a_1(int var1, int var2, int var3) {
      if (this.H != 38 || var2 != this.O) {
         switch (var2) {
            case 0:
               if (!this.a_c_9.a(6, 0)) {
                  this.r = h.e(this.o, this.p);
                  return;
               }

               this.a_c_9.a(1, true);
               if ((this.B & 4) != 0) {
                  this.j(17);
                  e.a_c_2 = this;
                  e.c_c = 36;
                  ab = b.p_c_3;
               }
               break;
            case 1:
               if (!this.a_c_9.a(8, 0)) {
                  this.r = h.e(this.o, this.p);
                  return;
               }

               this.a_c_9.a(1, true);
               if ((this.B & 4) != 0) {
                  e.a_c_2 = this;
                  e.c_c = 36;
                  ab = b.p_c_3;
               }
               break;
            case 2:
            case 3:
               byte var14;
               if (h.c(this.r) < 0 ^ var2 == 2) {
                  var14 = 29;
               } else {
                  var14 = 30;
               }

               if (!this.a_c_9.a(var14, 0)) {
                  this.r = h.e(this.o, this.p);
                  return;
               }

               this.a_c_9.a(1, true);
               if ((this.B & 4) != 0) {
                  this.j(17);
                  e.a_c_2 = this;
                  e.c_c = 36;
                  ab = b.p_c_3;
               }
               break;
            case 4:
            case 5:
               this.a_c_9.a(11, 0);
               this.a_c_9.a(1, true);
               break;
            case 6:
               if (h.c(this.r) * ah > h.b(this.r) * ag ^ h.c(this.r) < 0) {
                  this.a_c_9.a(17, 0);
               } else {
                  this.a_c_9.a(18, 0);
               }

               this.a_c_9.a(1, true);
               break;
            case 7:
               this.a_c_9.a(19, 0);
               this.a_c_9.a(1, true);
               break;
            case 8:
               if (h.c(this.r) * ah > h.b(this.r) * ag ^ h.c(this.r) < 0) {
                  this.a_c_9.a(20, 0);
               } else {
                  this.a_c_9.a(21, 0);
               }

               this.a_c_9.a(1, true);
               break;
            case 9:
               this.a_c_9.a(10, 0);
               this.a_c_9.a(1, true);
               break;
            case 10:
               if (!this.a_c_9.a(13, 0)) {
                  return;
               }

               this.a_c_9.a(2, true);
               break;
            case 11:
               this.a_c_9.a(50, 0);
               this.a_c_9.a(1, true);
               break;
            case 12:
               this.a_c_9.a(51, 0);
               this.a_c_9.a(1, true);
               break;
            case 13:
               this.a_c_9.a(61, 0);
               this.a_c_9.a(1, true);
               break;
            case 14:
               if (!this.a_c_9.a(14, 0)) {
                  return;
               }

               this.a_c_9.a(2, true);
               if (this.q < 37) {
                  this.q = 37;
               } else if (this.q > 93) {
                  this.q = 93;
               }

               this.q = (this.q << 4) / 18;
               this.o = h.c(this.r) * this.q >> 8;
               this.p = h.b(this.r) * this.q >> 8;
               break;
            case 15:
               this.a_c_9.a(9, 0);
               this.a_c_9.a(1, true);
               break;
            case 16:
               if (h.c(this.r) >= 0 ^ this.C < 0) {
                  this.a_c_9.a(25, 0);
               } else {
                  this.a_c_9.a(26, 0);
               }

               this.a_c_9.a(1, true);
               break;
            case 17:
               if (h.c(this.r) >= 0 ^ this.C < 0) {
                  this.a_c_9.a(24, 0);
               } else {
                  this.a_c_9.a(27, 0);
               }

               this.a_c_9.a(1, true);
               break;
            case 18:
               e.a(4);
               var1 = e.e_c - this.k_c;
               int var15 = e.f_c - this.l_c;
               int var17;
               if ((var17 = h.h(var1, var15)) == 0) {
                  this.o = 93 * h.c(this.r) >> 8;
                  this.p = 93 * h.b(this.r) >> 8;
               } else {
                  var17 = 23808 / var17;
                  this.o = var1 * var17 >> 8;
                  this.p = var15 * var17 >> 8;
               }

               this.q = 93;
               this.a_c_9.a(28, 0);
               this.a_c_9.a(1, true);
               break;
            case 19:
               this.a_c_9.a(35, 0);
               this.a_c_9.a(1, true);
               break;
            case 20:
               this.a_c_9.a(36, 0);
               this.a_c_9.a(1, true);
               break;
            case 21:
               this.a_c_9.a(37, 0);
               var1 = h.c(this.r);
               int var4 = h.b(this.r);
               c var5 = null;
               int var6 = 8388607;

               int var7;
               for (int var19 = (var7 = 11 - this.b_c) + 11; var7 != var19; var7++) {
                  c var9;
                  int var10 = (var9 = f.b_c_6[var7]).k_c - this.k_c;
                  int var11 = var9.l_c - this.l_c;
                  if (var1 * var10 + var4 * var11 > 0) {
                     var10 = h.h(var10, var11);
                     if (var5 == null || var10 < var6) {
                        var5 = var9;
                        var6 = var10;
                     }
                  }
               }

               boolean var16;
               if (var5 == null) {
                  if (this.l_c < 0) {
                     var16 = true;
                  } else {
                     var16 = false;
                  }
               } else if ((var5.k_c - this.k_c) * -var4 + (var5.l_c - this.l_c) * var1 < 0) {
                  var16 = true;
               } else {
                  var16 = false;
               }

               if (var16 ^ h.c(this.r) < 0) {
                  this.a_c_9.a(37, 0);
               } else {
                  this.a_c_9.a(38, 0);
               }

               this.a_c_9.a(1, true);
               break;
            case 22:
               if (!this.a_c_9.a(34, 0)) {
                  return;
               }

               this.a_c_9.a(0, true);
               break;
            case 23:
               this.a_c_9.a(33, 0);
               this.a_c_9.a(1, true);
               if (this.q != 0 && this.t >= 240) {
                  int var8 = 46080 / this.q;
                  this.k_c = this.k_c + (this.o * var8 >> 8);
                  this.l_c = this.l_c + (this.p * var8 >> 8);
                  this.n();
               }
               break;
            case 24:
               this.a_c_9.a(12, 0);
               this.a_c_9.a(1, true);
               if (this.q > 93) {
                  this.q = 93;
               }

               this.ar = 111 + (this.q * 344 >> 8);
               this.q = this.ar;
               this.o = h.c(this.r) * this.q >> 8;
               this.p = h.b(this.r) * this.q >> 8;
               ab = b.p_c_3;
               break;
            case 25:
            case 26:
               if (this.q > 93) {
                  this.q = 93;
               }

               this.ar = 111 + (this.q * 344 >> 8);
               this.q = this.ar;
               this.o = h.c(this.r) * this.q >> 8;
               this.p = h.b(this.r) * this.q >> 8;
               if (var2 == 25 ^ h.c(this.r) < 0) {
                  this.a_c_9.a(15, 0);
               } else {
                  this.a_c_9.a(16, 0);
               }

               this.a_c_9.a(1, true);
               ab = b.p_c_3;
               break;
            case 27:
               this.a_c_9.a(23, 0);
               this.a_c_9.a(1, true);
               break;
            case 28:
               this.a_c_9.a(48, 0);
               this.a_c_9.a(1, true);
               break;
            case 29:
               this.a_c_9.a(49, 0);
               this.a_c_9.a(1, true);
               break;
            case 30:
               if ((this.j_c & 1) == 0) {
                  this.a_c_9.a(32, 0);
                  this.a_c_9.a(2, true);
               } else {
                  this.a_c_9.a(56, 0);
                  this.a_c_9.a(1, true);
                  if (e.a_c_2 == this) {
                     e.c_c = 218;
                  }
               }
               break;
            case 31:
               this.a_c_9.a(54, 0);
               this.a_c_9.a(1, true);
               break;
            case 32:
               this.a_c_9.a(55, 0);
               this.a_c_9.a(1, true);
               break;
            case 33:
               this.a_c_9.a(58, 0);
               this.a_c_9.a(1, true);
               break;
            case 34:
               this.a_c_9.a(59, 0);
               this.a_c_9.a(1, true);
               break;
            case 35:
               this.a_c_9.a(60, 0);
               this.a_c_9.a(1, true);
               break;
            case 36:
               this.a_c_9.a(57, 0);
               this.a_c_9.a(1, true);
               break;
            default:
               return;
         }

         if (this.H == 38) {
            this.P();
         }

         this.I = 38;
         this.O = var2;
         if (var3 != 38) {
            this.an = var3;
         } else if (this.H != 38) {
            this.an = this.H;
         }

         this.O();
      }
   }

   private final void j_1(int var1) {
      this.as = var1;
   }

   public final void c_1(int var1) {
      this.at = var1;
   }

   public static final void d(int var0, int var1) {
      f_c_3[var1] = var0;
   }

   public final void j() {
      this.aw = 2;
   }

   private final void a_1(c var1) {
      if (var1 != null && var1 != this) {
         this.g_c_2 = var1;
         this.aw = 1;
      }
   }

   private final void f(int var1, int var2) {
      this.au = var1;
      this.av = var2;
      this.aw = 4;
   }

   private final void g(int var1, int var2) {
      int var3 = h.c(this.r) * var2 - h.b(this.r) * var1;
      int var4 = this.r;
      if (var3 > 0) {
         var4 += 16;
      } else {
         var4 -= 16;
      }

      var1 = h.c(var4) * var2 - h.b(var4) * var1;
      if (var3 > 0 && (var1 > 0 || -var1 < var3) || var3 <= 0 && (var1 < 0 || var1 < -var3)) {
         this.r = var4;
      }
   }

   private final void Q() {
      if (this.aw == 1) {
         this.g(this.g_c_2.k_c - this.k_c, this.g_c_2.l_c - this.l_c);
      } else if (this.aw == 4) {
         this.g(this.au - this.k_c, this.av - this.l_c);
      } else {
         this.g(this.Z, this.aa);
      }
   }

   private final void k_1(int var1) {
      this.ax = var1;
   }

   public static final void d_1(int var0) {
      ay = var0;
   }

   private final void a_1(int var1, int var2, boolean var3, boolean var4) {
      this.az = var1;
      this.aA = var2;
      this.h_c_1 = var3;
      this.i_c_1 = var4;
      this.aB = 8388607;
   }

   private final void b(int var1, boolean var2) {
      f.d(var1);
      this.az = f.t_c_2;
      if (var2) {
         this.aA = f.u_c_2;
      } else {
         this.aA = this.w;
      }

      this.h_c_1 = true;
      this.i_c_1 = true;
      this.aB = 8388607;
   }

   public static final void k() {
      int var0 = 22;

      while (var0-- > 0) {
         c var1;
         (var1 = f.b_c_6[var0]).aD = 0;
         var1.aE = 0;
         var1.aF = 0;
         var1.aG = 0;
         if (var1.aC < 0) {
            var1.aC = 0;
         } else if (var1.aC > 0) {
            var1.aC--;
         } else {
            var1.aC = 2;
         }
      }

      boolean var11 = ((f_c_3[0] | f_c_3[1]) & 4) != 0;
      int var12 = 22;

      while (var12-- > 1) {
         c var2;
         if (!(var2 = f.b_c_6[var12]).a_c_5) {
            boolean var3 = var2.H == 0 || var2.H == 13;

            for (int var4 = 0; var4 < var12; var4++) {
               c var5;
               if (!(var5 = f.b_c_6[var4]).a_c_5 && (var2.aC <= 0 || var5.aC <= 0)) {
                  int var6 = var5.k_c - var2.k_c;
                  int var7 = var5.l_c - var2.l_c;
                  int var8;
                  if ((var8 = h.h(var6, var7)) != 0) {
                     if (var8 <= 1600) {
                        var2.aC = -1;
                        var5.aC = -1;
                        if (var8 <= 400) {
                           int var9 = 16000 / var8;
                           int var10 = var6 * var9 >> 8;
                           var9 = var7 * var9 >> 8;
                           var2.aD -= var10;
                           var2.aE -= var9;
                           var5.aD += var10;
                           var5.aE += var9;
                        }
                     }

                     if (var2.a_c != var5.a_c) {
                        if (var11 || ((var2.as | var5.as) & 4) != 0) {
                           int var15;
                           if (var8 <= 1024) {
                              var15 = 23808 / var8;
                           } else {
                              var15 = 95232 / (var8 * var8 >> 8);
                           }

                           if (var15 != 0) {
                              int var19 = var6 * var15 >> 8;
                              var15 = var7 * var15 >> 8;
                              var2.aF -= var19;
                              var2.aG -= var15;
                              var5.aF += var19;
                              var5.aG += var15;
                              var2.aC = -1;
                              var5.aC = -1;
                           }
                        }
                     } else if (var8 <= 2048 && ((var2.j_c | var5.j_c) & 1) == 0) {
                        boolean var17b = var5.H == 0 || var5.H == 13;
                        if (var3 ^ var17b) {
                           int var20 = 32000 / var8;
                           int var17i = var6 * var20 >> 8;
                           var6 = var7 * var20 >> 8;
                           if (var3) {
                              var5.aD += var17i;
                              var5.aE += var6;
                           } else {
                              var2.aD -= var17i;
                              var2.aE -= var6;
                           }

                           var2.aC = -1;
                           var5.aC = -1;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public static final void e_1(int var0) {
      byte var1;
      if (var0 == 0) {
         var1 = 0;
         f.b_c_6[0].v = -12032;
      } else {
         var1 = 11;
         f.b_c_6[11].v = 12032;
      }

      f.b_c_6[var1].w = 0;
      f.b_c_6[var1].j_c = 1;
      int var2 = var1 << 1;
      b_c_3[var2++] = -47;
      b_c_3[var2++] = 0;
      int var3;
      int var10000 = b.a_2(var3 = b.a_c_18[var0][2]);
      int var4 = 0;
      var4 = var10000 << 5;
      int var5 = b.h_c_5[var4 + 27] - b.h_c_5[var4];
      int var6 = 8388607;
      int var7 = -8388607;
      int var8 = 8388607;
      int var9 = -8388607;

      for (int var10 = 1; var10 < 11; var10++) {
         int var11 = b.h_c_5[var4++] * 40 / var5;
         int var12 = b.h_c_5[var4++] * 68 / 254;
         f.b_c_6[var10 + var1].j_c = 1 << b.h_c_5[var4++];
         if (var0 == 1 ^ f.b_c_4) {
            var12 = -var12;
         }

         if (var7 < var11) {
            var7 = var11;
         } else if (var6 > var11) {
            var6 = var11;
         }

         if (var9 < var12) {
            var9 = var12;
         } else if (var8 > var12) {
            var8 = var12;
         }

         b_c_3[var2++] = (byte)var11;
         b_c_3[var2++] = (byte)var12;
      }

      a_c_8[var0][0] = var7 - var6;
      a_c_8[var0][1] = var6;
      a_c_8[var0][2] = var9 - var8;
      a_c_8[var0][3] = var8;
      int var26 = (b.h_c_5[var4] & 255) << 8 | b.h_c_5[var4 + 1] & 255;
      byte var27;
      byte[] var28 = new byte[var27 = b.a_c_9[var26]];
      int[] var16 = new int[var27];

      for (int var20 = 0; var20 < var27; var20++) {
         byte var21 = b.a_c_9[++var26];
         var6 = var1 + (var21 & 15);
         var7 = var1 + ((var21 & 240) >> 4);
         var8 = b_c_3[var7 << 1] - b_c_3[var6 << 1] << 8;
         var6 = b_c_3[(var7 << 1) + 1] - b_c_3[(var6 << 1) + 1] << 8;
         var28[var20] = var21;
         var16[var20] = h.h(var8, var6);
      }

      a_c_7[var0] = var28;
      b_c_4[var0] = var16;
      a_c_6[var0] = var3;
   }

   public static final void l() {
      byte var0 = 1;

      for (int var1 = f.b_c_6.length; var1-- > 0; var0 += 2) {
         b_c_3[var0] = (byte)(-b_c_3[var0]);
         c var2;
         if (((var2 = f.b_c_6[var1]).j_c & 1) != 0) {
            var2.w = -var2.w;
         }
      }

      a_c_8[0][3] = -(a_c_8[0][2] + a_c_8[0][3]);
      a_c_8[1][3] = -(a_c_8[1][2] + a_c_8[1][3]);
   }

   public static final void a(int var0, int var1, int var2, int var3, int var4) {
      int[] var5 = a_c_8[var0];
      int var6;
      if (var0 == 0) {
         var6 = (var2 - var1) / var5[0];
         var1 -= var6 * var5[1];
      } else {
         var6 = (var1 - var2) / var5[0];
         var1 = var2 - var6 * var5[1];
      }

      var2 = (var4 - var3) / var5[2];
      var3 -= var2 * var5[3];
      byte var8;
      if (var0 == 0) {
         var8 = 0;
      } else {
         var8 = 11;
      }

      var4 = var8 + 11;

      while (var4-- > var8) {
         c var13;
         if (((var13 = f.b_c_6[var4]).j_c & 1) == 0) {
            int var7 = var8 + var13.c_c << 1;
            var13.v = var1 + b_c_3[var7] * var6;
            var13.w = var3 + b_c_3[var7 + 1] * var2;
         }
      }
   }

   public static final void m() {
      int var0 = f.b_c_6.length;

      while (var0-- > 0) {
         c var1;
         if (!(var1 = f.b_c_6[var0]).a_c_5) {
            var1.k_c = var1.v;
            var1.l_c = var1.w;
            var1.k_c = var1.k_c + (h.c(0, 128) - 64);
            var1.l_c = var1.l_c + (h.c(0, 128) - 64);
            var1.o = 0;
            var1.p = 0;
            var1.r = h.e(e.a_c - var1.k_c, e.b_c - var1.l_c);
         }
      }
   }

   public static final void f_1(int var0) {
      byte var1;
      if (var0 == 0) {
         var1 = 0;
      } else {
         var1 = 11;
      }

      int var2 = var1 + 11;

      while (var2-- > var1) {
         c var3;
         (var3 = f.b_c_6[var2]).aH = 0;
         var3.aI = 0;
      }

      byte[] var12 = a_c_7[var0];
      int[] var13 = b_c_4[var0];
      var0 = var12.length;

      while (var0-- > 0) {
         c var4 = f.b_c_6[var1 + (var12[var0] & 15)];
         c var5 = f.b_c_6[var1 + ((var12[var0] & 240) >> 4)];
         if (!var4.a_c_5 && !var5.a_c_5) {
            int var6 = var5.k_c - var4.k_c;
            int var7 = var5.l_c - var4.l_c;
            int var8;
            if ((var8 = h.h(var6, var7)) != 0) {
               int var9 = var5.o - var4.o;
               int var10 = var5.p - var4.p;
               int var16;
               var6 = (var16 = (32 * ((var9 * var6 + var10 * var7) / var8) + 192 * (var8 - var13[var0])) / var8) * var6;
               var7 = var16 * var7;
               var4.aH += var6;
               var4.aI += var7;
               var5.aH -= var6;
               var5.aI -= var7;
            }
         }
      }
   }

   public static final void b(int var0, int var1, int var2, int var3, int var4) {
      if (var4 == 0) {
         aJ |= 2047;
      } else {
         aJ |= 4192256;
      }

      d_c_6[var4][0] = var0;
      d_c_6[var4][1] = var1;
      var0 = var2 - var0;
      var1 = var3 - var1;
      var2 = h.h(var0, var1);
      d_c_6[var4][2] = (var0 << 8) / var2;
      d_c_6[var4][3] = (var1 << 8) / var2;
   }

   public static final void e(int var0, int var1) {
      if (var1 == 0) {
         aK |= 2047;
      } else {
         aK |= 4192256;
      }

      g_c_3[var1] = var0;
   }

   private final void R() {
      int var1;
      int var2;
      int var3;
      int var4;
      var1 = (this.B & 4) != 0 ? 1 : 0;
      var2 = this.o;
      var3 = this.p;
      this.o = 0;
      this.p = 0;
      label479:
      if (((var4 = (this.as | f_c_3[this.a_c]) & ~this.at) & 1) != 0 && this.ax != 0) {
         int var6;
         int var7;
         if (this.h_c_1) {
            var6 = this.az - this.k_c;
            var7 = this.aA - this.l_c;
         } else {
            var6 = this.az;
            var7 = this.aA;
         }

         this.aB = h.h(var6, var7);
         int var8;
         if (!this.h_c_1) {
            if (this.aB == 0) {
               break label479;
            }

            var8 = (this.ax << 8) / this.aB;
         } else if (!this.i_c_1) {
            if (this.aB < this.ax) {
               break label479;
            }

            var8 = (this.ax << 8) / this.aB;
         } else {
            if (this.aB < 37) {
               break label479;
            }

            if ((var8 = this.aB * 34) > this.ax * this.ax) {
               var8 = (this.ax << 8) / this.aB;
            } else {
               var8 = (h.e(var8) << 8) / this.aB;
            }
         }

         this.o += var8 * var6 >> 8;
         this.p += var8 * var7 >> 8;
      }

      if ((var4 & 2) != 0) {
         this.o = this.o + this.aD;
         this.p = this.p + this.aE;
      }

      if ((var4 & 4) != 0) {
         this.o = this.o + this.aF;
         this.p = this.p + this.aG;
      }

      if ((var4 & 8) != 0) {
         int var24;
         if ((var24 = h.h(this.aH, this.aI)) > 23808) {
            var24 = 6094848 / var24;
            this.o = this.o + (this.aH * var24 >> 16);
            this.p = this.p + (this.aI * var24 >> 16);
         } else {
            this.o = this.o + (this.aH >> 8);
            this.p = this.p + (this.aI >> 8);
         }
      }

      label461: {
         if ((var4 & 16) != 0) {
            boolean var10000;
            label458: {
               int var26 = this.k_c - d_c_6[this.a_c][0];
               int var29 = this.l_c - d_c_6[this.a_c][1];
               int var31;
               if ((var31 = var26 * d_c_6[this.a_c][3] - var29 * d_c_6[this.a_c][2]) > 0) {
                  this.o = this.o - (var31 * d_c_6[this.a_c][3] >> 8);
                  this.p = this.p + (var31 * d_c_6[this.a_c][2] >> 8);
                  if (var31 > 144) {
                     var10000 = true;
                     break label458;
                  }
               }

               var10000 = false;
            }

            if (var10000) {
               aJ = aJ | 1 << this.c_c + this.b_c;
               break label461;
            }
         }

         aJ = aJ & ~(1 << this.c_c + this.b_c);
      }

      label451: {
         if ((var4 & 32) != 0) {
            boolean var32;
            if (this.t < g_c_3[this.a_c] && this.t != 0) {
               int var27 = (g_c_3[this.a_c] - this.t << 8) / this.t;
               this.o = this.o - (var27 * this.Z >> 8);
               this.p = this.p - (var27 * this.aa >> 8);
               var32 = this.t < g_c_3[this.a_c] - 144;
            } else {
               var32 = false;
            }

            if (var32) {
               aK = aK | 1 << this.c_c + this.b_c;
               break label451;
            }
         }

         aK = aK & ~(1 << this.c_c + this.b_c);
      }

      label441: {
         if ((var4 & 64) != 0) {
            boolean var28 = false;
            if (this.k_c < -13440) {
               this.o = h.a(-13440 - this.k_c, this.o);
               var28 = this.k_c < -13584;
            } else if (this.k_c > 13440) {
               this.o = h.b(13440 - this.k_c, this.o);
               var28 = this.k_c > 13584;
            }

            if (this.l_c < -8704) {
               this.p = h.a(-8704 - this.l_c, this.p);
               var28 |= this.l_c < -8848;
            } else if (this.l_c > 8704) {
               this.p = h.b(8704 - this.l_c, this.p);
               var28 |= this.l_c > 8848;
            }

            if (var28) {
               aL = aL | 1 << this.c_c + this.b_c;
               break label441;
            }
         }

         aL = aL & ~(1 << this.c_c + this.b_c);
      }

      if (var1 == 0) {
         var2 = this.o - var2;
         var3 = this.p - var3;
         if ((var4 = h.h(var2, var3)) > 17) {
            int var5 = (var4 - 17 << 8) / var4;
            this.o -= var2 * var5 >> 8;
            this.p -= var3 * var5 >> 8;
         }
      } else {
         this.o = this.o - (this.o >> 2);
         this.p = this.p - (this.p >> 2);
      }

      this.q = h.h(this.o, this.p);
      if (this.q != 0) {
         if ((var2 = 156 * (48 + 1 + this.a_c_1[4]) >> 6) > this.q) {
            var2 = this.q;
         }

         if (var2 > ay) {
            var2 = ay;
         }

         int var12;
         var3 = ((var12 = var2 * (768 + (this.F >> 8)) >> 10) << 8) / this.q;
         this.o = this.o * var3 >> 8;
         this.p = this.p * var3 >> 8;
         this.q = var12;
      }

      if (this.q > 93) {
         this.h_1(-20);
      } else if (this.q < 37) {
         this.h_1(4);
      }

      if (this.q == 0) {
         if (this.H == 5 || this.H == 25) {
            this.a_c_9.a(22, 0);
            this.a_c_9.a(0, true);
         } else if (this.H == 35 || this.H == 10) {
            this.a_c_9.a(47, 0);
            this.a_c_9.a(0, true);
         } else if (this.H == 37) {
            boolean var14;
            if (f.w_c_2 == 16) {
               var14 = this.a_c == (f.d_c_1 & 3);
            } else {
               var14 = f.c_c_3 != 4 && f.c_c_3 != 5 ? this.a_c == 0 ^ (f.z_c_1 & 4) != 0 : this.a_c == f.i_c_3 && (f.z_c_1 & 12) != 0;
            }

            boolean var20;
            if (var14) {
               Object var16 = null;
               if (this.a_c_9.c_c >> 1 == 40) {
                  return;
               }

               if (this.a_c_9.c_c >> 1 != 39) {
                  var20 = this.a_c_9.a(39, 0);
                  this.a_c_9.a(1, true);
               } else {
                  var20 = true;
               }
            } else {
               Object var15 = null;
               if (this.a_c_9.c_c >> 1 != 45 && this.a_c_9.c_c >> 1 != 46) {
                  if (f.w_c_2 == 16 && h.c(0, 2) == 0) {
                     var20 = this.a_c_9.a(46, 0);
                  } else {
                     var20 = this.a_c_9.a(45, 0);
                  }

                  this.a_c_9.a(1, true);
               } else {
                  var20 = true;
               }
            }

            if (!var20) {
               this.a_c_9.a(0, 0);
            }
         } else if (var1 != 0 && h.h(e.h_c, e.i_c) < 32 && this.a_c_9.a(31, 1)) {
            this.a_c_9.a(0, false);
            e.a_c_2 = this;
            e.h_c = 0;
            e.i_c = 0;
            e.j_c = 0;
            e.c_c = 36;
         } else if (this.t < 2560) {
            this.a_c_9.a(1, 1);
            this.a_c_9.a(0, false);
         } else {
            this.a_c_9.a(0, 1);
            this.a_c_9.a(0, false);
         }

         this.Q();
      } else {
         var2 = h.c(this.r) * this.o + h.b(this.r) * this.p;
         var3 = X * this.q;
         byte var23;
         if (var2 >= var3) {
            if ((this.j_c & 1) != 0) {
               if (f.w_c_2 == 15 || f.w_c_2 == 14) {
                  var1 = 1;
                  var4 = 5;
                  var23 = 1;
               } else if (this.H != 10 && this.H != 35) {
                  if ((this.a_c_9.c_c >> 1 == 3 || this.q < 41) && (this.a_c_9.c_c >> 1 != 3 || this.q < 32)) {
                     if ((this.a_c_9.c_c >> 1 == 2 || this.q < 19) && this.a_c_9.c_c >> 1 != 2) {
                        var1 = 0;
                        var4 = 1;
                        var23 = 1;
                     } else {
                        var1 = 1;
                        var4 = 2;
                        var23 = 1;
                     }
                  } else {
                     var1 = 1;
                     var4 = 3;
                     var23 = 1;
                  }
               } else {
                  var1 = 1;
                  var4 = 53;
                  var23 = 1;
               }

               if (this.H == 12) {
                  this.g(this.o, this.p);
               } else {
                  this.Q();
               }
            } else if (this.H == 37 && (this.a_c == (f.d_c_1 & 3) || this.a_c == 0 ^ (f.z_c_1 & 4) != 0)) {
               if (this.K != 1 || this.aB >= 1280 || c_c_4 != null && c_c_4 != this && c_c_4.at != -1) {
                  if (this.a_c_9.c_c >> 1 >= 41 && this.a_c_9.c_c >> 1 <= 44) {
                     if (this.a_c_9.a()) {
                        var1 = 1;
                        var4 = (this.a_c_9.c_c >> 1) + 1;
                        var23 = 1;
                     } else {
                        var1 = 1;
                        var4 = this.a_c_9.c_c >> 1;
                        var23 = 1;
                     }
                  } else {
                     if (this.K != 5) {
                        var4 = 41;
                     } else {
                        var4 = 43;
                     }

                     var1 = 1;
                     var23 = 0;
                  }

                  this.g(this.o, this.p);
               } else {
                  var1 = 1;
                  var4 = 40;
                  var23 = 0;
               }
            } else if ((this.a_c_9.c_c >> 1 == 4 || this.q < 104) && (this.a_c_9.c_c >> 1 != 4 || this.q < 87)) {
               if ((this.a_c_9.c_c >> 1 == 3 || this.q < 41) && (this.a_c_9.c_c >> 1 != 3 || this.q < 32)) {
                  if ((this.a_c_9.c_c >> 1 == 2 || this.q < 19) && this.a_c_9.c_c >> 1 != 2) {
                     var1 = 0;
                     var4 = 1;
                     var23 = 1;
                     this.Q();
                  } else {
                     var1 = 1;
                     var4 = 2;
                     var23 = 1;
                     this.Q();
                  }
               } else {
                  var1 = 1;
                  var4 = 3;
                  var23 = 1;
                  this.g(this.o, this.p);
               }
            } else {
               var1 = 1;
               var4 = 4;
               var23 = 1;
               this.g(this.o, this.p);
            }
         } else if (var2 > -var3) {
            if ((this.j_c & 1) == 0) {
               if (this.q >= 109 || var1 != 0 && this.q >= 81) {
                  if (h.c(this.r) * this.p > h.b(this.r) * this.o) {
                     this.a_1(38, 2, this.H);
                     return;
                  } else {
                     this.a_1(38, 3, this.H);
                     return;
                  }
               }

               if (this.q < 81 && var1 == 0) {
                  var1 = 1;
                  var4 = 5;
                  var23 = 1;
                  this.Q();
               } else {
                  var1 = 1;
                  var4 = 3;
                  var23 = 1;
                  this.g(this.o, this.p);
               }
            } else if (this.H == 12) {
               var1 = 1;
               var4 = 3;
               var23 = 1;
               this.g(this.o, this.p);
            } else {
               var1 = 1;
               var4 = 5;
               var23 = 1;
               this.Q();
            }
         } else if ((this.j_c & 1) == 0) {
            if (this.q >= 109) {
               this.a_1(38, 0, this.H);
               return;
            }

            if (var1 != 0) {
               this.a_1(38, 1, this.H);
               return;
            }

            if (this.q >= 81) {
               var1 = 1;
               var4 = 3;
               var23 = 1;
               this.g(this.o, this.p);
            } else {
               var1 = 1;
               var4 = 7;
               var23 = 1;
               this.Q();
            }
         } else if (this.H != 35 && this.H != 10) {
            var1 = 1;
            var4 = 7;
            var23 = 1;
            this.Q();
         } else {
            var1 = 1;
            var4 = 52;
            var23 = 1;
            this.Q();
         }

         this.k_c = this.k_c + this.o;
         this.l_c = this.l_c + this.p;
         if (var4 != this.a_c_9.c_c >> 1) {
            if (this.a_c_9.a(var4, var23)) {
               this.a_c_9.a(var1, false);
               return;
            }

            if (var4 == 2) {
               this.a_c_9.a(3, 1);
               this.a_c_9.a(1, false);
               return;
            }
         } else if (var1 != this.a_c_9.g_c) {
            this.a_c_9.a(var1, false);
         }
      }
   }
}
