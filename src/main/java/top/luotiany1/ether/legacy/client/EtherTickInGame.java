package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.client.FMLClientHandler;
import top.luotiany1.ether.compat.ITickHandler;
import top.luotiany1.ether.compat.TickType;
import java.util.EnumSet;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityClientPlayerMP;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.item.ItemStack;

public class EtherTickInGame
implements ITickHandler {
    public void tickStart(EnumSet<TickType> type, Object ... tickData) {
    }

    public void tickEnd(EnumSet<TickType> type, Object ... tickData) {
        if (type.equals(EnumSet.of(TickType.CLIENT))) {
            Minecraft mc = Minecraft.getMinecraft();
            GuiScreen curScreen = Minecraft.getMinecraft().currentScreen;
            if (curScreen != null) {
                this.onTickInGui(mc, curScreen);
            } else {
                this.onTickInGame(mc);
            }
        }
    }

    private void onTickInGame(Minecraft minecraft) {
        Minecraft mc = Minecraft.getMinecraft();
        EntityClientPlayerMP p = FMLClientHandler.instance().getClient().thePlayer;
        ItemStack boots = p.inventory.armorInventory[0];
        ItemStack legs = p.inventory.armorInventory[1];
        ItemStack chest = p.inventory.armorInventory[2];
        ItemStack helm = p.inventory.armorInventory[3];
    }

    private void onTickInGui(Minecraft minecraft, GuiScreen gui) {
    }

    public EnumSet<TickType> ticks() {
        return EnumSet.of(TickType.CLIENT, TickType.RENDER);
    }

    public String getLabel() {
        return "TickHandler.CLIENT";
    }
}

