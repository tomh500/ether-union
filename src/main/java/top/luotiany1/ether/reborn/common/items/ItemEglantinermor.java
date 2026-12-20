package top.luotiany1.ether.reborn.common.items;

import top.luotiany1.ether.reborn.AOM;
import top.luotiany1.ether.reborn.common.items.ItemManager;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;

public class ItemEglantinermor
extends ItemArmor {
    public ItemEglantinermor(ItemArmor.ArmorMaterial par1Material, int par2, int par3) {
        super(par1Material, par2, par3);
        this.setCreativeTab(AOM.tabItems);
    }

    public String getArmorTexture(ItemStack stack, Entity entity, int slot, String type) {
        if (stack.getItem() == ItemManager.EglatineHelmet || stack.getItem() == ItemManager.EglatinePlate || stack.getItem() == ItemManager.EglatineBoots) {
            return "ether:textures/models/armor/eglatine_1.png";
        }
        if (stack.getItem() == ItemManager.EglatineLegs) {
            return "ether:textures/models/armor/eglatine_2.png";
        }
        return null;
    }
}

