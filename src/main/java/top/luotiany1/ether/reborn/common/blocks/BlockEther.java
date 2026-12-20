package top.luotiany1.ether.reborn.common.blocks;

import top.luotiany1.ether.reborn.AOM;
import top.luotiany1.ether.reborn.common.blocks.BlockManager;
import top.luotiany1.ether.reborn.common.dimension.TeleporterEther;
import net.minecraft.block.Block;
import net.minecraft.block.BlockPortal;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.Teleporter;
import net.minecraft.world.World;

public class BlockEther
extends BlockPortal {
    public void onEntityCollidedWithBlock(World par1World, int par2, int par3, int par4, Entity par5Entity) {
        if (par5Entity.ridingEntity == null && par5Entity.riddenByEntity == null && par5Entity instanceof EntityPlayerMP) {
            EntityPlayerMP player = (EntityPlayerMP)par5Entity;
            MinecraftServer mServer = MinecraftServer.getServer();
            if (player.timeUntilPortal > 0) {
                player.timeUntilPortal = 10;
            } else if (player.dimension != AOM.etherID) {
                player.timeUntilPortal = 10;
                player.mcServer.getConfigurationManager().transferPlayerToDimension(player, AOM.etherID, (Teleporter)new TeleporterEther(mServer.worldServerForDimension(AOM.etherID)));
            } else {
                player.timeUntilPortal = 10;
                player.mcServer.getConfigurationManager().transferPlayerToDimension(player, 0, (Teleporter)new TeleporterEther(mServer.worldServerForDimension(0)));
            }
        }
    }

    public static boolean createRebornPortal(World par1World, int par2, int par3, int par4) {
        int i1;
        int l;
        int b0 = 0;
        int b1 = 0;
        if (par1World.getBlock(par2 - 1, par3, par4) == Blocks.glowstone || par1World.getBlock(par2 + 1, par3, par4) == Blocks.glowstone) {
            b0 = 1;
        }
        if (par1World.getBlock(par2, par3, par4 - 1) == Blocks.glowstone || par1World.getBlock(par2, par3, par4 + 1) == Blocks.glowstone) {
            b1 = 1;
        }
        if (b0 == b1) {
            return false;
        }
        if (par1World.isAirBlock(par2 - b0, par3, par4 - b1)) {
            par2 -= b0;
            par4 -= b1;
        }
        for (l = -1; l <= 2; ++l) {
            for (i1 = -1; i1 <= 3; ++i1) {
                boolean flag;
                boolean bl = flag = l == -1 || l == 2 || i1 == -1 || i1 == 3;
                if ((l == -1 || l == 2) && (i1 == -1 || i1 == 3)) continue;
                Block j1 = par1World.getBlock(par2 + b0 * l, par3 + i1, par4 + b1 * l);
                boolean isAirBlock = par1World.isAirBlock(par2 + b0 * l, par3 + i1, par4 + b1 * l);
                if (!(flag ? j1 != Blocks.glowstone : !isAirBlock && j1 != BlockManager.DimensionalFire)) continue;
                return false;
            }
        }
        for (l = 0; l < 2; ++l) {
            for (i1 = 0; i1 < 3; ++i1) {
                par1World.setBlock(par2 + b0 * l, par3 + i1, par4 + b1 * l, (Block)AOM.etherPortal, 0, 2);
            }
        }
        return true;
    }

    public boolean tryToCreatePortal(World par1World, int par2, int par3, int par4) {
        int i1;
        int l;
        int b0 = 0;
        int b1 = 0;
        if (par1World.getBlock(par2 - 1, par3, par4) == Blocks.glowstone || par1World.getBlock(par2 + 1, par3, par4) == Blocks.glowstone) {
            b0 = 1;
        }
        if (par1World.getBlock(par2, par3, par4 - 1) == Blocks.glowstone || par1World.getBlock(par2, par3, par4 + 1) == Blocks.glowstone) {
            b1 = 1;
        }
        if (b0 == b1) {
            return false;
        }
        if (par1World.isAirBlock(par2 - b0, par3, par4 - b1)) {
            par2 -= b0;
            par4 -= b1;
        }
        for (l = -1; l <= 2; ++l) {
            for (i1 = -1; i1 <= 3; ++i1) {
                boolean flag;
                boolean bl = flag = l == -1 || l == 2 || i1 == -1 || i1 == 3;
                if ((l == -1 || l == 2) && (i1 == -1 || i1 == 3)) continue;
                Block j1 = par1World.getBlock(par2 + b0 * l, par3 + i1, par4 + b1 * l);
                boolean isAirBlock = par1World.isAirBlock(par2 + b0 * l, par3 + i1, par4 + b1 * l);
                if (!(flag ? j1 != Blocks.glowstone : !isAirBlock && j1 != Blocks.fire)) continue;
                return false;
            }
        }
        for (l = 0; l < 2; ++l) {
            for (i1 = 0; i1 < 3; ++i1) {
                par1World.setBlock(par2 + b0 * l, par3 + i1, par4 + b1 * l, (Block)AOM.etherPortal, 0, 2);
            }
        }
        return true;
    }

    public void onNeighborBlockChange(World par1World, int par2, int par3, int par4, Block par5) {
        int b0 = 0;
        int b1 = 1;
        if (par1World.getBlock(par2 - 1, par3, par4) == this || par1World.getBlock(par2 + 1, par3, par4) == this) {
            b0 = 1;
            b1 = 0;
        }
        int i1 = par3;
        while (par1World.getBlock(par2, i1 - 1, par4) == this) {
            --i1;
        }
        if (par1World.getBlock(par2, i1 - 1, par4) != Blocks.glowstone) {
            par1World.setBlockToAir(par2, par3, par4);
        } else {
            int j1;
            for (j1 = 1; j1 < 4 && par1World.getBlock(par2, i1 + j1, par4) == this; ++j1) {
            }
            if (j1 == 3 && par1World.getBlock(par2, i1 + j1, par4) == Blocks.glowstone) {
                boolean flag1;
                boolean flag = par1World.getBlock(par2 - 1, par3, par4) == this || par1World.getBlock(par2 + 1, par3, par4) == this;
                boolean bl = flag1 = par1World.getBlock(par2, par3, par4 - 1) == this || par1World.getBlock(par2, par3, par4 + 1) == this;
                if (flag && flag1) {
                    par1World.setBlockToAir(par2, par3, par4);
                } else if (!(par1World.getBlock(par2 + b0, par3, par4 + b1) == Blocks.glowstone && par1World.getBlock(par2 - b0, par3, par4 - b1) == this || par1World.getBlock(par2 - b0, par3, par4 - b1) == Blocks.glowstone && par1World.getBlock(par2 + b0, par3, par4 + b1) == this)) {
                    par1World.setBlockToAir(par2, par3, par4);
                }
            } else {
                par1World.setBlockToAir(par2, par3, par4);
            }
        }
    }
}

