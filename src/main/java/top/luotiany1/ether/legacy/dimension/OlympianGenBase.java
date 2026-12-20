package top.luotiany1.ether.legacy.dimension;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.dimension.OlympianBiomeDecorator;
import net.minecraft.world.biome.BiomeGenBase;

public abstract class OlympianGenBase
extends BiomeGenBase {
    public OlympianBiomeDecorator theBiomeDecorator = this.createBiomeDecorator();
    public OlympianBiomeDecorator olympianbiomedecorator;

    public OlympianGenBase(int par1) {
        super(par1);
    }

    public OlympianBiomeDecorator createBiomeDecorator() {
        return new OlympianBiomeDecorator(this);
    }
}

