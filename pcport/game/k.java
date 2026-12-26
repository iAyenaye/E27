import java.io.InputStream;
import javax.microedition.midlet.MIDlet;

public class k {
   static String[] a_c = new String[60];
   static int[] b_c = new int[]{
      1933,
      1610,
      1885,
      1349,
      2764,
      2648,
      3087,
      3096,
      3074,
      5116,
      5579,
      5065,
      9469,
      7287,
      7010,
      4745,
      4754,
      4035,
      3110,
      3133,
      2562,
      1620,
      1616,
      1095,
      9484,
      9912,
      10118,
      1848,
      2396,
      2184,
      5515,
      3993,
      24692,
      24847,
      25386,
      5020,
      14476,
      73422,
      93593,
      112454,
      114135,
      124379,
      120790,
      121825,
      73805,
      45679,
      58883,
      66520,
      94742,
      85849,
      62149,
      40933,
      37065,
      49452,
      51954,
      40609,
      39354,
      43670,
      47730,
      46202
   };

   static {
      a_c[0] = l.b(55, 97);
      a_c[1] = l.b(55, 98);
      a_c[2] = l.b(55, 99);
      a_c[3] = l.b(56, 97);
      a_c[4] = l.b(56, 98);
      a_c[5] = l.b(56, 99);
      a_c[6] = l.b(57, 97);
      a_c[7] = l.b(57, 98);
      a_c[8] = l.b(57, 99);
      a_c[9] = l.b(58, 97);
      a_c[10] = l.b(58, 98);
      a_c[11] = l.b(58, 99);
      a_c[12] = l.b(59, 97);
      a_c[13] = l.b(59, 98);
      a_c[14] = l.b(59, 99);
      a_c[15] = l.b(60, 97);
      a_c[16] = l.b(60, 98);
      a_c[17] = l.b(60, 99);
      a_c[18] = l.b(61, 97);
      a_c[19] = l.b(61, 98);
      a_c[20] = l.b(61, 99);
      a_c[21] = l.b(62, 97);
      a_c[22] = l.b(62, 98);
      a_c[23] = l.b(62, 99);
      a_c[24] = l.b(63, 97);
      a_c[25] = l.b(63, 98);
      a_c[26] = l.b(63, 99);
      a_c[27] = l.b(64, 97);
      a_c[28] = l.b(64, 98);
      a_c[29] = l.b(64, 99);

      for (int var0 = 0; var0 < 30; var0++) {
         a_c[30 + var0] = String.valueOf(l.c(8, false, false)).concat(String.valueOf(var0)).concat(String.valueOf(l.d()));
      }
   }

   public static boolean a(MIDlet var0) {
      InputStream var1 = null;

      for (int var2 = 0; var2 < a_c.length; var2++) {
         try {
            var1 = var0.getClass().getResourceAsStream(a_c[var2]);
            if (var1 == null) {
               return false;
            }

            int var3 = 0;

            while (var1.read() != -1) {
               var3++;
            }

            var1.close();
            if (var3 != b_c[var2]) {
               return false;
            }
         } catch (Exception var5) {
            return false;
         }
      }

      return true;
   }
}
