package top.luotiany1.ether.reborn.client;

import top.luotiany1.ether.reborn.client.ExtendedPlayer;
import top.luotiany1.ether.reborn.common.items.ItemManager;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.IExtendedEntityProperties;
import net.minecraftforge.event.entity.EntityEvent;
import net.minecraftforge.event.entity.living.LivingEvent;

public class NoFallEvent {
    @SubscribeEvent
    public void clonePlayer(net.minecraftforge.event.entity.player.PlayerEvent.Clone event) {
        if (event.wasDeath && !event.entityPlayer.worldObj.getGameRules().getGameRuleBooleanValue("keepInventory")) return;
        net.minecraft.nbt.NBTTagCompound saved = new net.minecraft.nbt.NBTTagCompound();
        ExtendedPlayer.get(event.original).saveNBTData(saved);
        ExtendedPlayer.get(event.entityPlayer).loadNBTData(saved);
    }

    @SubscribeEvent
    public void dropWings(net.minecraftforge.event.entity.living.LivingDropsEvent event) {
        if (!(event.entityLiving instanceof EntityPlayer) || event.entityLiving.worldObj.isRemote ||
            event.entityLiving.worldObj.getGameRules().getGameRuleBooleanValue("keepInventory")) return;
        EntityPlayer player = (EntityPlayer)event.entityLiving;
        Inventory inventory = ExtendedPlayer.get(player).inventory;
        for (int slot = 0; slot < inventory.getSizeInventory(); slot++) {
            ItemStack stack = inventory.getStackInSlot(slot);
            if (stack == null) continue;
            event.drops.add(new net.minecraft.entity.item.EntityItem(player.worldObj, player.posX, player.posY, player.posZ, stack.copy()));
            inventory.setInventorySlotContents(slot, null);
        }
    }
    @SubscribeEvent
    public void onLivingUpdateEvent(LivingEvent.LivingUpdateEvent event) {
        if (event.entity instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer)event.entity;
            if (player.worldObj.isRemote) return;
            ExtendedPlayer properties = ExtendedPlayer.get(player);
            boolean wings = top.luotiany1.ether.Wings.isWing(player.inventory.armorInventory[2]);
            for (int slot = 0; slot < properties.inventory.getSizeInventory(); slot++)
                wings |= top.luotiany1.ether.Wings.isWing(properties.inventory.getStackInSlot(slot));
            if (wings) {
                if (!properties.wingFlight) {
                    properties.previousFlight = player.capabilities.allowFlying;
                    properties.wingFlight = true;
                    player.capabilities.allowFlying = true;
                    player.sendPlayerAbilities();
                }
                player.fallDistance = 0;
            } else if (properties.wingFlight) {
                properties.wingFlight = false;
                player.capabilities.allowFlying = properties.previousFlight || player.capabilities.isCreativeMode;
                if (!player.capabilities.allowFlying) player.capabilities.isFlying = false;
                player.sendPlayerAbilities();
            }
        }
    }

    @SubscribeEvent
    public void onEntityConstructing(EntityEvent.EntityConstructing event) {
        if (event.entity instanceof EntityPlayer && ExtendedPlayer.get((EntityPlayer)event.entity) == null) {
            ExtendedPlayer.register((EntityPlayer)event.entity);
        }
    }
}

