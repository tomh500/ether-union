package top.luotiany1.ether.reborn.client;

import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.relauncher.Side;
import net.minecraft.block.Block;

public class Register {
    public static void ImportLoad(FMLInitializationEvent event) {
        if (event.getSide() == Side.CLIENT) {
            // empty if block
        }
    }

    public static void ImportPostInit() {
    }

    public static void ImportServerStarting() {
    }

    public static void ImportPreInit() {
    }

    public static void registerBlock(Block block, String string) {
        GameRegistry.registerBlock((Block)block, (String)string);
    }
}

