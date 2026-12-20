package top.luotiany1.ether.tools;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.jar.*;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;

public final class Remap {
    private final Map<String, String> classes = new HashMap<String, String>();
    private final Map<String, String> fields = new HashMap<String, String>();
    private final Map<String, String> methods = new HashMap<String, String>();
    private final Map<String, String[]> parents = new HashMap<String, String[]>();
    private final Map<String, String> global = new HashMap<String, String>();

    private static Map<String, String> csv(Path path) throws IOException {
        Map<String, String> values = new HashMap<String, String>();
        for (String line : Files.readAllLines(path, StandardCharsets.UTF_8)) {
            String[] cells = line.split(",", 3);
            if (cells.length > 1) values.put(cells[0], cells[1]);
        }
        return values;
    }

    private void hierarchy(Path path) throws IOException {
        try (JarFile jar = new JarFile(path.toFile())) {
            for (Enumeration<JarEntry> e = jar.entries(); e.hasMoreElements();) {
                JarEntry entry = e.nextElement();
                if (!entry.getName().endsWith(".class")) continue;
                try (InputStream in = jar.getInputStream(entry)) {
                    ClassReader reader = new ClassReader(in);
                    String[] interfaces = reader.getInterfaces();
                    String[] all = new String[interfaces.length + 1];
                    all[0] = reader.getSuperName();
                    System.arraycopy(interfaces, 0, all, 1, interfaces.length);
                    parents.put(reader.getClassName(), all);
                }
            }
        }
    }

    private String resolve(Map<String, String> values, String owner, String member, Set<String> seen) {
        if (owner == null || !seen.add(owner)) return null;
        String found = values.get(owner + "/" + member);
        if (found != null) return found;
        String[] supers = parents.get(owner);
        if (supers != null)
            for (String parent : supers) {
                found = resolve(values, parent, member, seen);
                if (found != null) return found;
            }
        return null;
    }

    private void old(Path conf) throws IOException {
        Map<String, String> packages = csv(conf.resolve("packages.csv"));
        Map<String, String> fieldNames = csv(conf.resolve("fields.csv"));
        Map<String, String> methodNames = csv(conf.resolve("methods.csv"));
        for (String line : Files.readAllLines(conf.resolve("joined.srg"), StandardCharsets.UTF_8)) {
            String[] p = line.split(" ");
            if (p[0].equals("CL:")) {
                String simple = p[2].substring(p[2].lastIndexOf('/') + 1);
                String base = simple.split("\\$")[0];
                classes.put(p[1], packages.containsKey(base) ? packages.get(base) + "/" + simple : p[2]);
            } else if (p[0].equals("FD:")) {
                String srg = p[2].substring(p[2].lastIndexOf('/') + 1);
                fields.put(p[1], fieldNames.containsKey(srg) ? fieldNames.get(srg) : srg);
            } else if (p[0].equals("MD:")) {
                String srg = p[3].substring(p[3].lastIndexOf('/') + 1);
                methods.put(p[1] + p[2], methodNames.containsKey(srg) ? methodNames.get(srg) : srg);
            }
        }
    }

    private void write(Path input, Path output) throws IOException {
        final Remapper mapper = new Remapper() {
            @Override public String map(String name) {
                return classes.containsKey(name) ? classes.get(name) : name;
            }
            @Override public String mapFieldName(String owner, String name, String desc) {
                if (global.containsKey(name)) return global.get(name);
                String mapped = resolve(fields, owner, name, new HashSet<String>());
                return mapped == null ? name : mapped;
            }
            @Override public String mapMethodName(String owner, String name, String desc) {
                if (global.containsKey(name)) return global.get(name);
                String mapped = resolve(methods, owner, name + desc, new HashSet<String>());
                return mapped == null ? name : mapped;
            }
        };
        try (JarFile jar = new JarFile(input.toFile());
             JarOutputStream out = new JarOutputStream(Files.newOutputStream(output))) {
            Set<String> seen = new HashSet<String>();
            for (Enumeration<JarEntry> e = jar.entries(); e.hasMoreElements();) {
                JarEntry entry = e.nextElement();
                if (entry.isDirectory() || entry.getName().matches("META-INF/.*\\.(SF|RSA|DSA)")) continue;
                byte[] data;
                try (InputStream in = jar.getInputStream(entry); ByteArrayOutputStream buffer = new ByteArrayOutputStream()) {
                    byte[] block = new byte[8192];
                    int n;
                    while ((n = in.read(block)) != -1) buffer.write(block, 0, n);
                    data = buffer.toByteArray();
                }
                String name = entry.getName();
                if (name.endsWith(".class")) {
                    ClassReader reader = new ClassReader(data);
                    ClassWriter writer = new ClassWriter(0);
                    reader.accept(new RemappingClassAdapter(writer, mapper) {
                        @Override public void visitInnerClass(String name, String outerName, String innerName, int access) {
                            String mapped = mapper.map(name);
                            if (mapped.contains("$")) innerName = mapped.substring(mapped.lastIndexOf('$') + 1);
                            super.visitInnerClass(name, outerName, innerName, access);
                        }
                    }, ClassReader.EXPAND_FRAMES);
                    data = writer.toByteArray();
                    name = mapper.map(reader.getClassName()) + ".class";
                }
                if (!seen.add(name)) continue;
                out.putNextEntry(new JarEntry(name));
                out.write(data);
                out.closeEntry();
            }
        }
        System.out.println("REMAP_OK " + output);
    }

    public static void main(String[] args) throws Exception {
        Remap remap = new Remap();
        String mode = args[0];
        Path mappings = Paths.get(args[1]);
        Path input = Paths.get(args[2]);
        Path output = Paths.get(args[3]);
        remap.hierarchy(input);
        for (int i = 4; i < args.length; i++) remap.hierarchy(Paths.get(args[i]));
        if (mode.equals("old")) {
            remap.old(mappings);
        } else if (mode.equals("dev")) {
            remap.global.putAll(csv(mappings.resolve("fields.csv")));
            remap.global.putAll(csv(mappings.resolve("methods.csv")));
        } else if (mode.equals("srg")) {
            final Map<String, String> names = csv(mappings.resolve("fields.csv"));
            names.putAll(csv(mappings.resolve("methods.csv")));
            try (JarFile jar = new JarFile(args[4])) {
                for (Enumeration<JarEntry> e = jar.entries(); e.hasMoreElements();) {
                    JarEntry entry = e.nextElement();
                    if (!entry.getName().endsWith(".class")) continue;
                    try (InputStream stream = jar.getInputStream(entry)) {
                        ClassReader reader = new ClassReader(stream);
                        final String owner = reader.getClassName();
                        reader.accept(new ClassVisitor(Opcodes.ASM5) {
                            @Override public FieldVisitor visitField(int access, String name, String desc, String signature, Object value) {
                                if (names.containsKey(name)) remap.fields.put(owner + "/" + names.get(name), name);
                                return null;
                            }
                            @Override public MethodVisitor visitMethod(int access, String name, String desc, String signature, String[] exceptions) {
                                if (names.containsKey(name)) remap.methods.put(owner + "/" + names.get(name) + desc, name);
                                return null;
                            }
                        }, ClassReader.SKIP_CODE);
                    }
                }
            }
            remap.hierarchy(mappings.getParent().resolve("forge-1.7.10-mcp.jar"));
        } else {
            throw new IllegalArgumentException(mode);
        }
        remap.write(input, output);
    }
}
