package top.luotiany1.ether.legacy.dimension;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.client.mod_olympian;
import top.luotiany1.ether.legacy.dimension.WorldGenGlowTree;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGenGlowForest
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
        if (distanceToAir > 3) {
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
        if (!(this.LocationIsValidSpawn(world, i, j, k) && this.LocationIsValidSpawn(world, i + 30, j, k) && this.LocationIsValidSpawn(world, i + 30, j, k + 30) && this.LocationIsValidSpawn(world, i, j, k + 30))) {
            return false;
        }
        WorldGenGlowTree.addGlowTree(world, rand, i + 10, j + 1, k + 11, j);
        WorldGenGlowTree.addGlowTree(world, rand, i + 15, j + 1, k + 8, j);
        WorldGenGlowTree.addGlowTree(world, rand, i + 30, j + 1, k + 10, j);
        WorldGenGlowTree.addGlowTree(world, rand, i + 40, j + 1, k + 11, j);
        WorldGenGlowTree.addGlowTree(world, rand, i + 50, j + 1, k + 14, j);
        WorldGenGlowTree.addGlowTree(world, rand, i + 60, j + 1, k + 17, j);
        WorldGenGlowTree.addGlowTree(world, rand, i + 10, j + 1, k + 20, j);
        WorldGenGlowTree.addGlowTree(world, rand, i + 39, j + 1, k + 30, j);
        WorldGenGlowTree.addGlowTree(world, rand, i + 32, j + 1, k + 40, j);
        WorldGenGlowTree.addGlowTree(world, rand, i + 86, j + 1, k + 50, j);
        WorldGenGlowTree.addGlowTree(world, rand, i + 57, j + 1, k + 60, j);
        WorldGenGlowTree.addGlowTree(world, rand, i + 23, j + 1, k + 70, j);
        WorldGenGlowTree.addGlowTree(world, rand, i + 78, j + 1, k + 56, j);
        return true;
    }
}

