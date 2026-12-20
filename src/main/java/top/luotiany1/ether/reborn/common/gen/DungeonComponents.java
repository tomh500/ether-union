package top.luotiany1.ether.reborn.common.gen;

import top.luotiany1.ether.reborn.common.gen.EtherDungeonHooks;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.IInventory;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraft.world.World;
import net.minecraftforge.common.ChestGenHooks;

public class DungeonComponents {
    public boolean generate(World world, Random rand, int i, int j, int k) {
        return false;
    }

    public static void addMobSpawner(World world, Random random, int i, int j, int k, int l) {
        world.setBlock(i, j, k, Blocks.mob_spawner);
        TileEntityMobSpawner tileentitymobspawner = (TileEntityMobSpawner)world.getTileEntity(i, j, k);
        if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().setEntityName(DungeonComponents.pickMobSpawner(random));
        } else {
            System.err.println("Failed to fetch mob spawner entity at (" + i + ", " + j + ", " + k + ")");
        }
    }

    public static void addDungeonChest(World world, Random random, int i, int j, int k, int l) {
        world.setBlock(i, j, k, (Block)Blocks.chest, 0, 2);
        TileEntityChest tileentitychest = (TileEntityChest)world.getTileEntity(i, j, k);
        if (tileentitychest != null) {
            WeightedRandomChestContent.generateChestContents((Random)random, (WeightedRandomChestContent[])ChestGenHooks.getItems((String)"dungeonChest", (Random)random), (IInventory)tileentitychest, (int)ChestGenHooks.getCount((String)"dungeonChest", (Random)random));
        }
    }

    private static String pickMobSpawner(Random par1Random) {
        return EtherDungeonHooks.getRandomDungeonMob(par1Random);
    }
}

