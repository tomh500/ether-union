package top.luotiany1.ether.reborn.client;

import top.luotiany1.ether.reborn.client.Inventory;
import top.luotiany1.ether.reborn.client.SlotArmor;
import top.luotiany1.ether.reborn.client.SlotWings;
import top.luotiany1.ether.reborn.common.items.ItemWings;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;

public class ContainerPlayer
extends Container {
    private static final int ARMOR_START = 2;
    private static final int ARMOR_END = 5;
    private static final int INV_START = 6;
    private static final int INV_END = 32;
    private static final int HOTBAR_START = 33;
    private static final int HOTBAR_END = 41;

    public ContainerPlayer(EntityPlayer player, InventoryPlayer inventoryPlayer, Inventory inventoryCustom) {
        int i;
        this.addSlotToContainer(new SlotWings(inventoryCustom, 0, 80, 8));
        this.addSlotToContainer(new SlotWings(inventoryCustom, 1, 80, 26));
        for (i = 0; i < 4; ++i) {
            this.addSlotToContainer(new SlotArmor(player, (IInventory)inventoryPlayer, inventoryPlayer.getSizeInventory() - 1 - i, 8, 8 + i * 18, i));
        }
        for (i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.addSlotToContainer(new Slot((IInventory)inventoryPlayer, j + i * 9 + 9, 8 + j * 18, 84 + i * 18));
            }
        }
        for (i = 0; i < 9; ++i) {
            this.addSlotToContainer(new Slot((IInventory)inventoryPlayer, i, 8 + i * 18, 142));
        }
    }

    public boolean canInteractWith(EntityPlayer player) {
        return true;
    }

    public ItemStack transferStackInSlot(EntityPlayer player, int par2) {
        ItemStack itemstack = null;
        Slot slot = (Slot)this.inventorySlots.get(par2);
        if (slot != null && slot.getHasStack()) {
            int type;
            ItemStack itemstack1 = slot.getStack();
            itemstack = itemstack1.copy();
            if (par2 < 6) {
                if (!this.mergeItemStack(itemstack1, 6, 42, true)) {
                    return null;
                }
                slot.onSlotChange(itemstack1, itemstack);
            } else if (top.luotiany1.ether.Wings.isWing(itemstack1) ? !this.mergeItemStack(itemstack1, 0, 2, false) : (itemstack1.getItem() instanceof ItemArmor ? !this.mergeItemStack(itemstack1, 2 + (type = ((ItemArmor)itemstack1.getItem()).armorType), 2 + type + 1, false) : (par2 >= 6 && par2 < 33 ? !this.mergeItemStack(itemstack1, 33, 42, false) : par2 >= 33 && par2 < 42 && !this.mergeItemStack(itemstack1, 6, 33, false)))) {
                return null;
            }
            if (itemstack1.stackSize == 0) {
                slot.putStack((ItemStack)null);
            } else {
                slot.onSlotChanged();
            }
            if (itemstack1.stackSize == itemstack.stackSize) {
                return null;
            }
            slot.onPickupFromSlot(player, itemstack1);
        }
        return itemstack;
    }
}

