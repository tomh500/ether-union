package top.luotiany1.ether.legacy.dimension;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.dimension.EtherStructureBoss;
import top.luotiany1.ether.legacy.dimension.StructurePart;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class TempleOfEther
extends WorldGenerator {
    protected int[] GetValidSpawnBlocks() {
        return new int[]{0};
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
        EtherStructureBoss.addChestRoom(world, rand, i + 8, j + 0, k + 11, j);
        StructurePart.addMobSpawnerRoom(world, rand, i - 2, j + 0, k + 8, 0);
        StructurePart.addCorridor1(world, rand, i + 7, j + 0, k + 10, j);
        return true;
    }
}

