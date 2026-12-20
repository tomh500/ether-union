package top.luotiany1.ether.legacy.dimension;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.client.mod_olympian;
import top.luotiany1.ether.legacy.dimension.EtherDungeonHooks;
import top.luotiany1.ether.legacy.dimension.FloatingPart1;
import top.luotiany1.ether.legacy.dimension.FloatingPart2;
import top.luotiany1.ether.legacy.dimension.FloatingPart3;
import top.luotiany1.ether.legacy.dimension.FloatingPart4;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class FloatingCastle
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
        if (!(this.LocationIsValidSpawn(world, i, j, k) && this.LocationIsValidSpawn(world, i + 14, j, k) && this.LocationIsValidSpawn(world, i + 14, j, k + 24) && this.LocationIsValidSpawn(world, i, j, k + 24))) {
            return false;
        }
        FloatingPart4.addDungeonPart1(world, rand, i, j + 14, k + 1);
        FloatingPart4.addDungeonPart2(world, rand, i, j + 14, k + 1);
        FloatingPart4.addDungeonPart3(world, rand, i, j + 14, k + 1);
        FloatingPart4.addDungeonPart4(world, rand, i, j + 14, k + 1);
        FloatingPart3.addDungeonPart1(world, rand, i, j + 14, k - 39);
        FloatingPart3.addDungeonPart2(world, rand, i, j + 14, k - 39);
        FloatingPart3.addDungeonPart3(world, rand, i, j + 14, k - 39);
        FloatingPart2.addDungeonPart1(world, rand, i, j, k - 39);
        FloatingPart2.addDungeonPart2(world, rand, i, j, k - 39);
        FloatingPart1.addDungeonPart1(world, rand, i, j, k + 1);
        FloatingPart1.addDungeonPart2(world, rand, i, j, k + 1);
        FloatingPart1.addDungeonPart3(world, rand, i, j, k + 1);
        return true;
    }

    private String pickMobSpawner(Random par1Random) {
        return EtherDungeonHooks.getRandomDungeonMob(par1Random);
    }
}

