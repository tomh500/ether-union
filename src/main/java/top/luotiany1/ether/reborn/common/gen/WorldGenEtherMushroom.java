package top.luotiany1.ether.reborn.common.gen;

import top.luotiany1.ether.reborn.common.blocks.BlockManager;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.util.Direction;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGenEtherMushroom
extends WorldGenerator {
    private final int minTreeHeight;
    private final boolean vinesGrow;
    private final int metaWood;
    private final int metaLeaves;

    public WorldGenEtherMushroom(boolean par1) {
        this(par1, 4, 0, 0, false);
    }

    public WorldGenEtherMushroom(boolean par1, int par2, int par3, int par4, boolean par5) {
        super(par1);
        this.minTreeHeight = par2;
        this.metaWood = par3;
        this.metaLeaves = par4;
        this.vinesGrow = par5;
    }

    public boolean generate(World par1World, Random par2Random, int par3, int par4, int par5) {
        int l = par2Random.nextInt(5) + this.minTreeHeight;
        boolean flag = true;
        if (par4 >= 1 && par4 + l + 1 <= 256) {
            boolean isSoil;
            for (int i1 = par4; i1 <= par4 + 1 + l; ++i1) {
                int b0 = 1;
                if (i1 == par4) {
                    b0 = 0;
                }
                if (i1 >= par4 + 1 + l - 2) {
                    b0 = 2;
                }
                for (int j1 = par3 - b0; j1 <= par3 + b0 && flag; ++j1) {
                    for (int k1 = par5 - b0; k1 <= par5 + b0 && flag; ++k1) {
                        if (i1 >= 0 && i1 < 256) {
                            Block block = par1World.getBlock(j1, i1, k1);
                            if (this.isReplaceableInEther(par1World, j1, i1, k1)) continue;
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
            Block block2 = par1World.getBlock(par3, par4 - 1, par5);
            boolean bl = isSoil = block2 == BlockManager.alpheaGrass;
            if (isSoil && par4 < 256 - l - 1) {
                int j2;
                int i2;
                int l1;
                int k1;
                int b0 = 3;
                int b1 = 0;
                for (k1 = par4 - b0 + l; k1 <= par4 + l; ++k1) {
                    int i3 = k1 - (par4 + l);
                    l1 = b1 + 1 - i3 / 2;
                    for (i2 = par3 - l1; i2 <= par3 + l1; ++i2) {
                        j2 = i2 - par3;
                        for (int k2 = par5 - l1; k2 <= par5 + l1; ++k2) {
                            Block block1;
                            int l2 = k2 - par5;
                            if (Math.abs(j2) == l1 && Math.abs(l2) == l1 && (par2Random.nextInt(2) == 0 || i3 == 0) || !(block1 = par1World.getBlock(i2, k1, k2)).isAir((IBlockAccess)par1World, i2, k1, k2) && !block1.isLeaves((IBlockAccess)par1World, i2, k1, k2)) continue;
                            this.setBlockAndNotifyAdequately(par1World, i2, k1, k2, BlockManager.mushroom, this.metaLeaves);
                        }
                    }
                }
                for (k1 = 0; k1 < l; ++k1) {
                    Block block = par1World.getBlock(par3, par4 + k1, par5);
                    if (!block.isAir((IBlockAccess)par1World, par3, par4 + k1, par5) && !block.isLeaves((IBlockAccess)par1World, par3, par4 + k1, par5)) continue;
                    this.setBlockAndNotifyAdequately(par1World, par3, par4 + k1, par5, BlockManager.whiteWood, this.metaWood);
                    if (!this.vinesGrow || k1 <= 0) continue;
                    if (par2Random.nextInt(3) > 0 && par1World.isAirBlock(par3 - 1, par4 + k1, par5)) {
                        this.setBlockAndNotifyAdequately(par1World, par3 - 1, par4 + k1, par5, Blocks.vine, 8);
                    }
                    if (par2Random.nextInt(3) > 0 && par1World.isAirBlock(par3 + 1, par4 + 1, par5)) {
                        this.setBlockAndNotifyAdequately(par1World, par3 + 1, par4 + k1, par5, Blocks.vine, 2);
                    }
                    if (par2Random.nextInt(3) > 0 && par1World.isAirBlock(par3, par4 + k1, par5 - 1)) {
                        this.setBlockAndNotifyAdequately(par1World, par3, par4 + k1, par5 - 1, Blocks.vine, 1);
                    }
                    if (par2Random.nextInt(3) <= 0 || !par1World.isAirBlock(par3, par4 + k1, par5 + 1)) continue;
                    this.setBlockAndNotifyAdequately(par1World, par3, par4 + k1, par5 + 1, Blocks.vine, 4);
                }
                if (this.vinesGrow) {
                    for (k1 = par4 - 3 + l; k1 <= par4 + l; ++k1) {
                        int i3 = k1 - (par4 + l);
                        l1 = 2 - i3 / 2;
                        for (i2 = par3 - l1; i2 <= par3 + l1; ++i2) {
                            for (j2 = par5 - l1; j2 <= par5 + l1; ++j2) {
                                if (!par1World.getBlock(i2, k1, j2).isLeaves((IBlockAccess)par1World, i2, k1, j2)) continue;
                                if (par2Random.nextInt(4) == 0 && par1World.getBlock(i2 - 1, k1, j2).isAir((IBlockAccess)par1World, i2 - 1, k1, j2)) {
                                    this.growVines(par1World, i2 - 1, k1, j2, 8);
                                }
                                if (par2Random.nextInt(4) == 0 && par1World.getBlock(i2 + 1, k1, j2).isAir((IBlockAccess)par1World, i2 + 1, k1, j2)) {
                                    this.growVines(par1World, i2 + 1, k1, j2, 2);
                                }
                                if (par2Random.nextInt(4) == 0 && par1World.getBlock(i2, k1, j2 - 1).isAir((IBlockAccess)par1World, i2, k1, j2 - 1)) {
                                    this.growVines(par1World, i2, k1, j2 - 1, 1);
                                }
                                if (par2Random.nextInt(4) != 0 || !par1World.getBlock(i2, k1, j2 + 1).isAir((IBlockAccess)par1World, i2, k1, j2 + 1)) continue;
                                this.growVines(par1World, i2, k1, j2 + 1, 4);
                            }
                        }
                    }
                    if (par2Random.nextInt(5) == 0 && l > 5) {
                        for (k1 = 0; k1 < 2; ++k1) {
                            for (int i3 = 0; i3 < 4; ++i3) {
                                if (par2Random.nextInt(4 - k1) != 0) continue;
                                l1 = par2Random.nextInt(3);
                                this.setBlockAndNotifyAdequately(par1World, par3 + Direction.offsetX[Direction.rotateOpposite[i3]], par4 + l - 5 + k1, par5 + Direction.offsetZ[Direction.rotateOpposite[i3]], Blocks.cocoa, l1 << 2 | i3);
                            }
                        }
                    }
                }
                return true;
            }
            return false;
        }
        return false;
    }

    protected boolean canGrowInEther(Block block) {
        return block.getMaterial() == Material.air || block.getMaterial() == Material.leaves || block == BlockManager.alpheaGrass || block == BlockManager.whiteWood || block == Blocks.log;
    }

    protected boolean isReplaceableInEther(World world, int x, int y, int z) {
        Block block = world.getBlock(x, y, z);
        return block.isAir((IBlockAccess)world, x, y, z) || block.isLeaves((IBlockAccess)world, x, y, z) || block.isWood((IBlockAccess)world, x, y, z) || this.canGrowInEther(block);
    }

    private void growVines(World par1World, int par2, int par3, int par4, int par5) {
        this.setBlockAndNotifyAdequately(par1World, par2, par3, par4, Blocks.vine, par5);
        int i1 = 4;
        while (!par1World.getBlock(par2, --par3, par4).isAir((IBlockAccess)par1World, par2, par3, par4) && i1 > 0) {
            this.setBlockAndNotifyAdequately(par1World, par2, par3, par4, Blocks.vine, par5);
            --i1;
        }
        return;
    }
}

