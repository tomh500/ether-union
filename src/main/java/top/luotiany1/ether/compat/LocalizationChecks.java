package top.luotiany1.ether.compat;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.*;

@SideOnly(Side.CLIENT)
public final class LocalizationChecks {
    public static void run() {
        Set<String> chinese = new HashSet<String>();
        for (String domain : new String[]{"ether", "etherlegacy"}) {
            String path = "/assets/" + domain + "/lang/zh_CN.lang";
            InputStream stream = LocalizationChecks.class.getResourceAsStream(path);
            if (stream == null) throw new AssertionError("Missing language resource: " + path);
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    int separator = line.indexOf('=');
                    if (separator > 0 && line.substring(separator + 1).trim().length() > 0)
                        chinese.add(line.substring(0, separator).trim());
                }
            } catch (IOException error) { throw new RuntimeException(error); }
        }
        Set<String> missing = new TreeSet<String>();
        int count = 0;
        for (Object value : Item.itemRegistry) {
            Item item = (Item)value;
            String name = Item.itemRegistry.getNameForObject(item);
            if (name == null || !(name.startsWith("ether:") || name.startsWith("etherreborn:"))) continue;
            List<ItemStack> variants = new ArrayList<ItemStack>();
            item.getSubItems(item, CreativeTabs.tabAllSearch, variants);
            if (variants.isEmpty()) variants.add(new ItemStack(item));
            for (ItemStack stack : variants) {
                String key = item.getUnlocalizedName(stack) + ".name";
                if (!chinese.contains(key)) missing.add(name + " -> " + key);
                count++;
            }
        }
        if (!missing.isEmpty()) {
            for (String key : missing) System.out.println("ETHER_LOCALIZATION_MISSING " + key);
            throw new AssertionError("Missing Chinese item/block translations: " + missing.size());
        }
        System.out.println("ETHER_LOCALIZATION_OK stacks=" + count + " keys=" + chinese.size());
    }
}
