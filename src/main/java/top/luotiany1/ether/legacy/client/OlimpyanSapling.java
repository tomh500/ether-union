package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.client.mod_olympian;
import java.util.Random;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.material.Material;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenBigTree;
import net.minecraft.world.gen.feature.WorldGenForest;
import net.minecraft.world.gen.feature.WorldGenHugeTrees;
import net.minecraft.world.gen.feature.WorldGenTaiga2;
import net.minecraft.world.gen.feature.WorldGenTrees;
import net.minecraft.world.gen.feature.WorldGenerator;
import net.minecraftforge.event.terraingen.TerrainGen;

public class OlimpyanSapling
extends BlockFlower {
    @cpw.mods.fml.relauncher.SideOnly(cpw.mods.fml.relauncher.Side.CLIENT)
    @Override public void getSubBlocks(net.minecraft.item.Item item, net.minecraft.creativetab.CreativeTabs tab, java.util.List variants) {
        variants.add(new net.minecraft.item.ItemStack(item, 1, 0));
    }

    protected OlimpyanSapling(int i) {
        super(0);
        float f = 0.4f;
        this.setBlockBounds(0.5f - f, 0.0f, 0.5f - f, 0.5f + f, f * 2.0f, 0.5f + f);
    }

    protected boolean canPlaceBlockOn(net.minecraft.block.Block soil) {
        int i = Legacy.id(soil);
        return i == Legacy.id(mod_olympian.OlympianGrass);
    }

    public void updateTick(World par1World, int par2, int par3, int par4, Random par5Random) {
        if (!par1World.isRemote) {
            super.updateTick(par1World, par2, par3, par4, par5Random);
            if (par1World.getBlockLightValue(par2, par3 + 1, par4) >= 9 && par5Random.nextInt(7) == 0) {
                this.markOrGrowMarked(par1World, par2, par3, par4, par5Random);
            }
        }
    }

    public void markOrGrowMarked(World par1World, int par2, int par3, int par4, Random par5Random) {
        int l = par1World.getBlockMetadata(par2, par3, par4);
        if ((l & 8) == 0) {
            par1World.setBlockMetadataWithNotify(par2, par3, par4, l | 8, 4);
        } else {
            this.growTree(par1World, par2, par3, par4, par5Random);
        }
    }

    public String getTextureFile() {
        return "/items.png";
    }

    public void growTree(World par1World, int par2, int par3, int par4, Random par5Random) {
        if (!TerrainGen.saplingGrowTree((World)par1World, (Random)par5Random, (int)par2, (int)par3, (int)par4)) {
            return;
        }
        int l = par1World.getBlockMetadata(par2, par3, par4) & 3;
        net.minecraft.world.gen.feature.WorldGenerator object = null;
        int i1 = 0;
        int j1 = 0;
        boolean flag = false;
        if (l == 1) {
            object = new WorldGenTaiga2(true);
        } else if (l == 2) {
            object = new WorldGenForest(true, false);
        } else if (l == 3) {
            for (i1 = 0; i1 >= -1; --i1) {
                for (j1 = 0; j1 >= -1; --j1) {
                    if (!this.isSameSapling(par1World, par2 + i1, par3, par4 + j1, 3) || !this.isSameSapling(par1World, par2 + i1 + 1, par3, par4 + j1, 3) || !this.isSameSapling(par1World, par2 + i1, par3, par4 + j1 + 1, 3) || !this.isSameSapling(par1World, par2 + i1 + 1, par3, par4 + j1 + 1, 3)) continue;
                    object = new net.minecraft.world.gen.feature.WorldGenMegaJungle(true, 10, 20, 3, 3);
                    flag = true;
                    break;
                }
                if (object != null) break;
            }
            if (object == null) {
                j1 = 0;
                i1 = 0;
                object = new WorldGenTrees(true, 4 + par5Random.nextInt(7), 3, 3, false);
            }
        } else {
            object = new WorldGenTrees(true);
            if (par5Random.nextInt(10) == 0) {
                object = new WorldGenBigTree(true);
            }
        }
        if (flag) {
            Legacy.setBlock(par1World, par2 + i1, par3, par4 + j1, 0, 0, 4);
            Legacy.setBlock(par1World, par2 + i1 + 1, par3, par4 + j1, 0, 0, 4);
            Legacy.setBlock(par1World, par2 + i1, par3, par4 + j1 + 1, 0, 0, 4);
            Legacy.setBlock(par1World, par2 + i1 + 1, par3, par4 + j1 + 1, 0, 0, 4);
        } else {
            Legacy.setBlock(par1World, par2, par3, par4, 0, 0, 4);
        }
        if (!((WorldGenerator)object).generate(par1World, par5Random, par2 + i1, par3, par4 + j1)) {
            if (flag) {
                Legacy.setBlock(par1World, par2 + i1, par3, par4 + j1, Legacy.id(this), l, 4);
                Legacy.setBlock(par1World, par2 + i1 + 1, par3, par4 + j1, Legacy.id(this), l, 4);
                Legacy.setBlock(par1World, par2 + i1, par3, par4 + j1 + 1, Legacy.id(this), l, 4);
                Legacy.setBlock(par1World, par2 + i1 + 1, par3, par4 + j1 + 1, Legacy.id(this), l, 4);
            } else {
                Legacy.setBlock(par1World, par2, par3, par4, Legacy.id(this), l, 4);
            }
        }
    }

    public boolean isSameSapling(World par1World, int par2, int par3, int par4, int par5) {
        return Legacy.getBlockId(par1World, par2, par3, par4) == Legacy.id(this) && (par1World.getBlockMetadata(par2, par3, par4) & 3) == par5;
    }

    public int legacyDropId(int i, Random random, int j) {
        return Legacy.id(mod_olympian.DarkLeaf);
    }
    @Override public net.minecraft.item.Item getItemDropped(int meta, java.util.Random random, int fortune) {
        return net.minecraft.item.Item.getItemById(legacyDropId(meta, random, fortune));
    }
}
