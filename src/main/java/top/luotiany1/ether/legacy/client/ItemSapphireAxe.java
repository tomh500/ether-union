package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.client.mod_olympian;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.item.Item.ToolMaterial;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemStack;

public class ItemSapphireAxe
extends ItemAxe {
    public static final Block[] blocksEffectiveAgainst = new Block[]{Blocks.planks, Blocks.bookshelf, Blocks.log, Blocks.chest, Blocks.double_stone_slab, Blocks.stone_slab, Blocks.pumpkin, Blocks.lit_pumpkin, mod_olympian.WhitePlank, mod_olympian.OlympianLog};

    public ItemSapphireAxe(int par1, ToolMaterial par2EnumToolMaterial) {
        super(par2EnumToolMaterial);
    }

    public float getStrVsBlock(ItemStack par1ItemStack, Block par2Block) {
        return par2Block != null && (par2Block.getMaterial() == Material.wood || par2Block.getMaterial() == Material.plants || par2Block.getMaterial() == Material.vine) ? this.efficiencyOnProperMaterial : super.getStrVsBlock(par1ItemStack, par2Block);
    }

    public boolean hasEffect(ItemStack par1ItemStack) {
        return par1ItemStack.isItemEnchanted();
    }

    public String getTextureFile() {
        return "/items.png";
    }
}

