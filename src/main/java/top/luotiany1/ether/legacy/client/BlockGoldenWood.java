package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;

public class BlockGoldenWood
extends Block {
    BlockGoldenWood(int par1) {
        super(Material.grass);
    }

    public String getTextureFile() {
        return "/blocks.png";
    }
}

