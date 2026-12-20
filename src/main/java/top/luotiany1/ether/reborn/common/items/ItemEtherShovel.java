package top.luotiany1.ether.reborn.common.items;

import top.luotiany1.ether.reborn.AOM;
import top.luotiany1.ether.reborn.common.blocks.BlockManager;
import com.google.common.collect.Sets;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemTool;

public class ItemEtherShovel
extends ItemTool {
    public static final Set BlockssEffectiveAgainst = Sets.newHashSet((Object[])new Block[]{Blocks.grass, Blocks.dirt, Blocks.sand, Blocks.gravel, Blocks.snow, Blocks.sand, Blocks.mycelium, BlockManager.alpheaGrass, BlockManager.alpheaDirt});

    public ItemEtherShovel(Item.ToolMaterial toolMaterial) {
        super(2.0f, toolMaterial, BlockssEffectiveAgainst);
        this.setCreativeTab(AOM.tabItems);
    }
}

