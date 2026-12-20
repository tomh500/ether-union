package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import top.luotiany1.ether.legacy.client.mod_olympian;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.IIcon;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockSmoothIceStoneStairs
extends BlockStairs {
    private static final int[][] field_72159_a = new int[][]{{2, 6}, {3, 7}, {2, 3}, {6, 7}, {0, 4}, {1, 5}, {0, 1}, {4, 5}};
    private boolean field_72156_cr = false;
    private int field_72160_cs = 0;
    @SideOnly(value=Side.CLIENT)
    private IIcon stairsTexture;

    protected BlockSmoothIceStoneStairs(int par1, Block par2Block, int par3) {
        super(par2Block, par3);
        this.setLightOpacity(255);
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    public void registerIcons(IIconRegister par1IconRegister) {
        this.blockIcon = par1IconRegister.registerIcon("etherlegacy:smooth_icestone");
        this.stairsTexture = par1IconRegister.registerIcon("etherlegacy:smooth_icestone");
    }

    public IIcon getIcon(int par1, int par2) {
        return par1 == 1 ? this.stairsTexture : (par1 == 0 ? mod_olympian.smooth_icestone.getBlockTextureFromSide(par1) : this.blockIcon);
    }

    public IIcon getBlockTexture(IBlockAccess par1IBlockAccess, int par2, int par3, int par4, int par5) {
        if (par5 == 1) {
            return this.stairsTexture;
        }
        Material material = par1IBlockAccess.getBlock(par2, par3 + 1, par4).getMaterial();
        return this.stairsTexture;
    }

    public void setBlockBoundsBasedOnState(IBlockAccess par1IBlockAccess, int par2, int par3, int par4) {
        if (this.field_72156_cr) {
            this.setBlockBounds(0.5f * (float)(this.field_72160_cs % 2), 0.5f * (float)(this.field_72160_cs / 2 % 2), 0.5f * (float)(this.field_72160_cs / 4 % 2), 0.5f + 0.5f * (float)(this.field_72160_cs % 2), 0.5f + 0.5f * (float)(this.field_72160_cs / 2 % 2), 0.5f + 0.5f * (float)(this.field_72160_cs / 4 % 2));
        } else {
            this.setBlockBounds(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
        }
    }

    public boolean isOpaqueCube() {
        return false;
    }

    public boolean renderAsNormalBlock() {
        return false;
    }

    public int getRenderType() {
        return 10;
    }

    public void func_82541_d(IBlockAccess par1IBlockAccess, int par2, int par3, int par4) {
        int l = par1IBlockAccess.getBlockMetadata(par2, par3, par4);
        if ((l & 4) != 0) {
            this.setBlockBounds(0.0f, 0.5f, 0.0f, 1.0f, 1.0f, 1.0f);
        } else {
            this.setBlockBounds(0.0f, 0.0f, 0.0f, 1.0f, 0.5f, 1.0f);
        }
    }

    public static boolean isBlockStairsID(int par0) {
        return par0 > 0 && Legacy.block(par0) instanceof BlockSmoothIceStoneStairs;
    }

    private boolean func_82540_f(IBlockAccess par1IBlockAccess, int par2, int par3, int par4, int par5) {
        int i1 = Legacy.getBlockId(par1IBlockAccess, par2, par3, par4);
        return BlockSmoothIceStoneStairs.isBlockStairsID(i1) && par1IBlockAccess.getBlockMetadata(par2, par3, par4) == par5;
    }

    public boolean func_82542_g(IBlockAccess par1IBlockAccess, int par2, int par3, int par4) {
        int l = par1IBlockAccess.getBlockMetadata(par2, par3, par4);
        int i1 = l & 3;
        float f = 0.5f;
        float f1 = 1.0f;
        if ((l & 4) != 0) {
            f = 0.0f;
            f1 = 0.5f;
        }
        float f2 = 0.0f;
        float f3 = 1.0f;
        float f4 = 0.0f;
        float f5 = 0.5f;
        boolean flag = true;
        if (i1 == 0) {
            f2 = 0.5f;
            f5 = 1.0f;
            int j1 = Legacy.getBlockId(par1IBlockAccess, par2 + 1, par3, par4);
            int k1 = par1IBlockAccess.getBlockMetadata(par2 + 1, par3, par4);
            if (BlockSmoothIceStoneStairs.isBlockStairsID(j1) && (l & 4) == (k1 & 4)) {
                int l1 = k1 & 3;
                if (l1 == 3 && !this.func_82540_f(par1IBlockAccess, par2, par3, par4 + 1, l)) {
                    f5 = 0.5f;
                    flag = false;
                } else if (l1 == 2 && !this.func_82540_f(par1IBlockAccess, par2, par3, par4 - 1, l)) {
                    f4 = 0.5f;
                    flag = false;
                }
            }
        } else if (i1 == 1) {
            f3 = 0.5f;
            f5 = 1.0f;
            int j1 = Legacy.getBlockId(par1IBlockAccess, par2 - 1, par3, par4);
            int k1 = par1IBlockAccess.getBlockMetadata(par2 - 1, par3, par4);
            if (BlockSmoothIceStoneStairs.isBlockStairsID(j1) && (l & 4) == (k1 & 4)) {
                int l1 = k1 & 3;
                if (l1 == 3 && !this.func_82540_f(par1IBlockAccess, par2, par3, par4 + 1, l)) {
                    f5 = 0.5f;
                    flag = false;
                } else if (l1 == 2 && !this.func_82540_f(par1IBlockAccess, par2, par3, par4 - 1, l)) {
                    f4 = 0.5f;
                    flag = false;
                }
            }
        } else if (i1 == 2) {
            f4 = 0.5f;
            f5 = 1.0f;
            int j1 = Legacy.getBlockId(par1IBlockAccess, par2, par3, par4 + 1);
            int k1 = par1IBlockAccess.getBlockMetadata(par2, par3, par4 + 1);
            if (BlockSmoothIceStoneStairs.isBlockStairsID(j1) && (l & 4) == (k1 & 4)) {
                int l1 = k1 & 3;
                if (l1 == 1 && !this.func_82540_f(par1IBlockAccess, par2 + 1, par3, par4, l)) {
                    f3 = 0.5f;
                    flag = false;
                } else if (l1 == 0 && !this.func_82540_f(par1IBlockAccess, par2 - 1, par3, par4, l)) {
                    f2 = 0.5f;
                    flag = false;
                }
            }
        } else if (i1 == 3) {
            int j1 = Legacy.getBlockId(par1IBlockAccess, par2, par3, par4 - 1);
            int k1 = par1IBlockAccess.getBlockMetadata(par2, par3, par4 - 1);
            if (BlockSmoothIceStoneStairs.isBlockStairsID(j1) && (l & 4) == (k1 & 4)) {
                int l1 = k1 & 3;
                if (l1 == 1 && !this.func_82540_f(par1IBlockAccess, par2 + 1, par3, par4, l)) {
                    f3 = 0.5f;
                    flag = false;
                } else if (l1 == 0 && !this.func_82540_f(par1IBlockAccess, par2 - 1, par3, par4, l)) {
                    f2 = 0.5f;
                    flag = false;
                }
            }
        }
        this.setBlockBounds(f2, f, f4, f3, f1, f5);
        return flag;
    }

    public boolean func_82544_h(IBlockAccess par1IBlockAccess, int par2, int par3, int par4) {
        int l = par1IBlockAccess.getBlockMetadata(par2, par3, par4);
        int i1 = l & 3;
        float f = 0.5f;
        float f1 = 1.0f;
        if ((l & 4) != 0) {
            f = 0.0f;
            f1 = 0.5f;
        }
        float f2 = 0.0f;
        float f3 = 0.5f;
        float f4 = 0.5f;
        float f5 = 1.0f;
        boolean flag = false;
        if (i1 == 0) {
            int j1 = Legacy.getBlockId(par1IBlockAccess, par2 - 1, par3, par4);
            int k1 = par1IBlockAccess.getBlockMetadata(par2 - 1, par3, par4);
            if (BlockSmoothIceStoneStairs.isBlockStairsID(j1) && (l & 4) == (k1 & 4)) {
                int l1 = k1 & 3;
                if (l1 == 3 && !this.func_82540_f(par1IBlockAccess, par2, par3, par4 - 1, l)) {
                    f4 = 0.0f;
                    f5 = 0.5f;
                    flag = true;
                } else if (l1 == 2 && !this.func_82540_f(par1IBlockAccess, par2, par3, par4 + 1, l)) {
                    f4 = 0.5f;
                    f5 = 1.0f;
                    flag = true;
                }
            }
        } else if (i1 == 1) {
            int j1 = Legacy.getBlockId(par1IBlockAccess, par2 + 1, par3, par4);
            int k1 = par1IBlockAccess.getBlockMetadata(par2 + 1, par3, par4);
            if (BlockSmoothIceStoneStairs.isBlockStairsID(j1) && (l & 4) == (k1 & 4)) {
                f2 = 0.5f;
                f3 = 1.0f;
                int l1 = k1 & 3;
                if (l1 == 3 && !this.func_82540_f(par1IBlockAccess, par2, par3, par4 - 1, l)) {
                    f4 = 0.0f;
                    f5 = 0.5f;
                    flag = true;
                } else if (l1 == 2 && !this.func_82540_f(par1IBlockAccess, par2, par3, par4 + 1, l)) {
                    f4 = 0.5f;
                    f5 = 1.0f;
                    flag = true;
                }
            }
        } else if (i1 == 2) {
            int j1 = Legacy.getBlockId(par1IBlockAccess, par2, par3, par4 - 1);
            int k1 = par1IBlockAccess.getBlockMetadata(par2, par3, par4 - 1);
            if (BlockSmoothIceStoneStairs.isBlockStairsID(j1) && (l & 4) == (k1 & 4)) {
                f4 = 0.0f;
                f5 = 0.5f;
                int l1 = k1 & 3;
                if (l1 == 1 && !this.func_82540_f(par1IBlockAccess, par2 - 1, par3, par4, l)) {
                    flag = true;
                } else if (l1 == 0 && !this.func_82540_f(par1IBlockAccess, par2 + 1, par3, par4, l)) {
                    f2 = 0.5f;
                    f3 = 1.0f;
                    flag = true;
                }
            }
        } else if (i1 == 3) {
            int j1 = Legacy.getBlockId(par1IBlockAccess, par2, par3, par4 + 1);
            int k1 = par1IBlockAccess.getBlockMetadata(par2, par3, par4 + 1);
            if (BlockSmoothIceStoneStairs.isBlockStairsID(j1) && (l & 4) == (k1 & 4)) {
                int l1 = k1 & 3;
                if (l1 == 1 && !this.func_82540_f(par1IBlockAccess, par2 - 1, par3, par4, l)) {
                    flag = true;
                } else if (l1 == 0 && !this.func_82540_f(par1IBlockAccess, par2 + 1, par3, par4, l)) {
                    f2 = 0.5f;
                    f3 = 1.0f;
                    flag = true;
                }
            }
        }
        if (flag) {
            this.setBlockBounds(f2, f, f4, f3, f1, f5);
        }
        return flag;
    }

    public void addCollisionBoxesToList(World par1World, int par2, int par3, int par4, AxisAlignedBB par5AxisAlignedBB, List par6List, Entity par7Entity) {
        this.func_82541_d((IBlockAccess)par1World, par2, par3, par4);
        super.addCollisionBoxesToList(par1World, par2, par3, par4, par5AxisAlignedBB, par6List, par7Entity);
        boolean flag = this.func_82542_g((IBlockAccess)par1World, par2, par3, par4);
        super.addCollisionBoxesToList(par1World, par2, par3, par4, par5AxisAlignedBB, par6List, par7Entity);
        if (flag && this.func_82544_h((IBlockAccess)par1World, par2, par3, par4)) {
            super.addCollisionBoxesToList(par1World, par2, par3, par4, par5AxisAlignedBB, par6List, par7Entity);
        }
        this.setBlockBounds(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
    }

    public void onBlockPlacedBy(World par1World, int par2, int par3, int par4, EntityLiving par5EntityLiving, ItemStack par6ItemStack) {
        int l = MathHelper.floor_double((double)((double)(par5EntityLiving.rotationYaw * 4.0f / 360.0f) + 0.5)) & 3;
        int i1 = par1World.getBlockMetadata(par2, par3, par4) & 4;
        if (l == 0) {
            par1World.setBlockMetadataWithNotify(par2, par3, par4, 2 | i1, 2);
        }
        if (l == 1) {
            par1World.setBlockMetadataWithNotify(par2, par3, par4, 1 | i1, 2);
        }
        if (l == 2) {
            par1World.setBlockMetadataWithNotify(par2, par3, par4, 3 | i1, 2);
        }
        if (l == 3) {
            par1World.setBlockMetadataWithNotify(par2, par3, par4, 0 | i1, 2);
        }
    }

    public int onBlockPlaced(World par1World, int par2, int par3, int par4, int par5, float par6, float par7, float par8, int par9) {
        return par5 != 0 && (par5 == 1 || (double)par7 <= 0.5) ? par9 : par9 | 4;
    }

    public MovingObjectPosition collisionRayTrace(World par1World, int par2, int par3, int par4, Vec3 par5Vec3, Vec3 par6Vec3) {
        int l1;
        int k1;
        int j1;
        MovingObjectPosition[] amovingobjectposition = new MovingObjectPosition[8];
        int l = par1World.getBlockMetadata(par2, par3, par4);
        int i1 = l & 3;
        boolean flag = (l & 4) == 4;
        int[] aint = field_72159_a[i1 + (flag ? 4 : 0)];
        this.field_72156_cr = true;
        for (int i2 = 0; i2 < 8; ++i2) {
            this.field_72160_cs = i2;
            int[] aint1 = aint;
            j1 = aint.length;
            for (k1 = 0; k1 < j1; ++k1) {
                l1 = aint1[k1];
                if (l1 != i2) continue;
            }
            amovingobjectposition[i2] = super.collisionRayTrace(par1World, par2, par3, par4, par5Vec3, par6Vec3);
        }
        int[] aint2 = aint;
        int j2 = aint.length;
        for (j1 = 0; j1 < j2; ++j1) {
            k1 = aint2[j1];
            amovingobjectposition[k1] = null;
        }
        MovingObjectPosition movingobjectposition = null;
        double d0 = 0.0;
        MovingObjectPosition[] amovingobjectposition1 = amovingobjectposition;
        l1 = amovingobjectposition.length;
        for (int k2 = 0; k2 < l1; ++k2) {
            double d1;
            MovingObjectPosition movingobjectposition1 = amovingobjectposition1[k2];
            if (movingobjectposition1 == null || !((d1 = movingobjectposition1.hitVec.squareDistanceTo(par6Vec3)) > d0)) continue;
            movingobjectposition = movingobjectposition1;
            d0 = d1;
        }
        return movingobjectposition;
    }
}

