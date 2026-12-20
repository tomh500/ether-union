package top.luotiany1.ether.reborn.common.blocks;

import top.luotiany1.ether.reborn.client.entity.EntityGhasquid;
import top.luotiany1.ether.reborn.common.blocks.BlockManager;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.world.World;

public class BlockDungeonEnemys
extends Block {
    protected BlockDungeonEnemys(Material p_i45394_1_) {
        super(Material.rock);
    }

    public void onEntityWalking(World world, int i, int j, int k, Entity p_149724_5_) {
        if (world.isRemote || !(p_149724_5_ instanceof net.minecraft.entity.player.EntityPlayer)) return;
        world.setBlock(i, j, k, BlockManager.holyStone);
        world.setBlock(i + 1, j + 1, k - 1, BlockManager.holyStone);
        world.setBlock(i + 1, j + 2, k - 1, BlockManager.holyStone);
        world.setBlock(i + 1, j + 3, k - 1, BlockManager.holyStone);
        world.setBlock(i + 1, j + 1, k, BlockManager.holyStone);
        world.setBlock(i + 1, j + 2, k, BlockManager.holyStone);
        world.setBlock(i + 1, j + 3, k, BlockManager.holyStone);
        world.setBlock(i + 1, j + 1, k + 1, BlockManager.holyStone);
        world.setBlock(i + 1, j + 2, k + 1, BlockManager.holyStone);
        world.setBlock(i + 1, j + 3, k + 1, BlockManager.holyStone);
        world.setBlock(i, j, k + 2, BlockManager.holyStone);
        world.setBlock(i, j, k - 2, BlockManager.holyStone);
        world.setBlock(i, j, k + 1, BlockManager.holyStone);
        world.setBlock(i, j, k - 1, BlockManager.holyStone);
        world.setBlock(i, j, k, BlockManager.holyStone);
        EntityGhasquid entitySeraphin = new EntityGhasquid(world);
        entitySeraphin.setPosition(i - 3, j + 3, k + 5);
        world.spawnEntityInWorld((Entity)entitySeraphin);
        EntityBlaze entityBlaze = new EntityBlaze(world);
        entityBlaze.setPosition((double)(i - 3), (double)(j + 3), (double)(k + 5));
        world.spawnEntityInWorld((Entity)entityBlaze);
        EntitySlime entityAngel = new EntitySlime(world);
        entityAngel.setPosition((double)(i - 3), (double)(j + 3), (double)(k + 5));
        world.spawnEntityInWorld((Entity)entityAngel);
    }
}

