package top.luotiany1.ether.reborn.common.gen;

import top.luotiany1.ether.reborn.common.gen.Castle1;
import top.luotiany1.ether.reborn.common.gen.FloatingIsland;
import java.util.Random;
import net.minecraft.world.World;

public class WorldGenCastle {
    public static boolean generate(World world, Random rand, int x, int y, int z) {
        FloatingIsland.generate(world, rand, x, y, z);
        FloatingIsland.generate2(world, rand, x, y, z);
        FloatingIsland.generate3(world, rand, x, y, z);
        FloatingIsland.generate4(world, rand, x, y, z);
        FloatingIsland.generate5(world, rand, x, y, z);
        FloatingIsland.generate6(world, rand, x, y, z);
        FloatingIsland.generate7(world, rand, x, y, z);
        Castle1.generate(world, rand, x + 8, y + 31, z + 8);
        Castle1.generate2(world, rand, x + 8, y + 31, z + 8);
        Castle1.generate3(world, rand, x + 8, y + 31, z + 8);
        Castle1.generate4(world, rand, x + 8, y + 31, z + 8);
        Castle1.generate5(world, rand, x + 8, y + 31, z + 8);
        return true;
    }
}

