package top.luotiany1.ether.reborn.common.blocks;

import top.luotiany1.ether.reborn.AOM;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;

public class ForbidenBricks
extends Block {
    public ForbidenBricks(int par1) {
        super(Material.rock);
        this.setCreativeTab(AOM.tabBlock);
        this.setTextureName("oblionbricks");
    }
}

