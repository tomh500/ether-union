package top.luotiany1.ether.legacy.dimension;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.client.mod_olympian;
import top.luotiany1.ether.legacy.dimension.EtherHouse1;
import top.luotiany1.ether.legacy.dimension.EtherHouse2;
import top.luotiany1.ether.legacy.dimension.EtherHouse3;
import top.luotiany1.ether.legacy.dimension.EtherHouse4;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class EtherVillages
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
        if (!(this.LocationIsValidSpawn(world, i, j, k) && this.LocationIsValidSpawn(world, i + 20, j, k) && this.LocationIsValidSpawn(world, i + 20, j, k + 20) && this.LocationIsValidSpawn(world, i, j, k + 20))) {
            return false;
        }
        EtherHouse1.addHouse1(world, rand, i + 0, j + 1, k + 0, 0);
        EtherHouse2.addHouse2(world, rand, i + 20, j + 1, k + 0, 0);
        EtherHouse3.addHouse3(world, rand, i + 0, j + 1, k + 20, 0);
        EtherHouse4.addHouse4(world, rand, i + 30, j + 1, k + 10, 0);
        return true;
    }
}

