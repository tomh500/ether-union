package top.luotiany1.ether;

import java.io.File;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.common.config.Configuration;

public final class EtherConfig {
    public static int legacyDimension = 164;
    public static int rebornDimension = 165;
    public static int netherDimension = 166;
    public static int legacyBiome = 237;
    public static int rebornBiome = 238;
    public static int netherBiome = 239;

    public static void load(File directory) {
        Configuration config = new Configuration(new File(directory, "ether-union.cfg"));
        config.load();
        legacyDimension = dimension(config, "legacyDimension", 164);
        rebornDimension = dimension(config, "rebornDimension", 165, legacyDimension);
        netherDimension = dimension(config, "rebornNetherDimension", 166, legacyDimension, rebornDimension);
        if (legacyDimension == rebornDimension || legacyDimension == netherDimension || rebornDimension == netherDimension)
            throw new IllegalStateException("Ether dimension IDs must be distinct");
        legacyBiome = biome(config, "legacyBiome", 237, -1);
        rebornBiome = biome(config, "rebornBiome", 238, legacyBiome);
        netherBiome = biome(config, "pseudoNetherBiome", 239, legacyBiome, rebornBiome);
        config.save();
    }

    private static int dimension(Configuration config, String name, int fallback, int... reserved) {
        if (!config.hasKey("dimensions", name)) {
            while (DimensionManager.isDimensionRegistered(fallback) || contains(reserved, fallback)) fallback++;
        }
        int value = config.get("dimensions", name, fallback).getInt();
        if (value == 0 || value == -1 || value == 1 || DimensionManager.isDimensionRegistered(value))
            throw new IllegalStateException("Occupied dimension ID for " + name + ": " + value);
        return value;
    }

    private static boolean contains(int[] values, int value) {
        for (int candidate : values) if (candidate == value) return true;
        return false;
    }

    private static int biome(Configuration config, String name, int fallback, int... reserved) {
        BiomeGenBase[] biomes = BiomeGenBase.getBiomeGenArray();
        if (!config.hasKey("biomes", name)) {
            while (fallback < 256 && (biomes[fallback] != null || contains(reserved, fallback))) fallback++;
        }
        int value = config.get("biomes", name, fallback).getInt();
        if (value < 0 || value >= 256 || biomes[value] != null || contains(reserved, value))
            throw new IllegalStateException("Occupied biome ID for " + name + ": " + value);
        return value;
    }
}
