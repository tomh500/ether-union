package top.luotiany1.ether.reborn.client;

import top.luotiany1.ether.reborn.common.blocks.BlockManager;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;

public class TabEtherBlocks
extends CreativeTabs {
    public TabEtherBlocks(int id, String name) {
        super(id, name);
    }

    @SideOnly(value=Side.CLIENT)
    public Item getTabIconItem() {
        return Item.getItemFromBlock((Block)BlockManager.alpheaGrass);
    }
}

