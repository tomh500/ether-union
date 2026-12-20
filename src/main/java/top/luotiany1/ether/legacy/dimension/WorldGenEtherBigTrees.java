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

public class WorldGenEtherBigTrees
extends WorldGenerator {
    protected int[] GetValidSpawnBlocks() {
        return new int[]{Legacy.id(mod_olympian.OlympianGrass)};
    }

    public boolean LocationIsValidSpawn(World world, int i, int j, int k) {
        int distanceToAir = 0;
        int checkID = Legacy.getBlockId(world, i, j, k);
        while (checkID != 0) {
            checkID = Legacy.getBlockId(world, i, j + ++distanceToAir, k);
        }
        if (distanceToAir > 0) {
            return false;
        }
        int blockID = Legacy.getBlockId(world, i, j += distanceToAir - 1, k);
        int blockIDAbove = Legacy.getBlockId(world, i, j + 1, k);
        int blockIDBelow = Legacy.getBlockId(world, i, j - 1, k);
        for (int x : this.GetValidSpawnBlocks()) {
            if (blockIDAbove != 0) {
                return false;
            }
            if (blockID == x) {
                return true;
            }
            if (blockID != Legacy.id(Blocks.snow_layer) || blockIDBelow != x) continue;
            return true;
        }
        return false;
    }

    public boolean generate(World world, Random rand, int i, int j, int k) {
        if (!(this.LocationIsValidSpawn(world, i, j, k) && this.LocationIsValidSpawn(world, i + 2, j, k) && this.LocationIsValidSpawn(world, i + 2, j, k + 2) && this.LocationIsValidSpawn(world, i, j, k + 2))) {
            return false;
        }
        Legacy.setBlock(world, i + 0, j + 4, k + 1, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 0, j + 4, k + 2, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 0, j + 4, k + 3, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 0, j + 4, k + 4, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 0, j + 4, k + 5, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 0, j + 5, k + 0, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 0, j + 5, k + 1, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 0, j + 5, k + 2, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 0, j + 5, k + 3, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 0, j + 5, k + 4, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 0, j + 5, k + 5, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 1, j + 4, k + 0, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 1, j + 4, k + 1, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 1, j + 4, k + 2, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 1, j + 4, k + 3, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 1, j + 4, k + 4, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 1, j + 4, k + 5, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 1, j + 4, k + 6, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 1, j + 5, k + 0, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 1, j + 5, k + 1, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 1, j + 5, k + 2, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 1, j + 5, k + 3, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 1, j + 5, k + 4, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 1, j + 5, k + 5, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 1, j + 5, k + 6, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 1, j + 6, k + 2, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 1, j + 6, k + 3, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 1, j + 6, k + 4, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 1, j + 7, k + 2, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 1, j + 7, k + 3, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 1, j + 7, k + 4, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 2, j + 4, k + 0, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 2, j + 4, k + 1, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 2, j + 4, k + 2, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 2, j + 4, k + 3, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 2, j + 4, k + 4, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 2, j + 4, k + 5, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 2, j + 4, k + 6, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 2, j + 5, k + 0, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 2, j + 5, k + 1, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 2, j + 5, k + 2, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 2, j + 5, k + 3, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 2, j + 5, k + 4, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 2, j + 5, k + 5, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 2, j + 5, k + 6, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 2, j + 6, k + 1, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 2, j + 6, k + 2, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 2, j + 6, k + 3, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 2, j + 6, k + 4, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 2, j + 6, k + 5, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 2, j + 7, k + 1, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 2, j + 7, k + 2, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 2, j + 7, k + 3, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 2, j + 7, k + 4, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 2, j + 7, k + 5, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 3, j + 0, k + 3, Legacy.id(mod_olympian.OlympianLog));
        Legacy.setBlock(world, i + 3, j + 1, k + 3, Legacy.id(mod_olympian.OlympianLog));
        Legacy.setBlock(world, i + 3, j + 2, k + 3, Legacy.id(mod_olympian.OlympianLog));
        Legacy.setBlock(world, i + 3, j + 3, k + 3, Legacy.id(mod_olympian.OlympianLog));
        Legacy.setBlock(world, i + 3, j + 4, k + 0, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 3, j + 4, k + 1, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 3, j + 4, k + 2, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 3, j + 4, k + 3, Legacy.id(mod_olympian.OlympianLog));
        Legacy.setBlock(world, i + 3, j + 4, k + 4, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 3, j + 4, k + 5, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 3, j + 4, k + 6, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 3, j + 5, k + 0, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 3, j + 5, k + 1, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 3, j + 5, k + 2, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 3, j + 5, k + 3, Legacy.id(mod_olympian.OlympianLog));
        Legacy.setBlock(world, i + 3, j + 5, k + 4, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 3, j + 5, k + 5, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 3, j + 5, k + 6, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 3, j + 6, k + 1, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 3, j + 6, k + 2, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 3, j + 6, k + 3, Legacy.id(mod_olympian.OlympianLog));
        Legacy.setBlock(world, i + 3, j + 6, k + 4, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 3, j + 6, k + 5, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 3, j + 7, k + 1, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 3, j + 7, k + 2, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 3, j + 7, k + 3, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 3, j + 7, k + 4, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 3, j + 7, k + 5, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 4, j + 4, k + 0, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 4, j + 4, k + 1, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 4, j + 4, k + 2, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 4, j + 4, k + 3, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 4, j + 4, k + 4, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 4, j + 4, k + 5, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 4, j + 4, k + 6, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 4, j + 5, k + 0, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 4, j + 5, k + 1, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 4, j + 5, k + 2, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 4, j + 5, k + 3, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 4, j + 5, k + 4, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 4, j + 5, k + 5, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 4, j + 6, k + 1, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 4, j + 6, k + 2, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 4, j + 6, k + 3, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 4, j + 6, k + 4, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 4, j + 6, k + 5, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 4, j + 7, k + 1, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 4, j + 7, k + 2, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 4, j + 7, k + 3, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 4, j + 7, k + 4, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 5, j + 4, k + 0, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 5, j + 4, k + 1, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 5, j + 4, k + 2, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 5, j + 4, k + 3, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 5, j + 4, k + 4, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 5, j + 4, k + 5, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 5, j + 5, k + 0, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 5, j + 5, k + 1, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 5, j + 5, k + 2, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 5, j + 5, k + 3, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 5, j + 5, k + 4, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 5, j + 5, k + 5, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 5, j + 6, k + 1, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 5, j + 6, k + 2, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 5, j + 6, k + 3, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 5, j + 6, k + 4, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 5, j + 6, k + 5, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 5, j + 7, k + 2, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 5, j + 7, k + 3, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 5, j + 7, k + 4, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 6, j + 4, k + 1, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 6, j + 4, k + 2, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 6, j + 4, k + 3, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 6, j + 4, k + 4, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 6, j + 4, k + 5, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 6, j + 5, k + 1, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 6, j + 5, k + 2, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 6, j + 5, k + 3, Legacy.id(mod_olympian.DarkLeaf));
        Legacy.setBlock(world, i + 6, j + 5, k + 4, Legacy.id(mod_olympian.DarkLeaf));
        return true;
    }
}

