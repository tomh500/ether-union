package top.luotiany1.ether.reborn.common.biomes;

import top.luotiany1.ether.reborn.client.entity.EntityElfRed;
import top.luotiany1.ether.reborn.client.entity.EntityElfYellow;
import top.luotiany1.ether.reborn.client.entity.EntityGhasquid;
import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.world.biome.BiomeGenBase;

public class BiomeGenNether
extends BiomeGenBase {
    public BiomeGenNether(int par1) {
        super(par1);
        this.setBiomeName("Pseudo Nether");
        this.setDisableRain();
        this.setTemperatureRainfall(2.0f, 0.0f);
        this.spawnableMonsterList.clear();
        this.spawnableCreatureList.clear();
        this.spawnableWaterCreatureList.clear();
        this.spawnableCaveCreatureList.clear();
        this.spawnableMonsterList.add(new BiomeGenBase.SpawnListEntry(EntityGhasquid.class, 50, 4, 4));
        this.spawnableMonsterList.add(new BiomeGenBase.SpawnListEntry(EntityPigZombie.class, 100, 4, 4));
        this.spawnableMonsterList.add(new BiomeGenBase.SpawnListEntry(EntityMagmaCube.class, 1, 4, 4));
        this.spawnableCreatureList.add(new BiomeGenBase.SpawnListEntry(EntityElfRed.class, 10, 1, 2));
        this.spawnableMonsterList.add(new BiomeGenBase.SpawnListEntry(EntityElfYellow.class, 10, 1, 2));
    }
}

