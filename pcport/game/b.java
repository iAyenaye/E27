import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;
import javax.microedition.rms.RecordStore;

public final class b extends Canvas implements Runnable {
   private static byte[] i_c = new byte[]{0, 9, 15};
   private static byte[] j_c = new byte[]{1, 2, 3, 0, 0, 1, 2, 3, 2, 0, 1, 3, 0, 2, 3, 1, 2, 1, 0, 3, 1, 0, 3, 2};
   private static final int[][] b_c = new int[][]{
      {49, 0, -23, 0, -2, 0, -19, 0, -1},
      {54, 22, -5, 7, -5, 19, -3, 5, -1},
      {50, 12, 22, 12, 1, 8, 18, 6, 8},
      {52, -12, 22, -12, 1, -8, 18, -6, 8},
      {53, -22, -5, -7, -5, -19, -3, -5, -1}
   };
   private static final int[] d_c = new int[]{156, 0, 16};
   public static final int[] a_c;
   private static int q = (a_c = new int[]{16777215, 13421772, 15658734, 7829367, 7829367, 11184810}).length;
   private static int r = 1 + q + 1;
   private static int s = 214 + r + 12;
   private static final int[] e_c = new int[]{196, 354, 508, 738, 1040};
   private static final String[] b_c_1 = new String[]{"NRX", "Yan", "David", "Pite", "Fabien"};
   private static final int[] f_c = new int[]{21499, 15420, 13602, 10513, 8250};
   private static final String[] c_c = new String[]{"Pahn", "Alain", "Sui-Yong", "Axel", "NLG"};
   private static int[] g_c = new int[]{
      178,
      178,
      186,
      186,
      184,
      183,
      173,
      173,
      175,
      174,
      179,
      179,
      170,
      170,
      189,
      171,
      171,
      304,
      185,
      304,
      170,
      170,
      188,
      171,
      187,
      304,
      177,
      304,
      190,
      190,
      176,
      172,
      172,
      172,
      182,
      181
   };
   private static final int[] h_c = new int[]{226, 1, 227, 3, 230, 1, 231, 3};
   private static final int[] i_c_1 = new int[]{209, 1, 210, 1, 211, 1, 212, 1, 213, 1, 214, 1, 215, 1, 216, 1, 217, 2, 219, 1, 220, 2, 222, 2, 224, 1};
   private static final int[] j_c_1;
   private static final int t = (
         j_c_1 = new int[]{
            -1,
            0,
            432,
            0,
            22,
            0,
            23,
            0,
            25,
            1,
            0,
            1,
            1,
            1,
            2,
            1,
            3,
            2,
            4,
            2,
            5,
            2,
            6,
            2,
            7,
            3,
            8,
            3,
            9,
            3,
            10,
            3,
            11,
            3,
            12,
            4,
            13,
            4,
            14,
            4,
            15,
            4,
            16,
            4,
            17,
            4,
            18,
            5,
            19,
            5,
            20,
            5,
            21,
            5
         }
      ).length
      >> 1;
   private static short[] a_c_1 = new short[]{
      160,
      -1,
      384,
      346,
      -1,
      96,
      144,
      -1,
      120,
      145,
      -1,
      2488,
      57,
      -1,
      144,
      150,
      -1,
      4760,
      308,
      -1,
      224,
      169,
      -1,
      256,
      162,
      -1,
      400,
      0,
      -1,
      368,
      124,
      -1,
      416,
      250,
      -1,
      2,
      251,
      -1,
      0,
      142,
      438,
      1,
      104,
      501,
      33,
      83,
      84,
      161,
      433,
      434,
      193,
      126,
      250,
      225,
      350,
      449,
      257,
      365,
      367,
      289,
      312,
      -1,
      112,
      48,
      -1,
      720,
      47,
      -1,
      736,
      270,
      -1,
      80,
      147,
      -1,
      16824,
      146,
      -1,
      18872,
      148,
      -1,
      20920,
      149,
      -1,
      22968,
      299,
      -1,
      432,
      267,
      -1,
      0,
      295,
      -1,
      684,
      252,
      -1,
      2716,
      510,
      -1,
      12972,
      509,
      -1,
      15020,
      512,
      -1,
      17068,
      511,
      -1,
      19116,
      55,
      -1,
      2716,
      295,
      -1,
      528,
      55,
      -1,
      544,
      95,
      -1,
      4780,
      94,
      -1,
      6828,
      429,
      -1,
      8860,
      430,
      -1,
      10908,
      530,
      -1,
      12972,
      531,
      -1,
      15020,
      532,
      -1,
      17068,
      533,
      -1,
      19116,
      302,
      -1,
      624,
      337,
      -1,
      512,
      152,
      -1,
      10904,
      153,
      -1,
      15000,
      307,
      -1,
      353,
      225,
      248,
      321,
      237,
      248,
      129,
      241,
      -1,
      976,
      269,
      -1,
      928,
      123,
      -1,
      944,
      143,
      -1,
      272,
      83,
      -1,
      304,
      238,
      -1,
      288,
      144,
      -1,
      320,
      191,
      -1,
      352,
      234,
      -1,
      336,
      333,
      -1,
      2,
      330,
      -1,
      1024,
      127,
      -1,
      752,
      348,
      -1,
      2,
      270,
      -1,
      816,
      41,
      -1,
      1200,
      271,
      -1,
      784,
      165,
      -1,
      800,
      313,
      -1,
      112,
      322,
      -1,
      704,
      399,
      -1,
      208,
      366,
      -1,
      656,
      303,
      -1,
      592,
      259,
      -1,
      592,
      273,
      -1,
      832,
      -1,
      -1,
      0,
      242,
      -1,
      8198,
      84,
      -1,
      20500,
      85,
      -1,
      20500,
      249,
      -1,
      12356,
      248,
      -1,
      12356,
      349,
      248,
      97,
      10,
      -1,
      1072,
      154,
      -1,
      -19816,
      339,
      -1,
      1088,
      141,
      -1,
      1216,
      30,
      -1,
      1168,
      12,
      -1,
      -31584,
      157,
      -1,
      0,
      155,
      -1,
      25832,
      324,
      -1,
      1264,
      155,
      -1,
      1264,
      302,
      -1,
      1312,
      111,
      -1,
      385,
      121,
      -1,
      417,
      113,
      -1,
      449,
      118,
      -1,
      481,
      120,
      -1,
      513,
      114,
      -1,
      545,
      116,
      -1,
      1296,
      119,
      -1,
      0,
      157,
      -1,
      2,
      -1,
      -1,
      -32768,
      -1,
      -1,
      688,
      155,
      -1,
      1248,
      374,
      -1,
      1328,
      151,
      -1,
      8408,
      156,
      -1,
      7496,
      -1,
      -1,
      1360,
      462,
      248,
      577,
      470,
      471,
      609,
      (short)(294 + 240),
      -1,
      21164,
      (short)(193 + 320),
      -1,
      21164,
      (short)(315 + 222),
      -1,
      27064,
      (short)(393 + 145),
      -1,
      23196,
      (short)(179 + 360),
      -1,
      25244
   };
   private static int[] k_c = new int[]{2, 24, 25, 26, 27, 5, 109, 13, 17, 18, 49, 50, 88, 56, 110, 92, 86, 90, 89};
    public static int[] b_c_2 = new int[]{
      1, 10, 0, 6, 0, 6, 0, 2, 1, 2, 0, 2, 0, 3, 1, 2, 0, 10, 0, 2, 1, 2, 1, 12, 0, 16, 0, 16, 0, 16, 0, 16, 0, 16, 0, 16, 1, 2, 0, 6, 0, 2, 1, 2, 0, 2, 1, 2, 100, 101, 0, 2, 0, 9
   };
   private static short[][] a_c_2 = new short[][]{
      {-1, (short)b_c_2[5], 79},
      {80, 81},
      {83, 82},
      {1, 27, 116, 108, 55, 6, 7, 10},
      {0, 1, 27, 108, 55, 6, 7, 10},
      {1, 27, 8, 108, 55, 6, 7, 10},
      {0, 1, 27, 8, 108, 55, 6, 7, 10},
      {2, 3, 4, 110, 92, 85},
      {25, 24, 26},
      {13, 14, 15, 16, 17, 18, 112, 113},
      {13, 14, 15, 19},
      {20, 21, 22, 23},
      {14, 15, 51, 52},
      {15},
      {14, 15},
      {13, 14, 84, 53, 15, 54, 56},
      {11, 12},
      {63, 64, 65, 87, 6, 7, 67, 10},
      {63, 6, 67, 10},
      {63, 66, 6, 67, 10},
      {63, 6, 67, 10},
      {63, 64, 91, 87, 6, 7, 68, 67, 10},
      {63, 64, 65, 6, 7, 68, 67, 10},
      {84, 53, 15},
      {51, 52, 84, 53, 15},
      {84, 15},
      {21, 22},
      {63, 65, 69, 70, 67, 10},
      {0, 63, 65, 69, 70, 67, 10},
      {71, 69, 70, 23},
      {72, 74, 69, 70, 23},
      {72, 74, 23},
      {28, 29},
      {37, 38},
      {30, 38},
      {30, 36},
      {41, 42},
      {39, 40},
      {44, 43, 46, 45, 114},
      {31, 32, 33, 34, 35, 115},
      {47, 48},
      {76, 48, 23},
      {75, 76, 48, 23},
      {49, 50, 86},
      {73, 74, 89, 23},
      {57, 58, 59, 9},
      {57, 58, 59},
      {-1, (short)(i_c_1.length >> 1), 60},
      {-1, 18, 61},
      {-1, (short)(h_c.length >> 1), 62},
      {88, 89, 90},
      {-1, 4, 93},
      {94, 95},
      {96, 97, 98, 99, 100, 101, 103, 102, 104},
      {-1, 8, 105},
      {72, 107, 69, 70, 23},
      {107, 69, 70, 23},
      {5, 109},
      {-1, 5, 105},
      {117, 118},
      {13, 14, 15}
   };
   private static final int[] l_c = new int[]{95, 94, 530, 531, 532, 533, 429, 430, 257, 252, 253, 509, 512, 511, 362, 360, 534, 513, 538, 539};
   private static int u;
   public static final int[] c_c_1 = new int[10];
   private static MIDlet a_c_3;
   public static Graphics a_c_4;
   public static boolean a_c_5;
   private static String b_c_3;
   private static byte b_c_4;
   private static boolean b_c_5;
   private static String c_c_2;
   public static Image a_c_6;
   private static Image c_c_3;
   private static Image d_c_1;
   private static Image[] e_c_1 = new Image[38];
   private static Image f_c_1;
   private static Image g_c_1;
   private static Image h_c_1;
   public static Image i_c_2;
   public static Image j_c_2;
   public static Image k_c_1;
   public static Image l_c_1;
   private static Image m;
   public static Image n_c;
   private static Image o;
   private static Image[] b_c_6;
   private static Image p;
   private static Image q_c_1;
   private static Image[] r_c_1;
   private static Image s_c_1;
   private static Image t_c_1;
   private static Image u_c_1;
   private static Image v;
   private static Image w;
   public static Image b_c_7;
   public static Image[] a_c_7 = new Image[2];
   private static Image x;
   private static Image y;
   private static Image z;
   private static Image A;
   private static Image B;
   private static Image C;
   private static Image D;
   private static InputStream a_c_8;
   private static int v_c_1;
   public static byte[] a_c_9;
   public static byte[] b_c_8;
   private static int[] m_c_1;
   private static RecordStore a_c_10;
   private static int w_c_1;
   private static byte c_c_4;
   private static short c_c_5;
   private static int[][] c_c_6 = new int[][]{
      {1, 14144},
      {14145, 22378},
      {36523, 22582},
      {59105, 16187},
      {75292, 17384},
      {92676, 13144},
      {105820, 22305},
      {128125, 15928},
      {144053, 14420},
      {158473, 16072},
      {174545, 18651},
      {193196, 17322},
      {210518, 21986},
      {232504, 19244},
      {251748, 14856},
      {266604, 15621},
      {282225, 18470},
      {300695, 40924},
      {341619, 15437},
      {357056, 18713}
   };
   private static byte d_c_2;
   public static byte a_c_11;
   private static int x_c_1;
   private static int y_c_1;
   private static int z_c_1;
   private static int A_c_1;
   private static String d_c_3;
   private static int[] n_c_1;
   public static int a_c_12 = -1;
   private static final int[] o_c_1 = new int[]{
      0, 508, 1, 509, 2, 510, 3, 511, 4, 512, 5, 513, 12, 514, 13, 515, 14, 516, 15, 517, 16, 518, 17, 519, 18, 520, 19, 521, 20, 522, 21, 523
   };
   private static final int[] p_c_1 = new int[]{15654161, 3394781, 1162086, 16720435};
   private static final int[] q_c_2 = new int[]{265, 266, 260, 264, 263, 261, 262};
   public static int b_c_9;
   private static byte e_c_2;
   public static int c_c_7;
   private static int B_c_1;
   private static int C_c_1;
   private static String e_c_3;
   private static boolean c_c_8;
   private static int[] r_c_2;
   public static String[] a_c_13;
   private static String[] d_c_4;
   private static String[] e_c_4;
   private static d c_c_9;
   public static d a_c_14;
   public static d b_c_10;
   private static d d_c_5;
   private static byte[] k_c_2;
   public static final byte[] c_c_10 = new byte[256];
   public static final byte[] d_c_6 = new byte[256];
   private static byte[] l_c_2 = new byte[256];
   public static int d_c_7;
   private static int D_c_1;
   private static int E;
   public static int e_c_5;
   private static int F;
   private static int G;
   private static int H;
   private static int[] s_c_2;
   private static int I;
   private static int J;
   private static int K;
   private static short[] b_c_11;
   private static byte[] m_c_2;
   public static byte[] e_c_6;
   private static byte[] n_c_2;
   private static int L;
   private static byte f_c_2;
   private static boolean d_c_8;
   private static int M;
   private static byte[] o_c_2;
   private static int[] t_c_2;
   private static boolean e_c_7;
   private static boolean f_c_3;
   private static int[] u_c_2;
   public static int f_c_4;
   private static int N;
   public static String a_c_15;
   public static int g_c_2;
   private static int O;
   private static int P;
   private static boolean g_c_3;
   private static short[] c_c_11;
   private static byte[] p_c_2;
   private static String[] f_c_5;
   private static int Q;
   private static int R;
   private static int S;
   private static long a_c_16;
   private static int T = -1;
   public static int h_c_2 = -1;
   private static int U = -1;
   private static int V;
   private static String f_c_6;
   public static short a_c_17;
   public static short b_c_12;
   private static int W;
   private static int X;
   private static String[] g_c_4;
   private static int[] v_c_2;
   private static int Y;
   public static int i_c_3;
   private static int Z;
   public static int j_c_3;
   private static int[] w_c_2 = new int[2];
   private static int[] x_c_2 = new int[2];
   public static int[][] a_c_18 = new int[2][];
   public static String[] h_c_3 = new String[4];
   private static int aa;
   private static int ab;
   private static int ac;
   private static int ad;
   private static int ae;
   private static int[] y_c_2 = new int[2];
   private static int af;
   private static int ag;
   private static int ah;
   private static boolean h_c_4;
   private static int ai;
   private static int aj = -1;
   public static int k_c_3;
   public static byte[] f_c_7;
   public static byte[] g_c_5;
   public static byte[] h_c_5;
   private static int[][] d_c_9 = new int[2][];
   private static int ak;
   private static int al;
   private static int am;
   private static int an;
   private static long b_c_13;
   private static int ao;
   private static int ap;
   public static int l_c_3;
   public static int m_c_3;
   public static int n_c_3;
   public static int o_c_3;
   public static c[] a_c_19;
   private static int[] z_c_2;
   private static int aq;
   private static int ar;
   private static int as;
   private static int at;
   private static short d_c_10;
   private static short e_c_8;
   private static short f_c_8;
   private static int[] A_c_2;
   private static String[] i_c_4;
   private static char[] a_c_20;
   private static byte[] q_c_3;
   private static byte[] r_c_3;
   private static boolean i_c_5;
   private static Image E_c_1;
   public static int p_c_3;
   private static int au;
   private static long c_c_12;
   private static int av = -1;
   private static boolean j_c_4 = false;
   public static Image[] Feno;
   private static Image[] g_c_6;
   private static Image a2;
   private static Image gg;
   public static Image k0;
   public static Image k1;
   public static Image k2;
   public static Image k3;
   public static Image k4;
   public static Image k5;
   public static Image k6;
   public static Image k7;
   public static Image k8;
   public static Image k9;
   public static Image k10;
   public static Image l00;
   public static Image l0;
   public static Image l1_c;
   public static Image l2;
   public static Image l3;
   public static Image l4;
   public static Image l5;
   public static Image l6;
   public static Image l7;
   public static Image l8;
   public static Image l9;
   private static Image l10;
   private static Image l11;
   private static Image l12;
   private static Image l13;
   private static Image l14;
   private static Image l15;
   private static Image l16;
   private static Image l17;
   private static Image l18;
   public static int ma;
   public static int mb;
   public static Image[] Feno1;
   public static d g_c_7;
   public static byte[] hh = new byte[256];
   private static short w_c_3;
   private static boolean obt;
   private static int cb;
   public static boolean trou;
   public static int[] efe = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 11, 32, 33, 34, 35, 36, 37, 38, 39, 40};
   public static Image lg;
   private static Image le;
   private static Image le1;
   private static Image le2;
   public static Image k11;
   public static Image k12;
   public static Image k13;
   public static Image k14;
   public static Image k15;
   public static Image k16;
   public static Image k17;
   public static Image k18;
   public static Image k19;
   public static Image l19;
   public static Image l20;
   public static Image l21;
   public static Image l22;
   public static Image l23;
   public static Image l24;
   public static Image l25;
   public static Image l26;
   public static Image l27;
   public static d b_;
   public static byte[] bb_ = new byte[256];
   public static d c_;
   public static byte[] cc_ = new byte[256];
   public static d d_;
   public static byte[] dd_ = new byte[256];
   public static d e_;
   public static byte[] ee_ = new byte[256];
   public static int inf_1;
   public static int inf_2;
   public static Image kbg;
   public static Image D_;
   public static d f_;
   public static byte[] ff_ = new byte[256];
   public static d g_;
   public static byte[] gg_ = new byte[256];
   public static boolean kk_;
   public static int ki_;
   public static int kj_;
   public static d b_1;
   public static byte[] bb_1 = new byte[256];
   public static d b_2;
   public static byte[] bb_2 = new byte[256];
   public static d d_1;
   public static byte[] dd_1 = new byte[256];
   public static d e_1;
   public static byte[] ee_1 = new byte[256];
   public static d b_3;
   public static byte[] bb_3 = new byte[256];
   public static d b_4;
   public static byte[] bb_4 = new byte[256];
   public static Image[] w_c_4 = new Image[255];
   public static Image[] w_1 = new Image[32];
   public static Image[] w_2 = new Image[41];
   public static Image[] w_3 = new Image[20];
   public static Image[] w_4 = new Image[20];
   public static Image[] w_5 = new Image[20];
   public static Image[] i_c_6;
   private static int c_x;
   private static boolean c_y;
   private static String[] n_c_4;

   private static void g() {
      c_c_1[4] = c_c_1[3];
      c_c_1[9] = c_c_1[0];
   }

   public static final void a() {
      c_c_1[2] = 0;
   }

   private static final int b(int var0) {
      switch (var0) {
         case -11:
            return 64;
         case -10:
         case -9:
         case 0:
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 36:
         case 37:
         case 38:
         case 39:
         case 40:
         case 41:
         case 43:
         case 44:
         case 45:
         case 46:
         case 47:
         default:
            return 0;
         case -8:
            return 64;
         case -7:
            return 64;
         case -6:
            return 32;
         case -5:
            return 16;
         case -4:
            return 8;
         case -3:
            return 4;
         case -2:
            return 2;
         case -1:
            return 1;
         case 35:
            return 131072;
         case 42:
            return 262144;
         case 48:
            return 128;
         case 49:
            return 256;
         case 50:
            return 512;
         case 51:
            return 1024;
         case 52:
            return 2048;
         case 53:
            return 4096;
         case 54:
            return 8192;
         case 55:
            return 16384;
         case 56:
            return 32768;
         case 57:
            return 65536;
      }
   }

   public final void keyPressed(int var1) {
      u = u | b(var1);
   }

   public final void keyReleased(int var1) {
      u = u & ~b(var1);
   }

   public b(MIDlet var1) {
      a_c_3 = var1;
      String var4;
      if ((var4 = var1.getAppProperty("ms-demoMode")) != null && (b_c_3 = a_c_3.getAppProperty("ms-demoUrl")) != null) {
         try {
            int var5;
            if ((var5 = Integer.parseInt(var4)) == 2) {
               a_c_5 = true;
            } else if (var5 == 1) {
               a_c_5 = true;
               b_c_3 = null;
            }

            String var6;
            if ((var6 = a_c_3.getAppProperty("C2M-Demo-Type")) != null && Byte.parseByte(var6) == 1) {
               b_c_4 = 1;
            }
         } catch (Throwable var3) {
         }
      }

      if (a_c_5) {
         int var7 = k_c.length;

         while (var7-- > 0) {
            b(k_c[var7], true);
         }

         switch (b_c_4) {
            case 0:
               l(3, 77);
               break;
            case 1:
               a_c_2[29][0] = 0;
               b_c_2[0] = 0;
         }
      }

      k_c = null;
      String var8;
      if ((var8 = a_c_3.getAppProperty("ms-upSell")) != null && (c_c_2 = a_c_3.getAppProperty("ms-upSellUrl")) != null) {
         try {
            int var9;
            if ((var9 = Integer.parseInt(var8)) == 2) {
               b_c_5 = true;
            } else if (var9 == 1) {
               b_c_5 = true;
               c_c_2 = null;
            }
         } catch (Throwable var2) {
         }
      }

      u = 0;
      c_c_1[0] = 0;
      c_c_1[1] = 0;
      c_c_1[2] = 0;
      c_c_1[3] = ~c_c_1[0];
      c_c_1[4] = 0;
      c_c_1[5] = 0;
      c_c_1[6] = 0;
      c_c_1[7] = 0;
      c_c_1[8] = 0;
      c_c_1[9] = 0;
      au = 16;
      a_6(66);
      this.setFullScreenMode(true);
   }

   public static final byte[] a(int var0, int var1) {
      try {
         v_c_1 = (int)(v_c_1 + a_c_8.skip(var0 - v_c_1));
      } catch (Throwable var4) {
      }

      byte[] var5 = new byte[var1];
      int var2 = 0;

      while (var2 != var1) {
         try {
            var2 += a_c_8.read(var5, var2, var1 - var2);
         } catch (Throwable var3) {
         }
      }

      v_c_1 += var1;
      return var5;
   }

   public static final void a_1(int var0, int var1) {
      a_c_9 = null;
      a_c_9 = a(var0, var1);
   }

   public static final void b(int var0, int var1) {
      b_c_8 = null;
      b_c_8 = a(var0, var1);
   }

   public static final void b() {
      c();
      a_c_9 = null;
      b_c_8 = null;
      m_c_1 = null;
   }

   public static final void c() {
      if (a_c_8 != null) {
         try {
            a_c_8.close();
         } catch (Exception var0) {
         }
      }

      a_c_8 = null;
   }

   public static final Image a(int var0) {
      if (null == m_c_1) {
         m_c_1 = new int[256];

         for (int var1 = 0; var1 != 256; var1++) {
            int var2 = var1;

            for (int var3 = 8; var3 != 0; var3--) {
               if (0 == (var2 & 1)) {
                  var2 >>>= 1;
               } else {
                  var2 = -306674912 ^ var2 >>> 1;
               }
            }

            m_c_1[var1] = var2;
         }
      }

      int var4 = -1;

      for (int var6 = 37; var6 != var0; var6++) {
         var4 = m_c_1[(var4 ^ a_c_9[var6]) & 0xFF] ^ var4 >>> 8;
      }

      var4 = ~var4;
      a_c_9[var0] = (byte)(var4 >> 24);
      a_c_9[var0 + 1] = (byte)(var4 >> 16);
      a_c_9[var0 + 2] = (byte)(var4 >> 8);
      a_c_9[var0 + 3] = (byte)var4;
      return c(a_c_9.length);
   }

   private static Image c(int var0) {
      return Image.createImage(a_c_9, 0, var0);
   }

   public static final void a(String var0) {
      java.io.InputStream var1 = a.a_c_1.getClass().getResourceAsStream(var0);
      a_c_8 = var1 == null ? null : new FullSkipStream(var1);
      v_c_1 = 0;
   }

   private static final void a(boolean var0, boolean var1) {
      Z = 16 * i_c_3;
      a_c_18[0][2] = a_c_18[0][2] | 4096;
      if (var0) {
         a_c_18[1][2] = a_c_18[1][2] | 4096;
      }

      a(l.a(118, 48, false));
      a_1(0, 42725);
      c();
      byte var2 = 16;
      if (var0) {
         var2 = 32;
      }

      int[] var13 = new int[var2];
      int var3 = 0;
      int var4 = 0;

      for (int var5 = 0; var5 < var2; var5++) {
         if (var5 == 0) {
            var4 = 0;
            var3 = a_c_18[0][0] + 116;
         } else if (var5 == 16) {
            var4 = 0;
            var3 = a_c_18[1][0] + 116;
         }

         var13[var5] = (a_c_9[var3 + var4++] & 255) << 8 | a_c_9[var3 + var4++] & 255;
      }

      b();
      a_c_19 = new c[var2];
      int var17 = 0;
      var3 = 0;
      byte var16 = 0;
      byte var6 = 0;
      a(l.a(119, 48, false));
      a_1(0, 59861);
      c();

      for (int var7 = 0; var7 < var2; var7++) {
         if (var1 && (var7 == 0 || var7 == 16)) {
            var17 = 3 + h.c(0, 3);
            var3 = 8 - var17;
         }

         if (var7 == 16) {
            var16 = 1;
            var6 = 11;
         }

         a_c_19[var7] = new c(var7 & 15);
         c var8 = a_c_19[var7];
         int var9 = var13[var7];
         var8.a_c = var16;
         var8.d_c = var7;
         var8.b_c = var6;
         int var10;
         if (a_c_17 == 4096 && var7 >= Z && var7 < Z + 16) {
            var10 = A_c_2[var7 - Z];
            var9 += 3;
         } else {
            var10 = (a_c_9[var9++] & 255) << 16 | (a_c_9[var9++] & 255) << 8 | a_c_9[var9++] & 255;
         }

         int var11 = 6;

         while (var11-- > 0) {
            var8.a_c_1[var11] = (byte)(var10 >> (var11 << 2) & 15);
         }

         var8.g_c = 1 << ((a_c_9[var9] & 240) >> 4);
         var8.f_c = a_c_9[var9++] & 15;
         var8.a_c_2 = a_c_9[var9++];

         try {
            var11 = ((a_c_9[var9] & 255) << 8 | a_c_9[var9 + 1] & 255) + 2;
            if (a_c_17 == 4096 && var7 >= Z && var7 < Z + 16 && i_c_4[var7 - Z] != null) {
               var8.a_c_4 = i_c_4[var7 - Z];
            } else {
               var8.a_c_4 = DataInputStream.readUTF(new DataInputStream(new ByteArrayInputStream(a_c_9, var9, var11)));
            }
         } catch (Throwable var12) {
         }

         if (var1) {
            var11 = h.c(0, 3);
            if (var17 > 0 && var11 == 1) {
               var8.d_c_4 = 0;
               var17--;
            } else if (var3 > 0 && var11 == 2) {
               var8.d_c_4 = 2;
               var3--;
            } else {
               var8.d_c_4 = 1;
            }
         } else {
            var8.d_c_4 = 1;
         }
      }

      b();
   }

   private static final void h() {
      c.b_c_3 = new byte[44];
      a(true, (a_c_17 & 224) == 0);
      if (a_c_17 != 32) {
         if (u_c_2 != null) {
            int var0 = s_c_2[E * 3];
            int var1 = u_c_2.length;

            while (var1-- > 0) {
               int var2;
               byte var3;
               if (((var2 = u_c_2[var1]) & 1048560) >> 4 == var0 && (var3 = (byte)((var2 & 7340032) >> 20)) != 0) {
                  var2 &= 15;
                  int var4 = 16;

                  while (var4-- > 0) {
                     c var5 = a_c_19[Z + var4];
                     if (var2 == var5.e_c) {
                        var5.c_c_1 = var3;
                        if ((var3 & 4) == 4 || (var3 & 3) == 3) {
                           var5.a_c_5 = true;
                        }
                        break;
                     }
                  }
               }
            }
         }

         int var15 = a_2(a_c_18[i_c_3][2]);
         int var6 = 0;
         var6 = var15 << 5;

         for (int var8 = 0; var8 < 11; var8++) {
            if (a_c_19[Z + var8].a_c_5) {
               int var10 = 0;

               for (int var11 = 0; var11 < 3; var11++) {
                  if (var11 == 0) {
                     if (var8 == 0) {
                        var10 = 1;
                     } else {
                        var10 = 1 << h_c_5[var6 + var8 * 3 - 1];
                     }
                  } else if (var11 == 1) {
                     if ((var10 & 192) != 0) {
                        var10 = 192;
                     } else if ((var10 & 56) != 0) {
                        var10 = 56;
                     } else {
                        var10 = 6;
                     }
                  } else {
                     var10 = -1;
                  }

                  for (int var12 = 11; var12 < 16; var12++) {
                     c var13;
                     if (!(var13 = a_c_19[Z + var12]).a_c_5 && (var13.g_c & var10) != 0) {
                        c(Z + var8, Z + var12);
                        var11 = 3;
                        break;
                     }
                  }
               }
            }
         }
      }
   }

   public static final Image b_1(int var0) {
      a(l.a(118, 48, false));
      b(a_c_18[1][0] + 67, 45);
      c();
      var0 = a_c_18[1][3] >> 20 & 3;
      a(l.a(120, 48, false));
      a_1(f.b_c_2[var0][0], f.b_c_2[var0][1]);
      System.arraycopy(b_c_8, 0, a_c_9, 44, 45);
      Image var2 = a(89);
      b();
      return var2;
   }

   public static final Image a_2(int var0, int var1) {
      a_1(var0, var1);
      return c(var1);
   }

   public static final Image a(int var0, int var1, int var2) {
      System.arraycopy(b_c_8, var1, a_c_9, var0, var2);
      return a(var0 + var2);
   }

   private static final byte[] a_1(String var0) {
      byte[] var1;
      if (var0.equals("fkcp")) {
         var1 = new byte[9];
      } else if (var0.equals("fgc")) {
         var1 = new byte[25];
      } else if (var0.equals("fkc")) {
         var1 = new byte[25];
      } else if (var0.equals("cnf")) {
         var1 = new byte[27];
      } else if (var0.equals("cup")) {
         var1 = new byte[x_c_1];
      } else if (var0.equals("sc")) {
         var1 = new byte[z_c_1];
      } else if (var0.equals("lg")) {
         var1 = new byte[y_c_1];
      } else if (var0.equals("cnbl")) {
         var1 = new byte[cb];
      } else if (var0.equals("uefa")) {
         var1 = new byte[A_c_1];
      } else {
         var1 = new byte[262];
      }

      try {
         if ((a_c_10 = RecordStore.openRecordStore(var0, true)).getNumRecords() > 0) {
            a_c_10.getRecord(1, var1, 0);
         } else if (var0.equals("fgc")) {
            var1 = a_2(true);
            a("fgc", var1, 25);
         } else if (var0.equals("fkc")) {
            var1 = a_2(false);
            a("fkc", var1, 25);
         } else {
            var1 = a_1();
            a("cnf", var1, 27);
         }

         a_c_10.closeRecordStore();
      } catch (Throwable var2) {
      }

      return var1;
   }

   private static final void a(String var0, byte[] var1, int var2) {
      try {
         if ((a_c_10 = RecordStore.openRecordStore(var0, true)).getNumRecords() > 0) {
            a_c_10.setRecord(1, var1, 0, var2);
         } else {
            a_c_10.addRecord(var1, 0, var2);
         }

         a_c_10.closeRecordStore();
      } catch (Throwable var3) {
      }
   }

   private static final void e(int var0, int var1) {
      a_c_18[var0] = new int[5];
      a_c_18[var0][0] = var1;
      a_c_18[var0][1] = a_c_9[var1] & 255;
      a_c_18[var0][2] = (a_c_9[var1 + 112] & 255) << 6;
      a_c_18[var0][3] = (a_c_9[var1 + 113] & 255) << 16 | (a_c_9[var1 + 113 + 1] & 255) << 8 | a_c_9[var1 + 113 + 2] & 255;
      a_c_18[var0][4] = a_c_9[var1 + 148] & 255;

      try {
         var1 += 149;
         int var2 = ((a_c_9[var1] & 255) << 8 | a_c_9[var1 + 1] & 255) + 2;
         h_c_3[var0 << 1] = DataInputStream.readUTF(new DataInputStream(new ByteArrayInputStream(a_c_9, var1, var2)));
         var1 += var2;
         var2 = ((a_c_9[var1] & 255) << 8 | a_c_9[var1 + 1] & 255) + 2;
         h_c_3[(var0 << 1) + 1] = DataInputStream.readUTF(new DataInputStream(new ByteArrayInputStream(a_c_9, var1, var2)));
      } catch (Throwable var3) {
      }
   }

   private static final void b_2(int var0) {
      a(l.a(116, 48, false));
      a_1(1511, 1731);
      c();
      String[] var1 = new String[(Y = a_c_9[n_c_1[var0]] & 255) << 1];
      int[] var2 = new int[Y * 5];
      var0 = n_c_1[var0] + 1;
      int var3 = 0;
      int var4 = 0;
      a(l.a(118, 48, false));
      b(0, 42725);
      c();

      for (int var5 = 0; var5 < Y; var5++) {
         int var6 = (a_c_9[var0++] & 255) << 8 | a_c_9[var0++] & 255;
         var2[var3++] = var6;
         var2[var3++] = b_c_8[var6] & 255;
         var2[var3++] = (b_c_8[var6 + 112] & 255) << 6;
         var2[var3++] = (b_c_8[var6 + 113] & 255) << 16 | (b_c_8[var6 + 113 + 1] & 255) << 8 | b_c_8[var6 + 113 + 2] & 255;
         var2[var3++] = b_c_8[var6 + 148] & 255;

         try {
            var6 += 149;
            int var7 = ((b_c_8[var6] & 255) << 8 | b_c_8[var6 + 1] & 255) + 2;
            var1[var4 << 1] = DataInputStream.readUTF(new DataInputStream(new ByteArrayInputStream(b_c_8, var6, var7)));
            var6 += var7;
            var7 = ((b_c_8[var6] & 255) << 8 | b_c_8[var6 + 1] & 255) + 2;
            var1[(var4 << 1) + 1] = DataInputStream.readUTF(new DataInputStream(new ByteArrayInputStream(b_c_8, var6, var7)));
         } catch (Throwable var8) {
         }

         var4++;
      }

      b();
      g_c_4 = var1;
      v_c_2 = var2;
   }

   private static final int a_3(int var0, int var1) {
      var0 = var0 + 1 + (var1 << 1);
      return (a_c_9[var0++] & 0xFF) << 8 | a_c_9[var0] & 0xFF;
   }

   private static final void i() {
      d_c_4 = a('x', 18);
      e_c_4 = a('y', 62);
      a(l.a(116, 48, false));
      a_1(0, 1511);
      c();
      int var0 = 0;
      n_c_1 = new int[23];

      for (int var1 = 0; var1 < 23; var1++) {
         n_c_1[var1] = (a_c_9[var0++] & 255) << 8 | a_c_9[var0++] & 255;
      }

      a(l.a(116, 48, false));
      v = a_2(3715, 64496);
      b();
      w_();
      a(l.a(114, 48, false));
      if (a_c_5) {
         c_c_3 = a_2(1410, 95);
      }

      a_c_6 = a_2(1505, 78);
      y = a_2(1583, 2194);
      z = a_2(6283, 8728);
      b();
      a(l.a(55, 48, false));
      gg = a_2(456756, 98608);
      b();
      a(l.a(114, 48, true));
      k9 = a_2(12079, 595);
      le = a_2(17067, 115);
      le1 = a_2(17182, 118);
      le2 = a_2(17300, 193);
      b();
   }

   private static final void b(boolean var0) {
      kk_ = var0;
      if (var0) {
         e();
      }

      a(l.a(115, 48, false));
      o = a_2(0, 116);
      if (var0) {
         x = a_2(116, 174);
         C = a_2(290, 204);
         u_c_1 = a_2(494, 267);
         j_j();
         o_();
      }

      b();
   }

   private static final void c(boolean var0) {
      f.h();
      b(var0);
      if (var0) {
         d_c_9[0] = a_3(0);
         d_c_9[1] = a_3(1);
      }

      au = 16;
   }

   private static final void j() {
      if (a_c_19 == null) {
         y_c_2[0] = 0;
         y_c_2[1] = 1;
         if (w_c_2[0] == -1) {
            a(l.a(116, 48, false));
            a_1(1511, 1731);
            int var0;
            if (h.c(0, 2) == 0) {
               var0 = 0;
            } else {
               var0 = 6;
            }

            var0 = n_c_1[var0];
            int var1 = h.c(0, a_c_9[var0] & 255);
            int var2 = a_3(var0, var1);
            int var4 = a_c_9[var0] & 255;

            int var3;
            while ((var3 = h.c(0, var4)) == var1) {
            }

            var0 = a_3(var0, var3);
            b();
            a(l.a(118, 48, false));
            a_1(0, 42725);
            c();
            e(0, var2);
            e(1, var0);
            var1 = var2 + 1;
            var2 = ++var0 + 33;
            var3 = 0;
            var4 = 0;

            for (int var5 = 0; 33 != var5; var5++) {
               int var6 = a_c_9[var1 + var5] & 255;
               var3 += h.a(var6 - (a_c_9[var0 + var5] & 255));
               var4 += h.a(var6 - (a_c_9[var2 + var5] & 255));
            }

            if (var4 < 2112 && var4 < var3) {
               y_c_2[1] = 0;
            }

            b();
            c_6(0);
            b_c_2[16] = h.c(0, b_c_2[17]);
            int var14;
            if ((var14 = h.c(0, 10)) <= 4) {
               b_c_2[12] = 0;
            } else if (var14 <= 7) {
               b_c_2[12] = 1;
            } else {
               b_c_2[12] = 2;
            }
         }

         c_6(1);
         h();
      }
   }

   private static void k() {
      j_j();
      switch (a_c_17) {
         case 256:
            if (a_c_12 == 0) {
               g_c_1 = g_c_6[0];
               ma = 9539985;
               inf_1 = 9539985;
               inf_2 = 14672095;
               mb = inf_2;
               j_h(3);
               D = i_c_6[2];
               a2 = i_c_6[3];
               j_i(6, 9);
               ki_ = 6;
               kj_ = 9;
            } else if (a_c_12 == 6) {
               g_c_1 = g_c_6[5];
               ma = 349947;
               inf_1 = 349947;
               inf_2 = 14672095;
               mb = inf_2;
               j_h(18);
               D = i_c_6[6];
               a2 = i_c_6[12];
               j_i(36, 39);
               ki_ = 36;
               kj_ = 39;
            } else if (a_c_12 == 7) {
               g_c_1 = g_c_6[6];
               ma = 3604540;
               inf_1 = 3604540;
               inf_2 = 14672095;
               mb = inf_2;
               j_h(21);
               D = i_c_6[13];
               a2 = i_c_6[14];
               j_i(42, 45);
               ki_ = 42;
               kj_ = 45;
            } else if (a_c_12 == 8) {
               g_c_1 = g_c_6[7];
               ma = 16728121;
               inf_1 = 16728121;
               inf_2 = 14672095;
               mb = inf_2;
               j_h(24);
               D = i_c_6[15];
               a2 = i_c_6[16];
               j_i(48, 51);
               ki_ = 48;
               kj_ = 51;
            } else if (a_c_12 == 9) {
               g_c_1 = g_c_6[8];
               ma = 24985;
               inf_1 = 24985;
               inf_2 = 3324898;
               mb = inf_2;
               j_h(27);
               D = i_c_6[17];
               a2 = i_c_6[18];
               j_i(54, 57);
               ki_ = 54;
               kj_ = 57;
            } else if (a_c_12 == 10) {
               g_c_1 = g_c_6[9];
               ma = 14548993;
               inf_1 = 14548993;
               inf_2 = 2171169;
               mb = inf_2;
               j_h(30);
               D = i_c_6[19];
               a2 = i_c_6[20];
               j_i(60, 63);
               ki_ = 60;
               kj_ = 63;
            } else {
               g_c_1 = g_c_6[17];
               ma = 1708358;
               inf_1 = 1708358;
               inf_2 = 13421568;
               mb = inf_2;
               j_h(0);
               D = i_c_6[0];
               a2 = i_c_6[1];
               j_i(0, 3);
               ki_ = 0;
               kj_ = 3;
            }
            break;
         case 512:
            if (a_c_12 == 2) {
               g_c_1 = g_c_6[1];
               ma = 0;
               inf_1 = 0;
               inf_2 = 2865049;
               mb = inf_2;
               j_h(6);
               D = i_c_6[4];
               a2 = i_c_6[5];
               j_i(12, 15);
               ki_ = 12;
               kj_ = 15;
            } else if (a_c_12 == 3) {
               g_c_1 = g_c_6[2];
               ma = 81118;
               inf_1 = 81118;
               inf_2 = 14672095;
               mb = inf_2;
               j_h(9);
               D = i_c_6[6];
               a2 = i_c_6[7];
               j_i(18, 21);
               ki_ = 18;
               kj_ = 21;
            } else if (a_c_12 == 6) {
               g_c_1 = g_c_6[10];
               ma = 2615;
               inf_1 = 2615;
               inf_2 = 14672095;
               mb = inf_2;
               j_h(33);
               D = i_c_6[21];
               a2 = i_c_6[22];
               j_i(66, 69);
               ki_ = 66;
               kj_ = 69;
            } else if (a_c_12 == 7) {
               g_c_1 = g_c_6[11];
               ma = 13369364;
               inf_1 = 13369364;
               inf_2 = 14672095;
               mb = inf_2;
               j_h(36);
               D = i_c_6[23];
               a2 = i_c_6[24];
               j_i(72, 75);
               ki_ = 72;
               kj_ = 75;
            } else if (a_c_12 == 8) {
               g_c_1 = g_c_6[12];
               ma = 16517686;
               inf_1 = 16517686;
               inf_2 = 2236201;
               mb = inf_2;
               j_h(39);
               D = i_c_6[25];
               a2 = i_c_6[26];
               j_i(78, 81);
               ki_ = 78;
               kj_ = 81;
            } else if (a_c_12 == 9) {
               g_c_1 = g_c_6[13];
               ma = 9904181;
               inf_1 = 9904181;
               inf_2 = 3919967;
               mb = inf_2;
               j_h(42);
               D = i_c_6[27];
               a2 = i_c_6[28];
               j_i(84, 87);
               ki_ = 84;
               kj_ = 87;
            } else if (a_c_12 == 10) {
               g_c_1 = g_c_6[14];
               ma = 1171850;
               inf_1 = 1171850;
               inf_2 = 14672095;
               mb = inf_2;
               j_h(45);
               D = i_c_6[29];
               a2 = i_c_6[30];
               j_i(90, 93);
               ki_ = 90;
               kj_ = 93;
            } else {
               g_c_1 = g_c_6[17];
               ma = 1708358;
               inf_1 = 1708358;
               inf_2 = 13421568;
               mb = inf_2;
               j_h(0);
               D = i_c_6[0];
               a2 = i_c_6[1];
               j_i(0, 3);
               ki_ = 0;
               kj_ = 3;
            }
            break;
         default:
            if (a_c_12 == 4) {
               g_c_1 = g_c_6[3];
               ma = 202635;
               inf_1 = 202635;
               inf_2 = 2171169;
               mb = inf_2;
               j_h(12);
               D = i_c_6[8];
               a2 = i_c_6[9];
               j_i(24, 27);
               ki_ = 24;
               kj_ = 27;
            } else if (a_c_12 == 5) {
               g_c_1 = g_c_6[4];
               ma = 10702853;
               inf_1 = 10702853;
               inf_2 = 3290163;
               mb = inf_2;
               j_h(15);
               D = i_c_6[10];
               a2 = i_c_6[11];
               j_i(30, 33);
               ki_ = 30;
               kj_ = 33;
            } else if (a_c_12 == 11) {
               g_c_1 = g_c_6[15];
               ma = 11306312;
               inf_1 = 11306312;
               inf_2 = 2171169;
               mb = inf_2;
               j_h(48);
               D = i_c_6[31];
               a2 = i_c_6[32];
               j_i(96, 99);
               ki_ = 96;
               kj_ = 99;
            } else if (a_c_12 == 12) {
               g_c_1 = g_c_6[16];
               ma = 70455;
               inf_1 = 70455;
               inf_2 = 14672095;
               mb = inf_2;
               j_h(51);
               D = i_c_6[33];
               a2 = i_c_6[34];
               j_i(102, 105);
               ki_ = 102;
               kj_ = 105;
            } else {
               g_c_1 = g_c_6[17];
               ma = 1708358;
               inf_1 = 1708358;
               inf_2 = 13421568;
               mb = inf_2;
               j_h(0);
               D = i_c_6[0];
               a2 = i_c_6[1];
               j_i(0, 3);
               ki_ = 0;
               kj_ = 3;
            }
      }

      gg = g_c_1;
   }

   private static final void l() {
      x = null;
      C = null;
      u_c_1 = null;
      t_c_1 = null;
      l0 = null;
      l1_c = null;
      l2 = null;
      l3 = null;
      l4 = null;
      l5 = null;
      l6 = null;
      l7 = null;
      l8 = null;
      l19 = null;
      l20 = null;
      l21 = null;
      l22 = null;
      l23 = null;
      l24 = null;
      l25 = null;
      l26 = null;
      l27 = null;
      l9 = null;
      l10 = null;
      l12 = null;
      l13 = null;
      l14 = null;
      k10 = null;
      d_c_9[0] = null;
      d_c_9[1] = null;
   }

   private static final void m() {
      h_c_5 = null;
      g_c_5 = null;
      f_c_7 = null;
      l();
      f.a(true);
   }

   public static final void a(boolean var0) {
      f.g();
      a_c_19 = null;
      i();
      if (var0) {
         b(true);
      }
   }

   private static final void n() {
      a_c_19 = null;
      w_c_2[0] = -1;
      w_c_2[1] = -1;
      a_c_18[0] = null;
      a_c_18[1] = null;
      d_c_9[0] = null;
      d_c_9[1] = null;
      a_c_7 = null;
   }

   private static final void o() {
      b_c_2[16] = 0;
      b_c_2[12] = 0;
      b_c_2[14] = 1;
      if (a_c_17 == 4096 && (w_c_1 & 1) == 0 && b_c_2[2] == 3) {
         b_c_2[2] = 1;
      }

      if ((a_c_17 & 12032) != 0) {
         g_c_1 = null;
         D = null;
         a2 = null;
         q_c_1 = null;
         s_c_1 = null;
         t_c_1 = null;
      }

      i_c_3 = 0;
      j_c_3 = 1;
      b_c_12 = -1;
      a_c_17 = 0;
      a_c_12 = -1;
      k();
      v_c_2 = null;
      g_c_4 = null;
      A_c_2 = null;
      i_c_4 = null;
      e_c_3 = null;
      w_c_2[0] = -1;
      w_c_2[1] = -1;
      x_c_2[0] = -1;
      x_c_2[1] = -1;
      a_c_7 = null;
      b_c_6 = null;
      a_c_19 = null;
      a_c_18[0] = null;
      a_c_18[1] = null;
      v();
   }

   private static final void d(boolean var0) {
      if (ak == 1) {
         a_6(-1);
      } else if (R < P) {
         int var1 = a_c_1[c_c_11[R] * 3 + 2];
         if (ak == 0) {
            if ((var1 & 2) != 0) {
               if (66 == c_c_11[R]) {
                  f.i();
               }

               ak = 1;
               a_6(-1);
            } else {
               a_6(var1 >> 4 & 127);
            }

            switch (var1 & 12) {
               case 4:
                  b_c_2[var1 >> 11 & 15] = R;
                  break;
               case 8:
                  a_c_17 = (short)(1 << (var1 >> 11 & 15));
                  break;
               case 12:
                  a_c_12 = var1 >> 11 & 15;
            }
         } else if ((c_c_1[4] & 33283) != 0) {
            while (true) {
               if ((c_c_1[4] & 32770) != 0) {
                  R = (R + 1) % P;
               } else if (--R < 0) {
                  R = P - 1;
               }

               if ((a_c_1[c_c_11[R] * 3 + 2] & '耀') == 0) {
                  if (P > 12) {
                     if (R < ag) {
                        ag = R;
                     } else if (R >= ah) {
                        ag = R - 12 + 1;
                     }

                     ah = ag + 12;
                  }

                  a.a(1, false);
                  break;
               }
            }
         } else if ((var1 & 3) == 1 && (c_c_1[4] & 10252) != 0) {
            var1 = var1 >> 4 & 127;
            int var2 = b_c_2[var1];
            int var3 = b_c_2[var1 + 1];
            if ((c_c_1[4] & 8200) != 0) {
               var2 = (var2 + 1) % var3;
            } else if (--var2 < 0) {
               var2 = var3 - 1;
            }

            b_c_2[var1] = var2;
            if (var1 >= 40) {
               ayOnOption(var1, var2);
            }
            if (var1 == 6) {
               if (var2 == 1) {
                  a.a(0, false);
               } else {
                  a.c();
               }
            }
         }

         if (var0) {
            if ((a_c_1[c_c_11[R] * 3 + 2] & 3) != 1) {
               o_c_3 = 301;
               return;
            }

            o_c_3 = -1;
         }
      }
   }

   private static final boolean a_1(int var0) {
      if ((c_c_1[4] & 10252) != 0) {
         if ((c_c_1[4] & 8200) != 0) {
            if (++X == var0) {
               X = 0;
            }
         } else if (--X < 0) {
            X = var0 - 1;
         }

         return true;
      } else {
         return false;
      }
   }

   private static final void f(int var0, int var1) {
      int var2 = X * var0;
      int var3 = F - var2;
      R = 0;

      for (int var4 = 0; var4 < var0; var4++) {
         p_c_2[var4] = 0;
         if (var4 > var3) {
            c_c_11[var4] = 105;
         } else {
            if (var4 == var3) {
               R = var4;
               p_c_2[R] = 20;
            }

            c_c_11[var4] = (short)var1;
         }

         f_c_5[var4] = g_c_4[var2 + var4];
      }

      if (var3 < 0) {
         R = P;
      } else if (var3 >= var0) {
         R = 0;
         p_c_2[R] = 20;
      }

      if (var0 > 12) {
         if (R >= 12 && R < P) {
            ag = R - 12 + 1;
         } else {
            ag = 0;
         }

         ah = ag + 12;
      }

      o_c_3 = -1;
   }

   private static final void g(int var0, int var1) {
      int var2 = var0 * 34;
      d(1, 0, var1, 352, 32, false);
      if ((f_c_2 & 1) != 0 && F >= H) {
         a(a_c_13[99] + ' ' + H, 6, var1 + 11, 6);
      } else {
         a(a_c_13[99] + ' ' + (F + 1), 6, var1 + 11, 6);
      }

      int var3 = 163;

      for (int var4 = 0; var4 < 7; var4++) {
         a(a_c_13[q_c_2[var4]], var3 + 13, var1 + 11, 3);
         if ((var4 & 1) != 0) {
            a_c_4.setColor(7829367);
         } else {
            a_c_4.setColor(13421772);
         }

         a_c_4.fillRect(var3, var1 + 23, 0, 0);
         var3 += 27;
      }

      int var10 = var1 + 23;

      for (int var6 = 0; var6 < var0; var6++) {
         var2 = ag + var6;
         String var8;
         if ((f_c_2 & 1) != 0) {
            var8 = String.valueOf((ag + var6 & 3) + 1);
         } else {
            var8 = String.valueOf(ag + var6 + 1);
         }

         a(var8 + '.', 77, var10 + 18, 40);
         b(78, var10 + 2, s_c_2[m_c_2[var2] * 3 + 1], 0);
         a(g_c_4[m_c_2[var2]], 125, var10 + 13, 17);
         var3 = 163;
         if (m_c_2[var2] == E) {
            a_c_4.drawRegion(l18, 0, 0, 189, 34, 0, var3, var10, 20);
         }

         for (int var5 = 0; var5 < 7; var5++) {
            a(String.valueOf(b_c_11[m_c_2[var2] * 7 + var5]), var3 + 13, var10 + 17, 3);
            var3 += 27;
         }

         var10 += 34;
      }

      h(var10);
   }

   public static final void d() {
      if (av != 0) {
         if (n_c_3 != -1) {
            a_c_4.drawRegion(D, 0, 0, 120, 40, 2, 352, 416, 40);
            a(f_, ff_);
            a(a_c_13[n_c_3], 322, 400, 40);
            a(a_c_14, c_c_10);
         } else if (U != 0) {
            a_c_4.drawRegion(D_, 0, 0, 120, 40, 2, 352, 416, 40);
            a(g_, gg_);
            a(a_c_13[3], 322, 400, 40);
            a(a_c_14, c_c_10);
         }

         if (o_c_3 != -1) {
            a_c_4.drawImage(D, 0, 416, 36);
            a(f_, ff_);
            a(a_c_13[o_c_3], 30, 400, 36);
            a(a_c_14, c_c_10);
         } else {
            a_c_4.drawImage(D_, 0, 416, 36);
            a(g_, gg_);
            a(a_c_13[301], 30, 400, 36);
            a(a_c_14, c_c_10);
         }
      }
   }

   private static void p() {
      if (o_c_3 != -1 && (c_c_1[4] & 4144) != 0) {
         ak = 0;
         a.a(0, false);
      }

      if (n_c_3 != -1 && (c_c_1[4] & 64) != 0) {
         ak = 1;
         if (n_c_3 == 3) {
            a.a(2, false);
         }
      }
   }

   private static final int c_5(int var0) {
      if ((var0 & 1) != 0) {
         return 0;
      } else if ((var0 & 6) != 0) {
         return 1;
      } else if ((var0 & 56) != 0) {
         return 2;
      } else {
         return (var0 & 192) != 0 ? 3 : 0;
      }
   }

   public static final void c(int var0, int var1) {
      c var2;
      (var2 = a_c_19[var0]).d_c = var1;
      a_c_19[var1].d_c = var0;
      a_c_19[var0] = a_c_19[var1];
      a_c_19[var1] = var2;
   }

   private static final void a(int var0, int var1, int var2, int var3, boolean var4) {
      A = a_2(var0, var1);
      if (var4) {
         ao = var2;
      } else {
         ao = var3;
      }
   }

   private static final void e(boolean var0) {
      int var1 = 0;
      a(l.a(114, 48, false));
      if (a_c_17 != 1024 || !f_c_3) {
         a(l.a(123, 95, true));
         switch (a_c_12) {
            case 0:
               if (a_c_17 == 256) {
                  a(144053, 14420, 69, 257, var0);
                  var1 = 256;
               } else {
                  a(251748, 14856, 71, 361, var0);
                  var1 = 16384;
               }
               break;
            case 1:
               if (a_c_17 == 256) {
                  a(158473, 16072, 64, 252, var0);
                  var1 = 512;
               } else {
                  a(266604, 15621, 70, 359, var0);
                  var1 = 0 | '耀';
               }
               break;
            case 2:
               a(1, 14144, 63, 95, var0);
               var1 = 1;
               break;
            case 3:
               a(14145, 22378, 62, 94, var0);
               var1 = 2;
               break;
            case 4:
               a(105820, 22305, 72, 429, var0);
               var1 = 64;
               break;
            case 5:
               a(128125, 15928, 73, 430, var0);
               var1 = 128;
               break;
            case 6:
            case 7:
            case 8:
            case 9:
               var1 = a_c_12 - 6;
               if (a_c_17 == 512) {
                  if (a_c_12 == 6) {
                     a(36523, 22582, 58, 530, var0);
                  } else if (a_c_12 == 7) {
                     a(59105, 16187, 59, 531, var0);
                  } else if (a_c_12 == 8) {
                     a(75292, 17384, 60, 532, var0);
                  } else if (a_c_12 == 9) {
                     a(92676, 13144, 61, 533, var0);
                  }

                  var1 = 0 | 4 << var1;
               } else {
                  if (a_c_12 == 6) {
                     a(174545, 18651, 65, 253, var0);
                  } else if (a_c_12 == 7) {
                     a(193196, 17322, 66, 509, var0);
                  } else if (a_c_12 == 8) {
                     a(210518, 21986, 67, 512, var0);
                  } else if (a_c_12 == 9) {
                     a(232504, 19244, 68, 511, var0);
                  }

                  var1 = 0 | 1024 << var1;
               }
               break;
            case 10:
               if (a_c_17 == 256) {
                  a(300695, 40924, 536, 513, var0);
               } else {
                  a(282225, 18470, 535, 534, var0);
               }
               break;
            case 11:
            case 12:
               if (a_c_12 == 11) {
                  a(341619, 15437, 540, 538, var0);
               } else if (a_c_12 == 12) {
                  a(357056, 18713, 541, 539, var0);
               }
         }
      } else if (!e_c_7) {
         A = a_2(15011, 2315);
         b();
      }

      if (var0) {
         if (a_c_12 == 10) {
            if (a_c_17 == 256) {
               w_c_3 = (short)(w_c_3 | 2);
            } else {
               w_c_3 = (short)(w_c_3 | 1);
            }
         } else if (a_c_12 == 11) {
            w_c_3 = (short)(w_c_3 | 4);
         } else if (a_c_12 == 12) {
            w_c_3 = (short)(w_c_3 | 8);
         } else {
            c_c_5 = (short)(c_c_5 | var1);
         }
      }

      b();
   }

   private static final void q() {
      switch (a_c_17) {
         case 256:
            ao = 147;
            return;
         case 512:
            ao = 146;
            return;
         case 1024:
            ao = 148;
            return;
         case 2048:
            ao = 149;
            return;
         case 8192:
            ao = 537;
            return;
         default:
            ao = 273;
      }
   }

   private static final void h(int var0, int var1) {
      a_c_18[var0] = new int[5];

      for (int var2 = 0; var2 < 5; var2++) {
         a_c_18[var0][var2] = v_c_2[var1 * 5 + var2];
      }

      h_c_3[var0 << 1] = g_c_4[var1 << 1];
      h_c_3[(var0 << 1) + 1] = g_c_4[(var1 << 1) + 1];
      c_6(var0);
   }

   private static void c_6(int var0) {
      if (a_c_7 == null) {
         a_c_7 = new Image[2];
      }

      int var55 = a_c_18[var0][1];
      if (a_c_17 == 256 && a_c_12 == 8 && var55 >= 101 && var55 <= 120) {
         a_c_7[var0] = w_4[var55 - 101];
      } else if (a_c_17 == 256 && a_c_12 == 6 && var55 >= 61 && var55 <= 80) {
         a_c_7[var0] = w_5[var55 - 61];
      } else {
         a_c_7[var0] = w_c_4[var55];
      }
   }

   public static final Image a(Image var0, int var1, int var2, int var3, int var4) {
      Image var5;
      Graphics var6;
      (var6 = (var5 = Image.createImage(var2, var3)).getGraphics()).drawImage(var0, 1, 1 + var1 * -var4, 20);
      var6.setColor(7829367);
      var6.drawRect(0, 0, var2 - 1, var3 - 1);
      return var5;
   }

   public static final void e() {
      a(l.a(121, 48, false));
      a_1(0, 808);
      c();
      int var0 = 0;
      g_c_5 = new byte[20];
      f_c_7 = new byte[30];
      int var1 = 0;
      int var2 = 0;
      int var3 = 0;

      while (var3 < 10) {
         if (var2 == 0) {
            var2 = var3 * 3;
            f_c_7[var2++] = a_c_9[var1++];
            f_c_7[var2++] = a_c_9[var1++];
            f_c_7[var2] = a_c_9[var1++];
            var2 = 1;
         } else {
            g_c_5[var3] = a_c_9[var1++];
            g_c_5[var3 + 10] = (byte)var0;
            var0 += g_c_5[var3];
            var3++;
            var2 = 0;
         }
      }

      h_c_5 = new byte[var2 = var0 << 5];
      var0 = 0;

      while (var2 != var0) {
         h_c_5[var0++] = a_c_9[var1++];
      }

      b();
   }

   public static final int a_2(int var0) {
      return (var0 & 4096) != 0 ? g_c_5[(var0 >> 8 & 15) + 10] + (var0 >> 6 & 3) : g_c_5[(var0 >> 2 & 15) + 10] + (var0 & 3);
   }

   public static final int[] a_3(int var0) {
      int[] var1 = new int[33];
      var0 = a_2(a_c_18[var0][2]);
      int var2 = 0;
      var2++;
      var1[0] = -42;
      var2++;
      var1[1] = 0;
      var2++;
      var1[2] = 1;
      var0 <<= 5;

      for (int var3 = 1; var3 < 11; var3++) {
         var1[var2++] = h_c_5[var0++] * 47 + 64 >> 7;
         var1[var2++] = h_c_5[var0++] * 27 + 64 >> 7;
         var1[var2++] = 1 << h_c_5[var0++];
      }

      return var1;
   }

   private static final void a(int var0, int var1, int var2, int var3, int var4, boolean var5) {
      var0 *= 7;
      r_c_2[var0] = var1;
      r_c_2[var0 + 4] = b(a_c_13[var1]);
      r_c_2[var0 + 5] = var2 + 1;
      byte var6;
      short var7;
      if (var1 != 227 && var1 != 231) {
         var6 = 1;
         var7 = 176;
      } else {
         var6 = 4;
         var7 = 10;
      }

      if (var4 > 1) {
         r_c_2[var0 + 1] = var7;

         for (int var9 = 1; var9 < var4; var9++) {
            r_c_2[var0 + 4] = r_c_2[var0 + 4] + 8 + b(a_c_13[var1 + var9]);
         }

         if (r_c_2[var0 + 4] > var3) {
            ap = var3;
            r_c_2[var0 + 2] = r_c_2[var0 + 5] + 1;
         } else {
            if (var5) {
               ap = r_c_2[var0 + 4] + 10;
            } else {
               ap = var3;
            }

            r_c_2[var0 + 2] = r_c_2[var0 + 5] + (ap - r_c_2[var0 + 4] >> 1);
         }

         r_c_2[var0 + 3] = 16 | var6;
      } else {
         r_c_2[var0 + 1] = var7;
         if (r_c_2[var0 + 4] > var3) {
            ap = var3;
            r_c_2[var0 + 2] = r_c_2[var0 + 5] + 1;
            r_c_2[var0 + 3] = 17;
         } else {
            if (var5) {
               ap = r_c_2[var0 + 4] + 10;
            } else {
               ap = var3;
            }

            r_c_2[var0 + 2] = var2 + (ap >> 1);
            r_c_2[var0 + 3] = 2 | var6;
         }
      }

      r_c_2[var0 + 6] = ap - 1;
      an = 40;
   }

   private static final void d(int var0) {
      var0 *= 7;
      if (r_c_2[var0 + 4] > r_c_2[var0 + 6]) {
         if (an == 0) {
            int var1 = r_c_2[var0 + 2];
            if (p_c_3 % 2 == 0) {
               var1--;
            }

            if (var1 + r_c_2[var0 + 4] < r_c_2[var0 + 5] + 1) {
               var1 = r_c_2[var0 + 5] + r_c_2[var0 + 6];
            }

            r_c_2[var0 + 2] = var1;
            return;
         }

         an--;
      }
   }

   private static final void r() {
      h();
      d_c_9[0] = a_3(0);
      d_c_9[1] = a_3(1);
   }

   private static final void s() {
      a(l.a(123, 95, true));
      if (X < 16) {
         if ((c_c_5 & 1 << X) != 0) {
            A = a_2(c_c_6[X][0], c_c_6[X][1]);
         } else {
            A = a_2(375769, 254);
         }
      } else if ((w_c_3 & 1 << X - 16) != 0) {
         A = a_2(c_c_6[X][0], c_c_6[X][1]);
      } else {
         A = a_2(375769, 254);
      }

      b();
   }

   public static final boolean a_1(boolean var0) {
      if (8 == a_c_17) {
         if (var0) {
            if (i_c_3 == (f.d_c_1 & 3)) {
               switch (C_c_1) {
                  case 0:
                  default:
                     c_c_8 = true;
                     break;
                  case 1:
                  case 2:
                  case 3:
                     c_c_8 = C_c_1 - 1 + 2 <= f.c_c[0];
                     break;
                  case 4:
                     c_c_8 = 3 <= f.c_c[0] - f.c_c[1];
               }
            } else {
               c_c_8 = false;
            }

            a_6(85);
            return true;
         }

         if (B_c_1 < f.c_c_3) {
            c_c_8 = false;
            a_6(85);
            return true;
         }
      }

      return false;
   }

   private static final void a(byte[] var0, int var1, int var2) {
      a_1(var1, var2);

      for (int var3 = 0; var3 < var0.length; var3++) {
         var0[var3] = -1;
      }

      for (int var4 = 0; var4 < var2; var4++) {
         var0[a_c_9[var4] & 255] = (byte)var4;
      }
   }

   public static final void a(d var0, byte[] var1) {
      c_c_9 = var0;
      k_c_2 = var1;
      d_c_7 = var0.b(0, 0);
   }

   public static final int a(char var0) {
      return c_c_9.a_1(0, k_c_2[var0]);
   }

   public static final int a_2(String var0) {
      if (var0 == null) {
         return 0;
      } else {
         int var1;
         if ((var1 = var0.length()) == 0) {
            return 0;
         } else {
            char[] var2 = new char[var1];
            var0.getChars(0, var1, var2, 0);
            short var5 = 0;
            int var3 = var1;

            while (var3-- > 0) {
               char var4;
               if ((var4 = var2[var3]) != ' ' && var4 != '|') {
                  byte var6;
                  if ((var6 = k_c_2[var4]) == -1) {
                     var6 = k_c_2[90];
                  }

                  var5 += c_c_9.a_1(0, var6);
               } else {
                  var5 += 7;
               }
            }

            return var5 - (var1 - 1);
         }
      }
   }

   private static final String[] a(char var0, int var1) {
      String[] var2 = new String[var1];
      DataInputStream var5 = new DataInputStream(a.a_c_1.getClass().getResourceAsStream('/' + String.valueOf(var0)));

      for (int var3 = 0; var3 < var1; var3++) {
         try {
            var2[var3] = var5.readUTF();
         } catch (Throwable var4) {
            return null;
         }
      }

      return var2;
   }

   private static final int a(String var0, char var1) {
      var1 = 0;
      int var2 = 0;

      do {
         var2 = var0.indexOf(124, var2);
         var1++;
         if (var2 != -1) {
            var2++;
         }
      } while (var2 != -1);

      return var1;
   }

   public static final int b(String var0) {
      return a(var0, (char)124) * (d_c_7 + 4) - 4;
   }

   private static final String a(StringBuffer var0, int var1) {
      var1 = var0.length();
      int var2 = 0;
      int var3 = var1;

      for (int var4 = 1; var1 != var4; var4++) {
         if (' ' == var0.charAt(var4)) {
            var3 = var4;
         }

         if (334 < a_2(var0.toString().substring(var2, var4 + 1))) {
            var0.setCharAt(var3, '|');
            var2 = var3 + 1;
         }
      }

      return var0.toString();
   }

   private static final void e(int var0) {
      int var1 = var0 * 7;
      a(a_c_13[r_c_2[var1]], '|', r_c_2[var1 + 1], r_c_2[var1 + 2], r_c_2[var1 + 3], var0);
   }

   public static final void a(String var0, int var1, int var2, int var3, int var4, int var5) {
      var1 = a(var0, '|');
      int var6 = var0.length();
      int var7 = 0;
      if ((var4 & 66) != 0) {
         var3 -= var1 * d_c_7 + (var1 - 1 << 2) >> 1;
      } else if ((var4 & 32) != 0) {
         var3 -= var1 * d_c_7 + (var1 - 1 << 2);
      }

      var4 ^= var4 & 50;
      int var8;
      if (var5 == -1) {
         var5 = 0;
         var8 = 416;
      } else {
         var1 = var5 * 7;
         var5 = r_c_2[var1 + 5];
         var8 = r_c_2[var1 + 6];
      }

      a_c_4.setClip(0, var5, 352, var8);

      while (var7 < var6 && var3 < var5 + var8) {
         if ((var1 = var0.indexOf(124, var7)) == -1) {
            var1 = var6;
         }

         if (var3 + d_c_7 >= var5) {
            a(var0.substring(var7, var1), var2, var3, var4 | 16);
         }

         var7 = var1 + 1;
         var3 += d_c_7 + 4;
      }

      a_c_4.setClip(0, 0, 352, 416);
   }

   public static final void a(String var0, int var1, int var2, int var3) {
      int var4;
      char[] var5 = new char[var4 = var0.length()];
      int[][] var6 = new int[var4][2];
      int var7 = 0;
      var0.getChars(0, var4, var5, 0);

      for (int var9 = 0; var9 < var4; var9++) {
         if (var5[var9] != ' ' && var5[var9] != '|') {
            byte var8;
            if ((var8 = k_c_2[var5[var9] & 255]) == -1) {
               var8 = k_c_2[90];
            }

            var6[var9][0] = var8;
            var6[var9][1] = c_c_9.a_1(0, var8);
            var7 += var6[var9][1];
         } else {
            var6[var9][0] = -1;
            var6[var9][1] = 7;
            var7 += 7;
         }
      }

      var7 -= var4 - 1;
      if ((var3 & 66) != 0) {
         var2 -= d_c_7 >> 1;
      } else if ((var3 & 32) != 0) {
         var2 -= d_c_7;
      }

      if ((var3 & 1) != 0) {
         var1 -= var7 >> 1;
      } else if ((var3 & 8) != 0) {
         var1 -= var7;
      }

      for (int var10 = 0; var10 < var4; var10++) {
         if (var6[var10][0] != -1) {
            int var12 = var6[var10][0];
            d var11 = c_c_9;
            c_c_9.a_c = var12;
            var11.d_c = var11.b_c + var11.a_c * 4 * var11.i_c;
            c_c_9.a(var1, var2, 0, false);
         }

         var1 += var6[var10][1] + -1;
      }
   }

   private static final byte[] a_1() {
      int var0 = a_c_3.getAppProperty("MIDlet-Version").hashCode();
      byte[] var1;
      (var1 = new byte[27])[0] = (byte)(var0 >> 24);
      var1[1] = (byte)(var0 >> 16);
      var1[2] = (byte)(var0 >> 8);
      var1[3] = (byte)var0;
      var1[4] = c_c_4;
      var1[5] = (byte)b_c_2[4];
      var1[6] = (byte)(b_c_2[10] + (b_c_2[8] << 1) + (b_c_2[0] << 4));
      var1[7] = a_c_11;
      var1[8] = e_c_2;
      var1[9] = (byte)w_c_1;
      var1[10] = d_c_2;
      var1[11] = (byte)(x_c_1 >> 8);
      var1[12] = (byte)x_c_1;
      var1[13] = (byte)(y_c_1 >> 8);
      var1[14] = (byte)y_c_1;
      var1[15] = (byte)(z_c_1 >> 8);
      var1[16] = (byte)z_c_1;
      var1[17] = (byte)(A_c_1 >> 8);
      var1[18] = (byte)A_c_1;
      var1[19] = (byte)(c_c_5 >> 8);
      var1[20] = (byte)c_c_5;
      var1[21] = (byte)b_c_2[36];
      var1[22] = (byte)b_c_2[2];
      var1[23] = (byte)(cb >> 8);
      var1[24] = (byte)cb;
      var1[25] = (byte)(w_c_3 >> 8);
      var1[26] = (byte)w_c_3;
      return var1;
   }

   public static final void f() {
      a("cnf", a_1(), 27);
   }

   private static final void t() {
      byte[] var0;
      (var0 = new byte[262])[0] = (byte)F;
      var0[1] = (byte)(d_c_10 >> 8);
      var0[2] = (byte)d_c_10;
      int var1 = a_c_18[i_c_3][3];
      var0[3] = (byte)(var1 >> 16);
      var0[4] = (byte)(var1 >> 8);
      var0[5] = (byte)var1;
      var1 = 6;
      int var2 = 54;

      for (int var3 = 0; var3 < 16; var3++) {
         int var4 = A_c_2[var3];
         var0[var1++] = (byte)(var4 >> 16);
         var0[var1++] = (byte)(var4 >> 8);
         var0[var1++] = (byte)var4;
         if (i_c_4[var3] != null) {
            byte[] var5;
            var4 = (var5 = i_c_4[var3].getBytes()).length;
            var0[var2++] = (byte)var4;
            System.arraycopy(var5, 0, var0, var2, var4);
         } else {
            var2++;
            var4 = 0;
         }

         var2 += var4;
      }

      a("et", var0, 262);
      d_c_2 = (byte)(d_c_2 | 32);
      f();
   }

   private static final void u() {
      d_c_2 &= -33;
      w_c_1 &= -5;
      String var0 = "et";

      try {
         RecordStore.deleteRecordStore(var0);
      } catch (Throwable var1) {
      }

      f();
   }

   private static final byte[] a_2(boolean var0) {
      byte[] var1 = new byte[25];
      a(l.a(116, 48, false));
      a_1(1511, 1731);
      c();
      Y = a_c_9[n_c_1[0]] & 255;
      int var2 = n_c_1[0] + 1;
      a(l.a(118, 48, false));
      b(0, 42725);
      c();
      int[] var3 = new int[5];
      int[] var4 = new int[5];

      for (int var5 = 0; var5 < 5; var5++) {
         var4[var5] = h.c(0, Y);
      }

      int var12 = 0;

      for (int var6 = 0; var6 < Y; var6++) {
         for (int var7 = 0; var7 < 5; var7++) {
            if (var4[var7] == var6) {
               var3[var12++] = (a_c_9[var2++] & 255) << 8 | a_c_9[var2++] & 255;
            }
         }
      }

      b();
      int[] var9 = var3;
      int var10 = 0;

      for (int var11 = 0; var11 < 5; var11++) {
         var1[var10] = (byte)var11;
         var1[var10 + 1] = (byte)(var9[var11] >> 8);
         var1[var10 + 2] = (byte)var9[var11];
         if (var0) {
            var1[var10 + 3] = (byte)(e_c[var11] >> 8);
            var1[var10 + 4] = (byte)e_c[var11];
         } else {
            var1[var10 + 3] = (byte)(f_c[var11] >> 8);
            var1[var10 + 4] = (byte)f_c[var11];
         }

         var10 += 5;
      }

      return var1;
   }

   private static final void f(boolean var0) {
      byte[] var3;
      if (var0) {
         var3 = a_1("fgc");
      } else {
         var3 = a_1("fkc");
      }

      z_c_2 = new int[15];
      int var1 = 0;

      for (int var2 = 0; var2 < 25; var2 += 5) {
         z_c_2[var1] = var3[var2];
         z_c_2[var1 + 1] = ((var3[var2 + 1] & 255) << 8) + (var3[var2 + 2] & 255);
         z_c_2[var1 + 2] = ((var3[var2 + 3] & 255) << 8) + (var3[var2 + 4] & 255);
         var1 += 3;
      }
   }

   private static final void a(byte var0) {
      int var0i = 0;
      d_c_8 = false;
      L = 0;
      H = 0;
      J = 0;
      f_c_2 = 0;
      u_c_2 = null;
      int var1;
      if ((a_c_17 & 10752) != 0) {
         byte var2;
         if (a_c_12 >= 6 && a_c_12 != 11 && a_c_12 != 12) {
            var2 = 3;
            var1 = 16;
            I = 16;
            G = 4;
            M = 3;
            b_c_2[14] = 1;
         } else {
            f_c_2 = (byte)(f_c_2 | 1);
            switch (a_c_12) {
               case 2:
               default:
                  var1 = 32;
                  G = 7;
                  M = 3;
                  H = 3;
                  break;
               case 3:
                  var1 = 16;
                  G = 6;
                  M = 2;
                  H = 3;
                  break;
               case 4:
               case 11:
                  var1 = 32;
                  G = 10;
                  M = 1;
                  H = 6;
                  f_c_2 = (byte)(f_c_2 | 6);
                  break;
               case 5:
               case 12:
                  var1 = 48;
                  J = 8;
                  G = 11;
                  M = 1;
                  H = 6;
                  f_c_2 = (byte)(f_c_2 | 6);
            }

            if (var0 != -1) {
               f_c_2 = (byte)var0;
            }

            if ((f_c_2 & 1) == 0) {
               var2 = 3;
               var1 = (var1 >> 1) + J;
               J = 0;
               if ((f_c_2 & 32) != 0) {
                  if (F >= G - 2) {
                     I = var1 >> G - 2 - H;
                  } else {
                     I = var1 >> F - H;
                  }

                  m_c_2 = new byte[I];
               } else {
                  I = var1;
               }

               if ((f_c_2 & 4) == 0) {
                  b_c_2[14] = 1;
               } else {
                  b_c_2[14] = 0;
               }
            } else {
               var2 = 7;
               I = var1;
               m_c_2 = new byte[var1];
               var0i = I;

               while (var0i-- > 0) {
                  m_c_2[var0i] = (byte)var0i;
               }

               if ((f_c_2 & 2) != 0) {
                  o_c_2 = new byte[(I >> 2) * 18];
               }

               b_c_2[14] = 0;
            }
         }

         var0i = var1 * var2;
      } else {
         if (a_c_17 != 1024) {
            if (a_c_12 >= 6) {
               var1 = 20;
               G = 38;
               f_c_2 = (byte)(f_c_2 | 4);
            } else {
               var1 = 16;
               G = 15;
            }

            var0i = var1 * 7;
            m_c_2 = new byte[var1];
            int var6 = var1;

            while (var6-- > 0) {
               m_c_2[var6] = (byte)var6;
            }
         } else {
            var1 = 16;
            var0i = 112;
            G = 15;
            e_c_7 = false;
            t_c_2 = new int[16];
            m_c_2 = new byte[16];
            int var5 = 16;

            while (var5-- > 0) {
               m_c_2[var5] = (byte)var5;
            }

            f_c_3 = false;
         }

         I = var1;
         M = 0;
         b_c_2[14] = 0;
      }

      s_c_2 = new int[(K = var1 + J) * 3];
      b_c_11 = new short[var0i];
   }

   private static final void v() {
      s_c_2 = null;
      b_c_11 = null;
      m_c_2 = null;
      e_c_6 = null;
      n_c_2 = null;
      o_c_2 = null;
      t_c_2 = null;
      u_c_2 = null;
      f_c_2 = 0;
      f_c_3 = false;
      e_c_7 = false;
   }

   private static final int a_2() {
      switch (a_c_12) {
         case 0:
            return 0;
         case 1:
         case 4:
         case 5:
         case 11:
         case 12:
         default:
            return -1;
         case 2:
            return 22;
         case 3:
            return 8;
         case 6:
            return 2;
         case 7:
            return 1;
         case 8:
            return 4;
         case 9:
            return 3;
         case 10:
            return 5;
      }
   }

   private static final void a(int var0, int var1, String[] var2, int[] var3, int var4) {
      if (var0 == var4) {
         E = var1;
      }

      var2[var1] = g_c_4[var0];
      var0 *= 3;
      var1 *= 3;
      var3[var1] = s_c_2[var0];
      var3[var1 + 1] = s_c_2[var0 + 1];
      var3[var1 + 2] = s_c_2[var0 + 2];
   }

   private static final void a(int var0, String[] var1, int[] var2) {
      I = var0;
      J = 0;
      K = I + J;
      g_c_4 = var1;
      s_c_2 = var2;
      b_c_11 = new short[var0 * 3];
   }

   private static final String a_4(int var0) {
      try {
         var0 += 149;
         int var1 = ((a_c_9[var0] & 255) << 8 | a_c_9[var0 + 1] & 255) + 2;
         var0 += var1;
         var1 = ((a_c_9[var0] & 255) << 8 | a_c_9[var0 + 1] & 255) + 2;
         return DataInputStream.readUTF(new DataInputStream(new ByteArrayInputStream(a_c_9, var0, var1)));
      } catch (Throwable var2) {
         return null;
      }
   }

   private static final void w() {
      if (g_c_4 == null) {
         a(l.a(118, 48, false));
         a_1(0, 42725);
         c();
         g_c_4 = new String[K];

         for (int var0 = 0; var0 < K; var0++) {
            g_c_4[var0] = a_4(s_c_2[var0 * 3]);
         }

         b();
      }
   }

   private static final void a(int var0, int var1, int[] var2) {
      var0 = s_c_2[var0 * 3 + 2];
      var1 = s_c_2[var1 * 3 + 2];
      int var3 = 5;
      int var4 = 5;

      for (int var5 = 0; var5 < 5; var5++) {
         var3 += var0 >> (var5 << 2) & 15;
         var4 += var1 >> (var5 << 2) & 15;
      }

      int var13;
      if (h.c(0, 6) == 5) {
         var13 = h.c(0, 3);
      } else {
         var13 = 0;
      }

      var0 = var3 + var4 >> 1;
      if ((var0 = h.c(0, var3 + var4 + var0)) < var3) {
         var0 = (var1 = h.c(0, 2)) + 1 + h.c(0, 3 - var1 + var13);
      } else if (var0 < var3 + var4) {
         var1 = (var0 = h.c(0, 2)) + 1 + h.c(0, 3 - var0 + var13);
      } else {
         var1 = var0 = h.c(0, 2);
      }

      var2[0] = var0;
      var2[1] = var1;
      if (var0 != 0) {
         while (var0-- > 0) {
            var2[4 + h.c(0, 3)]++;
         }
      }

      if (var1 != 0) {
         var0 = var1;

         while (var0-- > 0) {
            var2[7 + h.c(0, 3)]++;
         }
      }
   }

   private static final void g(boolean var0) {
      if (a_c_17 == 512 || var0) {
         d_c_2 &= -3;
         x_c_1 = 0;
         String var1 = "cup";

         try {
            RecordStore.deleteRecordStore(var1);
         } catch (Throwable var5) {
         }
      }

      if (a_c_17 == 256 || var0) {
         d_c_2 &= -2;
         y_c_1 = 0;
         String var6 = "lg";

         try {
            RecordStore.deleteRecordStore(var6);
         } catch (Throwable var4) {
         }
      }

      if (a_c_17 == 1024 || var0) {
         d_c_2 &= -5;
         z_c_1 = 0;
         String var7 = "sc";

         try {
            RecordStore.deleteRecordStore(var7);
         } catch (Throwable var3) {
         }
      }

      if (a_c_17 == 8192 || var0) {
         d_c_2 &= -65;
         cb = 0;
         String var8 = "cnbl";

         try {
            RecordStore.deleteRecordStore(var8);
         } catch (javax.microedition.rms.RecordStoreException varE) {
            throw sneakyThrow(varE);
         }
      }

      if (a_c_17 == 2048 || var0) {
         d_c_2 &= -9;
         A_c_1 = 0;
         String var9 = "uefa";

         try {
            RecordStore.deleteRecordStore(var9);
         } catch (Throwable var2) {
         }
      }

      f();
   }

   private static final String a(int var0, int var1, String var2) {
      if ((f_c_2 & 1) != 0 && F < var1) {
         return a_c_13[79] + " - " + var2;
      } else if (var0 == 1) {
         return a_c_13[74];
      } else {
         String var3 = "1/" + String.valueOf(var0) + ' ' + a_c_13[74];
         if ((f_c_2 & 4) != 0) {
            return (f_c_2 & 8) != 0 ? var3 + " - " + a_c_13[78] : var3 + " - " + a_c_13[77];
         } else {
            return var3;
         }
      }
   }

   private static final void x() {
      int var2 = 0;
      byte[] var0;
      if (a_c_17 == 512) {
         var0 = a_1("cup");
      } else if (a_c_17 == 256) {
         var0 = a_1("lg");
      } else if (a_c_17 == 1024) {
         var0 = a_1("sc");
      } else if (a_c_17 == 8192) {
         var0 = a_1("cnbl");
      } else {
         var0 = a_1("uefa");
      }

      a_c_12 = (var0[0] & 240) >> 4;
      var2++;
      b_c_2[2] = var0[0] & 15;
      var2++;
      F = var0[1] & 255;
      var2++;
      a(f_c_2 = var0[2]);
      var2++;
      E = var0[3] & 255;
      a(l.a(118, 48, false));
      a_1(0, 42725);
      c();
      g_c_4 = new String[K];

      for (int var3 = 0; K != var3; var3++) {
         int var1 = (var0[var2++] & 255) << 8 | var0[var2++] & 255;
         int var4 = var3 * 3;
         s_c_2[var4] = var1;
         s_c_2[var4 + 1] = a_c_9[var1] & 255;
         s_c_2[var4 + 2] = (a_c_9[var1 + 113] & 255) << 16 | (a_c_9[var1 + 113 + 1] & 255) << 8 | a_c_9[var1 + 113 + 2] & 255;
         g_c_4[var3] = a_4(var1);
      }

      b();
      if ((a_c_17 & 10752) != 0) {
         if ((f_c_2 & 1) != 0) {
            if ((f_c_2 & 2) != 0) {
               for (int var20 = 0; var20 < o_c_2.length; var20++) {
                  o_c_2[var20] = var0[var2++];
               }
            }

            var2 = a(var0, var2);
         } else {
            if ((f_c_2 & 32) != 0) {
               for (int var21 = 0; var21 < m_c_2.length; var21++) {
                  m_c_2[var21] = var0[var2++];
               }
            }

            for (int var22 = 0; K != var22; var22++) {
               int var5 = var22 * 3;
               b_c_11[var5] = (short)(var0[var2++] & 255);
               b_c_11[var5 + 1] = (short)(var0[var2++] & 255);
               b_c_11[var5 + 2] = (short)(var0[var2++] & 255);
            }
         }
      } else {
         if (a_c_17 != 256) {
            for (int var23 = 0; I != var23; var23++) {
               t_c_2[var23] = (var0[var2++] & 255) << 8 | var0[var2++] & 255;
            }

            if (var0[var2++] == 15) {
               e_c_7 = true;
            }
         }

         var2 = a(var0, var2);
      }

      int var6;
      if ((var6 = var0[var2++] & 255) != 0) {
         u_c_2 = new int[var6];

         for (int var24 = 0; var6 != var24; var24++) {
            u_c_2[var24] = (var0[var2++] & 255) << 24 | (var0[var2++] & 255) << 16 | (var0[var2++] & 255) << 8 | var0[var2++] & 255;
         }
      }

      if ((f_c_2 & 1) != 0) {
         int var25 = I >> 2;

         for (int var7 = 0; var25 != var7; var7++) {
            i(var7 << 2, (var7 << 2) + 4);
         }
      } else if ((a_c_17 & 1280) != 0) {
         i(0, I);
         if (a_c_17 == 1024 && F == G && (!e_c_7 && (m_c_2[0] == E || m_c_2[1] == E) || e_c_7 && (m_c_2[15] == E || m_c_2[14] == E))) {
            f_c_3 = true;
         }
      }

      if ((a_c_17 & 12032) != 0) {
         p_();
      }
   }

   private static final void a_1(int var0, int var1, int var2) {
      a_c_4.drawImage(y, var0, var1, var2);
   }

   private static final void h(boolean var0) {
      if ((f_c_2 & 4) == 0 || (f_c_2 & 8) != 0) {
         F++;
      }

      if (F == G - 1) {
         f_c_2 = (byte)(f_c_2 & 32);
         b_c_2[14] = 1;
      }

      if (var0 && (f_c_2 & 24) == 24) {
         int var0i = I >> 1;
         int[] var1 = new int[var0i];
         int var2 = 0;

         for (int var3 = 0; var3 < I; var3++) {
            byte var4 = m_c_2[var3];
            if (b_c_11[var4 * 3] == F - H) {
               var1[var2++] = var4;
            }
         }

         m_c_2 = new byte[var0i];

         for (int var7 = 0; var7 < var0i; var7++) {
            int var8;
            do {
               var2 = h.c(0, var0i);
            } while ((var8 = var1[var2]) == -1);

            var1[var2] = -1;
            m_c_2[var7] = (byte)var8;
         }

         I = var0i;
      }

      if ((f_c_2 & 16) != 0 && F == G - 2) {
         f_c_2 &= -17;
      }

      if ((f_c_2 & 4) != 0) {
         f_c_2 = (byte)(f_c_2 & -9 | f_c_2 & 8 ^ 8);
      } else {
         f_c_2 &= -9;
      }
   }

   private static final int d_1(int var0) {
      return var0 == E ? 10083822 : 15658734;
   }

   private static final void b(int var0, int var1, int var2, int var3, int var4, boolean var5) {
      int var6 = var3;
      if ((f_c_2 & 32) != 0) {
         var6 = m_c_2[var3];
      }

      if ((var6 = b_c_11[var6 * 3] - (G - H - (M + 1))) > 0) {
         a_c_4.setColor(16711680);

         for (int var7 = 0; var7 < var6; var7++) {
            if (var7 >= var4) {
               if (!var5) {
                  a_c_4.fillRect(var0, var1, 37, 1);
               } else {
                  a_c_4.fillRect(var0 - 37, var1, 37, 1);
               }
            } else {
               if (var5) {
                  var0 -= 7;
               }

               a_c_4.fillRect(var0, var1, 7, 1);
               if (!var5) {
                  var0 += 7;
               }

               if ((var3 & 1 << var7) != 0) {
                  a_c_4.drawLine(var0, var1, var0, var1 - var2);
                  var1 -= var2;
               } else {
                  a_c_4.drawLine(var0, var1, var0, var1 + var2);
                  var1 += var2;
               }

               var2 <<= 1;
            }
         }
      }
   }

   private static final void c(int var0, int var1, int var2, int var3, int var4, boolean var5) {
      int var6 = 150 >> var3;
      int var7 = var1 - (var6 >> 1);
      var1 += var6 >> 1;
      a_c_4.setColor(14672095);
      a_c_4.drawLine(var0, var7, var0, var1);
      if (!var5) {
         var0 -= 7;
      }

      a_c_4.fillRect(var0, var7, 7, 1);
      a_c_4.fillRect(var0, var1, 7, 1);
      if (var5) {
         var0 += 7;
      }

      var2 <<= 1;
      if (++var3 >= var4) {
         if (var5) {
            var2 += 1 << var4;
         }

         var3 = var2++;
         b(var0, var7, var6 >> 1, var3, var4, var5);
         b(var0, var1, var6 >> 1, var2, var4, var5);
         if (!var5) {
            var0 -= 33;
         }

         var4 = var7 - 16;
         var1 -= 16;
         if ((f_c_2 & 32) != 0) {
            var3 = m_c_2[var3];
            var2 = m_c_2[var2];
         }

         b(var0 + 1, var4 + 1, s_c_2[var3 * 3 + 1], 0);
         b(var0 + 1, var1 + 1, s_c_2[var2 * 3 + 1], 0);
      } else {
         c(var0, var7, var2, var3, var4, var5);
         c(var0, var1, var2 + 1, var3, var4, var5);
      }
   }

   private static final void a(int var0, int var1, short var2, short var3) {
      int var4;
      short var5;
      short var7;
      if (var0 < var1) {
         var4 = var0;
         var5 = (short)var2;
         var0 = var1;
         var7 = (short)var3;
         var2 = (short)(-var3);
      } else {
         var4 = var1;
         var5 = (short)var3;
         var7 = (short)var2;
         var2 = var3;
      }

      var0 = (var3 = (short)(var4 >> 2)) * 18 + i_c[var4 - (var3 << 2)] + (var0 - var4 - 1) * 3;
      if (var5 > var7) {
         o_c_2[var0] = (byte)(o_c_2[var0] + 3);
      } else if (var5 < var7) {
         o_c_2[var0] = (byte)(o_c_2[var0] - 3);
      }

      o_c_2[var0 + 1] = (byte)(o_c_2[var0 + 1] + (byte)(var5 - var7));
      o_c_2[var0 + 2] = (byte)(o_c_2[var0 + 2] + var2);
   }

   public static final boolean a_3() {
      return (f_c_2 & 14) == 14;
   }

   public static final int a_1(int var0, int var1, int[] var2) {
      int var3 = 0;
      int var4 = 0;
      if (var2 != null) {
         var3 = var2[0];
         var4 = var2[1];
      }

      int var6;
      if ((var6 = b_c_11[var0 + 1] + b_c_11[var0 + 2] + var3 - (b_c_11[var1 + 1] + b_c_11[var1 + 2] + var4)) > 0) {
         return 0;
      } else if (var6 < 0) {
         return 1;
      } else if ((var0 = b_c_11[var0 + 2] - (b_c_11[var1 + 2] + var4)) > 0) {
         return 32;
      } else {
         return var0 < 0 ? 33 : -1;
      }
   }

   private static final void i(int var0, int var1) {
      int var2 = 0;

      for (int var3 = var0; var1 != var3; var3++) {
         short var4 = -1;
         short var5 = -128;
         short var6 = -1;
         int var7 = -1;

         for (int var8 = var0; var1 != var8; var8++) {
            if ((var2 & 1 << var8) == 0) {
               int var9 = var8 * 7;
               short var10 = b_c_11[var9];
               short var11 = b_c_11[var9 + 6];
               short var15 = b_c_11[var9 + 4];
               if (var10 > var4) {
                  var4 = var10;
                  var5 = var11;
                  var6 = var15;
                  var7 = var8;
               } else if (var10 == var4) {
                  boolean var10000;
                  label48: {
                     var4 = var10;
                     if ((f_c_2 & 2) != 0 && F == H - 1) {
                        int var14;
                        int var12 = (var14 = var7 >> 2) * 18 + i_c[var7 - (var14 << 2)] + (var8 - var7 - 1) * 3;
                        if (o_c_2[var12] < 0 || o_c_2[var12 + 1] < 0 || o_c_2[var12 + 2] < 0) {
                           var10000 = true;
                           break label48;
                        }
                     }

                     var10000 = false;
                  }

                  if (var10000 || var11 > var5) {
                     var5 = var11;
                     var6 = var15;
                     var7 = var8;
                  } else if (var11 == var5) {
                     var5 = var11;
                     if (var15 > var6) {
                        var6 = var15;
                        var4 = var10;
                        var7 = var8;
                     }
                  }
               }
            }
         }

         m_c_2[var3] = (byte)var7;
         var2 |= 1 << var7;
      }
   }

   private static final void b(int var0, int var1, short var2, short var3) {
      b_c_11[var0 + 4] = (short)(b_c_11[var0 + 4] + var2);
      b_c_11[var0 + 5] = (short)(b_c_11[var0 + 5] + var3);
      b_c_11[var0 + 6] = (short)(b_c_11[var0 + 6] + var2);
      b_c_11[var0 + 6] = (short)(b_c_11[var0 + 6] - var3);
      b_c_11[var1 + 4] = (short)(b_c_11[var1 + 4] + var3);
      b_c_11[var1 + 5] = (short)(b_c_11[var1 + 5] + var2);
      b_c_11[var1 + 6] = (short)(b_c_11[var1 + 6] + var3);
      b_c_11[var1 + 6] = (short)(b_c_11[var1 + 6] - var2);
      if (var2 > var3) {
         b_c_11[var0 + 1]++;
         b_c_11[var0] = (short)(b_c_11[var0] + 3);
         b_c_11[var1 + 3]++;
      } else if (var3 > var2) {
         b_c_11[var1 + 1]++;
         b_c_11[var1] = (short)(b_c_11[var1] + 3);
         b_c_11[var0 + 3]++;
      } else {
         b_c_11[var1 + 2]++;
         b_c_11[var1]++;
         b_c_11[var0 + 2]++;
         b_c_11[var0]++;
      }
   }

   private static final byte[] a_5(int var0) {
      int var1 = var0 << 1;
      byte[] var2 = new byte[var0];
      byte[] var3 = new byte[var0];
      byte[] var4 = new byte[var1];
      byte var5 = (byte)(var1 - F % var1);
      var2[0] = 0;

      for (int var6 = 1; var6 < var0; var6++) {
         if (var5 == var1) {
            var5 = 1;
         }

         var2[var6] = var5++;
      }

      for (int var8 = var0; var8-- > 0; var3[var8] = var5++) {
         if (var5 == var1) {
            var5 = 1;
         }
      }

      for (int var9 = 0; var9 < var0; var9++) {
         var1 = var9 << 1;
         if ((f_c_2 & 8) != 0) {
            var4[var1] = var3[var9];
            var4[var1 + 1] = var2[var9];
         } else {
            var4[var1] = var2[var9];
            var4[var1 + 1] = var3[var9];
         }
      }

      return var4;
   }

   private static final int a(byte[] var0, int var1) {
      for (int var2 = 0; I != var2; var2++) {
         short var3 = (short)(var0[var1++] & 255);
         short var4 = (short)(var0[var1++] & 255);
         short var5 = (short)((var0[var1++] & 255) << 8 | var0[var1++] & 255);
         short var6 = (short)((var0[var1++] & 255) << 8 | var0[var1++] & 255);
         int var7 = var2 * 7;
         b_c_11[var7 + 1] = var3;
         b_c_11[var7 + 2] = var4;
         b_c_11[var7 + 4] = var5;
         b_c_11[var7 + 5] = var6;
         b_c_11[var7 + 3] = (short)(F - var3 - var4);
         b_c_11[var7] = (short)(var3 * 3 + var4);
         b_c_11[var7 + 6] = (short)(var5 - var6);
      }

      return var1;
   }

   private static final int b(byte[] var0, int var1) {
      for (int var3 = 0; I != var3; var3++) {
         int var4 = var3 * 7;
         var0[var1++] = (byte)b_c_11[var4 + 1];
         var0[var1++] = (byte)b_c_11[var4 + 2];
         short var2 = b_c_11[var4 + 4];
         var0[var1++] = (byte)(var2 >> 8);
         var0[var1++] = (byte)var2;
         var2 = b_c_11[var4 + 5];
         var0[var1++] = (byte)(var2 >> 8);
         var0[var1++] = (byte)var2;
      }

      return var1;
   }

   private static final void i(boolean var0) {
      if (u_c_2 != null) {
         int var1 = u_c_2.length;
         int var2 = 0;

         for (int var3 = 0; var3 < var1; var3++) {
            int var4 = u_c_2[var3];
            byte var5;
            if (var0 && ((var5 = (byte)((var4 & 7340032) >> 20)) & 4) != 4 && (var5 & 3) != 3) {
               var4 &= -7340033;
            }

            if ((var4 & -1048576) != 0) {
               u_c_2[var2++] = var4;
            }
         }

         int[] var6 = new int[var2];
         System.arraycopy(u_c_2, 0, var6, 0, var2);
         u_c_2 = var6;
      }
   }

   private static final void y() {
      int var0 = a_c_18[i_c_3][0];
      int var1 = a_c_18[j_c_3][0];
      int var2;
      if (f.a_c_4[0] != null) {
         var2 = f.c_c[0] + f.c_c[1];
      } else {
         var2 = 0;
      }

      for (int var3 = 0; var2 + 16 != var3; var3++) {
         int var4;
         int var10;
         if (var3 < 16) {
            int var5 = a_c_19[Z + var3].c_c_1;
            if (a_c_19[Z + var3].c_c_1 == 0) {
               continue;
            }

            var4 = (var0 << 4) + a_c_19[Z + var3].e_c;
            if ((var5 & 4) == 4 || (var5 & 3) == 3) {
               var5 = 0;
            } else if ((var5 & 16) != 0) {
               var5 = 4;
            } else {
               if ((var5 & 1) != 0) {
                  var5 |= 2;
               }

               if ((var5 & 8) != 0) {
                  var5 |= 1;
               } else {
                  var5 &= -2;
               }
            }

            var10 = (var5 & -25) << 20;
         } else {
            c var6;
            if ((var6 = f.a_c_4[var3 - 16]).a_c == i_c_3) {
               var4 = (var0 << 4) + var6.e_c;
            } else {
               var4 = (var1 << 4) + var6.e_c;
            }

            var10 = 8388608;
         }

         if (u_c_2 == null) {
            (u_c_2 = new int[1])[0] = var10 | var4;
         } else {
            int var11;
            int var7 = var11 = u_c_2.length;

            while (var7-- > 0) {
               int var13 = u_c_2[var7] & 1048575;
               boolean var8 = false;
               if (var13 == var4) {
                  if (var3 < 16) {
                     u_c_2[var7] = u_c_2[var7] & -7340033;
                     u_c_2[var7] = u_c_2[var7] | var10;
                  } else {
                     u_c_2[var7] = u_c_2[var7] + var10;
                  }
                  break;
               }
            }

            if (var7 < 0) {
               int[] var12 = u_c_2;
               u_c_2 = new int[var11 + 1];
               System.arraycopy(var12, 0, u_c_2, 0, var11);
               u_c_2[var11] = var10 | var4;
            }
         }
      }
   }

   private static final void a(int[] var0, int var1, int var2) {
      if (var0[0] != 0 || var0[1] != 0) {
         int var3;
         if (u_c_2 == null) {
            var3 = 0;
         } else {
            var3 = u_c_2.length;
         }

         var1 = s_c_2[var1 * 3];
         var2 = s_c_2[var2 * 3];

         for (int var4 = 0; var4 < 6; var4++) {
            int var5;
            if ((var5 = var0[var4 + 4]) != 0) {
               int var6;
               if (var4 < 3) {
                  var6 = (var1 << 4) + 10 - var4;
               } else {
                  var6 = (var2 << 4) + 10 - (var4 - 3);
               }

               int var7;
               for (var7 = 0; var7 < var3; var7++) {
                  int var10000 = u_c_2[var7] & 1048575;
                  boolean var8 = false;
                  if (var10000 == var6) {
                     u_c_2[var7] = u_c_2[var7] + (var5 << 23);
                     break;
                  }
               }

               if (var7 == var3) {
                  int[] var11 = u_c_2;
                  u_c_2 = new int[++var3];
                  if (var7 != 0) {
                     System.arraycopy(var11, 0, u_c_2, 0, var7);
                  }

                  u_c_2[var7] = var6 | var5 << 23;
               }
            }
         }
      }
   }

   private static final void z() {
      if (u_c_2 != null) {
         int var0 = u_c_2.length;

         while (var0-- > 1) {
            int var1 = u_c_2[var0] >>> 23;
            int var2 = var0;

            while (var2-- > 0) {
               int var3 = u_c_2[var2] >>> 23;
               if (var1 > var3) {
                  var1 = var3;
                  var3 = u_c_2[var0];
                  u_c_2[var0] = u_c_2[var2];
                  u_c_2[var2] = var3;
               }
            }
         }
      }
   }

   public static final void d(int var0, int var1) {
      if (var0 != -1) {
         a_c_15 = a_c_13[var0];
      }

      O = var1;
      switch (var1) {
         case 1:
            f_c_4 = 555;
            N = 32;
            return;
         case 2:
            f_c_4 = 32;
            N = 22;
            return;
         case 3:
            f_c_4 = 72;
            N = 40;
            return;
         case 4:
            f_c_4 = 32;
            N = 22 + b(a_c_13[g_c_2]) + 16;
            return;
         default:
            f_c_4 = 48;
            N = 22;
      }
   }

   public static final void a(int var0, boolean var1) {
      if (0 != f_c_4) {
         int var5;
         if (O == 3) {
            var5 = 32;
         } else if (O == 4) {
            var5 = -14;
         } else {
            var5 = 0;
         }

         if (f_c_4 - var5 <= 32) {
            int var2;
            if (f_c_4 - var5 >= 28) {
               var2 = (32 - f_c_4 + var5) * N / 4;
            } else if (4 < f_c_4) {
               var2 = N;
            } else {
               var2 = f_c_4 * N / 4;
            }

            int var3;
            var2 = (var3 = 208 - (var2 >> 1)) + var2;

            for (int var4 = var3; var4 < var2; var4++) {
               a_c_4.drawImage(a_c_6, var4 & 1, var4, 20);
            }

            if (4 < f_c_4 && f_c_4 - var5 < 28) {
               int var10;
               if (f_c_4 - var5 >= 24) {
                  var10 = (28 - f_c_4 + var5 << 7) / 4;
               } else if (8 < f_c_4) {
                  var10 = 128;
               } else {
                  var10 = (f_c_4 - 4 << 7) / 4;
               }

               a_c_4.setColor(ma);
               a_c_4.fillRect(352 - var10, var3 - 1, var10, 1);
               a_c_4.fillRect(352 - var10 + 2, var3 - 3, var10, 1);
               a_c_4.fillRect(0, var2, var10, 1);
               a_c_4.fillRect(0, var2 + 2, var10 - 2, 1);
               a_c_4.setColor(mb);
               a_c_4.fillRect(352 - var10 + 1, var3 - 2, var10, 1);
               a_c_4.fillRect(0, var2 + 1, var10 - 1, 1);
               if (8 < f_c_4 && f_c_4 - var5 < 24) {
                  switch (O) {
                     case 1:
                        break;
                     case 2:
                     default:
                        a(d_c_5, l_c_2);
                        a(a_c_15, 176, 208, 3);
                        a(a_c_14, c_c_10);
                        break;
                     case 3:
                        var5 = var3 + (d_c_7 | 1);
                        var2 = var2 - 1 - d_c_7;
                        a_c_4.drawImage(a_c_7[0], 15, var5, 3);
                        a_c_4.drawImage(a_c_7[1], 337, var2, 3);
                        a(h_c_3[0], 30, var5, 6);
                        a(h_c_3[2], 322, var2, 10);
                        break;
                     case 4:
                        a(d_c_5, l_c_2);
                        a(a_c_15, 176, var3 + 8, 17);
                        var5 = var3 + 16 + d_c_7;
                        a(a_c_14, c_c_10);
                        a(a_c_13[g_c_2], '|', 176, var5, 17, -1);
                  }
               }
            }
         }

         if (!var1 || !f.a_c_3) {
            if (4 == O && 9 == f_c_4 && 0 == (c_c_1[4 + i_c_3] & 4144)) {
               o_c_3 = 301;
               n_c_3 = -1;
               return;
            }

            if (4 == O && 9 == f_c_4) {
               a.a(2, false);
            }

            f_c_4--;
            if (16 == a_c_17) {
               if (0 == f_c_4) {
                  if (4 == O) {
                     if (0 == f.n_c_1 || 7 == f.n_c_1 || 11 == f.n_c_1) {
                        f.k();
                        return;
                     }
                  } else if (a_c_13[400] == a_c_15) {
                     f.o_c_1 = ++f.n_c_1;
                     f.p_c_1 = f.n_c_1;
                     if (7 < f.n_c_1) {
                        f.l();
                        return;
                     }

                     f.j();
                     return;
                  }
               } else if (24 == f_c_4 && a_c_13[400] == a_c_15) {
                  a.a(9, false);
               }
            }
         }
      }
   }

   private static final void f(int var0) {
      ag = var0;
      var0 = j_c_1[(ag << 1) + 1];

      for (int var1 = ag; var1 < t; var1++) {
         if (j_c_1[(var1 << 1) + 1] > var0) {
            ah = var1;
            return;
         }
      }

      ah = t;
   }

   private static final void g(int var0) {
      ah = var0;
      var0 = j_c_1[(ah << 1) - 1];
      int var1 = ah;

      while (var1-- > 0) {
         if (j_c_1[(var1 << 1) + 1] < var0) {
            ag = var1 + 1;
            return;
         }
      }

      ag = 0;
   }

   private static final void a(int var0, int var1, int var2, boolean var3) {
      if ((c_c_1[4] & 8200) != 0) {
         if (++R % var1 == 0) {
            R -= var1;
            return;
         }

         if (R >= var0) {
            R -= var0 % var1;
            return;
         }
      } else if ((c_c_1[4] & 2052) != 0) {
         if (R % var1 != 0) {
            R--;
            return;
         }

         if ((R += var1 - 1) >= var0) {
            R = var0 - 1;
            return;
         }
      } else if ((c_c_1[4] & 33283) != 0) {
         if ((c_c_1[4] & 513) != 0) {
            if (R >= var1) {
               if ((R -= var1) < ag) {
                  ag -= var1;
               }
            } else {
               if ((R += var1 * (var2 - 1)) >= var0) {
                  if (!var3 && var2 <= 4) {
                     R -= var1;
                  } else {
                     R = var0 - 1;
                  }
               }

               if (var2 > 4) {
                  ag = (var2 - 4) * var1;
               }
            }
         } else if ((R += var1) < var0) {
            if (R >= ah) {
               ag += var1;
            }
         } else if ((var3 || var2 > 4) && R < var2 * var1) {
            R = var0 - 1;
            if (var2 > 4) {
               ag = (var2 - 4) * var1;
            }
         } else {
            R %= var1;
            ag = 0;
         }

         ah = ag + (var1 << 2);
      }
   }

   private static final void b(int var0, int var1, int var2, boolean var3) {
      a_c_4.setColor(2236962);
      if (var3) {
         a_c_4.drawImage(h_c_1, var1, var0, 20);
         a_c_4.fillRect(var1 + 15, var0 + 2, var2, 15);
         a_c_4.drawRegion(h_c_1, 0, 0, 15, 19, 3, var1 + 15 + var2, var0, 20);
      }

      a_c_4.drawRegion(h_c_1, 0, 0, 15, 19, 2, 337 - var1, var0, 20);
      a_c_4.fillRect(337 - var1 - var2, var0 + 2, var2, 15);
      a_c_4.drawRegion(h_c_1, 0, 0, 15, 19, 1, 322 - var1 - var2, var0, 20);
   }

   private static final void h(int var0) {
      a_c_4.setColor(6710869);
      a_c_4.fillRect(0, var0, 352, 3);
      a_c_4.setColor(15658734);
      a_c_4.fillRect(0, var0 + 1, 352, 1);
   }

   public static final void d(int var0, int var1, int var2, int var3, int var4, boolean var5) {
      Image var6;
      Image var14;
      switch (var0) {
         case 1:
            if (a_c_12 == 2) {
               var14 = k0;
               l00 = l0;
            } else if (a_c_12 == 3) {
               var14 = k1;
               l00 = l1_c;
            } else if (a_c_12 == 4) {
               var14 = k2;
               l00 = l2;
            } else if (a_c_12 == 5) {
               var14 = k3;
               l00 = l3;
            } else if (a_c_12 == 11) {
               var14 = k17;
               l00 = l25;
            } else if (a_c_12 == 12) {
               var14 = k18;
               l00 = l26;
            } else if (a_c_12 == 0 && a_c_17 == 256) {
               var14 = k19;
               l00 = l27;
            } else if (a_c_12 == 6 && a_c_17 == 256) {
               var14 = k4;
               l00 = l4;
            } else if (a_c_12 == 7 && a_c_17 == 256) {
               var14 = k5;
               l00 = l5;
            } else if (a_c_12 == 8 && a_c_17 == 256) {
               var14 = k6;
               l00 = l6;
            } else if (a_c_12 == 9 && a_c_17 == 256) {
               var14 = k7;
               l00 = l7;
            } else if (a_c_12 == 10 && a_c_17 == 256) {
               var14 = k11;
               l00 = l19;
            } else if (a_c_12 == 6 && a_c_17 == 512) {
               var14 = k12;
               l00 = l20;
            } else if (a_c_12 == 7 && a_c_17 == 512) {
               var14 = k13;
               l00 = l21;
            } else if (a_c_12 == 8 && a_c_17 == 512) {
               var14 = k14;
               l00 = l22;
            } else if (a_c_12 == 9 && a_c_17 == 512) {
               var14 = k15;
               l00 = l23;
            } else if (a_c_12 == 10 && a_c_17 == 512) {
               var14 = k16;
               l00 = l24;
            } else {
               var14 = k8;
               l00 = l8;
            }

            var6 = n_c;
            int var17 = 15658734;
            int var19 = 12255317;
            int var21 = 14483558;
            int var23 = 16716168;
            int var25 = 10027076;
            break;
         case 2:
            var14 = i_c_2;
            var6 = i_c_2;
            int var16 = 1118481;
            int var18 = 4473924;
            int var20 = 5592405;
            int var22 = 6710886;
            int var24 = 3355443;
            break;
         default:
            var14 = i_c_2;
            var6 = i_c_2;
            int var7 = 2236962;
            int var8 = 11184810;
            int var9 = 13421772;
            int var10 = 15658734;
            int var11 = 7829367;
      }

      var3 += var4;
      boolean var12 = false;
      int var13 = var1;
      if (var5) {
         var13 = var1 - var3;
      }

      if (!var5) {
         a_c_4.drawImage(var14, var13, var2, 20);
         a_c_4.drawImage(var6, var13 + 555, var2, 20);
      } else {
         a_c_4.drawRegion(var14, 0, 0, 22, 22, 2, 0 - 22 - var4, var2, 20);
         a_c_4.drawRegion(var6, 0, 0, 32, 22, 2, var13 + 555, var2, 20);
      }
   }

   private static final void a(int var0, int var1, int var2, int var3, int var4) {
      if (ag > 0) {
         a_c_4.drawRegion(q_c_1, 6, 0, 6, 10, 5, var1, var2, 16 | var4);
      }

      if (ah < var0) {
         a_c_4.drawRegion(q_c_1, 6, 0, 6, 10, 7, var1, var3, 16 | var4);
      }
   }

   private static final void a(int var0, int var1, int var2, int var3) {
      byte var4 = 0;
      if (var0 == R) {
         var4 = 1;
      }

      a_c_4.setClip(var1, var3 - 3, 6, 10);
      a_c_4.drawImage(q_c_1, var1 - var4 * 6, var3 - 3, 20);
      a_c_4.setClip(0, 0, 352, 416);
      a_c_4.drawRegion(q_c_1, var4 * 6, 0, 6, 10, 2, var2, var3 - 3, 20);
   }

   private static final void j(int var0, int var1) {
      if (g_c_1 != null) {
         a_c_4.drawImage(g_c_1, 0, 0, 20);
      } else {
         int var2 = var1 >> 16 & 0xFF;
         int var3 = var1 >> 8 & 0xFF;
         var1 &= 255;
         int var4 = (var0 >> 16 & 0xFF) - var2;
         int var5 = (var0 >> 8 & 0xFF) - var3;
         int var6 = (var0 & 0xFF) - var1;

         for (int var7 = 0; var7 < 55; var7++) {
            int var8;
            int var9 = ((var8 = (var7 << 8) / 55) * var4 >> 8) + var2;
            int var10 = (var8 * var5 >> 8) + var3;
            var8 = (var8 * var6 >> 8) + var1;
            a_c_4.setColor(var9, var10, var8);
            a_c_4.fillRect(0, var7, 352, 1);
            a_c_4.fillRect(0, 415 - var7, 352, 1);
         }

         a_c_4.drawImage(gg, 0, 0, 20);
      }
   }

   private static final void k(int var0, int var1) {
      a(b_c_10, d_c_6);
      a(a_c_13[var0], 176, var1, 3);
      a(a_c_14, c_c_10);
   }

   private static final void i(int var0) {
      int var1 = Q - 19;
      if (ap != 0) {
         var1 -= ap + 8 + 2;
      } else {
         var1 -= 3;
      }

      a(b_c_10, d_c_6);
      a(a_c_13[var0], 176, var1 + 9, 3);
      a(a_c_14, c_c_10);
   }

   private static final void j(int var0) {
      a_c_1[239] = (short)(a_c_1[239] & -4 | var0);
   }

   private static final void l(int var0, int var1) {
      var0 = var0 * 3 + 2;
      a_c_1[var0] = (short)(a_c_1[var0] & -2033 | var1 << 4);
   }

   private static final void m(int var0, int var1) {
      a_c_1[var0 * 3] = (short)var1;
   }

   private static final void b(int var0, boolean var1) {
      var0 = var0 * 3 + 2;
      if (var1) {
         a_c_1[var0] = (short)(a_c_1[var0] | '耀');
      } else {
         a_c_1[var0] = (short)(a_c_1[var0] & -32769);
      }
   }

   private static final void a(int var0, byte var1, int var2) {
      if ((d_c_2 & var1) == 0) {
         l(var0, var2);
      } else {
         l(var0, 28);
      }
   }

   private static final void k(int var0) {
      if (c_c_11[0] == -1) {
         g_c_3 = true;
         P = c_c_11[1];
         short var1 = c_c_11[2];
         c_c_11 = new short[P];

         for (int var2 = 0; var2 < P; var2++) {
            c_c_11[var2] = var1;
         }
      } else {
         g_c_3 = false;
         P = c_c_11.length;
      }

      p_c_2 = new byte[P];
      R = 0;

      for (int var3 = 0; var3 < P; var3++) {
         int var5 = c_c_11[var3] * 3;
         if (R == var3) {
            if ((a_c_1[var5 + 2] & '耀') == 0) {
               if ((a_c_1[var5 + 2] & 1) != 0) {
                  p_c_2[var3] = 4;
               } else {
                  p_c_2[var3] = 20;
               }
               continue;
            }

            R++;
         }

         p_c_2[var3] = 0;
      }

      if (R < P && (a_c_1[c_c_11[R] * 3 + 2] & 3) != 1) {
         o_c_3 = 301;
      } else {
         o_c_3 = -1;
      }

      ag = 0;
      int var4;
      if (P > 12) {
         ah = ag + 12;
         var4 = 12;
      } else {
         ah = P;
         var4 = P;
      }

      if (var0 == -1) {
         Q = 416 - var4 * 22 >> 1;
      } else {
         Q = var0;
      }
   }

   private static final void A() {
      if (a_c_5) {
         d(0, 352, 54, 180, 0, true);
         a(a_c_13[140], 327, 64, 10);
      }
   }

   private static final void a(String[] var0) {
      String[] var1;
      if (var0 == null) {
         var1 = a_c_13;
      } else {
         var1 = var0;
      }

      int var2 = Q;

      for (int var3 = ag; var3 < ah; var3++) {
         int var4 = c_c_11[var3] * 3;
         int var5 = p_c_2[var3];
         int var6;
         short var7;
         if ((a_c_1[var4 + 2] & 1) != 0) {
            var6 = 4;
            var7 = 316;
         } else {
            var6 = 20;
            var7 = 285;
         }

         if ((a_c_1[var4 + 2] & '耀') != 0) {
            var6 = (byte)2;
         } else if (var3 == R) {
            if (var5 < var6) {
               var5 += (var6 - var5) * 133 >> 8;
            }

            var6 = (byte)1;
         } else {
            if (var5 > 0) {
               var5 -= 2;
            }

            var6 = (byte)0;
         }

         d(var6, 0, var2, var7, var5, false);
         var6 = 0;
         if (var0 == null) {
            var6 = a_c_1[var4];
         }

         if (g_c_3) {
            var6 += var3;
         }

         a(var1[var6], var5 + 25, var2 + 10, 6);
         if ((a_c_1[var4 + 2] & 1) != 0) {
            a(var3, 164, 321, var2 + 8);
            Object var10 = null;
            var6 = a_c_1[var4 + 2] >> 4 & 127;
            String var12;
            if (a_c_1[var4 + 1] != -1) {
               var12 = a_c_13[a_c_1[var4 + 1] + b_c_2[var6]];
            } else {
               var12 = String.valueOf(b_c_2[var6]);
            }

            a(var12, 248, var2 + 10, 3);
         }

         p_c_2[var3] = (byte)var5;
         var2 += 22;
      }

      if (P > 12) {
         a(P, 338, Q - 11, var2, 4);
      }
   }

   private static final void a(int var0, int var1, byte var2) {
      a_c_4.setColor(15658734);
      a_c_4.fillRect(0, var0 - 3, 352, 1);
      a_c_4.fillRect(0, var1 + 2, 352, 1);
      a_c_4.setColor(13421772);
      a_c_4.fillRect(0, var0 - 2, 352, 2);
      a_c_4.fillRect(0, var1, 352, 2);
      if ((var2 & 1) != 0) {
         a_c_4.drawImage(o, 0, var1 + 3, 36);
      }

      if ((var2 & 2) != 0) {
         a_c_4.drawRegion(o, 0, 0, 13, 16, 3, 339, var0 - 3, 20);
      }
   }

   private static final void b(int var0, int var1, int var2, int var3) {
      if (a_c_12 == 2 && var2 <= 31) {
         w = w_1[var2];
      } else if (a_c_12 == 0 && a_c_17 == 256 && var2 <= 40) {
         w = w_2[var2];
      } else if (a_c_12 == 3) {
         trou = false;

         for (int var66 = 0; var66 <= 19; var66++) {
            if (efe[var66] == var2) {
               w = w_3[var66];
               trou = true;
            }
         }

         if (!trou) {
            w = w_c_4[var2];
         }
      } else {
         w = w_c_4[var2];
      }

      a_c_4.drawImage(w, var0 + 1, var1 + 1, 20);
      a_c_4.setClip(0, 0, 352, 416);
   }

   private static final void a(int var0, int var1, int var2, boolean var3, boolean var4) {
      int var5;
      int var6;
      byte var7;
      int var13;
      if ((var2 != -1 || var0 != 0) && var2 != 4) {
         var13 = 302;
         var5 = 301;
         var6 = 2285055;
         var7 = 8;
      } else {
         var13 = 18;
         var5 = 50;
         var6 = 13369361;
         var7 = 4;
      }

      String var14;
      if (var3) {
         b(var13 - 1, var1 - 7, v_c_2[R * 5 + 1], 7829367);
         var14 = g_c_4[(R << 1) + 1];
         var0 = v_c_2[R * 5 + 3];
      } else {
         a_c_4.drawImage(a_c_7[var0], var13, var1 - 6, 20);
         var14 = h_c_3[(var0 << 1) + 1];
         var0 = a_c_18[var0][3];
      }

      a(var14, var5, var1 + 7, 2 | var7);
      if (var4) {
         var1 = var0;
         a_c_4.setColor(var6);
         var0 = 3 * (var0 >> 16 & 15) + 19;
         var13 = 176 + (var0 * b_c[4][1] >> 6);
         int var3i = 151 + (var0 * b_c[4][2] >> 6);

         for (int var17 = 0; var17 < 5; var17++) {
            var0 = 3 * (var1 >> (var17 << 2) & 15) + 19;
            var5 = 176 + (var0 * b_c[var17][1] >> 6);
            var0 = 151 + (var0 * b_c[var17][2] >> 6);
            a_c_4.drawLine(var13, var3i, var5, var0);
            var13 = var5;
            var3i = var0;
         }
      }
   }

   private static final void b(int var0, int var1, int var2) {
      a("-", 176, var0 + 20, 3);
      a(String.valueOf(var1), 169, var0 + 20, 10);
      a(String.valueOf(var2), 183, var0 + 20, 6);
   }

   private static final void c(int var0, int var1, int var2, int var3) {
      a_c_4.setColor(4473924);
      a_c_4.fillRect(var0, var1, var2, var3);
      a_c_4.setColor(15658734);
      a_c_4.drawRect(var0 - 2, var1 - 3, var2 + 3, var3 + 5);
      a_c_4.setColor(8952200);
      a_c_4.drawRect(var0 - 1, var1 - 2, var2 + 1, var3 + 3);
      a_c_4.fillRect(var0 - 1, var1 - 1, var2 + 1, 1);
      a_c_4.fillRect(var0 - 1, var1 + var3, var2 + 1, 1);
   }

   private static final void B() {
      a_c_4.drawImage(s_c_1, 176, 151, 3);

      for (int var0 = 0; var0 < 5; var0++) {
         a(a_c_13[b_c[var0][0]], 176 + b_c[var0][1] + b_c[var0][3], 151 + b_c[var0][2] + b_c[var0][4], 33);
      }
   }

   private static final boolean a(c var0) {
      return var0.d_c == 0 || var0.d_c >= 11 && var0.g_c == 1;
   }

   private static final void a(byte[] var0, byte[] var1, int var2, boolean var3) {
      short var4;
      short var5;
      if (var2 == 1) {
         var4 = 176;
         var5 = 126;
         a_c_4.drawImage(s_c_1, 176, 126, 3);
      } else {
         var4 = 304;
         var5 = 136;
         a_c_4.drawImage(t_c_1, 304, 136, 3);
      }

      for (int var6 = 0; var6 < 5; var6++) {
         int var7;
         if (var6 == 2 && var3) {
            var7 = 51;
         } else {
            var7 = b_c[var6][0];
         }

         a(a_c_13[var7], var4 + b_c[var6][var2] + b_c[var6][var2 + 2], var5 + b_c[var6][var2 + 1] + b_c[var6][var2 + 3], 33);
      }

      byte[] var12 = var0;
      a_c_4.setColor(14483473);

      while (true) {
         int var13 = 3 * var12[4] + 19;
         int var11 = var4 + (var13 * b_c[4][var2] >> 6);
         int var8 = var5 + (var13 * b_c[4][var2 + 1] >> 6);

         for (int var9 = 0; var9 < 5; var9++) {
            int var14;
            if (var9 == 2 && var3) {
               var14 = var12[5];
            } else {
               var14 = var12[var9];
            }

            var14 = var14 * 3 + 19;
            int var10 = var4 + (var14 * b_c[var9][var2] >> 6);
            var14 = var5 + (var14 * b_c[var9][var2 + 1] >> 6);
            a_c_4.drawLine(var11, var8, var10, var14);
            var11 = var10;
            var8 = var14;
         }

         if (var12 == var1 || var1 == null) {
            return;
         }

         var12 = var1;
         a_c_4.setColor(ai);
      }
   }

   private static final void b(int var0, int var1, int var2, int var3, boolean var4) {
      int[] var5 = d_c_9[var0];
      var0 <<= 4;
      a_c_4.drawRegion(x, 0, 0, 48, 28, 0, var1 + 1, var2, 40);
      a_c_4.drawRegion(x, 0, 0, 48, 28, 2, var1, var2, 36);
      a_c_4.drawRegion(x, 0, 0, 48, 28, 1, var1 + 1, var2, 24);
      a_c_4.drawRegion(x, 0, 0, 48, 28, 3, var1, var2, 20);
      int var6 = 0;

      for (int var7 = 0; var7 < 11; var7++) {
         int var8 = var1 - 4;
         if (var4) {
            var8 -= var5[var6++];
         } else {
            var8 += var5[var6++];
         }

         int var9 = var2 - 4 - var5[var6++];
         int var10;
         if ((p_c_3 & 4) == 0 && (var3 & 1 << var7) != 0) {
            var10 = 4;
         } else {
            var10 = c_5(var5[var6]);
         }

         var6++;
         a_c_4.setClip(var8, var9, 9, 9);
         a_c_4.drawImage(C, var8 - var10 * 9, var9, 20);
         if (a_c_19[var0 + var7].a_c_5) {
            a_c_4.setColor(0);
            a_c_4.drawLine(var8, var9, var8 + 9, var9 + 9);
         }
      }

      a_c_4.setClip(0, 0, 352, 416);
   }

   public static final void c(int var0, int var1, int var2) {
      a_c_4.drawImage(l11, var1, var2, 20);
      a_c_4.setColor(p_c_1[c_5(var0)]);
      a_c_4.fillRect(var1, var2 + 17, 39, 2);
      a(
         a_c_13[1 == var0
            ? 317
            : (2 == var0 ? 314 : (4 == var0 ? 319 : (8 == var0 ? 316 : (16 == var0 ? 320 : (32 == var0 ? 318 : (128 == var0 ? 321 : (64 == var0 ? 315 : 0)))))))],
         var1 + 19,
         var2 + 9,
         3
      );
   }

   private static final void C() {
      if ((c_c_1[4] & 513) != 0) {
         if (--R < ag) {
            if (ag > 0) {
               ag--;
               ah--;
               return;
            }

            ah = 16;
            ag = 2;
            R = ah - 1;
            return;
         }
      } else if ((c_c_1[4] & 32770) != 0) {
         if (++R >= ah) {
            if (ah < 16) {
               ag++;
               ah++;
               return;
            }

            ag = 0;
            ah = 14;
            R = 0;
            return;
         }
      } else if ((c_c_1[4] & 10252) != 0) {
         h_c_4 = !h_c_4;
      }
   }

   private static final void b(byte var0) {
      int var1 = R + Z;
      if (av != 0) {
         if ((var0 & 4) != 0) {
            b(40, 18, 42, false);
            a(String.valueOf(e_c_8) + ' ' + a_c_13[27], 315, 49, 10);
         } else {
            b(40, 18, 45, false);
            a(i_c_3, 42, 8, false, false);
         }

         a_c_4.drawImage(k10, 6, 96, 20);
         a(16, 187, 83, 366, 8);
         if ((var0 & 2) != 0 && aj != -1) {
            a(a_c_19[Z + aj].a_c_1, a_c_19[var1].a_c_1, 5, a(a_c_19[Z + aj]) || a(a_c_19[var1]));
         } else {
            a(a_c_19[var1].a_c_1, null, 5, a(a_c_19[var1]));
         }

         a_c_4.drawImage(l12, 283, 276, 20);
         a_c_4.setColor(15658734);
         a_c_4.drawRect(283, 275, 40, 87);
         int var3 = 278;
         c(a_c_19[var1].g_c, 284, 278);
         int var4 = 0;

         for (int var5 = 0; var5 < 3; var4++) {
            if (var4 >= 8) {
               var3 += 21;
               a_c_4.setColor(7829367);
               a_c_4.fillRect(284, var3, 0, 0);
               var5++;
            } else {
               int var6;
               if ((var6 = a_c_19[var1].a_c_2 & 1 << var4) != 0) {
                  var3 += 21;
                  c(var6, 284, var3);
                  var5++;
               }
            }
         }
      }

      byte var2;
      byte var22;
      byte var23;
      if ((var0 & 4) != 0) {
         var2 = 7;
         var22 = 47;
         var23 = 50;
      } else {
         var2 = 24;
         var22 = 64;
         var23 = 67;
      }

      int var24 = 97;

      for (int var25 = ag; var25 < ah; var25++) {
         int var7 = Z + var25;
         if (av != 0) {
            int var8 = 7829367;
            if ((var25 & 1) != 0) {
               var8 = 4473924;
            }

            Image var20;
            if (R != var25) {
               if ((var0 & 2) != 0 && aj == var25) {
                  var20 = l10;
               } else if ((var25 & 1) != 0) {
                  if (var25 < 11) {
                     var20 = l9;
                  } else {
                     var20 = l9;
                  }
               } else if (var25 < 11) {
                  var20 = l9;
               } else {
                  var20 = l9;
               }
            } else {
               var20 = l00;
               if ((var0 & 2) != 0) {
                  c var10 = a_c_19[var1].a_c_3;
                  if (a_c_19[var1].a_c_3 != null) {
                     a_c_4.setColor(15658734);
                     a_c_4.drawRect(105, 60, 142, 21);
                     Image var21;
                     if (R < 11) {
                        var21 = l13;
                     } else {
                        var21 = l13;
                     }

                     a_c_4.drawImage(var21, 106, 61, 20);
                     c(var10.g_c, 106, 62);
                     a(var10.a_c_4, 196, 71, 3);
                  }
               }
            }

            a_c_4.setColor(var8);
            if ((var0 & 4) != 0) {
               a_c_4.fillRect(176, var24, 19, 19);
               byte var28 = 0;
               var8 = 6;

               while (var8-- > 0) {
                  var28 += a_c_19[var7].a_c_1[var8];
               }

               a(String.valueOf((int)var28), 184, var24 + 9, 3);
            } else {
               a_c_4.fillRect(7, var24, 0, 0);
               a_c_4.setClip(9, var24 + 3, 12, 12);
               a_c_4.drawImage(u_c_1, 9 - a_c_19[var7].d_c_4 * 12, var24 + 3, 20);
               a_c_4.setClip(0, 0, 352, 416);
            }

            if (h_c_4) {
               a_c_4.drawImage(l11, var2, var24, 20);
               a_c_4.setColor(12303291);
               a_c_4.fillRect(var2, var24 + 6, 39, 7);
               a_c_4.drawRegion(a2, 0, 0, 39 * a_c_19[var7].F >> 16, 7, 0, var2, var24 + 6, 20);
               a_c_4.setColor(15658734);
               a_c_4.drawRect(var2, var24 + 6, 39, 7);
            } else if (var25 < 11) {
               c(d_c_9[i_c_3][var25 * 3 + 2], var2, var24);
            } else {
               c(a_c_19[var7].g_c, var2, var24);
            }

            a_c_4.drawImage(var20, var22, var24, 20);
            a(a_c_19[var7].a_c_4, var23, var24 + 9, 6);
         }

         if ((var0 & 1) != 0) {
            byte var27 = a_c_19[var7].c_c_1;
            byte var9;
            if (a_c_19[var7].c_c_1 == 0) {
               var9 = 0;
            } else if ((var27 & 16) != 0) {
               var9 = 2;
            } else if ((var27 & 4) != 0) {
               var9 = 3;
            } else if ((var27 & 3) == 0) {
               var9 = 4;
            } else if ((var27 & 8) != 0) {
               var9 = 21;
            } else if ((var27 & 3) == 3) {
               var9 = 29;
            } else {
               var9 = 5;
            }

            if ((var9 & 6) != 0 && ((var9 & 1) == 0 || (p_c_3 & 6) != 0)) {
               if ((var9 & 2) != 0) {
                  a_c_4.setColor(16711680);
               } else {
                  a_c_4.setColor(16768256);
               }

               a_c_4.fillRect(184, var24 + (19 - d_c_7 >> 1), 6, d_c_7);
               a_c_4.setColor(0);
               a_c_4.drawRect(184, var24 + (19 - d_c_7 >> 1), 5, d_c_7 - 1);
            }

            if ((var9 & 16) != 0 && ((var9 & 8) == 0 || (p_c_3 & 6) != 0)) {
               a_c_4.setColor(16768256);
               a_c_4.fillRect(182, var24 + (19 - d_c_7 >> 1) + 2, 6, d_c_7);
               a_c_4.setColor(0);
               a_c_4.drawRect(182, var24 + (19 - d_c_7 >> 1) + 2, 5, d_c_7 - 1);
            }
         }

         var24 += 19;
      }
   }

   private static final void D() {
      b(50, 18, 45, true);
      a(0, 52, -1, false, false);
      a(1, 52, -1, false, false);
      a("-", 176, 60, 3);
      a(b_c_10, d_c_6);
      a(String.valueOf(f.c_c[0]), 166, 60, 10);
      a(String.valueOf(f.c_c[1]), 186, 60, 6);
      a(a_c_14, c_c_10);
   }

   private static final void a(String var0, int var1) {
      a_c_4.drawRegion(kbg, 0, 0, 352, ap, 0, 0, var1, 20);
      a(var1, var1 + ap, (byte)0);
      a(var0, '|', 176, var1 + (ap >> 1), 3, -1);
   }

   private static final int a(int var0, int var1, int var2, String var3, String var4, int var5, int var6) {
      a_c_4.setColor(var5);
      a_c_4.fillRect(0, var0, 180, 40);
      a_c_4.setColor(var6);
      a_c_4.fillRect(180, var0, 172, 40);
      a(var1 + " .", 19, var0 + 11, 10);
      b(24, var0 + 4, var2, 0);
      a(var3, 60, var0 + 20, 6);
      a(var4, 266, var0 + 20, 3);
      var0 += 40;
      a_c_4.setColor(2236962);
      a_c_4.fillRect(0, var0++, 352, 1);
      return var0;
   }

   private static final void E() {
      if (f.c_c_3 > 3) {
         d(0, 352, 70, 150, 0, true);
         int var0 = f.c_c[2] & 0xFF;
         int var1 = f.c_c[3] & 0xFF;
         if (f.c_c_3 == 5) {
            var0 += f.c_c[4];
            var1 += f.c_c[5];
         }

         String var2 = String.valueOf(var0);
         String var3 = String.valueOf(var1);
         a("-", 253, 80, 3);
         a(var2, 248, 80, 10);
         a(var3, 258, 80, 6);
         a("( ", 248 - a_2(var2), 80, 10);
         a(" ) " + a_c_13[311], 258 + a_2(var3), 80, 6);
      }
   }

   private static final void F() {
      a(l.a(125, 48, false));
      int var0 = 22;

      do {
         f.b_c_6[--var0].a(var0);
      } while (0 != var0);

      b();
   }

   private static final void G() {
      a_c_4.drawImage(e_c_1[37], 0, 0, 20);
      if (++an < 75) {
         int var55 = y_(38, 2);
         a_c_4.drawImage(e_c_1[var55], 0, 0, 20);
      } else {
         if (an == 76) {
            a_c_4.setColor(65676);
            a_c_4.fillRect(0, 0, 352, 416);
            ye();
            h_();
            i_();
            a(l.a(55, 48, false));
            a(d_c_6, 5290, 58);
            d var10000 = b_c_10 = new d(1, f.a(5348, 232), null);
            Image var2 = f.a_2(5580, 1317);
            var10000.a_c_4[0] = var2;
            var10000 = b_c_10;
            byte[] var56 = f.a(6897, 220);
            var10000.a_c_2[0] = var56;
            b_c_10.a_1(0);
            a(l_c_2, 7117, 45);
            var10000 = d_c_5 = new d(1, f.a(7162, 180), null);
            var2 = f.a_2(7342, 1500);
            var10000.a_c_4[0] = var2;
            var10000 = d_c_5;
            byte[] var58 = f.a(8842, 180);
            var10000.a_c_2[0] = var58;
            d_c_5.a_1(0);
            a.a_1();
            f_c_1 = a_2(150959, 305797);
            b();
            al = 18 + (b_c_10.b(0, 0) >> 1);
            am = 11 + (b_c_10.b(0, 0) >> 1);
            a(l.a(113, 48, false));
            p = a_2(0, 1132);
            D = a_2(2344, 5692);
            D_ = a_2(8036, 2126);
            f.d_c_6 = a_2(10162, 1157);
            b();
            a(l.a(114, 48, true));
            k0 = a_2(1, 708);
            k1 = a_2(709, 676);
            k2 = a_2(1385, 726);
            k3 = a_2(2111, 673);
            k4 = a_2(2784, 630);
            k5 = a_2(3414, 752);
            k6 = a_2(4166, 596);
            k7 = a_2(4762, 577);
            k8 = a_2(5339, 682);
            k11 = a_2(6021, 721);
            k12 = a_2(6742, 781);
            k13 = a_2(7523, 707);
            k14 = a_2(8230, 647);
            k15 = a_2(8877, 716);
            k16 = a_2(9593, 629);
            k17 = a_2(10222, 590);
            k18 = a_2(10812, 821);
            k19 = a_2(11633, 446);
            h_c_1 = a_2(13258, 133);
            i_c_2 = a_2(13391, 110);
            n_c = a_2(13501, 110);
            kbg = a_2(13611, 3456);
            b();
            a(l.a(115, 48, true));
            l11 = a_2(9669, 98);
            l15 = a_2(10467, 243);
            l17 = a_2(10816, 802);
            l18 = a_2(11618, 298);
            b();
            g_c_6 = new Image[18];
            a(l.a(111, 48, false));
            g_c_6[0] = a_2(1, 134826);
            g_c_6[1] = a_2(134827, 282390);
            g_c_6[2] = a_2(417217, 139666);
            g_c_6[3] = a_2(556883, 248759);
            g_c_6[4] = a_2(805642, 172857);
            g_c_6[5] = a_2(978499, 221829);
            g_c_6[6] = a_2(1200328, 139097);
            g_c_6[7] = a_2(1339425, 172569);
            g_c_6[8] = a_2(1511994, 189667);
            g_c_6[9] = a_2(1701661, 68641);
            g_c_6[10] = a_2(1770302, 194076);
            g_c_6[11] = a_2(1964378, 193350);
            g_c_6[12] = a_2(2157728, 95005);
            g_c_6[13] = a_2(2252733, 130976);
            g_c_6[14] = a_2(2383709, 45610);
            g_c_6[15] = a_2(2429319, 178753);
            g_c_6[16] = a_2(2608072, 227391);
            g_c_6[17] = a_2(2835463, 98608);
            b();
            i_c_6 = new Image[35];
            a(l.a(112, 48, false));
            i_c_6[0] = a_2(1, 5692);
            i_c_6[1] = a_2(5693, 183);
            i_c_6[2] = a_2(5876, 2888);
            i_c_6[3] = a_2(8764, 151);
            i_c_6[4] = a_2(8915, 3672);
            i_c_6[5] = a_2(12587, 182);
            i_c_6[6] = a_2(12769, 5816);
            i_c_6[7] = a_2(18585, 188);
            i_c_6[8] = a_2(18773, 5057);
            i_c_6[9] = a_2(23830, 184);
            i_c_6[10] = a_2(24014, 4402);
            i_c_6[11] = a_2(28416, 186);
            i_c_6[12] = a_2(28602, 187);
            i_c_6[13] = a_2(28789, 5554);
            i_c_6[14] = a_2(34343, 190);
            i_c_6[15] = a_2(34533, 5038);
            i_c_6[16] = a_2(39571, 196);
            i_c_6[17] = a_2(39767, 4986);
            i_c_6[18] = a_2(44753, 195);
            i_c_6[19] = a_2(44948, 4795);
            i_c_6[20] = a_2(49743, 228);
            i_c_6[21] = a_2(49971, 5477);
            i_c_6[22] = a_2(55448, 187);
            i_c_6[23] = a_2(55635, 5556);
            i_c_6[24] = a_2(61191, 194);
            i_c_6[25] = a_2(61385, 5244);
            i_c_6[26] = a_2(66629, 186);
            i_c_6[27] = a_2(66815, 5378);
            i_c_6[28] = a_2(72193, 187);
            i_c_6[29] = a_2(72380, 5250);
            i_c_6[30] = a_2(77630, 187);
            i_c_6[31] = a_2(77817, 5594);
            i_c_6[32] = a_2(83411, 629);
            i_c_6[33] = a_2(84040, 5734);
            i_c_6[34] = a_2(89774, 181);
            b();
            Feno1 = new Image[18];
            a(l.a(116, 48, true));
            Feno1[0] = a_2(1, 674);
            Feno1[1] = a_2(675, 691);
            Feno1[2] = a_2(1366, 607);
            Feno1[3] = a_2(1973, 551);
            Feno1[4] = a_2(2524, 640);
            Feno1[5] = a_2(3164, 612);
            Feno1[6] = a_2(3776, 511);
            Feno1[7] = a_2(4287, 470);
            Feno1[8] = a_2(4757, 718);
            Feno1[9] = a_2(5475, 721);
            Feno1[10] = a_2(6196, 756);
            Feno1[11] = a_2(6952, 736);
            Feno1[12] = a_2(7688, 654);
            Feno1[13] = a_2(8342, 745);
            Feno1[14] = a_2(9087, 686);
            Feno1[15] = a_2(9773, 686);
            Feno1[16] = a_2(10459, 761);
            Feno1[17] = a_2(11220, 554);
            b();
            Feno = new Image[148];
            a(l.a(62, 48, false));
            Feno[0] = a_2(1, 1301);
            Feno[1] = a_2(1302, 135);
            Feno[2] = a_2(1437, 19370);
            Feno[3] = a_2(20807, 83);
            Feno[4] = a_2(20890, 134);
            Feno[5] = a_2(21024, 259);
            Feno[6] = a_2(21283, 1847);
            Feno[7] = a_2(23130, 165);
            Feno[8] = a_2(23295, 2637);
            Feno[9] = a_2(25932, 133);
            Feno[10] = a_2(26065, 14151);
            Feno[11] = a_2(40216, 80);
            Feno[12] = a_2(40296, 163);
            Feno[13] = a_2(40459, 4334);
            Feno[14] = a_2(44793, 2066);
            Feno[15] = a_2(46859, 264);
            b();
            a(l.a(63, 48, false));
            Feno[16] = a_2(1, 1519);
            Feno[17] = a_2(1520, 137);
            Feno[18] = a_2(1657, 8810);
            Feno[19] = a_2(10467, 83);
            Feno[20] = a_2(10550, 167);
            Feno[21] = a_2(10717, 1881);
            Feno[22] = a_2(12598, 4003);
            Feno[23] = a_2(16601, 304);
            Feno[24] = a_2(16905, 2501);
            Feno[25] = a_2(19406, 136);
            Feno[26] = a_2(19542, 11480);
            Feno[27] = a_2(31022, 81);
            Feno[28] = a_2(31103, 167);
            Feno[29] = a_2(31270, 3210);
            Feno[30] = a_2(34480, 2296);
            Feno[31] = a_2(36776, 255);
            b();
            a(l.a(64, 48, false));
            Feno[32] = a_2(1, 1288);
            Feno[33] = a_2(1289, 137);
            Feno[34] = a_2(1426, 6359);
            Feno[35] = a_2(7785, 83);
            Feno[36] = a_2(7868, 169);
            Feno[37] = a_2(8037, 6851);
            Feno[38] = a_2(14888, 2101);
            Feno[39] = a_2(16989, 285);
            Feno[40] = a_2(17274, 1334);
            Feno[41] = a_2(18608, 138);
            Feno[42] = a_2(18746, 8420);
            Feno[43] = a_2(27166, 83);
            Feno[44] = a_2(27249, 166);
            Feno[45] = a_2(27415, 2403);
            Feno[46] = a_2(29818, 3602);
            Feno[47] = a_2(33420, 285);
            b();
            a(l.a(56, 48, true));
            Feno[48] = a_2(1, 1230);
            Feno[49] = a_2(1231, 158);
            Feno[50] = a_2(1389, 2107);
            Feno[51] = a_2(3496, 137);
            Feno[52] = a_2(3633, 18907);
            Feno[53] = a_2(22540, 83);
            Feno[54] = a_2(22623, 169);
            Feno[55] = a_2(22792, 1248);
            Feno[56] = a_2(24040, 521);
            Feno[57] = a_2(24561, 2107);
            Feno[58] = a_2(26668, 3045);
            Feno[59] = a_2(29713, 301);
            Feno[60] = a_2(30014, 1322);
            Feno[61] = a_2(31336, 137);
            Feno[62] = a_2(31473, 14514);
            Feno[63] = a_2(45987, 83);
            Feno[64] = a_2(46070, 178);
            Feno[65] = a_2(46248, 2532);
            Feno[66] = a_2(48780, 2645);
            Feno[67] = a_2(51425, 321);
            b();
            a(l.a(56, 49, true));
            Feno[68] = a_2(1, 1662);
            Feno[69] = a_2(1663, 135);
            Feno[70] = a_2(1798, 16364);
            Feno[71] = a_2(18162, 81);
            Feno[72] = a_2(18243, 177);
            Feno[73] = a_2(18420, 5370);
            Feno[74] = a_2(23790, 1512);
            Feno[75] = a_2(25302, 317);
            Feno[76] = a_2(25619, 1496);
            Feno[77] = a_2(27115, 136);
            Feno[78] = a_2(27251, 7138);
            Feno[79] = a_2(34389, 83);
            Feno[80] = a_2(34472, 207);
            Feno[81] = a_2(34679, 1234);
            Feno[82] = a_2(35913, 1668);
            Feno[83] = a_2(37581, 331);
            b();
            a(l.a(56, 50, true));
            Feno[84] = a_2(1, 1284);
            Feno[85] = a_2(1285, 137);
            Feno[86] = a_2(1422, 13277);
            Feno[87] = a_2(14699, 81);
            Feno[88] = a_2(14780, 167);
            Feno[89] = a_2(14947, 1378);
            Feno[90] = a_2(16325, 1813);
            Feno[91] = a_2(18138, 299);
            Feno[92] = a_2(18437, 1876);
            Feno[93] = a_2(20313, 137);
            Feno[94] = a_2(20450, 11389);
            Feno[95] = a_2(31839, 83);
            Feno[96] = a_2(31922, 174);
            Feno[97] = a_2(32096, 1180);
            Feno[98] = a_2(33276, 2429);
            Feno[99] = a_2(35705, 299);
            b();
            a(l.a(56, 51, true));
            Feno[100] = a_2(1, 2009);
            Feno[101] = a_2(2010, 138);
            Feno[102] = a_2(2148, 10872);
            Feno[103] = a_2(13020, 83);
            Feno[104] = a_2(13103, 166);
            Feno[105] = a_2(13269, 2051);
            Feno[106] = a_2(15320, 3562);
            Feno[107] = a_2(18882, 290);
            Feno[108] = a_2(19172, 1687);
            Feno[109] = a_2(20859, 138);
            Feno[110] = a_2(20997, 24160);
            Feno[111] = a_2(45157, 83);
            Feno[112] = a_2(45240, 169);
            Feno[113] = a_2(45409, 5288);
            Feno[114] = a_2(50697, 2122);
            Feno[115] = a_2(52819, 296);
            b();
            a(l.a(56, 52, true));
            Feno[116] = a_2(1, 2037);
            Feno[117] = a_2(2038, 139);
            Feno[118] = a_2(2177, 21981);
            Feno[119] = a_2(24158, 80);
            Feno[120] = a_2(24238, 170);
            Feno[121] = a_2(24408, 1303);
            Feno[122] = a_2(25711, 1971);
            Feno[123] = a_2(27682, 292);
            Feno[124] = a_2(27974, 1218);
            Feno[125] = a_2(29192, 135);
            Feno[126] = a_2(29327, 5294);
            Feno[127] = a_2(34621, 83);
            Feno[128] = a_2(34704, 163);
            Feno[129] = a_2(34867, 1254);
            Feno[130] = a_2(36121, 1759);
            Feno[131] = a_2(37880, 278);
            b();
            a(l.a(56, 53, true));
            Feno[132] = a_2(1, 1851);
            Feno[133] = a_2(1852, 138);
            Feno[134] = a_2(1990, 17512);
            Feno[135] = a_2(19502, 83);
            Feno[136] = a_2(19585, 294);
            Feno[137] = a_2(19879, 5348);
            Feno[138] = a_2(25227, 1366);
            Feno[139] = a_2(26593, 655);
            Feno[140] = a_2(27248, 1318);
            Feno[141] = a_2(28566, 137);
            Feno[142] = a_2(28703, 15536);
            Feno[143] = a_2(44239, 83);
            Feno[144] = a_2(44322, 159);
            Feno[145] = a_2(44481, 4419);
            Feno[146] = a_2(48900, 2061);
            Feno[147] = a_2(50961, 266);
            b();
         }

         if (c_c_12 >= b_c_13 && an >= 76) {
            if (c_c_4 == 1) {
               a_c_13 = a((char)(49 + b_c_2[4]), 542); ayEnsureLabels();
               a_6(1);
            } else {
               a_6(0);
            }
         }
      }
   }

   private static final void H() {
      o_c_3 = 38 + R;
      p();
      d(false);
      if ((av & -2) != 0) {
         j(16777215, 12303291);
      }

      i(32 + R);
      a((String[]) null);
      d();
   }

   private static final void I() {
      p();
      d(true);
      if ((av & -2) != 0) {
         j(16777215, 12303291);
         i(83);
         a(a_c_13[82], '|', 176, 260, 17, -1);
      }

      a((String[]) null);
      d();
   }

   private static final void J() {
      p();
      d(true);
      if ((av & -2) != 0) {
         j(16777215, 12303291);
         i(349);
      }

      a((String[]) null);
      d();
   }

   private static final void K() {
      j(0, 6715272);
      a_c_4.drawImage(f_c_1, 0, 0, 20);
      if (a_c_5) {
         a(a_c_13[140], 10, 10, 20);
      }

      if (p_c_3 % 16 < 8) {
         a(a_c_13[328], 176, 318, 3);
      }

      if (c_c_1[4] != 0) {
         a_6(5);
      }
   }

   private static final void L() {
      p();
      if (b_c_3 != null && ak == 0 && c_c_11[R] == 0) {
         try {
            a.c();
            a_c_3.platformRequest(b_c_3);
         } catch (Throwable var1) {
         }

         a_6(65);
      } else if (b_c_5 && c_c_2 != null && ak == 0 && c_c_11[R] == 8) {
         try {
            a.c();
            a_c_3.platformRequest(c_c_2);
         } catch (Throwable var0) {
         }

         a_6(65);
      } else {
         d(true);
      }

      if ((av & -2) != 0) {
         j(0, 6715272);
         k(270, al);
         A();
      }

      a((String[]) null);
      d();
   }

   private static final void M() {
      p();
      d(true);
      if ((c_c_1[4] & 33283) != 0 && R < P) {
         if (c_c_11[R] == 92) {
            ap = b(f_c_6 = a_c_13[i_c_1[22]]) + 10;
         } else if (c_c_11[R] == 110) {
            ap = b(f_c_6 = a_c_13[i_c_1[24]]) + 10;
         } else {
            f_c_6 = null;
         }
      }

      j(0, 6715272);
      k(346, al);
      A();
      a((String[]) null);
      if (f_c_6 != null) {
         a_c_4.drawRegion(kbg, 0, 0, 352, ap, 0, 0, 226, 20);
         a(226, 226 + ap, (byte)0);
         a(f_c_6, '|', 176, 226 + (ap >> 1), 3, -1);
      }

      d();
   }

   private static final void N() {
      if (ak == 0 && a_c_17 == 4096) {
         i_c_3 = 0;
         w_c_2[i_c_3] = 2;
         a(l.a(116, 48, false));
         a_1(1511, 1731);
         c();
         int var0 = n_c_1[7] + 1 + 2;
         int var1 = (a_c_9[var0] & 255) << 8 | a_c_9[var0 + 1] & 255;
         var0 = n_c_1[6] + 1 + ((a_c_9[n_c_1[6]] & 255) << 1);
         s_c_2 = new int[32];
         int var2 = 32;

         while (var2-- > 0) {
            s_c_2[var2] = (a_c_9[var0++] & 255) << 8 | a_c_9[var0++] & 255;
         }

         b();
         a(l.a(118, 48, false));
         a_1(0, 42725);
         c();
         e(i_c_3, var1);
         c_6(i_c_3);
         b();
      }
   }

   private static final void O() {
      new StringBuffer().append("sGameStateDisplayMenuLoadingExecute, step: ").append(W).toString();
      if (W == 0) {
         j(0, 6715272);
      }
      switch (W) {
         case 0:
            j();
            break;
         case 1:
            o = null;
            s_c_1 = null;
            w = null;
            c_c_3 = null;
            y = null;
            z = null;
            v = null;
            k9 = null;
            le = null;
            le1 = null;
            le2 = null;
            A = null;
            b_c_6 = null;
            c_c_11 = null;
            v_c_2 = null;
            g_c_4 = null;
            d_c_4 = null;
            e_c_4 = null;
            l();
            break;
         case 2:
            f.t();
            break;
         case 3:
            f.p();
            break;
         case 4:
            g.w = h.c(0, 6);
            g.z = h.c(0, 4);
            f.a(false);
            f.w();
            f.d1 = 1;
            break;
         case 5:
            f.r();
            break;
         case 6:
            f.x();
            break;
         case 7:
            f.s();
            break;
         case 8:
            f.y();
            break;
         case 9:
            f.z();
            break;
         case 10:
            e.a();
            break;
         case 11:
            a(l.a(125, 48, false));
            f.d();
            b();
            break;
         case 12:
            a(l.a(125, 48, false));
            (f.a_c_10 = new Image[3])[2] = f.a_2(1622, 5610);
            b(7232, 12);
            f.a_c_10[1] = f.a(44, 0, 6);
            f.a_c_10[0] = f.a(44, 6, 6);
            f.c_c_6 = f.a(7244, 2940);
            (f.b_c_9 = new Image[3])[2] = f.a_2(10184, 123);
            b(10307, 6);
            f.b_c_9[1] = f.a(44, 0, 3);
            f.b_c_9[0] = f.a(44, 3, 3);
            f.d_c_5 = f.a(10313, 48);
            f.c_c_7 = new Image[3];
            f.a_c_11 = new byte[3][];
            f.c_c_7[2] = f.a_2(10361, 10812);
            f.a_c_11[2] = f.a(21173, 1124);
            b();
            break;
         case 13:
            a(l.a(125, 48, false));
            int var4 = (a_c_18[0][4] >> (y_c_2[0] << 2) & 7) * 6;
            if ((a_c_18[1][4] >> (y_c_2[1] << 2) & 7) * 6 == var4) {
               int var7 = (a_c_18[1][4] >> (1 - y_c_2[1] << 2) & 7) * 6;
            }

            b();
            break;
         case 14:
            f.q();
            a(l.a(118, 48, false));
            byte[] var0 = new byte[66];
            int var1 = a_c_18[0][0] + 1 + y_c_2[0] * 33;
            int var2 = a_c_18[1][0] + 1 + y_c_2[1] * 33;
            if (a_c_18[0][0] == a_c_18[1][0]) {
               if (var1 >= var2) {
                  System.arraycopy(a(var2, 33), 0, var0, 33, 33);
                  if (var1 == var2) {
                     System.arraycopy(var0, 33, var0, 0, 33);
                  } else {
                     System.arraycopy(a(var1, 33), 0, var0, 0, 33);
                  }
               } else {
                  System.arraycopy(a(var1, 33), 0, var0, 0, 33);
                  System.arraycopy(a(var2, 33), 0, var0, 33, 33);
               }

               b(a_c_18[0][0] + 67, 45);
            } else if (a_c_18[0][0] > a_c_18[1][0]) {
               System.arraycopy(a(var2, 33), 0, var0, 33, 33);
               System.arraycopy(a(var1, 33), 0, var0, 0, 33);
               b(a_c_18[0][0] + 67, 45);
            } else {
               System.arraycopy(a(var1, 33), 0, var0, 0, 33);
               b(a_c_18[0][0] + 67, 45);
               System.arraycopy(a(var2, 33), 0, var0, 33, 33);
            }

            c();
            a(l.a(120, 48, false));
            System.arraycopy(var0, 0, g.a_c, 0, 9);
            System.arraycopy(var0, 33, g.a_c, 9, 9);
            System.arraycopy(var0, 0, f.a_x, 0, 33);
            System.arraycopy(var0, 33, f.a_y, 0, 33);
            var1 = a_c_18[0][3] >> 20 & 3;
            a_1(f.b_c_2[var1][0], f.b_c_2[var1][1]);
            System.arraycopy(b_c_8, 0, a_c_9, 44, 45);
            f.e_c_5 = a(89);
            b_c_8 = var0;
            a_1(4525, 12038);
            f.c_c_7[0] = f.a(47, 0, 33);
            f.c_c_7[1] = f.a(47, 33, 33);
            f.a_c_11[0] = f.a(16563, 1464);
            f.a_c_11[1] = f.a_c_11[0];
            b();
            f.d_c[0] = (f.a_x[18] & 255) << 16 | (f.a_x[19] & 255) << 8 | f.a_x[20] & 255;
            f.d_c[1] = (f.a_x[3] & 255) << 16 | (f.a_x[4] & 255) << 8 | f.a_x[5] & 255;
            f.d_c[2] = (f.a_y[18] & 255) << 16 | (f.a_y[19] & 255) << 8 | f.a_y[20] & 255;
            f.d_c[3] = (f.a_y[3] & 255) << 16 | (f.a_y[4] & 255) << 8 | f.a_y[5] & 255;
            break;
         case 15:
            F();
            break;
         case 16:
            new g();
            break;
         case 17:
            f.e();
            break;
         case 18:
            f.a();
            break;
         case 19:
            f.b();
            break;
         case 20:
            f.c();
            break;
         case 21:
            f.a(0);
            break;
         case 22:
            f.u();
            break;
         case 23:
            f.f();
            break;
         case 24:
            a_6(-1);
      }

      W++;
      a(a_c_13[268], 176, 376, 33);
      a(a_c_13[524], 176, 150, 33);
      a(a_c_13[525], 176, 170, 33);
      a(a_c_13[526], 176, 190, 33);
      int var5 = 391;
      int var8 = W * 13;

      for (int var9 = 0; var9 < 1; var9++) {
         a_c_4.setColor(a_c[var9]);
         a_c_4.fillRect(10, var5++, var8, 4);
      }

      if (null != f_c_6) {
         a(f_c_6, '|', 176, s, 17, -1);
      }

      try {
         Thread.sleep(200L);
      } catch (Exception var3) {
      }
   }

   private static final void P() {
      p();
      if (ak == 0) {
         if ((a_c_17 & 12032) != 0) {
            a_6(29);
         } else {
            a_6(41);
         }
      } else {
         d(false);
      }

      if ((av & -2) != 0) {
         j(0, 6715272);
         k(158, al);
         A();
         a_c_4.drawImage(k9, 10, 70, 20);
         if (c_c_11[R] == 18) {
            a_c_4.setClip(78, 230, 200, 150);
            a_c_4.drawImage(r_c_1[b_c_2[16]], 78, 230, 20);
            a_c_4.setClip(0, 0, 352, 416);
         }
      }

      a((String[]) null);
      d();
   }

   private static final void Q() {
      p();
      d(true);
      if ((av & -2) != 0) {
         j(0, 6715272);
         k(57, al);
         A();
      }

      a((String[]) null);
      d();
   }

   private static final void R() {
      c_c_11 = a_c_2[32];
      if (a_c_17 == 32) {
         ao = 16;
         m(28, 40);
         l(28, 41);
         l(29, 7);
         byte[] var0;
         ar = (var0 = a_1("fkcp"))[0] & 255;
         as = var0[1] & 255;
         at = ((var0[2] & 255) << 8) + (var0[3] & 255);
         f_c_6 = a_c_13[14]
            + ' '
            + (ar + 1)
            + " - "
            + a_c_13[35]
            + ' '
            + as
            + '|'
            + a_c_13[31]
            + ' '
            + at
            + " - "
            + a_c_13[18]
            + ' '
            + a_c_13[19 + (var0[8] & 255)];
      } else if (a_c_17 == 4096) {
         ao = 155;
         m(28, 298);
         l(28, 78);
         l(29, 78);
         f_c_6 = null;
      } else {
         v();
         q();
         a_c_12 = -1;
         byte[] var3;
         if (a_c_17 == 512) {
            var3 = a_1("cup");
         } else if (a_c_17 == 256) {
            var3 = a_1("lg");
         } else if (a_c_17 == 1024) {
            var3 = a_1("sc");
         } else if (a_c_17 == 8192) {
            var3 = a_1("cnbl");
         } else {
            var3 = a_1("uefa");
         }

         byte var1 = (byte)((var3[0] & 240) >> 4);
         int var2 = var3[0] & 15;
         F = var3[1] & 255;
         f_c_2 = var3[2];
         String var4 = a_c_13[99] + ' ' + (F + 1);
         switch (var1) {
            case 0:
            default:
               if (a_c_17 == 256) {
                  f_c_6 = a_c_13[257] + " - " + var4;
               } else {
                  f_c_6 = a_c_13[361] + " - " + var4;
               }
               break;
            case 1:
               if (a_c_17 == 256) {
                  f_c_6 = a_c_13[55] + " - " + var4;
               } else {
                  f_c_6 = a_c_13[359] + " - " + var4;
               }
               break;
            case 2:
               f_c_6 = a_c_13[95] + '|' + a(16 >> F - 3 + 1, 3, var4);
               break;
            case 3:
               f_c_6 = a_c_13[94] + '|' + a(8 >> F - 3 + 1, 3, var4);
               break;
            case 4:
               f_c_6 = a_c_13[429] + '|' + a(16 >> F - 6 + 1, 6, var4);
               break;
            case 5:
               f_c_6 = a_c_13[430] + '|' + a(32 >> F - 6 + 1, 6, var4);
               break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
               if (a_c_17 == 512) {
                  f_c_6 = a_c_13[530 + (var1 - 6)] + '|' + a(16 >> F + 1, 0, var4);
               } else {
                  f_c_6 = a_c_13[55] + " - " + var4;
               }
               break;
            case 11:
               f_c_6 = a_c_13[538] + '|' + a(16 >> F - 6 + 1, 6, var4);
               break;
            case 12:
               f_c_6 = a_c_13[539] + '|' + a(32 >> F - 6 + 1, 6, var4);
         }

         f_c_6 = f_c_6 + '|' + a_c_13[104] + ' ' + a_c_13[var2 + 501];
         if ((a_c_17 & 12032) != 0) {
            p_();
         }

         if ((a_c_17 & 10752) != 0) {
            if (a_c_17 == 512) {
               m(28, 297);
            } else {
               m(28, 300);
            }

            if ((f_c_2 & 1) != 0) {
               l(29, 38);
            } else if ((f_c_2 & 16) != 0) {
               l(29, 31);
            } else {
               l(29, 36);
            }
         } else if (a_c_17 == 1024 && F == 15) {
            m(28, 299);
            l(29, 55);
         } else {
            m(28, 299);
            l(29, 37);
         }

         l(28, 27);
         a_c_18[0] = null;
         a_c_18[1] = null;
      }

      k(90);
      R = 1;
      o_c_3 = 301;
      n_c_3 = 3;
   }

   private static final void S() {
      p();
      d(true);
      if ((av & -2) != 0) {
         j(0, 6715272);
         k(ao, al);
      }

      if (av != 0) {
         String var0;
         if (c_c_11[R] == 29) {
            var0 = f_c_6;
         } else if (a_c_17 == 32) {
            var0 = a_c_13[37];
         } else {
            var0 = a_c_13[296];
         }

         if (var0 != null) {
            ap = b(var0) + 10;
            a_c_4.drawRegion(kbg, 0, 0, 352, ap, 0, 0, 170, 20);
            a(var0, '|', 176, 175, 17, -1);
            h(167);
            h(170 + ap);
         }
      }

      a((String[]) null);
      d();
   }

   private static final void T() {
      f_c_6 = null;
      if (ak == 0) {
         if (a_c_17 == 32) {
            if (c_c_11[R] != 28) {
               byte[] var5 = a_1("fkcp");
               x_c_2[i_c_3] = var5[4] & 255;
               int var8 = ((var5[5] & 255) << 8) + (var5[6] & 255);
               int var10 = var5[7] & 255;
               a(l.a(116, 48, false));
               a_1(1511, 1731);
               int var11 = n_c_1[7] + 1;
               int var12 = (a_c_9[var11] & 255) << 8 | a_c_9[var11 + 1] & 255;
               b();
               a(l.a(118, 48, false));
               a_1(0, 42725);
               c();
               e(i_c_3, var8);
               e(j_c_3, var12);
               b();
               r();
               c_6(i_c_3);
               c_6(j_c_3);
               if (var10 >= 11) {
                  if (var10 == 11) {
                     aj = 0;
                  } else {
                     aj = 10;
                  }

                  c(aj, var10);
                  f.N = aj;
               } else {
                  f.N = var10;
               }

               f.B_c_1 = ar;
               f.H = as;
               f.M = at;
               b_c_2[2] = var5[8] & 255;
            }
         } else if (a_c_17 == 4096) {
            if (c_c_11[R] == 28) {
               u();
               bV();
            } else {
               byte[] var0;
               F = (var0 = a_1("et"))[0];
               d_c_10 = (short)(((var0[1] & 255) << 8) + (var0[2] & 255));
               a_c_18[i_c_3][3] = (var0[3] & 255) << 16 | (var0[4] & 255) << 8 | var0[5] & 255;
               A_c_2 = new int[16];
               i_c_4 = new String[16];
               int var1 = 6;
               int var2 = 54;

               for (int var3 = 0; var3 < 16; var3++) {
                  A_c_2[var3] = (var0[var1++] & 255) << 16 | (var0[var1++] & 255) << 8 | var0[var1++] & 255;
                  byte var4;
                  if ((var4 = var0[var2++]) > 0) {
                     i_c_4[var3] = new String(var0, var2, var4);
                  }

                  var2 += var4;
               }
            }
         } else if (c_c_11[R] == 28) {
            g(false);
            bV();
         } else {
            x();
         }
      }
   }

   private static final void U() {
      p();
      d(true);
      if ((av & -2) != 0) {
         j(0, 6715272);
         k(ao, al);
         if (a_c_17 == 2048) {
            if (c_c_11[R] == c_c_11[S]) {
               if (V < 94) {
                  V += 11;
               }
            } else if (V > 0) {
               V -= 23;
            } else {
               S = R;
            }

            if (V >= 94) {
               a_c_4.drawRegion(z, 0, S * 94, 94, 94, 0, 176, 300, 33);
            } else if (V > 0) {
               int var0 = 352 - V >> 1;
               int var1 = V;

               while (var1-- > 0) {
                  a_c_4.drawRegion(z, var1 * 94 / V, S * 94, 1, 94, 0, var0 + var1, 300, 36);
               }
            }
         }
      }

      a((String[]) null);
      d();
   }

   private static final void V() {
      p();
      d(true);
      if (av != 0) {
         j(0, 6715272);
         if (a_c_17 == 512) {
            k(338, al);
         } else {
            k(340, al);
         }
      }

      a((String[]) null);
      d();
   }

   private static final void W() {
      o_c_3 = 347;
      n_c_3 = 3;
      e(false);
      d(ao, 2);
      a((byte)-1);
      int var0 = (E = h.c(0, I)) * 3;
      s_c_2[var0] = a_c_18[i_c_3][0];
      s_c_2[var0 + 1] = a_c_18[i_c_3][1];
      s_c_2[var0 + 2] = a_c_18[i_c_3][3];
      (g_c_4 = new String[K])[E] = h_c_3[(i_c_3 << 1) + 1];
      var0 = s_c_2[E * 3];
      a(l.a(116, 48, false));
      a_1(1511, 1731);
      c();
      int var3;
      if ((var3 = a_2()) == -1) {
         if (a_c_17 == 8192) {
            var3 = 11;
         } else {
            var3 = 6;
         }
      }

      int var4 = n_c_1[var3] + 1;
      int var1;
      int[] var2;
      if (b_c_2[18] == 0) {
         var2 = new int[var1 = a_c_9[n_c_1[var3]] & 255];

         for (int var5 = 0; var5 < var1; var5++) {
            var2[var5] = (a_c_9[var4++] & 255) << 8 | a_c_9[var4++] & 255;
         }

         if (a_c_17 == 1024) {
            int var14 = I;

            while (var14-- > 0) {
               int var6;
               do {
                  var6 = h.c(0, var1);
               } while ((var3 = var2[var6]) == -1 || var3 == var0);

               t_c_2[var14] = var3;
               var2[var6] = -1;
            }
         }
      } else {
         int var15 = a_c_9[n_c_1[var3]] & 255;
         int var17;
         if (a_c_17 == 1024) {
            var17 = I << 1;
         } else {
            var17 = K;
         }

         var2 = new int[var1 = K - 1];
         if (var15 > var17 && var3 != 6) {
            var4 += var15 << 1;
         }

         for (int var10 = 0; var10 < var17 - 1; var10++) {
            int var7;
            while ((var7 = (a_c_9[var4++] & 255) << 8 | a_c_9[var4++] & 255) == var0) {
            }

            if (a_c_17 != 1024) {
               var2[var10] = var7;
            } else if (var10 < I) {
               t_c_2[var10] = var7;
            } else {
               var2[var10 - I] = var7;
            }
         }
      }

      a(l.a(118, 48, false));
      a_1(0, 42725);
      c();
      int var16 = K;

      while (var16-- > 0) {
         if (var16 != E) {
            int var18;
            do {
               var18 = h.c(0, var1);
            } while ((var3 = var2[var18]) == -1 || var3 == var0);

            int var19 = var16 * 3;
            s_c_2[var19] = var3;
            s_c_2[var19 + 1] = a_c_9[var3] & 255;
            s_c_2[var19 + 2] = (a_c_9[var3 + 113] & 255) << 16 | (a_c_9[var3 + 113 + 1] & 255) << 8 | a_c_9[var3 + 113 + 2] & 255;
            g_c_4[var16] = a_4(var3);
            var2[var18] = -1;
         }
      }

      b();
   }

   private static final void X() {
      if (f_c_4 <= 0) {
         ak = 0;
      } else {
         p();
      }

      if (ak == 1) {
         v();
         a_6(-1);
      } else if (ak == 0) {
         if ((a_c_17 & 1280) != 0) {
            a_6(37);
         } else if ((f_c_2 & 1) != 0) {
            a_6(38);
         } else {
            a_6(36);
         }
      }

      if (av != 0) {
         j(0, 6715272);
      }

      a_1(0, 208, 6);
      a_c_4.drawImage(A, 176, 208, 3);
      a(d_c_5, l_c_2);
      a(208, false);
      a(a_c_14, c_c_10);
      d();
   }

   private static final void Y() {
      p();
      if (ak == 1) {
         a_6(-1);
      } else if (ak == 0) {
         if (u_c_2 != null && !d_c_8) {
            a_6(31);
         } else {
            a_6(39);
         }
      }

      if (av != 0) {
         j(0, 6715272);
         k(93, am);
         int var0 = M * 14 + 124;
         int var1 = 20;

         for (int var2 = 0; var2 < M; var2++) {
            var1 += 150 >> var2;
         }

         int var4 = 176 - (var0 >> 1);
         int var3 = 208 - (var1 >> 1);
         a_c_4.drawRegion(kbg, 0, 0, 210, 327, 0, 72, 45, 20);
         a_c_4.setColor(14672095);
         a_c_4.fillRect(129, 208, 94, 1);
         c(129, 208, 0, 0, M, false);
         c(223, 208, 0, 0, M, true);
         a_c_4.setClip(152, 51, 48, 315);
         byte var10004;
         switch (a_c_12) {
            case 2:
               var10004 = 2;
               break;
            case 3:
               var10004 = 3;
               break;
            case 4:
               var10004 = 0;
               break;
            case 5:
               var10004 = 1;
               break;
            default:
               var10004 = 4;
         }

         a_c_4.drawImage(B, 176, 51 - var10004 * 315, 17);
         a_c_4.setClip(0, 0, 352, 416);
      }

      d();
   }

   private static final void Z() {
      if (a_c_17 == 256) {
         V = 8;
      } else {
         V = 7;
      }

      int var0 = 0;

      for (int var1 = 0; var1 < I; var1++) {
         if (m_c_2[var1] == E) {
            var0 = var1;
            break;
         }
      }

      ag = 0;
      int var2 = V >> 1;
      if ((V & 1) == 0) {
         var2--;
      }

      if (var0 >= var2) {
         if (var0 < I - 1 - var2) {
            ag = var0 - var2;
         } else {
            ag = I - V;
         }
      }

      ah = ag + V;
      n_c_3 = 3;
      if (F == G && n_c_2 == null) {
         o_c_3 = -1;
      } else {
         o_c_3 = 301;
      }

      w();
   }

   private static final void aa() {
      p();
      if (ak == 1) {
         a_6(-1);
      } else if (ak == 0) {
         if (u_c_2 != null && (u_c_2[0] & -8388608) >>> 23 != 0 && F < G) {
            a_6(31);
         } else {
            a_6(39);
         }
      } else if ((c_c_1[4] & 513) != 0 && ag > 0) {
         ah = --ag + V;
      } else if ((c_c_1[4] & 32770) != 0 && ah < I) {
         ah = ++ag + V;
      }

      if ((av & -2) != 0) {
         j(0, 6715272);
         k(259, al);
         byte var1;
         short var2;
         byte var4;
         if (a_c_17 == 1024) {
            String var0 = a_c_13[109] + ' ';
            String var3;
            if (e_c_7) {
               var3 = var0 + String.valueOf(1);
            } else {
               var3 = var0 + String.valueOf(2);
            }

            a(var3, 176, 50, 3);
            a_c_4.drawRegion(l17, 0, 0, 352, 243, 0, 0, 85, 20);
            var4 = 63;
            var1 = 50;
            var2 = 329;
         } else {
            a_c_4.drawImage(l17, 0, 62, 20);
            var4 = 40;
            var1 = 27;
            var2 = 340;
         }

         g(V, var4);
         a(I, 345, var1, var2, 1);
      }

      d();
   }

   private static final void ab() {
      int var0 = I >> 2;
      p();
      if (ak == 1) {
         a_6(-1);
      } else if (ak == 0) {
         if (F != H) {
            if (u_c_2 != null && !d_c_8) {
               a_6(31);
            } else {
               a_6(39);
            }
         } else {
            if (!d_c_8) {
               if ((f_c_2 & 2) != 0) {
                  var0 = (I >> 1) + J;
                  int var1 = I >> 2;
                  int var2;
                  int[] var3 = new int[var2 = var0 >> 1];
                  int[] var4 = new int[var2];

                  for (int var5 = 0; var5 < var1; var5++) {
                     var3[var5] = m_c_2[var5 << 2];
                     var4[var5] = m_c_2[(var5 << 2) + 1];
                  }

                  for (int var23 = 0; var23 < J >> 1; var23++) {
                     var3[var1 + var23] = I + (var23 << 1);
                     var4[var1 + var23] = I + (var23 << 1) + 1;
                  }

                  int var24 = var0 >> 1;
                  String[] var6 = new String[var0];
                  int[] var17 = new int[var0 * 3];
                  m_c_2 = new byte[var0];
                  int var7 = E;
                  h.a((long)E);

                  for (int var8 = 0; var8 < var24 - 2; var8++) {
                     int var9 = var8 << 1;

                     int var10;
                     int var11;
                     do {
                        var10 = h.c(0, var2);
                     } while ((var11 = var3[var10]) == -1);

                     var3[var10] = -1;

                     int var12;
                     int var13;
                     do {
                        var12 = h.c(0, var2);
                     } while ((var13 = var4[var12]) == -1 || var10 == var12);

                     var4[var12] = -1;
                     m_c_2[var9] = (byte)var9;
                     a(var11, var9, var6, var17, var7);
                     m_c_2[var9 + 1] = (byte)(var9 + 1);
                     a(var13, var9 + 1, var6, var17, var7);
                  }

                  int[] var27 = new int[]{-1, -1};
                  int var28 = 0;
                  int[] var30 = new int[]{-1, -1};
                  int var31 = 0;

                  for (int var32 = 0; var32 < var24; var32++) {
                     if (var3[var32] != -1) {
                        var27[var28] = var3[var32];
                        var3[var32] = -1;
                        if (var4[var32] != -1) {
                           if (var30[1 - var28] != -1) {
                              var30[var28] = var30[1 - var28];
                           } else {
                              var31 = var28;
                           }

                           var30[1 - var28] = var4[var32];
                           var4[var32] = -1;
                        }

                        var28++;
                     } else if (var4[var32] != -1) {
                        var30[var31++] = var4[var32];
                        var4[var32] = -1;
                     }
                  }

                  var28 = 0;

                  for (int var33 = var24 - 2; var33 < var24; var33++) {
                     int var34 = var33 << 1;
                     m_c_2[var34] = (byte)var34;
                     a(var27[var28], var34, var6, var17, var7);
                     m_c_2[var34 + 1] = (byte)(var34 + 1);
                     a(var30[var28++], var34 + 1, var6, var17, var7);
                  }

                  a(var0, var6, var17);
                  o_c_2 = null;
                  f_c_2 = (byte)(f_c_2 & -10 | 16 | 32);
               } else {
                  b_c_2[14] = 1;
                  int[] var18 = new int[var0 = (I >> 1) + J];
                  int var19 = 0;

                  for (int var20 = 0; var20 < I; var20 += 8) {
                     var18[var19] = m_c_2[var20];
                     var18[var19 + 1] = m_c_2[var20 + 5];
                     var18[var19 + (var0 >> 1)] = m_c_2[var20 + 1];
                     var18[var19 + (var0 >> 1) + 1] = m_c_2[var20 + 4];
                     var19 += 2;
                  }

                  String[] var21 = new String[var0];
                  int[] var22 = new int[var0 * 3];
                  int var25 = E;

                  for (int var26 = 0; var26 < var0; var26++) {
                     a(var18[var26], var26, var21, var22, var25);
                  }

                  a(var0, var21, var22);
                  m_c_2 = null;
                  f_c_2 &= -10;
               }

               if ((f_c_2 & 16) != 0) {
                  a_6(30);
               } else {
                  a_6(36);
               }

               i(true);
               bV();
               return;
            }

            a_6(39);
         }
      } else if ((c_c_1[4] & 2052) != 0) {
         if ((ag -= 4) < 0) {
            ag = var0 - 1 << 2;
         }
      } else if ((c_c_1[4] & 8200) != 0 && (ag += 4) > var0 - 1 << 2) {
         ag = 0;
      }

      if ((av & -2) != 0) {
         j(0, 6715272);
         k(93, al);
         a_c_4.drawRegion(l17, 0, 0, 352, 137, 0, 0, 120, 20);
         char var16 = (char)(65 + (ag >> 2));
         a(a_c_13[167] + ' ' + var16, 176, 85, 3);
         a(0, 115, 226, 83);
         g(4, 98);
      }

      d();
   }

   private static final void ac() {
      if (av != 0) {
         j(0, 6715272);
         a_1(0, 208, 6);
         a(a_c_13[110], 176, 208, 3);
      }

      if (an != 0) {
         an--;
      } else {
         if ((f_c_2 & 16) != 0) {
            a_6(31);
         } else {
            a_6(36);
         }

         bV();
      }
   }

   private static final void ad() {
      p();
      d(true);
      if ((av & -2) != 0) {
         j(0, 6715272);
         k(ao, al);
      }

      a((String[]) null);
      d();
   }

   private static final void ae() {
      p();
      if (ak == 1) {
         a_6(-1);
      }

      if (av != 0) {
         j(0, 6715272);
         k(337, al);
         int var0 = 90;
         h(87);
         int var1;
         if (u_c_2.length > 5) {
            var1 = 5;
         } else {
            var1 = u_c_2.length;
         }

         int var3;
         for (int var2 = 0; var2 < var1 && ((var3 = u_c_2[var2]) & -8388608) >>> 23 != 0; var2++) {
            int var4;
            int var5 = (var4 = (var3 & 1048560) >> 4) + 116 + ((var3 & 15) << 1);
            var5 = ((a_c_9[var5] & 255) << 8 | a_c_9[var5 + 1] & 255) + 5;

            try {
               int var6 = ((b_c_8[var5] & 255) << 8 | b_c_8[var5 + 1] & 255) + 2;
               String var9 = DataInputStream.readUTF(new DataInputStream(new ByteArrayInputStream(b_c_8, var5, var6)));
               var0 = a(var0, var2 + 1, a_c_9[var4] & 255, var9, Integer.toString((var3 & -8388608) >>> 23), inf_1, inf_2);
            } catch (Throwable var7) {
            }
         }

         h(var0 - 1);
      }

      d();
   }

   private static final void af() {
      if (!d_c_8 && F != G) {
         o_c_3 = 301;
      } else {
         o_c_3 = -1;
      }

      if (a_c_16 != 0L) {
         if (e_c_6 == null) {
            if ((a_c_17 & 10752) != 0) {
               int var10000;
               if ((f_c_2 & 17) != 0) {
                  L = I >> 1;
                  var10000 = -1;
               } else {
                  int var0 = I >> G - F;
                  L = (byte)(I / (var0 << 1));
                  var10000 = var0;
               }

               int var8 = var10000;
               if ((f_c_2 & 1) != 0) {
                  var8 = I >> 2;
                  e_c_6 = new byte[L << 1];
                  Object var1 = null;
                  if ((f_c_2 & 2) != 0) {
                     int var5 = F << 2;
                     byte[] var25 = new byte[]{j_c[var5], j_c[var5 + 1], j_c[var5 + 2], j_c[var5 + 3]};
                     Object var6 = null;
                     var1 = var25;
                  } else {
                     var1 = a_5(2);
                  }

                  for (int var2 = 0; var8 != var2; var2++) {
                     int var3 = var2 << 2;

                     for (int var4 = 0; 4 != var4; var4++) {
                        e_c_6[var3 + var4] = (byte)(((byte[])var1)[var4] + var3);
                     }
                  }
               } else if ((f_c_2 & 16) != 0) {
                  e_c_6 = new byte[L << 1];

                  for (int var10 = 0; var10 < L; var10++) {
                     int var15 = var10 << 1;
                     if ((f_c_2 & 8) != 0) {
                        e_c_6[var15] = m_c_2[var15 + 1];
                        e_c_6[var15 + 1] = m_c_2[var15];
                     } else {
                        e_c_6[var15] = m_c_2[var15];
                        e_c_6[var15 + 1] = m_c_2[var15 + 1];
                     }
                  }
               } else {
                  int var16;
                  e_c_6 = new byte[var16 = L << 1];
                  int var18 = F - H;
                  int var21 = 0;

                  for (int var22 = 0; var16 != var22; var21 += var8) {
                     for (int var23 = 0; var8 != var23; var23++) {
                        int var24;
                        if ((f_c_2 & 32) != 0) {
                           var24 = m_c_2[var21 + var23];
                        } else {
                           var24 = var21 + var23;
                        }

                        int var7 = var24 * 3;
                        if (b_c_11[var7] >= var18) {
                           if ((f_c_2 & 8) != 0 && (var22 & 1) != 0) {
                              e_c_6[var22] = e_c_6[var22 - 1];
                              e_c_6[var22 - 1] = (byte)var24;
                           } else {
                              e_c_6[var22] = (byte)var24;
                           }

                           var22++;
                           break;
                        }
                     }
                  }
               }
            } else {
               if (a_c_17 == 256) {
                  if (a_c_12 >= 6) {
                     L = 10;
                  } else {
                     L = 8;
                  }
               } else {
                  L = 8;
               }

               e_c_6 = a_5(L);
            }

            for (int var11 = 0; var11 < L; var11++) {
               if (e_c_6[var11 << 1] == E || e_c_6[(var11 << 1) + 1] == E) {
                  e_c_5 = var11;
                  break;
               }
            }
         }

         n_c_3 = 3;
      } else {
         n_c_3 = -1;
      }

      int var12;
      byte var17;
      if (n_c_2 != null && n_c_2[0] != -1) {
         if ((f_c_2 & 2) != 0) {
            var12 = 3;
            var17 = 74;
         } else {
            var12 = 4;
            var17 = 51;
         }
      } else if (n_c_2 == null && (f_c_2 & 14) == 14) {
         var12 = 4;
         var17 = 51;
      } else {
         var12 = 7;
         var17 = 38;
      }

      ag = 0;
      if (L > var12) {
         int var19 = (var12 = var12) >> 1;
         if ((var12 & 1) == 0) {
            var19--;
         }

         if (e_c_5 >= var19) {
            if (e_c_5 < L - 1 - var19) {
               ag = e_c_5 - var19;
            } else {
               ag = L - var12;
            }
         }
      } else {
         var12 = L;
      }

      ah = ag + var12;
      V = (Q = 228 - (var12 * var17 - 6 >> 1)) + var12 * var17 - 6;
      String var20 = a_c_13[99] + ' ' + (F + 1);
      switch (a_c_17) {
         case 256:
         default:
            f_c_6 = var20;
            break;
         case 512:
         case 2048:
         case 8192:
            f_c_6 = a(L, H, var20);
            break;
         case 1024:
            f_c_6 = a_c_13[109] + ' ';
            if (e_c_7) {
               f_c_6 = f_c_6 + String.valueOf(1);
            } else {
               f_c_6 = f_c_6 + String.valueOf(2);
            }

            f_c_6 = f_c_6 + " - " + var20;
      }

      w();
   }

   private static final void ag() {
      int var0 = ah - ag;
      p();
      if (ak == 1) {
         a_6(-1);
      } else {
         if (ak == 0) {
            if (a_c_16 == 0L) {
               if ((a_c_17 & 1280) != 0) {
                  a_6(37);
                  F++;
               } else if ((f_c_2 & 1) != 0) {
                  a_6(38);
                  F++;
               } else {
                  if ((f_c_2 & 16) != 0) {
                     if ((f_c_2 & 8) != 0) {
                        a_6(30);
                     } else {
                        a_6(31);
                     }
                  } else {
                     a_6(36);
                  }

                  h(false);
               }

               e_c_6 = null;
               n_c_2 = null;
               bV();
               return;
            }

            int var7 = e_c_5 << 1;
            i_c_3 = 0;
            if (e_c_6[var7 + 1] == E) {
               i_c_3 = 1;
            }

            j_c_3 = 1 - i_c_3;
            w_c_2[i_c_3] = e_c_6[var7 + i_c_3];
            w_c_2[j_c_3] = e_c_6[var7 + j_c_3];
            a(l.a(118, 48, false));
            a_1(0, 42725);
            c();
            e(i_c_3, s_c_2[E * 3]);
            e(j_c_3, s_c_2[w_c_2[j_c_3] * 3]);
            b();
            c_6(i_c_3);
            c_6(j_c_3);
            a_6(43);
            return;
         }

         if ((c_c_1[4] & 33283) != 0) {
            if ((c_c_1[4] & 513) != 0 && ag > 0) {
               ag--;
            } else if ((c_c_1[4] & 32770) != 0 && ah < L) {
               ag++;
            }

            ah = ag + var0;
         }
      }

      if ((av & -2) != 0) {
         j(0, 6715272);
         k(272, al);
         d(1, 0, Q + -40, 305, 0, false);
         a(f_c_6, 176, Q + -30, 3);
         a(L, 176, Q + -13, V + 2, 1);
         int var1 = Q;

         for (int var2 = 0; var2 < var0; var2++) {
            int var3;
            int var4 = (var3 = var2 + ag) << 3;
            byte var5 = e_c_6[var3 << 1];
            byte var6 = e_c_6[(var3 << 1) + 1];
            if (var3 == e_c_5) {
               a_c_4.drawRegion(l18, 0, 0, 352, 32, 0, 0, var1 + 5, 20);
            }

            b(30, var1 + 4, s_c_2[var5 * 3 + 1], 0);
            a(g_c_4[var5], 68, var1 + 20, 6);
            b(301, var1 + 4, s_c_2[var6 * 3 + 1], 0);
            a(g_c_4[var6], 297, var1 + 20, 10);
            if (n_c_2 != null) {
               b(var1, n_c_2[var4 + 2], n_c_2[var4 + 3]);
               if (n_c_2[var4] != -1 && L != 1) {
                  a_c_4.setColor(13421772);
                  if ((f_c_2 & 2) != 0) {
                     var1 += 23;
                     a_c_4.fillRect(0, var1, 0, 0);
                     a(a_c_13[1], 146, var1 + 20, 10);
                     b(var1, n_c_2[var4 + 6], n_c_2[var4 + 7]);
                  }

                  var1 += 23;
                  a_c_4.fillRect(0, var1, 0, 0);
                  String var8 = g_c_4[n_c_2[var4]] + " (Q)";
                  if (n_c_2[var4 + 1] != 0) {
                     if (n_c_2[var4 + 1] == 16) {
                        a(var8, 146, var1 + 20, 10);
                        a(a_c_13[329], 206, var1 + 20, 6);
                        b(var1, n_c_2[var4 + 4], n_c_2[var4 + 5]);
                     } else {
                        a("-", 176, var1 + 20, 3);
                        a(var8, 161, var1 + 20, 10);
                        a(a_c_13[2], 191, var1 + 20, 6);
                     }
                  } else {
                     a(var8, 176, var1 + 20, 3);
                  }
               }
            } else {
               a("-", 176, var1 + 20, 3);
               if ((f_c_2 & 14) == 14) {
                  var1 += 23;
                  a_c_4.setColor(13421772);
                  a_c_4.fillRect(0, var1, 0, 0);
                  a(a_c_13[1], 146, var1 + 20, 10);
                  b(var1, b_c_11[var5 * 3 + 2], b_c_11[var6 * 3 + 1]);
               }
            }

            var1 += 38;
         }
      }

      d();
   }

   private static final void ah() {
      p();
      d(true);
      j(0, 6715272);
      k(374, al);
      a((String[]) null);
      d();
   }

   private static final void ai() {
      if ((a_c_17 & 4) != 0) {
         c_c_11 = a_c_2[12];
      } else if ((a_c_17 & 16) != 0) {
         c_c_11 = a_c_2[13];
      } else {
         if (a_c_16 == 0L) {
            bV();
            l(67);
            l(41);
            l(42);
            if (a_c_17 == 32) {
               l(68);
            } else {
               l(41);
               l(42);
               l(43);
            }

            r();
         }

         c_c_11 = a_c_2[14];
      }

      k(90);
      o_c_3 = 301;
      n_c_3 = 3;
   }

   private static final void aj() {
      p();
      if (ak == 0) {
         if (a_c_17 == 32) {
            f.B_c_1 = 0;
            f.H = 1;
            f.M = 0;
         }

         a_6(7);
      } else {
         d(false);
      }

      if ((av & -2) != 0) {
         j(0, 6715272);
         k(158, al);
      }

      a((String[]) null);
      d();
   }

   private static final void ak() {
      p();
      d(true);
      if ((av & -2) != 0) {
         if (a_c_17 == 0) {
            j(0, 6715272);
            k(308, al);
            A();
         } else {
            f.v();
            i(308);
         }
      }

      a((String[]) null);
      d();
   }

   private static final void al() {
      p();
      d(true);
      if ((av & -2) != 0) {
         j(0, 6715272);
         k(V, al);
         A();
      }

      a((String[]) null);
      d();
   }

   private static final void am() {
      r_c_2 = new int[14];
      int var0 = R << 1;
      a(0, g_c[var0], 58, 62, 0, false);
      a(1, g_c[var0 + 1], 160, 62, 0, false);
      o_c_3 = -1;
      n_c_3 = 3;
   }

   private static final void an() {
      p();
      if (ak == 1) {
         a_6(-1);
      } else if ((c_c_1[4] & 10252) != 0) {
         if ((c_c_1[4] & 8200) != 0) {
            R = (R + 1) % P;
         } else if (--R < 0) {
            R = P - 1;
         }

         int var0 = R << 1;
         a(0, g_c[var0], 58, 62, 0, false);
         a(1, g_c[var0 + 1], 160, 62, 0, false);
      } else {
         d(0);
         d(1);
      }

      if (av != 0) {
         j(0, 6715272);
         d(1, 0, 6, 310, 0, false);
         a(a_c_13[191 + R], 176, 16, 3);
         a(R, 39, 302, 14);
         d(0, 0, 33, 285, 0, false);
         a(a_c_13[85], 25, 44, 6);
         a(58, 120, (byte)1);
         d(0, 0, 135, 285, 0, false);
         a(a_c_13[84], 25, 146, 6);
         a(160, 222, (byte)1);
      }

      a_c_4.drawRegion(kbg, 0, 0, 352, 62, 0, 0, 58, 20);
      e(0);
      a_c_4.drawRegion(kbg, 0, 0, 352, 62, 0, 0, 160, 20);
      e(1);
      d();
   }

   private static final void ao() {
      if (T == 62) {
         c(false);
      }

      if (e_c_4 != null && d_c_4 != null) {
         c_c_11 = a_c_2[45];
      } else {
         c_c_11 = a_c_2[46];
      }

      k(90);
      n_c_3 = 3;
   }

   private static final void ap() {
      p();
      d(true);
      if ((av & -2) != 0) {
         j(0, 6715272);
         k(169, al);
         A();
      }

      a((String[]) null);
      d();
   }

   private static final void aq() {
      r_c_2 = new int[7];
      if (h_c_2 == 21) {
         V = h_c[(R << 1) + 1];
         a(0, h_c[R << 1], 88, 200, V, true);
         ao = 234;
      } else {
         V = i_c_1[(R << 1) + 1];
         a(0, i_c_1[R << 1], 88, 200, V, true);
         ao = 144;
      }

      o_c_3 = -1;
      n_c_3 = 3;
   }

   private static final void ar() {
      p();
      if (ak == 1) {
         a_6(-1);
      } else if ((c_c_1[4] & 10252) != 0) {
         if ((c_c_1[4] & 8200) != 0) {
            R = (R + 1) % P;
         } else if (--R < 0) {
            R = P - 1;
         }

         if (h_c_2 == 21) {
            V = h_c[(R << 1) + 1];
            a(0, h_c[R << 1], 88, 200, V, true);
         } else {
            V = i_c_1[(R << 1) + 1];
            a(0, i_c_1[R << 1], 88, 200, V, true);
         }
      } else {
         d(0);
      }

      if (av != 0) {
         j(0, 6715272);
         d(1, 0, 50, 310, 0, false);
         a(a_c_13[ao + R], 176, 60, 3);
         a(R, 39, 302, 58);
      }

      a_c_4.drawRegion(kbg, 0, 0, 352, ap, 0, 0, 88, 20);
      if (V > 1) {
         int var0 = r_c_2[0];
         int var1 = r_c_2[2];

         for (int var2 = 0; var2 < V; var2++) {
            int var3 = r_c_2[1];
            switch (var0 + var2) {
               case 227:
               case 228:
               case 229:
                  a_c_4.setClip(0, r_c_2[5], 352, r_c_2[6]);
                  a_c_4.clipRect(var3, var1, 10, 6);
                  a_c_4.drawImage(f.d_c_6, var3, var1 - var2 * 6, 20);
                  var3 = 25;
               case 230:
               case 231:
               default:
                  break;
               case 232:
                  a_c_4.setClip(0, r_c_2[5], 352, r_c_2[6]);
                  f.a_3(var3 + 2, var1 + 2);
                  var3 = 25;
                  break;
               case 233:
                  a_c_4.setClip(0, r_c_2[5], 352, r_c_2[6]);
                  f.a_1(var3 + 2, var1 + 2, 0);
                  var3 = 25;
            }

            a(a_c_13[var0 + var2], '|', var3, var1, r_c_2[3], 0);
            var1 += 8 + b(a_c_13[var0 + var2]);
         }
      } else {
         e(0);
      }

      a(88, 88 + ap, (byte)1);
      d();
   }

   private static final void as() {
      p();
      if (ak == 1) {
         a_6(-1);
      } else if ((c_c_1[4] & 2052) != 0) {
         switch (X) {
            case 0:
               if (ag == 0) {
                  X = 2;
               } else {
                  g(ag);
               }
               break;
            case 1:
               if (ag == 0) {
                  X = 0;
                  g(t);
               } else {
                  ag -= 3;
               }
               break;
            default:
               X = 1;
               ag = 17;
               ag = 15;
         }
      } else if ((c_c_1[4] & 8200) != 0) {
         switch (X) {
            case 0:
               if (ah >= t) {
                  X = 1;
                  ag = 0;
               } else {
                  f(ah);
               }
               break;
            case 1:
               if (ag >= 15) {
                  X = 2;
               } else {
                  ag += 3;
               }
               break;
            default:
               X = 0;
               f(0);
         }
      } else if (ak == 1) {
         a_6(-1);
      }

      if (av != 0) {
         int var0;
         j(0, 6715272);
         k(0, al);
         d(1, 0, 44, 305, 0, false);
         a(0, 100, 241, 52);
         var0 = 70;
         label82:
         switch (X) {
            case 0:
               a(a_c_13[238], 176, 55, 3);

               for (int var4 = ag; var4 < ah; var4++) {
                  String var5 = "";
                  if (var4 == 0) {
                     var5 = a_c_3.getAppProperty("MIDlet-Name");
                  } else {
                     int var7;
                     if ((var7 = j_c_1[var4 << 1]) == 432) {
                        var5 = var5 + a_c_13[var7] + ' ' + a_c_3.getAppProperty("MIDlet-Version");
                        String var8;
                        if ((var8 = a_c_3.getAppProperty("MIDlet-Build")) != null) {
                           var5 = var5 + " - " + a_c_13[9] + ' ' + var8;
                        }
                     } else {
                        var5 = e_c_4[var7];
                     }
                  }

                  ap = b(var5) + 10;
                  a_c_4.drawRegion(kbg, 0, 0, 352, ap, 0, 0, var0, 20);
                  a(var5, '|', 12, var0 + (ap >> 1), 6, -1);
                  var0 += ap;
               }
               break;
            case 1:
               a(a_c_13[88], 176, 55, 3);
               int var1 = 3;

               for (int var2 = ag << 1; var2 < 36; var2++) {
                  String var3;
                  if ((var2 & 1) != 0) {
                     var3 = d_c_4[var2 >> 1];
                  } else {
                     if (var1-- <= 0) {
                        break label82;
                     }

                     var3 = e_c_4[44 + (var2 >> 1)];
                  }

                  ap = b(var3) + 8;
                  if ((var2 & 1) != 0) {
                     a_c_4.fillRect(0, var0, 352, ap + 8);
                     a(var3, '|', 176, var0 + (ap >> 1), 3, -1);
                     var0 += ap + 8;
                  } else {
                     a_c_4.fillRect(0, var0, 352, ap);
                     a(var3, '|', 12, var0 + (ap >> 1), 6, -1);
                     var0 += ap;
                  }
               }
               break;
            default:
               a(a_c_13[88], 176, 55, 3);
               ap = b(a_c_13[100]) + 32;
               a_c_4.fillRect(0, 70, 352, ap);
               a(a_c_13[100], '|', 176, 70 + (ap >> 1), 3, -1);
               var0 = 70 + ap;
         }

         a(70, var0, (byte)1);
      }

      d();
   }

   private static final void at() {
      P = 0;
      r_c_2 = new int[7];
      short var0;
      if (h_c_2 == 25) {
         var0 = 163;
         o_c_3 = -1;
         n_c_3 = 3;
      } else if ((a_c_16 & 127L) == T) {
         var0 = 161;
         o_c_3 = -1;
         n_c_3 = 3;
      } else {
         o_c_3 = 301;
         if (b_c_3 == null) {
            var0 = 161;
            n_c_3 = -1;
         } else {
            var0 = 159;
            if (T == 26) {
               n_c_3 = 124;
            } else {
               n_c_3 = 347;
            }
         }
      }

      a(0, var0, 90, 130, 0, true);
   }

   private static final void au() {
      p();
      if (ak == -1) {
         d(0);
      } else if (b_c_3 != null && ak == 0) {
         try {
            a.c();
            a_c_3.platformRequest(b_c_3);
         } catch (Throwable var0) {
         }

         a_6(65);
      } else {
         a_6(-1);
      }

      if (av != 0) {
         j(0, 6715272);
         if (h_c_2 == 25) {
            k(162, al);
         } else {
            k(160, al);
         }

         a_c_4.setColor(7829367);
         a_c_4.fillRect(0, 90, 352, ap);
         e(0);
         a(90, 90 + ap, (byte)1);
      }

      d();
   }

   private static final void av() {
      c_c_11 = a_c_2[16];
      short var0;
      if (h_c_2 == 26) {
         l(12, 65);
         ao = 124;
         if (a_c_17 == 32) {
            var0 = 24;
         } else {
            var0 = 125;
         }
      } else {
         l(12, 5);
         ao = 270;
         if (a_c_17 == 32) {
            var0 = 29;
         } else {
            var0 = 336;
         }
      }

      if (a_c_17 == 32) {
         f_c_6 = a_c_13[var0];
      } else if (a_c_17 == 0 || (a_c_17 & 148) != 0 || a_c_5) {
         f_c_6 = a_c_13[var0].substring(0, a_c_13[var0].indexOf(42));
      } else if ((a_c_17 & 4107) != 0) {
         f_c_6 = a_c_13[var0].substring(0, a_c_13[var0].lastIndexOf(42)).replace('*', ' ');
      } else {
         f_c_6 = a_c_13[var0].replace('*', ' ');
      }

      ap = b(f_c_6) + 10;
      if (T != 62) {
         k(90 + ap + 8);
      } else {
         k(-1);
         Q = Q + (ap + 8 >> 1);
      }

      n_c_3 = 3;
   }

   private static final void aw() {
      p();
      d(true);
      if ((av & -2) != 0) {
         if (T != 62) {
            j(0, 6715272);
            k(ao, al);
            a(f_c_6, 93);
         } else {
            f.v();
            i(ao);
            a(f_c_6, Q - ap - 5);
         }
      }

      a((String[]) null);
      d();
   }

   private static final void ax() {
      if ((a_c_17 & 12032) != 0) {
         if (a_c_17 == 8192) {
            ae = 3;
            ab = 3;
            ad = 3136;
            ac = 70;
         } else {
            ae = 3;
            ab = 9;
            ad = 37566;
            ac = 70;
         }
      } else {
         ae = 3;
         ab = 16;
         ad = 65535;
         ac = 70;
      }

      aa = ab / ae;
      if (ab % ae != 0) {
         aa++;
      }

      n_c_3 = 3;
      o_c_3 = 301;
      V = 0;
      R = 0;
      if (a_c_16 == 0L) {
         a_c_18[0] = null;
         a_c_18[1] = null;
         x_c_2[0] = -1;
         x_c_2[1] = -1;
         w_c_2[0] = -1;
         w_c_2[1] = -1;
         bV();
         if (a_c_17 == 2) {
            l(27);
         } else if ((a_c_17 & 224) != 0) {
            l(67);
         }
      } else if (x_c_2[i_c_3] != -1) {
         int var0;
         if (x_c_2[j_c_3] != -1) {
            var0 = x_c_2[j_c_3];
            x_c_2[j_c_3] = -1;
         } else if (a_c_18[i_c_3] == null) {
            var0 = x_c_2[i_c_3];
            x_c_2[i_c_3] = -1;
         } else {
            var0 = -1;
         }

         if (!a_c_5 && var0 > -1) {
            for (int var1 = 0; var0 != o_c_1[var1 << 1]; var1++) {
               if ((ad & 1 << var1) != 0) {
                  V = var1;
                  R++;
               }
            }
         }
      }

      if (x_c_2[i_c_3] != -1) {
         ao = 341;
      } else if (a_c_17 == 256) {
         ao = 340;
      } else {
         ao = 342;
      }
   }

   private static final void ay() {
      p();
      if (ak == 1) {
         a_6(-1);
      } else if (ak == 0) {
         a_6(42);
      } else if (!a_c_5) {
         a(ab, ae, aa, true);
      }

      if (av != 0) {
         j(0, 6715272);
         k(ao, al);
         if (a_c_18[i_c_3] != null) {
            b(50, 18, 45, true);
            a(i_c_3, 52, -1, false, false);
         }

         int var0 = aa * 54;
         a_c_4.drawImage(k9, 10, 110, 20);
         if (ab > 5) {
            aL(aa, 325, ac + 28, 312, 4);
         }

         var0 = ac;
         int var1 = 117;
         if (R >= 6) {
            var1 -= (R / 3 - 1) * 90;
         }

         int var2 = 0;

         for (int var3 = 0; var3 < ab; var2++) {
            if ((ad & 1 << var2) != 0) {
               if (R == var3) {
                  V = var2;
                  a_c_4.drawImage(le2, var0, var1, 20);
               }

               int var5 = var1;
               int var4 = var0;
               if (var1 + 76 >= 110 && var1 <= 290) {
                  a_c_4.setClip(var0, var1, 79, 76);
                  a_c_4.drawImage(v, var0, var1 - var2 * 76, 20);
               }

               if (a_c_5 && var2 != 0) {
                  int var6 = var1;

                  do {
                     a_c_4.drawImage(c_c_3, var4, var6, 20);
                     var6 += 12;
                  } while (var6 < var5 + 40);
               }

               a_c_4.setClip(0, 0, 352, 416);
               if (++var3 % ae != 0) {
                  var0 += 68;
               } else {
                  var0 = ac;
                  if (ab - var3 < ae) {
                     var0 += 25;
                  }

                  var1 += 90;
               }
            }
         }

         d(1, 0, 84, 305, 0, false);
         a(R, 42, 299, 92);
         var0 = o_c_1[(V << 1) + 1];
         a(a_c_13[var0], 176, 94, 3);
      }

      d();
   }

   private static final void az() {
      o_c_3 = 301;
      n_c_3 = 3;
      if (w_c_2[j_c_3] != -1) {
         if ((a_c_17 & 20) != 0) {
            R = w_c_2[i_c_3];
            w_c_2[i_c_3] = -1;
            a_c_18[i_c_3] = null;
            a_c_7 = null;
         } else {
            R = w_c_2[j_c_3];
            a_c_7[j_c_3] = null;
         }

         w_c_2[j_c_3] = -1;
         a_c_18[j_c_3] = null;
      } else if (w_c_2[i_c_3] != -1 && x_c_2[j_c_3] == -1) {
         R = w_c_2[i_c_3];
         w_c_2[i_c_3] = -1;
         a_c_18[i_c_3] = null;
         a_c_7 = null;
      } else {
         R = 0;
      }

      if (w_c_2[i_c_3] == -1) {
         ao = 342;
         b_2(x_c_2[i_c_3]);
      } else {
         ao = 341;
         b_2(x_c_2[j_c_3]);
      }

      aa = Y / 8;
      if (Y % 8 != 0) {
         aa++;
      }

      int var0;
      if (!a_c_5) {
         var0 = aa;
      } else {
         var0 = 1;
      }

      if (var0 > 4) {
         if ((ag = R / 8 << 3) + 32 > Y) {
            ag = var0 - 4 << 3;
         }
      } else {
         ag = 0;
      }

      if ((ah = ag + 32) > Y) {
         ah = Y;
      }
   }

   private static final void aA() {
      p();
      if (ak == 1) {
         a_6(-1);
      } else {
         if (ak == 0) {
            if (a_c_18[i_c_3] == null) {
               w_c_2[i_c_3] = R;
               h(i_c_3, w_c_2[i_c_3]);
               if ((a_c_17 & 12032) != 0) {
                  a_6(35);
               } else if ((a_c_17 & 20) != 0) {
                  w_c_2[j_c_3] = w_c_2[i_c_3];
                  h(j_c_3, w_c_2[j_c_3]);
                  a_6(13);
               } else if ((a_c_17 & 96) != 0) {
                  w_c_2[j_c_3] = 0;
                  a(l.a(116, 48, false));
                  a_1(1511, 1731);
                  int var5 = n_c_1[7] + 1;
                  var5 = (a_c_9[var5] & 255) << 8 | a_c_9[var5 + 1] & 255;
                  b();
                  a(l.a(118, 48, false));
                  a_1(0, 42725);
                  e(j_c_3, var5);
                  b();
                  c_6(j_c_3);
                  l(42);
                  if (a_c_17 == 32) {
                     a_6(68);
                  } else {
                     a_6(44);
                  }
               } else {
                  a_6(41);
               }
            } else {
               w_c_2[j_c_3] = R;
               h(j_c_3, w_c_2[j_c_3]);
               a_6(43);
            }

            v_c_2 = null;
            return;
         }

         if (!a_c_5) {
            a(Y, 8, aa, false);
         } else if (b_c_4 != 1) {
            a(7, 8, 1, false);
         } else {
            a(2, 8, 1, false);
         }
      }

      if (av != 0) {
         j(0, 6715272);
         k(ao, al);
         b(50, 18, 45, true);
         B();
         if (a_c_18[i_c_3] == null) {
            a(i_c_3, 52, -1, true, true);
         } else {
            a(i_c_3, 52, -1, false, true);
            a(j_c_3, 52, -1, true, true);
         }

         d(1, 0, 186, 305, 0, false);
         a(g_c_4[R << 1], 176, 196, 3);
         a(R, 45, 296, 194);
         int var0;
         if (aa > 4) {
            var0 = 168;
         } else {
            var0 = 42 * aa;
         }

         a(212, var0 + 555, (byte)0);
         a_c_4.drawRegion(k9, 0, 0, 332, 180, 0, 10, 212, 20);

         for (int var3 = 0; var3 + ag < Y && var3 + ag < ah; var3++) {
            int var4 = var3 + ag;
            int var1 = 40 + 35 * (var3 % 8);
            int var2 = 226 + 42 * (var3 / 8);
            b(var1, var2, v_c_2[var4 * 5 + 1], 0);
            if (w_c_2[0] == var4 && x_c_2[0] == x_c_2[1]) {
               a_c_4.drawImage(le1, var1, var2, 20);
            }

            if (R == var4) {
               a_c_4.drawImage(le, var1, var2, 20);
            }

            if (a_c_5 && (b_c_4 != 1 && var3 >= 7 || b_c_4 == 1 && var3 >= 2)) {
               a_c_4.setClip(var1 + 1, var2 + 1, 19, 12);
               a_c_4.drawImage(c_c_3, var1 + 1, var2 + 1, 20);
               a_c_4.setClip(0, 0, 352, 416);
            }
         }

         a(Y, 338, 196, var0 + 212 + 5, 4);
      }

      d();
   }

   private static final void aB() {
      if (a_c_19 == null) {
         af = 1;
         y_c_2[0] = 0;
         y_c_2[1] = 1;
      }

      if (b_c_6 == null) {
         a(l.a(118, 48, false));
         b_c_6 = new Image[8];
         b_c_8 = new byte[132];
         int var0 = a_c_18[0][0] + 1;
         int var1 = a_c_18[1][0] + 1;
         if (var0 >= var1) {
            System.arraycopy(a(var1, 66), 0, b_c_8, 66, 66);
            if (var1 == var0) {
               System.arraycopy(b_c_8, 66, b_c_8, 0, 66);
            } else {
               System.arraycopy(a(var0, 66), 0, b_c_8, 0, 66);
            }
         } else {
            System.arraycopy(a(var0, 66), 0, b_c_8, 0, 66);
            System.arraycopy(a(var1, 66), 0, b_c_8, 66, 66);
         }

         c();
         a(l.a(120, 48, false));
         a_1(0, 682);
         b_c_6[0] = a(56, 0, 33);
         b_c_6[1] = a(56, 33, 33);
         b_c_6[4] = a(56, 66, 33);
         b_c_6[5] = a(56, 99, 33);
         a_1(682, 759);
         b_c_6[2] = a(56, 0, 33);
         b_c_6[3] = a(56, 33, 33);
         b_c_6[6] = a(56, 66, 33);
         b_c_6[7] = a(56, 99, 33);
         b();
         a(l.a(115, 48, true));
         l16 = a_2(10710, 106);
         b();
      }

      n_c_3 = 3;
      o_c_3 = 301;
   }

   private static final void aC() {
      p();
      if (ak == 1) {
         b_c_6 = null;
         l16 = null;
         a_c_19 = null;
         if (a_c_17 > 128) {
            a_c_18[j_c_3] = null;
            a_c_7[j_c_3] = null;
            w_c_2[j_c_3] = -1;
         }

         a_6(-1);
      } else {
         if (ak == 0) {
            if (a_c_17 == 128) {
               a_6(13);
            } else {
               a_6(44);
            }
         } else if ((c_c_1[4] & 10252) != 0) {
            if ((c_c_1[4] & 8200) != 0) {
               af--;
            } else if ((c_c_1[4] & 2052) != 0) {
               af++;
            }

            y_c_2[0] = af >> 1 & 1;
            y_c_2[1] = af + 1 >> 1 & 1;
         }

         if (p_c_3 % 2 == 0) {
            V = ++V % 6;
         }

         if (av != 0) {
            j(0, 6715272);
            k(343, al);
            b(50, 18, 45, true);
            B();
            a(0, 52, -1, false, true);
            a(1, 52, -1, false, true);
            d(1, 0, 86, 305, 0, false);
            a(a_c_13[431], 176, 96, 3);
            a(R, 83, 273, 94);
            a_c_4.drawImage(l15, 0, 252, 20);
            a(252, 555, (byte)1);
         }

         a(a_c_13[363 + y_c_2[0]], 65, 92, 17);
         a(a_c_13[363 + y_c_2[1]], 297, 92, 17);
         a_c_4.drawImage(l16, 90, 258, 20);
         a_c_4.drawImage(l16, 230, 258, 20);
         a_c_4.setColor(inf_1);
         a_c_4.drawRect(90, 258, 32, 40);
         a_c_4.drawRect(230, 258, 32, 40);
         a_c_4.drawImage(b_c_6[2 + y_c_2[0]], 68, 120, 17);
         a_c_4.drawRegion(b_c_6[6 + y_c_2[1]], 0, 0, 80, 106, 2, 300, 120, 17);
         a_c_4.setClip(97, 261, 17, 33);
         a_c_4.drawImage(b_c_6[0 + y_c_2[0]], 97, 261 - V * 33, 20);
         a_c_4.setClip(238, 261, 17, 33);
         a_c_4.drawImage(b_c_6[4 + y_c_2[1]], 238, 261 - V * 33, 20);
         a_c_4.setClip(0, 0, 352, 416);
         d();
      }
   }

   private static final void aD() {
      if (a_c_16 == 0L) {
         bV();
         if (a_c_17 == 4096) {
            l(78);
            l(82);
            l(43);
         } else {
            if (a_c_17 == 64) {
               l(67);
            } else {
               l(27);
            }

            l(41);
            l(42);
            if (a_c_17 != 64) {
               l(41);
               l(42);
               l(43);
            }
         }
      }

      if (a_c_19 == null) {
         r();
      }

      l(20, 7);
      c_c_11 = a_c_2[11];
      boolean var2;
      if ((a_c_17 & 12032) != 0) {
         int var2i = 0;
         int var1 = 11;

         while (var1-- > 0) {
            if (!a_c_19[Z + var1].a_c_5) {
               var2i++;
            }
         }

         var2 = var2i >= 7;
      } else {
         var2 = true;
      }

      if (var2) {
         c_c_11[0] = 20;
      } else {
         c_c_11[0] = 77;
      }

      k(90);
      n_c_3 = 3;
   }

   private static final void aE() {
      p();
      if (a_c_17 == 64 && (c_c_1[4] & 64) != 0) {
         n();
         a_6(-1);
      } else {
         d(true);
         if ((av & -2) != 0) {
            j(0, 6715272);
            k(274, al);
            A();
         }

         a((String[]) null);
         d();
      }
   }

   private static final void aF() {
      R = 0;
      o_c_3 = -1;
      n_c_3 = 3;
      ag = 0;
      ah = 14;
      aj = -1;
      ai = 14483473;
      h_c_4 = false;
   }

   private static final void aG() {
      p();
      if ((c_c_1[4] & 64) != 0) {
         a_6(-1);
      } else if ((c_c_1[4] & 4112) != 0) {
         if (aj == -1) {
            aj = R;
            ai = 8960972;
         } else {
            if (aj != R) {
               int var0 = R + Z;
               int var1 = aj + Z;
               if (aj < 11 ^ R >= 11) {
                  c(var1, var0);
               } else {
                  c var2;
                  c var3;
                  if (aj < 11) {
                     var2 = a_c_19[var1];
                     var3 = a_c_19[var0];
                  } else {
                     var2 = a_c_19[var0];
                     var3 = a_c_19[var1];
                  }

                  if (var3.b_c_1 == 2) {
                     return;
                  }

                  if (var2.a_c_5 || var3.a_c_5) {
                     return;
                  }

                  if (f.b_c_6 == null) {
                     c(var1, var0);
                  } else if (var2.a_c_3 != null) {
                     if (var3.a_c_3 != var2) {
                        return;
                     }

                     var2.b_c_1 = 0;
                     var2.a_c_3 = null;
                     var3.b_c_1 = 0;
                     var3.a_c_3 = null;
                     k_c_3--;
                  } else {
                     if (var3.a_c_3 != null || k_c_3 >= 3) {
                        return;
                     }

                     var2.b_c_1 = 2;
                     var2.a_c_3 = var3;
                     var3.b_c_1 = 1;
                     var3.a_c_3 = var2;
                     k_c_3++;
                  }
               }
            }

            aj = -1;
            ai = 14483473;
         }
      } else {
         C();
      }

      if (av != 0) {
         j(0, 6715272);
         k(48, am);
      }

      b((byte)3);
      b(i_c_3, 53, 68, 1 << R | 1 << aj, false);
      d();
   }

   private static final void aH() {
      int var0;
      int var1;
      if (((var0 = a_c_18[i_c_3][2]) & 4096) != 0) {
         var1 = var0 >> 8 & 15;
         R = 0;
      } else {
         R = (var1 = var0 >> 2 & 15) + 1;
      }

      (c_c_11 = new short[55])[0] = 101;
      c_c_11[1] = (short)(var0 >> 8 & 15);
      c_c_11[2] = 1;
      c_c_11[3] = (short)(var0 >> 6 & 3);
      c_c_11[4] = 0;

      for (int var2 = 0; var2 < 10; var2++) {
         int var3 = (var2 + 1) * 5;
         c_c_11[var3] = -1;
         c_c_11[var3 + 1] = (short)var2;
         c_c_11[var3 + 2] = g_c_5[var2];
         if (R == var2 + 1) {
            c_c_11[var3 + 3] = (short)(var0 & 3);
         } else {
            c_c_11[var3 + 3] = 0;
         }

         c_c_11[var3 + 4] = 0;
      }

      ah = (ag = h.a(0, R - 9)) + 10;
      (r_c_2 = new int[7])[0] = var1 + 128;
      r_c_2[1] = 179;
      r_c_2[2] = 162;
      r_c_2[3] = 20;
      r_c_2[4] = b(a_c_13[r_c_2[0]]);
      r_c_2[5] = 162;
      r_c_2[6] = 190;
      an = 40;
      o_c_3 = -1;
      n_c_3 = 3;
   }

   private static final void aI() {
      int var0 = 5 * R;
      p();
      if (ak == 1) {
         a_6(-1);
      } else if (((c_c_1[4] & 513) == 0 || R <= 0) && ((c_c_1[4] & 32770) == 0 || R >= 10)) {
         if ((c_c_1[4] & 10252) != 0 && c_c_11[var0 + 2] > 1) {
            int var8 = c_c_11[var0 + 3];
            if ((c_c_1[4] & 2052) != 0) {
               if (var8 > 0) {
                  var8--;
               } else {
                  var8 = c_c_11[var0 + 2] - 1;
               }
            } else {
               var8 = ++var8 % c_c_11[var0 + 2];
            }

            a_c_18[i_c_3][2] = a_c_18[i_c_3][2] & -4 | var8;
            d_c_9[i_c_3] = a_3(i_c_3);
            c_c_11[var0 + 3] = (short)var8;
         } else {
            d(0);
         }
      } else {
         a.a(1, false);
         if (R != 0) {
            c_c_11[var0 + 3] = 0;
         }

         if ((c_c_1[4] & 32770) != 0) {
            R++;
            if (ah < 11 && R == ah) {
               ah = ++ag + 10;
            }
         } else {
            R--;
            if (ag > 0 && R < ag) {
               ah = --ag + 10;
            }
         }

         var0 = 5 * R;
         short var1 = c_c_11[var0 + 1];
         a_c_18[i_c_3][2] = a_c_18[i_c_3][2] & 4032;
         if (R == 0) {
            a_c_18[i_c_3][2] = a_c_18[i_c_3][2] | 4096;
         } else {
            a_c_18[i_c_3][2] = a_c_18[i_c_3][2] | var1 << 2;
         }

         d_c_9[i_c_3] = a_3(i_c_3);
         r_c_2[0] = var1 + 128;
         r_c_2[2] = 162;
         r_c_2[4] = b(a_c_13[r_c_2[0]]);
         an = 40;
      }

      if ((av & -2) != 0) {
         j(0, 6715272);
         k(47, am);
         b(40, 18, 45, true);
         a(0, 42, -1, false, false);
         a(1, 42, -1, false, false);
         a_c_4.drawImage(l15, 0, 62, 20);
         a(555, 555, (byte)0);
         a_c_4.setClip(173, 135, 190, 22);
         d(1, 0, 135, 305, 0, false);
         a_c_4.setClip(0, 0, 352, 416);
         a(a_c_13[103], 258, 146, 3);
      }

      int var11 = 135;

      for (int var2 = ag; var2 < ah; var2++) {
         var0 = var2 * 5;
         int var3 = c_c_11[var0 + 4];
         byte var4;
         if (c_c_11[var0 + 2] == 0) {
            var4 = 2;
         } else if (var2 == R) {
            if (var3 < 6) {
               var3 += (6 - var3) * 133 >> 8;
            }

            var4 = 1;
         } else {
            if (var3 > 0) {
               var3 -= 2;
            }

            var4 = 0;
         }

         a_c_4.setClip(20, var11, 150, 22);
         d(var4, 0, var11, 138, var3, false);
         a_c_4.setClip(0, 0, 352, 416);
         String var12;
         if (c_c_11[var0] != -1) {
            var12 = a_c_13[c_c_11[var0]];
         } else {
            int var5 = c_c_11[var0 + 1] * 3;
            var12 = String.valueOf(f_c_7[var5]) + '-' + f_c_7[var5 + 1] + '-' + f_c_7[var5 + 2];
         }

         if (c_c_11[var0 + 2] > 1) {
            char var14 = '\u0000';
            var14 = (char)(65 + c_c_11[var0 + 3]);
            String var13 = var12 + ' ';
            var12 = var13 + var14;
            a(var2, var3 + 42, var3 + 123, var11 + 8);
         }

         a(var12, var3 + 88, var11 + 10, 3);
         c_c_11[var0 + 4] = (short)var3;
         var11 += 22;
      }

      if (av != 0) {
         b(0, 62, 91, 0, false);
         b(1, 290, 91, 0, true);
         a(11, 176, 123, 356, 1);
      }

      a_c_4.drawImage(l14, 173, 156, 20);
      e(0);
      d();
   }

   private static final void aJ() {
      if (T == 62) {
         c(true);
      }

      c_c_11 = a_c_2[26];
      k(90);
      n_c_3 = 3;
   }

   private static final void aK() {
      p();
      d(true);
      if ((av & -2) != 0) {
         j(0, 6715272);
         k(127, al);
      }

      a((String[]) null);
      d();
   }

   private static final void aL() {
      if (ak == -1) {
         c(true);
      }

      if (a_c_5 && b_c_4 != 2) {
         c_c_11 = a_c_2[28];
      } else {
         c_c_11 = a_c_2[27];
      }

      b(63, a_c_5 && b_c_4 == 0);
      m(63, m_c_3);
      k(90);
      n_c_3 = -1;
   }

   private static final void aM() {
      p();
      if (b_c_3 != null && ak == 0 && c_c_11[R] == 0) {
         try {
            a.c();
            a_c_3.platformRequest(b_c_3);
         } catch (Throwable var0) {
         }

         a_6(65);
      } else {
         d(true);
      }

      if ((av & -2) != 0) {
         j(0, 6715272);
         k(l_c_3, al);
         D();
         E();
      }

      a((String[]) null);
      d();
   }

   private static final void aN() {
      if (ak == -1) {
         if (a_c_17 != 128 && (f.d_c_1 & 2) == 0) {
            if ((f.d_c_1 & 3) == i_c_3) {
               a.a(12);
            } else {
               a.a(13);
            }
         }

         c(true);
         o_c_3 = 301;
         n_c_3 = -1;
      } else {
         o_c_3 = -1;
         n_c_3 = 3;
      }
   }

   private static final void aO() {
      p();
      if (ak == 0) {
         a_6(52);
      } else if (ak == 1) {
         a_6(-1);
      }

      if (av != 0) {
         j(0, 6715272);
         k(271, al);
         D();
         E();
         h(555);
         int var0 = 105;

         for (byte var1 = 0; var1 < 18; var1 += 3) {
            int var2 = f.b_c_1[var1];
            int var3 = f.b_c_1[var1 + 1];
            String var4;
            if (var1 != 0) {
               var4 = "";
            } else {
               if (var2 == 0 && var3 == 0) {
                  var2 = 50;
                  var3 = 50;
               } else {
                  var2 = var2 * 100 / (var2 + var3);
                  var3 = 100 - var2;
               }

               var4 = " %";
            }

            a_c_4.setColor(inf_1);
            a_c_4.fillRect(0, var0, 60, 20);
            a_c_4.setColor(inf_2);
            a_c_4.fillRect(60, var0, 232, 20);
            a_c_4.setColor(inf_1);
            a_c_4.fillRect(292, var0, 60, 20);
            var0 += 10;
            a(a_c_13[f.b_c_1[var1 + 2]], 176, var0, 3);
            a(var2 + var4, 40, var0, 3);
            a(var3 + var4, 312, var0, 3);
            var0 += 12;
         }

         h(555);
      }

      d();
   }

   private static final void aP() {
      p();
      if (ak == 1) {
         a_6(-1);
      } else {
         if ((c_c_1[4] & 513) != 0 && ag > 0) {
            ah = --ag + 9;
         } else if ((c_c_1[4] & 32770) != 0 && ah < f.c_c[0] + f.c_c[1]) {
            ah = ++ag + 9;
         }

         if (av != 0) {
            j(0, 6715272);
            k(165, al);
            D();
            E();
            int var0 = ag;
            if (f.a_c_4[var0] != null) {
               h(105);
               int var5 = 108;

               do {
                  int var2 = f.a_c_5[var0 << 1] & 255;
                  byte var3 = f.a_c_5[(var0 << 1) + 1];
                  a_c_4.setColor(inf_1);
                  a_c_4.fillRect(0, var5, 180, 40);
                  a_c_4.setColor(inf_2);
                  a_c_4.fillRect(180, var5, 172, 40);
                  a_c_4.drawImage(a_c_7[var3], 22, var5 + 4, 20);
                  String var4 = f.a_c_4[var0].a_c_4;
                  if (var3 != f.a_c_4[var0].a_c) {
                     var4 = var4 + " ( " + a_c_13[166] + " )";
                  }

                  a(var4, 60, var5 + 20, 6);
                  String var6;
                  if (var2 >= 128) {
                     var6 = var2 - 128 + " ' +";
                  } else {
                     var6 = var2 + " '";
                  }

                  a(var6, 266, var5 + 20, 3);
                  var5 += 40;
                  a_c_4.setColor(2236962);
                  a_c_4.fillRect(0, var5, 352, 1);
                  var5++;
                  var0++;
               } while (var0 < f.a_c_4.length && f.a_c_4[var0] != null && var0 < ag + 9);

               h(var5 - 1);
               a(f.c_c[0] + f.c_c[1], 348, 92, var5 - 1 + 3 + 2, 8);
            }
         }

         d();
      }
   }

   private static final void aQ() {
      if (ak == -1) {
         c(true);
      }

      if (a_c_5 && b_c_4 != 2) {
         c_c_11 = a_c_2[29];
      } else if (a_c_17 == 2) {
         c_c_11 = a_c_2[30];
         l(72, 44);
      } else if (a_c_17 == 128) {
         c_c_11 = a_c_2[31];
         l(72, 13);
      } else if (a_c_17 == 4096) {
         if ((f.d_c_1 & 1) == i_c_3) {
            c_c_11 = a_c_2[56];
         } else {
            c_c_11 = a_c_2[55];
         }
      } else {
         c_c_11 = a_c_2[29];
         if ((a_c_17 & 12032) != 0) {
            c_c_11[0] = 78;
            if ((a_c_17 & 10752) != 0) {
               m(78, 96);
            } else {
               m(78, 258);
            }

            if (F < G - 1) {
               l(78, 39);
            } else {
               l(78, 55);
            }
         } else {
            c_c_11[0] = 71;
            l(71, 7);
         }
      }

      k(90);
      o_c_3 = 301;
      n_c_3 = -1;
   }

   private static final void aR() {
      p();
      if (b_c_3 != null && ak == 0 && c_c_11[R] == 0) {
         try {
            a.c();
            a_c_3.platformRequest(b_c_3);
         } catch (Throwable var0) {
         }

         a_6(65);
      } else {
         d(true);
      }

      if ((av & -2) != 0) {
         j(0, 6715272);
         k(273, al);
         D();
         E();
      }

      a((String[]) null);
      d();
   }

   private static final void aS() {
      a.a(14);
      o_c_3 = 301;
      n_c_3 = -1;
      X = 0;
      if (a_c_17 == 4096) {
         d(81, 2);
         f_c_6 = a_c_13[112];
      } else {
         d(ao, 2);
         e(true);
         if (!f_c_3) {
            f_c_6 = a_c_13[80] + '|' + a_c_13[ao];
         } else if (!e_c_7) {
            f_c_6 = a_c_13[76];
         } else {
            f_c_6 = a_c_13[75];
         }
      }

      f();
      k();
   }

   private static final void aT() {
      p();
      if (ak == 0) {
         if (f_c_4 > 0) {
            f_c_4 = 0;
            ak = -1;
         } else if (d_c_3 != null && X == 0) {
            X++;
            ak = -1;
         } else {
            a_6(-1);
         }
      }

      if (av != 0) {
         j(0, 6715272);
      }

      a_1(0, 208, 6);
      if (A != null) {
         a_c_4.drawImage(A, 176, 208, 3);
      }

      if (f_c_4 > 0) {
         a(d_c_5, l_c_2);
         a(208, false);
         a(a_c_14, c_c_10);
      } else if (X == 0) {
         a(f_c_6, '|', 176, 208, 3, -1);
      } else if (d_c_3 != null) {
         a(d_c_5, l_c_2);
         a(a_c_13[5], 176, 198, 33);
         a(a_c_14, c_c_10);
         a(d_c_3, '|', 176, 202, 17, -1);
      }

      d();
   }

   private static final void aU() {
      f();
      a.a(14);
      o_c_3 = 301;
      n_c_3 = -1;
      X = 0;
      k();
   }

   private static final void aV() {
      p();
      if (ak == 0) {
         a_6(-1);
      }

      if (av != 0) {
         j(0, 6715272);
         a_1(0, 208, 6);
         a(d_c_5, l_c_2);
         a(a_c_13[5], 176, 198, 33);
         a(a_c_14, c_c_10);
         a(d_c_3, '|', 176, 202, 17, -1);
      }

      d();
   }

   private static final void aW() {
      w();
      if ((a_c_17 & 10752) != 0) {
         ao = 96;
      } else {
         ao = 258;
      }

      label33: {
         if (a_c_17 == 1024 && !d_c_8) {
            c_c_11 = a_c_2[42];
         } else {
            c_c_11 = a_c_2[41];
            if ((a_c_17 & 10752) != 0) {
               if ((f_c_2 & 1) != 0) {
                  l(76, 38);
               } else if ((f_c_2 & 16) != 0) {
                  l(76, 39);
               } else {
                  l(76, 36);
               }

               m(76, 93);
               break label33;
            }
         }

         m(76, 259);
         l(76, 37);
      }

      k(90);
      n_c_3 = -1;
      k();
   }

   private static final void aX() {
      p();
      d(true);
      if ((av & -2) != 0) {
         j(0, 6715272);
         k(ao, al);
      }

      a((String[]) null);
      d();
   }

   private static final void aY() {
      if (av != 0) {
         j(0, 6715272);
         a_1(0, 208, 6);
         a(a_c_13[98], 176, 208, 3);
      }

      if (an != 0) {
         an--;
      } else {
         a_6(-1);
      }
   }

   private static final void aZ() {
      c_c_11 = a_c_2[50];
      k(90);
      n_c_3 = 3;
   }

   private static final void ba() {
      p();
      d(true);
      if ((av & -2) != 0) {
         j(0, 6715272);
         k(269, al);
         A();
      }

      a((String[]) null);
      d();
   }

   private static final void bb() {
      p();
      if (ak == 1) {
         a_6(-1);
      } else if (a_1(20)) {
         s();
      } else {
         if (av != 0) {
            j(0, 6715272);
            k(141, al);
            d(1, 0, 54, 310, 0, false);
            a(a_c_13[l_c[X]], 176, 64, 3);
            a(R, 38, 303, 62);
            a_1(176, 80, 17);
            a_c_4.drawImage(A, 176, 189, 3);
            a_c_4.setColor(13421772);
            a_c_4.fillRect(0, 306, 352, 31);
            a(306, 333, (byte)0);
            int var0 = 35;
            int var3 = 307;

            for (int var1 = 0; var1 < 20; var1++) {
               if (var1 < 16) {
                  obt = (c_c_5 & 1 << var1) != 0;
               } else {
                  obt = (w_c_3 & 1 << var1 - 16) != 0;
               }

               int var2;
               if (X == var1) {
                  a_c_4.setColor(10031377);
                  var2 = 15636753;
               } else if (obt) {
                  a_c_4.setColor(4500189);
                  var2 = 30651;
               } else {
                  a_c_4.setColor(8952200);
                  var2 = 7829367;
               }

               if (var1 == 16) {
                  var0 = 35;
                  var3 += 14;
               }

               a_c_4.drawRect(var0, var3, 11, 11);
               a_c_4.setColor(var2);
               a_c_4.fillRect(var0 + 1, var3 + 1, 10, 10);
               var0 += 18;
            }
         }

         d();
      }
   }

   private static final void bc() {
      c_c_11 = a_c_2[16];
      l(12, 60);
      ap = b(a_c_13[332]) + 10;
      k(-1);
      n_c_3 = 3;
   }

   private static final void bd() {
      p();
      d(true);
      if ((av & -2) != 0) {
         j(0, 6715272);
         k(123, al);
         a(a_c_13[332], 93);
      }

      a((String[]) null);
      d();
   }

   private static final void be() {
      w_c_3 = 0;
      c_c_5 = 0;
      w_c_1 = 0;
      a_c_11 = 0;
      e_c_2 = 0;
      if (b_c_2[2] == 3) {
         b_c_2[2] = 0;
      }

      b_c_2[3] = 6;
      b(86, true);
      b(90, true);
      d_c_2 &= -17;
      byte[] var0 = a_2(true);
      a("fgc", var0, 25);
      var0 = a_2(false);
      a("fkc", var0, 25);
      g(true);
      u();
      an = 24;
      b_1();
   }

   private static final void bf() {
      if (av != 0) {
         j(0, 6715272);
         a_1(0, 208, 6);
         a(a_c_13[97], '|', 176, 208, 3, -1);
      }

      if (an != 0) {
         an--;
      } else {
         a_6(-1);
      }
   }

   private static final void bg() {
      c_c_11 = a_c_2[0];
      k(90);
      if ((R = V = b_c_2[4]) >= ah) {
         ag = R - 12 + 1;
         ah = R + 1;
      }

      n_c_3 = 3;
   }

   private static final void bh() {
      p();
      d(true);
      if ((av & -2) != 0) {
         j(0, 6715272);
         k(241, al);
         A();
      }

      a((String[]) null);
      d();
   }

   private static final void bi() {
      c_c_11 = a_c_2[43];
      a(49, (byte)16, 41);
      k(90);
      if (R < P) {
         ap = b(f_c_6 = a_c_13[i_c_1[16 + (R << 1)]]) + 10;
      }

      n_c_3 = 3;
   }

   private static final void bj() {
      p();
      d(true);
      if ((c_c_1[4] & 33283) != 0 && R < P) {
         ap = b(f_c_6 = a_c_13[i_c_1[16 + (R << 1)]]) + 10;
         av |= 32;
      }

      if ((av & -2) != 0) {
         j(0, 6715272);
         k(10, al);
         A();
         if (R < P) {
            a_c_4.drawRegion(kbg, 0, 0, 352, ap, 0, 0, 200, 20);
            a(200, 200 + ap, (byte)0);
            a(f_c_6, '|', 176, 200 + (ap >> 1), 3, -1);
         }
      }

      a((String[]) null);
      d();
   }

   private static final void bk() {
      if (f.w_c_2 != -1) {
         if (a_c_17 == 32) {
            R = f.N;
         } else {
            R = f.f_c_7.c_c;
         }

         c(true);
      } else {
         R = 0;
         r();
      }

      o_c_3 = 301;
      n_c_3 = 3;
      ag = 0;
      ah = 14;
      ai = 14483473;
      h_c_4 = false;
   }

   private static final void bl() {
      p();
      if ((c_c_1[4] & 64) != 0) {
         if (f.w_c_2 == -1) {
            n();
         }

         a_6(-1);
      } else {
         label80:
         if ((c_c_1[4] & 4144) != 0) {
            if (a_c_17 == 32) {
               ai = 8960972;
               if (f.w_c_2 == -1) {
                  if (R >= 11) {
                     if (R == 11) {
                        aj = 0;
                     } else {
                        aj = 10;
                     }

                     c(aj, R);
                     f.N = aj;
                  } else {
                     f.N = R;
                  }

                  a_6(13);
                  break label80;
               }

               if (R >= 11) {
                  if (R == 11) {
                     aj = 0;
                  } else {
                     aj = 10;
                  }

                  c var0 = a_c_19[aj + Z];
                  c var1 = a_c_19[R + Z];
                  var0.a_c_3 = var1;
                  f.a_1(var0);
                  f.N = aj;
               } else {
                  f.N = R;
               }

               f.f_c_7.a_c_5 = true;
               f.h_c_6 = true;
               (f.f_c_7 = f.b_c_6[f.N]).a_c_5 = false;
            } else {
               if (R == 0 || R >= 11 || a_c_19[R + Z].a_c_5) {
                  break label80;
               }

               ai = 8960972;
               if (R != f.f_c_7.d_c) {
                  if (f.w_c_2 == 10) {
                     f.c(a_c_19[R + Z]);
                  } else if (f.w_c_2 == 6) {
                     f.d(a_c_19[R + Z]);
                  } else if (f.w_c_2 == 14) {
                     f.e(a_c_19[R + Z]);
                  }

                  f.c(true);
               }
            }

            a_6(-1);
         }

         C();
         if (a_c_17 != 32) {
            if (R != 0 && R < 11) {
               o_c_3 = 301;
            } else {
               o_c_3 = -1;
            }
         }

         if (av != 0) {
            j(0, 6715272);
            k(339, am);
         }

         b((byte)1);
         b(i_c_3, 53, 68, 1 << R, false);
         d();
      }
   }

   private static final void bm() {
      c(true);
      o_c_3 = 301;
      n_c_3 = -1;
      f.A();
      aq = -1;
      d_c_2 &= -17;
      f();
   }

   private static final void bn() {
      p();
      if (ak == 0) {
         if (f.B_c_1 >= f.a_c_2 - 1) {
            a(true);
            f(false);
            a_6(73);
            if (f.M > z_c_2[14]) {
               l(U);
               l(57);
               U = 71;
            }

            z_c_2 = null;
         } else {
            a_6(-1);
         }
      }

      if (av != 0) {
         j(0, 6715272);
         k(17, al);
         int var0 = 16 + d_c_7 * 3;
         d(1, 0, 60, 305, 0, false);
         a(a_c_13[152], 20, 70, 6);
         a(Integer.toString(f.B_c_1 + 1) + '/' + Integer.toString(f.a_c_2), 170, 70, 10);
         a_c_4.drawRegion(kbg, 0, 0, 352, var0, 0, 0, 95, 20);
         a(95, var0 + 95, (byte)0);
         a(a_c_13[23], 20, 99, 20);
         a(Integer.toString(f.D_c_1 >> 8) + a_c_13[25], 170, 99, 20);
         a(Integer.toString(f.C_c_1), 285, 99, 24);
         int var1 = 99 + d_c_7 + 4;
         a(a_c_13[15], 20, var1, 20);
         a(Integer.toString(90 - f.F * 90 / 64) + '°', 170, var1, 20);
         a(Integer.toString(f.E), 285, var1, 24);
         var1 += d_c_7 + 4;
         a(a_c_13[45], 20, var1, 20);
         a(f.a_1(), 170, var1, 20);
         a(Integer.toString(f.G), 285, var1, 24);
         var1 = var0 + 108;
         d(0, 352, var1, 305, 0, true);
         a(a_c_13[32], 60, var1 + 10, 6);
         a(Integer.toString(f.I), 285, var1 + 10, 10);
         a(' ' + a_c_13[27], 285, var1 + 10, 6);
         var1 += 35;
         var0 = 20 + (d_c_7 << 2);
         a_c_4.drawRegion(kbg, 0, 0, 352, var0, 0, 0, var1, 20);
         a(var1, var1 + var0, (byte)0);
         var1 += 4;
         a(a_c_13[35], 20, var1, 20);
         a('#' + Integer.toString(f.H), 170, var1, 20);
         a("/ " + Integer.toString(f.H), 245, var1, 20);
         a(Integer.toString(f.J), 285, var1, 24);
         var1 += 4 + d_c_7;
         byte var2;
         byte var3;
         String var5;
         if (f.c_c_2[f.B_c_1][3] == 1 && f.c_c_2[f.B_c_1][2] == 1) {
            var2 = 38;
            var3 = 38;
            var5 = "x 1.0";
         } else if (f.c_c_2[f.B_c_1][3] == 1 && f.c_c_2[f.B_c_1][2] == 0) {
            var2 = 38;
            var3 = 39;
            var5 = "x 0.7";
         } else if (f.c_c_2[f.B_c_1][3] == 0 && f.c_c_2[f.B_c_1][2] == 1) {
            var2 = 39;
            var3 = 38;
            var5 = "x 0.5";
         } else {
            var2 = 39;
            var3 = 39;
            var5 = "x 0.3";
         }

         a(a_c_13[51], 20, var1, 20);
         a(a_c_13[var2], 170, var1, 20);
         var1 += d_c_7 + 4 >> 1;
         a(var5, 245, var1, 20);
         a(Integer.toString(f.K), 285, var1, 24);
         var1 += d_c_7 + 4 >> 1;
         a(a_c_13[36], 20, var1, 20);
         a(a_c_13[var3], 170, var1, 20);
         var1 += 4 + d_c_7;
         String var6;
         switch (b_c_2[2]) {
            case 0:
               var6 = "x 0.8";
               break;
            case 1:
               var6 = "x 1.0";
               break;
            case 2:
               var6 = "x 1.2";
               break;
            default:
               var6 = "x 1.4";
         }

         a(a_c_13[18], 20, var1, 20);
         a(a_c_13[19 + b_c_2[2]], 170, var1, 20);
         a(var6, 245, var1, 20);
         a(Integer.toString(f.L), 285, var1, 24);
         var1 += d_c_7 + 17;
         d(0, 352, var1, 305, 0, true);
         a(a_c_13[33], 60, var1 + 10, 6);
         a(Integer.toString(f.L), 285, var1 + 10, 10);
         a(' ' + a_c_13[27], 285, var1 + 10, 6);
         var1 += 32;
         d(1, 352, var1, 305, 0, true);
         var1 += 10;
         a(a_c_13[34], 60, var1, 6);
         a(Integer.toString(f.M), 285, var1, 10);
         a(' ' + a_c_13[27], 285, var1, 6);
      }

      d();
   }

   private static final void bo() {
      a(true);
      o_c_3 = 301;
      n_c_3 = -1;
      aq = -1;
      k();
   }

   private static final void bp() {
      p();
      if (ak == 0) {
         if (f.c_c[i_c_3] == 0) {
            a_6(72);
         } else {
            a_6(74);
            f(true);
            if (f.A_c_1 < z_c_2[14]) {
               l(U);
               l(57);
               U = 71;
            }

            z_c_2 = null;
         }
      }

      if (av != 0) {
         j(0, 6715272);
         a_1(0, 208, 6);
         k(154, al);
         if (f.c_c[i_c_3] == 0) {
            a(d_c_5, l_c_2);
            a(a_c_13[13], 176, 203, 33);
            a(a_c_14, c_c_10);
            a(a_c_13[11], '|', 176, 207, 17, -1);
         } else {
            a(d_c_5, l_c_2);
            a(a_c_13[437], 176, 203, 33);
            a(a_c_14, c_c_10);
            a(f.a_1(), 176, 207, 17);
         }
      }

      d();
   }

   private static final void bq() {
      int var0;
      if (a_c_17 == 64) {
         f(true);
         var0 = f.A_c_1;
      } else {
         f(false);
         var0 = f.M;
      }

      byte var1;
      for (var1 = 9; var1 >= 0; var1 -= 3) {
         int var2 = z_c_2[var1 + 2];
         if (a_c_17 == 64 && var0 > var2 || a_c_17 == 32 && var0 < var2) {
            break;
         }

         z_c_2[var1 + 3] = z_c_2[var1];
         z_c_2[var1 + 3 + 1] = z_c_2[var1 + 1];
         z_c_2[var1 + 3 + 2] = var2;
      }

      z_c_2[var1 + 3] = 5;
      z_c_2[var1 + 3 + 1] = a_c_18[i_c_3][0];
      z_c_2[var1 + 3 + 2] = var0;
      aq = (var1 + 3) / 3;
      byte[] var7 = new byte[25];
      byte var3 = 0;

      for (int var4 = 0; var4 < 15; var3 += 5) {
         var7[var3] = (byte)z_c_2[var4++];
         var7[var3 + 1] = (byte)(z_c_2[var4] >> 8);
         var7[var3 + 2] = (byte)z_c_2[var4++];
         var7[var3 + 3] = (byte)(z_c_2[var4] >> 8);
         var7[var3 + 4] = (byte)z_c_2[var4++];
      }

      if (a_c_17 == 64) {
         a("fgc", var7, 25);
         V = 154;
      } else {
         a("fkc", var7, 25);
         V = 28;
      }

      z_c_2 = null;
      o_c_3 = 301;
      n_c_3 = -1;
      k();
   }

   private static final void br() {
      p();
      if (ak == 0) {
         a_6(-1);
      }

      if (av != 0) {
         j(0, 6715272);
         k(V, al);
         a_1(0, 208, 6);
         a(d_c_5, l_c_2);
         a(a_c_13[81], 176, 203, 33);
         a(a_c_14, c_c_10);
         String var0 = a_c_13[26] + '|';
         if (a_c_17 == 64) {
            var0 = var0 + f.a_1();
         } else {
            var0 = var0 + Integer.toString(f.M) + ' ' + a_c_13[27];
         }

         a(var0, '|', 176, 207, 17, -1);
      }

      d();
   }

   private static final void bs() {
      c_c_11 = a_c_2[44];
      if (a_c_17 == 32) {
         l(73, 13);
         c_c_11[2] = 89;
         V = 152;
      } else {
         l(73, 44);
         c_c_11[2] = 90;
         V = 154;
      }

      k(90);
      n_c_3 = -1;
   }

   private static final void bt() {
      p();
      d(true);
      if ((av & -2) != 0) {
         j(0, 6715272);
         k(V, al);
      }

      a((String[]) null);
      d();
   }

   private static final void bu() {
      if (h_c_2 == 74) {
         V = 154;
         f(true);
      } else {
         V = 30;
         f(false);
      }

      if (T != 58 && T != 72) {
         o_c_3 = 301;
         n_c_3 = -1;
      } else {
         aq = -1;
         o_c_3 = -1;
         n_c_3 = 3;
      }

      a(l.a(118, 48, false));
      a_1(0, 42725);
      c();
   }

   private static final void bv() {
      p();
      if (ak == 0) {
         a_6(72);
      } else if (ak == 1) {
         a_6(-1);
      } else {
         if (av != 0) {
            j(0, 6715272);
            k(V, al);
            int var0 = 90;
            h(87);

            for (int var1 = 0; var1 < 5; var1++) {
               int var2 = var1 * 3;
               int var3;
               String var7;
               if ((var3 = z_c_2[var2]) == 5) {
                  var7 = a_c_13[46];
               } else if (h_c_2 == 74) {
                  var7 = b_c_1[var3];
               } else {
                  var7 = c_c[var3];
               }

               String var4;
               if (h_c_2 == 74) {
                  var4 = f.a_1(z_c_2[var2 + 2]);
               } else {
                  var4 = Integer.toString(z_c_2[var2 + 2]) + ' ' + a_c_13[27];
               }

               int var5;
               int var6;
               if (var1 == aq) {
                  var5 = inf_1;
                  var6 = inf_2;
               } else {
                  var5 = inf_1;
                  var6 = inf_2;
               }

               var0 = a(var0, var1 + 1, a_c_9[z_c_2[var2 + 1]] & 255, var7, var4, var5, var6);
            }

            h(var0 - 1);
         }

         d();
      }
   }

   private static final void bw() {
      c_c_11 = a_c_2[16];
      if (a_c_17 == 32) {
         l(12, 13);
      } else {
         l(12, 44);
      }

      ap = b(a_c_13[42]) + 10;
      k(-1);
      Q = Q + (ap + 8 >> 1);
      n_c_3 = 3;
   }

   private static final void bx() {
      p();
      d(true);
      if ((av & -2) != 0) {
         f.v();
         i(43);
         a(a_c_13[42], Q - ap - 5);
      }

      a((String[]) null);
      d();
   }

   private static final void by() {
      if (a_c_16 == 0L) {
         bV();
      }

      aj = 0;
      a_c_19 = null;
      g_c_4 = null;
      if ((d_c_2 & 32) != 0) {
         c_c_11 = a_c_2[52];
      } else {
         F = 0;
         A_c_2 = new int[16];
         i_c_4 = new String[16];
         c_c_11 = a_c_2[51];
      }

      k(90);
      n_c_3 = 3;
   }

   private static final void bz() {
      p();
      d(true);
      if (ak == 0 && c_c_11[R] != 95) {
         a(l.a(116, 48, false));
         if (c_c_11[R] == 93) {
            if (R == 3) {
               d_c_10 = 540;
            } else {
               a_1(3242, 219);
               int var0 = 75 + R * 48;

               for (int var1 = 0; var1 < 16; var1++) {
                  A_c_2[var1] = (a_c_9[var0++] & 255) << 16 | (a_c_9[var0++] & 255) << 8 | a_c_9[var0++] & 255;
               }

               d_c_10 = 0;
            }
         }

         a_1(3461, 56);
         a_c_20 = new char[56];

         for (int var4 = 0; var4 < 56; var4++) {
            a_c_20[var4] = (char)(a_c_9[var4] & 255);
         }

         b();
         e_c_8 = d_c_10;
         a(false, false);
         d_c_9[0] = a_3(0);
      }

      if ((av & -2) != 0) {
         j(0, 6715272);
         if ((d_c_2 & 32) != 0) {
            k(155, al);
         } else {
            k(323, al);
         }
      }

      a((String[]) null);
      d();
   }

   private static final void bA() {
      ah = (ag = (R = aj) - 7) + 14;
      if (ag < 0) {
         ag = 0;
         ah = 14;
      } else if (ah > 16) {
         ah = 16;
         ag = 2;
      }

      ai = 14483473;
      h_c_4 = false;
      o_c_3 = 301;
      n_c_3 = 3;
   }

   private static final void bB() {
      p();
      if ((c_c_1[4] & 64) != 0) {
         a_6(-1);
      } else if ((c_c_1[4] & 32) != 0) {
         d_c_10 = e_c_8;

         for (int var0 = 0; var0 < 16; var0++) {
            byte[] var1 = a_c_19[Z + var0].a_c_1;
            int var2 = 0;

            for (int var3 = 0; var3 < 6; var3++) {
               var2 |= (var1[var3] & 15) << (var3 << 2);
            }

            A_c_2[var0] = var2;
            i_c_4[var0] = a_c_19[Z + var0].a_c_4;
         }

         a(l.a(116, 48, false));
         a_1(3242, 219);
         c();
         int var6 = 0;
         int var7 = 0;

         for (int var8 = 0; 5 != var8; var8++) {
            byte var9 = 0;

            for (int var4 = 0; 16 != var4; var4++) {
               var9 += a_c_19[Z + var4].a_c_1[var8];
            }

            int var10 = 0;

            for (int var5 = var6 + 15; var5 != var6; var6++) {
               if ((a_c_9[var6] & 255) <= var9) {
                  var10++;
               }
            }

            var7 |= var10 << (var8 << 2);
         }

         a_c_18[i_c_3][3] = var7;
         b();
         t();
         a_6(-1);
         l(U);
         U = 57;
      } else if ((c_c_1[4] & 4112) != 0) {
         aj = R;
         a_6(80);
      } else {
         C();
      }

      if (av != 0) {
         j(0, 6715272);
         k(155, am);
      }

      b((byte)4);
      b(i_c_3, 53, 68, 1 << R, false);
      d();
   }

   private static final void bC() {
      R = 0;
      ai = 8960972;
      if (r_c_3 == null) {
         V = 0;
         f_c_8 = 0;
         f_c_6 = a_c_19[aj].a_c_4;
         r_c_3 = new byte[6];
         System.arraycopy(a_c_19[aj].a_c_1, 0, r_c_3, 0, 6);

         for (int var0 = 0; var0 < 6; var0++) {
            byte var1 = r_c_3[var0];
            b_c_2[24 + (var0 << 1)] = var1;
            f_c_8 = (short)(f_c_8 + var1);
            if (var1 + e_c_8 < 15) {
               b_c_2[24 + (var0 << 1) + 1] = var1 + e_c_8 + 1;
            } else {
               b_c_2[24 + (var0 << 1) + 1] = 16;
            }
         }
      }

      c_c_11 = a_c_2[53];
      k(190);
      o_c_3 = -1;
      n_c_3 = 3;
   }

   private static final void bD() {
      p();
      if (c_c_11[R] == 103 && ak == 0) {
         V = f_c_8;

         for (int var3 = 0; var3 < 6; var3++) {
            b_c_2[24 + (var3 << 1)] = 0;
            r_c_3[var3] = 0;
            if (e_c_8 + V < 15) {
               b_c_2[24 + (var3 << 1) + 1] = e_c_8 + V + 1;
            } else {
               b_c_2[24 + (var3 << 1) + 1] = 16;
            }
         }

         ak = -1;
      } else {
         if (ak == 0 && c_c_11[R] == 104) {
            e_c_8 = (short)(e_c_8 + V);
            V = 0;
            System.arraycopy(r_c_3, 0, a_c_19[aj].a_c_1, 0, 6);
            a_c_19[aj].a_c_4 = f_c_6;
         }

         d(true);
         if (c_c_11[R] >= 96 && c_c_11[R] <= 101 && (c_c_1[4] & 10252) != 0) {
            r_c_3[R] = (byte)b_c_2[24 + (R << 1)];
            int var0 = 0;

            for (int var1 = 0; var1 < 6; var1++) {
               var0 += r_c_3[var1];
            }

            V = f_c_8 - var0;

            for (int var4 = 0; var4 < 6; var4++) {
               if ((var0 = b_c_2[24 + (var4 << 1)]) + e_c_8 + V < 15) {
                  b_c_2[24 + (var4 << 1) + 1] = var0 + e_c_8 + V + 1;
               } else {
                  b_c_2[24 + (var4 << 1) + 1] = 16;
               }
            }
         }
      }

      if (av != 0) {
         j(0, 6715272);
         k(117, am);
         b(40, 18, 42, false);
         a(f_c_6, 20, 49, 6);
         a(String.valueOf(e_c_8 + V) + ' ' + a_c_13[27], 315, 49, 10);
         a(a_c_19[aj].a_c_1, r_c_3, 1, c_c_11[R] == 101);
      }

      a((String[]) null);
      d();
   }

   private static final void bE() {
      R = 0;
      o_c_3 = 301;
      n_c_3 = 3;
      int var0;
      char[] var1 = new char[var0 = f_c_6.length()];
      f_c_6.getChars(0, var0, var1, 0);
      q_c_3 = new byte[12];

      for (int var2 = 0; var2 < 12 && var2 < var0; var2++) {
         int var3 = 0;

         while (a_c_20[var3++] != var1[var2]) {
         }

         q_c_3[var2] = (byte)(var3 - 1);
      }
   }

   private static final void bF() {
      p();
      if (ak != -1) {
         a_6(-1);
         if (ak == 0) {
            String var4 = "";

            for (int var5 = 0; var5 < 12; var5++) {
               var4 = var4 + a_c_20[q_c_3[var5]];
            }

            String var6;
            if ((var6 = var4.trim()).length() > 0) {
               f_c_6 = var6;
            }
         }
      } else {
         if ((c_c_1[4] & 8200) != 0) {
            R = (R + 1) % 12;
         } else if ((c_c_1[4] & 2052) != 0) {
            if (R == 0) {
               R = 12;
            }

            R--;
         } else if ((c_c_1[4] & 33283) != 0) {
            int var0 = q_c_3[R];
            if ((c_c_1[4] & 32770) != 0) {
               var0 = (var0 + 1) % 56;
            } else {
               if (var0 == 0) {
                  var0 = 56;
               }

               var0--;
            }

            q_c_3[R] = (byte)var0;
         }

         if ((av & -2) != 0) {
            j(0, 6715272);
            k(116, am);
         }

         if (av != 0) {
            a_c_4.drawRegion(kbg, 0, 0, 352, 65, 0, 0, 176, 20);
            a(176, 241, (byte)3);
            a_c_4.setColor(10066329);
            a(b_c_10, d_c_6);
            int var3 = 99;

            for (int var1 = 0; var1 < 12; var1++) {
               a(String.valueOf(a_c_20[q_c_3[var1]]), var3 + 5, 213, 33);
               a_c_4.fillRect(var3, 215, 11, 2);
               if (R == var1) {
                  a_c_4.drawRegion(p, 0, 0, 10, 6, 1, var3 + -1, 182, 20);
                  a_c_4.drawImage(p, var3 + -1, 219, 20);
               }

               var3 += 13;
            }

            a(a_c_14, c_c_10);
         }

         d();
      }
   }

   private static final void bG() {
      X = F / 8;
      c_c_11 = a_c_2[54];
      k(90);
      if (g_c_4 == null) {
         a(l.a(118, 48, false));
         a_1(0, 42725);
         c();
         g_c_4 = new String[32];
         int var0 = 32;

         while (var0-- > 0) {
            int var1 = s_c_2[var0];

            try {
               var1 += 149;
               int var2 = ((a_c_9[var1] & 255) << 8 | a_c_9[var1 + 1] & 255) + 2;
               String var5 = DataInputStream.readUTF(new DataInputStream(new ByteArrayInputStream(a_c_9, var1, var2)));
               g_c_4[var0] = var5;
            } catch (Throwable var3) {
            }
         }
      }

      b();
      f_c_5 = new String[8];
      f(8, 106);
      n_c_3 = 3;
   }

   private static final void bH() {
      p();
      if (a_1(4)) {
         f(8, 106);
      } else {
         d(true);
         if (ak == 0) {
            b_c_2[2] = X;
            j_c_3 = 1 - i_c_3;
            int var0 = (X << 3) + R;
            w_c_2[j_c_3] = var0;
            a(l.a(118, 48, false));
            a_1(0, 42725);
            c();
            e(j_c_3, s_c_2[var0]);
            b();
            c_6(j_c_3);
         }
      }

      if (av != 0) {
         j(0, 6715272);
         k(115, al);
         d(1, 0, 42, 310, 0, false);
         a(a_c_13[105 + X], 176, 52, 3);
         a(R, 115, 226, 50);
      }

      a(f_c_5);
      d();
   }

   private static final void bI() {
      if (a_c_16 == 0L) {
         bV();
      }

      f.a_c_4 = null;
      f.a_c_5 = null;
      f.a_c_6 = null;
      f.c_c_4 = null;
      e_c_3 = null;
      n();
      X = (F = e_c_2) / 5;
      c_c_11 = a_c_2[58];
      k(90);
      if (g_c_4 == null) {
         g_c_4 = new String[20];
         int var0 = 20;

         while (var0-- > 0) {
            g_c_4[var0] = a_c_13[278] + " " + (var0 + 1);
         }
      }

      f_c_5 = new String[20];
      f(5, 111);
      n_c_3 = 3;
   }

   private static final void bJ() {
      p();
      if (a_1(4)) {
         f(5, 111);
      } else {
         d(true);
         if (ak == 0) {
            int var0;
            b_c_9 = var0 = R + X * 5;
            a(l.a(116, 48, false));
            byte[] var1 = a(3517, 198);
            b();

            int var8;
            for (var8 = 0; 0 != var0; var0--) {
               var8 += 7;
               var8 += var1[var8] << 1;
               var8++;
            }

            a(l.a(118, 48, false));
            a_1(0, 42725);
            c();
            e(0, (var1[var8++] & 255) << 8 | var1[var8++] & 255);
            w_c_2[0] = a_c_18[0][1];
            c_6(0);
            e(1, (var1[var8++] & 255) << 8 | var1[var8++] & 255);
            w_c_2[1] = a_c_18[1][1];
            c_6(1);
            r();
            y_c_2[0] = 0;
            y_c_2[1] = 1;
            f.a_c_4 = new c[5];
            f.a_c_5 = new byte[10];
            f.c_c[0] = 0;
            f.c_c[1] = 0;
            f.c_c[2] = 0;
            f.c_c[3] = 0;
            f.c_c[4] = 5;
            f.c_c[5] = 5;
            c_c_7 = var1[var8++];
            B_c_1 = var1[var8++];
            C_c_1 = var1[var8++];

            for (int var5 = var1[var8++]; 0 != var5; var5--) {
               byte var3 = var1[var8++];
               c var4;
               (var4 = a_c_19[var3]).a_c = var3 / 16;
               f.a(var4.a_c, var4, var1[var8++]);
            }

            b();
            a(a_c_14, c_c_10);
            e_c_3 = "";
            StringBuffer var6 = new StringBuffer();
            if (0 != c_c_7) {
               var6.append(a_c_13[278 + c_c_7].replace('|', ' '));
               var6.append(' ');
               if (f.c_c[0] < f.c_c[1]) {
                  var6.append(a_c_13[292].replace('|', ' '));
               } else {
                  var6.append(a_c_13[293].replace('|', ' '));
               }

               e_c_3 = e_c_3 + a(var6, 334) + "||";
               var6.delete(0, var6.length());
            }

            var6.append(a_c_13[287 + C_c_1].replace('|', ' '));
            var6.append(' ');
            var6.append(a_c_13[284 + (B_c_1 >> 1)].replace('|', ' '));
            e_c_3 = e_c_3 + a(var6, 334);
         }
      }

      if (av != 0) {
         j(0, 6715272);
         k(278, al);
         d(1, 0, 42, 310, 0, false);
         a(a_c_13[501 + X], 176, 52, 3);
         a(R, 115, 226, 50);
      }

      a(f_c_5);
      d();
   }

   private static final void bK() {
      if (ak == -1) {
         a_c_16 = 0L;
         c(true);
         n_c_3 = -1;
         if (c_c_8) {
            f_c_6 = a_c_13[283];
            if (e_c_2 < 19 && b_c_9 == e_c_2) {
               e_c_2++;
               f();
            }

            a.a(12);
         } else {
            f_c_6 = a_c_13[282];
            a.a(13);
         }
      } else {
         n_c_3 = 3;
      }

      a(b_c_10, d_c_6);
      int var0 = a_2(a_c_13[278]);
      a(a_c_14, c_c_10);
      V = 176 - (var0 + 6 + 22 >> 1) + var0 + 3;
      (r_c_2 = new int[7])[0] = -1;
      r_c_2[1] = 9;
      r_c_2[4] = b(e_c_3);
      r_c_2[5] = 162;
      r_c_2[6] = 66;
      if (r_c_2[4] < r_c_2[6]) {
         r_c_2[2] = 195;
         r_c_2[3] = 6;
      } else {
         r_c_2[2] = 162;
         r_c_2[3] = 20;
      }

      an = 40;
      o_c_3 = 301;
   }

   private static final void bL() {
      p();
      if (ak == 1) {
         a_6(-1);
      } else if (ak == 0) {
         if (a_c_16 == 0L) {
            l(84);
            U = 57;
         } else {
            a_6(7);
         }
      } else {
         d(0);
         if ((av & -2) != 0) {
            j(0, 6715272);
            a_c_4.setColor(15658734);
            a_c_4.fillRect(V + 3, al + -8, 22, 16);
            a_c_4.setColor(7829367);
            a_c_4.fillRect(V + 4, al + -7, 20, 14);
            a_c_4.setColor(13421772);
            a_c_4.fillRect(V + 5, al + -6, 18, 6);
            a_c_4.setColor(11184810);
            a_c_4.fillRect(V + 5, al, 18, 6);
            a(b_c_10, d_c_6);
            a(a_c_13[278], V - 3, al, 10);
            a(String.valueOf(b_c_9 + 1), V + 14, al, 3);
            a(a_c_14, c_c_10);
            D();
            E();
            if (0L == a_c_16) {
               a(d_c_5, l_c_2);
               a(f_c_6, 176, 103, 3);
               a(a_c_14, c_c_10);
            } else {
               a_c_4.drawImage(l15, 0, 72, 20);
               b(0, 62, 101, 0, false);
               b(1, 290, 101, 0, true);
            }

            d(1, 0, 135, 352, 32, false);
            a(a_c_13[103], 176, 146, 3);
            a_c_4.drawRegion(l17, 0, 0, 348, 80, 0, 2, 161, 20);
         }

         a(e_c_3, '|', r_c_2[1], r_c_2[2], r_c_2[3], 0);
         d();
      }
   }

   private static final void bM() {
      if (a_c_17 == 64 && T == 63) {
         D_c_1 = p_c_3;
      }

      ap = 0;
      if (a_c_17 == 16) {
         if (b_c_12 == -1) {
            c_c_11 = a_c_2[20];
         } else {
            c_c_11 = a_c_2[19];
         }
      } else if ((a_c_17 & 132) != 0) {
         c_c_11 = a_c_2[18];
      } else {
         if (a_c_17 == 32) {
            c_c_11 = a_c_2[21];
            b(87, f.y_c_1 > 2);
         } else if (a_c_17 == 64) {
            c_c_11 = a_c_2[22];
         } else {
            c_c_11 = a_c_2[17];
            b(
               87,
               f.i_c_3 != i_c_3
                  || f.f_c_7 == null
                  || f.f_c_7.H != 8 && f.f_c_7.I != 8 && f.f_c_7.H != 3 && f.f_c_7.I != 3 && f.f_c_7.H != 7 && f.f_c_7.I != 7
                  || c.b_c_5[3 + i_c_3] > 0
            );
         }

         if (f.s_c_2 > 0 && f.f_c_5 != null) {
            b(64, false);
         } else {
            b(64, true);
         }
      }

      if ((a_c_17 & 224) != 0) {
         m(63, 44);
      } else if (a_c_17 == 4) {
         m(63, 334);
      } else if (a_c_17 == 16) {
         m(63, 335);
      } else {
         m(63, 333);
      }

      k(-1);
      n_c_3 = 3;
      au = 16;
      an = 0;
   }

   private static final void bN() {
      if (a_c_17 == 32) {
         if (an > 0) {
            an--;
         } else {
            n_c_3 = 3;
         }
      }

      if (an == 0) {
         p();
         if (ak == 0 && c_c_11[R] == 91) {
            an = 24;
            ak = -1;
            n_c_3 = -1;
            o_c_3 = -1;
            byte[] var0;
            (var0 = new byte[9])[0] = (byte)f.B_c_1;
            var0[1] = (byte)f.H;
            var0[2] = (byte)(f.M >> 8);
            var0[3] = (byte)f.M;
            var0[4] = (byte)x_c_2[i_c_3];
            var0[5] = (byte)(a_c_18[i_c_3][0] >> 8);
            var0[6] = (byte)a_c_18[i_c_3][0];
            var0[7] = (byte)f.f_c_7.e_c;
            var0[8] = (byte)b_c_2[2];
            a("fkcp", var0, 9);
            d_c_2 = (byte)(d_c_2 | 16);
            f();
         } else {
            d(true);
         }
      }

      if ((av & -2) != 0) {
         f.v();
         i(309);
      }

      a((String[]) null);
      if (an > 0) {
         a_c_4.setColor(7829367);
         a_c_4.fillRect(0, 193, 352, 30);
         a(193, 223, (byte)0);
         a(a_c_13[98], '|', 176, 208, 3, -1);
      }

      d();
   }

   private static final void bO() {
      a_c_16 = 0L;
      au = 16;
      if (j_c_4) {
         j_c_4 = false;
         f.a_c_3 = true;
      } else {
         f.a_c_3 = false;
      }

      f.d_c_3 = b_c_2[10] == 0;
      if ((a_c_17 & 148) == 0) {
         if (f.w_c_2 == 0 || f.w_c_2 == 16) {
            a.a(9, true);
            return;
         }

         if (f.x_c_1 == 3 && 0 != (f.z_c_1 & 12)) {
            a.a(9, false);
         }
      }
   }

   private static final void bP() {
      if (f.g_c_4) {
         a_6(64);
      } else if (f.a_c_3) {
         a_6(62);
      }

      f.o();
      f.v();
   }

   private static final void bQ() {
      au = 16;
   }

   private static final void bR() {
      if (f.g_c_4) {
         f.v();
      } else {
         a_6(-1);
      }
   }

   private static final void bS() {
      a(l.a(55, 48, false));
      E_c_1 = a_2(0, 1868);
      a(c_c_10, 2878, 127);
      d var10000 = a_c_14 = new d(1, f.a(3005, 508), null);
      Image var2 = f.a_2(3513, 1333);
      int var1 = 0;
      Object var0 = null;
      var10000.a_c_4[0] = var2;
      var10000 = a_c_14;
      byte[] var9 = f.a(4846, 444);
      var10000.a_c_2[0] = var9;
      a_c_14.a_1(0);
      a(a_c_14, c_c_10);
      b();
      f_c_6 = null;
      a("/disclaimer");
      if (a_c_8 != null) {
         try {
            var0 = new byte[a_c_8.available()];
            a_c_8.read((byte[])var0);
            f_c_6 = new String((byte[])var0);
         } catch (IOException var5) {
         }
      }

      b();
      if (f_c_6 == null) {
         a_6(3);
      } else {
         int var7 = 0;
         var1 = 0;
         int var10 = f_c_6.length();

         for (int var3 = 0; var3 < var10; var3++) {
            if (f_c_6.indexOf(13, var3) == var3) {
               var10 = (f_c_6 = f_c_6.substring(0, var3) + f_c_6.substring(var3 + 1, var10)).length();
            }

            if (f_c_6.indexOf(10, var3) == var3) {
               var10 = (f_c_6 = f_c_6.substring(0, var3) + '|' + f_c_6.substring(var3 + 1, var10)).length();
               var1 = var3;
            } else if (f_c_6.charAt(var3) == ' ' || f_c_6.charAt(var3) == '|') {
               int var4 = f_c_6.indexOf(32, var7 + 1);
               String var13 = f_c_6.substring(var1, var4);
               Object var11 = null;
               if (a_2(var13) > 330) {
                  var1 = var7;
                  f_c_6 = f_c_6.substring(0, var7) + '|' + f_c_6.substring(var7 + 1, var10);
               }

               var7 = var4;
               var3 = var4;
            }
         }

         an = 48;
      }
   }

   private static final void bT() {
      if (f_c_6 == null) {
         a_c_4.setColor(2752512);
         a_c_4.fillRect(0, 0, 352, 416);
      } else {
         if (av != 0) {
            a_c_4.setColor(0);
            a_c_4.fillRect(0, 0, 352, 416);
         }

         if (--an < 0) {
            a_6(3);
         }
      }
   }

   private static final void bU() {
      p();
      if (ak == 0) {
         a_6(27);
         b_1();
      } else if (ak == 1) {
         a_6(-1);
      }

      if (av != 0) {
         j(0, 6715272);
         k(140, al);
         a(a_c_13[102], 208 - (ap >> 1));
      }

      d();
   }

   public static final void a_6(int var0) {
      if (var0 == -1) {
         U = b_1();
      } else {
         U = var0;
         l(h_c_2);
      }
   }

   private static final void l(int var0) {
      a_c_16 = a_c_16 << 7 | var0;
   }

   private static final int b_1() {
      int var0 = (int)(a_c_16 & 127L);
      a_c_16 >>>= 7;
      return var0;
   }

   private static final void bV() {
      a_c_16 = 0L;
      l(5);
      if ((a_c_17 & 6123) != 0) {
         l(6);
      }

      k();
   }

   protected final void sizeChanged(int var1, int var2) {
      if (var1 > var2) {
         i_c_5 = true;
         this.hideNotify();
      } else {
         i_c_5 = false;
         this.showNotify();
      }
   }

   public final void run() {
      this.repaint();
      long var1 = c_c_12 + 1000 / au;

      do {
         Thread.yield();
      } while ((c_c_12 = System.currentTimeMillis()) < var1);
   }

   public void paint(Graphics var1) {
      ayInit();
      if (i_c_5 && E_c_1 != null) {
         a_c_4.setColor(0);
         a_c_4.fillRect(0, 0, 416, 416);
         a_c_4.drawImage(E_c_1, 208, 176, 3);
      } else {
         a_c_4 = var1;
         p_c_3++;
         c_c_1[0] = u;
         c_c_1[3] = ~c_c_1[0];
         c_c_1[4] = c_c_1[4] & c_c_1[0];
         c_c_1[9] = c_c_1[9] & c_c_1[3];
         c_c_1[5] = 0;
         c_c_1[6] = 0;
         if (c_c_1[4] != 0) {
            if (c_c_1[4] != c_c_1[7]) {
               c_c_1[7] = c_c_1[4];
            } else if (c_c_1[8] < 5) {
               c_c_1[6] = c_c_1[7];
            }

            c_c_1[8] = 0;
         } else {
            c_c_1[8]++;
            if (c_c_1[8] == 5) {
               c_c_1[5] = c_c_1[7];
            }
         }

         int var20;
         if ((var20 = c_c_1[0] & 126735) != 0) {
            c_c_1[1] = var20;
            c_c_1[2] = 12;
         } else if (c_c_1[2] != 0) {
            c_c_1[2]--;
         } else {
            c_c_1[1] = 0;
         }

         if (U != h_c_2) {
            new StringBuffer().append("Exit state: ").append(h_c_2).toString();
            switch (h_c_2) {
               case 0:
                  a_c_13 = a((char)(49 + b_c_2[4]), 542); ayEnsureLabels();
                  m(79, 242);
                  j(2);
                  l(79, 0);
               case 1:
               case 5:
               case 8:
               case 9:
               case 10:
               case 11:
               case 12:
               case 13:
               case 15:
               case 17:
               case 18:
               case 19:
               case 23:
               case 24:
               case 25:
               case 30:
               case 31:
               case 37:
               case 38:
               case 39:
               case 40:
               case 42:
               case 43:
               case 45:
               case 49:
               case 50:
               case 56:
               case 57:
               case 58:
               case 59:
               case 60:
               case 64:
               case 65:
               case 70:
               case 71:
               case 77:
               case 78:
               case 79:
               case 83:
               default:
                  break;
               case 2:
                  c_c_4 = 1;
                  f();
                  break;
               case 3:
                  e_c_1 = null;
                  n_c_4 = null;
                  i();
                  b(true);
                  break;
               case 4:
                  f_c_1 = null;
                  break;
               case 6:
                  N();
                  break;
               case 7:
                  f_c_6 = null;
                  u = 0;
                  break;
               case 14:
                  f();
                  break;
               case 16:
                  if (U == 62) {
                     m();
                  }
                  break;
               case 20:
               case 21:
                  r_c_2 = null;
                  break;
               case 22:
                  r_c_2 = null;
                  break;
               case 26:
               case 51:
                  f_c_6 = null;
                  if (ak == 0 && T != 5) {
                     a(true);
                     if (a_c_5 && b_c_4 != 2) {
                        l(U);
                        U = 24;
                     }
                  }
                  break;
               case 27:
                  f();
                  if ((a_c_17 & 12032) == 0) {
                     r_c_1 = null;
                  }
                  break;
               case 28:
                  T();
                  break;
               case 29:
                  if (ak == 0) {
                     if (a_c_12 == 0) {
                        p_();
                        x_c_2[i_c_3] = 0;
                     } else if ((a_c_17 & 12032) != 0) {
                        if (4 == a_c_12) {
                           try {
                              Thread.sleep(350L);
                           } catch (Exception var19) {
                           }

                           a.a(11);
                        }

                        p_();
                     }
                  }
                  break;
               case 32:
                  b();
                  break;
               case 33:
               case 34:
                  if (ak == 0) {
                     ao = a_c_1[c_c_11[R] * 3];
                     p_();
                     x_c_2[i_c_3] = a_2();
                     F = 0;
                  }
                  break;
               case 35:
                  if (ak == 0) {
                     bV();
                  }

                  A = null;
                  break;
               case 36:
                  B = null;
                  break;
               case 41:
                  if (ak == 0) {
                     int var27;
                     if (!a_c_5) {
                        var27 = o_c_1[V << 1];
                     } else if (b_c_4 != 1) {
                        var27 = 9;
                     } else {
                        var27 = 10;
                     }

                     if (a_c_18[i_c_3] == null) {
                        x_c_2[i_c_3] = var27;
                     } else {
                        x_c_2[j_c_3] = var27;
                     }
                  }
                  break;
               case 44:
                  if (ak == 0 && c_c_11[R] == 77) {
                     f.a(3);
                  }
                  break;
               case 46:
                  r_c_2 = null;
                  break;
               case 47:
                  if (U == 62) {
                     m();
                  }
                  break;
               case 48:
                  b(63, false);
                  if (ak == 1) {
                     f.e(true);
                     m();
                  }
                  break;
               case 52:
                  short var25;
                  if ((var25 = c_c_11[R]) == 69 || var25 == 70 || var25 == 0) {
                     break;
                  }

                  a_c_16 = 0L;
                  if (a_c_5 && b_c_4 != 2) {
                     l(U);
                     U = 24;
                  }

                  if (a_c_17 == 4096) {
                     if ((w_c_1 & 4) == 0 && (f.d_c_1 & 1) == i_c_3 && w_c_2[j_c_3] == F) {
                        if (F < 31) {
                           F++;
                        } else {
                           w_c_1 |= 4;
                        }

                        d_c_10 = (short)(d_c_10 + 5);
                        t();
                        l(U);
                        l(57);
                        U = 53;
                     }
                  } else if ((a_c_17 & 12032) != 0) {
                     int var31 = F;
                     byte var26 = 0;
                     byte var35;
                     if ((a_c_17 & 1280) == 0 && (f_c_2 & 1) == 0) {
                        var26 = f_c_2;
                        byte var41 = 0;
                        n_c_2 = new byte[L << 3];

                        for (int var47 = 0; L != var47; var47++) {
                           int var55 = var47 << 3;
                           var35 = e_c_6[var47 << 1];
                           byte var58 = e_c_6[(var47 << 1) + 1];
                           int var8 = -1;
                           if (e_c_5 == var47) {
                              byte var77 = e_c_6[(e_c_5 << 1) + j_c_3];
                              int var80 = E * 3;
                              int var82 = var77 * 3;
                              n_c_2[var55 + 2 + i_c_3] = (byte)f.c_c[i_c_3];
                              n_c_2[var55 + 4 + i_c_3] = (byte)((f.c_c[2 + i_c_3] & 0xFF) + f.c_c[4 + i_c_3]);
                              b_c_11[var80 + 1 + i_c_3] = (short)(b_c_11[var80 + 1 + i_c_3] + (short)f.c_c[i_c_3]);
                              n_c_2[var55 + 2 + j_c_3] = (byte)f.c_c[j_c_3];
                              n_c_2[var55 + 4 + j_c_3] = (byte)((f.c_c[2 + j_c_3] & 0xFF) + f.c_c[4 + j_c_3]);
                              b_c_11[var82 + 1 + j_c_3] = (short)(b_c_11[var82 + 1 + j_c_3] + (short)f.c_c[j_c_3]);
                              if ((f_c_2 & 4) == 0 || (f_c_2 & 8) != 0) {
                                 int var85;
                                 if ((f.d_c_1 & 1) == i_c_3) {
                                    var85 = var80;
                                    var8 = E;
                                 } else {
                                    var85 = var82;
                                    var8 = var77;
                                    var41 = 1;
                                 }

                                 n_c_2[var55 + 1] = (byte)(f.d_c_1 & 48);
                                 n_c_2[var55 + 6 + i_c_3] = (byte)(b_c_11[var80 + 1] + b_c_11[var80 + 2]);
                                 n_c_2[var55 + 6 + j_c_3] = (byte)(b_c_11[var82 + 1] + b_c_11[var82 + 2]);
                                 b_c_11[var85]++;
                                 b_c_11[var85 + 1] = 0;
                                 b_c_11[var85 + 2] = 0;
                              }

                              y();
                           } else {
                              int[] var9;
                              int var10;
                              int var11;
                              label923: {
                                 var9 = new int[10];
                                 var10 = var35 * 3;
                                 var11 = var58 * 3;
                                 a(var35, var58, var9);
                                 n_c_2[var55 + 2] = (byte)var9[0];
                                 b_c_11[var10 + 1] = (short)(b_c_11[var10 + 1] + (short)var9[0]);
                                 n_c_2[var55 + 3] = (byte)var9[1];
                                 b_c_11[var11 + 2] = (short)(b_c_11[var11 + 2] + (short)var9[1]);
                                 if (a_3()) {
                                    if ((var8 = a_1(var10, var11, null)) != -1) {
                                       break label923;
                                    }
                                 } else {
                                    if ((f_c_2 & 4) != 0) {
                                       break label923;
                                    }

                                    if (var9[0] > var9[1]) {
                                       var8 = 0;
                                       break label923;
                                    }

                                    if (var9[0] < var9[1]) {
                                       var8 = 1;
                                       break label923;
                                    }
                                 }

                                 var8 = 2;
                              }

                              if (var8 == 2) {
                                 var8 = s_c_2[var35 * 3 + 2];
                                 int var13 = s_c_2[var58 * 3 + 2];
                                 int var14 = 5;
                                 int var15 = 5;

                                 for (int var16 = 0; var16 < 5; var16++) {
                                    var14 += var8 >> (var16 << 2) & 15;
                                    var15 += var13 >> (var16 << 2) & 15;
                                 }

                                 int var94 = h.c(0, var14 + var15);
                                 var13 = (var8 = h.c(0, 8)) + 1;
                                 if (var8 < 4) {
                                    var13 += h.c(0, 2);
                                 }

                                 if (var94 < var14) {
                                    var9[3] = var8;
                                    var9[2] = var13;
                                 } else {
                                    var9[2] = var8;
                                    var9[3] = var13;
                                 }

                                 n_c_2[var55 + 4] = (byte)var9[2];
                                 n_c_2[var55 + 5] = (byte)var9[3];
                                 if (var9[2] > var9[3]) {
                                    var8 = 16;
                                 } else {
                                    var8 = 17;
                                 }
                              }

                              if (var8 != -1) {
                                 n_c_2[var55 + 6] = (byte)(b_c_11[var10 + 1] + b_c_11[var10 + 2]);
                                 n_c_2[var55 + 7] = (byte)(b_c_11[var11 + 1] + b_c_11[var11 + 2]);
                                 n_c_2[var55 + 1] = (byte)(var8 & 48);
                                 int var12;
                                 if ((var8 & 1) == 0) {
                                    var8 = var35;
                                    var12 = var10;
                                 } else {
                                    var8 = var58;
                                    var12 = var11;
                                 }

                                 b_c_11[var12]++;
                                 b_c_11[var12 + 1] = 0;
                                 b_c_11[var12 + 2] = 0;
                              }

                              a(var9, var35, var58);
                           }

                           n_c_2[var55] = (byte)var8;
                        }

                        if (var41 == 0) {
                           h(true);
                           if (F == G) {
                              var41 = 2;
                           }
                        }

                        z();
                        i(false);
                        var35 = var41;
                     } else {
                        n_c_2 = new byte[L << 3];

                        for (int var39 = 0; L != var39; var39++) {
                           int var45 = var39 << 3;
                           byte var52 = e_c_6[var39 << 1];
                           var35 = e_c_6[(var39 << 1) + 1];
                           n_c_2[var45] = -1;
                           if (e_c_5 == var39) {
                              n_c_2[var45 + 2] = (byte)f.c_c[0];
                              n_c_2[var45 + 3] = (byte)f.c_c[1];
                              b(var52 * 7, var35 * 7, (short)f.c_c[0], (short)f.c_c[1]);
                              y();
                              if ((f_c_2 & 2) != 0) {
                                 a(var52, var35, (short)f.c_c[0], (short)f.c_c[1]);
                              }
                           } else {
                              int[] var7 = new int[10];
                              a(var52, var35, var7);
                              n_c_2[var45 + 2] = (byte)var7[0];
                              n_c_2[var45 + 3] = (byte)var7[1];
                              b(var52 * 7, var35 * 7, (short)var7[0], (short)var7[1]);
                              a(var7, var52, var35);
                              if ((f_c_2 & 2) != 0) {
                                 a(var52, var35, (short)var7[0], (short)var7[1]);
                              }
                           }
                        }

                        byte var40 = 0;
                        if ((f_c_2 & 1) != 0) {
                           int var46 = I >> 2;

                           for (int var53 = 0; var46 != var53; var53++) {
                              int var10000 = var53 << 2;
                              int var98 = var53 << 2;
                              boolean var34 = false;
                              i(var10000, var98 + 4);
                           }

                           int var54 = E >> 2 << 2;
                           if (F == H - 1 && m_c_2[var54] != E && m_c_2[var54 + 1] != E) {
                              var40 = 1;
                           }
                        } else {
                           i(0, I);
                        }

                        if (var40 == 0) {
                           if ((a_c_17 & 256) != 0 && (f_c_2 & 4) != 0) {
                              f_c_2 = (byte)(f_c_2 & -9 | f_c_2 & 8 ^ 8);
                           }

                           if (++F == G) {
                              if (m_c_2[0] != E || a_c_17 == 1024 && !e_c_7) {
                                 if (a_c_17 == 1024) {
                                    if (!e_c_7 && (m_c_2[0] == E || m_c_2[1] == E) || e_c_7 && (m_c_2[15] == E || m_c_2[14] == E)) {
                                       f_c_3 = true;
                                    }
                                 } else {
                                    var40 = 1;
                                 }
                              } else {
                                 var40 = 2;
                              }
                           }
                        }

                        z();
                        i(false);
                        var35 = var40;
                     }

                     if (var35 != 0) {
                        d_c_8 = true;
                        g(false);
                     }

                     if (var35 == 1) {
                        U = 55;
                     }

                     l(U);
                     U = 57;
                     if (var35 != 1) {
                        if (var35 != 0) {
                           l(U);
                           U = 53;
                        } else {
                           int var42;
                           if (u_c_2 == null) {
                              var42 = 0;
                           } else {
                              var42 = u_c_2.length;
                           }

                           int var48 = 4 + (K << 1) + 1 + (var42 << 2);
                           String var37;
                           byte var56;
                           if (a_c_17 == 256) {
                              var48 += I * 6;
                              var56 = 1;
                              var37 = "lg";
                           } else if (a_c_17 == 1024) {
                              var48 += (I << 3) + 1;
                              var56 = 4;
                              var37 = "sc";
                           } else {
                              if ((f_c_2 & 1) != 0) {
                                 if ((f_c_2 & 2) != 0) {
                                    var48 += o_c_2.length;
                                 }

                                 var48 += I * 6;
                              } else {
                                 if ((f_c_2 & 32) != 0) {
                                    var48 += m_c_2.length;
                                 }

                                 var48 += K * 3;
                              }

                              if (a_c_17 == 512) {
                                 var56 = 2;
                                 var37 = "cup";
                              } else if (a_c_17 == 8192) {
                                 var56 = 64;
                                 var37 = "cnbl";
                              } else {
                                 var56 = 8;
                                 var37 = "uefa";
                              }
                           }

                           byte[] var59 = new byte[var48];
                           int var62 = 0;
                           var62++;
                           var59[0] = (byte)(((a_c_12 & 15) << 4) + b_c_2[2]);
                           var62++;
                           var59[1] = (byte)F;
                           var62++;
                           var59[2] = f_c_2;
                           var62++;
                           var59[3] = (byte)E;

                           for (int var78 = 0; K != var78; var78++) {
                              int var81 = var78 * 3;
                              var59[var62++] = (byte)(s_c_2[var81] >> 8);
                              var59[var62++] = (byte)s_c_2[var81];
                           }

                           if (a_c_17 == 256) {
                              var62 = b(var59, var62);
                              y_c_1 = var48;
                           } else if (a_c_17 == 1024) {
                              int var86 = var62;
                              byte[] var83 = var59;

                              for (int var69 = 0; I != var69; var69++) {
                                 var83[var86++] = (byte)(t_c_2[var69] >> 8);
                                 var83[var86++] = (byte)t_c_2[var69];
                              }

                              if (e_c_7) {
                                 var83[var86++] = 15;
                              } else {
                                 var83[var86++] = 0;
                              }

                              var62 = b(var83, var86);
                              z_c_1 = var48;
                           } else {
                              int var89 = var62;
                              byte[] var84 = var59;
                              int var95;
                              if ((f_c_2 & 1) != 0) {
                                 if ((f_c_2 & 3) == 3) {
                                    for (int var72 = 0; var72 < o_c_2.length; var72++) {
                                       var84[var89++] = o_c_2[var72];
                                    }
                                 }

                                 var95 = b(var84, var89);
                              } else {
                                 if ((f_c_2 & 32) != 0) {
                                    for (int var70 = 0; var70 < m_c_2.length; var70++) {
                                       var84[var89++] = m_c_2[var70];
                                    }
                                 }

                                 for (int var71 = 0; K != var71; var71++) {
                                    int var93 = var71 * 3;
                                    var84[var89++] = (byte)b_c_11[var93];
                                    var84[var89++] = (byte)b_c_11[var93 + 1];
                                    var84[var89++] = (byte)b_c_11[var93 + 2];
                                 }

                                 var95 = var89;
                              }

                              var62 = var95;
                              if (a_c_17 == 512) {
                                 x_c_1 = var48;
                              } else if (a_c_17 == 8192) {
                                 cb = var48;
                              } else {
                                 A_c_1 = var48;
                              }
                           }

                           var59[var62++] = (byte)var42;

                           for (int var79 = 0; var42 != var79; var79++) {
                              var59[var62++] = (byte)(u_c_2[var79] >> 24);
                              var59[var62++] = (byte)(u_c_2[var79] >> 16);
                              var59[var62++] = (byte)(u_c_2[var79] >> 8);
                              var59[var62++] = (byte)u_c_2[var79];
                           }

                           d_c_2 |= var56;
                           a(var37, var59, var48);
                           f();
                           if ((a_c_17 & 10752) != 0 && (f_c_2 & 1) == 0) {
                              f_c_2 = var26;
                           }

                           if (a_c_17 != 1024 || F < G) {
                              F = var31;
                           }
                        }

                        int var43 = w_c_1;
                        String var50 = "";
                        if (d_c_8) {
                           boolean var57;
                           if ((a_c_17 & 1280) != 0) {
                              var57 = m_c_2[0] == E;
                           } else {
                              var57 = b_c_11[E * 3] == G - H;
                           }

                           if (var57) {
                              if ((w_c_1 & 1) == 0 && b_c_2[2] == 2) {
                                 w_c_1 |= 1;
                                 b_c_2[3] = 7;
                                 var50 = var50 + a_c_13[8] + '|';
                              }

                              ao = 81;
                           }
                        } else if (a_c_17 == 1024 && f_c_3) {
                           if (!e_c_7) {
                              ao = 81;
                           } else {
                              ao = 399;
                           }

                           l(U);
                           U = 53;
                        }

                        if (w_c_1 != var43) {
                           d_c_3 = a_c_13[6] + '|' + var50;
                        }
                     }
                  } else if (!a_c_5) {
                     int var44 = w_c_1;
                     String var51 = "";
                     if ((w_c_1 & 2) == 0 && f.c_c[i_c_3] > f.c_c[j_c_3]) {
                        w_c_1 |= 2;
                        var51 = var51 + a_c_13[7] + '|';
                        b(86, false);
                        b(90, false);
                     }

                     if (w_c_1 != var44) {
                        if (d_c_3 == null) {
                           if (a_c_16 == 0L) {
                              l(U);
                              U = 57;
                           }

                           l(U);
                           U = 54;
                           ao = 81;
                           d_c_3 = a_c_13[6] + '|';
                        }

                        d_c_3 = d_c_3 + var51;
                     }
                  }

                  a(false);
                  break;
               case 53:
                  A = null;
                  d_c_3 = null;
                  break;
               case 54:
                  d_c_3 = null;
                  break;
               case 55:
                  if (c_c_11[R] != 75) {
                     break;
                  }

                  bV();
                  byte var21;
                  if (e_c_7) {
                     var21 = 14;
                  } else {
                     var21 = 0;
                  }

                  byte var2 = m_c_2[var21];
                  byte var3 = m_c_2[var21 + 1];
                  if (f_c_3) {
                     e_c_7 = !e_c_7;
                  }

                  a(l.a(118, 48, false));
                  a_1(0, 42725);
                  c();
                  int var22 = 0;

                  for (int var4 = 0; var4 < I; var4++) {
                     int var5 = s_c_2[var22];
                     if (f_c_3 ^ (var2 == var4 || var3 == var4)) {
                        int var6 = t_c_2[var4];
                        s_c_2[var22++] = var6;
                        s_c_2[var22++] = a_c_9[var6] & 255;
                        s_c_2[var22++] = (a_c_9[var6 + 113] & 255) << 16 | (a_c_9[var6 + 113 + 1] & 255) << 8 | a_c_9[var6 + 113 + 2] & 255;
                        g_c_4[var4] = a_4(var6);
                        t_c_2[var4] = var5;
                     } else {
                        var22 += 3;
                     }

                     m_c_2[var4] = (byte)var4;
                  }

                  b();
                  F = 0;
                  b_c_11 = new short[112];
                  f_c_3 = false;
                  u_c_2 = null;
                  break;
               case 61:
                  if (V != b_c_2[4]) {
                     a_c_13 = a((char)(49 + b_c_2[4]), 540); ayEnsureLabels();
                     f();
                  }
                  break;
               case 62:
                  if (ak == 1) {
                     if (a_c_17 == 32 && f.h_c_6) {
                        f.e(11);
                        f.h_c_6 = false;
                     } else if (a_c_17 == 64) {
                        p_c_3 = D_c_1;
                     } else if (a_c_17 == 4) {
                        f.a(false, true);
                     } else if (a_c_17 == 16) {
                        f.d_c_3 = b_c_2[10] == 0;
                        f.j();
                     }
                  } else if (c_c_11[R] == 64) {
                     f.d(false);
                  }
                  break;
               case 63:
                  c_c_1[4] = 0;
                  a.c();
                  break;
               case 66:
                  f_c_6 = null;
                  break;
               case 67:
                  f_c_6 = null;
                  break;
               case 68:
                  if (f.w_c_2 != -1) {
                     m();
                  }
                  break;
               case 69:
                  if (f.B_c_1 < f.a_c_2 - 1) {
                     m();
                  }
                  break;
               case 72:
                  if (c_c_11[R] == 73 || c_c_11[R] == 74) {
                     a_c_16 = 0L;
                  }
                  break;
               case 73:
               case 74:
                  b();
                  z_c_2 = null;
                  break;
               case 75:
                  if (ak == 0) {
                     a(true);
                     a_c_16 = 0L;
                  }
                  break;
               case 76:
                  A = null;
                  break;
               case 80:
                  if (ak == 1) {
                     r_c_3 = null;
                  }
                  break;
               case 81:
                  q_c_3 = null;
                  break;
               case 82:
                  f_c_5 = null;
                  break;
               case 84:
                  f_c_5 = null;
                  break;
               case 85:
                  if (n_c_3 == -1) {
                     a(false);
                  }
            }

            T = h_c_2;
            new StringBuffer().append("Enter state: ").append(U).toString();
            switch (h_c_2 = U) {
               case 0:
                  a_c_13 = e_c_4; ayEnsureLabels();
                  c_c_11 = a_c_2[0];
                  m(79, 26);
                  j(0);
                  l(79, 2);
                  k(-1);
                  o_c_3 = 38;
                  n_c_3 = -1;
                  break;
               case 1:
                  a_c_16 = 0L;
                  c_c_11 = a_c_2[2];
                  k(-1);
                  R = 0;
                  n_c_3 = -1;
                  break;
               case 2:
                  a_c_16 = 0L;
                  c_c_11 = a_c_2[1];
                  k(-1);
                  n_c_3 = -1;
                  break;
               case 3:
                  z_();
                  int var28 = a_c_3.getAppProperty("MIDlet-Version").hashCode();
                  byte[] var32;
                  int var38 = (((var32 = a_1("cnf"))[0] & 255) << 24) + ((var32[1] & 255) << 16) + ((var32[2] & 255) << 8) + (var32[3] & 255);
                  if (var28 != var38) {
                     d_c_2 &= -17;
                     String var29 = "fgc";

                     try {
                        RecordStore.deleteRecordStore(var29);
                     } catch (Throwable var18) {
                     }

                     String var30 = "fkc";

                     try {
                        RecordStore.deleteRecordStore(var30);
                     } catch (Throwable var17) {
                     }

                     g(true);
                  } else {
                     c_c_4 = var32[4];
                     b_c_2[4] = var32[5];
                     b_c_2[10] = var32[6] & 1;
                     b_c_2[8] = var32[6] >> 1 & 1;
                     b_c_2[2] = var32[22];
                     b_c_2[0] = var32[6] >> 4 & 15;
                     b_c_2[36] = var32[21];
                     a_c_11 = var32[7];
                     e_c_2 = var32[8];
                     w_c_1 = var32[9] & 255;
                     d_c_2 = var32[10];
                     x_c_1 = ((var32[11] & 255) << 8) + (var32[12] & 255);
                     y_c_1 = ((var32[13] & 255) << 8) + (var32[14] & 255);
                     z_c_1 = ((var32[15] & 255) << 8) + (var32[16] & 255);
                     A_c_1 = ((var32[17] & 255) << 8) + (var32[18] & 255);
                     c_c_5 = (short)(((var32[19] & 255) << 8) + (var32[20] & 255));
                     cb = ((var32[23] & 255) << 8) + (var32[24] & 255);
                     w_c_3 = (short)(((var32[25] & 255) << 8) + (var32[26] & 255));
                     if (!a_c_5) {
                        if ((w_c_1 & 1) != 0) {
                           b_c_2[3] = 7;
                        }

                        if ((w_c_1 & 2) != 0) {
                           b(86, false);
                           b(90, false);
                        }
                     }
                  }

                  an = -1;
                  b_c_13 = c_c_12 + 1500L;
                  break;
               case 4:
                  a.a(10);
                  break;
               case 5:
                  if (4 == a_c_12) {
                     a.c();
                  }

                  a_c_16 = 0L;
                  if (b_c_5) {
                     if (a_c_5) {
                        c_c_11 = a_c_2[6];
                     } else {
                        c_c_11 = a_c_2[5];
                     }
                  } else if (a_c_5 && b_c_4 != 2) {
                     c_c_11 = a_c_2[4];
                  } else {
                     c_c_11 = a_c_2[3];
                  }

                  k(90);
                  a(27, (byte)8, 27);
                  a(116, (byte)64, 27);
                  n_c_3 = -1;
                  o();
                  break;
               case 6:
                  o();
                  a(24, (byte)1, 27);
                  a(25, (byte)2, 27);
                  a(26, (byte)4, 27);
                  a(92, (byte)32, 78);
                  c_c_11 = a_c_2[7];
                  k(90);
                  if (R < P && (c_c_11[R] == 92 || c_c_11[R] == 110)) {
                     if (c_c_11[R] == 94) {
                        f_c_6 = a_c_13[i_c_1[22]];
                     } else {
                        f_c_6 = a_c_13[i_c_1[24]];
                     }

                     ap = b(f_c_6) + 10;
                  } else {
                     f_c_6 = null;
                  }

                  n_c_3 = 3;
                  break;
               case 7:
                  W = -1;
                  if (a.a() >= 10) {
                     a.c();
                  }

                  a_c_16 = 0L;
                  l(63);
                  if (1 == a_c_17) {
                     f_c_6 = a_c_13[104] + ' ' + a_c_13[501 + b_c_2[2]] + '|' + a_c_13[142] + ' ' + a_c_13[438 + b_c_2[0]];
                  } else {
                     f_c_6 = null;
                     j.a();
                     a_c_13[524] = j.b(0);
                     a_c_13[525] = j.b(31);
                     a_c_13[526] = j.b(58);
                  }

                  if (b_c_4 != 2 && (a_c_5 || (a_c_17 & 16139) != 0 && a_c_11 < 3)) {
                     b_c_12 = a_c_17;
                     a_c_17 = 16;
                     a_c_11++;
                     f();
                  }

                  g_c_1 = null;
               case 8:
               case 10:
               case 11:
               case 12:
               case 15:
               case 40:
               case 56:
               default:
                  break;
               case 9:
                  c_c_11 = a_c_2[8];
                  k(90);
                  o_c_3 = -1;
                  n_c_3 = 3;
                  break;
               case 13:
                  ai();
                  break;
               case 14:
                  if (a_c_17 == 0) {
                     c_c_11 = a_c_2[15];
                     k(90);
                  } else {
                     if (a_c_17 == 4) {
                        c_c_11 = a_c_2[24];
                     } else if (a_c_17 == 128) {
                        c_c_11 = a_c_2[25];
                     } else {
                        c_c_11 = a_c_2[23];
                     }

                     k(-1);
                  }

                  n_c_3 = 3;
                  break;
               case 16:
                  ao();
                  break;
               case 17:
               case 18:
               case 19:
                  if (h_c_2 == 19) {
                     c_c_11 = a_c_2[48];
                     V = 83;
                  } else if (h_c_2 == 17) {
                     c_c_11 = a_c_2[47];
                     V = 143;
                  } else {
                     c_c_11 = a_c_2[49];
                     V = 238;
                  }

                  k(90);
                  n_c_3 = 3;
                  break;
               case 20:
               case 21:
                  aq();
                  break;
               case 22:
                  am();
                  break;
               case 23:
                  X = 0;
                  R = 0;
                  o_c_3 = -1;
                  n_c_3 = 3;
                  f(0);
                  break;
               case 24:
               case 25:
                  at();
                  break;
               case 26:
               case 51:
                  av();
                  break;
               case 27:
                  if (a_c_17 > 128) {
                     if (a_c_17 == 8192) {
                        b_c_2[18] = 1;
                        c_c_11 = a_c_2[60];
                     } else {
                        b_c_2[18] = 0;
                        c_c_11 = a_c_2[10];
                     }
                  } else {
                     c_c_11 = a_c_2[9];
                     q_();
                  }

                  k(90);
                  n_c_3 = 3;
                  o_c_3 = 301;
                  break;
               case 28:
                  R();
                  break;
               case 29:
                  if (4 == a_c_12) {
                     a.c();
                  }

                  F = 0;
                  if ((a_c_17 & 12032) != 0) {
                     g_c_1 = null;
                     D = null;
                     a2 = null;
                     q_c_1 = null;
                     s_c_1 = null;
                     t_c_1 = null;
                  }

                  a_c_12 = -1;
                  k();
                  q();
                  x_c_2[i_c_3] = -1;
                  switch (a_c_17) {
                     case 256:
                        c_c_11 = a_c_2[34];
                        break;
                     case 512:
                        c_c_11 = a_c_2[33];
                        break;
                     case 1024:
                        c_c_11 = a_c_2[35];
                        break;
                     case 2048:
                        c_c_11 = a_c_2[36];
                        V = 0;
                        break;
                     case 8192:
                        c_c_11 = a_c_2[59];
                        V = 0;
                  }

                  k(90);
                  S = R;
                  n_c_3 = 3;
                  break;
               case 30:
                  an = 24;
                  break;
               case 31:
                  q();
                  c_c_11 = a_c_2[40];
                  k(90);
                  n_c_3 = 3;
                  break;
               case 32:
                  o_c_3 = -1;
                  n_c_3 = 3;
                  a(l.a(118, 48, false));
                  a_1(0, 42725);
                  c();
                  a(l.a(119, 48, false));
                  b(0, 59861);
                  c();
                  break;
               case 33:
               case 34:
                  x_c_2[i_c_3] = -1;
                  a_c_12 = -1;
                  if (h_c_2 == 34) {
                     if (a_c_17 == 512) {
                        c_c_11 = a_c_2[38];
                     } else {
                        c_c_11 = a_c_2[39];
                     }
                  } else {
                     c_c_11 = a_c_2[37];
                  }

                  k();
                  k(90);
                  n_c_3 = 3;
                  V = 0;
                  break;
               case 35:
                  W();
                  break;
               case 36:
                  p_();
                  o_c_3 = 301;
                  n_c_3 = 3;
                  a(l.a(114, 48, false));
                  B = a_2(3777, 2506);
                  b();
                  break;
               case 37:
                  p_();
                  Z();
                  break;
               case 38:
                  p_();
                  R = 0;
                  ag = E >> 2 << 2;
                  o_c_3 = 301;
                  n_c_3 = 3;
                  w();
                  break;
               case 39:
                  af();
                  break;
               case 41:
                  ax();
                  break;
               case 42:
                  az();
                  break;
               case 43:
                  aB();
                  break;
               case 44:
                  aD();
                  break;
               case 45:
                  aF();
                  break;
               case 46:
                  aH();
                  break;
               case 47:
                  aJ();
                  break;
               case 48:
                  aL();
                  break;
               case 49:
                  aN();
                  break;
               case 50:
                  o_c_3 = -1;
                  n_c_3 = 3;
                  ag = 0;
                  ah = 9;
                  break;
               case 52:
                  aQ();
                  break;
               case 53:
                  aS();
                  break;
               case 54:
                  aU();
                  break;
               case 55:
                  aW();
                  break;
               case 57:
                  an = 24;
                  k();
                  break;
               case 58:
                  aZ();
                  break;
               case 59:
                  bc();
                  break;
               case 60:
                  be();
                  break;
               case 61:
                  bg();
                  break;
               case 62:
                  bM();
                  break;
               case 63:
                  bO();
                  break;
               case 64:
                  bQ();
                  break;
               case 65:
                  f();
                  break;
               case 66:
                  bS();
                  break;
               case 67:
                  bi();
                  break;
               case 68:
                  bk();
                  break;
               case 69:
                  bm();
                  break;
               case 70:
                  bo();
                  break;
               case 71:
                  bq();
                  break;
               case 72:
                  bs();
                  break;
               case 73:
               case 74:
                  bu();
                  break;
               case 75:
                  bw();
                  break;
               case 76:
                  o_c_3 = -1;
                  n_c_3 = 3;
                  X = 0;
                  s();
                  break;
               case 77:
                  ap = b(a_c_13[102]) + 10;
                  o_c_3 = 301;
                  n_c_3 = 3;
                  break;
               case 78:
                  by();
                  break;
               case 79:
                  bA();
                  break;
               case 80:
                  bC();
                  break;
               case 81:
                  bE();
                  break;
               case 82:
                  bG();
                  break;
               case 83:
                  c_c_11 = a_c_2[57];
                  k(90);
                  o_c_3 = -1;
                  n_c_3 = 3;
                  break;
               case 84:
                  bI();
                  break;
               case 85:
                  bK();
                  break;
               case 86:
                  ayEnter(AY_MAIN);
                  break;
               case 87:
                  ayEnter(AY_ASPECT);
                  break;
               case 88:
                  javax.microedition.lcdui.Display.openKeyMap();
                  a_6(-1);
                  h_c_2 = 95;
                  break;
               case 89:
                  javax.microedition.lcdui.Display.resetKeyMapping();
                  a_6(-1);
                  h_c_2 = 95;
                  break;
               case 90:
                  ayApplyDefaults();
                  a_6(-1);
                  h_c_2 = 86;
                  break;
               case 91:
                  ayEnter(AY_CONTROLLER);
                  break;
               case 92:
                  ayEnter(AY_ABOUT);
                  break;
               case 93:
                  ayEnter(AY_DISPLAY);
                  break;
               case 94:
                  ayEnter(AY_AUDIO);
                  break;
               case 95:
                  ayEnter(AY_KEYBOARD);
            }

            ak = -1;
         }

         switch (h_c_2) {
            case 0:
               H();
               break;
            case 1:
               J();
               break;
            case 2:
               I();
               break;
            case 3:
               G();
               break;
            case 4:
               K();
               break;
            case 5:
               L();
               break;
            case 6:
               M();
               break;
            case 7:
               O();
            case 8:
            case 10:
            case 11:
            case 12:
            case 15:
            case 40:
            case 56:
            default:
               break;
            case 9:
               Q();
               break;
            case 13:
               aj();
               break;
            case 14:
               ak();
               break;
            case 16:
               ap();
               break;
            case 17:
            case 18:
            case 19:
               al();
               break;
            case 20:
            case 21:
               ar();
               break;
            case 22:
               an();
               break;
            case 23:
               as();
               break;
            case 24:
            case 25:
               au();
               break;
            case 26:
            case 51:
               aw();
               break;
            case 27:
               P();
               break;
            case 28:
               S();
               break;
            case 29:
               U();
               break;
            case 30:
               ac();
               break;
            case 31:
               ad();
               break;
            case 32:
               ae();
               break;
            case 33:
            case 34:
               V();
               break;
            case 35:
               X();
               break;
            case 36:
               Y();
               break;
            case 37:
               aa();
               break;
            case 38:
               ab();
               break;
            case 39:
               ag();
               break;
            case 41:
               ay();
               break;
            case 42:
               aA();
               break;
            case 43:
               aC();
               break;
            case 44:
               aE();
               break;
            case 45:
               aG();
               break;
            case 46:
               aI();
               break;
            case 47:
               aK();
               break;
            case 48:
               aM();
               break;
            case 49:
               aO();
               break;
            case 50:
               aP();
               break;
            case 52:
               aR();
               break;
            case 53:
               aT();
               break;
            case 54:
               aV();
               break;
            case 55:
               aX();
               break;
            case 57:
               aY();
               break;
            case 58:
               ba();
               break;
            case 59:
               bd();
               break;
            case 60:
               bf();
               break;
            case 61:
               bh();
               break;
            case 62:
               bN();
               break;
            case 63:
               bP();
               break;
            case 64:
               bR();
               break;
            case 65:
               a_c_3.notifyDestroyed();
               break;
            case 66:
               bT();
               break;
            case 67:
               bj();
               break;
            case 68:
               bl();
               break;
            case 69:
               bn();
               break;
            case 70:
               bp();
               break;
            case 71:
               br();
               break;
            case 72:
               bt();
               break;
            case 73:
            case 74:
               bv();
               break;
            case 75:
               bx();
               break;
            case 76:
               bb();
               break;
            case 77:
               bU();
               break;
            case 78:
               bz();
               break;
            case 79:
               bB();
               break;
            case 80:
               bD();
               break;
            case 81:
               bF();
               break;
            case 82:
               bH();
               break;
            case 83:
               ah();
               break;
            case 84:
               bJ();
               break;
            case 85:
               bL();
               break;
            case 86:
               ayPaint(542);
               break;
            case 87:
               ayPaint(546);
               break;
            case 91:
               ayPaint(547);
               break;
            case 92:
               ayPaint(548);
               break;
            case 93:
               ayPaint(543);
               break;
            case 94:
               ayPaint(544);
               break;
            case 95:
               ayPaint(545);
         }

         g();
         a.a_c.callSerially(this);
      }
   }

   public final void hideNotify() {
      a.c();
      if (h_c_2 == 63) {
         f.a_c_3 = true;
      }

      if (h_c_2 == 7) {
         j_c_4 = true;
      }
   }

   public final void showNotify() {
      a.b();
      u = 0;
      this.repaint();
      this.serviceRepaints();
   }

   static {
      String[] var10000 = new String[]{"Update", "Display", "U. Coach", "U. Steering", "U. Players", "D. Engine", "D. Elements", "D. Fx", "D. Interface"};
      int[][] var0 = new int[][]{
         {49, 165, 80, 0, -1, 292, 102, 0, -1},
         {54, 212, 111, 9, 0, 321, 119, 7, 0},
         {50, 198, 167, 12, 4, 314, 154, 6, 10},
         {52, 129, 167, -12, 4, 270, 154, -6, 10},
         {53, 137, 111, -7, -5, 267, 119, -5, -1}
      };
   }

   public static void ye() {
      a("/03514");
      a(hh, 0, 127);
      d var10000 = g_c_7 = new d(1, f.a(127, 508), null);
      Image var2 = f.a_2(635, 1843);
      boolean var1 = false;
      Object var0 = null;
      var10000.a_c_4[0] = var2;
      var10000 = g_c_7;
      byte[] var3 = f.a(2478, 444);
      var10000.a_c_2[0] = var3;
      g_c_7.a_1(0);
      b();
   }

   private static final void aL(int var0, int var1, int var2, int var3, int var4) {
      int var5 = ae * 2;
      int var6 = R / var5;
      if (var6 > 0) {
         a_c_4.drawRegion(q_c_1, 6, 0, 6, 10, 5, var1 + 5, var2, 16 | var4);
      }

      if (R / ae < var0 - 1) {
         a_c_4.drawRegion(q_c_1, 6, 0, 6, 10, 7, var1, var3, 16 | var4);
      }
   }

   public static void c_(int var0) {
      a("/03515");
      a(bb_, 0, 127);
      d var10000 = b_ = new d(1, f.a(127, 508), null);
      a_1(635, 2002);
      System.arraycopy(a(2637, 33), var0, a_c_9, 44, 3);
      Image var2 = a(809);
      boolean var1 = false;
      Object var3 = null;
      var10000.a_c_4[0] = var2;
      var10000 = b_;
      byte[] var4 = f.a(2670, 444);
      var10000.a_c_2[0] = var4;
      b_.a_1(0);
      b();
   }

   public static void d_(int var0) {
      a("/03516");
      a(cc_, 0, 58);
      d var10000 = c_ = new d(1, f.a(58, 232), null);
      a_1(290, 2036);
      System.arraycopy(a(2326, 30), var0, a_c_9, 44, 3);
      Image var2 = a(809);
      boolean var1 = false;
      Object var3 = null;
      var10000.a_c_4[0] = var2;
      var10000 = c_;
      byte[] var4 = f.a(2356, 220);
      var10000.a_c_2[0] = var4;
      c_.a_1(0);
      b();
   }

   public static String[] e_(String var0) {
      a(var0);
      byte[] var1;

      try {
         var1 = new byte[a_c_8.available()];
         a_c_8.read(var1);
      } catch (IOException varE) {
         throw sneakyThrow(varE);
      }

      b();
      int var3 = 0;

      for (int var2 = 0; var2 < var1.length; var2++) {
         if (var1[var2] == 10) {
            var3++;
         }
      }

      if (var1.length > 0 && var1[var1.length - 1] != 10) {
         var3++;
      }

      String[] var4 = new String[var3];
      int var5 = 0;
      int var6 = 0;

      for (int var8 = 0; var8 <= var1.length; var8++) {
         if (var8 == var1.length || var1[var8] == 10) {
            int var7 = var8;
            if (var8 > var5 && var1[var8 - 1] == 13) {
               var7 = var8 - 1;
            }

            var4[var6++] = new String(var1, var5, var7 - var5);
            var5 = var8 + 1;
         }
      }

      return var4;
   }

   public static void f_(int var0) {
      a("/03517");
      a(dd_, 0, 127);
      d var10000 = d_ = new d(1, f.a(127, 508), null);
      a_1(635, 2002);
      System.arraycopy(a(2637, 120), var0, a_c_9, 44, 3);
      Image var2 = a(809);
      boolean var1 = false;
      Object var3 = null;
      var10000.a_c_4[0] = var2;
      var10000 = d_;
      byte[] var4 = f.a(2757, 444);
      var10000.a_c_2[0] = var4;
      d_.a_1(0);
      b();
   }

   public static void g_(int var0) {
      a("/03518");
      a(ee_, 0, 58);
      d var10000 = e_ = new d(1, f.a(58, 232), null);
      a_1(290, 2036);
      System.arraycopy(a(2326, 120), var0, a_c_9, 44, 3);
      Image var2 = a(809);
      boolean var1 = false;
      Object var3 = null;
      var10000.a_c_4[0] = var2;
      var10000 = e_;
      byte[] var4 = f.a(2446, 220);
      var10000.a_c_2[0] = var4;
      e_.a_1(0);
      b();
   }

   public static void h_() {
      a("/03515");
      a(ff_, 0, 127);
      d var10000 = f_ = new d(1, f.a(127, 508), null);
      Image var2 = a_2(635, 2002);
      boolean var1 = false;
      Object var0 = null;
      var10000.a_c_4[0] = var2;
      var10000 = f_;
      byte[] var3 = f.a(2670, 444);
      var10000.a_c_2[0] = var3;
      f_.a_1(0);
      b();
   }

   public static void i_() {
      a("/03515");
      a(gg_, 0, 127);
      d var10000 = g_ = new d(1, f.a(127, 508), null);
      a_1(635, 2002);
      System.arraycopy(a(2637, 33), 30, a_c_9, 44, 3);
      Image var2 = a(809);
      boolean var1 = false;
      Object var0 = null;
      var10000.a_c_4[0] = var2;
      var10000 = g_;
      byte[] var3 = f.a(2670, 444);
      var10000.a_c_2[0] = var3;
      g_.a_1(0);
      b();
   }

   public static void d_() {
      if (av != 0) {
         if (n_c_3 != -1) {
            a(a_c_13[n_c_3], 332, 409, 40);
         }

         if (o_c_3 != -1) {
            a(a_c_13[o_c_3], 20, 409, 36);
         }
      }
   }

   public static void j_h(int var0) {
      a(l.a(113, 48, false));
      a_1(1132, 1158);
      System.arraycopy(a(2290, 54), var0, a_c_9, 47, 3);
      q_c_1 = a(809);
      b();
   }

   public static void j_i(int var0, int var1) {
      a(l.a(114, 48, false));
      a_1(1, 1301);
      b(1301, 108);
      System.arraycopy(b_c_8, var0, a_c_9, 44, 3);
      System.arraycopy(b_c_8, var1, a_c_9, 47, 3);
      s_c_1 = a(809);
      b();
   }

   public static void j_j() {
      if (kk_) {
         a(l.a(115, 48, false));
         a_1(761, 1298);
         b(2059, 108);
         System.arraycopy(b_c_8, ki_, a_c_9, 44, 3);
         System.arraycopy(b_c_8, kj_, a_c_9, 47, 3);
         t_c_1 = a(809);
         b();
      }
   }

   public static void c_1(int var0) {
      a("/03515");
      a(bb_1, 0, 127);
      d var10000 = b_1 = new d(1, f.a(127, 508), null);
      a_1(635, 2002);
      System.arraycopy(a(2637, 33), var0, a_c_9, 44, 3);
      Image var2 = a(809);
      boolean var1 = false;
      Object var3 = null;
      var10000.a_c_4[0] = var2;
      var10000 = b_1;
      byte[] var4 = f.a(2670, 444);
      var10000.a_c_2[0] = var4;
      b_1.a_1(0);
      b();
   }

   public static void c_2(int var0) {
      a("/03515");
      a(bb_2, 0, 127);
      d var10000 = b_2 = new d(1, f.a(127, 508), null);
      a_1(635, 2002);
      System.arraycopy(a(2637, 33), var0, a_c_9, 44, 3);
      Image var2 = a(809);
      boolean var1 = false;
      Object var3 = null;
      var10000.a_c_4[0] = var2;
      var10000 = b_2;
      byte[] var4 = f.a(2670, 444);
      var10000.a_c_2[0] = var4;
      b_2.a_1(0);
      b();
   }

   public static void f_1(int var0) {
      a("/03517");
      a(dd_1, 0, 127);
      d var10000 = d_1 = new d(1, f.a(127, 508), null);
      a_1(635, 2002);
      System.arraycopy(a(2637, 120), var0, a_c_9, 44, 3);
      Image var2 = a(809);
      boolean var1 = false;
      Object var3 = null;
      var10000.a_c_4[0] = var2;
      var10000 = d_1;
      byte[] var4 = f.a(2757, 444);
      var10000.a_c_2[0] = var4;
      d_1.a_1(0);
      b();
   }

   public static void g_1(int var0) {
      a("/03518");
      a(ee_1, 0, 58);
      d var10000 = e_1 = new d(1, f.a(58, 232), null);
      a_1(290, 2036);
      System.arraycopy(a(2326, 120), var0, a_c_9, 44, 3);
      Image var2 = a(809);
      boolean var1 = false;
      Object var3 = null;
      var10000.a_c_4[0] = var2;
      var10000 = e_1;
      byte[] var4 = f.a(2446, 220);
      var10000.a_c_2[0] = var4;
      e_1.a_1(0);
      b();
   }

   public static void c_3(int var0) {
      a("/03515");
      a(bb_3, 0, 127);
      d var10000 = b_3 = new d(1, f.a(127, 508), null);
      a_1(635, 2002);
      System.arraycopy(a(2637, 33), var0, a_c_9, 44, 3);
      Image var2 = a(809);
      boolean var1 = false;
      Object var3 = null;
      var10000.a_c_4[0] = var2;
      var10000 = b_3;
      byte[] var4 = f.a(2670, 444);
      var10000.a_c_2[0] = var4;
      b_3.a_1(0);
      b();
   }

   public static void c_4(int var0) {
      a("/03515");
      a(bb_4, 0, 127);
      d var10000 = b_4 = new d(1, f.a(127, 508), null);
      a_1(635, 2002);
      System.arraycopy(a(2637, 33), var0, a_c_9, 44, 3);
      Image var2 = a(809);
      boolean var1 = false;
      Object var3 = null;
      var10000.a_c_4[0] = var2;
      var10000 = b_4;
      byte[] var4 = f.a(2670, 444);
      var10000.a_c_2[0] = var4;
      b_4.a_1(0);
      b();
   }

   public static void w_() {
      try {
         for (int var55 = 0; var55 < 255; var55++) {
            w_c_4[var55] = Image.createImage(l.c(7, true, false).concat(String.valueOf(var55).concat(l.d())));
         }

         for (int var56 = 0; var56 < 32; var56++) {
            w_1[var56] = Image.createImage(l.c(126, true, true).concat(String.valueOf(var56).concat(l.d())));
         }

         for (int var57 = 0; var57 < 41; var57++) {
            w_2[var57] = Image.createImage(l.c(117, true, true).concat(String.valueOf(var57).concat(l.d())));
         }

         for (int var58 = 0; var58 < 20; var58++) {
            w_3[var58] = Image.createImage(l.c(108, true, true).concat(String.valueOf(var58).concat(l.d())));
         }

         for (int var59 = 0; var59 < 20; var59++) {
            w_4[var59] = Image.createImage(l.c(115, true, true).concat(String.valueOf(var59).concat(l.d())));
         }

         for (int var60 = 0; var60 < 20; var60++) {
            w_5[var60] = Image.createImage(l.c(116, true, true).concat(String.valueOf(var60).concat(l.d())));
         }
      } catch (IOException varE) {
         throw sneakyThrow(varE);
      }
   }

   private static int y_(int var0, int var1) {
      if (c_y) {
         return var0 - 1;
      } else {
         c_x++;
         int var2 = c_x / var1;
         if (var2 >= var0 - 1) {
            c_y = true;
            var2 = var0 - 1;
         }

         return var2;
      }
   }

   private static void z_() {
      try {
         n_c_4 = e_(l.a(55, 51, true));

         for (int var0 = 0; var0 < e_c_1.length; var0++) {
            e_c_1[var0] = Image.createImage(l.c(7, false, false).concat(String.valueOf(n_c_4[var0])).concat(l.d()));
         }
      } catch (IOException varE) {
         throw sneakyThrow(varE);
      }
   }

   private static void o_() {
      a(l.a(115, 48, true));
      l0 = a_2(1, 544);
      l1_c = a_2(545, 560);
      l2 = a_2(1105, 523);
      l3 = a_2(1628, 486);
      l4 = a_2(2114, 507);
      l5 = a_2(2621, 529);
      l6 = a_2(3150, 461);
      l7 = a_2(3611, 403);
      l8 = a_2(4014, 540);
      l19 = a_2(4554, 571);
      l20 = a_2(5125, 592);
      l21 = a_2(5717, 586);
      l22 = a_2(6303, 504);
      l23 = a_2(6807, 572);
      l24 = a_2(7379, 535);
      l25 = a_2(7914, 524);
      l26 = a_2(8438, 590);
      l27 = a_2(9028, 409);
      l9 = a_2(9437, 89);
      l10 = a_2(9526, 143);
      l12 = a_2(9767, 142);
      l13 = a_2(9909, 121);
      l14 = a_2(10030, 437);
      b();
      a(l.a(114, 48, true));
      k10 = a_2(12674, 584);
      b();
   }

   private static void p_() {
      g_c_1 = null;
      D = null;
      a2 = null;
      q_c_1 = null;
      s_c_1 = null;
      t_c_1 = null;
      k();
   }

   private static void q_() {
      r_c_1 = new Image[10];
      a(l.a(114, 48, false));
      r_c_1[0] = a_2(17326, 79399);
      r_c_1[1] = a_2(96725, 79942);
      r_c_1[2] = a_2(176667, 72178);
      r_c_1[3] = a_2(248845, 83767);
      r_c_1[4] = a_2(332612, 85624);
      r_c_1[5] = a_2(418236, 78811);
      r_c_1[6] = a_2(497047, 91252);
      r_c_1[7] = a_2(588299, 84899);
      r_c_1[8] = a_2(673198, 84473);
      r_c_1[9] = a_2(757671, 91687);
      b();
   }

   private static RuntimeException sneakyThrow(Throwable var0) {
      b.<RuntimeException>sneakyThrow0(var0);
      return null;
   }

   private static <T extends Throwable> void sneakyThrow0(Throwable var0) throws T {
      throw (T)var0;
   }
   // ===================== Ayenaye in-game options (PC port) =====================
   private static final int AY_BASE = 542;
   private static final String[] AY_LABELS = new String[]{
      "AYENAYE", "DISPLAY", "AUDIO", "KEYBOARD", "ASPECT RATIO", "CONTROLLER", "ABOUT",
      "SCALING FILTER", "NEAREST", "BILINEAR", "KEEP ASPECT RATIO", "FULLSCREEN",
      "FPS COUNTER", "WINDOW SIZE", "FIT SCREEN", "1X", "2X", "3X", "4X", "720P", "1080P", "1440P", "4K",
      "MASTER VOLUME", "MUTE", "KEY MAPPING", "RESET KEYS", "RESET SETTINGS",
      "ORIGINAL 352X416 PITCH GEOMETRY", "IS UNCHANGED IN THIS BUILD.",
      "WIDESCREEN THAT SHOWS MORE PITCH", "IS PLANNED FOR A LATER UPDATE.",
      "NO GAMEPAD SUPPORT IN THIS BUILD.", "KEYBOARD ONLY.",
      "AYENAYE OPTIONS - PC PORT", "SETTINGS ARE SAVED TO PC PREFS.",
      "ENGINE CADENCE ABOUT 16 TICKS/S.", "ORIGINAL GAME DATA UNTOUCHED."
   };
   private static final short[] AY_MAIN = {120, 121, 122, 123, 124, 125, 126, 127};
   private static final short[] AY_DISPLAY = {128, 129, 130, 131, 132, 133};
   private static final short[] AY_AUDIO = {134, 135, 136};
   private static final short[] AY_KEYBOARD = {137, 138, 139};
   private static final short[] AY_ASPECT = {140, 141, 142, 143, 144};
   private static final short[] AY_CONTROLLER = {145, 146, 147};
   private static final short[] AY_ABOUT = {148, 149, 150, 151, 152};
   private static boolean ayReady;

   private static final void ayInit() {
      if (ayReady) return;
      ayReady = true;
      javax.microedition.lcdui.Display.getDisplay(null);
      if (a_c_1 != null && a_c_1.length == 357) {
         short[] n = new short[357 + 102];
         System.arraycopy(a_c_1, 0, n, 0, 357);
         int p = 357;
         // 119: OPTIONS menu entry -> state 86
         n[p++] = 542; n[p++] = -1; n[p++] = (short)(86 << 4);
         // 120..127: main Ayenaye list
         n[p++] = 543; n[p++] = -1; n[p++] = (short)(93 << 4); // DISPLAY
         n[p++] = 544; n[p++] = -1; n[p++] = (short)(94 << 4); // AUDIO
         n[p++] = 546; n[p++] = -1; n[p++] = (short)(87 << 4); // ASPECT RATIO
         n[p++] = 545; n[p++] = -1; n[p++] = (short)(95 << 4); // KEYBOARD
         n[p++] = 547; n[p++] = -1; n[p++] = (short)(91 << 4); // CONTROLLER
         n[p++] = 569; n[p++] = -1; n[p++] = (short)(90 << 4); // RESET SETTINGS
         n[p++] = 548; n[p++] = -1; n[p++] = (short)(92 << 4); // ABOUT
         n[p++] = 3;   n[p++] = -1; n[p++] = 2;                // BACK
         // 128..133: DISPLAY list
         n[p++] = 549; n[p++] = 550; n[p++] = (short)(1 | (40 << 4)); // SCALING FILTER
         n[p++] = 552; n[p++] = 248; n[p++] = (short)(1 | (42 << 4)); // KEEP ASPECT RATIO
         n[p++] = 553; n[p++] = 248; n[p++] = (short)(1 | (44 << 4)); // FULLSCREEN
         n[p++] = 554; n[p++] = 248; n[p++] = (short)(1 | (46 << 4)); // FPS COUNTER
         n[p++] = 555; n[p++] = 556; n[p++] = (short)(1 | (52 << 4)); // WINDOW SIZE
         n[p++] = 3;   n[p++] = -1;  n[p++] = 2;                       // BACK
         // 134..136: AUDIO list
         n[p++] = 565; n[p++] = -1;  n[p++] = (short)(1 | (48 << 4)); // MASTER VOLUME
         n[p++] = 566; n[p++] = 248; n[p++] = (short)(1 | (50 << 4)); // MUTE
         n[p++] = 3;   n[p++] = -1;  n[p++] = 2;                       // BACK
         // 137..139: KEYBOARD list
         n[p++] = 567; n[p++] = -1; n[p++] = (short)(88 << 4); // KEY MAPPING
         n[p++] = 568; n[p++] = -1; n[p++] = (short)(89 << 4); // RESET KEYS
         n[p++] = 3;   n[p++] = -1; n[p++] = 2;                // BACK
         // 140..144: ASPECT RATIO info
         n[p++] = 570; n[p++] = -1; n[p++] = (short)32768;
         n[p++] = 571; n[p++] = -1; n[p++] = (short)32768;
         n[p++] = 572; n[p++] = -1; n[p++] = (short)32768;
         n[p++] = 573; n[p++] = -1; n[p++] = (short)32768;
         n[p++] = 3;   n[p++] = -1; n[p++] = 2;
         // 145..147: CONTROLLER info
         n[p++] = 574; n[p++] = -1; n[p++] = (short)32768;
         n[p++] = 575; n[p++] = -1; n[p++] = (short)32768;
         n[p++] = 3;   n[p++] = -1; n[p++] = 2;
         // 148..152: ABOUT info
         n[p++] = 576; n[p++] = -1; n[p++] = (short)32768;
         n[p++] = 577; n[p++] = -1; n[p++] = (short)32768;
         n[p++] = 578; n[p++] = -1; n[p++] = (short)32768;
         n[p++] = 579; n[p++] = -1; n[p++] = (short)32768;
         n[p++] = 3;   n[p++] = -1; n[p++] = 2;
         a_c_1 = n;
      }

      if (a_c_2 != null && a_c_2.length > 15) {
         short[] ol = a_c_2[15];
         if (ol != null && ol.length == 7 && ol[4] == 15) {
            a_c_2[15] = new short[]{13, 14, 84, 53, 15, 119, 54, 56};
         }
      }

      aySyncFromDisplay();
      ayEnsureLabels();
   }

   private static final void ayEnsureLabels() {
      if (a_c_13 == null || a_c_13.length < 540) return;
      if (a_c_13.length >= AY_BASE + AY_LABELS.length) return;
      String[] n = new String[AY_BASE + AY_LABELS.length];
      System.arraycopy(a_c_13, 0, n, 0, Math.min(a_c_13.length, AY_BASE));
      System.arraycopy(AY_LABELS, 0, n, AY_BASE, AY_LABELS.length);
      a_c_13 = n;
   }

   private static final void aySyncFromDisplay() {
      if (b_c_2 == null || b_c_2.length < 54) return;
      b_c_2[40] = javax.microedition.lcdui.Display.getScalingMode();
      b_c_2[42] = javax.microedition.lcdui.Display.getKeepAspect() ? 1 : 0;
      b_c_2[44] = javax.microedition.lcdui.Display.getFullscreen() ? 1 : 0;
      b_c_2[46] = javax.microedition.lcdui.Display.getShowFps() ? 1 : 0;
      b_c_2[48] = javax.microedition.lcdui.Display.getMasterVolume();
      b_c_2[50] = javax.microedition.lcdui.Display.getMuted() ? 1 : 0;
      b_c_2[52] = javax.microedition.lcdui.Display.getWindowPreset();
   }

   private static final void ayOnOption(int var0, int var1) {
      switch (var0) {
         case 40:
            javax.microedition.lcdui.Display.setScalingMode(var1);
            break;
         case 42:
            javax.microedition.lcdui.Display.setKeepAspect(var1 == 1);
            break;
         case 44:
            javax.microedition.lcdui.Display.setFullscreen(var1 == 1);
            break;
         case 46:
            javax.microedition.lcdui.Display.setShowFps(var1 == 1);
            break;
         case 48:
            javax.microedition.lcdui.Display.setMasterVolume(var1);
            break;
         case 50:
            javax.microedition.lcdui.Display.setMuted(var1 == 1);
            break;
         case 52:
            javax.microedition.lcdui.Display.setWindowPreset(var1);
            break;
      }
   }

   private static final void ayApplyDefaults() {
      javax.microedition.lcdui.Display.resetAllSettings();
      aySyncFromDisplay();
   }

   private static final void ayEnter(short[] var0) {
      aySyncFromDisplay();
      c_c_11 = var0;
      k(-1);
      n_c_3 = 3;
   }

   private static final void ayPaint(int var0) {
      p();
      d(true);
      if ((av & -2) != 0) {
         if (a_c_17 == 0) {
            j(0, 6715272);
            k(var0, al);
            A();
         } else {
            f.v();
            i(var0);
         }
      }

      a((String[]) null);
      d();
   }

}