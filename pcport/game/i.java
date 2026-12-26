import javax.microedition.lcdui.Image;

public class i {
   Image img;
   int[] x;
   int[] y;
   int s;
   int o;
   int iw;
   int ih;

   public i(Image var1, int[] var2, int[] var3, int var4) {
      this.img = var1;
      this.x = var2;
      this.y = var3;
      this.s = var4;
      this.iw = var1.getWidth();
      this.ih = var1.getHeight();
   }
}
