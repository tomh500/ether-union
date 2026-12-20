package top.luotiany1.ether.reborn.common.blocks;

import top.luotiany1.ether.reborn.client.entity.EntityAtlas;
import top.luotiany1.ether.reborn.common.blocks.BlockManager;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public class BlockSpawnBoss
extends Block {
    protected BlockSpawnBoss(Material p_i45394_1_) {
        super(Material.rock);
    }

    public void onEntityWalking(World world, int i, int j, int k, Entity p_149724_5_) {
        if (world.isRemote || !(p_149724_5_ instanceof net.minecraft.entity.player.EntityPlayer)) return;
        world.setBlock(i, j, k, BlockManager.holyStone);
        world.setBlock(i + 1, j, k + 1, BlockManager.holyStone);
        world.setBlock(i + 1, j, k + 2, BlockManager.holyStone);
        world.setBlock(i + 1, j, k + 3, BlockManager.holyStone);
        world.setBlock(i + 1, j, k + 4, BlockManager.holyStone);
        world.setBlock(i + 1, j, k + 5, BlockManager.holyStone);
        world.setBlock(i + 1, j, k + 6, BlockManager.holyStone);
        world.setBlock(i + 1, j, k + 7, BlockManager.holyStone);
        world.setBlock(i + 1, j, k + 8, BlockManager.holyStone);
        world.setBlock(i - 1, j, k + 1, BlockManager.holyStone);
        world.setBlock(i - 1, j, k + 2, BlockManager.holyStone);
        world.setBlock(i - 1, j, k + 3, BlockManager.holyStone);
        world.setBlock(i - 1, j, k + 4, BlockManager.holyStone);
        world.setBlock(i - 1, j, k + 5, BlockManager.holyStone);
        world.setBlock(i - 1, j, k + 6, BlockManager.holyStone);
        world.setBlock(i - 1, j, k + 7, BlockManager.holyStone);
        world.setBlock(i - 1, j, k + 8, BlockManager.holyStone);
        world.setBlock(i, j, k + 1, BlockManager.holyStone);
        world.setBlock(i, j, k + 2, BlockManager.holyStone);
        world.setBlock(i, j, k + 3, BlockManager.holyStone);
        world.setBlock(i, j, k + 4, BlockManager.holyStone);
        world.setBlock(i, j, k + 5, BlockManager.holyStone);
        world.setBlock(i, j, k + 6, BlockManager.holyStone);
        world.setBlock(i, j, k + 7, BlockManager.holyStone);
        world.setBlock(i, j, k + 8, BlockManager.holyStone);
        EntityAtlas entitySeraphin = new EntityAtlas(world);
        entitySeraphin.setPosition(i - 3, j + 3, k + 5);
        world.spawnEntityInWorld((Entity)entitySeraphin);
    }
}

