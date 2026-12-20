package top.luotiany1.ether;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import top.luotiany1.ether.reborn.common.items.ItemManager;

public final class Wings {
    public static boolean isWing(ItemStack stack) {
        if (stack == null) return false;
        Item item = stack.getItem();
        return item == ItemManager.wings || item == ItemManager.blackwings ||
            item == ItemManager.wingsDiamond || item == ItemManager.wingsRuby ||
            item == ItemManager.wingsCelestial || item == ItemManager.wingsSapphire ||
            item == ItemManager.wingsTopaz;
    }
}
