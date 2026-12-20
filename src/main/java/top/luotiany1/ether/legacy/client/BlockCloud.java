package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockCloud
extends Block {
    public BlockCloud(int par1, int par2) {
        super(Material.air);
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    public void onEntityCollidedWithBlock(World world, int i, int j, int k, Entity entity) {
        entity.fallDistance = 0.0f;
        if (world.getBlockMetadata(i, j, k) == 1) {
            entity.motionY = 2.0;
        } else if (entity.motionY < 0.0) {
            entity.motionY *= 0.005;
        }
    }

    public int getRenderColor(int i) {
        if (i == 1) {
            return 0xEEFBFB;
        }
        return i != 2 ? 0xEEFBFB : 0xEEFBFB;
    }

    public boolean shouldSideBeRendered(IBlockAccess iblockaccess, int i, int j, int k, int l) {
        return super.shouldSideBeRendered(iblockaccess, i, j, k, 1 - l);
    }

    public AxisAlignedBB getCollisionBoundingBoxFromPool(World world, int i, int j, int k) {
        if (world.getBlockMetadata(i, j, k) == 1) {
            return AxisAlignedBB.getBoundingBox((double)i, (double)j, (double)k, (double)i, (double)j, (double)k);
        }
        return AxisAlignedBB.getBoundingBox((double)i, (double)j, (double)k, (double)(i + 1), (double)j, (double)(k + 1));
    }

    public boolean isOpaqueCube() {
        return false;
    }

    public int getRenderBlockPass() {
        return 1;
    }
}

