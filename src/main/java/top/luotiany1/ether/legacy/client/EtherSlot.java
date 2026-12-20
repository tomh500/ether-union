package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class EtherSlot
extends Slot {
    private Item[] validItems;

    public EtherSlot(Item[] valid, IInventory par1iInventory, int par2, int par3, int par4) {
        super(par1iInventory, par2, par3, par4);
        this.validItems = valid;
    }

    public boolean isItemValid(ItemStack input) {
        if (this.validItems == null || this.validItems.length == 0) {
            return false;
        }
        for (Item item : this.validItems) {
            if (item != input.getItem()) continue;
            return true;
        }
        return false;
    }
}

