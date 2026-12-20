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

public class WorldGenOlympianTrees
extends WorldGenerator {
    public WorldGenOlympianTrees(boolean par1) {
        super(par1);
    }

    public boolean generate1(World par1World, Random par2Random, int par3, int par4, int par5) {
        int var6 = par2Random.nextInt(5) + 7;
        int var7 = var6 - par2Random.nextInt(2) - 3;
        int var8 = var6 - var7;
        int var9 = 1 + par2Random.nextInt(var8 + 1);
        boolean var10 = true;
        if (par4 >= 1 && par4 + var6 + 1 <= 128) {
            int var15;
            int var14;
            int var13;
            int var18;
            int var11;
            for (var11 = par4; var11 <= par4 + 1 + var6 && var10; ++var11) {
                boolean var12 = true;
                var18 = var11 - par4 < var7 ? 0 : var9;
                for (var13 = par3 - var18; var13 <= par3 + var18 && var10; ++var13) {
                    for (var14 = par5 - var18; var14 <= par5 + var18 && var10; ++var14) {
                        if (var11 >= 0 && var11 < 128) {
                            var15 = Legacy.getBlockId(par1World, var13, var11, var14);
                            Block block = Legacy.block(var15);
                            if (var15 == 0 || block != null && block.isLeaves(par1World, var13, var11, var14)) continue;
                            var10 = false;
                            continue;
                        }
                        var10 = false;
                    }
                }
            }
            if (!var10) {
                return false;
            }
            var11 = Legacy.getBlockId(par1World, par3, par4 - 1, par5);
            if ((var11 == Legacy.id(mod_olympian.OlympianGrass) || var11 == Legacy.id(mod_olympian.DarkDirt)) && par4 < 128 - var6 - 1) {
                Legacy.setBlock(par1World, par3, par4 - 1, par5, Legacy.id(mod_olympian.DarkDirt));
                var18 = 0;
                for (var13 = par4 + var6; var13 >= par4 + var7; --var13) {
                    for (var14 = par3 - var18; var14 <= par3 + var18; ++var14) {
                        var15 = var14 - par3;
                        for (int var16 = par5 - var18; var16 <= par5 + var18; ++var16) {
                            int var17 = var16 - par5;
                            Block block = Legacy.block(Legacy.getBlockId(par1World, var14, var13, var16));
                            if (Math.abs(var15) == var18 && Math.abs(var17) == var18 && var18 > 0 || block != null && !block.canBeReplacedByLeaves(par1World, var14, var13, var16)) continue;
                            Legacy.setBlockAndMetadata(par1World, var14, var13, var16, Legacy.id(mod_olympian.DarkLeaf), 1);
                        }
                    }
                    if (var18 >= 1 && var13 == par4 + var7 + 1) {
                        --var18;
                        continue;
                    }
                    if (var18 >= var9) continue;
                    ++var18;
                }
                for (var13 = 0; var13 < var6 - 1; ++var13) {
                    var14 = Legacy.getBlockId(par1World, par3, par4 + var13, par5);
                    Block block = Legacy.block(var14);
                    if (var14 != 0 && block != null && !block.isLeaves(par1World, par3, par4 + var13, par5)) continue;
                    Legacy.setBlockAndMetadata(par1World, par3, par4 + var13, par5, Legacy.id(mod_olympian.OlympianLog), 1);
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean generate(World par1World, Random par2Random, int par3, int par4, int par5) {
        int var6 = par2Random.nextInt(3) + 5;
        boolean var7 = true;
        if (par4 >= 1 && par4 + var6 + 1 <= 256) {
            int var12;
            int var11;
            int var10;
            int var8;
            for (var8 = par4; var8 <= par4 + 1 + var6; ++var8) {
                int var9 = 1;
                if (var8 == par4) {
                    var9 = 0;
                }
                if (var8 >= par4 + 1 + var6 - 2) {
                    var9 = 2;
                }
                for (var10 = par3 - var9; var10 <= par3 + var9 && var7; ++var10) {
                    for (var11 = par5 - var9; var11 <= par5 + var9 && var7; ++var11) {
                        if (var8 >= 0 && var8 < 256) {
                            var12 = Legacy.getBlockId(par1World, var10, var8, var11);
                            Block block = Legacy.block(var12);
                            if (var12 == 0 || block == null || block.isLeaves(par1World, var10, var8, var11)) continue;
                            var7 = false;
                            continue;
                        }
                        var7 = false;
                    }
                }
            }
            if (!var7) {
                return false;
            }
            var8 = Legacy.getBlockId(par1World, par3, par4 - 1, par5);
            if ((var8 == Legacy.id(mod_olympian.OlympianGrass) || var8 == Legacy.id(mod_olympian.DarkDirt)) && par4 < 256 - var6 - 1) {
                int var16;
                Legacy.setBlock(par1World, par3, par4 - 1, par5, Legacy.id(mod_olympian.DarkDirt));
                for (var16 = par4 - 3 + var6; var16 <= par4 + var6; ++var16) {
                    var10 = var16 - (par4 + var6);
                    var11 = 1 - var10 / 2;
                    for (var12 = par3 - var11; var12 <= par3 + var11; ++var12) {
                        int var13 = var12 - par3;
                        for (int var14 = par5 - var11; var14 <= par5 + var11; ++var14) {
                            int var15 = var14 - par5;
                            Block block = Legacy.block(Legacy.getBlockId(par1World, var12, var16, var14));
                            if (Math.abs(var13) == var11 && Math.abs(var15) == var11 && (par2Random.nextInt(2) == 0 || var10 == 0) || block != null && !block.canBeReplacedByLeaves(par1World, var12, var16, var14)) continue;
                            Legacy.setBlockAndMetadata(par1World, var12, var16, var14, Legacy.id(mod_olympian.DarkLeaf), 2);
                        }
                    }
                }
                for (var16 = 0; var16 < var6; ++var16) {
                    var10 = Legacy.getBlockId(par1World, par3, par4 + var16, par5);
                    Block block = Legacy.block(var10);
                    if (var10 != 0 && block != null && !block.isLeaves(par1World, par3, par4 + var16, par5)) continue;
                    Legacy.setBlockAndMetadata(par1World, par3, par4 + var16, par5, Legacy.id(mod_olympian.OlympianLog), 2);
                }
                return true;
            }
            return false;
        }
        return false;
    }
}

