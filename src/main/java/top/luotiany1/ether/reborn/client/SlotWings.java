package top.luotiany1.ether.reborn.client;

import top.luotiany1.ether.reborn.common.items.ItemWings;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class SlotWings
extends Slot {
    public SlotWings(IInventory inventory, int slotIndex, int x, int y) {
        super(inventory, slotIndex, x, y);
    }

    public boolean isItemValid(ItemStack itemstack) {
        return top.luotiany1.ether.Wings.isWing(itemstack);
    }
}

