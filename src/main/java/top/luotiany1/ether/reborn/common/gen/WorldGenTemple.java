package top.luotiany1.ether.reborn.common.gen;

import top.luotiany1.ether.reborn.common.gen.Temple1;
import top.luotiany1.ether.reborn.common.gen.Temple2;
import top.luotiany1.ether.reborn.common.gen.Temple3;
import top.luotiany1.ether.reborn.common.gen.Temple4;
import java.util.Random;
import net.minecraft.world.World;

public class WorldGenTemple {
    public static boolean generate(World world, Random rand, int x, int y, int z) {
        Temple1.generate(world, rand, x, y, z);
        Temple1.generate2(world, rand, x, y, z);
        Temple2.generate(world, rand, x - 20, y, z);
        Temple2.generate2(world, rand, x - 20, y, z);
        Temple3.generate(world, rand, x, y, z + 16);
        Temple3.generate2(world, rand, x, y, z + 16);
        Temple4.generate(world, rand, x - 20, y, z + 16);
        Temple4.generate2(world, rand, x - 20, y, z + 16);
        return true;
    }
}

