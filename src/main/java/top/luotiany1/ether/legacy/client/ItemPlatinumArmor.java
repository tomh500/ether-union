package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.client.mod_olympian;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemArmor.ArmorMaterial;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;

public class ItemPlatinumArmor
extends ItemArmor {
    public ItemPlatinumArmor(int par1, ArmorMaterial par2EnumArmorMaterial, int par3, int par4) {
        super(par2EnumArmorMaterial, par3, par4);
    }

    public String getTextureFile() {
        return "/items.png";
    }

    public String getArmorTexture(ItemStack stack, Entity entity, int slot, int layer) {
        if (Legacy.itemId(this) == Legacy.itemId(mod_olympian.TopazHelmet) || Legacy.itemId(this) == Legacy.itemId(mod_olympian.TopazPlate) || Legacy.itemId(this) == Legacy.itemId(mod_olympian.TopazBoots)) {
            return "etherlegacy:textures/armor/Topaz_1.png";
        }
        if (Legacy.itemId(this) == Legacy.itemId(mod_olympian.TopazLegs)) {
            return "etherlegacy:textures/armor/Topaz_2.png";
        }
        return null;
    }
}

