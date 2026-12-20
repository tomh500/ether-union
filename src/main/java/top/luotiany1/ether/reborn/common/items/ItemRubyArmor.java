package top.luotiany1.ether.reborn.common.items;

import top.luotiany1.ether.reborn.AOM;
import top.luotiany1.ether.reborn.common.items.ItemManager;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;

public class ItemRubyArmor
extends ItemArmor {
    public ItemRubyArmor(ItemArmor.ArmorMaterial armorMaterial, int par3, int par4) {
        super(armorMaterial, par3, par4);
        this.setCreativeTab(AOM.tabItems);
    }

    public String getArmorTexture(ItemStack stack, Entity entity, int slot, String type) {
        if (stack.getItem() == ItemManager.RubyHelmet || stack.getItem() == ItemManager.RubyPlate || stack.getItem() == ItemManager.RubyBoots) {
            return "ether:textures/models/armor/Ruby_1.png";
        }
        if (stack.getItem() == ItemManager.RubyLegs) {
            return "ether:textures/models/armor/Ruby_2.png";
        }
        return null;
    }
}

