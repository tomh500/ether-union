package top.luotiany1.ether.reborn.common.blocks;

import top.luotiany1.ether.reborn.AOM;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;

public class BlockAlpheaDirt
extends Block {
    public BlockAlpheaDirt() {
        super(Material.grass);
        this.setCreativeTab(AOM.tabBlock);
        this.setTextureName("alphea_dirt");
        this.setStepSound(Block.soundTypeGrass);
    }
}

