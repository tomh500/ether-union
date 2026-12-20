package top.luotiany1.ether.reborn.common.dimension;

import java.util.List;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.world.World;
import net.minecraft.world.gen.ChunkProviderHell;
import top.luotiany1.ether.reborn.common.CommonProxy;

public final class PseudoNetherChunks extends ChunkProviderHell {
    public PseudoNetherChunks(World world, long seed) { super(world, seed); }
    @Override public List getPossibleCreatures(EnumCreatureType type, int x, int y, int z) {
        return CommonProxy.Nether.getSpawnableList(type);
    }
}
