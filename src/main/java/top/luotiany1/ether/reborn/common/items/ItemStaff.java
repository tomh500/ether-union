package top.luotiany1.ether.reborn.common.items;

import top.luotiany1.ether.reborn.AOM;
import net.minecraft.item.Item;

public class ItemStaff
extends Item {
    public ItemStaff(Item.ToolMaterial toolMaterial) {
        this.maxStackSize = 1;
        toolMaterial.getClass();
        this.setCreativeTab(AOM.tabItems);
    }
}

