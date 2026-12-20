package top.luotiany1.ether.reborn.common.blocks;

import top.luotiany1.ether.reborn.AOM;
import top.luotiany1.ether.reborn.common.blocks.BlockEther;
import top.luotiany1.ether.reborn.common.blocks.BlockNether;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFire;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class DimensionFire
extends BlockFire {
    private int[] chanceToEncourageFire = new int[256];
    private int[] abilityToCatchFire = new int[256];
    @SideOnly(value=Side.CLIENT)
    private IIcon[] field_149850_M;
    private static final String __OBFID = "CL_00000245";

    protected DimensionFire() {
        this.setCreativeTab(AOM.tabBlock);
    }

    public void registerIcons(IIconRegister par1IconRegister) {
        this.field_149850_M = new IIcon[2];
        for (int i = 0; i < this.field_149850_M.length; ++i) {
            this.field_149850_M[i] = par1IconRegister.registerIcon("minecraft:fire_layer_" + i);
        }
    }

    @Override @SideOnly(Side.CLIENT)
    public IIcon getFireIcon(int layer) { return this.field_149850_M[layer]; }

    @Override @SideOnly(Side.CLIENT)
    public IIcon getIcon(int side, int metadata) { return this.field_149850_M[0]; }

    public static void func_149843_e() {
        Blocks.fire.func_149842_a(DimensionFire.getIdFromBlock((Block)Blocks.planks), 5, 20);
        Blocks.fire.func_149842_a(DimensionFire.getIdFromBlock((Block)Blocks.double_wooden_slab), 5, 20);
        Blocks.fire.func_149842_a(DimensionFire.getIdFromBlock((Block)Blocks.wooden_slab), 5, 20);
        Blocks.fire.func_149842_a(DimensionFire.getIdFromBlock((Block)Blocks.fence), 5, 20);
        Blocks.fire.func_149842_a(DimensionFire.getIdFromBlock((Block)Blocks.oak_stairs), 5, 20);
        Blocks.fire.func_149842_a(DimensionFire.getIdFromBlock((Block)Blocks.birch_stairs), 5, 20);
        Blocks.fire.func_149842_a(DimensionFire.getIdFromBlock((Block)Blocks.spruce_stairs), 5, 20);
        Blocks.fire.func_149842_a(DimensionFire.getIdFromBlock((Block)Blocks.jungle_stairs), 5, 20);
        Blocks.fire.func_149842_a(DimensionFire.getIdFromBlock((Block)Blocks.log), 5, 5);
        Blocks.fire.func_149842_a(DimensionFire.getIdFromBlock((Block)Blocks.log2), 5, 5);
        Blocks.fire.func_149842_a(DimensionFire.getIdFromBlock((Block)Blocks.leaves), 30, 60);
        Blocks.fire.func_149842_a(DimensionFire.getIdFromBlock((Block)Blocks.leaves2), 30, 60);
        Blocks.fire.func_149842_a(DimensionFire.getIdFromBlock((Block)Blocks.bookshelf), 30, 20);
        Blocks.fire.func_149842_a(DimensionFire.getIdFromBlock((Block)Blocks.tnt), 15, 100);
        Blocks.fire.func_149842_a(DimensionFire.getIdFromBlock((Block)Blocks.tallgrass), 60, 100);
        Blocks.fire.func_149842_a(DimensionFire.getIdFromBlock((Block)Blocks.double_plant), 60, 100);
        Blocks.fire.func_149842_a(DimensionFire.getIdFromBlock((Block)Blocks.yellow_flower), 60, 100);
        Blocks.fire.func_149842_a(DimensionFire.getIdFromBlock((Block)Blocks.red_flower), 60, 100);
        Blocks.fire.func_149842_a(DimensionFire.getIdFromBlock((Block)Blocks.wool), 30, 60);
        Blocks.fire.func_149842_a(DimensionFire.getIdFromBlock((Block)Blocks.vine), 15, 100);
        Blocks.fire.func_149842_a(DimensionFire.getIdFromBlock((Block)Blocks.coal_block), 5, 5);
        Blocks.fire.func_149842_a(DimensionFire.getIdFromBlock((Block)Blocks.hay_block), 60, 20);
        Blocks.fire.func_149842_a(DimensionFire.getIdFromBlock((Block)Blocks.carpet), 60, 20);
    }

    public AxisAlignedBB getCollisionBoundingBoxFromPool(World p_149668_1_, int p_149668_2_, int p_149668_3_, int p_149668_4_) {
        return null;
    }

    public boolean isOpaqueCube() {
        return false;
    }

    public boolean renderAsNormalBlock() {
        return false;
    }

    public int getRenderType() {
        return 3;
    }

    public int quantityDropped(Random p_149745_1_) {
        return 0;
    }

    public int tickRate(World p_149738_1_) {
        return 30;
    }

    private void tryCatchFire(World p_149841_1_, int p_149841_2_, int p_149841_3_, int p_149841_4_, int p_149841_5_, Random p_149841_6_, int p_149841_7_, ForgeDirection face) {
        int j1 = p_149841_1_.getBlock(p_149841_2_, p_149841_3_, p_149841_4_).getFlammability((IBlockAccess)p_149841_1_, p_149841_2_, p_149841_3_, p_149841_4_, face);
        if (p_149841_6_.nextInt(p_149841_5_) < j1) {
            boolean flag;
            boolean bl = flag = p_149841_1_.getBlock(p_149841_2_, p_149841_3_, p_149841_4_) == Blocks.tnt;
            if (p_149841_6_.nextInt(p_149841_7_ + 10) < 5 && !p_149841_1_.isRainingAt(p_149841_2_, p_149841_3_, p_149841_4_)) {
                int k1 = p_149841_7_ + p_149841_6_.nextInt(5) / 4;
                if (k1 > 15) {
                    k1 = 15;
                }
                p_149841_1_.setBlock(p_149841_2_, p_149841_3_, p_149841_4_, (Block)this, k1, 3);
            } else {
                p_149841_1_.setBlockToAir(p_149841_2_, p_149841_3_, p_149841_4_);
            }
            if (flag) {
                Blocks.tnt.onBlockDestroyedByPlayer(p_149841_1_, p_149841_2_, p_149841_3_, p_149841_4_, 1);
            }
        }
    }

    private boolean canNeighborBurn(World p_149847_1_, int p_149847_2_, int p_149847_3_, int p_149847_4_) {
        return this.canCatchFire((IBlockAccess)p_149847_1_, p_149847_2_ + 1, p_149847_3_, p_149847_4_, ForgeDirection.WEST) || this.canCatchFire((IBlockAccess)p_149847_1_, p_149847_2_ - 1, p_149847_3_, p_149847_4_, ForgeDirection.EAST) || this.canCatchFire((IBlockAccess)p_149847_1_, p_149847_2_, p_149847_3_ - 1, p_149847_4_, ForgeDirection.UP) || this.canCatchFire((IBlockAccess)p_149847_1_, p_149847_2_, p_149847_3_ + 1, p_149847_4_, ForgeDirection.DOWN) || this.canCatchFire((IBlockAccess)p_149847_1_, p_149847_2_, p_149847_3_, p_149847_4_ - 1, ForgeDirection.SOUTH) || this.canCatchFire((IBlockAccess)p_149847_1_, p_149847_2_, p_149847_3_, p_149847_4_ + 1, ForgeDirection.NORTH);
    }

    public boolean canCatchFire(IBlockAccess world, int x, int y, int z, ForgeDirection face) {
        return world.getBlock(x, y, z).isFlammable(world, x, y, z, face);
    }

    public int getChanceToEncourageFire(IBlockAccess world, int x, int y, int z, int oldChance, ForgeDirection face) {
        int newChance = world.getBlock(x, y, z).getFireSpreadSpeed(world, x, y, z, face);
        return newChance > oldChance ? newChance : oldChance;
    }

    private int getChanceOfNeighborsEncouragingFire(World p_149845_1_, int p_149845_2_, int p_149845_3_, int p_149845_4_) {
        int b0 = 0;
        if (!p_149845_1_.isAirBlock(p_149845_2_, p_149845_3_, p_149845_4_)) {
            return 0;
        }
        int l = b0;
        l = this.getChanceToEncourageFire((IBlockAccess)p_149845_1_, p_149845_2_ + 1, p_149845_3_, p_149845_4_, l, ForgeDirection.WEST);
        l = this.getChanceToEncourageFire((IBlockAccess)p_149845_1_, p_149845_2_ - 1, p_149845_3_, p_149845_4_, l, ForgeDirection.EAST);
        l = this.getChanceToEncourageFire((IBlockAccess)p_149845_1_, p_149845_2_, p_149845_3_ - 1, p_149845_4_, l, ForgeDirection.UP);
        l = this.getChanceToEncourageFire((IBlockAccess)p_149845_1_, p_149845_2_, p_149845_3_ + 1, p_149845_4_, l, ForgeDirection.DOWN);
        l = this.getChanceToEncourageFire((IBlockAccess)p_149845_1_, p_149845_2_, p_149845_3_, p_149845_4_ - 1, l, ForgeDirection.SOUTH);
        l = this.getChanceToEncourageFire((IBlockAccess)p_149845_1_, p_149845_2_, p_149845_3_, p_149845_4_ + 1, l, ForgeDirection.NORTH);
        return l;
    }

    public boolean isCollidable() {
        return false;
    }

    @Deprecated
    public boolean canBlockCatchFire(IBlockAccess p_149844_1_, int p_149844_2_, int p_149844_3_, int p_149844_4_) {
        return this.canCatchFire(p_149844_1_, p_149844_2_, p_149844_3_, p_149844_4_, ForgeDirection.UP);
    }

    @Deprecated
    public int func_149846_a(World p_149846_1_, int p_149846_2_, int p_149846_3_, int p_149846_4_, int p_149846_5_) {
        return this.getChanceToEncourageFire((IBlockAccess)p_149846_1_, p_149846_2_, p_149846_3_, p_149846_4_, p_149846_5_, ForgeDirection.UP);
    }

    public boolean canPlaceBlockAt(World p_149742_1_, int p_149742_2_, int p_149742_3_, int p_149742_4_) {
        return World.doesBlockHaveSolidTopSurface((IBlockAccess)p_149742_1_, (int)p_149742_2_, (int)(p_149742_3_ - 1), (int)p_149742_4_) || this.canNeighborBurn(p_149742_1_, p_149742_2_, p_149742_3_, p_149742_4_);
    }

    public void onNeighborBlockChange(World p_149695_1_, int p_149695_2_, int p_149695_3_, int p_149695_4_, Block p_149695_5_) {
        if (!World.doesBlockHaveSolidTopSurface((IBlockAccess)p_149695_1_, (int)p_149695_2_, (int)(p_149695_3_ - 1), (int)p_149695_4_) && !this.canNeighborBurn(p_149695_1_, p_149695_2_, p_149695_3_, p_149695_4_)) {
            p_149695_1_.setBlockToAir(p_149695_2_, p_149695_3_, p_149695_4_);
        }
    }

    public void onBlockAdded(World p_149726_1_, int p_149726_2_, int p_149726_3_, int p_149726_4_) {
        if (p_149726_1_.isRemote) return;
        Block floor = p_149726_1_.getBlock(p_149726_2_, p_149726_3_ - 1, p_149726_4_);
        if (floor == Blocks.obsidian && BlockNether.createRebornPortal(p_149726_1_, p_149726_2_, p_149726_3_, p_149726_4_)) return;
        if (floor == Blocks.glowstone && BlockEther.createRebornPortal(p_149726_1_, p_149726_2_, p_149726_3_, p_149726_4_)) return;
        super.onBlockAdded(p_149726_1_, p_149726_2_, p_149726_3_, p_149726_4_);
    }

    @SideOnly(value=Side.CLIENT)
    public int tickRate() {
        return 10;
    }

    @SideOnly(value=Side.CLIENT)
    public void randomDisplayTick(World p_149734_1_, int p_149734_2_, int p_149734_3_, int p_149734_4_, Random p_149734_5_) {
        block12: {
            block11: {
                float f2;
                float f1;
                float f;
                int l;
                if (p_149734_5_.nextInt(24) == 0) {
                    p_149734_1_.playSound((double)((float)p_149734_2_ + 0.5f), (double)((float)p_149734_3_ + 0.5f), (double)((float)p_149734_4_ + 0.5f), "fire.fire", 1.0f + p_149734_5_.nextFloat(), p_149734_5_.nextFloat() * 0.7f + 0.3f, false);
                }
                if (World.doesBlockHaveSolidTopSurface((IBlockAccess)p_149734_1_, (int)p_149734_2_, (int)(p_149734_3_ - 1), (int)p_149734_4_) || Blocks.fire.canCatchFire((IBlockAccess)p_149734_1_, p_149734_2_, p_149734_3_ - 1, p_149734_4_, ForgeDirection.UP)) break block11;
                if (Blocks.fire.canCatchFire((IBlockAccess)p_149734_1_, p_149734_2_ - 1, p_149734_3_, p_149734_4_, ForgeDirection.EAST)) {
                    for (l = 0; l < 2; ++l) {
                        f = (float)p_149734_2_ + p_149734_5_.nextFloat() * 0.1f;
                        f1 = (float)p_149734_3_ + p_149734_5_.nextFloat();
                        f2 = (float)p_149734_4_ + p_149734_5_.nextFloat();
                        p_149734_1_.spawnParticle("largesmoke", (double)f, (double)f1, (double)f2, 0.0, 0.0, 0.0);
                    }
                }
                if (Blocks.fire.canCatchFire((IBlockAccess)p_149734_1_, p_149734_2_ + 1, p_149734_3_, p_149734_4_, ForgeDirection.WEST)) {
                    for (l = 0; l < 2; ++l) {
                        f = (float)(p_149734_2_ + 1) - p_149734_5_.nextFloat() * 0.1f;
                        f1 = (float)p_149734_3_ + p_149734_5_.nextFloat();
                        f2 = (float)p_149734_4_ + p_149734_5_.nextFloat();
                        p_149734_1_.spawnParticle("largesmoke", (double)f, (double)f1, (double)f2, 0.0, 0.0, 0.0);
                    }
                }
                if (Blocks.fire.canCatchFire((IBlockAccess)p_149734_1_, p_149734_2_, p_149734_3_, p_149734_4_ - 1, ForgeDirection.SOUTH)) {
                    for (l = 0; l < 2; ++l) {
                        f = (float)p_149734_2_ + p_149734_5_.nextFloat();
                        f1 = (float)p_149734_3_ + p_149734_5_.nextFloat();
                        f2 = (float)p_149734_4_ + p_149734_5_.nextFloat() * 0.1f;
                        p_149734_1_.spawnParticle("largesmoke", (double)f, (double)f1, (double)f2, 0.0, 0.0, 0.0);
                    }
                }
                if (Blocks.fire.canCatchFire((IBlockAccess)p_149734_1_, p_149734_2_, p_149734_3_, p_149734_4_ + 1, ForgeDirection.NORTH)) {
                    for (l = 0; l < 2; ++l) {
                        f = (float)p_149734_2_ + p_149734_5_.nextFloat();
                        f1 = (float)p_149734_3_ + p_149734_5_.nextFloat();
                        f2 = (float)(p_149734_4_ + 1) - p_149734_5_.nextFloat() * 0.1f;
                        p_149734_1_.spawnParticle("largesmoke", (double)f, (double)f1, (double)f2, 0.0, 0.0, 0.0);
                    }
                }
                if (!Blocks.fire.canCatchFire((IBlockAccess)p_149734_1_, p_149734_2_, p_149734_3_ + 1, p_149734_4_, ForgeDirection.DOWN)) break block12;
                for (l = 0; l < 2; ++l) {
                    f = (float)p_149734_2_ + p_149734_5_.nextFloat();
                    f1 = (float)(p_149734_3_ + 1) - p_149734_5_.nextFloat() * 0.1f;
                    f2 = (float)p_149734_4_ + p_149734_5_.nextFloat();
                    p_149734_1_.spawnParticle("largesmoke", (double)f, (double)f1, (double)f2, 0.0, 0.0, 0.0);
                }
                break block12;
            }
            for (int l = 0; l < 3; ++l) {
                float f = (float)p_149734_2_ + p_149734_5_.nextFloat();
                float f1 = (float)p_149734_3_ + p_149734_5_.nextFloat() * 0.5f + 0.5f;
                float f2 = (float)p_149734_4_ + p_149734_5_.nextFloat();
                p_149734_1_.spawnParticle("largesmoke", (double)f, (double)f1, (double)f2, 0.0, 0.0, 0.0);
            }
        }
    }
}

