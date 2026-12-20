package emulator.custom;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.jar.*;
import java.lang.reflect.*;
import org.objectweb.asm.*;
public class TestSplit {
  public static void main(String[] argv) throws Exception {
    final Map<String, byte[]> cls = new HashMap<>();
    try (JarFile z = new JarFile(argv[0])) {
      for (Enumeration<JarEntry> e = z.entries(); e.hasMoreElements();) {
        JarEntry f = e.nextElement();
        if (!f.getName().endsWith(".class")) continue;
        ByteArrayOutputStream b = new ByteArrayOutputStream();
        try(InputStream in = z.getInputStream(f)) { byte[] buf = new byte[8192]; for(int n; (n = in.read(buf)) > 0;) b.write(buf, 0, n); }
        cls.put(f.getName().replace('/', '.').replaceFirst("\\.class$", ""), b.toByteArray());
      }
    }
    byte[] raw = cls.get("f");
    ClassWriter w = new ClassWriter(0);
    System.clearProperty("e27.replaySplit");
    if (E27ReplaySplit.instrument("f", raw, w) != w) throw new AssertionError("not opt-in");
    System.setProperty("e27.replaySplit", "true");
    try { E27ReplaySplit.instrument("f", new byte[8], w); throw new AssertionError("wrong hash accepted"); }
    catch(IllegalArgumentException expected) { }
    new ClassReader(raw).accept(E27ReplaySplit.instrument("f", raw, w), ClassReader.SKIP_DEBUG);
    byte[] result = w.toByteArray();
    cls.put("f", result);
    ClassLoader loader = new ClassLoader(TestSplit.class.getClassLoader()) {
      protected Class<?> findClass(String name) throws ClassNotFoundException {
        byte[] b = cls.get(name);
        if (b == null) throw new ClassNotFoundException(name);
        return defineClass(name, b, 0, b.length);
      }
    };
    Class<?> f = Class.forName("f", false, loader);
    for (String s : new String[]{"e27$recordReplay", "e27$advanceReplay"}) {
      Method m = f.getDeclaredMethod(s,s.endsWith("recordReplay") ? new Class[]{int[].class} : new Class[]{boolean.class,boolean.class,boolean.class,boolean.class});
      if (!Modifier.isPrivate(m.getModifiers()) || !Modifier.isStatic(m.getModifiers())) throw new AssertionError(s);
    }
    Files.write(Paths.get("output/f.class"), result);
    System.out.println("Opt-in/hash gates, stock-class transformation and -Xverify:all passed");
  }
}
