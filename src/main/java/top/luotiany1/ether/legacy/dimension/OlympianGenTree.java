package top.luotiany1.ether.legacy.dimension;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.client.mod_olympian;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class OlympianGenTree
extends WorldGenerator {
    public boolean generate(World world, Random random, int i, int j, int k) {
        int l = random.nextInt(1) + 4;
        boolean flag = true;
        if (j < 1 || j + l + 1 > 256) {
            return false;
        }
        for (int i1 = j; i1 <= j + 1 + l; ++i1) {
            int byte0 = 1;
            if (i1 == j) {
                byte0 = 0;
            }
            if (i1 >= j + 1 + l - 2) {
                byte0 = 2;
            }
            for (int i2 = i - byte0; i2 <= i + byte0 && flag; ++i2) {
                for (int l2 = k - byte0; l2 <= k + byte0 && flag; ++l2) {
                    if (i1 >= 0 && i1 < 256) {
                        int j3 = Legacy.getBlockId(world, i2, i1, l2);
                        if (j3 == 0 || j3 == Legacy.id(mod_olympian.DarkLeaf)) continue;
                        flag = false;
                        continue;
                    }
                    flag = false;
                }
            }
        }
        if (!flag) {
            return false;
        }
        int j1 = Legacy.getBlockId(world, i, j - 1, k);
        if (j1 != Legacy.id(mod_olympian.DarkDirt) && j1 != Legacy.id(mod_olympian.OlympianGrass) || j >= 256 - l - 1) {
            return false;
        }
        Legacy.setBlock(world, i, j - 1, k, Legacy.id(mod_olympian.DarkDirt));
        for (int k1 = j - 3 + l; k1 <= j + l; ++k1) {
            int j2 = k1 - (j + l);
            int i3 = 1 - j2 / 2;
            for (int k3 = i - i3; k3 <= i + i3; ++k3) {
                int l3 = k3 - i;
                for (int i4 = k - i3; i4 <= k + i3; ++i4) {
                    int j4 = i4 - k;
                    if (Math.abs(l3) == i3 && Math.abs(j4) == i3 && (random.nextInt(2) == 0 || j2 == 0) || world.getBlock(k3, k1, i4).isOpaqueCube()) continue;
                    Legacy.setBlockAndMetadata(world, k3, k1, i4, Legacy.id(mod_olympian.DarkLeaf), 0);
                }
            }
        }
        for (int l1 = 0; l1 < l; ++l1) {
            int k2 = Legacy.getBlockId(world, i, j + l1, k);
            if (k2 != 0 && k2 != Legacy.id(mod_olympian.DarkLeaf)) continue;
            Legacy.setBlockAndMetadata(world, i, j + l1, k, Legacy.id(mod_olympian.OlympianLog), 0);
        }
        return true;
    }
}

