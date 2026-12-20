package top.luotiany1.ether.reborn.common.biomes;

import top.luotiany1.ether.reborn.common.biomes.EtherBiomeDecorator;
import net.minecraft.world.biome.BiomeGenBase;

public abstract class EtherGenBase
extends BiomeGenBase {
    public EtherBiomeDecorator I = this.createBiomeDecorator();
    public EtherBiomeDecorator EtherBiomeDecorator;

    public EtherGenBase(int par1) {
        super(par1);
    }

    public EtherBiomeDecorator createBiomeDecorator() {
        return new EtherBiomeDecorator(this);
    }
}

