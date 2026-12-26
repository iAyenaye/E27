import javax.microedition.lcdui.Image;

public final class d {
   int a_c;
   int b_c = -1;
   private int j_c;
   int c_c;
   private byte[] a_c_1;
   public byte[][] a_c_2;
   private short[] a_c_3;
   public int d_c;
   int e_c = 20;
   public int f_c;
   private int k_c;
   int g_c;
   int h_c;
   int i_c;
   Image[] a_c_4;

   d(int var1, byte[] var2, short[] var3) {
      this.i_c = var1;
      this.a_c_4 = new Image[this.i_c];
      this.a_c_2 = new byte[this.i_c][];
      this.a_c_1 = var2;
      this.a_c_3 = var3;
   }

   public final boolean a(int var1, int var2) {
      if ((this.a_c_3[(var1 << 1) + 1] & '\uffff') == 0) {
         return false;
      } else {
         this.c_c = var1 << 1;
         this.j_c = var2;
         this.a_c = 0;
         this.h_c = 0;
         this.a_1(0);
         return true;
      }
   }

   public final void a(int var1, boolean var2) {
      this.g_c = var1;
      if (this.k_c > this.g_c || var2) {
         this.k_c = 0;
      }
   }

   public final boolean a(int var1) {
      return (this.a_c_3[(var1 << 1) + 1] & '\uffff') != 0;
   }

   public final boolean a() {
      return this.j_c == 2 && this.k_c >= this.g_c;
   }

   public final void a_1(int var1) {
      if (this.a_c_3 != null) {
         var1 = (this.a_c_3[this.c_c] & '\uffff') + var1 * (this.a_c_3[this.c_c + 1] & '\uffff') * (this.i_c << 2);
      } else {
         var1 = 0;
      }

      if (this.b_c != var1) {
         this.b_c = var1;
         this.d_c = this.b_c + this.a_c * 4 * this.i_c;
      }
   }

   public final void a_1() {
      if (this.a_c_1 != null && this.k_c >= this.g_c && this.j_c != 2) {
         this.k_c = 0;
         this.a_c++;
         int var1 = (this.a_c_3[this.c_c + 1] & '\uffff') - 1;
         if (this.j_c == 1) {
            if (this.a_c > var1) {
               this.a_c = 0;
            }
         } else if (this.a_c >= var1) {
            this.a_c = var1;
            this.j_c = 2;
         }

         this.d_c = this.b_c + this.a_c * 4 * this.i_c;
      } else {
         this.k_c++;
      }

      this.h_c++;
   }

   private final int c(int var1) {
      return this.d_c < 0 ? var1 << 2 : this.d_c + (var1 << 2);
   }

   private int d(int var1) {
      int var2;
      return (var2 = this.b_c + var1 * 4 * this.i_c) < 0 ? 0 : var2;
   }

   private final int e(int var1) {
      return ((this.a_c_1[var1] & 31) << 8 | this.a_c_1[var1 + 1] & 0xFF) << 2;
   }

   public final int a_2(int var1) {
      int var2 = this.c(var1);
      byte var3 = this.a_c_1[var2 + 2];
      if ((this.f_c & 2) == 0) {
         return var3;
      } else {
         int var4 = this.e(var2);
         int var5;
         if ((this.a_1(var2, true) & 4) != 0) {
            var5 = this.a_c_2[var1][var4 + 3] & 255;
         } else {
            var5 = this.a_c_2[var1][var4 + 2] & 255;
         }

         return 1 - var5 - var3;
      }
   }

   public final int b(int var1) {
      int var2 = this.c(var1);
      byte var3 = this.a_c_1[var2 + 3];
      if ((this.f_c & 1) == 0) {
         return var3;
      } else {
         int var4 = this.e(var2);
         int var5;
         if ((this.a_1(var2, true) & 4) != 0) {
            var5 = this.a_c_2[var1][var4 + 2] & 255;
         } else {
            var5 = this.a_c_2[var1][var4 + 3] & 255;
         }

         return 1 - var5 - var3;
      }
   }

   public final short a_3(int var1) {
      int var2 = this.c(var1);
      int var3 = this.e(var2);
      return (this.a_1(var2, true) & 4) != 0 ? (short)(this.a_c_2[var1][var3 + 3] & 255) : (short)(this.a_c_2[var1][var3 + 2] & 255);
   }

   public final short a_1(int var1, int var2) {
      var1 = this.d(var2);
      var2 = this.e(var1);
      return (this.a_1(var1, true) & 4) != 0 ? (short)(this.a_c_2[0][var2 + 3] & 255) : (short)(this.a_c_2[0][var2 + 2] & 255);
   }

   public final short b_1(int var1) {
      int var2 = this.c(var1);
      int var3 = this.e(var2);
      return (this.a_1(var2, true) & 4) != 0 ? (short)(this.a_c_2[var1][var3 + 2] & 255) : (short)(this.a_c_2[var1][var3 + 3] & 255);
   }

   public final short b(int var1, int var2) {
      var1 = this.d(0);
      var2 = this.e(var1);
      return (this.a_1(var1, true) & 4) != 0 ? (short)(this.a_c_2[0][var2 + 2] & 255) : (short)(this.a_c_2[0][var2 + 3] & 255);
   }

   private final int a_1(int var1, boolean var2) {
      int var2i;
      if (!var2) {
         var2i = 0;
      } else {
         var2i = this.f_c;
      }

      int var3 = (this.a_c_1[var1] & 224) >> 5;
      if (var2i != 2) {
         return var3;
      } else {
         return (var3 & 4) != 0 ? var3 ^ 1 : var3 ^ 2;
      }
   }

   public final void a(int var1, int var2, int var3, boolean var4) {
      int var5 = this.c(var3);
      int var6 = this.e(var5);
      int var7;
      if ((var7 = this.a_c_2[var3][var6 + 2] & 255) != 0) {
         int var8 = this.a_c_2[var3][var6] & 255;
         int var9 = this.a_c_2[var3][var6 + 1] & 255;
         var6 = this.a_c_2[var3][var6 + 3] & 255;
         var1 += this.a_2(var3);
         var2 += this.b(var3);
         b.a_c_4.drawRegion(this.a_c_4[var3], var8, var9, var7, var6, this.a_1(var5, var4), var1, var2, 20);
      }
   }
}
