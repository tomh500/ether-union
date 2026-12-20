package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.client.mod_olympian;
import net.minecraft.block.Block;
import net.minecraft.item.Item.ToolMaterial;
import net.minecraft.item.ItemSpade;

public class ItemSapphireShovel
extends ItemSpade {
    public static final Block[] blocksEffectiveAgainst = new Block[]{Blocks.grass, Blocks.dirt, Blocks.sand, Blocks.gravel, Blocks.snow_layer, Blocks.snow, Blocks.clay, Blocks.farmland, Blocks.soul_sand, Blocks.mycelium, mod_olympian.OlympianGrass, mod_olympian.DarkDirt};

    public ItemSapphireShovel(int par1, ToolMaterial par2EnumToolMaterial) {
        super(par2EnumToolMaterial);
    }

    public boolean canItemHarvestBlock(Block par1Block) {
        return par1Block == Blocks.snow_layer ? true : (par1Block == Blocks.snow ? true : par1Block == mod_olympian.Cloud);
    }
}

