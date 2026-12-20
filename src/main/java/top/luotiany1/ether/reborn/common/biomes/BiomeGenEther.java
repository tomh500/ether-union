package top.luotiany1.ether.reborn.common.biomes;

import top.luotiany1.ether.reborn.common.gen.WorldGenEtherTrees;
import java.util.Random;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.feature.WorldGenerator;

public class BiomeGenEther
extends BiomeGenBase {
    private static final WorldGenEtherTrees theTree = new WorldGenEtherTrees(false);

    public BiomeGenEther(int par1) {
        super(par1);
        this.setBiomeName("Reborn Ether");
        this.theBiomeDecorator.treesPerChunk = 5;
        this.theBiomeDecorator.flowersPerChunk = 20;
    }

    public int getSkyColorByTemp(float f) {
        return 3357410;
    }

    public WorldGenerator getRandomWorldGenForTrees(Random rand) {
        return rand.nextInt(5) > 0 ? theTree : this.worldGeneratorTrees;
    }
}

