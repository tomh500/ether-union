package top.luotiany1.ether.reborn.common.items;

import top.luotiany1.ether.reborn.AOM;
import top.luotiany1.ether.reborn.common.items.ItemManager;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;

public class ItemSapphireArmor
extends ItemArmor {
    public ItemSapphireArmor(ItemArmor.ArmorMaterial par1Material, int par2, int par3) {
        super(par1Material, par2, par3);
        this.setCreativeTab(AOM.tabItems);
    }

    public String getArmorTexture(ItemStack stack, Entity entity, int slot, String type) {
        if (stack.getItem() == ItemManager.SapphireHelmet || stack.getItem() == ItemManager.SapphirePlate || stack.getItem() == ItemManager.SapphireBoots) {
            return "ether:textures/models/armor/Sapphire_1.png";
        }
        if (stack.getItem() == ItemManager.SapphireLegs) {
            return "ether:textures/models/armor/Sapphire_2.png";
        }
        return null;
    }
}

