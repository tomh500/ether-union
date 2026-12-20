package top.luotiany1.ether.reborn.common.items;

import top.luotiany1.ether.reborn.AOM;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.item.ItemFood;

public class ItemCottonCandy
extends ItemFood {
    public ItemCottonCandy(int p_i45339_1_, float p_i45339_2_, boolean p_i45339_3_) {
        super(p_i45339_1_, p_i45339_2_, p_i45339_3_);
        this.setCreativeTab(AOM.tabItems);
    }

    @SideOnly(value=Side.CLIENT)
    public boolean isFull3D() {
        return true;
    }
}

