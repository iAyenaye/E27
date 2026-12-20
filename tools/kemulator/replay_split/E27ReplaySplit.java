package emulator.custom;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/** Experimental, stock-cadence extraction. Not a higher-FPS mode or a MIDP JAR patch. */
public final class E27ReplaySplit implements Opcodes {
    private static final String STOCK_F = "52135c0d48e8f96708fa9479cddecc83fda36199d68460f2ae6dc21c7aee5ac0";

    private E27ReplaySplit() { }

    /** Wrap the stock f class loader before the existing emulator processing and tracing. */
    static ClassVisitor instrument(String name, byte[] bytes, ClassVisitor next) {
        if (!"f".equals(name) || !Boolean.getBoolean("e27.replaySplit")) return next;
        if (!STOCK_F.equals(digest(bytes))) {
            throw new IllegalArgumentException("e27.replaySplit requires the stock E27 f.class");
        }
        return new ClassNode(ASM5) {
            @Override public void visitEnd() {
                MethodNode render = null;
                for (Object value : methods) {
                    MethodNode m = (MethodNode) value;
                    if ("v".equals(m.name) && "()V".equals(m.desc)) render = m;
                    if (m.name.startsWith("e27$")) throw new IllegalStateException("Unexpected e27$ method");
                }
                if (render == null || (render.access & ACC_STATIC) == 0 || !render.tryCatchBlocks.isEmpty()) {
                    throw new IllegalStateException("Unexpected stock renderer");
                }
                // Later extraction first so the original ordinal of the earlier one stays valid.
                extract(render, 1933, 1964, "e27$recordReplay", "([I)V", new int[] {4}, new int[] {ALOAD}, -1);
                extract(render, 740, 864, "e27$advanceReplay", "(ZZZZ)V", new int[] {13, 15, 16, 17},
                        new int[] {ILOAD, ILOAD, ILOAD, ILOAD}, 18);
                accept(next);
            }

            private void extract(MethodNode origin, int first, int after, String helper, String desc,
                                 int[] arguments, int[] loadOpcodes, int scratch) {
                AbstractInsnNode start = at(origin.instructions, first);
                AbstractInsnNode end = at(origin.instructions, after);
                require(end.getOpcode() == GETSTATIC && (start.getOpcode() == GETSTATIC || start.getOpcode() == ILOAD));
                // Keep labels immediately before start at the call site, and labels before end at the join.
                AbstractInsnNode stop = end;
                while (stop.getPrevious() != null && stop.getPrevious().getOpcode() < 0) stop = stop.getPrevious();
                InsnList code = new InsnList();
                Map<LabelNode, LabelNode> labels = new HashMap<>();
                LabelNode done = new LabelNode();
                for (AbstractInsnNode node = stop; node != end; node = node.getNext()) {
                    if (node instanceof LabelNode) labels.put((LabelNode) node, done);
                }
                for (AbstractInsnNode node = start; node != stop; node = node.getNext()) {
                    if (node instanceof LabelNode) labels.put((LabelNode) node, new LabelNode());
                }
                for (AbstractInsnNode node : origin.instructions.toArray()) {
                    boolean move = inRange(node, start, stop);
                    if (node instanceof JumpInsnNode) {
                        LabelNode target = ((JumpInsnNode) node).label;
                        require(move ? labels.containsKey(target) : !inRange(target, start, stop));
                    } else if (node instanceof TableSwitchInsnNode) {
                        TableSwitchInsnNode table = (TableSwitchInsnNode) node;
                        require(!move && !inRange(table.dflt, start, stop));
                        for (Object target : table.labels) require(!inRange((LabelNode) target, start, stop));
                    } else if (node instanceof LookupSwitchInsnNode) {
                        LookupSwitchInsnNode table = (LookupSwitchInsnNode) node;
                        require(!move && !inRange(table.dflt, start, stop));
                        for (Object target : table.labels) require(!inRange((LabelNode) target, start, stop));
                    }
                    if (!move || node instanceof FrameNode || node instanceof LineNumberNode) continue;
                    AbstractInsnNode copy = node.clone(labels);
                    if (copy instanceof VarInsnNode) {
                        VarInsnNode v = (VarInsnNode) copy;
                        int index = 0;
                        while (index < arguments.length && arguments[index] != v.var) index++;
                        require(index < arguments.length || (scratch >= 0 && v.var == scratch));
                        require(index == arguments.length ? v.getOpcode() == ILOAD || v.getOpcode() == ISTORE
                                : v.getOpcode() == loadOpcodes[index]);
                        v.var = index;
                    } else {
                        require(!(copy instanceof IincInsnNode));
                    }
                    code.add(copy);
                }
                code.add(done);
                code.add(new InsnNode(RETURN));
                MethodNode split = new MethodNode(ASM5, ACC_PRIVATE | ACC_STATIC, helper, desc, null, null);
                split.instructions = code;
                split.maxStack = origin.maxStack;
                split.maxLocals = arguments.length + (scratch >= 0 ? 1 : 0);

                InsnList call = new InsnList();
                for (int i = 0; i < arguments.length; i++) call.add(new VarInsnNode(loadOpcodes[i], arguments[i]));
                call.add(new MethodInsnNode(INVOKESTATIC, "f", helper, desc, false));
                origin.instructions.insertBefore(start, call);
                for (AbstractInsnNode node = start; node != stop; ) {
                    AbstractInsnNode following = node.getNext();
                    origin.instructions.remove(node);
                    node = following;
                }
                methods.add(split);
            }
        };
    }

    private static boolean inRange(AbstractInsnNode needle, AbstractInsnNode start, AbstractInsnNode stop) {
        for (AbstractInsnNode n = start; n != stop; n = n.getNext()) if (n == needle) return true;
        return false;
    }

    private static AbstractInsnNode at(InsnList list, int ordinal) {
        for (AbstractInsnNode n : list.toArray()) if (n.getOpcode() >= 0 && ordinal-- == 0) return n;
        throw new IllegalStateException("Missing stock E27 instruction");
    }

    private static void require(boolean expected) {
        if (!expected) throw new IllegalStateException("Unexpected stock E27 replay bytecode");
    }

    private static String digest(byte[] bytes) {
        try {
            StringBuilder hex = new StringBuilder();
            for (byte b : MessageDigest.getInstance("SHA-256").digest(bytes)) {
                hex.append(Character.forDigit((b >>> 4) & 15, 16)).append(Character.forDigit(b & 15, 16));
            }
            return hex.toString();
        } catch (NoSuchAlgorithmException e) { throw new AssertionError(e); }
    }
}
