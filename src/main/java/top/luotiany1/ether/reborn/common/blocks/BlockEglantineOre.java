package top.luotiany1.ether.reborn.common.blocks;

import top.luotiany1.ether.reborn.AOM;
import top.luotiany1.ether.reborn.common.blocks.BlockManager;
import top.luotiany1.ether.reborn.common.items.ItemManager;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockEglantineOre
extends Block {
    private boolean field_150187_a;
    private Random rand = new Random();

    public BlockEglantineOre() {
        super(Material.rock);
        this.setCreativeTab(AOM.tabBlock);
    }

    public int tickRate(World p_149738_1_) {
        return 30;
    }

    public Item getItemDropped(int p_149650_1_, Random p_149650_2_, int p_149650_3_) {
        return ItemManager.eglantine;
    }

    public int quantityDroppedWithBonus(int p_149679_1_, Random p_149679_2_) {
        return this.quantityDropped(p_149679_2_) + p_149679_2_.nextInt(p_149679_1_ + 1);
    }

    public int quantityDropped(Random p_149745_1_) {
        return 4 + p_149745_1_.nextInt(2);
    }

    public void dropBlockAsItemWithChance(World p_149690_1_, int p_149690_2_, int p_149690_3_, int p_149690_4_, int p_149690_5_, float p_149690_6_, int p_149690_7_) {
        super.dropBlockAsItemWithChance(p_149690_1_, p_149690_2_, p_149690_3_, p_149690_4_, p_149690_5_, p_149690_6_, p_149690_7_);
    }

    public int getExpDrop(IBlockAccess p_149690_1_, int p_149690_5_, int p_149690_7_) {
        if (this.getItemDropped(p_149690_5_, this.rand, p_149690_7_) != Item.getItemFromBlock((Block)this)) {
            return 1 + this.rand.nextInt(5);
        }
        return 0;
    }

    protected ItemStack createStackedBlock(int p_149644_1_) {
        return new ItemStack(BlockManager.EglantineOre);
    }
}

