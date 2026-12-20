package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import top.luotiany1.ether.legacy.client.mod_olympian;
import java.util.ArrayList;
import java.util.Random;
import net.minecraft.block.BlockFlower;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;
import net.minecraftforge.common.IPlantable;

public class BlockBerryBush
extends BlockFlower {
    @SideOnly(Side.CLIENT)
    @Override public void getSubBlocks(net.minecraft.item.Item item, net.minecraft.creativetab.CreativeTabs tab, java.util.List variants) {
        variants.add(new ItemStack(item, 1, 0));
    }

    @SideOnly(value=Side.CLIENT)
    private IIcon[] iconArray;

    protected BlockBerryBush(int par1) {
        super(par1);
        this.setTickRandomly(true);
        float f = 0.5f;
        this.setBlockBounds(0.5f - f, 0.0f, 0.5f - f, 0.5f + f, 0.25f, 0.5f + f);
        this.setCreativeTab(null);
        this.setHardness(0.0f);
        this.setStepSound(net.minecraft.block.Block.soundTypeGrass);
        this.disableStats();
    }

    protected boolean canPlaceBlockOn(net.minecraft.block.Block soil) {
        int par1 = Legacy.id(soil);
        return par1 == Legacy.id(mod_olympian.OlympianGrass);
    }

    public void updateTick(World par1World, int par2, int par3, int par4, Random par5Random) {
        float f;
        int l;
        super.updateTick(par1World, par2, par3, par4, par5Random);
        if (par1World.getBlockLightValue(par2, par3 + 1, par4) >= 9 && (l = par1World.getBlockMetadata(par2, par3, par4)) < 7 && par5Random.nextInt((int)(25.0f / (f = this.getGrowthRate(par1World, par2, par3, par4))) + 1) == 0) {
            par1World.setBlockMetadataWithNotify(par2, par3, par4, ++l, 2);
        }
    }

    public void fertilize(World par1World, int par2, int par3, int par4) {
        int l = par1World.getBlockMetadata(par2, par3, par4) + MathHelper.getRandomIntegerInRange((Random)par1World.rand, (int)2, (int)5);
        if (l > 7) {
            l = 7;
        }
        par1World.setBlockMetadataWithNotify(par2, par3, par4, l, 2);
    }

    private float getGrowthRate(World par1World, int par2, int par3, int par4) {
        float f = 1.0f;
        int l = Legacy.getBlockId(par1World, par2, par3, par4 - 1);
        int i1 = Legacy.getBlockId(par1World, par2, par3, par4 + 1);
        int j1 = Legacy.getBlockId(par1World, par2 - 1, par3, par4);
        int k1 = Legacy.getBlockId(par1World, par2 + 1, par3, par4);
        int l1 = Legacy.getBlockId(par1World, par2 - 1, par3, par4 - 1);
        int i2 = Legacy.getBlockId(par1World, par2 + 1, par3, par4 - 1);
        int j2 = Legacy.getBlockId(par1World, par2 + 1, par3, par4 + 1);
        int k2 = Legacy.getBlockId(par1World, par2 - 1, par3, par4 + 1);
        boolean flag = j1 == Legacy.id(this) || k1 == Legacy.id(this);
        boolean flag1 = l == Legacy.id(this) || i1 == Legacy.id(this);
        boolean flag2 = l1 == Legacy.id(this) || i2 == Legacy.id(this) || j2 == Legacy.id(this) || k2 == Legacy.id(this);
        for (int l2 = par2 - 1; l2 <= par2 + 1; ++l2) {
            for (int i3 = par4 - 1; i3 <= par4 + 1; ++i3) {
                int j3 = Legacy.getBlockId(par1World, l2, par3 - 1, i3);
                float f1 = 0.0f;
                if (Legacy.block(j3) != null && Legacy.block(j3).canSustainPlant(par1World, l2, par3 - 1, i3, ForgeDirection.UP, (IPlantable)this)) {
                    f1 = 1.0f;
                    if (Legacy.block(j3).isFertile(par1World, l2, par3 - 1, i3)) {
                        f1 = 3.0f;
                    }
                }
                if (l2 != par2 || i3 != par4) {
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

    @SideOnly(value=Side.CLIENT)
    public IIcon getIcon(int par1, int par2) {
        if (par2 < 0 || par2 > 7) {
            par2 = 7;
        }
        return this.iconArray[par2];
    }

    public int getRenderType() {
        return 1;
    }

    protected int getSeedItem() {
        return Legacy.id(mod_olympian.BlackBerry);
    }

    protected int getCropItem() {
        return Legacy.itemId(mod_olympian.BlackBerryFruit);
    }

    public void dropBlockAsItemWithChance(World par1World, int par2, int par3, int par4, int par5, float par6, int par7) {
        super.dropBlockAsItemWithChance(par1World, par2, par3, par4, par5, par6, 0);
    }

    public ArrayList<ItemStack> getDrops(World world, int x, int y, int z, int metadata, int fortune) {
        ArrayList ret = super.getDrops(world, x, y, z, metadata, fortune);
        if (metadata >= 7) {
            for (int n = 0; n < 3 + fortune; ++n) {
                if (world.rand.nextInt(15) > metadata) continue;
                ret.add(Legacy.stack(this.getSeedItem(), 1, 0));
            }
        }
        return ret;
    }

    public int legacyDropId(int par1, Random par2Random, int par3) {
        return par1 == 7 ? this.getCropItem() : this.getSeedItem();
    }

    public int quantityDropped(Random par1Random) {
        return 1;
    }

    @SideOnly(value=Side.CLIENT)
    public int idPicked(World par1World, int par2, int par3, int par4) {
        return this.getSeedItem();
    }

    @SideOnly(value=Side.CLIENT)
    public void registerIcons(IIconRegister par1IconRegister) {
        this.iconArray = new IIcon[8];
        for (int i = 0; i < this.iconArray.length; ++i) {
            this.iconArray[i] = par1IconRegister.registerIcon("etherlegacy:berrybush_" + i);
        }
    }
    @Override public net.minecraft.item.Item getItemDropped(int meta, java.util.Random random, int fortune) {
        return net.minecraft.item.Item.getItemById(legacyDropId(meta, random, fortune));
    }
}
