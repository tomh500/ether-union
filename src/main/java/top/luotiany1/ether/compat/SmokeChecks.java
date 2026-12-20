package top.luotiany1.ether.compat;

import cpw.mods.fml.common.registry.GameRegistry;
import java.util.*;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.common.DimensionManager;
import top.luotiany1.ether.legacy.client.mod_olympian;

public final class SmokeChecks {
    public static void run() throws Exception {
        if (!Boolean.getBoolean("ether.smoke")) return;
        int dimension = mod_olympian.dimension;
        DimensionManager.initDimension(dimension);
        WorldServer world = DimensionManager.getWorld(dimension);
        if (world == null) throw new AssertionError("No Ether world");
        top.luotiany1.ether.legacy.dimension.ChunkProviderOlympian generator =
            new top.luotiany1.ether.legacy.dimension.ChunkProviderOlympian(world, world.getSeed());
        int anchor = 0;
        for (int probe : new int[]{0, 16, -16, 64, -64}) {
            Block[] blocks = new Block[32768];
            generator.func_28071_a(probe, probe, blocks);
            int count = 0;
            for (Block block : blocks) if (block != null) count++;
            System.out.println("ETHER_SMOKE_RAW " + probe + " blocks=" + count);
            if (count > 0) anchor = probe;
        }
        int solid = 0;
        for (int x = -1; x <= 1; x++) for (int z = -1; z <= 1; z++) {
            Chunk chunk = world.getChunkFromChunkCoords(x + anchor, z + anchor);
            if (chunk == null) throw new AssertionError("Null Ether chunk");
            int populated = 0;
            for (int bx = 0; bx < 16; bx++) for (int bz = 0; bz < 16; bz++) for (int y = 0; y < 128; y++) {
                if (chunk.getBlock(bx, y, bz) == mod_olympian.HolyStone) solid++;
                if (chunk.getBlock(bx, y, bz) != net.minecraft.init.Blocks.air) populated++;
            }
            System.out.println("ETHER_SMOKE_CHUNK " + x + "," + z + " blocks=" + populated);
        }
        if (solid == 0) throw new AssertionError("No legacy terrain generated");
        System.out.println("ETHER_SMOKE_TERRAIN_OK stone=" + solid);
        for (String name : new String[]{"LightGuardian", "AngelGuardian", "Atlas", "Ogre",
                "EtherCow", "PigFly", "Araque", "AngelCreeper", "DarkAvenger", "Destroyer",
                "AngelWarrior", "Halloween", "NewAngel", "Duplicate",
                "RebornElf", "RebornElfRed", "RebornElfBlue", "RebornElfYellow", "RebornElfPurple",
                "RebornGhasquid", "RebornDestroyer", "RebornAngelCreeper", "RebornAtlas", "RebornFlying Pig"}) {
            Entity entity = EntityList.createEntityByName(name, world);
            if (entity == null) throw new AssertionError("Unregistered entity " + name);
            entity.setPosition(8, 90, 8);
            NBTTagCompound tag = new NBTTagCompound();
            entity.writeToNBT(tag);
            entity.readFromNBT(tag);
            for (int tick = 0; tick < 5; tick++) entity.onUpdate();
            if (entity instanceof EntityLivingBase && ((EntityLivingBase)entity).getMaxHealth() <= 0)
                throw new AssertionError("Invalid entity health " + name);
            System.out.println("ETHER_SMOKE_ENTITY_OK " + name);
        }
        if (!(DimensionManager.createProviderFor(-1) instanceof net.minecraft.world.WorldProviderHell))
            throw new AssertionError("Vanilla Nether provider was replaced");
        net.minecraft.world.biome.BiomeGenBase[] biomes = net.minecraft.world.biome.BiomeGenBase.getBiomeGenArray();
        if (biomes[top.luotiany1.ether.EtherConfig.legacyBiome] != mod_olympian.Ether ||
            biomes[top.luotiany1.ether.EtherConfig.rebornBiome] != top.luotiany1.ether.reborn.common.CommonProxy.Ether ||
            biomes[top.luotiany1.ether.EtherConfig.netherBiome] != top.luotiany1.ether.reborn.common.CommonProxy.Nether)
            throw new AssertionError("Ether biomes overwrite each other");
        System.out.println("ETHER_SMOKE_DISTINCT_BIOMES_OK");
        DimensionManager.initDimension(top.luotiany1.ether.reborn.AOM.netherID);
        WorldServer pseudo = DimensionManager.getWorld(top.luotiany1.ether.reborn.AOM.netherID);
        if (pseudo.getChunkFromChunkCoords(0, 0) == null ||
            pseudo.getBiomeGenForCoords(0, 0) != top.luotiany1.ether.reborn.common.CommonProxy.Nether)
            throw new AssertionError("Pseudo Nether world or biome unavailable");
        System.out.println("ETHER_SMOKE_PSEUDO_NETHER_OK dim=" + pseudo.provider.dimensionId);
        checkRecipes(world);
        checkPortals(world);
        top.luotiany1.ether.reborn.client.Inventory original = new top.luotiany1.ether.reborn.client.Inventory();
        original.setInventorySlotContents(0, new net.minecraft.item.ItemStack(top.luotiany1.ether.reborn.common.items.ItemManager.wings));
        original.setInventorySlotContents(1, new net.minecraft.item.ItemStack(top.luotiany1.ether.reborn.common.items.ItemManager.wingsRuby));
        NBTTagCompound saved = new NBTTagCompound();
        original.writeToNBT(saved);
        top.luotiany1.ether.reborn.client.Inventory restored = new top.luotiany1.ether.reborn.client.Inventory();
        restored.readFromNBT(saved);
        if (restored.getStackInSlot(0) == null || restored.getStackInSlot(1) == null ||
            restored.getStackInSlot(1).getItem() != top.luotiany1.ether.reborn.common.items.ItemManager.wingsRuby)
            throw new AssertionError("Wing inventory NBT did not round trip");
        System.out.println("ETHER_SMOKE_WINGS_NBT_OK");
        checkStructures(world);
        CognitionChecks.run(world);
        System.out.println("ETHER_SMOKE_OK");
        MinecraftServer.getServer().initiateShutdown();
    }

    private static void checkStructures(WorldServer world) {
        for (int x = 512; x <= 526; x++) for (int z = -1; z <= 24; z++)
            world.setBlock(x, 90, z, mod_olympian.OlympianGrass, 0, 2);
        boolean generated = new top.luotiany1.ether.legacy.dimension.FloatingCastle().generate(world, new Random(643), 512, 90, 0);
        if (!generated) throw new AssertionError("Legacy dungeon refused valid foundation");
        top.luotiany1.ether.reborn.common.gen.WorldGenTemple.generate(world, new Random(643), 768, 90, 0);
        top.luotiany1.ether.reborn.common.gen.WorldGenCastle.generate(world, new Random(643), 1024, 90, 0);
        System.out.println("ETHER_SMOKE_STRUCTURES_OK");
    }

    private static net.minecraft.inventory.InventoryCrafting matrix() {
        return new net.minecraft.inventory.InventoryCrafting(new net.minecraft.inventory.Container() {
            @Override public boolean canInteractWith(net.minecraft.entity.player.EntityPlayer player) { return true; }
        }, 3, 3);
    }

    private static void checkRecipes(WorldServer world) {
        net.minecraft.inventory.InventoryCrafting craft = matrix();
        craft.setInventorySlotContents(0, new net.minecraft.item.ItemStack(net.minecraft.init.Items.feather));
        craft.setInventorySlotContents(1, new net.minecraft.item.ItemStack(net.minecraft.init.Items.flint));
        craft.setInventorySlotContents(2, new net.minecraft.item.ItemStack(net.minecraft.init.Items.flint));
        net.minecraft.item.ItemStack result = net.minecraft.item.crafting.CraftingManager.getInstance().findMatchingRecipe(craft, world);
        if (result == null || result.getItem() != top.luotiany1.ether.reborn.common.items.ItemManager.lighter)
            throw new AssertionError("Pseudo lighter recipe unavailable");
        boolean vanilla = false;
        for (int a = 0; a < 9; a++) for (int b = 0; b < 9; b++) {
            if (a == b) continue;
            craft = matrix();
            craft.setInventorySlotContents(a, new net.minecraft.item.ItemStack(net.minecraft.init.Items.iron_ingot));
            craft.setInventorySlotContents(b, new net.minecraft.item.ItemStack(net.minecraft.init.Items.flint));
            result = net.minecraft.item.crafting.CraftingManager.getInstance().findMatchingRecipe(craft, world);
            vanilla |= result != null && result.getItem() == net.minecraft.init.Items.flint_and_steel;
        }
        if (!vanilla) throw new AssertionError("Vanilla lighter recipe unavailable");
        System.out.println("ETHER_SMOKE_LIGHTER_RECIPES_OK");
    }

    private static void frame(WorldServer world, int x, Block material) {
        for (int dx = -1; dx <= 2; dx++) for (int dy = -1; dy <= 3; dy++)
            world.setBlock(x + dx, 80 + dy, 0,
                dx == -1 || dx == 2 || dy == -1 || dy == 3 ? material : net.minecraft.init.Blocks.air, 0, 2);
    }

    private static void checkPortals(WorldServer world) {
        frame(world, 32, net.minecraft.init.Blocks.glowstone);
        world.setBlock(32, 80, 0, mod_olympian.CustomFire);
        if (world.getBlock(32, 80, 0) != mod_olympian.OlympianPortal)
            throw new AssertionError("Legacy portal failed");
        frame(world, 48, net.minecraft.init.Blocks.obsidian);
        world.setBlock(48, 80, 0, top.luotiany1.ether.reborn.common.blocks.BlockManager.DimensionalFire);
        if (world.getBlock(48, 80, 0) != top.luotiany1.ether.reborn.common.blocks.BlockManager.netherPortal)
            throw new AssertionError("Pseudo Nether portal failed");
        frame(world, 64, net.minecraft.init.Blocks.glowstone);
        world.setBlock(64, 80, 0, top.luotiany1.ether.reborn.common.blocks.BlockManager.DimensionalFire);
        if (world.getBlock(64, 80, 0) != top.luotiany1.ether.reborn.AOM.etherPortal)
            throw new AssertionError("Reborn Ether portal failed");
        System.out.println("ETHER_SMOKE_PORTALS_OK");
    }
}
