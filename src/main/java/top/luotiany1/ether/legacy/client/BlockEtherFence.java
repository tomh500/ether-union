package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFence;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockEtherFence
extends BlockFence {
    private final String field_94464_a;

    public BlockEtherFence(int par1, String par2Str, Material par3Material) {
        super("etherlegacy:" + par2Str, par3Material);
        this.field_94464_a = par2Str;
        this.setCreativeTab(CreativeTabs.tabDecorations);
    }

    public void addCollisionBoxesToList(World par1World, int par2, int par3, int par4, AxisAlignedBB par5AxisAlignedBB, List par6List, Entity par7Entity) {
        boolean flag = this.canConnectFenceTo((IBlockAccess)par1World, par2, par3, par4 - 1);
        boolean flag1 = this.canConnectFenceTo((IBlockAccess)par1World, par2, par3, par4 + 1);
        boolean flag2 = this.canConnectFenceTo((IBlockAccess)par1World, par2 - 1, par3, par4);
        boolean flag3 = this.canConnectFenceTo((IBlockAccess)par1World, par2 + 1, par3, par4);
        float f = 0.375f;
        float f1 = 0.625f;
        float f2 = 0.375f;
        float f3 = 0.625f;
        if (flag) {
            f2 = 0.0f;
        }
        if (flag1) {
            f3 = 1.0f;
        }
        if (flag || flag1) {
            this.setBlockBounds(f, 0.0f, f2, f1, 1.5f, f3);
            super.addCollisionBoxesToList(par1World, par2, par3, par4, par5AxisAlignedBB, par6List, par7Entity);
        }
        f2 = 0.375f;
        f3 = 0.625f;
        if (flag2) {
            f = 0.0f;
        }
        if (flag3) {
            f1 = 1.0f;
        }
        if (flag2 || flag3 || !flag && !flag1) {
            this.setBlockBounds(f, 0.0f, f2, f1, 1.5f, f3);
            super.addCollisionBoxesToList(par1World, par2, par3, par4, par5AxisAlignedBB, par6List, par7Entity);
        }
        if (flag) {
            f2 = 0.0f;
        }
        if (flag1) {
            f3 = 1.0f;
        }
        this.setBlockBounds(f, 0.0f, f2, f1, 1.0f, f3);
    }

    public void setBlockBoundsBasedOnState(IBlockAccess par1IBlockAccess, int par2, int par3, int par4) {
        boolean var5 = this.canConnectFenceTo(par1IBlockAccess, par2, par3, par4 - 1);
        boolean var6 = this.canConnectFenceTo(par1IBlockAccess, par2, par3, par4 + 1);
        boolean var7 = this.canConnectFenceTo(par1IBlockAccess, par2 - 1, par3, par4);
        boolean var8 = this.canConnectFenceTo(par1IBlockAccess, par2 + 1, par3, par4);
        float var9 = 0.375f;
        float var10 = 0.625f;
        float var11 = 0.375f;
        float var12 = 0.625f;
        if (var5) {
            var11 = 0.0f;
        }
        if (var6) {
            var12 = 1.0f;
        }
        if (var7) {
            var9 = 0.0f;
        }
        if (var8) {
            var10 = 1.0f;
        }
        this.setBlockBounds(var9, 0.0f, var11, var10, 1.0f, var12);
    }

    public boolean isOpaqueCube() {
        return false;
    }

    public boolean renderAsNormalBlock() {
        return false;
    }

    public boolean getBlocksMovement(IBlockAccess par1IBlockAccess, int par2, int par3, int par4) {
        return false;
    }

    public int getRenderType() {
        return 11;
    }

    public boolean canConnectFenceTo(IBlockAccess par1IBlockAccess, int par2, int par3, int par4) {
        int var5 = Legacy.getBlockId(par1IBlockAccess, par2, par3, par4);
        if (var5 != Legacy.id(this) && var5 != Legacy.id(Blocks.fence_gate)) {
            Block var6 = Legacy.block(var5);
            return var6 != null && var6.getMaterial().isOpaque() && var6.renderAsNormalBlock() ? var6.getMaterial() != Material.gourd : false;
        }
        return true;
    }

    public static boolean isIdAFence(int par0) {
        return par0 == Legacy.id(Blocks.fence) || par0 == Legacy.id(Blocks.nether_brick_fence);
    }

    @SideOnly(value=Side.CLIENT)
    public boolean shouldSideBeRendered(IBlockAccess par1IBlockAccess, int par2, int par3, int par4, int par5) {
        return true;
    }
}

