package top.luotiany1.ether.cognition;

import java.io.File;
import java.util.HashSet;
import java.util.Set;
import net.minecraftforge.common.config.Configuration;
import top.luotiany1.ether.EtherConfig;

public final class CognitionConfig {
    public static boolean enabled = true;
    public static boolean affectCreative = false;
    public static boolean clientDistortions = true;
    public static int[] heavenDimensions = {164};
    public static int exposureTicks = 1200, recoveryTicks = 2400, resistanceTicks = 6000;
    public static int currentMin = 1200, currentMax = 3600, lowerMin = 1200, lowerMax = 2400;
    public static int currentDurationMin = 300, currentDurationMax = 600, lowerDurationMin = 100, lowerDurationMax = 300;
    public static double inversionChance = .25, capChance = .05, teleportChance = .02, buffChance = .85;
    public static Set<String> materialDomains = new HashSet<String>();
    public static Set<String> extraMaterials = new HashSet<String>();
    public static Set<String> excludedMaterials = new HashSet<String>();

    private CognitionConfig() {}

    public static void load(File directory) {
        Configuration config = new Configuration(new File(directory, "ether-cognition.cfg"));
        config.load();
        enabled = config.getBoolean("enabled", "general", true, "Enable cognition, essence recipes and resistance. Server authoritative.");
        affectCreative = config.getBoolean("affectCreative", "general", false, "Apply exposure and impairments to creative players.");
        clientDistortions = config.getBoolean("clientDistortions", "general", true, "Allow input, camera, audio and visual distortions.");
        heavenDimensions = config.get("dimensions", "heavenDimensions", new int[]{EtherConfig.legacyDimension},
            "Recovery/essence heaven dimensions. Default: golden-lighter legacy Ether only. Add other mod dimensions here.").getIntList();
        for (int id : heavenDimensions)
            if (id == 0 || id == -1 || id == EtherConfig.netherDimension)
                throw new IllegalArgumentException("heavenDimensions cannot include Overworld, vanilla Nether or pseudo Nether: " + id);
        exposureTicks = seconds(config, "exposureSeconds", 60);
        recoveryTicks = seconds(config, "recoverySeconds", 120);
        resistanceTicks = seconds(config, "resistanceSeconds", 300);
        currentMin = seconds(config, "currentPoolMinSeconds", 60);
        currentMax = Math.max(currentMin, seconds(config, "currentPoolMaxSeconds", 180));
        lowerMin = seconds(config, "lowerPoolMinSeconds", 60);
        lowerMax = Math.max(lowerMin, seconds(config, "lowerPoolMaxSeconds", 120));
        currentDurationMin = seconds(config, "currentDurationMinSeconds", 15);
        currentDurationMax = Math.max(currentDurationMin, seconds(config, "currentDurationMaxSeconds", 30));
        lowerDurationMin = seconds(config, "lowerDurationMinSeconds", 5);
        lowerDurationMax = Math.max(lowerDurationMin, seconds(config, "lowerDurationMaxSeconds", 15));
        inversionChance = chance(config, "heavenInversionChance", .25);
        capChance = chance(config, "heavenCapUpgradeChance", .05);
        teleportChance = chance(config, "netherTeleportChance", .02);
        buffChance = chance(config, "netherPositiveBuffChance", .85);
        materialDomains = strings(config, "materialNamespaces", new String[]{"ether", "etherreborn"},
            "Material ownership for furnace conversion, independent of heaven dimension IDs. Conversion overrides existing smelting for matching items.");
        extraMaterials = strings(config, "extraMaterials", new String[0], "Additional registry IDs, e.g. othermod:heaven_crystal.");
        excludedMaterials = strings(config, "excludedMaterials", new String[0], "Registry IDs to exclude from furnace conversion.");
        config.save();
    }

    private static int seconds(Configuration config, String key, int value) {
        return config.getInt(key, "timing", value, 1, 86400, "Active gameplay seconds, at 20 TPS.") * 20;
    }

    private static double chance(Configuration config, String key, double value) {
        return Math.max(0, Math.min(1, config.get("essence", key, value, "Probability from 0 to 1.").getDouble(value)));
    }

    private static Set<String> strings(Configuration config, String key, String[] defaults, String comment) {
        Set<String> result = new HashSet<String>();
        for (String value : config.get("materials", key, defaults, comment).getStringList())
            if (!value.trim().isEmpty()) result.add(value.trim());
        return result;
    }

    public static boolean isHeaven(int dimension) {
        for (int id : heavenDimensions) if (id == dimension) return true;
        return false;
    }
}
