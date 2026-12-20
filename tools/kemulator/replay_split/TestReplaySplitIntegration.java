package emulator.custom;
import emulator.Emulator;
import java.lang.reflect.*;
import java.nio.file.*;
import java.util.*;
import java.util.jar.*;
import org.apache.tools.zip.ZipFile;

/** Verifies the patched emulator class loader without launching the game. */
public final class TestReplaySplitIntegration {
    public static void main(String[] args) throws Exception {
        final boolean split = Boolean.getBoolean("e27.replaySplit");
        Emulator.midletJarPath = args[0];
        Emulator.jarClasses = new Vector();
        try (JarFile game = new JarFile(args[0])) {
            for (Enumeration<JarEntry> entries = game.entries(); entries.hasMoreElements();) {
                String name = entries.nextElement().getName();
                if (name.endsWith(".class")) {
                    Emulator.jarClasses.add(name.substring(0, name.length() - 6).replace('/', '.'));
                }
            }
        }
        ZipFile zip = new ZipFile(args[0]);
        Emulator.midletJar = zip;
        try {
            CustomClassLoader loader = new CustomClassLoader(TestReplaySplitIntegration.class.getClassLoader());
            Method load = CustomClassLoader.class.getDeclaredMethod("load", String.class);
            load.setAccessible(true);
            Files.write(Paths.get(args[1]), (byte[]) load.invoke(loader, "f"));
            Class<?> type = Class.forName("f", false, loader);
            if (type.getClassLoader() != loader) throw new AssertionError("wrong class loader");
            int helpers = 0;
            for (Method method : type.getDeclaredMethods()) {
                if (!method.getName().startsWith("e27$")) continue;
                if (!Modifier.isPrivate(method.getModifiers()) || !Modifier.isStatic(method.getModifiers())) {
                    throw new AssertionError(method);
                }
                helpers++;
            }
            if (helpers != (split ? 2 : 0)) throw new AssertionError("helper count " + helpers);
            System.out.println("Class-loader verification passed: trace=" + E27Trace.enabled() + ", split=" + split);
        } finally {
            Emulator.midletJar = null;
            zip.close();
        }
    }
}
