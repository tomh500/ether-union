package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public class OlympianCustomBlocks
extends Block {
    protected final boolean isDoubleSlab;

    public OlympianCustomBlocks(int par1, boolean par2, int texture) {
        super(Material.rock);
        this.setCreativeTab(CreativeTabs.tabBlock);
        this.isDoubleSlab = par2;
    }

    public String getTextureFile() {
        return "/blocks.png";
    }

    public void onEntityCollidedWithBlock(World world, int i, int j, int k, Entity entity) {
        entity.setFire(5);
    }

    public void setBlockBoundsForItemRender() {
        if (this.isDoubleSlab) {
            this.setBlockBounds(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
        } else {
            this.setBlockBounds(0.0f, 0.0f, 0.0f, 1.0f, 0.5f, 1.0f);
        }
    }

    public boolean isOpaqueCube() {
        return false;
    }
}

