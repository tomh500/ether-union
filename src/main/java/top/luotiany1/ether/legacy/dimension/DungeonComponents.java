package top.luotiany1.ether.legacy.dimension;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.client.EtherChests;
import top.luotiany1.ether.legacy.dimension.EtherDungeonHooks;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.inventory.IInventory;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraft.world.World;

public class DungeonComponents {
    public boolean generate(World world, Random rand, int i, int j, int k) {
        return false;
    }

    public static void addMobSpawner(World world, Random random, int i, int j, int k, int l) {
        Legacy.setBlock(world, i, j, k, Legacy.id(Blocks.mob_spawner));
        TileEntityMobSpawner tileentitymobspawner = (TileEntityMobSpawner)world.getTileEntity(i, j, k);
        if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().setEntityName(DungeonComponents.pickMobSpawner(random));
        } else {
            System.err.println("Failed to fetch mob spawner entity at (" + i + ", " + j + ", " + k + ")");
        }
    }

    public static void addDungeonChest(World world, Random random, int i, int j, int k, int l) {
        Legacy.setBlock(world, i, j, k, Legacy.id(Blocks.chest));
        TileEntityChest tileentitychest = (TileEntityChest)world.getTileEntity(i + 0, j + 0, k + 0);
        if (tileentitychest != null) {
            EtherChests info = EtherChests.getInfo("dungeonChest");
            WeightedRandomChestContent.generateChestContents((Random)random, (WeightedRandomChestContent[])info.getItems(random), (IInventory)tileentitychest, (int)info.getCount(random));
        }
    }

    private static String pickMobSpawner(Random par1Random) {
        return EtherDungeonHooks.getRandomDungeonMob(par1Random);
    }
}

