package top.luotiany1.ether.legacy.dimension;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.util.IIcon;

public class OlympianWood
extends Block {
    @SideOnly(value=Side.CLIENT)
    private IIcon field_94437_a;
    @SideOnly(value=Side.CLIENT)
    private IIcon field_94435_b;
    @SideOnly(value=Side.CLIENT)
    private IIcon field_94436_c;
    @SideOnly(value=Side.CLIENT)
    private IIcon iconGrassTop;

    OlympianWood(int par1, int par2) {
        super(Material.wood);
    }

    public void registerIcons(IIconRegister par1IconRegister) {
        this.blockIcon = par1IconRegister.registerIcon("etherlegacy:olympianlog_side");
        this.iconGrassTop = par1IconRegister.registerIcon("etherlegacy:olympianlog_top");
    }
}

