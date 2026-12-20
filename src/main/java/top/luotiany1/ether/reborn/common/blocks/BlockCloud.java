package top.luotiany1.ether.reborn.common.blocks;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockCloud
extends Block {
    public BlockCloud(Material par1Material) {
        super(par1Material);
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

    public boolean shouldSideBeRendered(IBlockAccess iblockaccess, int i, int j, int k, int l) {
        return super.shouldSideBeRendered(iblockaccess, i, j, k, 1 - l);
    }

    public AxisAlignedBB getCollisionBoundingBoxFromPool(World world, int i, int j, int k) {
        if (world.getBlockMetadata(i, j, k) == 1) {
            return AxisAlignedBB.getBoundingBox((double)i, (double)j, (double)k, (double)i, (double)j, (double)k);
        }
        return AxisAlignedBB.getBoundingBox((double)i, (double)j, (double)k, (double)(i + 1), (double)j, (double)(k + 1));
    }

    public int getRenderBlockPass() {
        return 1;
    }
}

