package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import top.luotiany1.ether.legacy.client.mod_olympian;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFire;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class CustomBlockFire
extends BlockFire {
    private int[] chanceToEncourageFire = new int[4096];
    private int[] abilityToCatchFire = new int[4096];
    @SideOnly(value=Side.CLIENT)
    private IIcon[] field_94439_c;

    protected CustomBlockFire(int par1) {
        super();
        this.setTickRandomly(true);
    }

    public void onEntityCollidedWithBlock(World world, int i, int j, int k, Entity entity) {
        entity.setFire(5);
    }

    public void initializeBlock() {
        
        
        this.setBurnRate(Legacy.id(Blocks.planks), 5, 20);
        this.setBurnRate(Legacy.id(Blocks.double_wooden_slab), 5, 20);
        this.setBurnRate(Legacy.id(Blocks.wooden_slab), 5, 20);
        this.setBurnRate(Legacy.id(Blocks.fence), 5, 20);
        this.setBurnRate(Legacy.id(Blocks.birch_stairs), 5, 20);
        this.setBurnRate(Legacy.id(Blocks.spruce_stairs), 5, 20);
        this.setBurnRate(Legacy.id(Blocks.jungle_stairs), 5, 20);
        this.setBurnRate(Legacy.id(Blocks.log), 5, 5);
        this.setBurnRate(Legacy.id(Blocks.leaves), 30, 60);
        this.setBurnRate(Legacy.id(Blocks.bookshelf), 30, 20);
        this.setBurnRate(Legacy.id(Blocks.tnt), 15, 100);
        this.setBurnRate(Legacy.id(Blocks.tallgrass), 60, 100);
        this.setBurnRate(Legacy.id(Blocks.wool), 30, 60);
        this.setBurnRate(Legacy.id(Blocks.vine), 15, 100);
    }

    private void setBurnRate(int par1, int par2, int par3) {
        this.chanceToEncourageFire[par1] = par2;
        this.abilityToCatchFire[par1] = par3;
        Blocks.fire.setFireInfo(Legacy.block(par1), par2, par3);
    }

    public AxisAlignedBB getCollisionBoundingBoxFromPool(World par1World, int par2, int par3, int par4) {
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

    public int quantityDropped(Random par1Random) {
        return 0;
    }

    public int tickRate(World par1World) {
        return 30;
    }

    public void updateTick(World par1World, int par2, int par3, int par4, Random par5Random) {
        if (par1World.getGameRules().getGameRuleBooleanValue("doFireTick")) {
            boolean flag;
            Block base = Legacy.block(Legacy.getBlockId(par1World, par2, par3 - 1, par4));
            boolean bl = flag = base != null && base.isFireSource(par1World, par2, par3 - 1, par4, ForgeDirection.UP);
            if (!this.canPlaceBlockAt(par1World, par2, par3, par4)) {
                par1World.setBlockToAir(par2, par3, par4);
            }
            if (!flag && par1World.isRaining() && (par1World.isRainingAt(par2, par3, par4) || par1World.isRainingAt(par2 - 1, par3, par4) || par1World.isRainingAt(par2 + 1, par3, par4) || par1World.isRainingAt(par2, par3, par4 - 1) || par1World.isRainingAt(par2, par3, par4 + 1))) {
                par1World.setBlockToAir(par2, par3, par4);
            } else {
                int l = par1World.getBlockMetadata(par2, par3, par4);
                if (l < 15) {
                    par1World.setBlockMetadataWithNotify(par2, par3, par4, l + par5Random.nextInt(3) / 2, 4);
                }
                par1World.scheduleBlockUpdate(par2, par3, par4, this, this.tickRate(par1World) + par5Random.nextInt(10));
                if (!flag && !this.canNeighborBurn(par1World, par2, par3, par4)) {
                    if (!net.minecraft.world.World.doesBlockHaveSolidTopSurface(par1World, par2, par3 - 1, par4) || l > 3) {
                        par1World.setBlockToAir(par2, par3, par4);
                    }
                } else if (!flag && !this.canBlockCatchFire((IBlockAccess)par1World, par2, par3 - 1, par4, ForgeDirection.UP) && l == 15 && par5Random.nextInt(4) == 0) {
                    par1World.setBlockToAir(par2, par3, par4);
                } else {
                    boolean flag1 = par1World.isBlockHighHumidity(par2, par3, par4);
                    int b0 = 0;
                    if (flag1) {
                        b0 = -50;
                    }
                    this.tryToCatchBlockOnFire(par1World, par2 + 1, par3, par4, 300 + b0, par5Random, l, ForgeDirection.WEST);
                    this.tryToCatchBlockOnFire(par1World, par2 - 1, par3, par4, 300 + b0, par5Random, l, ForgeDirection.EAST);
                    this.tryToCatchBlockOnFire(par1World, par2, par3 - 1, par4, 250 + b0, par5Random, l, ForgeDirection.UP);
                    this.tryToCatchBlockOnFire(par1World, par2, par3 + 1, par4, 250 + b0, par5Random, l, ForgeDirection.DOWN);
                    this.tryToCatchBlockOnFire(par1World, par2, par3, par4 - 1, 300 + b0, par5Random, l, ForgeDirection.SOUTH);
                    this.tryToCatchBlockOnFire(par1World, par2, par3, par4 + 1, 300 + b0, par5Random, l, ForgeDirection.NORTH);
                    for (int i1 = par2 - 1; i1 <= par2 + 1; ++i1) {
                        for (int j1 = par4 - 1; j1 <= par4 + 1; ++j1) {
                            for (int k1 = par3 - 1; k1 <= par3 + 4; ++k1) {
                                int i2;
                                if (i1 == par2 && k1 == par3 && j1 == par4) continue;
                                int l1 = 100;
                                if (k1 > par3 + 1) {
                                    l1 += (k1 - (par3 + 1)) * 100;
                                }
                                if ((i2 = this.getChanceOfNeighborsEncouragingFire(par1World, i1, k1, j1)) <= 0) continue;
                                int j2 = (i2 + 40 + par1World.difficultySetting.getDifficultyId() * 7) / (l + 30);
                                if (flag1) {
                                    j2 /= 2;
                                }
                                if (j2 <= 0 || par5Random.nextInt(l1) > j2 || par1World.isRaining() && par1World.isRainingAt(i1, k1, j1) || par1World.isRainingAt(i1 - 1, k1, par4) || par1World.isRainingAt(i1 + 1, k1, j1) || par1World.isRainingAt(i1, k1, j1 - 1) || par1World.isRainingAt(i1, k1, j1 + 1)) continue;
                                int k2 = l + par5Random.nextInt(5) / 4;
                                if (k2 > 15) {
                                    k2 = 15;
                                }
                                Legacy.setBlock(par1World, i1, k1, j1, Legacy.id(this), k2, 3);
                            }
                        }
                    }
                }
            }
        }
    }

    public boolean func_82506_l() {
        return false;
    }

    @Deprecated
    private void tryToCatchBlockOnFire(World par1World, int par2, int par3, int par4, int par5, Random par6Random, int par7) {
        this.tryToCatchBlockOnFire(par1World, par2, par3, par4, par5, par6Random, par7, ForgeDirection.UP);
    }

    private void tryToCatchBlockOnFire(World par1World, int par2, int par3, int par4, int par5, Random par6Random, int par7, ForgeDirection face) {
        int j1 = 0;
        Block block = Legacy.block(Legacy.getBlockId(par1World, par2, par3, par4));
        if (block != null) {
            j1 = block.getFlammability((IBlockAccess)par1World, par2, par3, par4, face);
        }
        if (par6Random.nextInt(par5) < j1) {
            boolean flag;
            boolean bl = flag = Legacy.getBlockId(par1World, par2, par3, par4) == Legacy.id(Blocks.tnt);
            if (par6Random.nextInt(par7 + 10) < 5 && !par1World.isRainingAt(par2, par3, par4)) {
                int k1 = par7 + par6Random.nextInt(5) / 4;
                if (k1 > 15) {
                    k1 = 15;
                }
                Legacy.setBlock(par1World, par2, par3, par4, Legacy.id(this), k1, 3);
            } else {
                par1World.setBlockToAir(par2, par3, par4);
            }
            if (flag) {
                Blocks.tnt.onBlockDestroyedByPlayer(par1World, par2, par3, par4, 1);
            }
        }
    }

    private boolean canNeighborBurn(World par1World, int par2, int par3, int par4) {
        return this.canBlockCatchFire((IBlockAccess)par1World, par2 + 1, par3, par4, ForgeDirection.WEST) || this.canBlockCatchFire((IBlockAccess)par1World, par2 - 1, par3, par4, ForgeDirection.EAST) || this.canBlockCatchFire((IBlockAccess)par1World, par2, par3 - 1, par4, ForgeDirection.UP) || this.canBlockCatchFire((IBlockAccess)par1World, par2, par3 + 1, par4, ForgeDirection.DOWN) || this.canBlockCatchFire((IBlockAccess)par1World, par2, par3, par4 - 1, ForgeDirection.SOUTH) || this.canBlockCatchFire((IBlockAccess)par1World, par2, par3, par4 + 1, ForgeDirection.NORTH);
    }

    private int getChanceOfNeighborsEncouragingFire(World par1World, int par2, int par3, int par4) {
        int b0 = 0;
        if (!par1World.isAirBlock(par2, par3, par4)) {
            return 0;
        }
        int l = this.getChanceToEncourageFire(par1World, par2 + 1, par3, par4, b0, ForgeDirection.WEST);
        l = this.getChanceToEncourageFire(par1World, par2 - 1, par3, par4, l, ForgeDirection.EAST);
        l = this.getChanceToEncourageFire(par1World, par2, par3 - 1, par4, l, ForgeDirection.UP);
        l = this.getChanceToEncourageFire(par1World, par2, par3 + 1, par4, l, ForgeDirection.DOWN);
        l = this.getChanceToEncourageFire(par1World, par2, par3, par4 - 1, l, ForgeDirection.SOUTH);
        l = this.getChanceToEncourageFire(par1World, par2, par3, par4 + 1, l, ForgeDirection.NORTH);
        return l;
    }

    public boolean isCollidable() {
        return false;
    }

    @Deprecated
    public boolean canBlockCatchFire(IBlockAccess par1IBlockAccess, int par2, int par3, int par4) {
        return this.canBlockCatchFire(par1IBlockAccess, par2, par3, par4, ForgeDirection.UP);
    }

    @Deprecated
    public int getChanceToEncourageFire(World par1World, int par2, int par3, int par4, int par5) {
        return this.getChanceToEncourageFire(par1World, par2, par3, par4, par5, ForgeDirection.UP);
    }

    public boolean canPlaceBlockAt(World par1World, int par2, int par3, int par4) {
        return net.minecraft.world.World.doesBlockHaveSolidTopSurface(par1World, par2, par3 - 1, par4) || this.canNeighborBurn(par1World, par2, par3, par4);
    }

    public void onNeighborBlockChange(World par1World, int par2, int par3, int par4, Block changedBlock) {
        int par5 = Legacy.id(changedBlock);
        if (!net.minecraft.world.World.doesBlockHaveSolidTopSurface(par1World, par2, par3 - 1, par4) && !this.canNeighborBurn(par1World, par2, par3, par4)) {
            par1World.setBlockToAir(par2, par3, par4);
        }
    }

    public void onBlockAdded(World par1World, int par2, int par3, int par4) {
        if (Legacy.getBlockId(par1World, par2, par3 - 1, par4) != Legacy.id(Blocks.glowstone) || !mod_olympian.OlympianPortal.tryToCreatePortal(par1World, par2, par3, par4)) {
            if (!net.minecraft.world.World.doesBlockHaveSolidTopSurface(par1World, par2, par3 - 1, par4) && !this.canNeighborBurn(par1World, par2, par3, par4)) {
                par1World.setBlockToAir(par2, par3, par4);
            } else {
                par1World.scheduleBlockUpdate(par2, par3, par4, this, this.tickRate(par1World) + par1World.rand.nextInt(10));
            }
        }
    }

    @SideOnly(value=Side.CLIENT)
    public int tickRate() {
        return 10;
    }

    public void randomDisplayTick(World par1World, int par2, int par3, int par4, Random par5Random) {
        block12: {
            block11: {
                float f2;
                float f1;
                float f;
                int l;
                if (par5Random.nextInt(24) == 0) {
                    par1World.playSound((double)((float)par2 + 0.5f), (double)((float)par3 + 0.5f), (double)((float)par4 + 0.5f), "fire.fire", 1.0f + par5Random.nextFloat(), par5Random.nextFloat() * 0.7f + 0.3f, false);
                }
                if (net.minecraft.world.World.doesBlockHaveSolidTopSurface(par1World, par2, par3 - 1, par4) || Blocks.fire.canBlockCatchFire((IBlockAccess)par1World, par2, par3 - 1, par4)) break block11;
                if (Blocks.fire.canBlockCatchFire((IBlockAccess)par1World, par2 - 1, par3, par4)) {
                    for (l = 0; l < 2; ++l) {
                        f = (float)par2 + par5Random.nextFloat() * 0.1f;
                        f1 = (float)par3 + par5Random.nextFloat();
                        f2 = (float)par4 + par5Random.nextFloat();
                        par1World.spawnParticle("largesmoke", (double)f, (double)f1, (double)f2, 0.0, 0.0, 0.0);
                    }
                }
                if (Blocks.fire.canBlockCatchFire((IBlockAccess)par1World, par2 + 1, par3, par4)) {
                    for (l = 0; l < 2; ++l) {
                        f = (float)(par2 + 1) - par5Random.nextFloat() * 0.1f;
                        f1 = (float)par3 + par5Random.nextFloat();
                        f2 = (float)par4 + par5Random.nextFloat();
                        par1World.spawnParticle("largesmoke", (double)f, (double)f1, (double)f2, 0.0, 0.0, 0.0);
                    }
                }
                if (Blocks.fire.canBlockCatchFire((IBlockAccess)par1World, par2, par3, par4 - 1)) {
                    for (l = 0; l < 2; ++l) {
                        f = (float)par2 + par5Random.nextFloat();
                        f1 = (float)par3 + par5Random.nextFloat();
                        f2 = (float)par4 + par5Random.nextFloat() * 0.1f;
                        par1World.spawnParticle("largesmoke", (double)f, (double)f1, (double)f2, 0.0, 0.0, 0.0);
                    }
                }
                if (Blocks.fire.canBlockCatchFire((IBlockAccess)par1World, par2, par3, par4 + 1)) {
                    for (l = 0; l < 2; ++l) {
                        f = (float)par2 + par5Random.nextFloat();
                        f1 = (float)par3 + par5Random.nextFloat();
                        f2 = (float)(par4 + 1) - par5Random.nextFloat() * 0.1f;
                        par1World.spawnParticle("largesmoke", (double)f, (double)f1, (double)f2, 0.0, 0.0, 0.0);
                    }
                }
                if (!Blocks.fire.canBlockCatchFire((IBlockAccess)par1World, par2, par3 + 1, par4)) break block12;
                for (l = 0; l < 2; ++l) {
                    f = (float)par2 + par5Random.nextFloat();
                    f1 = (float)(par3 + 1) - par5Random.nextFloat() * 0.1f;
                    f2 = (float)par4 + par5Random.nextFloat();
                    par1World.spawnParticle("largesmoke", (double)f, (double)f1, (double)f2, 0.0, 0.0, 0.0);
                }
                break block12;
            }
            for (int l = 0; l < 3; ++l) {
                float f = (float)par2 + par5Random.nextFloat();
                float f1 = (float)par3 + par5Random.nextFloat() * 0.5f + 0.5f;
                float f2 = (float)par4 + par5Random.nextFloat();
                par1World.spawnParticle("largesmoke", (double)f, (double)f1, (double)f2, 0.0, 0.0, 0.0);
            }
        }
    }

    public boolean canBlockCatchFire(IBlockAccess world, int x, int y, int z, ForgeDirection face) {
        Block block = Legacy.block(Legacy.getBlockId(world, x, y, z));
        if (block != null) {
            return block.isFlammable(world, x, y, z, face);
        }
        return false;
    }

    public int getChanceToEncourageFire(World world, int x, int y, int z, int oldChance, ForgeDirection face) {
        int newChance = 0;
        Block block = Legacy.block(Legacy.getBlockId(world, x, y, z));
        if (block != null) {
            newChance = block.getFireSpreadSpeed(world, x, y, z, face);
        }
        return newChance > oldChance ? newChance : oldChance;
    }
}

