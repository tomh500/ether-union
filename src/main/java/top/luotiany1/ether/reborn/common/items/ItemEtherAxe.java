package top.luotiany1.ether.reborn.common.items;

import top.luotiany1.ether.reborn.AOM;
import top.luotiany1.ether.reborn.common.blocks.BlockManager;
import com.google.common.collect.Sets;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemTool;

public class ItemEtherAxe
extends ItemTool {
    private static final Set blocksEffectiveAgainst = Sets.newHashSet((Object[])new Block[]{Blocks.log, Blocks.planks, Blocks.pumpkin, Blocks.chest, Blocks.log2, Blocks.pumpkin_stem, Blocks.bookshelf, BlockManager.log, BlockManager.whiteWood});

    public ItemEtherAxe(Item.ToolMaterial toolMaterial) {
        super(3.0f, toolMaterial, blocksEffectiveAgainst);
        this.setCreativeTab(AOM.tabItems);
    }

    public float getStrVsBlock(ItemStack p_150893_1_, Block p_150893_2_) {
        return p_150893_2_.getMaterial() != Material.wood && p_150893_2_.getMaterial() != Material.plants && p_150893_2_.getMaterial() != Material.vine ? super.getStrVsBlock(p_150893_1_, p_150893_2_) : this.efficiencyOnProperMaterial;
    }
}

