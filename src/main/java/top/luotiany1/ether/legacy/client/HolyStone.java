package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import top.luotiany1.ether.legacy.entity.EntityAtlas;
import top.luotiany1.ether.legacy.entity.EntityGuardianAngel;
import top.luotiany1.ether.legacy.entity.EntityGuardianGirl;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.util.IIcon;
import net.minecraft.world.World;

public class HolyStone
extends Block {
    public static final String[] field_94470_a = new String[]{"stone", "cocoa_1", "cocoa_2"};
    @SideOnly(value=Side.CLIENT)
    private IIcon[] field_94469_b;

    public HolyStone(int par1, int par2) {
        super(Material.rock);
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    public void onBlockAdded(World par1World, int par2, int par3, int par4) {
        boolean var6;
        boolean var5;
        int var10;
        super.onBlockAdded(par1World, par2, par3, par4);
        if (Legacy.getBlockId(par1World, par2, par3 - 1, par4) == Legacy.id(Blocks.obsidian) && Legacy.getBlockId(par1World, par2, par3 - 2, par4) == Legacy.id(Blocks.obsidian)) {
            if (!par1World.isRemote) {
                Legacy.setBlock(par1World, par2, par3, par4, 0);
                Legacy.setBlock(par1World, par2, par3 - 1, par4, 0);
                Legacy.setBlock(par1World, par2, par3 - 2, par4, 0);
                EntityGuardianAngel var9 = new EntityGuardianAngel(par1World);
                var9.setLocationAndAngles((double)par2 + 0.5, (double)par3 - 1.95, (double)par4 + 0.5, 0.0f, 0.0f);
                par1World.spawnEntityInWorld((Entity)var9);
                par1World.notifyBlockChange(par2, par3, par4, Blocks.air);
                par1World.notifyBlockChange(par2, par3 - 1, par4, Blocks.air);
                par1World.notifyBlockChange(par2, par3 - 2, par4, Blocks.air);
            }
            for (var10 = 0; var10 < 120; ++var10) {
                par1World.spawnParticle("snowshovel", (double)par2 + par1World.rand.nextDouble(), (double)(par3 - 2) + par1World.rand.nextDouble() * 2.5, (double)par4 + par1World.rand.nextDouble(), 0.0, 0.0, 0.0);
            }
        } else if (Legacy.getBlockId(par1World, par2, par3 - 1, par4) == Legacy.id(Blocks.obsidian) && Legacy.getBlockId(par1World, par2, par3 - 2, par4) == Legacy.id(Blocks.obsidian)) {
            var5 = Legacy.getBlockId(par1World, par2 - 1, par3 - 1, par4) == Legacy.id(Blocks.obsidian) && Legacy.getBlockId(par1World, par2 + 1, par3 - 1, par4) == Legacy.id(Blocks.obsidian);
            boolean bl = var6 = Legacy.getBlockId(par1World, par2, par3 - 1, par4 - 1) == Legacy.id(Blocks.obsidian) && Legacy.getBlockId(par1World, par2, par3 - 1, par4 + 1) == Legacy.id(Blocks.obsidian);
            if (var5 || var6) {
                Legacy.setBlock(par1World, par2, par3, par4, 0);
                Legacy.setBlock(par1World, par2, par3 - 1, par4, 0);
                Legacy.setBlock(par1World, par2, par3 - 2, par4, 0);
                if (var5) {
                    Legacy.setBlock(par1World, par2 - 1, par3 - 1, par4, 0);
                    Legacy.setBlock(par1World, par2 + 1, par3 - 1, par4, 0);
                } else {
                    Legacy.setBlock(par1World, par2, par3 - 1, par4 - 1, 0);
                    Legacy.setBlock(par1World, par2, par3 - 1, par4 + 1, 0);
                }
            }
        }
        if (Legacy.getBlockId(par1World, par2, par3 - 1, par4) == Legacy.id(Blocks.glowstone) && Legacy.getBlockId(par1World, par2, par3 - 2, par4) == Legacy.id(Blocks.glowstone)) {
            if (!par1World.isRemote) {
                Legacy.setBlock(par1World, par2, par3, par4, 0);
                Legacy.setBlock(par1World, par2, par3 - 1, par4, 0);
                Legacy.setBlock(par1World, par2, par3 - 2, par4, 0);
                EntityGuardianGirl var9 = new EntityGuardianGirl(par1World);
                var9.setLocationAndAngles((double)par2 + 0.5, (double)par3 - 1.95, (double)par4 + 0.5, 0.0f, 0.0f);
                par1World.spawnEntityInWorld((Entity)var9);
                par1World.notifyBlockChange(par2, par3, par4, Blocks.air);
                par1World.notifyBlockChange(par2, par3 - 1, par4, Blocks.air);
                par1World.notifyBlockChange(par2, par3 - 2, par4, Blocks.air);
            }
            for (var10 = 0; var10 < 120; ++var10) {
                par1World.spawnParticle("snowshovel", (double)par2 + par1World.rand.nextDouble(), (double)(par3 - 2) + par1World.rand.nextDouble() * 2.5, (double)par4 + par1World.rand.nextDouble(), 0.0, 0.0, 0.0);
            }
        } else if (Legacy.getBlockId(par1World, par2, par3 - 1, par4) == Legacy.id(Blocks.glowstone) && Legacy.getBlockId(par1World, par2, par3 - 2, par4) == Legacy.id(Blocks.glowstone)) {
            var5 = Legacy.getBlockId(par1World, par2 - 1, par3 - 1, par4) == Legacy.id(Blocks.glowstone) && Legacy.getBlockId(par1World, par2 + 1, par3 - 1, par4) == Legacy.id(Blocks.glowstone);
            boolean bl = var6 = Legacy.getBlockId(par1World, par2, par3 - 1, par4 - 1) == Legacy.id(Blocks.glowstone) && Legacy.getBlockId(par1World, par2, par3 - 1, par4 + 1) == Legacy.id(Blocks.glowstone);
            if (var5 || var6) {
                Legacy.setBlock(par1World, par2, par3, par4, 0);
                Legacy.setBlock(par1World, par2, par3 - 1, par4, 0);
                Legacy.setBlock(par1World, par2, par3 - 2, par4, 0);
                if (var5) {
                    Legacy.setBlock(par1World, par2 - 1, par3 - 1, par4, 0);
                    Legacy.setBlock(par1World, par2 + 1, par3 - 1, par4, 0);
                } else {
                    Legacy.setBlock(par1World, par2, par3 - 1, par4 - 1, 0);
                    Legacy.setBlock(par1World, par2, par3 - 1, par4 + 1, 0);
                }
            }
        }
        if (Legacy.getBlockId(par1World, par2, par3 - 1, par4) == Legacy.id(Blocks.diamond_block) && Legacy.getBlockId(par1World, par2, par3 - 2, par4) == Legacy.id(Blocks.diamond_block)) {
            if (!par1World.isRemote) {
                Legacy.setBlock(par1World, par2, par3, par4, 0);
                Legacy.setBlock(par1World, par2, par3 - 1, par4, 0);
                Legacy.setBlock(par1World, par2, par3 - 2, par4, 0);
                EntityAtlas var9 = new EntityAtlas(par1World);
                var9.setLocationAndAngles((double)par2 + 0.5, (double)par3 - 1.95, (double)par4 + 0.5, 0.0f, 0.0f);
                par1World.spawnEntityInWorld((Entity)var9);
                par1World.notifyBlockChange(par2, par3, par4, Blocks.air);
                par1World.notifyBlockChange(par2, par3 - 1, par4, Blocks.air);
                par1World.notifyBlockChange(par2, par3 - 2, par4, Blocks.air);
            }
            for (int var102 = 0; var102 < 120; ++var102) {
                par1World.spawnParticle("snowshovel", (double)par2 + par1World.rand.nextDouble(), (double)(par3 - 2) + par1World.rand.nextDouble() * 2.5, (double)par4 + par1World.rand.nextDouble(), 0.0, 0.0, 0.0);
            }
        } else if (Legacy.getBlockId(par1World, par2, par3 - 1, par4) == Legacy.id(Blocks.diamond_block) && Legacy.getBlockId(par1World, par2, par3 - 2, par4) == Legacy.id(Blocks.diamond_block)) {
            var5 = Legacy.getBlockId(par1World, par2 - 1, par3 - 1, par4) == Legacy.id(Blocks.diamond_block) && Legacy.getBlockId(par1World, par2 + 1, par3 - 1, par4) == Legacy.id(Blocks.diamond_block);
            boolean bl = var6 = Legacy.getBlockId(par1World, par2, par3 - 1, par4 - 1) == Legacy.id(Blocks.diamond_block) && Legacy.getBlockId(par1World, par2, par3 - 1, par4 + 1) == Legacy.id(Blocks.diamond_block);
            if (var5 || var6) {
                Legacy.setBlock(par1World, par2, par3, par4, 0);
                Legacy.setBlock(par1World, par2, par3 - 1, par4, 0);
                Legacy.setBlock(par1World, par2, par3 - 2, par4, 0);
                if (var5) {
                    Legacy.setBlock(par1World, par2 - 1, par3 - 1, par4, 0);
                    Legacy.setBlock(par1World, par2 + 1, par3 - 1, par4, 0);
                } else {
                    Legacy.setBlock(par1World, par2, par3 - 1, par4 - 1, 0);
                    Legacy.setBlock(par1World, par2, par3 - 1, par4 + 1, 0);
                }
            }
        }
    }
}

