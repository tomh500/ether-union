package top.luotiany1.ether.legacy.dimension;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class EtherStructures
extends WorldGenerator {
    public int blockID1;
    public int blockID2;
    public int meta1;
    public int meta2;
    public int chance;
    public boolean replaceAir;
    public boolean replaceSolid;

    public boolean generate(World world, Random random, int i, int j, int k) {
        return false;
    }

    public void setBlocks(int i, int j, int k) {
        this.blockID1 = i;
        this.blockID2 = j;
        this.chance = k;
        if (this.chance < 1) {
            this.chance = 1;
        }
    }

    public void setMetadata(int i, int j) {
        this.meta1 = i;
        this.meta2 = j;
    }

    public void addLineX(World world, Random random, int i, int j, int k, int l) {
        for (int i1 = i; i1 < i + l; ++i1) {
            if (!this.replaceAir && Legacy.getBlockId(world, i1, j, k) == 0 || !this.replaceSolid && Legacy.getBlockId(world, i1, j, k) != 0) continue;
            if (random.nextInt(this.chance) == 0) {
                Legacy.setBlock(world, i1, j, k, this.blockID2, this.meta2, 0);
                continue;
            }
            Legacy.setBlock(world, i1, j, k, this.blockID1, this.meta1, 0);
        }
    }

    public void addLineY(World world, Random random, int i, int j, int k, int l) {
        for (int i1 = j; i1 < j + l; ++i1) {
            if (!this.replaceAir && Legacy.getBlockId(world, i, i1, k) == 0 || !this.replaceSolid && Legacy.getBlockId(world, i, i1, k) != 0) continue;
            if (random.nextInt(this.chance) == 0) {
                Legacy.setBlock(world, i, i1, k, this.blockID2, this.meta2, 0);
                continue;
            }
            Legacy.setBlock(world, i, i1, k, this.blockID1, this.meta1, 0);
        }
    }

    public void addLineZ(World world, Random random, int i, int j, int k, int l) {
        for (int i1 = k; i1 < k + l; ++i1) {
            if (!this.replaceAir && Legacy.getBlockId(world, i, j, i1) == 0 || !this.replaceSolid && Legacy.getBlockId(world, i, j, i1) != 0) continue;
            if (random.nextInt(this.chance) == 0) {
                Legacy.setBlock(world, i, j, i1, this.blockID2, this.meta2, 0);
                continue;
            }
            Legacy.setBlock(world, i, j, i1, this.blockID1, this.meta1, 0);
        }
    }

    public void addPlaneX(World world, Random random, int i, int j, int k, int l, int i1) {
        for (int j1 = j; j1 < j + l; ++j1) {
            for (int k1 = k; k1 < k + i1; ++k1) {
                if ((this.replaceAir || Legacy.getBlockId(world, i, j1, k1) != 0) && !this.replaceSolid && Legacy.getBlockId(world, i, j1, k1) == 0) continue;
            }
        }
    }

    public void addPlaneY(World world, Random random, int i, int j, int k, int l, int i1) {
        for (int j1 = i; j1 < i + l; ++j1) {
            for (int k1 = k; k1 < k + i1; ++k1) {
                if ((this.replaceAir || Legacy.getBlockId(world, j1, j, k1) != 0) && !this.replaceSolid && Legacy.getBlockId(world, j1, j, k1) == 0) continue;
            }
        }
    }

    public void addPlaneZ(World world, Random random, int i, int j, int k, int l, int i1) {
        for (int j1 = i; j1 < i + l; ++j1) {
            for (int k1 = j; k1 < j + i1; ++k1) {
                if ((this.replaceAir || Legacy.getBlockId(world, j1, k1, k) != 0) && !this.replaceSolid && Legacy.getBlockId(world, j1, k1, k) == 0) continue;
            }
        }
    }

    public void addSolidBox(World world, Random random, int i, int j, int k, int l, int i1, int j1) {
        for (int k1 = i; k1 < i + l; ++k1) {
            for (int l1 = j; l1 < j + i1; ++l1) {
                for (int i2 = k; i2 < k + j1; ++i2) {
                    if ((this.replaceAir || Legacy.getBlockId(world, k1, l1, i2) != 0) && !this.replaceSolid && Legacy.getBlockId(world, k1, l1, i2) == 0) continue;
                }
            }
        }
    }

    public boolean isBoxSolid(World world, int i, int j, int k, int l, int i1, int j1) {
        boolean flag = true;
        for (int k1 = i; k1 < i + l; ++k1) {
            for (int l1 = j; l1 < j + i1; ++l1) {
                for (int i2 = k; i2 < k + j1; ++i2) {
                    if (Legacy.getBlockId(world, k1, l1, i2) != 0) continue;
                    flag = false;
                }
            }
        }
        return flag;
    }

    public boolean isBoxEmpty(World world, int i, int j, int k, int l, int i1, int j1) {
        boolean flag = true;
        for (int k1 = i; k1 < i + l; ++k1) {
            for (int l1 = j; l1 < j + i1; ++l1) {
                for (int i2 = k; i2 < k + j1; ++i2) {
                }
            }
        }
        return flag;
    }
}

