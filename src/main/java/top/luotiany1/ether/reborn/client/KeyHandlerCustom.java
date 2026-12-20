package top.luotiany1.ether.reborn.client;

import cpw.mods.fml.client.FMLClientHandler;
import cpw.mods.fml.client.registry.ClientRegistry;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.InputEvent;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.settings.KeyBinding;

public class KeyHandlerCustom {
    public static final int CUSTOM_INV = 0;
    private static final String[] desc = new String[]{"key.tut_inventory.desc"};
    private static final int[] keyValues = new int[]{25};
    private final KeyBinding[] keys = new KeyBinding[desc.length];

    public KeyHandlerCustom() {
        for (int i = 0; i < desc.length; ++i) {
            this.keys[i] = new KeyBinding(desc[i], keyValues[i], "key.tutorial.category");
            ClientRegistry.registerKeyBinding((KeyBinding)this.keys[i]);
        }
    }

    public String getLabel() {
        return "Ether wings";
    }

    @SubscribeEvent
    public void onKeyInput(InputEvent.KeyInputEvent event) {
        if (FMLClientHandler.instance().getClient().currentScreen == null && this.keys[0].isPressed()) {
            top.luotiany1.ether.WingsNetwork.CHANNEL.sendToServer(new top.luotiany1.ether.WingsNetwork.OpenInventory());
        }
    }
}

