package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.client.mod_olympian;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;

public class AmethystOre
extends Block {
    public AmethystOre(int par1, int par2) {
        super(Material.rock);
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    public String getTextureFile() {
        return "/blocks.png";
    }

    public int legacyDropId(int i, Random random, int j) {
        return Legacy.itemId(mod_olympian.Amethyst);
    }

    public int quantityDropped(Random random) {
        return 1;
    }
    @Override public net.minecraft.item.Item getItemDropped(int meta, java.util.Random random, int fortune) {
        return net.minecraft.item.Item.getItemById(legacyDropId(meta, random, fortune));
    }
}
