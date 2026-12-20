package top.luotiany1.ether.tools;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import java.io.*;
import java.lang.reflect.*;
import java.util.*;
import java.util.jar.*;
import net.minecraft.launchwrapper.Launch;
import cpw.mods.fml.common.asm.transformers.deobf.FMLDeobfuscatingRemapper;

@Mod(modid = "etherdevexport", name = "Ether Development Export", version = "1")
public class ExportDev {
    @Mod.EventHandler
    public void export(FMLPreInitializationEvent event) throws Exception {
        Method transform = Launch.classLoader.getClass().getDeclaredMethod(
            "runTransformers", String.class, String.class, byte[].class);
        transform.setAccessible(true);
        Set<String> seen = new HashSet<String>();
        int count = 0;
        try (JarOutputStream output = new JarOutputStream(new FileOutputStream(System.getProperty("ether.export.output")))) {
            for (String input : System.getProperty("ether.export.inputs").split(";")) {
                try (JarFile jar = new JarFile(input)) {
                    Enumeration<JarEntry> entries = jar.entries();
                    while (entries.hasMoreElements()) {
                        JarEntry entry = entries.nextElement();
                        if (!entry.getName().endsWith(".class")) continue;
                        String name = entry.getName().substring(0, entry.getName().length() - 6);
                        String mapped = FMLDeobfuscatingRemapper.INSTANCE.map(name);
                        if (!seen.add(mapped)) continue;
                        byte[] raw;
                        try (InputStream stream = jar.getInputStream(entry);
                             ByteArrayOutputStream buffer = new ByteArrayOutputStream()) {
                            byte[] chunk = new byte[8192];
                            int n;
                            while ((n = stream.read(chunk)) != -1) buffer.write(chunk, 0, n);
                            raw = buffer.toByteArray();
                        }
                        byte[] bytes = (byte[]) transform.invoke(Launch.classLoader,
                            name.replace('/', '.'), mapped.replace('/', '.'), raw);
                        if (bytes == null) throw new IOException("No bytecode for " + name);
                        output.putNextEntry(new JarEntry(mapped + ".class"));
                        output.write(bytes);
                        output.closeEntry();
                        count++;
                    }
                }
            }
        }
        System.out.println("ETHER_DEV_EXPORT_OK classes=" + count);
        cpw.mods.fml.common.FMLCommonHandler.instance().exitJava(0, false);
    }
}
