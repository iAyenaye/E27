public class l {
   public static String a(int var0, int var1, boolean var2) {
      return var2
         ? String.valueOf(String.valueOf((char)((short)47)))
            .concat(String.valueOf(String.valueOf((char)((short)(var0 - 7)))))
            .concat(String.valueOf(String.valueOf((char)((short)var1))))
         : String.valueOf(String.valueOf((char)((short)47))).concat(String.valueOf(String.valueOf((char)((short)(var0 - 7)))));
   }

   public static String b(int var0, int var1) {
      char var2 = '.';
      char var3 = 'p';
      char var4 = 'n';
      char var5 = 'g';
      String var6 = String.valueOf(var2) + String.valueOf(var3) + String.valueOf(var4) + String.valueOf(var5);
      return String.valueOf((char)((short)47)) + String.valueOf((char)((short)(var0 - 7))) + String.valueOf((char)((short)var1)) + var6;
   }

   public static String c(int var0, boolean var1, boolean var2) {
      if (var1) {
         return var2
            ? String.valueOf((char)((short)47))
               + String.valueOf((char)((short)82))
               + String.valueOf((char)((short)47))
               + String.valueOf((char)((short)(var0 - 7)))
            : String.valueOf(String.valueOf((char)((short)47)))
               .concat(String.valueOf(String.valueOf((char)((short)82))))
               .concat(String.valueOf(String.valueOf((char)((short)47))));
      } else {
         return String.valueOf(String.valueOf((char)((short)47)))
            .concat(String.valueOf(String.valueOf((char)((short)83))))
            .concat(String.valueOf(String.valueOf((char)((short)47))));
      }
   }

   public static String d() {
      char var0 = '.';
      char var1 = 'p';
      char var2 = 'n';
      char var3 = 'g';
      return String.valueOf(var0) + String.valueOf(var1) + String.valueOf(var2) + String.valueOf(var3);
   }
}
