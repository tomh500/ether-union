package top.luotiany1.ether.legacy.dimension;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.client.mod_olympian;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class GreenApple
extends WorldGenerator {
    public boolean generate(World world, Random random, int i, int j, int k) {
        int l = Legacy.getBlockId(world, i, j - 1, k);
        if (l == Legacy.id(mod_olympian.OlympianGrass) || l == Legacy.id(mod_olympian.DarkDirt)) {
            if (j <= world.getHeight()) {
                Legacy.setBlock(world, i, j, k, Legacy.id(mod_olympian.GreenApple));
                int i1 = Legacy.getBlockId(world, i, j - 1, k);
                if (i1 == Legacy.id(mod_olympian.OlympianGrass) || i1 == Legacy.id(mod_olympian.DarkDirt)) {
                    Legacy.setBlock(world, i, j - 1, k, Legacy.id(mod_olympian.DarkDirt));
                }
            }
            return true;
        }
        return false;
    }
}

