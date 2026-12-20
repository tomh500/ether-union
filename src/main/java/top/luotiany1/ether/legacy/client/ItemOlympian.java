package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;

public class ItemOlympian
extends Item {
    public ItemOlympian(int par1) {
        super();
        this.setCreativeTab(CreativeTabs.tabMaterials);
    }

    public String getTextureFile() {
        return "/items.png";
    }
}

