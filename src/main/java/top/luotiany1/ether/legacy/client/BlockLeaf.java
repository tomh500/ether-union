package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import top.luotiany1.ether.legacy.client.mod_olympian;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLeavesBase;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.common.IShearable;

public class BlockLeaf
extends BlockLeavesBase
implements IShearable {
    @SideOnly(value=Side.CLIENT)
    private int field_94394_cP;
    int[] adjacentTreeBlocks;

    protected BlockLeaf(int par1) {
        super(Material.leaves, false);
        this.setTickRandomly(true);
        this.setCreativeTab(CreativeTabs.tabDecorations);
    }

    @SideOnly(value=Side.CLIENT)
    public void breakBlock(World par1World, int par2, int par3, int par4, int par5, int par6) {
        int b0 = 1;
        int j1 = b0 + 1;
        if (par1World.checkChunksExist(par2 - j1, par3 - j1, par4 - j1, par2 + j1, par3 + j1, par4 + j1)) {
            for (int k1 = -b0; k1 <= b0; ++k1) {
                for (int l1 = -b0; l1 <= b0; ++l1) {
                    for (int i2 = -b0; i2 <= b0; ++i2) {
                        int j2 = Legacy.getBlockId(par1World, par2 + k1, par3 + l1, par4 + i2);
                        if (Legacy.block(j2) == null) continue;
                        Legacy.block(j2).beginLeavesDecay(par1World, par2 + k1, par3 + l1, par4 + i2);
                    }
                }
            }
        }
    }

    public void updateTick(World par1World, int par2, int par3, int par4, Random par5Random) {
        int l;
        if (!par1World.isRemote && ((l = par1World.getBlockMetadata(par2, par3, par4)) & 8) != 0 && (l & 4) == 0) {
            int l1;
            int b0 = 4;
            int i1 = b0 + 1;
            int b1 = 32;
            int j1 = b1 * b1;
            int k1 = b1 / 2;
            if (this.adjacentTreeBlocks == null) {
                this.adjacentTreeBlocks = new int[b1 * b1 * b1];
            }
            if (par1World.checkChunksExist(par2 - i1, par3 - i1, par4 - i1, par2 + i1, par3 + i1, par4 + i1)) {
                int k2;
                int j2;
                int i2;
                for (l1 = -b0; l1 <= b0; ++l1) {
                    for (i2 = -b0; i2 <= b0; ++i2) {
                        for (j2 = -b0; j2 <= b0; ++j2) {
                            k2 = Legacy.getBlockId(par1World, par2 + l1, par3 + i2, par4 + j2);
                            Block block = Legacy.block(k2);
                            this.adjacentTreeBlocks[(l1 + k1) * j1 + (i2 + k1) * b1 + j2 + k1] = block != null && block.canSustainLeaves(par1World, par2 + l1, par3 + i2, par4 + j2) ? 0 : (block != null && block.isLeaves(par1World, par2 + l1, par3 + i2, par4 + j2) ? -2 : -1);
                        }
                    }
                }
                for (l1 = 1; l1 <= 4; ++l1) {
                    for (i2 = -b0; i2 <= b0; ++i2) {
                        for (j2 = -b0; j2 <= b0; ++j2) {
                            for (k2 = -b0; k2 <= b0; ++k2) {
                                if (this.adjacentTreeBlocks[(i2 + k1) * j1 + (j2 + k1) * b1 + k2 + k1] != l1 - 1) continue;
                                if (this.adjacentTreeBlocks[(i2 + k1 - 1) * j1 + (j2 + k1) * b1 + k2 + k1] == -2) {
                                    this.adjacentTreeBlocks[(i2 + k1 - 1) * j1 + (j2 + k1) * b1 + k2 + k1] = l1;
                                }
                                if (this.adjacentTreeBlocks[(i2 + k1 + 1) * j1 + (j2 + k1) * b1 + k2 + k1] == -2) {
                                    this.adjacentTreeBlocks[(i2 + k1 + 1) * j1 + (j2 + k1) * b1 + k2 + k1] = l1;
                                }
                                if (this.adjacentTreeBlocks[(i2 + k1) * j1 + (j2 + k1 - 1) * b1 + k2 + k1] == -2) {
                                    this.adjacentTreeBlocks[(i2 + k1) * j1 + (j2 + k1 - 1) * b1 + k2 + k1] = l1;
                                }
                                if (this.adjacentTreeBlocks[(i2 + k1) * j1 + (j2 + k1 + 1) * b1 + k2 + k1] == -2) {
                                    this.adjacentTreeBlocks[(i2 + k1) * j1 + (j2 + k1 + 1) * b1 + k2 + k1] = l1;
                                }
                                if (this.adjacentTreeBlocks[(i2 + k1) * j1 + (j2 + k1) * b1 + (k2 + k1 - 1)] == -2) {
                                    this.adjacentTreeBlocks[(i2 + k1) * j1 + (j2 + k1) * b1 + (k2 + k1 - 1)] = l1;
                                }
                                if (this.adjacentTreeBlocks[(i2 + k1) * j1 + (j2 + k1) * b1 + k2 + k1 + 1] != -2) continue;
                                this.adjacentTreeBlocks[(i2 + k1) * j1 + (j2 + k1) * b1 + k2 + k1 + 1] = l1;
                            }
                        }
                    }
                }
            }
            if ((l1 = this.adjacentTreeBlocks[k1 * j1 + k1 * b1 + k1]) >= 0) {
                par1World.setBlockMetadataWithNotify(par2, par3, par4, l & 0xFFFFFFF7, 4);
            } else {
                this.removeLeaves(par1World, par2, par3, par4);
            }
        }
    }

    @SideOnly(value=Side.CLIENT)
    public void randomDisplayTick(World par1World, int par2, int par3, int par4, Random par5Random) {
        if (par1World.isRainingAt(par2, par3 + 1, par4) && !net.minecraft.world.World.doesBlockHaveSolidTopSurface(par1World, par2, par3 - 1, par4) && par5Random.nextInt(15) == 1) {
            double d0 = (float)par2 + par5Random.nextFloat();
            double d1 = (double)par3 - 0.05;
            double d2 = (float)par4 + par5Random.nextFloat();
            par1World.spawnParticle("dripWater", d0, d1, d2, 0.0, 0.0, 0.0);
        }
    }

    private void removeLeaves(World par1World, int par2, int par3, int par4) {
        this.dropBlockAsItem(par1World, par2, par3, par4, par1World.getBlockMetadata(par2, par3, par4), 0);
        par1World.setBlockToAir(par2, par3, par4);
    }

    public int quantityDropped(Random par1Random) {
        return par1Random.nextInt(20) == 0 ? 1 : 0;
    }

    public int legacyDropId(int par1, Random par2Random, int par3) {
        return Legacy.itemId(mod_olympian.OblivionCutie);
    }

    public void dropBlockAsItemWithChance(World par1World, int par2, int par3, int par4, int par5, float par6, int par7) {
        if (!par1World.isRemote) {
            int j1 = 20;
            if ((par5 & 3) == 3) {
                j1 = 40;
            }
            if (par7 > 0 && (j1 -= 2 << par7) < 10) {
                j1 = 10;
            }
            if (par1World.rand.nextInt(j1) == 0) {
                int k1 = this.legacyDropId(par5, par1World.rand, par7);
                this.dropBlockAsItem(par1World, par2, par3, par4, Legacy.stack(k1, 1, this.damageDropped(par5)));
            }
            j1 = 200;
            if (par7 > 0 && (j1 -= 10 << par7) < 40) {
                j1 = 40;
            }
            if ((par5 & 3) == 0 && par1World.rand.nextInt(j1) == 0) {
                this.dropBlockAsItem(par1World, par2, par3, par4, Legacy.stack(mod_olympian.OlimpyanSapling, 1, 0));
            }
        }
    }

    public void harvestBlock(World par1World, EntityPlayer par2EntityPlayer, int par3, int par4, int par5, int par6) {
        super.harvestBlock(par1World, par2EntityPlayer, par3, par4, par5, par6);
    }

    public boolean isOpaqueCube() {
        return !this.field_150121_P;
    }

    public void setGraphicsLevel(boolean par1) {
        this.field_150121_P = par1;
        this.field_94394_cP = par1 ? 0 : 1;
    }

    @SideOnly(value=Side.CLIENT)
    public void getSubBlocks(int par1, CreativeTabs par2CreativeTabs, List par3List) {
        par3List.add(Legacy.stack(par1, 1, 0));
        par3List.add(Legacy.stack(par1, 1, 1));
        par3List.add(Legacy.stack(par1, 1, 2));
        par3List.add(Legacy.stack(par1, 1, 3));
    }

    protected ItemStack createStackedBlock(int par1) {
        return Legacy.stack(Legacy.id(this), 1, par1 & 3);
    }

    @SideOnly(value=Side.CLIENT)
    public boolean isShearable(ItemStack item, net.minecraft.world.IBlockAccess world, int x, int y, int z) {
        return true;
    }

    public ArrayList<ItemStack> onSheared(ItemStack item, net.minecraft.world.IBlockAccess world, int x, int y, int z, int fortune) {
        ArrayList<ItemStack> ret = new ArrayList<ItemStack>();
        ret.add(Legacy.stack((Block)this, 1, world.getBlockMetadata(x, y, z) & 3));
        return ret;
    }

    public void beginLeavesDecay(World world, int x, int y, int z) {
        world.setBlockMetadataWithNotify(x, y, z, world.getBlockMetadata(x, y, z) | 8, 4);
    }

    public boolean isLeaves(World world, int x, int y, int z) {
        return true;
    }
    @Override public net.minecraft.item.Item getItemDropped(int meta, java.util.Random random, int fortune) {
        return net.minecraft.item.Item.getItemById(legacyDropId(meta, random, fortune));
    }
}
