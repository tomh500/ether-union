package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.client.FMLClientHandler;
import top.luotiany1.ether.compat.ITickHandler;
import top.luotiany1.ether.compat.TickType;
import top.luotiany1.ether.legacy.client.mod_olympian;
import java.util.EnumSet;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityClientPlayerMP;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.item.ItemStack;
import org.lwjgl.input.Keyboard;

public class Flying
implements ITickHandler {
    protected float speedInAir = 0.02f;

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
        EntityClientPlayerMP p = FMLClientHandler.instance().getClient().thePlayer;
        if (p == null || p.worldObj == null) return;
        ItemStack boots = p.inventory.armorInventory[0];
        ItemStack legs = p.inventory.armorInventory[1];
        ItemStack chest = p.inventory.armorInventory[2];
        ItemStack helm = p.inventory.armorInventory[3];
        if (boots == null && legs == null && chest == null && helm == null) {
            return;
        }
        if (boots != null && legs != null && chest != null && helm != null) {
            if (Legacy.itemId(boots) == Legacy.itemId(mod_olympian.RubyBoots) && Legacy.itemId(legs) == Legacy.itemId(mod_olympian.RubyLegs) && Legacy.itemId(chest) == Legacy.itemId(mod_olympian.RubyPlate) && Legacy.itemId(helm) == Legacy.itemId(mod_olympian.RubyHelmet)) {
                if (Keyboard.isKeyDown((int)minecraft.gameSettings.keyBindJump.getKeyCode())) {
                    p.motionY += 0.06799999910593033;
                    this.speedInAir = 0.0335f;
                    if (p.motionY < 0.0) {
                        p.motionY += -p.motionY / 10.0;
                    }
                }
                if (Keyboard.isKeyDown((int)50)) {
                    for (int x = -2; x <= 2; ++x) {
                        for (int y = -2; y <= 2; ++y) {
                            for (int z = -2; z <= 2; ++z) {
                                int block = Legacy.getBlockId(minecraft.theWorld, (int)p.posX + x, (int)p.posY + y, (int)p.posZ + z);
                                if (block != Legacy.id(Blocks.water) && block != Legacy.id(Blocks.flowing_water)) continue;
                                Legacy.setBlock(minecraft.theWorld, (int)p.posX + x, (int)p.posY + y, (int)p.posZ + z, 0);
                            }
                        }
                    }
                }
            }
            minecraft.thePlayer.fallDistance = 0.0f;
        }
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

