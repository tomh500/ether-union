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
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;

public class BlockFireFlower
extends Block {
    protected BlockFireFlower(int par1) {
        super(Material.plants);
        this.setCreativeTab(CreativeTabs.tabDecorations);
        float f = 0.2f;
        this.setBlockBounds(0.5f - f, 0.0f, 0.5f - f, 0.5f + f, f * 3.0f, 0.5f + f);
    }

    public boolean canPlaceBlockAt(World world, int i, int j, int k) {
        return super.canPlaceBlockAt(world, i, j, k) && this.canPlaceBlockOn(world.getBlock(i, j - 1, k));
    }

    protected boolean canPlaceBlockOn(net.minecraft.block.Block soil) {
        int i = Legacy.id(soil);
        return i == Legacy.id(mod_olympian.OlympianGrass) || i == Legacy.id(mod_olympian.DarkDirt) || i == Legacy.id(Blocks.farmland);
    }

    public int legacyDropId(int par1, Random par2Random, int par3) {
        return Legacy.itemId(mod_olympian.FireEssence);
    }

    public void onNeighborBlockChange(World world, int i, int j, int k, Block changedBlock) {
        int l = Legacy.id(changedBlock);
        super.onNeighborBlockChange(world, i, j, k, changedBlock);
        this.checkFlowerChange(world, i, j, k);
    }

    public void updateTick(World world, int i, int j, int k, Random random) {
        this.checkFlowerChange(world, i, j, k);
    }

    protected final void checkFlowerChange(World world, int i, int j, int k) {
        if (!this.canBlockStay(world, i, j, k)) {
            this.dropBlockAsItem(world, i, j, k, world.getBlockMetadata(i, j, k), k);
            world.setBlockToAir(i, j, k);
        }
    }

    public boolean canBlockStay(World world, int i, int j, int k) {
        return (world.getFullBlockLightValue(i, j, k) >= 8 || world.canBlockSeeTheSky(i, j, k)) && this.canPlaceBlockOn(world.getBlock(i, j - 1, k));
    }

    public AxisAlignedBB getCollisionBoundingBoxFromPool(World world, int i, int j, int k) {
        return null;
    }

    public String getTextureFile() {
        return "/blocks.png";
    }

    public boolean isOpaqueCube() {
        return false;
    }

    public boolean renderAsNormalBlock() {
        return false;
    }

    public int getRenderType() {
        return 1;
    }
    @Override public net.minecraft.item.Item getItemDropped(int meta, java.util.Random random, int fortune) {
        return net.minecraft.item.Item.getItemById(legacyDropId(meta, random, fortune));
    }
}
