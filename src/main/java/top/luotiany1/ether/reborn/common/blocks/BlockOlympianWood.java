package top.luotiany1.ether.reborn.common.blocks;

import top.luotiany1.ether.reborn.common.blocks.BlockManager;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLog;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BlockOlympianWood
extends BlockLog {
    private static final Logger logger = LogManager.getLogger();
    @SideOnly(value=Side.CLIENT)
    private IIcon field_149991_b;
    @SideOnly(value=Side.CLIENT)
    private IIcon field_149993_M;
    @SideOnly(value=Side.CLIENT)
    private IIcon field_149994_N;
    private static final String __OBFID = "CL_00000251";

    protected BlockOlympianWood() {
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    @SideOnly(value=Side.CLIENT)
    public IIcon getIcon(int p_149691_1_, int p_149691_2_) {
        return p_149691_1_ == 0 ? BlockManager.WoodTop.getBlockTextureFromSide(p_149691_1_) : (p_149691_1_ == 1 ? this.field_149991_b : this.blockIcon);
    }

    public void updateTick(World p_149674_1_, int p_149674_2_, int p_149674_3_, int p_149674_4_, Random p_149674_5_) {
        if (!p_149674_1_.isRemote) {
            if (p_149674_1_.getBlockLightValue(p_149674_2_, p_149674_3_ + 1, p_149674_4_) < 4 && p_149674_1_.getBlockLightOpacity(p_149674_2_, p_149674_3_ + 1, p_149674_4_) > 2) {
                p_149674_1_.setBlock(p_149674_2_, p_149674_3_, p_149674_4_, BlockManager.WoodTop);
            } else if (p_149674_1_.getBlockLightValue(p_149674_2_, p_149674_3_ + 1, p_149674_4_) >= 9) {
                for (int l = 0; l < 4; ++l) {
                    int i1 = p_149674_2_ + p_149674_5_.nextInt(3) - 1;
                    int j1 = p_149674_3_ + p_149674_5_.nextInt(5) - 3;
                    int k1 = p_149674_4_ + p_149674_5_.nextInt(3) - 1;
                    Block block = p_149674_1_.getBlock(i1, j1 + 1, k1);
                    if (p_149674_1_.getBlock(i1, j1, k1) != BlockManager.WoodTop || p_149674_1_.getBlockMetadata(i1, j1, k1) != 0 || p_149674_1_.getBlockLightValue(i1, j1 + 1, k1) < 4 || p_149674_1_.getBlockLightOpacity(i1, j1 + 1, k1) > 2) continue;
                    p_149674_1_.setBlock(i1, j1, k1, BlockManager.log);
                }
            }
        }
    }

    public boolean canFertilize(World p_149851_1_, int p_149851_2_, int p_149851_3_, int p_149851_4_, boolean p_149851_5_) {
        return true;
    }

    public boolean shouldFertilize(World p_149852_1_, Random p_149852_2_, int p_149852_3_, int p_149852_4_, int p_149852_5_) {
        return true;
    }

    @SideOnly(value=Side.CLIENT)
    public IIcon getIcon(IBlockAccess par1IBlockAccess, int par2, int par3, int par4, int par5) {
        if (par5 == 1) {
            return this.field_149991_b;
        }
        if (par5 == 0) {
            return BlockManager.WoodTop.getBlockTextureFromSide(par5);
        }
        Block material = par1IBlockAccess.getBlock(par2, par3 + 1, par4);
        return this.field_149991_b;
    }

    @SideOnly(value=Side.CLIENT)
    public void registerIcons(IIconRegister p_149651_1_) {
        this.blockIcon = p_149651_1_.registerIcon(this.getTextureName() + "_side");
        this.field_149991_b = p_149651_1_.registerIcon(this.getTextureName() + "_top");
        this.field_149994_N = p_149651_1_.registerIcon(this.getTextureName() + "_side");
    }
}

