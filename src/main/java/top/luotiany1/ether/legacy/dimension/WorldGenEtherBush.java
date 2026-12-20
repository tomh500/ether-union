package top.luotiany1.ether.legacy.dimension;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.client.mod_olympian;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGenEtherBush
extends WorldGenerator {
    public boolean generate(World par1World, Random par2Random, int par3, int par4, int par5) {
        for (int var6 = 0; var6 < 10; ++var6) {
            int var9;
            int var8;
            int var7 = par3 + par2Random.nextInt(8) - par2Random.nextInt(8);
            if (!par1World.isAirBlock(var7, var8 = par4 + par2Random.nextInt(4) - par2Random.nextInt(4), var9 = par5 + par2Random.nextInt(8) - par2Random.nextInt(8))) continue;
            int var10 = 1 + par2Random.nextInt(par2Random.nextInt(3) + 1);
            for (int var11 = 0; var11 < var10; ++var11) {
                if (!mod_olympian.GreenApple.canBlockStay(par1World, var7, var8 + var11, var9)) continue;
                Legacy.setBlock(par1World, var7, var8 + var11, var9, Legacy.id(mod_olympian.GreenApple));
            }
        }
        return true;
    }
}

