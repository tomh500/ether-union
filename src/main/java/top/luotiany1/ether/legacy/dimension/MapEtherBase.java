package top.luotiany1.ether.legacy.dimension;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.world.chunk.IChunkProvider;

public class MapEtherBase {
    protected int range = 8;
    protected Random rand = new Random();
    protected World worldObj;

    public void generate(IChunkProvider par1IChunkProvider, World par2World, int par3, int par4, byte[] par5ArrayOfByte) {
        int k = this.range;
        this.worldObj = par2World;
        this.rand.setSeed(par2World.getSeed());
        long l = this.rand.nextLong();
        long i1 = this.rand.nextLong();
        for (int j1 = par3 - k; j1 <= par3 + k; ++j1) {
            for (int k1 = par4 - k; k1 <= par4 + k; ++k1) {
                long l1 = (long)j1 * l;
                long i2 = (long)k1 * i1;
                this.rand.setSeed(l1 ^ i2 ^ par2World.getSeed());
                this.recursiveGenerate(par2World, j1, k1, par3, par4, par5ArrayOfByte);
            }
        }
    }

    protected void recursiveGenerate(World par1World, int par2, int par3, int par4, int par5, byte[] par6ArrayOfByte) {
    }
}

