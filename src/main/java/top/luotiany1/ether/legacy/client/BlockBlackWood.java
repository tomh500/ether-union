package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;

public class BlockBlackWood
extends Block {
    BlockBlackWood(int par1) {
        super(Material.grass);
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    public String getTextureFile() {
        return "/blocks.png";
    }
}

