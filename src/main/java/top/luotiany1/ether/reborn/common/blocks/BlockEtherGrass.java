package top.luotiany1.ether.reborn.common.blocks;

import top.luotiany1.ether.reborn.common.blocks.BlockManager;
import top.luotiany1.ether.reborn.common.items.ItemManager;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.ArrayList;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.IGrowable;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.util.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.IPlantable;
import net.minecraftforge.common.util.ForgeDirection;

public class BlockEtherGrass
extends BlockBush
implements IGrowable {
    @SideOnly(value=Side.CLIENT)
    private IIcon[] icons;

    public BlockEtherGrass() {
        float f = 0.5f;
        this.setBlockBounds(0.5f - f, 0.0f, 0.5f - f, 0.5f + f, 0.25f, 0.5f + f);
        this.setCreativeTab(null);
        this.setStepSound(Block.soundTypeGrass);
    }

    protected boolean canPlaceBlockOn(Block p_149854_1_) {
        return p_149854_1_ == BlockManager.alpheaGrass;
    }

    public void updateTick(World p_149674_1_, int p_149674_2_, int p_149674_3_, int p_149674_4_, Random p_149674_5_) {
        float f;
        int l;
        super.updateTick(p_149674_1_, p_149674_2_, p_149674_3_, p_149674_4_, p_149674_5_);
        if (p_149674_1_.getBlockLightValue(p_149674_2_, p_149674_3_ + 1, p_149674_4_) >= 9 && (l = p_149674_1_.getBlockLightValue(p_149674_2_, p_149674_3_, p_149674_4_)) < 7 && p_149674_5_.nextInt((int)(25.0f / (f = this.func_149864_n(p_149674_1_, p_149674_2_, p_149674_3_, p_149674_4_))) + 1) == 0) {
            p_149674_1_.setBlockMetadataWithNotify(p_149674_2_, p_149674_3_, p_149674_4_, ++l, 2);
        }
    }

    public void fertilize(World p_149863_1_, int p_149863_2_, int p_149863_3_, int p_149863_4_) {
        int l = p_149863_1_.getBlockMetadata(p_149863_2_, p_149863_3_, p_149863_4_) + MathHelper.getRandomIntegerInRange((Random)p_149863_1_.rand, (int)2, (int)5);
        if (l > 7) {
            l = 7;
        }
        p_149863_1_.setBlockMetadataWithNotify(p_149863_2_, p_149863_3_, p_149863_4_, l, 2);
    }

    private float func_149864_n(World p_149864_1_, int p_149864_2_, int p_149864_3_, int p_149864_4_) {
        float f = 1.0f;
        Block block = p_149864_1_.getBlock(p_149864_2_, p_149864_3_, p_149864_4_ - 1);
        Block block1 = p_149864_1_.getBlock(p_149864_2_, p_149864_3_, p_149864_4_ + 1);
        Block block2 = p_149864_1_.getBlock(p_149864_2_ - 1, p_149864_3_, p_149864_4_);
        Block block3 = p_149864_1_.getBlock(p_149864_2_ + 1, p_149864_3_, p_149864_4_);
        Block block4 = p_149864_1_.getBlock(p_149864_2_ - 1, p_149864_3_, p_149864_4_ - 1);
        Block block5 = p_149864_1_.getBlock(p_149864_2_ + 1, p_149864_3_, p_149864_4_ - 1);
        Block block6 = p_149864_1_.getBlock(p_149864_2_ + 1, p_149864_3_, p_149864_4_ + 1);
        Block block7 = p_149864_1_.getBlock(p_149864_2_ - 1, p_149864_3_, p_149864_4_ + 1);
        boolean flag = block2 == this || block3 == this;
        boolean flag1 = block == this || block1 == this;
        boolean flag2 = block4 == this || block5 == this || block6 == this || block7 == this;
        for (int l = p_149864_2_ - 1; l <= p_149864_2_ + 1; ++l) {
            for (int i1 = p_149864_4_ - 1; i1 <= p_149864_4_ + 1; ++i1) {
                float f1 = 0.0f;
                if (p_149864_1_.getBlock(l, p_149864_3_ - 1, i1).canSustainPlant((IBlockAccess)p_149864_1_, l, p_149864_3_ - 1, i1, ForgeDirection.UP, (IPlantable)this)) {
                    f1 = 1.0f;
                    if (p_149864_1_.getBlock(l, p_149864_3_ - 1, i1).isFertile(p_149864_1_, l, p_149864_3_ - 1, i1)) {
                        f1 = 3.0f;
                    }
                }
                if (l != p_149864_2_ || i1 != p_149864_4_) {
                    f1 /= 4.0f;
                }
                f += f1;
            }
        }
        if (flag2 || flag && flag1) {
            f /= 2.0f;
        }
        return f;
    }

    protected Item getSeed() {
        return ItemManager.blackBerry;
    }

    protected Item getCrop() {
        return ItemManager.blackBerry;
    }

    public void dropBlockAsItemWithChance(World p_149690_1_, int p_149690_2_, int p_149690_3_, int p_149690_4_, int p_149690_5_, float p_149690_6_, int p_149690_7_) {
        super.dropBlockAsItemWithChance(p_149690_1_, p_149690_2_, p_149690_3_, p_149690_4_, p_149690_5_, p_149690_6_, 0);
    }

    public Item getItemDropped(int p_149650_1_, Random p_149650_2_, int p_149650_3_) {
        return p_149650_1_ == 7 ? this.getCrop() : this.getSeed();
    }

    public int getRenderType() {
        return 1;
    }

    public int quantityDropped(Random p_149745_1_) {
        return 1;
    }

    public boolean canFertilize(World p_149851_1_, int p_149851_2_, int p_149851_3_, int p_149851_4_, boolean p_149851_5_) {
        return p_149851_1_.getBlockMetadata(p_149851_2_, p_149851_3_, p_149851_4_) != 7;
    }

    public boolean shouldFertilize(World p_149852_1_, Random p_149852_2_, int p_149852_3_, int p_149852_4_, int p_149852_5_) {
        return true;
    }

    public void registerIcons(IIconRegister par1IconRegister) {
        this.icons = new IIcon[8];
        for (int i = 0; i < this.icons.length; ++i) {
            this.icons[i] = par1IconRegister.registerIcon("ether:etherTallGrass");
        }
    }

    public void fertilize(World p_149853_1_, Random p_149853_2_, int p_149853_3_, int p_149853_4_, int p_149853_5_) {
        this.fertilize(p_149853_1_, p_149853_3_, p_149853_4_, p_149853_5_);
    }

    public ArrayList<ItemStack> getDrops(World world, int x, int y, int z, int metadata, int fortune) {
        ArrayList ret = super.getDrops(world, x, y, z, metadata, fortune);
        if (metadata >= 7) {
            for (int i = 0; i < 3 + fortune; ++i) {
                if (world.rand.nextInt(15) > metadata) continue;
                ret.add(new ItemStack(this.getSeed(), 1, 0));
            }
        }
        return ret;
    }
}

