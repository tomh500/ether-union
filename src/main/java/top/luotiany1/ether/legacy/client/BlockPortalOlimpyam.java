package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.client.mod_olympian;
import top.luotiany1.ether.legacy.dimension.OlimpyamTeleporter;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBreakable;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemMonsterPlacer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.Teleporter;
import net.minecraft.world.World;

public class BlockPortalOlimpyam
extends BlockBreakable {
    public BlockPortalOlimpyam(int id, int texture) {
        super("etherlegacy:portals", Material.portal, false);
        this.setTickRandomly(true);
    }

    public AxisAlignedBB getCollisionBoundingBoxFromPool(World par1World, int par2, int par3, int par4) {
        return null;
    }

    public void updateTick(World par1World, int par2, int par3, int par4, Random par5Random) {
        super.updateTick(par1World, par2, par3, par4, par5Random);
        if (par1World.provider.isSurfaceWorld() && par5Random.nextInt(2000) < par1World.difficultySetting.getDifficultyId()) {
            Entity entity;
            int l;
            for (l = par3; !net.minecraft.world.World.doesBlockHaveSolidTopSurface(par1World, par2, l, par4) && l > 0; --l) {
            }
            if (l > 0 && !par1World.getBlock(par2, l + 1, par4).isNormalCube() && (entity = ItemMonsterPlacer.spawnCreature((World)par1World, (int)57, (double)((double)par2 + 0.5), (double)((double)l + 1.1), (double)((double)par4 + 0.5))) != null) {
                entity.timeUntilPortal = entity.getPortalCooldown();
            }
        }
    }

    public void setBlockBoundsBasedOnState(IBlockAccess par1IBlockAccess, int par2, int par3, int par4) {
        if (Legacy.getBlockId(par1IBlockAccess, par2 - 1, par3, par4) != Legacy.id(this) && Legacy.getBlockId(par1IBlockAccess, par2 + 1, par3, par4) != Legacy.id(this)) {
            float f = 0.125f;
            float f1 = 0.5f;
            this.setBlockBounds(0.5f - f, 0.0f, 0.5f - f1, 0.5f + f, 1.0f, 0.5f + f1);
        } else {
            float f = 0.5f;
            float f1 = 0.125f;
            this.setBlockBounds(0.5f - f, 0.0f, 0.5f - f1, 0.5f + f, 1.0f, 0.5f + f1);
        }
    }

    public void onEntityCollidedWithBlock(World par1World, int par2, int par3, int par4, Entity par5Entity) {
        if (par5Entity.ridingEntity == null && par5Entity.riddenByEntity == null && par5Entity instanceof EntityPlayerMP) {
            EntityPlayerMP player = (EntityPlayerMP)par5Entity;
            
            MinecraftServer mServer = MinecraftServer.getServer();
            if (player.timeUntilPortal > 0) {
                player.timeUntilPortal = 10;
            } else if (player.dimension != mod_olympian.dimension) {
                player.timeUntilPortal = 10;
                player.mcServer.getConfigurationManager().transferPlayerToDimension(player, mod_olympian.dimension, (Teleporter)new OlimpyamTeleporter(mServer.worldServerForDimension(mod_olympian.dimension)));
            } else {
                player.timeUntilPortal = 10;
                player.mcServer.getConfigurationManager().transferPlayerToDimension(player, 0, (Teleporter)new OlimpyamTeleporter(mServer.worldServerForDimension(1)));
            }
        }
    }

    public boolean tryToCreatePortal(World par1World, int par2, int par3, int par4) {
        int i1;
        int l;
        int b0 = 0;
        int b1 = 0;
        if (Legacy.getBlockId(par1World, par2 - 1, par3, par4) == Legacy.id(Blocks.glowstone) || Legacy.getBlockId(par1World, par2 + 1, par3, par4) == Legacy.id(Blocks.glowstone)) {
            b0 = 1;
        }
        if (Legacy.getBlockId(par1World, par2, par3, par4 - 1) == Legacy.id(Blocks.glowstone) || Legacy.getBlockId(par1World, par2, par3, par4 + 1) == Legacy.id(Blocks.glowstone)) {
            b1 = 1;
        }
        if (b0 == b1) {
            return false;
        }
        if (Legacy.getBlockId(par1World, par2 - b0, par3, par4 - b1) == 0) {
            par2 -= b0;
            par4 -= b1;
        }
        for (l = -1; l <= 2; ++l) {
            for (i1 = -1; i1 <= 3; ++i1) {
                boolean flag;
                boolean bl = flag = l == -1 || l == 2 || i1 == -1 || i1 == 3;
                if ((l == -1 || l == 2) && (i1 == -1 || i1 == 3)) continue;
                int j1 = Legacy.getBlockId(par1World, par2 + b0 * l, par3 + i1, par4 + b1 * l);
                if (!(flag ? j1 != Legacy.id(Blocks.glowstone) : j1 != 0 && j1 != Legacy.id(mod_olympian.CustomFire))) continue;
                return false;
            }
        }
        for (l = 0; l < 2; ++l) {
            for (i1 = 0; i1 < 3; ++i1) {
                Legacy.setBlock(par1World, par2 + b0 * l, par3 + i1, par4 + b1 * l, Legacy.id(mod_olympian.OlympianPortal), 0, 2);
            }
        }
        return true;
    }

    public void randomDisplayTick(World par1World, int par2, int par3, int par4, Random par5Random) {
        if (par5Random.nextInt(100) == 0) {
            par1World.playSound((double)par2 + 0.5, (double)par3 + 0.5, (double)par4 + 0.5, "", 0.5f, par5Random.nextFloat() * 0.4f + 0.8f, false);
        }
        for (int var6 = 0; var6 < 4; ++var6) {
            double var7 = (float)par2 + par5Random.nextFloat();
            double var9 = (float)par3 + par5Random.nextFloat();
            double var11 = (float)par4 + par5Random.nextFloat();
            double var13 = 0.0;
            double var15 = 0.0;
            double var17 = 0.0;
            int var19 = par5Random.nextInt(2) * 2 - 1;
            var13 = ((double)par5Random.nextFloat() - 0.5) * 0.5;
            var15 = ((double)par5Random.nextFloat() - 0.5) * 0.5;
            var17 = ((double)par5Random.nextFloat() - 0.5) * 0.5;
            if (Legacy.getBlockId(par1World, par2 - 1, par3, par4) != Legacy.id(this) && Legacy.getBlockId(par1World, par2 + 1, par3, par4) != Legacy.id(this)) {
                var7 = (double)par2 + 0.5 + 0.25 * (double)var19;
                var13 = par5Random.nextFloat() * 2.0f * (float)var19;
            } else {
                var11 = (double)par4 + 0.5 + 0.25 * (double)var19;
                var17 = par5Random.nextFloat() * 2.0f * (float)var19;
            }
            par1World.spawnParticle("spell", var7, var9, var11, var13, var15, var17);
        }
    }

    public void onNeighborBlockChange(World par1World, int par2, int par3, int par4, Block changedBlock) {
        int par5 = Legacy.id(changedBlock);
        int b0 = 0;
        int b1 = 1;
        if (Legacy.getBlockId(par1World, par2 - 1, par3, par4) == Legacy.id(this) || Legacy.getBlockId(par1World, par2 + 1, par3, par4) == Legacy.id(this)) {
            b0 = 1;
            b1 = 0;
        }
        int i1 = par3;
        while (Legacy.getBlockId(par1World, par2, i1 - 1, par4) == Legacy.id(this)) {
            --i1;
        }
        if (Legacy.getBlockId(par1World, par2, i1 - 1, par4) != Legacy.id(Blocks.glowstone)) {
            par1World.setBlockToAir(par2, par3, par4);
        } else {
            int j1;
            for (j1 = 1; j1 < 4 && Legacy.getBlockId(par1World, par2, i1 + j1, par4) == Legacy.id(this); ++j1) {
            }
            if (j1 == 3 && Legacy.getBlockId(par1World, par2, i1 + j1, par4) == Legacy.id(Blocks.glowstone)) {
                boolean flag1;
                boolean flag = Legacy.getBlockId(par1World, par2 - 1, par3, par4) == Legacy.id(this) || Legacy.getBlockId(par1World, par2 + 1, par3, par4) == Legacy.id(this);
                boolean bl = flag1 = Legacy.getBlockId(par1World, par2, par3, par4 - 1) == Legacy.id(this) || Legacy.getBlockId(par1World, par2, par3, par4 + 1) == Legacy.id(this);
                if (flag && flag1) {
                    par1World.setBlockToAir(par2, par3, par4);
                } else if (!(Legacy.getBlockId(par1World, par2 + b0, par3, par4 + b1) == Legacy.id(Blocks.glowstone) && Legacy.getBlockId(par1World, par2 - b0, par3, par4 - b1) == Legacy.id(this) || Legacy.getBlockId(par1World, par2 - b0, par3, par4 - b1) == Legacy.id(Blocks.glowstone) && Legacy.getBlockId(par1World, par2 + b0, par3, par4 + b1) == Legacy.id(this))) {
                    par1World.setBlockToAir(par2, par3, par4);
                }
            } else {
                par1World.setBlockToAir(par2, par3, par4);
            }
        }
    }
}

