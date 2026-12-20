package top.luotiany1.ether.legacy.dimension;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.dimension.OlympianGenBase;
import top.luotiany1.ether.legacy.dimension.WorldGenEtherBigTrees;
import top.luotiany1.ether.legacy.entity.EntityAngelCreeper;
import top.luotiany1.ether.legacy.entity.EntityAngelWarrior;
import top.luotiany1.ether.legacy.entity.EntityCowOfHeaven;
import top.luotiany1.ether.legacy.entity.EntityDamon;
import top.luotiany1.ether.legacy.entity.EntityDarkAvenger;
import top.luotiany1.ether.legacy.entity.EntityFlyPig;
import java.util.Random;
import net.minecraft.world.biome.BiomeGenBase.SpawnListEntry;
import net.minecraft.world.gen.feature.WorldGenShrub;
import net.minecraft.world.gen.feature.WorldGenTrees;
import net.minecraft.world.gen.feature.WorldGenerator;

public class BiomeGenOlympian
extends OlympianGenBase {
    public static BiomeGenOlympian me = null;

    public BiomeGenOlympian(int par1) {
        super(par1);
        this.spawnableMonsterList.clear();
        this.spawnableCreatureList.clear();
        this.spawnableMonsterList.add(new SpawnListEntry(EntityFlyPig.class, 3, 4, 5));
        this.spawnableMonsterList.add(new SpawnListEntry(EntityCowOfHeaven.class, 3, 4, 5));
        this.spawnableMonsterList.add(new SpawnListEntry(EntityAngelCreeper.class, 3, 4, 5));
        this.spawnableMonsterList.add(new SpawnListEntry(EntityDarkAvenger.class, 3, 4, 5));
        this.spawnableMonsterList.add(new SpawnListEntry(EntityAngelWarrior.class, 3, 4, 5));
        this.spawnableCreatureList.add(new SpawnListEntry(EntityDamon.class, 1, 1, 1));
        this.theBiomeDecorator.treesPerChunk = 2;
        me = this;
    }

    public WorldGenerator getRandomWorldGenForTrees(Random par1Random) {
        return par1Random.nextInt(10) == 0 ? this.worldGeneratorBigTree : (par1Random.nextInt(2) == 0 ? new WorldGenShrub(3, 0) : (par1Random.nextInt(3) == 0 ? new WorldGenEtherBigTrees() : new WorldGenTrees(false, 4 + par1Random.nextInt(7), 3, 3, true)));
    }

    public int getSkyColorByTemp(float f) {
        return 3482348;
    }
}

