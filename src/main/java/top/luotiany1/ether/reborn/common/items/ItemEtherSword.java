package top.luotiany1.ether.reborn.common.items;

import top.luotiany1.ether.reborn.AOM;
import net.minecraft.item.Item;
import net.minecraft.item.ItemSword;

public class ItemEtherSword
extends ItemSword {
    public ItemEtherSword(Item.ToolMaterial toolMaterial) {
        super(toolMaterial);
        this.maxStackSize = 1;
        toolMaterial.getClass();
        this.setCreativeTab(AOM.tabItems);
    }
}

