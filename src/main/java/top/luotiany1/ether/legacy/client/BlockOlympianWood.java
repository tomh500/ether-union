package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import top.luotiany1.ether.legacy.client.mod_olympian;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockOlympianWood
extends Block {
    @SideOnly(value=Side.CLIENT)
    private IIcon field_94437_a;
    @SideOnly(value=Side.CLIENT)
    private IIcon field_94435_b;
    @SideOnly(value=Side.CLIENT)
    private IIcon field_94436_c;
    @SideOnly(value=Side.CLIENT)
    private IIcon iconGrassTop;
    @SideOnly(value=Side.CLIENT)
    private IIcon iconSnowSide;
    @SideOnly(value=Side.CLIENT)
    private IIcon iconGrassSideOverlay;
    @SideOnly(value=Side.CLIENT)
    private IIcon[] iconArray;
    @SideOnly(value=Side.CLIENT)
    private IIcon tree_top;

    BlockOlympianWood(int par1, int par2) {
        super(Material.wood);
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    public void registerIcons(IIconRegister par1IconRegister) {
        this.blockIcon = par1IconRegister.registerIcon("etherlegacy:olympianlog_side");
        this.iconGrassTop = par1IconRegister.registerIcon("etherlegacy:olympianlog_top");
    }

    public IIcon getBlockTexture(IBlockAccess par1IBlockAccess, int par2, int par3, int par4, int par5) {
        if (par5 == 1) {
            return this.iconGrassTop;
        }
        if (par5 == 0) {
            return mod_olympian.WoodTop.getBlockTextureFromSide(par5);
        }
        return mod_olympian.OlympianLog.getBlockTextureFromSide(par5);
    }

    public IIcon getIcon(int par1, int par2) {
        return par1 == 1 ? this.iconGrassTop : (par1 == 0 ? mod_olympian.WoodTop.getBlockTextureFromSide(par1) : this.blockIcon);
    }

    public void updateTick(World par1World, int par2, int par3, int par4, Random par5Random) {
        if (!par1World.isRemote) {
            if (par1World.getBlockLightValue(par2, par3 + 1, par4) < 4 && par1World.getBlockLightOpacity(par2, par3 + 1, par4) > 2) {
                Legacy.setBlock(par1World, par2, par3, par4, Legacy.id(mod_olympian.WoodTop));
            } else if (par1World.getBlockLightValue(par2, par3 + 1, par4) >= 9) {
                for (int l = 0; l < 4; ++l) {
                    int i1 = par2 + par5Random.nextInt(3) - 1;
                    int j1 = par3 + par5Random.nextInt(5) - 3;
                    int k1 = par4 + par5Random.nextInt(3) - 1;
                    int l1 = Legacy.getBlockId(par1World, i1, j1 + 1, k1);
                    if (Legacy.getBlockId(par1World, i1, j1, k1) != Legacy.id(mod_olympian.WoodTop) || par1World.getBlockLightValue(i1, j1 + 1, k1) < 4 || par1World.getBlockLightOpacity(i1, j1 + 1, k1) > 2) continue;
                    Legacy.setBlock(par1World, i1, j1, k1, Legacy.id(mod_olympian.OlympianLog));
                }
            }
        }
    }

    public boolean canSustainLeaves(World world, int x, int y, int z) {
        return true;
    }

    public boolean isWood(World world, int x, int y, int z) {
        return true;
    }

    public void onBlockRemoval(World world, int i, int j, int k) {
        int byte0 = 4;
        int l = byte0 + 1;
        if (world.checkChunksExist(i - l, j - l, k - l, i + l, j + l, k + l)) {
            for (int i1 = -byte0; i1 <= byte0; ++i1) {
                for (int j1 = -byte0; j1 <= byte0; ++j1) {
                    for (int k1 = -byte0; k1 <= byte0; ++k1) {
                        int i2;
                        int l1 = Legacy.getBlockId(world, i + i1, j + j1, k + k1);
                        if (l1 != Legacy.id(mod_olympian.DarkLeaf) || ((i2 = world.getBlockMetadata(i + i1, j + j1, k + k1)) & 8) != 0) continue;
                        Legacy.setBlock(world, i + i1, j + j1, k + k1, i2 | 8);
                    }
                }
            }
        }
    }
}

