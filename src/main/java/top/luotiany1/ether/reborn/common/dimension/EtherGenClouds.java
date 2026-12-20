package top.luotiany1.ether.reborn.common.dimension;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class EtherGenClouds
extends WorldGenerator {
    private Block cloudBlockId;
    private int meta;
    private int numberOfBlocks;
    private boolean flat;

    public EtherGenClouds(Block i, int j, int k, boolean flag) {
        this.cloudBlockId = i;
        this.meta = j;
        this.numberOfBlocks = k;
        this.flat = flag;
    }

    public boolean generate(World world, Random random, int i, int j, int k) {
        int l = i;
        int i1 = j;
        int j1 = k;
        int k1 = random.nextInt(3) - 1;
        int l1 = random.nextInt(3) - 1;
        for (int i2 = 0; i2 < this.numberOfBlocks; ++i2) {
            l += random.nextInt(3) - 1 + k1;
            if (random.nextBoolean() && !this.flat || this.flat && random.nextInt(10) == 0) {
                i1 += random.nextInt(3) - 1;
            }
            j1 += random.nextInt(3) - 1 + l1;
            for (int j2 = l; j2 < l + random.nextInt(4) + 3 * (this.flat ? 3 : 1); ++j2) {
                for (int k2 = i1; k2 < i1 + random.nextInt(1) + 2; ++k2) {
                    for (int l2 = j1; l2 < j1 + random.nextInt(4) + 3 * (this.flat ? 3 : 1); ++l2) {
                        world.setBlock(j2, k2, l2, this.cloudBlockId);
                    }
                }
            }
        }
        return true;
    }
}

