import javax.microedition.lcdui.Image;

public class nn {
   public static Image sc(Image var0, int var1, int var2) {
      int var3 = var0.getWidth();
      int var4 = var0.getHeight();
      int[] var5 = new int[var3 * var4];
      var0.getRGB(var5, 0, var3, 0, 0, var3, var4);
      int[] var6 = new int[var1 * var2];

      for (int var8 = 0; var8 < var2; var8++) {
         int var10 = var8 * var4 / var2;

         for (int var7 = 0; var7 < var1; var7++) {
            int var9 = var7 * var3 / var1;
            var6[var8 * var1 + var7] = var5[var10 * var3 + var9];
         }
      }

      return Image.createRGBImage(var6, var1, var2, true);
   }
}
