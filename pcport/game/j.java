import java.io.ByteArrayOutputStream;
import java.io.InputStream;

public class j {
   public static byte[] data;
   static Class class$j;

   public static void a() {
      try {
         InputStream var0 = (class$j != null ? class$j : (class$j = class$("j")))
            .getResourceAsStream(String.valueOf(l.a(56, 51, true)).concat(String.valueOf(String.valueOf((char)((short)51)))));
         ByteArrayOutputStream var1 = new ByteArrayOutputStream();

         int var2;
         while ((var2 = var0.read()) != -1) {
            var1.write(var2);
         }

         data = var1.toByteArray();
         var0.close();
      } catch (Exception var3) {
      }
   }

   public static String b(int var0) {
      int var1 = data[var0] & 255;
      char[] var2 = new char[var1];

      for (int var3 = 0; var3 < var1; var3++) {
         var2[var3] = (char)((short)(data[var0 + 1 + var3] ^ 7));
      }

      return new String(var2);
   }

   static Class class$(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var2) {
         throw new NoClassDefFoundError(var2.getMessage());
      }
   }
}
